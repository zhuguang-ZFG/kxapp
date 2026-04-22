package t3;

import java.util.ArrayList;
import t2.o;
import t2.w;
import v3.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a<T extends o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.d f4962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c3.c f4963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f4965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4966e;
    public T f;

    public a(m mVar, r rVar, c3.c cVar) {
        this.f4962a = mVar;
        this.f4965d = rVar == null ? v3.h.f5339b : rVar;
        this.f4963b = cVar == null ? c3.c.f1982d : cVar;
        this.f4964c = new ArrayList();
        this.f4966e = 0;
    }

    public abstract v3.g a(u3.d dVar);

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r8 = new t2.e[r12.size()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r2 >= r12.size()) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
    
        r8[r2] = new v3.n((a4.b) r12.get(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        throw new t2.a0(r8.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t2.e[] b(u3.d dVar, int i5, int i6, r rVar, ArrayList arrayList) {
        int i7;
        char c6;
        c.a.Z(dVar, "Session input buffer");
        c.a.Z(rVar, "Line parser");
        c.a.Z(arrayList, "Header line list");
        a4.b bVar = null;
        a4.b bVar2 = null;
        while (true) {
            int i8 = 0;
            if (bVar == null) {
                bVar = new a4.b(64);
            } else {
                bVar.f69c = 0;
            }
            if (dVar.a(bVar) == -1 || bVar.f69c < 1) {
                break;
            }
            char c7 = bVar.f68a[0];
            if ((c7 == ' ' || c7 == '\t') && bVar2 != null) {
                while (true) {
                    i7 = bVar.f69c;
                    if (i8 >= i7 || !((c6 = bVar.f68a[i8]) == ' ' || c6 == '\t')) {
                        break;
                    }
                    i8++;
                }
                if (i6 > 0 && ((bVar2.f69c + 1) + i7) - i8 > i6) {
                    throw new w("Maximum line length limit exceeded");
                }
                bVar2.a(' ');
                bVar2.d(bVar.f68a, i8, bVar.f69c - i8);
            } else {
                arrayList.add(bVar);
                bVar2 = bVar;
                bVar = null;
            }
            if (i5 > 0 && arrayList.size() >= i5) {
                throw new w("Maximum header count exceeded");
            }
        }
    }
}
