package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList<View> E;
    public final ArrayList<View> F;
    public final int[] G;
    public f H;
    public final a I;
    public b1 J;
    public androidx.appcompat.widget.c K;
    public d L;
    public j.a M;
    public f.a N;
    public boolean O;
    public final b P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f648a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f651e;
    public n f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f659n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f663s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public r0 f664u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f665v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f666w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f667x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f668y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f669z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.c cVar;
            ActionMenuView actionMenuView = Toolbar.this.f648a;
            if (actionMenuView == null || (cVar = actionMenuView.f544u) == null) {
                return;
            }
            cVar.n();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = Toolbar.this.L;
            androidx.appcompat.view.menu.h hVar = dVar == null ? null : dVar.f674c;
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    public class d implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f673a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f674c;

        public d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void e(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.f673a;
            if (fVar2 != null && (hVar = this.f674c) != null) {
                fVar2.d(hVar);
            }
            this.f673a = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean h(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void i(boolean z5) {
            if (this.f674c != null) {
                androidx.appcompat.view.menu.f fVar = this.f673a;
                boolean z6 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        if (this.f673a.getItem(i5) == this.f674c) {
                            z6 = true;
                            break;
                        }
                        i5++;
                    }
                }
                if (z6) {
                    return;
                }
                c(this.f674c);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean j() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final Parcelable k() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean c(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f655j;
            if (callback instanceof h.b) {
                ((h.b) callback).onActionViewCollapsed();
            }
            toolbar.removeView(toolbar.f655j);
            toolbar.removeView(toolbar.f654i);
            toolbar.f655j = null;
            ArrayList<View> arrayList = toolbar.F;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    arrayList.clear();
                    this.f674c = null;
                    toolbar.requestLayout();
                    hVar.C = false;
                    hVar.f452n.p(false);
                    return true;
                }
                toolbar.addView(arrayList.get(size));
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean m(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f654i.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f654i);
                }
                toolbar.addView(toolbar.f654i);
            }
            View actionView = hVar.getActionView();
            toolbar.f655j = actionView;
            this.f674c = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f655j);
                }
                e eVar = new e();
                eVar.f187a = (toolbar.o & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
                eVar.f676b = 2;
                toolbar.f655j.setLayoutParams(eVar);
                toolbar.addView(toolbar.f655j);
            }
            int childCount = toolbar.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f676b != 2 && childAt != toolbar.f648a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.F.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.C = true;
            hVar.f452n.p(false);
            KeyEvent.Callback callback = toolbar.f655j;
            if (callback instanceof h.b) {
                ((h.b) callback).onActionViewExpanded();
            }
            return true;
        }
    }

    public static class e extends a.C0005a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f676b;

        public e() {
            this.f676b = 0;
            this.f187a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f676b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f676b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f676b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(a.C0005a c0005a) {
            super(c0005a);
            this.f676b = 0;
        }

        public e(e eVar) {
            super((a.C0005a) eVar);
            this.f676b = 0;
            this.f676b = eVar.f676b;
        }
    }

    public interface f {
    }

    public static class g extends l0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f678e;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new g[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f677d = parcel.readInt();
            this.f678e = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeInt(this.f677d);
            parcel.writeInt(this.f678e ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static e g(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0005a ? new e((a.C0005a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    private MenuInflater getMenuInflater() {
        return new h.f(getContext());
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        l lVar = this.f654i;
        if (lVar != null) {
            return lVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        l lVar = this.f654i;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEndWithActions() {
        int i5 = this.f666w;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetEnd();
    }

    public int getContentInsetStartWithNavigation() {
        int i5 = this.f665v;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetStart();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f665v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        n nVar = this.f;
        if (nVar != null) {
            return nVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        n nVar = this.f;
        if (nVar != null) {
            return nVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.f648a.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        l lVar = this.f651e;
        if (lVar != null) {
            return lVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        l lVar = this.f651e;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.f648a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f656k;
    }

    public int getPopupTheme() {
        return this.f657l;
    }

    public CharSequence getSubtitle() {
        return this.f669z;
    }

    public final TextView getSubtitleTextView() {
        return this.f650d;
    }

    public CharSequence getTitle() {
        return this.f668y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.f662r;
    }

    public int getTitleMarginStart() {
        return this.f661q;
    }

    public int getTitleMarginTop() {
        return this.f663s;
    }

    public final TextView getTitleTextView() {
        return this.f649c;
    }

    public f0 getWrapper() {
        if (this.J == null) {
            this.J = new b1(this, true);
        }
        return this.J;
    }

    public final void k(int i5) {
        getMenuInflater().inflate(i5, getMenu());
    }

    public final boolean l(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public final int m(View view, int i5, int i6, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i7) + i5;
        iArr[0] = Math.max(0, -i7);
        int iH = h(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public final int n(View view, int i5, int i6, int[] iArr) {
        e eVar = (e) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i5 - Math.max(0, i7);
        iArr[1] = Math.max(0, -i7);
        int iH = h(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int o(View view, int i5, int i6, int i7, int i8, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i9 = marginLayoutParams.leftMargin - iArr[0];
        int i10 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i10) + Math.max(0, i9);
        iArr[0] = Math.max(0, -i9);
        iArr[1] = Math.max(0, -i10);
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + iMax + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.P);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public final void p(View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i5) {
        setCollapseContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        l lVar = this.f654i;
        if (lVar != null) {
            lVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i5) {
        setCollapseIcon(d.a.c(getContext(), i5));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f654i.setImageDrawable(drawable);
        } else {
            l lVar = this.f654i;
            if (lVar != null) {
                lVar.setImageDrawable(this.f652g);
            }
        }
    }

    public void setCollapsible(boolean z5) {
        this.O = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f666w) {
            this.f666w = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f665v) {
            this.f665v = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i5) {
        setLogo(d.a.c(getContext(), i5));
    }

    public void setLogoDescription(int i5) {
        setLogoDescription(getContext().getText(i5));
    }

    public void setNavigationContentDescription(int i5) {
        setNavigationContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        l lVar = this.f651e;
        if (lVar != null) {
            lVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i5) {
        setNavigationIcon(d.a.c(getContext(), i5));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!l(this.f651e)) {
                b(this.f651e, true);
            }
        } else {
            l lVar = this.f651e;
            if (lVar != null && l(lVar)) {
                removeView(this.f651e);
                this.F.remove(this.f651e);
            }
        }
        l lVar2 = this.f651e;
        if (lVar2 != null) {
            lVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f651e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.H = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.f648a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i5) {
        if (this.f657l != i5) {
            this.f657l = i5;
            if (i5 == 0) {
                this.f656k = getContext();
            } else {
                this.f656k = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setSubtitle(int i5) {
        setSubtitle(getContext().getText(i5));
    }

    public void setSubtitleTextColor(int i5) {
        setSubtitleTextColor(ColorStateList.valueOf(i5));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        a0 a0Var = this.f650d;
        if (a0Var != null) {
            a0Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i5) {
        setTitle(getContext().getText(i5));
    }

    public void setTitleMarginBottom(int i5) {
        this.t = i5;
        requestLayout();
    }

    public void setTitleMarginEnd(int i5) {
        this.f662r = i5;
        requestLayout();
    }

    public void setTitleMarginStart(int i5) {
        this.f661q = i5;
        requestLayout();
    }

    public void setTitleMarginTop(int i5) {
        this.f663s = i5;
        requestLayout();
    }

    public void setTitleTextColor(int i5) {
        setTitleTextColor(ColorStateList.valueOf(i5));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        a0 a0Var = this.f649c;
        if (a0Var != null) {
            a0Var.setTextColor(colorStateList);
        }
    }

    public final void a(ArrayList arrayList, int i5) {
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        boolean z5 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, getLayoutDirection());
        arrayList.clear();
        if (!z5) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f676b == 0 && q(childAt)) {
                    int i7 = eVar.f187a;
                    WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i7, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f676b == 0 && q(childAt2)) {
                int i9 = eVar2.f187a;
                WeakHashMap<View, g0.v> weakHashMap3 = g0.p.f3208a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i9, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void c() {
        if (this.f654i == null) {
            l lVar = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f654i = lVar;
            lVar.setImageDrawable(this.f652g);
            this.f654i.setContentDescription(this.f653h);
            e eVar = new e();
            eVar.f187a = (this.o & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            eVar.f676b = 2;
            this.f654i.setLayoutParams(eVar);
            this.f654i.setOnClickListener(new c());
        }
    }

    public final void e() {
        if (this.f648a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f648a = actionMenuView;
            actionMenuView.setPopupTheme(this.f657l);
            this.f648a.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.f648a;
            j.a aVar = this.M;
            f.a aVar2 = this.N;
            actionMenuView2.f545v = aVar;
            actionMenuView2.f546w = aVar2;
            e eVar = new e();
            eVar.f187a = (this.o & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388613;
            this.f648a.setLayoutParams(eVar);
            b(this.f648a, false);
        }
    }

    public final void f() {
        if (this.f651e == null) {
            this.f651e = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVar = new e();
            eVar.f187a = (this.o & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 8388611;
            this.f651e.setLayoutParams(eVar);
        }
    }

    public int getContentInsetEnd() {
        r0 r0Var = this.f664u;
        if (r0Var != null) {
            return r0Var.f906g ? r0Var.f901a : r0Var.f902b;
        }
        return 0;
    }

    public int getContentInsetLeft() {
        r0 r0Var = this.f664u;
        if (r0Var != null) {
            return r0Var.f901a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        r0 r0Var = this.f664u;
        if (r0Var != null) {
            return r0Var.f902b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        r0 r0Var = this.f664u;
        if (r0Var != null) {
            return r0Var.f906g ? r0Var.f902b : r0Var.f901a;
        }
        return 0;
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.f648a;
        return actionMenuView != null && (fVar = actionMenuView.f541q) != null && fVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f666w, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0288 A[LOOP:0: B:107:0x0286->B:108:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a4 A[LOOP:1: B:110:0x02a2->B:111:0x02a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c3 A[LOOP:2: B:113:0x02c1->B:114:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0311 A[LOOP:3: B:122:0x030f->B:123:0x0311, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0213  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int iM;
        int iN;
        boolean zQ;
        boolean zQ2;
        int i9;
        int measuredHeight;
        int i10;
        int i11;
        int i12;
        int i13;
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int iM2;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int i22;
        int size4;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        boolean z6 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i23 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin = minimumHeight >= 0 ? Math.min(minimumHeight, i8 - i6) : 0;
        if (q(this.f651e)) {
            l lVar = this.f651e;
            if (z6) {
                iN = n(lVar, i23, iMin, iArr);
                iM = paddingLeft;
                if (q(this.f654i)) {
                    l lVar2 = this.f654i;
                    if (z6) {
                        iN = n(lVar2, iN, iMin, iArr);
                    } else {
                        iM = m(lVar2, iM, iMin, iArr);
                    }
                }
                if (q(this.f648a)) {
                    ActionMenuView actionMenuView = this.f648a;
                    if (z6) {
                        iM = m(actionMenuView, iM, iMin, iArr);
                    } else {
                        iN = n(actionMenuView, iN, iMin, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - iM);
                iArr[1] = Math.max(0, currentContentInsetRight - (i23 - iN));
                int iMax = Math.max(iM, currentContentInsetLeft);
                int iMin2 = Math.min(iN, i23 - currentContentInsetRight);
                if (q(this.f655j)) {
                    View view = this.f655j;
                    if (z6) {
                        iMin2 = n(view, iMin2, iMin, iArr);
                    } else {
                        iMax = m(view, iMax, iMin, iArr);
                    }
                }
                if (q(this.f)) {
                    n nVar = this.f;
                    if (z6) {
                        iMin2 = n(nVar, iMin2, iMin, iArr);
                    } else {
                        iMax = m(nVar, iMax, iMin, iArr);
                    }
                }
                zQ = q(this.f649c);
                zQ2 = q(this.f650d);
                if (zQ) {
                    i9 = paddingRight;
                    measuredHeight = 0;
                } else {
                    e eVar = (e) this.f649c.getLayoutParams();
                    i9 = paddingRight;
                    measuredHeight = this.f649c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin + 0;
                }
                if (zQ2) {
                    i10 = width;
                } else {
                    e eVar2 = (e) this.f650d.getLayoutParams();
                    i10 = width;
                    measuredHeight += this.f650d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin;
                }
                if (!zQ || zQ2) {
                    a0 a0Var = !zQ ? this.f649c : this.f650d;
                    a0 a0Var2 = !zQ2 ? this.f650d : this.f649c;
                    e eVar3 = (e) a0Var.getLayoutParams();
                    e eVar4 = (e) a0Var2.getLayoutParams();
                    boolean z7 = (zQ && this.f649c.getMeasuredWidth() > 0) || (zQ2 && this.f650d.getMeasuredWidth() > 0);
                    i11 = this.f667x & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    i12 = paddingLeft;
                    if (i11 == 48) {
                        i13 = iMin;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f663s;
                    } else if (i11 != 80) {
                        int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        i13 = iMin;
                        int i24 = ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f663s;
                        if (iMax2 < i24) {
                            iMax2 = i24;
                        } else {
                            int i25 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                            int i26 = ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin;
                            int i27 = this.t;
                            if (i25 < i26 + i27) {
                                iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar4).bottomMargin + i27) - i25));
                            }
                        }
                        paddingTop = paddingTop2 + iMax2;
                    } else {
                        i13 = iMin;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin) - this.t) - measuredHeight;
                    }
                    if (z6) {
                        int i28 = (z7 ? this.f661q : 0) - iArr[1];
                        iMin2 -= Math.max(0, i28);
                        iArr[1] = Math.max(0, -i28);
                        if (zQ) {
                            e eVar5 = (e) this.f649c.getLayoutParams();
                            int measuredWidth = iMin2 - this.f649c.getMeasuredWidth();
                            int measuredHeight2 = this.f649c.getMeasuredHeight() + paddingTop;
                            this.f649c.layout(measuredWidth, paddingTop, iMin2, measuredHeight2);
                            i16 = measuredWidth - this.f662r;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                        } else {
                            i16 = iMin2;
                        }
                        if (zQ2) {
                            int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f650d.getLayoutParams())).topMargin;
                            this.f650d.layout(iMin2 - this.f650d.getMeasuredWidth(), i29, iMin2, this.f650d.getMeasuredHeight() + i29);
                            i17 = iMin2 - this.f662r;
                        } else {
                            i17 = iMin2;
                        }
                        if (z7) {
                            iMin2 = Math.min(i16, i17);
                        }
                    } else {
                        int i30 = (z7 ? this.f661q : 0) - iArr[0];
                        iMax += Math.max(0, i30);
                        iArr[0] = Math.max(0, -i30);
                        if (zQ) {
                            e eVar6 = (e) this.f649c.getLayoutParams();
                            int measuredWidth2 = this.f649c.getMeasuredWidth() + iMax;
                            int measuredHeight3 = this.f649c.getMeasuredHeight() + paddingTop;
                            this.f649c.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                            i14 = measuredWidth2 + this.f662r;
                            paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                        } else {
                            i14 = iMax;
                        }
                        if (zQ2) {
                            int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f650d.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f650d.getMeasuredWidth() + iMax;
                            this.f650d.layout(iMax, i31, measuredWidth3, this.f650d.getMeasuredHeight() + i31);
                            i15 = measuredWidth3 + this.f662r;
                        } else {
                            i15 = iMax;
                        }
                        if (z7) {
                            iMax = Math.max(i14, i15);
                        }
                    }
                } else {
                    i12 = paddingLeft;
                    i13 = iMin;
                }
                ArrayList<View> arrayList = this.E;
                a(arrayList, 3);
                size = arrayList.size();
                iM2 = iMax;
                for (i18 = 0; i18 < size; i18++) {
                    iM2 = m(arrayList.get(i18), iM2, i13, iArr);
                }
                int i32 = i13;
                a(arrayList, 5);
                size2 = arrayList.size();
                for (i19 = 0; i19 < size2; i19++) {
                    iMin2 = n(arrayList.get(i19), iMin2, i32, iArr);
                }
                a(arrayList, 1);
                int i33 = iArr[0];
                int i34 = iArr[1];
                size3 = arrayList.size();
                int i35 = i33;
                i20 = 0;
                int measuredWidth4 = 0;
                while (i20 < size3) {
                    View view2 = arrayList.get(i20);
                    e eVar7 = (e) view2.getLayoutParams();
                    int i36 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i35;
                    int i37 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i34;
                    int iMax3 = Math.max(0, i36);
                    int iMax4 = Math.max(0, i37);
                    int iMax5 = Math.max(0, -i36);
                    int iMax6 = Math.max(0, -i37);
                    measuredWidth4 += view2.getMeasuredWidth() + iMax3 + iMax4;
                    i20++;
                    i34 = iMax6;
                    i35 = iMax5;
                }
                i22 = ((((i10 - i12) - i9) / 2) + i12) - (measuredWidth4 / 2);
                int i38 = measuredWidth4 + i22;
                if (i22 >= iM2) {
                    iM2 = i38 > iMin2 ? i22 - (i38 - iMin2) : i22;
                }
                size4 = arrayList.size();
                for (i21 = 0; i21 < size4; i21++) {
                    iM2 = m(arrayList.get(i21), iM2, i32, iArr);
                }
                arrayList.clear();
            }
            iM = m(lVar, paddingLeft, iMin, iArr);
        } else {
            iM = paddingLeft;
        }
        iN = i23;
        if (q(this.f654i)) {
        }
        if (q(this.f648a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i23 - iN));
        int iMax7 = Math.max(iM, currentContentInsetLeft2);
        int iMin22 = Math.min(iN, i23 - currentContentInsetRight2);
        if (q(this.f655j)) {
        }
        if (q(this.f)) {
        }
        zQ = q(this.f649c);
        zQ2 = q(this.f650d);
        if (zQ) {
        }
        if (zQ2) {
        }
        if (zQ) {
            if (!zQ) {
            }
            if (!zQ2) {
            }
            e eVar32 = (e) a0Var.getLayoutParams();
            e eVar42 = (e) a0Var2.getLayoutParams();
            if (zQ) {
                i11 = this.f667x & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                i12 = paddingLeft;
                if (i11 == 48) {
                }
                if (z6) {
                }
            } else {
                i11 = this.f667x & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                i12 = paddingLeft;
                if (i11 == 48) {
                }
                if (z6) {
                }
            }
        }
        ArrayList<View> arrayList2 = this.E;
        a(arrayList2, 3);
        size = arrayList2.size();
        iM2 = iMax7;
        while (i18 < size) {
        }
        int i322 = i13;
        a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i19 < size2) {
        }
        a(arrayList2, 1);
        int i332 = iArr[0];
        int i342 = iArr[1];
        size3 = arrayList2.size();
        int i352 = i332;
        i20 = 0;
        int measuredWidth42 = 0;
        while (i20 < size3) {
        }
        i22 = ((((i10 - i12) - i9) / 2) + i12) - (measuredWidth42 / 2);
        int i382 = measuredWidth42 + i22;
        if (i22 >= iM2) {
        }
        size4 = arrayList2.size();
        while (i21 < size4) {
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        int iMax;
        int iCombineMeasuredStates;
        int i8;
        int iCombineMeasuredStates2;
        int iMax2;
        int iJ;
        boolean z5;
        boolean zA = g1.a(this);
        int i9 = !zA ? 1 : 0;
        if (q(this.f651e)) {
            p(this.f651e, i5, 0, i6, this.f660p);
            i7 = i(this.f651e) + this.f651e.getMeasuredWidth();
            iMax = Math.max(0, j(this.f651e) + this.f651e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f651e.getMeasuredState());
        } else {
            i7 = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (q(this.f654i)) {
            p(this.f654i, i5, 0, i6, this.f660p);
            i7 = i(this.f654i) + this.f654i.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.f654i) + this.f654i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f654i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, i7) + 0;
        int iMax4 = Math.max(0, currentContentInsetStart - i7);
        int[] iArr = this.G;
        iArr[zA ? 1 : 0] = iMax4;
        if (q(this.f648a)) {
            p(this.f648a, i5, iMax3, i6, this.f660p);
            i8 = i(this.f648a) + this.f648a.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.f648a) + this.f648a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f648a.getMeasuredState());
        } else {
            i8 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, i8);
        iArr[i9] = Math.max(0, currentContentInsetEnd - i8);
        if (q(this.f655j)) {
            iMax5 += o(this.f655j, i5, iMax5, i6, 0, iArr);
            iMax = Math.max(iMax, j(this.f655j) + this.f655j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f655j.getMeasuredState());
        }
        if (q(this.f)) {
            iMax5 += o(this.f, i5, iMax5, i6, 0, iArr);
            iMax = Math.max(iMax, j(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((e) childAt.getLayoutParams()).f676b == 0 && q(childAt)) {
                iMax5 += o(childAt, i5, iMax5, i6, 0, iArr);
                iMax = Math.max(iMax, j(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i11 = this.f663s + this.t;
        int i12 = this.f661q + this.f662r;
        if (q(this.f649c)) {
            o(this.f649c, i5, iMax5 + i12, i6, i11, iArr);
            int i13 = i(this.f649c) + this.f649c.getMeasuredWidth();
            iJ = j(this.f649c) + this.f649c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f649c.getMeasuredState());
            iMax2 = i13;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iJ = 0;
        }
        if (q(this.f650d)) {
            iMax2 = Math.max(iMax2, o(this.f650d, i5, iMax5 + i12, i6, iJ + i11, iArr));
            iJ += j(this.f650d) + this.f650d.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f650d.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iJ);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i5, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16);
        if (!this.O) {
            z5 = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            if (q(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z5 = false;
                break;
            }
        }
        z5 = true;
        setMeasuredDimension(iResolveSizeAndState, z5 ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f3800a);
        ActionMenuView actionMenuView = this.f648a;
        androidx.appcompat.view.menu.f fVar = actionMenuView != null ? actionMenuView.f541q : null;
        int i5 = gVar.f677d;
        if (i5 != 0 && this.L != null && fVar != null && (menuItemFindItem = fVar.findItem(i5)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f678e) {
            b bVar = this.P;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.h hVar;
        g gVar = new g(super.onSaveInstanceState());
        d dVar = this.L;
        if (dVar != null && (hVar = dVar.f674c) != null) {
            gVar.f677d = hVar.f440a;
        }
        ActionMenuView actionMenuView = this.f648a;
        boolean z5 = false;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.f544u;
            if (cVar != null && cVar.g()) {
                z5 = true;
            }
        }
        gVar.f678e = z5;
        return gVar;
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f == null) {
                this.f = new n(getContext());
            }
            if (!l(this.f)) {
                b(this.f, true);
            }
        } else {
            n nVar = this.f;
            if (nVar != null && l(nVar)) {
                removeView(this.f);
                this.F.remove(this.f);
            }
        }
        n nVar2 = this.f;
        if (nVar2 != null) {
            nVar2.setImageDrawable(drawable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f667x = 8388627;
        this.E = new ArrayList<>();
        this.F = new ArrayList<>();
        this.G = new int[2];
        this.I = new a();
        this.P = new b();
        Context context2 = getContext();
        int[] iArr = c.a.f1954x;
        z0 z0VarM = z0.m(context2, attributeSet, iArr, R.attr.toolbarStyle);
        g0.p.m(this, context, iArr, attributeSet, z0VarM.f968b, R.attr.toolbarStyle);
        this.f658m = z0VarM.i(28, 0);
        this.f659n = z0VarM.i(19, 0);
        TypedArray typedArray = z0VarM.f968b;
        this.f667x = typedArray.getInteger(0, 8388627);
        this.o = typedArray.getInteger(2, 48);
        int iC = z0VarM.c(22, 0);
        iC = z0VarM.l(27) ? z0VarM.c(27, iC) : iC;
        this.t = iC;
        this.f663s = iC;
        this.f662r = iC;
        this.f661q = iC;
        int iC2 = z0VarM.c(25, -1);
        if (iC2 >= 0) {
            this.f661q = iC2;
        }
        int iC3 = z0VarM.c(24, -1);
        if (iC3 >= 0) {
            this.f662r = iC3;
        }
        int iC4 = z0VarM.c(26, -1);
        if (iC4 >= 0) {
            this.f663s = iC4;
        }
        int iC5 = z0VarM.c(23, -1);
        if (iC5 >= 0) {
            this.t = iC5;
        }
        this.f660p = z0VarM.d(13, -1);
        int iC6 = z0VarM.c(9, Integer.MIN_VALUE);
        int iC7 = z0VarM.c(5, Integer.MIN_VALUE);
        int iD = z0VarM.d(7, 0);
        int iD2 = z0VarM.d(8, 0);
        if (this.f664u == null) {
            this.f664u = new r0();
        }
        r0 r0Var = this.f664u;
        r0Var.f907h = false;
        if (iD != Integer.MIN_VALUE) {
            r0Var.f905e = iD;
            r0Var.f901a = iD;
        }
        if (iD2 != Integer.MIN_VALUE) {
            r0Var.f = iD2;
            r0Var.f902b = iD2;
        }
        if (iC6 != Integer.MIN_VALUE || iC7 != Integer.MIN_VALUE) {
            r0Var.a(iC6, iC7);
        }
        this.f665v = z0VarM.c(10, Integer.MIN_VALUE);
        this.f666w = z0VarM.c(6, Integer.MIN_VALUE);
        this.f652g = z0VarM.e(4);
        this.f653h = z0VarM.k(3);
        CharSequence charSequenceK = z0VarM.k(21);
        if (!TextUtils.isEmpty(charSequenceK)) {
            setTitle(charSequenceK);
        }
        CharSequence charSequenceK2 = z0VarM.k(18);
        if (!TextUtils.isEmpty(charSequenceK2)) {
            setSubtitle(charSequenceK2);
        }
        this.f656k = getContext();
        setPopupTheme(z0VarM.i(17, 0));
        Drawable drawableE = z0VarM.e(16);
        if (drawableE != null) {
            setNavigationIcon(drawableE);
        }
        CharSequence charSequenceK3 = z0VarM.k(15);
        if (!TextUtils.isEmpty(charSequenceK3)) {
            setNavigationContentDescription(charSequenceK3);
        }
        Drawable drawableE2 = z0VarM.e(11);
        if (drawableE2 != null) {
            setLogo(drawableE2);
        }
        CharSequence charSequenceK4 = z0VarM.k(12);
        if (!TextUtils.isEmpty(charSequenceK4)) {
            setLogoDescription(charSequenceK4);
        }
        if (z0VarM.l(29)) {
            setTitleTextColor(z0VarM.b(29));
        }
        if (z0VarM.l(20)) {
            setSubtitleTextColor(z0VarM.b(20));
        }
        if (z0VarM.l(14)) {
            k(z0VarM.i(14, 0));
        }
        z0VarM.n();
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public final void b(View view, boolean z5) {
        e eVarG;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            eVarG = new e();
        } else if (!checkLayoutParams(layoutParams)) {
            eVarG = g(layoutParams);
        } else {
            eVarG = (e) layoutParams;
        }
        eVarG.f676b = 1;
        if (z5 && this.f655j != null) {
            view.setLayoutParams(eVarG);
            this.F.add(view);
        } else {
            addView(view, eVarG);
        }
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.f648a;
        if (actionMenuView.f541q == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new d();
            }
            this.f648a.setExpandedActionViewsExclusive(true);
            fVar.b(this.L, this.f656k);
        }
    }

    public final int h(View view, int i5) {
        int i6;
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i5 > 0) {
            i6 = (measuredHeight - i5) / 2;
        } else {
            i6 = 0;
        }
        int i7 = eVar.f187a & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i7 != 16 && i7 != 48 && i7 != 80) {
            i7 = this.f667x & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        }
        if (i7 != 48) {
            if (i7 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                if (iMax < i8) {
                    iMax = i8;
                } else {
                    int i9 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
                    int i10 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    if (i9 < i10) {
                        iMax = Math.max(0, iMax - (i10 - i9));
                    }
                }
                return paddingTop + iMax;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i6;
        }
        return getPaddingTop() - i6;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i5) {
        int i6;
        super.onRtlPropertiesChanged(i5);
        if (this.f664u == null) {
            this.f664u = new r0();
        }
        r0 r0Var = this.f664u;
        boolean z5 = true;
        if (i5 != 1) {
            z5 = false;
        }
        if (z5 != r0Var.f906g) {
            r0Var.f906g = z5;
            if (r0Var.f907h) {
                if (z5) {
                    int i7 = r0Var.f904d;
                    if (i7 == Integer.MIN_VALUE) {
                        i7 = r0Var.f905e;
                    }
                    r0Var.f901a = i7;
                    i6 = r0Var.f903c;
                    if (i6 == Integer.MIN_VALUE) {
                    }
                } else {
                    int i8 = r0Var.f903c;
                    if (i8 == Integer.MIN_VALUE) {
                        i8 = r0Var.f905e;
                    }
                    r0Var.f901a = i8;
                    i6 = r0Var.f904d;
                    if (i6 == Integer.MIN_VALUE) {
                    }
                }
                r0Var.f902b = i6;
            }
            r0Var.f901a = r0Var.f905e;
            i6 = r0Var.f;
            r0Var.f902b = i6;
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f == null) {
            this.f = new n(getContext());
        }
        n nVar = this.f;
        if (nVar != null) {
            nVar.setContentDescription(charSequence);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f650d == null) {
                Context context = getContext();
                a0 a0Var = new a0(context, null);
                this.f650d = a0Var;
                a0Var.setSingleLine();
                this.f650d.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f659n;
                if (i5 != 0) {
                    this.f650d.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f650d.setTextColor(colorStateList);
                }
            }
            if (!l(this.f650d)) {
                b(this.f650d, true);
            }
        } else {
            a0 a0Var2 = this.f650d;
            if (a0Var2 != null && l(a0Var2)) {
                removeView(this.f650d);
                this.F.remove(this.f650d);
            }
        }
        a0 a0Var3 = this.f650d;
        if (a0Var3 != null) {
            a0Var3.setText(charSequence);
        }
        this.f669z = charSequence;
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f649c == null) {
                Context context = getContext();
                a0 a0Var = new a0(context, null);
                this.f649c = a0Var;
                a0Var.setSingleLine();
                this.f649c.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f658m;
                if (i5 != 0) {
                    this.f649c.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f649c.setTextColor(colorStateList);
                }
            }
            if (!l(this.f649c)) {
                b(this.f649c, true);
            }
        } else {
            a0 a0Var2 = this.f649c;
            if (a0Var2 != null && l(a0Var2)) {
                removeView(this.f649c);
                this.F.remove(this.f649c);
            }
        }
        a0 a0Var3 = this.f649c;
        if (a0Var3 != null) {
            a0Var3.setText(charSequence);
        }
        this.f668y = charSequence;
    }
}
