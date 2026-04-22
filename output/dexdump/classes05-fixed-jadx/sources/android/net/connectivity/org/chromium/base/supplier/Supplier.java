package android.net.connectivity.org.chromium.base.supplier;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public interface Supplier<T> {

    /* JADX INFO: renamed from: android.net.connectivity.org.chromium.base.supplier.Supplier$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ boolean $assertionsDisabled = false;
    }

    T get();

    static {
        boolean z = AnonymousClass1.$assertionsDisabled;
    }

    default boolean hasValue() {
        T t = get();
        if (AnonymousClass1.$assertionsDisabled || t == get()) {
            return t != null;
        }
        throw new AssertionError("Value provided by #get() must not change.");
    }
}
