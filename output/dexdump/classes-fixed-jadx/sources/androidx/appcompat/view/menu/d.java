package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.hoho.android.usbserial.driver.UsbId;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f403a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExpandedMenuView f406e;
    public j.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f407g;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f408a = -1;

        public a() {
            b();
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.Adapter
        public final View getView(int i5, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = d.this.f404c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((k.a) view).c(getItem(i5));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            b();
            super.notifyDataSetChanged();
        }

        public final void b() {
            f fVar = d.this.f405d;
            h hVar = fVar.f434v;
            if (hVar != null) {
                fVar.i();
                ArrayList<h> arrayList = fVar.f424j;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    if (arrayList.get(i5) == hVar) {
                        this.f408a = i5;
                        return;
                    }
                }
            }
            this.f408a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final h getItem(int i5) {
            d dVar = d.this;
            f fVar = dVar.f405d;
            fVar.i();
            ArrayList<h> arrayList = fVar.f424j;
            dVar.getClass();
            int i6 = i5 + 0;
            int i7 = this.f408a;
            if (i7 >= 0 && i6 >= i7) {
                i6++;
            }
            return arrayList.get(i6);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            d dVar = d.this;
            f fVar = dVar.f405d;
            fVar.i();
            int size = fVar.f424j.size();
            dVar.getClass();
            int i5 = size + 0;
            return this.f408a < 0 ? i5 : i5 - 1;
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z5) {
        j.a aVar = this.f;
        if (aVar != null) {
            aVar.a(fVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(Context context, f fVar) {
        if (this.f403a != null) {
            this.f403a = context;
            if (this.f404c == null) {
                this.f404c = LayoutInflater.from(context);
            }
        }
        this.f405d = fVar;
        a aVar = this.f407g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(boolean z5) {
        a aVar = this.f407g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(j.a aVar) {
        this.f = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean m(h hVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        this.f405d.q(this.f407g.getItem(i5), this, 0);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f406e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable k() {
        if (this.f406e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f406e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    public d(Context context) {
        this.f403a = context;
        this.f404c = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean h(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g(mVar);
        Context context = mVar.f416a;
        h.a aVar = new h.a(context);
        AlertController.b bVar = aVar.f201a;
        d dVar = new d(bVar.f168a);
        gVar.f439d = dVar;
        dVar.f = gVar;
        mVar.b(dVar, context);
        d dVar2 = gVar.f439d;
        if (dVar2.f407g == null) {
            dVar2.f407g = dVar2.new a();
        }
        bVar.f182q = dVar2.f407g;
        bVar.f183r = gVar;
        View view = mVar.o;
        if (view != null) {
            bVar.f = view;
        } else {
            bVar.f171d = mVar.f428n;
            bVar.f172e = mVar.f427m;
        }
        bVar.o = gVar;
        androidx.appcompat.app.h hVarA = aVar.a();
        gVar.f438c = hVarA;
        hVarA.setOnDismissListener(gVar);
        WindowManager.LayoutParams attributes = gVar.f438c.getWindow().getAttributes();
        attributes.type = UsbId.VENDOR_ATMEL;
        attributes.flags |= OSSConstants.DEFAULT_STREAM_BUFFER_SIZE;
        gVar.f438c.show();
        j.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.b(mVar);
            return true;
        }
        return true;
    }
}
