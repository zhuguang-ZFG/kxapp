package android.net.connectivity.org.chromium.net.impl;

import android.net.http.RequestFinishedInfo;
import java.time.Instant;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class CronetMetrics extends RequestFinishedInfo.Metrics {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long mConnectEndMs;
    private final long mConnectStartMs;
    private final long mDnsEndMs;
    private final long mDnsStartMs;
    private final long mPushEndMs;
    private final long mPushStartMs;
    private final Long mReceivedByteCount;
    private final long mRequestEndMs;
    private final long mRequestStartMs;
    private final long mResponseStartMs;
    private final long mSendingEndMs;
    private final long mSendingStartMs;
    private final Long mSentByteCount;
    private final boolean mSocketReused;
    private final long mSslEndMs;
    private final long mSslStartMs;

    private static Instant toInstant(long timestamp) {
        if (timestamp != -1) {
            return Instant.ofEpochMilli(timestamp);
        }
        return null;
    }

    private static boolean checkOrder(long start, long end) {
        return (end >= start && start != -1) || end == -1;
    }

    public CronetMetrics(long requestStartMs, long dnsStartMs, long dnsEndMs, long connectStartMs, long connectEndMs, long sslStartMs, long sslEndMs, long sendingStartMs, long sendingEndMs, long pushStartMs, long pushEndMs, long responseStartMs, long requestEndMs, boolean socketReused, long sentByteCount, long receivedByteCount) {
        this.mRequestStartMs = requestStartMs;
        this.mDnsStartMs = dnsStartMs;
        this.mDnsEndMs = dnsEndMs;
        this.mConnectStartMs = connectStartMs;
        this.mConnectEndMs = connectEndMs;
        this.mSslStartMs = sslStartMs;
        this.mSslEndMs = sslEndMs;
        this.mSendingStartMs = sendingStartMs;
        this.mSendingEndMs = sendingEndMs;
        this.mPushStartMs = pushStartMs;
        this.mPushEndMs = pushEndMs;
        this.mResponseStartMs = responseStartMs;
        this.mRequestEndMs = requestEndMs;
        this.mSocketReused = socketReused;
        this.mSentByteCount = Long.valueOf(sentByteCount);
        this.mReceivedByteCount = Long.valueOf(receivedByteCount);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getRequestStart() {
        return toInstant(this.mRequestStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getDnsStart() {
        return toInstant(this.mDnsStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getDnsEnd() {
        return toInstant(this.mDnsEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getConnectStart() {
        return toInstant(this.mConnectStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getConnectEnd() {
        return toInstant(this.mConnectEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getSslStart() {
        return toInstant(this.mSslStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getSslEnd() {
        return toInstant(this.mSslEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getSendingStart() {
        return toInstant(this.mSendingStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getSendingEnd() {
        return toInstant(this.mSendingEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getPushStart() {
        return toInstant(this.mPushStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getPushEnd() {
        return toInstant(this.mPushEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getResponseStart() {
        return toInstant(this.mResponseStartMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Instant getRequestEnd() {
        return toInstant(this.mRequestEndMs);
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public boolean getSocketReused() {
        return this.mSocketReused;
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Long getSentByteCount() {
        return this.mSentByteCount;
    }

    @Override // android.net.http.RequestFinishedInfo.Metrics
    public Long getReceivedByteCount() {
        return this.mReceivedByteCount;
    }
}
