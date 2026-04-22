package android.net.http;

import java.time.Instant;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class IHttpEngineBuilder {
    public static final int CONNECTION_MIGRATION_OPTIONS = 1;
    public static final int DNS_OPTIONS = 2;
    public static final int QUIC_OPTIONS = 3;

    public abstract IHttpEngineBuilder addPublicKeyPins(String str, Set<byte[]> set, boolean z, Instant instant);

    public abstract IHttpEngineBuilder addQuicHint(String str, int i, int i2);

    public abstract ExperimentalHttpEngine build();

    public abstract IHttpEngineBuilder enableHttp2(boolean z);

    public abstract IHttpEngineBuilder enableHttpCache(int i, long j);

    public abstract IHttpEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z);

    public abstract IHttpEngineBuilder enableQuic(boolean z);

    public abstract IHttpEngineBuilder enableSdch(boolean z);

    public abstract String getDefaultUserAgent();

    public abstract IHttpEngineBuilder setExperimentalOptions(String str);

    public abstract IHttpEngineBuilder setStoragePath(String str);

    public abstract IHttpEngineBuilder setUserAgent(String str);

    public IHttpEngineBuilder enableBrotli(boolean value) {
        return this;
    }

    public IHttpEngineBuilder setQuicOptions(QuicOptions quicOptions) {
        return this;
    }

    public IHttpEngineBuilder setDnsOptions(DnsOptions dnsOptions) {
        return this;
    }

    public IHttpEngineBuilder setConnectionMigrationOptions(ConnectionMigrationOptions connectionMigrationOptions) {
        return this;
    }

    protected Set<Integer> getSupportedConfigOptions() {
        return Collections.emptySet();
    }

    public IHttpEngineBuilder enableNetworkQualityEstimator(boolean value) {
        return this;
    }

    public IHttpEngineBuilder setThreadPriority(int priority) {
        return this;
    }
}
