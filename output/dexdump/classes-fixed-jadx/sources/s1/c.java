package s1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.z0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {
    public static ColorStateList a(Context context, TypedArray typedArray, int i5) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0 || (colorStateListB = d.a.b(context, resourceId)) == null) ? typedArray.getColorStateList(i5) : colorStateListB;
    }

    public static ColorStateList b(Context context, z0 z0Var, int i5) {
        int i6;
        ColorStateList colorStateListB;
        return (!z0Var.l(i5) || (i6 = z0Var.i(i5, 0)) == 0 || (colorStateListB = d.a.b(context, i6)) == null) ? z0Var.b(i5) : colorStateListB;
    }

    public static Drawable c(Context context, TypedArray typedArray, int i5) {
        int resourceId;
        Drawable drawableC;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0 || (drawableC = d.a.c(context, resourceId)) == null) ? typedArray.getDrawable(i5) : drawableC;
    }

    public static boolean d(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }
}
