package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class o extends RecyclerView.v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f1869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f1870l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1872n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1867i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f1868j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1871m = false;
    public int o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1873p = 0;

    public o(Context context) {
        this.f1870l = context.getResources().getDisplayMetrics();
    }

    public static int e(int i5, int i6, int i7, int i8, int i9) {
        if (i9 == -1) {
            return i7 - i5;
        }
        if (i9 != 0) {
            if (i9 == 1) {
                return i8 - i6;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i10 = i7 - i5;
        if (i10 > 0) {
            return i10;
        }
        int i11 = i8 - i6;
        if (i11 < 0) {
            return i11;
        }
        return 0;
    }

    public float f(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    @Override // androidx.recyclerview.widget.RecyclerView.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(View view, RecyclerView.v.a aVar) {
        int i5;
        int iE;
        PointF pointF = this.f1869k;
        int i6 = -1;
        int iE2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            i5 = f == 0.0f ? 0 : f > 0.0f ? 1 : -1;
        }
        RecyclerView.l lVar = this.f1653c;
        if (lVar == null || !lVar.d()) {
            iE = 0;
        } else {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            iE = e((view.getLeft() - ((RecyclerView.m) view.getLayoutParams()).f1633b.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, view.getRight() + ((RecyclerView.m) view.getLayoutParams()).f1633b.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, lVar.A(), lVar.f1625n - lVar.B(), i5);
        }
        PointF pointF2 = this.f1869k;
        if (pointF2 != null) {
            float f5 = pointF2.y;
            if (f5 == 0.0f) {
                i6 = 0;
            } else if (f5 > 0.0f) {
                i6 = 1;
            }
        }
        RecyclerView.l lVar2 = this.f1653c;
        if (lVar2 != null && lVar2.e()) {
            RecyclerView.m mVar2 = (RecyclerView.m) view.getLayoutParams();
            iE2 = e((view.getTop() - ((RecyclerView.m) view.getLayoutParams()).f1633b.top) - ((ViewGroup.MarginLayoutParams) mVar2).topMargin, view.getBottom() + ((RecyclerView.m) view.getLayoutParams()).f1633b.bottom + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin, lVar2.C(), lVar2.o - lVar2.z(), i6);
        }
        int iCeil = (int) Math.ceil(((double) g((int) Math.sqrt((iE2 * iE2) + (iE * iE)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1868j;
            aVar.f1658a = -iE;
            aVar.f1659b = -iE2;
            aVar.f1660c = iCeil;
            aVar.f1662e = decelerateInterpolator;
            aVar.f = true;
        }
    }

    public int g(int i5) {
        float fAbs = Math.abs(i5);
        if (!this.f1871m) {
            this.f1872n = f(this.f1870l);
            this.f1871m = true;
        }
        return (int) Math.ceil(fAbs * this.f1872n);
    }
}
