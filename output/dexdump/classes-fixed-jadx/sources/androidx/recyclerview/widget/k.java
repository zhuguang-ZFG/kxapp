package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f1796s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1797h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1798i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<b> f1799j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<a> f1800k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<ArrayList<RecyclerView.z>> f1801l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<ArrayList<b>> f1802m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<ArrayList<a>> f1803n = new ArrayList<>();
    public final ArrayList<RecyclerView.z> o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1804p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1805q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<RecyclerView.z> f1806r = new ArrayList<>();

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView.z f1812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1816e;

        public b(RecyclerView.z zVar, int i5, int i6, int i7, int i8) {
            this.f1812a = zVar;
            this.f1813b = i5;
            this.f1814c = i6;
            this.f1815d = i7;
            this.f1816e = i8;
        }
    }

    public static void h(ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((RecyclerView.z) arrayList.get(size)).f1684a.animate().cancel();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final boolean f() {
        return (this.f1798i.isEmpty() && this.f1800k.isEmpty() && this.f1799j.isEmpty() && this.f1797h.isEmpty() && this.f1804p.isEmpty() && this.f1805q.isEmpty() && this.o.isEmpty() && this.f1806r.isEmpty() && this.f1802m.isEmpty() && this.f1801l.isEmpty() && this.f1803n.isEmpty()) ? false : true;
    }

    public final void j(RecyclerView.z zVar, ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            a aVar = (a) arrayList.get(size);
            if (k(aVar, zVar) && aVar.f1807a == null && aVar.f1808b == null) {
                arrayList.remove(aVar);
            }
        }
    }

    public final void l(RecyclerView.z zVar) {
        if (f1796s == null) {
            f1796s = new ValueAnimator().getInterpolator();
        }
        zVar.f1684a.animate().setInterpolator(f1796s);
        d(zVar);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.z f1807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.z f1808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1811e;
        public final int f;

        public final String toString() {
            return "ChangeInfo{oldHolder=" + this.f1807a + ", newHolder=" + this.f1808b + ", fromX=" + this.f1809c + ", fromY=" + this.f1810d + ", toX=" + this.f1811e + ", toY=" + this.f + '}';
        }

        public a(RecyclerView.z zVar, RecyclerView.z zVar2, int i5, int i6, int i7, int i8) {
            this.f1807a = zVar;
            this.f1808b = zVar2;
            this.f1809c = i5;
            this.f1810d = i6;
            this.f1811e = i7;
            this.f = i8;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final void d(RecyclerView.z zVar) {
        View view = zVar.f1684a;
        view.animate().cancel();
        ArrayList<b> arrayList = this.f1799j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f1812a == zVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(zVar);
                arrayList.remove(size);
            }
        }
        j(zVar, this.f1800k);
        if (this.f1797h.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        if (this.f1798i.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.f1803n;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<a> arrayList3 = arrayList2.get(size2);
            j(zVar, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<b>> arrayList4 = this.f1802m;
        int size3 = arrayList4.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<b> arrayList5 = arrayList4.get(size3);
            int size4 = arrayList5.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (arrayList5.get(size4).f1812a == zVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(zVar);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.z>> arrayList6 = this.f1801l;
        int size5 = arrayList6.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.f1805q.remove(zVar);
                this.o.remove(zVar);
                this.f1806r.remove(zVar);
                this.f1804p.remove(zVar);
                i();
                return;
            }
            ArrayList<RecyclerView.z> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(zVar)) {
                view.setAlpha(1.0f);
                c(zVar);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final void e() {
        ArrayList<b> arrayList = this.f1799j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            View view = bVar.f1812a.f1684a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.f1812a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.z> arrayList2 = this.f1797h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.z> arrayList3 = this.f1798i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.z zVar = arrayList3.get(size3);
            zVar.f1684a.setAlpha(1.0f);
            c(zVar);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.f1800k;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            a aVar = arrayList4.get(size4);
            RecyclerView.z zVar2 = aVar.f1807a;
            if (zVar2 != null) {
                k(aVar, zVar2);
            }
            RecyclerView.z zVar3 = aVar.f1808b;
            if (zVar3 != null) {
                k(aVar, zVar3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList<ArrayList<b>> arrayList5 = this.f1802m;
            int size5 = arrayList5.size();
            while (true) {
                size5--;
                if (size5 < 0) {
                    break;
                }
                ArrayList<b> arrayList6 = arrayList5.get(size5);
                int size6 = arrayList6.size();
                while (true) {
                    size6--;
                    if (size6 >= 0) {
                        b bVar2 = arrayList6.get(size6);
                        View view2 = bVar2.f1812a.f1684a;
                        view2.setTranslationY(0.0f);
                        view2.setTranslationX(0.0f);
                        c(bVar2.f1812a);
                        arrayList6.remove(size6);
                        if (arrayList6.isEmpty()) {
                            arrayList5.remove(arrayList6);
                        }
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.z>> arrayList7 = this.f1801l;
            int size7 = arrayList7.size();
            while (true) {
                size7--;
                if (size7 < 0) {
                    break;
                }
                ArrayList<RecyclerView.z> arrayList8 = arrayList7.get(size7);
                int size8 = arrayList8.size();
                while (true) {
                    size8--;
                    if (size8 >= 0) {
                        RecyclerView.z zVar4 = arrayList8.get(size8);
                        zVar4.f1684a.setAlpha(1.0f);
                        c(zVar4);
                        arrayList8.remove(size8);
                        if (arrayList8.isEmpty()) {
                            arrayList7.remove(arrayList8);
                        }
                    }
                }
            }
            ArrayList<ArrayList<a>> arrayList9 = this.f1803n;
            int size9 = arrayList9.size();
            while (true) {
                size9--;
                if (size9 < 0) {
                    break;
                }
                ArrayList<a> arrayList10 = arrayList9.get(size9);
                int size10 = arrayList10.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        a aVar2 = arrayList10.get(size10);
                        RecyclerView.z zVar5 = aVar2.f1807a;
                        if (zVar5 != null) {
                            k(aVar2, zVar5);
                        }
                        RecyclerView.z zVar6 = aVar2.f1808b;
                        if (zVar6 != null) {
                            k(aVar2, zVar6);
                        }
                        if (arrayList10.isEmpty()) {
                            arrayList9.remove(arrayList10);
                        }
                    }
                }
            }
            h(this.f1805q);
            h(this.f1804p);
            h(this.o);
            h(this.f1806r);
            ArrayList<RecyclerView.i.a> arrayList11 = this.f1606b;
            int size11 = arrayList11.size();
            for (int i5 = 0; i5 < size11; i5++) {
                arrayList11.get(i5).a();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.z
    public final boolean g(RecyclerView.z zVar, int i5, int i6, int i7, int i8) {
        View view = zVar.f1684a;
        int translationX = i5 + ((int) view.getTranslationX());
        int translationY = i6 + ((int) zVar.f1684a.getTranslationY());
        l(zVar);
        int i9 = i7 - translationX;
        int i10 = i8 - translationY;
        if (i9 == 0 && i10 == 0) {
            c(zVar);
            return false;
        }
        if (i9 != 0) {
            view.setTranslationX(-i9);
        }
        if (i10 != 0) {
            view.setTranslationY(-i10);
        }
        this.f1799j.add(new b(zVar, translationX, translationY, i7, i8));
        return true;
    }

    public final boolean k(a aVar, RecyclerView.z zVar) {
        if (aVar.f1808b == zVar) {
            aVar.f1808b = null;
        } else {
            if (aVar.f1807a != zVar) {
                return false;
            }
            aVar.f1807a = null;
        }
        zVar.f1684a.setAlpha(1.0f);
        View view = zVar.f1684a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(zVar);
        return true;
    }

    public final void i() {
        if (!f()) {
            ArrayList<RecyclerView.i.a> arrayList = this.f1606b;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.get(i5).a();
            }
            arrayList.clear();
        }
    }
}
