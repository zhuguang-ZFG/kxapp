package a1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import g0.p;
import g0.v;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import p1.j;
import p1.m;
import s1.c;
import s1.d;
import v1.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends Drawable implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f17a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f18c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f19d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f20e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f22h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0000a f23i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f24j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f27m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f28n;
    public float o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<View> f29p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference<FrameLayout> f30q;

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    public static final class C0000a implements Parcelable {
        public static final Parcelable.Creator<C0000a> CREATOR = new C0001a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f34e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f35g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f36h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f37i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f38j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f39k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f40l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f41m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f42n;
        public int o;

        /* JADX INFO: renamed from: a1.a$a$a, reason: collision with other inner class name */
        public static class C0001a implements Parcelable.Creator<C0000a> {
            @Override // android.os.Parcelable.Creator
            public final C0000a createFromParcel(Parcel parcel) {
                return new C0000a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C0000a[] newArray(int i5) {
                return new C0000a[i5];
            }
        }

        public C0000a(Context context) {
            this.f33d = 255;
            this.f34e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, v.a.K);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, 3);
            c.a(context, typedArrayObtainStyledAttributes, 4);
            c.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i5 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i5, 0);
            typedArrayObtainStyledAttributes.getString(i5);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            c.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, v.a.B);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f32c = colorStateListA.getDefaultColor();
            this.f35g = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.f36h = R.plurals.mtrl_badge_content_description;
            this.f37i = R.string.mtrl_exceed_max_badge_number_content_description;
            this.f39k = true;
        }

        public C0000a(Parcel parcel) {
            this.f33d = 255;
            this.f34e = -1;
            this.f31a = parcel.readInt();
            this.f32c = parcel.readInt();
            this.f33d = parcel.readInt();
            this.f34e = parcel.readInt();
            this.f = parcel.readInt();
            this.f35g = parcel.readString();
            this.f36h = parcel.readInt();
            this.f38j = parcel.readInt();
            this.f40l = parcel.readInt();
            this.f41m = parcel.readInt();
            this.f42n = parcel.readInt();
            this.o = parcel.readInt();
            this.f39k = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f31a);
            parcel.writeInt(this.f32c);
            parcel.writeInt(this.f33d);
            parcel.writeInt(this.f34e);
            parcel.writeInt(this.f);
            parcel.writeString(this.f35g.toString());
            parcel.writeInt(this.f36h);
            parcel.writeInt(this.f38j);
            parcel.writeInt(this.f40l);
            parcel.writeInt(this.f41m);
            parcel.writeInt(this.f42n);
            parcel.writeInt(this.o);
            parcel.writeInt(this.f39k ? 1 : 0);
        }
    }

    @Override // p1.j.b
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        if (d() <= this.f26l) {
            return NumberFormat.getInstance().format(d());
        }
        Context context = this.f17a.get();
        return context == null ? GcodePreprocessorUtils.EMPTY : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f26l), "+");
    }

    public final FrameLayout c() {
        WeakReference<FrameLayout> weakReference = this.f30q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean e() {
        return this.f23i.f34e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f23i.f33d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f20e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f20e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, p1.j.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public final void f(View view, FrameLayout frameLayout) {
        this.f29p = new WeakReference<>(view);
        this.f30q = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        g();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        float f;
        Context context = this.f17a.get();
        WeakReference<View> weakReference = this.f29p;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f20e;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference<FrameLayout> weakReference2 = this.f30q;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        C0000a c0000a = this.f23i;
        int i5 = c0000a.f41m + c0000a.o;
        int i6 = c0000a.f38j;
        this.f25k = (i6 == 8388691 || i6 == 8388693) ? rect3.bottom - i5 : rect3.top + i5;
        int iD = d();
        float f5 = this.f21g;
        if (iD <= 9) {
            if (!e()) {
                f5 = this.f;
            }
            this.f27m = f5;
            this.o = f5;
            this.f28n = f5;
        } else {
            this.f27m = f5;
            this.o = f5;
            this.f28n = (this.f19d.a(b()) / 2.0f) + this.f22h;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        int i7 = c0000a.f40l + c0000a.f42n;
        int i8 = c0000a.f38j;
        if (i8 == 8388659 || i8 == 8388691) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            f = view.getLayoutDirection() == 0 ? (rect3.left - this.f28n) + dimensionPixelSize + i7 : ((rect3.right + this.f28n) - dimensionPixelSize) - i7;
        } else {
            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
            if (view.getLayoutDirection() == 0) {
            }
        }
        this.f24j = f;
        float f6 = this.f25k;
        float f7 = this.f28n;
        float f8 = this.o;
        rect2.set((int) (f - f7), (int) (f6 - f8), (int) (f + f7), (int) (f6 + f8));
        float f9 = this.f27m;
        f fVar = this.f18c;
        fVar.setShapeAppearanceModel(fVar.f5220a.f5240a.d(f9));
        if (rect.equals(rect2)) {
            return;
        }
        fVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        this.f23i.f33d = i5;
        this.f19d.f4281a.setAlpha(i5);
        invalidateSelf();
    }

    public a(Context context) {
        d dVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f17a = weakReference;
        m.c(context, m.f4289b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f20e = new Rect();
        this.f18c = new f();
        this.f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.f22h = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f21g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        j jVar = new j(this);
        this.f19d = jVar;
        jVar.f4281a.setTextAlign(Paint.Align.CENTER);
        this.f23i = new C0000a(context);
        Context context3 = weakReference.get();
        if (context3 != null && jVar.f != (dVar = new d(context3, R.style.TextAppearance_MaterialComponents_Badge)) && (context2 = weakReference.get()) != null) {
            jVar.b(dVar, context2);
            g();
        }
    }

    public final int d() {
        if (!e()) {
            return 0;
        }
        return this.f23i.f34e;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && this.f23i.f33d != 0 && isVisible()) {
            this.f18c.draw(canvas);
            if (e()) {
                Rect rect = new Rect();
                String strB = b();
                j jVar = this.f19d;
                jVar.f4281a.getTextBounds(strB, 0, strB.length(), rect);
                canvas.drawText(strB, this.f24j, this.f25k + (rect.height() / 2), jVar.f4281a);
            }
        }
    }
}
