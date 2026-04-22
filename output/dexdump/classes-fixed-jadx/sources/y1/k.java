package y1;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f6087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f6089c;

    public k(TextInputLayout textInputLayout) {
        this.f6087a = textInputLayout;
        this.f6088b = textInputLayout.getContext();
        this.f6089c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i5) {
        return true;
    }

    public void c(boolean z5) {
    }
}
