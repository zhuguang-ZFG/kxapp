package u4;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Socket f5156k;

    public o(Socket socket) {
        this.f5156k = socket;
    }

    @Override // u4.c
    public final IOException m(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // u4.c
    public final void n() throws Throwable {
        Logger logger;
        Level level;
        StringBuilder sb;
        Socket socket = this.f5156k;
        try {
            socket.close();
        } catch (AssertionError e5) {
            e = e5;
            if (!((e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) ? false : true)) {
                throw e;
            }
            logger = p.f5157a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            sb.append(socket);
            logger.log(level, sb.toString(), e);
        } catch (Exception e6) {
            e = e6;
            logger = p.f5157a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            sb.append(socket);
            logger.log(level, sb.toString(), e);
        }
    }
}
