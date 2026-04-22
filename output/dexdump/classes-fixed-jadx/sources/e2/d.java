package e2;

import b2.t;
import b2.u;
import b2.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2.f f3049a;

    public d(d2.f fVar) {
        this.f3049a = fVar;
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        c2.a aVar2 = (c2.a) aVar.f3364a.getAnnotation(c2.a.class);
        if (aVar2 == null) {
            return null;
        }
        return b(this.f3049a, iVar, aVar, aVar2);
    }

    public static u b(d2.f fVar, b2.i iVar, h2.a aVar, c2.a aVar2) {
        b2.r rVar;
        u mVar;
        Object objE = fVar.a(new h2.a(aVar2.value())).e();
        if (objE instanceof u) {
            mVar = (u) objE;
        } else if (objE instanceof v) {
            mVar = ((v) objE).a(iVar, aVar);
        } else {
            boolean z5 = objE instanceof b2.r;
            if (!z5 && !(objE instanceof b2.l)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objE.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            b2.l lVar = null;
            if (z5) {
                rVar = (b2.r) objE;
            } else {
                rVar = null;
            }
            if (objE instanceof b2.l) {
                lVar = (b2.l) objE;
            }
            mVar = new m(rVar, lVar, iVar, aVar);
        }
        if (mVar != null && aVar2.nullSafe()) {
            return new t(mVar);
        }
        return mVar;
    }
}
