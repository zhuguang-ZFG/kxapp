package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class<?> f6179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Constructor<?> f6180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f6181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f6182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f6183e;

    public static boolean g(Object obj, String str, int i5, boolean z5) {
        h();
        try {
            return ((Boolean) f6181c.invoke(obj, str, Integer.valueOf(i5), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void h() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f6183e) {
            return;
        }
        f6183e = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi21Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f6180b = constructor;
        f6179a = cls;
        f6181c = method2;
        f6182d = method;
    }

    @Override // z.k
    public Typeface b(Context context, d0.l[] lVarArr, int i5) {
        String str;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(f(i5, lVarArr).f2886a, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                } catch (ErrnoException unused) {
                }
                File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                if (file != null && file.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceC = c(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceC;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Override // z.k
    public Typeface a(Context context, c.b bVar, Resources resources, int i5) {
        h();
        try {
            Object objNewInstance = f6180b.newInstance(new Object[0]);
            for (c.C0075c c0075c : bVar.f6038a) {
                File fileD = l.d(context);
                if (fileD == null) {
                    return null;
                }
                try {
                    if (!l.b(fileD, resources, c0075c.f)) {
                        return null;
                    }
                    if (!g(objNewInstance, fileD.getPath(), c0075c.f6040b, c0075c.f6041c)) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileD.delete();
                }
            }
            h();
            try {
                Object objNewInstance2 = Array.newInstance(f6179a, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f6182d.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }
}
