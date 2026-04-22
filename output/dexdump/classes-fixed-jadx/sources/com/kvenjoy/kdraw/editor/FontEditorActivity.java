package com.kvenjoy.kdraw.editor;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.font.a;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.editor.RecoverTask;
import com.kvenjoy.kdraw.editor.SaveTask;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.stub.StubApp;
import java.io.File;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FontEditorActivity extends androidx.appcompat.app.i implements AdapterView.OnItemClickListener, View.OnClickListener, AbsListView.OnScrollListener {
    public static final String KEY_FONT_FILE_NAME = "font";
    private CharAdapter adapter;
    private androidx.activity.result.c<Intent> addCharsResult;
    private androidx.activity.result.c<Intent> backgroundFontResult;
    private androidx.activity.result.c<Intent> backgroundResult;
    private com.kvenjoy.drawsoft.lib.font.a currentItem;
    private com.kvenjoy.drawsoft.lib.font.c gcodeFont;
    private GridView gridView;
    private int index;
    private int lastCheckPosition;
    private boolean modified;
    private boolean nextCharsEmpty;
    private CharPaintView paintView;
    private SharedPreferences preferences;
    private WaitingDialog waitingDialog;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.editor.FontEditorActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FontEditorActivity.this.gridView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            FontEditorActivity.this.adapter.setNumColumns(FontEditorActivity.this.gridView.getNumColumns());
            FontEditorActivity.this.gridView.setAdapter((ListAdapter) FontEditorActivity.this.adapter);
        }
    }

    static {
        StubApp.interface11(1350);
    }

    private void importBackground(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.font_paint_size);
        options.inSampleSize = calculateInSampleSize(options, dimensionPixelSize, dimensionPixelSize);
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.paintView.setReferBackground(BitmapFactory.decodeFile(str, options));
    }

    private void importCustomChars(String str) {
        boolean z5 = this.gcodeFont.type == com.kvenjoy.drawsoft.lib.font.b.en_default;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f') {
                if (z5) {
                    if (!com.kvenjoy.drawsoft.lib.font.c.isWordSpliter(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    if (com.kvenjoy.drawsoft.lib.font.c.isWordSpliter(cCharAt) || i5 == length - 1) {
                        if (sb.length() != 0 && !this.adapter.containers(sb.toString())) {
                            this.adapter.add(new com.kvenjoy.drawsoft.lib.font.a(sb.toString(), 9));
                        } else if (cCharAt != ' ' && !this.adapter.containers(String.valueOf(cCharAt))) {
                            this.adapter.add(new com.kvenjoy.drawsoft.lib.font.a(cCharAt));
                        }
                        sb = new StringBuilder();
                    }
                } else if (cCharAt != ' ') {
                    String strValueOf = String.valueOf(cCharAt);
                    if (!this.adapter.containers(strValueOf)) {
                        this.adapter.add(new com.kvenjoy.drawsoft.lib.font.a(strValueOf, 9));
                    }
                }
            }
        }
        this.adapter.filter(null);
        nextChar(true, true);
    }

    private void initFont(Map<String, com.kvenjoy.drawsoft.lib.font.a> map) {
        this.adapter.setFontSize(this.gcodeFont.fontSize);
        this.adapter.addAll(map.values());
        this.adapter.filter(null);
        this.index = -1;
        int i5 = 1;
        nextChar(false, true);
        String[] list = Utils.getRecoverDir().list();
        if (list == null || list.length <= 0) {
            return;
        }
        Utils.showChooseDialog(this, R.string.recover_tips, new e(this, i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initFont$5(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            recoverCharFromCache();
        } else {
            Utils.clearRecoverDir();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$load$3(File file, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            dialogInterface.dismiss();
            finish();
        } else if (i5 == -2) {
            dialogInterface.dismiss();
            a5.c.e(k2.b.f3558a.getFontFile(this.gcodeFont));
            file.renameTo(new File(file.getParentFile(), this.gcodeFont.fileName));
            load();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$10(DialogInterface dialogInterface, int i5) {
        dialogInterface.dismiss();
        if (i5 == -1) {
            save();
        } else {
            Utils.clearRecoverDir();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$selectBackground$6(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            this.backgroundResult.a(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
        } else if (i5 == -3) {
            this.paintView.setReferBackground(null);
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCustomDrawDialog$7(SeekBar seekBar, SeekBar seekBar2, DialogInterface dialogInterface) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putInt("scale_paint_view", seekBar.getProgress());
        editorEdit.putInt("paint_stoke_width", seekBar2.getProgress());
        editorEdit.apply();
        setPaintScale(seekBar.getProgress() / seekBar.getMax());
        setStokeWidth(seekBar2.getProgress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showInputPasswordDialog$9(String str, EditText editText, Map map, DialogInterface dialogInterface, int i5) {
        if (i5 != -1) {
            finish();
        } else if (str.equals(editText.getText().toString())) {
            initFont(map);
        } else {
            Toast.makeText(this, R.string.check_password, 0).show();
            finish();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSearchDialog$8(EditText editText, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            searchChars(editText.getText().toString());
        }
    }

    private void load() {
        LoadTask loadTask = new LoadTask(this.gcodeFont, new g(this));
        WaitingDialog waitingDialog = new WaitingDialog(loadTask);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "load font");
        loadTask.execute(new StringBuffer[0]);
    }

    private void nextChar(boolean z5, boolean z6) {
        int iMin;
        com.kvenjoy.drawsoft.lib.font.a aVar;
        if (z6) {
            do {
                int i5 = this.index + 1;
                this.index = i5;
                if (i5 >= this.adapter.getCount()) {
                    return;
                }
                aVar = (com.kvenjoy.drawsoft.lib.font.a) this.adapter.getItem(this.index);
                this.currentItem = aVar;
            } while (aVar.g());
            iMin = this.index;
        } else {
            int i6 = this.index + 1;
            this.index = i6;
            iMin = Math.min(i6, this.adapter.getCount() - 1);
            this.index = iMin;
        }
        setCurrentItem(iMin, z5);
    }

    private void selectBackground() {
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.f(R.string.refer_background);
        aVar.b(R.string.refer_background_tips);
        d dVar = new d(this, 0);
        aVar.e(R.string.select, dVar);
        aVar.c(R.string.cancel, dVar);
        aVar.d(R.string.clear, dVar);
        aVar.a().show();
    }

    private void setCurrentItem(int i5, boolean z5) {
        com.kvenjoy.drawsoft.lib.font.a aVar = (com.kvenjoy.drawsoft.lib.font.a) this.adapter.getItem(i5);
        this.currentItem = aVar;
        this.paintView.setCharValue(String.valueOf(aVar.f2508a));
        if (this.currentItem.g()) {
            com.kvenjoy.drawsoft.lib.font.j jVarD = this.currentItem.e().clone();
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.font_paint_size) / this.gcodeFont.fontSize;
            jVarD.q(dimensionPixelSize, dimensionPixelSize);
            this.paintView.setPath(jVarD);
        } else {
            this.paintView.clear();
        }
        this.index = i5;
        if (z5) {
            this.gridView.smoothScrollToPosition(i5);
        } else {
            this.gridView.setSelection(i5);
        }
    }

    private void showInputPasswordDialog(final String str, final Map<String, com.kvenjoy.drawsoft.lib.font.a> map) {
        final EditText editText = new EditText(this);
        editText.setInputType(144);
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.AlertDialogStyle);
        builder.setView(editText);
        builder.setTitle(R.string.password);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                this.f2601a.lambda$showInputPasswordDialog$9(str, editText, map, dialogInterface, i5);
            }
        };
        builder.setPositiveButton(R.string.ok, onClickListener);
        builder.setNegativeButton(R.string.cancel, onClickListener);
        builder.create().show();
    }

    private void showSearchDialog() {
        EditText editText = new EditText(this);
        editText.setInputType(4096);
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.AlertDialogStyle);
        builder.setView(editText);
        builder.setTitle(R.string.filter_chars);
        f fVar = new f(0, this, editText);
        builder.setPositiveButton(R.string.ok, fVar);
        builder.setNegativeButton(R.string.cancel, fVar);
        builder.create().show();
    }

    public int calculateInSampleSize(BitmapFactory.Options options, int i5, int i6) {
        int i7 = options.outWidth;
        int i8 = options.outHeight;
        if (i7 <= i5 && i8 <= i6) {
            return 1;
        }
        int iMin = Math.min(i5 / i7, i6 / i8);
        int i9 = 2;
        while (iMin > i9) {
            i9 *= 2;
        }
        return i9;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.modified) {
            Utils.showChooseDialog(this, R.string.toast_no_save_fonts, new e(this, 0));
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
        } else if (view.getId() == 2131296373) {
            finish();
            Intent intent = new Intent(this, (Class<?>) FontEditorFullScreenActivity.class);
            intent.putExtra("font", this.gcodeFont.fileName);
            startActivity(intent);
        }
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.font_menu, menu);
        String[] list = Utils.getRecoverDir().list();
        if (list != null && list.length != 0) {
            return true;
        }
        menu.findItem(R.id.menu_recover).setEnabled(false);
        return true;
    }

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onDestroy() {
        this.adapter.clear();
        com.kvenjoy.drawsoft.lib.font.c cVar = this.gcodeFont;
        if (cVar != null) {
            cVar.destroy();
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        setCurrentItem(i5, false);
    }

    @Override // androidx.activity.ComponentActivity, w.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("font", this.gcodeFont.fileName);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i5, int i6, int i7) {
        if (Math.abs(i5 - this.lastCheckPosition) > i6) {
            int count = this.adapter.getCount();
            for (int i8 = 0; i8 < count; i8++) {
                com.kvenjoy.drawsoft.lib.font.a aVar = (com.kvenjoy.drawsoft.lib.font.a) this.adapter.getItem(i8);
                if (aVar.f2514h >= this.gridView.getFirstVisiblePosition()) {
                    int i9 = aVar.f2514h;
                    this.gridView.getLastVisiblePosition();
                }
            }
            this.lastCheckPosition = i5;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i5) {
    }

    public void recoverCharFromCache() {
        RecoverTask recoverTask = new RecoverTask(new RecoverTask.Callback() { // from class: com.kvenjoy.kdraw.editor.FontEditorActivity.3
            @Override // com.kvenjoy.kdraw.editor.RecoverTask.Callback
            public void onPostExecute(List<com.kvenjoy.drawsoft.lib.font.a> list) {
                FontEditorActivity.this.waitingDialog.dismissAllowingStateLoss();
                FontEditorActivity.this.waitingDialog = null;
                Iterator<com.kvenjoy.drawsoft.lib.font.a> it = list.iterator();
                while (it.hasNext()) {
                    FontEditorActivity.this.gcodeFont.add(it.next());
                }
                FontEditorActivity.this.adapter.importItems(list);
                FontEditorActivity.this.adapter.filter(null);
                if (!list.isEmpty()) {
                    FontEditorActivity.this.modified = true;
                }
                FontEditorActivity fontEditorActivity = FontEditorActivity.this;
                Toast.makeText(fontEditorActivity, MessageFormat.format(fontEditorActivity.getString(R.string.recover_complete), Integer.valueOf(list.size())), 0).show();
            }

            @Override // com.kvenjoy.kdraw.editor.RecoverTask.Callback
            public void onProgressUpdate(float f) {
                FontEditorActivity.this.waitingDialog.setProgress(f, 1.0f);
            }
        }, this.gcodeFont.getVersion());
        WaitingDialog waitingDialog = new WaitingDialog(recoverTask);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "recover chars");
        recoverTask.execute(new Object[0]);
    }

    public void save() {
        SaveTask saveTask = new SaveTask(this.gcodeFont, new SaveTask.Callback() { // from class: com.kvenjoy.kdraw.editor.FontEditorActivity.2
            @Override // com.kvenjoy.kdraw.editor.SaveTask.Callback
            public void onPostExecute(boolean z5) {
                FontEditorActivity.this.waitingDialog.dismissAllowingStateLoss();
                FontEditorActivity.this.waitingDialog = null;
                if (!z5) {
                    Toast.makeText(FontEditorActivity.this, R.string.save_failed, 0).show();
                    return;
                }
                Utils.clearRecoverDir();
                FontEditorActivity.this.modified = false;
                FontEditorActivity.this.setResult(-1);
                FontEditorActivity.this.finish();
            }

            @Override // com.kvenjoy.kdraw.editor.SaveTask.Callback
            public void onProgressUpdate(float f) {
                FontEditorActivity.this.waitingDialog.setProgress(f, 1.0f);
            }
        });
        WaitingDialog waitingDialog = new WaitingDialog(saveTask, true);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "save font");
        com.kvenjoy.drawsoft.lib.font.a[] aVarArr = new com.kvenjoy.drawsoft.lib.font.a[this.adapter.getCount()];
        int count = this.adapter.getCount();
        for (int i5 = 0; i5 < count; i5++) {
            aVarArr[i5] = (com.kvenjoy.drawsoft.lib.font.a) this.adapter.getItem(i5);
        }
        saveTask.execute(aVarArr);
    }

    public void searchChars(String str) {
        this.adapter.filter(str);
    }

    public void setPaintScale(float f) {
        this.paintView.setScale(f);
    }

    public void setStokeWidth(int i5) {
        this.paintView.changeStokeWidth(i5);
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
            }
            this.adapter.notifyDataSetChanged();
            return;
        }
        float dimensionPixelSize = this.gcodeFont.fontSize / getResources().getDimensionPixelSize(R.dimen.font_paint_size);
        c.a.k0(gcodeFontPaths, dimensionPixelSize, dimensionPixelSize);
        this.currentItem.getClass();
        this.currentItem.a(gcodeFontPaths);
        Utils.saveCharToCache(this.currentItem);
        this.paintView.clear();
        this.adapter.notifyDataSetChanged();
        nextChar(true, this.nextCharsEmpty);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$load$4(Map map, boolean z5) {
        this.waitingDialog.dismissAllowingStateLoss();
        this.waitingDialog = null;
        this.adapter.clear();
        if (z5) {
            if (TextUtils.isEmpty(this.gcodeFont.getPassword())) {
                initFont(map);
                return;
            } else {
                showInputPasswordDialog(this.gcodeFont.getPassword(), map);
                return;
            }
        }
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.b(R.string.error_font_error);
        aVar.f201a.f170c = android.R.drawable.ic_dialog_alert;
        File file = new File(k2.b.f3558a.getGcodeFontsPath(), androidx.activity.b.m(new StringBuilder(), this.gcodeFont.fileName, ".back"));
        f fVar = new f(1, this, file);
        aVar.e(R.string.ok, fVar);
        if (file.exists()) {
            aVar.c(R.string.recover_from_file, fVar);
        }
        aVar.a().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        Intent intent = aVar.f118c;
        if (intent != null) {
            this.paintView.setFont(intent.getStringExtra("file"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$1(androidx.activity.result.a aVar) {
        String stringExtra;
        Intent intent = aVar.f118c;
        if (intent == null || (stringExtra = intent.getStringExtra("chars")) == null) {
            return;
        }
        importCustomChars(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$2(androidx.activity.result.a aVar) {
        Uri data;
        Intent intent = aVar.f118c;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        String[] strArr = {"_data"};
        Cursor cursorQuery = getContentResolver().query(data, strArr, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
            importBackground(cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0])));
            cursorQuery.close();
        }
    }

    private void showCustomDrawDialog() {
        h.a aVar = new h.a(this);
        aVar.f(R.string.draw_settings);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_custom_draw_panel, (ViewGroup) null);
        aVar.f201a.f184s = viewInflate;
        androidx.appcompat.app.h hVarA = aVar.a();
        final SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.sbScalePaint);
        final SeekBar seekBar2 = (SeekBar) viewInflate.findViewById(R.id.sbStokeWidth);
        seekBar.setProgress(this.preferences.getInt("scale_paint_view", 100));
        seekBar2.setProgress(this.preferences.getInt("paint_stoke_width", 10));
        hVarA.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.kvenjoy.kdraw.editor.i
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f2598a.lambda$showCustomDrawDialog$7(seekBar, seekBar2, dialogInterface);
            }
        });
        hVarA.show();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 2131296672) {
            save();
        } else if (itemId == 2131296673) {
            showSearchDialog();
        } else if (itemId == 2131296661) {
            FileBrowserDialog.open(this, this.backgroundFontResult, null, "ttf");
        } else if (itemId == 2131296665) {
            showCustomDrawDialog();
        } else if (itemId == 2131296671) {
            recoverCharFromCache();
        } else if (itemId == 2131296663) {
            this.addCharsResult.a(new Intent(this, (Class<?>) AddCharsDialog.class));
        } else if (itemId == 2131296670) {
            boolean z5 = !menuItem.isChecked();
            this.nextCharsEmpty = z5;
            menuItem.setChecked(z5);
            SharedPreferences.Editor editorEdit = this.preferences.edit();
            editorEdit.putBoolean("next_char_empty", this.nextCharsEmpty);
            editorEdit.apply();
        } else if (itemId == 2131296660) {
            selectBackground();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
