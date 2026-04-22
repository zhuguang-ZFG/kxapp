package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f964a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Typeface f965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f966d;

    public z(TextView textView, Typeface typeface, int i5) {
        this.f964a = textView;
        this.f965c = typeface;
        this.f966d = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f964a.setTypeface(this.f965c, this.f966d);
    }
}
