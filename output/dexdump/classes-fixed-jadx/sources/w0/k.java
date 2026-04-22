package w0;

import w0.j;
import w0.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5563a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5564b = true;

    /* JADX WARN: Code restructure failed: missing block: B:290:0x0686, code lost:
    
        r7 = r14.f5547i.u(r7);
        r10 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x030c A[PHI: r12 r19 r29 r30 r31
  0x030c: PHI (r12v31 w0.v) = (r12v26 w0.v), (r12v32 w0.v) binds: [B:223:0x04b2, B:118:0x0307] A[DONT_GENERATE, DONT_INLINE]
  0x030c: PHI (r19v4 w0.m$b) = (r19v2 w0.m$b), (r19v8 w0.m$b) binds: [B:223:0x04b2, B:118:0x0307] A[DONT_GENERATE, DONT_INLINE]
  0x030c: PHI (r29v3 w0.v) = (r29v2 w0.v), (r29v6 w0.v) binds: [B:223:0x04b2, B:118:0x0307] A[DONT_GENERATE, DONT_INLINE]
  0x030c: PHI (r30v19 w0.m$b) = (r30v14 w0.m$b), (r30v20 w0.m$b) binds: [B:223:0x04b2, B:118:0x0307] A[DONT_GENERATE, DONT_INLINE]
  0x030c: PHI (r31v14 w0.z3) = (r31v6 w0.z3), (r31v15 w0.z3) binds: [B:223:0x04b2, B:118:0x0307] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05a5 A[LOOP:1: B:14:0x004d->B:260:0x05a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x05a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x093c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(m mVar, double d5) {
        int i5;
        boolean z5;
        double d6;
        boolean z6;
        k kVar;
        int i6;
        double d7;
        double d8;
        double d9;
        boolean z7;
        int i7;
        boolean z8;
        boolean z9;
        double d10;
        double d11;
        boolean z10;
        z3 z3VarC;
        z3 z3Var;
        boolean z11;
        int iA;
        int i8;
        int iA2;
        int i9;
        m.b bVar;
        v vVar;
        z3 z3VarC2;
        boolean z12;
        z3 z3Var2;
        v vVar2;
        m.b bVar2;
        v vVar3;
        int iC;
        int iC2;
        int iC3;
        v vVar4;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        double d12;
        int i11;
        int[] iArr;
        int[] iArr2;
        int i12;
        double d13;
        int i13;
        double d14;
        int iF;
        b bVar3;
        int i14;
        int i15;
        s3 s3Var;
        int i16;
        e eVar;
        int i17;
        int iG;
        k kVar2 = new k();
        kVar2.f5563a = mVar;
        kVar2.f5564b = true;
        double d15 = 2.0d;
        double dSqrt = Math.sqrt(2.0d) * 2.0d * d5;
        double dSqrt2 = Math.sqrt(2.0d) * d5;
        double d16 = 1.00001d * dSqrt2;
        double d17 = dSqrt2 * 1.000001d;
        m mVar2 = kVar2.f5563a;
        int i18 = mVar2.f5608a + 10;
        int i19 = i18 > 30 ? 1000 : i18 * i18;
        int iS = mVar2.f5609b;
        while (true) {
            i5 = -1;
            if (iS == -1) {
                z5 = false;
                break;
            } else if (!q.p(mVar2.q(iS))) {
                z5 = true;
                break;
            } else {
                iS = mVar2.s(iS);
                i19 = i19;
                d15 = 2.0d;
            }
        }
        int i20 = 0;
        while (i20 <= i19) {
            m mVar3 = kVar2.f5563a;
            j jVar = new j();
            jVar.f5547i = mVar3;
            double d18 = d16;
            jVar.f5541b = dSqrt * dSqrt;
            double d19 = dSqrt * d15;
            jVar.f5542c = d19;
            jVar.f5543d = 1.0d / d19;
            int i21 = mVar3.f5608a;
            o oVarL = mVar3.l();
            double d20 = oVarL.f5666a;
            double d21 = d17;
            double d22 = oVarL.f5667c;
            jVar.f5540a = new s3(d20, d22);
            int i22 = i19;
            double dMax = Math.max(oVarL.f5669e - d22, oVarL.f5668d - d20) / ((double) 2147483646);
            if (jVar.f5542c < dMax) {
                jVar.f5542c = dMax;
                jVar.f5543d = 1.0d / dMax;
            }
            u uVar = new u();
            jVar.f5548j = uVar;
            int i23 = 3;
            uVar.f5738b.g((jVar.f5547i.f5608a / 3) + 1);
            jVar.f5548j.f5737a.g((jVar.f5547i.f5608a / 3) + 1);
            jVar.f5545g = jVar.f5547i.j();
            jVar.f5546h = jVar.f5547i.j();
            j.a aVar = new j.a(jVar.f5547i, jVar.f5540a, jVar.f5543d, jVar.f5545g);
            jVar.f5549k = aVar;
            s sVar = new s((i21 * 4) / 3, aVar);
            jVar.f5550l = sVar;
            int i24 = jVar.f5547i.f5608a;
            int iMin = Math.min(sVar.f5726a.f5460c, i24);
            u uVar2 = sVar.f5728c;
            uVar2.f5738b.g(iMin);
            uVar2.f5737a.g(i24);
            int iS2 = jVar.f5547i.f5609b;
            while (iS2 != i5) {
                int i25 = i22;
                double d23 = dSqrt;
                double d24 = d18;
                double d25 = d21;
                k kVar3 = kVar2;
                boolean z16 = z5;
                int i26 = i20;
                for (int iM = jVar.f5547i.m(iS2); iM != -1; iM = jVar.f5547i.t(iM)) {
                    int iN = jVar.f5547i.n(iM);
                    int iY = jVar.f5547i.y(iM);
                    int iU = iN;
                    for (int i27 = 0; i27 < iY; i27++) {
                        int iA3 = jVar.f5549k.a(iU);
                        jVar.f5547i.n0(iU, jVar.f5545g, iA3);
                        s sVar2 = jVar.f5550l;
                        int[] iArr3 = sVar2.f5727b;
                        int length = iA3 % (iArr3.length << 5);
                        int i28 = length >> 5;
                        iArr3[i28] = (1 << (length & 31)) | iArr3[i28];
                        e eVar2 = sVar2.f5726a;
                        int i29 = iA3 % eVar2.f5460c;
                        int iC4 = eVar2.f5459a[i29];
                        u uVar3 = sVar2.f5728c;
                        if (iC4 == -1) {
                            iC4 = uVar3.c();
                            eVar2.f5459a[i29] = iC4;
                        }
                        uVar3.a(iC4, iU);
                        iU = jVar.f5547i.u(iU);
                    }
                }
                iS2 = jVar.f5547i.s(iS2);
                z5 = z16;
                i20 = i26;
                kVar2 = kVar3;
                i22 = i25;
                dSqrt = d23;
                d21 = d25;
                d18 = d24;
                i23 = 3;
                i5 = -1;
            }
            e eVar3 = new e(0);
            eVar3.r(10);
            int iS3 = jVar.f5547i.f5609b;
            boolean z17 = false;
            while (iS3 != i5) {
                int i30 = i22;
                double d26 = dSqrt;
                double d27 = d18;
                double d28 = d21;
                k kVar4 = kVar2;
                boolean z18 = z5;
                int i31 = i20;
                int iM2 = jVar.f5547i.m(iS3);
                while (iM2 != -1) {
                    int iN2 = jVar.f5547i.n(iM2);
                    int iY2 = jVar.f5547i.y(iM2);
                    boolean z19 = z17;
                    int iU2 = iN2;
                    int i32 = 0;
                    while (i32 < iY2) {
                        if (jVar.f5547i.E(iU2, jVar.f5546h) == -2) {
                            iU2 = jVar.f5547i.u(iU2);
                            i10 = iM2;
                            i11 = iY2;
                            d12 = d27;
                        } else {
                            int iE = jVar.f5547i.E(iU2, jVar.f5545g);
                            s sVar3 = jVar.f5550l;
                            e eVar4 = sVar3.f5726a;
                            int i33 = iE % eVar4.f5460c;
                            int i34 = eVar4.f5459a[i33];
                            if (i34 == -1) {
                                throw new IllegalArgumentException();
                            }
                            u uVar4 = sVar3.f5728c;
                            i10 = iM2;
                            int iG2 = uVar4.g(i34);
                            int i35 = -1;
                            for (int i36 = -1; iG2 != i36; i36 = -1) {
                                int i37 = i32;
                                int i38 = iY2;
                                double d29 = d27;
                                int i39 = iS3;
                                int iF2 = uVar4.f(iG2);
                                int i40 = uVar4.i(iG2);
                                if (iF2 == iU2) {
                                    uVar4.d(i34, i35, iG2);
                                    if (uVar4.g(i34) == -1) {
                                        uVar4.e(i34);
                                        eVar4.f5459a[i33] = -1;
                                    }
                                } else {
                                    i35 = iG2;
                                }
                                iG2 = i40;
                                d27 = d29;
                                iY2 = i38;
                                i32 = i37;
                                iS3 = i39;
                            }
                            boolean z20 = z19;
                            while (true) {
                                s3 s3Var2 = new s3();
                                jVar.f5547i.G(iU2, s3Var2);
                                double d30 = s3Var2.f5730a;
                                s3 s3Var3 = jVar.f5540a;
                                double d31 = d30 - s3Var3.f5730a;
                                double d32 = jVar.f5543d;
                                d12 = d27;
                                i11 = iY2;
                                int i41 = (int) (d31 * d32);
                                int i42 = (int) ((s3Var2.f5731c - s3Var3.f5731c) * d32);
                                int i43 = 0;
                                int i44 = 0;
                                while (true) {
                                    iArr = jVar.f;
                                    iArr2 = jVar.f5544e;
                                    if (i43 > 1) {
                                        break;
                                    }
                                    int i45 = i32;
                                    int i46 = iU2;
                                    int i47 = iS3;
                                    boolean z21 = z20;
                                    for (int i48 = 0; i48 <= 1; i48++) {
                                        int iN3 = c.a.N(c.a.L(i41 + i43), i42 + i48);
                                        s sVar4 = jVar.f5550l;
                                        int[] iArr4 = sVar4.f5727b;
                                        int length2 = iN3 % (iArr4.length << 5);
                                        if ((iArr4[length2 >> 5] & (1 << (length2 & 31))) == 0) {
                                            i17 = -1;
                                        } else {
                                            e eVar5 = sVar4.f5726a;
                                            int i49 = eVar5.f5459a[iN3 % eVar5.f5460c];
                                            i17 = -1;
                                            if (i49 != -1) {
                                                iG = sVar4.f5728c.g(i49);
                                            }
                                            if (iG == i17) {
                                                iArr2[i44] = iG;
                                                iArr[i44] = iN3;
                                                i44++;
                                            }
                                        }
                                        iG = -1;
                                        if (iG == i17) {
                                        }
                                    }
                                    i43++;
                                    z20 = z21;
                                    iU2 = i46;
                                    i32 = i45;
                                    iS3 = i47;
                                }
                                int i50 = i44 - 1;
                                int i51 = i44;
                                for (i12 = 1; i50 >= i12; i12 = 1) {
                                    int i52 = i32;
                                    int i53 = iU2;
                                    int i54 = iS3;
                                    boolean z22 = z20;
                                    int i55 = iArr2[i50];
                                    int i56 = i50 - 1;
                                    int i57 = i56;
                                    while (true) {
                                        if (i57 >= 0) {
                                            if (i55 == iArr2[i57]) {
                                                iArr[i57] = -1;
                                                i51--;
                                                if (i50 != i51) {
                                                    iArr[i50] = iArr[i51];
                                                    iArr2[i50] = iArr2[i51];
                                                }
                                            } else {
                                                i57--;
                                            }
                                        }
                                    }
                                    z20 = z22;
                                    i50 = i56;
                                    iU2 = i53;
                                    i32 = i52;
                                    iS3 = i54;
                                }
                                int i58 = iU2;
                                int i59 = 0;
                                while (i59 < i51) {
                                    e eVar6 = eVar3;
                                    int i60 = i32;
                                    int i61 = iS3;
                                    boolean z23 = z20;
                                    int i62 = iArr[i59];
                                    int i63 = iArr2[i59];
                                    s3 s3Var4 = new s3();
                                    while (i63 != -1) {
                                        int iF3 = jVar.f5550l.f5728c.f(i63);
                                        if (i58 == iF3 || !(i62 == -1 || jVar.f5547i.E(iF3, jVar.f5545g) == i62)) {
                                            i14 = i62;
                                            i15 = i59;
                                            s3Var = s3Var4;
                                            i16 = iU2;
                                        } else {
                                            jVar.f5547i.G(iF3, s3Var4);
                                            double d33 = s3Var2.f5730a;
                                            double d34 = s3Var2.f5731c;
                                            i15 = i59;
                                            i14 = i62;
                                            s3Var = s3Var4;
                                            i16 = iU2;
                                            double d35 = d33 - s3Var4.f5730a;
                                            double d36 = d34 - s3Var4.f5731c;
                                            if ((d36 * d36) + (d35 * d35) <= jVar.f5541b) {
                                                eVar = eVar6;
                                                eVar.m(i63);
                                            }
                                            i63 = jVar.f5550l.f5728c.i(i63);
                                            eVar6 = eVar;
                                            i59 = i15;
                                            i62 = i14;
                                            i58 = i16;
                                            iU2 = i58;
                                            s3Var4 = s3Var;
                                        }
                                        eVar = eVar6;
                                        i63 = jVar.f5550l.f5728c.i(i63);
                                        eVar6 = eVar;
                                        i59 = i15;
                                        i62 = i14;
                                        i58 = i16;
                                        iU2 = i58;
                                        s3Var4 = s3Var;
                                    }
                                    i59++;
                                    z20 = z23;
                                    i32 = i60;
                                    iS3 = i61;
                                    eVar3 = eVar6;
                                }
                                int i64 = eVar3.f5460c;
                                if (i64 == 0) {
                                    break;
                                }
                                int i65 = 0;
                                boolean z24 = false;
                                while (i65 < i64) {
                                    int i66 = eVar3.f5459a[i65];
                                    int iF4 = jVar.f5550l.f5728c.f(i66);
                                    s sVar5 = jVar.f5550l;
                                    int iF5 = sVar5.f5728c.f(i66);
                                    j.a aVar2 = (j.a) sVar5.f5729d;
                                    int iE2 = aVar2.f5551a.E(iF5, aVar2.f5555e);
                                    e eVar7 = sVar5.f5726a;
                                    int i67 = iE2 % eVar7.f5460c;
                                    int i68 = eVar7.f5459a[i67];
                                    int i69 = -1;
                                    if (i68 == -1) {
                                        throw new IllegalArgumentException();
                                    }
                                    u uVar5 = sVar5.f5728c;
                                    int i70 = i32;
                                    int i71 = iS3;
                                    int iG3 = uVar5.g(i68);
                                    int i72 = -1;
                                    while (iG3 != i69) {
                                        if (iG3 == i66) {
                                            uVar5.d(i68, i72, iG3);
                                            if (uVar5.g(i68) == i69) {
                                                uVar5.e(i68);
                                                eVar7.f5459a[i67] = i69;
                                            }
                                            i65++;
                                            boolean z25 = i65 == i64;
                                            int iE3 = jVar.f5547i.E(iU2, jVar.f5546h);
                                            int iE4 = jVar.f5547i.E(iF4, jVar.f5546h);
                                            if (iE3 == -1) {
                                                iE3 = jVar.f5548j.c();
                                                jVar.f5548j.a(iE3, iU2);
                                                jVar.f5547i.n0(iU2, jVar.f5546h, iE3);
                                            }
                                            if (iE4 == -1) {
                                                jVar.f5548j.a(iE3, iF4);
                                            } else {
                                                jVar.f5548j.b(iE3, iE4);
                                            }
                                            jVar.f5547i.n0(iF4, jVar.f5546h, -2);
                                            s3 s3Var5 = new s3();
                                            jVar.f5547i.G(iU2, s3Var5);
                                            s3 s3Var6 = new s3();
                                            jVar.f5547i.G(iF4, s3Var6);
                                            m mVar4 = jVar.f5547i;
                                            int iF6 = mVar4.F(iU2);
                                            b bVar4 = mVar4.f5617k;
                                            double d37 = (bVar4 == null || iF6 >= bVar4.f5405c) ? 1.0d : bVar4.f5404a[iF6];
                                            m mVar5 = jVar.f5547i;
                                            int iF7 = mVar5.F(iF4);
                                            b bVar5 = mVar5.f5617k;
                                            double d38 = (bVar5 == null || iF7 >= bVar5.f5405c) ? 1.0d : bVar5.f5404a[iF7];
                                            double d39 = d37 + d38;
                                            boolean z26 = z20;
                                            double d40 = s3Var5.f5730a;
                                            int i73 = i64;
                                            e eVar8 = eVar3;
                                            double d41 = s3Var6.f5730a;
                                            if (d40 != d41) {
                                                d13 = ((d41 * d38) + (d40 * d37)) / d39;
                                                i13 = 1;
                                            } else {
                                                d13 = d40;
                                                i13 = 0;
                                            }
                                            double d42 = s3Var5.f5731c;
                                            double d43 = s3Var6.f5731c;
                                            if (d42 != d43) {
                                                i13++;
                                                d14 = ((d43 * d38) + (d42 * d37)) / d39;
                                            } else {
                                                d14 = d42;
                                            }
                                            if (i13 > 0) {
                                                jVar.f5547i.o0(iU2, d13, d14);
                                            }
                                            m mVar6 = jVar.f5547i;
                                            mVar6.getClass();
                                            if (d39 < 1.0d) {
                                                d39 = 1.0d;
                                            }
                                            if (mVar6.f5617k != null) {
                                                iF = mVar6.F(iU2);
                                                bVar3 = mVar6.f5617k;
                                                if (iF >= bVar3.f5405c) {
                                                    bVar3.h(iF + 1, 1.0d);
                                                }
                                                mVar6.f5617k.f5404a[iF] = d39;
                                            } else if (d39 != 1.0d) {
                                                mVar6.f5617k = new b(mVar6.f.f, 1.0d);
                                                iF = mVar6.F(iU2);
                                                bVar3 = mVar6.f5617k;
                                                if (iF >= bVar3.f5405c) {
                                                }
                                                mVar6.f5617k.f5404a[iF] = d39;
                                            }
                                            boolean z27 = i13 != 0;
                                            if (z25) {
                                                jVar.f5547i.n0(iU2, jVar.f5545g, jVar.f5549k.a(iU2));
                                            }
                                            z24 |= z27;
                                            z20 = z26;
                                            i32 = i70;
                                            iS3 = i71;
                                            eVar3 = eVar8;
                                            i64 = i73;
                                        } else {
                                            z20 = z20;
                                            i72 = iG3;
                                            i69 = -1;
                                            iG3 = uVar5.i(iG3);
                                            i64 = i64;
                                        }
                                    }
                                    throw new IllegalArgumentException();
                                }
                                z20 |= z24;
                                eVar3.t();
                                if (!z24) {
                                    break;
                                }
                                d27 = d12;
                                iY2 = i11;
                            }
                        }
                        i32++;
                        iM2 = i10;
                        d27 = d12;
                        iY2 = i11;
                        i23 = 3;
                    }
                    iM2 = jVar.f5547i.t(iM2);
                    z17 = z19;
                }
                iS3 = jVar.f5547i.s(iS3);
                z5 = z18;
                i20 = i31;
                kVar2 = kVar4;
                i22 = i30;
                d21 = d28;
                i5 = -1;
                d18 = d27;
                dSqrt = d26;
            }
            if (z17) {
                s3 s3Var7 = new s3();
                for (int iD = jVar.f5548j.f5739c; iD != i5; iD = jVar.f5548j.f5738b.d(iD, i23)) {
                    int iG4 = jVar.f5548j.g(iD);
                    jVar.f5547i.G(jVar.f5548j.f(iG4), s3Var7);
                    while (true) {
                        iG4 = jVar.f5548j.i(iG4);
                        if (iG4 == i5) {
                            break;
                        } else {
                            jVar.f5547i.p0(jVar.f5548j.f(iG4), s3Var7);
                        }
                    }
                }
            }
            jVar.f5550l = null;
            jVar.f5549k = null;
            jVar.f5547i.R(jVar.f5545g);
            jVar.f5547i.R(jVar.f5546h);
            if (kVar2.f5564b) {
                kVar2.f5563a.k(dSqrt);
            }
            if (i20 == 0 || z5) {
                d6 = d21;
            } else {
                m mVar7 = kVar2.f5563a;
                int iS4 = mVar7.f5609b;
                while (true) {
                    if (iS4 == i5) {
                        z14 = false;
                        break;
                    }
                    if (q.p(mVar7.q(iS4))) {
                        z14 = true;
                        break;
                    }
                    iS4 = mVar7.s(iS4);
                }
                if (z14) {
                    l lVar = new l();
                    lVar.f5598a = mVar7;
                    d6 = d21;
                    lVar.f5599b = d6;
                    lVar.f5602e = true;
                    if (!lVar.a()) {
                        m4 m4Var = new m4();
                        m4Var.a();
                        mVar7.e(m4Var);
                        l lVar2 = new l();
                        lVar2.f5598a = mVar7;
                        lVar2.f5599b = d6;
                        lVar2.f5602e = true;
                        boolean zA = lVar2.a();
                        m4Var.a();
                        mVar7.e(m4Var);
                        if (zA) {
                        }
                        if (!z15) {
                            kVar = kVar2;
                            i6 = i22;
                            d7 = dSqrt;
                            d8 = d6;
                            d9 = d18;
                            z8 = false;
                        }
                        z7 = z5;
                        i7 = i20;
                        if (!z8) {
                            return;
                        }
                        i20 = i7 + 1;
                        d16 = d9;
                        z5 = z7;
                        kVar2 = kVar;
                        i19 = i6;
                        dSqrt = d7;
                        d17 = d8;
                        d15 = 2.0d;
                        i5 = -1;
                    }
                    z15 = true;
                    if (!z15) {
                    }
                    z7 = z5;
                    i7 = i20;
                    if (!z8) {
                    }
                } else {
                    d6 = d21;
                }
                z15 = false;
                if (!z15) {
                }
                z7 = z5;
                i7 = i20;
                if (!z8) {
                }
            }
            m mVar8 = kVar2.f5563a;
            mVar8.l();
            int iS5 = mVar8.f5609b;
            while (true) {
                if (iS5 == i5) {
                    z6 = false;
                    break;
                }
                if (q.p(mVar8.q(iS5))) {
                    z6 = true;
                    break;
                }
                iS5 = mVar8.s(iS5);
            }
            if (!z6) {
                kVar = kVar2;
                i6 = i22;
                z9 = false;
            } else if (mVar8.f5608a < 15) {
                m.b bVarO = mVar8.O();
                v vVar5 = new v();
                v vVar6 = new v();
                o oVar = new o();
                oVar.n();
                o oVar2 = new o();
                oVar2.n();
                t3 t3Var = new t3();
                b4 b4Var = new b4();
                kVar = kVar2;
                i6 = i22;
                int iA4 = bVarO.a();
                int i74 = -1;
                z9 = false;
                while (iA4 != i74) {
                    double d44 = dSqrt;
                    if ((mVar8.q(bVarO.f5627b) & 32) != 0) {
                        d10 = d6;
                        d11 = d18;
                        z10 = z5;
                        z3VarC = null;
                    } else {
                        z3VarC = mVar8.C(iA4);
                        if (z3VarC == null) {
                            z3VarC = !mVar8.N(iA4, vVar5) ? null : vVar5;
                        }
                        if (z3VarC == null) {
                            d10 = d6;
                            d11 = d18;
                            z10 = z5;
                        } else {
                            z3VarC.r(oVar);
                            d11 = d18;
                            oVar.e(d11, d11);
                            if (z3VarC.M(d11)) {
                                z10 = z5;
                                d10 = d6;
                                if (z3VarC.M(0.0d)) {
                                    z11 = true;
                                    z3Var = null;
                                    m.b bVar6 = new m.b(bVarO);
                                    iA = bVar6.a();
                                    z3 z3Var3 = z3Var;
                                    if (iA != -1) {
                                        iA = bVar6.a();
                                    }
                                    int i75 = i20;
                                    iA2 = iA;
                                    z3 z3Var4 = z3Var3;
                                    i9 = i75;
                                    for (i8 = -1; iA2 != i8; i8 = -1) {
                                        if ((mVar8.q(bVar6.f5627b) & 32) != 0) {
                                            bVar = bVarO;
                                            vVar = vVar5;
                                            z3VarC2 = null;
                                        } else {
                                            z3VarC2 = mVar8.C(iA2);
                                            if (z3VarC2 == null) {
                                                z3VarC2 = !mVar8.N(iA2, vVar6) ? null : vVar6;
                                            }
                                            if (z3VarC2 == null) {
                                                bVar = bVarO;
                                                vVar = vVar5;
                                            } else {
                                                z3VarC2.r(oVar2);
                                                if (z3VarC2.M(d11)) {
                                                    bVar = bVarO;
                                                    vVar = vVar5;
                                                    if (z3VarC2.M(0.0d)) {
                                                        z12 = true;
                                                        z3VarC2 = null;
                                                        if (z3Var4 != null || z3VarC2 == null) {
                                                            v vVar7 = vVar6;
                                                            int iU3 = iA2;
                                                            t3 t3Var2 = b4Var.f5417h;
                                                            if (z3Var4 == null) {
                                                                s3 s3Var8 = new s3();
                                                                mVar8.G(iU3, s3Var8);
                                                                if (oVar.d(s3Var8)) {
                                                                    b4Var.h(z3Var4);
                                                                    mVar8.f.G(mVar8.F(iU3), t3Var);
                                                                    b4Var.d(d11, t3Var, false);
                                                                    iC3 = b4Var.c(0);
                                                                    z3Var2 = z3Var4;
                                                                    if (iC3 > 0) {
                                                                        mVar8.s0(iA4, b4Var, 0, true);
                                                                        if (z12) {
                                                                            int iU4 = mVar8.u(iU3);
                                                                            int i76 = -1;
                                                                            int i77 = -1;
                                                                            while (iU4 != i77 && iU4 != iU3) {
                                                                                z3 z3VarC3 = mVar8.C(iU4);
                                                                                v vVar8 = vVar7;
                                                                                if (z3VarC3 == null) {
                                                                                    z3VarC3 = !mVar8.N(iU4, vVar8) ? null : vVar8;
                                                                                }
                                                                                bVar2 = bVar6;
                                                                                vVar4 = vVar8;
                                                                                if (z3VarC3 == null || !z3VarC3.M(0.0d)) {
                                                                                    break;
                                                                                }
                                                                                bVar6 = bVar2;
                                                                                vVar7 = vVar4;
                                                                                i77 = -1;
                                                                                i76 = iU4;
                                                                                iU4 = mVar8.u(iU4);
                                                                            }
                                                                            vVar4 = vVar7;
                                                                            bVar2 = bVar6;
                                                                            iU4 = i76;
                                                                            while (iU3 != -1) {
                                                                                mVar8.i0(iU3, t3Var2);
                                                                                if (iU3 == iU4) {
                                                                                    break;
                                                                                } else {
                                                                                    iU3 = mVar8.u(iU3);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            vVar4 = vVar7;
                                                                            bVar2 = bVar6;
                                                                            mVar8.i0(iU3, t3Var2);
                                                                        }
                                                                    } else {
                                                                        vVar4 = vVar7;
                                                                        bVar2 = bVar6;
                                                                    }
                                                                    b4Var.a();
                                                                    vVar3 = vVar4;
                                                                    iC2 = iC3;
                                                                    iC = 0;
                                                                    if (iC + iC2 == 0) {
                                                                        if (iC2 != 0) {
                                                                            z3 z3VarC4 = mVar8.C(iA4);
                                                                            vVar5 = vVar;
                                                                            if (z3VarC4 != null) {
                                                                                z3VarC4.r(oVar);
                                                                            } else if (mVar8.N(iA4, vVar5)) {
                                                                                vVar5.r(oVar);
                                                                                z3VarC4 = vVar5;
                                                                            } else {
                                                                                z3Var2 = z3VarC4;
                                                                            }
                                                                            if (z3VarC4.M(d11)) {
                                                                                break;
                                                                            } else {
                                                                                z3Var2 = z3VarC4;
                                                                            }
                                                                        } else {
                                                                            vVar5 = vVar;
                                                                        }
                                                                        z9 = true;
                                                                    } else {
                                                                        vVar5 = vVar;
                                                                    }
                                                                } else {
                                                                    z3Var2 = z3Var4;
                                                                    vVar2 = vVar7;
                                                                    bVar2 = bVar6;
                                                                }
                                                            } else {
                                                                z3Var2 = z3Var4;
                                                                vVar2 = vVar7;
                                                                bVar2 = bVar6;
                                                                if (z3VarC2 != null) {
                                                                    s3 s3Var9 = new s3();
                                                                    mVar8.G(iA4, s3Var9);
                                                                    oVar2.e(d11, d11);
                                                                    if (oVar2.d(s3Var9)) {
                                                                        b4Var.h(z3VarC2);
                                                                        mVar8.f.G(mVar8.F(iA4), t3Var);
                                                                        b4Var.d(d11, t3Var, false);
                                                                        int iC5 = b4Var.c(0);
                                                                        if (iC5 > 0) {
                                                                            mVar8.s0(iU3, b4Var, 0, true);
                                                                            if (z11) {
                                                                                int iU5 = mVar8.u(iA4);
                                                                                int i78 = -1;
                                                                                int i79 = -1;
                                                                                while (iU5 != i79 && iU5 != iA4) {
                                                                                    z3 z3VarC5 = mVar8.C(iU5);
                                                                                    vVar3 = vVar2;
                                                                                    if (z3VarC5 == null) {
                                                                                        z3VarC5 = !mVar8.N(iU5, vVar3) ? null : vVar3;
                                                                                    }
                                                                                    if (z3VarC5 == null || !z3VarC5.M(0.0d)) {
                                                                                        break;
                                                                                    }
                                                                                    vVar2 = vVar3;
                                                                                    i79 = -1;
                                                                                    i78 = iU5;
                                                                                    iU5 = mVar8.u(iU5);
                                                                                }
                                                                                vVar3 = vVar2;
                                                                                iU5 = i78;
                                                                                for (int iU6 = iA4; iU6 != -1; iU6 = mVar8.u(iU6)) {
                                                                                    mVar8.i0(iU6, t3Var2);
                                                                                    if (iU6 == iU5) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                vVar3 = vVar2;
                                                                                mVar8.i0(iA4, t3Var2);
                                                                            }
                                                                        } else {
                                                                            vVar3 = vVar2;
                                                                        }
                                                                        b4Var.a();
                                                                        iC = iC5;
                                                                        iC2 = 0;
                                                                        if (iC + iC2 == 0) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    vVar5 = vVar;
                                                                    vVar3 = vVar2;
                                                                }
                                                            }
                                                            vVar3 = vVar2;
                                                            iC3 = 0;
                                                            iC2 = iC3;
                                                            iC = 0;
                                                            if (iC + iC2 == 0) {
                                                            }
                                                        } else {
                                                            double d45 = oVar.f5666a;
                                                            int i80 = iA2;
                                                            v vVar9 = vVar6;
                                                            double d46 = oVar2.f5666a;
                                                            if (d45 > d46 ? oVar2.f5668d < d45 : oVar.f5668d < d46) {
                                                                z13 = false;
                                                                if (z13) {
                                                                    z3Var2 = z3Var4;
                                                                    vVar3 = vVar9;
                                                                    bVar2 = bVar6;
                                                                    iC3 = 0;
                                                                    iC2 = iC3;
                                                                    iC = 0;
                                                                    if (iC + iC2 == 0) {
                                                                    }
                                                                } else {
                                                                    b4Var.h(z3Var4);
                                                                    b4Var.h(z3VarC2);
                                                                    b4Var.e(d11, false);
                                                                    iC2 = b4Var.c(0);
                                                                    iC = b4Var.c(1);
                                                                    if (iC2 + iC > 0) {
                                                                        mVar8.s0(iA4, b4Var, 0, true);
                                                                        mVar8.s0(i80, b4Var, 1, true);
                                                                    }
                                                                    b4Var.a();
                                                                    z3Var2 = z3Var4;
                                                                    vVar3 = vVar9;
                                                                    bVar2 = bVar6;
                                                                    if (iC + iC2 == 0) {
                                                                    }
                                                                }
                                                            } else {
                                                                double d47 = oVar.f5667c;
                                                                double d48 = oVar2.f5667c;
                                                                if (d47 > d48 ? oVar2.f5669e >= d47 : oVar.f5669e >= d48) {
                                                                    z13 = true;
                                                                }
                                                                if (z13) {
                                                                }
                                                            }
                                                        }
                                                        iA2 = bVar2.a();
                                                        vVar6 = vVar3;
                                                        bVarO = bVar;
                                                        bVar6 = bVar2;
                                                        z3Var4 = z3Var2;
                                                    }
                                                } else {
                                                    bVar = bVarO;
                                                    vVar = vVar5;
                                                }
                                            }
                                            bVar2 = bVar6;
                                            z3Var2 = z3Var4;
                                            vVar3 = vVar6;
                                            vVar5 = vVar;
                                            iA2 = bVar2.a();
                                            vVar6 = vVar3;
                                            bVarO = bVar;
                                            bVar6 = bVar2;
                                            z3Var4 = z3Var2;
                                        }
                                        z12 = false;
                                        if (z3Var4 != null) {
                                            v vVar72 = vVar6;
                                            int iU32 = iA2;
                                            t3 t3Var22 = b4Var.f5417h;
                                            if (z3Var4 == null) {
                                            }
                                            vVar3 = vVar2;
                                            iC3 = 0;
                                            iC2 = iC3;
                                            iC = 0;
                                            if (iC + iC2 == 0) {
                                            }
                                        }
                                        iA2 = bVar2.a();
                                        vVar6 = vVar3;
                                        bVarO = bVar;
                                        bVar6 = bVar2;
                                        z3Var4 = z3Var2;
                                    }
                                    bVar = bVarO;
                                    vVar3 = vVar6;
                                    iA4 = bVar.a();
                                    vVar6 = vVar3;
                                    z5 = z10;
                                    i20 = i9;
                                    bVarO = bVar;
                                    d6 = d10;
                                    i74 = -1;
                                    d18 = d11;
                                    dSqrt = d44;
                                }
                            } else {
                                z10 = z5;
                                d10 = d6;
                            }
                        }
                        i9 = i20;
                        bVar = bVarO;
                        vVar3 = vVar6;
                        iA4 = bVar.a();
                        vVar6 = vVar3;
                        z5 = z10;
                        i20 = i9;
                        bVarO = bVar;
                        d6 = d10;
                        i74 = -1;
                        d18 = d11;
                        dSqrt = d44;
                    }
                    z3Var = z3VarC;
                    z11 = false;
                    m.b bVar62 = new m.b(bVarO);
                    iA = bVar62.a();
                    z3 z3Var32 = z3Var;
                    if (iA != -1) {
                    }
                    int i752 = i20;
                    iA2 = iA;
                    z3 z3Var42 = z3Var32;
                    i9 = i752;
                    while (iA2 != i8) {
                    }
                    bVar = bVarO;
                    vVar3 = vVar6;
                    iA4 = bVar.a();
                    vVar6 = vVar3;
                    z5 = z10;
                    i20 = i9;
                    bVarO = bVar;
                    d6 = d10;
                    i74 = -1;
                    d18 = d11;
                    dSqrt = d44;
                }
            } else {
                kVar = kVar2;
                i6 = i22;
                d7 = dSqrt;
                d8 = d6;
                d9 = d18;
                z7 = z5;
                i7 = i20;
                r3 r3Var = new r3();
                m4 m4Var2 = new m4();
                m4Var2.a();
                mVar8.e(m4Var2);
                r3Var.y(mVar8);
                r3Var.f5716y = false;
                r3Var.f5712u = d9;
                r3Var.f5713v = d9 * d9;
                boolean zC = r3Var.C();
                mVar8.e(m4Var2);
                if (!zC) {
                    e eVar9 = new e(0);
                    eVar9.r(r3Var.f5695a.f5608a);
                    n4 n4Var = r3Var.f5700g;
                    int i81 = n4Var.f5660a;
                    for (int iD2 = i81 == -1 ? -1 : n4Var.f5663d.d(i81, 1); iD2 != -1; iD2 = n4Var.k(iD2)) {
                        eVar9.m(n4Var.i(iD2));
                    }
                    n4Var.f5663d.a(false);
                    n4Var.f5660a = -1;
                    r3Var.f5695a.q0(eVar9.f5460c, eVar9);
                    int i82 = eVar9.f5460c;
                    for (int i83 = 0; i83 < i82; i83++) {
                        int i84 = eVar9.f5459a[i83];
                        r3Var.f5697c.h(r3Var.k(i84), i23, n4Var.a(i84));
                    }
                    r3Var.C();
                }
                int i85 = r3Var.f5715x;
                if (i85 != -1) {
                    r3Var.f5695a.R(i85);
                    r3Var.f5715x = -1;
                }
                r3Var.f5695a = null;
                z8 = r3Var.f5716y;
                if (!z8) {
                }
            }
            d7 = dSqrt;
            d8 = d6;
            d9 = d18;
            z8 = z9;
            z7 = z5;
            i7 = i20;
            if (!z8) {
            }
        }
        throw new r("Internal Error: max number of iterations exceeded");
    }
}
