package y1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.a0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f6091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f6093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f6094e;

    public l(m mVar, int i5, TextView textView, int i6, TextView textView2) {
        this.f6094e = mVar;
        this.f6090a = i5;
        this.f6091b = textView;
        this.f6092c = i6;
        this.f6093d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f6093d;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a0 a0Var;
        int i5 = this.f6090a;
        m mVar = this.f6094e;
        mVar.f6101h = i5;
        mVar.f = null;
        TextView textView = this.f6091b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f6092c == 1 && (a0Var = mVar.f6105l) != null) {
                a0Var.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f6093d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }
}
