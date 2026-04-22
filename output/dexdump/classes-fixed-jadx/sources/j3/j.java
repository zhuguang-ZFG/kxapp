package j3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f3511c = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3512a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3513b = null;

    public final void a(String str, k3.a aVar) {
        i iVar;
        LinkedList linkedList = new LinkedList();
        new HashMap();
        if (c.a.P(str)) {
            throw new IllegalStateException("Name is blank");
        }
        d dVar = new d();
        Iterator it = new ArrayList(linkedList).iterator();
        while (it.hasNext()) {
            dVar.a((i) it.next());
        }
        if (dVar.b(HttpHeaders.CONTENT_DISPOSITION) == null) {
            StringBuilder sb = new StringBuilder("form-data; name=\"");
            sb.append(str);
            sb.append("\"");
            if (aVar.b() != null) {
                sb.append("; filename=\"");
                sb.append(aVar.b());
                sb.append("\"");
            }
            dVar.a(new i(HttpHeaders.CONTENT_DISPOSITION, sb.toString()));
        }
        if (dVar.b(HttpHeaders.CONTENT_TYPE) == null) {
            cz.msebera.android.httpclient.entity.e eVar = aVar.f3559a;
            if (eVar != null) {
                iVar = new i(HttpHeaders.CONTENT_TYPE, eVar.toString());
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(eVar.f2848a);
                Charset charset = eVar.f2849c;
                if ((charset != null ? charset.name() : null) != null) {
                    sb2.append("; charset=");
                    Charset charset2 = eVar.f2849c;
                    sb2.append(charset2 != null ? charset2.name() : null);
                }
                iVar = new i(HttpHeaders.CONTENT_TYPE, sb2.toString());
            }
            dVar.a(iVar);
        }
        if (dVar.b("Content-Transfer-Encoding") == null) {
            dVar.a(new i("Content-Transfer-Encoding", aVar.a()));
        }
        b bVar = new b(str, aVar, dVar);
        if (this.f3513b == null) {
            this.f3513b = new ArrayList();
        }
        this.f3513b.add(bVar);
    }
}
