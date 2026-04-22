package u0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import u0.f;
import y.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends e implements Animatable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0071b f5032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f5034e;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
            b.this.scheduleSelf(runnable, j5);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: u0.b$b, reason: collision with other inner class name */
    public static class C0071b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f5036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AnimatorSet f5037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f5038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n.b<Animator, String> f5039d;

        public C0071b(a aVar) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f5040a;

        public c(Drawable.ConstantState constantState) {
            this.f5040a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f5040a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f5040a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f5040a.newDrawable();
            bVar.f5043a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f5034e);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f5040a.newDrawable(resources);
            bVar.f5043a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f5034e);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b();
            Drawable drawableNewDrawable = this.f5040a.newDrawable(resources, theme);
            bVar.f5043a = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f5034e);
            return bVar;
        }
    }

    public b() {
        this(null);
    }

    public b(Context context) {
        a aVar = new a();
        this.f5034e = aVar;
        this.f5033d = context;
        this.f5032c = new C0071b(aVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C0071b c0071b = this.f5032c;
        c0071b.f5036a.draw(canvas);
        if (c0071b.f5037b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f5032c.getClass();
        return changingConfigurations | 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f5043a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f5043a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f5032c.f5036a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f5032c.f5036a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getOpacity() : this.f5032c.f5036a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x017a, code lost:
    
        if (r8.f5037b != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x017c, code lost:
    
        r8.f5037b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0183, code lost:
    
        r8.f5037b.playTogether(r8.f5038c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018a, code lost:
    
        return;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser animation;
        Animator animatorA;
        f fVar;
        int next;
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            C0071b c0071b = this.f5032c;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                XmlResourceParser xmlResourceParser = null;
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = i.f(resources, theme, attributeSet, u0.a.f5026e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = f.f5044k;
                        if (Build.VERSION.SDK_INT >= 24) {
                            fVar = new f();
                            fVar.f5043a = resources.getDrawable(resourceId, theme);
                            new f.h(fVar.f5043a.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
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
                                fVar = new f();
                                fVar.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException e5) {
                                e = e5;
                                Log.e("VectorDrawableCompat", "parser error", e);
                                fVar = null;
                            } catch (XmlPullParserException e6) {
                                e = e6;
                                Log.e("VectorDrawableCompat", "parser error", e);
                                fVar = null;
                            }
                        }
                        fVar.f5048g = false;
                        fVar.setCallback(this.f5034e);
                        f fVar2 = c0071b.f5036a;
                        if (fVar2 != null) {
                            fVar2.setCallback(null);
                        }
                        c0071b.f5036a = fVar;
                    }
                    typedArrayF.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, u0.a.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f5033d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    animation = resources2.getAnimation(resourceId2);
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (IOException e7) {
                                e = e7;
                            } catch (XmlPullParserException e8) {
                                e = e8;
                            }
                            try {
                                animatorA = u0.c.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                animation.close();
                            } catch (IOException e9) {
                                e = e9;
                                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException.initCause(e);
                                throw notFoundException;
                            } catch (XmlPullParserException e10) {
                                e = e10;
                                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException2.initCause(e);
                                throw notFoundException2;
                            } catch (Throwable th2) {
                                th = th2;
                                xmlResourceParser = animation;
                                if (xmlResourceParser != null) {
                                    xmlResourceParser.close();
                                }
                                throw th;
                            }
                        }
                        animatorA.setTarget(c0071b.f5036a.f5045c.f5091b.o.getOrDefault(string, null));
                        if (c0071b.f5038c == null) {
                            c0071b.f5038c = new ArrayList<>();
                            c0071b.f5039d = new n.b<>();
                        }
                        c0071b.f5038c.add(animatorA);
                        c0071b.f5039d.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f5043a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f5032c.f5037b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.isStateful() : this.f5032c.f5036a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f5032c.f5036a.setBounds(rect);
        }
    }

    @Override // u0.e, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i5) {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.setLevel(i5) : this.f5032c.f5036a.setLevel(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.setState(iArr) : this.f5032c.f5036a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setAlpha(i5);
        } else {
            this.f5032c.f5036a.setAlpha(i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5032c.f5036a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            a0.b.d(drawable, i5);
        } else {
            this.f5032c.f5036a.setTint(i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            a0.b.e(drawable, colorStateList);
        } else {
            this.f5032c.f5036a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            a0.b.f(drawable, mode);
        } else {
            this.f5032c.f5036a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        this.f5032c.f5036a.setVisible(z5, z6);
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C0071b c0071b = this.f5032c;
        if (c0071b.f5037b.isStarted()) {
            return;
        }
        c0071b.f5037b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f5032c.f5037b.end();
        }
    }

    @Override // u0.e, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getAlpha() : this.f5032c.f5036a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getColorFilter() : this.f5032c.f5036a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.isAutoMirrored() : this.f5032c.f5036a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f5032c.f5036a.setAutoMirrored(z5);
        }
    }
}
