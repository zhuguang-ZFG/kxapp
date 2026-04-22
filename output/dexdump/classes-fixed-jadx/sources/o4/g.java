package o4;

import javax.annotation.Nullable;
import k4.a0;
import u4.s;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f4161a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u4.f f4163d;

    public g(@Nullable String str, long j5, s sVar) {
        this.f4161a = str;
        this.f4162c = j5;
        this.f4163d = sVar;
    }

    @Override // k4.a0
    public final long contentLength() {
        return this.f4162c;
    }

    @Override // k4.a0
    public final k4.s contentType() {
        String str = this.f4161a;
        if (str != null) {
            return k4.s.b(str);
        }
        return null;
    }

    @Override // k4.a0
    public final u4.f source() {
        return this.f4163d;
    }
}
