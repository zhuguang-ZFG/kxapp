package com.kvenjoy.kdraw.editor;

import android.os.AsyncTask;
import com.kvenjoy.kdraw.Utils;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RecoverTask extends AsyncTask<Object, Float, List<com.kvenjoy.drawsoft.lib.font.a>> {
    private final Callback callback;
    private final int fontVersion;

    public interface Callback {
        void onPostExecute(List<com.kvenjoy.drawsoft.lib.font.a> list);

        void onProgressUpdate(float f);
    }

    public RecoverTask(Callback callback, int i5) {
        this.callback = callback;
        this.fontVersion = i5;
    }

    @Override // android.os.AsyncTask
    public List<com.kvenjoy.drawsoft.lib.font.a> doInBackground(Object[] objArr) {
        File recoverDir = Utils.getRecoverDir();
        File[] fileArrListFiles = recoverDir.listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (int i5 = 0; i5 < fileArrListFiles.length; i5++) {
            File file = fileArrListFiles[i5];
            try {
                arrayList.add(new com.kvenjoy.drawsoft.lib.font.a(com.kvenjoy.drawsoft.lib.font.a.b(this.fontVersion, file.getName().substring(0, file.getName().lastIndexOf("."))), new FileInputStream(file), file.getTotalSpace(), this.fontVersion));
                publishProgress(Float.valueOf(i5 / fileArrListFiles.length));
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        a5.c.e(recoverDir);
        return arrayList;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(List<com.kvenjoy.drawsoft.lib.font.a> list) {
        this.callback.onPostExecute(list);
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Float... fArr) {
        this.callback.onProgressUpdate(fArr[0].floatValue());
    }
}
