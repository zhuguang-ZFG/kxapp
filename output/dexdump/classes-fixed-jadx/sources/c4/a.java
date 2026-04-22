package c4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a {
    public static final String CLOSE = "close";
    public static final String COMPLETE = "complete";
    public static final String CONNECT = "connect";
    private boolean mStopPropagation;
    private c target;
    private String type;

    public a(String str, c cVar) {
        this.type = str;
        this.target = cVar;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public a m0clone() {
        return new a(this.type, this.target);
    }

    public c getTarget() {
        return this.target;
    }

    public String getType() {
        return this.type;
    }

    public boolean isStopPropagation() {
        return this.mStopPropagation;
    }

    public void stopPropagation() {
        this.mStopPropagation = true;
    }
}
