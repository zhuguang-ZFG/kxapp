package q1;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import g0.p;
import g0.v;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class c extends ViewGroup implements k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f4471u = {R.attr.state_checked};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f4472v = {-16842910};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0.a f4473a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.e f4475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<View.OnTouchListener> f4476e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q1.a[] f4477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ColorStateList f4483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4484n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f4485p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4486q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SparseArray<a1.a> f4487r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f4488s;
    public androidx.appcompat.view.menu.f t;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f4489a;

        public a(d1.b bVar) {
            this.f4489a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h itemData = ((q1.a) view).getItemData();
            c cVar = this.f4489a;
            if (cVar.t.q(itemData, cVar.f4488s, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    private q1.a getNewItem() {
        q1.a aVar = (q1.a) this.f4475d.b();
        return aVar == null ? d(getContext()) : aVar;
    }

    private void setBadgeIfNeeded(q1.a aVar) {
        a1.a aVar2;
        int id = aVar.getId();
        if ((id != -1) && (aVar2 = this.f4487r.get(id)) != null) {
            aVar.setBadge(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void b(androidx.appcompat.view.menu.f fVar) {
        this.t = fVar;
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = d.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i5 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = f4472v;
        return new ColorStateList(new int[][]{iArr, f4471u, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(iArr, defaultColor), i5, defaultColor});
    }

    public abstract d1.a d(Context context);

    public SparseArray<a1.a> getBadgeDrawables() {
        return this.f4487r;
    }

    public ColorStateList getIconTintList() {
        return this.f4480j;
    }

    public Drawable getItemBackground() {
        q1.a[] aVarArr = this.f4477g;
        return (aVarArr == null || aVarArr.length <= 0) ? this.f4485p : aVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f4486q;
    }

    public int getItemIconSize() {
        return this.f4481k;
    }

    public int getItemTextAppearanceActive() {
        return this.o;
    }

    public int getItemTextAppearanceInactive() {
        return this.f4484n;
    }

    public ColorStateList getItemTextColor() {
        return this.f4482l;
    }

    public int getLabelVisibilityMode() {
        return this.f;
    }

    public androidx.appcompat.view.menu.f getMenu() {
        return this.t;
    }

    public int getSelectedItemId() {
        return this.f4478h;
    }

    public int getSelectedItemPosition() {
        return this.f4479i;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public void setBadgeDrawables(SparseArray<a1.a> sparseArray) {
        this.f4487r = sparseArray;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setBadge(sparseArray.get(aVar.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f4480j = colorStateList;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f4485p = drawable;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i5) {
        this.f4486q = i5;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setItemBackground(i5);
            }
        }
    }

    public void setItemIconSize(int i5) {
        this.f4481k = i5;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setIconSize(i5);
            }
        }
    }

    public void setItemTextAppearanceActive(int i5) {
        this.o = i5;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setTextAppearanceActive(i5);
                ColorStateList colorStateList = this.f4482l;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i5) {
        this.f4484n = i5;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setTextAppearanceInactive(i5);
                ColorStateList colorStateList = this.f4482l;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4482l = colorStateList;
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                aVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i5) {
        this.f = i5;
    }

    public void setPresenter(d dVar) {
        this.f4488s = dVar;
    }

    public c(Context context) {
        super(context);
        this.f4475d = new f0.e(5);
        this.f4476e = new SparseArray<>(5);
        this.f4478h = 0;
        this.f4479i = 0;
        this.f4487r = new SparseArray<>(5);
        this.f4483m = c();
        t0.a aVar = new t0.a();
        this.f4473a = aVar;
        aVar.K(0);
        aVar.z(115L);
        aVar.B(new o0.b());
        aVar.H(new p1.k());
        this.f4474c = new a((d1.b) this);
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setImportantForAccessibility(1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a() {
        boolean z5;
        boolean z6;
        removeAllViews();
        q1.a[] aVarArr = this.f4477g;
        if (aVarArr != null) {
            for (q1.a aVar : aVarArr) {
                if (aVar != null) {
                    this.f4475d.a(aVar);
                    if (aVar.f4468q != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        ImageView imageView = aVar.f4460h;
                        if (imageView != null) {
                            aVar.setClipChildren(true);
                            aVar.setClipToPadding(true);
                            a1.a aVar2 = aVar.f4468q;
                            if (aVar2 != null) {
                                if (aVar2.c() != null) {
                                    aVar2.c().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar2);
                                }
                            }
                        }
                        aVar.f4468q = null;
                    }
                }
            }
        }
        if (this.t.size() == 0) {
            this.f4478h = 0;
            this.f4479i = 0;
            this.f4477g = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < this.t.size(); i5++) {
            hashSet.add(Integer.valueOf(this.t.getItem(i5).getItemId()));
        }
        for (int i6 = 0; i6 < this.f4487r.size(); i6++) {
            int iKeyAt = this.f4487r.keyAt(i6);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f4487r.delete(iKeyAt);
            }
        }
        this.f4477g = new q1.a[this.t.size()];
        int i7 = this.f;
        int size = this.t.l().size();
        if (i7 != -1 ? i7 == 0 : size > 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        for (int i8 = 0; i8 < this.t.size(); i8++) {
            this.f4488s.f4491c = true;
            this.t.getItem(i8).setCheckable(true);
            this.f4488s.f4491c = false;
            q1.a newItem = getNewItem();
            this.f4477g[i8] = newItem;
            newItem.setIconTintList(this.f4480j);
            newItem.setIconSize(this.f4481k);
            newItem.setTextColor(this.f4483m);
            newItem.setTextAppearanceInactive(this.f4484n);
            newItem.setTextAppearanceActive(this.o);
            newItem.setTextColor(this.f4482l);
            Drawable drawable = this.f4485p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f4486q);
            }
            newItem.setShifting(z5);
            newItem.setLabelVisibilityMode(this.f);
            h hVar = (h) this.t.getItem(i8);
            newItem.c(hVar);
            newItem.setItemPosition(i8);
            SparseArray<View.OnTouchListener> sparseArray = this.f4476e;
            int i9 = hVar.f440a;
            newItem.setOnTouchListener(sparseArray.get(i9));
            newItem.setOnClickListener(this.f4474c);
            int i10 = this.f4478h;
            if (i10 != 0 && i9 == i10) {
                this.f4479i = i8;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.t.size() - 1, this.f4479i);
        this.f4479i = iMin;
        this.t.getItem(iMin).setChecked(true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.t.l().size(), false, 1));
    }
}
