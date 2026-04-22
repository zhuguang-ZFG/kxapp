package v1;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5258a;

    public g(float f) {
        this.f5258a = f;
    }

    @Override // v1.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f5258a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f5258a == ((g) obj).f5258a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f5258a)});
    }
}
