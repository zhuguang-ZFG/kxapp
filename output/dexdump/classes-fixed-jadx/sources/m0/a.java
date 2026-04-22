package m0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import g0.p;
import g0.v;
import h0.d;
import h0.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import m0.b;
import n.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends g0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f3834n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final C0054a o = new C0054a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f3835p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f3839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f3840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f3841j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3836d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f3837e = new Rect();
    public final Rect f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3838g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3842k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3843l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3844m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    public static class C0054a implements b.a<d> {
    }

    public static class b {
    }

    public class c extends e {
        public c() {
        }

        @Override // h0.e
        public final d b(int i5) {
            a aVar = a.this;
            int i6 = i5 == 2 ? aVar.f3842k : aVar.f3843l;
            if (i6 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i6);
        }

        @Override // h0.e
        public final d a(int i5) {
            return new d(AccessibilityNodeInfo.obtain(a.this.n(i5).f3345a));
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
        @Override // h0.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean c(int i5, int i6, Bundle bundle) {
            int i7;
            a aVar = a.this;
            View view = aVar.f3840i;
            if (i5 == -1) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                return view.performAccessibilityAction(i6, bundle);
            }
            boolean z5 = true;
            if (i6 == 1) {
                return aVar.s(i5);
            }
            if (i6 == 2) {
                return aVar.j(i5);
            }
            if (i6 == 64) {
                AccessibilityManager accessibilityManager = aVar.f3839h;
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i7 = aVar.f3842k) != i5) {
                    if (i7 != Integer.MIN_VALUE) {
                        aVar.f3842k = Integer.MIN_VALUE;
                        aVar.f3840i.invalidate();
                        aVar.t(i7, 65536);
                    }
                    aVar.f3842k = i5;
                    view.invalidate();
                    aVar.t(i5, 32768);
                }
            } else {
                if (i6 != 128) {
                    return aVar.o(i5, i6);
                }
                if (aVar.f3842k == i5) {
                    aVar.f3842k = Integer.MIN_VALUE;
                    view.invalidate();
                    aVar.t(i5, 65536);
                } else {
                    z5 = false;
                }
            }
            return z5;
        }
    }

    @Override // g0.a
    public final e b(View view) {
        if (this.f3841j == null) {
            this.f3841j = new c();
        }
        return this.f3841j;
    }

    @Override // g0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    public final boolean j(int i5) {
        if (this.f3843l != i5) {
            return false;
        }
        this.f3843l = Integer.MIN_VALUE;
        r(i5, false);
        t(i5, 8);
        return true;
    }

    public abstract void l(ArrayList arrayList);

    public final d n(int i5) {
        if (i5 != -1) {
            return k(i5);
        }
        View view = this.f3840i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        d dVar = new d(accessibilityNodeInfoObtain);
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            dVar.f3345a.addChild(view, ((Integer) arrayList.get(i6)).intValue());
        }
        return dVar;
    }

    public abstract boolean o(int i5, int i6);

    public void p(d dVar) {
    }

    public abstract void q(int i5, d dVar);

    public void r(int i5, boolean z5) {
    }

    public final boolean s(int i5) {
        int i6;
        View view = this.f3840i;
        if ((!view.isFocused() && !view.requestFocus()) || (i6 = this.f3843l) == i5) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            j(i6);
        }
        this.f3843l = i5;
        r(i5, true);
        t(i5, 8);
        return true;
    }

    public final void u(int i5) {
        int i6 = this.f3844m;
        if (i6 == i5) {
            return;
        }
        this.f3844m = i5;
        t(i5, 128);
        t(i6, 256);
    }

    @Override // g0.a
    public final void d(View view, d dVar) {
        this.f3178a.onInitializeAccessibilityNodeInfo(view, dVar.f3345a);
        p(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x013a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(int i5, Rect rect) {
        Object obj;
        d dVar;
        int i6;
        int i7;
        int iWidth;
        int i8;
        int i9;
        boolean z5;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        i iVar = new i();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iVar.d(i10, k(i10));
        }
        int i11 = this.f3843l;
        int i12 = Integer.MIN_VALUE;
        d dVar2 = i11 == Integer.MIN_VALUE ? null : (d) iVar.c(i11, null);
        C0054a c0054a = o;
        b bVar = f3835p;
        View view = this.f3840i;
        if (i5 == 1 || i5 == 2) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            boolean z6 = view.getLayoutDirection() == 1;
            bVar.getClass();
            int i13 = iVar.f3932d;
            ArrayList arrayList2 = new ArrayList(i13);
            for (int i14 = 0; i14 < i13; i14++) {
                arrayList2.add((d) iVar.f3931c[i14]);
            }
            Collections.sort(arrayList2, new b.C0055b(z6, c0054a));
            if (i5 == 1) {
                int size = arrayList2.size();
                if (dVar2 != null) {
                    size = arrayList2.indexOf(dVar2);
                }
                int i15 = size - 1;
                obj = i15 >= 0 ? arrayList2.get(i15) : null;
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (dVar2 == null ? -1 : arrayList2.lastIndexOf(dVar2)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
            }
            dVar = (d) obj;
        } else {
            if (i5 != 17 && i5 != 33 && i5 != 66 && i5 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i16 = this.f3843l;
            if (i16 != Integer.MIN_VALUE) {
                n(i16).d(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i5 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i5 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i5 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i5 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i5 != 17) {
                if (i5 == 33) {
                    iHeight = rect2.height() + 1;
                } else if (i5 == 66) {
                    iWidth = -(rect2.width() + 1);
                    i7 = 0;
                } else {
                    if (i5 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect2.height() + 1);
                }
                rect3.offset(0, iHeight);
                bVar.getClass();
                i8 = iVar.f3932d;
                Rect rect4 = new Rect();
                d dVar3 = null;
                for (i9 = 0; i9 < i8; i9++) {
                    d dVar4 = (d) iVar.f3931c[i9];
                    if (dVar4 != dVar2) {
                        c0054a.getClass();
                        dVar4.d(rect4);
                        if (m0.b.c(i5, rect2, rect4)) {
                            if (m0.b.c(i5, rect2, rect3) && !m0.b.a(i5, rect2, rect4, rect3)) {
                                if (!m0.b.a(i5, rect2, rect3, rect4)) {
                                    int iD = m0.b.d(i5, rect2, rect4);
                                    int iE = m0.b.e(i5, rect2, rect4);
                                    int i17 = (iE * iE) + (iD * 13 * iD);
                                    int iD2 = m0.b.d(i5, rect2, rect3);
                                    int iE2 = m0.b.e(i5, rect2, rect3);
                                    if (i17 < (iE2 * iE2) + (iD2 * 13 * iD2)) {
                                    }
                                    if (!z5) {
                                        rect3.set(rect4);
                                        dVar3 = dVar4;
                                    }
                                }
                                z5 = false;
                                if (!z5) {
                                }
                            }
                            z5 = true;
                            if (!z5) {
                            }
                        } else {
                            z5 = false;
                            if (!z5) {
                            }
                        }
                    }
                }
                dVar = dVar3;
            } else {
                i7 = 0;
                iWidth = rect2.width() + 1;
            }
            rect3.offset(iWidth, i7);
            bVar.getClass();
            i8 = iVar.f3932d;
            Rect rect42 = new Rect();
            d dVar32 = null;
            while (i9 < i8) {
            }
            dVar = dVar32;
        }
        if (dVar != null) {
            int i18 = 0;
            while (true) {
                if (i18 >= iVar.f3932d) {
                    i6 = -1;
                    break;
                }
                if (iVar.f3931c[i18] == dVar) {
                    i6 = i18;
                    break;
                }
                i18++;
            }
            i12 = iVar.f3930a[i6];
        }
        return s(i12);
    }

    public final void t(int i5, int i6) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i5 == Integer.MIN_VALUE || !this.f3839h.isEnabled() || (parent = (view = this.f3840i).getParent()) == null) {
            return;
        }
        if (i5 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i6);
            d dVarN = n(i5);
            accessibilityEventObtain.getText().add(dVarN.e());
            AccessibilityNodeInfo accessibilityNodeInfo = dVarN.f3345a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            accessibilityEventObtain.setSource(view, i5);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i6);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    public a(View view) {
        if (view != null) {
            this.f3840i = view;
            this.f3839h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    public final d k(int i5) {
        boolean z5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        d dVar = new d(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        dVar.g("android.view.View");
        Rect rect = f3834n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        dVar.f3346b = -1;
        View view = this.f3840i;
        accessibilityNodeInfoObtain.setParent(view);
        q(i5, dVar);
        if (dVar.e() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f3837e;
        dVar.d(rect2);
        if (!rect2.equals(rect)) {
            int actions = accessibilityNodeInfoObtain.getActions();
            if ((actions & 64) == 0) {
                if ((actions & 128) == 0) {
                    accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
                    dVar.f3347c = i5;
                    accessibilityNodeInfoObtain.setSource(view, i5);
                    boolean z6 = false;
                    if (this.f3842k == i5) {
                        accessibilityNodeInfoObtain.setAccessibilityFocused(true);
                        dVar.a(128);
                    } else {
                        accessibilityNodeInfoObtain.setAccessibilityFocused(false);
                        dVar.a(64);
                    }
                    if (this.f3843l == i5) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        dVar.a(2);
                    } else if (accessibilityNodeInfoObtain.isFocusable()) {
                        dVar.a(1);
                    }
                    accessibilityNodeInfoObtain.setFocused(z5);
                    int[] iArr = this.f3838g;
                    view.getLocationOnScreen(iArr);
                    Rect rect3 = this.f3836d;
                    accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
                    if (rect3.equals(rect)) {
                        dVar.d(rect3);
                        if (dVar.f3346b != -1) {
                            d dVar2 = new d(AccessibilityNodeInfo.obtain());
                            int i6 = dVar.f3346b;
                            while (true) {
                                accessibilityNodeInfo = dVar2.f3345a;
                                if (i6 == -1) {
                                    break;
                                }
                                dVar2.f3346b = -1;
                                accessibilityNodeInfo.setParent(view, -1);
                                accessibilityNodeInfo.setBoundsInParent(rect);
                                q(i6, dVar2);
                                dVar2.d(rect2);
                                rect3.offset(rect2.left, rect2.top);
                                i6 = dVar2.f3346b;
                            }
                            accessibilityNodeInfo.recycle();
                        }
                        rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                    }
                    Rect rect4 = this.f;
                    if (view.getLocalVisibleRect(rect4)) {
                        rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                        if (rect3.intersect(rect4)) {
                            dVar.f3345a.setBoundsInScreen(rect3);
                            if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                                while (true) {
                                    Object parent = view.getParent();
                                    if (parent instanceof View) {
                                        view = (View) parent;
                                        if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                            break;
                                        }
                                    } else if (parent != null) {
                                        z6 = true;
                                    }
                                }
                            }
                            if (z6) {
                                accessibilityNodeInfoObtain.setVisibleToUser(true);
                            }
                        }
                    }
                    return dVar;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }
}
