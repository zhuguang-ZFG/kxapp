package android.net.http;

import java.time.Instant;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class RequestFinishedInfo {
    public static final int CANCELED = 2;
    public static final int FAILED = 1;
    public static final int SUCCEEDED = 0;

    public static abstract class Metrics {
        public abstract Instant getConnectEnd();

        public abstract Instant getConnectStart();

        public abstract Instant getDnsEnd();

        public abstract Instant getDnsStart();

        public abstract Instant getPushEnd();

        public abstract Instant getPushStart();

        public abstract Long getReceivedByteCount();

        public abstract Instant getRequestEnd();

        public abstract Instant getRequestStart();

        public abstract Instant getResponseStart();

        public abstract Instant getSendingEnd();

        public abstract Instant getSendingStart();

        public abstract Long getSentByteCount();

        public abstract boolean getSocketReused();

        public abstract Instant getSslEnd();

        public abstract Instant getSslStart();
    }

    public abstract Collection<Object> getAnnotations();

    public abstract HttpException getException();

    public abstract int getFinishedReason();

    public abstract Metrics getMetrics();

    public abstract UrlResponseInfo getResponseInfo();

    public abstract String getUrl();

    public static abstract class Listener {
        private final Executor mExecutor;

        public abstract void onRequestFinished(RequestFinishedInfo requestFinishedInfo);

        public Listener(Executor executor) {
            if (executor == null) {
                throw new IllegalStateException("Executor must not be null");
            }
            this.mExecutor = executor;
        }

        public Executor getExecutor() {
            return this.mExecutor;
        }
    }
}
