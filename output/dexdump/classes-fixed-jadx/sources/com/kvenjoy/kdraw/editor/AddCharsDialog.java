package com.kvenjoy.kdraw.editor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Spinner;
import com.alibaba.sdk.android.oss.common.utils.IOUtils;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.stub.StubApp;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AddCharsDialog extends androidx.appcompat.app.i {
    public static final String KEY_CHARS = "chars";
    private EditText etContent;
    private String filePath;
    private androidx.activity.result.c<Intent> resultImport;
    private Spinner spinnerEncoding;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.editor.AddCharsDialog$1, reason: invalid class name */
    public class AnonymousClass1 implements AdapterView.OnItemSelectedListener {
        public AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            if (AddCharsDialog.this.filePath != null) {
                AddCharsDialog addCharsDialog = AddCharsDialog.this;
                addCharsDialog.importCustomCharsFromFile(addCharsDialog.filePath);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    static {
        StubApp.interface11(1341);
    }

    public void clickImport(View view) {
        FileBrowserDialog.open(this, this.resultImport, null, "txt");
    }

    public void clickOk(View view) {
        String string = this.etContent.getText().toString();
        Intent intent = new Intent();
        intent.putExtra("chars", string);
        setResult(-1, intent);
        finish();
    }

    public void importCustomCharsFromFile(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(IOUtils.readStreamAsString(new FileInputStream(str), (String) this.spinnerEncoding.getSelectedItem()));
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        this.etContent.setText(sb);
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        Intent intent;
        if (aVar.f117a == -1 && (intent = aVar.f118c) != null) {
            String stringExtra = intent.getStringExtra("file");
            this.filePath = stringExtra;
            importCustomCharsFromFile(stringExtra);
        }
    }
}
