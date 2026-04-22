package w3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public abstract class a implements c, d {
    @Override // w3.c
    public final boolean b(String str, boolean z5) {
        Object parameter = ((b) this).getParameter(str);
        return parameter == null ? z5 : ((Boolean) parameter).booleanValue();
    }

    @Override // w3.c
    public final int d(int i5, String str) {
        Object parameter = ((b) this).getParameter(str);
        return parameter == null ? i5 : ((Integer) parameter).intValue();
    }

    @Override // w3.c
    public final long e() {
        Object parameter = ((b) this).getParameter("http.conn-manager.timeout");
        if (parameter == null) {
            return 0L;
        }
        return ((Long) parameter).longValue();
    }
}
