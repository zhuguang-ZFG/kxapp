package t2;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface j {
    @Deprecated
    void consumeContent();

    InputStream getContent();

    e getContentEncoding();

    long getContentLength();

    e getContentType();

    boolean isChunked();

    boolean isRepeatable();

    boolean isStreaming();

    void writeTo(OutputStream outputStream);
}
