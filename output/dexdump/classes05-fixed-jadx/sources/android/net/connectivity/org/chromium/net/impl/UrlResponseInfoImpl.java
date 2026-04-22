package android.net.connectivity.org.chromium.net.impl;

import android.net.http.HeaderBlock;
import android.net.http.UrlResponseInfo;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class UrlResponseInfoImpl extends UrlResponseInfo {
    private final HeaderBlockImpl mHeaders;
    private final int mHttpStatusCode;
    private final String mHttpStatusText;
    private final String mNegotiatedProtocol;
    private final String mProxyServer;
    private final AtomicLong mReceivedByteCount;
    private final List<String> mResponseInfoUrlChain;
    private final boolean mWasCached;

    public UrlResponseInfoImpl(List<String> urlChain, int httpStatusCode, String httpStatusText, List<Map.Entry<String, String>> allHeadersList, boolean wasCached, String negotiatedProtocol, String proxyServer, long receivedByteCount) {
        this.mResponseInfoUrlChain = Collections.unmodifiableList(urlChain);
        this.mHttpStatusCode = httpStatusCode;
        this.mHttpStatusText = httpStatusText;
        this.mHeaders = new HeaderBlockImpl(Collections.unmodifiableList(allHeadersList));
        this.mWasCached = wasCached;
        this.mNegotiatedProtocol = negotiatedProtocol;
        this.mProxyServer = proxyServer;
        this.mReceivedByteCount = new AtomicLong(receivedByteCount);
    }

    @Deprecated
    public UrlResponseInfoImpl(List<String> urlChain, int httpStatusCode, String httpStatusText, List<Map.Entry<String, String>> allHeadersList, boolean wasCached, String negotiatedProtocol, String proxyServer) {
        this(urlChain, httpStatusCode, httpStatusText, allHeadersList, wasCached, negotiatedProtocol, proxyServer, 0L);
    }

    @Override // android.net.http.UrlResponseInfo
    public String getUrl() {
        return this.mResponseInfoUrlChain.get(r0.size() - 1);
    }

    @Override // android.net.http.UrlResponseInfo
    public List<String> getUrlChain() {
        return this.mResponseInfoUrlChain;
    }

    @Override // android.net.http.UrlResponseInfo
    public int getHttpStatusCode() {
        return this.mHttpStatusCode;
    }

    @Override // android.net.http.UrlResponseInfo
    public String getHttpStatusText() {
        return this.mHttpStatusText;
    }

    @Override // android.net.http.UrlResponseInfo
    public HeaderBlock getHeaders() {
        return this.mHeaders;
    }

    @Override // android.net.http.UrlResponseInfo
    public boolean wasCached() {
        return this.mWasCached;
    }

    @Override // android.net.http.UrlResponseInfo
    public String getNegotiatedProtocol() {
        return this.mNegotiatedProtocol;
    }

    @Override // android.net.http.UrlResponseInfo
    public String getProxyServer() {
        return this.mProxyServer;
    }

    @Override // android.net.http.UrlResponseInfo
    public long getReceivedByteCount() {
        return this.mReceivedByteCount.get();
    }

    public String toString() {
        return String.format(Locale.ROOT, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", Integer.toHexString(System.identityHashCode(this)), getUrl(), getUrlChain().toString(), Integer.valueOf(getHttpStatusCode()), getHttpStatusText(), getHeaders().getAsList().toString(), Boolean.valueOf(wasCached()), getNegotiatedProtocol(), getProxyServer(), Long.valueOf(getReceivedByteCount()));
    }

    public void setReceivedByteCount(long currentReceivedByteCount) {
        this.mReceivedByteCount.set(currentReceivedByteCount);
    }
}
