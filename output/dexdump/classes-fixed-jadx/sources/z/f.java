package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor<?> f6185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f6186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f6187d;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f6185b = constructor;
        f6184a = cls;
        f6186c = method2;
        f6187d = method;
    }

    public static boolean g(Object obj, ByteBuffer byteBuffer, int i5, int i6, boolean z5) {
        try {
            return ((Boolean) f6186c.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // z.k
    public final Typeface a(Context context, c.b bVar, Resources resources, int i5) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        FileInputStream fileInputStream;
        try {
            objNewInstance = f6185b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (c.C0075c c0075c : bVar.f6038a) {
            int i6 = c0075c.f;
            File fileD = l.d(context);
            if (fileD == null) {
                map = null;
            } else {
                try {
                    if (l.b(fileD, resources, i6)) {
                        try {
                            fileInputStream = new FileInputStream(fileD);
                        } catch (IOException unused2) {
                            map = null;
                        }
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                            fileInputStream.close();
                        } finally {
                        }
                    } else {
                        map = null;
                    }
                } finally {
                    fileD.delete();
                }
            }
            if (map == null || !g(objNewInstance, map, c0075c.f6043e, c0075c.f6040b, c0075c.f6041c)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(f6184a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            return (Typeface) f6187d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    @Override // z.k
    public final Typeface b(Context context, d0.l[] lVarArr, int i5) {
        Object objNewInstance;
        Typeface typeface;
        try {
            objNewInstance = f6185b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        n.h hVar = new n.h();
        for (d0.l lVar : lVarArr) {
            Uri uri = lVar.f2886a;
            ByteBuffer byteBufferE = (ByteBuffer) hVar.getOrDefault(uri, null);
            if (byteBufferE == null) {
                byteBufferE = l.e(context, uri);
                hVar.put(uri, byteBufferE);
            }
            if (byteBufferE == null || !g(objNewInstance, byteBufferE, lVar.f2887b, lVar.f2888c, lVar.f2889d)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(f6184a, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            typeface = (Typeface) f6187d.invoke(null, objNewInstance2);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            typeface = null;
        }
        if (typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i5);
    }
}
