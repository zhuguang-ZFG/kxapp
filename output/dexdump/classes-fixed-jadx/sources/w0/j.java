package w0;

import w0.s;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f5541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5543d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f5547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f5548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f5549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f5550l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s3 f5540a = new s3();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f5544e = new int[4];
    public final int[] f = new int[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5545g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5546h = -1;

    public final class a extends s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f5551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f5552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s3 f5554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f5555e;

        public a(m mVar, s3 s3Var, double d5, int i5) {
            this.f5553c = new s3();
            s3 s3Var2 = new s3();
            this.f5554d = s3Var2;
            s3 s3Var3 = new s3();
            this.f5551a = mVar;
            this.f5552b = d5;
            this.f5553c = s3Var;
            this.f5555e = i5;
            s3Var2.h();
            s3Var3.h();
        }

        public final int a(int i5) {
            m mVar = this.f5551a;
            s3 s3Var = this.f5554d;
            mVar.G(i5, s3Var);
            double d5 = s3Var.f5730a;
            s3 s3Var2 = this.f5553c;
            double d6 = d5 - s3Var2.f5730a;
            double d7 = this.f5552b;
            return c.a.N(c.a.L((int) ((d6 * d7) + 0.5d)), (int) (((s3Var.f5731c - s3Var2.f5731c) * d7) + 0.5d));
        }
    }
}
