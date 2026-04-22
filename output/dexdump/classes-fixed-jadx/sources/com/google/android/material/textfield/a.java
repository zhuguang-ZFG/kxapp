package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.kvenjoy.kdraw.R;
import java.util.LinkedHashSet;
import y1.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0025a f2415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2416e;
    public final c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f2417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f2418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f2419i;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0025a implements TextWatcher {
        public C0025a() {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a aVar = a.this;
            if (aVar.f6087a.getSuffixText() != null) {
                return;
            }
            boolean z5 = false;
            if (aVar.f6087a.hasFocus()) {
                if (editable.length() > 0) {
                    z5 = true;
                }
            }
            aVar.d(z5);
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z5) {
            a.this.d((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z5);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            Editable text = aVar.f6087a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            TextInputLayout textInputLayout = aVar.f6087a;
            textInputLayout.k(textInputLayout.f2376i0, textInputLayout.f2380k0);
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2415d = new C0025a();
        this.f2416e = new b();
        this.f = new c();
        this.f2417g = new d();
    }

    @Override // y1.k
    public final void c(boolean z5) {
        if (this.f6087a.getSuffixText() == null) {
            return;
        }
        d(z5);
    }

    public final void d(boolean z5) {
        boolean z6 = this.f6087a.g() == z5;
        if (z5 && !this.f2418h.isRunning()) {
            this.f2419i.cancel();
            this.f2418h.start();
            if (z6) {
                this.f2418h.end();
                return;
            }
            return;
        }
        if (z5) {
            return;
        }
        this.f2418h.cancel();
        this.f2419i.start();
        if (z6) {
            this.f2419i.end();
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(TextInputLayout textInputLayout) {
            boolean z5;
            boolean z6;
            EditText editText = textInputLayout.getEditText();
            if (editText.hasFocus()) {
                z5 = true;
                if (editText.getText().length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    z5 = false;
                }
            }
            textInputLayout.setEndIconVisible(z5);
            textInputLayout.setEndIconCheckable(false);
            a aVar = a.this;
            editText.setOnFocusChangeListener(aVar.f2416e);
            C0025a c0025a = aVar.f2415d;
            editText.removeTextChangedListener(c0025a);
            editText.addTextChangedListener(c0025a);
        }
    }

    public class d implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.a$d$a, reason: collision with other inner class name */
        public class RunnableC0026a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EditText f2424a;

            public RunnableC0026a(EditText editText) {
                this.f2424a = editText;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2424a.removeTextChangedListener(a.this.f2415d);
            }
        }

        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i5) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i5 == 2) {
                editText.post(new RunnableC0026a(editText));
                if (editText.getOnFocusChangeListener() == a.this.f2416e) {
                    editText.setOnFocusChangeListener(null);
                }
            }
        }
    }

    @Override // y1.k
    public final void a() {
        Drawable drawableC = d.a.c(this.f6088b, R.drawable.mtrl_ic_cancel);
        TextInputLayout textInputLayout = this.f6087a;
        textInputLayout.setEndIconDrawable(drawableC);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        textInputLayout.setEndIconOnClickListener(new e());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2370f0;
        c cVar = this.f;
        linkedHashSet.add(cVar);
        if (textInputLayout.f != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f2378j0.add(this.f2417g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(y0.a.f6060d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new y1.d(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = y0.a.f6057a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new y1.c(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2418h = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f2418h.addListener(new y1.a(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new y1.c(this));
        this.f2419i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new y1.b(this));
    }
}
