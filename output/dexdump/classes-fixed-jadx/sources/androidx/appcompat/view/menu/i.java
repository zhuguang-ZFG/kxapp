package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f468e;
    public View f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j.a f471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.d f472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f474l;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    public i(int i5, int i6, Context context, View view, f fVar, boolean z5) {
        this.f469g = 8388611;
        this.f474l = new a();
        this.f464a = context;
        this.f465b = fVar;
        this.f = view;
        this.f466c = z5;
        this.f467d = i5;
        this.f468e = i6;
    }

    public i(Context context, f fVar, View view, boolean z5) {
        this(R.attr.actionOverflowMenuStyle, 0, context, view, fVar, z5);
    }

    public final boolean b() {
        i.d dVar = this.f472j;
        return dVar != null && dVar.b();
    }

    public void c() {
        this.f472j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f473k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final i.d a() {
        i.d lVar;
        if (this.f472j == null) {
            Context context = this.f464a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                lVar = new b(this.f464a, this.f, this.f467d, this.f468e, this.f466c);
            } else {
                lVar = new l(this.f467d, this.f468e, this.f464a, this.f, this.f465b, this.f466c);
            }
            lVar.n(this.f465b);
            lVar.t(this.f474l);
            lVar.p(this.f);
            lVar.l(this.f471i);
            lVar.q(this.f470h);
            lVar.r(this.f469g);
            this.f472j = lVar;
        }
        return this.f472j;
    }

    public final void d(int i5, int i6, boolean z5, boolean z6) {
        i.d dVarA = a();
        dVarA.u(z6);
        if (z5) {
            int i7 = this.f469g;
            View view = this.f;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            if ((Gravity.getAbsoluteGravity(i7, view.getLayoutDirection()) & 7) == 5) {
                i5 -= this.f.getWidth();
            }
            dVarA.s(i5);
            dVarA.v(i6);
            int i8 = (int) ((this.f464a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            dVarA.f3405a = new Rect(i5 - i8, i6 - i8, i5 + i8, i6 + i8);
        }
        dVarA.d();
    }
}
