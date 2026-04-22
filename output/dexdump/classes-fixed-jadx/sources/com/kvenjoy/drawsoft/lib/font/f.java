package com.kvenjoy.drawsoft.lib.font;

import com.kvenjoy.drawsoft.lib.data.ContentAlign;
import com.kvenjoy.drawsoft.lib.data.FontsSetData;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.data.Unit;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList f2524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<String, c> f2525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap<c, Integer> f2526d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static /* synthetic */ int[] f2528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static /* synthetic */ int[] f2529h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f2523a = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f2527e = 96.0f;
    public static final c4.b f = new c4.b();

    public static /* synthetic */ int[] a() {
        int[] iArr = f2529h;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[LineAlign.valuesCustom().length];
        try {
            iArr2[LineAlign.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[LineAlign.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[LineAlign.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[LineAlign.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LineAlign.TAB.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        f2529h = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = f2528g;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[Unit.valuesCustom().length];
        try {
            iArr2[Unit.inch.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[Unit.mm.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        f2528g = iArr2;
        return iArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float c(String str, PageInfo pageInfo, FontsSetData fontsSetData, float f5, float f6, float f7, ArrayList arrayList) {
        j jVarE;
        float f8;
        float fM;
        float fM2;
        c cVarN = n(str);
        if (cVarN == null) {
            return f7;
        }
        float fQ = (f5 / 100.0f) * q(fontsSetData.randomFontSize) * (f6 / cVarN.fontSize);
        a item = cVarN.getItem(str);
        boolean z5 = true;
        if (item != null && (jVarE = item.e()) != null) {
            jVarE.q(q(fontsSetData.randomXScale) * fQ, q(fontsSetData.randomYScale) * fQ);
            if (!pageInfo.disableTrans) {
                jVarE = jVarE.n(fontsSetData.skeletonStrength, fontsSetData.angleStrength, fontsSetData.lengthStrength);
            }
            o2.i iVarI = jVarE.i();
            if (!Float.isNaN(iVarI.f4112c - iVarI.f4110a) && item.f() == 0.0f) {
                float f9 = iVarI.f4110a;
                f8 = f9 < 0.0f ? f7 + (-f9) : f7;
                if (str.length() == 1 && fontsSetData.isSpecialChar(str.charAt(0))) {
                    fM = m(fontsSetData.charsWidthAddLeft) + f8;
                    fM2 = m(fontsSetData.charsWidthAddRight);
                }
                jVarE.s(fM, 0.0f);
                arrayList.add(jVarE);
                cVarN.getItemWidth(item);
                return (q(fontsSetData.randomSpace) * m(pageInfo.space)) + (Float.isNaN(iVarI.f4112c) ? 0.0f : iVarI.f4112c) + fM2 + fM;
            }
            f8 = f7;
            fM = f8;
            fM2 = 0.0f;
            jVarE.s(fM, 0.0f);
            arrayList.add(jVarE);
            cVarN.getItemWidth(item);
            return (q(fontsSetData.randomSpace) * m(pageInfo.space)) + (Float.isNaN(iVarI.f4112c) ? 0.0f : iVarI.f4112c) + fM2 + fM;
        }
        int length = str.length();
        c4.b bVar = f;
        if (length <= 1) {
            float spaceSizePercent = (pageInfo.getSpaceSizePercent() * ((0.3f * f5) / 100.0f) * f6) + f7;
            g gVar = new g(g.f2530b, bVar);
            gVar.f2531a = str;
            bVar.dispatchEvent(gVar);
            return spaceSizePercent;
        }
        int i5 = 0;
        while (true) {
            if (i5 >= str.length()) {
                z5 = false;
                break;
            }
            if (a.h(str.charAt(i5))) {
                break;
            }
            i5++;
        }
        if (z5) {
            g gVar2 = new g(g.f2530b, bVar);
            gVar2.f2531a = str;
            bVar.dispatchEvent(gVar2);
        }
        float fC = f7;
        for (int i6 = 0; i6 < str.length(); i6++) {
            fC = c(String.valueOf(str.charAt(i6)), pageInfo, fontsSetData, f5, f6, fC, arrayList);
        }
        return fC;
    }

    public static j d(char c6, PageInfo pageInfo, float f5, float f6, float f7, float f8, float f9, float f10, FontsSetData fontsSetData) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        c cVarN = n(String.valueOf(c6));
        float fQ = (f5 / 100.0f) * q(fontsSetData.randomFontSize) * (f6 / cVarN.fontSize);
        a item = cVarN.getItem(c6);
        if (item == null) {
            String str = g.f2530b;
            c4.b bVar = f;
            g gVar = new g(str, bVar);
            gVar.f2531a = String.valueOf(c6);
            bVar.dispatchEvent(gVar);
            return null;
        }
        j jVarE = item.e();
        jVarE.q(q(fontsSetData.randomXScale) * fQ, q(fontsSetData.randomYScale) * fQ);
        jVarE.p(q(fontsSetData.randomRotate), 0.0f);
        if (!pageInfo.disableTrans) {
            jVarE = jVarE.n(fontsSetData.skeletonStrength, fontsSetData.angleStrength, fontsSetData.lengthStrength);
        }
        o2.i iVarI = jVarE.i();
        jVarE.s(-iVarI.f4110a, -iVarI.f4111b);
        if (Float.isNaN(iVarI.f4112c - iVarI.f4110a)) {
            return null;
        }
        if (!j(c6, "。，、：,")) {
            if (!j(c6, "？！》）")) {
                if (j(c6, "《（")) {
                    f15 = (((f9 / 2.0f) - (iVarI.f4112c - iVarI.f4110a)) / 2.0f) + f7;
                    f16 = (iVarI.f4113d - iVarI.f4111b) / 2.0f;
                } else if (j(c6, "“")) {
                    f15 = (((f9 / 2.0f) - (iVarI.f4112c - iVarI.f4110a)) / 2.0f) + f7;
                    f16 = iVarI.f4113d - iVarI.f4111b;
                    f8 -= ((f10 / 2.0f) - f16) / 2.0f;
                } else if (j(c6, "”")) {
                    float f17 = iVarI.f4112c - iVarI.f4110a;
                    f13 = (f7 - (((f9 / 2.0f) - f17) / 2.0f)) - f17;
                    f14 = iVarI.f4113d - iVarI.f4111b;
                    f8 -= ((f10 / 2.0f) - f14) / 2.0f;
                } else {
                    f11 = f7 - ((iVarI.f4112c - iVarI.f4110a) / 2.0f);
                    f8 += iVarI.f4111b;
                    f12 = f10 / 4.0f;
                }
                jVarE.s(f15, f8 - f16);
                return jVarE;
            }
            float f18 = iVarI.f4112c - iVarI.f4110a;
            f13 = (f7 - (((f9 / 2.0f) - f18) / 2.0f)) - f18;
            f14 = (iVarI.f4113d - iVarI.f4111b) / 2.0f;
            jVarE.s(f13, f8 - f14);
            return jVarE;
        }
        float f19 = iVarI.f4112c - iVarI.f4110a;
        f11 = (f7 - (((f9 / 2.0f) - f19) / 2.0f)) - f19;
        f12 = ((f10 / 2.0f) - (iVarI.f4113d - iVarI.f4111b)) / 2.0f;
        jVarE.s(f11, f12 + f8);
        return jVarE;
    }

    public static synchronized int e(String str, PageInfo pageInfo, ArrayList arrayList) {
        return f(str, pageInfo, arrayList, null, 0.0f, -1);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:121:0x0384
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SynchronizedRegionMaker.process(SynchronizedRegionMaker.java:87)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:118)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static synchronized int f(java.lang.String r36, com.kvenjoy.drawsoft.lib.data.PageInfo r37, java.util.ArrayList r38, java.util.ArrayList r39, float r40, int r41) {
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kvenjoy.drawsoft.lib.font.f.f(java.lang.String, com.kvenjoy.drawsoft.lib.data.PageInfo, java.util.ArrayList, java.util.ArrayList, float, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0255 A[EDGE_INSN: B:114:0x0255->B:92:0x0255 BREAK  A[LOOP:1: B:34:0x00dd->B:105:0x02ae], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022b A[Catch: all -> 0x02ba, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0016, B:7:0x001a, B:9:0x0026, B:10:0x002a, B:12:0x0036, B:13:0x003a, B:15:0x0077, B:28:0x00a5, B:29:0x00c7, B:31:0x00d0, B:33:0x00d5, B:34:0x00dd, B:37:0x00e5, B:39:0x00ee, B:41:0x0103, B:43:0x0106, B:45:0x010c, B:42:0x0105, B:49:0x0127, B:50:0x0130, B:52:0x0143, B:76:0x0213, B:79:0x021d, B:98:0x0269, B:100:0x0281, B:101:0x028f, B:103:0x02a3, B:81:0x022b, B:85:0x0235, B:55:0x0154, B:57:0x0165, B:59:0x0188, B:61:0x01af, B:62:0x01b9, B:65:0x01cb, B:69:0x01d5, B:71:0x01e7, B:74:0x01fa, B:32:0x00d2), top: B:109:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized int g(String str, PageInfo pageInfo, ArrayList arrayList, ArrayList arrayList2, float f5, int i5, int i6) {
        FontsSetData fontsSetData;
        ArrayList arrayList3;
        int i7;
        float f6;
        float fMax;
        j jVar;
        float f7;
        float f8;
        float f9;
        float spaceSizePercent;
        float f10;
        int i8;
        int i9;
        float f11;
        int i10;
        ArrayList arrayList4;
        float fQ;
        String str2 = str;
        synchronized (f.class) {
            k(pageInfo);
            float f12 = pageInfo.leftGapMax;
            float fB = pageInfo.leftGap;
            if (f12 > fB) {
                fB = o2.d.b(fB, f12);
            }
            float fM = m(fB);
            float f13 = pageInfo.topGapMax;
            float fB2 = pageInfo.topGap;
            if (f13 > fB2) {
                fB2 = o2.d.b(fB2, f13);
            }
            float fM2 = m(fB2);
            float f14 = pageInfo.rightGapMax;
            float fB3 = pageInfo.rightGap;
            if (f14 > fB3) {
                fB3 = o2.d.b(fB3, f14);
            }
            float fM3 = m(fB3);
            float fM4 = m(pageInfo.pageWidth);
            float fM5 = m(pageInfo.lineGap);
            float fM6 = m(pageInfo.space);
            float f15 = pageInfo.fontSize;
            float fM7 = m(pageInfo.pageHeight);
            float fM8 = m(pageInfo.bottomGap);
            float fM9 = m(pageInfo.lineGapOffset);
            int iMax = pageInfo.lineNum;
            FontsSetData fontsSetData2 = (FontsSetData) Storage.getStore(FontsSetData.class);
            if (iMax == 0) {
                iMax = Math.max(1, Math.round(((fM4 - fM) - fM3) / (fM5 + fM9)));
            } else {
                fM5 = (((fM4 - fM) - fM3) - ((iMax + 1) * fM9)) / iMax;
            }
            if (iMax <= 0) {
                return -1;
            }
            int i11 = 0;
            if (arrayList2 != null) {
                int i12 = 0;
                while (i12 <= iMax) {
                    float f16 = (i12 * fM5) + fM;
                    int i13 = iMax;
                    j jVar2 = new j();
                    jVar2.l(f16, fM2);
                    FontsSetData fontsSetData3 = fontsSetData2;
                    float f17 = fM7 - fM8;
                    jVar2.k(f16, f17);
                    float f18 = f16 + fM9;
                    jVar2.l(f18, fM2);
                    jVar2.k(f18, f17);
                    arrayList2.add(jVar2);
                    i12++;
                    iMax = i13;
                    fontsSetData2 = fontsSetData3;
                }
            }
            FontsSetData fontsSetData4 = fontsSetData2;
            int i14 = iMax;
            float f19 = fM7 - fM8;
            float f20 = i5 == 1 ? fM + fM9 : ((fM4 - fM3) - fM5) - fM9;
            float f21 = fM2 + f5;
            ArrayList arrayList5 = new ArrayList();
            int i15 = 0;
            while (true) {
                if (i15 >= str.length()) {
                    break;
                }
                char cCharAt = str2.charAt(i15);
                if (cCharAt == '\n') {
                    fontsSetData = fontsSetData4;
                    float fNextFloat = (o2.d.f4101a.nextFloat() * m(fontsSetData.randomFirstPos)) + fM2;
                    float f22 = fM5 + fM9;
                    f20 = i5 == 2 ? f20 - f22 : f20 + f22;
                    int i16 = i11 + 1;
                    int i17 = i14;
                    if (i16 == i17) {
                        i15++;
                        break;
                    }
                    i11 = i16;
                    i10 = i17;
                    arrayList4 = arrayList5;
                    fQ = fNextFloat;
                    i15++;
                    str2 = str;
                    f21 = fQ;
                    arrayList5 = arrayList4;
                    fontsSetData4 = fontsSetData;
                    i14 = i10;
                } else {
                    int i18 = i14;
                    fontsSetData = fontsSetData4;
                    if (cCharAt == '\f') {
                        i15++;
                        pageInfo.endWithNewPathOut = true;
                        break;
                    }
                    j jVar3 = null;
                    if (Character.isSpaceChar(cCharAt)) {
                        spaceSizePercent = ((f15 * 0.3f) / 100.0f) * fM5 * pageInfo.getSpaceSizePercent();
                    } else if (cCharAt == '\t') {
                        spaceSizePercent = ((f15 * 0.3f) / 100.0f) * fM5;
                    } else {
                        c cVarN = n(String.valueOf(cCharAt));
                        arrayList3 = arrayList5;
                        i7 = i18;
                        float fQ2 = (f15 / 100.0f) * (fM5 / cVarN.fontSize) * q(fontsSetData.randomFontSize);
                        a item = cVarN.getItem(cCharAt);
                        if (item != null) {
                            j jVarE = item.e();
                            f6 = f20;
                            jVarE.q(q(fontsSetData.randomXScale) * fQ2, fQ2 * q(fontsSetData.randomYScale));
                            jVarE.p(q(fontsSetData.randomRotate), 0.0f);
                            if (!pageInfo.disableTrans) {
                                jVarE = jVarE.n(fontsSetData.skeletonStrength, fontsSetData.angleStrength, fontsSetData.lengthStrength);
                            }
                            jVar3 = jVarE;
                            o2.i iVarI = jVar3.i();
                            if (!Float.isNaN(iVarI.f4112c - iVarI.f4110a)) {
                                float f23 = iVarI.f4111b;
                                f8 = f23 < 0.0f ? -f23 : 0.0f;
                                fMax = Math.max(0.0f, f23) + (iVarI.f4113d - f23);
                                if (",，;；.。!！?？>》}}]】)）、……°%：:\\n\\\"'「」。，、：,？！》）《（“”ぁぃぅぇぉっゃゅょゎァィゥェォヵㇰヶㇱㇲッㇳㇴㇵㇶㇷㇸㇹㇺャュョㇻㇼㇽㇾㇿヮ".indexOf(cCharAt) <= -1) {
                                    float f24 = iVarI.f4110a;
                                    f7 = (-f24) - ((iVarI.f4112c - f24) / 2.0f);
                                    jVar = jVar3;
                                    if ((j(cCharAt, ",，;；.。!！?？>》}}]】)）、……°%：:\n\"'") || (i15 > 0 && j(str2.charAt(i15 - 1), ",，;；.。!！?？>》}}]】)）、……°%：:\n\"'"))) && f21 + fMax > f19 && i15 >= i6) {
                                        float fNextFloat2 = (o2.d.f4101a.nextFloat() * fontsSetData.randomFirstPos) + fM2;
                                        f10 = i5 == 2 ? f6 - (fM5 + fM9) : fM5 + fM9 + f6;
                                        i8 = i11 + 1;
                                        i9 = i7;
                                        if (i8 == i9) {
                                            break;
                                        }
                                        i11 = i8;
                                        f11 = fNextFloat2;
                                    } else {
                                        f11 = f21;
                                        i9 = i7;
                                        f10 = f6;
                                    }
                                    if (jVar != null) {
                                        float f25 = (fM5 / 2.0f) + f10 + f7;
                                        float f26 = fontsSetData.randomY;
                                        i10 = i9;
                                        float fB4 = (o2.d.b(-f26, f26) * fM5 * 0.5f) + f25;
                                        float fM10 = f8 + f11;
                                        if (fontsSetData.isSpecialChar(cCharAt)) {
                                            fM10 += m(fontsSetData.charsWidthAddLeft);
                                            fMax += m(fontsSetData.charsWidthAddRight);
                                        }
                                        jVar.s(fB4, fM10);
                                        arrayList.add(jVar);
                                        arrayList4 = arrayList3;
                                        arrayList4.add(jVar);
                                    } else {
                                        i10 = i9;
                                        arrayList4 = arrayList3;
                                    }
                                    fQ = (q(fontsSetData.randomSpace) * fM6) + fMax + f11;
                                    f20 = f10;
                                    i15++;
                                    str2 = str;
                                    f21 = fQ;
                                    arrayList5 = arrayList4;
                                    fontsSetData4 = fontsSetData;
                                    i14 = i10;
                                } else {
                                    f9 = f8;
                                    f8 = f9;
                                    jVar = jVar3;
                                    f7 = 0.0f;
                                    if (j(cCharAt, ",，;；.。!！?？>》}}]】)）、……°%：:\n\"'")) {
                                        float fNextFloat22 = (o2.d.f4101a.nextFloat() * fontsSetData.randomFirstPos) + fM2;
                                        if (i5 == 2) {
                                        }
                                        i8 = i11 + 1;
                                        i9 = i7;
                                        if (i8 == i9) {
                                        }
                                    } else {
                                        float fNextFloat222 = (o2.d.f4101a.nextFloat() * fontsSetData.randomFirstPos) + fM2;
                                        if (i5 == 2) {
                                        }
                                        i8 = i11 + 1;
                                        i9 = i7;
                                        if (i8 == i9) {
                                        }
                                    }
                                    i15++;
                                    str2 = str;
                                    f21 = fQ;
                                    arrayList5 = arrayList4;
                                    fontsSetData4 = fontsSetData;
                                    i14 = i10;
                                }
                            }
                        } else {
                            f6 = f20;
                            String str3 = g.f2530b;
                            c4.b bVar = f;
                            g gVar = new g(str3, bVar);
                            gVar.f2531a = String.valueOf(cCharAt);
                            bVar.dispatchEvent(gVar);
                        }
                        fMax = fM5;
                        jVar = jVar3;
                        f7 = 0.0f;
                        f8 = 0.0f;
                        if (j(cCharAt, ",，;；.。!！?？>》}}]】)）、……°%：:\n\"'")) {
                        }
                        i15++;
                        str2 = str;
                        f21 = fQ;
                        arrayList5 = arrayList4;
                        fontsSetData4 = fontsSetData;
                        i14 = i10;
                    }
                    f6 = f20;
                    i7 = i18;
                    fMax = spaceSizePercent;
                    f9 = 0.0f;
                    arrayList3 = arrayList5;
                    f8 = f9;
                    jVar = jVar3;
                    f7 = 0.0f;
                    if (j(cCharAt, ",，;；.。!！?？>》}}]】)）、……°%：:\n\"'")) {
                    }
                    i15++;
                    str2 = str;
                    f21 = fQ;
                    arrayList5 = arrayList4;
                    fontsSetData4 = fontsSetData;
                    i14 = i10;
                }
            }
            return i15;
        }
    }

    public static synchronized void h(String str, PageInfo pageInfo, ArrayList arrayList) {
        g(str, pageInfo, arrayList, null, 0.0f, 2, -1);
    }

    public static int i(c cVar) {
        return f2526d.get(cVar).intValue();
    }

    public static boolean j(char c6, String str) {
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            if (str.charAt(i5) == c6) {
                return true;
            }
        }
        return false;
    }

    public static void l(ArrayList arrayList, int[] iArr) {
        ArrayList arrayList2 = f2523a;
        arrayList2.clear();
        f2524b = new ArrayList();
        f2525c = new HashMap<>();
        arrayList2.addAll(arrayList);
        if (iArr == null || iArr.length != arrayList2.size()) {
            f2526d = null;
            return;
        }
        f2526d = new HashMap<>();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            f2526d.put((c) arrayList2.get(i5), Integer.valueOf(iArr[i5]));
        }
        Collections.sort(arrayList2, new e());
    }

    public static float q(float[] fArr) {
        if (fArr == null) {
            return 0.0f;
        }
        float f5 = fArr[0];
        float f6 = fArr[1];
        if (f5 == f6) {
            return f5;
        }
        if (f5 > f6) {
            f5 = f6;
            f6 = f5;
        }
        return o2.d.b(f5, f6);
    }

    public static void k(PageInfo pageInfo) {
        int i5 = 0;
        if (pageInfo.fonts != null) {
            ArrayList arrayList = new ArrayList();
            c[] cVarArr = pageInfo.fonts;
            int length = cVarArr.length;
            while (i5 < length) {
                arrayList.add(cVarArr[i5]);
                i5++;
            }
            l(arrayList, pageInfo.fontChance);
            return;
        }
        String[] strArr = pageInfo.fontPath;
        int[] iArr = pageInfo.fontChance;
        ArrayList arrayList2 = new ArrayList();
        if (strArr != null) {
            while (i5 < strArr.length) {
                c cVarB = d.b(strArr[i5]);
                if (cVarB != null) {
                    arrayList2.add(cVarB);
                }
                i5++;
            }
        }
        l(arrayList2, iArr);
    }

    public static float m(float f5) {
        float f6 = f2527e;
        int i5 = b()[Unit.mm.ordinal()];
        if (i5 == 1) {
            f5 *= 0.03937008f;
        } else if (i5 != 2) {
            f5 = 0.0f;
        }
        return Math.round((f5 * f6) * 100.0f) / 100.0f;
    }

    public static c n(String str) {
        c cVar;
        HashMap<c, Integer> map = f2526d;
        ArrayList arrayList = f2523a;
        c cVar2 = null;
        if (map == null) {
            if (!arrayList.isEmpty()) {
                c cVar3 = f2525c.get(str);
                f2524b.clear();
                f2524b.addAll(arrayList);
                do {
                    cVar2 = (c) f2524b.remove((int) (Math.random() * ((double) f2524b.size())));
                    if (cVar2 != cVar3 && cVar2.containers(str)) {
                        break;
                    }
                } while (!f2524b.isEmpty());
                if (!cVar2.containers(str)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        c cVar4 = (c) it.next();
                        if (cVar4.containers(str)) {
                            cVar2 = cVar4;
                            break;
                        }
                    }
                }
                f2525c.put(str, cVar2);
            }
            return cVar2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        f2524b.clear();
        f2524b.addAll(arrayList);
        do {
            Iterator it2 = f2524b.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                int i6 = i((c) it2.next());
                if (i6 > i5) {
                    i5 = i6;
                }
            }
            int iNextInt = i5 != 0 ? o2.d.f4101a.nextInt((i5 - 1) + 1) + 1 : 0;
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < f2524b.size(); i7++) {
                c cVar5 = (c) f2524b.get(i7);
                if (i(cVar5) >= iNextInt) {
                    arrayList2.add(cVar5);
                }
            }
            cVar = arrayList2.isEmpty() ? null : (c) arrayList2.get(o2.d.f4101a.nextInt(((arrayList2.size() - 1) - 0) + 1) + 0);
            f2524b.remove(cVar);
            if (cVar.containers(str)) {
                break;
            }
        } while (!f2524b.isEmpty());
        return cVar;
    }

    public static StringBuffer o(String str, int i5, boolean z5) {
        int i6;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < i5; i7++) {
            stringBuffer.append('\t');
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        int i8 = r2.c.f4753a;
        if (!(str == null || str.length() == 0)) {
            String[] strArrSplit = str.split("\f");
            for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                String[] strArrSplit2 = strArrSplit[i9].split("\n");
                if (z5) {
                    i6 = 0;
                } else {
                    stringBuffer2.append(strArrSplit2[0]);
                    stringBuffer2.append('\n');
                    i6 = 1;
                }
                while (i6 < strArrSplit2.length) {
                    String str2 = strArrSplit2[i6];
                    stringBuffer2.append(stringBuffer);
                    stringBuffer2.append(str2);
                    stringBuffer2.append("\n");
                    i6++;
                }
                if (i9 < strArrSplit.length - 1) {
                    stringBuffer2.append("\f");
                }
            }
        }
        if (stringBuffer2.length() > 0 && stringBuffer2.charAt(stringBuffer2.length() - 1) == '\n') {
            stringBuffer2.replace(stringBuffer2.length() - 1, stringBuffer2.length(), GcodePreprocessorUtils.EMPTY);
        }
        return stringBuffer2;
    }

    public static float p(float f5) {
        float f6 = f2527e;
        int i5 = b()[Unit.mm.ordinal()];
        return Math.round((i5 != 1 ? i5 != 2 ? 0.0f : f5 / f6 : (f5 / f6) * 25.4f) * 100.0f) / 100.0f;
    }

    public static float r(int[] iArr) {
        if (iArr == null) {
            return 0.0f;
        }
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (i5 == i6) {
            return i5;
        }
        if (i5 > i6) {
            i5 = i6;
            i6 = i5;
        }
        return o2.d.f4101a.nextInt((i6 - i5) + 1) + i5;
    }

    public static void s(PageInfo pageInfo, ArrayList arrayList, float f5, float f6) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (pageInfo.contentAlign == ContentAlign.CenterContent) {
            Iterator it = arrayList.iterator();
            o2.i iVar = null;
            while (it.hasNext()) {
                o2.i iVarH = c.a.H(((h) it.next()).f2532a);
                if (iVar == null) {
                    iVar = iVarH;
                } else {
                    float f7 = iVarH.f4110a;
                    float f8 = iVarH.f4111b;
                    float f9 = iVarH.f4112c;
                    float f10 = iVarH.f4113d;
                    if (f7 < f9 && f8 < f10) {
                        float f11 = iVar.f4110a;
                        float f12 = iVar.f4112c;
                        if (f11 < f12) {
                            float f13 = iVar.f4111b;
                            float f14 = iVar.f4113d;
                            if (f13 < f14) {
                                if (f11 > f7) {
                                    iVar.f4110a = f7;
                                }
                                if (f13 > f8) {
                                    iVar.f4111b = f8;
                                }
                                if (f12 < f9) {
                                    iVar.f4112c = f9;
                                }
                                if (f14 < f10) {
                                    iVar.f4113d = f10;
                                }
                            }
                        }
                        iVar.f4110a = f7;
                        iVar.f4111b = f8;
                        iVar.f4112c = f9;
                        iVar.f4113d = f10;
                    }
                }
            }
            float f15 = (((f6 - f5) - (iVar.f4112c - iVar.f4110a)) / 2.0f) + f5;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                c.a.q0(((h) it2.next()).f2532a, f15 - iVar.f4110a, 0.0f);
            }
        }
        arrayList.clear();
    }
}
