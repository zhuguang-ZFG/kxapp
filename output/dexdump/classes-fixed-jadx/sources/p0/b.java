package p0;

import androidx.lifecycle.j;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import java.io.PrintWriter;
import n.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends p0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0058b f4224b;

    public static class a<D> extends o<D> {
        @Override // androidx.lifecycle.LiveData
        public final void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public final void f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public final void g(p<? super D> pVar) {
            super.g(pVar);
        }

        @Override // androidx.lifecycle.o
        public final void h(D d5) {
            super.h(d5);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #0 : ");
            c.a.m(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    public static class C0058b extends w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f4225d = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i<a> f4226c = new i<>();

        /* JADX INFO: renamed from: p0.b$b$a */
        public static class a implements x.b {
            @Override // androidx.lifecycle.x.b
            public final <T extends w> T a(Class<T> cls) {
                return new C0058b();
            }
        }

        @Override // androidx.lifecycle.w
        public final void a() {
            i<a> iVar = this.f4226c;
            int i5 = iVar.f3932d;
            if (i5 > 0) {
                ((a) iVar.f3931c[0]).getClass();
                throw null;
            }
            Object[] objArr = iVar.f3931c;
            for (int i6 = 0; i6 < i5; i6++) {
                objArr[i6] = null;
            }
            iVar.f3932d = 0;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        c.a.m(this.f4223a, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Deprecated
    public final void b(String str, PrintWriter printWriter) {
        i<a> iVar = this.f4224b.f4226c;
        if (iVar.f3932d > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (iVar.f3932d <= 0) {
                return;
            }
            a aVar = (a) iVar.f3931c[0];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(iVar.f3930a[0]);
            printWriter.print(": ");
            printWriter.println(aVar.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public b(j jVar, y yVar) {
        this.f4223a = jVar;
        this.f4224b = (C0058b) new x(yVar, C0058b.f4225d).a(C0058b.class);
    }
}
