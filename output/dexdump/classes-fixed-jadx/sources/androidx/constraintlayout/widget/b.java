package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1038d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1039e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, s.a> f1040a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1041b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, a> f1042c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f1044b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f1045c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0010b f1046d = new C0010b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f1047e = new e();
        public HashMap<String, s.a> f = new HashMap<>();

        public final void a(ConstraintLayout.a aVar) {
            C0010b c0010b = this.f1046d;
            aVar.f995d = c0010b.f1060g;
            aVar.f997e = c0010b.f1062h;
            aVar.f = c0010b.f1064i;
            aVar.f1000g = c0010b.f1066j;
            aVar.f1002h = c0010b.f1067k;
            aVar.f1004i = c0010b.f1068l;
            aVar.f1006j = c0010b.f1069m;
            aVar.f1008k = c0010b.f1070n;
            aVar.f1010l = c0010b.o;
            aVar.f1014p = c0010b.f1071p;
            aVar.f1015q = c0010b.f1072q;
            aVar.f1016r = c0010b.f1073r;
            aVar.f1017s = c0010b.f1074s;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = c0010b.C;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = c0010b.D;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = c0010b.E;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = c0010b.F;
            aVar.f1021x = c0010b.N;
            aVar.f1022y = c0010b.M;
            aVar.f1018u = c0010b.J;
            aVar.f1020w = c0010b.L;
            aVar.f1023z = c0010b.t;
            aVar.A = c0010b.f1075u;
            aVar.f1012m = c0010b.f1077w;
            aVar.f1013n = c0010b.f1078x;
            aVar.o = c0010b.f1079y;
            aVar.B = c0010b.f1076v;
            aVar.P = c0010b.f1080z;
            aVar.Q = c0010b.A;
            aVar.E = c0010b.O;
            aVar.D = c0010b.P;
            aVar.G = c0010b.R;
            aVar.F = c0010b.Q;
            aVar.S = c0010b.f1061g0;
            aVar.T = c0010b.f1063h0;
            aVar.H = c0010b.S;
            aVar.I = c0010b.T;
            aVar.L = c0010b.U;
            aVar.M = c0010b.V;
            aVar.J = c0010b.W;
            aVar.K = c0010b.X;
            aVar.N = c0010b.Y;
            aVar.O = c0010b.Z;
            aVar.R = c0010b.B;
            aVar.f993c = c0010b.f;
            aVar.f989a = c0010b.f1055d;
            aVar.f991b = c0010b.f1057e;
            ((ViewGroup.MarginLayoutParams) aVar).width = c0010b.f1051b;
            ((ViewGroup.MarginLayoutParams) aVar).height = c0010b.f1053c;
            String str = c0010b.f1059f0;
            if (str != null) {
                aVar.U = str;
            }
            aVar.setMarginStart(c0010b.H);
            aVar.setMarginEnd(c0010b.G);
            aVar.a();
        }

        public final void b(int i5, ConstraintLayout.a aVar) {
            this.f1043a = i5;
            int i6 = aVar.f995d;
            C0010b c0010b = this.f1046d;
            c0010b.f1060g = i6;
            c0010b.f1062h = aVar.f997e;
            c0010b.f1064i = aVar.f;
            c0010b.f1066j = aVar.f1000g;
            c0010b.f1067k = aVar.f1002h;
            c0010b.f1068l = aVar.f1004i;
            c0010b.f1069m = aVar.f1006j;
            c0010b.f1070n = aVar.f1008k;
            c0010b.o = aVar.f1010l;
            c0010b.f1071p = aVar.f1014p;
            c0010b.f1072q = aVar.f1015q;
            c0010b.f1073r = aVar.f1016r;
            c0010b.f1074s = aVar.f1017s;
            c0010b.t = aVar.f1023z;
            c0010b.f1075u = aVar.A;
            c0010b.f1076v = aVar.B;
            c0010b.f1077w = aVar.f1012m;
            c0010b.f1078x = aVar.f1013n;
            c0010b.f1079y = aVar.o;
            c0010b.f1080z = aVar.P;
            c0010b.A = aVar.Q;
            c0010b.B = aVar.R;
            c0010b.f = aVar.f993c;
            c0010b.f1055d = aVar.f989a;
            c0010b.f1057e = aVar.f991b;
            c0010b.f1051b = ((ViewGroup.MarginLayoutParams) aVar).width;
            c0010b.f1053c = ((ViewGroup.MarginLayoutParams) aVar).height;
            c0010b.C = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            c0010b.D = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            c0010b.E = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            c0010b.F = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            c0010b.O = aVar.E;
            c0010b.P = aVar.D;
            c0010b.R = aVar.G;
            c0010b.Q = aVar.F;
            c0010b.f1061g0 = aVar.S;
            c0010b.f1063h0 = aVar.T;
            c0010b.S = aVar.H;
            c0010b.T = aVar.I;
            c0010b.U = aVar.L;
            c0010b.V = aVar.M;
            c0010b.W = aVar.J;
            c0010b.X = aVar.K;
            c0010b.Y = aVar.N;
            c0010b.Z = aVar.O;
            c0010b.f1059f0 = aVar.U;
            c0010b.J = aVar.f1018u;
            c0010b.L = aVar.f1020w;
            c0010b.I = aVar.t;
            c0010b.K = aVar.f1019v;
            c0010b.N = aVar.f1021x;
            c0010b.M = aVar.f1022y;
            c0010b.G = aVar.getMarginEnd();
            c0010b.H = aVar.getMarginStart();
        }

        public final void c(int i5, c.a aVar) {
            b(i5, aVar);
            this.f1044b.f1088c = aVar.f1103m0;
            float f = aVar.f1105p0;
            e eVar = this.f1047e;
            eVar.f1091a = f;
            eVar.f1092b = aVar.f1106q0;
            eVar.f1093c = aVar.r0;
            eVar.f1094d = aVar.f1107s0;
            eVar.f1095e = aVar.f1108t0;
            eVar.f = aVar.f1109u0;
            eVar.f1096g = aVar.f1110v0;
            eVar.f1097h = aVar.f1111w0;
            eVar.f1098i = aVar.x0;
            eVar.f1099j = aVar.f1112y0;
            eVar.f1101l = aVar.f1104o0;
            eVar.f1100k = aVar.n0;
        }

        public final Object clone() {
            a aVar = new a();
            C0010b c0010b = aVar.f1046d;
            c0010b.getClass();
            C0010b c0010b2 = this.f1046d;
            c0010b.f1049a = c0010b2.f1049a;
            c0010b.f1051b = c0010b2.f1051b;
            c0010b.f1053c = c0010b2.f1053c;
            c0010b.f1055d = c0010b2.f1055d;
            c0010b.f1057e = c0010b2.f1057e;
            c0010b.f = c0010b2.f;
            c0010b.f1060g = c0010b2.f1060g;
            c0010b.f1062h = c0010b2.f1062h;
            c0010b.f1064i = c0010b2.f1064i;
            c0010b.f1066j = c0010b2.f1066j;
            c0010b.f1067k = c0010b2.f1067k;
            c0010b.f1068l = c0010b2.f1068l;
            c0010b.f1069m = c0010b2.f1069m;
            c0010b.f1070n = c0010b2.f1070n;
            c0010b.o = c0010b2.o;
            c0010b.f1071p = c0010b2.f1071p;
            c0010b.f1072q = c0010b2.f1072q;
            c0010b.f1073r = c0010b2.f1073r;
            c0010b.f1074s = c0010b2.f1074s;
            c0010b.t = c0010b2.t;
            c0010b.f1075u = c0010b2.f1075u;
            c0010b.f1076v = c0010b2.f1076v;
            c0010b.f1077w = c0010b2.f1077w;
            c0010b.f1078x = c0010b2.f1078x;
            c0010b.f1079y = c0010b2.f1079y;
            c0010b.f1080z = c0010b2.f1080z;
            c0010b.A = c0010b2.A;
            c0010b.B = c0010b2.B;
            c0010b.C = c0010b2.C;
            c0010b.D = c0010b2.D;
            c0010b.E = c0010b2.E;
            c0010b.F = c0010b2.F;
            c0010b.G = c0010b2.G;
            c0010b.H = c0010b2.H;
            c0010b.I = c0010b2.I;
            c0010b.J = c0010b2.J;
            c0010b.K = c0010b2.K;
            c0010b.L = c0010b2.L;
            c0010b.M = c0010b2.M;
            c0010b.N = c0010b2.N;
            c0010b.O = c0010b2.O;
            c0010b.P = c0010b2.P;
            c0010b.Q = c0010b2.Q;
            c0010b.R = c0010b2.R;
            c0010b.S = c0010b2.S;
            c0010b.T = c0010b2.T;
            c0010b.U = c0010b2.U;
            c0010b.V = c0010b2.V;
            c0010b.W = c0010b2.W;
            c0010b.X = c0010b2.X;
            c0010b.Y = c0010b2.Y;
            c0010b.Z = c0010b2.Z;
            c0010b.f1050a0 = c0010b2.f1050a0;
            c0010b.f1052b0 = c0010b2.f1052b0;
            c0010b.f1054c0 = c0010b2.f1054c0;
            c0010b.f1059f0 = c0010b2.f1059f0;
            int[] iArr = c0010b2.f1056d0;
            if (iArr != null) {
                c0010b.f1056d0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                c0010b.f1056d0 = null;
            }
            c0010b.f1058e0 = c0010b2.f1058e0;
            c0010b.f1061g0 = c0010b2.f1061g0;
            c0010b.f1063h0 = c0010b2.f1063h0;
            c0010b.f1065i0 = c0010b2.f1065i0;
            c cVar = aVar.f1045c;
            cVar.getClass();
            c cVar2 = this.f1045c;
            cVar2.getClass();
            cVar.f1082a = cVar2.f1082a;
            cVar.f1083b = cVar2.f1083b;
            cVar.f1085d = cVar2.f1085d;
            cVar.f1084c = cVar2.f1084c;
            d dVar = aVar.f1044b;
            dVar.getClass();
            d dVar2 = this.f1044b;
            dVar2.getClass();
            dVar.f1086a = dVar2.f1086a;
            dVar.f1088c = dVar2.f1088c;
            dVar.f1089d = dVar2.f1089d;
            dVar.f1087b = dVar2.f1087b;
            e eVar = aVar.f1047e;
            eVar.getClass();
            e eVar2 = this.f1047e;
            eVar2.getClass();
            eVar.f1091a = eVar2.f1091a;
            eVar.f1092b = eVar2.f1092b;
            eVar.f1093c = eVar2.f1093c;
            eVar.f1094d = eVar2.f1094d;
            eVar.f1095e = eVar2.f1095e;
            eVar.f = eVar2.f;
            eVar.f1096g = eVar2.f1096g;
            eVar.f1097h = eVar2.f1097h;
            eVar.f1098i = eVar2.f1098i;
            eVar.f1099j = eVar2.f1099j;
            eVar.f1100k = eVar2.f1100k;
            eVar.f1101l = eVar2.f1101l;
            aVar.f1043a = this.f1043a;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0010b {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public static final SparseIntArray f1048j0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1053c;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int[] f1056d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public String f1058e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f1059f0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1049a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1055d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1057e = -1;
        public float f = -1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1060g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1062h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1064i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1066j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1067k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1068l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1069m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1070n = -1;
        public int o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1071p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1072q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1073r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1074s = -1;
        public float t = 0.5f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f1075u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f1076v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f1077w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f1078x = 0;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f1079y = 0.0f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f1080z = -1;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public float O = -1.0f;
        public float P = -1.0f;
        public int Q = 0;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = -1;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public float Y = 1.0f;
        public float Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f1050a0 = -1;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f1052b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f1054c0 = -1;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public boolean f1061g0 = false;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f1063h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f1065i0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1048j0 = sparseIntArray;
            sparseIntArray.append(39, 24);
            sparseIntArray.append(40, 25);
            sparseIntArray.append(42, 28);
            sparseIntArray.append(43, 29);
            sparseIntArray.append(48, 35);
            sparseIntArray.append(47, 34);
            sparseIntArray.append(21, 4);
            sparseIntArray.append(20, 3);
            sparseIntArray.append(18, 1);
            sparseIntArray.append(56, 6);
            sparseIntArray.append(57, 7);
            sparseIntArray.append(28, 17);
            sparseIntArray.append(29, 18);
            sparseIntArray.append(30, 19);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(44, 31);
            sparseIntArray.append(45, 32);
            sparseIntArray.append(27, 10);
            sparseIntArray.append(26, 9);
            sparseIntArray.append(60, 13);
            sparseIntArray.append(63, 16);
            sparseIntArray.append(61, 14);
            sparseIntArray.append(58, 11);
            sparseIntArray.append(62, 15);
            sparseIntArray.append(59, 12);
            sparseIntArray.append(51, 38);
            sparseIntArray.append(37, 37);
            sparseIntArray.append(36, 39);
            sparseIntArray.append(50, 40);
            sparseIntArray.append(35, 20);
            sparseIntArray.append(49, 36);
            sparseIntArray.append(25, 5);
            sparseIntArray.append(38, 76);
            sparseIntArray.append(46, 76);
            sparseIntArray.append(41, 76);
            sparseIntArray.append(19, 76);
            sparseIntArray.append(17, 76);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(22, 61);
            sparseIntArray.append(24, 62);
            sparseIntArray.append(23, 63);
            sparseIntArray.append(55, 69);
            sparseIntArray.append(34, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.W);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                SparseIntArray sparseIntArray = f1048j0;
                int i6 = sparseIntArray.get(index);
                if (i6 == 80) {
                    this.f1061g0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1061g0);
                } else if (i6 != 81) {
                    switch (i6) {
                        case 1:
                            this.o = b.f(typedArrayObtainStyledAttributes, index, this.o);
                            break;
                        case 2:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 3:
                            this.f1070n = b.f(typedArrayObtainStyledAttributes, index, this.f1070n);
                            break;
                        case 4:
                            this.f1069m = b.f(typedArrayObtainStyledAttributes, index, this.f1069m);
                            break;
                        case 5:
                            this.f1076v = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f1080z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1080z);
                            break;
                        case 7:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 8:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 9:
                            this.f1074s = b.f(typedArrayObtainStyledAttributes, index, this.f1074s);
                            break;
                        case 10:
                            this.f1073r = b.f(typedArrayObtainStyledAttributes, index, this.f1073r);
                            break;
                        case 11:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 12:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 13:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 14:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 15:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 16:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 17:
                            this.f1055d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1055d);
                            break;
                        case 18:
                            this.f1057e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1057e);
                            break;
                        case 19:
                            this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                            break;
                        case 20:
                            this.t = typedArrayObtainStyledAttributes.getFloat(index, this.t);
                            break;
                        case 21:
                            this.f1053c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1053c);
                            break;
                        case 22:
                            this.f1051b = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1051b);
                            break;
                        case 23:
                            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                            break;
                        case 24:
                            this.f1060g = b.f(typedArrayObtainStyledAttributes, index, this.f1060g);
                            break;
                        case 25:
                            this.f1062h = b.f(typedArrayObtainStyledAttributes, index, this.f1062h);
                            break;
                        case 26:
                            this.B = typedArrayObtainStyledAttributes.getInt(index, this.B);
                            break;
                        case 27:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 28:
                            this.f1064i = b.f(typedArrayObtainStyledAttributes, index, this.f1064i);
                            break;
                        case 29:
                            this.f1066j = b.f(typedArrayObtainStyledAttributes, index, this.f1066j);
                            break;
                        case 30:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 31:
                            this.f1071p = b.f(typedArrayObtainStyledAttributes, index, this.f1071p);
                            break;
                        case 32:
                            this.f1072q = b.f(typedArrayObtainStyledAttributes, index, this.f1072q);
                            break;
                        case 33:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 34:
                            this.f1068l = b.f(typedArrayObtainStyledAttributes, index, this.f1068l);
                            break;
                        case 35:
                            this.f1067k = b.f(typedArrayObtainStyledAttributes, index, this.f1067k);
                            break;
                        case 36:
                            this.f1075u = typedArrayObtainStyledAttributes.getFloat(index, this.f1075u);
                            break;
                        case 37:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 38:
                            this.O = typedArrayObtainStyledAttributes.getFloat(index, this.O);
                            break;
                        case 39:
                            this.Q = typedArrayObtainStyledAttributes.getInt(index, this.Q);
                            break;
                        case 40:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        default:
                            switch (i6) {
                                case 54:
                                    this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                                    break;
                                case 55:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 56:
                                    this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                    break;
                                case 57:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 58:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 59:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                default:
                                    switch (i6) {
                                        case 61:
                                            this.f1077w = b.f(typedArrayObtainStyledAttributes, index, this.f1077w);
                                            break;
                                        case 62:
                                            this.f1078x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1078x);
                                            break;
                                        case 63:
                                            this.f1079y = typedArrayObtainStyledAttributes.getFloat(index, this.f1079y);
                                            break;
                                        default:
                                            switch (i6) {
                                                case 69:
                                                    this.Y = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f1050a0 = typedArrayObtainStyledAttributes.getInt(index, this.f1050a0);
                                                    continue;
                                                case 73:
                                                    this.f1052b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1052b0);
                                                    continue;
                                                case 74:
                                                    this.f1058e0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f1065i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1065i0);
                                                    continue;
                                                case 76:
                                                    sb = new StringBuilder("unused attribute 0x");
                                                    break;
                                                case 77:
                                                    this.f1059f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb = new StringBuilder("Unknown attribute 0x");
                                                    break;
                                            }
                                            sb.append(Integer.toHexString(index));
                                            sb.append("   ");
                                            sb.append(sparseIntArray.get(index));
                                            Log.w("ConstraintSet", sb.toString());
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f1063h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1063h0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SparseIntArray f1081e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1082a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1083b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1084c = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1085d = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1081e = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.X);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                switch (f1081e.get(index)) {
                    case 1:
                        this.f1085d = typedArrayObtainStyledAttributes.getFloat(index, this.f1085d);
                        break;
                    case 2:
                        this.f1083b = typedArrayObtainStyledAttributes.getInt(index, this.f1083b);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            String str = c.a.K[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1082a = b.f(typedArrayObtainStyledAttributes, index, this.f1082a);
                        break;
                    case 6:
                        this.f1084c = typedArrayObtainStyledAttributes.getFloat(index, this.f1084c);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1086a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1087b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1088c = 1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1089d = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.Y);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 1) {
                    this.f1088c = typedArrayObtainStyledAttributes.getFloat(index, this.f1088c);
                } else if (index == 0) {
                    int i6 = typedArrayObtainStyledAttributes.getInt(index, this.f1086a);
                    this.f1086a = i6;
                    this.f1086a = b.f1038d[i6];
                } else if (index == 4) {
                    this.f1087b = typedArrayObtainStyledAttributes.getInt(index, this.f1087b);
                } else if (index == 3) {
                    this.f1089d = typedArrayObtainStyledAttributes.getFloat(index, this.f1089d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final SparseIntArray f1090m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1091a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1092b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1093c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1094d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1095e = 1.0f;
        public float f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1096g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f1097h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f1098i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1099j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1100k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f1101l = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1090m = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1926a0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                switch (f1090m.get(index)) {
                    case 1:
                        this.f1091a = typedArrayObtainStyledAttributes.getFloat(index, this.f1091a);
                        break;
                    case 2:
                        this.f1092b = typedArrayObtainStyledAttributes.getFloat(index, this.f1092b);
                        break;
                    case 3:
                        this.f1093c = typedArrayObtainStyledAttributes.getFloat(index, this.f1093c);
                        break;
                    case 4:
                        this.f1094d = typedArrayObtainStyledAttributes.getFloat(index, this.f1094d);
                        break;
                    case 5:
                        this.f1095e = typedArrayObtainStyledAttributes.getFloat(index, this.f1095e);
                        break;
                    case 6:
                        this.f = typedArrayObtainStyledAttributes.getDimension(index, this.f);
                        break;
                    case 7:
                        this.f1096g = typedArrayObtainStyledAttributes.getDimension(index, this.f1096g);
                        break;
                    case 8:
                        this.f1097h = typedArrayObtainStyledAttributes.getDimension(index, this.f1097h);
                        break;
                    case 9:
                        this.f1098i = typedArrayObtainStyledAttributes.getDimension(index, this.f1098i);
                        break;
                    case 10:
                        this.f1099j = typedArrayObtainStyledAttributes.getDimension(index, this.f1099j);
                        break;
                    case 11:
                        this.f1100k = true;
                        this.f1101l = typedArrayObtainStyledAttributes.getDimension(index, this.f1101l);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1039e = sparseIntArray;
        sparseIntArray.append(77, 25);
        sparseIntArray.append(78, 26);
        sparseIntArray.append(80, 29);
        sparseIntArray.append(81, 30);
        sparseIntArray.append(87, 36);
        sparseIntArray.append(86, 35);
        sparseIntArray.append(59, 4);
        sparseIntArray.append(58, 3);
        sparseIntArray.append(56, 1);
        sparseIntArray.append(95, 6);
        sparseIntArray.append(96, 7);
        sparseIntArray.append(66, 17);
        sparseIntArray.append(67, 18);
        sparseIntArray.append(68, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(82, 32);
        sparseIntArray.append(83, 33);
        sparseIntArray.append(65, 10);
        sparseIntArray.append(64, 9);
        sparseIntArray.append(99, 13);
        sparseIntArray.append(102, 16);
        sparseIntArray.append(100, 14);
        sparseIntArray.append(97, 11);
        sparseIntArray.append(101, 15);
        sparseIntArray.append(98, 12);
        sparseIntArray.append(90, 40);
        sparseIntArray.append(75, 39);
        sparseIntArray.append(74, 41);
        sparseIntArray.append(89, 42);
        sparseIntArray.append(73, 20);
        sparseIntArray.append(88, 37);
        sparseIntArray.append(63, 5);
        sparseIntArray.append(76, 82);
        sparseIntArray.append(85, 82);
        sparseIntArray.append(79, 82);
        sparseIntArray.append(57, 82);
        sparseIntArray.append(55, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(91, 54);
        sparseIntArray.append(69, 55);
        sparseIntArray.append(92, 56);
        sparseIntArray.append(70, 57);
        sparseIntArray.append(93, 58);
        sparseIntArray.append(71, 59);
        sparseIntArray.append(60, 61);
        sparseIntArray.append(62, 62);
        sparseIntArray.append(61, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(107, 65);
        sparseIntArray.append(34, 66);
        sparseIntArray.append(108, 67);
        sparseIntArray.append(104, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(103, 68);
        sparseIntArray.append(94, 69);
        sparseIntArray.append(72, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(105, 76);
        sparseIntArray.append(84, 77);
        sparseIntArray.append(109, 78);
        sparseIntArray.append(54, 80);
        sparseIntArray.append(53, 81);
    }

    public static int f(TypedArray typedArray, int i5, int i6) {
        int resourceId = typedArray.getResourceId(i5, i6);
        return resourceId == -1 ? typedArray.getInt(i5, -1) : resourceId;
    }

    public final void e(Context context, int i5) {
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarD = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarD.f1046d.f1049a = true;
                    }
                    this.f1042c.put(Integer.valueOf(aVarD.f1043a), aVarD);
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }

    public static int[] c(Barrier barrier, String str) {
        int iIntValue;
        HashMap<String, Integer> map;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i5 = 0;
        int i6 = 0;
        while (i5 < strArrSplit.length) {
            String strTrim = strArrSplit[i5].trim();
            Integer num = null;
            try {
                iIntValue = s.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.f985n) != null && map.containsKey(strTrim)) {
                    num = constraintLayout.f985n.get(strTrim);
                }
                if (num != null && (num instanceof Integer)) {
                    iIntValue = num.intValue();
                }
            }
            iArr[i6] = iIntValue;
            i5++;
            i6++;
        }
        return i6 != strArrSplit.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    public static a d(Context context, AttributeSet attributeSet) {
        StringBuilder sb;
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.S);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i5);
            d dVar = aVar.f1044b;
            c cVar = aVar.f1045c;
            e eVar = aVar.f1047e;
            C0010b c0010b = aVar.f1046d;
            if (index != 1 && 23 != index && 24 != index) {
                cVar.getClass();
                c0010b.getClass();
                dVar.getClass();
                eVar.getClass();
            }
            SparseIntArray sparseIntArray = f1039e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    c0010b.o = f(typedArrayObtainStyledAttributes, index, c0010b.o);
                    break;
                case 2:
                    c0010b.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.F);
                    break;
                case 3:
                    c0010b.f1070n = f(typedArrayObtainStyledAttributes, index, c0010b.f1070n);
                    break;
                case 4:
                    c0010b.f1069m = f(typedArrayObtainStyledAttributes, index, c0010b.f1069m);
                    break;
                case 5:
                    c0010b.f1076v = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    c0010b.f1080z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0010b.f1080z);
                    break;
                case 7:
                    c0010b.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0010b.A);
                    break;
                case 8:
                    c0010b.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.G);
                    break;
                case 9:
                    c0010b.f1074s = f(typedArrayObtainStyledAttributes, index, c0010b.f1074s);
                    break;
                case 10:
                    c0010b.f1073r = f(typedArrayObtainStyledAttributes, index, c0010b.f1073r);
                    break;
                case 11:
                    c0010b.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.L);
                    break;
                case 12:
                    c0010b.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.M);
                    break;
                case 13:
                    c0010b.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.I);
                    break;
                case 14:
                    c0010b.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.K);
                    break;
                case 15:
                    c0010b.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.N);
                    break;
                case 16:
                    c0010b.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.J);
                    break;
                case 17:
                    c0010b.f1055d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0010b.f1055d);
                    break;
                case 18:
                    c0010b.f1057e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0010b.f1057e);
                    break;
                case 19:
                    c0010b.f = typedArrayObtainStyledAttributes.getFloat(index, c0010b.f);
                    break;
                case 20:
                    c0010b.t = typedArrayObtainStyledAttributes.getFloat(index, c0010b.t);
                    break;
                case 21:
                    c0010b.f1053c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0010b.f1053c);
                    break;
                case 22:
                    dVar.f1086a = f1038d[typedArrayObtainStyledAttributes.getInt(index, dVar.f1086a)];
                    break;
                case 23:
                    c0010b.f1051b = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0010b.f1051b);
                    break;
                case 24:
                    c0010b.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.C);
                    break;
                case 25:
                    c0010b.f1060g = f(typedArrayObtainStyledAttributes, index, c0010b.f1060g);
                    break;
                case 26:
                    c0010b.f1062h = f(typedArrayObtainStyledAttributes, index, c0010b.f1062h);
                    break;
                case 27:
                    c0010b.B = typedArrayObtainStyledAttributes.getInt(index, c0010b.B);
                    break;
                case 28:
                    c0010b.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.D);
                    break;
                case 29:
                    c0010b.f1064i = f(typedArrayObtainStyledAttributes, index, c0010b.f1064i);
                    break;
                case 30:
                    c0010b.f1066j = f(typedArrayObtainStyledAttributes, index, c0010b.f1066j);
                    break;
                case 31:
                    c0010b.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.H);
                    break;
                case 32:
                    c0010b.f1071p = f(typedArrayObtainStyledAttributes, index, c0010b.f1071p);
                    break;
                case 33:
                    c0010b.f1072q = f(typedArrayObtainStyledAttributes, index, c0010b.f1072q);
                    break;
                case 34:
                    c0010b.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.E);
                    break;
                case 35:
                    c0010b.f1068l = f(typedArrayObtainStyledAttributes, index, c0010b.f1068l);
                    break;
                case 36:
                    c0010b.f1067k = f(typedArrayObtainStyledAttributes, index, c0010b.f1067k);
                    break;
                case 37:
                    c0010b.f1075u = typedArrayObtainStyledAttributes.getFloat(index, c0010b.f1075u);
                    break;
                case 38:
                    aVar.f1043a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f1043a);
                    break;
                case 39:
                    c0010b.P = typedArrayObtainStyledAttributes.getFloat(index, c0010b.P);
                    break;
                case 40:
                    c0010b.O = typedArrayObtainStyledAttributes.getFloat(index, c0010b.O);
                    break;
                case 41:
                    c0010b.Q = typedArrayObtainStyledAttributes.getInt(index, c0010b.Q);
                    break;
                case 42:
                    c0010b.R = typedArrayObtainStyledAttributes.getInt(index, c0010b.R);
                    break;
                case 43:
                    dVar.f1088c = typedArrayObtainStyledAttributes.getFloat(index, dVar.f1088c);
                    break;
                case 44:
                    eVar.f1100k = true;
                    eVar.f1101l = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1101l);
                    break;
                case 45:
                    eVar.f1092b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1092b);
                    break;
                case 46:
                    eVar.f1093c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1093c);
                    break;
                case 47:
                    eVar.f1094d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1094d);
                    break;
                case 48:
                    eVar.f1095e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1095e);
                    break;
                case 49:
                    eVar.f = typedArrayObtainStyledAttributes.getDimension(index, eVar.f);
                    break;
                case 50:
                    eVar.f1096g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1096g);
                    break;
                case 51:
                    eVar.f1097h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1097h);
                    break;
                case 52:
                    eVar.f1098i = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1098i);
                    break;
                case 53:
                    eVar.f1099j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1099j);
                    break;
                case 54:
                    c0010b.S = typedArrayObtainStyledAttributes.getInt(index, c0010b.S);
                    break;
                case 55:
                    c0010b.T = typedArrayObtainStyledAttributes.getInt(index, c0010b.T);
                    break;
                case 56:
                    c0010b.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.U);
                    break;
                case 57:
                    c0010b.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.V);
                    break;
                case 58:
                    c0010b.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.W);
                    break;
                case 59:
                    c0010b.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.X);
                    break;
                case 60:
                    eVar.f1091a = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1091a);
                    break;
                case 61:
                    c0010b.f1077w = f(typedArrayObtainStyledAttributes, index, c0010b.f1077w);
                    break;
                case 62:
                    c0010b.f1078x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.f1078x);
                    break;
                case 63:
                    c0010b.f1079y = typedArrayObtainStyledAttributes.getFloat(index, c0010b.f1079y);
                    break;
                case 64:
                    cVar.f1082a = f(typedArrayObtainStyledAttributes, index, cVar.f1082a);
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = c.a.K[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    cVar.getClass();
                    break;
                case 66:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    cVar.getClass();
                    break;
                case 67:
                    cVar.f1085d = typedArrayObtainStyledAttributes.getFloat(index, cVar.f1085d);
                    break;
                case 68:
                    dVar.f1089d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f1089d);
                    break;
                case 69:
                    c0010b.Y = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    c0010b.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0010b.f1050a0 = typedArrayObtainStyledAttributes.getInt(index, c0010b.f1050a0);
                    break;
                case 73:
                    c0010b.f1052b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0010b.f1052b0);
                    break;
                case 74:
                    c0010b.f1058e0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 75:
                    c0010b.f1065i0 = typedArrayObtainStyledAttributes.getBoolean(index, c0010b.f1065i0);
                    break;
                case 76:
                    cVar.f1083b = typedArrayObtainStyledAttributes.getInt(index, cVar.f1083b);
                    break;
                case 77:
                    c0010b.f1059f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    dVar.f1087b = typedArrayObtainStyledAttributes.getInt(index, dVar.f1087b);
                    break;
                case 79:
                    cVar.f1084c = typedArrayObtainStyledAttributes.getFloat(index, cVar.f1084c);
                    break;
                case 80:
                    c0010b.f1061g0 = typedArrayObtainStyledAttributes.getBoolean(index, c0010b.f1061g0);
                    break;
                case 81:
                    c0010b.f1063h0 = typedArrayObtainStyledAttributes.getBoolean(index, c0010b.f1063h0);
                    break;
                case 82:
                    sb = new StringBuilder("unused attribute 0x");
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(sparseIntArray.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                default:
                    sb = new StringBuilder("Unknown attribute 0x");
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(sparseIntArray.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public final void a(ConstraintLayout constraintLayout) {
        int i5;
        Iterator<String> it;
        StringBuilder sb;
        String resourceEntryName;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = bVar.f1042c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb2.append(resourceEntryName);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (bVar.f1041b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = map.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            aVar.f1046d.f1054c0 = 1;
                        }
                        int i7 = aVar.f1046d.f1054c0;
                        if (i7 != -1 && i7 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            C0010b c0010b = aVar.f1046d;
                            barrier.setType(c0010b.f1050a0);
                            barrier.setMargin(c0010b.f1052b0);
                            barrier.setAllowsGoneWidget(c0010b.f1065i0);
                            int[] iArr = c0010b.f1056d0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0010b.f1058e0;
                                if (str != null) {
                                    int[] iArrC = c(barrier, str);
                                    c0010b.f1056d0 = iArrC;
                                    barrier.setReferencedIds(iArrC);
                                }
                            }
                        }
                        ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                        aVar2.a();
                        aVar.a(aVar2);
                        HashMap<String, s.a> map2 = aVar.f;
                        Class<?> cls = childAt.getClass();
                        Iterator<String> it2 = map2.keySet().iterator();
                        while (it2.hasNext()) {
                            String next = it2.next();
                            s.a aVar3 = map2.get(next);
                            int i8 = childCount;
                            String strK = androidx.activity.b.k("set", next);
                            HashMap<String, s.a> map3 = map2;
                            try {
                                switch (f.d(aVar3.f4777a)) {
                                    case 0:
                                        it = it2;
                                        cls.getMethod(strK, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.f4778b));
                                        break;
                                    case 1:
                                        it = it2;
                                        cls.getMethod(strK, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f4779c));
                                        break;
                                    case 2:
                                        it = it2;
                                        cls.getMethod(strK, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.f));
                                        break;
                                    case 3:
                                        it = it2;
                                        Method method = cls.getMethod(strK, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(aVar3.f);
                                        method.invoke(childAt, colorDrawable);
                                        break;
                                    case 4:
                                        it = it2;
                                        cls.getMethod(strK, CharSequence.class).invoke(childAt, aVar3.f4780d);
                                        break;
                                    case 5:
                                        it = it2;
                                        cls.getMethod(strK, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar3.f4781e));
                                        break;
                                    case 6:
                                        it = it2;
                                        try {
                                            cls.getMethod(strK, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f4779c));
                                        } catch (IllegalAccessException e5) {
                                            e = e5;
                                            sb = new StringBuilder(" Custom Attribute \"");
                                            sb.append(next);
                                            sb.append("\" not found on ");
                                            sb.append(cls.getName());
                                            Log.e("TransitionLayout", sb.toString());
                                            e.printStackTrace();
                                        } catch (NoSuchMethodException e6) {
                                            e = e6;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + strK);
                                        } catch (InvocationTargetException e7) {
                                            e = e7;
                                            sb = new StringBuilder(" Custom Attribute \"");
                                            sb.append(next);
                                            sb.append("\" not found on ");
                                            sb.append(cls.getName());
                                            Log.e("TransitionLayout", sb.toString());
                                            e.printStackTrace();
                                        }
                                        break;
                                    default:
                                        it = it2;
                                        break;
                                }
                            } catch (IllegalAccessException e8) {
                                e = e8;
                                it = it2;
                            } catch (NoSuchMethodException e9) {
                                e = e9;
                                it = it2;
                            } catch (InvocationTargetException e10) {
                                e = e10;
                                it = it2;
                            }
                            childCount = i8;
                            map2 = map3;
                            it2 = it;
                        }
                        i5 = childCount;
                        childAt.setLayoutParams(aVar2);
                        d dVar = aVar.f1044b;
                        if (dVar.f1087b == 0) {
                            childAt.setVisibility(dVar.f1086a);
                        }
                        childAt.setAlpha(dVar.f1088c);
                        e eVar = aVar.f1047e;
                        childAt.setRotation(eVar.f1091a);
                        childAt.setRotationX(eVar.f1092b);
                        childAt.setRotationY(eVar.f1093c);
                        childAt.setScaleX(eVar.f1094d);
                        childAt.setScaleY(eVar.f1095e);
                        if (!Float.isNaN(eVar.f)) {
                            childAt.setPivotX(eVar.f);
                        }
                        if (!Float.isNaN(eVar.f1096g)) {
                            childAt.setPivotY(eVar.f1096g);
                        }
                        childAt.setTranslationX(eVar.f1097h);
                        childAt.setTranslationY(eVar.f1098i);
                        childAt.setTranslationZ(eVar.f1099j);
                        if (eVar.f1100k) {
                            childAt.setElevation(eVar.f1101l);
                        }
                    } else {
                        i5 = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i6++;
                bVar = this;
                childCount = i5;
            }
            i5 = childCount;
            i6++;
            bVar = this;
            childCount = i5;
        }
        for (Integer num : hashSet) {
            a aVar4 = map.get(num);
            C0010b c0010b2 = aVar4.f1046d;
            int i9 = c0010b2.f1054c0;
            if (i9 != -1 && i9 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = c0010b2.f1056d0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0010b2.f1058e0;
                    if (str2 != null) {
                        int[] iArrC2 = c(barrier2, str2);
                        c0010b2.f1056d0 = iArrC2;
                        barrier2.setReferencedIds(iArrC2);
                    }
                }
                barrier2.setType(c0010b2.f1050a0);
                barrier2.setMargin(c0010b2.f1052b0);
                int i10 = ConstraintLayout.f973s;
                ConstraintLayout.a aVar5 = new ConstraintLayout.a();
                barrier2.h();
                aVar4.a(aVar5);
                constraintLayout.addView(barrier2, aVar5);
            }
            if (c0010b2.f1049a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                int i11 = ConstraintLayout.f973s;
                ConstraintLayout.a aVar6 = new ConstraintLayout.a();
                aVar4.a(aVar6);
                constraintLayout.addView(guideline, aVar6);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i5;
        s.a aVar;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = bVar.f1042c;
        map.clear();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f1041b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new a());
            }
            a aVar3 = map.get(Integer.valueOf(id));
            HashMap<String, s.a> map2 = bVar.f1040a;
            HashMap<String, s.a> map3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                s.a aVar4 = map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        aVar = new s.a(aVar4, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                        i5 = childCount;
                    } else {
                        i5 = childCount;
                        try {
                            aVar = new s.a(aVar4, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0]));
                        } catch (IllegalAccessException e5) {
                            e = e5;
                            e.printStackTrace();
                        } catch (NoSuchMethodException e6) {
                            e = e6;
                            e.printStackTrace();
                        } catch (InvocationTargetException e7) {
                            e = e7;
                            e.printStackTrace();
                        }
                    }
                    map3.put(str, aVar);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e8) {
                    e = e8;
                    i5 = childCount;
                }
                childCount = i5;
            }
            int i7 = childCount;
            aVar3.f = map3;
            aVar3.b(id, aVar2);
            int visibility = childAt.getVisibility();
            d dVar = aVar3.f1044b;
            dVar.f1086a = visibility;
            dVar.f1088c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = aVar3.f1047e;
            eVar.f1091a = rotation;
            eVar.f1092b = childAt.getRotationX();
            eVar.f1093c = childAt.getRotationY();
            eVar.f1094d = childAt.getScaleX();
            eVar.f1095e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f = pivotX;
                eVar.f1096g = pivotY;
            }
            eVar.f1097h = childAt.getTranslationX();
            eVar.f1098i = childAt.getTranslationY();
            eVar.f1099j = childAt.getTranslationZ();
            if (eVar.f1100k) {
                eVar.f1101l = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean z5 = barrier.f972k.f4357p0;
                C0010b c0010b = aVar3.f1046d;
                c0010b.f1065i0 = z5;
                c0010b.f1056d0 = barrier.getReferencedIds();
                c0010b.f1050a0 = barrier.getType();
                c0010b.f1052b0 = barrier.getMargin();
            }
            i6++;
            bVar = this;
            childCount = i7;
        }
    }
}
