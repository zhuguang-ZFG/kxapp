package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w implements a.InterfaceC0013a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1882a;

    public w(RecyclerView recyclerView) {
        this.f1882a = recyclerView;
    }

    public final void a(a.b bVar) {
        int i5 = bVar.f1743a;
        RecyclerView recyclerView = this.f1882a;
        if (i5 == 1) {
            recyclerView.f1584m.R(bVar.f1744b, bVar.f1746d);
            return;
        }
        if (i5 == 2) {
            recyclerView.f1584m.U(bVar.f1744b, bVar.f1746d);
        } else if (i5 == 4) {
            recyclerView.f1584m.V(bVar.f1744b, bVar.f1746d);
        } else {
            if (i5 != 8) {
                return;
            }
            recyclerView.f1584m.T(bVar.f1744b, bVar.f1746d);
        }
    }

    public final RecyclerView.z b(int i5) {
        RecyclerView recyclerView = this.f1882a;
        int iH = recyclerView.f.h();
        int i6 = 0;
        RecyclerView.z zVar = null;
        while (true) {
            if (i6 >= iH) {
                break;
            }
            RecyclerView.z zVarI = RecyclerView.I(recyclerView.f.g(i6));
            if (zVarI != null && !zVarI.i() && zVarI.f1686c == i5) {
                if (!recyclerView.f.j(zVarI.f1684a)) {
                    zVar = zVarI;
                    break;
                }
                zVar = zVarI;
            }
            i6++;
        }
        if (zVar == null || recyclerView.f.j(zVar.f1684a)) {
            return null;
        }
        return zVar;
    }

    public final void c(int i5, int i6, Object obj) {
        int i7;
        int i8;
        RecyclerView recyclerView = this.f1882a;
        int iH = recyclerView.f.h();
        int i9 = i6 + i5;
        for (int i10 = 0; i10 < iH; i10++) {
            View viewG = recyclerView.f.g(i10);
            RecyclerView.z zVarI = RecyclerView.I(viewG);
            if (zVarI != null && !zVarI.o() && (i8 = zVarI.f1686c) >= i5 && i8 < i9) {
                zVarI.b(2);
                zVarI.a(obj);
                ((RecyclerView.m) viewG.getLayoutParams()).f1634c = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1565c;
        ArrayList<RecyclerView.z> arrayList = rVar.f1644c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                recyclerView.f1575h0 = true;
                return;
            }
            RecyclerView.z zVar = arrayList.get(size);
            if (zVar != null && (i7 = zVar.f1686c) >= i5 && i7 < i9) {
                zVar.b(2);
                rVar.e(size);
            }
        }
    }

    public final void d(int i5, int i6) {
        RecyclerView recyclerView = this.f1882a;
        int iH = recyclerView.f.h();
        for (int i7 = 0; i7 < iH; i7++) {
            RecyclerView.z zVarI = RecyclerView.I(recyclerView.f.g(i7));
            if (zVarI != null && !zVarI.o() && zVarI.f1686c >= i5) {
                zVarI.l(i6, false);
                recyclerView.f1568d0.f = true;
            }
        }
        ArrayList<RecyclerView.z> arrayList = recyclerView.f1565c.f1644c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView.z zVar = arrayList.get(i8);
            if (zVar != null && zVar.f1686c >= i5) {
                zVar.l(i6, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1573g0 = true;
    }

    public final void e(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f1882a;
        int iH = recyclerView.f.h();
        int i14 = -1;
        if (i5 < i6) {
            i8 = i5;
            i7 = i6;
            i9 = -1;
        } else {
            i7 = i5;
            i8 = i6;
            i9 = 1;
        }
        for (int i15 = 0; i15 < iH; i15++) {
            RecyclerView.z zVarI = RecyclerView.I(recyclerView.f.g(i15));
            if (zVarI != null && (i13 = zVarI.f1686c) >= i8 && i13 <= i7) {
                if (i13 == i5) {
                    zVarI.l(i6 - i5, false);
                } else {
                    zVarI.l(i9, false);
                }
                recyclerView.f1568d0.f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.f1565c;
        rVar.getClass();
        if (i5 < i6) {
            i11 = i5;
            i10 = i6;
        } else {
            i10 = i5;
            i11 = i6;
            i14 = 1;
        }
        ArrayList<RecyclerView.z> arrayList = rVar.f1644c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            RecyclerView.z zVar = arrayList.get(i16);
            if (zVar != null && (i12 = zVar.f1686c) >= i11 && i12 <= i10) {
                if (i12 == i5) {
                    zVar.l(i6 - i5, false);
                } else {
                    zVar.l(i14, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1573g0 = true;
    }
}
