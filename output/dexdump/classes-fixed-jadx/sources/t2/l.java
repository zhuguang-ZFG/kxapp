package t2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class l extends Exception {
    public l() {
    }

    public l(String str) {
        super(str);
    }

    public l(String str, Exception exc) {
        super(str);
        initCause(exc);
    }
}
