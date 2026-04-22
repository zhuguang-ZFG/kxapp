package g0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f3197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f3198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f3199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3201e;

    public g(View view) {
        this.f3199c = view;
    }

    public final boolean c(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        ViewParent viewParentF;
        int i8;
        int i9;
        int[] iArr3;
        if (!this.f3200d || (viewParentF = f(i7)) == null) {
            return false;
        }
        if (i5 == 0 && i6 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f3199c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i8 = iArr2[0];
            i9 = iArr2[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr == null) {
            if (this.f3201e == null) {
                this.f3201e = new int[2];
            }
            iArr3 = this.f3201e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view2 = this.f3199c;
        if (viewParentF instanceof h) {
            ((h) viewParentF).j(view2, i5, i6, iArr3, i7);
        } else if (i7 == 0) {
            try {
                viewParentF.onNestedPreScroll(view2, i5, i6, iArr3);
            } catch (AbstractMethodError e5) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreScroll", e5);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i8;
            iArr2[1] = iArr2[1] - i9;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final void d(int i5, int i6, int i7, int[] iArr) {
        e(0, i5, 0, i6, null, i7, iArr);
    }

    public final boolean e(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        ViewParent viewParentF;
        int i10;
        int i11;
        int[] iArr3;
        if (!this.f3200d || (viewParentF = f(i9)) == null) {
            return false;
        }
        if (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f3199c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i10 = iArr[0];
            i11 = iArr[1];
        } else {
            i10 = 0;
            i11 = 0;
        }
        if (iArr2 == null) {
            if (this.f3201e == null) {
                this.f3201e = new int[2];
            }
            int[] iArr4 = this.f3201e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view2 = this.f3199c;
        if (viewParentF instanceof i) {
            ((i) viewParentF).m(view2, i5, i6, i7, i8, i9, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i7;
            iArr3[1] = iArr3[1] + i8;
            if (viewParentF instanceof h) {
                ((h) viewParentF).n(view2, i5, i6, i7, i8, i9);
            } else if (i9 == 0) {
                try {
                    viewParentF.onNestedScroll(view2, i5, i6, i7, i8);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedScroll", e5);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        }
        return true;
    }

    public final ViewParent f(int i5) {
        if (i5 == 0) {
            return this.f3197a;
        }
        if (i5 != 1) {
            return null;
        }
        return this.f3198b;
    }

    public final boolean a(float f, float f5, boolean z5) {
        ViewParent viewParentF;
        if (!this.f3200d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return viewParentF.onNestedFling(this.f3199c, f, f5, z5);
        } catch (AbstractMethodError e5) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedFling", e5);
            return false;
        }
    }

    public final boolean b(float f, float f5) {
        ViewParent viewParentF;
        if (!this.f3200d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return viewParentF.onNestedPreFling(this.f3199c, f, f5);
        } catch (AbstractMethodError e5) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreFling", e5);
            return false;
        }
    }

    public final boolean g(int i5, int i6) {
        boolean z5;
        boolean zOnStartNestedScroll;
        if (f(i6) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return true;
        }
        if (this.f3200d) {
            View view = this.f3199c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z6 = parent instanceof h;
                if (z6) {
                    zOnStartNestedScroll = ((h) parent).o(view2, view, i5, i6);
                } else if (i6 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i5);
                    } catch (AbstractMethodError e5) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e5);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i6 != 0) {
                        if (i6 == 1) {
                            this.f3198b = parent;
                        }
                    } else {
                        this.f3197a = parent;
                    }
                    if (z6) {
                        ((h) parent).h(view2, view, i5, i6);
                    } else if (i6 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view2, view, i5);
                        } catch (AbstractMethodError e6) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e6);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    public final void h(int i5) {
        ViewParent viewParentF = f(i5);
        if (viewParentF != null) {
            boolean z5 = viewParentF instanceof h;
            View view = this.f3199c;
            if (z5) {
                ((h) viewParentF).i(view, i5);
            } else if (i5 == 0) {
                try {
                    viewParentF.onStopNestedScroll(view);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onStopNestedScroll", e5);
                }
            }
            if (i5 != 0) {
                if (i5 == 1) {
                    this.f3198b = null;
                    return;
                }
                return;
            }
            this.f3197a = null;
        }
    }
}
