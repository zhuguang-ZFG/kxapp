package v1;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5216a;

    public a(float f) {
        this.f5216a = f;
    }

    @Override // v1.c
    public final float a(RectF rectF) {
        return this.f5216a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f5216a == ((a) obj).f5216a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f5216a)});
    }
}
