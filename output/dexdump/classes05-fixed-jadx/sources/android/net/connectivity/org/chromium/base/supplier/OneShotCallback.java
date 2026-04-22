package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class OneShotCallback<E> {
    private final Callback<E> mCallback;
    private final Callback<E> mCallbackWrapper;
    private final WeakReference<ObservableSupplier<E>> mWeakSupplier;

    public OneShotCallback(ObservableSupplier<E> supplier, Callback<E> callback) {
        CallbackWrapper callbackWrapper = new CallbackWrapper();
        this.mCallbackWrapper = callbackWrapper;
        this.mWeakSupplier = new WeakReference<>(supplier);
        this.mCallback = callback;
        supplier.addObserver(callbackWrapper);
    }

    private class CallbackWrapper implements Callback<E> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private CallbackWrapper() {
        }

        @Override // android.net.connectivity.org.chromium.base.Callback
        /* JADX INFO: renamed from: onResult */
        public void lambda$bind$0(E result) {
            OneShotCallback.this.mCallback.lambda$bind$0(result);
            ObservableSupplier<E> supplier = (ObservableSupplier) OneShotCallback.this.mWeakSupplier.get();
            supplier.removeObserver(OneShotCallback.this.mCallbackWrapper);
        }
    }
}
