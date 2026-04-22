package l1;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f3801a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3804e;

    public a(Dialog dialog, Rect rect) {
        this.f3801a = dialog;
        this.f3802c = rect.left;
        this.f3803d = rect.top;
        this.f3804e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f3802c;
        int width = viewFindViewById.getWidth() + left;
        if (new RectF(left, viewFindViewById.getTop() + this.f3803d, width, viewFindViewById.getHeight() + r4).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i5 = this.f3804e;
            motionEventObtain.setLocation((-i5) - 1, (-i5) - 1);
        }
        view.performClick();
        return this.f3801a.onTouchEvent(motionEventObtain);
    }
}
