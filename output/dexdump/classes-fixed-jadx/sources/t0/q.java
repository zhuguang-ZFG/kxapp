package t0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f4921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4922b;

    public static class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(q.f4921a.s0(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f) {
            float fFloatValue = f.floatValue();
            q.f4921a.t0(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b() {
            super(Rect.class, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            view.setClipBounds(rect);
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        f4921a = i5 >= 29 ? new w() : i5 >= 23 ? new v() : i5 >= 22 ? new u() : new t();
        f4922b = new a();
        new b();
    }

    public static void a(View view, int i5, int i6, int i7, int i8) {
        f4921a.l0(view, i5, i6, i7, i8);
    }
}
