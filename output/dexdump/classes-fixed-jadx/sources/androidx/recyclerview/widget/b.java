package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0014b f1751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1752b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1753c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1754a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f1755b;

        public final void a(int i5) {
            if (i5 < 64) {
                this.f1754a &= ~(1 << i5);
                return;
            }
            a aVar = this.f1755b;
            if (aVar != null) {
                aVar.a(i5 - 64);
            }
        }

        public final int b(int i5) {
            long j5;
            a aVar = this.f1755b;
            if (aVar == null) {
                if (i5 >= 64) {
                    j5 = this.f1754a;
                }
                return Long.bitCount(j5);
            }
            if (i5 >= 64) {
                return Long.bitCount(this.f1754a) + aVar.b(i5 - 64);
            }
            j5 = this.f1754a & ((1 << i5) - 1);
            return Long.bitCount(j5);
        }

        public final void c() {
            if (this.f1755b == null) {
                this.f1755b = new a();
            }
        }

        public final boolean d(int i5) {
            if (i5 < 64) {
                return (this.f1754a & (1 << i5)) != 0;
            }
            c();
            return this.f1755b.d(i5 - 64);
        }

        public final void e(int i5, boolean z5) {
            if (i5 >= 64) {
                c();
                this.f1755b.e(i5 - 64, z5);
                return;
            }
            long j5 = this.f1754a;
            boolean z6 = (Long.MIN_VALUE & j5) != 0;
            long j6 = (1 << i5) - 1;
            this.f1754a = ((j5 & (~j6)) << 1) | (j5 & j6);
            if (z5) {
                h(i5);
            } else {
                a(i5);
            }
            if (z6 || this.f1755b != null) {
                c();
                this.f1755b.e(0, z6);
            }
        }

        public final boolean f(int i5) {
            if (i5 >= 64) {
                c();
                return this.f1755b.f(i5 - 64);
            }
            long j5 = 1 << i5;
            long j6 = this.f1754a;
            boolean z5 = (j6 & j5) != 0;
            long j7 = j6 & (~j5);
            this.f1754a = j7;
            long j8 = j5 - 1;
            this.f1754a = (j7 & j8) | Long.rotateRight((~j8) & j7, 1);
            a aVar = this.f1755b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1755b.f(0);
            }
            return z5;
        }

        public final void g() {
            this.f1754a = 0L;
            a aVar = this.f1755b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i5) {
            if (i5 < 64) {
                this.f1754a |= 1 << i5;
            } else {
                c();
                this.f1755b.h(i5 - 64);
            }
        }

        public final String toString() {
            if (this.f1755b == null) {
                return Long.toBinaryString(this.f1754a);
            }
            return this.f1755b.toString() + "xx" + Long.toBinaryString(this.f1754a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC0014b {
    }

    public b(v vVar) {
        this.f1751a = vVar;
    }

    public final int e() {
        return ((v) this.f1751a).a() - this.f1753c.size();
    }

    public final int f(int i5) {
        if (i5 < 0) {
            return -1;
        }
        int iA = ((v) this.f1751a).a();
        int i6 = i5;
        while (i6 < iA) {
            a aVar = this.f1752b;
            int iB = i5 - (i6 - aVar.b(i6));
            if (iB == 0) {
                while (aVar.d(i6)) {
                    i6++;
                }
                return i6;
            }
            i6 += iB;
        }
        return -1;
    }

    public final int h() {
        return ((v) this.f1751a).a();
    }

    public final boolean j(View view) {
        return this.f1753c.contains(view);
    }

    public final String toString() {
        return this.f1752b.toString() + ", hidden list:" + this.f1753c.size();
    }

    public final void a(View view, int i5, boolean z5) {
        InterfaceC0014b interfaceC0014b = this.f1751a;
        int iA = i5 < 0 ? ((v) interfaceC0014b).a() : f(i5);
        this.f1752b.e(iA, z5);
        if (z5) {
            i(view);
        }
        ((v) interfaceC0014b).f1881a.addView(view, iA);
        RecyclerView.I(view);
    }

    public final void b(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z5) {
        InterfaceC0014b interfaceC0014b = this.f1751a;
        int iA = i5 < 0 ? ((v) interfaceC0014b).a() : f(i5);
        this.f1752b.e(iA, z5);
        if (z5) {
            i(view);
        }
        v vVar = (v) interfaceC0014b;
        vVar.getClass();
        RecyclerView.z zVarI = RecyclerView.I(view);
        RecyclerView recyclerView = vVar.f1881a;
        if (zVarI != null) {
            if (!zVarI.k() && !zVarI.o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + zVarI + recyclerView.y());
            }
            zVarI.f1692j &= -257;
        }
        recyclerView.attachViewToParent(view, iA, layoutParams);
    }

    public final View g(int i5) {
        return ((v) this.f1751a).f1881a.getChildAt(i5);
    }

    public final void i(View view) {
        this.f1753c.add(view);
        v vVar = (v) this.f1751a;
        vVar.getClass();
        RecyclerView.z zVarI = RecyclerView.I(view);
        if (zVarI != null) {
            int importantForAccessibility = zVarI.f1698q;
            View view2 = zVarI.f1684a;
            if (importantForAccessibility == -1) {
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                importantForAccessibility = view2.getImportantForAccessibility();
            }
            zVarI.f1697p = importantForAccessibility;
            RecyclerView recyclerView = vVar.f1881a;
            if (recyclerView.K()) {
                zVarI.f1698q = 4;
                recyclerView.f1591q0.add(zVarI);
            } else {
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public final void k(View view) {
        if (this.f1753c.remove(view)) {
            v vVar = (v) this.f1751a;
            vVar.getClass();
            RecyclerView.z zVarI = RecyclerView.I(view);
            if (zVarI != null) {
                int i5 = zVarI.f1697p;
                RecyclerView recyclerView = vVar.f1881a;
                if (recyclerView.K()) {
                    zVarI.f1698q = i5;
                    recyclerView.f1591q0.add(zVarI);
                } else {
                    WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                    zVarI.f1684a.setImportantForAccessibility(i5);
                }
                zVarI.f1697p = 0;
            }
        }
    }

    public final void c(int i5) {
        RecyclerView.z zVarI;
        int iF = f(i5);
        this.f1752b.f(iF);
        v vVar = (v) this.f1751a;
        View childAt = vVar.f1881a.getChildAt(iF);
        RecyclerView recyclerView = vVar.f1881a;
        if (childAt != null && (zVarI = RecyclerView.I(childAt)) != null) {
            if (zVarI.k() && !zVarI.o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + zVarI + recyclerView.y());
            }
            zVarI.b(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i5) {
        return ((v) this.f1751a).f1881a.getChildAt(f(i5));
    }
}
