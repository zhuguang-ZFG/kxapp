package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;
import k4.s;
import k4.y;
import u4.e;
import u4.n;
import u4.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProgressTouchableRequestBody<T extends OSSRequest> extends y {
    private static final int SEGMENT_SIZE = 2048;
    private OSSProgressCallback callback;
    private long contentLength;
    private String contentType;
    private InputStream inputStream;
    private T request;

    public ProgressTouchableRequestBody(InputStream inputStream, long j5, String str, ExecutionContext executionContext) {
        this.inputStream = inputStream;
        this.contentType = str;
        this.contentLength = j5;
        this.callback = executionContext.getProgressCallback();
        this.request = (T) executionContext.getRequest();
    }

    @Override // k4.y
    public long contentLength() {
        return this.contentLength;
    }

    @Override // k4.y
    public s contentType() {
        return s.b(this.contentType);
    }

    @Override // k4.y
    public void writeTo(e eVar) throws IOException {
        InputStream inputStream = this.inputStream;
        Logger logger = p.f5157a;
        u4.y yVar = new u4.y();
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        n nVar = new n(inputStream, yVar);
        long j5 = 0;
        while (true) {
            long j6 = this.contentLength;
            if (j5 >= j6) {
                break;
            }
            long j7 = nVar.read(eVar.c(), Math.min(j6 - j5, 2048L));
            if (j7 == -1) {
                break;
            }
            j5 += j7;
            eVar.flush();
            OSSProgressCallback oSSProgressCallback = this.callback;
            if (oSSProgressCallback != null && j5 != 0) {
                oSSProgressCallback.onProgress(this.request, j5, this.contentLength);
            }
        }
        nVar.close();
    }
}
