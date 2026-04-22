package p1;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f4268n;
    public static Constructor<StaticLayout> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static TextDirectionHeuristic f4269p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f4271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4273d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4279k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f4274e = Layout.Alignment.ALIGN_NORMAL;
    public int f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4275g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4276h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4277i = f4267m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4278j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f4280l = null;

    public static class a extends Exception {
        public a(Exception exc) {
            super("Error thrown initializing StaticLayout " + exc.getMessage(), exc);
        }
    }

    static {
        f4267m = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public i(CharSequence charSequence, TextPaint textPaint, int i5) {
        this.f4270a = charSequence;
        this.f4271b = textPaint;
        this.f4272c = i5;
        this.f4273d = charSequence.length();
    }

    public final StaticLayout a() throws a {
        if (this.f4270a == null) {
            this.f4270a = GcodePreprocessorUtils.EMPTY;
        }
        int iMax = Math.max(0, this.f4272c);
        CharSequence charSequenceEllipsize = this.f4270a;
        int i5 = this.f;
        TextPaint textPaint = this.f4271b;
        if (i5 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f4280l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f4273d);
        this.f4273d = iMin;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            if (!f4268n) {
                try {
                    f4269p = this.f4279k && i6 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                    Class cls = Integer.TYPE;
                    Class cls2 = Float.TYPE;
                    Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                    o = declaredConstructor;
                    declaredConstructor.setAccessible(true);
                    f4268n = true;
                } catch (Exception e5) {
                    throw new a(e5);
                }
            }
            try {
                Constructor<StaticLayout> constructor = o;
                constructor.getClass();
                TextDirectionHeuristic textDirectionHeuristic = f4269p;
                textDirectionHeuristic.getClass();
                return constructor.newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.f4273d), textPaint, Integer.valueOf(iMax), this.f4274e, textDirectionHeuristic, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f4278j), null, Integer.valueOf(iMax), Integer.valueOf(this.f));
            } catch (Exception e6) {
                throw new a(e6);
            }
        }
        if (this.f4279k && this.f == 1) {
            this.f4274e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f4274e);
        builderObtain.setIncludePad(this.f4278j);
        builderObtain.setTextDirection(this.f4279k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f4280l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f);
        float f = this.f4275g;
        if (f != 0.0f || this.f4276h != 1.0f) {
            builderObtain.setLineSpacing(f, this.f4276h);
        }
        if (this.f > 1) {
            builderObtain.setHyphenationFrequency(this.f4277i);
        }
        return builderObtain.build();
    }
}
