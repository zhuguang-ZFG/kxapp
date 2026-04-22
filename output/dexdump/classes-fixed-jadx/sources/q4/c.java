package q4;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import q4.p;
import q4.s;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q4.b[] f4555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<u4.g, Integer> f4556b;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u4.s f4558b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f4557a = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public q4.b[] f4561e = new q4.b[8];
        public int f = 7;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4562g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4563h = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4559c = 4096;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4560d = 4096;

        public final int a(int i5) {
            int i6;
            int i7 = 0;
            if (i5 > 0) {
                int length = this.f4561e.length;
                while (true) {
                    length--;
                    i6 = this.f;
                    if (length < i6 || i5 <= 0) {
                        break;
                    }
                    int i8 = this.f4561e[length].f4554c;
                    i5 -= i8;
                    this.f4563h -= i8;
                    this.f4562g--;
                    i7++;
                }
                q4.b[] bVarArr = this.f4561e;
                System.arraycopy(bVarArr, i6 + 1, bVarArr, i6 + 1 + i7, this.f4562g);
                this.f += i7;
            }
            return i7;
        }

        public final u4.g b(int i5) throws IOException {
            q4.b bVar;
            if (!(i5 >= 0 && i5 <= c.f4555a.length - 1)) {
                int length = this.f + 1 + (i5 - c.f4555a.length);
                if (length >= 0) {
                    q4.b[] bVarArr = this.f4561e;
                    if (length < bVarArr.length) {
                        bVar = bVarArr[length];
                    }
                }
                throw new IOException("Header index too large " + (i5 + 1));
            }
            bVar = c.f4555a[i5];
            return bVar.f4552a;
        }

        public final int e(int i5, int i6) {
            int i7 = i5 & i6;
            if (i7 < i6) {
                return i7;
            }
            int i8 = 0;
            while (true) {
                int i9 = this.f4558b.readByte() & 255;
                if ((i9 & 128) == 0) {
                    return i6 + (i9 << i8);
                }
                i6 += (i9 & 127) << i8;
                i8 += 7;
            }
        }

        public final void c(q4.b bVar) {
            this.f4557a.add(bVar);
            int i5 = this.f4560d;
            int i6 = bVar.f4554c;
            if (i6 > i5) {
                Arrays.fill(this.f4561e, (Object) null);
                this.f = this.f4561e.length - 1;
                this.f4562g = 0;
                this.f4563h = 0;
                return;
            }
            a((this.f4563h + i6) - i5);
            int i7 = this.f4562g + 1;
            q4.b[] bVarArr = this.f4561e;
            if (i7 > bVarArr.length) {
                q4.b[] bVarArr2 = new q4.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f = this.f4561e.length - 1;
                this.f4561e = bVarArr2;
            }
            int i8 = this.f;
            this.f = i8 - 1;
            this.f4561e[i8] = bVar;
            this.f4562g++;
            this.f4563h += i6;
        }

        public final u4.g d() {
            int i5;
            u4.s sVar = this.f4558b;
            int i6 = sVar.readByte() & 255;
            boolean z5 = (i6 & 128) == 128;
            int iE = e(i6, 127);
            if (!z5) {
                return sVar.j(iE);
            }
            s sVar2 = s.f4675d;
            long j5 = iE;
            sVar.Q(j5);
            byte[] bArrH = sVar.f5164a.h(j5);
            sVar2.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            s.a aVar = sVar2.f4676a;
            s.a aVar2 = aVar;
            int i7 = 0;
            int i8 = 0;
            for (byte b6 : bArrH) {
                i7 = (i7 << 8) | (b6 & 255);
                i8 += 8;
                while (i8 >= 8) {
                    int i9 = i8 - 8;
                    aVar2 = aVar2.f4677a[(i7 >>> i9) & 255];
                    if (aVar2.f4677a == null) {
                        byteArrayOutputStream.write(aVar2.f4678b);
                        i8 -= aVar2.f4679c;
                        aVar2 = aVar;
                    } else {
                        i8 = i9;
                    }
                }
            }
            while (i8 > 0) {
                s.a aVar3 = aVar2.f4677a[(i7 << (8 - i8)) & 255];
                if (aVar3.f4677a != null || (i5 = aVar3.f4679c) > i8) {
                    break;
                }
                byteArrayOutputStream.write(aVar3.f4678b);
                i8 -= i5;
                aVar2 = aVar;
            }
            return u4.g.g(byteArrayOutputStream.toByteArray());
        }

        public a(p.a aVar) {
            Logger logger = u4.p.f5157a;
            this.f4558b = new u4.s(aVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.d f4564a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4566c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4565b = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public q4.b[] f4568e = new q4.b[8];
        public int f = 7;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4569g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4570h = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4567d = 4096;

        public b(u4.d dVar) {
            this.f4564a = dVar;
        }

        public final void a(int i5) {
            int i6;
            if (i5 > 0) {
                int length = this.f4568e.length - 1;
                int i7 = 0;
                while (true) {
                    i6 = this.f;
                    if (length < i6 || i5 <= 0) {
                        break;
                    }
                    int i8 = this.f4568e[length].f4554c;
                    i5 -= i8;
                    this.f4570h -= i8;
                    this.f4569g--;
                    i7++;
                    length--;
                }
                q4.b[] bVarArr = this.f4568e;
                int i9 = i6 + 1;
                System.arraycopy(bVarArr, i9, bVarArr, i9 + i7, this.f4569g);
                q4.b[] bVarArr2 = this.f4568e;
                int i10 = this.f + 1;
                Arrays.fill(bVarArr2, i10, i10 + i7, (Object) null);
                this.f += i7;
            }
        }

        public final void e(int i5, int i6, int i7) {
            u4.d dVar = this.f4564a;
            if (i5 < i6) {
                dVar.A(i5 | i7);
                return;
            }
            dVar.A(i7 | i6);
            int i8 = i5 - i6;
            while (i8 >= 128) {
                dVar.A(128 | (i8 & 127));
                i8 >>>= 7;
            }
            dVar.A(i8);
        }

        public final void b(q4.b bVar) {
            int i5 = this.f4567d;
            int i6 = bVar.f4554c;
            if (i6 > i5) {
                Arrays.fill(this.f4568e, (Object) null);
                this.f = this.f4568e.length - 1;
                this.f4569g = 0;
                this.f4570h = 0;
                return;
            }
            a((this.f4570h + i6) - i5);
            int i7 = this.f4569g + 1;
            q4.b[] bVarArr = this.f4568e;
            if (i7 > bVarArr.length) {
                q4.b[] bVarArr2 = new q4.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f = this.f4568e.length - 1;
                this.f4568e = bVarArr2;
            }
            int i8 = this.f;
            this.f = i8 - 1;
            this.f4568e[i8] = bVar;
            this.f4569g++;
            this.f4570h += i6;
        }

        public final void c(u4.g gVar) {
            s.f4675d.getClass();
            long j5 = 0;
            long j6 = 0;
            for (int i5 = 0; i5 < gVar.j(); i5++) {
                j6 += (long) s.f4674c[gVar.e(i5) & 255];
            }
            if (((int) ((j6 + 7) >> 3)) < gVar.j()) {
                u4.d dVar = new u4.d();
                s.f4675d.getClass();
                int i6 = 0;
                for (int i7 = 0; i7 < gVar.j(); i7++) {
                    int iE = gVar.e(i7) & 255;
                    int i8 = s.f4673b[iE];
                    byte b6 = s.f4674c[iE];
                    j5 = (j5 << b6) | ((long) i8);
                    i6 += b6;
                    while (i6 >= 8) {
                        i6 -= 8;
                        dVar.A((int) (j5 >> i6));
                    }
                }
                if (i6 > 0) {
                    dVar.A((int) ((j5 << (8 - i6)) | ((long) (255 >>> i6))));
                }
                byte[] bArrT = dVar.t();
                gVar = new u4.g(bArrT);
                e(bArrT.length, 127, 128);
            } else {
                e(gVar.j(), 127, 0);
            }
            this.f4564a.z(gVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(ArrayList arrayList) {
            int length;
            int length2;
            if (this.f4566c) {
                int i5 = this.f4565b;
                if (i5 < this.f4567d) {
                    e(i5, 31, 32);
                }
                this.f4566c = false;
                this.f4565b = Integer.MAX_VALUE;
                e(this.f4567d, 31, 32);
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                q4.b bVar = (q4.b) arrayList.get(i6);
                u4.g gVarL = bVar.f4552a.l();
                Integer num = c.f4556b.get(gVarL);
                u4.g gVar = bVar.f4553b;
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else {
                        q4.b[] bVarArr = c.f4555a;
                        if (Objects.equals(bVarArr[length - 1].f4553b, gVar)) {
                            length2 = length;
                        } else if (Objects.equals(bVarArr[length].f4553b, gVar)) {
                            length2 = length;
                            length++;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int i7 = this.f + 1;
                    int length3 = this.f4568e.length;
                    while (true) {
                        if (i7 >= length3) {
                            break;
                        }
                        if (Objects.equals(this.f4568e[i7].f4552a, gVarL)) {
                            if (Objects.equals(this.f4568e[i7].f4553b, gVar)) {
                                length = c.f4555a.length + (i7 - this.f);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i7 - this.f) + c.f4555a.length;
                            }
                        }
                        i7++;
                    }
                }
                if (length != -1) {
                    e(length, 127, 128);
                } else {
                    if (length2 == -1) {
                        this.f4564a.A(64);
                        c(gVarL);
                    } else {
                        u4.g gVar2 = q4.b.f4547d;
                        gVarL.getClass();
                        if (!gVarL.i(gVar2, gVar2.j()) || q4.b.f4551i.equals(gVarL)) {
                            e(length2, 63, 64);
                        } else {
                            e(length2, 15, 0);
                            c(gVar);
                        }
                    }
                    c(gVar);
                    b(bVar);
                }
            }
        }
    }

    public static void a(u4.g gVar) {
        int iJ = gVar.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            byte bE = gVar.e(i5);
            if (bE >= 65 && bE <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + gVar.m());
            }
        }
    }

    static {
        q4.b bVar = new q4.b(q4.b.f4551i, GcodePreprocessorUtils.EMPTY);
        u4.g gVar = q4.b.f;
        u4.g gVar2 = q4.b.f4549g;
        u4.g gVar3 = q4.b.f4550h;
        u4.g gVar4 = q4.b.f4548e;
        q4.b[] bVarArr = {bVar, new q4.b(gVar, "GET"), new q4.b(gVar, "POST"), new q4.b(gVar2, "/"), new q4.b(gVar2, "/index.html"), new q4.b(gVar3, "http"), new q4.b(gVar3, "https"), new q4.b(gVar4, "200"), new q4.b(gVar4, "204"), new q4.b(gVar4, "206"), new q4.b(gVar4, "304"), new q4.b(gVar4, "400"), new q4.b(gVar4, "404"), new q4.b(gVar4, "500"), new q4.b("accept-charset", GcodePreprocessorUtils.EMPTY), new q4.b("accept-encoding", "gzip, deflate"), new q4.b("accept-language", GcodePreprocessorUtils.EMPTY), new q4.b("accept-ranges", GcodePreprocessorUtils.EMPTY), new q4.b("accept", GcodePreprocessorUtils.EMPTY), new q4.b("access-control-allow-origin", GcodePreprocessorUtils.EMPTY), new q4.b("age", GcodePreprocessorUtils.EMPTY), new q4.b("allow", GcodePreprocessorUtils.EMPTY), new q4.b("authorization", GcodePreprocessorUtils.EMPTY), new q4.b("cache-control", GcodePreprocessorUtils.EMPTY), new q4.b("content-disposition", GcodePreprocessorUtils.EMPTY), new q4.b("content-encoding", GcodePreprocessorUtils.EMPTY), new q4.b("content-language", GcodePreprocessorUtils.EMPTY), new q4.b("content-length", GcodePreprocessorUtils.EMPTY), new q4.b("content-location", GcodePreprocessorUtils.EMPTY), new q4.b("content-range", GcodePreprocessorUtils.EMPTY), new q4.b("content-type", GcodePreprocessorUtils.EMPTY), new q4.b("cookie", GcodePreprocessorUtils.EMPTY), new q4.b("date", GcodePreprocessorUtils.EMPTY), new q4.b("etag", GcodePreprocessorUtils.EMPTY), new q4.b("expect", GcodePreprocessorUtils.EMPTY), new q4.b("expires", GcodePreprocessorUtils.EMPTY), new q4.b("from", GcodePreprocessorUtils.EMPTY), new q4.b("host", GcodePreprocessorUtils.EMPTY), new q4.b("if-match", GcodePreprocessorUtils.EMPTY), new q4.b("if-modified-since", GcodePreprocessorUtils.EMPTY), new q4.b("if-none-match", GcodePreprocessorUtils.EMPTY), new q4.b("if-range", GcodePreprocessorUtils.EMPTY), new q4.b("if-unmodified-since", GcodePreprocessorUtils.EMPTY), new q4.b("last-modified", GcodePreprocessorUtils.EMPTY), new q4.b("link", GcodePreprocessorUtils.EMPTY), new q4.b(RequestParameters.SUBRESOURCE_LOCATION, GcodePreprocessorUtils.EMPTY), new q4.b("max-forwards", GcodePreprocessorUtils.EMPTY), new q4.b("proxy-authenticate", GcodePreprocessorUtils.EMPTY), new q4.b("proxy-authorization", GcodePreprocessorUtils.EMPTY), new q4.b("range", GcodePreprocessorUtils.EMPTY), new q4.b(RequestParameters.SUBRESOURCE_REFERER, GcodePreprocessorUtils.EMPTY), new q4.b("refresh", GcodePreprocessorUtils.EMPTY), new q4.b("retry-after", GcodePreprocessorUtils.EMPTY), new q4.b("server", GcodePreprocessorUtils.EMPTY), new q4.b("set-cookie", GcodePreprocessorUtils.EMPTY), new q4.b("strict-transport-security", GcodePreprocessorUtils.EMPTY), new q4.b("transfer-encoding", GcodePreprocessorUtils.EMPTY), new q4.b("user-agent", GcodePreprocessorUtils.EMPTY), new q4.b("vary", GcodePreprocessorUtils.EMPTY), new q4.b("via", GcodePreprocessorUtils.EMPTY), new q4.b("www-authenticate", GcodePreprocessorUtils.EMPTY)};
        f4555a = bVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        for (int i5 = 0; i5 < bVarArr.length; i5++) {
            if (!linkedHashMap.containsKey(bVarArr[i5].f4552a)) {
                linkedHashMap.put(bVarArr[i5].f4552a, Integer.valueOf(i5));
            }
        }
        f4556b = Collections.unmodifiableMap(linkedHashMap);
    }
}
