package u4;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface e extends w, WritableByteChannel {
    long I(x xVar);

    e N(int i5, int i6, byte[] bArr);

    e R(String str);

    e T(long j5);

    d c();

    e f(g gVar);

    @Override // u4.w, java.io.Flushable
    void flush();

    e g(long j5);

    e write(byte[] bArr);

    e writeByte(int i5);

    e writeInt(int i5);

    e writeShort(int i5);
}
