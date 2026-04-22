package v1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g f5259m = new g(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v.a f5260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v.a f5261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v.a f5262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v.a f5263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f5264e;
    public final c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f5266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f5267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f5268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f5269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f5270l;

    public i() {
        this.f5260a = new h();
        this.f5261b = new h();
        this.f5262c = new h();
        this.f5263d = new h();
        this.f5264e = new v1.a(0.0f);
        this.f = new v1.a(0.0f);
        this.f5265g = new v1.a(0.0f);
        this.f5266h = new v1.a(0.0f);
        this.f5267i = new e();
        this.f5268j = new e();
        this.f5269k = new e();
        this.f5270l = new e();
    }

    public static c b(TypedArray typedArray, int i5, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i5);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i6 = typedValuePeekValue.type;
        return i6 == 5 ? new v1.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i6 == 6 ? new g(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean c(RectF rectF) {
        boolean z5 = this.f5270l.getClass().equals(e.class) && this.f5268j.getClass().equals(e.class) && this.f5267i.getClass().equals(e.class) && this.f5269k.getClass().equals(e.class);
        float fA = this.f5264e.a(rectF);
        return z5 && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f5266h.a(rectF) > fA ? 1 : (this.f5266h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f5265g.a(rectF) > fA ? 1 : (this.f5265g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f5261b instanceof h) && (this.f5260a instanceof h) && (this.f5262c instanceof h) && (this.f5263d instanceof h));
    }

    public static a a(Context context, int i5, int i6, c cVar) {
        if (i6 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i5);
            i5 = i6;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i5, v.a.H);
        try {
            int i7 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i8 = typedArrayObtainStyledAttributes.getInt(3, i7);
            int i9 = typedArrayObtainStyledAttributes.getInt(4, i7);
            int i10 = typedArrayObtainStyledAttributes.getInt(2, i7);
            int i11 = typedArrayObtainStyledAttributes.getInt(1, i7);
            c cVarB = b(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarB2 = b(typedArrayObtainStyledAttributes, 8, cVarB);
            c cVarB3 = b(typedArrayObtainStyledAttributes, 9, cVarB);
            c cVarB4 = b(typedArrayObtainStyledAttributes, 7, cVarB);
            c cVarB5 = b(typedArrayObtainStyledAttributes, 6, cVarB);
            a aVar = new a();
            v.a aVarX = c.a.x(i8);
            aVar.f5271a = aVarX;
            float fB = a.b(aVarX);
            if (fB != -1.0f) {
                aVar.f5275e = new v1.a(fB);
            }
            aVar.f5275e = cVarB2;
            v.a aVarX2 = c.a.x(i9);
            aVar.f5272b = aVarX2;
            float fB2 = a.b(aVarX2);
            if (fB2 != -1.0f) {
                aVar.f = new v1.a(fB2);
            }
            aVar.f = cVarB3;
            v.a aVarX3 = c.a.x(i10);
            aVar.f5273c = aVarX3;
            float fB3 = a.b(aVarX3);
            if (fB3 != -1.0f) {
                aVar.f5276g = new v1.a(fB3);
            }
            aVar.f5276g = cVarB4;
            v.a aVarX4 = c.a.x(i11);
            aVar.f5274d = aVarX4;
            float fB4 = a.b(aVarX4);
            if (fB4 != -1.0f) {
                aVar.f5277h = new v1.a(fB4);
            }
            aVar.f5277h = cVarB5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final i d(float f) {
        a aVar = new a(this);
        aVar.f5275e = new v1.a(f);
        aVar.f = new v1.a(f);
        aVar.f5276g = new v1.a(f);
        aVar.f5277h = new v1.a(f);
        return new i(aVar);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v.a f5271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public v.a f5272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public v.a f5273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public v.a f5274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f5275e;
        public c f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f5276g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f5277h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final e f5278i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final e f5279j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final e f5280k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final e f5281l;

        public a() {
            this.f5271a = new h();
            this.f5272b = new h();
            this.f5273c = new h();
            this.f5274d = new h();
            this.f5275e = new v1.a(0.0f);
            this.f = new v1.a(0.0f);
            this.f5276g = new v1.a(0.0f);
            this.f5277h = new v1.a(0.0f);
            this.f5278i = new e();
            this.f5279j = new e();
            this.f5280k = new e();
            this.f5281l = new e();
        }

        public static float b(v.a aVar) {
            if (aVar instanceof h) {
                return ((h) aVar).P;
            }
            if (aVar instanceof d) {
                return ((d) aVar).P;
            }
            return -1.0f;
        }

        public final i a() {
            return new i(this);
        }

        public a(i iVar) {
            this.f5271a = new h();
            this.f5272b = new h();
            this.f5273c = new h();
            this.f5274d = new h();
            this.f5275e = new v1.a(0.0f);
            this.f = new v1.a(0.0f);
            this.f5276g = new v1.a(0.0f);
            this.f5277h = new v1.a(0.0f);
            this.f5278i = new e();
            this.f5279j = new e();
            this.f5280k = new e();
            this.f5281l = new e();
            this.f5271a = iVar.f5260a;
            this.f5272b = iVar.f5261b;
            this.f5273c = iVar.f5262c;
            this.f5274d = iVar.f5263d;
            this.f5275e = iVar.f5264e;
            this.f = iVar.f;
            this.f5276g = iVar.f5265g;
            this.f5277h = iVar.f5266h;
            this.f5278i = iVar.f5267i;
            this.f5279j = iVar.f5268j;
            this.f5280k = iVar.f5269k;
            this.f5281l = iVar.f5270l;
        }
    }

    public i(a aVar) {
        this.f5260a = aVar.f5271a;
        this.f5261b = aVar.f5272b;
        this.f5262c = aVar.f5273c;
        this.f5263d = aVar.f5274d;
        this.f5264e = aVar.f5275e;
        this.f = aVar.f;
        this.f5265g = aVar.f5276g;
        this.f5266h = aVar.f5277h;
        this.f5267i = aVar.f5278i;
        this.f5268j = aVar.f5279j;
        this.f5269k = aVar.f5280k;
        this.f5270l = aVar.f5281l;
    }
}
