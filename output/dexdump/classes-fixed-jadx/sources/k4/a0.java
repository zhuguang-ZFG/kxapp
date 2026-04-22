package k4;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a0 implements Closeable {

    @Nullable
    private Reader reader;

    public class a extends a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f3573a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f3574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u4.f f3575d;

        public a(s sVar, long j5, u4.f fVar) {
            this.f3573a = sVar;
            this.f3574c = j5;
            this.f3575d = fVar;
        }

        @Override // k4.a0
        public final long contentLength() {
            return this.f3574c;
        }

        @Override // k4.a0
        @Nullable
        public final s contentType() {
            return this.f3573a;
        }

        @Override // k4.a0
        public final u4.f source() {
            return this.f3575d;
        }
    }

    public static final class b extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.f f3576a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Charset f3577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public InputStreamReader f3579e;

        public b(u4.f fVar, Charset charset) {
            this.f3576a = fVar;
            this.f3577c = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f3578d = true;
            InputStreamReader inputStreamReader = this.f3579e;
            if (inputStreamReader != null) {
                inputStreamReader.close();
            } else {
                this.f3576a.close();
            }
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i5, int i6) throws IOException {
            if (this.f3578d) {
                throw new IOException("Stream closed");
            }
            InputStreamReader inputStreamReader = this.f3579e;
            if (inputStreamReader == null) {
                u4.f fVar = this.f3576a;
                InputStreamReader inputStreamReader2 = new InputStreamReader(fVar.W(), l4.e.a(fVar, this.f3577c));
                this.f3579e = inputStreamReader2;
                inputStreamReader = inputStreamReader2;
            }
            return inputStreamReader.read(cArr, i5, i6);
        }
    }

    private static /* synthetic */ void $closeResource(Throwable th, AutoCloseable autoCloseable) throws Exception {
        if (th == null) {
            autoCloseable.close();
            return;
        }
        try {
            autoCloseable.close();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public static a0 create(@Nullable s sVar, long j5, u4.f fVar) {
        if (fVar != null) {
            return new a(sVar, j5, fVar);
        }
        throw new NullPointerException("source == null");
    }

    public static a0 create(@Nullable s sVar, String str) {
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
        u4.d dVar = new u4.d();
        dVar.K(str, 0, str.length(), charsetForName);
        return create(sVar, dVar.f5137c, dVar);
    }

    public static a0 create(@Nullable s sVar, u4.g gVar) {
        u4.d dVar = new u4.d();
        dVar.z(gVar);
        return create(sVar, gVar.j(), dVar);
    }

    public final InputStream byteStream() {
        return source().W();
    }

    public final byte[] bytes() throws Exception {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        u4.f fVarSource = source();
        try {
            byte[] bArrT = fVarSource.t();
            $closeResource(null, fVarSource);
            if (jContentLength == -1 || jContentLength == bArrT.length) {
                return bArrT;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + bArrT.length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(source(), charset());
        this.reader = bVar;
        return bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        l4.e.d(source());
    }

    public abstract long contentLength();

    @Nullable
    public abstract s contentType();

    public abstract u4.f source();

    public final String string() {
        u4.f fVarSource = source();
        try {
            String strV = fVarSource.V(l4.e.a(fVarSource, charset()));
            $closeResource(null, fVarSource);
            return strV;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fVarSource != null) {
                    $closeResource(th, fVarSource);
                }
                throw th2;
            }
        }
    }

    private Charset charset() {
        s sVarContentType = contentType();
        Charset charset = StandardCharsets.UTF_8;
        if (sVarContentType != null) {
            try {
                String str = sVarContentType.f3687c;
                if (str != null) {
                    return Charset.forName(str);
                }
                return charset;
            } catch (IllegalArgumentException unused) {
                return charset;
            }
        }
        return charset;
    }

    public static a0 create(@Nullable s sVar, byte[] bArr) {
        u4.d dVar = new u4.d();
        if (bArr != null) {
            dVar.y(0, bArr.length, bArr);
            return create(sVar, bArr.length, dVar);
        }
        throw new IllegalArgumentException("source == null");
    }
}
