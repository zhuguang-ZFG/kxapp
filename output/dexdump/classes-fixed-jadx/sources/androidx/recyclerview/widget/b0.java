package androidx.recyclerview.widget;

import android.view.View;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1757b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1758a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1762e;

        public final boolean a() {
            int i5 = this.f1758a;
            int i6 = 2;
            if ((i5 & 7) != 0) {
                int i7 = this.f1761d;
                int i8 = this.f1759b;
                if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 0) & i5) == 0) {
                    return false;
                }
            }
            if ((i5 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 0) {
                int i9 = this.f1761d;
                int i10 = this.f1760c;
                if ((((i9 > i10 ? 1 : i9 == i10 ? 2 : 4) << 4) & i5) == 0) {
                    return false;
                }
            }
            if ((i5 & 1792) != 0) {
                int i11 = this.f1762e;
                int i12 = this.f1759b;
                if ((((i11 > i12 ? 1 : i11 == i12 ? 2 : 4) << 8) & i5) == 0) {
                    return false;
                }
            }
            if ((i5 & 28672) != 0) {
                int i13 = this.f1762e;
                int i14 = this.f1760c;
                if (i13 > i14) {
                    i6 = 1;
                } else if (i13 != i14) {
                    i6 = 4;
                }
                if ((i5 & (i6 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public interface b {
        int a();

        int b(View view);

        View c(int i5);

        int d();

        int e(View view);
    }

    public b0(b bVar) {
        this.f1756a = bVar;
    }

    public final View a(int i5, int i6, int i7, int i8) {
        b bVar = this.f1756a;
        int iD = bVar.d();
        int iA = bVar.a();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        while (i5 != i6) {
            View viewC = bVar.c(i5);
            int iB = bVar.b(viewC);
            int iE = bVar.e(viewC);
            a aVar = this.f1757b;
            aVar.f1759b = iD;
            aVar.f1760c = iA;
            aVar.f1761d = iB;
            aVar.f1762e = iE;
            if (i7 != 0) {
                aVar.f1758a = i7 | 0;
                if (aVar.a()) {
                    return viewC;
                }
            }
            if (i8 != 0) {
                aVar.f1758a = i8 | 0;
                if (aVar.a()) {
                    view = viewC;
                }
            }
            i5 += i9;
        }
        return view;
    }

    public final boolean b(View view) {
        b bVar = this.f1756a;
        int iD = bVar.d();
        int iA = bVar.a();
        int iB = bVar.b(view);
        int iE = bVar.e(view);
        a aVar = this.f1757b;
        aVar.f1759b = iD;
        aVar.f1760c = iA;
        aVar.f1761d = iB;
        aVar.f1762e = iE;
        aVar.f1758a = 24579 | 0;
        return aVar.a();
    }
}
