package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r extends s {
    public r(RecyclerView.l lVar) {
        super(lVar);
    }

    @Override // androidx.recyclerview.widget.s
    public final int f() {
        return this.f1875a.o;
    }

    @Override // androidx.recyclerview.widget.s
    public final int h() {
        return this.f1875a.z();
    }

    @Override // androidx.recyclerview.widget.s
    public final int i() {
        return this.f1875a.f1624m;
    }

    @Override // androidx.recyclerview.widget.s
    public final int j() {
        return this.f1875a.f1623l;
    }

    @Override // androidx.recyclerview.widget.s
    public final int k() {
        return this.f1875a.C();
    }

    @Override // androidx.recyclerview.widget.s
    public final int m(View view) {
        RecyclerView.l lVar = this.f1875a;
        Rect rect = this.f1877c;
        lVar.G(view, rect);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.s
    public final int n(View view) {
        RecyclerView.l lVar = this.f1875a;
        Rect rect = this.f1877c;
        lVar.G(view, rect);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.s
    public final void o(int i5) {
        this.f1875a.L(i5);
    }

    @Override // androidx.recyclerview.widget.s
    public final int g() {
        RecyclerView.l lVar = this.f1875a;
        return lVar.o - lVar.z();
    }

    @Override // androidx.recyclerview.widget.s
    public final int l() {
        RecyclerView.l lVar = this.f1875a;
        return (lVar.o - lVar.C()) - lVar.z();
    }

    @Override // androidx.recyclerview.widget.s
    public final int b(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        return view.getBottom() + ((RecyclerView.m) view.getLayoutParams()).f1633b.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1633b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1633b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int e(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        return (view.getTop() - ((RecyclerView.m) view.getLayoutParams()).f1633b.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin;
    }
}
