package android.net.http;

import android.net.http.BidirectionalStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    public static abstract class Builder extends BidirectionalStream.Builder {
        @Override // android.net.http.BidirectionalStream.Builder
        public abstract Builder addHeader(String str, String str2);

        @Override // android.net.http.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        @Override // android.net.http.BidirectionalStream.Builder
        public abstract Builder setDelayRequestHeadersUntilFirstFlushEnabled(boolean z);

        @Override // android.net.http.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String str);

        @Override // android.net.http.BidirectionalStream.Builder
        public abstract Builder setPriority(int i);

        @Override // android.net.http.BidirectionalStream.Builder
        public Builder addRequestAnnotation(Object annotation) {
            return this;
        }

        public Builder bindToNetwork(long networkHandle) {
            return this;
        }
    }
}
