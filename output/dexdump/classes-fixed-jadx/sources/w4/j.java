package w4;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f5934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f5935b;

    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f5936a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte f5937c;

        public a(byte b6, char c6) {
            this.f5937c = b6;
            this.f5936a = c6;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5936a == aVar.f5936a && this.f5937c == aVar.f5937c;
        }

        public final int hashCode() {
            return this.f5936a;
        }

        public final String toString() {
            return "0x" + Integer.toHexString(65535 & this.f5936a) + "->0x" + Integer.toHexString(this.f5937c & 255);
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return this.f5936a - aVar.f5936a;
        }
    }

    public j(char[] cArr) {
        char[] cArr2 = (char[]) cArr.clone();
        this.f5934a = cArr2;
        ArrayList arrayList = new ArrayList(cArr2.length);
        byte b6 = 127;
        for (char c6 : cArr2) {
            b6 = (byte) (b6 + 1);
            arrayList.add(new a(b6, c6));
        }
        Collections.sort(arrayList);
        this.f5935b = Collections.unmodifiableList(arrayList);
    }

    @Override // w4.e0
    public final String a(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b6 = bArr[i5];
            cArr[i5] = b6 >= 0 ? (char) b6 : this.f5934a[b6 + 128];
        }
        return new String(cArr);
    }

    @Override // w4.e0
    public final boolean b(String str) {
        int i5 = 0;
        while (true) {
            boolean z5 = true;
            if (i5 >= str.length()) {
                return true;
            }
            char cCharAt = str.charAt(i5);
            if ((cCharAt < 0 || cCharAt >= 128) && d(cCharAt) == null) {
                z5 = false;
            }
            if (!z5) {
                return false;
            }
            i5++;
        }
    }

    public final a d(char c6) {
        List<a> list = this.f5935b;
        int size = list.size();
        int i5 = 0;
        while (size > i5) {
            int i6 = ((size - i5) / 2) + i5;
            a aVar = list.get(i6);
            char c7 = aVar.f5936a;
            if (c7 == c6) {
                return aVar;
            }
            if (c7 < c6) {
                i5 = i6 + 1;
            } else {
                size = i6;
            }
        }
        if (i5 >= list.size()) {
            return null;
        }
        a aVar2 = list.get(i5);
        if (aVar2.f5936a != c6) {
            return null;
        }
        return aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[SYNTHETIC] */
    @Override // w4.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ByteBuffer c(String str) {
        byte b6;
        boolean z5;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((str.length() + 1) / 2) + str.length() + 6);
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (byteBufferAllocate.remaining() < 6) {
                byteBufferAllocate = f0.c(byteBufferAllocate, byteBufferAllocate.position() + 6);
            }
            if (cCharAt >= 0 && cCharAt < 128) {
                b6 = (byte) cCharAt;
            } else {
                a aVarD = d(cCharAt);
                if (aVarD == null) {
                    z5 = false;
                    if (z5) {
                        f0.a(byteBufferAllocate, cCharAt);
                    }
                } else {
                    b6 = aVarD.f5937c;
                }
            }
            byteBufferAllocate.put(b6);
            z5 = true;
            if (z5) {
            }
        }
        byteBufferAllocate.limit(byteBufferAllocate.position());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }
}
