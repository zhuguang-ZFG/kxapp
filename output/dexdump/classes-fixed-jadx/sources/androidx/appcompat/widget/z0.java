package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f969c;

    public z0(Context context, TypedArray typedArray) {
        this.f967a = context;
        this.f968b = typedArray;
    }

    public static z0 m(Context context, AttributeSet attributeSet, int[] iArr, int i5) {
        return new z0(context, context.obtainStyledAttributes(attributeSet, iArr, i5, 0));
    }

    public final boolean a(int i5, boolean z5) {
        return this.f968b.getBoolean(i5, z5);
    }

    public final ColorStateList b(int i5) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = this.f968b;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0 || (colorStateListB = d.a.b(this.f967a, resourceId)) == null) ? typedArray.getColorStateList(i5) : colorStateListB;
    }

    public final int c(int i5, int i6) {
        return this.f968b.getDimensionPixelOffset(i5, i6);
    }

    public final int d(int i5, int i6) {
        return this.f968b.getDimensionPixelSize(i5, i6);
    }

    public final Drawable e(int i5) {
        int resourceId;
        TypedArray typedArray = this.f968b;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0) ? typedArray.getDrawable(i5) : d.a.c(this.f967a, resourceId);
    }

    public final int h(int i5, int i6) {
        return this.f968b.getInt(i5, i6);
    }

    public final int i(int i5, int i6) {
        return this.f968b.getResourceId(i5, i6);
    }

    public final String j(int i5) {
        return this.f968b.getString(i5);
    }

    public final CharSequence k(int i5) {
        return this.f968b.getText(i5);
    }

    public final boolean l(int i5) {
        return this.f968b.hasValue(i5);
    }

    public final void n() {
        this.f968b.recycle();
    }

    public final Drawable f(int i5) {
        int resourceId;
        Drawable drawableG;
        if (!this.f968b.hasValue(i5) || (resourceId = this.f968b.getResourceId(i5, 0)) == 0) {
            return null;
        }
        j jVarA = j.a();
        Context context = this.f967a;
        synchronized (jVarA) {
            drawableG = jVarA.f814a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public final Typeface g(int i5, int i6, y.a aVar) {
        int resourceId = this.f968b.getResourceId(i5, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f969c == null) {
            this.f969c = new TypedValue();
        }
        TypedValue typedValue = this.f969c;
        Context context = this.f967a;
        if (context.isRestricted()) {
            return null;
        }
        return y.g.a(context, resourceId, typedValue, i6, aVar, true, false);
    }
}
