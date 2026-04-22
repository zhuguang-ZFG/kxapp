package android.net.http;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ConnectionMigrationOptions {
    public static final int MIGRATION_OPTION_DISABLED = 2;
    public static final int MIGRATION_OPTION_ENABLED = 1;
    public static final int MIGRATION_OPTION_UNSPECIFIED = 0;
    private final int mAllowNonDefaultNetworkUsage;
    private final Boolean mAllowServerMigration;
    private final int mEnableDefaultNetworkMigration;
    private final int mEnablePathDegradationMigration;
    private final Duration mIdleMigrationPeriod;
    private final Integer mMaxPathDegradingNonDefaultMigrationsCount;
    private final Duration mMaxTimeOnNonDefaultNetwork;
    private final Integer mMaxWriteErrorNonDefaultNetworkMigrationsCount;
    private final Boolean mMigrateIdleConnections;

    public @interface Experimental {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MigrationOptionState {
    }

    public int getDefaultNetworkMigration() {
        return this.mEnableDefaultNetworkMigration;
    }

    public int getPathDegradationMigration() {
        return this.mEnablePathDegradationMigration;
    }

    public Boolean getAllowServerMigration() {
        return this.mAllowServerMigration;
    }

    public Boolean getMigrateIdleConnections() {
        return this.mMigrateIdleConnections;
    }

    public Duration getIdleMigrationPeriod() {
        return this.mIdleMigrationPeriod;
    }

    public int getAllowNonDefaultNetworkUsage() {
        return this.mAllowNonDefaultNetworkUsage;
    }

    public Duration getMaxTimeOnNonDefaultNetwork() {
        return this.mMaxTimeOnNonDefaultNetwork;
    }

    public Integer getMaxWriteErrorNonDefaultNetworkMigrationsCount() {
        return this.mMaxWriteErrorNonDefaultNetworkMigrationsCount;
    }

    public Integer getMaxPathDegradingNonDefaultMigrationsCount() {
        return this.mMaxPathDegradingNonDefaultMigrationsCount;
    }

    ConnectionMigrationOptions(Builder builder) {
        this.mEnableDefaultNetworkMigration = builder.mEnableDefaultNetworkMigration;
        this.mEnablePathDegradationMigration = builder.mEnablePathDegradationMigration;
        this.mAllowServerMigration = builder.mAllowServerMigration;
        this.mMigrateIdleConnections = builder.mMigrateIdleConnections;
        this.mIdleMigrationPeriod = builder.mIdleConnectionMigrationPeriod;
        this.mAllowNonDefaultNetworkUsage = builder.mAllowNonDefaultNetworkUsage;
        this.mMaxTimeOnNonDefaultNetwork = builder.mMaxTimeOnNonDefaultNetwork;
        this.mMaxWriteErrorNonDefaultNetworkMigrationsCount = builder.mMaxWriteErrorNonDefaultNetworkMigrationsCount;
        this.mMaxPathDegradingNonDefaultMigrationsCount = builder.mMaxPathDegradingNonDefaultMigrationsCount;
    }

    public static final class Builder {
        private int mAllowNonDefaultNetworkUsage;
        private Boolean mAllowServerMigration;
        private int mEnableDefaultNetworkMigration;
        private int mEnablePathDegradationMigration;
        private Duration mIdleConnectionMigrationPeriod;
        private Integer mMaxPathDegradingNonDefaultMigrationsCount;
        private Duration mMaxTimeOnNonDefaultNetwork;
        private Integer mMaxWriteErrorNonDefaultNetworkMigrationsCount;
        private Boolean mMigrateIdleConnections;

        public Builder setDefaultNetworkMigration(int state) {
            this.mEnableDefaultNetworkMigration = state;
            return this;
        }

        public Builder setPathDegradationMigration(int state) {
            this.mEnablePathDegradationMigration = state;
            return this;
        }

        public Builder setAllowServerMigration(boolean allowServerMigration) {
            this.mAllowServerMigration = Boolean.valueOf(allowServerMigration);
            return this;
        }

        public Builder setMigrateIdleConnections(boolean migrateIdleConnections) {
            this.mMigrateIdleConnections = Boolean.valueOf(migrateIdleConnections);
            return this;
        }

        public Builder setIdleMigrationPeriodSeconds(Duration idleConnectionMigrationPeriod) {
            this.mIdleConnectionMigrationPeriod = idleConnectionMigrationPeriod;
            return this;
        }

        public Builder setAllowNonDefaultNetworkUsage(int state) {
            this.mAllowNonDefaultNetworkUsage = state;
            return this;
        }

        public Builder setMaxTimeOnNonDefaultNetworkSeconds(Duration maxTimeOnNonDefaultNetwork) {
            this.mMaxTimeOnNonDefaultNetwork = maxTimeOnNonDefaultNetwork;
            return this;
        }

        public Builder setMaxWriteErrorNonDefaultNetworkMigrationsCount(int maxWriteErrorNonDefaultMigrationsCount) {
            this.mMaxWriteErrorNonDefaultNetworkMigrationsCount = Integer.valueOf(maxWriteErrorNonDefaultMigrationsCount);
            return this;
        }

        public Builder setMaxPathDegradingNonDefaultNetworkMigrationsCount(int maxPathDegradingNonDefaultMigrationsCount) {
            this.mMaxPathDegradingNonDefaultMigrationsCount = Integer.valueOf(maxPathDegradingNonDefaultMigrationsCount);
            return this;
        }

        public ConnectionMigrationOptions build() {
            return new ConnectionMigrationOptions(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
