package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import q.c;
import q.e;
import q.f;
import q.g;
import q.i;
import q.j;
import r.b;
import r.l;
import r.n;
import r.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f973s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<View> f974a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<androidx.constraintlayout.widget.a> f975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f977e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.constraintlayout.widget.b f982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s.b f983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HashMap<String, Integer> f985n;
    public final SparseArray<q.d> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f986p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f988r;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public final int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f989a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f990a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f991b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f992b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f993c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f994c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f995d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f996d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f997e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f998e0;
        public int f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f999f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1000g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f1001g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1002h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public float f1003h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1004i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f1005i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1006j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f1007j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1008k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public float f1009k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1010l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public q.d f1011l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1012m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1013n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1014p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1015q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1016r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1017s;
        public final int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f1018u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f1019v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f1020w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f1021x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f1022y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f1023z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0009a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f1024a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1024a = sparseIntArray;
                sparseIntArray.append(64, 8);
                sparseIntArray.append(65, 9);
                sparseIntArray.append(67, 10);
                sparseIntArray.append(68, 11);
                sparseIntArray.append(74, 12);
                sparseIntArray.append(73, 13);
                sparseIntArray.append(46, 14);
                sparseIntArray.append(45, 15);
                sparseIntArray.append(43, 16);
                sparseIntArray.append(47, 2);
                sparseIntArray.append(49, 3);
                sparseIntArray.append(48, 4);
                sparseIntArray.append(82, 49);
                sparseIntArray.append(83, 50);
                sparseIntArray.append(53, 5);
                sparseIntArray.append(54, 6);
                sparseIntArray.append(55, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(69, 17);
                sparseIntArray.append(70, 18);
                sparseIntArray.append(52, 19);
                sparseIntArray.append(51, 20);
                sparseIntArray.append(86, 21);
                sparseIntArray.append(89, 22);
                sparseIntArray.append(87, 23);
                sparseIntArray.append(84, 24);
                sparseIntArray.append(88, 25);
                sparseIntArray.append(85, 26);
                sparseIntArray.append(60, 29);
                sparseIntArray.append(75, 30);
                sparseIntArray.append(50, 44);
                sparseIntArray.append(62, 45);
                sparseIntArray.append(77, 46);
                sparseIntArray.append(61, 47);
                sparseIntArray.append(76, 48);
                sparseIntArray.append(41, 27);
                sparseIntArray.append(40, 28);
                sparseIntArray.append(78, 31);
                sparseIntArray.append(56, 32);
                sparseIntArray.append(80, 33);
                sparseIntArray.append(79, 34);
                sparseIntArray.append(81, 35);
                sparseIntArray.append(58, 36);
                sparseIntArray.append(57, 37);
                sparseIntArray.append(59, 38);
                sparseIntArray.append(63, 39);
                sparseIntArray.append(72, 40);
                sparseIntArray.append(66, 41);
                sparseIntArray.append(44, 42);
                sparseIntArray.append(42, 43);
                sparseIntArray.append(71, 51);
            }
        }

        public a() {
            super(-2, -2);
            this.f989a = -1;
            this.f991b = -1;
            this.f993c = -1.0f;
            this.f995d = -1;
            this.f997e = -1;
            this.f = -1;
            this.f1000g = -1;
            this.f1002h = -1;
            this.f1004i = -1;
            this.f1006j = -1;
            this.f1008k = -1;
            this.f1010l = -1;
            this.f1012m = -1;
            this.f1013n = 0;
            this.o = 0.0f;
            this.f1014p = -1;
            this.f1015q = -1;
            this.f1016r = -1;
            this.f1017s = -1;
            this.t = -1;
            this.f1018u = -1;
            this.f1019v = -1;
            this.f1020w = -1;
            this.f1021x = -1;
            this.f1022y = -1;
            this.f1023z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f990a0 = false;
            this.f992b0 = -1;
            this.f994c0 = -1;
            this.f996d0 = -1;
            this.f998e0 = -1;
            this.f999f0 = -1;
            this.f1001g0 = -1;
            this.f1003h0 = 0.5f;
            this.f1011l0 = new q.d();
        }

        public a(Context context, AttributeSet attributeSet) {
            String str;
            int i5;
            super(context, attributeSet);
            this.f989a = -1;
            this.f991b = -1;
            this.f993c = -1.0f;
            this.f995d = -1;
            this.f997e = -1;
            this.f = -1;
            this.f1000g = -1;
            this.f1002h = -1;
            this.f1004i = -1;
            this.f1006j = -1;
            this.f1008k = -1;
            this.f1010l = -1;
            this.f1012m = -1;
            this.f1013n = 0;
            this.o = 0.0f;
            this.f1014p = -1;
            this.f1015q = -1;
            this.f1016r = -1;
            this.f1017s = -1;
            this.t = -1;
            this.f1018u = -1;
            this.f1019v = -1;
            this.f1020w = -1;
            this.f1021x = -1;
            this.f1022y = -1;
            this.f1023z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f990a0 = false;
            this.f992b0 = -1;
            this.f994c0 = -1;
            this.f996d0 = -1;
            this.f998e0 = -1;
            this.f999f0 = -1;
            this.f1001g0 = -1;
            this.f1003h0 = 0.5f;
            this.f1011l0 = new q.d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.T);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                int i7 = C0009a.f1024a.get(index);
                switch (i7) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        continue;
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1012m);
                        this.f1012m = resourceId;
                        if (resourceId == -1) {
                            this.f1012m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 3:
                        this.f1013n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1013n);
                        continue;
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f;
                        if (f < 0.0f) {
                            this.o = (360.0f - f) % 360.0f;
                        } else {
                            continue;
                        }
                        break;
                    case 5:
                        this.f989a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f989a);
                        continue;
                        break;
                    case 6:
                        this.f991b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f991b);
                        continue;
                        break;
                    case 7:
                        this.f993c = typedArrayObtainStyledAttributes.getFloat(index, this.f993c);
                        continue;
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f995d);
                        this.f995d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f995d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f997e);
                        this.f997e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f997e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                        this.f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1000g);
                        this.f1000g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1000g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1002h);
                        this.f1002h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1002h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1004i);
                        this.f1004i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1004i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1006j);
                        this.f1006j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1006j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1008k);
                        this.f1008k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1008k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1010l);
                        this.f1010l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1010l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1014p);
                        this.f1014p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1014p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1015q);
                        this.f1015q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1015q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1016r);
                        this.f1016r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1016r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1017s);
                        this.f1017s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1017s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 21:
                        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                        break;
                    case 22:
                        this.f1018u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1018u);
                        continue;
                        break;
                    case 23:
                        this.f1019v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1019v);
                        continue;
                        break;
                    case 24:
                        this.f1020w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1020w);
                        continue;
                        break;
                    case 25:
                        this.f1021x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1021x);
                        continue;
                        break;
                    case 26:
                        this.f1022y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1022y);
                        continue;
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                        break;
                    case 29:
                        this.f1023z = typedArrayObtainStyledAttributes.getFloat(index, this.f1023z);
                        continue;
                        break;
                    case 30:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        continue;
                        break;
                    case 31:
                        int i8 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.H = i8;
                        if (i8 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                        }
                        break;
                    case 32:
                        int i9 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.I = i9;
                        if (i9 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                        }
                        break;
                    case 33:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        continue;
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                        break;
                    default:
                        switch (i7) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i5 = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i5 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i5);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                            continue;
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i5, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f5 = Float.parseFloat(strSubstring3);
                                                float f6 = Float.parseFloat(strSubstring4);
                                                if (f5 > 0.0f && f6 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f6 / f5);
                                                    } else {
                                                        Math.abs(f5 / f6);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case 51:
                                this.U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f989a = -1;
            this.f991b = -1;
            this.f993c = -1.0f;
            this.f995d = -1;
            this.f997e = -1;
            this.f = -1;
            this.f1000g = -1;
            this.f1002h = -1;
            this.f1004i = -1;
            this.f1006j = -1;
            this.f1008k = -1;
            this.f1010l = -1;
            this.f1012m = -1;
            this.f1013n = 0;
            this.o = 0.0f;
            this.f1014p = -1;
            this.f1015q = -1;
            this.f1016r = -1;
            this.f1017s = -1;
            this.t = -1;
            this.f1018u = -1;
            this.f1019v = -1;
            this.f1020w = -1;
            this.f1021x = -1;
            this.f1022y = -1;
            this.f1023z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f990a0 = false;
            this.f992b0 = -1;
            this.f994c0 = -1;
            this.f996d0 = -1;
            this.f998e0 = -1;
            this.f999f0 = -1;
            this.f1001g0 = -1;
            this.f1003h0 = 0.5f;
            this.f1011l0 = new q.d();
        }

        public final void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i5 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i5 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i6 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i6 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.V = false;
                if (i5 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.W = false;
                if (i6 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f993c == -1.0f && this.f989a == -1 && this.f991b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.f1011l0 instanceof f)) {
                this.f1011l0 = new f();
            }
            ((f) this.f1011l0).F(this.R);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void resolveLayoutDirection(int i5) {
            int i6;
            int i7;
            int i8;
            int i9;
            int i10 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i11 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i5);
            boolean z5 = false;
            boolean z6 = 1 == getLayoutDirection();
            this.f996d0 = -1;
            this.f998e0 = -1;
            this.f992b0 = -1;
            this.f994c0 = -1;
            this.f999f0 = this.t;
            this.f1001g0 = this.f1019v;
            float f = this.f1023z;
            this.f1003h0 = f;
            int i12 = this.f989a;
            this.f1005i0 = i12;
            int i13 = this.f991b;
            this.f1007j0 = i13;
            float f5 = this.f993c;
            this.f1009k0 = f5;
            if (z6) {
                int i14 = this.f1014p;
                if (i14 != -1) {
                    this.f996d0 = i14;
                } else {
                    int i15 = this.f1015q;
                    if (i15 != -1) {
                        this.f998e0 = i15;
                    }
                    i6 = this.f1016r;
                    if (i6 != -1) {
                        this.f994c0 = i6;
                        z5 = true;
                    }
                    i7 = this.f1017s;
                    if (i7 != -1) {
                        this.f992b0 = i7;
                        z5 = true;
                    }
                    i8 = this.f1021x;
                    if (i8 != -1) {
                        this.f1001g0 = i8;
                    }
                    i9 = this.f1022y;
                    if (i9 != -1) {
                        this.f999f0 = i9;
                    }
                    if (z5) {
                        this.f1003h0 = 1.0f - f;
                    }
                    if (this.Y && this.R == 1) {
                        if (f5 == -1.0f) {
                            this.f1009k0 = 1.0f - f5;
                            this.f1005i0 = -1;
                            this.f1007j0 = -1;
                        } else {
                            if (i12 != -1) {
                                this.f1007j0 = i12;
                                this.f1005i0 = -1;
                            } else if (i13 != -1) {
                                this.f1005i0 = i13;
                                this.f1007j0 = -1;
                            }
                            this.f1009k0 = -1.0f;
                        }
                    }
                }
                z5 = true;
                i6 = this.f1016r;
                if (i6 != -1) {
                }
                i7 = this.f1017s;
                if (i7 != -1) {
                }
                i8 = this.f1021x;
                if (i8 != -1) {
                }
                i9 = this.f1022y;
                if (i9 != -1) {
                }
                if (z5) {
                }
                if (this.Y) {
                    if (f5 == -1.0f) {
                    }
                }
            } else {
                int i16 = this.f1014p;
                if (i16 != -1) {
                    this.f994c0 = i16;
                }
                int i17 = this.f1015q;
                if (i17 != -1) {
                    this.f992b0 = i17;
                }
                int i18 = this.f1016r;
                if (i18 != -1) {
                    this.f996d0 = i18;
                }
                int i19 = this.f1017s;
                if (i19 != -1) {
                    this.f998e0 = i19;
                }
                int i20 = this.f1021x;
                if (i20 != -1) {
                    this.f999f0 = i20;
                }
                int i21 = this.f1022y;
                if (i21 != -1) {
                    this.f1001g0 = i21;
                }
            }
            if (this.f1016r == -1 && this.f1017s == -1 && this.f1015q == -1 && this.f1014p == -1) {
                int i22 = this.f;
                if (i22 != -1) {
                    this.f996d0 = i22;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i11;
                    }
                } else {
                    int i23 = this.f1000g;
                    if (i23 != -1) {
                        this.f998e0 = i23;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                        }
                    }
                }
                int i24 = this.f995d;
                if (i24 != -1) {
                    this.f992b0 = i24;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                        return;
                    }
                } else {
                    int i25 = this.f997e;
                    if (i25 == -1) {
                        return;
                    }
                    this.f994c0 = i25;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i10;
            }
        }
    }

    public class b implements b.InterfaceC0064b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f1025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1029e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1030g;

        public b(ConstraintLayout constraintLayout) {
            this.f1025a = constraintLayout;
        }

        public static boolean a(int i5, int i6, int i7) {
            if (i5 == i6) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i5);
            View.MeasureSpec.getSize(i5);
            int mode2 = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i7 == size;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
        @SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(q.d dVar, b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int iMax;
            int i5;
            int iMin;
            int i6;
            int baseline;
            int i7;
            if (dVar == null) {
                return;
            }
            if (dVar.f4397d0 == 8 && !dVar.A) {
                aVar.f4689e = 0;
                aVar.f = 0;
                aVar.f4690g = 0;
                return;
            }
            if (dVar.Q == null) {
                return;
            }
            int i8 = aVar.f4685a;
            int i9 = aVar.f4686b;
            int iK = aVar.f4687c;
            int i10 = aVar.f4688d;
            int i11 = this.f1026b + this.f1027c;
            int i12 = this.f1028d;
            View view = (View) dVar.f4395c0;
            int iD = p.f.d(i8);
            q.c cVar = dVar.G;
            q.c cVar2 = dVar.E;
            if (iD == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iK, 1073741824);
            } else if (iD == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i12, -2);
            } else if (iD == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i12, -2);
                boolean z5 = dVar.f4413m == 1;
                int i13 = aVar.f4693j;
                if (i13 == 1 || i13 == 2) {
                    if (aVar.f4693j == 2 || !z5 || (z5 && (view.getMeasuredHeight() == dVar.i())) || (view instanceof d) || dVar.t()) {
                        iK = dVar.k();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iK, 1073741824);
                    }
                }
            } else if (iD != 3) {
                iMakeMeasureSpec = 0;
            } else {
                int i14 = this.f;
                int i15 = cVar2 != null ? cVar2.f4379g + 0 : 0;
                if (cVar != null) {
                    i15 += cVar.f4379g;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i14, i12 + i15, -1);
            }
            int iD2 = p.f.d(i9);
            if (iD2 == 0) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
            } else if (iD2 == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1030g, i11, -2);
            } else if (iD2 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1030g, i11, -2);
                boolean z6 = dVar.f4414n == 1;
                int i16 = aVar.f4693j;
                if (i16 == 1 || i16 == 2) {
                    if (aVar.f4693j == 2 || !z6 || (z6 && (view.getMeasuredWidth() == dVar.k())) || (view instanceof d) || dVar.u()) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dVar.i(), 1073741824);
                    }
                }
            } else if (iD2 != 3) {
                iMakeMeasureSpec2 = 0;
            } else {
                int i17 = this.f1030g;
                int i18 = cVar2 != null ? dVar.F.f4379g + 0 : 0;
                if (cVar != null) {
                    i18 += dVar.H.f4379g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i17, i11 + i18, -1);
            }
            e eVar = (e) dVar.Q;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (eVar != null && c.a.y(constraintLayout.f981j, 256) && view.getMeasuredWidth() == dVar.k() && view.getMeasuredWidth() < eVar.k() && view.getMeasuredHeight() == dVar.i() && view.getMeasuredHeight() < eVar.i() && view.getBaseline() == dVar.X && !dVar.s()) {
                if (a(dVar.C, iMakeMeasureSpec, dVar.k()) && a(dVar.D, iMakeMeasureSpec2, dVar.i())) {
                    aVar.f4689e = dVar.k();
                    aVar.f = dVar.i();
                    aVar.f4690g = dVar.X;
                    return;
                }
            }
            boolean z7 = i8 == 3;
            boolean z8 = i9 == 3;
            boolean z9 = i9 == 4 || i9 == 1;
            boolean z10 = i8 == 4 || i8 == 1;
            boolean z11 = z7 && dVar.T > 0.0f;
            boolean z12 = z8 && dVar.T > 0.0f;
            if (view == null) {
                return;
            }
            a aVar2 = (a) view.getLayoutParams();
            int i19 = aVar.f4693j;
            if (i19 != 1 && i19 != 2 && z7 && dVar.f4413m == 0 && z8 && dVar.f4414n == 0) {
                i7 = -1;
                baseline = 0;
                iMax = 0;
                iMin = 0;
            } else {
                if ((view instanceof s.e) && (dVar instanceof i)) {
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                dVar.C = iMakeMeasureSpec;
                dVar.D = iMakeMeasureSpec2;
                dVar.f4401g = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i20 = dVar.f4415p;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = dVar.f4416q;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = dVar.f4418s;
                if (i22 > 0) {
                    iMin = Math.max(i22, measuredHeight);
                    i5 = iMakeMeasureSpec2;
                } else {
                    i5 = iMakeMeasureSpec2;
                    iMin = measuredHeight;
                }
                int i23 = dVar.t;
                if (i23 > 0) {
                    iMin = Math.min(i23, iMin);
                }
                if (!c.a.y(constraintLayout.f981j, 1)) {
                    if (z11 && z9) {
                        iMax = (int) ((iMin * dVar.T) + 0.5f);
                    } else if (z12 && z10) {
                        iMin = (int) ((iMax / dVar.T) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight == iMin) {
                    baseline = baseline2;
                } else {
                    if (measuredWidth != iMax) {
                        i6 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        i6 = 1073741824;
                    }
                    int iMakeMeasureSpec3 = measuredHeight != iMin ? View.MeasureSpec.makeMeasureSpec(iMin, i6) : i5;
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                    dVar.C = iMakeMeasureSpec;
                    dVar.D = iMakeMeasureSpec3;
                    dVar.f4401g = false;
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMin = measuredHeight2;
                    iMax = measuredWidth2;
                }
                i7 = -1;
            }
            boolean z13 = baseline != i7;
            aVar.f4692i = (iMax == aVar.f4687c && iMin == aVar.f4688d) ? false : true;
            boolean z14 = aVar2.X ? true : z13;
            if (z14 && baseline != -1 && dVar.X != baseline) {
                aVar.f4692i = true;
            }
            aVar.f4689e = iMax;
            aVar.f = iMin;
            aVar.f4691h = z14;
            aVar.f4690g = baseline;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f974a = new SparseArray<>();
        this.f975c = new ArrayList<>(4);
        this.f976d = new e();
        this.f977e = 0;
        this.f = 0;
        this.f978g = Integer.MAX_VALUE;
        this.f979h = Integer.MAX_VALUE;
        this.f980i = true;
        this.f981j = 257;
        this.f982k = null;
        this.f983l = null;
        this.f984m = -1;
        this.f985n = new HashMap<>();
        this.o = new SparseArray<>();
        this.f986p = new b(this);
        this.f987q = 0;
        this.f988r = 0;
        c(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f974a = new SparseArray<>();
        this.f975c = new ArrayList<>(4);
        this.f976d = new e();
        this.f977e = 0;
        this.f = 0;
        this.f978g = Integer.MAX_VALUE;
        this.f979h = Integer.MAX_VALUE;
        this.f980i = true;
        this.f981j = 257;
        this.f982k = null;
        this.f983l = null;
        this.f984m = -1;
        this.f985n = new HashMap<>();
        this.o = new SparseArray<>();
        this.f986p = new b(this);
        this.f987q = 0;
        this.f988r = 0;
        c(attributeSet, i5);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i5, layoutParams);
    }

    public final q.d b(View view) {
        if (view == this) {
            return this.f976d;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).f1011l0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final boolean d() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f975c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.get(i5).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i7 = Integer.parseInt(strArrSplit[0]);
                        int i8 = Integer.parseInt(strArrSplit[1]);
                        int i9 = Integer.parseInt(strArrSplit[2]);
                        int i10 = (int) ((i7 / 1080.0f) * width);
                        int i11 = (int) ((i8 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i10;
                        float f5 = i11;
                        float f6 = i10 + ((int) ((i9 / 1080.0f) * width));
                        canvas.drawLine(f, f5, f6, f5, paint);
                        float f7 = i11 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f6, f5, f6, f7, paint);
                        canvas.drawLine(f6, f7, f, f7, paint);
                        canvas.drawLine(f, f7, f, f5, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f5, f6, f7, paint);
                        canvas.drawLine(f, f7, f6, f5, paint);
                    }
                }
            }
        }
    }

    public final void e(int i5, int i6, int i7, int i8, boolean z5, boolean z6) {
        b bVar = this.f986p;
        int i9 = bVar.f1029e;
        int iResolveSizeAndState = View.resolveSizeAndState(i7 + bVar.f1028d, i5, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i8 + i9, i6, 0) & 16777215;
        int iMin = Math.min(this.f978g, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f979h, iResolveSizeAndState2);
        if (z5) {
            iMin |= 16777216;
        }
        if (z6) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    public final void f(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.f985n == null) {
                this.f985n = new HashMap<>();
            }
            int iIndexOf = str.indexOf("/");
            if (iIndexOf != -1) {
                str = str.substring(iIndexOf + 1);
            }
            this.f985n.put(str, Integer.valueOf(num.intValue()));
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f980i = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int getMaxHeight() {
        return this.f979h;
    }

    public int getMaxWidth() {
        return this.f978g;
    }

    public int getMinHeight() {
        return this.f;
    }

    public int getMinWidth() {
        return this.f977e;
    }

    public int getOptimizationLevel() {
        return this.f976d.f4433y0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            a aVar = (a) childAt.getLayoutParams();
            q.d dVar = aVar.f1011l0;
            if ((childAt.getVisibility() != 8 || aVar.Y || aVar.Z || zIsInEditMode) && !aVar.f990a0) {
                int iL = dVar.l();
                int iM = dVar.m();
                int iK = dVar.k() + iL;
                int i10 = dVar.i() + iM;
                childAt.layout(iL, iM, iK, i10);
                if ((childAt instanceof d) && (content = ((d) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iL, iM, iK, i10);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f975c;
        int size = arrayList.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.get(i11).getClass();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        q.d dVarB = b(view);
        if ((view instanceof Guideline) && !(dVarB instanceof f)) {
            a aVar = (a) view.getLayoutParams();
            f fVar = new f();
            aVar.f1011l0 = fVar;
            aVar.Y = true;
            fVar.F(aVar.R);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.h();
            ((a) view.getLayoutParams()).Z = true;
            ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f975c;
            if (!arrayList.contains(aVar2)) {
                arrayList.add(aVar2);
            }
        }
        this.f974a.put(view.getId(), view);
        this.f980i = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f980i = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.f982k = bVar;
    }

    @Override // android.view.View
    public void setId(int i5) {
        int id = getId();
        SparseArray<View> sparseArray = this.f974a;
        sparseArray.remove(id);
        super.setId(i5);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i5) {
        if (i5 == this.f979h) {
            return;
        }
        this.f979h = i5;
        requestLayout();
    }

    public void setMaxWidth(int i5) {
        if (i5 == this.f978g) {
            return;
        }
        this.f978g = i5;
        requestLayout();
    }

    public void setMinHeight(int i5) {
        if (i5 == this.f) {
            return;
        }
        this.f = i5;
        requestLayout();
    }

    public void setMinWidth(int i5) {
        if (i5 == this.f977e) {
            return;
        }
        this.f977e = i5;
        requestLayout();
    }

    public void setOnConstraintsChanged(s.c cVar) {
        s.b bVar = this.f983l;
        if (bVar != null) {
            bVar.getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void c(AttributeSet attributeSet, int i5) {
        e eVar = this.f976d;
        eVar.f4395c0 = this;
        b bVar = this.f986p;
        eVar.f4426p0 = bVar;
        eVar.f4425o0.f = bVar;
        this.f974a.put(getId(), this);
        this.f982k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c.a.T, i5, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == 9) {
                    this.f977e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f977e);
                } else if (index == 10) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 7) {
                    this.f978g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f978g);
                } else if (index == 8) {
                    this.f979h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f979h);
                } else if (index == 90) {
                    this.f981j = typedArrayObtainStyledAttributes.getInt(index, this.f981j);
                } else if (index == 39) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.f983l = new s.b(getContext(), resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f983l = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.f982k = bVar2;
                        bVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f982k = null;
                    }
                    this.f984m = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        eVar.f4433y0 = this.f981j;
        p.c.f4189p = eVar.L(512);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        int i5;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        int i7;
        e eVar;
        a aVar;
        int i8;
        c.a aVar2;
        int i9;
        int i10;
        int i11;
        q.d dVar;
        q.d dVar2;
        int i12;
        c.a aVar3;
        int i13;
        q.d dVar3;
        q.d dVar4;
        int i14;
        c.a aVar4;
        int i15;
        int i16;
        q.d dVar5;
        q.d dVar6;
        int i17;
        c.a aVar5;
        int i18;
        int i19;
        float f;
        int i20;
        int i21;
        float fAbs;
        int i22;
        String resourceName;
        int id;
        q.d dVar7;
        ConstraintLayout constraintLayout = this;
        int childCount = getChildCount();
        int i23 = 0;
        int i24 = 0;
        while (true) {
            i5 = 1;
            if (i24 >= childCount) {
                z5 = false;
                break;
            }
            if (constraintLayout.getChildAt(i24).isLayoutRequested()) {
                z5 = true;
                break;
            }
            i24++;
        }
        if (z5) {
            boolean zIsInEditMode = isInEditMode();
            int childCount2 = getChildCount();
            for (int i25 = 0; i25 < childCount2; i25++) {
                q.d dVarB = constraintLayout.b(constraintLayout.getChildAt(i25));
                if (dVarB != null) {
                    dVarB.v();
                }
            }
            SparseArray<View> sparseArray = constraintLayout.f974a;
            Object obj = null;
            e eVar2 = constraintLayout.f976d;
            if (zIsInEditMode) {
                for (int i26 = 0; i26 < childCount2; i26++) {
                    View childAt = constraintLayout.getChildAt(i26);
                    try {
                        resourceName = getResources().getResourceName(childAt.getId());
                        constraintLayout.f(resourceName, Integer.valueOf(childAt.getId()));
                        int iIndexOf = resourceName.indexOf(47);
                        if (iIndexOf != -1) {
                            resourceName = resourceName.substring(iIndexOf + 1);
                        }
                        id = childAt.getId();
                    } catch (Resources.NotFoundException unused) {
                    }
                    if (id != 0) {
                        View viewFindViewById = sparseArray.get(id);
                        if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                            constraintLayout.onViewAdded(viewFindViewById);
                        }
                        if (viewFindViewById != constraintLayout) {
                            dVar7 = viewFindViewById == null ? null : ((a) viewFindViewById.getLayoutParams()).f1011l0;
                        }
                        dVar7.f4399e0 = resourceName;
                    }
                    dVar7 = eVar2;
                    dVar7.f4399e0 = resourceName;
                }
            }
            if (constraintLayout.f984m != -1) {
                for (int i27 = 0; i27 < childCount2; i27++) {
                    View childAt2 = constraintLayout.getChildAt(i27);
                    if (childAt2.getId() == constraintLayout.f984m && (childAt2 instanceof c)) {
                        constraintLayout.f982k = ((c) childAt2).getConstraintSet();
                    }
                }
            }
            androidx.constraintlayout.widget.b bVar = constraintLayout.f982k;
            if (bVar != null) {
                bVar.a(constraintLayout);
            }
            eVar2.f4440m0.clear();
            ArrayList<androidx.constraintlayout.widget.a> arrayList = constraintLayout.f975c;
            int size = arrayList.size();
            if (size > 0) {
                int i28 = 0;
                while (i28 < size) {
                    androidx.constraintlayout.widget.a aVar6 = arrayList.get(i28);
                    if (aVar6.isInEditMode()) {
                        aVar6.setIds(aVar6.f);
                    }
                    q.a aVar7 = aVar6.f1035e;
                    if (aVar7 != null) {
                        aVar7.n0 = i23;
                        Arrays.fill(aVar7.f4439m0, obj);
                        int i29 = 0;
                        while (i29 < aVar6.f1033c) {
                            int i30 = aVar6.f1032a[i29];
                            View view = sparseArray.get(i30);
                            if (view == null) {
                                Integer numValueOf = Integer.valueOf(i30);
                                HashMap<Integer, String> map = aVar6.f1037h;
                                String str = map.get(numValueOf);
                                int iE = aVar6.e(constraintLayout, str);
                                if (iE != 0) {
                                    aVar6.f1032a[i29] = iE;
                                    map.put(Integer.valueOf(iE), str);
                                    view = sparseArray.get(iE);
                                }
                            }
                            View view2 = view;
                            if (view2 != null) {
                                q.a aVar8 = aVar6.f1035e;
                                q.d dVarB2 = constraintLayout.b(view2);
                                aVar8.getClass();
                                if (dVarB2 != aVar8 && dVarB2 != null) {
                                    int i31 = aVar8.n0 + i5;
                                    q.d[] dVarArr = aVar8.f4439m0;
                                    if (i31 > dVarArr.length) {
                                        aVar8.f4439m0 = (q.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                    }
                                    q.d[] dVarArr2 = aVar8.f4439m0;
                                    int i32 = aVar8.n0;
                                    dVarArr2[i32] = dVarB2;
                                    aVar8.n0 = i32 + 1;
                                }
                            }
                            i29++;
                            i5 = 1;
                        }
                        aVar6.f1035e.getClass();
                    }
                    i28++;
                    i23 = 0;
                    i5 = 1;
                    obj = null;
                }
            }
            for (int i33 = 0; i33 < childCount2; i33++) {
                View childAt3 = constraintLayout.getChildAt(i33);
                if (childAt3 instanceof d) {
                    d dVar8 = (d) childAt3;
                    if (dVar8.f1113a == -1 && !dVar8.isInEditMode()) {
                        dVar8.setVisibility(dVar8.f1115d);
                    }
                    View viewFindViewById2 = constraintLayout.findViewById(dVar8.f1113a);
                    dVar8.f1114c = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        ((a) viewFindViewById2.getLayoutParams()).f990a0 = true;
                        dVar8.f1114c.setVisibility(0);
                        dVar8.setVisibility(0);
                    }
                }
            }
            SparseArray<q.d> sparseArray2 = constraintLayout.o;
            sparseArray2.clear();
            sparseArray2.put(0, eVar2);
            sparseArray2.put(getId(), eVar2);
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = constraintLayout.getChildAt(i34);
                sparseArray2.put(childAt4.getId(), constraintLayout.b(childAt4));
            }
            int i35 = 0;
            while (i35 < childCount2) {
                View childAt5 = constraintLayout.getChildAt(i35);
                q.d dVarB3 = constraintLayout.b(childAt5);
                if (dVarB3 == null) {
                    z6 = z5;
                    z7 = zIsInEditMode;
                    i6 = childCount2;
                    i7 = i35;
                    eVar = eVar2;
                } else {
                    a aVar9 = (a) childAt5.getLayoutParams();
                    eVar2.f4440m0.add(dVarB3);
                    q.d dVar9 = dVarB3.Q;
                    if (dVar9 != null) {
                        ((j) dVar9).f4440m0.remove(dVarB3);
                        dVarB3.v();
                    }
                    dVarB3.Q = eVar2;
                    aVar9.a();
                    dVarB3.f4397d0 = childAt5.getVisibility();
                    if (aVar9.f990a0) {
                        dVarB3.A = true;
                        dVarB3.f4397d0 = 8;
                    }
                    dVarB3.f4395c0 = childAt5;
                    if (childAt5 instanceof androidx.constraintlayout.widget.a) {
                        ((androidx.constraintlayout.widget.a) childAt5).g(dVarB3, eVar2.f4427q0);
                    }
                    if (aVar9.Y) {
                        f fVar = (f) dVarB3;
                        int i36 = aVar9.f1005i0;
                        int i37 = aVar9.f1007j0;
                        float f5 = aVar9.f1009k0;
                        if (f5 != -1.0f) {
                            if (f5 > -1.0f) {
                                fVar.f4435m0 = f5;
                                fVar.n0 = -1;
                                fVar.f4436o0 = -1;
                            }
                        } else if (i36 != -1) {
                            if (i36 > -1) {
                                fVar.f4435m0 = -1.0f;
                                fVar.n0 = i36;
                                fVar.f4436o0 = -1;
                            }
                        } else if (i37 != -1 && i37 > -1) {
                            fVar.f4435m0 = -1.0f;
                            fVar.n0 = -1;
                            fVar.f4436o0 = i37;
                        }
                        z6 = z5;
                        z7 = zIsInEditMode;
                        i6 = childCount2;
                        i7 = i35;
                        eVar = eVar2;
                    } else {
                        int i38 = aVar9.f992b0;
                        int i39 = aVar9.f994c0;
                        int i40 = aVar9.f996d0;
                        int i41 = aVar9.f998e0;
                        int i42 = aVar9.f999f0;
                        int i43 = aVar9.f1001g0;
                        float f6 = aVar9.f1003h0;
                        i6 = childCount2;
                        int i44 = aVar9.f1012m;
                        eVar = eVar2;
                        c.a aVar10 = c.a.RIGHT;
                        z6 = z5;
                        c.a aVar11 = c.a.LEFT;
                        i7 = i35;
                        c.a aVar12 = c.a.BOTTOM;
                        z7 = zIsInEditMode;
                        c.a aVar13 = c.a.TOP;
                        if (i44 != -1) {
                            q.d dVar10 = sparseArray2.get(i44);
                            if (dVar10 != null) {
                                float f7 = aVar9.o;
                                int i45 = aVar9.f1013n;
                                c.a aVar14 = c.a.CENTER;
                                aVar = aVar9;
                                dVarB3.o(aVar14, dVar10, aVar14, i45, 0);
                                dVarB3.f4423y = f7;
                            } else {
                                aVar = aVar9;
                            }
                        } else {
                            aVar = aVar9;
                            if (i38 != -1) {
                                q.d dVar11 = sparseArray2.get(i38);
                                if (dVar11 != null) {
                                    q.d dVar12 = dVar11;
                                    i8 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                                    aVar2 = aVar11;
                                    i9 = i43;
                                    q.d dVar13 = dVar12;
                                    i10 = i41;
                                    c.a aVar15 = aVar2;
                                    i11 = i40;
                                    dVarB3.o(aVar11, dVar13, aVar15, i8, i42);
                                }
                                i9 = i43;
                                i10 = i41;
                                i11 = i40;
                            } else {
                                if (i39 != -1 && (dVar12 = sparseArray2.get(i39)) != null) {
                                    i8 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                                    aVar2 = aVar10;
                                    i9 = i43;
                                    q.d dVar132 = dVar12;
                                    i10 = i41;
                                    c.a aVar152 = aVar2;
                                    i11 = i40;
                                    dVarB3.o(aVar11, dVar132, aVar152, i8, i42);
                                }
                                i9 = i43;
                                i10 = i41;
                                i11 = i40;
                            }
                            if (i11 != -1) {
                                q.d dVar14 = sparseArray2.get(i11);
                                if (dVar14 != null) {
                                    dVar2 = dVar14;
                                    aVar3 = aVar11;
                                    i12 = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                                    dVarB3.o(aVar10, dVar2, aVar3, i12, i9);
                                }
                                i13 = aVar.f1002h;
                                if (i13 == -1) {
                                    q.d dVar15 = sparseArray2.get(i13);
                                    if (dVar15 != null) {
                                        dVar4 = dVar15;
                                        aVar4 = aVar13;
                                        i14 = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                                        i15 = aVar.f1018u;
                                        dVarB3.o(aVar13, dVar4, aVar4, i14, i15);
                                    }
                                    i16 = aVar.f1006j;
                                    if (i16 == -1) {
                                        q.d dVar16 = sparseArray2.get(i16);
                                        if (dVar16 != null) {
                                            dVar6 = dVar16;
                                            aVar5 = aVar13;
                                            i17 = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                                            i18 = aVar.f1020w;
                                            dVarB3.o(aVar12, dVar6, aVar5, i17, i18);
                                        }
                                        i19 = aVar.f1010l;
                                        if (i19 != -1) {
                                            View view3 = sparseArray.get(i19);
                                            q.d dVar17 = sparseArray2.get(aVar.f1010l);
                                            if (dVar17 != null && view3 != null && (view3.getLayoutParams() instanceof a)) {
                                                a aVar16 = (a) view3.getLayoutParams();
                                                aVar.X = true;
                                                aVar16.X = true;
                                                c.a aVar17 = c.a.BASELINE;
                                                dVarB3.g(aVar17).a(dVar17.g(aVar17), 0, -1);
                                                dVarB3.f4424z = true;
                                                aVar16.f1011l0.f4424z = true;
                                                dVarB3.g(aVar13).g();
                                                dVarB3.g(aVar12).g();
                                            }
                                        }
                                        if (f6 >= 0.0f) {
                                            dVarB3.f4391a0 = f6;
                                        }
                                        f = aVar.A;
                                        if (f >= 0.0f) {
                                            dVarB3.f4393b0 = f;
                                        }
                                    } else {
                                        int i46 = aVar.f1008k;
                                        if (i46 != -1 && (dVar5 = sparseArray2.get(i46)) != null) {
                                            dVar6 = dVar5;
                                            i17 = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                                            aVar5 = aVar12;
                                            i18 = aVar.f1020w;
                                            dVarB3.o(aVar12, dVar6, aVar5, i17, i18);
                                        }
                                        i19 = aVar.f1010l;
                                        if (i19 != -1) {
                                        }
                                        if (f6 >= 0.0f) {
                                        }
                                        f = aVar.A;
                                        if (f >= 0.0f) {
                                        }
                                    }
                                } else {
                                    int i47 = aVar.f1004i;
                                    if (i47 != -1 && (dVar3 = sparseArray2.get(i47)) != null) {
                                        dVar4 = dVar3;
                                        i14 = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                                        aVar4 = aVar12;
                                        i15 = aVar.f1018u;
                                        dVarB3.o(aVar13, dVar4, aVar4, i14, i15);
                                    }
                                    i16 = aVar.f1006j;
                                    if (i16 == -1) {
                                    }
                                }
                            } else {
                                if (i10 != -1 && (dVar = sparseArray2.get(i10)) != null) {
                                    dVar2 = dVar;
                                    i12 = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                                    aVar3 = aVar10;
                                    dVarB3.o(aVar10, dVar2, aVar3, i12, i9);
                                }
                                i13 = aVar.f1002h;
                                if (i13 == -1) {
                                }
                            }
                        }
                        if (z7 && ((i22 = aVar.P) != -1 || aVar.Q != -1)) {
                            int i48 = aVar.Q;
                            dVarB3.V = i22;
                            dVarB3.W = i48;
                        }
                        if (aVar.V) {
                            dVarB3.A(1);
                            dVarB3.C(((ViewGroup.MarginLayoutParams) aVar).width);
                            if (((ViewGroup.MarginLayoutParams) aVar).width == -2) {
                                dVarB3.A(2);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                            if (aVar.S) {
                                dVarB3.A(3);
                            } else {
                                dVarB3.A(4);
                            }
                            dVarB3.g(aVar11).f4379g = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                            dVarB3.g(aVar10).f4379g = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                        } else {
                            dVarB3.A(3);
                            dVarB3.C(0);
                        }
                        if (aVar.W) {
                            dVarB3.B(1);
                            dVarB3.z(((ViewGroup.MarginLayoutParams) aVar).height);
                            if (((ViewGroup.MarginLayoutParams) aVar).height == -2) {
                                dVarB3.B(2);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                            if (aVar.T) {
                                dVarB3.B(3);
                            } else {
                                dVarB3.B(4);
                            }
                            dVarB3.g(aVar13).f4379g = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                            dVarB3.g(aVar12).f4379g = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        } else {
                            dVarB3.B(3);
                            dVarB3.z(0);
                        }
                        String str2 = aVar.B;
                        if (str2 == null || str2.length() == 0) {
                            dVarB3.T = 0.0f;
                        } else {
                            int length = str2.length();
                            int iIndexOf2 = str2.indexOf(44);
                            if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                i20 = -1;
                                i21 = 0;
                            } else {
                                String strSubstring = str2.substring(0, iIndexOf2);
                                i21 = iIndexOf2 + 1;
                                i20 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                            }
                            int iIndexOf3 = str2.indexOf(58);
                            if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                String strSubstring2 = str2.substring(i21);
                                fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : 0.0f;
                                if (fAbs > 0.0f) {
                                    dVarB3.T = fAbs;
                                    dVarB3.U = i20;
                                }
                            } else {
                                String strSubstring3 = str2.substring(i21, iIndexOf3);
                                String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                    try {
                                        float f8 = Float.parseFloat(strSubstring3);
                                        float f9 = Float.parseFloat(strSubstring4);
                                        if (f8 > 0.0f && f9 > 0.0f) {
                                            fAbs = i20 == 1 ? Math.abs(f9 / f8) : Math.abs(f8 / f9);
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                    if (fAbs > 0.0f) {
                                    }
                                }
                            }
                        }
                        float f10 = aVar.D;
                        float[] fArr = dVarB3.f4404h0;
                        fArr[0] = f10;
                        fArr[1] = aVar.E;
                        dVarB3.f4400f0 = aVar.F;
                        dVarB3.f4402g0 = aVar.G;
                        int i49 = aVar.H;
                        int i50 = aVar.J;
                        int i51 = aVar.L;
                        float f11 = aVar.N;
                        dVarB3.f4413m = i49;
                        dVarB3.f4415p = i50;
                        if (i51 == Integer.MAX_VALUE) {
                            i51 = 0;
                        }
                        dVarB3.f4416q = i51;
                        dVarB3.f4417r = f11;
                        if (f11 > 0.0f && f11 < 1.0f && i49 == 0) {
                            dVarB3.f4413m = 2;
                        }
                        int i52 = aVar.I;
                        int i53 = aVar.K;
                        int i54 = aVar.M;
                        float f12 = aVar.O;
                        dVarB3.f4414n = i52;
                        dVarB3.f4418s = i53;
                        if (i54 == Integer.MAX_VALUE) {
                            i54 = 0;
                        }
                        dVarB3.t = i54;
                        dVarB3.f4419u = f12;
                        if (f12 > 0.0f && f12 < 1.0f && i52 == 0) {
                            dVarB3.f4414n = 2;
                        }
                    }
                }
                constraintLayout = this;
                i35 = i7 + 1;
                childCount2 = i6;
                eVar2 = eVar;
                z5 = z6;
                zIsInEditMode = z7;
            }
        }
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0227 A[PHI: r0
  0x0227: PHI (r0v7 boolean) = (r0v6 boolean), (r0v88 boolean) binds: [B:91:0x01c6, B:445:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0548 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i5, int i6) {
        boolean z5;
        int mode;
        int mode2;
        int iMax;
        int iMax2;
        int i7;
        int i8;
        int iMax3;
        int iMin;
        int i9;
        int iK;
        r.e eVar;
        int i10;
        int i11;
        boolean z6;
        boolean z7;
        int i12;
        boolean z8;
        boolean z9;
        b.InterfaceC0064b interfaceC0064b;
        int i13;
        int i14;
        boolean zJ;
        int i15;
        int size;
        int i16;
        int i17;
        int i18;
        e eVar2;
        c.a aVar;
        c.a aVar2;
        boolean z10;
        boolean z11;
        ArrayList<q.d> arrayList;
        int i19;
        boolean z12;
        int i20;
        int i21;
        e eVar3;
        b.InterfaceC0064b interfaceC0064b2;
        boolean z13;
        l lVar;
        n nVar;
        int iK2;
        int i22;
        boolean z14;
        boolean z15;
        r.e eVar4;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z16;
        boolean z17;
        int i28;
        int i29;
        if (!this.f980i) {
            int childCount = getChildCount();
            int i30 = 0;
            while (true) {
                if (i30 >= childCount) {
                    break;
                }
                if (getChildAt(i30).isLayoutRequested()) {
                    this.f980i = true;
                    break;
                }
                i30++;
            }
        }
        boolean z18 = this.f980i;
        e eVar5 = this.f976d;
        if (z18) {
            this.f987q = i5;
            this.f988r = i6;
            eVar5.f4427q0 = d();
            z5 = this.f980i;
            r.b bVar = eVar5.n0;
            if (z5) {
                this.f980i = false;
                if (g()) {
                    bVar.c(eVar5);
                }
            }
            int i31 = this.f981j;
            mode = View.MeasureSpec.getMode(i5);
            int size2 = View.MeasureSpec.getSize(i5);
            mode2 = View.MeasureSpec.getMode(i6);
            int size3 = View.MeasureSpec.getSize(i6);
            int iMax4 = Math.max(0, getPaddingTop());
            int iMax5 = Math.max(0, getPaddingBottom());
            int i32 = iMax4 + iMax5;
            int paddingWidth = getPaddingWidth();
            b bVar2 = this.f986p;
            bVar2.f1026b = iMax4;
            bVar2.f1027c = iMax5;
            bVar2.f1028d = paddingWidth;
            bVar2.f1029e = i32;
            bVar2.f = i5;
            bVar2.f1030g = i6;
            iMax = Math.max(0, getPaddingStart());
            int iMax6 = Math.max(0, getPaddingEnd());
            if (iMax > 0 && iMax6 <= 0) {
                iMax = Math.max(0, getPaddingLeft());
            } else if (d()) {
                iMax = iMax6;
            }
            int i33 = size2 - paddingWidth;
            int i34 = size3 - i32;
            int i35 = bVar2.f1029e;
            int i36 = bVar2.f1028d;
            int childCount2 = getChildCount();
            if (mode == Integer.MIN_VALUE) {
                if (mode == 0) {
                    i28 = childCount2 != 0 ? 2 : 1;
                } else if (mode == 1073741824) {
                    iMax2 = Math.min(this.f978g - i36, i33);
                    i7 = Integer.MIN_VALUE;
                    i8 = 1;
                    if (mode2 != i7) {
                        if (mode2 == 0) {
                            i9 = childCount2 != 0 ? 2 : 1;
                        } else if (mode2 == 1073741824) {
                            iMin = Math.min(this.f979h - i35, i34);
                            i9 = 1;
                            iK = eVar5.k();
                            eVar = eVar5.f4425o0;
                            if (iMax2 == iK || iMin != eVar5.i()) {
                                eVar.f4698c = true;
                            }
                            eVar5.V = 0;
                            eVar5.W = 0;
                            int i37 = this.f978g - i36;
                            int[] iArr = eVar5.f4422x;
                            iArr[0] = i37;
                            iArr[1] = this.f979h - i35;
                            eVar5.Y = 0;
                            eVar5.Z = 0;
                            eVar5.A(i8);
                            eVar5.C(iMax2);
                            eVar5.B(i9);
                            eVar5.z(iMin);
                            i10 = this.f977e - i36;
                            if (i10 < 0) {
                                i10 = 0;
                            }
                            eVar5.Y = i10;
                            i11 = this.f - i35;
                            if (i11 < 0) {
                                i11 = 0;
                            }
                            eVar5.Z = i11;
                            eVar5.f4428s0 = iMax;
                            eVar5.f4429t0 = iMax4;
                            bVar.getClass();
                            b.InterfaceC0064b interfaceC0064b3 = eVar5.f4426p0;
                            int size4 = eVar5.f4440m0.size();
                            int iK3 = eVar5.k();
                            int i38 = eVar5.i();
                            boolean zY = c.a.y(i31, 128);
                            z6 = !zY || c.a.y(i31, 64);
                            if (z6) {
                                z7 = z6;
                                i12 = 1073741824;
                                if (mode != i12) {
                                    z8 = z7 & ((mode != i12 && mode2 == i12) || zY);
                                    if (z8) {
                                    }
                                    if (zJ) {
                                        int i39 = eVar5.f4433y0;
                                        if (size4 > 0) {
                                        }
                                        bVar.c(eVar5);
                                        ArrayList<q.d> arrayList2 = bVar.f4682a;
                                        size = arrayList2.size();
                                        if (size4 <= 0) {
                                        }
                                        if (size <= 0) {
                                        }
                                        eVar2.f4433y0 = i18;
                                        p.c.f4189p = eVar2.L(512);
                                        iK2 = eVar2.k();
                                        i22 = eVar2.i();
                                        z14 = eVar2.f4434z0;
                                        z15 = eVar2.A0;
                                    }
                                } else {
                                    z8 = z7 & ((mode != i12 && mode2 == i12) || zY);
                                    if (z8) {
                                    }
                                    if (zJ) {
                                    }
                                }
                            } else {
                                int i40 = 0;
                                while (i40 < size4) {
                                    q.d dVar = eVar5.f4440m0.get(i40);
                                    int[] iArr2 = dVar.P;
                                    boolean z19 = z6;
                                    boolean z20 = (iArr2[0] == 3) && (iArr2[1] == 3) && dVar.T > 0.0f;
                                    if ((dVar.q() && z20) || ((dVar.r() && z20) || (dVar instanceof i) || dVar.q() || dVar.r())) {
                                        i12 = 1073741824;
                                        z7 = false;
                                        break;
                                    } else {
                                        i40++;
                                        z6 = z19;
                                    }
                                }
                                z7 = z6;
                                i12 = 1073741824;
                                z8 = z7 & ((mode != i12 && mode2 == i12) || zY);
                                if (z8) {
                                    int iMin2 = Math.min(iArr[0], i33);
                                    int iMin3 = Math.min(iArr[1], i34);
                                    if (mode != 1073741824 || eVar5.k() == iMin2) {
                                        eVar4 = eVar;
                                    } else {
                                        eVar5.C(iMin2);
                                        eVar4 = eVar;
                                        eVar4.f4697b = true;
                                    }
                                    if (mode2 == 1073741824 && eVar5.i() != iMin3) {
                                        eVar5.z(iMin3);
                                        eVar4.f4697b = true;
                                    }
                                    if (mode == 1073741824 && mode2 == 1073741824) {
                                        boolean z21 = zY & true;
                                        boolean z22 = eVar4.f4697b;
                                        e eVar6 = eVar4.f4696a;
                                        if (z22 || eVar4.f4698c) {
                                            for (q.d dVar2 : eVar6.f4440m0) {
                                                dVar2.f();
                                                dVar2.f4390a = false;
                                                dVar2.f4396d.n();
                                                dVar2.f4398e.m();
                                            }
                                            eVar6.f();
                                            i27 = 0;
                                            eVar6.f4390a = false;
                                            eVar6.f4396d.n();
                                            eVar6.f4398e.m();
                                            eVar4.f4698c = false;
                                        } else {
                                            i27 = 0;
                                        }
                                        eVar4.b(eVar4.f4699d);
                                        eVar6.V = i27;
                                        eVar6.W = i27;
                                        int iH = eVar6.h(i27);
                                        int iH2 = eVar6.h(1);
                                        if (eVar4.f4697b) {
                                            eVar4.c();
                                        }
                                        int iL = eVar6.l();
                                        int iM = eVar6.m();
                                        z9 = z8;
                                        eVar6.f4396d.f4732h.d(iL);
                                        eVar6.f4398e.f4732h.d(iM);
                                        eVar4.g();
                                        ArrayList<p> arrayList3 = eVar4.f4700e;
                                        interfaceC0064b = interfaceC0064b3;
                                        if (iH == 2 || iH2 == 2) {
                                            if (z21) {
                                                Iterator<p> it = arrayList3.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (!it.next().k()) {
                                                            z21 = false;
                                                            break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            }
                                            if (z21 && iH == 2) {
                                                eVar6.A(1);
                                                i13 = iK3;
                                                eVar6.C(eVar4.d(eVar6, 0));
                                                eVar6.f4396d.f4730e.d(eVar6.k());
                                            } else {
                                                i13 = iK3;
                                            }
                                            if (z21 && iH2 == 2) {
                                                eVar6.B(1);
                                                eVar6.z(eVar4.d(eVar6, 1));
                                                eVar6.f4398e.f4730e.d(eVar6.i());
                                            }
                                        } else {
                                            i13 = iK3;
                                        }
                                        int[] iArr3 = eVar6.P;
                                        int i41 = iArr3[0];
                                        i14 = i38;
                                        if (i41 == 1 || i41 == 4) {
                                            int iK4 = eVar6.k() + iL;
                                            eVar6.f4396d.f4733i.d(iK4);
                                            eVar6.f4396d.f4730e.d(iK4 - iL);
                                            eVar4.g();
                                            int i42 = iArr3[1];
                                            if (i42 == 1 || i42 == 4) {
                                                int i43 = eVar6.i() + iM;
                                                eVar6.f4398e.f4733i.d(i43);
                                                eVar6.f4398e.f4730e.d(i43 - iM);
                                            }
                                            eVar4.g();
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        for (p pVar : arrayList3) {
                                            if (pVar.f4727b != eVar6 || pVar.f4731g) {
                                                pVar.e();
                                            }
                                        }
                                        for (p pVar2 : arrayList3) {
                                            if (z16 || pVar2.f4727b != eVar6) {
                                                if (!pVar2.f4732h.f4711j || ((!pVar2.f4733i.f4711j && !(pVar2 instanceof r.j)) || (!pVar2.f4730e.f4711j && !(pVar2 instanceof r.c) && !(pVar2 instanceof r.j)))) {
                                                    z17 = false;
                                                    break;
                                                }
                                            }
                                        }
                                        z17 = true;
                                        eVar6.A(iH);
                                        eVar6.B(iH2);
                                        zJ = z17;
                                        i24 = 1073741824;
                                        i15 = 2;
                                    } else {
                                        z9 = z8;
                                        interfaceC0064b = interfaceC0064b3;
                                        i13 = iK3;
                                        i14 = i38;
                                        boolean z23 = eVar4.f4697b;
                                        e eVar7 = eVar4.f4696a;
                                        if (z23) {
                                            for (q.d dVar3 : eVar7.f4440m0) {
                                                dVar3.f();
                                                dVar3.f4390a = false;
                                                l lVar2 = dVar3.f4396d;
                                                lVar2.f4730e.f4711j = false;
                                                lVar2.f4731g = false;
                                                lVar2.n();
                                                n nVar2 = dVar3.f4398e;
                                                nVar2.f4730e.f4711j = false;
                                                nVar2.f4731g = false;
                                                nVar2.m();
                                            }
                                            i23 = 0;
                                            eVar7.f();
                                            eVar7.f4390a = false;
                                            l lVar3 = eVar7.f4396d;
                                            lVar3.f4730e.f4711j = false;
                                            lVar3.f4731g = false;
                                            lVar3.n();
                                            n nVar3 = eVar7.f4398e;
                                            nVar3.f4730e.f4711j = false;
                                            nVar3.f4731g = false;
                                            nVar3.m();
                                            eVar4.c();
                                        } else {
                                            i23 = 0;
                                        }
                                        eVar4.b(eVar4.f4699d);
                                        eVar7.V = i23;
                                        eVar7.W = i23;
                                        eVar7.f4396d.f4732h.d(i23);
                                        eVar7.f4398e.f4732h.d(i23);
                                        i24 = 1073741824;
                                        if (mode == 1073741824) {
                                            i25 = 1;
                                            zJ = eVar5.J(i23, zY) & true;
                                            i26 = 1;
                                        } else {
                                            i25 = 1;
                                            zJ = true;
                                            i26 = 0;
                                        }
                                        if (mode2 == 1073741824) {
                                            zJ &= eVar5.J(i25, zY);
                                            i15 = i26 + 1;
                                        } else {
                                            i15 = i26;
                                        }
                                    }
                                    if (zJ) {
                                        eVar5.D(mode == i24, mode2 == i24);
                                    }
                                } else {
                                    z9 = z8;
                                    interfaceC0064b = interfaceC0064b3;
                                    i13 = iK3;
                                    i14 = i38;
                                    zJ = false;
                                    i15 = 0;
                                }
                                if (zJ && i15 == 2) {
                                    eVar2 = eVar5;
                                } else {
                                    int i392 = eVar5.f4433y0;
                                    if (size4 > 0) {
                                        int size5 = eVar5.f4440m0.size();
                                        boolean zL = eVar5.L(64);
                                        b.InterfaceC0064b interfaceC0064b4 = eVar5.f4426p0;
                                        for (int i44 = 0; i44 < size5; i44++) {
                                            q.d dVar4 = eVar5.f4440m0.get(i44);
                                            if (!(dVar4 instanceof f) && !(dVar4 instanceof q.a) && !dVar4.B && (!zL || (lVar = dVar4.f4396d) == null || (nVar = dVar4.f4398e) == null || !lVar.f4730e.f4711j || !nVar.f4730e.f4711j)) {
                                                int iH3 = dVar4.h(0);
                                                int iH4 = dVar4.h(1);
                                                boolean z24 = iH3 == 3 && dVar4.f4413m != 1 && iH4 == 3 && dVar4.f4414n != 1;
                                                if (!z24 && eVar5.L(1) && !(dVar4 instanceof i)) {
                                                    if (iH3 == 3 && dVar4.f4413m == 0 && iH4 != 3 && !dVar4.q()) {
                                                        z24 = true;
                                                    }
                                                    if (iH4 == 3 && dVar4.f4414n == 0 && iH3 != 3 && !dVar4.q()) {
                                                        z24 = true;
                                                    }
                                                    if (iH3 == 3 || iH4 == 3) {
                                                        if (dVar4.T > 0.0f) {
                                                            z24 = true;
                                                        }
                                                    }
                                                    if (z24) {
                                                        bVar.a(interfaceC0064b4, dVar4, 0);
                                                    }
                                                }
                                                if (z24) {
                                                }
                                            }
                                        }
                                        ConstraintLayout constraintLayout = ((b) interfaceC0064b4).f1025a;
                                        int childCount3 = constraintLayout.getChildCount();
                                        for (int i45 = 0; i45 < childCount3; i45++) {
                                            View childAt = constraintLayout.getChildAt(i45);
                                            if (childAt instanceof d) {
                                                d dVar5 = (d) childAt;
                                                if (dVar5.f1114c != null) {
                                                    a aVar3 = (a) dVar5.getLayoutParams();
                                                    a aVar4 = (a) dVar5.f1114c.getLayoutParams();
                                                    q.d dVar6 = aVar4.f1011l0;
                                                    dVar6.f4397d0 = 0;
                                                    q.d dVar7 = aVar3.f1011l0;
                                                    if (dVar7.P[0] != 1) {
                                                        dVar7.C(dVar6.k());
                                                    }
                                                    q.d dVar8 = aVar3.f1011l0;
                                                    if (dVar8.P[1] != 1) {
                                                        dVar8.z(aVar4.f1011l0.i());
                                                    }
                                                    aVar4.f1011l0.f4397d0 = 8;
                                                }
                                            }
                                        }
                                        ArrayList<androidx.constraintlayout.widget.a> arrayList4 = constraintLayout.f975c;
                                        int size6 = arrayList4.size();
                                        if (size6 > 0) {
                                            for (int i46 = 0; i46 < size6; i46++) {
                                                arrayList4.get(i46).getClass();
                                            }
                                        }
                                    }
                                    bVar.c(eVar5);
                                    ArrayList<q.d> arrayList22 = bVar.f4682a;
                                    size = arrayList22.size();
                                    if (size4 <= 0) {
                                        i16 = i13;
                                        i17 = i14;
                                        bVar.b(eVar5, i16, i17);
                                    } else {
                                        i16 = i13;
                                        i17 = i14;
                                    }
                                    if (size <= 0) {
                                        int[] iArr4 = eVar5.P;
                                        boolean z25 = iArr4[0] == 2;
                                        boolean z26 = iArr4[1] == 2;
                                        int iK5 = eVar5.k();
                                        e eVar8 = bVar.f4684c;
                                        int iMax7 = Math.max(iK5, eVar8.Y);
                                        int iMax8 = Math.max(eVar5.i(), eVar8.Z);
                                        int i47 = 0;
                                        boolean z27 = false;
                                        while (true) {
                                            aVar = c.a.BOTTOM;
                                            aVar2 = c.a.RIGHT;
                                            if (i47 >= size) {
                                                break;
                                            }
                                            q.d dVar9 = arrayList22.get(i47);
                                            int i48 = i392;
                                            if (dVar9 instanceof i) {
                                                int iK6 = dVar9.k();
                                                i20 = i16;
                                                int i49 = dVar9.i();
                                                i21 = i17;
                                                eVar3 = eVar5;
                                                interfaceC0064b2 = interfaceC0064b;
                                                boolean zA = z27 | bVar.a(interfaceC0064b2, dVar9, 1);
                                                int iK7 = dVar9.k();
                                                boolean z28 = zA;
                                                int i50 = dVar9.i();
                                                if (iK7 != iK6) {
                                                    dVar9.C(iK7);
                                                    if (z25 && dVar9.l() + dVar9.R > iMax7) {
                                                        iMax7 = Math.max(iMax7, dVar9.g(aVar2).d() + dVar9.l() + dVar9.R);
                                                    }
                                                    z28 = true;
                                                }
                                                if (i50 != i49) {
                                                    dVar9.z(i50);
                                                    if (z26 && dVar9.m() + dVar9.S > iMax8) {
                                                        iMax8 = Math.max(iMax8, dVar9.g(aVar).d() + dVar9.m() + dVar9.S);
                                                    }
                                                    z13 = true;
                                                } else {
                                                    z13 = z28;
                                                }
                                                z27 = z13 | false;
                                            } else {
                                                i20 = i16;
                                                i21 = i17;
                                                eVar3 = eVar5;
                                                interfaceC0064b2 = interfaceC0064b;
                                            }
                                            i47++;
                                            interfaceC0064b = interfaceC0064b2;
                                            i392 = i48;
                                            eVar5 = eVar3;
                                            i16 = i20;
                                            i17 = i21;
                                        }
                                        i18 = i392;
                                        int i51 = i16;
                                        int i52 = i17;
                                        e eVar9 = eVar5;
                                        b.InterfaceC0064b interfaceC0064b5 = interfaceC0064b;
                                        int i53 = 0;
                                        int i54 = 2;
                                        while (i53 < i54) {
                                            int i55 = 0;
                                            while (i55 < size) {
                                                q.d dVar10 = arrayList22.get(i55);
                                                if ((!(dVar10 instanceof g) || (dVar10 instanceof i)) && !(dVar10 instanceof f)) {
                                                    if (dVar10.f4397d0 != 8 && ((!z9 || !dVar10.f4396d.f4730e.f4711j || !dVar10.f4398e.f4730e.f4711j) && !(dVar10 instanceof i))) {
                                                        int iK8 = dVar10.k();
                                                        int i56 = dVar10.i();
                                                        arrayList = arrayList22;
                                                        int i57 = dVar10.X;
                                                        i19 = size;
                                                        boolean zA2 = bVar.a(interfaceC0064b5, dVar10, i53 == 1 ? 2 : 1) | z27;
                                                        int iK9 = dVar10.k();
                                                        boolean z29 = zA2;
                                                        int i58 = dVar10.i();
                                                        if (iK9 != iK8) {
                                                            dVar10.C(iK9);
                                                            if (z25 && dVar10.l() + dVar10.R > iMax7) {
                                                                iMax7 = Math.max(iMax7, dVar10.g(aVar2).d() + dVar10.l() + dVar10.R);
                                                            }
                                                            z29 = true;
                                                        }
                                                        if (i58 != i56) {
                                                            dVar10.z(i58);
                                                            if (z26 && dVar10.m() + dVar10.S > iMax8) {
                                                                iMax8 = Math.max(iMax8, dVar10.g(aVar).d() + dVar10.m() + dVar10.S);
                                                            }
                                                            z12 = true;
                                                        } else {
                                                            z12 = z29;
                                                        }
                                                        z27 = (!dVar10.f4424z || i57 == dVar10.X) ? z12 : true;
                                                    }
                                                    i55++;
                                                    arrayList22 = arrayList;
                                                    size = i19;
                                                }
                                                arrayList = arrayList22;
                                                i19 = size;
                                                i55++;
                                                arrayList22 = arrayList;
                                                size = i19;
                                            }
                                            ArrayList<q.d> arrayList5 = arrayList22;
                                            int i59 = size;
                                            if (!z27) {
                                                break;
                                            }
                                            bVar.b(eVar9, i51, i52);
                                            i53++;
                                            arrayList22 = arrayList5;
                                            size = i59;
                                            i54 = 2;
                                            z27 = false;
                                        }
                                        eVar2 = eVar9;
                                        if (z27) {
                                            bVar.b(eVar2, i51, i52);
                                            if (eVar2.k() < iMax7) {
                                                eVar2.C(iMax7);
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (eVar2.i() < iMax8) {
                                                eVar2.z(iMax8);
                                                z11 = true;
                                            } else {
                                                z11 = z10;
                                            }
                                            if (z11) {
                                                bVar.b(eVar2, i51, i52);
                                            }
                                        }
                                    } else {
                                        i18 = i392;
                                        eVar2 = eVar5;
                                    }
                                    eVar2.f4433y0 = i18;
                                    p.c.f4189p = eVar2.L(512);
                                }
                                iK2 = eVar2.k();
                                i22 = eVar2.i();
                                z14 = eVar2.f4434z0;
                                z15 = eVar2.A0;
                            }
                        }
                        iMin = 0;
                        iK = eVar5.k();
                        eVar = eVar5.f4425o0;
                        if (iMax2 == iK) {
                            eVar.f4698c = true;
                            eVar5.V = 0;
                            eVar5.W = 0;
                            int i372 = this.f978g - i36;
                            int[] iArr5 = eVar5.f4422x;
                            iArr5[0] = i372;
                            iArr5[1] = this.f979h - i35;
                            eVar5.Y = 0;
                            eVar5.Z = 0;
                            eVar5.A(i8);
                            eVar5.C(iMax2);
                            eVar5.B(i9);
                            eVar5.z(iMin);
                            i10 = this.f977e - i36;
                            if (i10 < 0) {
                            }
                            eVar5.Y = i10;
                            i11 = this.f - i35;
                            if (i11 < 0) {
                            }
                            eVar5.Z = i11;
                            eVar5.f4428s0 = iMax;
                            eVar5.f4429t0 = iMax4;
                            bVar.getClass();
                            b.InterfaceC0064b interfaceC0064b32 = eVar5.f4426p0;
                            int size42 = eVar5.f4440m0.size();
                            int iK32 = eVar5.k();
                            int i382 = eVar5.i();
                            boolean zY2 = c.a.y(i31, 128);
                            if (zY2) {
                                if (z6) {
                                }
                            }
                        }
                    } else {
                        if (childCount2 != 0) {
                            iMax3 = i34;
                        }
                        iMin = iMax3;
                        i9 = 2;
                        iK = eVar5.k();
                        eVar = eVar5.f4425o0;
                        if (iMax2 == iK) {
                        }
                    }
                    iMax3 = Math.max(0, this.f);
                    iMin = iMax3;
                    i9 = 2;
                    iK = eVar5.k();
                    eVar = eVar5.f4425o0;
                    if (iMax2 == iK) {
                    }
                }
                i8 = i28;
                i7 = Integer.MIN_VALUE;
                iMax2 = 0;
                if (mode2 != i7) {
                }
                iMax3 = Math.max(0, this.f);
                iMin = iMax3;
                i9 = 2;
                iK = eVar5.k();
                eVar = eVar5.f4425o0;
                if (iMax2 == iK) {
                }
            } else {
                if (childCount2 != 0) {
                    iMax2 = i33;
                }
                i7 = Integer.MIN_VALUE;
                i8 = 2;
                if (mode2 != i7) {
                }
                iMax3 = Math.max(0, this.f);
                iMin = iMax3;
                i9 = 2;
                iK = eVar5.k();
                eVar = eVar5.f4425o0;
                if (iMax2 == iK) {
                }
            }
            iMax2 = Math.max(0, this.f977e);
            i7 = Integer.MIN_VALUE;
            i8 = 2;
            if (mode2 != i7) {
            }
            iMax3 = Math.max(0, this.f);
            iMin = iMax3;
            i9 = 2;
            iK = eVar5.k();
            eVar = eVar5.f4425o0;
            if (iMax2 == iK) {
            }
        } else {
            int i60 = this.f987q;
            if (i60 == i5 && this.f988r == i6) {
                iK2 = eVar5.k();
                i29 = eVar5.i();
            } else {
                if (i60 == i5 && View.MeasureSpec.getMode(i5) == 1073741824 && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.f988r) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i6) >= eVar5.i()) {
                    this.f987q = i5;
                    this.f988r = i6;
                    iK2 = eVar5.k();
                    i29 = eVar5.i();
                }
                this.f987q = i5;
                this.f988r = i6;
                eVar5.f4427q0 = d();
                z5 = this.f980i;
                r.b bVar3 = eVar5.n0;
                if (z5) {
                }
                int i312 = this.f981j;
                mode = View.MeasureSpec.getMode(i5);
                int size22 = View.MeasureSpec.getSize(i5);
                mode2 = View.MeasureSpec.getMode(i6);
                int size32 = View.MeasureSpec.getSize(i6);
                int iMax42 = Math.max(0, getPaddingTop());
                int iMax52 = Math.max(0, getPaddingBottom());
                int i322 = iMax42 + iMax52;
                int paddingWidth2 = getPaddingWidth();
                b bVar22 = this.f986p;
                bVar22.f1026b = iMax42;
                bVar22.f1027c = iMax52;
                bVar22.f1028d = paddingWidth2;
                bVar22.f1029e = i322;
                bVar22.f = i5;
                bVar22.f1030g = i6;
                iMax = Math.max(0, getPaddingStart());
                int iMax62 = Math.max(0, getPaddingEnd());
                if (iMax > 0) {
                    if (d()) {
                    }
                    int i332 = size22 - paddingWidth2;
                    int i342 = size32 - i322;
                    int i352 = bVar22.f1029e;
                    int i362 = bVar22.f1028d;
                    int childCount22 = getChildCount();
                    if (mode == Integer.MIN_VALUE) {
                    }
                    iMax2 = Math.max(0, this.f977e);
                    i7 = Integer.MIN_VALUE;
                    i8 = 2;
                    if (mode2 != i7) {
                    }
                    iMax3 = Math.max(0, this.f);
                    iMin = iMax3;
                    i9 = 2;
                    iK = eVar5.k();
                    eVar = eVar5.f4425o0;
                    if (iMax2 == iK) {
                    }
                }
            }
            boolean z30 = eVar5.f4434z0;
            z15 = eVar5.A0;
            z14 = z30;
            i22 = i29;
        }
        e(i5, i6, iK2, i22, z14, z15);
    }

    public void setOptimizationLevel(int i5) {
        this.f981j = i5;
        e eVar = this.f976d;
        eVar.f4433y0 = i5;
        p.c.f4189p = eVar.L(512);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f974a.remove(view.getId());
        q.d dVarB = b(view);
        this.f976d.f4440m0.remove(dVarB);
        dVarB.v();
        this.f975c.remove(view);
        this.f980i = true;
    }
}
