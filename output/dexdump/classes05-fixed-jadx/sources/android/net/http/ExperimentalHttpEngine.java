package android.net.http;

import android.content.Context;
import android.net.http.BidirectionalStream;
import android.net.http.ExperimentalBidirectionalStream;
import android.net.http.ExperimentalUrlRequest;
import android.net.http.HttpEngine;
import android.net.http.RequestFinishedInfo;
import android.net.http.UrlRequest;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@Deprecated
public abstract class ExperimentalHttpEngine extends HttpEngine {
    public static final int CONNECTION_METRIC_UNKNOWN = -1;
    public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
    public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
    public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
    public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
    public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
    public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;
    public static final long UNBIND_NETWORK_HANDLE = -1;

    @Override // android.net.http.HttpEngine
    public abstract ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String str, Executor executor, BidirectionalStream.Callback callback);

    @Override // android.net.http.HttpEngine
    public abstract ExperimentalUrlRequest.Builder newUrlRequestBuilder(String str, Executor executor, UrlRequest.Callback callback);

    public static class Builder extends HttpEngine.Builder {
        @Override // android.net.http.HttpEngine.Builder
        public /* bridge */ /* synthetic */ HttpEngine.Builder addPublicKeyPins(String str, Set set, boolean z, Instant instant) {
            return addPublicKeyPins(str, (Set<byte[]>) set, z, instant);
        }

        public Builder(Context context) {
            super(context);
        }

        public Builder(IHttpEngineBuilder builderDelegate) {
            super(builderDelegate);
        }

        public Builder setExperimentalOptions(String options) {
            this.mBuilderDelegate.setExperimentalOptions(options);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder enableNetworkQualityEstimator(boolean value) {
            this.mBuilderDelegate.enableNetworkQualityEstimator(value);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setThreadPriority(int priority) {
            this.mBuilderDelegate.setThreadPriority(priority);
            return this;
        }

        public IHttpEngineBuilder getBuilderDelegate() {
            return this.mBuilderDelegate;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setUserAgent(String userAgent) {
            super.setUserAgent(userAgent);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setStoragePath(String value) {
            super.setStoragePath(value);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setEnableQuic(boolean value) {
            super.setEnableQuic(value);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setEnableHttp2(boolean value) {
            super.setEnableHttp2(value);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setQuicOptions(QuicOptions options) {
            super.setQuicOptions(options);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setDnsOptions(DnsOptions options) {
            super.setDnsOptions(options);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions options) {
            super.setConnectionMigrationOptions(options);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setEnableHttpCache(int cacheMode, long maxSize) {
            super.setEnableHttpCache(cacheMode, maxSize);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder addQuicHint(String host, int port, int alternatePort) {
            super.addQuicHint(host, port, alternatePort);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder addPublicKeyPins(String hostName, Set<byte[]> pinsSha256, boolean includeSubdomains, Instant expirationInstant) {
            super.addPublicKeyPins(hostName, pinsSha256, includeSubdomains, expirationInstant);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public Builder setEnablePublicKeyPinningBypassForLocalTrustAnchors(boolean value) {
            super.setEnablePublicKeyPinningBypassForLocalTrustAnchors(value);
            return this;
        }

        @Override // android.net.http.HttpEngine.Builder
        public ExperimentalHttpEngine build() {
            return this.mBuilderDelegate.build();
        }
    }

    @Override // android.net.http.HttpEngine
    public void startNetLogToDisk(String dirPath, boolean logAll, int maxSize) {
    }

    @Override // android.net.http.HttpEngine
    public int getEffectiveConnectionType() {
        return 0;
    }

    @Override // android.net.http.HttpEngine
    public void configureNetworkQualityEstimatorForTesting(boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
    }

    @Override // android.net.http.HttpEngine
    public void addRttListener(NetworkQualityRttListener listener) {
    }

    @Override // android.net.http.HttpEngine
    public void removeRttListener(NetworkQualityRttListener listener) {
    }

    @Override // android.net.http.HttpEngine
    public void addThroughputListener(NetworkQualityThroughputListener listener) {
    }

    @Override // android.net.http.HttpEngine
    public void removeThroughputListener(NetworkQualityThroughputListener listener) {
    }

    public URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        return url.openConnection(proxy);
    }

    @Override // android.net.http.HttpEngine
    public void addRequestFinishedListener(RequestFinishedInfo.Listener listener) {
    }

    @Override // android.net.http.HttpEngine
    public void removeRequestFinishedListener(RequestFinishedInfo.Listener listener) {
    }

    @Override // android.net.http.HttpEngine
    public int getHttpRttMs() {
        return -1;
    }

    @Override // android.net.http.HttpEngine
    public int getTransportRttMs() {
        return -1;
    }

    @Override // android.net.http.HttpEngine
    public int getDownstreamThroughputKbps() {
        return -1;
    }
}
