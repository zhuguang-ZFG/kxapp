package c0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0018a f1958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1959c;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0018a {
        void onCancel();
    }

    public final void a() {
        synchronized (this) {
            if (this.f1957a) {
                return;
            }
            this.f1957a = true;
            this.f1959c = true;
            InterfaceC0018a interfaceC0018a = this.f1958b;
            if (interfaceC0018a != null) {
                try {
                    interfaceC0018a.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1959c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.f1959c = false;
                notifyAll();
            }
        }
    }

    public final void b(InterfaceC0018a interfaceC0018a) {
        synchronized (this) {
            while (this.f1959c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f1958b == interfaceC0018a) {
                return;
            }
            this.f1958b = interfaceC0018a;
            if (this.f1957a) {
                interfaceC0018a.onCancel();
            }
        }
    }
}
