# KDraw Offline Recovery Report

This report captures the maximum useful static recovery available without an Android device.
It does not produce the decrypted runtime DEX, but it narrows the dynamic target substantially.

## Packer Chain
- Manifest entry application is `com.stub.StubApp`.
- `StubApp.attachBaseContext()` copies `assets/libjiagu*.so` into the app private `.jiagu` directory and loads them with `System.load()`.
- `DtcLoader` separately loads `libjgdtc.so` after the jiagu library is loaded.
- `strEntryApplication` defaults to `entryRunApplication`, which is resolved by the shell after decryption and then instantiated through the app class loader.

Key file references:
- `output\jadx\sources\com\stub\StubApp.java`
- `output\jadx\sources\com\tianyu\util\DtcLoader.java`

## Decoded Obfuscated Strings
- `s\u007f}>zw>rx>Bu`\u007fbdcDy}u` -> `com.jg.bh.ReportsTime`
- `BuwycdubQsdyfydiSq||Rqs{c` -> `RegisterActivityCallBacks`
- `q~tb\u007fyt>q``>QsdyfydiDxbuqt` -> `android.app.ActivityThread`
- `wudCicdu}S\u007f~duhd` -> `getSystemContext`
- `sebbu~dQsdyfydiDxbuqt` -> `currentActivityThread`
- `}Xyttu~Q`yGqb~y~wCx\u007fg~` -> `mHiddenApiWarningShown`
- `wud@b\u007fsucc^q}u` -> `getProcessName`

## Static Packer Artifacts
- `.jgapp` content: `f762155eb937a3ef`
- This looks like a short marker / key identifier rather than an embedded business DEX.
- Jiagu asset: `libjiagu.so` (714940 bytes)
- Jiagu asset: `libjiagu_a64.so` (885048 bytes)
- Jiagu asset: `libjiagu_x64.so` (855912 bytes)
- Jiagu asset: `libjiagu_x86.so` (760312 bytes)

## Recovered Native Business Surface
- `libnative-lib.so` exposes real JNI bindings under the business package, so the app logic definitely lives under `com.kvenjoy.kdraw.*`.
- The recovered JNI exports show image processing and vector export features implemented natively.

- `Java_com_kvenjoy_kdraw_NativeLib_binaryzation`
- `Java_com_kvenjoy_kdraw_NativeLib_clearState`
- `Java_com_kvenjoy_kdraw_NativeLib_createNativePath`
- `Java_com_kvenjoy_kdraw_NativeLib_getThreshold`
- `Java_com_kvenjoy_kdraw_NativeLib_grayScale`
- `Java_com_kvenjoy_kdraw_NativeLib_rdp`
- `Java_com_kvenjoy_kdraw_NativeLib_saveDXF`
- `Java_com_kvenjoy_kdraw_NativeLib_savePDF`
- `Java_com_kvenjoy_kdraw_NativeLib_saveSVG`
- `Java_com_kvenjoy_kdraw_NativeLib_squiggle`
- `Java_com_kvenjoy_kdraw_NativeLib_thinning`
- `Java_com_kvenjoy_kdraw_NativeLib_threshold`
- `Java_com_kvenjoy_kdraw_NativeLib_traceImage`
- `Java_com_kvenjoy_kdraw_NativeLib_unsharpMask`

## Recovered Business Class Paths
- These strings leak real package names even though the Java layer is still protected:

- `.dxf`
- `.pdf`
- `.svg`
- `Lcom/kvenjoy/kdraw/antrace/Objects/curve;`
- `Lcom/kvenjoy/kdraw/antrace/Objects/path;`
- `[Lcom/kvenjoy/kdraw/antrace/Objects/dpoint;`
- `[[Lcom/kvenjoy/kdraw/antrace/Objects/dpoint;`
- `com/kvenjoy/kdraw/antrace/Objects/curve`
- `com/kvenjoy/kdraw/antrace/Objects/dpoint`
- `com/kvenjoy/kdraw/antrace/Objects/path`

## What We Can Already Infer
- A real Java/Kotlin business package exists as `com.kvenjoy.kdraw`, not just resource placeholders.
- Native code handles raster preprocessing and vector export: grayscale, thresholding, thinning, tracing, RDP simplification, SVG/PDF/DXF output.
- The true `Application` class name is still hidden behind `entryRunApplication` and must be resolved at runtime after the jiagu loader finishes.
- Without a device, full source recovery is blocked at the final runtime decryption step.

## Best Next Step When A Device Exists
1. Hook `com.stub.StubApp.attachBaseContext` and log `strEntryApplication` after jiagu finishes.
2. Hook `ClassLoader.loadClass`, `DexFile`, and `BaseDexClassLoader` to catch the real business DEX load moment.
3. Run `frida-dexdump` immediately after the shell loads the real dex into memory.
4. Feed the dumped dex into `jadx` to recover readable source trees.

