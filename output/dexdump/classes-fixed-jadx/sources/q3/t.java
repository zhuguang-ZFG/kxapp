package q3;

import java.util.StringTokenizer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4538a;

    @Override // i3.b
    public final String c() {
        switch (this.f4538a) {
            case 0:
                return "commenturl";
            default:
                return "port";
        }
    }

    @Override // i3.d
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        switch (this.f4538a) {
            case 0:
                return;
            default:
                c.a.Z(cVar, "Cookie");
                if ((cVar instanceof i3.a) && ((i3.a) cVar).b("port")) {
                    int[] ports = cVar.getPorts();
                    int length = ports.length;
                    boolean z5 = false;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length) {
                            if (fVar.f3441b == ports[i5]) {
                                z5 = true;
                            } else {
                                i5++;
                            }
                        }
                    }
                    if (!z5) {
                        throw new i3.i("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
                    }
                    return;
                }
                return;
        }
    }

    @Override // i3.d
    public final boolean b(i3.c cVar, i3.f fVar) {
        boolean z5;
        switch (this.f4538a) {
            case 0:
                break;
            default:
                c.a.Z(cVar, "Cookie");
                if ((cVar instanceof i3.a) && ((i3.a) cVar).b("port")) {
                    if (cVar.getPorts() != null) {
                        int[] ports = cVar.getPorts();
                        int length = ports.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                if (fVar.f3441b == ports[i5]) {
                                    z5 = true;
                                } else {
                                    i5++;
                                }
                            } else {
                                z5 = false;
                            }
                        }
                        if (!z5) {
                        }
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        switch (this.f4538a) {
            case 0:
                if (cVar instanceof i3.m) {
                    ((i3.m) cVar).g();
                    return;
                }
                return;
            default:
                if (cVar instanceof i3.m) {
                    i3.m mVar = (i3.m) cVar;
                    if (str == null || str.trim().isEmpty()) {
                        return;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
                    int[] iArr = new int[stringTokenizer.countTokens()];
                    int i5 = 0;
                    while (stringTokenizer.hasMoreTokens()) {
                        try {
                            int i6 = Integer.parseInt(stringTokenizer.nextToken().trim());
                            iArr[i5] = i6;
                            if (i6 < 0) {
                                throw new i3.l("Invalid Port attribute.");
                            }
                            i5++;
                        } catch (NumberFormatException e5) {
                            throw new i3.l("Invalid Port attribute: " + e5.getMessage());
                        }
                    }
                    mVar.i(iArr);
                    return;
                }
                return;
        }
    }
}
