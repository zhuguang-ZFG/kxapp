package com.kvenjoy.kdraw;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.Interpolator;
import android.widget.ScrollView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SmoothScrollView extends ScrollView {
    private static final Interpolator INTERPOLATOR = new AnticipateOvershootInterpolator(1.0f);
    private static final long SCROLL_DURATION = 1500;
    private SmoothScroller smoothScroller;

    public class SmoothScroller extends CountDownTimer {
        private final int deltaX;
        private final int deltaY;
        private final int fromX;
        private final int fromY;
        private final float scrollTime;

        public SmoothScroller(long j5, int i5, int i6, int i7, int i8) {
            super(j5, 1L);
            this.scrollTime = j5;
            this.fromX = i5;
            this.fromY = i6;
            this.deltaX = i7;
            this.deltaY = i8;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            int i5 = this.fromX + ((int) (this.deltaX * 1.0f));
            int i6 = this.fromY + ((int) (this.deltaY * 1.0f));
            SmoothScrollView.this.smoothScroller = null;
            SmoothScrollView.this.scrollTo(i5, i6);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j5) {
            float f = this.scrollTime;
            float interpolation = SmoothScrollView.INTERPOLATOR.getInterpolation((f - j5) / f);
            SmoothScrollView.this.smoothScrollTo(this.fromX + ((int) (this.deltaX * interpolation)), this.fromY + ((int) (interpolation * this.deltaY)));
        }
    }

    public SmoothScrollView(Context context) {
        this(context, null, 0);
    }

    public SmoothScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmoothScrollView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        setSmoothScrollingEnabled(true);
    }

    @Override // android.widget.ScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (this.smoothScroller != null) {
            return true;
        }
        return super.executeKeyEvent(keyEvent);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.smoothScroller != null) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.smoothScroller != null) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setSmoothScrollTo(int i5, int i6) {
        SmoothScroller smoothScroller = this.smoothScroller;
        if (smoothScroller != null) {
            smoothScroller.cancel();
        }
        int scrollY = i6 - getScrollY();
        SmoothScroller smoothScroller2 = new SmoothScroller(SCROLL_DURATION, getScrollX(), getScrollY(), i5 - getScrollX(), scrollY);
        this.smoothScroller = smoothScroller2;
        smoothScroller2.start();
    }
}
