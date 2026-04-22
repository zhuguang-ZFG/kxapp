package n4;

import java.io.IOException;
import java.net.ProtocolException;
import javax.annotation.Nullable;
import k4.n;
import k4.z;
import q4.u;
import u4.w;
import u4.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k4.d f4008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f4009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o4.c f4011e;
    public boolean f;

    public final class a extends u4.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4012a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f4014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4015e;

        public a(w wVar, long j5) {
            super(wVar);
            this.f4013c = j5;
        }

        @Override // u4.h, u4.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f4015e) {
                return;
            }
            this.f4015e = true;
            long j5 = this.f4013c;
            if (j5 != -1 && this.f4014d != j5) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e5) {
                throw a(e5);
            }
        }

        @Override // u4.h, u4.w, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e5) {
                throw a(e5);
            }
        }

        @Override // u4.h, u4.w
        public final void write(u4.d dVar, long j5) throws IOException {
            if (this.f4015e) {
                throw new IllegalStateException("closed");
            }
            long j6 = this.f4013c;
            if (j6 == -1 || this.f4014d + j5 <= j6) {
                try {
                    super.write(dVar, j5);
                    this.f4014d += j5;
                    return;
                } catch (IOException e5) {
                    throw a(e5);
                }
            }
            throw new ProtocolException("expected " + j6 + " bytes but received " + (this.f4014d + j5));
        }

        @Nullable
        public final IOException a(@Nullable IOException iOException) {
            if (this.f4012a) {
                return iOException;
            }
            this.f4012a = true;
            c cVar = c.this;
            if (iOException != null) {
                cVar.c(iOException);
            }
            cVar.f4009c.getClass();
            return cVar.f4007a.c(cVar, true, false, iOException);
        }
    }

    public final class b extends u4.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4016a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f4017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4019e;

        public b(x xVar, long j5) {
            super(xVar);
            this.f4016a = j5;
            if (j5 == 0) {
                a(null);
            }
        }

        @Override // u4.i, u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f4019e) {
                return;
            }
            this.f4019e = true;
            try {
                super.close();
                a(null);
            } catch (IOException e5) {
                throw a(e5);
            }
        }

        @Override // u4.i, u4.x
        public final long read(u4.d dVar, long j5) throws IOException {
            if (this.f4019e) {
                throw new IllegalStateException("closed");
            }
            try {
                long j6 = delegate().read(dVar, j5);
                if (j6 == -1) {
                    a(null);
                    return -1L;
                }
                long j7 = this.f4017c + j6;
                long j8 = this.f4016a;
                if (j8 == -1 || j7 <= j8) {
                    this.f4017c = j7;
                    if (j7 == j8) {
                        a(null);
                    }
                    return j6;
                }
                throw new ProtocolException("expected " + j8 + " bytes but received " + j7);
            } catch (IOException e5) {
                throw a(e5);
            }
        }

        @Nullable
        public final IOException a(@Nullable IOException iOException) {
            if (this.f4018d) {
                return iOException;
            }
            this.f4018d = true;
            c cVar = c.this;
            if (iOException != null) {
                cVar.c(iOException);
            }
            cVar.f4009c.getClass();
            return cVar.f4007a.c(cVar, false, true, iOException);
        }
    }

    public c(i iVar, k4.d dVar, n nVar, d dVar2, o4.c cVar) {
        this.f4007a = iVar;
        this.f4008b = dVar;
        this.f4009c = nVar;
        this.f4010d = dVar2;
        this.f4011e = cVar;
    }

    public final e a() {
        return this.f4011e.h();
    }

    @Nullable
    public final z.a b(boolean z5) throws IOException {
        try {
            z.a aVarG = this.f4011e.g(z5);
            if (aVarG != null) {
                l4.a.f3817a.getClass();
                aVarG.f3798m = this;
            }
            return aVarG;
        } catch (IOException e5) {
            this.f4009c.getClass();
            c(e5);
            throw e5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r6 > 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(IOException iOException) {
        this.f4010d.e();
        e eVarH = this.f4011e.h();
        synchronized (eVarH.f4029b) {
            if (iOException instanceof u) {
                int i5 = ((u) iOException).f4681a;
                if (i5 == 5) {
                    int i6 = eVarH.f4040n + 1;
                    eVarH.f4040n = i6;
                } else if (i5 != 6) {
                    eVarH.f4037k = true;
                    eVarH.f4038l++;
                }
            } else {
                if (!(eVarH.f4034h != null) || (iOException instanceof q4.a)) {
                    eVarH.f4037k = true;
                    if (eVarH.f4039m == 0) {
                        if (iOException != null) {
                            eVarH.f4029b.b(eVarH.f4030c, iOException);
                        }
                        eVarH.f4038l++;
                    }
                }
            }
        }
    }
}
