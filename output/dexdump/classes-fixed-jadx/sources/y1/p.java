package y1;

import android.graphics.drawable.Drawable;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p extends k {
    public p(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // y1.k
    public final void a() {
        TextInputLayout textInputLayout = this.f6087a;
        textInputLayout.setEndIconOnClickListener(null);
        textInputLayout.setEndIconDrawable((Drawable) null);
        textInputLayout.setEndIconContentDescription((CharSequence) null);
    }
}
