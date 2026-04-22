package com.kvenjoy.kdraw.virtual;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.kvenjoy.kdraw.R;
import java.text.DecimalFormat;
import java.text.MessageFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VirtualView extends GLSurfaceView implements View.OnTouchListener, GestureDetector.OnGestureListener {
    private static final DecimalFormat format = new DecimalFormat("####.00");
    private GestureDetector gestureDetector;
    private VirtualRender render;

    public VirtualView(Context context) {
        super(context);
        init();
    }

    public VirtualView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void init() {
        VirtualRender virtualRender = new VirtualRender();
        this.render = virtualRender;
        setRenderer(virtualRender);
        this.gestureDetector = new GestureDetector(getContext(), this);
        setOnTouchListener(this);
    }

    public void dispose() {
        this.render.dispose();
    }

    public String getInfo() {
        float objectWidth = this.render.getObjectWidth();
        float objectHeight = this.render.getObjectHeight();
        String string = getContext().getString(R.string.virtual_info);
        DecimalFormat decimalFormat = format;
        return MessageFormat.format(string, decimalFormat.format(objectWidth), decimalFormat.format(objectHeight));
    }

    public VirtualRender getRender() {
        return this.render;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f5) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f5) {
        this.render.mouseDrag(f, f5);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }
}
