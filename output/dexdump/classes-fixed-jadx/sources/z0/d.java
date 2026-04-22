package z0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class d<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f6207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6208b;

    public d() {
        this.f6208b = 0;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6208b = 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, V v5, int i5) {
        coordinatorLayout.r(v5, i5);
    }

    public final int s() {
        e eVar = this.f6207a;
        if (eVar != null) {
            return eVar.f6212d;
        }
        return 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v5, int i5) {
        t(coordinatorLayout, v5, i5);
        if (this.f6207a == null) {
            this.f6207a = new e(v5);
        }
        e eVar = this.f6207a;
        View view = eVar.f6209a;
        eVar.f6210b = view.getTop();
        eVar.f6211c = view.getLeft();
        this.f6207a.a();
        int i6 = this.f6208b;
        if (i6 != 0) {
            e eVar2 = this.f6207a;
            if (eVar2.f6212d != i6) {
                eVar2.f6212d = i6;
                eVar2.a();
            }
            this.f6208b = 0;
            return true;
        }
        return true;
    }
}
