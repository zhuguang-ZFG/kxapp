package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.kvenjoy.kdraw.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class h0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f793a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f796e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Field f798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j0.d f803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f804n;

    public static class a extends e.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f805c;

        public a(Drawable drawable) {
            super(drawable);
            this.f805c = true;
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            if (this.f805c) {
                super.draw(canvas);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public final void setHotspot(float f, float f5) {
            if (this.f805c) {
                super.setHotspot(f, f5);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int i5, int i6, int i7, int i8) {
            if (this.f805c) {
                super.setHotspotBounds(i5, i6, i7, i8);
            }
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public final boolean setState(int[] iArr) {
            if (this.f805c) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // e.c, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean z5, boolean z6) {
            if (this.f805c) {
                return super.setVisible(z5, z6);
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0 h0Var = h0.this;
            h0Var.f804n = null;
            h0Var.drawableStateChanged();
        }
    }

    public h0(Context context, boolean z5) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f793a = new Rect();
        this.f794c = 0;
        this.f795d = 0;
        this.f796e = 0;
        this.f = 0;
        this.f801k = z5;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f798h = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
    }

    public final int a(int i5, int i6) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < count; i8++) {
            int itemViewType = adapter.getItemViewType(i8);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i8, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i5, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i8 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i6) {
                return i6;
            }
        }
        return measuredHeight;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f801k || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f801k || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f801k || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f801k && this.f800j) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f804n = null;
        super.onDetachedFromWindow();
    }

    public void setListSelectionHidden(boolean z5) {
        this.f800j = z5;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f799i = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f794c = rect.left;
        this.f795d = rect.top;
        this.f796e = rect.right;
        this.f = rect.bottom;
    }

    private void setSelectorEnabled(boolean z5) {
        a aVar = this.f799i;
        if (aVar != null) {
            aVar.f805c = z5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent, int i5) {
        boolean z5;
        boolean z6;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z7 = false;
        if (actionMasked == 1) {
            z5 = false;
        } else {
            if (actionMasked != 2) {
                z5 = actionMasked != 3;
                if (z5 || z7) {
                    this.f802l = false;
                    setPressed(false);
                    drawableStateChanged();
                    childAt2 = getChildAt(this.f797g - getFirstVisiblePosition());
                    if (childAt2 != null) {
                        childAt2.setPressed(false);
                    }
                }
                if (z5) {
                    j0.d dVar = this.f803m;
                    if (dVar != null) {
                        if (dVar.f3464q) {
                            dVar.d();
                        }
                        dVar.f3464q = false;
                    }
                } else {
                    if (this.f803m == null) {
                        this.f803m = new j0.d(this);
                    }
                    j0.d dVar2 = this.f803m;
                    boolean z8 = dVar2.f3464q;
                    dVar2.f3464q = true;
                    dVar2.onTouch(this, motionEvent);
                }
                return z5;
            }
            z5 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i5);
        if (iFindPointerIndex >= 0) {
            int x5 = (int) motionEvent.getX(iFindPointerIndex);
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x5, y5);
            if (iPointToPosition == -1) {
                z7 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x5;
                float f5 = y5;
                this.f802l = true;
                drawableHotspotChanged(f, f5);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i6 = this.f797g;
                if (i6 != -1 && (childAt = getChildAt(i6 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f797g = iPointToPosition;
                childAt3.drawableHotspotChanged(f - childAt3.getLeft(), f5 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z9 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z9) {
                    selector.setVisible(false, false);
                }
                Field field = this.f798h;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f793a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f794c;
                rect.top -= this.f795d;
                rect.right += this.f796e;
                rect.bottom += this.f;
                try {
                    boolean z10 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z10) {
                        field.set(this, Boolean.valueOf(!z10));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e5) {
                    e5.printStackTrace();
                }
                if (z9) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    z6 = false;
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                } else {
                    z6 = false;
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f, f5);
                }
                setSelectorEnabled(z6);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z5 = true;
                z7 = false;
            }
        }
        if (z5) {
            this.f802l = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f797g - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
        }
        if (z5) {
        }
        return z5;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f793a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f804n != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        Drawable selector = getSelector();
        if (selector != null && this.f802l && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f804n == null) {
            b bVar = new b();
            this.f804n = bVar;
            post(bVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                Drawable selector = getSelector();
                if (selector != null && this.f802l && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f797g = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f804n;
        if (bVar != null) {
            h0 h0Var = h0.this;
            h0Var.f804n = null;
            h0Var.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }
}
