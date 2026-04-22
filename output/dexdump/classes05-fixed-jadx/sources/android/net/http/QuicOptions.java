package android.net.http;

import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class QuicOptions {
    private final Set<String> mClientConnectionOptions;
    private final Boolean mCloseSessionsOnIpChange;
    private final Set<String> mConnectionOptions;
    private final Duration mCryptoHandshakeTimeout;
    private final Boolean mDelayJobsWithAvailableSpdySession;
    private final Boolean mEnableTlsZeroRtt;
    private final Set<String> mEnabledQuicVersions;
    private final Set<String> mExtraQuicheFlags;
    private final Boolean mGoawaySessionsOnIpChange;
    private final String mHandshakeUserAgent;
    private final Duration mIdleConnectionTimeout;
    private final Integer mInMemoryServerConfigsCacheSize;
    private final Boolean mIncreaseBrokenServicePeriodExponentially;
    private final Duration mInitialBrokenServicePeriod;
    private final Duration mPreCryptoHandshakeIdleTimeout;
    private final Set<String> mQuicHostAllowlist;
    private final Duration mRetransmittableOnWireTimeout;
    private final Boolean mRetryWithoutAltSvcOnQuicErrors;

    public @interface Experimental {
    }

    public @interface QuichePassthroughOption {
    }

    QuicOptions(Builder builder) {
        this.mQuicHostAllowlist = Collections.unmodifiableSet(new LinkedHashSet(builder.mQuicHostAllowlist));
        this.mEnabledQuicVersions = Collections.unmodifiableSet(new LinkedHashSet(builder.mEnabledQuicVersions));
        this.mConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(builder.mConnectionOptions));
        this.mClientConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(builder.mClientConnectionOptions));
        this.mInMemoryServerConfigsCacheSize = builder.mInMemoryServerConfigsCacheSize;
        this.mHandshakeUserAgent = builder.mHandshakeUserAgent;
        this.mRetryWithoutAltSvcOnQuicErrors = builder.mRetryWithoutAltSvcOnQuicErrors;
        this.mEnableTlsZeroRtt = builder.mEnableTlsZeroRtt;
        this.mPreCryptoHandshakeIdleTimeout = builder.mPreCryptoHandshakeIdleTimeout;
        this.mCryptoHandshakeTimeout = builder.mCryptoHandshakeTimeout;
        this.mIdleConnectionTimeout = builder.mIdleConnectionTimeout;
        this.mRetransmittableOnWireTimeout = builder.mRetransmittableOnWireTimeout;
        this.mCloseSessionsOnIpChange = builder.mCloseSessionsOnIpChange;
        this.mGoawaySessionsOnIpChange = builder.mGoawaySessionsOnIpChange;
        this.mInitialBrokenServicePeriod = builder.mInitialBrokenServicePeriod;
        this.mIncreaseBrokenServicePeriodExponentially = builder.mIncreaseBrokenServicePeriodExponentially;
        this.mDelayJobsWithAvailableSpdySession = builder.mDelayJobsWithAvailableSpdySession;
        this.mExtraQuicheFlags = Collections.unmodifiableSet(new LinkedHashSet(builder.mExtraQuicheFlags));
    }

    public Set<String> getAllowedQuicHosts() {
        return this.mQuicHostAllowlist;
    }

    public Set<String> getEnabledQuicVersions() {
        return this.mEnabledQuicVersions;
    }

    public Set<String> getConnectionOptions() {
        return this.mConnectionOptions;
    }

    public Set<String> getClientConnectionOptions() {
        return this.mClientConnectionOptions;
    }

    public boolean hasInMemoryServerConfigsCacheSize() {
        return this.mInMemoryServerConfigsCacheSize != null;
    }

    public int getInMemoryServerConfigsCacheSize() {
        if (!hasInMemoryServerConfigsCacheSize()) {
            throw new IllegalStateException("InMemoryServerConfigsCacheSize is not set");
        }
        return this.mInMemoryServerConfigsCacheSize.intValue();
    }

    public String getHandshakeUserAgent() {
        return this.mHandshakeUserAgent;
    }

    public Boolean getRetryWithoutAltSvcOnQuicErrors() {
        return this.mRetryWithoutAltSvcOnQuicErrors;
    }

    public Boolean getEnableTlsZeroRtt() {
        return this.mEnableTlsZeroRtt;
    }

    public Duration getPreCryptoHandshakeIdleTimeout() {
        return this.mPreCryptoHandshakeIdleTimeout;
    }

    public Duration getCryptoHandshakeTimeout() {
        return this.mCryptoHandshakeTimeout;
    }

    public Duration getIdleConnectionTimeout() {
        return this.mIdleConnectionTimeout;
    }

    public Duration getRetransmittableOnWireTimeout() {
        return this.mRetransmittableOnWireTimeout;
    }

    public Boolean getCloseSessionsOnIpChange() {
        return this.mCloseSessionsOnIpChange;
    }

    public Boolean getGoawaySessionsOnIpChange() {
        return this.mGoawaySessionsOnIpChange;
    }

    public Duration getInitialBrokenServicePeriod() {
        return this.mInitialBrokenServicePeriod;
    }

    public Boolean getIncreaseBrokenServicePeriodExponentially() {
        return this.mIncreaseBrokenServicePeriodExponentially;
    }

    public Boolean getDelayJobsWithAvailableSpdySession() {
        return this.mDelayJobsWithAvailableSpdySession;
    }

    public Set<String> getExtraQuicheFlags() {
        return this.mExtraQuicheFlags;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean mCloseSessionsOnIpChange;
        private Duration mCryptoHandshakeTimeout;
        private Boolean mDelayJobsWithAvailableSpdySession;
        private Boolean mEnableTlsZeroRtt;
        private Boolean mGoawaySessionsOnIpChange;
        private String mHandshakeUserAgent;
        private Duration mIdleConnectionTimeout;
        private Integer mInMemoryServerConfigsCacheSize;
        private Boolean mIncreaseBrokenServicePeriodExponentially;
        private Duration mInitialBrokenServicePeriod;
        private Duration mPreCryptoHandshakeIdleTimeout;
        private Duration mRetransmittableOnWireTimeout;
        private Boolean mRetryWithoutAltSvcOnQuicErrors;
        private final Set<String> mQuicHostAllowlist = new LinkedHashSet();
        private final Set<String> mEnabledQuicVersions = new LinkedHashSet();
        private final Set<String> mConnectionOptions = new LinkedHashSet();
        private final Set<String> mClientConnectionOptions = new LinkedHashSet();
        private final Set<String> mExtraQuicheFlags = new LinkedHashSet();

        public Builder addAllowedQuicHost(String quicHost) {
            this.mQuicHostAllowlist.add(quicHost);
            return this;
        }

        public Builder addEnabledQuicVersion(String enabledQuicVersion) {
            this.mEnabledQuicVersions.add(enabledQuicVersion);
            return this;
        }

        public Builder addConnectionOption(String connectionOption) {
            this.mConnectionOptions.add(connectionOption);
            return this;
        }

        public Builder addClientConnectionOption(String clientConnectionOption) {
            this.mClientConnectionOptions.add(clientConnectionOption);
            return this;
        }

        public Builder setInMemoryServerConfigsCacheSize(int inMemoryServerConfigsCacheSize) {
            this.mInMemoryServerConfigsCacheSize = Integer.valueOf(inMemoryServerConfigsCacheSize);
            return this;
        }

        public Builder setHandshakeUserAgent(String handshakeUserAgent) {
            this.mHandshakeUserAgent = handshakeUserAgent;
            return this;
        }

        public Builder setRetryWithoutAltSvcOnQuicErrors(boolean retryWithoutAltSvcOnQuicErrors) {
            this.mRetryWithoutAltSvcOnQuicErrors = Boolean.valueOf(retryWithoutAltSvcOnQuicErrors);
            return this;
        }

        public Builder setEnableTlsZeroRtt(boolean enableTlsZeroRtt) {
            this.mEnableTlsZeroRtt = Boolean.valueOf(enableTlsZeroRtt);
            return this;
        }

        public Builder setPreCryptoHandshakeIdleTimeout(Duration preCryptoHandshakeIdleTimeout) {
            this.mPreCryptoHandshakeIdleTimeout = preCryptoHandshakeIdleTimeout;
            return this;
        }

        public Builder setCryptoHandshakeTimeout(Duration cryptoHandshakeTimeoutSeconds) {
            this.mCryptoHandshakeTimeout = cryptoHandshakeTimeoutSeconds;
            return this;
        }

        public Builder setIdleConnectionTimeout(Duration idleConnectionTimeout) {
            this.mIdleConnectionTimeout = idleConnectionTimeout;
            return this;
        }

        public Builder setRetransmittableOnWireTimeout(Duration retransmittableOnWireTimeout) {
            this.mRetransmittableOnWireTimeout = retransmittableOnWireTimeout;
            return this;
        }

        public Builder setCloseSessionsOnIpChange(boolean closeSessionsOnIpChange) {
            this.mCloseSessionsOnIpChange = Boolean.valueOf(closeSessionsOnIpChange);
            return this;
        }

        public Builder setGoawaySessionsOnIpChange(boolean goawaySessionsOnIpChange) {
            this.mGoawaySessionsOnIpChange = Boolean.valueOf(goawaySessionsOnIpChange);
            return this;
        }

        public Builder setInitialBrokenServicePeriodSeconds(Duration initialBrokenServicePeriod) {
            this.mInitialBrokenServicePeriod = initialBrokenServicePeriod;
            return this;
        }

        public Builder setIncreaseBrokenServicePeriodExponentially(boolean increaseBrokenServicePeriodExponentially) {
            this.mIncreaseBrokenServicePeriodExponentially = Boolean.valueOf(increaseBrokenServicePeriodExponentially);
            return this;
        }

        public Builder setDelayJobsWithAvailableSpdySession(boolean delayJobsWithAvailableSpdySession) {
            this.mDelayJobsWithAvailableSpdySession = Boolean.valueOf(delayJobsWithAvailableSpdySession);
            return this;
        }

        public Builder addExtraQuicheFlag(String extraQuicheFlag) {
            this.mExtraQuicheFlags.add(extraQuicheFlag);
            return this;
        }

        public QuicOptions build() {
            return new QuicOptions(this);
        }
    }
}
