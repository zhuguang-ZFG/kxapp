package a5;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f80a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f81b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f82c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f83d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f84e;

    static {
        boolean z5 = false;
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            Class<?> clsLoadClass = contextClassLoader.loadClass("java.nio.file.Files");
            Class<?> clsLoadClass2 = contextClassLoader.loadClass("java.nio.file.Path");
            Class<?> clsLoadClass3 = contextClassLoader.loadClass("java.nio.file.attribute.FileAttribute");
            Class<?> clsLoadClass4 = contextClassLoader.loadClass("java.nio.file.LinkOption");
            f81b = clsLoadClass.getMethod("isSymbolicLink", clsLoadClass2);
            clsLoadClass.getMethod(RequestParameters.SUBRESOURCE_DELETE, clsLoadClass2);
            clsLoadClass.getMethod("readSymbolicLink", clsLoadClass2);
            Object objNewInstance = Array.newInstance(clsLoadClass3, 0);
            f84e = objNewInstance;
            clsLoadClass.getMethod("createSymbolicLink", clsLoadClass2, clsLoadClass2, objNewInstance.getClass());
            Object objNewInstance2 = Array.newInstance(clsLoadClass4, 0);
            f83d = objNewInstance2;
            clsLoadClass.getMethod("exists", clsLoadClass2, objNewInstance2.getClass());
            f82c = File.class.getMethod("toPath", new Class[0]);
            clsLoadClass2.getMethod("toFile", new Class[0]);
            z5 = true;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
        f80a = z5;
    }
}
