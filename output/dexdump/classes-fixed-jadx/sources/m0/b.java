package m0;

import android.graphics.Rect;
import h0.d;
import java.util.Comparator;
import m0.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    public interface a<T> {
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    public static class C0055b<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f3846a = new Rect();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f3847c = new Rect();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f3848d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a<T> f3849e;

        public C0055b(boolean z5, a.C0054a c0054a) {
            this.f3848d = z5;
            this.f3849e = c0054a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t5) {
            a.C0054a c0054a = (a.C0054a) this.f3849e;
            c0054a.getClass();
            Rect rect = this.f3846a;
            ((d) t).d(rect);
            c0054a.getClass();
            Rect rect2 = this.f3847c;
            ((d) t5).d(rect2);
            int i5 = rect.top;
            int i6 = rect2.top;
            if (i5 < i6) {
                return -1;
            }
            if (i5 > i6) {
                return 1;
            }
            int i7 = rect.left;
            int i8 = rect2.left;
            boolean z5 = this.f3848d;
            if (i7 < i8) {
                return z5 ? 1 : -1;
            }
            if (i7 > i8) {
                return z5 ? -1 : 1;
            }
            int i9 = rect.bottom;
            int i10 = rect2.bottom;
            if (i9 < i10) {
                return -1;
            }
            if (i9 > i10) {
                return 1;
            }
            int i11 = rect.right;
            int i12 = rect2.right;
            if (i11 < i12) {
                return z5 ? 1 : -1;
            }
            if (i11 > i12) {
                return z5 ? -1 : 1;
            }
            return 0;
        }
    }

    public static boolean b(int i5, Rect rect, Rect rect2) {
        if (i5 != 17) {
            if (i5 != 33) {
                if (i5 != 66) {
                    if (i5 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static boolean c(int i5, Rect rect, Rect rect2) {
        if (i5 == 17) {
            int i6 = rect.right;
            int i7 = rect2.right;
            return (i6 > i7 || rect.left >= i7) && rect.left > rect2.left;
        }
        if (i5 == 33) {
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            return (i8 > i9 || rect.top >= i9) && rect.top > rect2.top;
        }
        if (i5 == 66) {
            int i10 = rect.left;
            int i11 = rect2.left;
            return (i10 < i11 || rect.right <= i11) && rect.right < rect2.right;
        }
        if (i5 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i12 = rect.top;
        int i13 = rect2.top;
        return (i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom;
    }

    public static int e(int i5, Rect rect, Rect rect2) {
        int iHeight;
        int i6;
        int iHeight2;
        if (i5 == 17) {
            iHeight = (rect.height() / 2) + rect.top;
            i6 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i5 != 33) {
                if (i5 != 66) {
                    if (i5 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
                iHeight = (rect.height() / 2) + rect.top;
                i6 = rect2.top;
                iHeight2 = rect2.height();
            }
            iHeight = (rect.width() / 2) + rect.left;
            i6 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - ((iHeight2 / 2) + i6));
    }

    public static int d(int i5, Rect rect, Rect rect2) {
        int i6;
        int i7;
        if (i5 == 17) {
            i6 = rect.left;
            i7 = rect2.right;
        } else if (i5 == 33) {
            i6 = rect.top;
            i7 = rect2.bottom;
        } else if (i5 == 66) {
            i6 = rect2.left;
            i7 = rect.right;
        } else {
            if (i5 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i6 = rect2.top;
            i7 = rect.bottom;
        }
        return Math.max(0, i6 - i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(int i5, Rect rect, Rect rect2, Rect rect3) {
        boolean z5;
        int i6;
        int i7;
        boolean zB = b(i5, rect, rect2);
        if (b(i5, rect, rect3) || !zB) {
            return false;
        }
        if (i5 != 17) {
            if (i5 != 33) {
                if (i5 != 66) {
                    if (i5 == 130) {
                        if (rect.bottom <= rect3.top) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else if (rect.right <= rect3.left) {
                }
            } else if (rect.top >= rect3.bottom) {
            }
        } else if (rect.left >= rect3.right) {
        }
        if (!z5 || i5 == 17 || i5 == 66) {
            return true;
        }
        int iD = d(i5, rect, rect2);
        if (i5 != 17) {
            if (i5 != 33) {
                if (i5 != 66) {
                    if (i5 == 130) {
                        i6 = rect3.bottom;
                        i7 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i6 = rect3.right;
                    i7 = rect.right;
                }
            } else {
                i6 = rect.top;
                i7 = rect3.top;
            }
        } else {
            i6 = rect.left;
            i7 = rect3.left;
        }
        if (iD >= Math.max(1, i6 - i7)) {
            return false;
        }
        return true;
    }
}
