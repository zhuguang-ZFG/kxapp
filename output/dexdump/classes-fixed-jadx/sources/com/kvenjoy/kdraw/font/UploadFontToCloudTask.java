package com.kvenjoy.kdraw.font;

import android.content.Context;
import android.os.AsyncTask;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.net.BosUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UploadFontToCloudTask extends AsyncTask<Object, Float, Boolean> {
    private final com.kvenjoy.drawsoft.lib.font.c font;
    private final Listener listener;

    public interface Listener {
        void canceled();

        void end(boolean z5);
    }

    public UploadFontToCloudTask(com.kvenjoy.drawsoft.lib.font.c cVar, Listener listener) {
        this.font = cVar;
        this.listener = listener;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        this.listener.canceled();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        Context context;
        int i5;
        if (bool.booleanValue()) {
            context = KDrawApp.getContext();
            i5 = R.string.backup_success;
        } else {
            context = KDrawApp.getContext();
            i5 = R.string.backup_fail;
        }
        Toast.makeText(context, i5, 0).show();
        this.listener.end(bool.booleanValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.AsyncTask
    public Boolean doInBackground(Object[] objArr) {
        String str = k2.b.f3558a.getGcodeFontsPath() + "/" + this.font.fileName;
        OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(KDrawApp.getContext());
        if (oSSClientBuildClientWithoutExp == null) {
            return Boolean.FALSE;
        }
        try {
            oSSClientBuildClientWithoutExp.putObject(new PutObjectRequest(Constants.BLUCK_NAME, "user_fonts/" + Settings.getInst().cloudOssuid + "/" + str.substring(str.lastIndexOf("/") + 1), str));
            return Boolean.TRUE;
        } catch (Exception e5) {
            e5.printStackTrace();
            return Boolean.FALSE;
        }
    }
}
