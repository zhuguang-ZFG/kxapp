package com.kvenjoy.kdraw.gcode;

import cz.msebera.android.httpclient.entity.f;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProgressHttpEntityWrapper extends f {
    private final ProgressCallback progressCallback;

    public interface ProgressCallback {
        void progress(float f, float f5);
    }

    public static class ProgressFilterOutputStream extends FilterOutputStream {
        private long count;
        private long lastTime;
        private final ProgressCallback progressCallback;
        private float speed;
        private final long totalBytes;
        private long transferred;

        public ProgressFilterOutputStream(OutputStream outputStream, ProgressCallback progressCallback, long j5) {
            super(outputStream);
            this.progressCallback = progressCallback;
            this.transferred = 0L;
            this.totalBytes = j5;
        }

        private float getCurrentProgress() {
            return this.transferred / this.totalBytes;
        }

        private void updateSpeed() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j5 = jCurrentTimeMillis - this.lastTime;
            if (j5 >= 1000) {
                this.lastTime = jCurrentTimeMillis;
                this.speed = (this.count / 1024.0f) / (j5 / 1000.0f);
                this.speed = Math.round(r0);
                this.count = 0L;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i5) throws IOException {
            ((FilterOutputStream) this).out.write(i5);
            this.transferred++;
            this.count++;
            updateSpeed();
            this.progressCallback.progress(getCurrentProgress(), this.speed);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i5, int i6) throws IOException {
            ((FilterOutputStream) this).out.write(bArr, i5, i6);
            long j5 = i6;
            this.transferred += j5;
            this.count += j5;
            updateSpeed();
            this.progressCallback.progress(getCurrentProgress(), this.speed);
        }
    }

    public ProgressHttpEntityWrapper(j jVar, ProgressCallback progressCallback) {
        super(jVar);
        this.progressCallback = progressCallback;
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public void writeTo(OutputStream outputStream) {
        j jVar = this.wrappedEntity;
        if (!(outputStream instanceof ProgressFilterOutputStream)) {
            outputStream = new ProgressFilterOutputStream(outputStream, this.progressCallback, getContentLength());
        }
        jVar.writeTo(outputStream);
    }
}
