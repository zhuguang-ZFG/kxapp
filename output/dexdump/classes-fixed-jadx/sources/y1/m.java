package y1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a0;
import com.google.android.material.textfield.TextInputLayout;
import com.kvenjoy.kdraw.R;
import g0.v;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f6096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f6097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f6099e;
    public Animator f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f6100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f6103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a0 f6105l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f6106m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6107n;
    public ColorStateList o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f6108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a0 f6110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6111s;
    public ColorStateList t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f6112u;

    public m(TextInputLayout textInputLayout) {
        this.f6095a = textInputLayout.getContext();
        this.f6096b = textInputLayout;
        this.f6100g = r0.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public final void a(TextView textView, int i5) {
        if (this.f6097c == null && this.f6099e == null) {
            Context context = this.f6095a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f6097c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f6097c;
            TextInputLayout textInputLayout = this.f6096b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f6099e = new FrameLayout(context);
            this.f6097c.addView(this.f6099e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i5 == 0 || i5 == 1) {
            this.f6099e.setVisibility(0);
            this.f6099e.addView(textView);
        } else {
            this.f6097c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f6097c.setVisibility(0);
        this.f6098d++;
    }

    public final void c() {
        Animator animator = this.f;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final TextView f(int i5) {
        if (i5 == 1) {
            return this.f6105l;
        }
        if (i5 != 2) {
            return null;
        }
        return this.f6110r;
    }

    public final int g() {
        a0 a0Var = this.f6105l;
        if (a0Var != null) {
            return a0Var.getCurrentTextColor();
        }
        return -1;
    }

    public final void h() {
        this.f6103j = null;
        c();
        if (this.f6101h == 1) {
            this.f6102i = (!this.f6109q || TextUtils.isEmpty(this.f6108p)) ? 0 : 2;
        }
        k(this.f6101h, j(this.f6105l, null), this.f6102i);
    }

    public final void k(int i5, boolean z5, int i6) {
        TextView textViewF;
        TextView textViewF2;
        if (i5 == i6) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f6109q, this.f6110r, 2, i5, i6);
            d(arrayList, this.f6104k, this.f6105l, 1, i5, i6);
            c.a.d0(animatorSet, arrayList);
            animatorSet.addListener(new l(this, i6, f(i5), i5, f(i6)));
            animatorSet.start();
        } else if (i5 != i6) {
            if (i6 != 0 && (textViewF2 = f(i6)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i5 != 0 && (textViewF = f(i5)) != null) {
                textViewF.setVisibility(4);
                if (i5 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f6101h = i6;
        }
        TextInputLayout textInputLayout = this.f6096b;
        textInputLayout.q();
        textInputLayout.s(z5, false);
        textInputLayout.z();
    }

    public final void b() {
        LinearLayout linearLayout = this.f6097c;
        TextInputLayout textInputLayout = this.f6096b;
        if ((linearLayout == null || textInputLayout.getEditText() == null) ? false : true) {
            EditText editText = textInputLayout.getEditText();
            Context context = this.f6095a;
            boolean zD = s1.c.d(context);
            LinearLayout linearLayout2 = this.f6097c;
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            int paddingStart = editText.getPaddingStart();
            if (zD) {
                paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
            if (zD) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
            }
            int paddingEnd = editText.getPaddingEnd();
            if (zD) {
                paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            linearLayout2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
        }
    }

    public final void d(ArrayList arrayList, boolean z5, TextView textView, int i5, int i6, int i7) {
        if (textView == null || !z5) {
            return;
        }
        if (i5 == i7 || i5 == i6) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i7 == i5 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(y0.a.f6057a);
            arrayList.add(objectAnimatorOfFloat);
            if (i7 == i5) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f6100g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(y0.a.f6060d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f6102i != 1 || this.f6105l == null || TextUtils.isEmpty(this.f6103j)) ? false : true;
    }

    public final void i(TextView textView, int i5) {
        FrameLayout frameLayout;
        ViewGroup viewGroup = this.f6097c;
        if (viewGroup == null) {
            return;
        }
        boolean z5 = true;
        if (i5 != 0 && i5 != 1) {
            z5 = false;
        }
        if (z5 && (frameLayout = this.f6099e) != null) {
            viewGroup = frameLayout;
        }
        viewGroup.removeView(textView);
        int i6 = this.f6098d - 1;
        this.f6098d = i6;
        LinearLayout linearLayout = this.f6097c;
        if (i6 == 0) {
            linearLayout.setVisibility(8);
        }
    }

    public final boolean j(TextView textView, CharSequence charSequence) {
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        TextInputLayout textInputLayout = this.f6096b;
        return textInputLayout.isLaidOut() && textInputLayout.isEnabled() && !(this.f6102i == this.f6101h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }
}
