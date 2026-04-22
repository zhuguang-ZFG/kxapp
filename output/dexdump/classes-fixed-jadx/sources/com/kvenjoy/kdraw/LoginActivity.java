package com.kvenjoy.kdraw;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.kvenjoy.drawsoft.lib.data.LoginData;
import com.kvenjoy.drawsoft.lib.data.Notice;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.data.MachineData;
import com.kvenjoy.kdraw.data.MachineType;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Properties;
import k4.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LoginActivity extends androidx.appcompat.app.i {
    private CheckBox cbAutoLogin;
    private CheckBox cbRemPassword;
    private CheckBox cbRemUsername;
    private EditText etCode;
    private EditText etPassword;
    private EditText etUsername;
    private View layoutVery;
    private androidx.activity.result.c<Intent> machineSettingsLauncher;
    private String sigSession;
    private Spinner spinnerMachine;
    private TextView tvNotice;
    private VeryImage veryImage;
    private WaitingDialog waitingDialog;

    static {
        StubApp.interface11(1235);
    }

    private void getNotice() {
        HashMap map = new HashMap();
        map.put("client", "mobile");
        map.put("act", "7");
        KDrawApp.getInst().getNetUtils().get("/kvenjoyweb/drawsoftdo", map, new w(0, this));
    }

    private void init() {
        getNotice();
        updateMachineList();
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        this.cbRemUsername.setChecked(loginData.isRemUin);
        this.cbRemPassword.setChecked(loginData.isRemPsw);
        if (loginData.isRemUin) {
            this.etUsername.setText(loginData.uin);
        }
        if (loginData.isRemPsw) {
            this.etPassword.setText(loginData.password);
        }
        this.cbAutoLogin.setChecked(loginData.autoLogin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clickLogin$6(int i5) {
        KDrawApp.getInst().getNetUtils().cancel(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getNotice$8(Object obj) {
        if (obj != null) {
            try {
                JSONArray jSONArray = new JSONArray((String) obj);
                Notice[] noticeArr = new Notice[jSONArray.length()];
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    noticeArr[i5] = new Notice(jSONObject.getString("content"), jSONObject.getString("color"), jSONObject.getBoolean("fixed"));
                }
                Storage.flashStore(noticeArr);
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNotice$9(Object obj) {
        runOnUiThread(new v(0, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            return;
        }
        this.cbRemPassword.setChecked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            this.cbRemUsername.setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(View view, boolean z5) {
        if (z5) {
            this.etPassword.setText(GcodePreprocessorUtils.EMPTY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            this.cbRemUsername.setChecked(true);
            this.cbRemPassword.setChecked(true);
        }
        this.cbRemUsername.setEnabled(!z5);
        this.cbRemPassword.setEnabled(true ^ z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(View view) {
        showNotice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(androidx.activity.result.a aVar) {
        updateMachineList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginCallback(JSONObject jSONObject) {
        runOnUiThread(new l(2, this, jSONObject));
    }

    private void onLoginSuccess() {
        MachineData machineData = (MachineData) this.spinnerMachine.getSelectedItem();
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        loginData.autoLogin = this.cbAutoLogin.isChecked();
        loginData.machineName = machineData.name;
        loginData.lastStartTime = KDrawApp.getInst().getNetUtils().getServerTime();
        Storage.flashStore(loginData);
        KDrawApp.getInst().initMachine(machineData);
        startActivity(new Intent(this, (Class<?>) HomeActivity.class));
        finish();
    }

    private void save(String str, String str2) {
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        loginData.isRemUin = this.cbRemUsername.isChecked();
        boolean zIsChecked = this.cbRemPassword.isChecked();
        loginData.isRemPsw = zIsChecked;
        if (loginData.isRemUin) {
            loginData.uin = str;
        } else {
            loginData.uin = null;
        }
        if (zIsChecked) {
            loginData.password = str2;
        } else {
            loginData.password = null;
        }
        loginData.autoLogin = this.cbAutoLogin.isChecked();
        Storage.flashStore(loginData);
    }

    private void showNotice() {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() { // from class: com.kvenjoy.kdraw.LoginActivity.1
            @Override // java.lang.Runnable
            public void run() {
                Notice notice;
                if (LoginActivity.this.isDestroyed()) {
                    return;
                }
                Notice[] noticeArr = (Notice[]) Storage.getStore(Notice[].class);
                if (noticeArr != null && noticeArr.length > 0) {
                    int length = noticeArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            notice = null;
                            break;
                        }
                        notice = noticeArr[i5];
                        if (notice.fixed) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (notice == null) {
                        notice = noticeArr[o2.d.f4101a.nextInt((noticeArr.length - 1) + 1)];
                    }
                    if (!TextUtils.isEmpty(notice.color)) {
                        LoginActivity.this.tvNotice.setTextColor(Color.parseColor(notice.color));
                    }
                    LoginActivity.this.tvNotice.setText(notice.content);
                    LoginActivity.this.tvNotice.setVisibility(0);
                }
                handler.postDelayed(this, 5000L);
            }
        }, 0L);
    }

    private void updateMachineList() {
        MachineData[] machineDataArr = (MachineData[]) Storage.getStore(MachineData[].class);
        int i5 = 0;
        if (machineDataArr == null || machineDataArr.length == 0) {
            machineDataArr = new MachineData[]{new MachineData(getString(R.string.default_board), MachineType.Grbl, true), new MachineData(getString(R.string.default_esp_board), MachineType.Esp32_Grbl, true)};
        }
        this.spinnerMachine.setAdapter((SpinnerAdapter) new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, machineDataArr));
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        if (loginData.machineName != null) {
            while (true) {
                if (i5 >= machineDataArr.length) {
                    i5 = -1;
                    break;
                } else if (machineDataArr[i5].name.equals(loginData.machineName)) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 != -1) {
                this.spinnerMachine.setSelection(i5);
            }
        }
    }

    public void clickLogin(View view) {
        String strMd5Hex;
        String strTrim = this.etUsername.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim) || strTrim.length() > 12) {
            Toast.makeText(this, R.string.check_username, 0).show();
            return;
        }
        String strTrim2 = this.etPassword.getText().toString().trim();
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        if (loginData.isRemPsw && loginData.password.equals(strTrim2)) {
            strMd5Hex = loginData.password;
        } else {
            if (TextUtils.isEmpty(strTrim2) || strTrim2.length() > 20) {
                Toast.makeText(this, R.string.check_password, 0).show();
                return;
            }
            strMd5Hex = Utils.md5Hex(strTrim2);
        }
        String strTrim3 = this.etCode.getText().toString().trim();
        if (this.sigSession != null && TextUtils.isEmpty(strTrim3)) {
            Toast.makeText(this, R.string.input_very_code, 0).show();
            return;
        }
        save(strTrim, strMd5Hex);
        final int iAsyncLogin = KDrawApp.getInst().getNetUtils().asyncLogin(strTrim, strMd5Hex, strTrim3, new u(this));
        WaitingDialog waitingDialog = new WaitingDialog(new WaitingDialog.OnCancelListener() { // from class: com.kvenjoy.kdraw.x
            @Override // com.kvenjoy.kdraw.WaitingDialog.OnCancelListener
            public final void onCancel() {
                LoginActivity.lambda$clickLogin$6(iAsyncLogin);
            }
        });
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getSupportFragmentManager(), "login");
    }

    public void clickNotLogin(View view) {
        onLoginSuccess();
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.veryImage.destroy();
    }

    @Override // androidx.fragment.app.n, android.app.Activity
    public void onResume() {
        super.onResume();
        LoginData loginData = (LoginData) Storage.getStore(LoginData.class);
        if (loginData != null && loginData.autoLogin && getIntent().getBooleanExtra("autoLogin", true)) {
            clickLogin(null);
        }
    }

    public class LoadMaintenanceTask extends AsyncTask<Object, Float, Properties> {
        private final Activity activity;

        public LoadMaintenanceTask(Activity activity) {
            this.activity = activity;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Properties properties) {
            if (properties == null) {
                return;
            }
            boolean z5 = Boolean.parseBoolean(properties.getProperty("enable", "false"));
            String property = properties.getProperty("service_url", null);
            if (z5 && property != null) {
                Constants.host = property;
            }
            if (z5 && property == null && !this.activity.isDestroyed()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.AlertDialogStyle);
                builder.setMessage(R.string.maintenance);
                builder.setPositiveButton(R.string.ok, new y(0));
                builder.create().show();
            }
        }

        @Override // android.os.AsyncTask
        public Properties doInBackground(Object[] objArr) {
            k4.a0 a0Var;
            try {
                k4.u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
                x.a aVar = new x.a();
                aVar.d(Constants.M_URL);
                k4.x xVarA = aVar.a();
                httpClient.getClass();
                k4.z zVarB = k4.w.d(httpClient, xVarA, false).b();
                if (zVarB.b() && (a0Var = zVarB.f3780h) != null) {
                    InputStream inputStreamByteStream = a0Var.byteStream();
                    Properties properties = new Properties();
                    properties.load(new InputStreamReader(inputStreamByteStream, StandardCharsets.UTF_8));
                    zVarB.close();
                    return properties;
                }
                return null;
            } catch (Exception e5) {
                e5.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$onLoginCallback$7(JSONObject jSONObject) {
        int i5;
        String string;
        if (this.waitingDialog.isAdded()) {
            this.waitingDialog.dismissAllowingStateLoss();
        }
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
                } else {
                    string = jSONObject.has("errorMsg") ? jSONObject.optString("errorMsg") : androidx.activity.b.i("error:", iOptInt);
                }
            } else {
                onLoginSuccess();
                string = null;
            }
            if (string == null) {
                Toast.makeText(this, string, 0).show();
                return;
            }
            return;
        }
        i5 = R.string.check_network;
        string = getString(i5);
        if (string == null) {
        }
    }

    public void clickSetMachine(View view) {
        this.machineSettingsLauncher.a(new Intent(this, (Class<?>) SetMachineActivity.class));
    }
}
