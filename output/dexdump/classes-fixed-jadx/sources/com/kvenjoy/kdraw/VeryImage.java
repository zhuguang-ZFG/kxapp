package com.kvenjoy.kdraw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VeryImage extends androidx.appcompat.widget.n {
    private LoadTask loadTask;

    public interface Callback {
        void setImageBitmap(Bitmap bitmap);
    }

    public static class LoadTask extends AsyncTask<Object, Float, byte[]> {
        Callback callback;

        public LoadTask(Callback callback) {
            this.callback = callback;
        }

        @Override // android.os.AsyncTask
        public byte[] doInBackground(Object... objArr) {
            return KDrawApp.getInst().getNetUtils().getVeryImage();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(byte[] bArr) {
            if (bArr != null) {
                this.callback.setImageBitmap(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
    }

    public VeryImage(Context context) {
        super(context);
        init();
    }

    public VeryImage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public VeryImage(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        init();
    }

    private void init() {
        setOnClickListener(new b0(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        refresh();
    }

    public void destroy() {
        LoadTask loadTask = this.loadTask;
        if (loadTask != null) {
            loadTask.cancel(true);
            this.loadTask = null;
        }
    }

    public void refresh() {
        LoadTask loadTask = this.loadTask;
        if (loadTask != null) {
            loadTask.cancel(true);
        }
        LoadTask loadTask2 = new LoadTask(new u(this));
        this.loadTask = loadTask2;
        loadTask2.execute(new Object[0]);
    }
}
