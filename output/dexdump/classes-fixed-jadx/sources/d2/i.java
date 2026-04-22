package d2;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements r<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Type f2919a;

    public i(Type type) {
        this.f2919a = type;
    }

    @Override // d2.r
    public final Object e() {
        Type type = this.f2919a;
        if (!(type instanceof ParameterizedType)) {
            throw new b2.n("Invalid EnumSet type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new b2.n("Invalid EnumSet type: " + type.toString());
    }
}
