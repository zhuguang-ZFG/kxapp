package p1;

import android.graphics.PorterDuff;
import android.view.View;
import g0.p;
import g0.v;
import g0.y;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n {

    public static class a implements g0.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f4290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f4291b;

        public a(b bVar, c cVar) {
            this.f4290a = bVar;
            this.f4291b = cVar;
        }

        @Override // g0.k
        public final y a(View view, y yVar) {
            return this.f4290a.a(view, yVar, new c(this.f4291b));
        }
    }

    public interface b {
        y a(View view, y yVar, c cVar);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4295d;

        public c(int i5, int i6, int i7, int i8) {
            this.f4292a = i5;
            this.f4293b = i6;
            this.f4294c = i7;
            this.f4295d = i8;
        }

        public c(c cVar) {
            this.f4292a = cVar.f4292a;
            this.f4293b = cVar.f4293b;
            this.f4294c = cVar.f4294c;
            this.f4295d = cVar.f4295d;
        }
    }

    public static PorterDuff.Mode c(int i5, PorterDuff.Mode mode) {
        if (i5 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i5 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i5 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i5) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void a(View view, b bVar) {
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        p.c.d(view, new a(bVar, new c(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new o());
        }
    }

    public static boolean b(View view) {
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        return view.getLayoutDirection() == 1;
    }
}
