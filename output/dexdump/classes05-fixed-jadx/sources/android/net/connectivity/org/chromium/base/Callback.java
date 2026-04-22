package android.net.connectivity.org.chromium.base;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@FunctionalInterface
public interface Callback<T> {
    /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
    void lambda$bind$0(T t);

    default Runnable bind(final T result) {
        return new Runnable() { // from class: android.net.connectivity.org.chromium.base.Callback$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$bind$0(result);
            }
        };
    }

    public static abstract class Helper {
        static void onObjectResultFromNative(Callback callback, Object result) {
            callback.lambda$bind$0(result);
        }

        static void onBooleanResultFromNative(Callback callback, boolean result) {
            callback.lambda$bind$0(Boolean.valueOf(result));
        }

        static void onIntResultFromNative(Callback callback, int result) {
            callback.lambda$bind$0(Integer.valueOf(result));
        }

        static void onLongResultFromNative(Callback callback, long result) {
            callback.lambda$bind$0(Long.valueOf(result));
        }

        static void onTimeResultFromNative(Callback callback, long result) {
            callback.lambda$bind$0(Long.valueOf(result));
        }

        static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }
}
