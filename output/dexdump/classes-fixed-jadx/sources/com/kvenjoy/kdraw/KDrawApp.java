package com.kvenjoy.kdraw;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.text.format.DateFormat;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.LoginData;
import com.kvenjoy.drawsoft.lib.data.Notice;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.data.AndroidConfig;
import com.kvenjoy.kdraw.data.AndroidStoragePath;
import com.kvenjoy.kdraw.data.MachineData;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.data.SplashData;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.svg.SvgUtils;
import com.stub.StubApp;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class KDrawApp extends Application implements Thread.UncaughtExceptionHandler {
    private static KDrawApp inst;
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    private int dpi;
    private boolean initialized;
    private MachineData machineConfig;
    private NetUtils netUtils;
    private PowerManager.WakeLock wakeLock;

    private void dumpPhoneInfo(PrintWriter printWriter) {
        printWriter.print("APP Version:");
        printWriter.println(Utils.getVersionName(this));
        printWriter.print("OS Version:");
        printWriter.println(Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT);
        printWriter.print("Vendor:");
        printWriter.println(Build.MANUFACTURER);
        printWriter.print("Model:");
        printWriter.println(Build.MODEL);
        printWriter.print("CPU ABI:");
        printWriter.println(Build.CPU_ABI);
    }

    public static Context getContext() {
        return StubApp.getOrigApplicationContext(inst.getApplicationContext());
    }

    public static KDrawApp getInst() {
        return inst;
    }

    public void exit() {
        exit(true);
    }

    public void exit(boolean z5) {
        stopKeepScreenOn();
        if (z5) {
            Storage.flashAll();
        }
        AlarmTickManager.getInstance(this).cancel();
        stopService(new Intent(this, (Class<?>) CoreService.class));
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public int getDpi() {
        return this.dpi;
    }

    public MachineData getMachineConfig() {
        return this.machineConfig;
    }

    public NetUtils getNetUtils() {
        return this.netUtils;
    }

    public void initMachine(MachineData machineData) {
        this.machineConfig = machineData;
        Intent intent = new Intent(this, (Class<?>) CoreService.class);
        intent.putExtra(PictureFragment.KEY_TYPE, machineData.type.name());
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
        startKeepScreenOn();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        inst = this;
        init();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }

    public void startKeepScreenOn() {
        PowerManager powerManager;
        if (!Settings.getInst().keepScreenOn || (powerManager = (PowerManager) getSystemService("power")) == null) {
            return;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(26, "KDrawApp:WeakLock");
        this.wakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire();
    }

    public void stopKeepScreenOn() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.wakeLock.release();
    }

    public void init() {
        if (this.initialized) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            AndroidStoragePath androidStoragePath = new AndroidStoragePath(getContext());
            if (androidStoragePath.getExternalFilePath("kdraw") == null) {
                return;
            }
            this.defaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
            k2.b.f3558a = androidStoragePath;
            com.kvenjoy.drawsoft.lib.data.a.f2507a = new AndroidConfig(getContext());
            com.kvenjoy.drawsoft.lib.font.c.init(new androidx.activity.b());
            Storage.markGlobal(MachineData[].class);
            Storage.markGlobal(Notice[].class);
            Storage.markGlobal(LoginData.class);
            Storage.markGlobal(SplashData.class);
            LineAlign.setDisplayName(new String[]{getString(R.string.first_left_align), getString(R.string.first_right_align), getString(R.string.first_center), getString(R.string.first_tab), getString(R.string.none)});
            int dpi = Utils.getDpi(getContext());
            this.dpi = dpi;
            com.kvenjoy.drawsoft.lib.font.f.f2527e = dpi;
            SvgUtils.dpi = dpi;
            this.netUtils = new NetUtils(this);
            this.initialized = true;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th instanceof OutOfMemoryError) {
            Process.killProcess(Process.myPid());
            return;
        }
        File file = new File(k2.b.f3558a.getAppPath(), Constants.ERROR_LOG_FILE);
        String string = DateFormat.format("yyyy-MM-dd-HH-mm-ss", System.currentTimeMillis()).toString();
        try {
            PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file)));
            printWriter.println(string);
            dumpPhoneInfo(printWriter);
            printWriter.println();
            th.printStackTrace(printWriter);
            printWriter.close();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultExceptionHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }
}
