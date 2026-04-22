package com.kvenjoy.kdraw.virtual;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VisualizerUtils {

    public enum Color {
        RED(255, 100, 100),
        BLUE(0, 255, 255),
        PURPLE(242, 0, 255),
        YELLOW(237, 255, 0),
        OTHER_YELLOW(234, 212, 7),
        GREEN(33, 255, 0),
        WHITE(255, 255, 255),
        GRAY(80, 80, 80),
        BLACK(0, 0, 0);

        final byte[] rgb;

        Color(int i5, int i6, int i7) {
            this.rgb = new byte[]{(byte) i5, (byte) i6, (byte) i7};
        }

        public byte[] getBytes() {
            return this.rgb;
        }
    }

    public static float findAspectRatio(k kVar, k kVar2) {
        return (Math.abs(kVar2.f4116x) + Math.abs(kVar.f4116x)) / (Math.abs(kVar2.f4117y) + Math.abs(kVar.f4117y));
    }

    public static k findCenter(k kVar, k kVar2) {
        k kVar3 = new k();
        kVar3.f4116x = (kVar.f4116x + kVar2.f4116x) / 2.0f;
        kVar3.f4117y = (kVar.f4117y + kVar2.f4117y) / 2.0f;
        kVar3.f4118z = (kVar.f4118z + kVar2.f4118z) / 2.0f;
        return kVar3;
    }

    public static float findMaxSide(k kVar, k kVar2) {
        return Math.max(Math.abs(kVar2.f4116x) + Math.abs(kVar.f4116x), Math.max(Math.abs(kVar2.f4117y) + Math.abs(kVar.f4117y), Math.abs(kVar2.f4118z) + Math.abs(kVar.f4118z)));
    }

    public static float findScaleFactor(float f, float f5, k kVar, k kVar2, float f6) {
        if (f5 == 0.0f || f == 0.0f || kVar == null || kVar2 == null) {
            return 1.0f;
        }
        float fAbs = Math.abs(kVar2.f4116x) + Math.abs(kVar.f4116x);
        float fAbs2 = Math.abs(kVar2.f4117y) + Math.abs(kVar.f4117y);
        float f7 = f / f5;
        return (f7 < fAbs / fAbs2 ? (1.0f / fAbs) * f7 : 1.0f / fAbs2) * f6;
    }

    public static float getRelativeMovementMultiplier(float f, float f5, int i5) {
        if (i5 == 0) {
            return 0.0f;
        }
        return Math.abs(f5 - f) / i5;
    }

    public static ArrayList<String> readFiletoArrayList(InputStream inputStream) {
        ArrayList<String> arrayList = new ArrayList<>();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return arrayList;
            }
            arrayList.add(line);
        }
    }
}
