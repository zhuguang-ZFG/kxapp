package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q extends s {
    public q(RecyclerView.l lVar) {
        super(lVar);
    }

    @Override // androidx.recyclerview.widget.s
    public final int f() {
        return this.f1875a.f1625n;
    }

    @Override // androidx.recyclerview.widget.s
    public final int h() {
        return this.f1875a.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int i() {
        return this.f1875a.f1623l;
    }

    @Override // androidx.recyclerview.widget.s
    public final int j() {
        return this.f1875a.f1624m;
    }

    @Override // androidx.recyclerview.widget.s
    public final int k() {
        return this.f1875a.A();
    }

    @Override // androidx.recyclerview.widget.s
    public final int m(View view) {
        RecyclerView.l lVar = this.f1875a;
        Rect rect = this.f1877c;
        lVar.G(view, rect);
        return rect.right;
    }

    @Override // androidx.recyclerview.widget.s
    public final int n(View view) {
        RecyclerView.l lVar = this.f1875a;
        Rect rect = this.f1877c;
        lVar.G(view, rect);
        return rect.left;
    }

    @Override // androidx.recyclerview.widget.s
    public final void o(int i5) {
        this.f1875a.K(i5);
    }

    @Override // androidx.recyclerview.widget.s
    public final int g() {
        RecyclerView.l lVar = this.f1875a;
        return lVar.f1625n - lVar.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int l() {
        RecyclerView.l lVar = this.f1875a;
        return (lVar.f1625n - lVar.A()) - lVar.B();
    }

    @Override // androidx.recyclerview.widget.s
    public final int b(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        return view.getRight() + ((RecyclerView.m) view.getLayoutParams()).f1633b.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1633b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        Rect rect = ((RecyclerView.m) view.getLayoutParams()).f1633b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public final int e(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        this.f1875a.getClass();
        return (view.getLeft() - ((RecyclerView.m) view.getLayoutParams()).f1633b.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin;
    }
}
