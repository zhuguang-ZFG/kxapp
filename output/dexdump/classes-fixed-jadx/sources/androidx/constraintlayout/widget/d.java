package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1113a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f1114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1115d;

    public View getContent() {
        return this.f1114c;
    }

    public int getEmptyVisibility() {
        return this.f1115d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i5) {
        View viewFindViewById;
        if (this.f1113a == i5) {
            return;
        }
        View view = this.f1114c;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.f1114c.getLayoutParams()).f990a0 = false;
            this.f1114c = null;
        }
        this.f1113a = i5;
        if (i5 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i5)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i5) {
        this.f1115d = i5;
    }
}
