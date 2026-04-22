package com.kvenjoy.kdraw.net;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import k4.p;
import k4.s;
import k4.t;
import k4.y;
import u4.d;
import u4.e;
import u4.g;
import u4.h;
import u4.r;
import u4.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProgressMultipartRequestBody extends y {
    private e bufferedSink;
    private long bytesWritten;
    private final long contentLength;
    private final ProgressListener listener;
    private final t requestBody;

    public static final class Builder {
        private final g boundary;
        private final List<t.a> parts;
        private ProgressListener progressListener;
        private s type;

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public Builder(String str) {
            this.type = t.f3688e;
            this.parts = new ArrayList();
            this.boundary = g.d(str);
        }

        public Builder addFormDataPart(String str, String str2) {
            return addPart(t.a.b(str, null, y.create((s) null, str2)));
        }

        public Builder addFormDataPart(String str, String str2, y yVar) {
            return addPart(t.a.b(str, str2, yVar));
        }

        public Builder addPart(p pVar, y yVar) {
            return addPart(t.a.a(pVar, yVar));
        }

        public Builder addPart(t.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("part == null");
            }
            this.parts.add(aVar);
            return this;
        }

        public Builder addPart(y yVar) {
            return addPart(t.a.a(null, yVar));
        }

        public Builder addProgressListener(ProgressListener progressListener) {
            this.progressListener = progressListener;
            return this;
        }

        public Builder setType(s sVar) {
            if (sVar == null) {
                throw new NullPointerException("type == null");
            }
            if (sVar.f3686b.equals("multipart")) {
                this.type = sVar;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + sVar);
        }

        public ProgressMultipartRequestBody build() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            if (this.progressListener == null) {
                throw new IllegalStateException("progress listener null");
            }
            String string = UUID.randomUUID().toString();
            s sVar = t.f3688e;
            ArrayList arrayList = new ArrayList();
            g gVarD = g.d(string);
            s sVar2 = this.type;
            if (sVar2 == null) {
                throw new NullPointerException("type == null");
            }
            if (!sVar2.f3686b.equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + sVar2);
            }
            for (t.a aVar : this.parts) {
                if (aVar == null) {
                    throw new NullPointerException("part == null");
                }
                arrayList.add(aVar);
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new ProgressMultipartRequestBody(new t(gVarD, sVar2, arrayList), this.progressListener);
        }
    }

    public class ProgressBufferSink extends h {
        public ProgressBufferSink(w wVar) {
            super(wVar);
        }

        @Override // u4.h, u4.w
        public void write(d dVar, long j5) {
            super.write(dVar, j5);
            ProgressMultipartRequestBody.access$014(ProgressMultipartRequestBody.this, j5);
            ProgressMultipartRequestBody.this.listener.onProgress(ProgressMultipartRequestBody.this.bytesWritten, ProgressMultipartRequestBody.this.contentLength);
        }
    }

    public interface ProgressListener {
        void onProgress(long j5, long j6);
    }

    public ProgressMultipartRequestBody(t tVar, ProgressListener progressListener) {
        this.requestBody = tVar;
        this.listener = progressListener;
        this.contentLength = tVar.contentLength();
    }

    public static /* synthetic */ long access$014(ProgressMultipartRequestBody progressMultipartRequestBody, long j5) {
        long j6 = progressMultipartRequestBody.bytesWritten + j5;
        progressMultipartRequestBody.bytesWritten = j6;
        return j6;
    }

    @Override // k4.y
    public long contentLength() {
        return this.contentLength;
    }

    @Override // k4.y
    public s contentType() {
        return this.requestBody.f3693b;
    }

    @Override // k4.y
    public void writeTo(e eVar) {
        if (this.bufferedSink == null) {
            ProgressBufferSink progressBufferSink = new ProgressBufferSink(eVar);
            Logger logger = u4.p.f5157a;
            this.bufferedSink = new r(progressBufferSink);
        }
        this.requestBody.b(this.bufferedSink, false);
        this.bufferedSink.flush();
    }
}
