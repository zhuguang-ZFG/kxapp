package v3;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import t2.b0;
import t2.u;
import t2.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f5339b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f5340a = u.f4960g;

    static {
        new h();
        f5339b = new h();
    }

    public final b0 a(a4.b bVar, l2.a aVar) {
        int i5;
        c.a.Z(bVar, "Char array buffer");
        b0 b0Var = this.f5340a;
        String str = b0Var.f4949a;
        int length = str.length();
        int i6 = aVar.f3808d;
        int i7 = i6;
        while (true) {
            i5 = aVar.f3807c;
            if (i7 >= i5 || !y3.b.a(bVar.f68a[i7])) {
                break;
            }
            i7++;
        }
        aVar.b(i7);
        int i8 = aVar.f3808d;
        int i9 = i8 + length;
        if (i9 + 4 > i5) {
            throw new z("Not a valid protocol version: ".concat(bVar.h(i6, i5)));
        }
        boolean z5 = true;
        for (int i10 = 0; z5 && i10 < length; i10++) {
            z5 = bVar.f68a[i8 + i10] == str.charAt(i10);
        }
        if (z5) {
            z5 = bVar.f68a[i9] == '/';
        }
        if (!z5) {
            throw new z("Not a valid protocol version: ".concat(bVar.h(i6, i5)));
        }
        int i11 = length + 1 + i8;
        int iG = bVar.g(46, i11, i5);
        if (iG == -1) {
            throw new z("Invalid protocol version number: ".concat(bVar.h(i6, i5)));
        }
        try {
            int i12 = Integer.parseInt(bVar.i(i11, iG));
            int i13 = iG + 1;
            int iG2 = bVar.g(32, i13, i5);
            if (iG2 == -1) {
                iG2 = i5;
            }
            try {
                int i14 = Integer.parseInt(bVar.i(i13, iG2));
                aVar.b(iG2);
                return b0Var.a(i12, i14);
            } catch (NumberFormatException unused) {
                throw new z("Invalid protocol minor version number: ".concat(bVar.h(i6, i5)));
            }
        } catch (NumberFormatException unused2) {
            throw new z("Invalid protocol major version number: ".concat(bVar.h(i6, i5)));
        }
    }

    public final l b(a4.b bVar, l2.a aVar) {
        c.a.Z(bVar, "Char array buffer");
        int i5 = aVar.f3808d;
        int i6 = aVar.f3807c;
        try {
            b0 b0VarA = a(bVar, aVar);
            int i7 = aVar.f3808d;
            while (i7 < i6 && y3.b.a(bVar.f68a[i7])) {
                i7++;
            }
            aVar.b(i7);
            int i8 = aVar.f3808d;
            int iG = bVar.g(32, i8, i6);
            if (iG < 0) {
                iG = i6;
            }
            String strI = bVar.i(i8, iG);
            for (int i9 = 0; i9 < strI.length(); i9++) {
                if (!Character.isDigit(strI.charAt(i9))) {
                    throw new z("Status line contains invalid status code: " + bVar.h(i5, i6));
                }
            }
            try {
                return new l(b0VarA, Integer.parseInt(strI), iG < i6 ? bVar.i(iG, i6) : GcodePreprocessorUtils.EMPTY);
            } catch (NumberFormatException unused) {
                throw new z("Status line contains invalid status code: " + bVar.h(i5, i6));
            }
        } catch (IndexOutOfBoundsException unused2) {
            throw new z("Invalid status line: ".concat(bVar.h(i5, i6)));
        }
    }
}
