package u4;

import java.io.Closeable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface x extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(d dVar, long j5);

    y timeout();
}
