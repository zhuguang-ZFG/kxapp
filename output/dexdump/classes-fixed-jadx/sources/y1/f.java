package y1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends v1.f {
    public int A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f6080y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f6081z;

    public f() {
        this(null);
    }

    public f(v1.i iVar) {
        super(iVar == null ? new v1.i() : iVar);
        Paint paint = new Paint(1);
        this.f6080y = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f6081z = new RectF();
    }

    public final void n(float f, float f5, float f6, float f7) {
        RectF rectF = this.f6081z;
        if (f == rectF.left && f5 == rectF.top && f6 == rectF.right && f7 == rectF.bottom) {
            return;
        }
        rectF.set(f, f5, f6, f7);
        invalidateSelf();
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        } else {
            this.A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas);
        canvas.drawRect(this.f6081z, this.f6080y);
        if (!(getCallback() instanceof View)) {
            canvas.restoreToCount(this.A);
        }
    }
}
