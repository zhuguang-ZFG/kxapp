package q3;

import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends c implements i3.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f4503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4504l;

    public b(String str, String str2) {
        super(str, str2);
    }

    @Override // q3.c
    public final Object clone() {
        b bVar = (b) super.clone();
        int[] iArr = this.f4503k;
        if (iArr != null) {
            bVar.f4503k = (int[]) iArr.clone();
        }
        return bVar;
    }

    @Override // q3.c, i3.c
    public final boolean d(Date date) {
        return this.f4504l || super.d(date);
    }

    @Override // i3.m
    public final void g() {
    }

    @Override // q3.c, i3.c
    public final int[] getPorts() {
        return this.f4503k;
    }

    @Override // i3.m
    public final void h() {
        this.f4504l = true;
    }

    @Override // i3.m
    public final void i(int[] iArr) {
        this.f4503k = iArr;
    }
}
