package o4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.net.ProtocolException;
import k4.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4167c;

    public j(v vVar, int i5, String str) {
        this.f4165a = vVar;
        this.f4166b = i5;
        this.f4167c = str;
    }

    public static j a(String str) throws ProtocolException {
        int i5;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        v vVar = v.HTTP_1_0;
        if (zStartsWith) {
            i5 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                vVar = v.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i5 = 4;
        }
        int i6 = i5 + 3;
        if (str.length() < i6) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i7 = Integer.parseInt(str.substring(i5, i6));
            if (str.length() <= i6) {
                strSubstring = GcodePreprocessorUtils.EMPTY;
            } else {
                if (str.charAt(i6) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i5 + 4);
            }
            return new j(vVar, i7, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4165a == v.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f4166b);
        String str = this.f4167c;
        if (str != null) {
            sb.append(' ');
            sb.append(str);
        }
        return sb.toString();
    }
}
