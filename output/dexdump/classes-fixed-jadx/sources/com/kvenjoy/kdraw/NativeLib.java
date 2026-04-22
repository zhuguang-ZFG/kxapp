package com.kvenjoy.kdraw;

import android.graphics.Bitmap;
import com.kvenjoy.kdraw.antrace.Objects.path;
import com.kvenjoy.kdraw.svg.SVG;
import com.kvenjoy.kdraw.svg.SVGParseException;
import com.kvenjoy.kdraw.svg.SvgUtils;
import com.kvenjoy.kdraw.svg.text.TextCreater;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NativeLib {
    static {
        System.loadLibrary("native-lib");
    }

    public static native byte[] binaryzation(int[] iArr, int i5);

    public static native void clearState();

    public static native float[] createNativePath(byte[] bArr, int i5, int i6, int i7, float f, float f5);

    public static List<com.kvenjoy.drawsoft.lib.font.j> createPath(byte[] bArr, int i5, int i6, int i7, float f) {
        return nativePathToListPath(createNativePath(bArr, i5, i6, i7, 0.0f, f));
    }

    public static native int getThreshold(int[] iArr);

    public static native void grayScale(Bitmap bitmap, Bitmap bitmap2);

    public static native float[] rdp(float[] fArr, float f);

    public static native boolean saveDXF(String str, int i5, int i6);

    public static native boolean savePDF(String str, int i5, int i6);

    public static native boolean saveSVG(String str, int i5, int i6);

    public static native float[] squiggle(int[] iArr, int i5, int i6, float f, int i7, int i8, int i9, int i10, float f5);

    public static native byte[] thinning(byte[] bArr, int i5, int i6);

    public static native void threshold(Bitmap bitmap, int i5, Bitmap bitmap2);

    public static native path traceImage(Bitmap bitmap, int i5, float f);

    public static native void unsharpMask(Bitmap bitmap, Bitmap bitmap2);

    public static List<com.kvenjoy.drawsoft.lib.font.j> nativePathToListPath(float[] fArr) {
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            if (fArr[i6] == -1.0f) {
                com.kvenjoy.drawsoft.lib.font.j jVar = new com.kvenjoy.drawsoft.lib.font.j();
                int i7 = i6 - i5;
                float[] fArr2 = new float[i7];
                System.arraycopy(fArr, i5, fArr2, 0, i7);
                jVar.f2537c = Arrays.copyOf(fArr2, i7);
                jVar.f2535a = i7;
                int i8 = i7 / 2;
                jVar.f2536b = i8;
                byte[] bArr = new byte[i8];
                jVar.f2538d = bArr;
                Arrays.fill(bArr, (byte) 1);
                jVar.f2538d[0] = 0;
                arrayList.add(jVar);
                i5 = i6 + 1;
            }
        }
        return arrayList;
    }

    public static List<com.kvenjoy.drawsoft.lib.font.j> traceImageToPaths(Bitmap bitmap, int i5, float f, TextCreater textCreater) {
        ArrayList arrayList = new ArrayList();
        if (traceImage(bitmap, i5, f) == null) {
            return arrayList;
        }
        File file = new File(k2.b.f3558a.getAppPath(), "temp_trace.svg");
        saveSVG(file.getPath(), bitmap.getWidth(), bitmap.getHeight());
        try {
            return new SvgUtils().toPath(SVG.getFromInputStream(new FileInputStream(file)), true, textCreater);
        } catch (SVGParseException | FileNotFoundException unused) {
            return arrayList;
        }
    }
}
