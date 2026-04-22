package com.kvenjoy.kdraw.editor;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.Settings;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CloudSettingsDialog extends androidx.appcompat.app.s {
    private final Button btnRegister;
    private final EditText etPassword;
    private final EditText etUsername;
    private final OnSetListener listener;
    private final Settings settings;

    public interface OnSetListener {
        void onSet();
    }

    public CloudSettingsDialog(Context context, final OnSetListener onSetListener) {
        super(context);
        Settings inst = Settings.getInst();
        this.settings = inst;
        setOwnerActivity((Activity) context);
        setContentView(R.layout.layout_cloud_settings);
        setTitle(R.string.cloud);
        this.listener = onSetListener;
        EditText editText = (EditText) findViewById(R.id.etUsername);
        this.etUsername = editText;
        EditText editText2 = (EditText) findViewById(R.id.etPassword);
        this.etPassword = editText2;
        if (!TextUtils.isEmpty(inst.cloudUsername)) {
            editText.setText(inst.cloudUsername);
        }
        if (!TextUtils.isEmpty(inst.cloudUsername)) {
            editText2.setText(inst.cloudPassword);
        }
        findViewById(R.id.btnOk).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.editor.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f2586a.lambda$new$0(onSetListener, view);
            }
        });
        Button button = (Button) findViewById(R.id.btnRegister);
        this.btnRegister = button;
        button.setOnClickListener(new s(2, this));
    }

    private boolean check(String str, String str2) {
        Context context;
        int i5;
        if (TextUtils.isEmpty(str)) {
            context = getContext();
            i5 = R.string.check_username;
        } else {
            if (!TextUtils.isEmpty(str2)) {
                return true;
            }
            context = getContext();
            i5 = R.string.check_password;
        }
        Toast.makeText(context, i5, 0).show();
        return false;
    }

    private void doRegister() {
        String string = this.etUsername.getText().toString();
        String string2 = this.etPassword.getText().toString();
        if (check(string, string2)) {
            this.btnRegister.setEnabled(false);
            HashMap map = new HashMap();
            map.put("username", string);
            map.put("password", string2);
            map.put("act", "5");
            map.put("client", "mobile");
            map.put("v", Integer.valueOf(Utils.getVersionCode(getContext())));
            KDrawApp.getInst().getNetUtils().get("/kvenjoyweb/drawsoftdo", map, new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doRegister$2(Object obj) {
        Toast toastMakeText;
        this.btnRegister.setEnabled(true);
        if (obj != null) {
            try {
                JSONObject jSONObject = new JSONObject((String) obj);
                if (!jSONObject.has("error")) {
                    save();
                    this.settings.cloudOssuid = jSONObject.optString("ossid");
                    this.settings.store();
                    Toast.makeText(getContext(), R.string.register_success, 0).show();
                    dismiss();
                    OnSetListener onSetListener = this.listener;
                    if (onSetListener != null) {
                        onSetListener.onSet();
                        return;
                    }
                    return;
                }
                toastMakeText = Toast.makeText(getContext(), jSONObject.optString("error"), 0);
            } catch (JSONException e5) {
                e5.printStackTrace();
                Toast.makeText(getContext(), R.string.check_network, 0).show();
                return;
            }
        } else {
            toastMakeText = Toast.makeText(getContext(), R.string.check_network, 0);
        }
        toastMakeText.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doRegister$3(Object obj) {
        getOwnerActivity().runOnUiThread(new a(0, this, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(OnSetListener onSetListener, View view) {
        save();
        dismiss();
        if (onSetListener != null) {
            onSetListener.onSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        doRegister();
    }

    private void save() {
        Settings settings = this.settings;
        String str = settings.cloudUsername;
        settings.cloudUsername = this.etUsername.getText().toString().trim();
        this.settings.cloudPassword = this.etPassword.getText().toString().trim();
        if (!this.settings.cloudUsername.equals(str)) {
            this.settings.cloudOssuid = null;
        }
        this.settings.store();
    }

    @Override // androidx.appcompat.app.s, android.app.Dialog
    public void onStop() {
        super.onStop();
        save();
    }
}
