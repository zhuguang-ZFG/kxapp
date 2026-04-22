package android.net.connectivity.org.chromium.net.impl;

import android.net.http.HttpException;
import android.net.http.RequestFinishedInfo;
import android.net.http.UrlResponseInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class RequestFinishedInfoImpl extends RequestFinishedInfo {
    private final Collection<Object> mAnnotations;
    private final HttpException mException;
    private final int mFinishedReason;
    private final RequestFinishedInfo.Metrics mMetrics;
    private final UrlResponseInfo mResponseInfo;
    private final String mUrl;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FinishedReason {
    }

    public RequestFinishedInfoImpl(String url, Collection<Object> annotations, RequestFinishedInfo.Metrics metrics, int finishedReason, UrlResponseInfo responseInfo, HttpException exception) {
        this.mUrl = url;
        this.mAnnotations = annotations;
        this.mMetrics = metrics;
        this.mFinishedReason = finishedReason;
        this.mResponseInfo = responseInfo;
        this.mException = exception;
    }

    @Override // android.net.http.RequestFinishedInfo
    public String getUrl() {
        return this.mUrl;
    }

    @Override // android.net.http.RequestFinishedInfo
    public Collection<Object> getAnnotations() {
        Collection<Object> collection = this.mAnnotations;
        if (collection == null) {
            return Collections.emptyList();
        }
        return collection;
    }

    @Override // android.net.http.RequestFinishedInfo
    public RequestFinishedInfo.Metrics getMetrics() {
        return this.mMetrics;
    }

    @Override // android.net.http.RequestFinishedInfo
    public int getFinishedReason() {
        return this.mFinishedReason;
    }

    @Override // android.net.http.RequestFinishedInfo
    public UrlResponseInfo getResponseInfo() {
        return this.mResponseInfo;
    }

    @Override // android.net.http.RequestFinishedInfo
    public HttpException getException() {
        return this.mException;
    }
}
