#!/usr/bin/env python3
"""Offline recovery helper for the protected kdraw.apk.

This script does not bypass runtime protections by itself. It consolidates
the most useful static facts we can still recover without a device:

- stub / packer loading chain
- decoded XOR-obfuscated strings
- native JNI exports that reveal real business package paths
- packaged assets and likely custom file formats

It writes a UTF-8 markdown report to output/offline-recovery-report.md.
"""

from __future__ import annotations

import pathlib
import re
from typing import Iterable


ROOT = pathlib.Path(__file__).resolve().parent
OUTPUT = ROOT / "output" / "offline-recovery-report.md"

STUB_APP = ROOT / "output" / "jadx" / "sources" / "com" / "stub" / "StubApp.java"
DTC_LOADER = ROOT / "output" / "jadx" / "sources" / "com" / "tianyu" / "util" / "DtcLoader.java"
APKTOOL = ROOT / "output" / "apktool"

XOR_STRINGS = [
    r"s\u007f}>zw>rx>Bu`\u007fbdcDy}u",
    r"BuwycdubQsdyfydiSq||Rqs{c",
    r"q~tb\u007fyt>q``>QsdyfydiDxbuqt",
    r"wudCicdu}S\u007f~duhd",
    r"sebbu~dQsdyfydiDxbuqt",
    r"}Xyttu~Q`yGqb~y~wCx\u007fg~",
    r"wud@b\u007fsucc^q}u",
]


def xor16_decode(value: str) -> str:
    return "".join(chr(ord(ch) ^ 0x10) for ch in value)


def read_text(path: pathlib.Path) -> str:
    return path.read_text(encoding="utf-8", errors="ignore")


def read_strings(path: pathlib.Path, min_len: int = 4) -> list[str]:
    data = path.read_bytes()
    found: list[str] = []
    current = bytearray()
    for byte in data:
        if 32 <= byte < 127:
            current.append(byte)
        else:
            if len(current) >= min_len:
                found.append(current.decode("ascii", errors="ignore"))
            current = bytearray()
    if len(current) >= min_len:
        found.append(current.decode("ascii", errors="ignore"))
    return found


def section(title: str, lines: Iterable[str]) -> str:
    body = "\n".join(lines).rstrip()
    return f"## {title}\n{body}\n"


def collect_jni_exports(strings: list[str]) -> list[str]:
    return sorted({s for s in strings if s.startswith("Java_")})


def collect_business_paths(strings: list[str]) -> list[str]:
    wanted = []
    for s in strings:
        if "com/kvenjoy/kdraw/" in s or s.endswith((".svg", ".pdf", ".dxf")):
            wanted.append(s)
    return sorted(set(wanted))


def main() -> int:
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)

    stub_text = read_text(STUB_APP)
    dtc_text = read_text(DTC_LOADER)

    native_lib = APKTOOL / "lib" / "arm64-v8a" / "libnative-lib.so"
    native_strings = read_strings(native_lib)
    jni_exports = collect_jni_exports(native_strings)
    business_paths = collect_business_paths(native_strings)

    jiagu_assets = sorted((APKTOOL / "assets").glob("libjiagu*"))
    jgapp = (APKTOOL / "assets" / ".jgapp").read_text(encoding="utf-8", errors="ignore").strip()

    report_parts = [
        "# KDraw Offline Recovery Report",
        "",
        "This report captures the maximum useful static recovery available without an Android device.",
        "It does not produce the decrypted runtime DEX, but it narrows the dynamic target substantially.",
        "",
        section(
            "Packer Chain",
            [
                "- Manifest entry application is `com.stub.StubApp`.",
                "- `StubApp.attachBaseContext()` copies `assets/libjiagu*.so` into the app private `.jiagu` directory and loads them with `System.load()`.",
                "- `DtcLoader` separately loads `libjgdtc.so` after the jiagu library is loaded.",
                "- `strEntryApplication` defaults to `entryRunApplication`, which is resolved by the shell after decryption and then instantiated through the app class loader.",
                "",
                "Key file references:",
                f"- `{STUB_APP.relative_to(ROOT)}`",
                f"- `{DTC_LOADER.relative_to(ROOT)}`",
            ],
        ),
        section(
            "Decoded Obfuscated Strings",
            [f"- `{raw}` -> `{xor16_decode(raw.encode('utf-8').decode('unicode_escape'))}`" for raw in XOR_STRINGS],
        ),
        section(
            "Static Packer Artifacts",
            [
                f"- `.jgapp` content: `{jgapp}`",
                "- This looks like a short marker / key identifier rather than an embedded business DEX.",
                *[f"- Jiagu asset: `{p.name}` ({p.stat().st_size} bytes)" for p in jiagu_assets],
            ],
        ),
        section(
            "Recovered Native Business Surface",
            [
                "- `libnative-lib.so` exposes real JNI bindings under the business package, so the app logic definitely lives under `com.kvenjoy.kdraw.*`.",
                "- The recovered JNI exports show image processing and vector export features implemented natively.",
                "",
                *[f"- `{item}`" for item in jni_exports],
            ],
        ),
        section(
            "Recovered Business Class Paths",
            [
                "- These strings leak real package names even though the Java layer is still protected:",
                "",
                *[f"- `{item}`" for item in business_paths],
            ],
        ),
        section(
            "What We Can Already Infer",
            [
                "- A real Java/Kotlin business package exists as `com.kvenjoy.kdraw`, not just resource placeholders.",
                "- Native code handles raster preprocessing and vector export: grayscale, thresholding, thinning, tracing, RDP simplification, SVG/PDF/DXF output.",
                "- The true `Application` class name is still hidden behind `entryRunApplication` and must be resolved at runtime after the jiagu loader finishes.",
                "- Without a device, full source recovery is blocked at the final runtime decryption step.",
            ],
        ),
        section(
            "Best Next Step When A Device Exists",
            [
                "1. Hook `com.stub.StubApp.attachBaseContext` and log `strEntryApplication` after jiagu finishes.",
                "2. Hook `ClassLoader.loadClass`, `DexFile`, and `BaseDexClassLoader` to catch the real business DEX load moment.",
                "3. Run `frida-dexdump` immediately after the shell loads the real dex into memory.",
                "4. Feed the dumped dex into `jadx` to recover readable source trees.",
            ],
        ),
    ]

    OUTPUT.write_text("\n".join(report_parts) + "\n", encoding="utf-8")
    print(f"Wrote {OUTPUT}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
