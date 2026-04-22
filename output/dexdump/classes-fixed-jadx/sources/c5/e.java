package c5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements c {

    public class a extends c5.a {
        public ByteBuffer f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, ByteBuffer byteBuffer) {
            super(eVar);
            byteBuffer.capacity();
            this.f = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // c5.b
        public final ByteBuffer a() {
            return this.f;
        }
    }
}
