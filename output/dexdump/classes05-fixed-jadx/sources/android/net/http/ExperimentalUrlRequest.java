package android.net.http;

import android.net.http.RequestFinishedInfo;
import android.net.http.UrlRequest;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@Deprecated
public abstract class ExperimentalUrlRequest extends UrlRequest {

    @Deprecated
    public static abstract class Builder extends UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder addHeader(String str, String str2);

        @Override // android.net.http.UrlRequest.Builder
        public abstract ExperimentalUrlRequest build();

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder setCacheDisabled(boolean z);

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder setDirectExecutorAllowed(boolean z);

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder setHttpMethod(String str);

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder setPriority(int i);

        @Override // android.net.http.UrlRequest.Builder
        public abstract Builder setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor);

        public Builder disableConnectionMigration() {
            return this;
        }

        public Builder setIdempotency(int idempotency) {
            return this;
        }

        @Override // android.net.http.UrlRequest.Builder
        public Builder addRequestAnnotation(Object annotation) {
            return this;
        }

        @Override // android.net.http.UrlRequest.Builder
        public Builder setTrafficStatsTag(int tag) {
            return this;
        }

        @Override // android.net.http.UrlRequest.Builder
        public Builder setTrafficStatsUid(int uid) {
            return this;
        }

        @Override // android.net.http.UrlRequest.Builder
        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener listener) {
            return this;
        }
    }
}
