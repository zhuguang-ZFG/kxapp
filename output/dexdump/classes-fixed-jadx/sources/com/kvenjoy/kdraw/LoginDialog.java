package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.kvenjoy.drawsoft.lib.data.LoginData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoginDialog extends androidx.fragment.app.m {
    private Button btnLogin;
    private final Callback callback;
    private EditText etCode;
    private EditText etPassword;
    private EditText etUsername;
    private Handler handler;
    private View layoutVery;
    private int loginRequestId = -1;
    private String sigSession;
    private VeryImage veryImage;

    public interface Callback {
        void onLoginSuccess();
    }

    public LoginDialog(Callback callback) {
        this.callback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickLogin$1(JSONObject jSONObject) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = jSONObject;
        this.handler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$0(Message message) {
        if (isDetached()) {
            return false;
        }
        onLoginCallback((JSONObject) message.obj);
        return false;
    }

    private void onLoginSuccess() {
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
        this.callback.onLoginSuccess();
    }

    public void clickLogin(View view) {
        String strMd5Hex;
        String strTrim = this.etUsername.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim) || strTrim.length() > 12) {
            Toast.makeText(getContext(), R.string.check_username, 0).show();
            return;
        }
        String strTrim2 = this.etPassword.getText().toString().trim();
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        if (loginData.isRemPsw && loginData.password.equals(strTrim2)) {
            strMd5Hex = loginData.password;
        } else {
            if (TextUtils.isEmpty(strTrim2) || strTrim2.length() > 20) {
                Toast.makeText(getContext(), R.string.check_password, 0).show();
                return;
            }
            strMd5Hex = Utils.md5Hex(strTrim2);
        }
        String strTrim3 = this.etCode.getText().toString().trim();
        if (this.sigSession != null && TextUtils.isEmpty(strTrim3)) {
            Toast.makeText(getContext(), R.string.input_very_code, 0).show();
        } else {
            this.btnLogin.setText(R.string.waiting);
            this.loginRequestId = KDrawApp.getInst().getNetUtils().asyncLogin(strTrim, strMd5Hex, strTrim3, new w(1, this));
        }
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (this.loginRequestId != -1) {
            KDrawApp.getInst().getNetUtils().cancel(this.loginRequestId);
            this.loginRequestId = -1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_login_dialog, viewGroup, false);
        this.etUsername = (EditText) viewInflate.findViewById(R.id.etUsername);
        this.etPassword = (EditText) viewInflate.findViewById(R.id.etPassword);
        this.etCode = (EditText) viewInflate.findViewById(R.id.etCode);
        this.layoutVery = viewInflate.findViewById(R.id.layoutVery);
        this.veryImage = (VeryImage) viewInflate.findViewById(R.id.ivCode);
        Button button = (Button) viewInflate.findViewById(R.id.btnLogin);
        this.btnLogin = button;
        button.setOnClickListener(new z(0, this));
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        if (loginData.isRemUin) {
            this.etUsername.setText(loginData.uin);
        }
        if (loginData.isRemPsw) {
            this.etPassword.setText(loginData.password);
        }
        this.handler = new Handler(new Handler.Callback() { // from class: com.kvenjoy.kdraw.a0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f2548a.lambda$onCreateView$0(message);
            }
        });
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void onLoginCallback(JSONObject jSONObject) {
        int i5;
        String string;
        if (!isAdded()) {
            return;
        }
        this.loginRequestId = -1;
        this.btnLogin.setText(R.string.login);
        if (jSONObject != null) {
            if (jSONObject.has("error")) {
                int iOptInt = jSONObject.optInt("error");
                if (iOptInt == -1) {
                    i5 = R.string.username_or_password_error;
                } else if (iOptInt == -2) {
                    this.layoutVery.setVisibility(0);
                    this.veryImage.refresh();
                    this.sigSession = jSONObject.optString("sigSession");
                    i5 = R.string.input_very_code;
                } else if (iOptInt == -3) {
                    this.layoutVery.setVisibility(0);
                    this.veryImage.refresh();
                    string = getString(R.string.verycode_error);
                    this.sigSession = jSONObject.optString("sigSession");
                } else if (iOptInt == -4) {
                    i5 = R.string.login_error_double_login;
                } else if (iOptInt == -5) {
                    i5 = R.string.login_error_seal;
                } else if (jSONObject.has("errorMsg")) {
                    string = jSONObject.optString("errorMsg");
                } else {
                    string = androidx.activity.b.i("error:", iOptInt);
                }
            } else {
                onLoginSuccess();
                string = null;
            }
            if (string == null) {
                Toast.makeText(getContext(), string, 0).show();
                return;
            }
            return;
        }
        i5 = R.string.check_network;
        string = getString(i5);
        if (string == null) {
        }
    }
}
