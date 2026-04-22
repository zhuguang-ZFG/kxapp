package j1;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface d {

    public static class a implements TypeEvaluator<C0049d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f3488b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0049d f3489a = new C0049d();

        @Override // android.animation.TypeEvaluator
        public final C0049d evaluate(float f, C0049d c0049d, C0049d c0049d2) {
            C0049d c0049d3 = c0049d;
            C0049d c0049d4 = c0049d2;
            float f5 = c0049d3.f3492a;
            float f6 = 1.0f - f;
            float f7 = (c0049d4.f3492a * f) + (f5 * f6);
            float f8 = c0049d3.f3493b;
            float f9 = (c0049d4.f3493b * f) + (f8 * f6);
            float f10 = c0049d3.f3494c;
            float f11 = (f * c0049d4.f3494c) + (f6 * f10);
            C0049d c0049d5 = this.f3489a;
            c0049d5.f3492a = f7;
            c0049d5.f3493b = f9;
            c0049d5.f3494c = f11;
            return c0049d5;
        }
    }

    public static class b extends Property<d, C0049d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f3490a = new b();

        public b() {
            super(C0049d.class, "circularReveal");
        }

        @Override // android.util.Property
        public final C0049d get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(d dVar, C0049d c0049d) {
            dVar.setRevealInfo(c0049d);
        }
    }

    public static class c extends Property<d, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f3491a = new c();

        public c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        public final Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: j1.d$d, reason: collision with other inner class name */
    public static class C0049d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3494c;

        public C0049d() {
        }

        public C0049d(float f, float f5, float f6) {
            this.f3492a = f;
            this.f3493b = f5;
            this.f3494c = f6;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    C0049d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i5);

    void setRevealInfo(C0049d c0049d);
}
