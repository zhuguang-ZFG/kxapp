package w4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class i implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f5924a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f5925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f5926d;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        DES(26113),
        /* JADX INFO: Fake field, exist only in values array */
        RC2pre52(26114),
        /* JADX INFO: Fake field, exist only in values array */
        TripleDES168(26115),
        /* JADX INFO: Fake field, exist only in values array */
        TripleDES192(26121),
        /* JADX INFO: Fake field, exist only in values array */
        AES128(26126),
        /* JADX INFO: Fake field, exist only in values array */
        AES192(26127),
        /* JADX INFO: Fake field, exist only in values array */
        AES256(26128),
        /* JADX INFO: Fake field, exist only in values array */
        RC2(26370),
        /* JADX INFO: Fake field, exist only in values array */
        RC4(26625),
        /* JADX INFO: Fake field, exist only in values array */
        UNKNOWN(65535);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Map<Integer, a> f5927c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5929a;

        a(int i5) {
            this.f5929a = i5;
        }

        static {
            HashMap map = new HashMap();
            for (a aVar : values()) {
                map.put(Integer.valueOf(aVar.f5929a), aVar);
            }
            f5927c = Collections.unmodifiableMap(map);
        }
    }

    public enum b {
        /* JADX INFO: Fake field, exist only in values array */
        NONE(0),
        /* JADX INFO: Fake field, exist only in values array */
        CRC32(1),
        /* JADX INFO: Fake field, exist only in values array */
        MD5(32771),
        /* JADX INFO: Fake field, exist only in values array */
        SHA1(32772),
        /* JADX INFO: Fake field, exist only in values array */
        RIPEND160(32775),
        /* JADX INFO: Fake field, exist only in values array */
        SHA256(32780),
        /* JADX INFO: Fake field, exist only in values array */
        SHA384(32781),
        /* JADX INFO: Fake field, exist only in values array */
        SHA512(32782);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Map<Integer, b> f5930c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5932a;

        b(int i5) {
            this.f5932a = i5;
        }

        public static void a(int i5) {
            f5930c.get(Integer.valueOf(i5));
        }

        static {
            HashMap map = new HashMap();
            for (b bVar : values()) {
                map.put(Integer.valueOf(bVar.f5932a), bVar);
            }
            f5930c = Collections.unmodifiableMap(map);
        }
    }

    public i(k0 k0Var) {
        this.f5924a = k0Var;
    }

    @Override // w4.g0
    public final k0 a() {
        return this.f5924a;
    }

    @Override // w4.g0
    public final k0 b() {
        byte[] bArr = this.f5925c;
        return new k0(bArr != null ? bArr.length : 0);
    }

    @Override // w4.g0
    public final byte[] e() {
        byte[] bArr = this.f5926d;
        return bArr != null ? l0.b(bArr) : g();
    }

    @Override // w4.g0
    public final k0 f() {
        byte[] bArr = this.f5926d;
        return bArr != null ? new k0(bArr.length) : b();
    }

    @Override // w4.g0
    public final byte[] g() {
        return l0.b(this.f5925c);
    }

    @Override // w4.g0
    public void c(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f5926d = l0.b(bArr2);
        if (this.f5925c == null) {
            this.f5925c = l0.b(bArr2);
        }
    }

    @Override // w4.g0
    public void d(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f5925c = l0.b(bArr2);
    }
}
