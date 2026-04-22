package s3;

import java.io.InputStream;
import java.io.OutputStream;
import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends cz.msebera.android.httpclient.entity.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4848a;

    public g(j jVar, b bVar) {
        super(jVar);
        this.f4848a = bVar;
    }

    public final void a() {
        b bVar = this.f4848a;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    @Deprecated
    public final void consumeContent() {
        b();
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final InputStream getContent() {
        return new d3.e(this.wrappedEntity.getContent(), this);
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final boolean isRepeatable() {
        return false;
    }

    public final String toString() {
        return "ResponseEntityProxy{" + this.wrappedEntity + '}';
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final void writeTo(OutputStream outputStream) {
        try {
            this.wrappedEntity.writeTo(outputStream);
            b();
        } finally {
            a();
        }
    }

    public final void b() {
        b bVar = this.f4848a;
        if (bVar != null) {
            try {
                if (bVar.f4830e) {
                    this.f4848a.b();
                }
            } finally {
                a();
            }
        }
    }
}
