package a3;

import com.kvenjoy.kdraw.R;
import cz.msebera.android.httpclient.entity.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import t2.x;
import v3.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BitSet f60a = new BitSet(256);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f61b = new BitSet(256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BitSet f62c = new BitSet(256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BitSet f63d = new BitSet(256);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BitSet f64e = new BitSet(256);
    public static final BitSet f = new BitSet(256);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BitSet f65g = new BitSet(256);

    static {
        for (int i5 = 97; i5 <= 122; i5++) {
            f60a.set(i5);
        }
        for (int i6 = 65; i6 <= 90; i6++) {
            f60a.set(i6);
        }
        for (int i7 = 48; i7 <= 57; i7++) {
            f60a.set(i7);
        }
        BitSet bitSet = f60a;
        bitSet.set(95);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(42);
        f65g.or(bitSet);
        bitSet.set(33);
        bitSet.set(R.styleable.AppCompatTheme_windowNoTitle);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        BitSet bitSet2 = f61b;
        bitSet2.set(44);
        bitSet2.set(59);
        bitSet2.set(58);
        bitSet2.set(36);
        bitSet2.set(38);
        bitSet2.set(43);
        bitSet2.set(61);
        BitSet bitSet3 = f62c;
        bitSet3.or(bitSet);
        bitSet3.or(bitSet2);
        BitSet bitSet4 = f63d;
        bitSet4.or(bitSet);
        bitSet4.set(47);
        bitSet4.set(59);
        bitSet4.set(58);
        bitSet4.set(64);
        bitSet4.set(38);
        bitSet4.set(61);
        bitSet4.set(43);
        bitSet4.set(36);
        bitSet4.set(44);
        BitSet bitSet5 = f;
        bitSet5.set(59);
        bitSet5.set(47);
        bitSet5.set(63);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        bitSet5.set(91);
        bitSet5.set(93);
        BitSet bitSet6 = f64e;
        bitSet6.or(bitSet5);
        bitSet6.or(bitSet);
    }

    public static String e(String str, Charset charset, BitSet bitSet, boolean z5) {
        char upperCase;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ByteBuffer byteBufferEncode = charset.encode(str);
        while (byteBufferEncode.hasRemaining()) {
            int i5 = byteBufferEncode.get() & 255;
            if (bitSet.get(i5)) {
                upperCase = (char) i5;
            } else if (z5 && i5 == 32) {
                upperCase = '+';
            } else {
                sb.append("%");
                char upperCase2 = Character.toUpperCase(Character.forDigit((i5 >> 4) & 15, 16));
                upperCase = Character.toUpperCase(Character.forDigit(i5 & 15, 16));
                sb.append(upperCase2);
            }
            sb.append(upperCase);
        }
        return sb.toString();
    }

    public static String a(String str, Charset charset) {
        byte b6;
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = t2.c.f4952a;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        while (charBufferWrap.hasRemaining()) {
            int i5 = charBufferWrap.get();
            if (i5 != 37 || charBufferWrap.remaining() < 2) {
                b6 = i5 == 43 ? (byte) 32 : (byte) i5;
            } else {
                char c6 = charBufferWrap.get();
                char c7 = charBufferWrap.get();
                int iDigit = Character.digit(c6, 16);
                int iDigit2 = Character.digit(c7, 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    byteBufferAllocate.put((byte) 37);
                    byteBufferAllocate.put((byte) c6);
                    b6 = (byte) c7;
                } else {
                    i5 = (iDigit << 4) + iDigit2;
                }
            }
            byteBufferAllocate.put(b6);
        }
        byteBufferAllocate.flip();
        return charset.decode(byteBufferAllocate).toString();
    }

    public static String b(List list, Charset charset) {
        String strE;
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            String name = xVar.getName();
            BitSet bitSet = f65g;
            String strE2 = null;
            if (name == null) {
                strE = null;
            } else {
                strE = e(name, charset != null ? charset : t2.c.f4952a, bitSet, true);
            }
            String value = xVar.getValue();
            if (value != null) {
                strE2 = e(value, charset != null ? charset : t2.c.f4952a, bitSet, true);
            }
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strE);
            if (strE2 != null) {
                sb.append("=");
                sb.append(strE2);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList c(a4.b bVar, Charset charset, char... cArr) {
        String strN;
        BitSet bitSet = new BitSet();
        for (char c6 : cArr) {
            bitSet.set(c6);
        }
        l2.a aVar = new l2.a(0, bVar.f69c);
        ArrayList arrayList = new ArrayList();
        while (!aVar.a()) {
            bitSet.set(61);
            String strM = v.a.m(bVar, aVar, bitSet);
            if (!aVar.a()) {
                int i5 = aVar.f3808d;
                char c7 = bVar.f68a[i5];
                aVar.b(i5 + 1);
                if (c7 == '=') {
                    bitSet.clear(61);
                    strN = v.a.n(bVar, aVar, bitSet);
                    if (!aVar.a()) {
                        aVar.b(aVar.f3808d + 1);
                    }
                } else {
                    strN = null;
                }
            }
            if (!strM.isEmpty()) {
                arrayList.add(new j(a(strM, charset), a(strN, charset)));
            }
        }
        return arrayList;
    }

    public static List<x> d(t2.j jVar) throws IOException {
        boolean z5;
        int i5;
        e eVarC = e.c(jVar);
        if (eVarC != null && eVarC.f2848a.equalsIgnoreCase("application/x-www-form-urlencoded")) {
            long contentLength = jVar.getContentLength();
            if (contentLength <= 2147483647L) {
                z5 = true;
            } else {
                z5 = false;
            }
            c.a.n("HTTP entity is too large", z5);
            Charset charset = eVarC.f2849c;
            if (charset == null) {
                charset = y3.b.f6129a;
            }
            InputStream content = jVar.getContent();
            if (content == null) {
                return Collections.emptyList();
            }
            try {
                if (contentLength > 0) {
                    i5 = (int) contentLength;
                } else {
                    i5 = 1024;
                }
                a4.b bVar = new a4.b(i5);
                InputStreamReader inputStreamReader = new InputStreamReader(content, charset);
                char[] cArr = new char[1024];
                while (true) {
                    int i6 = inputStreamReader.read(cArr);
                    if (i6 == -1) {
                        break;
                    }
                    bVar.d(cArr, 0, i6);
                }
                content.close();
                if (bVar.f69c == 0) {
                    return Collections.emptyList();
                }
                return c(bVar, charset, '&');
            } catch (Throwable th) {
                content.close();
                throw th;
            }
        }
        return Collections.emptyList();
    }
}
