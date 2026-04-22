package androidx.lifecycle;

import e3.b;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k4.b0;
import t2.a0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1489a;

    public n(int i5) {
        int[] iArr = new int[(1 << (i5 + 1)) - 1];
        this.f1489a = iArr;
        Arrays.fill(iArr, -1);
    }

    public static n c(InputStream inputStream, int i5) throws IOException {
        int i6 = inputStream.read() + 1;
        if (i6 == 0) {
            throw new IOException("Cannot read the size of the encoded tree, unexpected end of stream");
        }
        byte[] bArr = new byte[i6];
        new DataInputStream(inputStream).readFully(bArr);
        int[] iArr = new int[i5];
        int iMax = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            byte b6 = bArr[i8];
            int i9 = ((b6 & 240) >> 4) + 1;
            int i10 = (b6 & 15) + 1;
            int i11 = 0;
            while (i11 < i9) {
                iArr[i7] = i10;
                i11++;
                i7++;
            }
            iMax = Math.max(iMax, i10);
        }
        int[] iArr2 = new int[i5];
        for (int i12 = 0; i12 < i5; i12++) {
            iArr2[i12] = i12;
        }
        int[] iArr3 = new int[i5];
        int i13 = 0;
        for (int i14 = 0; i14 < i5; i14++) {
            for (int i15 = 0; i15 < i5; i15++) {
                if (iArr[i15] == i14) {
                    iArr3[i13] = i14;
                    iArr2[i13] = i15;
                    i13++;
                }
            }
        }
        int[] iArr4 = new int[i5];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = i5 - 1; i19 >= 0; i19--) {
            i16 += i17;
            int i20 = iArr3[i19];
            if (i20 != i18) {
                i17 = 1 << (16 - i20);
                i18 = i20;
            }
            iArr4[iArr2[i19]] = i16;
        }
        n nVar = new n(iMax);
        for (int i21 = 0; i21 < i5; i21++) {
            int i22 = iArr[i21];
            if (i22 > 0) {
                nVar.a(0, Integer.reverse(iArr4[i21] << 16), i22, i21);
            }
        }
        return nVar;
    }

    public final void a(int i5, int i6, int i7, int i8) {
        Object obj = this.f1489a;
        if (i7 != 0) {
            ((int[]) obj)[i5] = -2;
            a((i5 * 2) + 1 + (i6 & 1), i6 >>> 1, i7 - 1, i8);
        } else {
            if (((int[]) obj)[i5] == -1) {
                ((int[]) obj)[i5] = i8;
                return;
            }
            throw new IllegalArgumentException("Tree value at index " + i5 + " has already been assigned (" + ((int[]) obj)[i5] + ")");
        }
    }

    public final synchronized void b(b0 b0Var) {
        ((Set) this.f1489a).remove(b0Var);
    }

    public final int e(w4.c cVar) throws IOException {
        int i5 = 0;
        while (true) {
            int iA = (int) cVar.a(1);
            if (iA == -1) {
                return -1;
            }
            int i6 = (i5 * 2) + 1 + iA;
            int i7 = ((int[]) this.f1489a)[i6];
            if (i7 != -2) {
                if (i7 != -1) {
                    return i7;
                }
                throw new IOException("The child " + iA + " of node at index " + i5 + " is not defined");
            }
            i5 = i6;
        }
    }

    public n(int i5, int i6) {
        if (i5 != 4) {
            this.f1489a = new HashMap();
        } else {
            this.f1489a = new LinkedHashSet();
        }
    }

    public final e3.a d(t2.m mVar, y2.i iVar, y3.c cVar) {
        t2.m mVar2;
        if (mVar == null) {
            throw new a0("Target host is not specified");
        }
        w2.a aVarE = z2.a.d(cVar).e();
        InetAddress inetAddress = aVarE.f5817d;
        t2.m mVar3 = aVarE.f5816c;
        if (mVar3 == null) {
            mVar3 = null;
        }
        if (mVar.f4957d <= 0) {
            try {
                mVar2 = new t2.m(mVar.f4955a, ((c.a) ((d3.k) this.f1489a)).g0(mVar), mVar.f4958e);
            } catch (d3.l e5) {
                throw new t2.l(e5.getMessage());
            }
        } else {
            mVar2 = mVar;
        }
        boolean zEqualsIgnoreCase = mVar2.f4958e.equalsIgnoreCase("https");
        b.a aVar = b.a.PLAIN;
        b.EnumC0040b enumC0040b = b.EnumC0040b.PLAIN;
        if (mVar3 == null) {
            return new e3.a(mVar2, inetAddress, Collections.emptyList(), zEqualsIgnoreCase, enumC0040b, aVar);
        }
        List listSingletonList = Collections.singletonList(mVar3);
        if (zEqualsIgnoreCase) {
            enumC0040b = b.EnumC0040b.TUNNELLED;
        }
        if (zEqualsIgnoreCase) {
            aVar = b.a.LAYERED;
        }
        return new e3.a(mVar2, inetAddress, listSingletonList, zEqualsIgnoreCase, enumC0040b, aVar);
    }

    public n(androidx.activity.b bVar) {
        this.f1489a = c.a.N;
    }
}
