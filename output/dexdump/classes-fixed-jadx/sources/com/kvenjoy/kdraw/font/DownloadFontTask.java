package com.kvenjoy.kdraw.font;

import android.os.AsyncTask;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.net.BosUtils;
import com.kvenjoy.kdraw.net.NetUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DownloadFontTask extends AsyncTask<String, Float, Boolean> {
    private final com.kvenjoy.drawsoft.lib.font.c font;
    private final Listener listener;

    public interface Listener {
        void canceled();

        void end(boolean z5);
    }

    public DownloadFontTask(com.kvenjoy.drawsoft.lib.font.c cVar, Listener listener) {
        this.font = cVar;
        this.listener = listener;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        this.listener.canceled();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        Toast.makeText(KDrawApp.getContext(), bool.booleanValue() ? R.string.download_success : R.string.download_fial, 0).show();
        com.kvenjoy.drawsoft.lib.font.d.a();
        this.listener.end(bool.booleanValue());
    }

    @Override // android.os.AsyncTask
    public Boolean doInBackground(String... strArr) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        InputStream objectContent;
        FileOutputStream fileOutputStream2;
        String str = this.font.fileName;
        File gcodeFontsPath = k2.b.f3558a.getGcodeFontsPath();
        File file2 = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream3 = null;
        FileOutputStream fileOutputStream4 = null;
        FileOutputStream fileOutputStream5 = null;
        if (this.font instanceof NetGcodeFont) {
            byte[] bArr = (byte[]) KDrawApp.getInst().getNetUtils().get(NetUtils.encodeUrl(str), null, true, false, null);
            if (bArr == null) {
                return Boolean.FALSE;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.font.name);
            sb.append("_");
            sb.append(this.font.authorize);
            sb.append("_");
            try {
                try {
                    fileOutputStream2 = new FileOutputStream(new File(gcodeFontsPath, androidx.activity.b.m(sb, this.font.author, com.kvenjoy.drawsoft.lib.font.c.GCODE_FONT_EXP)));
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream3;
            }
            try {
                int i5 = a5.e.f79a;
                fileOutputStream2.write(bArr);
                fileOutputStream2.close();
            } catch (IOException unused2) {
                fileOutputStream3 = fileOutputStream2;
                Boolean bool = Boolean.FALSE;
                a5.e.a(fileOutputStream3);
                return bool;
            } catch (Throwable th2) {
                th = th2;
                a5.e.a(fileOutputStream2);
                throw th;
            }
        } else {
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(KDrawApp.getContext());
            if (oSSClientBuildClientWithoutExp == null) {
                return Boolean.FALSE;
            }
            try {
                try {
                    GetObjectResult object = oSSClientBuildClientWithoutExp.getObject(new GetObjectRequest(Constants.BLUCK_NAME, str));
                    file = new File(gcodeFontsPath, str.substring(str.lastIndexOf("/") + 1));
                    try {
                        objectContent = object.getObjectContent();
                        fileOutputStream2 = new FileOutputStream(file);
                    } catch (ClientException | ServiceException | IOException unused3) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (ClientException | ServiceException | IOException unused4) {
                fileOutputStream = null;
            }
            try {
                a5.e.b(objectContent, fileOutputStream2);
            } catch (ClientException | ServiceException | IOException unused5) {
                fileOutputStream4 = fileOutputStream2;
                fileOutputStream = fileOutputStream4;
                file2 = file;
                if (file2 != null) {
                    try {
                        if (file2.exists()) {
                            a5.c.e(file2);
                        }
                    } catch (Throwable th4) {
                        fileOutputStream5 = fileOutputStream;
                        th = th4;
                        a5.e.a(fileOutputStream5);
                        throw th;
                    }
                }
                Boolean bool2 = Boolean.FALSE;
                a5.e.a(fileOutputStream);
                return bool2;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream5 = fileOutputStream2;
                a5.e.a(fileOutputStream5);
                throw th;
            }
        }
        a5.e.a(fileOutputStream2);
        return Boolean.TRUE;
    }
}
