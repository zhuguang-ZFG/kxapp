package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.widget.j;
import com.kvenjoy.kdraw.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static p0 f887i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, n.i<ColorStateList>> f889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n.h<String, e> f890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n.i<String> f891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, n.e<WeakReference<Drawable.ConstantState>>> f892d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f893e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f886h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f888j = new c();

    public static class a implements e {
        @Override // androidx.appcompat.widget.p0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return e.a.g(context, theme, context.getResources(), attributeSet, xmlResourceParser);
            } catch (Exception e5) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e5);
                return null;
            }
        }
    }

    public static class c extends n.f<Integer, PorterDuffColorFilter> {
        public c() {
            super(6);
        }
    }

    public static class d implements e {
        @Override // androidx.appcompat.widget.p0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute == null) {
                return null;
            }
            try {
                Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                drawable.inflate(context.getResources(), xmlResourceParser, attributeSet, theme);
                return drawable;
            } catch (Exception e5) {
                Log.e("DrawableDelegate", "Exception while inflating <drawable>", e5);
                return null;
            }
        }
    }

    public interface e {
        Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
    }

    public static synchronized p0 d() {
        if (f887i == null) {
            p0 p0Var = new p0();
            f887i = p0Var;
            j(p0Var);
        }
        return f887i;
    }

    public static void j(p0 p0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            p0Var.a("vector", new g());
            p0Var.a("animated-vector", new b());
            p0Var.a("animated-selector", new a());
            p0Var.a("drawable", new d());
        }
    }

    public final void a(String str, e eVar) {
        if (this.f890b == null) {
            this.f890b = new n.h<>();
        }
        this.f890b.put(str, eVar);
    }

    public final synchronized void b(Context context, long j5, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            n.e<WeakReference<Drawable.ConstantState>> eVar = this.f892d.get(context);
            if (eVar == null) {
                eVar = new n.e<>();
                this.f892d.put(context, eVar);
            }
            eVar.f(j5, new WeakReference<>(constantState));
        }
    }

    public final synchronized Drawable e(Context context, long j5) {
        n.e<WeakReference<Drawable.ConstantState>> eVar = this.f892d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j5, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iL = c.a.l(eVar.f3901c, eVar.f3903e, j5);
            if (iL >= 0) {
                Object[] objArr = eVar.f3902d;
                Object obj = objArr[iL];
                Object obj2 = n.e.f;
                if (obj != obj2) {
                    objArr[iL] = obj2;
                    eVar.f3900a = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i5) {
        return g(context, i5, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (((r0 instanceof u0.f) || "android.graphics.drawable.VectorDrawable".equals(r0.getClass().getName())) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019a A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:3:0x0001, B:16:0x002d, B:18:0x0032, B:20:0x0038, B:22:0x003e, B:25:0x004c, B:29:0x005d, B:31:0x0061, B:32:0x0068, B:60:0x00ea, B:62:0x00f0, B:64:0x00f8, B:66:0x00fe, B:68:0x0104, B:69:0x0108, B:76:0x011d, B:74:0x0119, B:78:0x0123, B:82:0x013a, B:89:0x0170, B:93:0x019a, B:100:0x01a7, B:35:0x0082, B:37:0x0086, B:39:0x0092, B:40:0x009a, B:45:0x00a6, B:47:0x00b9, B:49:0x00c3, B:52:0x00cf, B:53:0x00d6, B:55:0x00d8, B:57:0x00e1, B:28:0x0056, B:6:0x0008, B:8:0x0013, B:10:0x0017, B:103:0x01ac, B:104:0x01b5), top: B:108:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable g(Context context, int i5, boolean z5) {
        Drawable drawableMutate;
        int next;
        try {
            boolean z6 = false;
            if (!this.f) {
                this.f = true;
                Drawable drawableF = f(context, R.drawable.abc_vector_test);
                if (drawableF != null) {
                }
                this.f = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
            n.h<String, e> hVar = this.f890b;
            Drawable drawable = null;
            mode = null;
            PorterDuff.Mode mode = null;
            if (hVar == null || hVar.isEmpty()) {
                drawableMutate = null;
            } else {
                n.i<String> iVar = this.f891c;
                if (iVar != null) {
                    String str = (String) iVar.c(i5, null);
                    if ("appcompat_skip_skip".equals(str) || (str != null && this.f890b.getOrDefault(str, null) == null)) {
                    }
                } else {
                    this.f891c = new n.i<>();
                }
                if (this.f893e == null) {
                    this.f893e = new TypedValue();
                }
                TypedValue typedValue = this.f893e;
                Resources resources = context.getResources();
                resources.getValue(i5, typedValue, true);
                long j5 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
                drawableMutate = e(context, j5);
                if (drawableMutate == null) {
                    CharSequence charSequence = typedValue.string;
                    if (charSequence != null && charSequence.toString().endsWith(".xml")) {
                        try {
                            XmlResourceParser xml = resources.getXml(i5);
                            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                            do {
                                next = xml.next();
                                if (next == 2) {
                                    break;
                                }
                            } while (next != 1);
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found");
                            }
                            String name = xml.getName();
                            this.f891c.a(i5, name);
                            e orDefault = this.f890b.getOrDefault(name, null);
                            if (orDefault != null) {
                                drawableMutate = orDefault.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                            }
                            if (drawableMutate != null) {
                                drawableMutate.setChangingConfigurations(typedValue.changingConfigurations);
                                b(context, j5, drawableMutate);
                            }
                        } catch (Exception e5) {
                            Log.e("ResourceManagerInternal", "Exception while inflating drawable", e5);
                        }
                    }
                    if (drawableMutate == null) {
                        this.f891c.a(i5, "appcompat_skip_skip");
                    }
                }
            }
            if (drawableMutate == null) {
                drawableMutate = c(context, i5);
            }
            if (drawableMutate == null) {
                Object obj = x.a.f5997a;
                drawableMutate = context.getDrawable(i5);
            }
            if (drawableMutate != null) {
                ColorStateList colorStateListI = i(context, i5);
                if (colorStateListI != null) {
                    if (g0.a(drawableMutate)) {
                        drawableMutate = drawableMutate.mutate();
                    }
                    Drawable drawableG = a0.b.g(drawableMutate);
                    drawableG.setTintList(colorStateListI);
                    if (this.f894g != null && i5 == 2131230792) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    }
                    if (mode != null) {
                        drawableG.setTintMode(mode);
                    }
                    drawable = drawableG;
                } else if (this.f894g != null) {
                    if (i5 == 2131230787) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawableMutate;
                        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int iC = u0.c(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode2 = j.f812b;
                        j.a.d(drawableFindDrawableByLayerId, iC, mode2);
                        j.a.d(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlNormal), mode2);
                        j.a.d(layerDrawable.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode2);
                    } else {
                        if (i5 == 2131230778 || i5 == 2131230777 || i5 == 2131230779) {
                            LayerDrawable layerDrawable2 = (LayerDrawable) drawableMutate;
                            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                            int iB = u0.b(context, R.attr.colorControlNormal);
                            PorterDuff.Mode mode3 = j.f812b;
                            j.a.d(drawableFindDrawableByLayerId2, iB, mode3);
                            j.a.d(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlActivated), mode3);
                            j.a.d(layerDrawable2.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode3);
                        }
                        if (!z6) {
                        }
                        drawable = drawableMutate;
                    }
                    z6 = true;
                    if (!z6) {
                    }
                    drawable = drawableMutate;
                } else if (m(context, i5, drawableMutate) || !z5) {
                    drawable = drawableMutate;
                }
                drawableMutate = drawable;
            }
            if (drawableMutate != null) {
                g0.b(drawableMutate);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableMutate;
    }

    public final synchronized ColorStateList i(Context context, int i5) {
        ColorStateList colorStateList;
        n.i<ColorStateList> iVar;
        try {
            WeakHashMap<Context, n.i<ColorStateList>> weakHashMap = this.f889a;
            ColorStateList colorStateListC = null;
            colorStateList = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : (ColorStateList) iVar.c(i5, null);
            if (colorStateList == null) {
                f fVar = this.f894g;
                if (fVar != null) {
                    colorStateListC = ((j.a) fVar).c(context, i5);
                }
                if (colorStateListC != null) {
                    if (this.f889a == null) {
                        this.f889a = new WeakHashMap<>();
                    }
                    n.i<ColorStateList> iVar2 = this.f889a.get(context);
                    if (iVar2 == null) {
                        iVar2 = new n.i<>();
                        this.f889a.put(context, iVar2);
                    }
                    iVar2.a(i5, colorStateListC);
                }
                colorStateList = colorStateListC;
            }
        } catch (Throwable th) {
            throw th;
        }
        return colorStateList;
    }

    public final synchronized void k(Context context) {
        n.e<WeakReference<Drawable.ConstantState>> eVar = this.f892d.get(context);
        if (eVar != null) {
            eVar.b();
        }
    }

    public final synchronized void l(j.a aVar) {
        this.f894g = aVar;
    }

    public static class b implements e {
        @Override // androidx.appcompat.widget.p0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                u0.b bVar = new u0.b(context);
                bVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return bVar;
            } catch (Exception e5) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e5);
                return null;
            }
        }
    }

    public static class g implements e {
        @Override // androidx.appcompat.widget.p0.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                u0.f fVar = new u0.f();
                fVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                return fVar;
            } catch (Exception e5) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e5);
                return null;
            }
        }
    }

    public static synchronized PorterDuffColorFilter h(int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = f888j;
        cVar.getClass();
        int i6 = (i5 + 31) * 31;
        porterDuffColorFilterA = cVar.a(Integer.valueOf(mode.hashCode() + i6));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i5, mode);
            cVar.b(Integer.valueOf(mode.hashCode() + i6), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public final Drawable c(Context context, int i5) {
        LayerDrawable layerDrawable;
        int i6;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        if (this.f893e == null) {
            this.f893e = new TypedValue();
        }
        TypedValue typedValue = this.f893e;
        context.getResources().getValue(i5, typedValue, true);
        long j5 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j5);
        if (drawableE != null) {
            return drawableE;
        }
        if (this.f894g == null) {
            layerDrawable = null;
        } else if (i5 == 2131230743) {
            layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
        } else {
            if (i5 == 2131230778) {
                i6 = R.dimen.abc_star_big;
            } else if (i5 == 2131230777) {
                i6 = R.dimen.abc_star_medium;
            } else {
                if (i5 == 2131230779) {
                    i6 = R.dimen.abc_star_small;
                }
                layerDrawable = null;
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable drawableF = f(context, R.drawable.abc_star_black_48dp);
            Drawable drawableF2 = f(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableF instanceof BitmapDrawable) && drawableF.getIntrinsicWidth() == dimensionPixelSize && drawableF.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableF;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableF2 instanceof BitmapDrawable) && drawableF2.getIntrinsicWidth() == dimensionPixelSize && drawableF2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableF2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j5, layerDrawable);
        }
        return layerDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(Context context, int i5, Drawable drawable) {
        int iRound;
        int i6;
        boolean z5;
        int i7;
        boolean z6;
        f fVar = this.f894g;
        if (fVar == null) {
            return false;
        }
        j.a aVar = (j.a) fVar;
        PorterDuff.Mode mode = j.f812b;
        if (j.a.a(i5, aVar.f815a)) {
            i7 = R.attr.colorControlNormal;
        } else if (j.a.a(i5, aVar.f817c)) {
            i7 = R.attr.colorControlActivated;
        } else {
            if (j.a.a(i5, aVar.f818d)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i5 == 2131230764) {
                    iRound = Math.round(40.8f);
                    i6 = android.R.attr.colorForeground;
                    z5 = true;
                    if (z5) {
                        if (g0.a(drawable)) {
                            drawable = drawable.mutate();
                        }
                        drawable.setColorFilter(j.c(u0.c(context, i6), mode));
                        if (iRound != -1) {
                            drawable.setAlpha(iRound);
                        }
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    return z6;
                }
                if (i5 != 2131230746) {
                    iRound = -1;
                    i6 = 0;
                    z5 = false;
                    if (z5) {
                    }
                    if (z6) {
                    }
                }
            }
            i7 = android.R.attr.colorBackground;
        }
        i6 = i7;
        iRound = -1;
        z5 = true;
        if (z5) {
        }
        if (z6) {
        }
    }
}
