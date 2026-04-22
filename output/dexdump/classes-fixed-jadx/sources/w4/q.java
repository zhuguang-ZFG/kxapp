package w4;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q extends ZipException {

    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5968b = new a("encryption");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5969c = new a("compression method");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5970a;

        public a(String str) {
            this.f5970a = str;
        }

        public final String toString() {
            return this.f5970a;
        }
    }

    public q(j0 j0Var, b0 b0Var) {
        super("unsupported feature method '" + j0Var.name() + "' used in entry " + b0Var.getName());
    }

    public q(a aVar, b0 b0Var) {
        super("unsupported feature " + aVar + " used in entry " + b0Var.getName());
    }
}
