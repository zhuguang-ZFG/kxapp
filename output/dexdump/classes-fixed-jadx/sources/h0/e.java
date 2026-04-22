package h0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3360a;

    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f3361a;

        public a(e eVar) {
            this.f3361a = eVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i5) {
            d dVarA = this.f3361a.a(i5);
            if (dVarA == null) {
                return null;
            }
            return dVarA.f3345a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i5) {
            this.f3361a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i5, int i6, Bundle bundle) {
            return this.f3361a.c(i5, i6, bundle);
        }
    }

    public static class b extends a {
        public b(e eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i5) {
            d dVarB = this.f3361a.b(i5);
            if (dVarB == null) {
                return null;
            }
            return dVarB.f3345a;
        }
    }

    public static class c extends b {
        public c(e eVar) {
            super(eVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i5, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3361a.getClass();
        }
    }

    public e() {
        this.f3360a = Build.VERSION.SDK_INT >= 26 ? new c(this) : new b(this);
    }

    public e(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f3360a = accessibilityNodeProvider;
    }

    public d a(int i5) {
        return null;
    }

    public d b(int i5) {
        return null;
    }

    public boolean c(int i5, int i6, Bundle bundle) {
        return false;
    }
}
