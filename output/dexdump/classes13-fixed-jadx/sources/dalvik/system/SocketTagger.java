package dalvik.system;

import android.annotation.SystemApi;
import java.io.FileDescriptor;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public abstract class SocketTagger {
    private static SocketTagger tagger = new SocketTagger() { // from class: dalvik.system.SocketTagger.1
        @Override // dalvik.system.SocketTagger
        public void tag(FileDescriptor socketDescriptor) throws SocketException {
        }

        @Override // dalvik.system.SocketTagger
        public void untag(FileDescriptor socketDescriptor) throws SocketException {
        }
    };

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public abstract void tag(FileDescriptor fileDescriptor) throws SocketException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public abstract void untag(FileDescriptor fileDescriptor) throws SocketException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public SocketTagger() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final void tag(Socket socket) throws SocketException {
        if (!socket.isClosed()) {
            tag(socket.getFileDescriptor$());
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final void untag(Socket socket) throws SocketException {
        if (!socket.isClosed()) {
            untag(socket.getFileDescriptor$());
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final void tag(DatagramSocket socket) throws SocketException {
        if (!socket.isClosed()) {
            tag(socket.getFileDescriptor$());
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final void untag(DatagramSocket socket) throws SocketException {
        if (!socket.isClosed()) {
            untag(socket.getFileDescriptor$());
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static synchronized void set(SocketTagger tagger2) {
        if (tagger2 == null) {
            throw new NullPointerException("tagger == null");
        }
        tagger = tagger2;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static synchronized SocketTagger get() {
        return tagger;
    }
}
