package android.net.http;

import android.net.http.DnsOptions;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class ExperimentalOptionsTranslatingHttpEngineBuilder extends IHttpEngineBuilder {
    private static final Set<Integer> SUPPORTED_OPTIONS = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 3)));
    private final IHttpEngineBuilder mDelegate;
    private final List<ExperimentalOptionsPatch> mExperimentalOptionsPatches = new ArrayList();
    private JSONObject mParsedExperimentalOptions;

    /* JADX INFO: Access modifiers changed from: private */
    @FunctionalInterface
    interface ExperimentalOptionsPatch {
        void applyTo(JSONObject jSONObject) throws JSONException;
    }

    ExperimentalOptionsTranslatingHttpEngineBuilder(IHttpEngineBuilder delegate) {
        this.mDelegate = delegate;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setQuicOptions(final QuicOptions options) {
        if (this.mDelegate.getSupportedConfigOptions().contains(3)) {
            this.mDelegate.setQuicOptions(options);
            return this;
        }
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder$$ExternalSyntheticLambda0
            @Override // android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) throws JSONException {
                ExperimentalOptionsTranslatingHttpEngineBuilder.lambda$setQuicOptions$0(options, jSONObject);
            }
        });
        return this;
    }

    static /* synthetic */ void lambda$setQuicOptions$0(QuicOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (!options.getAllowedQuicHosts().isEmpty()) {
            quicOptions.put("host_whitelist", String.join(",", options.getAllowedQuicHosts()));
        }
        if (!options.getEnabledQuicVersions().isEmpty()) {
            quicOptions.put("quic_version", String.join(",", options.getEnabledQuicVersions()));
        }
        if (!options.getConnectionOptions().isEmpty()) {
            quicOptions.put("connection_options", String.join(",", options.getConnectionOptions()));
        }
        if (!options.getClientConnectionOptions().isEmpty()) {
            quicOptions.put("client_connection_options", String.join(",", options.getClientConnectionOptions()));
        }
        if (!options.getExtraQuicheFlags().isEmpty()) {
            quicOptions.put("set_quic_flags", String.join(",", options.getExtraQuicheFlags()));
        }
        if (options.hasInMemoryServerConfigsCacheSize()) {
            quicOptions.put("max_server_configs_stored_in_properties", options.getInMemoryServerConfigsCacheSize());
        }
        if (options.getHandshakeUserAgent() != null) {
            quicOptions.put("user_agent_id", options.getHandshakeUserAgent());
        }
        if (options.getRetryWithoutAltSvcOnQuicErrors() != null) {
            quicOptions.put("retry_without_alt_svc_on_quic_errors", options.getRetryWithoutAltSvcOnQuicErrors());
        }
        if (options.getEnableTlsZeroRtt() != null) {
            quicOptions.put("disable_tls_zero_rtt", !options.getEnableTlsZeroRtt().booleanValue());
        }
        if (options.getPreCryptoHandshakeIdleTimeout() != null) {
            quicOptions.put("max_idle_time_before_crypto_handshake_seconds", options.getPreCryptoHandshakeIdleTimeout().toSeconds());
        }
        if (options.getCryptoHandshakeTimeout() != null) {
            quicOptions.put("max_time_before_crypto_handshake_seconds", options.getCryptoHandshakeTimeout().toSeconds());
        }
        if (options.getIdleConnectionTimeout() != null) {
            quicOptions.put("idle_connection_timeout_seconds", options.getIdleConnectionTimeout().toSeconds());
        }
        if (options.getRetransmittableOnWireTimeout() != null) {
            quicOptions.put("retransmittable_on_wire_timeout_milliseconds", options.getRetransmittableOnWireTimeout().toMillis());
        }
        if (options.getCloseSessionsOnIpChange() != null) {
            quicOptions.put("close_sessions_on_ip_change", options.getCloseSessionsOnIpChange());
        }
        if (options.getGoawaySessionsOnIpChange() != null) {
            quicOptions.put("goaway_sessions_on_ip_change", options.getGoawaySessionsOnIpChange());
        }
        if (options.getInitialBrokenServicePeriod() != null) {
            quicOptions.put("initial_delay_for_broken_alternative_service_seconds", options.getInitialBrokenServicePeriod().toSeconds());
        }
        if (options.getIncreaseBrokenServicePeriodExponentially() != null) {
            quicOptions.put("exponential_backoff_on_initial_delay", options.getIncreaseBrokenServicePeriodExponentially());
        }
        if (options.getDelayJobsWithAvailableSpdySession() != null) {
            quicOptions.put("delay_main_job_with_available_spdy_session", options.getDelayJobsWithAvailableSpdySession());
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setDnsOptions(final DnsOptions options) {
        if (this.mDelegate.getSupportedConfigOptions().contains(2)) {
            this.mDelegate.setDnsOptions(options);
            return this;
        }
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder$$ExternalSyntheticLambda2
            @Override // android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) throws JSONException {
                ExperimentalOptionsTranslatingHttpEngineBuilder.lambda$setDnsOptions$1(options, jSONObject);
            }
        });
        return this;
    }

    static /* synthetic */ void lambda$setDnsOptions$1(DnsOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject asyncDnsOptions = createDefaultIfAbsent(experimentalOptions, "AsyncDNS");
        if (options.getUseHttpStackDnsResolver() != 0) {
            asyncDnsOptions.put("enable", options.getUseHttpStackDnsResolver() == 1);
        }
        JSONObject staleDnsOptions = createDefaultIfAbsent(experimentalOptions, "StaleDNS");
        if (options.getStaleDns() != 0) {
            staleDnsOptions.put("enable", options.getStaleDns() == 1);
        }
        if (options.getPersistHostCache() != 0) {
            staleDnsOptions.put("persist_to_disk", options.getPersistHostCache() == 1);
        }
        if (options.getPersistHostCachePeriod() != null) {
            staleDnsOptions.put("persist_delay_ms", options.getPersistHostCachePeriod().toMillis());
        }
        if (options.getStaleDnsOptions() != null) {
            DnsOptions.StaleDnsOptions staleDnsOptionsJava = options.getStaleDnsOptions();
            if (staleDnsOptionsJava.getAllowCrossNetworkUsage() != 0) {
                staleDnsOptions.put("allow_other_network", staleDnsOptionsJava.getAllowCrossNetworkUsage() == 1);
            }
            if (staleDnsOptionsJava.getFreshLookupTimeout() != null) {
                staleDnsOptions.put("delay_ms", staleDnsOptionsJava.getFreshLookupTimeout().toMillis());
            }
            if (staleDnsOptionsJava.getUseStaleOnNameNotResolved() != 0) {
                staleDnsOptions.put("use_stale_on_name_not_resolved", staleDnsOptionsJava.getUseStaleOnNameNotResolved() == 1);
            }
            if (staleDnsOptionsJava.getMaxExpiredDelay() != null) {
                staleDnsOptions.put("max_expired_time_ms", staleDnsOptionsJava.getMaxExpiredDelay().toMillis());
            }
        }
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (options.getPreestablishConnectionsToStaleDnsResults() != 0) {
            quicOptions.put("race_stale_dns_on_connection", options.getPreestablishConnectionsToStaleDnsResults() == 1);
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setConnectionMigrationOptions(final ConnectionMigrationOptions options) {
        if (this.mDelegate.getSupportedConfigOptions().contains(1)) {
            this.mDelegate.setConnectionMigrationOptions(options);
            return this;
        }
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder$$ExternalSyntheticLambda1
            @Override // android.net.http.ExperimentalOptionsTranslatingHttpEngineBuilder.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) throws JSONException {
                ExperimentalOptionsTranslatingHttpEngineBuilder.lambda$setConnectionMigrationOptions$2(options, jSONObject);
            }
        });
        return this;
    }

    static /* synthetic */ void lambda$setConnectionMigrationOptions$2(ConnectionMigrationOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (options.getDefaultNetworkMigration() != 0) {
            quicOptions.put("migrate_sessions_on_network_change_v2", options.getDefaultNetworkMigration() == 1);
        }
        if (options.getAllowServerMigration() != null) {
            quicOptions.put("allow_server_migration", options.getAllowServerMigration());
        }
        if (options.getMigrateIdleConnections() != null) {
            quicOptions.put("migrate_idle_sessions", options.getMigrateIdleConnections());
        }
        if (options.getIdleMigrationPeriod() != null) {
            quicOptions.put("idle_session_migration_period_seconds", options.getIdleMigrationPeriod().toSeconds());
        }
        if (options.getMaxTimeOnNonDefaultNetwork() != null) {
            quicOptions.put("max_time_on_non_default_network_seconds", options.getMaxTimeOnNonDefaultNetwork().toSeconds());
        }
        if (options.getMaxPathDegradingNonDefaultMigrationsCount() != null) {
            quicOptions.put("max_migrations_to_non_default_network_on_path_degrading", options.getMaxPathDegradingNonDefaultMigrationsCount());
        }
        if (options.getMaxWriteErrorNonDefaultNetworkMigrationsCount() != null) {
            quicOptions.put("max_migrations_to_non_default_network_on_write_error", options.getMaxWriteErrorNonDefaultNetworkMigrationsCount());
        }
        if (options.getPathDegradationMigration() != 0) {
            boolean pathDegradationValue = options.getPathDegradationMigration() == 1;
            boolean skipPortMigrationFlag = false;
            if (options.getAllowNonDefaultNetworkUsage() != 0) {
                boolean nonDefaultNetworkValue = options.getAllowNonDefaultNetworkUsage() == 1;
                if (!pathDegradationValue && nonDefaultNetworkValue) {
                    throw new IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
                }
                if (pathDegradationValue && nonDefaultNetworkValue) {
                    quicOptions.put("migrate_sessions_early_v2", true);
                    skipPortMigrationFlag = true;
                } else {
                    quicOptions.put("migrate_sessions_early_v2", false);
                }
            }
            if (!skipPortMigrationFlag) {
                quicOptions.put("allow_port_migration", pathDegradationValue);
            }
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setExperimentalOptions(String options) {
        if (options == null || options.isEmpty()) {
            this.mParsedExperimentalOptions = null;
        } else {
            this.mParsedExperimentalOptions = parseExperimentalOptions(options);
        }
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    protected Set<Integer> getSupportedConfigOptions() {
        return SUPPORTED_OPTIONS;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public ExperimentalHttpEngine build() {
        if (this.mParsedExperimentalOptions == null && this.mExperimentalOptionsPatches.isEmpty()) {
            return this.mDelegate.build();
        }
        if (this.mParsedExperimentalOptions == null) {
            this.mParsedExperimentalOptions = new JSONObject();
        }
        for (ExperimentalOptionsPatch patch : this.mExperimentalOptionsPatches) {
            try {
                patch.applyTo(this.mParsedExperimentalOptions);
            } catch (JSONException e) {
                throw new IllegalStateException("Unable to apply JSON patch!", e);
            }
        }
        this.mDelegate.setExperimentalOptions(this.mParsedExperimentalOptions.toString());
        return this.mDelegate.build();
    }

    private static JSONObject parseExperimentalOptions(String jsonString) {
        try {
            return new JSONObject(jsonString);
        } catch (JSONException e) {
            throw new IllegalArgumentException("Experimental options parsing failed", e);
        }
    }

    private static JSONObject createDefaultIfAbsent(JSONObject jsonObject, String key) {
        JSONObject object = jsonObject.optJSONObject(key);
        if (object == null) {
            object = new JSONObject();
            try {
                jsonObject.put(key, object);
            } catch (JSONException e) {
                throw new IllegalArgumentException("Failed adding a default object for key [" + key + "]", e);
            }
        }
        return object;
    }

    public IHttpEngineBuilder getDelegate() {
        return this.mDelegate;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder addPublicKeyPins(String hostName, Set<byte[]> pinsSha256, boolean includeSubdomains, Instant expirationDate) {
        this.mDelegate.addPublicKeyPins(hostName, pinsSha256, includeSubdomains, expirationDate);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder addQuicHint(String host, int port, int alternatePort) {
        this.mDelegate.addQuicHint(host, port, alternatePort);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableHttp2(boolean value) {
        this.mDelegate.enableHttp2(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableHttpCache(int cacheMode, long maxSize) {
        this.mDelegate.enableHttpCache(cacheMode, maxSize);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean value) {
        this.mDelegate.enablePublicKeyPinningBypassForLocalTrustAnchors(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableQuic(boolean value) {
        this.mDelegate.enableQuic(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableSdch(boolean value) {
        this.mDelegate.enableSdch(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableBrotli(boolean value) {
        this.mDelegate.enableBrotli(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setStoragePath(String value) {
        this.mDelegate.setStoragePath(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setUserAgent(String userAgent) {
        this.mDelegate.setUserAgent(userAgent);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public String getDefaultUserAgent() {
        return this.mDelegate.getDefaultUserAgent();
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder enableNetworkQualityEstimator(boolean value) {
        this.mDelegate.enableNetworkQualityEstimator(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setThreadPriority(int priority) {
        this.mDelegate.setThreadPriority(priority);
        return this;
    }
}
