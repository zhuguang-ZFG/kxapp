package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.util.logging.Logger;
import k4.a0;
import k4.s;
import u4.d;
import u4.f;
import u4.i;
import u4.p;
import u4.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProgressTouchableResponseBody<T extends OSSRequest> extends a0 {
    private f mBufferedSource;
    private OSSProgressCallback mProgressListener;
    private final a0 mResponseBody;
    private T request;

    public ProgressTouchableResponseBody(a0 a0Var, ExecutionContext executionContext) {
        this.mResponseBody = a0Var;
        this.mProgressListener = executionContext.getProgressCallback();
        this.request = (T) executionContext.getRequest();
    }

    private x source(x xVar) {
        return new i(xVar) { // from class: com.alibaba.sdk.android.oss.network.ProgressTouchableResponseBody.1
            private long totalBytesRead = 0;

            @Override // u4.i, u4.x
            public long read(d dVar, long j5) {
                long j6 = super.read(dVar, j5);
                this.totalBytesRead += j6 != -1 ? j6 : 0L;
                if (ProgressTouchableResponseBody.this.mProgressListener != null && j6 != -1 && this.totalBytesRead != 0) {
                    ProgressTouchableResponseBody.this.mProgressListener.onProgress(ProgressTouchableResponseBody.this.request, this.totalBytesRead, ProgressTouchableResponseBody.this.mResponseBody.contentLength());
                }
                return j6;
            }
        };
    }

    @Override // k4.a0
    public long contentLength() {
        return this.mResponseBody.contentLength();
    }

    @Override // k4.a0
    public s contentType() {
        return this.mResponseBody.contentType();
    }

    @Override // k4.a0
    public f source() {
        if (this.mBufferedSource == null) {
            x xVarSource = source(this.mResponseBody.source());
            Logger logger = p.f5157a;
            this.mBufferedSource = new u4.s(xVarSource);
        }
        return this.mBufferedSource;
    }
}
