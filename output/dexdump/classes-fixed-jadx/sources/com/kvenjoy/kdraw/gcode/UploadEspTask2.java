package com.kvenjoy.kdraw.gcode;

import a4.c;
import android.os.AsyncTask;
import androidx.appcompat.app.u;
import androidx.lifecycle.n;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.kvenjoy.kdraw.gcode.UploadEspTask;
import com.kvenjoy.kdraw.machine.machines.EspGrblMachine;
import com.kvenjoy.kdraw.w;
import g3.d;
import g3.f;
import j3.k;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import o3.h;
import o3.i;
import o3.j;
import o3.m;
import p3.l;
import q3.y;
import t2.q;
import t2.x;
import y3.e;
import y3.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UploadEspTask2 extends AsyncTask<Object, Float, String> {
    private final String address;
    private UploadEspTask.Callback callback;
    private final File file;
    private final String fileName;
    private final String path;

    public UploadEspTask2(String str, File file, String str2, String str3) {
        this.address = str3;
        this.path = str;
        this.file = file;
        this.fileName = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(float f, float f5) {
        publishProgress(Float.valueOf(f));
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        this.callback.onComplete(str);
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Float... fArr) {
        this.callback.onProgress(fArr[0].floatValue());
    }

    public void setCallback(UploadEspTask.Callback callback) {
        this.callback = callback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0382, code lost:
    
        r4 = new java.io.ByteArrayOutputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0387, code lost:
    
        r0.a(r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x038f, code lost:
    
        r13 = r13 + ((long) r4.toByteArray().length);
     */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String doInBackground(Object... objArr) {
        Properties properties;
        c cVar;
        InputStream resourceAsStream;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        h3.b bVarA = h3.c.a();
        e eVar = new e();
        d dVar = new d(bVarA);
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            f fVar = new f(sSLContext.getSocketFactory(), dVar);
            u uVar = new u(1);
            uVar.d(f3.c.f3164a, "http");
            uVar.d(fVar, "https");
            c3.d dVar2 = new c3.d((Map) uVar.f276b);
            if (timeUnit == null) {
                timeUnit = TimeUnit.MILLISECONDS;
            }
            l lVar = new l(dVar2, timeUnit);
            m mVar = m.f4148e;
            j jVar = j.f4144e;
            ClassLoader classLoader = h.class.getClassLoader();
            if (classLoader == null) {
                classLoader = Thread.currentThread().getContextClassLoader();
            }
            try {
                resourceAsStream = classLoader.getResourceAsStream("cz.msebera.android.httpclient.client".replace('.', '/') + "/version.properties");
            } catch (IOException unused) {
            }
            if (resourceAsStream != null) {
                try {
                    properties = new Properties();
                    properties.load(resourceAsStream);
                } finally {
                    resourceAsStream.close();
                }
            } else {
                properties = null;
            }
            if (properties != null) {
                String str = (String) properties.get("info.module");
                if (str != null && str.length() < 1) {
                    str = null;
                }
                String str2 = (String) properties.get("info.release");
                if (str2 != null && (str2.length() < 1 || str2.equals("${pom.version}"))) {
                    str2 = null;
                }
                String str3 = (String) properties.get("info.timestamp");
                if (str3 != null && (str3.length() < 1 || str3.equals("${mvn.timestamp}"))) {
                    str3 = null;
                }
                cVar = new c(str, str2, str3, classLoader != null ? classLoader.toString() : null);
            } else {
                cVar = null;
            }
            String str4 = String.format("%s/%s (Java/%s)", "Apache-HttpClient", cVar != null ? cVar.f72c : "UNAVAILABLE", System.getProperty("java.version"));
            s3.d dVar3 = new s3.d(eVar, lVar, new y3.f(new y3.h(), new z2.d(str4)), mVar, jVar);
            int i5 = 4;
            q[] qVarArr = {new z2.c(0), new g(), new y3.h(), new z2.b(1), new z2.d(str4), new z2.e()};
            p3.m mVar2 = new p3.m();
            for (int i6 = 0; i6 < 6; i6++) {
                q qVar = qVarArr[i6];
                if (qVar != null) {
                    mVar2.a(qVar);
                    ((LinkedList) mVar2.f4335a).addLast(qVar);
                }
            }
            z2.c cVar2 = new z2.c();
            mVar2.a(cVar2);
            ((LinkedList) mVar2.f4335a).addLast(cVar2);
            z2.b bVar = new z2.b(0);
            mVar2.a(bVar);
            ((LinkedList) mVar2.f4335a).addLast(bVar);
            z2.d dVar4 = new z2.d();
            mVar2.a(dVar4);
            ((LinkedList) mVar2.f4335a).addLast(dVar4);
            z2.g gVar = new z2.g();
            p3.m mVar3 = new p3.m();
            mVar3.a(gVar);
            ((LinkedList) mVar3.f4335a).addLast(gVar);
            z2.f fVar2 = new z2.f();
            mVar3.a(fVar2);
            ((LinkedList) mVar3.f4335a).addLast(fVar2);
            s3.h hVar = new s3.h(new j3.c(dVar3, new y3.f(new LinkedList((LinkedList) mVar2.f4335a), new LinkedList((LinkedList) mVar3.f4335a))), o3.e.f4128c);
            n nVar = new n((androidx.activity.b) null);
            u.a aVar = new u.a(hVar, nVar, o3.f.f4131b);
            u uVar2 = new u(1);
            uVar2.d(new n3.c(), "Basic");
            uVar2.d(new n3.e(), "Digest");
            uVar2.d(new n3.l(), "NTLM");
            c3.d dVar5 = new c3.d((Map) uVar2.f276b);
            q3.j jVar2 = new q3.j(bVarA);
            y yVar = new y(2, bVarA);
            y yVar2 = new y(1, bVarA);
            u uVar3 = new u(1);
            uVar3.d(jVar2, "default");
            uVar3.d(jVar2, "best-match");
            uVar3.d(jVar2, "compatibility");
            uVar3.d(yVar, "standard");
            uVar3.d(yVar2, "standard-strict");
            uVar3.d(new q3.q(), "netscape");
            uVar3.d(new q3.l(), "ignoreCookies");
            c3.d dVar6 = new c3.d((Map) uVar3.f276b);
            o3.c cVar3 = new o3.c();
            o3.d dVar7 = new o3.d();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new o3.g(lVar));
            i iVar = new i(aVar, lVar, nVar, dVar6, dVar5, cVar3, dVar7, arrayList);
            j3.j jVar3 = new j3.j();
            jVar3.f3512a = 3;
            jVar3.a(FileBrowserDialog.EXTRA_PATH, new k3.d(this.path, cz.msebera.android.httpclient.entity.e.a("text/plain", StandardCharsets.UTF_8)));
            jVar3.a("myfile[]", new k3.c(this.file, cz.msebera.android.httpclient.entity.e.f, this.path + this.fileName));
            y2.g gVar2 = new y2.g(EspGrblMachine.getUrl(this.address, null));
            StringBuilder sb = new StringBuilder();
            Random random = new Random();
            int iNextInt = random.nextInt(11) + 30;
            for (int i7 = 0; i7 < iNextInt; i7++) {
                char[] cArr = j3.j.f3511c;
                sb.append(cArr[random.nextInt(cArr.length)]);
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(new v3.j("boundary", string));
            x[] xVarArr = (x[]) arrayList2.toArray(new x[arrayList2.size()]);
            cz.msebera.android.httpclient.entity.e eVar2 = cz.msebera.android.httpclient.entity.e.f2847e;
            c.a.U("multipart/form-data", "MIME type");
            c.a.n("MIME type may not contain reserved characters", cz.msebera.android.httpclient.entity.e.d("multipart/form-data".toLowerCase(Locale.ROOT)));
            cz.msebera.android.httpclient.entity.e eVarB = cz.msebera.android.httpclient.entity.e.b("multipart/form-data", xVarArr);
            List arrayList3 = jVar3.f3513b != null ? new ArrayList(jVar3.f3513b) : Collections.emptyList();
            int i8 = jVar3.f3512a;
            if (i8 == 0) {
                i8 = 1;
            }
            int iD = p.f.d(i8);
            j3.a gVar3 = iD != 1 ? iD != 2 ? new j3.g(string, arrayList3) : new j3.f(string, arrayList3) : new j3.e(string, arrayList3);
            Iterator<j3.b> it = gVar3.d().iterator();
            long j5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                long contentLength = it.next().f3501b.getContentLength();
                if (contentLength < 0) {
                    break;
                }
                j5 += contentLength;
            }
            long length = -1;
            gVar2.f6118i = new ProgressHttpEntityWrapper(new k(gVar3, eVarB, length), new w(i5, this));
            try {
                s3.c cVarA = iVar.a(gVar2);
                if (cVarA.S().b() == 200) {
                    return c.a.p0(cVarA.e());
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            b3.a andSet = gVar2.f6117e.getAndSet(null);
            if (andSet != null) {
                andSet.cancel();
            }
            gVar2.f6116d.set(false);
            try {
                iVar.close();
            } catch (IOException unused2) {
            }
            return null;
        } catch (KeyManagementException e6) {
            throw new z3.a(e6.getMessage(), e6);
        } catch (NoSuchAlgorithmException e7) {
            throw new z3.a(e7.getMessage(), e7);
        }
    }
}
