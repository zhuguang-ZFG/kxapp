package p1;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import d2.w;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4283c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f4285e;
    public s1.d f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f4281a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4282b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4284d = true;

    public class a extends w {
        public a() {
        }

        @Override // d2.w
        public final void i(int i5) {
            j jVar = j.this;
            jVar.f4284d = true;
            b bVar = jVar.f4285e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // d2.w
        public final void j(Typeface typeface, boolean z5) {
            if (z5) {
                return;
            }
            j jVar = j.this;
            jVar.f4284d = true;
            b bVar = jVar.f4285e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public final void b(s1.d dVar, Context context) {
        if (this.f != dVar) {
            this.f = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f4281a;
                a aVar = this.f4282b;
                dVar.f(context, textPaint, aVar);
                b bVar = this.f4285e.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                this.f4284d = true;
            }
            b bVar2 = this.f4285e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public final float a(String str) {
        if (!this.f4284d) {
            return this.f4283c;
        }
        float fMeasureText = str == null ? 0.0f : this.f4281a.measureText((CharSequence) str, 0, str.length());
        this.f4283c = fMeasureText;
        this.f4284d = false;
        return fMeasureText;
    }

    public j(b bVar) {
        this.f4285e = new WeakReference<>(null);
        this.f4285e = new WeakReference<>(bVar);
    }
}
