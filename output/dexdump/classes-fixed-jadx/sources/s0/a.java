package s0;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f4794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f4795b;

    @SuppressLint({"NewApi"})
    public static boolean a() {
        try {
            if (f4795b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f4795b == null) {
                f4794a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4795b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f4795b.invoke(null, Long.valueOf(f4794a))).booleanValue();
        } catch (Exception e5) {
            if (!(e5 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e5);
                return false;
            }
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
