package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LinearLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public final a A;
    public final b B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f1526q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f1527r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1528s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f1534z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f1535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1539e;

        public a() {
            c();
        }

        public final void c() {
            this.f1536b = -1;
            this.f1537c = Integer.MIN_VALUE;
            this.f1538d = false;
            this.f1539e = false;
        }

        public final String toString() {
            return "AnchorInfo{mPosition=" + this.f1536b + ", mCoordinate=" + this.f1537c + ", mLayoutFromEnd=" + this.f1538d + ", mValid=" + this.f1539e + '}';
        }

        public final void a(View view, int i5) {
            if (this.f1538d) {
                int iB = this.f1535a.b(view);
                s sVar = this.f1535a;
                this.f1537c = (Integer.MIN_VALUE == sVar.f1876b ? 0 : sVar.l() - sVar.f1876b) + iB;
            } else {
                this.f1537c = this.f1535a.e(view);
            }
            this.f1536b = i5;
        }

        public final void b(View view, int i5) {
            int iMin;
            s sVar = this.f1535a;
            int iL = Integer.MIN_VALUE == sVar.f1876b ? 0 : sVar.l() - sVar.f1876b;
            if (iL >= 0) {
                a(view, i5);
                return;
            }
            this.f1536b = i5;
            if (this.f1538d) {
                int iG = (this.f1535a.g() - iL) - this.f1535a.b(view);
                this.f1537c = this.f1535a.g() - iG;
                if (iG <= 0) {
                    return;
                }
                int iC = this.f1537c - this.f1535a.c(view);
                int iK = this.f1535a.k();
                int iMin2 = iC - (Math.min(this.f1535a.e(view) - iK, 0) + iK);
                if (iMin2 >= 0) {
                    return;
                } else {
                    iMin = Math.min(iG, -iMin2) + this.f1537c;
                }
            } else {
                int iE = this.f1535a.e(view);
                int iK2 = iE - this.f1535a.k();
                this.f1537c = iE;
                if (iK2 <= 0) {
                    return;
                }
                int iG2 = (this.f1535a.g() - Math.min(0, (this.f1535a.g() - iL) - this.f1535a.b(view))) - (this.f1535a.c(view) + iE);
                if (iG2 >= 0) {
                    return;
                } else {
                    iMin = this.f1537c - Math.min(iK2, -iG2);
                }
            }
            this.f1537c = iMin;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1543d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1548e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1549g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1552j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f1554l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1544a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1550h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1551i = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<RecyclerView.z> f1553k = null;

        public final void a(View view) {
            int iA;
            int size = this.f1553k.size();
            View view2 = null;
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < size; i6++) {
                View view3 = this.f1553k.get(i6).f1684a;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.c() && (iA = (mVar.a() - this.f1547d) * this.f1548e) >= 0 && iA < i5) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    } else {
                        i5 = iA;
                    }
                }
            }
            this.f1547d = view2 == null ? -1 : ((RecyclerView.m) view2.getLayoutParams()).a();
        }

        public final View b(RecyclerView.r rVar) {
            List<RecyclerView.z> list = this.f1553k;
            if (list == null) {
                View view = rVar.i(Long.MAX_VALUE, this.f1547d).f1684a;
                this.f1547d += this.f1548e;
                return view;
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                View view2 = this.f1553k.get(i5).f1684a;
                RecyclerView.m mVar = (RecyclerView.m) view2.getLayoutParams();
                if (!mVar.c() && this.f1547d == mVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1555a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1557d;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i5) {
                return new d[i5];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f1555a = parcel.readInt();
            this.f1556c = parcel.readInt();
            this.f1557d = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f1555a = dVar.f1555a;
            this.f1556c = dVar.f1556c;
            this.f1557d = dVar.f1557d;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f1555a);
            parcel.writeInt(this.f1556c);
            parcel.writeInt(this.f1557d ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i5) {
        this.f1525p = 1;
        this.t = false;
        this.f1529u = false;
        this.f1530v = false;
        this.f1531w = true;
        this.f1532x = -1;
        this.f1533y = Integer.MIN_VALUE;
        this.f1534z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        V0(i5);
        c(null);
        if (this.t) {
            this.t = false;
            g0();
        }
    }

    public final int A0(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 17 ? i5 != 33 ? i5 != 66 ? (i5 == 130 && this.f1525p == 1) ? 1 : Integer.MIN_VALUE : this.f1525p == 0 ? 1 : Integer.MIN_VALUE : this.f1525p == 1 ? -1 : Integer.MIN_VALUE : this.f1525p == 0 ? -1 : Integer.MIN_VALUE : (this.f1525p != 1 && O0()) ? -1 : 1 : (this.f1525p != 1 && O0()) ? 1 : -1;
    }

    public final View D0(boolean z5) {
        int iV;
        int iV2;
        if (this.f1529u) {
            iV2 = v();
            iV = 0;
        } else {
            iV = v() - 1;
            iV2 = -1;
        }
        return I0(iV, iV2, z5);
    }

    public final View E0(boolean z5) {
        int iV;
        int iV2;
        if (this.f1529u) {
            iV = -1;
            iV2 = v() - 1;
        } else {
            iV = v();
            iV2 = 0;
        }
        return I0(iV2, iV, z5);
    }

    public final int F0() {
        View viewI0 = I0(0, v(), false);
        if (viewI0 == null) {
            return -1;
        }
        return RecyclerView.l.D(viewI0);
    }

    public final int G0() {
        View viewI0 = I0(v() - 1, -1, false);
        if (viewI0 == null) {
            return -1;
        }
        return RecyclerView.l.D(viewI0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean H() {
        return true;
    }

    public final View H0(int i5, int i6) {
        int i7;
        int i8;
        B0();
        if ((i6 > i5 ? (byte) 1 : i6 < i5 ? (byte) -1 : (byte) 0) == 0) {
            return u(i5);
        }
        if (this.f1527r.e(u(i5)) < this.f1527r.k()) {
            i7 = 16644;
            i8 = 16388;
        } else {
            i7 = 4161;
            i8 = 4097;
        }
        return (this.f1525p == 0 ? this.f1615c : this.f1616d).a(i5, i6, i7, i8);
    }

    public final View I0(int i5, int i6, boolean z5) {
        B0();
        return (this.f1525p == 0 ? this.f1615c : this.f1616d).a(i5, i6, z5 ? 24579 : 320, 320);
    }

    public View J0(RecyclerView.r rVar, RecyclerView.w wVar, int i5, int i6, int i7) {
        B0();
        int iK = this.f1527r.k();
        int iG = this.f1527r.g();
        int i8 = i6 > i5 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i5 != i6) {
            View viewU = u(i5);
            int iD = RecyclerView.l.D(viewU);
            if (iD >= 0 && iD < i7) {
                if (((RecyclerView.m) viewU.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1527r.e(viewU) < iG && this.f1527r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i5 += i8;
        }
        return view != null ? view : view2;
    }

    public final int K0(int i5, RecyclerView.r rVar, RecyclerView.w wVar, boolean z5) {
        int iG;
        int iG2 = this.f1527r.g() - i5;
        if (iG2 <= 0) {
            return 0;
        }
        int i6 = -U0(-iG2, rVar, wVar);
        int i7 = i5 + i6;
        if (!z5 || (iG = this.f1527r.g() - i7) <= 0) {
            return i6;
        }
        this.f1527r.o(iG);
        return iG + i6;
    }

    public final int L0(int i5, RecyclerView.r rVar, RecyclerView.w wVar, boolean z5) {
        int iK;
        int iK2 = i5 - this.f1527r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i6 = -U0(iK2, rVar, wVar);
        int i7 = i5 + i6;
        if (!z5 || (iK = i7 - this.f1527r.k()) <= 0) {
            return i6;
        }
        this.f1527r.o(-iK);
        return i6 - iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void M(RecyclerView recyclerView) {
    }

    public final View M0() {
        return u(this.f1529u ? 0 : v() - 1);
    }

    public final View N0() {
        return u(this.f1529u ? v() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void O(AccessibilityEvent accessibilityEvent) {
        super.O(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(F0());
            accessibilityEvent.setToIndex(G0());
        }
    }

    public void Q0(RecyclerView.r rVar, RecyclerView.w wVar, a aVar, int i5) {
    }

    public final void S0(RecyclerView.r rVar, int i5, int i6) {
        if (i5 == i6) {
            return;
        }
        if (i6 <= i5) {
            while (i5 > i6) {
                View viewU = u(i5);
                e0(i5);
                rVar.f(viewU);
                i5--;
            }
            return;
        }
        while (true) {
            i6--;
            if (i6 < i5) {
                return;
            }
            View viewU2 = u(i6);
            e0(i6);
            rVar.f(viewU2);
        }
    }

    public final void T0() {
        this.f1529u = (this.f1525p == 1 || !O0()) ? this.t : !this.t;
    }

    public final int U0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (v() == 0 || i5 == 0) {
            return 0;
        }
        B0();
        this.f1526q.f1544a = true;
        int i6 = i5 > 0 ? 1 : -1;
        int iAbs = Math.abs(i5);
        X0(i6, iAbs, true, wVar);
        c cVar = this.f1526q;
        int iC0 = C0(rVar, cVar, wVar, false) + cVar.f1549g;
        if (iC0 < 0) {
            return 0;
        }
        if (iAbs > iC0) {
            i5 = i6 * iC0;
        }
        this.f1527r.o(-i5);
        this.f1526q.f1552j = i5;
        return i5;
    }

    public void W0(boolean z5) {
        c(null);
        if (this.f1530v == z5) {
            return;
        }
        this.f1530v = z5;
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void X(RecyclerView.w wVar) {
        this.f1534z = null;
        this.f1532x = -1;
        this.f1533y = Integer.MIN_VALUE;
        this.A.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Y(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f1534z = (d) parcelable;
            g0();
        }
    }

    public final void Y0(int i5, int i6) {
        this.f1526q.f1546c = this.f1527r.g() - i6;
        c cVar = this.f1526q;
        cVar.f1548e = this.f1529u ? -1 : 1;
        cVar.f1547d = i5;
        cVar.f = 1;
        cVar.f1545b = i6;
        cVar.f1549g = Integer.MIN_VALUE;
    }

    public final void Z0(int i5, int i6) {
        this.f1526q.f1546c = i6 - this.f1527r.k();
        c cVar = this.f1526q;
        cVar.f1547d = i5;
        cVar.f1548e = this.f1529u ? 1 : -1;
        cVar.f = -1;
        cVar.f1545b = i6;
        cVar.f1549g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public final PointF a(int i5) {
        if (v() == 0) {
            return null;
        }
        int i6 = (i5 < RecyclerView.l.D(u(0))) != this.f1529u ? -1 : 1;
        return this.f1525p == 0 ? new PointF(i6, 0.0f) : new PointF(0.0f, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void c(String str) {
        if (this.f1534z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean d() {
        return this.f1525p == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean e() {
        return this.f1525p == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void h(int i5, int i6, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        if (this.f1525p != 0) {
            i5 = i6;
        }
        if (v() == 0 || i5 == 0) {
            return;
        }
        B0();
        X0(i5 > 0 ? 1 : -1, Math.abs(i5), true, wVar);
        w0(wVar, this.f1526q, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int h0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1525p == 1) {
            return 0;
        }
        return U0(i5, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int j0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1525p == 0) {
            return 0;
        }
        return U0(i5, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int m(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final View q(int i5) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iD = i5 - RecyclerView.l.D(u(0));
        if (iD >= 0 && iD < iV) {
            View viewU = u(iD);
            if (RecyclerView.l.D(viewU) == i5) {
                return viewU;
            }
        }
        return super.q(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m r() {
        return new RecyclerView.m(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean u0() {
        return this.f1534z == null && this.f1528s == this.f1530v;
    }

    public void w0(RecyclerView.w wVar, c cVar, RecyclerView.l.c cVar2) {
        int i5 = cVar.f1547d;
        if (i5 < 0 || i5 >= wVar.b()) {
            return;
        }
        ((m.b) cVar2).a(i5, Math.max(0, cVar.f1549g));
    }

    public final int x0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1527r;
        boolean z5 = !this.f1531w;
        return y.a(wVar, sVar, E0(z5), D0(z5), this, this.f1531w);
    }

    public final int y0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1527r;
        boolean z5 = !this.f1531w;
        return y.b(wVar, sVar, E0(z5), D0(z5), this, this.f1531w, this.f1529u);
    }

    public final int z0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        B0();
        s sVar = this.f1527r;
        boolean z5 = !this.f1531w;
        return y.c(wVar, sVar, E0(z5), D0(z5), this, this.f1531w);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f1525p = 1;
        this.t = false;
        this.f1529u = false;
        this.f1530v = false;
        this.f1531w = true;
        this.f1532x = -1;
        this.f1533y = Integer.MIN_VALUE;
        this.f1534z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.l.d dVarE = RecyclerView.l.E(context, attributeSet, i5, i6);
        V0(dVarE.f1628a);
        boolean z5 = dVarE.f1630c;
        c(null);
        if (z5 != this.t) {
            this.t = z5;
            g0();
        }
        W0(dVarE.f1631d);
    }

    public final void B0() {
        if (this.f1526q == null) {
            this.f1526q = new c();
        }
    }

    public final int C0(RecyclerView.r rVar, c cVar, RecyclerView.w wVar, boolean z5) {
        int i5 = cVar.f1546c;
        int i6 = cVar.f1549g;
        if (i6 != Integer.MIN_VALUE) {
            if (i5 < 0) {
                cVar.f1549g = i6 + i5;
            }
            R0(rVar, cVar);
        }
        int i7 = cVar.f1546c + cVar.f1550h;
        while (true) {
            if (!cVar.f1554l && i7 <= 0) {
                break;
            }
            int i8 = cVar.f1547d;
            if (!(i8 >= 0 && i8 < wVar.b())) {
                break;
            }
            b bVar = this.B;
            bVar.f1540a = 0;
            bVar.f1541b = false;
            bVar.f1542c = false;
            bVar.f1543d = false;
            P0(rVar, wVar, cVar, bVar);
            if (!bVar.f1541b) {
                int i9 = cVar.f1545b;
                int i10 = bVar.f1540a;
                cVar.f1545b = (cVar.f * i10) + i9;
                if (!bVar.f1542c || cVar.f1553k != null || !wVar.f1669g) {
                    cVar.f1546c -= i10;
                    i7 -= i10;
                }
                int i11 = cVar.f1549g;
                if (i11 != Integer.MIN_VALUE) {
                    int i12 = i11 + i10;
                    cVar.f1549g = i12;
                    int i13 = cVar.f1546c;
                    if (i13 < 0) {
                        cVar.f1549g = i12 + i13;
                    }
                    R0(rVar, cVar);
                }
                if (z5 && bVar.f1543d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i5 - cVar.f1546c;
    }

    public final boolean O0() {
        RecyclerView recyclerView = this.f1614b;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public final void R0(RecyclerView.r rVar, c cVar) {
        if (!cVar.f1544a || cVar.f1554l) {
            return;
        }
        int i5 = cVar.f1549g;
        int i6 = cVar.f1551i;
        if (cVar.f == -1) {
            int iV = v();
            if (i5 < 0) {
                return;
            }
            int iF = (this.f1527r.f() - i5) + i6;
            if (this.f1529u) {
                for (int i7 = 0; i7 < iV; i7++) {
                    View viewU = u(i7);
                    if (this.f1527r.e(viewU) < iF || this.f1527r.n(viewU) < iF) {
                        S0(rVar, 0, i7);
                        return;
                    }
                }
                return;
            }
            int i8 = iV - 1;
            for (int i9 = i8; i9 >= 0; i9--) {
                View viewU2 = u(i9);
                if (this.f1527r.e(viewU2) < iF || this.f1527r.n(viewU2) < iF) {
                    S0(rVar, i8, i9);
                    return;
                }
            }
            return;
        }
        if (i5 < 0) {
            return;
        }
        int i10 = i5 - i6;
        int iV2 = v();
        if (!this.f1529u) {
            for (int i11 = 0; i11 < iV2; i11++) {
                View viewU3 = u(i11);
                if (this.f1527r.b(viewU3) > i10 || this.f1527r.m(viewU3) > i10) {
                    S0(rVar, 0, i11);
                    return;
                }
            }
            return;
        }
        int i12 = iV2 - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            View viewU4 = u(i13);
            if (this.f1527r.b(viewU4) > i10 || this.f1527r.m(viewU4) > i10) {
                S0(rVar, i12, i13);
                return;
            }
        }
    }

    public final void V0(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException(androidx.activity.b.i("invalid orientation:", i5));
        }
        c(null);
        if (i5 != this.f1525p || this.f1527r == null) {
            s sVarA = s.a(this, i5);
            this.f1527r = sVarA;
            this.A.f1535a = sVarA;
            this.f1525p = i5;
            g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v40 */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void W(RecyclerView.r rVar, RecyclerView.w wVar) {
        View focusedChild;
        boolean z5;
        boolean z6;
        View focusedChild2;
        int i5;
        int iK;
        int i6;
        int iG;
        int i7;
        int iE;
        int i8;
        int i9;
        int i10;
        ?? r22;
        List<RecyclerView.z> list;
        int i11;
        int i12;
        int iK0;
        int i13;
        View viewQ;
        int iE2;
        int iG2;
        if (!(this.f1534z == null && this.f1532x == -1) && wVar.b() == 0) {
            b0(rVar);
            return;
        }
        d dVar = this.f1534z;
        if (dVar != null) {
            int i14 = dVar.f1555a;
            if (i14 >= 0) {
                this.f1532x = i14;
            }
        }
        B0();
        this.f1526q.f1544a = false;
        T0();
        RecyclerView recyclerView = this.f1614b;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f1613a.j(focusedChild)) {
            focusedChild = null;
        }
        a aVar = this.A;
        if (!aVar.f1539e || this.f1532x != -1 || this.f1534z != null) {
            aVar.c();
            aVar.f1538d = this.f1529u ^ this.f1530v;
            if (wVar.f1669g || (i5 = this.f1532x) == -1) {
                z5 = false;
                if (!z5) {
                    if (v() != 0) {
                        RecyclerView recyclerView2 = this.f1614b;
                        if (recyclerView2 == null || (focusedChild2 = recyclerView2.getFocusedChild()) == null || this.f1613a.j(focusedChild2)) {
                            focusedChild2 = null;
                        }
                        if (focusedChild2 != null) {
                            RecyclerView.m mVar = (RecyclerView.m) focusedChild2.getLayoutParams();
                            if (!mVar.c() && mVar.a() >= 0 && mVar.a() < wVar.b()) {
                                aVar.b(focusedChild2, RecyclerView.l.D(focusedChild2));
                            } else {
                                if (this.f1528s == this.f1530v) {
                                    View viewJ0 = aVar.f1538d ? this.f1529u ? J0(rVar, wVar, 0, v(), wVar.b()) : J0(rVar, wVar, v() - 1, -1, wVar.b()) : this.f1529u ? J0(rVar, wVar, v() - 1, -1, wVar.b()) : J0(rVar, wVar, 0, v(), wVar.b());
                                    if (viewJ0 != null) {
                                        aVar.a(viewJ0, RecyclerView.l.D(viewJ0));
                                        if (!wVar.f1669g && u0()) {
                                            if (this.f1527r.e(viewJ0) >= this.f1527r.g() || this.f1527r.b(viewJ0) < this.f1527r.k()) {
                                                aVar.f1537c = aVar.f1538d ? this.f1527r.g() : this.f1527r.k();
                                            }
                                        }
                                    }
                                }
                                z6 = false;
                                if (!z6) {
                                    aVar.f1537c = aVar.f1538d ? aVar.f1535a.g() : aVar.f1535a.k();
                                    aVar.f1536b = this.f1530v ? wVar.b() - 1 : 0;
                                }
                            }
                            z6 = true;
                            if (!z6) {
                            }
                        }
                    } else {
                        z6 = false;
                        if (!z6) {
                        }
                    }
                }
                aVar.f1539e = true;
            } else if (i5 < 0 || i5 >= wVar.b()) {
                this.f1532x = -1;
                this.f1533y = Integer.MIN_VALUE;
                z5 = false;
                if (!z5) {
                }
                aVar.f1539e = true;
            } else {
                int i15 = this.f1532x;
                aVar.f1536b = i15;
                d dVar2 = this.f1534z;
                if (dVar2 != null) {
                    if (dVar2.f1555a >= 0) {
                        boolean z7 = dVar2.f1557d;
                        aVar.f1538d = z7;
                        if (z7) {
                            iG = this.f1527r.g();
                            i7 = this.f1534z.f1556c;
                            i8 = iG - i7;
                        } else {
                            iK = this.f1527r.k();
                            i6 = this.f1534z.f1556c;
                            i8 = iK + i6;
                        }
                    }
                    aVar.f1537c = i8;
                    z5 = true;
                    if (!z5) {
                    }
                    aVar.f1539e = true;
                } else if (this.f1533y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i15);
                    if (viewQ2 != null) {
                        if (this.f1527r.c(viewQ2) <= this.f1527r.l()) {
                            if (this.f1527r.e(viewQ2) - this.f1527r.k() < 0) {
                                aVar.f1537c = this.f1527r.k();
                                aVar.f1538d = false;
                            } else if (this.f1527r.g() - this.f1527r.b(viewQ2) < 0) {
                                aVar.f1537c = this.f1527r.g();
                                aVar.f1538d = true;
                            } else {
                                if (aVar.f1538d) {
                                    int iB = this.f1527r.b(viewQ2);
                                    s sVar = this.f1527r;
                                    iE = (Integer.MIN_VALUE == sVar.f1876b ? 0 : sVar.l() - sVar.f1876b) + iB;
                                } else {
                                    iE = this.f1527r.e(viewQ2);
                                }
                                aVar.f1537c = iE;
                            }
                        }
                        z5 = true;
                        if (!z5) {
                        }
                        aVar.f1539e = true;
                    } else if (v() > 0) {
                        aVar.f1538d = (this.f1532x < RecyclerView.l.D(u(0))) == this.f1529u;
                    }
                    aVar.f1537c = aVar.f1538d ? aVar.f1535a.g() : aVar.f1535a.k();
                    z5 = true;
                    if (!z5) {
                    }
                    aVar.f1539e = true;
                } else {
                    boolean z8 = this.f1529u;
                    aVar.f1538d = z8;
                    if (z8) {
                        iG = this.f1527r.g();
                        i7 = this.f1533y;
                        i8 = iG - i7;
                        aVar.f1537c = i8;
                        z5 = true;
                        if (!z5) {
                        }
                        aVar.f1539e = true;
                    } else {
                        iK = this.f1527r.k();
                        i6 = this.f1533y;
                        i8 = iK + i6;
                        aVar.f1537c = i8;
                        z5 = true;
                        if (!z5) {
                        }
                        aVar.f1539e = true;
                    }
                }
            }
        } else if (focusedChild != null && (this.f1527r.e(focusedChild) >= this.f1527r.g() || this.f1527r.b(focusedChild) <= this.f1527r.k())) {
            aVar.b(focusedChild, RecyclerView.l.D(focusedChild));
        }
        c cVar = this.f1526q;
        cVar.f = cVar.f1552j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        v0(wVar, iArr);
        int iK2 = this.f1527r.k() + Math.max(0, iArr[0]);
        int iH = this.f1527r.h() + Math.max(0, iArr[1]);
        if (wVar.f1669g && (i13 = this.f1532x) != -1 && this.f1533y != Integer.MIN_VALUE && (viewQ = q(i13)) != null) {
            if (this.f1529u) {
                iG2 = this.f1527r.g() - this.f1527r.b(viewQ);
                iE2 = this.f1533y;
            } else {
                iE2 = this.f1527r.e(viewQ) - this.f1527r.k();
                iG2 = this.f1533y;
            }
            int i16 = iG2 - iE2;
            if (i16 > 0) {
                iK2 += i16;
            } else {
                iH -= i16;
            }
        }
        Q0(rVar, wVar, aVar, (!aVar.f1538d ? this.f1529u : !this.f1529u) ? 1 : -1);
        p(rVar);
        this.f1526q.f1554l = this.f1527r.i() == 0 && this.f1527r.f() == 0;
        this.f1526q.getClass();
        this.f1526q.f1551i = 0;
        if (aVar.f1538d) {
            Z0(aVar.f1536b, aVar.f1537c);
            c cVar2 = this.f1526q;
            cVar2.f1550h = iK2;
            C0(rVar, cVar2, wVar, false);
            c cVar3 = this.f1526q;
            i10 = cVar3.f1545b;
            int i17 = cVar3.f1547d;
            int i18 = cVar3.f1546c;
            if (i18 > 0) {
                iH += i18;
            }
            Y0(aVar.f1536b, aVar.f1537c);
            c cVar4 = this.f1526q;
            cVar4.f1550h = iH;
            cVar4.f1547d += cVar4.f1548e;
            C0(rVar, cVar4, wVar, false);
            c cVar5 = this.f1526q;
            i9 = cVar5.f1545b;
            int i19 = cVar5.f1546c;
            if (i19 > 0) {
                Z0(i17, i10);
                c cVar6 = this.f1526q;
                cVar6.f1550h = i19;
                C0(rVar, cVar6, wVar, false);
                i10 = this.f1526q.f1545b;
            }
        } else {
            Y0(aVar.f1536b, aVar.f1537c);
            c cVar7 = this.f1526q;
            cVar7.f1550h = iH;
            C0(rVar, cVar7, wVar, false);
            c cVar8 = this.f1526q;
            i9 = cVar8.f1545b;
            int i20 = cVar8.f1547d;
            int i21 = cVar8.f1546c;
            if (i21 > 0) {
                iK2 += i21;
            }
            Z0(aVar.f1536b, aVar.f1537c);
            c cVar9 = this.f1526q;
            cVar9.f1550h = iK2;
            cVar9.f1547d += cVar9.f1548e;
            C0(rVar, cVar9, wVar, false);
            c cVar10 = this.f1526q;
            i10 = cVar10.f1545b;
            int i22 = cVar10.f1546c;
            if (i22 > 0) {
                Y0(i20, i9);
                c cVar11 = this.f1526q;
                cVar11.f1550h = i22;
                C0(rVar, cVar11, wVar, false);
                i9 = this.f1526q.f1545b;
            }
        }
        if (v() > 0) {
            if (this.f1529u ^ this.f1530v) {
                int iK02 = K0(i9, rVar, wVar, true);
                i11 = i10 + iK02;
                i12 = i9 + iK02;
                iK0 = L0(i11, rVar, wVar, false);
            } else {
                int iL0 = L0(i10, rVar, wVar, true);
                i11 = i10 + iL0;
                i12 = i9 + iL0;
                iK0 = K0(i12, rVar, wVar, false);
            }
            i10 = i11 + iK0;
            i9 = i12 + iK0;
        }
        if (wVar.f1673k && v() != 0 && !wVar.f1669g && u0()) {
            List<RecyclerView.z> list2 = rVar.f1645d;
            int size = list2.size();
            int iD = RecyclerView.l.D(u(0));
            int i23 = 0;
            int i24 = 0;
            for (int i25 = 0; i25 < size; i25++) {
                RecyclerView.z zVar = list2.get(i25);
                if (!zVar.i()) {
                    byte b6 = (zVar.c() < iD) != this.f1529u ? (byte) -1 : (byte) 1;
                    int iC = this.f1527r.c(zVar.f1684a);
                    if (b6 == -1) {
                        i23 += iC;
                    } else {
                        i24 += iC;
                    }
                }
            }
            this.f1526q.f1553k = list2;
            if (i23 > 0) {
                Z0(RecyclerView.l.D(N0()), i10);
                c cVar12 = this.f1526q;
                cVar12.f1550h = i23;
                r22 = 0;
                cVar12.f1546c = 0;
                cVar12.a(null);
                C0(rVar, this.f1526q, wVar, false);
            } else {
                r22 = 0;
            }
            if (i24 > 0) {
                Y0(RecyclerView.l.D(M0()), i9);
                c cVar13 = this.f1526q;
                cVar13.f1550h = i24;
                cVar13.f1546c = r22;
                list = null;
                cVar13.a(null);
                C0(rVar, this.f1526q, wVar, r22);
            } else {
                list = null;
            }
            this.f1526q.f1553k = list;
        }
        if (wVar.f1669g) {
            aVar.c();
        } else {
            s sVar2 = this.f1527r;
            sVar2.f1876b = sVar2.l();
        }
        this.f1528s = this.f1530v;
    }

    public final void X0(int i5, int i6, boolean z5, RecyclerView.w wVar) {
        int iK;
        this.f1526q.f1554l = this.f1527r.i() == 0 && this.f1527r.f() == 0;
        this.f1526q.f = i5;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        v0(wVar, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z6 = i5 == 1;
        c cVar = this.f1526q;
        int i7 = z6 ? iMax2 : iMax;
        cVar.f1550h = i7;
        if (!z6) {
            iMax = iMax2;
        }
        cVar.f1551i = iMax;
        if (z6) {
            cVar.f1550h = this.f1527r.h() + i7;
            View viewM0 = M0();
            c cVar2 = this.f1526q;
            cVar2.f1548e = this.f1529u ? -1 : 1;
            int iD = RecyclerView.l.D(viewM0);
            c cVar3 = this.f1526q;
            cVar2.f1547d = iD + cVar3.f1548e;
            cVar3.f1545b = this.f1527r.b(viewM0);
            iK = this.f1527r.b(viewM0) - this.f1527r.g();
        } else {
            View viewN0 = N0();
            c cVar4 = this.f1526q;
            cVar4.f1550h = this.f1527r.k() + cVar4.f1550h;
            c cVar5 = this.f1526q;
            cVar5.f1548e = this.f1529u ? 1 : -1;
            int iD2 = RecyclerView.l.D(viewN0);
            c cVar6 = this.f1526q;
            cVar5.f1547d = iD2 + cVar6.f1548e;
            cVar6.f1545b = this.f1527r.e(viewN0);
            iK = (-this.f1527r.e(viewN0)) + this.f1527r.k();
        }
        c cVar7 = this.f1526q;
        cVar7.f1546c = i6;
        if (z5) {
            cVar7.f1546c = i6 - iK;
        }
        cVar7.f1549g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final Parcelable Z() {
        d dVar = this.f1534z;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (v() > 0) {
            B0();
            boolean z5 = this.f1528s ^ this.f1529u;
            dVar2.f1557d = z5;
            if (z5) {
                View viewM0 = M0();
                dVar2.f1556c = this.f1527r.g() - this.f1527r.b(viewM0);
                dVar2.f1555a = RecyclerView.l.D(viewM0);
            } else {
                View viewN0 = N0();
                dVar2.f1555a = RecyclerView.l.D(viewN0);
                dVar2.f1556c = this.f1527r.e(viewN0) - this.f1527r.k();
            }
        } else {
            dVar2.f1555a = -1;
        }
        return dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i5, RecyclerView.l.c cVar) {
        boolean z5;
        int i6;
        d dVar = this.f1534z;
        if (dVar == null) {
            T0();
            z5 = this.f1529u;
            i6 = this.f1532x;
            if (i6 == -1) {
                i6 = z5 ? i5 - 1 : 0;
            }
        } else {
            i6 = dVar.f1555a;
            if (i6 >= 0) {
                z5 = dVar.f1557d;
            }
        }
        int i7 = z5 ? -1 : 1;
        for (int i8 = 0; i8 < this.C && i6 >= 0 && i6 < i5; i8++) {
            ((m.b) cVar).a(i6, 0);
            i6 += i7;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void i0(int i5) {
        this.f1532x = i5;
        this.f1533y = Integer.MIN_VALUE;
        d dVar = this.f1534z;
        if (dVar != null) {
            dVar.f1555a = -1;
        }
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean q0() {
        boolean z5;
        if (this.f1624m == 1073741824 || this.f1623l == 1073741824) {
            return false;
        }
        int iV = v();
        int i5 = 0;
        while (true) {
            if (i5 >= iV) {
                z5 = false;
                break;
            }
            ViewGroup.LayoutParams layoutParams = u(i5).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                z5 = true;
                break;
            }
            i5++;
        }
        return z5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void s0(RecyclerView recyclerView, int i5) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1651a = i5;
        t0(oVar);
    }

    public void v0(RecyclerView.w wVar, int[] iArr) {
        int i5;
        int iL = wVar.f1664a != -1 ? this.f1527r.l() : 0;
        if (this.f1526q.f == -1) {
            i5 = 0;
        } else {
            i5 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View N(View view, int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        int iA0;
        View viewH0;
        View viewM0;
        T0();
        if (v() == 0 || (iA0 = A0(i5)) == Integer.MIN_VALUE) {
            return null;
        }
        B0();
        X0(iA0, (int) (this.f1527r.l() * 0.33333334f), false, wVar);
        c cVar = this.f1526q;
        cVar.f1549g = Integer.MIN_VALUE;
        cVar.f1544a = false;
        C0(rVar, cVar, wVar, true);
        if (iA0 == -1) {
            if (this.f1529u) {
                viewH0 = H0(v() - 1, -1);
            } else {
                viewH0 = H0(0, v());
            }
        } else if (this.f1529u) {
            viewH0 = H0(0, v());
        } else {
            viewH0 = H0(v() - 1, -1);
        }
        if (iA0 == -1) {
            viewM0 = N0();
        } else {
            viewM0 = M0();
        }
        if (viewM0.hasFocusable()) {
            if (viewH0 == null) {
                return null;
            }
            return viewM0;
        }
        return viewH0;
    }

    public void P0(RecyclerView.r rVar, RecyclerView.w wVar, c cVar, b bVar) {
        boolean z5;
        int iD;
        int i5;
        int i6;
        int iD2;
        int iA;
        int i7;
        boolean z6;
        View viewB = cVar.b(rVar);
        if (viewB == null) {
            bVar.f1541b = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) viewB.getLayoutParams();
        if (cVar.f1553k == null) {
            boolean z7 = this.f1529u;
            if (cVar.f == -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z7 == z6) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            boolean z8 = this.f1529u;
            if (cVar.f == -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z8 == z5) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        RecyclerView.m mVar2 = (RecyclerView.m) viewB.getLayoutParams();
        Rect rectJ = this.f1614b.J(viewB);
        int i8 = rectJ.left + rectJ.right + 0;
        int i9 = rectJ.top + rectJ.bottom + 0;
        int iW = RecyclerView.l.w(d(), this.f1625n, this.f1623l, B() + A() + ((ViewGroup.MarginLayoutParams) mVar2).leftMargin + ((ViewGroup.MarginLayoutParams) mVar2).rightMargin + i8, ((ViewGroup.MarginLayoutParams) mVar2).width);
        int iW2 = RecyclerView.l.w(e(), this.o, this.f1624m, z() + C() + ((ViewGroup.MarginLayoutParams) mVar2).topMargin + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) mVar2).height);
        if (p0(viewB, iW, iW2, mVar2)) {
            viewB.measure(iW, iW2);
        }
        bVar.f1540a = this.f1527r.c(viewB);
        if (this.f1525p == 1) {
            if (O0()) {
                iD2 = this.f1625n - B();
                iA = iD2 - this.f1527r.d(viewB);
            } else {
                iA = A();
                iD2 = this.f1527r.d(viewB) + iA;
            }
            int i10 = cVar.f;
            i6 = cVar.f1545b;
            if (i10 == -1) {
                i7 = iA;
                iD = i6;
                i6 -= bVar.f1540a;
            } else {
                i7 = iA;
                iD = bVar.f1540a + i6;
            }
            i5 = i7;
        } else {
            int iC = C();
            iD = this.f1527r.d(viewB) + iC;
            int i11 = cVar.f;
            int i12 = cVar.f1545b;
            if (i11 == -1) {
                i5 = i12 - bVar.f1540a;
                iD2 = i12;
                i6 = iC;
            } else {
                int i13 = bVar.f1540a + i12;
                i5 = i12;
                i6 = iC;
                iD2 = i13;
            }
        }
        RecyclerView.l.J(viewB, i5, i6, iD2, iD);
        if (mVar.c() || mVar.b()) {
            bVar.f1542c = true;
        }
        bVar.f1543d = viewB.hasFocusable();
    }
}
