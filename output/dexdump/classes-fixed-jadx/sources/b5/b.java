package b5;

import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends Writer implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f1924a;

    public b() {
        this.f1924a = new StringBuilder();
    }

    public b(int i5) {
        this.f1924a = new StringBuilder(4);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c6) {
        this.f1924a.append(c6);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        this.f1924a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i5, int i6) {
        this.f1924a.append(charSequence, i5, i6);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(char c6) {
        this.f1924a.append(c6);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    public final String toString() {
        return this.f1924a.toString();
    }

    @Override // java.io.Writer
    public final void write(String str) {
        if (str != null) {
            this.f1924a.append(str);
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i5, int i6) {
        if (cArr != null) {
            this.f1924a.append(cArr, i5, i6);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        this.f1924a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i5, int i6) {
        this.f1924a.append(charSequence, i5, i6);
        return this;
    }
}
