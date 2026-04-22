package g1;

import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import com.kvenjoy.kdraw.R;
import v1.i;
import v1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a extends m.a implements Checkable, m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3254e = {R.attr.state_dragged};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3255d;

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0043a {
    }

    private RectF getBoundsAsRectF() {
        new RectF();
        throw null;
    }

    @Override // m.a
    public ColorStateList getCardBackgroundColor() {
        throw null;
    }

    public ColorStateList getCardForegroundColor() {
        throw null;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        throw null;
    }

    public int getCheckedIconMargin() {
        throw null;
    }

    public int getCheckedIconSize() {
        throw null;
    }

    public ColorStateList getCheckedIconTint() {
        throw null;
    }

    @Override // m.a
    public int getContentPaddingBottom() {
        throw null;
    }

    @Override // m.a
    public int getContentPaddingLeft() {
        throw null;
    }

    @Override // m.a
    public int getContentPaddingRight() {
        throw null;
    }

    @Override // m.a
    public int getContentPaddingTop() {
        throw null;
    }

    public float getProgress() {
        throw null;
    }

    @Override // m.a
    public float getRadius() {
        throw null;
    }

    public ColorStateList getRippleColor() {
        throw null;
    }

    public i getShapeAppearanceModel() {
        throw null;
    }

    @Deprecated
    public int getStrokeColor() {
        throw null;
    }

    public ColorStateList getStrokeColorStateList() {
        throw null;
    }

    public int getStrokeWidth() {
        throw null;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(false);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(false);
    }

    @Override // m.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        getMeasuredWidth();
        getMeasuredHeight();
        throw null;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // m.a
    public void setCardBackgroundColor(int i5) {
        ColorStateList.valueOf(i5);
        throw null;
    }

    @Override // m.a
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        throw null;
    }

    @Override // m.a
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        throw null;
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setCheckable(boolean z5) {
        throw null;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
    }

    public void setCheckedIcon(Drawable drawable) {
        throw null;
    }

    public void setCheckedIconMargin(int i5) {
        throw null;
    }

    public void setCheckedIconMarginResource(int i5) {
        if (i5 == -1) {
            return;
        }
        getResources().getDimensionPixelSize(i5);
        throw null;
    }

    public void setCheckedIconResource(int i5) {
        d.a.c(getContext(), i5);
        throw null;
    }

    public void setCheckedIconSize(int i5) {
        throw null;
    }

    public void setCheckedIconSizeResource(int i5) {
        if (i5 == 0) {
            return;
        }
        getResources().getDimensionPixelSize(i5);
        throw null;
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        throw null;
    }

    @Override // android.view.View
    public void setClickable(boolean z5) {
        super.setClickable(z5);
    }

    @Override // m.a
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        throw null;
    }

    public void setOnCheckedChangeListener(InterfaceC0043a interfaceC0043a) {
    }

    @Override // m.a
    public void setPreventCornerOverlap(boolean z5) {
        super.setPreventCornerOverlap(z5);
        throw null;
    }

    public void setProgress(float f) {
        throw null;
    }

    @Override // m.a
    public void setRadius(float f) {
        super.setRadius(f);
        throw null;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setRippleColorResource(int i5) {
        d.a.b(getContext(), i5);
        throw null;
    }

    @Override // v1.m
    public void setShapeAppearanceModel(i iVar) {
        setClipToOutline(iVar.c(getBoundsAsRectF()));
        throw null;
    }

    public void setStrokeColor(int i5) {
        ColorStateList.valueOf(i5);
        throw null;
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setStrokeWidth(int i5) {
        throw null;
    }

    @Override // m.a
    public void setUseCompatPadding(boolean z5) {
        super.setUseCompatPadding(z5);
        throw null;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 3);
        if (this.f3255d) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3254e);
        }
        return iArrOnCreateDrawableState;
    }

    public void setDragged(boolean z5) {
        if (this.f3255d != z5) {
            this.f3255d = z5;
            refreshDrawableState();
            if (Build.VERSION.SDK_INT > 26) {
                throw null;
            }
            invalidate();
        }
    }
}
