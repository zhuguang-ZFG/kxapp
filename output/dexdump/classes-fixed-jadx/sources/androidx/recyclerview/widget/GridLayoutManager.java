package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import h0.d;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final a K;
    public final Rect L;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1522e;
        public int f;

        public b(int i5, int i6) {
            super(i5, i6);
            this.f1522e = -1;
            this.f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1522e = -1;
            this.f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1522e = -1;
            this.f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1522e = -1;
            this.f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f1523a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f1524b = new SparseIntArray();

        public static int a(int i5, int i6) {
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i7++;
                if (i7 == i6) {
                    i8++;
                    i7 = 0;
                } else if (i7 > i6) {
                    i8++;
                    i7 = 1;
                }
            }
            return i7 + 1 > i6 ? i8 + 1 : i8;
        }

        public final void b() {
            this.f1523a.clear();
        }
    }

    public GridLayoutManager(int i5) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        g1(i5);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        g1(RecyclerView.l.E(context, attributeSet, i5, i6).f1629b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int F(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1525p == 0) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return c1(wVar.b() - 1, rVar, wVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View J0(RecyclerView.r rVar, RecyclerView.w wVar, int i5, int i6, int i7) {
        B0();
        int iK = this.f1527r.k();
        int iG = this.f1527r.g();
        int i8 = i6 > i5 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i5 != i6) {
            View viewU = u(i5);
            int iD = RecyclerView.l.D(viewU);
            if (iD >= 0 && iD < i7 && d1(iD, rVar, wVar) == 0) {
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void W0(boolean z5) {
        if (z5) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.W0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final void X(RecyclerView.w wVar) {
        super.X(wVar);
        this.E = false;
    }

    public final int b1(int i5, int i6) {
        if (this.f1525p != 1 || !O0()) {
            int[] iArr = this.G;
            return iArr[i6 + i5] - iArr[i5];
        }
        int[] iArr2 = this.G;
        int i7 = this.F;
        return iArr2[i7 - i5] - iArr2[(i7 - i5) - i6];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean f(RecyclerView.m mVar) {
        return mVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m r() {
        return this.f1525p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m s(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final boolean u0() {
        return this.f1534z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int x(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1525p == 1) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return c1(wVar.b() - 1, rVar, wVar) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View N(View view, int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        View viewA;
        int iV;
        int iV2;
        int i6;
        View view2;
        View view3;
        int i7;
        boolean z5;
        RecyclerView.r rVar2 = rVar;
        RecyclerView.w wVar2 = wVar;
        RecyclerView recyclerView = this.f1614b;
        View view4 = null;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.f1613a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        b bVar = (b) viewA.getLayoutParams();
        int i8 = bVar.f1522e;
        int i9 = bVar.f + i8;
        if (super.N(view, i5, rVar, wVar) == null) {
            return null;
        }
        if ((A0(i5) == 1) != this.f1529u) {
            iV2 = v() - 1;
            iV = -1;
            i6 = -1;
        } else {
            iV = v();
            iV2 = 0;
            i6 = 1;
        }
        boolean z6 = this.f1525p == 1 && O0();
        int iC1 = c1(iV2, rVar2, wVar2);
        int i10 = iV2;
        int i11 = i6;
        int i12 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i13 = -1;
        View view5 = null;
        while (i10 != iV) {
            int i14 = iV;
            int iC12 = c1(i10, rVar2, wVar2);
            View viewU = u(i10);
            if (viewU == viewA) {
                break;
            }
            if (!viewU.hasFocusable() || iC12 == iC1) {
                b bVar2 = (b) viewU.getLayoutParams();
                int i15 = bVar2.f1522e;
                view2 = viewA;
                int i16 = bVar2.f + i15;
                if (viewU.hasFocusable() && i15 == i8 && i16 == i9) {
                    return viewU;
                }
                if (!(viewU.hasFocusable() && view4 == null) && (viewU.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i16, i9) - Math.max(i15, i8);
                    if (!viewU.hasFocusable()) {
                        if (view4 == null) {
                            i7 = iMin;
                            if (!(this.f1615c.b(viewU) && this.f1616d.b(viewU))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z6 == (i15 > i12)) {
                                        }
                                        if (z5) {
                                            if (viewU.hasFocusable()) {
                                                int i17 = bVar2.f1522e;
                                                iMin = Math.min(i16, i9) - Math.max(i15, i8);
                                                i13 = i17;
                                                view5 = view3;
                                                view4 = viewU;
                                            } else {
                                                int i18 = bVar2.f1522e;
                                                iMin2 = Math.min(i16, i9) - Math.max(i15, i8);
                                                i12 = i18;
                                                iMin = i7;
                                                view5 = viewU;
                                            }
                                        }
                                    }
                                }
                                z5 = true;
                                if (z5) {
                                }
                            }
                            i10 += i11;
                            rVar2 = rVar;
                            wVar2 = wVar;
                            iV = i14;
                            viewA = view2;
                        }
                        z5 = false;
                        if (z5) {
                        }
                        i10 += i11;
                        rVar2 = rVar;
                        wVar2 = wVar;
                        iV = i14;
                        viewA = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                    i7 = iMin;
                    z5 = false;
                    if (z5) {
                    }
                    i10 += i11;
                    rVar2 = rVar;
                    wVar2 = wVar;
                    iV = i14;
                    viewA = view2;
                } else {
                    view3 = view5;
                }
                i7 = iMin;
                z5 = true;
                if (z5) {
                }
                i10 += i11;
                rVar2 = rVar;
                wVar2 = wVar;
                iV = i14;
                viewA = view2;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewA;
                view3 = view5;
                i7 = iMin;
            }
            iMin = i7;
            view5 = view3;
            i10 += i11;
            rVar2 = rVar;
            wVar2 = wVar;
            iV = i14;
            viewA = view2;
        }
        return view4 != null ? view4 : view5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v42 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void P0(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iD;
        int iD2;
        int iC;
        int iD3;
        int i10;
        int i11;
        int iW;
        int iW2;
        ?? r12;
        View viewB;
        int iJ = this.f1527r.j();
        boolean z5 = iJ != 1073741824;
        int i12 = v() > 0 ? this.G[this.F] : 0;
        if (z5) {
            h1();
        }
        boolean z6 = cVar.f1548e == 1;
        int iD1 = this.F;
        if (!z6) {
            iD1 = d1(cVar.f1547d, rVar, wVar) + e1(cVar.f1547d, rVar, wVar);
        }
        int i13 = 0;
        while (i13 < this.F) {
            int i14 = cVar.f1547d;
            if (!(i14 >= 0 && i14 < wVar.b()) || iD1 <= 0) {
                break;
            }
            int i15 = cVar.f1547d;
            int iE1 = e1(i15, rVar, wVar);
            if (iE1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iE1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iD1 -= iE1;
            if (iD1 < 0 || (viewB = cVar.b(rVar)) == null) {
                break;
            }
            this.H[i13] = viewB;
            i13++;
        }
        if (i13 == 0) {
            bVar.f1541b = true;
            return;
        }
        if (z6) {
            i6 = i13;
            i5 = 0;
            i7 = 0;
            i8 = 1;
        } else {
            i5 = i13 - 1;
            i6 = -1;
            i7 = 0;
            i8 = -1;
        }
        while (i5 != i6) {
            View view = this.H[i5];
            b bVar2 = (b) view.getLayoutParams();
            int iE12 = e1(RecyclerView.l.D(view), rVar, wVar);
            bVar2.f = iE12;
            bVar2.f1522e = i7;
            i7 += iE12;
            i5 += i8;
        }
        float f = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.H[i17];
            if (cVar.f1553k != null) {
                r12 = 0;
                r12 = 0;
                if (z6) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z6) {
                r12 = 0;
                b(view2, -1, false);
            } else {
                r12 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f1614b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.J(view2));
            }
            f1(view2, iJ, r12);
            int iC2 = this.f1527r.c(view2);
            if (iC2 > i16) {
                i16 = iC2;
            }
            float fD = (this.f1527r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z5) {
            a1(Math.max(Math.round(f * this.F), i12));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.H[i18];
                f1(view3, 1073741824, true);
                int iC3 = this.f1527r.c(view3);
                if (iC3 > i16) {
                    i16 = iC3;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.H[i19];
            if (this.f1527r.c(view4) != i16) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f1633b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iB1 = b1(bVar3.f1522e, bVar3.f);
                if (this.f1525p == 1) {
                    iW2 = RecyclerView.l.w(false, iB1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar3).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iW = RecyclerView.l.w(false, iB1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) bVar3).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (r0(view4, iW2, iW, (RecyclerView.m) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        bVar.f1540a = i16;
        if (this.f1525p == 1) {
            if (cVar.f == -1) {
                i11 = cVar.f1545b;
                i10 = i11 - i16;
            } else {
                int i22 = cVar.f1545b;
                i10 = i22;
                i11 = i16 + i22;
            }
            iC = i10;
            iD2 = 0;
            iD3 = i11;
            iD = 0;
        } else {
            if (cVar.f == -1) {
                iD = cVar.f1545b;
                i9 = iD - i16;
            } else {
                int i23 = cVar.f1545b;
                i9 = i23;
                iD = i16 + i23;
            }
            iD2 = i9;
            iC = 0;
            iD3 = 0;
        }
        for (int i24 = 0; i24 < i13; i24++) {
            View view5 = this.H[i24];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f1525p != 1) {
                iC = C() + this.G[bVar4.f1522e];
                iD3 = this.f1527r.d(view5) + iC;
            } else if (O0()) {
                iD = A() + this.G[this.F - bVar4.f1522e];
                iD2 = iD - this.f1527r.d(view5);
            } else {
                int iA = A() + this.G[bVar4.f1522e];
                iD2 = iA;
                iD = this.f1527r.d(view5) + iA;
            }
            RecyclerView.l.J(view5, iD2, iC, iD, iD3);
            if (bVar4.c() || bVar4.b()) {
                bVar.f1542c = true;
            }
            bVar.f1543d = view5.hasFocusable() | bVar.f1543d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void R(int i5, int i6) {
        a aVar = this.K;
        aVar.b();
        aVar.f1524b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void S() {
        a aVar = this.K;
        aVar.b();
        aVar.f1524b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void T(int i5, int i6) {
        a aVar = this.K;
        aVar.b();
        aVar.f1524b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void U(int i5, int i6) {
        a aVar = this.K;
        aVar.b();
        aVar.f1524b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void V(int i5, int i6) {
        a aVar = this.K;
        aVar.b();
        aVar.f1524b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final void W(RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z5 = wVar.f1669g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z5) {
            int iV = v();
            for (int i5 = 0; i5 < iV; i5++) {
                b bVar = (b) u(i5).getLayoutParams();
                int iA = bVar.a();
                sparseIntArray2.put(iA, bVar.f);
                sparseIntArray.put(iA, bVar.f1522e);
            }
        }
        super.W(rVar, wVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public final void a1(int i5) {
        int i6;
        int[] iArr = this.G;
        int i7 = this.F;
        if (iArr == null || iArr.length != i7 + 1 || iArr[iArr.length - 1] != i5) {
            iArr = new int[i7 + 1];
        }
        int i8 = 0;
        iArr[0] = 0;
        int i9 = i5 / i7;
        int i10 = i5 % i7;
        int i11 = 0;
        for (int i12 = 1; i12 <= i7; i12++) {
            i8 += i10;
            if (i8 <= 0 || i7 - i8 >= i10) {
                i6 = i9;
            } else {
                i6 = i9 + 1;
                i8 -= i7;
            }
            i11 += i6;
            iArr[i12] = i11;
        }
        this.G = iArr;
    }

    public final int c1(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z5 = wVar.f1669g;
        a aVar = this.K;
        if (!z5) {
            int i6 = this.F;
            aVar.getClass();
            return c.a(i5, i6);
        }
        int iB = rVar.b(i5);
        if (iB != -1) {
            int i7 = this.F;
            aVar.getClass();
            return c.a(iB, i7);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i5);
        return 0;
    }

    public final int d1(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z5 = wVar.f1669g;
        a aVar = this.K;
        if (!z5) {
            int i6 = this.F;
            aVar.getClass();
            return i5 % i6;
        }
        int i7 = this.J.get(i5, -1);
        if (i7 != -1) {
            return i7;
        }
        int iB = rVar.b(i5);
        if (iB != -1) {
            int i8 = this.F;
            aVar.getClass();
            return iB % i8;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 0;
    }

    public final int e1(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z5 = wVar.f1669g;
        a aVar = this.K;
        if (!z5) {
            aVar.getClass();
            return 1;
        }
        int i6 = this.I.get(i5, -1);
        if (i6 != -1) {
            return i6;
        }
        if (rVar.b(i5) != -1) {
            aVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 1;
    }

    public final void g1(int i5) {
        if (i5 == this.F) {
            return;
        }
        this.E = true;
        if (i5 < 1) {
            throw new IllegalArgumentException(androidx.activity.b.i("Span count should be at least 1. Provided ", i5));
        }
        this.F = i5;
        this.K.b();
        g0();
    }

    public final void h1() {
        int iZ;
        int iC;
        if (this.f1525p == 1) {
            iZ = this.f1625n - B();
            iC = A();
        } else {
            iZ = this.o - z();
            iC = C();
        }
        a1(iZ - iC);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void m0(Rect rect, int i5, int i6) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.m0(rect, i5, i6);
        }
        int iB = B() + A();
        int iZ = z() + C();
        if (this.f1525p == 1) {
            int iHeight = rect.height() + iZ;
            RecyclerView recyclerView = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            iG2 = RecyclerView.l.g(i6, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = RecyclerView.l.g(i5, iArr[iArr.length - 1] + iB, this.f1614b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iB;
            RecyclerView recyclerView2 = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
            iG = RecyclerView.l.g(i5, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = RecyclerView.l.g(i6, iArr2[iArr2.length - 1] + iZ, this.f1614b.getMinimumHeight());
        }
        this.f1614b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void w0(RecyclerView.w wVar, LinearLayoutManager.c cVar, RecyclerView.l.c cVar2) {
        int i5 = this.F;
        for (int i6 = 0; i6 < this.F; i6++) {
            int i7 = cVar.f1547d;
            if (!(i7 >= 0 && i7 < wVar.b()) || i5 <= 0) {
                return;
            }
            ((m.b) cVar2).a(cVar.f1547d, Math.max(0, cVar.f1549g));
            this.K.getClass();
            i5--;
            cVar.f1547d += cVar.f1548e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Q(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.d dVar) {
        int i5;
        int i6;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            P(view, dVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iC1 = c1(bVar.a(), rVar, wVar);
        int i7 = 1;
        if (this.f1525p == 0) {
            int i8 = bVar.f1522e;
            i7 = bVar.f;
            i6 = 1;
            i5 = iC1;
            iC1 = i8;
        } else {
            i5 = bVar.f1522e;
            i6 = bVar.f;
        }
        dVar.h(d.b.a(iC1, i7, i5, i6, false));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.a aVar, int i5) {
        boolean z5;
        h1();
        if (wVar.b() > 0 && !wVar.f1669g) {
            if (i5 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iD1 = d1(aVar.f1536b, rVar, wVar);
            if (z5) {
                while (iD1 > 0) {
                    int i6 = aVar.f1536b;
                    if (i6 <= 0) {
                        break;
                    }
                    int i7 = i6 - 1;
                    aVar.f1536b = i7;
                    iD1 = d1(i7, rVar, wVar);
                }
            } else {
                int iB = wVar.b() - 1;
                int i8 = aVar.f1536b;
                while (i8 < iB) {
                    int i9 = i8 + 1;
                    int iD12 = d1(i9, rVar, wVar);
                    if (iD12 <= iD1) {
                        break;
                    }
                    i8 = i9;
                    iD1 = iD12;
                }
                aVar.f1536b = i8;
            }
        }
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final void f1(View view, int i5, boolean z5) {
        int iW;
        int iW2;
        boolean zP0;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f1633b;
        int i6 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i7 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iB1 = b1(bVar.f1522e, bVar.f);
        if (this.f1525p == 1) {
            iW2 = RecyclerView.l.w(false, iB1, i5, i7, ((ViewGroup.MarginLayoutParams) bVar).width);
            iW = RecyclerView.l.w(true, this.f1527r.l(), this.f1624m, i6, ((ViewGroup.MarginLayoutParams) bVar).height);
        } else {
            int iW3 = RecyclerView.l.w(false, iB1, i5, i6, ((ViewGroup.MarginLayoutParams) bVar).height);
            int iW4 = RecyclerView.l.w(true, this.f1527r.l(), this.f1623l, i7, ((ViewGroup.MarginLayoutParams) bVar).width);
            iW = iW3;
            iW2 = iW4;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        if (z5) {
            zP0 = r0(view, iW2, iW, mVar);
        } else {
            zP0 = p0(view, iW2, iW, mVar);
        }
        if (zP0) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int h0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        h1();
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
        return super.h0(i5, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public final int j0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        h1();
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
        return super.j0(i5, rVar, wVar);
    }
}
