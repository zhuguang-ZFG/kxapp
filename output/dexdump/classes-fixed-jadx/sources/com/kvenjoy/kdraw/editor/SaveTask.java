package com.kvenjoy.kdraw.editor;

import android.os.AsyncTask;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SaveTask extends AsyncTask<com.kvenjoy.drawsoft.lib.font.a, Float, Boolean> {
    private final Callback callback;
    private final com.kvenjoy.drawsoft.lib.font.c gcodeFont;

    public interface Callback {
        void onPostExecute(boolean z5);

        void onProgressUpdate(float f);
    }

    public SaveTask(com.kvenjoy.drawsoft.lib.font.c cVar, Callback callback) {
        this.gcodeFont = cVar;
        this.callback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doInBackground$0(SaveTask saveTask, Float f) {
        saveTask.publishProgress(f);
    }

    @Override // android.os.AsyncTask
    public Boolean doInBackground(com.kvenjoy.drawsoft.lib.font.a... aVarArr) throws Throwable {
        boolean z5 = false;
        for (com.kvenjoy.drawsoft.lib.font.a aVar : aVarArr) {
            if (aVar.g()) {
                this.gcodeFont.add(aVar);
            }
        }
        File file = new File(k2.b.f3558a.getGcodeFontsPath(), "save.temp");
        boolean zSaveToFile = this.gcodeFont.saveToFile(file, new b(this));
        if (zSaveToFile) {
            File fontFile = k2.b.f3558a.getFontFile(this.gcodeFont);
            File file2 = new File(k2.b.f3558a.getGcodeFontsPath(), androidx.activity.b.m(new StringBuilder(), this.gcodeFont.fileName, ".back"));
            try {
                if (fontFile.exists()) {
                    a5.c.b(fontFile, file2);
                }
                a5.c.b(file, fontFile);
                this.gcodeFont.destroy();
                z5 = zSaveToFile;
            } catch (IOException unused) {
            }
        } else {
            z5 = zSaveToFile;
        }
        return Boolean.valueOf(z5);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        this.callback.onPostExecute(bool.booleanValue());
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Float... fArr) {
        this.callback.onProgressUpdate(fArr[0].floatValue());
    }
}
