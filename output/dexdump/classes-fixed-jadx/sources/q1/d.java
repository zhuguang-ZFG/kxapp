package q1;

import a1.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import java.lang.ref.WeakReference;
import t0.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4490a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4491c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4492d;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0062a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4493a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p1.g f4494c;

        /* JADX INFO: renamed from: q1.d$a$a, reason: collision with other inner class name */
        public static class C0062a implements Parcelable.Creator<a> {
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
            this.f4493a = parcel.readInt();
            this.f4494c = (p1.g) parcel.readParcelable(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f4493a);
            parcel.writeParcelable(this.f4494c, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f4492d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean h(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean m(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(Context context, androidx.appcompat.view.menu.f fVar) {
        this.f4490a.t = fVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        int i5;
        boolean z5;
        int iMax;
        if (parcelable instanceof a) {
            c cVar = this.f4490a;
            a aVar = (a) parcelable;
            int i6 = aVar.f4493a;
            int size = cVar.t.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                MenuItem item = cVar.t.getItem(i7);
                if (i6 == item.getItemId()) {
                    cVar.f4478h = i6;
                    cVar.f4479i = i7;
                    item.setChecked(true);
                    break;
                }
                i7++;
            }
            Context context = this.f4490a.getContext();
            p1.g gVar = aVar.f4494c;
            SparseArray<a1.a> sparseArray = new SparseArray<>(gVar.size());
            for (int i8 = 0; i8 < gVar.size(); i8++) {
                int iKeyAt = gVar.keyAt(i8);
                a.C0000a c0000a = (a.C0000a) gVar.valueAt(i8);
                if (c0000a == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                a1.a aVar2 = new a1.a(context);
                int i9 = c0000a.f;
                a.C0000a c0000a2 = aVar2.f23i;
                int i10 = c0000a2.f;
                p1.j jVar = aVar2.f19d;
                if (i10 != i9) {
                    c0000a2.f = i9;
                    i5 = iKeyAt;
                    aVar2.f26l = ((int) Math.pow(10.0d, ((double) i9) - 1.0d)) - 1;
                    z5 = true;
                    jVar.f4284d = true;
                    aVar2.g();
                    aVar2.invalidateSelf();
                    c0000a = c0000a;
                } else {
                    i5 = iKeyAt;
                    z5 = true;
                }
                int i11 = c0000a.f34e;
                if (i11 != -1 && c0000a2.f34e != (iMax = Math.max(0, i11))) {
                    c0000a2.f34e = iMax;
                    jVar.f4284d = z5;
                    aVar2.g();
                    aVar2.invalidateSelf();
                }
                int i12 = c0000a.f31a;
                c0000a2.f31a = i12;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(i12);
                v1.f fVar = aVar2.f18c;
                if (fVar.f5220a.f5242c != colorStateListValueOf) {
                    fVar.j(colorStateListValueOf);
                    aVar2.invalidateSelf();
                }
                int i13 = c0000a.f32c;
                c0000a2.f32c = i13;
                if (jVar.f4281a.getColor() != i13) {
                    jVar.f4281a.setColor(i13);
                    aVar2.invalidateSelf();
                }
                int i14 = c0000a.f38j;
                if (c0000a2.f38j != i14) {
                    c0000a2.f38j = i14;
                    WeakReference<View> weakReference = aVar2.f29p;
                    if (weakReference != null && weakReference.get() != null) {
                        View view = aVar2.f29p.get();
                        WeakReference<FrameLayout> weakReference2 = aVar2.f30q;
                        aVar2.f(view, weakReference2 != null ? weakReference2.get() : null);
                    }
                }
                c0000a2.f40l = c0000a.f40l;
                aVar2.g();
                c0000a2.f41m = c0000a.f41m;
                aVar2.g();
                c0000a2.f42n = c0000a.f42n;
                aVar2.g();
                c0000a2.o = c0000a.o;
                aVar2.g();
                boolean z6 = c0000a.f39k;
                aVar2.setVisible(z6, false);
                c0000a2.f39k = z6;
                sparseArray.put(i5, aVar2);
            }
            this.f4490a.setBadgeDrawables(sparseArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(boolean z5) {
        if (this.f4491c) {
            return;
        }
        if (z5) {
            this.f4490a.a();
            return;
        }
        c cVar = this.f4490a;
        androidx.appcompat.view.menu.f fVar = cVar.t;
        if (fVar == null || cVar.f4477g == null) {
            return;
        }
        int size = fVar.size();
        if (size != cVar.f4477g.length) {
            cVar.a();
            return;
        }
        int i5 = cVar.f4478h;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = cVar.t.getItem(i6);
            if (item.isChecked()) {
                cVar.f4478h = item.getItemId();
                cVar.f4479i = i6;
            }
        }
        if (i5 != cVar.f4478h) {
            l.a(cVar, cVar.f4473a);
        }
        int i7 = cVar.f;
        boolean z6 = i7 != -1 ? i7 == 0 : cVar.t.l().size() > 3;
        for (int i8 = 0; i8 < size; i8++) {
            cVar.f4488s.f4491c = true;
            cVar.f4477g[i8].setLabelVisibilityMode(cVar.f);
            cVar.f4477g[i8].setShifting(z6);
            cVar.f4477g[i8].c((h) cVar.t.getItem(i8));
            cVar.f4488s.f4491c = false;
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable k() {
        a aVar = new a();
        aVar.f4493a = this.f4490a.getSelectedItemId();
        SparseArray<a1.a> badgeDrawables = this.f4490a.getBadgeDrawables();
        p1.g gVar = new p1.g();
        for (int i5 = 0; i5 < badgeDrawables.size(); i5++) {
            int iKeyAt = badgeDrawables.keyAt(i5);
            a1.a aVarValueAt = badgeDrawables.valueAt(i5);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            gVar.put(iKeyAt, aVarValueAt.f23i);
        }
        aVar.f4494c = gVar;
        return aVar;
    }
}
