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
import h0.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class StaggeredGridLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public final d B;
    public final int C;
    public boolean D;
    public boolean E;
    public e F;
    public final Rect G;
    public final b H;
    public final boolean I;
    public int[] J;
    public final a K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1700p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f[] f1701q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f1702r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f1703s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n f1705v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1706w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BitSet f1708y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1707x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1709z = -1;
    public int A = Integer.MIN_VALUE;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.w0();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1715e;
        public int[] f;

        public b() {
            a();
        }

        public final void a() {
            this.f1711a = -1;
            this.f1712b = Integer.MIN_VALUE;
            this.f1713c = false;
            this.f1714d = false;
            this.f1715e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f1717e;

        public c(int i5, int i6) {
            super(i5, i6);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f1718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f1719b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0012a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1720a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f1721c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f1722d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f1723e;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0012a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i5) {
                    return new a[i5];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f1720a = parcel.readInt();
                this.f1721c = parcel.readInt();
                this.f1723e = parcel.readInt() == 1;
                int i5 = parcel.readInt();
                if (i5 > 0) {
                    int[] iArr = new int[i5];
                    this.f1722d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f1720a + ", mGapDir=" + this.f1721c + ", mHasUnwantedGapAfter=" + this.f1723e + ", mGapPerSpan=" + Arrays.toString(this.f1722d) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i5) {
                parcel.writeInt(this.f1720a);
                parcel.writeInt(this.f1721c);
                parcel.writeInt(this.f1723e ? 1 : 0);
                int[] iArr = this.f1722d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f1722d);
                }
            }
        }

        public final void a(int i5) {
            int[] iArr = this.f1718a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i5, 10) + 1];
                this.f1718a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int length = iArr.length;
                while (length <= i5) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f1718a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1718a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int b(int i5) {
            int i6;
            int[] iArr = this.f1718a;
            if (iArr == null || i5 >= iArr.length) {
                return -1;
            }
            List<a> list = this.f1719b;
            if (list == null) {
                i6 = -1;
            } else {
                a aVar = null;
                if (list != null) {
                    int size = list.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        a aVar2 = this.f1719b.get(size);
                        if (aVar2.f1720a == i5) {
                            aVar = aVar2;
                            break;
                        }
                        size--;
                    }
                }
                if (aVar != null) {
                    this.f1719b.remove(aVar);
                }
                int size2 = this.f1719b.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        i7 = -1;
                        break;
                    }
                    if (this.f1719b.get(i7).f1720a >= i5) {
                        break;
                    }
                    i7++;
                }
                if (i7 != -1) {
                    a aVar3 = this.f1719b.get(i7);
                    this.f1719b.remove(i7);
                    i6 = aVar3.f1720a;
                }
            }
            if (i6 == -1) {
                int[] iArr2 = this.f1718a;
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                return this.f1718a.length;
            }
            int i8 = i6 + 1;
            Arrays.fill(this.f1718a, i5, i8, -1);
            return i8;
        }

        public final void c(int i5, int i6) {
            int[] iArr = this.f1718a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            a(i7);
            int[] iArr2 = this.f1718a;
            System.arraycopy(iArr2, i5, iArr2, i7, (iArr2.length - i5) - i6);
            Arrays.fill(this.f1718a, i5, i7, -1);
            List<a> list = this.f1719b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1719b.get(size);
                int i8 = aVar.f1720a;
                if (i8 >= i5) {
                    aVar.f1720a = i8 + i6;
                }
            }
        }

        public final void d(int i5, int i6) {
            int[] iArr = this.f1718a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            a(i7);
            int[] iArr2 = this.f1718a;
            System.arraycopy(iArr2, i7, iArr2, i5, (iArr2.length - i5) - i6);
            int[] iArr3 = this.f1718a;
            Arrays.fill(iArr3, iArr3.length - i6, iArr3.length, -1);
            List<a> list = this.f1719b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1719b.get(size);
                int i8 = aVar.f1720a;
                if (i8 >= i5) {
                    if (i8 < i7) {
                        this.f1719b.remove(size);
                    } else {
                        aVar.f1720a = i8 - i6;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1724a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f1727e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f1728g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<d.a> f1729h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1730i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1731j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1732k;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i5) {
                return new e[i5];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f1724a = parcel.readInt();
            this.f1725c = parcel.readInt();
            int i5 = parcel.readInt();
            this.f1726d = i5;
            if (i5 > 0) {
                int[] iArr = new int[i5];
                this.f1727e = iArr;
                parcel.readIntArray(iArr);
            }
            int i6 = parcel.readInt();
            this.f = i6;
            if (i6 > 0) {
                int[] iArr2 = new int[i6];
                this.f1728g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f1730i = parcel.readInt() == 1;
            this.f1731j = parcel.readInt() == 1;
            this.f1732k = parcel.readInt() == 1;
            this.f1729h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f1726d = eVar.f1726d;
            this.f1724a = eVar.f1724a;
            this.f1725c = eVar.f1725c;
            this.f1727e = eVar.f1727e;
            this.f = eVar.f;
            this.f1728g = eVar.f1728g;
            this.f1730i = eVar.f1730i;
            this.f1731j = eVar.f1731j;
            this.f1732k = eVar.f1732k;
            this.f1729h = eVar.f1729h;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f1724a);
            parcel.writeInt(this.f1725c);
            parcel.writeInt(this.f1726d);
            if (this.f1726d > 0) {
                parcel.writeIntArray(this.f1727e);
            }
            parcel.writeInt(this.f);
            if (this.f > 0) {
                parcel.writeIntArray(this.f1728g);
            }
            parcel.writeInt(this.f1730i ? 1 : 0);
            parcel.writeInt(this.f1731j ? 1 : 0);
            parcel.writeInt(this.f1732k ? 1 : 0);
            parcel.writeList(this.f1729h);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f1733a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1734b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1735c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1736d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1737e;

        public f(int i5) {
            this.f1737e = i5;
        }

        public static c h(View view) {
            return (c) view.getLayoutParams();
        }

        public final void a() {
            View view = this.f1733a.get(r0.size() - 1);
            c cVarH = h(view);
            this.f1735c = StaggeredGridLayoutManager.this.f1702r.b(view);
            cVarH.getClass();
        }

        public final int c() {
            return StaggeredGridLayoutManager.this.f1706w ? e(r1.size() - 1, -1) : e(0, this.f1733a.size());
        }

        public final int d() {
            return StaggeredGridLayoutManager.this.f1706w ? e(0, this.f1733a.size()) : e(r1.size() - 1, -1);
        }

        public final int e(int i5, int i6) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.f1702r.k();
            int iG = staggeredGridLayoutManager.f1702r.g();
            int i7 = i6 > i5 ? 1 : -1;
            while (i5 != i6) {
                View view = this.f1733a.get(i5);
                int iE = staggeredGridLayoutManager.f1702r.e(view);
                int iB = staggeredGridLayoutManager.f1702r.b(view);
                boolean z5 = iE <= iG;
                boolean z6 = iB >= iK;
                if (z5 && z6 && (iE < iK || iB > iG)) {
                    return RecyclerView.l.D(view);
                }
                i5 += i7;
            }
            return -1;
        }

        public final int f(int i5) {
            int i6 = this.f1735c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (this.f1733a.size() == 0) {
                return i5;
            }
            a();
            return this.f1735c;
        }

        public final View g(int i5, int i6) {
            ArrayList<View> arrayList = this.f1733a;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            if (i6 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f1706w && RecyclerView.l.D(view2) >= i5) || ((!staggeredGridLayoutManager.f1706w && RecyclerView.l.D(view2) <= i5) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    View view3 = arrayList.get(i7);
                    if ((staggeredGridLayoutManager.f1706w && RecyclerView.l.D(view3) <= i5) || ((!staggeredGridLayoutManager.f1706w && RecyclerView.l.D(view3) >= i5) || !view3.hasFocusable())) {
                        break;
                    }
                    i7++;
                    view = view3;
                }
            }
            return view;
        }

        public final void b() {
            this.f1733a.clear();
            this.f1734b = Integer.MIN_VALUE;
            this.f1735c = Integer.MIN_VALUE;
            this.f1736d = 0;
        }

        public final int i(int i5) {
            int i6 = this.f1734b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            ArrayList<View> arrayList = this.f1733a;
            if (arrayList.size() == 0) {
                return i5;
            }
            View view = arrayList.get(0);
            c cVarH = h(view);
            this.f1734b = StaggeredGridLayoutManager.this.f1702r.e(view);
            cVarH.getClass();
            return this.f1734b;
        }
    }

    public static int X0(int i5, int i6, int i7) {
        if (i6 == 0 && i7 == 0) {
            return i5;
        }
        int mode = View.MeasureSpec.getMode(i5);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - i6) - i7), mode) : i5;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    public final int A0(RecyclerView.r rVar, n nVar, RecyclerView.w wVar) {
        f fVar;
        ?? r8;
        int iW;
        int i5;
        int iW2;
        int i6;
        int iC;
        int iK;
        int iC2;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        this.f1708y.set(0, this.f1700p, true);
        n nVar2 = this.f1705v;
        int i11 = nVar2.f1866i ? nVar.f1863e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : nVar.f1863e == 1 ? nVar.f1864g + nVar.f1860b : nVar.f - nVar.f1860b;
        int i12 = nVar.f1863e;
        for (int i13 = 0; i13 < this.f1700p; i13++) {
            if (!this.f1701q[i13].f1733a.isEmpty()) {
                W0(this.f1701q[i13], i12, i11);
            }
        }
        int iG = this.f1707x ? this.f1702r.g() : this.f1702r.k();
        boolean z5 = false;
        while (true) {
            int i14 = nVar.f1861c;
            if (!(i14 >= 0 && i14 < wVar.b()) || (!nVar2.f1866i && this.f1708y.isEmpty())) {
                break;
            }
            View view = rVar.i(Long.MAX_VALUE, nVar.f1861c).f1684a;
            nVar.f1861c += nVar.f1862d;
            c cVar = (c) view.getLayoutParams();
            int iA = cVar.a();
            d dVar = this.B;
            int[] iArr = dVar.f1718a;
            int i15 = (iArr == null || iA >= iArr.length) ? -1 : iArr[iA];
            if (i15 == -1) {
                if (N0(nVar.f1863e)) {
                    i8 = this.f1700p - i10;
                    i7 = -1;
                    i9 = -1;
                } else {
                    i7 = this.f1700p;
                    i8 = 0;
                    i9 = 1;
                }
                f fVar2 = null;
                if (nVar.f1863e == i10) {
                    int iK2 = this.f1702r.k();
                    int i16 = Integer.MAX_VALUE;
                    while (i8 != i7) {
                        f fVar3 = this.f1701q[i8];
                        int iF = fVar3.f(iK2);
                        if (iF < i16) {
                            i16 = iF;
                            fVar2 = fVar3;
                        }
                        i8 += i9;
                    }
                } else {
                    int iG2 = this.f1702r.g();
                    int i17 = Integer.MIN_VALUE;
                    while (i8 != i7) {
                        f fVar4 = this.f1701q[i8];
                        int i18 = fVar4.i(iG2);
                        if (i18 > i17) {
                            fVar2 = fVar4;
                            i17 = i18;
                        }
                        i8 += i9;
                    }
                }
                fVar = fVar2;
                dVar.a(iA);
                dVar.f1718a[iA] = fVar.f1737e;
            } else {
                fVar = this.f1701q[i15];
            }
            cVar.f1717e = fVar;
            if (nVar.f1863e == 1) {
                r8 = 0;
                b(view, -1, false);
            } else {
                r8 = 0;
                b(view, 0, false);
            }
            if (this.t == 1) {
                iW = RecyclerView.l.w(r8, this.f1704u, this.f1623l, r8, ((ViewGroup.MarginLayoutParams) cVar).width);
                iW2 = RecyclerView.l.w(true, this.o, this.f1624m, z() + C(), ((ViewGroup.MarginLayoutParams) cVar).height);
                i5 = 0;
            } else {
                iW = RecyclerView.l.w(true, this.f1625n, this.f1623l, B() + A(), ((ViewGroup.MarginLayoutParams) cVar).width);
                i5 = 0;
                iW2 = RecyclerView.l.w(false, this.f1704u, this.f1624m, 0, ((ViewGroup.MarginLayoutParams) cVar).height);
            }
            RecyclerView recyclerView = this.f1614b;
            Rect rect = this.G;
            if (recyclerView == null) {
                rect.set(i5, i5, i5, i5);
            } else {
                rect.set(recyclerView.J(view));
            }
            c cVar2 = (c) view.getLayoutParams();
            int iX0 = X0(iW, ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + rect.right);
            int iX02 = X0(iW2, ((ViewGroup.MarginLayoutParams) cVar2).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin + rect.bottom);
            if (p0(view, iX0, iX02, cVar2)) {
                view.measure(iX0, iX02);
            }
            if (nVar.f1863e == 1) {
                iC = fVar.f(iG);
                i6 = this.f1702r.c(view) + iC;
            } else {
                i6 = fVar.i(iG);
                iC = i6 - this.f1702r.c(view);
            }
            int i19 = nVar.f1863e;
            f fVar5 = cVar.f1717e;
            fVar5.getClass();
            if (i19 == 1) {
                c cVar3 = (c) view.getLayoutParams();
                cVar3.f1717e = fVar5;
                ArrayList<View> arrayList = fVar5.f1733a;
                arrayList.add(view);
                fVar5.f1735c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    fVar5.f1734b = Integer.MIN_VALUE;
                }
                if (cVar3.c() || cVar3.b()) {
                    fVar5.f1736d = StaggeredGridLayoutManager.this.f1702r.c(view) + fVar5.f1736d;
                }
            } else {
                c cVar4 = (c) view.getLayoutParams();
                cVar4.f1717e = fVar5;
                ArrayList<View> arrayList2 = fVar5.f1733a;
                arrayList2.add(0, view);
                fVar5.f1734b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    fVar5.f1735c = Integer.MIN_VALUE;
                }
                if (cVar4.c() || cVar4.b()) {
                    fVar5.f1736d = StaggeredGridLayoutManager.this.f1702r.c(view) + fVar5.f1736d;
                }
            }
            if (L0() && this.t == 1) {
                iC2 = this.f1703s.g() - (((this.f1700p - 1) - fVar.f1737e) * this.f1704u);
                iK = iC2 - this.f1703s.c(view);
            } else {
                iK = this.f1703s.k() + (fVar.f1737e * this.f1704u);
                iC2 = this.f1703s.c(view) + iK;
            }
            if (this.t == 1) {
                int i20 = iK;
                iK = iC;
                iC = i20;
                int i21 = iC2;
                iC2 = i6;
                i6 = i21;
            }
            RecyclerView.l.J(view, iC, iK, i6, iC2);
            W0(fVar, nVar2.f1863e, i11);
            P0(rVar, nVar2);
            if (nVar2.f1865h && view.hasFocusable()) {
                this.f1708y.set(fVar.f1737e, false);
            }
            i10 = 1;
            z5 = true;
        }
        if (!z5) {
            P0(rVar, nVar2);
        }
        int iK3 = nVar2.f1863e == -1 ? this.f1702r.k() - I0(this.f1702r.k()) : H0(this.f1702r.g()) - this.f1702r.g();
        if (iK3 > 0) {
            return Math.min(nVar.f1860b, iK3);
        }
        return 0;
    }

    public final View B0(boolean z5) {
        int iK = this.f1702r.k();
        int iG = this.f1702r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f1702r.e(viewU);
            int iB = this.f1702r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z5) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View C0(boolean z5) {
        int iK = this.f1702r.k();
        int iG = this.f1702r.g();
        int iV = v();
        View view = null;
        for (int i5 = 0; i5 < iV; i5++) {
            View viewU = u(i5);
            int iE = this.f1702r.e(viewU);
            if (this.f1702r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z5) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void D0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z5) {
        int iG;
        int iH0 = H0(Integer.MIN_VALUE);
        if (iH0 != Integer.MIN_VALUE && (iG = this.f1702r.g() - iH0) > 0) {
            int i5 = iG - (-T0(-iG, rVar, wVar));
            if (!z5 || i5 <= 0) {
                return;
            }
            this.f1702r.o(i5);
        }
    }

    public final void E0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z5) {
        int iK;
        int iI0 = I0(Integer.MAX_VALUE);
        if (iI0 != Integer.MAX_VALUE && (iK = iI0 - this.f1702r.k()) > 0) {
            int iT0 = iK - T0(iK, rVar, wVar);
            if (!z5 || iT0 <= 0) {
                return;
            }
            this.f1702r.o(-iT0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int F(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 0 ? this.f1700p : super.F(rVar, wVar);
    }

    public final int F0() {
        if (v() == 0) {
            return 0;
        }
        return RecyclerView.l.D(u(0));
    }

    public final int G0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return RecyclerView.l.D(u(iV - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean H() {
        return this.C != 0;
    }

    public final int H0(int i5) {
        int iF = this.f1701q[0].f(i5);
        for (int i6 = 1; i6 < this.f1700p; i6++) {
            int iF2 = this.f1701q[i6].f(i5);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int I0(int i5) {
        int i6 = this.f1701q[0].i(i5);
        for (int i7 = 1; i7 < this.f1700p; i7++) {
            int i8 = this.f1701q[i7].i(i5);
            if (i8 < i6) {
                i6 = i8;
            }
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(int i5, int i6, int i7) {
        int i8;
        int i9;
        int iG0 = this.f1707x ? G0() : F0();
        if (i7 != 8) {
            i8 = i5 + i6;
        } else {
            if (i5 >= i6) {
                i8 = i5 + 1;
                i9 = i6;
                d dVar = this.B;
                dVar.b(i9);
                if (i7 != 1) {
                    dVar.c(i5, i6);
                } else if (i7 == 2) {
                    dVar.d(i5, i6);
                } else if (i7 == 8) {
                    dVar.d(i5, 1);
                    dVar.c(i6, 1);
                }
                if (i8 > iG0) {
                    return;
                }
                if (i9 <= (this.f1707x ? F0() : G0())) {
                    g0();
                    return;
                }
                return;
            }
            i8 = i6 + 1;
        }
        i9 = i5;
        d dVar2 = this.B;
        dVar2.b(i9);
        if (i7 != 1) {
        }
        if (i8 > iG0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z5) {
        e eVar;
        boolean z6;
        int iD;
        int i5;
        int iG;
        int iG2;
        int iK;
        int iE;
        boolean z7;
        e eVar2 = this.F;
        b bVar = this.H;
        if (!(eVar2 == null && this.f1709z == -1) && wVar.b() == 0) {
            b0(rVar);
            bVar.a();
            return;
        }
        boolean z8 = true;
        boolean z9 = (bVar.f1715e && this.f1709z == -1 && this.F == null) ? false : true;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        d dVar = this.B;
        if (z9) {
            bVar.a();
            e eVar3 = this.F;
            if (eVar3 != null) {
                int i6 = eVar3.f1726d;
                if (i6 > 0) {
                    if (i6 == this.f1700p) {
                        for (int i7 = 0; i7 < this.f1700p; i7++) {
                            this.f1701q[i7].b();
                            e eVar4 = this.F;
                            int iG3 = eVar4.f1727e[i7];
                            if (iG3 != Integer.MIN_VALUE) {
                                iG3 += eVar4.f1731j ? this.f1702r.g() : this.f1702r.k();
                            }
                            f fVar = this.f1701q[i7];
                            fVar.f1734b = iG3;
                            fVar.f1735c = iG3;
                        }
                    } else {
                        eVar3.f1727e = null;
                        eVar3.f1726d = 0;
                        eVar3.f = 0;
                        eVar3.f1728g = null;
                        eVar3.f1729h = null;
                        eVar3.f1724a = eVar3.f1725c;
                    }
                }
                e eVar5 = this.F;
                this.E = eVar5.f1732k;
                boolean z10 = eVar5.f1730i;
                c(null);
                e eVar6 = this.F;
                if (eVar6 != null && eVar6.f1730i != z10) {
                    eVar6.f1730i = z10;
                }
                this.f1706w = z10;
                g0();
                S0();
                e eVar7 = this.F;
                int i8 = eVar7.f1724a;
                if (i8 != -1) {
                    this.f1709z = i8;
                    z7 = eVar7.f1731j;
                } else {
                    z7 = this.f1707x;
                }
                bVar.f1713c = z7;
                if (eVar7.f > 1) {
                    dVar.f1718a = eVar7.f1728g;
                    dVar.f1719b = eVar7.f1729h;
                }
            } else {
                S0();
                bVar.f1713c = this.f1707x;
            }
            if (wVar.f1669g || (i5 = this.f1709z) == -1) {
                z6 = false;
                if (!z6) {
                    boolean z11 = this.D;
                    int iB = wVar.b();
                    if (z11) {
                        int iV = v();
                        while (true) {
                            iV--;
                            if (iV < 0) {
                                break;
                            }
                            iD = RecyclerView.l.D(u(iV));
                            if (iD >= 0 && iD < iB) {
                                break;
                            }
                        }
                        bVar.f1711a = iD;
                        bVar.f1712b = Integer.MIN_VALUE;
                    } else {
                        int iV2 = v();
                        for (int i9 = 0; i9 < iV2; i9++) {
                            int iD2 = RecyclerView.l.D(u(i9));
                            if (iD2 >= 0 && iD2 < iB) {
                                iD = iD2;
                                break;
                            }
                        }
                        iD = 0;
                        bVar.f1711a = iD;
                        bVar.f1712b = Integer.MIN_VALUE;
                    }
                }
                bVar.f1715e = true;
            } else if (i5 < 0 || i5 >= wVar.b()) {
                this.f1709z = -1;
                this.A = Integer.MIN_VALUE;
                z6 = false;
                if (!z6) {
                }
                bVar.f1715e = true;
            } else {
                e eVar8 = this.F;
                if (eVar8 == null || eVar8.f1724a == -1 || eVar8.f1726d < 1) {
                    View viewQ = q(this.f1709z);
                    if (viewQ != null) {
                        bVar.f1711a = this.f1707x ? G0() : F0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (bVar.f1713c) {
                                iK = this.f1702r.g() - this.A;
                                iE = this.f1702r.b(viewQ);
                            } else {
                                iK = this.f1702r.k() + this.A;
                                iE = this.f1702r.e(viewQ);
                            }
                            iG = iK - iE;
                        } else {
                            if (this.f1702r.c(viewQ) > this.f1702r.l()) {
                                iG2 = bVar.f1713c ? this.f1702r.g() : this.f1702r.k();
                            } else {
                                int iE2 = this.f1702r.e(viewQ) - this.f1702r.k();
                                if (iE2 < 0) {
                                    iG2 = -iE2;
                                } else {
                                    iG = this.f1702r.g() - this.f1702r.b(viewQ);
                                    if (iG >= 0) {
                                        bVar.f1712b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            bVar.f1712b = iG2;
                        }
                        bVar.f1712b = iG;
                    } else {
                        int i10 = this.f1709z;
                        bVar.f1711a = i10;
                        int i11 = this.A;
                        if (i11 == Integer.MIN_VALUE) {
                            boolean z12 = v0(i10) == 1;
                            bVar.f1713c = z12;
                            bVar.f1712b = z12 ? staggeredGridLayoutManager.f1702r.g() : staggeredGridLayoutManager.f1702r.k();
                        } else {
                            bVar.f1712b = bVar.f1713c ? staggeredGridLayoutManager.f1702r.g() - i11 : staggeredGridLayoutManager.f1702r.k() + i11;
                        }
                        bVar.f1714d = true;
                    }
                } else {
                    bVar.f1712b = Integer.MIN_VALUE;
                    bVar.f1711a = this.f1709z;
                }
                z6 = true;
                if (!z6) {
                }
                bVar.f1715e = true;
            }
        }
        if (this.F == null && this.f1709z == -1 && (bVar.f1713c != this.D || L0() != this.E)) {
            int[] iArr = dVar.f1718a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.f1719b = null;
            bVar.f1714d = true;
        }
        if (v() > 0 && ((eVar = this.F) == null || eVar.f1726d < 1)) {
            if (bVar.f1714d) {
                for (int i12 = 0; i12 < this.f1700p; i12++) {
                    this.f1701q[i12].b();
                    int i13 = bVar.f1712b;
                    if (i13 != Integer.MIN_VALUE) {
                        f fVar2 = this.f1701q[i12];
                        fVar2.f1734b = i13;
                        fVar2.f1735c = i13;
                    }
                }
            } else if (z9 || bVar.f == null) {
                for (int i14 = 0; i14 < this.f1700p; i14++) {
                    f fVar3 = this.f1701q[i14];
                    boolean z13 = this.f1707x;
                    int i15 = bVar.f1712b;
                    int iF = z13 ? fVar3.f(Integer.MIN_VALUE) : fVar3.i(Integer.MIN_VALUE);
                    fVar3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z13 || iF >= staggeredGridLayoutManager2.f1702r.g()) && (z13 || iF <= staggeredGridLayoutManager2.f1702r.k())) {
                            if (i15 != Integer.MIN_VALUE) {
                                iF += i15;
                            }
                            fVar3.f1735c = iF;
                            fVar3.f1734b = iF;
                        }
                    }
                }
                f[] fVarArr = this.f1701q;
                int length = fVarArr.length;
                int[] iArr2 = bVar.f;
                if (iArr2 == null || iArr2.length < length) {
                    bVar.f = new int[staggeredGridLayoutManager.f1701q.length];
                }
                for (int i16 = 0; i16 < length; i16++) {
                    bVar.f[i16] = fVarArr[i16].i(Integer.MIN_VALUE);
                }
            } else {
                for (int i17 = 0; i17 < this.f1700p; i17++) {
                    f fVar4 = this.f1701q[i17];
                    fVar4.b();
                    int i18 = bVar.f[i17];
                    fVar4.f1734b = i18;
                    fVar4.f1735c = i18;
                }
            }
        }
        p(rVar);
        n nVar = this.f1705v;
        nVar.f1859a = false;
        int iL = this.f1703s.l();
        this.f1704u = iL / this.f1700p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f1703s.i());
        V0(bVar.f1711a, wVar);
        if (bVar.f1713c) {
            U0(-1);
            A0(rVar, nVar, wVar);
            U0(1);
        } else {
            U0(1);
            A0(rVar, nVar, wVar);
            U0(-1);
        }
        nVar.f1861c = bVar.f1711a + nVar.f1862d;
        A0(rVar, nVar, wVar);
        if (this.f1703s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i19 = 0; i19 < iV3; i19++) {
                View viewU = u(i19);
                float fC = this.f1703s.c(viewU);
                if (fC >= fMax) {
                    ((c) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i20 = this.f1704u;
            int iRound = Math.round(fMax * this.f1700p);
            if (this.f1703s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f1703s.l());
            }
            this.f1704u = iRound / this.f1700p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f1703s.i());
            if (this.f1704u != i20) {
                for (int i21 = 0; i21 < iV3; i21++) {
                    View viewU2 = u(i21);
                    c cVar = (c) viewU2.getLayoutParams();
                    cVar.getClass();
                    if (L0() && this.t == 1) {
                        int i22 = this.f1700p;
                        int i23 = cVar.f1717e.f1737e;
                        viewU2.offsetLeftAndRight(((-((i22 - 1) - i23)) * this.f1704u) - ((-((i22 - 1) - i23)) * i20));
                    } else {
                        int i24 = cVar.f1717e.f1737e;
                        int i25 = this.t;
                        int i26 = (this.f1704u * i24) - (i24 * i20);
                        if (i25 == 1) {
                            viewU2.offsetLeftAndRight(i26);
                        } else {
                            viewU2.offsetTopAndBottom(i26);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f1707x) {
                D0(rVar, wVar, true);
                E0(rVar, wVar, false);
            } else {
                E0(rVar, wVar, true);
                D0(rVar, wVar, false);
            }
        }
        if (!z5 || wVar.f1669g) {
            z8 = false;
        } else if ((this.C == 0 || v() <= 0 || K0() == null) ? false : true) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            if (!w0()) {
            }
        }
        if (wVar.f1669g) {
            bVar.a();
        }
        this.D = bVar.f1713c;
        this.E = L0();
        if (z8) {
            bVar.a();
            M0(rVar, wVar, false);
        }
    }

    public final boolean N0(int i5) {
        if (this.t == 0) {
            return (i5 == -1) != this.f1707x;
        }
        return ((i5 == -1) == this.f1707x) == L0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void O(AccessibilityEvent accessibilityEvent) {
        super.O(accessibilityEvent);
        if (v() > 0) {
            View viewC0 = C0(false);
            View viewB0 = B0(false);
            if (viewC0 == null || viewB0 == null) {
                return;
            }
            int iD = RecyclerView.l.D(viewC0);
            int iD2 = RecyclerView.l.D(viewB0);
            if (iD < iD2) {
                accessibilityEvent.setFromIndex(iD);
                accessibilityEvent.setToIndex(iD2);
            } else {
                accessibilityEvent.setFromIndex(iD2);
                accessibilityEvent.setToIndex(iD);
            }
        }
    }

    public final void O0(int i5, RecyclerView.w wVar) {
        int iF0;
        int i6;
        if (i5 > 0) {
            iF0 = G0();
            i6 = 1;
        } else {
            iF0 = F0();
            i6 = -1;
        }
        n nVar = this.f1705v;
        nVar.f1859a = true;
        V0(iF0, wVar);
        U0(i6);
        nVar.f1861c = iF0 + nVar.f1862d;
        nVar.f1860b = Math.abs(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void R(int i5, int i6) {
        J0(i5, i6, 1);
    }

    public final void S0() {
        this.f1707x = (this.t == 1 || !L0()) ? this.f1706w : !this.f1706w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void T(int i5, int i6) {
        J0(i5, i6, 8);
    }

    public final int T0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (v() == 0 || i5 == 0) {
            return 0;
        }
        O0(i5, wVar);
        n nVar = this.f1705v;
        int iA0 = A0(rVar, nVar, wVar);
        if (nVar.f1860b >= iA0) {
            i5 = i5 < 0 ? -iA0 : iA0;
        }
        this.f1702r.o(-i5);
        this.D = this.f1707x;
        nVar.f1860b = 0;
        P0(rVar, nVar);
        return i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void U(int i5, int i6) {
        J0(i5, i6, 2);
    }

    public final void U0(int i5) {
        n nVar = this.f1705v;
        nVar.f1863e = i5;
        nVar.f1862d = this.f1707x != (i5 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void V(int i5, int i6) {
        J0(i5, i6, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void W(RecyclerView.r rVar, RecyclerView.w wVar) {
        M0(rVar, wVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void X(RecyclerView.w wVar) {
        this.f1709z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Y(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.F = (e) parcelable;
            g0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public final PointF a(int i5) {
        int iV0 = v0(i5);
        PointF pointF = new PointF();
        if (iV0 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = iV0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iV0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void a0(int i5) {
        if (i5 == 0) {
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean d() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean e() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean f(RecyclerView.m mVar) {
        return mVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int h0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        return T0(i5, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int j0(int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        return T0(i5, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int k(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int l(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int m(RecyclerView.w wVar) {
        return x0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int n(RecyclerView.w wVar) {
        return y0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int o(RecyclerView.w wVar) {
        return z0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m r() {
        return this.t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m s(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final RecyclerView.m t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean u0() {
        return this.F == null;
    }

    public final int v0(int i5) {
        if (v() == 0) {
            return this.f1707x ? 1 : -1;
        }
        return (i5 < F0()) != this.f1707x ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final int x(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 1 ? this.f1700p : super.x(rVar, wVar);
    }

    public final int x0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1702r;
        boolean z5 = this.I;
        return y.a(wVar, sVar, C0(!z5), B0(!z5), this, this.I);
    }

    public final int y0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1702r;
        boolean z5 = this.I;
        return y.b(wVar, sVar, C0(!z5), B0(!z5), this, this.I, this.f1707x);
    }

    public final int z0(RecyclerView.w wVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.f1702r;
        boolean z5 = this.I;
        return y.c(wVar, sVar, C0(!z5), B0(!z5), this, this.I);
    }

    public final boolean L0() {
        RecyclerView recyclerView = this.f1614b;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        return recyclerView.getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void M(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1614b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i5 = 0; i5 < this.f1700p; i5++) {
            this.f1701q[i5].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r6.f1863e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(RecyclerView.r rVar, n nVar) {
        if (!nVar.f1859a || nVar.f1866i) {
            return;
        }
        if (nVar.f1860b != 0) {
            int i5 = 1;
            if (nVar.f1863e == -1) {
                int i6 = nVar.f;
                int i7 = this.f1701q[0].i(i6);
                while (i5 < this.f1700p) {
                    int i8 = this.f1701q[i5].i(i6);
                    if (i8 > i7) {
                        i7 = i8;
                    }
                    i5++;
                }
                int i9 = i6 - i7;
                int iMin = i9 < 0 ? nVar.f1864g : nVar.f1864g - Math.min(i9, nVar.f1860b);
                Q0(iMin, rVar);
                return;
            }
            int i10 = nVar.f1864g;
            int iF = this.f1701q[0].f(i10);
            while (i5 < this.f1700p) {
                int iF2 = this.f1701q[i5].f(i10);
                if (iF2 < iF) {
                    iF = iF2;
                }
                i5++;
            }
            int i11 = iF - nVar.f1864g;
            int iMin2 = i11 < 0 ? nVar.f : Math.min(i11, nVar.f1860b) + nVar.f;
            R0(iMin2, rVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void S() {
        d dVar = this.B;
        int[] iArr = dVar.f1718a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        dVar.f1719b = null;
        g0();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(int i5, RecyclerView.w wVar) {
        int iL;
        int iL2;
        RecyclerView recyclerView;
        int i6;
        n nVar = this.f1705v;
        boolean z5 = false;
        nVar.f1860b = 0;
        nVar.f1861c = i5;
        RecyclerView.v vVar = this.f1617e;
        if (!(vVar != null && vVar.f1655e) || (i6 = wVar.f1664a) == -1) {
            iL = 0;
        } else {
            if (this.f1707x != (i6 < i5)) {
                iL2 = this.f1702r.l();
                iL = 0;
                recyclerView = this.f1614b;
                if (recyclerView == null && recyclerView.f1574h) {
                    nVar.f1864g = this.f1702r.f() + iL;
                    nVar.f = -iL2;
                } else {
                    nVar.f = this.f1702r.k() - iL2;
                    nVar.f1864g = this.f1702r.g() + iL;
                }
                nVar.f1865h = false;
                nVar.f1859a = true;
                if (this.f1702r.i() == 0 && this.f1702r.f() == 0) {
                    z5 = true;
                }
                nVar.f1866i = z5;
            }
            iL = this.f1702r.l();
        }
        iL2 = 0;
        recyclerView = this.f1614b;
        if (recyclerView == null && recyclerView.f1574h) {
        }
        nVar.f1865h = false;
        nVar.f1859a = true;
        if (this.f1702r.i() == 0) {
            z5 = true;
        }
        nVar.f1866i = z5;
    }

    public final void W0(f fVar, int i5, int i6) {
        int i7 = fVar.f1736d;
        if (i5 == -1) {
            int i8 = fVar.f1734b;
            if (i8 == Integer.MIN_VALUE) {
                View view = fVar.f1733a.get(0);
                c cVarH = f.h(view);
                fVar.f1734b = StaggeredGridLayoutManager.this.f1702r.e(view);
                cVarH.getClass();
                i8 = fVar.f1734b;
            }
            if (i8 + i7 > i6) {
                return;
            }
        } else {
            int i9 = fVar.f1735c;
            if (i9 == Integer.MIN_VALUE) {
                fVar.a();
                i9 = fVar.f1735c;
            }
            if (i9 - i7 < i6) {
                return;
            }
        }
        this.f1708y.set(fVar.f1737e, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final Parcelable Z() {
        int i5;
        int iK;
        int[] iArr;
        e eVar = this.F;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f1730i = this.f1706w;
        eVar2.f1731j = this.D;
        eVar2.f1732k = this.E;
        d dVar = this.B;
        if (dVar == null || (iArr = dVar.f1718a) == null) {
            eVar2.f = 0;
        } else {
            eVar2.f1728g = iArr;
            eVar2.f = iArr.length;
            eVar2.f1729h = dVar.f1719b;
        }
        if (v() > 0) {
            eVar2.f1724a = this.D ? G0() : F0();
            View viewB0 = this.f1707x ? B0(true) : C0(true);
            eVar2.f1725c = viewB0 != null ? RecyclerView.l.D(viewB0) : -1;
            int i6 = this.f1700p;
            eVar2.f1726d = i6;
            eVar2.f1727e = new int[i6];
            for (int i7 = 0; i7 < this.f1700p; i7++) {
                if (this.D) {
                    i5 = this.f1701q[i7].f(Integer.MIN_VALUE);
                    if (i5 != Integer.MIN_VALUE) {
                        iK = this.f1702r.g();
                        i5 -= iK;
                    }
                } else {
                    i5 = this.f1701q[i7].i(Integer.MIN_VALUE);
                    if (i5 != Integer.MIN_VALUE) {
                        iK = this.f1702r.k();
                        i5 -= iK;
                    }
                }
                eVar2.f1727e[i7] = i5;
            }
        } else {
            eVar2.f1724a = -1;
            eVar2.f1725c = -1;
            eVar2.f1726d = 0;
        }
        return eVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void h(int i5, int i6, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        n nVar;
        int iF;
        int i7;
        if (this.t != 0) {
            i5 = i6;
        }
        if (v() == 0 || i5 == 0) {
            return;
        }
        O0(i5, wVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f1700p) {
            this.J = new int[this.f1700p];
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = this.f1700p;
            nVar = this.f1705v;
            if (i8 >= i10) {
                break;
            }
            if (nVar.f1862d == -1) {
                iF = nVar.f;
                i7 = this.f1701q[i8].i(iF);
            } else {
                iF = this.f1701q[i8].f(nVar.f1864g);
                i7 = nVar.f1864g;
            }
            int i11 = iF - i7;
            if (i11 >= 0) {
                this.J[i9] = i11;
                i9++;
            }
            i8++;
        }
        Arrays.sort(this.J, 0, i9);
        for (int i12 = 0; i12 < i9; i12++) {
            int i13 = nVar.f1861c;
            if (!(i13 >= 0 && i13 < wVar.b())) {
                return;
            }
            ((m.b) cVar).a(nVar.f1861c, this.J[i12]);
            nVar.f1861c += nVar.f1862d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void i0(int i5) {
        e eVar = this.F;
        if (eVar != null && eVar.f1724a != i5) {
            eVar.f1727e = null;
            eVar.f1726d = 0;
            eVar.f1724a = -1;
            eVar.f1725c = -1;
        }
        this.f1709z = i5;
        this.A = Integer.MIN_VALUE;
        g0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void s0(RecyclerView recyclerView, int i5) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1651a = i5;
        t0(oVar);
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f1700p = -1;
        this.f1706w = false;
        d dVar = new d();
        this.B = dVar;
        this.C = 2;
        this.G = new Rect();
        this.H = new b();
        this.I = true;
        this.K = new a();
        RecyclerView.l.d dVarE = RecyclerView.l.E(context, attributeSet, i5, i6);
        int i7 = dVarE.f1628a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i7 != this.t) {
            this.t = i7;
            s sVar = this.f1702r;
            this.f1702r = this.f1703s;
            this.f1703s = sVar;
            g0();
        }
        int i8 = dVarE.f1629b;
        c(null);
        if (i8 != this.f1700p) {
            int[] iArr = dVar.f1718a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.f1719b = null;
            g0();
            this.f1700p = i8;
            this.f1708y = new BitSet(this.f1700p);
            this.f1701q = new f[this.f1700p];
            for (int i9 = 0; i9 < this.f1700p; i9++) {
                this.f1701q[i9] = new f(i9);
            }
            g0();
        }
        boolean z5 = dVarE.f1630c;
        c(null);
        e eVar = this.F;
        if (eVar != null && eVar.f1730i != z5) {
            eVar.f1730i = z5;
        }
        this.f1706w = z5;
        g0();
        this.f1705v = new n();
        this.f1702r = s.a(this, this.t);
        this.f1703s = s.a(this, 1 - this.t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void K(int i5) {
        super.K(i5);
        for (int i6 = 0; i6 < this.f1700p; i6++) {
            f fVar = this.f1701q[i6];
            int i7 = fVar.f1734b;
            if (i7 != Integer.MIN_VALUE) {
                fVar.f1734b = i7 + i5;
            }
            int i8 = fVar.f1735c;
            if (i8 != Integer.MIN_VALUE) {
                fVar.f1735c = i8 + i5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View K0() {
        byte b6;
        int i5;
        boolean z5;
        boolean z6;
        boolean z7;
        View view;
        boolean z8;
        int iV = v() - 1;
        BitSet bitSet = new BitSet(this.f1700p);
        bitSet.set(0, this.f1700p, true);
        int i6 = -1;
        if (this.t == 1 && L0()) {
            b6 = 1;
        } else {
            b6 = -1;
        }
        if (this.f1707x) {
            i5 = -1;
        } else {
            i5 = iV + 1;
            iV = 0;
        }
        if (iV < i5) {
            i6 = 1;
        }
        while (iV != i5) {
            View viewU = u(iV);
            c cVar = (c) viewU.getLayoutParams();
            if (bitSet.get(cVar.f1717e.f1737e)) {
                f fVar = cVar.f1717e;
                if (this.f1707x) {
                    int i7 = fVar.f1735c;
                    if (i7 == Integer.MIN_VALUE) {
                        fVar.a();
                        i7 = fVar.f1735c;
                    }
                    if (i7 < this.f1702r.g()) {
                        ArrayList<View> arrayList = fVar.f1733a;
                        view = arrayList.get(arrayList.size() - 1);
                        fVar.getClass();
                        f.h(view).getClass();
                        z8 = true;
                    }
                    z8 = false;
                } else {
                    int i8 = fVar.f1734b;
                    if (i8 == Integer.MIN_VALUE) {
                        View view2 = fVar.f1733a.get(0);
                        c cVarH = f.h(view2);
                        fVar.f1734b = StaggeredGridLayoutManager.this.f1702r.e(view2);
                        cVarH.getClass();
                        i8 = fVar.f1734b;
                    }
                    if (i8 > this.f1702r.k()) {
                        view = fVar.f1733a.get(0);
                        fVar.getClass();
                        f.h(view).getClass();
                        z8 = true;
                    }
                    z8 = false;
                }
                if (z8) {
                    return viewU;
                }
                bitSet.clear(cVar.f1717e.f1737e);
            }
            iV += i6;
            if (iV != i5) {
                View viewU2 = u(iV);
                if (this.f1707x) {
                    int iB = this.f1702r.b(viewU);
                    int iB2 = this.f1702r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    int iE = this.f1702r.e(viewU);
                    int iE2 = this.f1702r.e(viewU2);
                    if (iE > iE2) {
                        return viewU;
                    }
                    if (iE == iE2) {
                    }
                }
                if (z5) {
                    if (cVar.f1717e.f1737e - ((c) viewU2.getLayoutParams()).f1717e.f1737e < 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (b6 < 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6 != z7) {
                        return viewU;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void L(int i5) {
        super.L(i5);
        for (int i6 = 0; i6 < this.f1700p; i6++) {
            f fVar = this.f1701q[i6];
            int i7 = fVar.f1734b;
            if (i7 != Integer.MIN_VALUE) {
                fVar.f1734b = i7 + i5;
            }
            int i8 = fVar.f1735c;
            if (i8 != Integer.MIN_VALUE) {
                fVar.f1735c = i8 + i5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006e  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View N(View view, int i5, RecyclerView.r rVar, RecyclerView.w wVar) {
        View viewA;
        int i6;
        int iF0;
        boolean z5;
        boolean z6;
        int iD;
        int iD2;
        int iD3;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f1614b;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.f1613a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        S0();
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 17) {
                    if (i5 != 33) {
                        if (i5 == 66 ? this.t == 0 : !(i5 != 130 || this.t != 1)) {
                            i6 = 1;
                        }
                    } else if (this.t == 1) {
                        i6 = -1;
                    }
                    i6 = Integer.MIN_VALUE;
                } else if (this.t != 0) {
                    i6 = Integer.MIN_VALUE;
                }
            } else if (this.t != 1 && L0()) {
            }
        } else if (this.t != 1 && L0()) {
        }
        if (i6 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewA.getLayoutParams();
        cVar.getClass();
        f fVar = cVar.f1717e;
        if (i6 == 1) {
            iF0 = G0();
        } else {
            iF0 = F0();
        }
        V0(iF0, wVar);
        U0(i6);
        n nVar = this.f1705v;
        nVar.f1861c = nVar.f1862d + iF0;
        nVar.f1860b = (int) (this.f1702r.l() * 0.33333334f);
        nVar.f1865h = true;
        nVar.f1859a = false;
        A0(rVar, nVar, wVar);
        this.D = this.f1707x;
        View viewG = fVar.g(iF0, i6);
        if (viewG != null && viewG != viewA) {
            return viewG;
        }
        if (N0(i6)) {
            for (int i7 = this.f1700p - 1; i7 >= 0; i7--) {
                View viewG2 = this.f1701q[i7].g(iF0, i6);
                if (viewG2 != null && viewG2 != viewA) {
                    return viewG2;
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f1700p; i8++) {
                View viewG3 = this.f1701q[i8].g(iF0, i6);
                if (viewG3 != null && viewG3 != viewA) {
                    return viewG3;
                }
            }
        }
        boolean z7 = !this.f1706w;
        if (i6 == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z7 == z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            iD = fVar.c();
        } else {
            iD = fVar.d();
        }
        View viewQ = q(iD);
        if (viewQ != null && viewQ != viewA) {
            return viewQ;
        }
        if (N0(i6)) {
            for (int i9 = this.f1700p - 1; i9 >= 0; i9--) {
                if (i9 != fVar.f1737e) {
                    f[] fVarArr = this.f1701q;
                    if (z6) {
                        iD3 = fVarArr[i9].c();
                    } else {
                        iD3 = fVarArr[i9].d();
                    }
                    View viewQ2 = q(iD3);
                    if (viewQ2 != null && viewQ2 != viewA) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f1700p; i10++) {
                f[] fVarArr2 = this.f1701q;
                if (z6) {
                    iD2 = fVarArr2[i10].c();
                } else {
                    iD2 = fVarArr2[i10].d();
                }
                View viewQ3 = q(iD2);
                if (viewQ3 != null && viewQ3 != viewA) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void Q(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.d dVar) {
        int i5;
        int i6;
        int i7;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            P(view, dVar);
            return;
        }
        c cVar = (c) layoutParams;
        int i8 = 1;
        int i9 = -1;
        if (this.t == 0) {
            f fVar = cVar.f1717e;
            if (fVar == null) {
                i7 = -1;
            } else {
                i7 = fVar.f1737e;
            }
            i6 = -1;
        } else {
            f fVar2 = cVar.f1717e;
            if (fVar2 == null) {
                i5 = -1;
            } else {
                i5 = fVar2.f1737e;
            }
            i6 = i5;
            i7 = -1;
            i8 = -1;
            i9 = 1;
        }
        dVar.h(d.b.a(i7, i8, i6, i9, false));
    }

    public final void Q0(int i5, RecyclerView.r rVar) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f1702r.e(viewU) >= i5 && this.f1702r.n(viewU) >= i5) {
                c cVar = (c) viewU.getLayoutParams();
                cVar.getClass();
                if (cVar.f1717e.f1733a.size() == 1) {
                    return;
                }
                f fVar = cVar.f1717e;
                ArrayList<View> arrayList = fVar.f1733a;
                int size = arrayList.size();
                View viewRemove = arrayList.remove(size - 1);
                c cVarH = f.h(viewRemove);
                cVarH.f1717e = null;
                if (cVarH.c() || cVarH.b()) {
                    fVar.f1736d -= StaggeredGridLayoutManager.this.f1702r.c(viewRemove);
                }
                if (size == 1) {
                    fVar.f1734b = Integer.MIN_VALUE;
                }
                fVar.f1735c = Integer.MIN_VALUE;
                d0(viewU, rVar);
            } else {
                return;
            }
        }
    }

    public final void R0(int i5, RecyclerView.r rVar) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f1702r.b(viewU) <= i5 && this.f1702r.m(viewU) <= i5) {
                c cVar = (c) viewU.getLayoutParams();
                cVar.getClass();
                if (cVar.f1717e.f1733a.size() == 1) {
                    return;
                }
                f fVar = cVar.f1717e;
                ArrayList<View> arrayList = fVar.f1733a;
                View viewRemove = arrayList.remove(0);
                c cVarH = f.h(viewRemove);
                cVarH.f1717e = null;
                if (arrayList.size() == 0) {
                    fVar.f1735c = Integer.MIN_VALUE;
                }
                if (cVarH.c() || cVarH.b()) {
                    fVar.f1736d -= StaggeredGridLayoutManager.this.f1702r.c(viewRemove);
                }
                fVar.f1734b = Integer.MIN_VALUE;
                d0(viewU, rVar);
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void m0(Rect rect, int i5, int i6) {
        int iG;
        int iG2;
        int iB = B() + A();
        int iZ = z() + C();
        if (this.t == 1) {
            int iHeight = rect.height() + iZ;
            RecyclerView recyclerView = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            iG2 = RecyclerView.l.g(i6, iHeight, recyclerView.getMinimumHeight());
            iG = RecyclerView.l.g(i5, (this.f1704u * this.f1700p) + iB, this.f1614b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iB;
            RecyclerView recyclerView2 = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
            iG = RecyclerView.l.g(i5, iWidth, recyclerView2.getMinimumWidth());
            iG2 = RecyclerView.l.g(i6, (this.f1704u * this.f1700p) + iZ, this.f1614b.getMinimumHeight());
        }
        this.f1614b.setMeasuredDimension(iG, iG2);
    }

    public final boolean w0() {
        int iF0;
        if (v() != 0 && this.C != 0 && this.f1618g) {
            if (this.f1707x) {
                iF0 = G0();
                F0();
            } else {
                iF0 = F0();
                G0();
            }
            if (iF0 == 0 && K0() != null) {
                d dVar = this.B;
                int[] iArr = dVar.f1718a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                dVar.f1719b = null;
                this.f = true;
                g0();
                return true;
            }
        }
        return false;
    }
}
