package androidx.appcompat.app;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import w4.e0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f276b;

    public u() {
        this.f275a = 3;
        this.f276b = "UTF8";
    }

    @Override // w4.e0
    public final String a(byte[] bArr) {
        Object obj = this.f276b;
        return ((String) obj) == null ? new String(bArr) : new String(bArr, (String) obj);
    }

    @Override // w4.e0
    public final boolean b(String str) {
        return true;
    }

    @Override // w4.e0
    public final ByteBuffer c(String str) {
        Object obj = this.f276b;
        return ((String) obj) == null ? ByteBuffer.wrap(str.getBytes()) : ByteBuffer.wrap(str.getBytes((String) obj));
    }

    public final void d(Object obj, String str) {
        c.a.V(str, "ID");
        ((Map) this.f276b).put(str.toLowerCase(Locale.ROOT), obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(int i5) {
        this(TimeUnit.MINUTES);
        this.f275a = i5;
        if (i5 == 1) {
            this.f276b = new HashMap();
            return;
        }
        if (i5 == 2) {
        } else if (i5 != 3) {
            this.f276b = new ArrayDeque();
        } else {
            this.f276b = null;
        }
    }

    public final String toString() {
        switch (this.f275a) {
            case 1:
                return ((Map) this.f276b).toString();
            default:
                return super.toString();
        }
    }

    public u(TimeUnit timeUnit) {
        this.f275a = 2;
        this.f276b = new n4.f(timeUnit);
    }
}
