package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f700l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static final ConcurrentHashMap<String, Method> f701m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f702a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f703b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f704c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f705d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f706e = -1.0f;
    public int[] f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f707g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f711k;

    public static class a extends c {
        @Override // androidx.appcompat.widget.b0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) b0.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    public static class b extends a {
        @Override // androidx.appcompat.widget.b0.a, androidx.appcompat.widget.b0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.b0.c
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public static class c {
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        public boolean b(TextView textView) {
            return ((Boolean) b0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    static {
        new ConcurrentHashMap();
    }

    public b0(TextView textView) {
        this.f709i = textView;
        this.f710j = textView.getContext();
        int i5 = Build.VERSION.SDK_INT;
        this.f711k = i5 >= 29 ? new b() : i5 >= 23 ? new a() : new c();
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i5 : iArr) {
            if (i5 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i5)) < 0) {
                arrayList.add(Integer.valueOf(i5));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr2[i6] = ((Integer) arrayList.get(i6)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = f701m;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    public static <T> T e(Object obj, String str, T t) {
        try {
            return (T) d(str).invoke(obj, new Object[0]);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return t;
        }
    }

    public final boolean g() {
        if (i() && this.f702a == 1) {
            if (!this.f707g || this.f.length == 0) {
                int iFloor = ((int) Math.floor((this.f706e - this.f705d) / this.f704c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i5 = 0; i5 < iFloor; i5++) {
                    iArr[i5] = Math.round((i5 * this.f704c) + this.f705d);
                }
                this.f = b(iArr);
            }
            this.f703b = true;
        } else {
            this.f703b = false;
        }
        return this.f703b;
    }

    public final boolean h() {
        boolean z5 = this.f.length > 0;
        this.f707g = z5;
        if (z5) {
            this.f702a = 1;
            this.f705d = r0[0];
            this.f706e = r0[r1 - 1];
            this.f704c = -1.0f;
        }
        return z5;
    }

    public final boolean i() {
        return !(this.f709i instanceof k);
    }

    public final void j(float f, float f5, float f6) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f5 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f5 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f6 + "px) is less or equal to (0px)");
        }
        this.f702a = 1;
        this.f705d = f;
        this.f706e = f5;
        this.f704c = f6;
        this.f707g = false;
    }

    public final int c(RectF rectF) {
        int i5;
        int i6;
        StaticLayout staticLayout;
        CharSequence transformation;
        int length = this.f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i7 = length - 1;
        int i8 = 1;
        int i9 = 0;
        while (i8 <= i7) {
            int i10 = (i8 + i7) / 2;
            int i11 = this.f[i10];
            TextView textView = this.f709i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i12 = Build.VERSION.SDK_INT;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f708h;
            if (textPaint == null) {
                this.f708h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f708h.set(textView.getPaint());
            this.f708h.setTextSize(i11);
            Layout.Alignment alignment = (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int iRound = Math.round(rectF.right);
            if (i12 >= 23) {
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f708h, iRound);
                builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
                try {
                    this.f711k.a(builderObtain, textView);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                staticLayout = builderObtain.build();
                i6 = maxLines;
                i5 = -1;
            } else {
                i5 = -1;
                i6 = maxLines;
                staticLayout = new StaticLayout(text, this.f708h, iRound, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
            }
            if ((i6 == i5 || (staticLayout.getLineCount() <= i6 && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF.bottom) {
                int i13 = i10 + 1;
                i9 = i8;
                i8 = i13;
            } else {
                i9 = i10 - 1;
                i7 = i9;
            }
        }
        return this.f[i9];
    }

    public final void f(float f, int i5) {
        Context context = this.f710j;
        float fApplyDimension = TypedValue.applyDimension(i5, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f709i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f703b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, new Object[0]);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final void a() {
        boolean z5;
        int measuredWidth;
        if (i() && this.f702a != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return;
        }
        if (this.f703b) {
            if (this.f709i.getMeasuredHeight() > 0 && this.f709i.getMeasuredWidth() > 0) {
                if (this.f711k.b(this.f709i)) {
                    measuredWidth = 1048576;
                } else {
                    measuredWidth = (this.f709i.getMeasuredWidth() - this.f709i.getTotalPaddingLeft()) - this.f709i.getTotalPaddingRight();
                }
                int height = (this.f709i.getHeight() - this.f709i.getCompoundPaddingBottom()) - this.f709i.getCompoundPaddingTop();
                if (measuredWidth > 0 && height > 0) {
                    RectF rectF = f700l;
                    synchronized (rectF) {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f709i.getTextSize()) {
                            f(fC, 0);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.f703b = true;
    }
}
