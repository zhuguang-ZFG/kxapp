package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.ObserverList;
import android.os.Handler;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ObservableSupplierImpl<E> implements ObservableSupplier<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static boolean sIgnoreThreadChecksForTesting;
    private E mObject;
    private final Thread mThread = Thread.currentThread();
    private final Handler mHandler = new Handler();
    private final ObserverList<Callback<E>> mObservers = new ObserverList<>();

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public E addObserver(final Callback<E> obs) {
        checkThread();
        this.mObservers.addObserver(obs);
        if (this.mObject != null) {
            final E currentObject = this.mObject;
            this.mHandler.post(new Runnable() { // from class: android.net.connectivity.org.chromium.base.supplier.ObservableSupplierImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$addObserver$0(currentObject, obs);
                }
            });
        }
        E currentObject2 = this.mObject;
        return currentObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addObserver$0(Object currentObject, Callback obs) {
        if (this.mObject != currentObject || !this.mObservers.hasObserver(obs)) {
            return;
        }
        obs.lambda$bind$0(this.mObject);
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.ObservableSupplier
    public void removeObserver(Callback<E> obs) {
        checkThread();
        this.mObservers.removeObserver(obs);
    }

    public void set(E object) {
        checkThread();
        if (object == this.mObject) {
            return;
        }
        this.mObject = object;
        for (Callback<E> observer : this.mObservers) {
            observer.lambda$bind$0(this.mObject);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.supplier.Supplier
    public E get() {
        checkThread();
        return this.mObject;
    }

    private void checkThread() {
    }

    public static void setIgnoreThreadChecksForTesting(boolean ignoreThreadChecks) {
        sIgnoreThreadChecksForTesting = ignoreThreadChecks;
    }
}
