package k4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class y {

    public class a extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f3767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u4.g f3768b;

        public a(s sVar, u4.g gVar) {
            this.f3767a = sVar;
            this.f3768b = gVar;
        }

        @Override // k4.y
        public final long contentLength() {
            return this.f3768b.j();
        }

        @Override // k4.y
        @Nullable
        public final s contentType() {
            return this.f3767a;
        }

        @Override // k4.y
        public final void writeTo(u4.e eVar) {
            eVar.f(this.f3768b);
        }
    }

    public class b extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f3769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f3770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ byte[] f3771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f3772d;

        public b(s sVar, byte[] bArr, int i5, int i6) {
            this.f3769a = sVar;
            this.f3770b = i5;
            this.f3771c = bArr;
            this.f3772d = i6;
        }

        @Override // k4.y
        public final long contentLength() {
            return this.f3770b;
        }

        @Override // k4.y
        @Nullable
        public final s contentType() {
            return this.f3769a;
        }

        @Override // k4.y
        public final void writeTo(u4.e eVar) {
            eVar.N(this.f3772d, this.f3770b, this.f3771c);
        }
    }

    public class c extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f3773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f3774b;

        public c(s sVar, File file) {
            this.f3773a = sVar;
            this.f3774b = file;
        }

        @Override // k4.y
        public final long contentLength() {
            return this.f3774b.length();
        }

        @Override // k4.y
        @Nullable
        public final s contentType() {
            return this.f3773a;
        }

        @Override // k4.y
        public final void writeTo(u4.e eVar) throws IOException {
            Logger logger = u4.p.f5157a;
            File file = this.f3774b;
            if (file == null) {
                throw new IllegalArgumentException("file == null");
            }
            u4.n nVar = new u4.n(new FileInputStream(file), new u4.y());
            try {
                eVar.I(nVar);
                nVar.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        nVar.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }

    public static y create(@Nullable s sVar, File file) {
        if (file != null) {
            return new c(sVar, file);
        }
        throw new NullPointerException("file == null");
    }

    public static y create(@Nullable s sVar, String str) {
        String str2;
        Charset charsetForName = StandardCharsets.UTF_8;
        if (sVar != null) {
            try {
                str2 = sVar.f3687c;
            } catch (IllegalArgumentException unused) {
            }
            charsetForName = str2 != null ? Charset.forName(str2) : null;
            if (charsetForName == null) {
                charsetForName = StandardCharsets.UTF_8;
                sVar = s.b(sVar + "; charset=utf-8");
            }
        }
        return create(sVar, str.getBytes(charsetForName));
    }

    public static y create(@Nullable s sVar, u4.g gVar) {
        return new a(sVar, gVar);
    }

    public static y create(@Nullable s sVar, byte[] bArr) {
        return create(sVar, bArr, 0, bArr.length);
    }

    public long contentLength() {
        return -1L;
    }

    @Nullable
    public abstract s contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(u4.e eVar);

    public static y create(@Nullable s sVar, byte[] bArr, int i5, int i6) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        long length = bArr.length;
        long j5 = i5;
        long j6 = i6;
        byte[] bArr2 = l4.e.f3821a;
        if ((j5 | j6) < 0 || j5 > length || length - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new b(sVar, bArr, i6, i5);
    }
}
