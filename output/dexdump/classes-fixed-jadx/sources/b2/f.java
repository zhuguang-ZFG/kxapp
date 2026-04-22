package b2;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends u<Number> {
    @Override // b2.u
    public final Number a(i2.a aVar) {
        if (aVar.Y() != 9) {
            return Float.valueOf((float) aVar.A());
        }
        aVar.K();
        return null;
    }

    @Override // b2.u
    public final void b(i2.b bVar, Number number) throws IOException {
        Number number2 = number;
        if (number2 == null) {
            bVar.u();
        } else {
            i.b(number2.floatValue());
            bVar.B(number2);
        }
    }
}
