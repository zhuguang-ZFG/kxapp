package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.c;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.j0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ActionMenuItemView extends a0 implements k.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f.b f339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f342m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f343n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f345q;

    public class a extends j0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.j0
        public final boolean c() {
            i.f fVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f339j;
            return bVar != null && bVar.a(actionMenuItemView.f336g) && (fVarB = b()) != null && fVarB.b();
        }

        @Override // androidx.appcompat.widget.j0
        public final i.f b() {
            c.a aVar;
            b bVar = ActionMenuItemView.this.f341l;
            if (bVar == null || (aVar = androidx.appcompat.widget.c.this.f738v) == null) {
                return null;
            }
            return aVar.a();
        }
    }

    public static abstract class b {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f342m = e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1929c, 0, 0);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f345q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f344p = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
        return d();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean b() {
        return d() && this.f336g.getIcon() == null;
    }

    public final boolean d() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        return i5 >= 480 || (i5 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f336g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f.b bVar = this.f339j;
        if (bVar != null) {
            bVar.a(this.f336g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f342m = e();
        f();
    }

    @Override // androidx.appcompat.widget.a0, android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        boolean zD = d();
        if (zD && (i7 = this.f344p) >= 0) {
            super.setPadding(i7, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int measuredWidth = getMeasuredWidth();
        int i8 = this.o;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i8) : i8;
        if (mode != 1073741824 && i8 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i6);
        }
        if (zD || this.f338i == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f338i.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f336g.hasSubMenu() && (aVar = this.f340k) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setIcon(Drawable drawable) {
        this.f338i = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i5 = this.f345q;
            if (intrinsicWidth > i5) {
                intrinsicHeight = (int) (intrinsicHeight * (i5 / intrinsicWidth));
                intrinsicWidth = i5;
            }
            if (intrinsicHeight > i5) {
                intrinsicWidth = (int) (intrinsicWidth * (i5 / intrinsicHeight));
            } else {
                i5 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i5);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(f.b bVar) {
        this.f339j = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i5, int i6, int i7, int i8) {
        this.f344p = i5;
        super.setPadding(i5, i6, i7, i8);
    }

    public void setPopupCallback(b bVar) {
        this.f341l = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f337h = charSequence;
        f();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        this.f336g = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.getTitleCondensed());
        setId(hVar.f440a);
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.f340k == null) {
            this.f340k = new a();
        }
    }

    public final void f() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f337h);
        if (this.f338i != null) {
            if (!((this.f336g.f461y & 4) == 4) || (!this.f342m && !this.f343n)) {
                z5 = false;
            }
        }
        boolean z7 = z6 & z5;
        setText(z7 ? this.f337h : null);
        CharSequence charSequence = this.f336g.f454q;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z7 ? null : this.f336g.f444e;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f336g.f455r;
        if (TextUtils.isEmpty(charSequence2)) {
            c1.a(z7 ? null : this.f336g.f444e, this);
        } else {
            c1.a(charSequence2, this);
        }
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f343n != z5) {
            this.f343n = z5;
            h hVar = this.f336g;
            if (hVar != null) {
                f fVar = hVar.f452n;
                fVar.f425k = true;
                fVar.p(true);
            }
        }
    }
}
