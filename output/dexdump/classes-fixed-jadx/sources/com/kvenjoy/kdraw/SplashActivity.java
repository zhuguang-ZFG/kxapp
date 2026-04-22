package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.data.SplashData;
import com.kvenjoy.kdraw.editor.FontEditorHomeActivity;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SplashActivity extends androidx.appcompat.app.i {
    public static final int REQUEST_PERMISSION_CODE = 2;
    private static final int SHOW_TIME = 2000;
    private androidx.activity.result.c<Intent> requestAlarmLauncher;
    private androidx.activity.result.c<Intent> requestFileLauncher;
    private androidx.activity.result.c<String[]> requestPermissionsLauncher;

    static {
        StubApp.interface11(1264);
    }

    private void checkPermissions() {
        ArrayList arrayList = new ArrayList();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28 && x.a.a(this, "android.permission.FOREGROUND_SERVICE") != 0) {
            arrayList.add("android.permission.FOREGROUND_SERVICE");
        }
        x.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE");
        if (x.a.a(this, "android.permission.INTERNET") != 0) {
            arrayList.add("android.permission.INTERNET");
        }
        if (x.a.a(this, "android.permission.BLUETOOTH") != 0) {
            arrayList.add("android.permission.BLUETOOTH");
        }
        if (x.a.a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (x.a.a(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        if (i5 >= 31) {
            if (x.a.a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                arrayList.add("android.permission.BLUETOOTH_CONNECT");
            }
            if (x.a.a(this, "android.permission.BLUETOOTH_SCAN") != 0) {
                arrayList.add("android.permission.BLUETOOTH_SCAN");
            }
        }
        if (i5 >= 33 && x.a.a(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (arrayList.isEmpty()) {
            init();
            return;
        }
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.b(R.string.permission_explain);
        aVar.f(R.string.tips);
        g0 g0Var = new g0(0, this, arrayList);
        aVar.e(R.string.ok, g0Var);
        aVar.d(R.string.exit, g0Var);
        aVar.a().show();
    }

    private void init() {
        if (isDestroyed()) {
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        int i6 = 0;
        if (i5 >= 30) {
            if (!Environment.isExternalStorageManager()) {
                Utils.showChooseDialog(this, R.string.all_file_permission, R.string.ok, R.string.exit, new c0(i6, this));
                return;
            }
        } else if (x.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            KDrawApp.getInst().exit();
            return;
        }
        if (i5 >= 31 && !AlarmTickManager.getInstance(this).am.canScheduleExactAlarms()) {
            Utils.showChooseDialog(this, R.string.alarm_permission, R.string.ok, R.string.exit, new d0(i6, this));
            return;
        }
        KDrawApp.getInst().init();
        KDrawApp.getInst().getNetUtils().loadToken();
        if (((SplashData) Storage.getStore(SplashData.class)).function == 0) {
            Utils.showChooseDialog(this, R.string.software_function, R.string.only_font_editor, R.string.sender_and_font_editor, new h(1, this));
        } else {
            launch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkPermissions$4(List list, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            this.requestPermissionsLauncher.a(strArr);
        } else {
            KDrawApp.getInst().exit();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$init$5(DialogInterface dialogInterface, int i5) {
        if (i5 != -1) {
            KDrawApp.getInst().exit();
            return;
        }
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(Uri.parse("package:" + getPackageName()));
        this.requestFileLauncher.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$init$6(DialogInterface dialogInterface, int i5) {
        if (i5 != -1) {
            KDrawApp.getInst().exit();
            return;
        }
        Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
        intent.setData(Uri.parse("package:" + getPackageName()));
        this.requestAlarmLauncher.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$7(DialogInterface dialogInterface, int i5) {
        ((SplashData) Storage.getStore(SplashData.class)).function = i5 == -1 ? 1 : 2;
        Storage.flashAll();
        launch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(androidx.activity.result.a aVar) {
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            init();
        } else {
            KDrawApp.getInst().exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(androidx.activity.result.a aVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (AlarmTickManager.getInstance(this).am.canScheduleExactAlarms()) {
                init();
            } else {
                KDrawApp.getInst().exit();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2() {
        if (Build.VERSION.SDK_INT >= 23) {
            checkPermissions();
        } else {
            init();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(Map map) {
        for (String str : map.keySet()) {
            boolean zEquals = Boolean.TRUE.equals(map.get(str));
            if (!str.equals("android.permission.POST_NOTIFICATIONS") || zEquals) {
                if (!zEquals) {
                    KDrawApp.getInst().exit();
                    return;
                }
            }
        }
        init();
    }

    private void launch() {
        Intent intent;
        SplashData splashData = (SplashData) Storage.getStore(SplashData.class);
        Locale.setDefault(new Locale(Constants.LANGUAGE[splashData.languageIndex]));
        int i5 = splashData.function;
        if (i5 != 1) {
            if (i5 == 2) {
                intent = (KDrawApp.getInst().getNetUtils() == null || !KDrawApp.getInst().getNetUtils().isLogin()) ? new Intent(this, (Class<?>) LoginActivity.class) : new Intent(this, (Class<?>) HomeActivity.class);
            }
            finish();
        }
        intent = new Intent(this, (Class<?>) FontEditorHomeActivity.class);
        startActivity(intent);
        finish();
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);
}
