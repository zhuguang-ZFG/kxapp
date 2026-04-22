package z;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class g extends e {
    public final Class<?> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Constructor<?> f6188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f6189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f6190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f6191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f6192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f6193l;

    public static Method m(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method n(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final boolean i(Context context, Object obj, String str, int i5, int i6, int i7, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f6189h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f6193l.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.f6191j.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean l() {
        Method method = this.f6189h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public Method o(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    @Override // z.e, z.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface b(Context context, d0.l[] lVarArr, int i5) {
        Object objNewInstance;
        Typeface typefaceJ;
        boolean zBooleanValue;
        if (lVarArr.length < 1) {
            return null;
        }
        if (l()) {
            HashMap map = new HashMap();
            for (d0.l lVar : lVarArr) {
                if (lVar.f2890e == 0) {
                    Uri uri = lVar.f2886a;
                    if (!map.containsKey(uri)) {
                        map.put(uri, l.e(context, uri));
                    }
                }
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
            try {
                objNewInstance = this.f6188g.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance == null) {
                return null;
            }
            int length = lVarArr.length;
            int i6 = 0;
            boolean z5 = false;
            while (true) {
                Method method = this.f6192k;
                if (i6 >= length) {
                    if (!z5) {
                        try {
                            method.invoke(objNewInstance, new Object[0]);
                            return null;
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            return null;
                        }
                    }
                    if (k(objNewInstance) && (typefaceJ = j(objNewInstance)) != null) {
                        return Typeface.create(typefaceJ, i5);
                    }
                    return null;
                }
                d0.l lVar2 = lVarArr[i6];
                ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f2886a);
                if (byteBuffer != null) {
                    try {
                        zBooleanValue = ((Boolean) this.f6190i.invoke(objNewInstance, byteBuffer, Integer.valueOf(lVar2.f2887b), null, Integer.valueOf(lVar2.f2888c), Integer.valueOf(lVar2.f2889d ? 1 : 0))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                        zBooleanValue = false;
                    }
                    if (!zBooleanValue) {
                        try {
                            method.invoke(objNewInstance, new Object[0]);
                            return null;
                        } catch (IllegalAccessException | InvocationTargetException unused4) {
                            return null;
                        }
                    }
                    z5 = true;
                }
                i6++;
            }
        } else {
            d0.l lVarF = f(i5, lVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarF.f2886a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarF.f2888c).setItalic(lVarF.f2889d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused5) {
                return null;
            }
        }
    }

    public g() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodM;
        Method methodN;
        Method method2;
        Method methodO;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodM = m(cls);
            methodN = n(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodO = o(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e5.getClass().getName()), e5);
            cls = null;
            method = null;
            constructor = null;
            methodM = null;
            methodN = null;
            method2 = null;
            methodO = null;
        }
        this.f = cls;
        this.f6188g = constructor;
        this.f6189h = methodM;
        this.f6190i = methodN;
        this.f6191j = method2;
        this.f6192k = method;
        this.f6193l = methodO;
    }

    @Override // z.e, z.k
    public final Typeface a(Context context, c.b bVar, Resources resources, int i5) {
        Object objNewInstance;
        if (!l()) {
            return super.a(context, bVar, resources, i5);
        }
        try {
            objNewInstance = this.f6188g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (c.C0075c c0075c : bVar.f6038a) {
            if (!i(context, objNewInstance, c0075c.f6039a, c0075c.f6043e, c0075c.f6040b, c0075c.f6041c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0075c.f6042d))) {
                try {
                    this.f6192k.invoke(objNewInstance, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (!k(objNewInstance)) {
            return null;
        }
        return j(objNewInstance);
    }

    @Override // z.k
    public final Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        Object objNewInstance;
        if (!l()) {
            return super.d(context, resources, i5, str, i6);
        }
        try {
            objNewInstance = this.f6188g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        if (!i(context, objNewInstance, str, 0, -1, -1, null)) {
            try {
                this.f6192k.invoke(objNewInstance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (!k(objNewInstance)) {
            return null;
        }
        return j(objNewInstance);
    }
}
