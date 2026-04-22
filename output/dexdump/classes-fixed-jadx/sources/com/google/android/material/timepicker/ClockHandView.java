package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2463a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f2466e;
    public final RectF f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f2470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2471k;

    public interface a {
        void a(float f);
    }

    public final void a(float f) {
        b(f, false);
    }

    public final void b(float f, boolean z5) {
        float f5 = f % 360.0f;
        this.f2468h = f5;
        this.f2470j = Math.toRadians(f5 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.f2471k * ((float) Math.cos(this.f2470j))) + (getWidth() / 2);
        float fSin = (this.f2471k * ((float) Math.sin(this.f2470j))) + height;
        float f6 = this.f2464c;
        this.f.set(fCos - f6, fSin - f6, fCos + f6, fSin + f6);
        Iterator it = this.f2463a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f5);
        }
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f2463a = new ArrayList();
        Paint paint = new Paint();
        this.f2466e = paint;
        this.f = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.f5195n, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f2471k = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f2464c = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f2467g = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f2465d = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.f2471k * ((float) Math.cos(this.f2470j))) + width;
        float f = height;
        float fSin = (this.f2471k * ((float) Math.sin(this.f2470j))) + f;
        Paint paint = this.f2466e;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f2464c, paint);
        double dSin = Math.sin(this.f2470j);
        double dCos = Math.cos(this.f2470j);
        paint.setStrokeWidth(this.f2467g);
        canvas.drawLine(width, f, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(width, f, this.f2465d, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        a(this.f2468h);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        boolean z8 = false;
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 2) {
                z5 = false;
            } else {
                z5 = this.f2469i;
            }
            z6 = false;
        } else {
            this.f2469i = false;
            z5 = false;
            z6 = true;
        }
        boolean z9 = this.f2469i;
        int degrees = ((int) Math.toDegrees(Math.atan2(y5 - (getHeight() / 2), x5 - (getWidth() / 2)))) + 90;
        if (degrees < 0) {
            degrees += 360;
        }
        float f = degrees;
        if (this.f2468h != f) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z6 || !z7) {
            if (z7 || z5) {
                a(f);
                z8 = true;
            }
        } else {
            z8 = true;
        }
        this.f2469i = z9 | z8;
        return true;
    }
}
