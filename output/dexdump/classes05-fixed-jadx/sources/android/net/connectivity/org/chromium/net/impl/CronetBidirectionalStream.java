package android.net.connectivity.org.chromium.net.impl;

import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.Log;
import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.net.connectivity.org.chromium.base.annotations.NativeClassQualifiedName;
import android.net.connectivity.org.chromium.net.impl.VersionSafeCallbacks;
import android.net.http.BidirectionalStream;
import android.net.http.CallbackException;
import android.net.http.ExperimentalBidirectionalStream;
import android.net.http.HeaderBlock;
import android.net.http.HttpException;
import android.net.http.RequestFinishedInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("cronet")
public class CronetBidirectionalStream extends ExperimentalBidirectionalStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final VersionSafeCallbacks.BidirectionalStreamCallback mCallback;
    private final boolean mDelayRequestHeadersUntilFirstFlush;
    private boolean mEndOfStreamWritten;
    private HttpException mException;
    private final Executor mExecutor;
    private final String mInitialMethod;
    private final int mInitialPriority;
    private final String mInitialUrl;
    private RequestFinishedInfo.Metrics mMetrics;
    private long mNativeStream;
    private final long mNetworkHandle;
    private Runnable mOnDestroyedCallbackForTesting;
    private OnReadCompletedRunnable mOnReadCompletedTask;
    private final Collection<Object> mRequestAnnotations;
    private final CronetUrlRequestContext mRequestContext;
    private final HeaderBlock mRequestHeaderBlock;
    private final String[] mRequestHeaders;
    private boolean mRequestHeadersSent;
    private UrlResponseInfoImpl mResponseInfo;
    private final int mTrafficStatsTag;
    private final boolean mTrafficStatsTagSet;
    private final int mTrafficStatsUid;
    private final boolean mTrafficStatsUidSet;
    private final Object mNativeStreamLock = new Object();
    private int mReadState = 0;
    private int mWriteState = 0;
    private LinkedList<ByteBuffer> mPendingData = new LinkedList<>();
    private LinkedList<ByteBuffer> mFlushData = new LinkedList<>();

    interface Natives {
        long createBidirectionalStream(CronetBidirectionalStream cronetBidirectionalStream, long j, boolean z, boolean z2, int i, boolean z3, int i2, long j2);

        @NativeClassQualifiedName("CronetBidirectionalStreamAdapter")
        void destroy(long j, CronetBidirectionalStream cronetBidirectionalStream, boolean z);

        @NativeClassQualifiedName("CronetBidirectionalStreamAdapter")
        boolean readData(long j, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer byteBuffer, int i, int i2);

        @NativeClassQualifiedName("CronetBidirectionalStreamAdapter")
        void sendRequestHeaders(long j, CronetBidirectionalStream cronetBidirectionalStream);

        @NativeClassQualifiedName("CronetBidirectionalStreamAdapter")
        int start(long j, CronetBidirectionalStream cronetBidirectionalStream, String str, int i, String str2, String[] strArr, boolean z);

        @NativeClassQualifiedName("CronetBidirectionalStreamAdapter")
        boolean writevData(long j, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z);
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
        public static final int CANCELED = 5;
        public static final int ERROR = 6;
        public static final int NOT_STARTED = 0;
        public static final int READING = 3;
        public static final int READING_DONE = 4;
        public static final int STARTED = 1;
        public static final int SUCCESS = 7;
        public static final int WAITING_FOR_FLUSH = 8;
        public static final int WAITING_FOR_READ = 2;
        public static final int WRITING = 9;
        public static final int WRITING_DONE = 10;
    }

    private final class OnReadCompletedRunnable implements Runnable {
        ByteBuffer mByteBuffer;
        boolean mEndOfStream;

        private OnReadCompletedRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ByteBuffer buffer = this.mByteBuffer;
                this.mByteBuffer = null;
                boolean maybeOnSucceeded = false;
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    if (this.mEndOfStream) {
                        CronetBidirectionalStream.this.mReadState = 4;
                        maybeOnSucceeded = CronetBidirectionalStream.this.mWriteState == 10;
                    } else {
                        CronetBidirectionalStream.this.mReadState = 2;
                    }
                    VersionSafeCallbacks.BidirectionalStreamCallback bidirectionalStreamCallback = CronetBidirectionalStream.this.mCallback;
                    CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                    bidirectionalStreamCallback.onReadCompleted(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo, buffer, this.mEndOfStream);
                    if (maybeOnSucceeded) {
                        CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                    }
                }
            } catch (Exception e) {
                CronetBidirectionalStream.this.onCallbackException(e);
            }
        }
    }

    private final class OnWriteCompletedRunnable implements Runnable {
        private ByteBuffer mByteBuffer;
        private final boolean mEndOfStream;

        OnWriteCompletedRunnable(ByteBuffer buffer, boolean endOfStream) {
            this.mByteBuffer = buffer;
            this.mEndOfStream = endOfStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ByteBuffer buffer = this.mByteBuffer;
                this.mByteBuffer = null;
                boolean maybeOnSucceeded = false;
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    if (this.mEndOfStream) {
                        CronetBidirectionalStream.this.mWriteState = 10;
                        maybeOnSucceeded = CronetBidirectionalStream.this.mReadState == 4;
                    }
                    VersionSafeCallbacks.BidirectionalStreamCallback bidirectionalStreamCallback = CronetBidirectionalStream.this.mCallback;
                    CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                    bidirectionalStreamCallback.onWriteCompleted(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo, buffer, this.mEndOfStream);
                    if (maybeOnSucceeded) {
                        CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                    }
                }
            } catch (Exception e) {
                CronetBidirectionalStream.this.onCallbackException(e);
            }
        }
    }

    CronetBidirectionalStream(CronetUrlRequestContext requestContext, String url, int priority, BidirectionalStream.Callback callback, Executor executor, String httpMethod, List<Map.Entry<String, String>> requestHeaders, boolean delayRequestHeadersUntilNextFlush, Collection<Object> requestAnnotations, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        this.mRequestContext = requestContext;
        this.mInitialUrl = url;
        this.mInitialPriority = convertStreamPriority(priority);
        this.mCallback = new VersionSafeCallbacks.BidirectionalStreamCallback(callback);
        this.mExecutor = executor;
        this.mInitialMethod = httpMethod;
        this.mRequestHeaders = stringsFromHeaderList(requestHeaders);
        this.mRequestHeaderBlock = new HeaderBlockImpl(requestHeaders);
        this.mDelayRequestHeadersUntilFirstFlush = delayRequestHeadersUntilNextFlush;
        this.mRequestAnnotations = requestAnnotations;
        this.mTrafficStatsTagSet = trafficStatsTagSet;
        this.mTrafficStatsTag = trafficStatsTag;
        this.mTrafficStatsUidSet = trafficStatsUidSet;
        this.mTrafficStatsUid = trafficStatsUid;
        this.mNetworkHandle = networkHandle;
    }

    @Override // android.net.http.BidirectionalStream
    public String getHttpMethod() {
        return this.mInitialMethod;
    }

    @Override // android.net.http.BidirectionalStream
    public boolean hasTrafficStatsTag() {
        return this.mTrafficStatsTagSet;
    }

    @Override // android.net.http.BidirectionalStream
    public int getTrafficStatsTag() {
        if (!hasTrafficStatsTag()) {
            throw new IllegalStateException("TrafficStatsTag is not set");
        }
        return this.mTrafficStatsTag;
    }

    @Override // android.net.http.BidirectionalStream
    public boolean hasTrafficStatsUid() {
        return this.mTrafficStatsUidSet;
    }

    @Override // android.net.http.BidirectionalStream
    public int getTrafficStatsUid() {
        if (!hasTrafficStatsUid()) {
            throw new IllegalStateException("TrafficStatsUid is not set");
        }
        return this.mTrafficStatsUid;
    }

    @Override // android.net.http.BidirectionalStream
    public HeaderBlock getHeaders() {
        return this.mRequestHeaderBlock;
    }

    @Override // android.net.http.BidirectionalStream
    public int getPriority() {
        switch (this.mInitialPriority) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            default:
                throw new IllegalStateException("Invalid stream priority: " + this.mInitialPriority);
        }
    }

    @Override // android.net.http.BidirectionalStream
    public boolean isDelayRequestHeadersUntilFirstFlushEnabled() {
        return this.mDelayRequestHeadersUntilFirstFlush;
    }

    @Override // android.net.http.BidirectionalStream
    public void start() {
        synchronized (this.mNativeStreamLock) {
            if (this.mReadState != 0) {
                throw new IllegalStateException("Stream is already started.");
            }
            try {
                this.mNativeStream = CronetBidirectionalStreamJni.get().createBidirectionalStream(this, this.mRequestContext.getUrlRequestContextAdapter(), !this.mDelayRequestHeadersUntilFirstFlush, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mNetworkHandle);
                this.mRequestContext.onRequestStarted();
                Natives natives = CronetBidirectionalStreamJni.get();
                long j = this.mNativeStream;
                String str = this.mInitialUrl;
                int i = this.mInitialPriority;
                String str2 = this.mInitialMethod;
                int startResult = natives.start(j, this, str, i, str2, this.mRequestHeaders, !doesMethodAllowWriteData(str2));
                if (startResult == -1) {
                    throw new IllegalArgumentException("Invalid http method " + this.mInitialMethod);
                }
                if (startResult > 0) {
                    int headerPos = startResult - 1;
                    throw new IllegalArgumentException("Invalid header " + this.mRequestHeaders[headerPos] + "=" + this.mRequestHeaders[headerPos + 1]);
                }
                this.mWriteState = 1;
                this.mReadState = 1;
            } catch (RuntimeException e) {
                destroyNativeStreamLocked(false);
                throw e;
            }
        }
    }

    @Override // android.net.http.BidirectionalStream
    public void read(ByteBuffer buffer) {
        synchronized (this.mNativeStreamLock) {
            Preconditions.checkHasRemaining(buffer);
            Preconditions.checkDirect(buffer);
            if (this.mReadState != 2) {
                throw new IllegalStateException("Unexpected read attempt.");
            }
            if (isDoneLocked()) {
                return;
            }
            if (this.mOnReadCompletedTask == null) {
                this.mOnReadCompletedTask = new OnReadCompletedRunnable();
            }
            this.mReadState = 3;
            if (!CronetBidirectionalStreamJni.get().readData(this.mNativeStream, this, buffer, buffer.position(), buffer.limit())) {
                this.mReadState = 2;
                throw new IllegalArgumentException("Unable to call native read");
            }
        }
    }

    @Override // android.net.http.BidirectionalStream
    public void write(ByteBuffer buffer, boolean endOfStream) {
        synchronized (this.mNativeStreamLock) {
            Preconditions.checkDirect(buffer);
            if (!buffer.hasRemaining() && !endOfStream) {
                throw new IllegalArgumentException("Empty buffer before end of stream.");
            }
            if (this.mEndOfStreamWritten) {
                throw new IllegalArgumentException("Write after writing end of stream.");
            }
            if (isDoneLocked()) {
                return;
            }
            this.mPendingData.add(buffer);
            if (endOfStream) {
                this.mEndOfStreamWritten = true;
            }
        }
    }

    @Override // android.net.http.BidirectionalStream
    public void flush() {
        int i;
        synchronized (this.mNativeStreamLock) {
            if (!isDoneLocked() && ((i = this.mWriteState) == 8 || i == 9)) {
                if (this.mPendingData.isEmpty() && this.mFlushData.isEmpty()) {
                    if (!this.mRequestHeadersSent) {
                        this.mRequestHeadersSent = true;
                        CronetBidirectionalStreamJni.get().sendRequestHeaders(this.mNativeStream, this);
                        if (!doesMethodAllowWriteData(this.mInitialMethod)) {
                            this.mWriteState = 10;
                        }
                    }
                    return;
                }
                if (!this.mPendingData.isEmpty()) {
                    this.mFlushData.addAll(this.mPendingData);
                    this.mPendingData.clear();
                }
                if (this.mWriteState == 9) {
                    return;
                }
                sendFlushDataLocked();
            }
        }
    }

    private void sendFlushDataLocked() {
        int size = this.mFlushData.size();
        ByteBuffer[] buffers = new ByteBuffer[size];
        int[] positions = new int[size];
        int[] limits = new int[size];
        for (int i = 0; i < size; i++) {
            ByteBuffer buffer = this.mFlushData.poll();
            buffers[i] = buffer;
            positions[i] = buffer.position();
            limits[i] = buffer.limit();
        }
        this.mWriteState = 9;
        this.mRequestHeadersSent = true;
        if (!CronetBidirectionalStreamJni.get().writevData(this.mNativeStream, this, buffers, positions, limits, this.mEndOfStreamWritten && this.mPendingData.isEmpty())) {
            this.mWriteState = 8;
            throw new IllegalArgumentException("Unable to call native writev.");
        }
    }

    public List<ByteBuffer> getPendingDataForTesting() {
        List<ByteBuffer> pendingData;
        synchronized (this.mNativeStreamLock) {
            pendingData = new LinkedList<>();
            for (ByteBuffer buffer : this.mPendingData) {
                pendingData.add(buffer.asReadOnlyBuffer());
            }
        }
        return pendingData;
    }

    public List<ByteBuffer> getFlushDataForTesting() {
        List<ByteBuffer> flushData;
        synchronized (this.mNativeStreamLock) {
            flushData = new LinkedList<>();
            for (ByteBuffer buffer : this.mFlushData) {
                flushData.add(buffer.asReadOnlyBuffer());
            }
        }
        return flushData;
    }

    @Override // android.net.http.BidirectionalStream
    public void cancel() {
        synchronized (this.mNativeStreamLock) {
            if (!isDoneLocked() && this.mReadState != 0) {
                this.mWriteState = 5;
                this.mReadState = 5;
                destroyNativeStreamLocked(true);
            }
        }
    }

    @Override // android.net.http.BidirectionalStream
    public boolean isDone() {
        boolean zIsDoneLocked;
        synchronized (this.mNativeStreamLock) {
            zIsDoneLocked = isDoneLocked();
        }
        return zIsDoneLocked;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDoneLocked() {
        return this.mReadState != 0 && this.mNativeStream == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeOnSucceededOnExecutor() {
        synchronized (this.mNativeStreamLock) {
            if (isDoneLocked()) {
                return;
            }
            if (this.mWriteState == 10 && this.mReadState == 4) {
                this.mWriteState = 7;
                this.mReadState = 7;
                destroyNativeStreamLocked(false);
                try {
                    this.mCallback.onSucceeded(this, this.mResponseInfo);
                } catch (Exception e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onSucceeded method", (Throwable) e);
                }
            }
        }
    }

    private void onStreamReady(final boolean requestHeadersSent) {
        postTaskToExecutor(new Runnable() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    CronetBidirectionalStream.this.mRequestHeadersSent = requestHeadersSent;
                    CronetBidirectionalStream.this.mReadState = 2;
                    if (!CronetBidirectionalStream.doesMethodAllowWriteData(CronetBidirectionalStream.this.mInitialMethod) && CronetBidirectionalStream.this.mRequestHeadersSent) {
                        CronetBidirectionalStream.this.mWriteState = 10;
                    } else {
                        CronetBidirectionalStream.this.mWriteState = 8;
                    }
                    try {
                        CronetBidirectionalStream.this.mCallback.onStreamReady(CronetBidirectionalStream.this);
                    } catch (Exception e) {
                        CronetBidirectionalStream.this.onCallbackException(e);
                    }
                }
            }
        });
    }

    private void onResponseHeadersReceived(int httpStatusCode, String negotiatedProtocol, String[] headers, long receivedByteCount) {
        try {
            this.mResponseInfo = prepareResponseInfoOnNetworkThread(httpStatusCode, negotiatedProtocol, headers, receivedByteCount);
            postTaskToExecutor(new Runnable() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                        if (CronetBidirectionalStream.this.isDoneLocked()) {
                            return;
                        }
                        CronetBidirectionalStream.this.mReadState = 2;
                        try {
                            VersionSafeCallbacks.BidirectionalStreamCallback bidirectionalStreamCallback = CronetBidirectionalStream.this.mCallback;
                            CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                            bidirectionalStreamCallback.onResponseHeadersReceived(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo);
                        } catch (Exception e) {
                            CronetBidirectionalStream.this.onCallbackException(e);
                        }
                    }
                }
            });
        } catch (Exception e) {
            failWithException(new CronetExceptionImpl("Cannot prepare ResponseInfo", null));
        }
    }

    private void onReadCompleted(ByteBuffer byteBuffer, int bytesRead, int initialPosition, int initialLimit, long receivedByteCount) {
        this.mResponseInfo.setReceivedByteCount(receivedByteCount);
        if (byteBuffer.position() != initialPosition || byteBuffer.limit() != initialLimit) {
            failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
            return;
        }
        if (bytesRead < 0 || initialPosition + bytesRead > initialLimit) {
            failWithException(new CronetExceptionImpl("Invalid number of bytes read", null));
            return;
        }
        byteBuffer.position(initialPosition + bytesRead);
        this.mOnReadCompletedTask.mByteBuffer = byteBuffer;
        this.mOnReadCompletedTask.mEndOfStream = bytesRead == 0;
        postTaskToExecutor(this.mOnReadCompletedTask);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onWritevCompleted(java.nio.ByteBuffer[] r6, int[] r7, int[] r8, boolean r9) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.mNativeStreamLock
            monitor-enter(r0)
            boolean r1 = r5.isDoneLocked()     // Catch: java.lang.Throwable -> L5c
            if (r1 == 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            return
        Ld:
            r1 = 8
            r5.mWriteState = r1     // Catch: java.lang.Throwable -> L5c
            java.util.LinkedList<java.nio.ByteBuffer> r1 = r5.mFlushData     // Catch: java.lang.Throwable -> L5c
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5c
            if (r1 != 0) goto L1c
            r5.sendFlushDataLocked()     // Catch: java.lang.Throwable -> L5c
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            r0 = 0
        L1e:
            int r1 = r6.length
            if (r0 >= r1) goto L5b
            r1 = r6[r0]
            int r2 = r1.position()
            r3 = r7[r0]
            if (r2 != r3) goto L4f
            int r2 = r1.limit()
            r3 = r8[r0]
            if (r2 == r3) goto L34
            goto L4f
        L34:
            int r2 = r1.limit()
            r1.position(r2)
            android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream$OnWriteCompletedRunnable r2 = new android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream$OnWriteCompletedRunnable
            if (r9 == 0) goto L45
            int r3 = r6.length
            r4 = 1
            int r3 = r3 - r4
            if (r0 != r3) goto L45
            goto L46
        L45:
            r4 = 0
        L46:
            r2.<init>(r1, r4)
            r5.postTaskToExecutor(r2)
            int r0 = r0 + 1
            goto L1e
        L4f:
            android.net.connectivity.org.chromium.net.impl.CronetExceptionImpl r2 = new android.net.connectivity.org.chromium.net.impl.CronetExceptionImpl
            java.lang.String r3 = "ByteBuffer modified externally during write"
            r4 = 0
            r2.<init>(r3, r4)
            r5.failWithException(r2)
            return
        L5b:
            return
        L5c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.onWritevCompleted(java.nio.ByteBuffer[], int[], int[], boolean):void");
    }

    private void onResponseTrailersReceived(String[] trailers) {
        final HeaderBlock trailersBlock = new HeaderBlockImpl(headersListFromStrings(trailers));
        postTaskToExecutor(new Runnable() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    try {
                        VersionSafeCallbacks.BidirectionalStreamCallback bidirectionalStreamCallback = CronetBidirectionalStream.this.mCallback;
                        CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                        bidirectionalStreamCallback.onResponseTrailersReceived(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo, trailersBlock);
                    } catch (Exception e) {
                        CronetBidirectionalStream.this.onCallbackException(e);
                    }
                }
            }
        });
    }

    private void onError(int errorCode, int nativeError, int nativeQuicError, String errorString, long receivedByteCount) {
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            urlResponseInfoImpl.setReceivedByteCount(receivedByteCount);
        }
        if (errorCode == 10 || errorCode == 3) {
            failWithException(new QuicExceptionImpl("Exception in BidirectionalStream: " + errorString, errorCode, nativeError, nativeQuicError));
        } else {
            failWithException(new BidirectionalStreamNetworkException("Exception in BidirectionalStream: " + errorString, errorCode, nativeError));
        }
    }

    private void onCanceled() {
        postTaskToExecutor(new Runnable() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    VersionSafeCallbacks.BidirectionalStreamCallback bidirectionalStreamCallback = CronetBidirectionalStream.this.mCallback;
                    CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                    bidirectionalStreamCallback.onCanceled(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo);
                } catch (Exception e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onCanceled method", (Throwable) e);
                }
            }
        });
    }

    private void onMetricsCollected(long requestStartMs, long dnsStartMs, long dnsEndMs, long connectStartMs, long connectEndMs, long sslStartMs, long sslEndMs, long sendingStartMs, long sendingEndMs, long pushStartMs, long pushEndMs, long responseStartMs, long requestEndMs, boolean socketReused, long sentByteCount, long receivedByteCount) {
        int finishedReason;
        synchronized (this.mNativeStreamLock) {
            if (this.mMetrics != null) {
                throw new IllegalStateException("Metrics collection should only happen once.");
            }
            CronetMetrics cronetMetrics = new CronetMetrics(requestStartMs, dnsStartMs, dnsEndMs, connectStartMs, connectEndMs, sslStartMs, sslEndMs, sendingStartMs, sendingEndMs, pushStartMs, pushEndMs, responseStartMs, requestEndMs, socketReused, sentByteCount, receivedByteCount);
            this.mMetrics = cronetMetrics;
            int i = this.mReadState;
            if (i == 7) {
                finishedReason = 0;
            } else if (i == 5) {
                finishedReason = 2;
            } else {
                finishedReason = 1;
            }
            RequestFinishedInfo requestFinishedInfo = new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, cronetMetrics, finishedReason, this.mResponseInfo, this.mException);
            this.mRequestContext.reportRequestFinished(requestFinishedInfo);
        }
    }

    public void setOnDestroyedCallbackForTesting(Runnable onDestroyedCallbackForTesting) {
        this.mOnDestroyedCallbackForTesting = onDestroyedCallbackForTesting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean doesMethodAllowWriteData(String methodName) {
        return (methodName.equals("GET") || methodName.equals("HEAD")) ? false : true;
    }

    private static ArrayList<Map.Entry<String, String>> headersListFromStrings(String[] headers) {
        ArrayList<Map.Entry<String, String>> headersList = new ArrayList<>(headers.length / 2);
        for (int i = 0; i < headers.length; i += 2) {
            headersList.add(new AbstractMap.SimpleImmutableEntry(headers[i], headers[i + 1]));
        }
        return headersList;
    }

    private static String[] stringsFromHeaderList(List<Map.Entry<String, String>> headersList) {
        String[] headersArray = new String[headersList.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> requestHeader : headersList) {
            int i2 = i + 1;
            headersArray[i] = requestHeader.getKey();
            i = i2 + 1;
            headersArray[i2] = requestHeader.getValue();
        }
        return headersArray;
    }

    private static int convertStreamPriority(int priority) {
        switch (priority) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            default:
                throw new IllegalArgumentException("Invalid stream priority.");
        }
    }

    private void postTaskToExecutor(Runnable task) {
        try {
            this.mExecutor.execute(task);
        } catch (RejectedExecutionException failException) {
            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", (Throwable) failException);
            synchronized (this.mNativeStreamLock) {
                this.mWriteState = 6;
                this.mReadState = 6;
                destroyNativeStreamLocked(false);
            }
        }
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int httpStatusCode, String negotiatedProtocol, String[] headers, long receivedByteCount) {
        UrlResponseInfoImpl responseInfo = new UrlResponseInfoImpl(Arrays.asList(this.mInitialUrl), httpStatusCode, ProxyInfo.LOCAL_EXCL_LIST, headersListFromStrings(headers), false, negotiatedProtocol, null, receivedByteCount);
        return responseInfo;
    }

    private void destroyNativeStreamLocked(boolean sendOnCanceled) {
        Log.i(CronetUrlRequestContext.LOG_TAG, "destroyNativeStreamLocked " + toString());
        if (this.mNativeStream == 0) {
            return;
        }
        CronetBidirectionalStreamJni.get().destroy(this.mNativeStream, this, sendOnCanceled);
        this.mRequestContext.onRequestDestroyed();
        this.mNativeStream = 0L;
        Runnable runnable = this.mOnDestroyedCallbackForTesting;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failWithExceptionOnExecutor(HttpException e) {
        this.mException = e;
        synchronized (this.mNativeStreamLock) {
            if (isDoneLocked()) {
                return;
            }
            this.mWriteState = 6;
            this.mReadState = 6;
            destroyNativeStreamLocked(false);
            try {
                this.mCallback.onFailed(this, this.mResponseInfo, e);
            } catch (Exception failException) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception notifying of failed request", (Throwable) failException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCallbackException(Exception e) {
        CallbackException streamError = new CallbackExceptionImpl("CalledByNative method has thrown an exception", e);
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in CalledByNative method", (Throwable) e);
        failWithExceptionOnExecutor(streamError);
    }

    private void failWithException(final HttpException exception) {
        postTaskToExecutor(new Runnable() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.5
            @Override // java.lang.Runnable
            public void run() {
                CronetBidirectionalStream.this.failWithExceptionOnExecutor(exception);
            }
        });
    }
}
