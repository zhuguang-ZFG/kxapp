package q1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.z0;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p1.m;
import p1.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class g extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1.b f4496a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1.c f4497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4499e;
    public h.f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f4500g;

    public interface a {
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Bundle f4501d;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new c[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4501d = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeBundle(this.f4501d);
        }
    }

    private MenuInflater getMenuInflater() {
        if (this.f == null) {
            this.f = new h.f(getContext());
        }
        return this.f;
    }

    public Drawable getItemBackground() {
        return this.f4497c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f4497c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f4497c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f4497c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f4499e;
    }

    public int getItemTextAppearanceActive() {
        return this.f4497c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f4497c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f4497c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f4497c.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f4496a;
    }

    public k getMenuView() {
        return this.f4497c;
    }

    public d getPresenter() {
        return this.f4498d;
    }

    public int getSelectedItemId() {
        return this.f4497c.getSelectedItemId();
    }

    public void setItemBackground(Drawable drawable) {
        this.f4497c.setItemBackground(drawable);
        this.f4499e = null;
    }

    public void setItemBackgroundResource(int i5) {
        this.f4497c.setItemBackgroundRes(i5);
        this.f4499e = null;
    }

    public void setItemIconSize(int i5) {
        this.f4497c.setItemIconSize(i5);
    }

    public void setItemIconSizeRes(int i5) {
        setItemIconSize(getResources().getDimensionPixelSize(i5));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f4497c.setIconTintList(colorStateList);
    }

    public void setItemTextAppearanceActive(int i5) {
        this.f4497c.setItemTextAppearanceActive(i5);
    }

    public void setItemTextAppearanceInactive(int i5) {
        this.f4497c.setItemTextAppearanceInactive(i5);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4497c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i5) {
        q1.c cVar = this.f4497c;
        if (cVar.getLabelVisibilityMode() != i5) {
            cVar.setLabelVisibilityMode(i5);
            this.f4498d.i(false);
        }
    }

    public void setOnItemReselectedListener(a aVar) {
    }

    public void setOnItemSelectedListener(b bVar) {
        this.f4500g = bVar;
    }

    public void setSelectedItemId(int i5) {
        q1.b bVar = this.f4496a;
        MenuItem menuItemFindItem = bVar.findItem(i5);
        if (menuItemFindItem == null || bVar.q(menuItemFindItem, this.f4498d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f3800a);
        Bundle bundle = cVar.f4501d;
        q1.b bVar = this.f4496a;
        bVar.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = bVar.f433u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = jVar.getId();
                    if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        jVar.f(parcelable2);
                    }
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2 = this.f4499e;
        q1.c cVar = this.f4497c;
        if (colorStateList2 == colorStateList) {
            if (colorStateList != null || cVar.getItemBackground() == null) {
                return;
            }
            cVar.setItemBackground(null);
            return;
        }
        this.f4499e = colorStateList;
        if (colorStateList == null) {
            cVar.setItemBackground(null);
        } else {
            cVar.setItemBackground(new RippleDrawable(new ColorStateList(new int[][]{t1.a.f4946c, StateSet.NOTHING}, new int[]{t1.a.a(colorStateList, t1.a.f4945b), t1.a.a(colorStateList, t1.a.f4944a)}), null, null));
        }
    }

    public g(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListC;
        super(z1.a.a(context, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), attributeSet, R.attr.bottomNavigationStyle);
        d dVar = new d();
        this.f4498d = dVar;
        Context context2 = getContext();
        int[] iArr = v.a.E;
        m.a(context2, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView);
        m.b(context2, attributeSet, iArr, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 7, 6);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView);
        z0 z0Var = new z0(context2, typedArrayObtainStyledAttributes);
        q1.b bVar = new q1.b(context2, getClass(), getMaxItemCount());
        this.f4496a = bVar;
        d1.b bVar2 = new d1.b(context2);
        this.f4497c = bVar2;
        dVar.f4490a = bVar2;
        dVar.f4492d = 1;
        bVar2.setPresenter(dVar);
        bVar.b(dVar, bVar.f416a);
        getContext();
        dVar.f4490a.t = bVar;
        if (z0Var.l(4)) {
            colorStateListC = z0Var.b(4);
        } else {
            colorStateListC = bVar2.c();
        }
        bVar2.setIconTintList(colorStateListC);
        setItemIconSize(z0Var.d(3, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (z0Var.l(7)) {
            setItemTextAppearanceInactive(z0Var.i(7, 0));
        }
        if (z0Var.l(6)) {
            setItemTextAppearanceActive(z0Var.i(6, 0));
        }
        if (z0Var.l(8)) {
            setItemTextColor(z0Var.b(8));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            v1.f fVar = new v1.f();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                fVar.j(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            fVar.h(context2);
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            setBackground(fVar);
        }
        if (z0Var.l(1)) {
            setElevation(z0Var.d(1, 0));
        }
        getBackground().mutate().setTintList(s1.c.b(context2, z0Var, 0));
        setLabelVisibilityMode(typedArrayObtainStyledAttributes.getInteger(9, -1));
        int i5 = z0Var.i(2, 0);
        if (i5 != 0) {
            bVar2.setItemBackgroundRes(i5);
        } else {
            setItemRippleColor(s1.c.b(context2, z0Var, 5));
        }
        if (z0Var.l(10)) {
            int i6 = z0Var.i(10, 0);
            dVar.f4491c = true;
            getMenuInflater().inflate(i6, bVar);
            dVar.f4491c = false;
            dVar.i(true);
        }
        z0Var.n();
        addView(bVar2);
        bVar.f420e = new e((BottomNavigationView) this);
        n.a(this, new f());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof v1.f) {
            c.a.m0(this, (v1.f) background);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableK;
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f4501d = bundle;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f4496a.f433u;
        if (!copyOnWriteArrayList.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = jVar.getId();
                    if (id > 0 && (parcelableK = jVar.k()) != null) {
                        sparseArray.put(id, parcelableK);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return cVar;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof v1.f) {
            ((v1.f) background).i(f);
        }
    }
}
