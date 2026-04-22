package android.net.connectivity.org.chromium.net.urlconnection;

import android.net.http.ExperimentalHttpEngine;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class CronetHttpURLStreamHandler extends URLStreamHandler {
    private final ExperimentalHttpEngine mCronetEngine;

    public CronetHttpURLStreamHandler(ExperimentalHttpEngine cronetEngine) {
        this.mCronetEngine = cronetEngine;
    }

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL url) throws IOException {
        return this.mCronetEngine.openConnection(url);
    }

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        return this.mCronetEngine.openConnection(url, proxy);
    }
}
