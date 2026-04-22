package com.kvenjoy.kdraw.virtual;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.i;
import com.stub.StubApp;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VirtualActivity extends i {
    public static final String KEY_FILE = "file";
    private TextView textViewInfo;
    private VirtualView virtualView;

    public static class ProcessTask extends AsyncTask<Object, Float, Object> {
        TaskCallback callback;
        VirtualRender render;

        public ProcessTask(VirtualRender virtualRender, TaskCallback taskCallback) {
            this.render = virtualRender;
            this.callback = taskCallback;
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object[] objArr) {
            this.render.generateObject();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Object obj) {
            this.callback.onFinished();
        }
    }

    public interface TaskCallback {
        void onFinished();
    }

    static {
        StubApp.interface11(1783);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        setInfo(this.virtualView.getInfo());
    }

    private void setInfo(String str) {
        this.textViewInfo.setText(str);
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.virtualView.dispose();
    }
}
