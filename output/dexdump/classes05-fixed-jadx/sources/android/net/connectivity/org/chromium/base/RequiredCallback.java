package android.net.connectivity.org.chromium.base;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class RequiredCallback<T> implements Callback<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Callback<T> mCallback;
    private final LifetimeAssert mLifetimeAssert = LifetimeAssert.create(this);

    public RequiredCallback(Callback<T> callback) {
        this.mCallback = callback;
    }

    @Override // android.net.connectivity.org.chromium.base.Callback
    /* JADX INFO: renamed from: onResult */
    public void lambda$bind$0(T result) {
        this.mCallback.lambda$bind$0(result);
        LifetimeAssert.setSafeToGc(this.mLifetimeAssert, true);
        this.mCallback = null;
    }
}
