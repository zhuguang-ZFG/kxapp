package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.core.content.FileProvider;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.font.UploadFontTask;
import com.kvenjoy.kdraw.font.UploadFontToCloudTask;
import java.io.File;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class LocalFontActionDialog extends androidx.appcompat.app.s {
    private final FontEditorHomeActivity activity;
    private final com.kvenjoy.drawsoft.lib.font.c gcodeFont;

    public LocalFontActionDialog(FontEditorHomeActivity fontEditorHomeActivity, com.kvenjoy.drawsoft.lib.font.c cVar) {
        super(fontEditorHomeActivity);
        this.activity = fontEditorHomeActivity;
        this.gcodeFont = cVar;
        setContentView(R.layout.layout_font_action);
        setTitle(cVar.name);
        final int i5 = 0;
        findViewById(R.id.btnCloud).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                Object obj = this;
                switch (i6) {
                    case 0:
                        ((LocalFontActionDialog) obj).lambda$new$0(view);
                        break;
                    case 1:
                        ((LocalFontActionDialog) obj).lambda$new$3(view);
                        break;
                    default:
                        ((FontEditorHomeActivity) obj).lambda$onCreate$4(view);
                        break;
                }
            }
        });
        findViewById(R.id.btnShare).setOnClickListener(new s(i5, this));
        findViewById(R.id.btnDelete).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                Object obj = this;
                switch (i6) {
                    case 0:
                        ((LocalFontActionDialog) obj).lambda$new$2(view);
                        break;
                    default:
                        ((AddCharsDialog) obj).clickOk(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        findViewById(R.id.btnSend).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                Object obj = this;
                switch (i62) {
                    case 0:
                        ((LocalFontActionDialog) obj).lambda$new$0(view);
                        break;
                    case 1:
                        ((LocalFontActionDialog) obj).lambda$new$3(view);
                        break;
                    default:
                        ((FontEditorHomeActivity) obj).lambda$onCreate$4(view);
                        break;
                }
            }
        });
    }

    private void backToCloud() {
        UploadFontToCloudTask uploadFontToCloudTask = new UploadFontToCloudTask(this.gcodeFont, new UploadFontToCloudTask.Listener() { // from class: com.kvenjoy.kdraw.editor.LocalFontActionDialog.1
            @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
            public void canceled() {
                LocalFontActionDialog.this.activity.hideWaitingDialog();
            }

            @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
            public void end(boolean z5) {
                LocalFontActionDialog.this.activity.hideWaitingDialog();
            }
        });
        this.activity.showWaitingDialog(uploadFontToCloudTask, "upload_cloud_font");
        uploadFontToCloudTask.execute(new Object[0]);
        dismiss();
    }

    private void deleteFromDisk() {
        Utils.showChooseDialog(getContext(), R.string.delete_reconfirm, new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                this.f2625a.lambda$deleteFromDisk$4(dialogInterface, i5);
            }
        });
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteFromDisk$4(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            this.activity.deleteFromDisk(this.gcodeFont);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        backToCloud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        shareFont();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(View view) {
        deleteFromDisk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(View view) {
        send();
    }

    private void shareFont() {
        UploadFontTask uploadFontTask = new UploadFontTask(this.gcodeFont, new UploadFontTask.Listener() { // from class: com.kvenjoy.kdraw.editor.LocalFontActionDialog.2
            @Override // com.kvenjoy.kdraw.font.UploadFontTask.Listener
            public void canceled() {
                LocalFontActionDialog.this.activity.hideWaitingDialog();
            }

            @Override // com.kvenjoy.kdraw.font.UploadFontTask.Listener
            public void end(String str) {
                LocalFontActionDialog.this.activity.hideWaitingDialog();
            }
        });
        this.activity.showWaitingDialog(uploadFontTask, "upload_font");
        uploadFontTask.execute(new Object[0][]);
        dismiss();
    }

    private void send() {
        File fontFile = k2.b.f3558a.getFontFile(this.gcodeFont);
        if (fontFile != null && fontFile.exists()) {
            Intent intent = new Intent("android.intent.action.SEND");
            if (Build.VERSION.SDK_INT >= 24) {
                intent.putExtra("android.intent.extra.STREAM", FileProvider.a(this.activity, "com.kvenjoy.kdraw.fileprovider").b(fontFile));
                intent.addFlags(1);
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(fontFile));
            }
            intent.setType("*/*");
            intent.setFlags(268435456);
            intent.addFlags(1);
            FontEditorHomeActivity fontEditorHomeActivity = this.activity;
            fontEditorHomeActivity.startActivity(Intent.createChooser(intent, fontEditorHomeActivity.getString(R.string.send_to)));
        }
        dismiss();
    }
}
