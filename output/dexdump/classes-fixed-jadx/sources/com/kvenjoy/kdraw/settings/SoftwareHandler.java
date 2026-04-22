package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.LoginActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.editor.CloudSettingsDialog;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.net.NetUtils;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SoftwareHandler extends BasicSetHandler {
    private final CheckBox cbAutoZero;
    private final CheckBox cbDoneSound;
    private final CheckBox cbKeepScreenOn;
    private final CheckBox cbNoGoZero;
    private final CheckBox cbSingleStep;
    private final Settings settings;
    private WaitingDialog waitingDialog;

    public SoftwareHandler(final Context context, View view, Machine machine, final HomeActivity homeActivity) {
        super(context, view, machine);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.cbSingleStep);
        this.cbSingleStep = checkBox;
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.cbAutoZero);
        this.cbAutoZero = checkBox2;
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.cbNoGoZero);
        this.cbNoGoZero = checkBox3;
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.cbDoneSound);
        this.cbDoneSound = checkBox4;
        CheckBox checkBox5 = (CheckBox) view.findViewById(R.id.cbKeepScreenOn);
        this.cbKeepScreenOn = checkBox5;
        Settings inst = Settings.getInst();
        this.settings = inst;
        checkBox.setChecked(inst.singleStep);
        checkBox2.setChecked(inst.autoSetZero);
        checkBox3.setChecked(inst.notAutoReturn);
        checkBox4.setChecked(inst.doneSound);
        checkBox5.setChecked(inst.keepScreenOn);
        view.findViewById(R.id.btnDeleteStorage).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.settings.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f2787a.lambda$new$1(context, view2);
            }
        });
        view.findViewById(R.id.btnLogout).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.settings.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f2789a.lambda$new$5(homeActivity, context, view2);
            }
        });
        view.findViewById(R.id.btnCloud).setOnClickListener(new a(2, homeActivity));
    }

    private void clearCache(Context context) throws IOException {
        a5.c.f(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            File externalCacheDir = context.getExternalCacheDir();
            Objects.requireNonNull(externalCacheDir);
            a5.c.f(externalCacheDir);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Context context, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            try {
                clearData();
                clearCache(context);
            } catch (IOException e5) {
                e5.printStackTrace();
                Toast.makeText(context, R.string.delete_fail, 0).show();
            }
            KDrawApp.getInst().exit(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Context context, View view) {
        Utils.showChooseDialog(context, R.string.clear_data_alert, new s2.f(2, this, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(JSONObject jSONObject, HomeActivity homeActivity, Context context) {
        this.waitingDialog.dismissAllowingStateLoss();
        if (jSONObject == null || !jSONObject.has("success")) {
            return;
        }
        if (!jSONObject.optBoolean("success")) {
            Toast.makeText(context, R.string.logout_failed, 0).show();
            return;
        }
        KDrawApp.getInst().getNetUtils().lostLogin();
        homeActivity.finish();
        Intent intent = new Intent(context, (Class<?>) LoginActivity.class);
        intent.putExtra("autoLogin", false);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(final HomeActivity homeActivity, final Context context, final JSONObject jSONObject) {
        homeActivity.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.settings.g
            @Override // java.lang.Runnable
            public final void run() {
                this.lambda$new$2(jSONObject, homeActivity, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$4(int i5) {
        KDrawApp.getInst().getNetUtils().cancel(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(HomeActivity homeActivity, Context context, View view) {
        final int iLogout = KDrawApp.getInst().getNetUtils().logout(new com.kvenjoy.kdraw.net.a(this, homeActivity, context, 1));
        WaitingDialog waitingDialog = new WaitingDialog(new WaitingDialog.OnCancelListener() { // from class: com.kvenjoy.kdraw.settings.f
            @Override // com.kvenjoy.kdraw.WaitingDialog.OnCancelListener
            public final void onCancel() {
                SoftwareHandler.lambda$new$4(iLogout);
            }
        });
        this.waitingDialog = waitingDialog;
        waitingDialog.show(homeActivity.getSupportFragmentManager(), "login");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$6(HomeActivity homeActivity, View view) {
        new CloudSettingsDialog(homeActivity, null).show();
    }

    @Override // com.kvenjoy.kdraw.settings.BasicSetHandler
    public void destroy() {
        Settings settings = this.settings;
        boolean z5 = settings.singleStep;
        settings.singleStep = this.cbSingleStep.isChecked();
        this.settings.autoSetZero = this.cbAutoZero.isChecked();
        this.settings.notAutoReturn = this.cbNoGoZero.isChecked();
        this.settings.doneSound = this.cbDoneSound.isChecked();
        this.settings.keepScreenOn = this.cbKeepScreenOn.isChecked();
        if (this.settings.keepScreenOn) {
            KDrawApp.getInst().startKeepScreenOn();
        } else {
            KDrawApp.getInst().stopKeepScreenOn();
        }
        if (z5 != this.settings.singleStep) {
            Toast.makeText(this.context, R.string.need_restart_app, 0).show();
        }
        super.destroy();
    }

    private void clearData() throws IOException {
        File file = new File(k2.b.f3558a.getAppPath());
        if (file.exists()) {
            File gcodeFontsPath = k2.b.f3558a.getGcodeFontsPath();
            File settingsDirectory = k2.b.f3558a.getSettingsDirectory();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.equals(gcodeFontsPath)) {
                    if (file2.equals(settingsDirectory)) {
                        File[] fileArrListFiles2 = file2.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file3 : fileArrListFiles2) {
                                if (!file3.getName().equals(NetUtils.SAVE_FILE_NAME) && !file3.getName().equals("LoginData.json")) {
                                    a5.c.f(file3);
                                }
                            }
                        }
                    } else {
                        a5.c.f(file2);
                    }
                }
            }
        }
    }
}
