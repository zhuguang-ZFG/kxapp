package java.nio;

import android.annotation.SystemApi;
import android.system.OsConstants;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.nio.channels.FileChannel;
import sun.nio.ch.FileChannelImpl;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class NioUtils {
    private NioUtils() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void freeDirectBuffer(ByteBuffer buffer) {
        if (buffer == null) {
            return;
        }
        DirectByteBuffer dbb = (DirectByteBuffer) buffer;
        if (dbb.cleaner != null) {
            dbb.cleaner.clean();
        }
        dbb.memoryRef.free();
    }

    public static FileDescriptor getFD(FileChannel fc) {
        return ((FileChannelImpl) fc).fd;
    }

    public static FileChannel newFileChannel(Closeable ioObject, FileDescriptor fd, int mode) {
        boolean readable = (OsConstants.O_ACCMODE & mode) != OsConstants.O_WRONLY;
        boolean writable = (OsConstants.O_ACCMODE & mode) != OsConstants.O_RDONLY;
        boolean append = (OsConstants.O_APPEND & mode) != 0;
        return FileChannelImpl.open(fd, (String) null, readable, writable, append, ioObject);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static byte[] unsafeArray(ByteBuffer b) {
        return b.array();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int unsafeArrayOffset(ByteBuffer b) {
        return b.arrayOffset();
    }
}
