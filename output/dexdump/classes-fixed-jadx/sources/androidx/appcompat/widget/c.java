package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends androidx.appcompat.view.menu.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f732n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f736s;
    public final SparseBooleanArray t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public e f737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RunnableC0008c f739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b f740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f742z;

    public class a extends androidx.appcompat.view.menu.i {
        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c cVar = c.this;
            cVar.f738v = null;
            cVar.f742z = 0;
            super.c();
        }

        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false);
            if (!((mVar.A.f460x & 32) == 32)) {
                View view2 = c.this.f729k;
                this.f = view2 == null ? (View) c.this.f370i : view2;
            }
            f fVar = c.this.f741y;
            this.f471i = fVar;
            i.d dVar = this.f472j;
            if (dVar != null) {
                dVar.l(fVar);
            }
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class RunnableC0008c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f745a;

        public RunnableC0008c(e eVar) {
            this.f745a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a aVar;
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f366d;
            if (fVar != null && (aVar = fVar.f420e) != null) {
                aVar.b(fVar);
            }
            View view = (View) cVar.f370i;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f745a;
                boolean z5 = true;
                if (!eVar.b()) {
                    if (eVar.f == null) {
                        z5 = false;
                    } else {
                        eVar.d(0, 0, false, false);
                    }
                }
                if (z5) {
                    cVar.f737u = eVar;
                }
            }
            cVar.f739w = null;
        }
    }

    public class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.f fVar, d dVar) {
            super(context, fVar, dVar, true);
            this.f469g = 8388613;
            f fVar2 = c.this.f741y;
            this.f471i = fVar2;
            i.d dVar2 = this.f472j;
            if (dVar2 != null) {
                dVar2.l(fVar2);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            c cVar = c.this;
            androidx.appcompat.view.menu.f fVar = cVar.f366d;
            if (fVar != null) {
                fVar.c(true);
            }
            cVar.f737u = null;
            super.c();
        }
    }

    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
            if (fVar instanceof androidx.appcompat.view.menu.m) {
                fVar.k().c(false);
            }
            j.a aVar = c.this.f;
            if (aVar != null) {
                aVar.a(fVar, z5);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            c cVar = c.this;
            if (fVar == cVar.f366d) {
                return false;
            }
            cVar.f742z = ((androidx.appcompat.view.menu.m) fVar).A.f440a;
            j.a aVar = cVar.f;
            if (aVar != null) {
                return aVar.b(fVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f751a;

        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i5) {
                return new g[i5];
            }
        }

        public g() {
        }

        public g(Parcel parcel) {
            this.f751a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f751a);
        }
    }

    public c(Context context) {
        super(context);
        this.t = new SparseBooleanArray();
        this.f741y = new f();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        int i5;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i5 = ((g) parcelable).f751a) > 0 && (menuItemFindItem = this.f366d.findItem(i5)) != null) {
            h((androidx.appcompat.view.menu.m) menuItemFindItem.getSubMenu());
        }
    }

    public final boolean g() {
        e eVar = this.f737u;
        return eVar != null && eVar.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable k() {
        g gVar = new g();
        gVar.f751a = this.f742z;
        return gVar;
    }

    public class d extends n implements ActionMenuView.a {

        public class a extends j0 {
            public a(View view) {
                super(view);
            }

            @Override // androidx.appcompat.widget.j0
            public final i.f b() {
                e eVar = c.this.f737u;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.j0
            public final boolean c() {
                c.this.n();
                return true;
            }

            @Override // androidx.appcompat.widget.j0
            public final boolean d() {
                c cVar = c.this;
                if (cVar.f739w != null) {
                    return false;
                }
                cVar.d();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            c1.a(getContentDescription(), this);
            setOnTouchListener(new a(this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean b() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.n();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i5, int i6, int i7, int i8) {
            boolean frame = super.setFrame(i5, i6, i7, i8);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public final boolean d() {
        Object obj;
        RunnableC0008c runnableC0008c = this.f739w;
        if (runnableC0008c != null && (obj = this.f370i) != null) {
            ((View) obj).removeCallbacks(runnableC0008c);
            this.f739w = null;
            return true;
        }
        e eVar = this.f737u;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f472j.dismiss();
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(Context context, androidx.appcompat.view.menu.f fVar) {
        this.f365c = context;
        LayoutInflater.from(context);
        this.f366d = fVar;
        Resources resources = context.getResources();
        if (!this.o) {
            this.f732n = true;
        }
        int i5 = 2;
        this.f733p = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i6 > 600 || ((i6 > 960 && i7 > 720) || (i6 > 720 && i7 > 960))) {
            i5 = 5;
        } else if (i6 >= 500 || ((i6 > 640 && i7 > 480) || (i6 > 480 && i7 > 640))) {
            i5 = 4;
        } else if (i6 >= 360) {
            i5 = 3;
        }
        this.f735r = i5;
        int measuredWidth = this.f733p;
        if (this.f732n) {
            if (this.f729k == null) {
                d dVar = new d(this.f364a);
                this.f729k = dVar;
                if (this.f731m) {
                    dVar.setImageDrawable(this.f730l);
                    this.f730l = null;
                    this.f731m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f729k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f729k.getMeasuredWidth();
        } else {
            this.f729k = null;
        }
        this.f734q = measuredWidth;
        float f5 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final void i(boolean z5) {
        int i5;
        boolean z6;
        ViewGroup viewGroup = (ViewGroup) this.f370i;
        ArrayList<androidx.appcompat.view.menu.h> arrayList = null;
        boolean z7 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.f fVar = this.f366d;
            if (fVar != null) {
                fVar.i();
                ArrayList<androidx.appcompat.view.menu.h> arrayListL = this.f366d.l();
                int size = arrayListL.size();
                i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    androidx.appcompat.view.menu.h hVar = arrayListL.get(i6);
                    if ((hVar.f460x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i5);
                        androidx.appcompat.view.menu.h itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                        View viewB = b(hVar, childAt, viewGroup);
                        if (hVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.f370i).addView(viewB, i5);
                        }
                        i5++;
                    }
                }
            } else {
                i5 = 0;
            }
            while (i5 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i5) == this.f729k) {
                    z6 = false;
                } else {
                    viewGroup.removeViewAt(i5);
                    z6 = true;
                }
                if (!z6) {
                    i5++;
                }
            }
        }
        ((View) this.f370i).requestLayout();
        androidx.appcompat.view.menu.f fVar2 = this.f366d;
        if (fVar2 != null) {
            fVar2.i();
            ArrayList<androidx.appcompat.view.menu.h> arrayList2 = fVar2.f423i;
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                g0.b bVar = arrayList2.get(i7).A;
            }
        }
        androidx.appcompat.view.menu.f fVar3 = this.f366d;
        if (fVar3 != null) {
            fVar3.i();
            arrayList = fVar3.f424j;
        }
        if (this.f732n && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z7 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z7 = true;
            }
        }
        d dVar = this.f729k;
        if (z7) {
            if (dVar == null) {
                this.f729k = new d(this.f364a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f729k.getParent();
            if (viewGroup3 != this.f370i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f729k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f370i;
                d dVar2 = this.f729k;
                actionMenuView.getClass();
                ActionMenuView.c cVar = new ActionMenuView.c();
                ((LinearLayout.LayoutParams) cVar).gravity = 16;
                cVar.f550a = true;
                actionMenuView.addView(dVar2, cVar);
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f370i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f729k);
            }
        }
        ((ActionMenuView) this.f370i).setOverflowReserved(this.f732n);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j() {
        ArrayList<androidx.appcompat.view.menu.h> arrayListL;
        int size;
        int i5;
        boolean z5;
        c cVar = this;
        androidx.appcompat.view.menu.f fVar = cVar.f366d;
        if (fVar != null) {
            arrayListL = fVar.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i6 = cVar.f735r;
        int i7 = cVar.f734q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f370i;
        int i8 = 0;
        boolean z6 = false;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = 2;
            z5 = true;
            if (i8 >= size) {
                break;
            }
            androidx.appcompat.view.menu.h hVar = arrayListL.get(i8);
            int i11 = hVar.f461y;
            if ((i11 & 2) == 2) {
                i9++;
            } else if ((i11 & 1) == 1) {
                i10++;
            } else {
                z6 = true;
            }
            if (cVar.f736s && hVar.C) {
                i6 = 0;
            }
            i8++;
        }
        if (cVar.f732n && (z6 || i10 + i9 > i6)) {
            i6--;
        }
        int i12 = i6 - i9;
        SparseBooleanArray sparseBooleanArray = cVar.t;
        sparseBooleanArray.clear();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            androidx.appcompat.view.menu.h hVar2 = arrayListL.get(i13);
            int i15 = hVar2.f461y;
            boolean z7 = (i15 & 2) == i5;
            int i16 = hVar2.f441b;
            if (z7) {
                View viewB = cVar.b(hVar2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                if (i16 != 0) {
                    sparseBooleanArray.put(i16, z5);
                }
                hVar2.f(z5);
            } else if ((i15 & 1) == z5) {
                boolean z8 = sparseBooleanArray.get(i16);
                boolean z9 = (i12 > 0 || z8) && i7 > 0;
                if (z9) {
                    View viewB2 = cVar.b(hVar2, null, viewGroup);
                    viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i7 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z9 &= i7 + i14 > 0;
                }
                if (z9 && i16 != 0) {
                    sparseBooleanArray.put(i16, true);
                } else if (z8) {
                    sparseBooleanArray.put(i16, false);
                    for (int i17 = 0; i17 < i13; i17++) {
                        androidx.appcompat.view.menu.h hVar3 = arrayListL.get(i17);
                        if (hVar3.f441b == i16) {
                            if ((hVar3.f460x & 32) == 32) {
                                i12++;
                            }
                            hVar3.f(false);
                        }
                    }
                }
                if (z9) {
                    i12--;
                }
                hVar2.f(z9);
            } else {
                hVar2.f(false);
                i13++;
                i5 = 2;
                cVar = this;
                z5 = true;
            }
            i13++;
            i5 = 2;
            cVar = this;
            z5 = true;
        }
        return true;
    }

    public final boolean n() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.f732n || g() || (fVar = this.f366d) == null || this.f370i == null || this.f739w != null) {
            return false;
        }
        fVar.i();
        if (fVar.f424j.isEmpty()) {
            return false;
        }
        RunnableC0008c runnableC0008c = new RunnableC0008c(new e(this.f365c, this.f366d, this.f729k));
        this.f739w = runnableC0008c;
        ((View) this.f370i).post(runnableC0008c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
        d();
        a aVar = this.f738v;
        if (aVar != null && aVar.b()) {
            aVar.f472j.dismiss();
        }
        j.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a(fVar, z5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(androidx.appcompat.view.menu.h hVar, View view, ViewGroup viewGroup) {
        k.a aVar;
        View actionView = hVar.getActionView();
        int i5 = 0;
        if (actionView == null || hVar.e()) {
            if (view instanceof k.a) {
                aVar = (k.a) view;
            } else {
                aVar = (k.a) this.f367e.inflate(this.f369h, viewGroup, false);
            }
            aVar.c(hVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f370i);
            if (this.f740x == null) {
                this.f740x = new b();
            }
            actionMenuItemView.setPopupCallback(this.f740x);
            actionView = (View) aVar;
        }
        if (hVar.C) {
            i5 = 8;
        }
        actionView.setVisibility(i5);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public final boolean h(androidx.appcompat.view.menu.m mVar) {
        View childAt;
        boolean z5;
        boolean z6 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (true) {
            androidx.appcompat.view.menu.f fVar = mVar2.f495z;
            if (fVar == this.f366d) {
                break;
            }
            mVar2 = (androidx.appcompat.view.menu.m) fVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f370i;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                childAt = viewGroup.getChildAt(i5);
                if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == mVar2.A) {
                    break;
                }
            }
            childAt = 0;
        } else {
            childAt = 0;
        }
        if (childAt == 0) {
            return false;
        }
        this.f742z = mVar.A.f440a;
        int size = mVar.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                MenuItem item = mVar.getItem(i6);
                if (item.isVisible() && item.getIcon() != null) {
                    z5 = true;
                    break;
                }
                i6++;
            } else {
                z5 = false;
                break;
            }
        }
        a aVar = new a(this.f365c, mVar, childAt);
        this.f738v = aVar;
        aVar.f470h = z5;
        i.d dVar = aVar.f472j;
        if (dVar != null) {
            dVar.q(z5);
        }
        a aVar2 = this.f738v;
        if (aVar2.b()) {
            z6 = true;
        } else if (aVar2.f != null) {
            aVar2.d(0, 0, false, false);
            z6 = true;
        }
        if (z6) {
            j.a aVar3 = this.f;
            if (aVar3 != null) {
                aVar3.b(mVar);
            }
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }
}
