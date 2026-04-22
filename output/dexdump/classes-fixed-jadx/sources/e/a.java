package e;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.p0;
import e.b;
import e.d;
import java.io.IOException;
import n.i;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"RestrictedAPI"})
public final class a extends e.d implements a0.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f2963q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f2964r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2965s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2966u;

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    public static class C0034a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animatable f2967a;

        public C0034a(Animatable animatable) {
            this.f2967a = animatable;
        }

        @Override // e.a.f
        public final void c() {
            this.f2967a.start();
        }

        @Override // e.a.f
        public final void d() {
            this.f2967a.stop();
        }
    }

    public static class b extends d.a {
        public n.e<Long> I;
        public i<Integer> J;

        public b(b bVar, a aVar, Resources resources) {
            i<Integer> iVar;
            super(bVar, aVar, resources);
            if (bVar != null) {
                this.I = bVar.I;
                iVar = bVar.J;
            } else {
                this.I = new n.e<>();
                iVar = new i<>();
            }
            this.J = iVar;
        }

        @Override // e.d.a, e.b.c
        public final void e() {
            this.I = this.I.clone();
            this.J = this.J.clone();
        }

        @Override // e.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // e.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u0.b f2968a;

        public c(u0.b bVar) {
            this.f2968a = bVar;
        }

        @Override // e.a.f
        public final void c() {
            this.f2968a.start();
        }

        @Override // e.a.f
        public final void d() {
            this.f2968a.stop();
        }
    }

    public static abstract class f {
        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(b bVar, Resources resources) {
        this.f2965s = -1;
        this.t = -1;
        e(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    @Override // e.d, e.b
    public final b.c b() {
        return new b(this.f2963q, this, null);
    }

    @Override // e.d, e.b
    public final void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof b) {
            this.f2963q = (b) cVar;
        }
    }

    @Override // e.d
    /* JADX INFO: renamed from: f */
    public final d.a b() {
        return new b(this.f2963q, this, null);
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        f fVar = this.f2964r;
        if (fVar != null) {
            fVar.d();
            this.f2964r = null;
            d(this.f2965s);
            this.f2965s = -1;
            this.t = -1;
        }
    }

    @Override // e.d, e.b, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f2966u) {
            super.mutate();
            this.f2963q.e();
            this.f2966u = true;
        }
        return this;
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        f fVar = this.f2964r;
        if (fVar != null && (visible || z6)) {
            if (z5) {
                fVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public static class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f2969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2970b;

        @Override // e.a.f
        public final boolean a() {
            return this.f2970b;
        }

        @Override // e.a.f
        public final void b() {
            this.f2969a.reverse();
        }

        @Override // e.a.f
        public final void c() {
            this.f2969a.start();
        }

        @Override // e.a.f
        public final void d() {
            this.f2969a.cancel();
        }

        public d(AnimationDrawable animationDrawable, boolean z5, boolean z6) {
            int i5;
            int i6;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            if (z5) {
                i5 = numberOfFrames - 1;
            } else {
                i5 = 0;
            }
            if (z5) {
                i6 = 0;
            } else {
                i6 = numberOfFrames - 1;
            }
            e eVar = new e(animationDrawable, z5);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i5, i6);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(eVar.f2973c);
            objectAnimatorOfInt.setInterpolator(eVar);
            this.f2970b = z6;
            this.f2969a = objectAnimatorOfInt;
        }
    }

    public static class e implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f2971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2973c;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            int i5 = (int) ((f * this.f2973c) + 0.5f);
            int i6 = this.f2972b;
            int[] iArr = this.f2971a;
            int i7 = 0;
            while (i7 < i6) {
                int i8 = iArr[i7];
                if (i5 < i8) {
                    break;
                }
                i5 -= i8;
                i7++;
            }
            return (i7 / i6) + (i7 < i6 ? i5 / this.f2973c : 0.0f);
        }

        public e(AnimationDrawable animationDrawable, boolean z5) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2972b = numberOfFrames;
            int[] iArr = this.f2971a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2971a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2971a;
            int i5 = 0;
            for (int i6 = 0; i6 < numberOfFrames; i6++) {
                int duration = animationDrawable.getDuration(z5 ? (numberOfFrames - i6) - 1 : i6);
                iArr2[i6] = duration;
                i5 += duration;
            }
            this.f2973c = i5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x026d, code lost:
    
        r4.onStateChange(r4.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0274, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a g(Context context, Resources.Theme theme, Resources resources, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int depth;
        Context context2;
        Drawable drawableF;
        int next;
        int next2;
        Resources.Theme theme2 = theme;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        a aVar = new a();
        TypedArray typedArrayF = y.i.f(resources2, theme2, attributeSet, c.a.C);
        int i5 = 1;
        aVar.setVisible(typedArrayF.getBoolean(1, true), true);
        b bVar = aVar.f2963q;
        bVar.f2991d |= typedArrayF.getChangingConfigurations();
        int i6 = 2;
        bVar.f2995i = typedArrayF.getBoolean(2, bVar.f2995i);
        int i7 = 3;
        bVar.f2998l = typedArrayF.getBoolean(3, bVar.f2998l);
        bVar.f3009y = typedArrayF.getInt(4, bVar.f3009y);
        bVar.f3010z = typedArrayF.getInt(5, bVar.f3010z);
        boolean z5 = false;
        aVar.setDither(typedArrayF.getBoolean(0, bVar.f3007w));
        b.c cVar = aVar.f2975a;
        if (resources2 != null) {
            cVar.f2989b = resources2;
            int i8 = resources.getDisplayMetrics().densityDpi;
            if (i8 == 0) {
                i8 = 160;
            }
            int i9 = cVar.f2990c;
            cVar.f2990c = i8;
            if (i9 != i8) {
                cVar.f2999m = false;
                cVar.f2996j = false;
            }
        } else {
            cVar.getClass();
        }
        typedArrayF.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        Context context3 = context;
        Resources.Theme theme3 = theme2;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i5 || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i7)) {
                break;
            }
            if (next3 == i6 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayF2 = y.i.f(resources2, theme3, attributeSet, c.a.D);
                    int resourceId = typedArrayF2.getResourceId(z5 ? 1 : 0, z5 ? 1 : 0);
                    int resourceId2 = typedArrayF2.getResourceId(i5, -1);
                    drawableF = resourceId2 > 0 ? p0.d().f(context3, resourceId2) : null;
                    typedArrayF2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i10 = 0;
                    for (int i11 = 0; i11 < attributeCount; i11++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i12 = i10 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i11, z5)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i10] = attributeNameResource;
                            i10 = i12;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i10);
                    if (drawableF == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == 4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("vector")) {
                            drawableF = new u0.f();
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme3);
                        } else {
                            drawableF = Drawable.createFromXmlInner(resources2, xmlResourceParser, attributeSet, theme3);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    b bVar2 = aVar.f2963q;
                    int iA = bVar2.a(drawableF);
                    bVar2.H[iA] = iArrTrimStateSet;
                    bVar2.J.d(iA, Integer.valueOf(resourceId));
                } else {
                    if (xmlResourceParser.getName().equals("transition")) {
                        TypedArray typedArrayF3 = y.i.f(resources2, theme3, attributeSet, c.a.E);
                        int resourceId3 = typedArrayF3.getResourceId(2, -1);
                        int resourceId4 = typedArrayF3.getResourceId(1, -1);
                        int resourceId5 = typedArrayF3.getResourceId(z5 ? 1 : 0, -1);
                        drawableF = resourceId5 > 0 ? p0.d().f(context3, resourceId5) : null;
                        boolean z6 = typedArrayF3.getBoolean(3, z5);
                        typedArrayF3.recycle();
                        if (drawableF == null) {
                            do {
                                next = xmlResourceParser.next();
                            } while (next == 4);
                            if (next != 2) {
                                throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                            }
                            if (xmlResourceParser.getName().equals("animated-vector")) {
                                context2 = context;
                                drawableF = new u0.b(context2);
                                drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                            } else {
                                context2 = context;
                                drawableF = Drawable.createFromXmlInner(resources2, xmlResourceParser, attributeSet, theme3);
                            }
                        } else {
                            context2 = context;
                        }
                        if (drawableF == null) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            break;
                        }
                        b bVar3 = aVar.f2963q;
                        int iA2 = bVar3.a(drawableF);
                        long j5 = resourceId3;
                        long j6 = resourceId4;
                        long j7 = j6 | (j5 << 32);
                        long j8 = z6 ? 8589934592L : 0L;
                        long j9 = iA2;
                        bVar3.I.a(j7, Long.valueOf(j9 | j8));
                        if (z6) {
                            bVar3.I.a((j6 << 32) | j5, Long.valueOf(j9 | 4294967296L | j8));
                        }
                    } else {
                        context2 = context;
                    }
                    theme3 = theme;
                    context3 = context2;
                }
                theme2 = theme;
                resources2 = resources;
                i5 = 1;
                z5 = false;
                i6 = 2;
                i7 = 3;
            }
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d  */
    @Override // e.d, e.b, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStateChange(int[] iArr) {
        b bVar;
        int iIntValue;
        int iIntValue2;
        boolean z5;
        int iLongValue;
        f c0034a;
        b bVar2 = this.f2963q;
        int iF = bVar2.f(iArr);
        if (iF < 0) {
            iF = bVar2.f(StateSet.WILD_CARD);
        }
        int i5 = this.f2980h;
        boolean z6 = false;
        if (iF != i5) {
            f fVar = this.f2964r;
            if (fVar == null) {
                this.f2964r = null;
                this.t = -1;
                this.f2965s = -1;
                bVar = this.f2963q;
                if (i5 >= 0) {
                    bVar.getClass();
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) bVar.J.c(i5, 0)).intValue();
                }
                iIntValue2 = iF >= 0 ? 0 : ((Integer) bVar.J.c(iF, 0)).intValue();
                if (iIntValue2 != 0 && iIntValue != 0) {
                    long j5 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                    iLongValue = (int) ((Long) bVar.I.e(j5, -1L)).longValue();
                    if (iLongValue >= 0) {
                        boolean z7 = (((Long) bVar.I.e(j5, -1L)).longValue() & 8589934592L) != 0;
                        d(iLongValue);
                        Object obj = this.f2977d;
                        if (obj instanceof AnimationDrawable) {
                            c0034a = new d((AnimationDrawable) obj, (((Long) bVar.I.e(j5, -1L)).longValue() & 4294967296L) != 0, z7);
                        } else if (obj instanceof u0.b) {
                            c0034a = new c((u0.b) obj);
                        } else if (obj instanceof Animatable) {
                            c0034a = new C0034a((Animatable) obj);
                        }
                        c0034a.c();
                        this.f2964r = c0034a;
                        this.t = i5;
                        this.f2965s = iF;
                        z5 = true;
                        if (!z5 || d(iF)) {
                            z6 = true;
                        }
                    }
                }
                z5 = false;
                if (!z5) {
                    z6 = true;
                }
            } else {
                if (iF != this.f2965s) {
                    if (iF == this.t && fVar.a()) {
                        fVar.b();
                        this.f2965s = this.t;
                        this.t = iF;
                    } else {
                        i5 = this.f2965s;
                        fVar.d();
                        this.f2964r = null;
                        this.t = -1;
                        this.f2965s = -1;
                        bVar = this.f2963q;
                        if (i5 >= 0) {
                        }
                        if (iF >= 0) {
                        }
                        if (iIntValue2 != 0) {
                            long j52 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                            iLongValue = (int) ((Long) bVar.I.e(j52, -1L)).longValue();
                            if (iLongValue >= 0) {
                            }
                        }
                        z5 = false;
                        if (!z5) {
                        }
                    }
                }
                z5 = true;
                if (!z5) {
                }
            }
        }
        Drawable drawable = this.f2977d;
        return drawable != null ? z6 | drawable.setState(iArr) : z6;
    }
}
