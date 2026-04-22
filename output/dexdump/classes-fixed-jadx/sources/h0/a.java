package h0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3341a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f3342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3343d;

    public a(int i5, d dVar, int i6) {
        this.f3341a = i5;
        this.f3342c = dVar;
        this.f3343d = i6;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3341a);
        this.f3342c.f3345a.performAction(this.f3343d, bundle);
    }
}
