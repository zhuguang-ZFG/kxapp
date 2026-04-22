package com.kvenjoy.kdraw.font;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import k4.a0;
import k4.s;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UploadFontTask extends AsyncTask<Object[], Float, String> {
    private final com.kvenjoy.drawsoft.lib.font.c gcodeFont;
    private final Listener listener;

    public interface Listener {
        void canceled();

        void end(String str);
    }

    public UploadFontTask(com.kvenjoy.drawsoft.lib.font.c cVar, Listener listener) {
        this.gcodeFont = cVar;
        this.listener = listener;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        this.listener.canceled();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        Context context = KDrawApp.getContext();
        (str != null ? Toast.makeText(context, str, 1) : Toast.makeText(context, R.string.share_done, 1)).show();
        this.listener.end(str);
    }

    @Override // android.os.AsyncTask
    public String doInBackground(Object[]... objArr) {
        d4.b bVar = new d4.b();
        try {
            FileInputStream fileInputStream = new FileInputStream(k2.b.f3558a.getFontFile(this.gcodeFont));
            int i5 = a5.e.f79a;
            b5.a aVar = new b5.a();
            a5.e.b(fileInputStream, aVar);
            byte[] bArrB = aVar.b();
            bVar.l(bArrB.length);
            bVar.j(bArrB);
            Bitmap bitmapCreateFontBitmap = Utils.createFontBitmap(this.gcodeFont.getFirstChar(), 600, 10, this.gcodeFont.fontSize);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateFontBitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            bVar.l(byteArray.length);
            bVar.j(byteArray);
            bVar.a();
            u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
            x.a aVar2 = new x.a();
            aVar2.b("POST", y.create(s.b(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE), bVar.g()));
            aVar2.d(Constants.host + "/kvenjoyweb/drawsoftdo?act=2");
            try {
                x xVarA = aVar2.a();
                httpClient.getClass();
                a0 a0Var = w.d(httpClient, xVarA, false).b().f3780h;
                if (a0Var == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(a0Var.string());
                if (jSONObject.has("error")) {
                    return jSONObject.getString("error");
                }
                return null;
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                return e.getMessage();
            }
        } catch (IOException e6) {
            e = e6;
        }
    }
}
