package com.kvenjoy.kdraw;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.kvenjoy.kdraw.net.NetUtils;
import com.stub.StubApp;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SubmitActivity extends androidx.appcompat.app.i {
    private Button btnClose;
    private Button btnSubmit;
    private EditText etContent;
    private EditText etEmail;

    static {
        StubApp.interface11(1265);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickClose(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickSubmit(View view) {
        final SharedPreferences preferences = getPreferences(0);
        final NetUtils netUtils = KDrawApp.getInst().getNetUtils();
        if (netUtils.getServerTime() - preferences.getLong("last_submit_time", 0L) < 600000) {
            Toast.makeText(this, R.string.try_again_later, 0).show();
            return;
        }
        String strTrim = this.etContent.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            Toast.makeText(this, R.string.input_content, 0).show();
            return;
        }
        try {
            netUtils.submitBug(strTrim, this.etEmail.getText().toString().trim(), null, null, new NetUtils.DataCallback() { // from class: com.kvenjoy.kdraw.h0
                @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
                public final void httpCallback(Object obj) {
                    this.f2688c.lambda$clickSubmit$1(preferences, netUtils, obj);
                }
            });
        } catch (IOException | JSONException e5) {
            e5.printStackTrace();
        }
        this.btnSubmit.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickSubmit$0(boolean z5, SharedPreferences sharedPreferences, NetUtils netUtils) {
        Toast.makeText(this, z5 ? R.string.submit_success : R.string.submit_error, 0).show();
        if (!z5) {
            this.btnSubmit.setEnabled(true);
        } else {
            sharedPreferences.edit().putLong("last_submit_time", netUtils.getServerTime()).apply();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickSubmit$1(final SharedPreferences sharedPreferences, final NetUtils netUtils, Object obj) {
        final boolean z5 = obj != null && ((Boolean) obj).booleanValue();
        runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f2694a.lambda$clickSubmit$0(z5, sharedPreferences, netUtils);
            }
        });
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);
}
