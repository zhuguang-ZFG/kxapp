package v1;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5218b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f5217a;
            f += ((b) cVar).f5218b;
        }
        this.f5217a = cVar;
        this.f5218b = f;
    }

    @Override // v1.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f5217a.a(rectF) + this.f5218b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5217a.equals(bVar.f5217a) && this.f5218b == bVar.f5218b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5217a, Float.valueOf(this.f5218b)});
    }
}
