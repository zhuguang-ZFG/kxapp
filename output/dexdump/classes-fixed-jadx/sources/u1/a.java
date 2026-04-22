package u1;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f5102i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f5103j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f5104k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f5105l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f5107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f5108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5110e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f5111g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f5112h;

    public a() {
        Paint paint = new Paint();
        this.f5112h = paint;
        this.f5106a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f5107b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f5108c = new Paint(paint2);
    }

    public final void a(int i5) {
        this.f5109d = z.a.c(i5, 68);
        this.f5110e = z.a.c(i5, 20);
        this.f = z.a.c(i5, 0);
        this.f5106a.setColor(this.f5109d);
    }
}
