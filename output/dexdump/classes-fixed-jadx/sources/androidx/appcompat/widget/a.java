package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0007a f683a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionMenuView f685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f686e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0.v f687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f689i;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public class C0007a implements g0.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f690a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f691b;

        public C0007a() {
        }

        @Override // g0.w
        public final void a() {
            if (this.f690a) {
                return;
            }
            a aVar = a.this;
            aVar.f687g = null;
            a.super.setVisibility(this.f691b);
        }

        @Override // g0.w
        public final void c(View view) {
            this.f690a = true;
        }

        @Override // g0.w
        public final void g() {
            a.super.setVisibility(0);
            this.f690a = false;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f683a = new C0007a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f684c = context;
        } else {
            this.f684c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int c(View view, int i5, int i6) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i6);
        return Math.max(0, (i5 - view.getMeasuredWidth()) - 0);
    }

    public static int d(View view, int i5, int i6, int i7, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = ((i7 - measuredHeight) / 2) + i6;
        if (z5) {
            view.layout(i5 - measuredWidth, i8, i5, measuredHeight + i8);
        } else {
            view.layout(i5, i8, i5 + measuredWidth, measuredHeight + i8);
        }
        return z5 ? -measuredWidth : measuredWidth;
    }

    public int getAnimatedVisibility() {
        return this.f687g != null ? this.f683a.f691b : getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f689i = false;
        }
        if (!this.f689i) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f689i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f689i = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f688h = false;
        }
        if (!this.f688h) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f688h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f688h = false;
        }
        return true;
    }

    public void setContentHeight(int i5) {
        this.f = i5;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        if (i5 != getVisibility()) {
            g0.v vVar = this.f687g;
            if (vVar != null) {
                vVar.b();
            }
            super.setVisibility(i5);
        }
    }

    public final g0.v e(int i5, long j5) {
        g0.v vVar = this.f687g;
        if (vVar != null) {
            vVar.b();
        }
        C0007a c0007a = this.f683a;
        if (i5 != 0) {
            g0.v vVarA = g0.p.a(this);
            vVarA.a(0.0f);
            vVarA.c(j5);
            a.this.f687g = vVarA;
            c0007a.f691b = i5;
            vVarA.d(c0007a);
            return vVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        g0.v vVarA2 = g0.p.a(this);
        vVarA2.a(1.0f);
        vVarA2.c(j5);
        a.this.f687g = vVarA2;
        c0007a.f691b = i5;
        vVarA2.d(c0007a);
        return vVarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i5;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, c.a.f1925a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f686e;
        if (cVar != null) {
            Configuration configuration2 = cVar.f365c.getResources().getConfiguration();
            int i6 = configuration2.screenWidthDp;
            int i7 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp <= 600 && i6 <= 600 && ((i6 <= 960 || i7 <= 720) && (i6 <= 720 || i7 <= 960))) {
                if (i6 < 500 && ((i6 <= 640 || i7 <= 480) && (i6 <= 480 || i7 <= 640))) {
                    if (i6 >= 360) {
                        i5 = 3;
                    } else {
                        i5 = 2;
                    }
                } else {
                    i5 = 4;
                }
            } else {
                i5 = 5;
            }
            cVar.f735r = i5;
            androidx.appcompat.view.menu.f fVar = cVar.f366d;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }
}
