package com.kvenjoy.kdraw;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.net.Uri;
import android.widget.EditText;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.data.AndroidStoragePath;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Utils {
    public static boolean canRecover() {
        File[] fileArrListFiles = getRecoverDir().listFiles();
        return fileArrListFiles != null && fileArrListFiles.length > 0;
    }

    public static void clearRecoverDir() {
        try {
            a5.c.d(getRecoverDir());
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public static Bitmap createFontBitmap(com.kvenjoy.drawsoft.lib.font.a aVar, int i5, int i6, int i7) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i5, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        float f = i5;
        Path path2D = toPath2D(aVar.e(), null, (f - 20.0f) / i7, f / 2.0f, (f / 4.0f) * 3.0f);
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(i6);
        canvas.drawPath(path2D, paint);
        return bitmapCreateBitmap;
    }

    public static float formatFloat(float f) {
        return Math.round(f * 100.0f) / 100.0f;
    }

    public static String formatTime(long j5) {
        int i5 = (int) ((j5 % 3600) / 60);
        int i6 = (int) (j5 % 60);
        String strValueOf = String.valueOf((int) (j5 / 3600));
        if (strValueOf.length() < 2) {
            strValueOf = "0".concat(strValueOf);
        }
        String strValueOf2 = String.valueOf(i5);
        if (strValueOf2.length() < 2) {
            strValueOf2 = "0".concat(strValueOf2);
        }
        String strValueOf3 = String.valueOf(i6);
        if (strValueOf3.length() < 2) {
            strValueOf3 = "0".concat(strValueOf3);
        }
        return strValueOf + ":" + strValueOf2 + ":" + strValueOf3;
    }

    public static int getDpi(Context context) {
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    public static String getFileSuffix(String str) {
        return str.substring(str.lastIndexOf("."));
    }

    public static float getFloatValue(EditText editText) {
        try {
            return Float.parseFloat(editText.getText().toString());
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    public static int getIntValue(EditText editText) {
        try {
            return Integer.parseInt(editText.getText().toString());
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static int[] getPixels(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    public static File getRecoverDir() {
        File file = new File(KDrawApp.getContext().getCacheDir().getAbsolutePath(), "chars");
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e5) {
            e5.printStackTrace();
            return 0;
        }
    }

    public static String getVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e5) {
            e5.printStackTrace();
            return GcodePreprocessorUtils.EMPTY;
        }
    }

    public static void goUrl(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
    }

    public static String md5Hex(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (byte b6 : MessageDigest.getInstance("MD5").digest(str.getBytes())) {
                String hexString = Integer.toHexString(b6 & 255);
                if (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e5) {
            e5.printStackTrace();
            return GcodePreprocessorUtils.EMPTY;
        }
    }

    public static void saveCharToCache(com.kvenjoy.drawsoft.lib.font.a aVar) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(getRecoverDir(), com.kvenjoy.drawsoft.lib.font.a.c(aVar.f2509b, aVar.f2508a) + ".char")));
            aVar.k(dataOutputStream, false);
            dataOutputStream.close();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    public static void showChooseDialog(Context context, int i5, int i6, int i7, DialogInterface.OnClickListener onClickListener) {
        showChooseDialog(context, context.getString(i5), i6, i7, onClickListener);
    }

    public static void showChooseDialog(Context context, int i5, DialogInterface.OnClickListener onClickListener) {
        showChooseDialog(context, i5, R.string.yes, R.string.no, onClickListener);
    }

    public static Path toPath2D(com.kvenjoy.drawsoft.lib.font.j jVar, Path path) {
        return toPath2D(jVar, path, 1.0f, 0.0f, 0.0f);
    }

    public static Path toPath2D(com.kvenjoy.drawsoft.lib.font.j jVar, Path path, float f, float f5, float f6) {
        if (path == null) {
            path = new Path();
        }
        j.c cVarJ = jVar.j();
        float[] fArr = new float[6];
        while (!cVarJ.c()) {
            byte b6 = cVarJ.b(fArr);
            if (b6 == 0) {
                path.moveTo((fArr[0] * f) + f5, (fArr[1] * f) + f6);
            } else if (b6 == 1) {
                path.lineTo((fArr[0] * f) + f5, (fArr[1] * f) + f6);
            } else if (b6 == 2) {
                path.cubicTo((fArr[0] * f) + f5, (fArr[1] * f) + f6, (fArr[2] * f) + f5, (fArr[3] * f) + f6, (fArr[4] * f) + f5, (fArr[5] * f) + f6);
            }
            cVarJ.d();
        }
        return path;
    }

    public static StringBuffer getDefaultDir(com.kvenjoy.drawsoft.lib.font.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        com.kvenjoy.drawsoft.lib.font.b bVar = cVar.type;
        String strName = bVar != com.kvenjoy.drawsoft.lib.font.b.none ? bVar.name() : null;
        if (strName != null) {
            try {
                InputStream inputStreamOpen = KDrawApp.getContext().getAssets().open("chars/" + strName + ".txt");
                Charset charsetDefaultCharset = StandardCharsets.UTF_8;
                int i5 = a5.e.f79a;
                b5.b bVar2 = new b5.b();
                int i6 = a5.a.f75a;
                if (charsetDefaultCharset == null) {
                    charsetDefaultCharset = Charset.defaultCharset();
                }
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, charsetDefaultCharset);
                char[] cArr = new char[4096];
                while (true) {
                    int i7 = inputStreamReader.read(cArr);
                    if (-1 == i7) {
                        break;
                    }
                    bVar2.write(cArr, 0, i7);
                }
                stringBuffer.append(bVar2.toString());
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        return stringBuffer;
    }

    public static File getGcodeFilePaths() {
        return ((AndroidStoragePath) k2.b.f3558a).getExternalFilePath("gcode");
    }

    public static void saveBitmap(Bitmap bitmap) {
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(k2.b.f3558a.getAppPath(), "temp.png")));
        } catch (FileNotFoundException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void showChooseDialog(Context context, String str, int i5, int i6, DialogInterface.OnClickListener onClickListener) {
        h.a aVar = new h.a(context, R.style.AlertDialogStyle);
        AlertController.b bVar = aVar.f201a;
        bVar.f180n = false;
        bVar.f173g = str;
        aVar.e(i5, onClickListener);
        if (i6 != -1) {
            aVar.c(i6, onClickListener);
        }
        aVar.a().show();
    }
}
