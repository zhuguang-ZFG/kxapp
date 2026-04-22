package q3;

import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class s extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4537b;

    public s(boolean z5, i3.b... bVarArr) {
        super(bVarArr);
        this.f4537b = z5;
    }

    public static void i(a4.b bVar, String str, String str2, int i5) {
        bVar.c(str);
        bVar.c("=");
        if (str2 != null) {
            if (i5 <= 0) {
                bVar.c(str2);
                return;
            }
            bVar.a('\"');
            bVar.c(str2);
            bVar.a('\"');
        }
    }

    @Override // q3.h, i3.j
    public void a(i3.c cVar, i3.f fVar) throws i3.i {
        c.a.Z(cVar, "Cookie");
        String name = cVar.getName();
        if (name.indexOf(32) != -1) {
            throw new i3.i("Cookie name may not contain blanks");
        }
        if (name.startsWith("$")) {
            throw new i3.i("Cookie name may not start with $");
        }
        super.a(cVar, fVar);
    }

    @Override // i3.j
    public int c() {
        return 1;
    }

    @Override // i3.j
    public t2.e e() {
        return null;
    }

    @Override // i3.j
    public List<i3.c> f(t2.e eVar, i3.f fVar) throws i3.l {
        c.a.Z(eVar, "Header");
        if (eVar.getName().equalsIgnoreCase("Set-Cookie")) {
            return g(eVar.b(), fVar);
        }
        throw new i3.l("Unrecognized cookie header '" + eVar.toString() + "'");
    }

    public void h(a4.b bVar, i3.c cVar, int i5) {
        i(bVar, cVar.getName(), cVar.getValue(), i5);
        if (cVar.e() != null && (cVar instanceof i3.a) && ((i3.a) cVar).b(FileBrowserDialog.EXTRA_PATH)) {
            bVar.c("; ");
            i(bVar, "$Path", cVar.e(), i5);
        }
        if (cVar.f() != null && (cVar instanceof i3.a) && ((i3.a) cVar).b("domain")) {
            bVar.c("; ");
            i(bVar, "$Domain", cVar.f(), i5);
        }
    }

    public String toString() {
        return "rfc2109";
    }

    @Override // i3.j
    public final List d(ArrayList arrayList) {
        c.a.W(arrayList, "List of cookies");
        if (arrayList.size() > 1) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2, i3.g.f3444a);
            arrayList = arrayList2;
        }
        if (!this.f4537b) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            for (i3.c cVar : arrayList) {
                int iC = cVar.c();
                a4.b bVar = new a4.b(40);
                bVar.c("Cookie: ");
                bVar.c("$Version=");
                bVar.c(Integer.toString(iC));
                bVar.c("; ");
                h(bVar, cVar, iC);
                arrayList3.add(new v3.n(bVar));
            }
            return arrayList3;
        }
        int iC2 = Integer.MAX_VALUE;
        for (i3.c cVar2 : arrayList) {
            if (cVar2.c() < iC2) {
                iC2 = cVar2.c();
            }
        }
        a4.b bVar2 = new a4.b(arrayList.size() * 40);
        bVar2.c("Cookie");
        bVar2.c(": ");
        bVar2.c("$Version=");
        bVar2.c(Integer.toString(iC2));
        for (i3.c cVar3 : arrayList) {
            bVar2.c("; ");
            h(bVar2, cVar3, iC2);
        }
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(new v3.n(bVar2));
        return arrayList4;
    }
}
