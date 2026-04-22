package com.kvenjoy.kdraw.picture;

import android.os.AsyncTask;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.svg.SVG;
import com.kvenjoy.kdraw.svg.SVGParseException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k4.a0;
import k4.s;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import k4.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PotraceTask extends AsyncTask<Object, Float, Object> {
    public static Object potrace(d4.b bVar) {
        return potrace(bVar, 0, 4, "jpg");
    }

    private static Object potrace(d4.b bVar, int i5, int i6, String str) {
        if (!KDrawApp.getInst().getNetUtils().isLogin()) {
            return 2;
        }
        d4.b bVar2 = new d4.b();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("act", 4);
            jSONObject.put("serverTime", KDrawApp.getInst().getNetUtils().getServerTime());
            jSONObject.put("threshold", i5);
            jSONObject.put("turdsize", i6);
            jSONObject.put(FileBrowserDialog.EXTRA_SUFFIX, str);
            bVar2.m(KDrawApp.getInst().getNetUtils().encode(jSONObject));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bVar.g());
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                bVar2.j(byteArrayOutputStream.toByteArray());
                bVar2.a();
                u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
                y yVarCreate = y.create(s.b(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE), bVar2.g());
                x.a aVar = new x.a();
                aVar.d(NetUtils.HOST + Constants.APP_URL);
                aVar.b("POST", yVarCreate);
                x xVarA = aVar.a();
                try {
                    httpClient.getClass();
                    z zVarB = w.d(httpClient, xVarA, false).b();
                    try {
                        if (zVarB.b()) {
                            a0 a0Var = zVarB.f3780h;
                            if (a0Var == null) {
                                zVarB.close();
                                return 1;
                            }
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(a0Var.byteStream());
                            d4.b bVar3 = new d4.b();
                            byte[] bArr = new byte[128];
                            while (true) {
                                int i7 = gZIPInputStream.read(bArr);
                                if (i7 == -1) {
                                    break;
                                }
                                bVar3.i(i7, bArr);
                            }
                            bVar3.a();
                            if (bVar3.f2962a.d() != 0) {
                                SVG fromString = SVG.getFromString(new String(bVar3.g(), StandardCharsets.UTF_8));
                                zVarB.close();
                                return fromString;
                            }
                        }
                        zVarB.close();
                    } finally {
                    }
                } catch (SVGParseException | IOException e5) {
                    e5.printStackTrace();
                }
                return 1;
            } catch (IOException unused) {
                return 1;
            }
        } catch (JSONException unused2) {
            return 1;
        }
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object... objArr) {
        return potrace((d4.b) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), (String) objArr[3]);
    }
}
