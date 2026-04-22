package t2;

import java.io.Closeable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface i extends Closeable {
    boolean X();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void i(int i5);

    boolean isOpen();

    void shutdown();
}
