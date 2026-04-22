package com.kvenjoy.kdraw;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.OSSObjectSummary;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.data.MachineType;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.data.SplashData;
import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.events.MainEvent;
import com.kvenjoy.kdraw.font.FontFragment;
import com.kvenjoy.kdraw.gcode.sender.CommandsSender;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.machine.WifiSettingsActivity;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.net.BosUtils;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.settings.SettingsFragment;
import com.stub.StubApp;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class HomeActivity extends androidx.appcompat.app.i implements ServiceConnection {
    private String backTag;
    private CoreService.CoreServiceBinder binder;
    private BasicFragment currentFragment;
    private boolean isBindService;
    private BottomNavigationView navigationView;
    private androidx.activity.result.c<Intent> resultLauncher;
    private boolean stateEnable;
    private WaitingDialog waitingDialog;
    private final c4.b eventDispatcher = new c4.b();
    private final List<WaitConnectedListener> waitConnectedListeners = new ArrayList();

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.HomeActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$1(ServiceException serviceException, ClientException clientException) {
            HomeActivity.this.waitingDialog.dismiss();
            String message = serviceException != null ? serviceException.getMessage() : "error";
            if (clientException != null) {
                message = clientException.getMessage();
            }
            Toast.makeText(HomeActivity.this, message, 0).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(ListObjectsResult listObjectsResult) {
            HomeActivity.this.waitingDialog.dismiss();
            HomeActivity.this.showConfigDialog(listObjectsResult.getObjectSummaries());
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public void onFailure(ListObjectsRequest listObjectsRequest, final ClientException clientException, final ServiceException serviceException) {
            HomeActivity.this.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2716a.lambda$onFailure$1(serviceException, clientException);
                }
            });
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public void onSuccess(ListObjectsRequest listObjectsRequest, ListObjectsResult listObjectsResult) {
            HomeActivity.this.runOnUiThread(new l(0, this, listObjectsResult));
        }
    }

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.HomeActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements OSSCompletedCallback<GetObjectRequest, GetObjectResult> {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$1(ServiceException serviceException, ClientException clientException) {
            HomeActivity.this.waitingDialog.dismiss();
            String message = serviceException != null ? serviceException.getMessage() : "error";
            if (clientException != null) {
                message = clientException.getMessage();
            }
            Toast.makeText(HomeActivity.this, message, 0).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(GetObjectResult getObjectResult) {
            HomeActivity.this.waitingDialog.dismiss();
            Properties properties = new Properties();
            try {
                properties.load(getObjectResult.getObjectContent());
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            HomeActivity.this.getMachine().getMachineSettings().applyProperties(properties);
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public void onFailure(GetObjectRequest getObjectRequest, final ClientException clientException, final ServiceException serviceException) {
            HomeActivity.this.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2748a.lambda$onFailure$1(serviceException, clientException);
                }
            });
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public void onSuccess(GetObjectRequest getObjectRequest, GetObjectResult getObjectResult) {
            HomeActivity.this.runOnUiThread(new l(1, this, getObjectResult));
        }
    }

    public interface WaitConnectedListener {
        void onConnected(HomeActivity homeActivity);
    }

    static {
        StubApp.interface11(1231);
    }

    private void exportFonts() {
        SharedPreferences preferences = getPreferences(0);
        File gcodeFontsPath = k2.b.f3558a.getGcodeFontsPath();
        if (gcodeFontsPath == null) {
            return;
        }
        String[] list = gcodeFontsPath.list();
        if ((list == null || list.length == 0) && !preferences.getBoolean("export_fonts", false)) {
            preferences.edit().putBoolean("export_fonts", true).apply();
            try {
                String[] list2 = KDrawApp.getContext().getAssets().list("fonts");
                if (list2 == null) {
                    return;
                }
                for (String str : list2) {
                    a5.e.b(KDrawApp.getContext().getAssets().open("fonts/" + str), new FileOutputStream(new File(gcodeFontsPath, str)));
                }
                Settings.getInst().addSelectedFont(list2[0]);
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkErrorLog$6(boolean z5) {
        Toast.makeText(this, z5 ? R.string.submit_success : R.string.submit_error, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkErrorLog$7(Object obj) {
        final boolean z5 = obj != null && ((Boolean) obj).booleanValue();
        runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f2709a.lambda$checkErrorLog$6(z5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkErrorLog$8(EditText editText, File file, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            try {
                KDrawApp.getInst().getNetUtils().submitBug("闪退bug", editText.getText().toString(), file, null, new f(this));
            } catch (Exception e5) {
                e5.printStackTrace();
                return;
            }
        }
        a5.c.e(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$5(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            finish();
            return;
        }
        if (i5 == -2) {
            finish();
            Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
            intent.putExtra("autoLogin", false);
            startActivity(intent);
            return;
        }
        if (i5 == -3) {
            finish();
            this.currentFragment.onDestroy();
            if (this.isBindService) {
                unbindService(this);
            }
            KDrawApp.getInst().exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0(MenuItem menuItem) {
        BasicFragment settingsFragment;
        int itemId = menuItem.getItemId();
        if (itemId == 2131296669) {
            settingsFragment = new MachineFragment();
        } else if (itemId == 2131296679) {
            settingsFragment = new ToolsFragment();
        } else if (itemId == 2131296664) {
            settingsFragment = new DrawFragment();
        } else {
            if (itemId != 2131296666) {
                if (itemId == 2131296674) {
                    settingsFragment = new SettingsFragment();
                }
                this.backTag = null;
                return true;
            }
            settingsFragment = FontFragment.newInstance(this.backTag);
        }
        setContent(settingsFragment);
        this.backTag = null;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$1(androidx.activity.result.a aVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChooseLanguage$2(SplashData splashData, DialogInterface dialogInterface, int i5) {
        setLocal(Constants.LANGUAGE[i5]);
        splashData.languageIndex = i5;
        Storage.flashStore(splashData);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfigDialog$3(List list, DialogInterface dialogInterface, int i5) {
        String key = ((OSSObjectSummary) list.get(i5)).getKey();
        OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(this);
        int i6 = 0;
        if (oSSClientBuildClientWithoutExp == null) {
            Toast.makeText(this, R.string.check_network, 0).show();
            return;
        }
        OSSAsyncTask<GetObjectResult> oSSAsyncTaskAsyncGetObject = oSSClientBuildClientWithoutExp.asyncGetObject(new GetObjectRequest(Constants.BLUCK_NAME, key), new AnonymousClass2());
        Objects.requireNonNull(oSSAsyncTaskAsyncGetObject);
        WaitingDialog waitingDialog = new WaitingDialog(new j(oSSAsyncTaskAsyncGetObject, i6));
        this.waitingDialog = waitingDialog;
        waitingDialog.showAllowingStateLoss(getSupportFragmentManager(), "load config");
    }

    private void loadConfig() {
        OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(this);
        if (oSSClientBuildClientWithoutExp == null) {
            Toast.makeText(this, R.string.check_network, 0).show();
            return;
        }
        ListObjectsRequest listObjectsRequest = new ListObjectsRequest(Constants.BLUCK_NAME);
        listObjectsRequest.setPrefix("mobile_config/配置");
        OSSAsyncTask<ListObjectsResult> oSSAsyncTaskAsyncListObjects = oSSClientBuildClientWithoutExp.asyncListObjects(listObjectsRequest, new AnonymousClass1());
        Objects.requireNonNull(oSSAsyncTaskAsyncListObjects);
        WaitingDialog waitingDialog = new WaitingDialog(new j(oSSAsyncTaskAsyncListObjects, 1));
        this.waitingDialog = waitingDialog;
        waitingDialog.showAllowingStateLoss(getSupportFragmentManager(), "config list");
    }

    private void setLocal(String str) {
        Locale locale = new Locale(str);
        Locale.setDefault(locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
        Toast.makeText(this, R.string.need_restart_app, 1).show();
    }

    public void checkService() {
        if (KDrawApp.getInst().getMachineConfig() == null) {
            finish();
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        } else {
            Intent intent = new Intent(this, (Class<?>) CoreService.class);
            intent.putExtra(PictureFragment.KEY_TYPE, KDrawApp.getInst().getMachineConfig().type.name());
            this.isBindService = bindService(intent, this, 8);
        }
    }

    public CoreService.CoreServiceBinder getBinder() {
        return this.binder;
    }

    public c4.b getEventDispatcher() {
        return this.eventDispatcher;
    }

    public Machine getMachine() {
        CoreService.CoreServiceBinder coreServiceBinder = this.binder;
        if (coreServiceBinder != null) {
            return coreServiceBinder.getMachine();
        }
        return null;
    }

    public CommandsSender getSender() {
        CoreService.CoreServiceBinder coreServiceBinder = this.binder;
        if (coreServiceBinder != null) {
            return coreServiceBinder.getSender();
        }
        return null;
    }

    public boolean isStateEnable() {
        return this.stateEnable;
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        if (KDrawApp.getInst().getMachineConfig() == null || KDrawApp.getInst().getMachineConfig().type == MachineType.Esp32_Grbl) {
            return true;
        }
        menu.findItem(R.id.menu_wifi).setEnabled(false);
        return true;
    }

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.waitConnectedListeners.clear();
        if (this.isBindService) {
            unbindService(this);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent intent;
        String str;
        int itemId = menuItem.getItemId();
        if (itemId == 2131296659) {
            showAboutDialog();
        } else {
            if (itemId == 2131296676) {
                str = Constants.TEACH_URL;
            } else if (itemId == 2131296677) {
                str = Constants.host;
            } else {
                if (itemId == 2131296675) {
                    intent = new Intent(this, (Class<?>) SubmitActivity.class);
                } else if (itemId == 2131296678) {
                    intent = new Intent(this, (Class<?>) WifiSettingsActivity.class);
                } else if (itemId == 2131296662) {
                    loadConfig();
                } else if (itemId == 2131296667) {
                    SplashData splashData = (SplashData) Storage.getStore(SplashData.class);
                    splashData.function = 0;
                    Storage.flashStore(splashData);
                    finish();
                    intent = new Intent(this, (Class<?>) SplashActivity.class);
                } else if (itemId == 2131296668) {
                    showChooseLanguage();
                }
                startActivity(intent);
            }
            Utils.goUrl(this, str);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.n, android.app.Activity
    public void onResume() {
        this.stateEnable = true;
        setContent(this.currentFragment);
        super.onResume();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.binder = (CoreService.CoreServiceBinder) iBinder;
        checkErrorLog();
        c4.b bVar = this.eventDispatcher;
        bVar.dispatchEvent(new MainEvent(MainEvent.SERVICE_CONNECTED_TYPE, bVar));
        Iterator<WaitConnectedListener> it = this.waitConnectedListeners.iterator();
        while (it.hasNext()) {
            it.next().onConnected(this);
        }
        this.waitConnectedListeners.clear();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.binder = null;
        checkService();
        c4.b bVar = this.eventDispatcher;
        bVar.dispatchEvent(new MainEvent(MainEvent.SERVICE_DISCONNECTED_TYPE, bVar));
    }

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onStart() {
        this.stateEnable = true;
        setContent(this.currentFragment);
        super.onStart();
        if (KDrawApp.getInst().getMachineConfig() == null) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        }
    }

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onStop() {
        this.stateEnable = false;
        super.onStop();
    }

    public void requireMachine(WaitConnectedListener waitConnectedListener) {
        if (this.binder != null) {
            waitConnectedListener.onConnected(this);
        } else {
            this.waitConnectedListeners.add(waitConnectedListener);
            checkService();
        }
    }

    public void selectButton(int i5, String str) {
        this.backTag = str;
        this.navigationView.setSelectedItemId(i5);
    }

    private void showAboutDialog() {
        y yVar = new y(1);
        View viewInflate = View.inflate(this, R.layout.layout_about, null);
        ((TextView) viewInflate.findViewById(R.id.tvVersion)).setText(MessageFormat.format(getString(R.string.version), Utils.getVersionName(this)));
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.f(R.string.about);
        aVar.f201a.f184s = viewInflate;
        aVar.e(R.string.ok, yVar);
        aVar.a().show();
    }

    private void showChooseLanguage() {
        SplashData splashData = (SplashData) Storage.getStore(SplashData.class);
        h.a aVar = new h.a(this);
        String[] strArr = Constants.LANGUAGE_DISPLAY;
        int i5 = splashData.languageIndex;
        i iVar = new i(this, splashData, 1);
        AlertController.b bVar = aVar.f201a;
        bVar.f181p = strArr;
        bVar.f183r = iVar;
        bVar.f185u = i5;
        bVar.t = true;
        aVar.a().show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BasicFragment basicFragment = this.currentFragment;
        if (basicFragment == null || !basicFragment.onBack()) {
            return;
        }
        h hVar = new h(0, this);
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.b(R.string.choose_back_action);
        aVar.f201a.f170c = R.drawable.ic_tips;
        aVar.f(R.string.tips);
        aVar.e(R.string.background_run, hVar);
        aVar.d(R.string.exit, hVar);
        aVar.c(R.string.login, hVar);
        aVar.a().show();
    }

    public void setContent(BasicFragment basicFragment) {
        this.currentFragment = basicFragment;
        if (basicFragment == null || !isStateEnable() || this.currentFragment.isAdded()) {
            return;
        }
        androidx.fragment.app.w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.j(this.currentFragment);
        aVar.d(basicFragment, R.id.content);
        aVar.f(true);
    }

    private void checkErrorLog() {
        if (!isStateEnable()) {
            return;
        }
        final File file = new File(k2.b.f3558a.getAppPath(), Constants.ERROR_LOG_FILE);
        if (file.exists()) {
            final EditText editText = new EditText(this);
            editText.setHint(R.string.bug_email_opt);
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    this.f2662a.lambda$checkErrorLog$8(editText, file, dialogInterface, i5);
                }
            };
            h.a aVar = new h.a(this, R.style.AlertDialogStyle);
            aVar.b(R.string.crash_exception);
            aVar.f201a.f184s = editText;
            aVar.e(R.string.yes, onClickListener);
            aVar.c(R.string.no, onClickListener);
            aVar.a().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showConfigDialog(List<OSSObjectSummary> list) {
        int size = list.size();
        String[] strArr = new String[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            String key = list.get(i6).getKey();
            strArr[i6] = key.substring(key.lastIndexOf("/") + 1, key.lastIndexOf("."));
        }
        i iVar = new i(this, list, i5);
        h.a aVar = new h.a(this, R.style.AlertDialogStyle);
        aVar.f(R.string.config);
        AlertController.b bVar = aVar.f201a;
        bVar.f181p = strArr;
        bVar.f183r = iVar;
        aVar.a().show();
    }
}
