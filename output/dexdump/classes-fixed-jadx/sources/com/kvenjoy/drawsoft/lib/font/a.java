package com.kvenjoy.drawsoft.lib.font;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f2512e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2514h;

    /* JADX INFO: renamed from: com.kvenjoy.drawsoft.lib.font.a$a, reason: collision with other inner class name */
    public class C0031a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f2515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f2516b;

        public C0031a() {
        }
    }

    public a(char c6) {
        this(String.valueOf(c6), 9);
    }

    public a(Integer num) {
        this.f2510c = new ArrayList();
        this.f2513g = -1.0f;
        this.f2509b = num.intValue();
    }

    public a(String str, int i5) {
        this.f2510c = new ArrayList();
        this.f2513g = -1.0f;
        this.f2508a = str;
        this.f2509b = i5;
    }

    public a(String str, InputStream inputStream, long j5, int i5) {
        this(str, i5);
        this.f2512e = inputStream;
        this.f = j5;
    }

    public static String b(int i5, String str) {
        if (i5 < 3) {
            return str;
        }
        String[] strArrSplit = str.split("_");
        String str2 = GcodePreprocessorUtils.EMPTY;
        for (String str3 : strArrSplit) {
            str2 = String.valueOf(str2) + ((char) Integer.parseInt(str3));
        }
        return str2;
    }

    public static String c(int i5, String str) {
        if (i5 < 3) {
            return String.valueOf(str);
        }
        String strConcat = GcodePreprocessorUtils.EMPTY;
        for (int i6 = 0; i6 < str.length(); i6++) {
            strConcat = String.valueOf(strConcat) + ((int) str.charAt(i6));
            if (i6 != str.length() - 1) {
                strConcat = String.valueOf(strConcat).concat("_");
            }
        }
        return strConcat;
    }

    public static boolean h(char c6) {
        if ((c6 >= 'a' && c6 <= 'z') || (c6 >= 'A' && c6 <= 'Z')) {
            return true;
        }
        for (int i5 = 0; i5 < 8; i5++) {
            if (c6 == "ÄäÖöÜü'ß".charAt(i5)) {
                return true;
            }
        }
        return false;
    }

    public final long d() {
        if (!this.f2511d) {
            if (this.f2512e != null) {
                return this.f;
            }
            return 0L;
        }
        int length = 0;
        int length2 = 0;
        for (C0031a c0031a : this.f2510c) {
            length += c0031a.f2515a.length * 4;
            length2 += c0031a.f2516b.length * 1;
        }
        return length + length2;
    }

    public final float f() {
        if (this.f2513g == -1.0f) {
            try {
                i();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        return this.f2513g;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        this.f2510c.clear();
    }

    public final boolean g() {
        return d() > 0;
    }

    public final void i() {
        if (this.f2512e == null) {
            return;
        }
        j(new DataInputStream(this.f2512e), false);
    }

    public final void j(DataInputStream dataInputStream, boolean z5) {
        int i5 = this.f2509b;
        this.f2508a = i5 <= 7 ? String.valueOf(dataInputStream.readChar()) : dataInputStream.readUTF();
        if (i5 >= 9) {
            this.f2513g = dataInputStream.readFloat();
        }
        if (this.f2513g < 0.0f) {
            this.f2513g = 0.0f;
        }
        while (dataInputStream.available() > 0) {
            try {
                int i6 = dataInputStream.readInt();
                if (i6 >= 10000) {
                    throw new Exception("bad path size");
                }
                float[] fArr = new float[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    fArr[i7] = dataInputStream.readFloat();
                }
                int i8 = dataInputStream.readInt();
                if (i8 >= 10000) {
                    throw new Exception("bad type size");
                }
                byte[] bArr = new byte[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    bArr[i9] = dataInputStream.readByte();
                }
                if (i8 > 0) {
                    C0031a c0031a = new C0031a();
                    c0031a.f2515a = fArr;
                    c0031a.f2516b = bArr;
                    while (true) {
                        i8--;
                        if (i8 >= 0) {
                            if (c0031a.f2516b[i8] != 0) {
                                break;
                            }
                        } else {
                            i8 = -1;
                            break;
                        }
                    }
                    if (i8 != -1) {
                        int i10 = i8 + 1;
                        byte[] bArr2 = new byte[i10];
                        System.arraycopy(c0031a.f2516b, 0, bArr2, 0, i10);
                        c0031a.f2516b = bArr2;
                    }
                    this.f2510c.add(c0031a);
                }
                if (z5) {
                    break;
                }
            } catch (EOFException unused) {
            }
        }
        this.f2511d = !z5;
        if (z5) {
            return;
        }
        dataInputStream.close();
    }

    public final i e() {
        if (!this.f2511d && this.f2512e != null) {
            try {
                i();
            } catch (Exception e5) {
                e5.printStackTrace();
                this.f2512e = null;
            }
        }
        ArrayList arrayList = this.f2510c;
        if (arrayList.isEmpty()) {
            return null;
        }
        C0031a c0031a = (C0031a) arrayList.get(o2.d.f4101a.nextInt((arrayList.size() - 1) + 1));
        return new i(c0031a.f2515a, c0031a.f2516b);
    }

    public final void k(DataOutputStream dataOutputStream, boolean z5) {
        ArrayList<C0031a> arrayList = this.f2510c;
        if ((!arrayList.isEmpty()) || this.f2512e == null || z5) {
            if (!(!arrayList.isEmpty())) {
                i();
            }
            int i5 = this.f2509b;
            if (i5 <= 7) {
                dataOutputStream.writeChar(this.f2508a.charAt(0));
            } else {
                dataOutputStream.writeUTF(this.f2508a);
            }
            if (i5 >= 9) {
                dataOutputStream.writeFloat(this.f2513g);
            }
            for (C0031a c0031a : arrayList) {
                int length = c0031a.f2515a.length;
                dataOutputStream.writeInt(length);
                for (int i6 = 0; i6 < length; i6++) {
                    dataOutputStream.writeFloat(c0031a.f2515a[i6]);
                }
                int length2 = c0031a.f2516b.length;
                dataOutputStream.writeInt(length2);
                for (int i7 = 0; i7 < length2; i7++) {
                    dataOutputStream.writeByte(c0031a.f2516b[i7]);
                }
                if (z5) {
                    return;
                }
            }
            return;
        }
        byte[] bArr = new byte[128];
        while (true) {
            int i8 = this.f2512e.read(bArr);
            if (i8 == -1) {
                return;
            } else {
                dataOutputStream.write(bArr, 0, i8);
            }
        }
    }

    public final void a(List list) {
        C0031a c0031a;
        Iterator it = list.iterator();
        int i5 = 0;
        int i6 = 0;
        while (it.hasNext()) {
            j jVar = (j) it.next();
            int i7 = jVar.f2535a;
            System.arraycopy(jVar.f2537c, 0, new float[i7], 0, i7);
            i5 += i7;
            int i8 = jVar.f2536b;
            System.arraycopy(jVar.f2538d, 0, new byte[i8], 0, i8);
            i6 += i8;
        }
        float[] fArr = new float[i5];
        byte[] bArr = new byte[i6];
        Iterator it2 = list.iterator();
        int i9 = 0;
        int i10 = 0;
        while (it2.hasNext()) {
            j jVar2 = (j) it2.next();
            int i11 = jVar2.f2535a;
            float[] fArr2 = new float[i11];
            System.arraycopy(jVar2.f2537c, 0, fArr2, 0, i11);
            int i12 = 0;
            while (i12 < i11) {
                fArr[i9] = fArr2[i12];
                i12++;
                i9++;
            }
            int i13 = jVar2.f2536b;
            byte[] bArr2 = new byte[i13];
            System.arraycopy(jVar2.f2538d, 0, bArr2, 0, i13);
            int i14 = 0;
            while (i14 < i13) {
                bArr[i10] = bArr2[i14];
                i14++;
                i10++;
            }
        }
        ArrayList arrayList = this.f2510c;
        if (arrayList.size() > 0) {
            c0031a = (C0031a) arrayList.get(0);
        } else {
            C0031a c0031a2 = new C0031a();
            arrayList.add(c0031a2);
            c0031a = c0031a2;
        }
        c0031a.f2515a = fArr;
        c0031a.f2516b = bArr;
        this.f2511d = true;
    }
}
