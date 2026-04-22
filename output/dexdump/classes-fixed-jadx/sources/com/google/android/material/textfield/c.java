package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.kvenjoy.kdraw.R;
import java.util.LinkedHashSet;
import p1.l;
import y1.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f2448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2449e;
    public final C0029c f;

    public class a extends l {
        public a() {
        }

        @Override // p1.l, android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            c.this.f6089c.setChecked(!c.d(r1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.c$c, reason: collision with other inner class name */
    public class C0029c implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.c$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ EditText f2453a;

            public a(EditText editText) {
                this.f2453a = editText;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2453a.removeTextChangedListener(c.this.f2448d);
            }
        }

        public C0029c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i5) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i5 != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new a(editText));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = c.this;
            EditText editText = cVar.f6087a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(c.d(cVar) ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            TextInputLayout textInputLayout = cVar.f6087a;
            textInputLayout.k(textInputLayout.f2376i0, textInputLayout.f2380k0);
        }
    }

    public c(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2448d = new a();
        this.f2449e = new b();
        this.f = new C0029c();
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            c cVar = c.this;
            cVar.f6089c.setChecked(true ^ c.d(cVar));
            a aVar = cVar.f2448d;
            editText.removeTextChangedListener(aVar);
            editText.addTextChangedListener(aVar);
        }
    }

    public static boolean d(c cVar) {
        EditText editText = cVar.f6087a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // y1.k
    public final void a() {
        Drawable drawableC = d.a.c(this.f6088b, R.drawable.design_password_eye);
        TextInputLayout textInputLayout = this.f6087a;
        textInputLayout.setEndIconDrawable(drawableC);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        textInputLayout.setEndIconOnClickListener(new d());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2370f0;
        b bVar = this.f2449e;
        linkedHashSet.add(bVar);
        if (textInputLayout.f != null) {
            bVar.a(textInputLayout);
        }
        textInputLayout.f2378j0.add(this.f);
        EditText editText = textInputLayout.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
