package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.h;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.SplashActivity;
import com.kvenjoy.kdraw.SubmitActivity;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.data.SplashData;
import com.kvenjoy.kdraw.editor.CloudSettingsDialog;
import com.kvenjoy.kdraw.font.DownloadFontTask;
import com.kvenjoy.kdraw.font.FontAdapter;
import com.kvenjoy.kdraw.font.FontLocation;
import com.kvenjoy.kdraw.font.LoadFontTask;
import com.kvenjoy.kdraw.net.BosUtils;
import com.stub.StubApp;
import java.text.MessageFormat;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FontEditorHomeActivity extends androidx.appcompat.app.i {
    private FloatingActionButton btnAdd;
    private FontAdapter fontAdapter;
    private androidx.activity.result.c<Intent> fontEditResultLauncher;
    private WaitingDialog waitingDialog;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.editor.FontEditorHomeActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ Spinner val$spinnerLocation;

        public AnonymousClass1(Spinner spinner) {
            this.val$spinnerLocation = spinner;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            FontEditorHomeActivity.this.lambda$loadFont$7((FontLocation) this.val$spinnerLocation.getSelectedItem());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    static {
        StubApp.interface11(1356);
    }

    private void delFormCloud(com.kvenjoy.drawsoft.lib.font.c cVar) {
        Utils.showChooseDialog(this, R.string.delete_reconfirm, new p(this, cVar, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$delFormCloud$10(com.kvenjoy.drawsoft.lib.font.c cVar, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(this);
            if (oSSClientBuildClientWithoutExp != null) {
                try {
                    oSSClientBuildClientWithoutExp.deleteObject(new DeleteObjectRequest(Constants.BLUCK_NAME, cVar.fileName));
                    this.fontAdapter.remove(cVar);
                    Toast.makeText(this, R.string.delete_success, 0).show();
                    return;
                } catch (ClientException | ServiceException unused) {
                }
            }
            Toast.makeText(this, R.string.delete_fail, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$8(Object obj, FontLocation fontLocation) {
        if (obj != null) {
            Toast.makeText(this, (String) obj, 0).show();
        } else {
            lambda$loadFont$7(fontLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$9(final FontLocation fontLocation, final Object obj) {
        runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.editor.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f2607a.lambda$loadFont$8(obj, fontLocation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(AdapterView adapterView, View view, int i5, long j5) {
        com.kvenjoy.drawsoft.lib.font.c cVar = (com.kvenjoy.drawsoft.lib.font.c) this.fontAdapter.getItem(i5);
        if (this.fontAdapter.getLocation() == FontLocation.Local) {
            editFont(cVar);
        } else {
            showCloudFontMenu(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$2(AdapterView adapterView, View view, int i5, long j5) {
        com.kvenjoy.drawsoft.lib.font.c cVar = (com.kvenjoy.drawsoft.lib.font.c) this.fontAdapter.getItem(i5);
        if (this.fontAdapter.getLocation() == FontLocation.Local) {
            new LocalFontActionDialog(this, cVar).show();
            return true;
        }
        showCloudFontMenu(cVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(View view) {
        new NewFontDialog(this, new b(this)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCloudFontMenu$6(com.kvenjoy.drawsoft.lib.font.c cVar, DialogInterface dialogInterface, int i5) {
        if (i5 != -1) {
            delFormCloud(cVar);
            return;
        }
        DownloadFontTask downloadFontTask = new DownloadFontTask(cVar, new DownloadFontTask.Listener() { // from class: com.kvenjoy.kdraw.editor.FontEditorHomeActivity.2
            @Override // com.kvenjoy.kdraw.font.DownloadFontTask.Listener
            public void canceled() {
                FontEditorHomeActivity.this.hideWaitingDialog();
            }

            @Override // com.kvenjoy.kdraw.font.DownloadFontTask.Listener
            public void end(boolean z5) {
                FontEditorHomeActivity.this.hideWaitingDialog();
            }
        });
        showWaitingDialog(downloadFontTask, "download font");
        downloadFontTask.execute(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadFont, reason: merged with bridge method [inline-methods] */
    public void lambda$loadFont$7(FontLocation fontLocation) {
        this.fontAdapter.setLocation(fontLocation);
        if (fontLocation != FontLocation.Local) {
            this.btnAdd.h();
        } else {
            this.btnAdd.o();
        }
        Settings inst = Settings.getInst();
        int i5 = 0;
        if (fontLocation == FontLocation.Cloud) {
            if (TextUtils.isEmpty(inst.cloudUsername)) {
                showCloudSettingsDialog(new s2.c(this, fontLocation));
                return;
            } else if (TextUtils.isEmpty(inst.cloudOssuid)) {
                KDrawApp.getInst().getNetUtils().getCloudId(new q(this, fontLocation, i5));
                return;
            }
        }
        LoadFontTask loadFontTask = new LoadFontTask(fontLocation, new LoadFontTask.Listener() { // from class: com.kvenjoy.kdraw.editor.FontEditorHomeActivity.3
            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void cancelled() {
                FontEditorHomeActivity.this.hideWaitingDialog();
            }

            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void end(List<com.kvenjoy.drawsoft.lib.font.c> list, int i6) {
                FontEditorHomeActivity.this.hideWaitingDialog();
                if (list != null) {
                    FontEditorHomeActivity.this.fontAdapter.addItems(list);
                    FontEditorHomeActivity.this.fontAdapter.sort();
                }
            }

            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void progress(float f) {
                FontEditorHomeActivity.this.waitingDialog.setProgress(f, 1.0f);
            }
        });
        showWaitingDialog(loadFontTask, "load_font");
        loadFontTask.execute(new Object[0]);
    }

    private void showChooseFunc() {
        SplashData splashData = (SplashData) Storage.getStore(SplashData.class);
        splashData.function = 0;
        Storage.flashStore(splashData);
        finish();
        startActivity(new Intent(this, (Class<?>) SplashActivity.class));
    }

    private void showCloudFontMenu(com.kvenjoy.drawsoft.lib.font.c cVar) {
        Utils.showChooseDialog(this, cVar.name, R.string.download, R.string.delete, new p(this, cVar, 1));
    }

    private void showCloudSettingsDialog(CloudSettingsDialog.OnSetListener onSetListener) {
        new CloudSettingsDialog(this, onSetListener).show();
    }

    public void deleteFromDisk(com.kvenjoy.drawsoft.lib.font.c cVar) {
        if (this.fontAdapter.deleteFormDisk(cVar)) {
            return;
        }
        com.kvenjoy.drawsoft.lib.font.d.a();
        Toast.makeText(this, R.string.delete_fail, 0).show();
    }

    public void hideWaitingDialog() {
        WaitingDialog waitingDialog = this.waitingDialog;
        if (waitingDialog != null) {
            waitingDialog.dismissAllowingStateLoss();
            this.waitingDialog = null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.font_editor_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 2131296658) {
            showCloudSettingsDialog(null);
            return true;
        }
        if (menuItem.getItemId() == 2131296659) {
            showAboutDialog();
            return true;
        }
        if (menuItem.getItemId() == 2131296667) {
            showChooseFunc();
            return true;
        }
        if (menuItem.getItemId() != 2131296675) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) SubmitActivity.class));
        return true;
    }

    public void showWaitingDialog(AsyncTask<?, ?, ?> asyncTask, String str) {
        WaitingDialog waitingDialog = new WaitingDialog(asyncTask);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), str);
    }

    private void editFont(com.kvenjoy.drawsoft.lib.font.c cVar) {
        Intent intent = new Intent(this, (Class<?>) FontEditorActivity.class);
        intent.putExtra("font", cVar.fileName);
        this.fontEditResultLauncher.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        if (aVar.f117a == -1) {
            this.fontAdapter.clear();
            lambda$loadFont$7(FontLocation.Local);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$3(com.kvenjoy.drawsoft.lib.font.c cVar) {
        Intent intent = new Intent(this, (Class<?>) FontEditorActivity.class);
        intent.putExtra("font", cVar.fileName);
        this.fontEditResultLauncher.a(intent);
    }

    private void showAboutDialog() {
        o oVar = new o(0);
        View viewInflate = View.inflate(this, R.layout.layout_about, null);
        ((TextView) viewInflate.findViewById(R.id.tvVersion)).setText(MessageFormat.format(getString(R.string.version), Utils.getVersionName(this)));
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.f(R.string.about);
        aVar.f201a.f184s = viewInflate;
        aVar.e(R.string.ok, oVar);
        aVar.a().show();
    }
}
