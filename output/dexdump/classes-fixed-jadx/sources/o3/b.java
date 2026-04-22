package o3;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements v2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4123a = new c.a(b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f4124b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d3.k f4125c = c.a.N;

    @Override // v2.a
    public final u2.b a(t2.m mVar) {
        c.a aVar = this.f4123a;
        byte[] bArr = (byte[]) this.f4124b.get(d(mVar));
        if (bArr != null) {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
                u2.b bVar = (u2.b) objectInputStream.readObject();
                objectInputStream.close();
                return bVar;
            } catch (IOException unused) {
                aVar.getClass();
            } catch (ClassNotFoundException unused2) {
                aVar.getClass();
                return null;
            }
        }
        return null;
    }

    @Override // v2.a
    public final void b(t2.m mVar, u2.b bVar) {
        c.a.Z(mVar, "HTTP host");
        if (bVar instanceof Serializable) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(bVar);
                objectOutputStream.close();
                this.f4124b.put(d(mVar), byteArrayOutputStream.toByteArray());
                return;
            } catch (IOException unused) {
            }
        }
        this.f4123a.getClass();
    }

    @Override // v2.a
    public final void c(t2.m mVar) {
        c.a.Z(mVar, "HTTP host");
        this.f4124b.remove(d(mVar));
    }

    public final String toString() {
        return this.f4124b.toString();
    }

    public final t2.m d(t2.m mVar) {
        if (mVar.f4957d <= 0) {
            try {
                return new t2.m(mVar.f4955a, ((c.a) this.f4125c).g0(mVar), mVar.f4958e);
            } catch (d3.l unused) {
            }
        }
        return mVar;
    }
}
