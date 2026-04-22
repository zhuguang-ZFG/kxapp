package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements Runnable {
    public static final ThreadLocal<m> f = new ThreadLocal<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f1845g = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1848d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView> f1846a = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<c> f1849e = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f1857d;
            int i5 = 1;
            if ((recyclerView == null) == (cVar4.f1857d == null)) {
                boolean z5 = cVar3.f1854a;
                if (z5 == cVar4.f1854a) {
                    int i6 = cVar4.f1855b - cVar3.f1855b;
                    if (i6 != 0) {
                        return i6;
                    }
                    int i7 = cVar3.f1856c - cVar4.f1856c;
                    if (i7 != 0) {
                        return i7;
                    }
                    return 0;
                }
                if (z5) {
                }
            } else if (recyclerView != null) {
                i5 = -1;
            }
            return i5;
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.l.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f1852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1853d;

        public final void a(int i5, int i6) {
            if (i5 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i6 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i7 = this.f1853d * 2;
            int[] iArr = this.f1852c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f1852c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i7 >= iArr.length) {
                int[] iArr3 = new int[i7 * 2];
                this.f1852c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f1852c;
            iArr4[i7] = i5;
            iArr4[i7 + 1] = i6;
            this.f1853d++;
        }

        public final void b(RecyclerView recyclerView, boolean z5) {
            this.f1853d = 0;
            int[] iArr = this.f1852c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.l lVar = recyclerView.f1584m;
            if (recyclerView.f1582l == null || lVar == null || !lVar.f1620i) {
                return;
            }
            if (!z5) {
                if (!(!recyclerView.f1593s || recyclerView.f1600z || recyclerView.f1569e.g())) {
                    lVar.h(this.f1850a, this.f1851b, recyclerView.f1568d0, this);
                }
            } else if (!recyclerView.f1569e.g()) {
                lVar.i(recyclerView.f1582l.a(), this);
            }
            int i5 = this.f1853d;
            if (i5 > lVar.f1621j) {
                lVar.f1621j = i5;
                lVar.f1622k = z5;
                recyclerView.f1565c.k();
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f1857d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1858e;
    }

    public static RecyclerView.z c(RecyclerView recyclerView, int i5, long j5) {
        boolean z5;
        int iH = recyclerView.f.h();
        int i6 = 0;
        while (true) {
            if (i6 >= iH) {
                z5 = false;
                break;
            }
            RecyclerView.z zVarI = RecyclerView.I(recyclerView.f.g(i6));
            if (zVarI.f1686c == i5 && !zVarI.g()) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5) {
            return null;
        }
        RecyclerView.r rVar = recyclerView.f1565c;
        try {
            recyclerView.O();
            RecyclerView.z zVarI2 = rVar.i(j5, i5);
            if (zVarI2 != null) {
                if (!zVarI2.f() || zVarI2.g()) {
                    rVar.a(zVarI2, false);
                } else {
                    rVar.f(zVarI2.f1684a);
                }
            }
            return zVarI2;
        } finally {
            recyclerView.P(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j5) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.f1846a;
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView3 = arrayList.get(i6);
            if (recyclerView3.getWindowVisibility() == 0) {
                b bVar = recyclerView3.f1566c0;
                bVar.b(recyclerView3, false);
                i5 += bVar.f1853d;
            }
        }
        ArrayList<c> arrayList2 = this.f1849e;
        arrayList2.ensureCapacity(i5);
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView4 = arrayList.get(i8);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar2 = recyclerView4.f1566c0;
                int iAbs = Math.abs(bVar2.f1851b) + Math.abs(bVar2.f1850a);
                for (int i9 = 0; i9 < bVar2.f1853d * 2; i9 += 2) {
                    if (i7 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i7);
                    }
                    int[] iArr = bVar2.f1852c;
                    int i10 = iArr[i9 + 1];
                    cVar2.f1854a = i10 <= iAbs;
                    cVar2.f1855b = iAbs;
                    cVar2.f1856c = i10;
                    cVar2.f1857d = recyclerView4;
                    cVar2.f1858e = iArr[i9];
                    i7++;
                }
            }
        }
        Collections.sort(arrayList2, f1845g);
        for (int i11 = 0; i11 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i11)).f1857d) != null; i11++) {
            RecyclerView.z zVarC = c(recyclerView, cVar.f1858e, cVar.f1854a ? Long.MAX_VALUE : j5);
            if (zVarC != null && zVarC.f1685b != null && zVarC.f() && !zVarC.g() && (recyclerView2 = zVarC.f1685b.get()) != null) {
                if (recyclerView2.f1600z && recyclerView2.f.h() != 0) {
                    RecyclerView.i iVar = recyclerView2.I;
                    if (iVar != null) {
                        iVar.e();
                    }
                    RecyclerView.l lVar = recyclerView2.f1584m;
                    RecyclerView.r rVar = recyclerView2.f1565c;
                    if (lVar != null) {
                        lVar.b0(rVar);
                        recyclerView2.f1584m.c0(rVar);
                    }
                    rVar.f1642a.clear();
                    rVar.d();
                }
                b bVar3 = recyclerView2.f1566c0;
                bVar3.b(recyclerView2, true);
                if (bVar3.f1853d != 0) {
                    try {
                        int i12 = c0.b.f1960a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.w wVar = recyclerView2.f1568d0;
                        RecyclerView.d dVar = recyclerView2.f1582l;
                        wVar.f1667d = 1;
                        wVar.f1668e = dVar.a();
                        wVar.f1669g = false;
                        wVar.f1670h = false;
                        wVar.f1671i = false;
                        for (int i13 = 0; i13 < bVar3.f1853d * 2; i13 += 2) {
                            c(recyclerView2, bVar3.f1852c[i13], j5);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i14 = c0.b.f1960a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            cVar.f1854a = false;
            cVar.f1855b = 0;
            cVar.f1856c = 0;
            cVar.f1857d = null;
            cVar.f1858e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i5 = c0.b.f1960a;
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f1846a;
            if (arrayList.isEmpty()) {
                this.f1847c = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i6 = 0; i6 < size; i6++) {
                RecyclerView recyclerView = arrayList.get(i6);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1847c = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1848d);
                this.f1847c = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f1847c = 0L;
            int i7 = c0.b.f1960a;
            Trace.endSection();
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i5, int i6) {
        if (recyclerView.isAttachedToWindow() && this.f1847c == 0) {
            this.f1847c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f1566c0;
        bVar.f1850a = i5;
        bVar.f1851b = i6;
    }
}
