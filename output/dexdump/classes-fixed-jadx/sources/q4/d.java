package q4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u4.g f4571a = u4.g.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f4572b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f4573c = new String[64];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f4574d = new String[256];

    public static void b(String str, Object... objArr) {
        throw new IOException(l4.e.k(str, objArr));
    }

    static {
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String[] strArr = f4574d;
            if (i6 >= strArr.length) {
                break;
            }
            strArr[i6] = l4.e.k("%8s", Integer.toBinaryString(i6)).replace(' ', '0');
            i6++;
        }
        String[] strArr2 = f4573c;
        strArr2[0] = GcodePreprocessorUtils.EMPTY;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[1 | 8] = androidx.activity.b.m(new StringBuilder(), strArr2[1], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = iArr[0];
            String[] strArr3 = f4573c;
            int i10 = i9 | i8;
            strArr3[i10] = strArr3[i9] + '|' + strArr3[i8];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i9]);
            sb.append('|');
            strArr3[i10 | 8] = androidx.activity.b.m(sb, strArr3[i8], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f4573c;
            if (i5 >= strArr4.length) {
                return;
            }
            if (strArr4[i5] == null) {
                strArr4[i5] = f4574d[i5];
            }
            i5++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(boolean z5, int i5, int i6, byte b6, byte b7) {
        String strReplace;
        String str;
        String str2;
        String[] strArr = f4572b;
        String strK = b6 < strArr.length ? strArr[b6] : l4.e.k("0x%02x", Byte.valueOf(b6));
        if (b7 == 0) {
            strReplace = GcodePreprocessorUtils.EMPTY;
        } else {
            String[] strArr2 = f4574d;
            if (b6 == 2 || b6 == 3) {
                strReplace = strArr2[b7];
            } else if (b6 == 4 || b6 == 6) {
                strReplace = b7 == 1 ? "ACK" : strArr2[b7];
            } else if (b6 != 7 && b6 != 8) {
                String[] strArr3 = f4573c;
                String str3 = b7 < strArr3.length ? strArr3[b7] : strArr2[b7];
                if (b6 == 5 && (b7 & 4) != 0) {
                    str = "HEADERS";
                    str2 = "PUSH_PROMISE";
                } else if (b6 != 0 || (b7 & 32) == 0) {
                    strReplace = str3;
                } else {
                    str = "PRIORITY";
                    str2 = "COMPRESSED";
                }
                strReplace = str3.replace(str, str2);
            }
        }
        Object[] objArr = new Object[5];
        objArr[0] = z5 ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i5);
        objArr[2] = Integer.valueOf(i6);
        objArr[3] = strK;
        objArr[4] = strReplace;
        return l4.e.k("%s 0x%08x %5d %-13s %s", objArr);
    }
}
