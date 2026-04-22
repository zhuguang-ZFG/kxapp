package android.net.connectivity.org.chromium.net.impl;

import android.net.http.BidirectionalStream;
import android.net.http.HeaderBlock;
import android.net.http.HttpException;
import android.net.http.NetworkQualityRttListener;
import android.net.http.NetworkQualityThroughputListener;
import android.net.http.RequestFinishedInfo;
import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import android.net.http.UrlRequest;
import android.net.http.UrlResponseInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class VersionSafeCallbacks {

    public static final class UrlRequestCallback implements UrlRequest.Callback {
        private final UrlRequest.Callback mWrappedCallback;

        public UrlRequestCallback(UrlRequest.Callback callback) {
            this.mWrappedCallback = callback;
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onRedirectReceived(UrlRequest request, UrlResponseInfo info, String newLocationUrl) throws Exception {
            this.mWrappedCallback.onRedirectReceived(request, info, newLocationUrl);
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onResponseStarted(UrlRequest request, UrlResponseInfo info) throws Exception {
            this.mWrappedCallback.onResponseStarted(request, info);
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onReadCompleted(UrlRequest request, UrlResponseInfo info, ByteBuffer byteBuffer) throws Exception {
            this.mWrappedCallback.onReadCompleted(request, info, byteBuffer);
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onSucceeded(UrlRequest request, UrlResponseInfo info) {
            this.mWrappedCallback.onSucceeded(request, info);
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onFailed(UrlRequest request, UrlResponseInfo info, HttpException error) {
            this.mWrappedCallback.onFailed(request, info, error);
        }

        @Override // android.net.http.UrlRequest.Callback
        public void onCanceled(UrlRequest request, UrlResponseInfo info) {
            this.mWrappedCallback.onCanceled(request, info);
        }
    }

    public static final class UrlRequestStatusListener implements UrlRequest.StatusListener {
        private final UrlRequest.StatusListener mWrappedListener;

        public UrlRequestStatusListener(UrlRequest.StatusListener listener) {
            this.mWrappedListener = listener;
        }

        @Override // android.net.http.UrlRequest.StatusListener
        public void onStatus(int status) {
            this.mWrappedListener.onStatus(status);
        }
    }

    public static final class BidirectionalStreamCallback implements BidirectionalStream.Callback {
        private final BidirectionalStream.Callback mWrappedCallback;

        public BidirectionalStreamCallback(BidirectionalStream.Callback callback) {
            this.mWrappedCallback = callback;
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onStreamReady(BidirectionalStream stream) {
            this.mWrappedCallback.onStreamReady(stream);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onResponseHeadersReceived(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onResponseHeadersReceived(stream, info);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onReadCompleted(BidirectionalStream stream, UrlResponseInfo info, ByteBuffer buffer, boolean endOfStream) {
            this.mWrappedCallback.onReadCompleted(stream, info, buffer, endOfStream);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onWriteCompleted(BidirectionalStream stream, UrlResponseInfo info, ByteBuffer buffer, boolean endOfStream) {
            this.mWrappedCallback.onWriteCompleted(stream, info, buffer, endOfStream);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onResponseTrailersReceived(BidirectionalStream stream, UrlResponseInfo info, HeaderBlock trailers) {
            this.mWrappedCallback.onResponseTrailersReceived(stream, info, trailers);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onSucceeded(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onSucceeded(stream, info);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onFailed(BidirectionalStream stream, UrlResponseInfo info, HttpException error) {
            this.mWrappedCallback.onFailed(stream, info, error);
        }

        @Override // android.net.http.BidirectionalStream.Callback
        public void onCanceled(BidirectionalStream stream, UrlResponseInfo info) {
            this.mWrappedCallback.onCanceled(stream, info);
        }
    }

    public static final class UploadDataProviderWrapper extends UploadDataProvider {
        private final UploadDataProvider mWrappedProvider;

        public UploadDataProviderWrapper(UploadDataProvider provider) {
            this.mWrappedProvider = provider;
        }

        @Override // android.net.http.UploadDataProvider
        public long getLength() throws IOException {
            return this.mWrappedProvider.getLength();
        }

        @Override // android.net.http.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            this.mWrappedProvider.read(uploadDataSink, byteBuffer);
        }

        @Override // android.net.http.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            this.mWrappedProvider.rewind(uploadDataSink);
        }

        @Override // android.net.http.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mWrappedProvider.close();
        }
    }

    public static final class RequestFinishedInfoListener extends RequestFinishedInfo.Listener {
        private final RequestFinishedInfo.Listener mWrappedListener;

        public RequestFinishedInfoListener(RequestFinishedInfo.Listener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.http.RequestFinishedInfo.Listener
        public void onRequestFinished(RequestFinishedInfo requestInfo) {
            this.mWrappedListener.onRequestFinished(requestInfo);
        }

        @Override // android.net.http.RequestFinishedInfo.Listener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }
    }

    public static final class NetworkQualityRttListenerWrapper extends NetworkQualityRttListener {
        private final NetworkQualityRttListener mWrappedListener;

        public NetworkQualityRttListenerWrapper(NetworkQualityRttListener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.http.NetworkQualityRttListener
        public void onRttObservation(int rttMs, Instant observationInstant, int source) {
            this.mWrappedListener.onRttObservation(rttMs, observationInstant, source);
        }

        @Override // android.net.http.NetworkQualityRttListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        public boolean equals(Object o) {
            if (o == null || !(o instanceof NetworkQualityRttListenerWrapper)) {
                return false;
            }
            return this.mWrappedListener.equals(((NetworkQualityRttListenerWrapper) o).mWrappedListener);
        }
    }

    public static final class NetworkQualityThroughputListenerWrapper extends NetworkQualityThroughputListener {
        private final NetworkQualityThroughputListener mWrappedListener;

        public NetworkQualityThroughputListenerWrapper(NetworkQualityThroughputListener listener) {
            super(listener.getExecutor());
            this.mWrappedListener = listener;
        }

        @Override // android.net.http.NetworkQualityThroughputListener
        public void onThroughputObservation(int throughputKbps, Instant observationInstant, int source) {
            this.mWrappedListener.onThroughputObservation(throughputKbps, observationInstant, source);
        }

        @Override // android.net.http.NetworkQualityThroughputListener
        public Executor getExecutor() {
            return this.mWrappedListener.getExecutor();
        }

        public int hashCode() {
            return this.mWrappedListener.hashCode();
        }

        public boolean equals(Object o) {
            if (o == null || !(o instanceof NetworkQualityThroughputListenerWrapper)) {
                return false;
            }
            return this.mWrappedListener.equals(((NetworkQualityThroughputListenerWrapper) o).mWrappedListener);
        }
    }
}
