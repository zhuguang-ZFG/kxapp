package com.kvenjoy.kdraw.fileBrowser;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.i;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.stub.StubApp;
import java.io.File;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FileBrowserDialog extends i implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    public static final String EXTRA_FILE = "file";
    public static final String EXTRA_PATH = "path";
    public static final String EXTRA_SUFFIX = "suffix";
    private File currentDir;
    private FileAdapter fileAdapter;
    private File rootPath;

    static {
        StubApp.interface11(1396);
    }

    private void chooseFile(String str) {
        Intent intent = new Intent();
        intent.putExtra("file", str);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onItemLongClick$0(DialogInterface dialogInterface, int i5, DialogInterface dialogInterface2, int i6) {
        dialogInterface.dismiss();
        if (i6 == -1) {
            this.fileAdapter.delete(i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onItemLongClick$1(final int i5, final DialogInterface dialogInterface, int i6) {
        if (i6 == -2) {
            Utils.showChooseDialog(this, R.string.delete_reconfirm, new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.fileBrowser.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i7) {
                    this.f2630a.lambda$onItemLongClick$0(dialogInterface, i5, dialogInterface2, i7);
                }
            });
        } else {
            chooseFile(this.currentDir.getPath());
        }
    }

    private void setPath(File file) {
        this.fileAdapter.setPath(file);
        this.currentDir = file;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        File parentFile = this.currentDir.getParentFile();
        if (parentFile != null && !this.currentDir.equals(this.rootPath)) {
            setPath(parentFile);
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        FileItem fileItem = (FileItem) this.fileAdapter.getItem(i5);
        boolean zIsDir = fileItem.isDir();
        File file = fileItem.getFile();
        if (zIsDir) {
            setPath(file);
        } else {
            chooseFile(file.getPath());
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        Utils.showChooseDialog(this, this.currentDir.getPath(), R.string.choose, R.string.delete, new c(i5, 0, this));
        return true;
    }

    public static void open(Context context, androidx.activity.result.c<Intent> cVar, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) FileBrowserDialog.class);
        intent.putExtra(EXTRA_PATH, str);
        intent.putExtra(EXTRA_SUFFIX, str2);
        cVar.a(intent);
    }
}
