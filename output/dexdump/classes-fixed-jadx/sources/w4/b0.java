package w4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b0 extends ZipEntry {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f5839k = new byte[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g0[] f5840l = new g0[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5841a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5844e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0[] f5845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f5846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f5848j;

    public b0() {
        this(GcodePreprocessorUtils.EMPTY);
    }

    public b0(String str) {
        super(str);
        this.f5841a = -1;
        this.f5842c = -1L;
        this.f5843d = 0;
        this.f5844e = 0;
        this.f = 0L;
        this.f5846h = null;
        this.f5847i = null;
        this.f5848j = new g();
        i(str);
    }

    public final g0 d(k0 k0Var) {
        g0[] g0VarArr = this.f5845g;
        if (g0VarArr == null) {
            return null;
        }
        for (g0 g0Var : g0VarArr) {
            if (k0Var.equals(g0Var.a())) {
                return g0Var;
            }
        }
        return null;
    }

    public final void e(g0[] g0VarArr, boolean z5) {
        if (this.f5845g == null) {
            h(g0VarArr);
            return;
        }
        for (g0 g0Var : g0VarArr) {
            g0 g0VarD = g0Var instanceof n ? this.f5846h : d(g0Var.a());
            if (g0VarD == null) {
                a(g0Var);
            } else if (z5) {
                byte[] bArrG = g0Var.g();
                g0VarD.d(0, bArrG.length, bArrG);
            } else {
                byte[] bArrE = g0Var.e();
                g0VarD.c(0, bArrE.length, bArrE);
            }
        }
        g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        String name = getName();
        String name2 = b0Var.getName();
        if (name == null) {
            if (name2 != null) {
                return false;
            }
        } else if (!name.equals(name2)) {
            return false;
        }
        String comment = getComment();
        String comment2 = b0Var.getComment();
        if (comment == null) {
            comment = GcodePreprocessorUtils.EMPTY;
        }
        if (comment2 == null) {
            comment2 = GcodePreprocessorUtils.EMPTY;
        }
        if (getTime() == b0Var.getTime() && comment.equals(comment2) && this.f5843d == b0Var.f5843d && this.f5844e == b0Var.f5844e && this.f == b0Var.f && this.f5841a == b0Var.f5841a && this.f5842c == b0Var.f5842c && getCrc() == b0Var.getCrc() && getCompressedSize() == b0Var.getCompressedSize() && Arrays.equals(c(), b0Var.c())) {
            byte[] extra = getExtra();
            byte[] bArr = f5839k;
            if (extra == null) {
                extra = bArr;
            }
            byte[] extra2 = b0Var.getExtra();
            if (extra2 != null) {
                bArr = extra2;
            }
            if (Arrays.equals(extra, bArr) && this.f5848j.equals(b0Var.f5848j)) {
                return true;
            }
        }
        return false;
    }

    public final void f(k0 k0Var) {
        if (this.f5845g == null) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : this.f5845g) {
            if (!k0Var.equals(g0Var.a())) {
                arrayList.add(g0Var);
            }
        }
        if (this.f5845g.length == arrayList.size()) {
            throw new NoSuchElementException();
        }
        this.f5845g = (g0[]) arrayList.toArray(new g0[arrayList.size()]);
        g();
    }

    @Override // java.util.zip.ZipEntry
    public final int getMethod() {
        return this.f5841a;
    }

    @Override // java.util.zip.ZipEntry
    public final String getName() {
        String str = this.f5847i;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public final long getSize() {
        return this.f5842c;
    }

    public final void h(g0[] g0VarArr) {
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : g0VarArr) {
            if (g0Var instanceof n) {
                this.f5846h = (n) g0Var;
            } else {
                arrayList.add(g0Var);
            }
        }
        this.f5845g = (g0[]) arrayList.toArray(new g0[arrayList.size()]);
        g();
    }

    @Override // java.util.zip.ZipEntry
    public int hashCode() {
        return getName().hashCode();
    }

    @Override // java.util.zip.ZipEntry
    public final boolean isDirectory() {
        return getName().endsWith("/");
    }

    @Override // java.util.zip.ZipEntry
    public final void setExtra(byte[] bArr) {
        try {
            e(f.b(bArr, true), true);
        } catch (ZipException e5) {
            throw new RuntimeException("Error parsing extra fields for entry: " + getName() + " - " + e5.getMessage(), e5);
        }
    }

    @Override // java.util.zip.ZipEntry
    public final void setSize(long j5) {
        if (j5 < 0) {
            throw new IllegalArgumentException("invalid entry size");
        }
        this.f5842c = j5;
    }

    public final void a(g0 g0Var) {
        if (g0Var instanceof n) {
            this.f5846h = (n) g0Var;
        } else if (this.f5845g == null) {
            this.f5845g = new g0[]{g0Var};
        } else {
            if (d(g0Var.a()) != null) {
                f(g0Var.a());
            }
            g0[] g0VarArr = this.f5845g;
            int length = g0VarArr.length + 1;
            g0[] g0VarArr2 = new g0[length];
            System.arraycopy(g0VarArr, 0, g0VarArr2, 0, Math.min(g0VarArr.length, length));
            g0VarArr2[length - 1] = g0Var;
            this.f5845g = g0VarArr2;
        }
        g();
    }

    public final g0[] b() {
        g0[] g0VarArr = this.f5845g;
        if (g0VarArr == null) {
            n nVar = this.f5846h;
            return nVar == null ? f5840l : new g0[]{nVar};
        }
        if (this.f5846h == null) {
            return g0VarArr;
        }
        int length = g0VarArr.length + 1;
        g0[] g0VarArr2 = new g0[length];
        System.arraycopy(g0VarArr, 0, g0VarArr2, 0, Math.min(g0VarArr.length, length));
        g0VarArr2[this.f5845g.length] = this.f5846h;
        return g0VarArr2;
    }

    public final void i(String str) {
        if (str != null && this.f5844e == 0 && !str.contains("/")) {
            str = str.replace('\\', '/');
        }
        this.f5847i = str;
    }

    @Override // java.util.zip.ZipEntry
    public final void setMethod(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(androidx.activity.b.i("ZIP compression method can not be negative: ", i5));
        }
        this.f5841a = i5;
    }

    public final byte[] c() {
        boolean z5;
        byte[] bArrE;
        g0[] g0VarArrB = b();
        ConcurrentHashMap concurrentHashMap = f.f5888a;
        if (g0VarArrB.length > 0 && (g0VarArrB[g0VarArrB.length - 1] instanceof n)) {
            z5 = true;
        } else {
            z5 = false;
        }
        int length = g0VarArrB.length;
        if (z5) {
            length--;
        }
        int i5 = length * 4;
        for (g0 g0Var : g0VarArrB) {
            i5 += g0Var.f().f5947a;
        }
        byte[] bArr = new byte[i5];
        int length2 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            System.arraycopy(g0VarArrB[i6].a().a(), 0, bArr, length2, 2);
            System.arraycopy(g0VarArrB[i6].f().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrE2 = g0VarArrB[i6].e();
            if (bArrE2 != null) {
                System.arraycopy(bArrE2, 0, bArr, length2, bArrE2.length);
                length2 += bArrE2.length;
            }
        }
        if (z5 && (bArrE = g0VarArrB[g0VarArrB.length - 1].e()) != null) {
            System.arraycopy(bArrE, 0, bArr, length2, bArrE.length);
        }
        return bArr;
    }

    @Override // java.util.zip.ZipEntry
    public final Object clone() {
        b0 b0Var = (b0) super.clone();
        b0Var.f5843d = this.f5843d;
        b0Var.f = this.f;
        b0Var.h(b());
        return b0Var;
    }

    public final void g() {
        boolean z5;
        byte[] bArrG;
        g0[] g0VarArrB = b();
        ConcurrentHashMap concurrentHashMap = f.f5888a;
        if (g0VarArrB.length > 0 && (g0VarArrB[g0VarArrB.length - 1] instanceof n)) {
            z5 = true;
        } else {
            z5 = false;
        }
        int length = g0VarArrB.length;
        if (z5) {
            length--;
        }
        int i5 = length * 4;
        for (g0 g0Var : g0VarArrB) {
            i5 += g0Var.b().f5947a;
        }
        byte[] bArr = new byte[i5];
        int length2 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            System.arraycopy(g0VarArrB[i6].a().a(), 0, bArr, length2, 2);
            System.arraycopy(g0VarArrB[i6].b().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrG2 = g0VarArrB[i6].g();
            if (bArrG2 != null) {
                System.arraycopy(bArrG2, 0, bArr, length2, bArrG2.length);
                length2 += bArrG2.length;
            }
        }
        if (z5 && (bArrG = g0VarArrB[g0VarArrB.length - 1].g()) != null) {
            System.arraycopy(bArrG, 0, bArr, length2, bArrG.length);
        }
        super.setExtra(bArr);
    }
}
