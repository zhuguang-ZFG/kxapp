package s1;

import android.graphics.Typeface;
import d2.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Typeface f4796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0068a f4797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4798d;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0068a {
    }

    public a(p1.b bVar, Typeface typeface) {
        this.f4796b = typeface;
        this.f4797c = bVar;
    }

    @Override // d2.w
    public final void i(int i5) {
        if (this.f4798d) {
            return;
        }
        p1.c cVar = ((p1.b) this.f4797c).f4228a;
        a aVar = cVar.f4247v;
        boolean z5 = true;
        if (aVar != null) {
            aVar.f4798d = true;
        }
        Typeface typeface = cVar.f4245s;
        Typeface typeface2 = this.f4796b;
        if (typeface != typeface2) {
            cVar.f4245s = typeface2;
        } else {
            z5 = false;
        }
        if (z5) {
            cVar.h();
        }
    }

    @Override // d2.w
    public final void j(Typeface typeface, boolean z5) {
        if (this.f4798d) {
            return;
        }
        p1.c cVar = ((p1.b) this.f4797c).f4228a;
        a aVar = cVar.f4247v;
        boolean z6 = true;
        if (aVar != null) {
            aVar.f4798d = true;
        }
        if (cVar.f4245s != typeface) {
            cVar.f4245s = typeface;
        } else {
            z6 = false;
        }
        if (z6) {
            cVar.h();
        }
    }
}
