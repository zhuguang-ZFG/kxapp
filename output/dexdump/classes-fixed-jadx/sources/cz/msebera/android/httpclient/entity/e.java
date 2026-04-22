package cz.msebera.android.httpclient.entity;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Locale;
import t2.j;
import t2.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f2847e;
    public static final e f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2848a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Charset f2849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x[] f2850d;

    static {
        Charset charset = t2.c.f4954c;
        a("application/atom+xml", charset);
        f2847e = a("application/x-www-form-urlencoded", charset);
        a("application/json", t2.c.f4952a);
        a(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE, null);
        a("application/svg+xml", charset);
        a("application/xhtml+xml", charset);
        a("application/xml", charset);
        f = a("multipart/form-data", charset);
        a("text/html", charset);
        a("text/plain", charset);
        a("text/xml", charset);
        a("*/*", null);
    }

    public e(String str, Charset charset) {
        this.f2848a = str;
        this.f2849c = charset;
        this.f2850d = null;
    }

    public e(String str, Charset charset, x[] xVarArr) {
        this.f2848a = str;
        this.f2849c = charset;
        this.f2850d = xVarArr;
    }

    public static e a(String str, Charset charset) {
        c.a.U(str, "MIME type");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        c.a.n("MIME type may not contain reserved characters", d(lowerCase));
        return new e(lowerCase, charset);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r7.length <= 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        return new cz.msebera.android.httpclient.entity.e(r6, r0, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e b(String str, x[] xVarArr) {
        int length = xVarArr.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            x xVar = xVarArr[i5];
            if (xVar.getName().equalsIgnoreCase("charset")) {
                String value = xVar.getValue();
                if (!c.a.P(value)) {
                    try {
                        Charset charsetForName = Charset.forName(value);
                    } catch (UnsupportedCharsetException e5) {
                        throw e5;
                    }
                }
            } else {
                i5++;
            }
        }
    }

    public static e c(j jVar) {
        t2.e contentType;
        if (jVar != null && (contentType = jVar.getContentType()) != null) {
            t2.f[] fVarArrB = contentType.b();
            if (fVarArrB.length > 0) {
                t2.f fVar = fVarArrB[0];
                return b(fVar.getName(), fVar.b());
            }
        }
        return null;
    }

    public static boolean d(String str) {
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '\"' || cCharAt == ',' || cCharAt == ';') {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        int length;
        int length2;
        a4.b bVar = new a4.b(64);
        bVar.c(this.f2848a);
        x[] xVarArr = this.f2850d;
        if (xVarArr != null) {
            bVar.c("; ");
            if (xVarArr.length < 1) {
                length = 0;
            } else {
                length = (xVarArr.length - 1) * 2;
                for (x xVar : xVarArr) {
                    if (xVar == null) {
                        length2 = 0;
                    } else {
                        length2 = xVar.getName().length();
                        String value = xVar.getValue();
                        if (value != null) {
                            length2 += value.length() + 3;
                        }
                    }
                    length += length2;
                }
            }
            bVar.e(length);
            for (int i5 = 0; i5 < xVarArr.length; i5++) {
                if (i5 > 0) {
                    bVar.c("; ");
                }
                v.a.f(bVar, xVarArr[i5], false);
            }
        } else {
            Charset charset = this.f2849c;
            if (charset != null) {
                bVar.c("; charset=");
                bVar.c(charset.name());
            }
        }
        return bVar.toString();
    }
}
