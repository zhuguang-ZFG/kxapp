package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f410a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f411c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f413e;
    public final LayoutInflater f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f414g;

    public e(f fVar, LayoutInflater layoutInflater, boolean z5, int i5) {
        this.f413e = z5;
        this.f = layoutInflater;
        this.f410a = fVar;
        this.f414g = i5;
        b();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        boolean z5 = false;
        if (view == null) {
            view = this.f.inflate(this.f414g, viewGroup, false);
        }
        int i6 = getItem(i5).f441b;
        int i7 = i5 - 1;
        int i8 = i7 >= 0 ? getItem(i7).f441b : i6;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f410a.m() && i6 != i8) {
            z5 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z5);
        k.a aVar = (k.a) view;
        if (this.f412d) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i5));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }

    public final void b() {
        f fVar = this.f410a;
        h hVar = fVar.f434v;
        if (hVar != null) {
            fVar.i();
            ArrayList<h> arrayList = fVar.f424j;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (arrayList.get(i5) == hVar) {
                    this.f411c = i5;
                    return;
                }
            }
        }
        this.f411c = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h getItem(int i5) {
        ArrayList<h> arrayListL;
        boolean z5 = this.f413e;
        f fVar = this.f410a;
        if (z5) {
            fVar.i();
            arrayListL = fVar.f424j;
        } else {
            arrayListL = fVar.l();
        }
        int i6 = this.f411c;
        if (i6 >= 0 && i5 >= i6) {
            i5++;
        }
        return arrayListL.get(i5);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<h> arrayListL;
        boolean z5 = this.f413e;
        f fVar = this.f410a;
        if (z5) {
            fVar.i();
            arrayListL = fVar.f424j;
        } else {
            arrayListL = fVar.l();
        }
        int i5 = this.f411c;
        int size = arrayListL.size();
        return i5 < 0 ? size : size - 1;
    }
}
