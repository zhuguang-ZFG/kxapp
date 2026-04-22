package u4;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5172e;
    public t f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f5173g;

    public t() {
        this.f5168a = new byte[OSSConstants.DEFAULT_BUFFER_SIZE];
        this.f5172e = true;
        this.f5171d = false;
    }

    public t(byte[] bArr, int i5, int i6) {
        this.f5168a = bArr;
        this.f5169b = i5;
        this.f5170c = i6;
        this.f5171d = true;
        this.f5172e = false;
    }

    @Nullable
    public final t a() {
        t tVar = this.f;
        t tVar2 = tVar != this ? tVar : null;
        t tVar3 = this.f5173g;
        tVar3.f = tVar;
        this.f.f5173g = tVar3;
        this.f = null;
        this.f5173g = null;
        return tVar2;
    }

    public final void b(t tVar) {
        tVar.f5173g = this;
        tVar.f = this.f;
        this.f.f5173g = tVar;
        this.f = tVar;
    }

    public final t c() {
        this.f5171d = true;
        return new t(this.f5168a, this.f5169b, this.f5170c);
    }

    public final void d(t tVar, int i5) {
        if (!tVar.f5172e) {
            throw new IllegalArgumentException();
        }
        int i6 = tVar.f5170c;
        int i7 = i6 + i5;
        byte[] bArr = tVar.f5168a;
        if (i7 > 8192) {
            if (tVar.f5171d) {
                throw new IllegalArgumentException();
            }
            int i8 = tVar.f5169b;
            if ((i6 + i5) - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bArr, i8, bArr, 0, i6 - i8);
            tVar.f5170c -= tVar.f5169b;
            tVar.f5169b = 0;
        }
        System.arraycopy(this.f5168a, this.f5169b, bArr, tVar.f5170c, i5);
        tVar.f5170c += i5;
        this.f5169b += i5;
    }
}
