package s1;

import android.graphics.Typeface;
import android.text.TextPaint;
import d2.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f4814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f4815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f4816d;

    public e(d dVar, TextPaint textPaint, w wVar) {
        this.f4816d = dVar;
        this.f4814b = textPaint;
        this.f4815c = wVar;
    }

    @Override // d2.w
    public final void i(int i5) {
        this.f4815c.i(i5);
    }

    @Override // d2.w
    public final void j(Typeface typeface, boolean z5) {
        this.f4816d.g(this.f4814b, typeface);
        this.f4815c.j(typeface, z5);
    }
}
