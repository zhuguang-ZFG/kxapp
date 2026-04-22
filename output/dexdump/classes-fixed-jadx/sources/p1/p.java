package p1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"AppCompatCustomView"})
public class p extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4296a;

    public p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public p(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f4296a = getVisibility();
    }

    public final void b(int i5, boolean z5) {
        super.setVisibility(i5);
        if (z5) {
            this.f4296a = i5;
        }
    }

    public final int getUserSetVisibility() {
        return this.f4296a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i5) {
        b(i5, true);
    }
}
