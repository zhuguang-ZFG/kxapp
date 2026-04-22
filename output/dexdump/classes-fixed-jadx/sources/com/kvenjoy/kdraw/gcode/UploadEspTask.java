package com.kvenjoy.kdraw.gcode;

import android.os.AsyncTask;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.kvenjoy.kdraw.machine.machines.EspGrblMachine;
import com.kvenjoy.kdraw.net.ProgressMultipartRequestBody;
import java.io.File;
import java.io.IOException;
import k4.a0;
import k4.s;
import k4.t;
import k4.u;
import k4.w;
import k4.x;
import k4.y;
import k4.z;
import s2.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UploadEspTask extends AsyncTask<Object, Float, String> {
    private final String address;
    private Callback callback;
    private final File file;
    private final String fileName;
    private final String path;

    public interface Callback {
        void onComplete(String str);

        void onProgress(float f);
    }

    public UploadEspTask(String str, File file, String str2, String str3) {
        this.address = str3;
        this.path = str;
        this.file = file;
        this.fileName = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(long j5, long j6) {
        publishProgress(Float.valueOf(j5 / j6));
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        this.callback.onComplete(str);
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Float... fArr) {
        this.callback.onProgress(fArr[0].floatValue());
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    @Override // android.os.AsyncTask
    public String doInBackground(Object... objArr) {
        a0 a0Var;
        y yVarCreate = y.create(s.b("multipart/form-data"), this.file);
        try {
            ProgressMultipartRequestBody progressMultipartRequestBodyBuild = new ProgressMultipartRequestBody.Builder().setType(t.f).addFormDataPart(FileBrowserDialog.EXTRA_PATH, this.path).addFormDataPart("myfile[]", this.path + this.fileName, yVarCreate).addProgressListener(new d(this)).build();
            x.a aVar = new x.a();
            aVar.d(EspGrblMachine.getUrl(this.address, null));
            aVar.b("POST", progressMultipartRequestBodyBuild);
            x xVarA = aVar.a();
            u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
            try {
                httpClient.getClass();
                z zVarB = w.d(httpClient, xVarA, false).b();
                if (zVarB.b() && (a0Var = zVarB.f3780h) != null) {
                    String strString = a0Var.string();
                    zVarB.close();
                    return strString;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return null;
        } catch (IOException e6) {
            e6.printStackTrace();
            return null;
        }
    }
}
