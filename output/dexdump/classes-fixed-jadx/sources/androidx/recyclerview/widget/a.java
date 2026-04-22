package androidx.recyclerview.widget;

import androidx.recyclerview.widget.p;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements p.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0013a f1741d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0.d f1738a = new f0.d(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1739b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f1740c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f1742e = new p(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0013a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f1745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1746d;

        public b(Object obj, int i5, int i6, int i7) {
            this.f1743a = i5;
            this.f1744b = i6;
            this.f1746d = i7;
            this.f1745c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i5 = this.f1743a;
            if (i5 != bVar.f1743a) {
                return false;
            }
            if (i5 == 8 && Math.abs(this.f1746d - this.f1744b) == 1 && this.f1746d == bVar.f1744b && this.f1744b == bVar.f1746d) {
                return true;
            }
            if (this.f1746d != bVar.f1746d || this.f1744b != bVar.f1744b) {
                return false;
            }
            Object obj2 = this.f1745c;
            Object obj3 = bVar.f1745c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f1743a * 31) + this.f1744b) * 31) + this.f1746d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i5 = this.f1743a;
            sb.append(i5 != 1 ? i5 != 2 ? i5 != 4 ? i5 != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f1744b);
            sb.append("c:");
            sb.append(this.f1746d);
            sb.append(",p:");
            sb.append(this.f1745c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(w wVar) {
        this.f1741d = wVar;
    }

    public final boolean a(int i5) {
        ArrayList<b> arrayList = this.f1740c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = arrayList.get(i6);
            int i7 = bVar.f1743a;
            if (i7 == 8) {
                if (f(bVar.f1746d, i6 + 1) == i5) {
                    return true;
                }
            } else if (i7 == 1) {
                int i8 = bVar.f1744b;
                int i9 = bVar.f1746d + i8;
                while (i8 < i9) {
                    if (f(i8, i6 + 1) == i5) {
                        return true;
                    }
                    i8++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void d(b bVar) {
        int i5;
        int i6 = bVar.f1743a;
        if (i6 == 1 || i6 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f1744b, i6);
        int i7 = bVar.f1744b;
        int i8 = bVar.f1743a;
        if (i8 == 2) {
            i5 = 0;
        } else {
            if (i8 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i5 = 1;
        }
        int i9 = 1;
        for (int i10 = 1; i10 < bVar.f1746d; i10++) {
            int iM2 = m((i5 * i10) + bVar.f1744b, bVar.f1743a);
            int i11 = bVar.f1743a;
            if (i11 == 2 ? iM2 == iM : i11 == 4 && iM2 == iM + 1) {
                i9++;
            } else {
                b bVarH = h(bVar.f1745c, i11, iM, i9);
                e(bVarH, i7);
                k(bVarH);
                if (bVar.f1743a == 4) {
                    i7 += i9;
                }
                iM = iM2;
                i9 = 1;
            }
        }
        Object obj = bVar.f1745c;
        k(bVar);
        if (i9 > 0) {
            b bVarH2 = h(obj, bVar.f1743a, iM, i9);
            e(bVarH2, i7);
            k(bVarH2);
        }
    }

    public final int f(int i5, int i6) {
        ArrayList<b> arrayList = this.f1740c;
        int size = arrayList.size();
        while (i6 < size) {
            b bVar = arrayList.get(i6);
            int i7 = bVar.f1743a;
            if (i7 == 8) {
                int i8 = bVar.f1744b;
                if (i8 == i5) {
                    i5 = bVar.f1746d;
                } else {
                    if (i8 < i5) {
                        i5--;
                    }
                    if (bVar.f1746d <= i5) {
                        i5++;
                    }
                }
            } else {
                int i9 = bVar.f1744b;
                if (i9 > i5) {
                    continue;
                } else if (i7 == 2) {
                    int i10 = bVar.f1746d;
                    if (i5 < i9 + i10) {
                        return -1;
                    }
                    i5 -= i10;
                } else if (i7 == 1) {
                    i5 += bVar.f1746d;
                }
            }
            i6++;
        }
        return i5;
    }

    public final boolean g() {
        return this.f1739b.size() > 0;
    }

    public final b h(Object obj, int i5, int i6, int i7) {
        b bVar = (b) this.f1738a.b();
        if (bVar == null) {
            return new b(obj, i5, i6, i7);
        }
        bVar.f1743a = i5;
        bVar.f1744b = i6;
        bVar.f1746d = i7;
        bVar.f1745c = obj;
        return bVar;
    }

    public final void k(b bVar) {
        bVar.f1745c = null;
        this.f1738a.a(bVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            k((b) arrayList.get(i5));
        }
        arrayList.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ArrayList<b> arrayList = this.f1740c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i13 = bVar.f1743a;
            if (i13 == 8) {
                int i14 = bVar.f1744b;
                int i15 = bVar.f1746d;
                if (i14 < i15) {
                    i9 = i14;
                    i8 = i15;
                } else {
                    i8 = i14;
                    i9 = i15;
                }
                if (i5 < i9 || i5 > i8) {
                    if (i5 < i14) {
                        if (i6 == 1) {
                            bVar.f1744b = i14 + 1;
                            i10 = i15 + 1;
                        } else if (i6 == 2) {
                            bVar.f1744b = i14 - 1;
                            i10 = i15 - 1;
                        }
                        bVar.f1746d = i10;
                    }
                } else if (i9 == i14) {
                    if (i6 == 1) {
                        i12 = i15 + 1;
                    } else {
                        if (i6 == 2) {
                            i12 = i15 - 1;
                        }
                        i5++;
                    }
                    bVar.f1746d = i12;
                    i5++;
                } else {
                    if (i6 == 1) {
                        i11 = i14 + 1;
                    } else {
                        if (i6 == 2) {
                            i11 = i14 - 1;
                        }
                        i5--;
                    }
                    bVar.f1744b = i11;
                    i5--;
                }
            } else {
                int i16 = bVar.f1744b;
                if (i16 > i5) {
                    if (i6 == 1) {
                        i7 = i16 + 1;
                    } else if (i6 == 2) {
                        i7 = i16 - 1;
                    }
                    bVar.f1744b = i7;
                } else if (i13 == 1) {
                    i5 -= bVar.f1746d;
                } else if (i13 == 2) {
                    i5 += bVar.f1746d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            if (bVar2.f1743a == 8) {
                int i17 = bVar2.f1746d;
                if (i17 == bVar2.f1744b || i17 < 0) {
                    arrayList.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f1746d <= 0) {
            }
        }
        return i5;
    }

    public final void b() {
        ArrayList<b> arrayList = this.f1740c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((w) this.f1741d).a(arrayList.get(i5));
        }
        l(arrayList);
    }

    public final void e(b bVar, int i5) {
        w wVar = (w) this.f1741d;
        wVar.a(bVar);
        int i6 = bVar.f1743a;
        if (i6 != 2) {
            if (i6 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            wVar.c(i5, bVar.f1746d, bVar.f1745c);
        } else {
            int i7 = bVar.f1746d;
            RecyclerView recyclerView = wVar.f1882a;
            recyclerView.N(i5, true, i7);
            recyclerView.f1573g0 = true;
            recyclerView.f1568d0.f1666c += i7;
        }
    }

    public final void i(b bVar) {
        this.f1740c.add(bVar);
        int i5 = bVar.f1743a;
        InterfaceC0013a interfaceC0013a = this.f1741d;
        if (i5 == 1) {
            ((w) interfaceC0013a).d(bVar.f1744b, bVar.f1746d);
            return;
        }
        if (i5 == 2) {
            int i6 = bVar.f1744b;
            int i7 = bVar.f1746d;
            RecyclerView recyclerView = ((w) interfaceC0013a).f1882a;
            recyclerView.N(i6, false, i7);
            recyclerView.f1573g0 = true;
            return;
        }
        if (i5 == 4) {
            ((w) interfaceC0013a).c(bVar.f1744b, bVar.f1746d, bVar.f1745c);
        } else if (i5 == 8) {
            ((w) interfaceC0013a).e(bVar.f1744b, bVar.f1746d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0171 A[PHI: r4
  0x0171: PHI (r4v15 int) = (r4v9 int), (r4v19 int) binds: [B:96:0x016f, B:83:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int i5;
        boolean z5;
        byte b6;
        b bVarH;
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        int i8;
        int i9;
        int i10;
        ArrayList<b> arrayList = this.f1739b;
        p pVar = this.f1742e;
        pVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z9 = false;
            while (true) {
                i5 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f1743a != 8) {
                    z9 = true;
                } else if (z9) {
                    break;
                }
                size--;
            }
            b bVarH2 = null;
            if (size == -1) {
                break;
            }
            int i11 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i11);
            int i12 = bVar2.f1743a;
            if (i12 != 1) {
                p.a aVar = pVar.f1874a;
                if (i12 == 2) {
                    int i13 = bVar.f1744b;
                    int i14 = bVar.f1746d;
                    int i15 = bVar2.f1744b;
                    if (i13 < i14) {
                        if (i15 == i13 && bVar2.f1746d == i14 - i13) {
                            z8 = false;
                            z7 = z8;
                            z6 = true;
                            if (i14 >= i15) {
                            }
                            i8 = bVar.f1744b;
                            i9 = bVar2.f1744b;
                            if (i8 > i9) {
                            }
                            if (!z6) {
                            }
                        } else {
                            z6 = false;
                            z7 = false;
                            if (i14 >= i15) {
                                bVar2.f1744b = i15 - 1;
                            } else {
                                int i16 = bVar2.f1746d;
                                if (i14 < i15 + i16) {
                                    bVar2.f1746d = i16 - 1;
                                    bVar.f1743a = 2;
                                    bVar.f1746d = 1;
                                    if (bVar2.f1746d == 0) {
                                        arrayList.remove(i11);
                                        ((a) aVar).k(bVar2);
                                    }
                                }
                            }
                            i8 = bVar.f1744b;
                            i9 = bVar2.f1744b;
                            if (i8 > i9) {
                                bVar2.f1744b = i9 + 1;
                            } else {
                                int i17 = i9 + bVar2.f1746d;
                                if (i8 < i17) {
                                    bVarH2 = ((a) aVar).h(null, 2, i8 + 1, i17 - i8);
                                    bVar2.f1746d = bVar.f1744b - bVar2.f1744b;
                                }
                            }
                            if (!z6) {
                                arrayList.set(size, bVar2);
                                arrayList.remove(i11);
                                ((a) aVar).k(bVar);
                            } else if (z7) {
                                if (bVarH2 != null) {
                                    int i18 = bVar.f1744b;
                                    if (i18 > bVarH2.f1744b) {
                                        bVar.f1744b = i18 - bVarH2.f1746d;
                                    }
                                    int i19 = bVar.f1746d;
                                    if (i19 > bVarH2.f1744b) {
                                        bVar.f1746d = i19 - bVarH2.f1746d;
                                    }
                                }
                                int i20 = bVar.f1744b;
                                if (i20 > bVar2.f1744b) {
                                    bVar.f1744b = i20 - bVar2.f1746d;
                                }
                                i10 = bVar.f1746d;
                                if (i10 > bVar2.f1744b) {
                                    bVar.f1746d = i10 - bVar2.f1746d;
                                }
                                arrayList.set(size, bVar2);
                                if (bVar.f1744b == bVar.f1746d) {
                                    arrayList.set(i11, bVar);
                                } else {
                                    arrayList.remove(i11);
                                }
                                if (bVarH2 == null) {
                                    arrayList.add(size, bVarH2);
                                }
                            } else {
                                if (bVarH2 != null) {
                                    int i21 = bVar.f1744b;
                                    if (i21 >= bVarH2.f1744b) {
                                        bVar.f1744b = i21 - bVarH2.f1746d;
                                    }
                                    int i22 = bVar.f1746d;
                                    if (i22 >= bVarH2.f1744b) {
                                        bVar.f1746d = i22 - bVarH2.f1746d;
                                    }
                                }
                                int i23 = bVar.f1744b;
                                if (i23 >= bVar2.f1744b) {
                                    bVar.f1744b = i23 - bVar2.f1746d;
                                }
                                i10 = bVar.f1746d;
                                if (i10 >= bVar2.f1744b) {
                                }
                                arrayList.set(size, bVar2);
                                if (bVar.f1744b == bVar.f1746d) {
                                }
                                if (bVarH2 == null) {
                                }
                            }
                        }
                    } else if (i15 == i14 + 1 && bVar2.f1746d == i13 - i14) {
                        z8 = true;
                        z7 = z8;
                        z6 = true;
                        if (i14 >= i15) {
                        }
                        i8 = bVar.f1744b;
                        i9 = bVar2.f1744b;
                        if (i8 > i9) {
                        }
                        if (!z6) {
                        }
                    } else {
                        z6 = false;
                        z7 = true;
                        if (i14 >= i15) {
                        }
                        i8 = bVar.f1744b;
                        i9 = bVar2.f1744b;
                        if (i8 > i9) {
                        }
                        if (!z6) {
                        }
                    }
                } else if (i12 == 4) {
                    int i24 = bVar.f1746d;
                    int i25 = bVar2.f1744b;
                    if (i24 < i25) {
                        bVar2.f1744b = i25 - 1;
                    } else {
                        int i26 = bVar2.f1746d;
                        if (i24 < i25 + i26) {
                            bVar2.f1746d = i26 - 1;
                            bVarH = ((a) aVar).h(bVar2.f1745c, 4, bVar.f1744b, 1);
                        }
                        i6 = bVar.f1744b;
                        i7 = bVar2.f1744b;
                        if (i6 > i7) {
                            bVar2.f1744b = i7 + 1;
                        } else {
                            int i27 = i7 + bVar2.f1746d;
                            if (i6 < i27) {
                                int i28 = i27 - i6;
                                bVarH2 = ((a) aVar).h(bVar2.f1745c, 4, i6 + 1, i28);
                                bVar2.f1746d -= i28;
                            }
                        }
                        arrayList.set(i11, bVar);
                        if (bVar2.f1746d <= 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            ((a) aVar).k(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 == null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH = null;
                    i6 = bVar.f1744b;
                    i7 = bVar2.f1744b;
                    if (i6 > i7) {
                    }
                    arrayList.set(i11, bVar);
                    if (bVar2.f1746d <= 0) {
                    }
                    if (bVarH != null) {
                    }
                    if (bVarH2 == null) {
                    }
                }
            } else {
                int i29 = bVar.f1746d;
                int i30 = bVar2.f1744b;
                int i31 = i29 < i30 ? -1 : 0;
                int i32 = bVar.f1744b;
                if (i32 < i30) {
                    i31++;
                }
                if (i30 <= i32) {
                    bVar.f1744b = i32 + bVar2.f1746d;
                }
                int i33 = bVar2.f1744b;
                if (i33 <= i29) {
                    bVar.f1746d = i29 + bVar2.f1746d;
                }
                bVar2.f1744b = i33 + i31;
                arrayList.set(size, bVar2);
                arrayList.set(i11, bVar);
            }
        }
        int size2 = arrayList.size();
        int i34 = 0;
        while (i34 < size2) {
            b bVarH3 = arrayList.get(i34);
            int i35 = bVarH3.f1743a;
            if (i35 != 1) {
                InterfaceC0013a interfaceC0013a = this.f1741d;
                if (i35 == 2) {
                    int i36 = bVarH3.f1744b;
                    int i37 = bVarH3.f1746d + i36;
                    int i38 = i36;
                    int i39 = 0;
                    byte b7 = -1;
                    while (i38 < i37) {
                        if (((w) interfaceC0013a).b(i38) != null || a(i38)) {
                            if (b7 == 0) {
                                d(h(null, 2, i36, i39));
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            b6 = 1;
                        } else {
                            if (b7 == 1) {
                                i(h(null, 2, i36, i39));
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            b6 = 0;
                        }
                        if (z5) {
                            i38 -= i39;
                            i37 -= i39;
                            i39 = 1;
                        } else {
                            i39++;
                        }
                        i38++;
                        b7 = b6;
                    }
                    if (i39 != bVarH3.f1746d) {
                        k(bVarH3);
                        bVarH3 = h(null, 2, i36, i39);
                    }
                    if (b7 == 0) {
                        d(bVarH3);
                    } else {
                        i(bVarH3);
                    }
                } else if (i35 == 4) {
                    int i40 = bVarH3.f1744b;
                    int i41 = bVarH3.f1746d + i40;
                    int i42 = i40;
                    int i43 = 0;
                    byte b8 = -1;
                    while (i40 < i41) {
                        if (((w) interfaceC0013a).b(i40) != null || a(i40)) {
                            if (b8 == 0) {
                                d(h(bVarH3.f1745c, 4, i42, i43));
                                i42 = i40;
                                i43 = 0;
                            }
                            b8 = 1;
                        } else {
                            if (b8 == 1) {
                                i(h(bVarH3.f1745c, 4, i42, i43));
                                i42 = i40;
                                i43 = 0;
                            }
                            b8 = 0;
                        }
                        i43++;
                        i40++;
                    }
                    if (i43 != bVarH3.f1746d) {
                        Object obj = bVarH3.f1745c;
                        k(bVarH3);
                        bVarH3 = h(obj, 4, i42, i43);
                    }
                    if (b8 == 0) {
                        d(bVarH3);
                    } else {
                        i(bVarH3);
                    }
                } else if (i35 == i5) {
                    i(bVarH3);
                }
            } else {
                i(bVarH3);
            }
            i34++;
            i5 = 8;
        }
        arrayList.clear();
    }

    public final void c() {
        b();
        ArrayList<b> arrayList = this.f1739b;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = arrayList.get(i5);
            int i6 = bVar.f1743a;
            InterfaceC0013a interfaceC0013a = this.f1741d;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 == 8) {
                            w wVar = (w) interfaceC0013a;
                            wVar.a(bVar);
                            wVar.e(bVar.f1744b, bVar.f1746d);
                        }
                    } else {
                        w wVar2 = (w) interfaceC0013a;
                        wVar2.a(bVar);
                        wVar2.c(bVar.f1744b, bVar.f1746d, bVar.f1745c);
                    }
                } else {
                    w wVar3 = (w) interfaceC0013a;
                    wVar3.a(bVar);
                    int i7 = bVar.f1744b;
                    int i8 = bVar.f1746d;
                    RecyclerView recyclerView = wVar3.f1882a;
                    recyclerView.N(i7, true, i8);
                    recyclerView.f1573g0 = true;
                    recyclerView.f1568d0.f1666c += i8;
                }
            } else {
                w wVar4 = (w) interfaceC0013a;
                wVar4.a(bVar);
                wVar4.d(bVar.f1744b, bVar.f1746d);
            }
        }
        l(arrayList);
    }
}
