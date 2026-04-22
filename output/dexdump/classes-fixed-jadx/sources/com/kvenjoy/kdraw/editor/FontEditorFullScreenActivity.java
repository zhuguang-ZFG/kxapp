package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import com.kvenjoy.drawsoft.lib.font.a;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.editor.SaveTask;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FontEditorFullScreenActivity extends androidx.appcompat.app.i implements View.OnClickListener {
    public static final String KEY_FONT_FILE_NAME = "font";
    private androidx.activity.result.c<Intent> backgroundFontResult;
    private com.kvenjoy.drawsoft.lib.font.a currentItem;
    private com.kvenjoy.drawsoft.lib.font.c gcodeFont;
    private int index;
    private List<com.kvenjoy.drawsoft.lib.font.a> items;
    private boolean modified;
    private CharPaintView paintView;
    private WaitingDialog waitingDialog;

    static {
        StubApp.interface11(1352);
    }

    private void initFont(Map<String, com.kvenjoy.drawsoft.lib.font.a> map) {
        this.items = new ArrayList(map.values());
        this.index = -1;
        nextChar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$1(Map map, boolean z5) {
        this.waitingDialog.dismissAllowingStateLoss();
        this.waitingDialog = null;
        if (z5) {
            initFont(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$2(DialogInterface dialogInterface, int i5) {
        dialogInterface.dismiss();
        if (i5 == -1) {
            save();
        } else {
            finish();
        }
    }

    private void load() {
        LoadTask loadTask = new LoadTask(this.gcodeFont, new k(this, 0));
        WaitingDialog waitingDialog = new WaitingDialog(loadTask);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "load font");
        loadTask.execute(new StringBuffer[0]);
    }

    private void nextChar() {
        com.kvenjoy.drawsoft.lib.font.a aVar;
        do {
            int i5 = this.index + 1;
            this.index = i5;
            if (i5 >= this.items.size()) {
                break;
            }
            aVar = this.items.get(this.index);
            this.currentItem = aVar;
        } while (aVar.g());
        this.paintView.clear();
        com.kvenjoy.drawsoft.lib.font.a aVar2 = this.currentItem;
        if (aVar2 != null) {
            this.paintView.setCharValue(String.valueOf(aVar2.f2508a));
            if (this.currentItem.g()) {
                com.kvenjoy.drawsoft.lib.font.j jVarClone = this.currentItem.e().clone();
                float fMax = Math.max(this.paintView.getWidth(), this.paintView.getHeight()) / this.gcodeFont.fontSize;
                jVarClone.q(fMax, fMax);
                this.paintView.setPath(jVarClone);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.modified) {
            Utils.showChooseDialog(this, R.string.toast_no_save_fonts, new d(this, 1));
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == 2131296349) {
            this.paintView.clear();
            return;
        }
        if (view.getId() == 2131296358) {
            doneInputPaths();
            return;
        }
        if (view.getId() == 2131296403) {
            this.paintView.undo();
            return;
        }
        if (view.getId() == 2131296348) {
            this.paintView.toggleCharVisible();
        } else if (view.getId() == 2131296399) {
            finish();
            Intent intent = new Intent(this, (Class<?>) FontEditorActivity.class);
            intent.putExtra("font", this.gcodeFont.fileName);
            startActivity(intent);
        }
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.font_full_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 2131296672) {
            save();
        } else if (itemId == 2131296661) {
            FileBrowserDialog.open(this, this.backgroundFontResult, null, "ttf");
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.activity.ComponentActivity, w.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("font", this.gcodeFont.fileName);
    }

    public void save() {
        SaveTask saveTask = new SaveTask(this.gcodeFont, new SaveTask.Callback() { // from class: com.kvenjoy.kdraw.editor.FontEditorFullScreenActivity.1
            @Override // com.kvenjoy.kdraw.editor.SaveTask.Callback
            public void onPostExecute(boolean z5) {
                FontEditorFullScreenActivity.this.waitingDialog.dismissAllowingStateLoss();
                FontEditorFullScreenActivity.this.waitingDialog = null;
                if (!z5) {
                    Toast.makeText(FontEditorFullScreenActivity.this, R.string.save_failed, 0).show();
                    return;
                }
                Utils.clearRecoverDir();
                FontEditorFullScreenActivity.this.modified = false;
                FontEditorFullScreenActivity.this.finish();
            }

            @Override // com.kvenjoy.kdraw.editor.SaveTask.Callback
            public void onProgressUpdate(float f) {
                FontEditorFullScreenActivity.this.waitingDialog.setProgress(f, 1.0f);
            }
        });
        WaitingDialog waitingDialog = new WaitingDialog(saveTask, true);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "save font");
        com.kvenjoy.drawsoft.lib.font.a[] aVarArr = new com.kvenjoy.drawsoft.lib.font.a[this.items.size()];
        this.items.toArray(aVarArr);
        saveTask.execute(aVarArr);
    }

    private void doneInputPaths() {
        if (this.currentItem == null) {
            return;
        }
        this.modified = true;
        List<com.kvenjoy.drawsoft.lib.font.j> gcodeFontPaths = this.paintView.getGcodeFontPaths();
        if (gcodeFontPaths.isEmpty()) {
            ArrayList arrayList = this.currentItem.f2510c;
            if (arrayList.size() > 0) {
                a.C0031a c0031a = (a.C0031a) arrayList.remove(0);
                c0031a.f2515a = null;
                c0031a.f2516b = null;
                return;
            }
            return;
        }
        float height = this.gcodeFont.fontSize / this.paintView.getHeight();
        c.a.k0(gcodeFontPaths, height, height);
        this.currentItem.getClass();
        this.currentItem.a(gcodeFontPaths);
        Utils.saveCharToCache(this.currentItem);
        this.paintView.clear();
        nextChar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        Intent intent = aVar.f118c;
        if (intent != null) {
            this.paintView.setFont(intent.getStringExtra("file"));
        }
    }
}
