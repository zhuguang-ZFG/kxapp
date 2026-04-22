package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1884e;

    public static class a extends g0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final x f1885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap f1886e = new WeakHashMap();

        public a(x xVar) {
            this.f1885d = xVar;
        }

        @Override // g0.a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // g0.a
        public final h0.e b(View view) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // g0.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1886e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : super.f(viewGroup, view, accessibilityEvent);
        }

        @Override // g0.a
        public final void h(View view, int i5) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            if (aVar != null) {
                aVar.h(view, i5);
            } else {
                super.h(view, i5);
            }
        }

        @Override // g0.a
        public final void i(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = (g0.a) this.f1886e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            x xVar = this.f1885d;
            RecyclerView recyclerView = xVar.f1883d;
            if (!(!recyclerView.f1593s || recyclerView.f1600z || recyclerView.f1569e.g())) {
                RecyclerView recyclerView2 = xVar.f1883d;
                if (recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().P(view, dVar);
                    g0.a aVar = (g0.a) this.f1886e.get(view);
                    if (aVar != null) {
                        aVar.d(view, dVar);
                        return;
                    }
                }
            }
            this.f3178a.onInitializeAccessibilityNodeInfo(view, dVar.f3345a);
        }

        @Override // g0.a
        public final boolean g(View view, int i5, Bundle bundle) {
            x xVar = this.f1885d;
            RecyclerView recyclerView = xVar.f1883d;
            if (!(!recyclerView.f1593s || recyclerView.f1600z || recyclerView.f1569e.g())) {
                RecyclerView recyclerView2 = xVar.f1883d;
                if (recyclerView2.getLayoutManager() != null) {
                    g0.a aVar = (g0.a) this.f1886e.get(view);
                    if (aVar != null) {
                        if (aVar.g(view, i5, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i5, bundle)) {
                        return true;
                    }
                    RecyclerView.r rVar = recyclerView2.getLayoutManager().f1614b.f1565c;
                    return false;
                }
            }
            return super.g(view, i5, bundle);
        }
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.f1883d;
        if ((!recyclerView.f1593s || recyclerView.f1600z || recyclerView.f1569e.g()) || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1614b;
        RecyclerView.r rVar = recyclerView2.f1565c;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f1614b.canScrollHorizontally(-1)) {
            dVar.a(OSSConstants.DEFAULT_BUFFER_SIZE);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f1614b.canScrollVertically(1) || layoutManager.f1614b.canScrollHorizontally(1)) {
            dVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        RecyclerView.w wVar = recyclerView2.f1568d0;
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.F(rVar, wVar), layoutManager.x(rVar, wVar), false, 0));
    }

    public x(RecyclerView recyclerView) {
        this.f1883d = recyclerView;
        a aVar = this.f1884e;
        this.f1884e = aVar == null ? new a(this) : aVar;
    }

    @Override // g0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        boolean z5;
        super.c(view, accessibilityEvent);
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = this.f1883d;
            if (recyclerView.f1593s && !recyclerView.f1600z && !recyclerView.f1569e.g()) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                RecyclerView recyclerView2 = (RecyclerView) view;
                if (recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().O(accessibilityEvent);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[PHI: r0
  0x0090: PHI (r0v10 int) = (r0v6 int), (r0v14 int) binds: [B:34:0x0081, B:27:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // g0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(View view, int i5, Bundle bundle) {
        boolean z5;
        int iC;
        int iA;
        if (super.g(view, i5, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1883d;
        if (recyclerView.f1593s && !recyclerView.f1600z && !recyclerView.f1569e.g()) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5 || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1614b;
        RecyclerView.r rVar = recyclerView2.f1565c;
        if (i5 != 4096) {
            if (i5 != 8192) {
                iA = 0;
                iC = 0;
            } else {
                if (recyclerView2.canScrollVertically(-1)) {
                    iC = -((layoutManager.o - layoutManager.C()) - layoutManager.z());
                } else {
                    iC = 0;
                }
                if (layoutManager.f1614b.canScrollHorizontally(-1)) {
                    iA = -((layoutManager.f1625n - layoutManager.A()) - layoutManager.B());
                } else {
                    iA = 0;
                }
            }
        } else {
            if (recyclerView2.canScrollVertically(1)) {
                iC = (layoutManager.o - layoutManager.C()) - layoutManager.z();
            } else {
                iC = 0;
            }
            if (layoutManager.f1614b.canScrollHorizontally(1)) {
                iA = (layoutManager.f1625n - layoutManager.A()) - layoutManager.B();
            }
        }
        if (iC == 0 && iA == 0) {
            return false;
        }
        layoutManager.f1614b.a0(iA, iC, true);
        return true;
    }
}
