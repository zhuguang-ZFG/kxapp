package w;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f5369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f5370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f5371e;
    public static final Method f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f5372g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f5373a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f5374c;

        public a(c cVar, Object obj) {
            this.f5373a = cVar;
            this.f5374c = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5373a.f5377a = this.f5374c;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f5375a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c f5376c;

        public b(Application application, c cVar) {
            this.f5375a = application;
            this.f5376c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5375a.unregisterActivityLifecycleCallbacks(this.f5376c);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f5377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f5378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5380d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5381e = false;
        public boolean f = false;

        public c(Activity activity) {
            this.f5378b = activity;
            this.f5379c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f5378b == activity) {
                this.f5378b = null;
                this.f5381e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.f5378b == activity) {
                this.f5380d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f5381e || this.f || this.f5380d) {
                return;
            }
            Object obj = this.f5377a;
            boolean z5 = false;
            try {
                Object obj2 = d.f5369c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f5379c) {
                    d.f5372g.postAtFrontOfQueue(new e(d.f5368b.get(activity), obj2));
                    z5 = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z5) {
                this.f = true;
                this.f5377a = null;
            }
        }
    }

    public static boolean a(Activity activity) {
        Object obj;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            activity.recreate();
            return true;
        }
        boolean z5 = i5 == 26 || i5 == 27;
        Method method = f;
        if (z5 && method == null) {
            return false;
        }
        if (f5371e == null && f5370d == null) {
            return false;
        }
        try {
            Object obj2 = f5369c.get(activity);
            if (obj2 == null || (obj = f5368b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            c cVar = new c(activity);
            application.registerActivityLifecycleCallbacks(cVar);
            Handler handler = f5372g;
            handler.post(new a(cVar, obj2));
            try {
                if (i5 == 26 || i5 == 27) {
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                handler.post(new b(application, cVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f5367a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f5368b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f5369c = declaredField2;
        Class<?> cls2 = f5367a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f5370d = declaredMethod;
        Class<?> cls3 = f5367a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f5371e = declaredMethod2;
        Class<?> cls4 = f5367a;
        int i5 = Build.VERSION.SDK_INT;
        if ((i5 == 26 || i5 == 27) && cls4 != null) {
            try {
                Class<?> cls5 = Boolean.TYPE;
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls5, Configuration.class, Configuration.class, cls5, cls5);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f = method;
    }
}
