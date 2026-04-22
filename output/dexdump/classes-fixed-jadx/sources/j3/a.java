package j3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a4.a f3495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a4.a f3496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a4.a f3497e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f3498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3499b;

    static {
        Charset charset = h.f3507a;
        f3495c = b(": ", charset);
        f3496d = b("\r\n", charset);
        f3497e = b("--", charset);
    }

    public a(String str) {
        c.a.Z(str, "Multipart boundary");
        this.f3498a = h.f3507a;
        this.f3499b = str;
    }

    public static a4.a b(String str, Charset charset) {
        ByteBuffer byteBufferEncode = charset.encode(CharBuffer.wrap(str));
        a4.a aVar = new a4.a(byteBufferEncode.remaining());
        aVar.a(byteBufferEncode.position(), byteBufferEncode.remaining(), byteBufferEncode.array());
        return aVar;
    }

    public abstract void c(b bVar, OutputStream outputStream);

    public abstract List<b> d();

    public static void e(a4.a aVar, OutputStream outputStream) throws IOException {
        outputStream.write(aVar.f66a, 0, aVar.f67c);
    }

    public static void f(i iVar, Charset charset, OutputStream outputStream) throws IOException {
        a4.a aVarB = b(iVar.f3509a, charset);
        outputStream.write(aVarB.f66a, 0, aVarB.f67c);
        e(f3495c, outputStream);
        a4.a aVarB2 = b(iVar.f3510b, charset);
        outputStream.write(aVarB2.f66a, 0, aVarB2.f67c);
        e(f3496d, outputStream);
    }

    public final void a(OutputStream outputStream, boolean z5) throws IOException {
        a4.a aVarB = b(this.f3499b, this.f3498a);
        Iterator<b> it = d().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a4.a aVar = f3496d;
            a4.a aVar2 = f3497e;
            if (!zHasNext) {
                e(aVar2, outputStream);
                outputStream.write(aVarB.f66a, 0, aVarB.f67c);
                e(aVar2, outputStream);
                e(aVar, outputStream);
                return;
            }
            b next = it.next();
            e(aVar2, outputStream);
            outputStream.write(aVarB.f66a, 0, aVarB.f67c);
            e(aVar, outputStream);
            c(next, outputStream);
            e(aVar, outputStream);
            if (z5) {
                next.f3501b.writeTo(outputStream);
            }
            e(aVar, outputStream);
        }
    }
}
