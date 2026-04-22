package c3;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1976h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1977a = OSSConstants.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1978c = OSSConstants.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Charset f1979d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CodingErrorAction f1980e = null;
    public final CodingErrorAction f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f1981g = null;

    public final Object clone() {
        return (a) super.clone();
    }

    public final String toString() {
        return "[bufferSize=" + this.f1977a + ", fragmentSizeHint=" + this.f1978c + ", charset=" + this.f1979d + ", malformedInputAction=" + this.f1980e + ", unmappableInputAction=" + this.f + ", messageConstraints=" + this.f1981g + "]";
    }
}
