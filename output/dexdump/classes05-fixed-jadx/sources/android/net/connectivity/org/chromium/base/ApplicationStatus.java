package android.net.connectivity.org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.net.connectivity.org.chromium.build.BuildConfig;
import android.os.Bundle;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
public class ApplicationStatus {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TOOLBAR_CALLBACK_WRAPPER_CLASS = "androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper";
    private static Activity sActivity;
    private static ObserverList<ApplicationStateListener> sApplicationStateListeners;
    private static ObserverList<ActivityStateListener> sGeneralActivityStateListeners;
    private static ApplicationStateListener sNativeApplicationStateListener;
    private static ObserverList<TaskVisibilityListener> sTaskVisibilityListeners;
    private static ObserverList<WindowFocusChangedListener> sWindowFocusListeners;
    private static final Map<Activity, ActivityInfo> sActivityInfo = Collections.synchronizedMap(new HashMap());
    private static int sCurrentApplicationState = 0;

    public interface ActivityStateListener {
        void onActivityStateChange(Activity activity, int i);
    }

    public interface ApplicationStateListener {
        void onApplicationStateChange(int i);
    }

    interface Natives {
        void onApplicationStateChange(int i);
    }

    public interface TaskVisibilityListener {
        void onTaskVisibilityChanged(int i, boolean z);
    }

    public interface WindowFocusChangedListener {
        void onWindowFocusChanged(Activity activity, boolean z);
    }

    private static class ActivityInfo {
        private ObserverList<ActivityStateListener> mListeners;
        private int mStatus;

        private ActivityInfo() {
            this.mStatus = 6;
            this.mListeners = new ObserverList<>();
        }

        public int getStatus() {
            return this.mStatus;
        }

        public void setStatus(int status) {
            this.mStatus = status;
        }

        public ObserverList<ActivityStateListener> getListeners() {
            return this.mListeners;
        }
    }

    private ApplicationStatus() {
    }

    public static void registerWindowFocusChangedListener(WindowFocusChangedListener listener) {
        if (sWindowFocusListeners == null) {
            sWindowFocusListeners = new ObserverList<>();
        }
        sWindowFocusListeners.addObserver(listener);
    }

    public static void unregisterWindowFocusChangedListener(WindowFocusChangedListener listener) {
        ObserverList<WindowFocusChangedListener> observerList = sWindowFocusListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(listener);
    }

    public static void registerTaskVisibilityListener(TaskVisibilityListener listener) {
        if (sTaskVisibilityListeners == null) {
            sTaskVisibilityListeners = new ObserverList<>();
        }
        sTaskVisibilityListeners.addObserver(listener);
    }

    public static void unregisterTaskVisibilityListener(TaskVisibilityListener listener) {
        ObserverList<TaskVisibilityListener> observerList = sTaskVisibilityListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(listener);
    }

    static class WindowCallbackProxy implements InvocationHandler {
        private final Activity mActivity;
        private final Window.Callback mCallback;

        public WindowCallbackProxy(Activity activity, Window.Callback callback) {
            this.mCallback = callback;
            this.mActivity = activity;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            if (method.getName().equals("onWindowFocusChanged") && args.length == 1 && (args[0] instanceof Boolean)) {
                onWindowFocusChanged(((Boolean) args[0]).booleanValue());
                return null;
            }
            try {
                return method.invoke(this.mCallback, args);
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof AbstractMethodError) {
                    throw e.getCause();
                }
                throw e;
            }
        }

        public void onWindowFocusChanged(boolean hasFocus) {
            this.mCallback.onWindowFocusChanged(hasFocus);
            if (ApplicationStatus.sWindowFocusListeners != null) {
                for (WindowFocusChangedListener listener : ApplicationStatus.sWindowFocusListeners) {
                    listener.onWindowFocusChanged(this.mActivity, hasFocus);
                }
            }
        }
    }

    public static boolean isInitialized() {
        boolean z;
        synchronized (sActivityInfo) {
            z = sCurrentApplicationState != 0;
        }
        return z;
    }

    public static void initialize(Application application) {
        synchronized (sActivityInfo) {
            sCurrentApplicationState = 4;
        }
        registerWindowFocusChangedListener(new WindowFocusChangedListener() { // from class: android.net.connectivity.org.chromium.base.ApplicationStatus.1
            @Override // android.net.connectivity.org.chromium.base.ApplicationStatus.WindowFocusChangedListener
            public void onWindowFocusChanged(Activity activity, boolean hasFocus) {
                int state;
                if (hasFocus && activity != ApplicationStatus.sActivity && (state = ApplicationStatus.getStateForActivity(activity)) != 6 && state != 5) {
                    ApplicationStatus.sActivity = activity;
                }
            }
        });
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: android.net.connectivity.org.chromium.base.ApplicationStatus.2
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                ApplicationStatus.onStateChange(activity, 1);
                Window.Callback callback = activity.getWindow().getCallback();
                activity.getWindow().setCallback(ApplicationStatus.createWindowCallbackProxy(activity, callback));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                ApplicationStatus.onStateChange(activity, 6);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                ApplicationStatus.onStateChange(activity, 4);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                ApplicationStatus.onStateChange(activity, 3);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                ApplicationStatus.onStateChange(activity, 2);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                ApplicationStatus.onStateChange(activity, 5);
                checkCallback(activity);
            }

            private void checkCallback(Activity activity) {
                boolean z = BuildConfig.ENABLE_ASSERTS;
            }
        });
    }

    static Window.Callback createWindowCallbackProxy(Activity activity, Window.Callback callback) {
        return (Window.Callback) Proxy.newProxyInstance(Window.Callback.class.getClassLoader(), new Class[]{Window.Callback.class}, new WindowCallbackProxy(activity, callback));
    }

    static boolean reachesWindowCallback(Window.Callback callback) {
        if (callback == null) {
            return false;
        }
        if (callback.getClass().getName().equals(TOOLBAR_CALLBACK_WRAPPER_CLASS)) {
            return true;
        }
        if (Proxy.isProxyClass(callback.getClass())) {
            return Proxy.getInvocationHandler(callback) instanceof WindowCallbackProxy;
        }
        for (Class<?> c = callback.getClass(); c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                if (f.getType().isAssignableFrom(Window.Callback.class)) {
                    boolean isAccessible = f.isAccessible();
                    f.setAccessible(true);
                    try {
                        Window.Callback fieldCb = (Window.Callback) f.get(callback);
                        f.setAccessible(isAccessible);
                        if (reachesWindowCallback(fieldCb)) {
                            return true;
                        }
                    } catch (IllegalAccessException e) {
                        f.setAccessible(isAccessible);
                    } catch (Throwable th) {
                        f.setAccessible(isAccessible);
                        throw th;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x00bd, TryCatch #0 {, blocks: (B:15:0x0024, B:16:0x002c, B:18:0x0038, B:20:0x003f, B:21:0x0041, B:22:0x0047), top: B:55:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onStateChange(android.app.Activity r7, int r8) {
        /*
            if (r7 == 0) goto Lc0
            android.app.Activity r0 = android.net.connectivity.org.chromium.base.ApplicationStatus.sActivity
            r1 = 1
            if (r0 == 0) goto Lf
            if (r8 == r1) goto Lf
            r0 = 3
            if (r8 == r0) goto Lf
            r0 = 2
            if (r8 != r0) goto L11
        Lf:
            android.net.connectivity.org.chromium.base.ApplicationStatus.sActivity = r7
        L11:
            int r0 = getStateForApplication()
            int r2 = r7.getTaskId()
            boolean r2 = isTaskVisible(r2)
            java.util.Map<android.app.Activity, android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityInfo> r3 = android.net.connectivity.org.chromium.base.ApplicationStatus.sActivityInfo
            monitor-enter(r3)
            r4 = 0
            if (r8 != r1) goto L2c
        L24:
            android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityInfo r1 = new android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityInfo     // Catch: java.lang.Throwable -> Lbd
            r1.<init>()     // Catch: java.lang.Throwable -> Lbd
            r3.put(r7, r1)     // Catch: java.lang.Throwable -> Lbd
        L2c:
            java.lang.Object r1 = r3.get(r7)     // Catch: java.lang.Throwable -> Lbd
            android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityInfo r1 = (android.net.connectivity.org.chromium.base.ApplicationStatus.ActivityInfo) r1     // Catch: java.lang.Throwable -> Lbd
            r1.setStatus(r8)     // Catch: java.lang.Throwable -> Lbd
            r5 = 6
            if (r8 != r5) goto L41
            r3.remove(r7)     // Catch: java.lang.Throwable -> Lbd
            android.app.Activity r5 = android.net.connectivity.org.chromium.base.ApplicationStatus.sActivity     // Catch: java.lang.Throwable -> Lbd
            if (r7 != r5) goto L41
            android.net.connectivity.org.chromium.base.ApplicationStatus.sActivity = r4     // Catch: java.lang.Throwable -> Lbd
        L41:
            int r4 = determineApplicationStateLocked()     // Catch: java.lang.Throwable -> Lbd
            android.net.connectivity.org.chromium.base.ApplicationStatus.sCurrentApplicationState = r4     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lbd
            android.net.connectivity.org.chromium.base.ObserverList r3 = r1.getListeners()
            java.util.Iterator r3 = r3.iterator()
        L50:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L60
            java.lang.Object r4 = r3.next()
            android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityStateListener r4 = (android.net.connectivity.org.chromium.base.ApplicationStatus.ActivityStateListener) r4
            r4.onActivityStateChange(r7, r8)
            goto L50
        L60:
            android.net.connectivity.org.chromium.base.ObserverList<android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityStateListener> r3 = android.net.connectivity.org.chromium.base.ApplicationStatus.sGeneralActivityStateListeners
            if (r3 == 0) goto L78
            java.util.Iterator r3 = r3.iterator()
        L68:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L78
            java.lang.Object r4 = r3.next()
            android.net.connectivity.org.chromium.base.ApplicationStatus$ActivityStateListener r4 = (android.net.connectivity.org.chromium.base.ApplicationStatus.ActivityStateListener) r4
            r4.onActivityStateChange(r7, r8)
            goto L68
        L78:
            int r3 = r7.getTaskId()
            boolean r3 = isTaskVisible(r3)
            if (r3 == r2) goto L9e
            android.net.connectivity.org.chromium.base.ObserverList<android.net.connectivity.org.chromium.base.ApplicationStatus$TaskVisibilityListener> r4 = android.net.connectivity.org.chromium.base.ApplicationStatus.sTaskVisibilityListeners
            if (r4 == 0) goto L9e
            java.util.Iterator r4 = r4.iterator()
        L8a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L9e
            java.lang.Object r5 = r4.next()
            android.net.connectivity.org.chromium.base.ApplicationStatus$TaskVisibilityListener r5 = (android.net.connectivity.org.chromium.base.ApplicationStatus.TaskVisibilityListener) r5
            int r6 = r7.getTaskId()
            r5.onTaskVisibilityChanged(r6, r3)
            goto L8a
        L9e:
            int r4 = getStateForApplication()
            if (r4 == r0) goto Lbc
            android.net.connectivity.org.chromium.base.ObserverList<android.net.connectivity.org.chromium.base.ApplicationStatus$ApplicationStateListener> r5 = android.net.connectivity.org.chromium.base.ApplicationStatus.sApplicationStateListeners
            if (r5 == 0) goto Lbc
            java.util.Iterator r5 = r5.iterator()
        Lac:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lbc
            java.lang.Object r6 = r5.next()
            android.net.connectivity.org.chromium.base.ApplicationStatus$ApplicationStateListener r6 = (android.net.connectivity.org.chromium.base.ApplicationStatus.ApplicationStateListener) r6
            r6.onApplicationStateChange(r4)
            goto Lac
        Lbc:
            return
        Lbd:
            r1 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lbd
            throw r1
        Lc0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null activity is not supported"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.base.ApplicationStatus.onStateChange(android.app.Activity, int):void");
    }

    public static void onStateChangeForTesting(Activity activity, int newState) {
        onStateChange(activity, newState);
    }

    public static Activity getLastTrackedFocusedActivity() {
        return sActivity;
    }

    public static List<Activity> getRunningActivities() {
        ArrayList arrayList;
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            arrayList = new ArrayList(map.keySet());
        }
        return arrayList;
    }

    public static int getStateForActivity(Activity activity) {
        ActivityInfo info;
        if (activity == null || (info = sActivityInfo.get(activity)) == null) {
            return 6;
        }
        return info.getStatus();
    }

    public static int getStateForApplication() {
        int i;
        synchronized (sActivityInfo) {
            i = sCurrentApplicationState;
        }
        return i;
    }

    public static boolean hasVisibleActivities() {
        int state = getStateForApplication();
        return state == 1 || state == 2;
    }

    public static boolean isEveryActivityDestroyed() {
        return sActivityInfo.isEmpty();
    }

    public static boolean isTaskVisible(int taskId) {
        int state;
        for (Map.Entry<Activity, ActivityInfo> entry : sActivityInfo.entrySet()) {
            if (entry.getKey().getTaskId() == taskId && ((state = entry.getValue().getStatus()) == 3 || state == 4)) {
                return true;
            }
        }
        return false;
    }

    public static void registerStateListenerForAllActivities(ActivityStateListener listener) {
        if (sGeneralActivityStateListeners == null) {
            sGeneralActivityStateListeners = new ObserverList<>();
        }
        sGeneralActivityStateListeners.addObserver(listener);
    }

    public static void registerStateListenerForActivity(ActivityStateListener listener, Activity activity) {
        ActivityInfo info = sActivityInfo.get(activity);
        info.getListeners().addObserver(listener);
    }

    public static void unregisterActivityStateListener(ActivityStateListener listener) {
        ObserverList<ActivityStateListener> observerList = sGeneralActivityStateListeners;
        if (observerList != null) {
            observerList.removeObserver(listener);
        }
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            for (ActivityInfo info : map.values()) {
                info.getListeners().removeObserver(listener);
            }
        }
    }

    public static void registerApplicationStateListener(ApplicationStateListener listener) {
        if (sApplicationStateListeners == null) {
            sApplicationStateListeners = new ObserverList<>();
        }
        sApplicationStateListeners.addObserver(listener);
    }

    public static void unregisterApplicationStateListener(ApplicationStateListener listener) {
        ObserverList<ApplicationStateListener> observerList = sApplicationStateListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(listener);
    }

    public static void destroyForJUnitTests() {
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            ObserverList<ApplicationStateListener> observerList = sApplicationStateListeners;
            if (observerList != null) {
                observerList.clear();
            }
            ObserverList<ActivityStateListener> observerList2 = sGeneralActivityStateListeners;
            if (observerList2 != null) {
                observerList2.clear();
            }
            ObserverList<TaskVisibilityListener> observerList3 = sTaskVisibilityListeners;
            if (observerList3 != null) {
                observerList3.clear();
            }
            map.clear();
            ObserverList<WindowFocusChangedListener> observerList4 = sWindowFocusListeners;
            if (observerList4 != null) {
                observerList4.clear();
            }
            sCurrentApplicationState = 0;
            sActivity = null;
            sNativeApplicationStateListener = null;
        }
    }

    public static void resetActivitiesForInstrumentationTests() {
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            for (Activity activity : new HashSet(map.keySet())) {
                onStateChangeForTesting(activity, 6);
            }
        }
    }

    private static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: android.net.connectivity.org.chromium.base.ApplicationStatus.3
            @Override // java.lang.Runnable
            public void run() {
                if (ApplicationStatus.sNativeApplicationStateListener != null) {
                    return;
                }
                ApplicationStatus.sNativeApplicationStateListener = new ApplicationStateListener() { // from class: android.net.connectivity.org.chromium.base.ApplicationStatus.3.1
                    @Override // android.net.connectivity.org.chromium.base.ApplicationStatus.ApplicationStateListener
                    public void onApplicationStateChange(int newState) {
                        ApplicationStatusJni.get().onApplicationStateChange(newState);
                    }
                };
                ApplicationStatus.registerApplicationStateListener(ApplicationStatus.sNativeApplicationStateListener);
            }
        });
    }

    private static int determineApplicationStateLocked() {
        boolean hasPausedActivity = false;
        boolean hasStoppedActivity = false;
        for (ActivityInfo info : sActivityInfo.values()) {
            int state = info.getStatus();
            if (state != 4 && state != 5 && state != 6) {
                return 1;
            }
            if (state == 4) {
                hasPausedActivity = true;
            } else if (state == 5) {
                hasStoppedActivity = true;
            }
        }
        if (hasPausedActivity) {
            return 2;
        }
        return hasStoppedActivity ? 3 : 4;
    }
}
