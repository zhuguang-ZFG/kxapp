package e0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0037d f3028a = new C0037d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0037d f3029b = new C0037d(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0037d f3030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0037d f3031d;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3032a = new a();

        /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        @Override // e0.d.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int a(CharSequence charSequence, int i5) {
            int i6 = i5 + 0;
            int i7 = 2;
            for (int i8 = 0; i8 < i6 && i7 == 2; i8++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i8));
                C0037d c0037d = d.f3028a;
                if (directionality == 0) {
                    i7 = 1;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            i7 = 2;
                            break;
                    }
                } else {
                    i7 = 0;
                }
            }
            return i7;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i5);
    }

    public static abstract class c implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f3033a;

        public c(a aVar) {
            this.f3033a = aVar;
        }

        public abstract boolean a();

        public final boolean b(CharSequence charSequence, int i5) {
            if (charSequence == null || i5 < 0 || charSequence.length() - i5 < 0) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f3033a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i5);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: e0.d$d, reason: collision with other inner class name */
    public static class C0037d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3034b;

        public C0037d(a aVar, boolean z5) {
            super(aVar);
            this.f3034b = z5;
        }

        @Override // e0.d.c
        public final boolean a() {
            return this.f3034b;
        }
    }

    static {
        a aVar = a.f3032a;
        f3030c = new C0037d(aVar, false);
        f3031d = new C0037d(aVar, true);
    }
}
