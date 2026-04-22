package u4;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface f extends x, ReadableByteChannel {
    String G(long j5);

    void Q(long j5);

    long U();

    String V(Charset charset);

    InputStream W();

    @Deprecated
    d c();

    g j(long j5);

    int p(q qVar);

    String q();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j5);

    byte[] t();

    boolean x();
}
