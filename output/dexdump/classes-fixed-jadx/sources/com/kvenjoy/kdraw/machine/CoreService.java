package com.kvenjoy.kdraw.machine;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.fragment.app.w;
import com.kvenjoy.drawsoft.lib.remote.FileStatus;
import com.kvenjoy.kdraw.AlarmTickManager;
import com.kvenjoy.kdraw.AlarmTicker;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.data.MachineType;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.events.StreamSenderEvent;
import com.kvenjoy.kdraw.gcode.PrintItem;
import com.kvenjoy.kdraw.gcode.UploadEspTask;
import com.kvenjoy.kdraw.gcode.UploadEspTask2;
import com.kvenjoy.kdraw.gcode.sender.CommandsSender;
import com.kvenjoy.kdraw.gcode.sender.FileCommandsProvider;
import com.kvenjoy.kdraw.gcode.sender.ListCommandsProvider;
import com.kvenjoy.kdraw.machine.connection.NetConnection;
import com.kvenjoy.kdraw.machine.machines.EspGrblMachine;
import com.kvenjoy.kdraw.machine.machines.GrblMachine;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;
import java.io.File;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CoreService extends Service implements c4.d {
    private static final String ACTION_BUTTON = "action button click";
    private static final String BUTTON = "button click";
    private static final String CHANNELID = "com.kvenjoy.kdraw.machine";
    private static final int NOTIFI_ID = 1;
    public static final String RECEIVER_CONNECTED;
    public static final String RECEIVER_DISCONNECTED;
    public static final String RECEIVER_ERROR;
    public static final String RECEIVER_STATUS;
    public static final String RECEIVER_STREAM_COMPLETE;
    public static final String RECEIVER_STREAM_PAUSE;
    public static final String RECEIVER_STREAM_PROGRESS;
    public static final String RECEIVER_STREAM_RESUME;
    public static final String RECEIVER_STREAM_START;
    public static final String RECEIVER_STREAM_STOP;
    private static final int TICK_DELAY = 1000;
    private q0.a broadcastManager;
    private PrintItem currentPrintItem;
    private boolean isOfflinePrint;
    private KeepAvailableTicker keepAvailableTicker;
    private Machine machine;
    private w.i notificationBuilder;
    private boolean offlinePrint;
    private boolean offlinePrintPaused;
    private PollStatusTicker pollStatusTicker;
    private RemoteViews remoteViews;
    private CommandsSender sender;
    private UpdateUITicker updateUITicker;
    private PowerManager.WakeLock wakeLock;
    private List<PrintItem> printItems = new ArrayList();
    private int completeNotificationId = 2;
    private final IBinder binder = new CoreServiceBinder();

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.CoreService$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$data$MachineType;

        static {
            int[] iArr = new int[MachineType.values().length];
            $SwitchMap$com$kvenjoy$kdraw$data$MachineType = iArr;
            try {
                iArr[MachineType.Grbl.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$data$MachineType[MachineType.Esp32_Grbl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class CoreServiceBinder extends Binder {
        public CoreServiceBinder() {
        }

        public Machine getMachine() {
            return CoreService.this.machine;
        }

        public List<PrintItem> getPrintList() {
            return CoreService.this.printItems;
        }

        public CommandsSender getSender() {
            return CoreService.this.sender;
        }

        public void print(int i5, w wVar) {
            CoreService coreService = CoreService.this;
            coreService.print((PrintItem) coreService.printItems.get(i5), wVar);
        }

        public void print(List<File> list, w wVar) {
            CoreService.this.print(list, wVar);
        }

        public void setOffsetPrint(boolean z5) {
            CoreService.this.offlinePrint = z5;
            if (CoreService.this.offlinePrint) {
                CoreService.this.startPollStatus();
            } else {
                CoreService.this.stopPollStatus();
            }
        }
    }

    public class UpdateUITicker extends AlarmTicker {
        public UpdateUITicker() {
            super(1000L);
        }

        @Override // com.kvenjoy.kdraw.AlarmTicker
        public void tick() {
            CoreService.this.remoteViews.setProgressBar(R.id.progressBar, 100, Math.round((CoreService.this.sender.isStreaming() ? CoreService.this.sender.getProgress() : CoreService.this.machine.getOfflinePrintProgress()) * 100.0f), false);
            if (CoreService.this.sender.isStreaming()) {
                CoreService.this.remoteViews.setTextViewText(R.id.tvTime, MessageFormat.format("{0} / {1}", Utils.formatTime(CoreService.this.sender.getElapseTime() / 1000), Utils.formatTime(CoreService.this.sender.getTotalTime() / 1000)));
            }
            CoreService coreService = CoreService.this;
            coreService.startForeground(1, coreService.notificationBuilder.a());
        }
    }

    static {
        StubApp.interface11(1512);
        RECEIVER_CONNECTED = CoreService.class.getName().concat(MachineEvent.TYPE_CONNECTED);
        RECEIVER_DISCONNECTED = CoreService.class.getName().concat(MachineEvent.TYPE_DISCONNECTED);
        RECEIVER_STREAM_PROGRESS = CoreService.class.getName().concat("stream progress");
        RECEIVER_STREAM_COMPLETE = CoreService.class.getName().concat("steram complete");
        RECEIVER_STREAM_STOP = CoreService.class.getName().concat("steram stop");
        RECEIVER_STREAM_PAUSE = CoreService.class.getName().concat("steram pause");
        RECEIVER_STREAM_RESUME = CoreService.class.getName().concat("steram resume");
        RECEIVER_STREAM_START = CoreService.class.getName().concat("steram start");
        RECEIVER_STATUS = CoreService.class.getName().concat(MachineEvent.STATUS);
        RECEIVER_ERROR = CoreService.class.getName().concat("error");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a4 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void createMachine(MachineType machineType) {
        Machine grblMachine;
        File[] fileArrListFiles;
        destroyMachine();
        this.offlinePrint = false;
        int i5 = AnonymousClass2.$SwitchMap$com$kvenjoy$kdraw$data$MachineType[machineType.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
                grblMachine = new EspGrblMachine();
            }
            this.sender = new CommandsSender(Settings.getInst().singleStep, true, this.machine);
            this.machine.addEventListener(MachineEvent.TYPE_CONNECTED, this);
            this.machine.addEventListener(MachineEvent.TYPE_DISCONNECTED, this);
            this.machine.addEventListener(MachineEvent.STATUS, this);
            this.machine.addEventListener(MachineEvent.ERROR, this);
            this.sender.addEventListener(StreamSenderEvent.PROGRESS, this);
            this.sender.addEventListener(StreamSenderEvent.COMPLETE, this);
            this.sender.addEventListener(StreamSenderEvent.STOP, this);
            this.sender.addEventListener(StreamSenderEvent.PAUSE, this);
            this.sender.addEventListener(StreamSenderEvent.RESUME, this);
            this.sender.addEventListener(StreamSenderEvent.START, this);
            startKeepAvailable();
            this.printItems = new ArrayList();
            fileArrListFiles = new File(Utils.getGcodeFilePaths(), Constants.TEMP_GCODE_FOLDER).listFiles();
            if (fileArrListFiles == null) {
                for (File file : fileArrListFiles) {
                    this.printItems.add(new PrintItem(file));
                }
                return;
            }
            return;
        }
        grblMachine = new GrblMachine();
        this.machine = grblMachine;
        this.sender = new CommandsSender(Settings.getInst().singleStep, true, this.machine);
        this.machine.addEventListener(MachineEvent.TYPE_CONNECTED, this);
        this.machine.addEventListener(MachineEvent.TYPE_DISCONNECTED, this);
        this.machine.addEventListener(MachineEvent.STATUS, this);
        this.machine.addEventListener(MachineEvent.ERROR, this);
        this.sender.addEventListener(StreamSenderEvent.PROGRESS, this);
        this.sender.addEventListener(StreamSenderEvent.COMPLETE, this);
        this.sender.addEventListener(StreamSenderEvent.STOP, this);
        this.sender.addEventListener(StreamSenderEvent.PAUSE, this);
        this.sender.addEventListener(StreamSenderEvent.RESUME, this);
        this.sender.addEventListener(StreamSenderEvent.START, this);
        startKeepAvailable();
        this.printItems = new ArrayList();
        fileArrListFiles = new File(Utils.getGcodeFilePaths(), Constants.TEMP_GCODE_FOLDER).listFiles();
        if (fileArrListFiles == null) {
        }
    }

    private void createNotificationChannel() {
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel(CHANNELID, "coreService", 2));
    }

    private void destroyMachine() {
        Machine machine = this.machine;
        if (machine != null) {
            machine.destroy();
            this.machine.removeEventListener(MachineEvent.TYPE_CONNECTED, this);
            this.machine.removeEventListener(MachineEvent.TYPE_DISCONNECTED, this);
            this.machine.removeEventListener(MachineEvent.STATUS, this);
            this.machine.removeEventListener(MachineEvent.ERROR, this);
        }
        CommandsSender commandsSender = this.sender;
        if (commandsSender != null) {
            commandsSender.destroy();
            this.sender.removeEventListener(StreamSenderEvent.PROGRESS, this);
            this.sender.removeEventListener(StreamSenderEvent.COMPLETE, this);
            this.sender.removeEventListener(StreamSenderEvent.PAUSE, this);
            this.sender.removeEventListener(StreamSenderEvent.RESUME, this);
            this.sender.removeEventListener(StreamSenderEvent.START, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendOfflinePrint$0(c4.a aVar) {
        sendOfflinePrint(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void print(PrintItem printItem, w wVar) {
        this.currentPrintItem = printItem;
        if (this.offlinePrint) {
            stopPollStatus();
            UploadEspTask2 uploadEspTask2 = new UploadEspTask2("/", printItem.file, Constants.OFFLINE_PRINT_FILE_NAME, ((NetConnection) this.machine.getConnection()).getAddress());
            final WaitingDialog waitingDialog = new WaitingDialog(getString(R.string.uploading), uploadEspTask2, true);
            waitingDialog.showAllowingStateLoss(wVar, "upload sd");
            uploadEspTask2.setCallback(new UploadEspTask.Callback() { // from class: com.kvenjoy.kdraw.machine.CoreService.1
                @Override // com.kvenjoy.kdraw.gcode.UploadEspTask.Callback
                public void onComplete(String str) {
                    String lowerCase;
                    CoreService.this.startPollStatus();
                    waitingDialog.dismissAllowingStateLoss();
                    if (str != null) {
                        try {
                            lowerCase = new JSONObject(str).getString(MachineEvent.STATUS).toLowerCase();
                        } catch (JSONException unused) {
                            lowerCase = null;
                        }
                    } else {
                        lowerCase = null;
                    }
                    if (str != null && "ok".equals(lowerCase)) {
                        CoreService.this.sendOfflinePrint(Settings.getInst().autoSetZero);
                        return;
                    }
                    if (lowerCase == null) {
                        lowerCase = CoreService.this.getString(R.string.upload_failed);
                    }
                    Toast.makeText(StubApp.getOrigApplicationContext(CoreService.this.getApplicationContext()), lowerCase, 0).show();
                }

                @Override // com.kvenjoy.kdraw.gcode.UploadEspTask.Callback
                public void onProgress(float f) {
                    waitingDialog.setProgress(f, 1.0f);
                }
            });
            uploadEspTask2.execute(new Object[0]);
            return;
        }
        try {
            FileCommandsProvider fileCommandsProvider = new FileCommandsProvider(printItem.file);
            printItem.status = FileStatus.drawing;
            this.sender.setCommandsProvider(fileCommandsProvider);
            this.sender.start(Settings.getInst().autoSetZero);
            Toast.makeText(this, R.string.starting_drawing, 0).show();
        } catch (IOException unused) {
            printItem.status = FileStatus.error;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOfflinePrint(boolean z5) {
        if (!z5) {
            ((EspGrblMachine) this.machine).offlinePrint("/kdraw.gcode");
            return;
        }
        CommandsSender commandsSender = new CommandsSender(true, true, this.machine);
        commandsSender.setSelfDestroy(true);
        commandsSender.addEventListener(StreamSenderEvent.COMPLETE, new com.kvenjoy.kdraw.gcode.sender.a(1, this));
        commandsSender.setCommandsProvider(new ListCommandsProvider(this.machine.buildSetAsZeroCommand()));
        commandsSender.start(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPollStatus() {
        if (this.pollStatusTicker == null) {
            this.pollStatusTicker = new PollStatusTicker(this.machine);
            AlarmTickManager.getInstance(this).addTicker(this.pollStatusTicker);
        }
    }

    private void startUpdateUI() {
        if (this.updateUITicker == null) {
            this.updateUITicker = new UpdateUITicker();
            AlarmTickManager.getInstance(this).addTicker(this.updateUITicker);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPollStatus() {
        if (this.pollStatusTicker != null) {
            AlarmTickManager.getInstance(this).removeTicker(this.pollStatusTicker);
            this.pollStatusTicker = null;
        }
    }

    private void stopUpdateUI() {
        if (this.updateUITicker != null) {
            AlarmTickManager.getInstance(this).removeTicker(this.updateUITicker);
            this.updateUITicker = null;
            this.remoteViews.setProgressBar(R.id.progressBar, 100, 0, false);
            this.remoteViews.setTextViewText(R.id.tvTime, GcodePreprocessorUtils.EMPTY);
            startForeground(1, this.notificationBuilder.a());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        ((NotificationManager) getSystemService("notification")).cancel(1);
        destroyMachine();
        stopKeepAvailable();
        this.wakeLock.release();
        AlarmTickManager.getInstance(this).cancel();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d7  */
    @Override // c4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onEvent(c4.a aVar) {
        byte b6;
        q0.a aVar2;
        Intent intent;
        byte b7;
        if (aVar instanceof MachineEvent) {
            String type = aVar.getType();
            type.getClass();
            switch (type.hashCode()) {
                case -1381388741:
                    b7 = !type.equals(MachineEvent.TYPE_DISCONNECTED) ? (byte) -1 : (byte) 0;
                    break;
                case -892481550:
                    if (type.equals(MachineEvent.STATUS)) {
                        b7 = 1;
                        break;
                    }
                    break;
                case -579210487:
                    if (type.equals(MachineEvent.TYPE_CONNECTED)) {
                        b7 = 2;
                        break;
                    }
                    break;
                case 67232232:
                    if (type.equals(MachineEvent.ERROR)) {
                        b7 = 3;
                        break;
                    }
                    break;
            }
            if (b7 == 0) {
                this.sender.stop(false);
                stopPollStatus();
                this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.disconnected));
                startForeground(1, this.notificationBuilder.a());
                aVar2 = this.broadcastManager;
                intent = new Intent(RECEIVER_DISCONNECTED);
            } else if (b7 == 1) {
                PollStatusTicker pollStatusTicker = this.pollStatusTicker;
                if (pollStatusTicker != null) {
                    pollStatusTicker.reset();
                }
                if (this.offlinePrint && (this.machine.isOfflinePrint() != this.isOfflinePrint || this.machine.isOfflinePrintPaused() != this.offlinePrintPaused)) {
                    this.isOfflinePrint = this.machine.isOfflinePrint();
                    this.offlinePrintPaused = this.machine.isOfflinePrintPaused();
                    if (this.isOfflinePrint) {
                        startUpdateUI();
                        this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", true);
                        this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", true);
                        this.remoteViews.setBoolean(R.id.btnResume, "setEnabled", true);
                        if (this.offlinePrintPaused) {
                            this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.pause));
                            this.remoteViews.setViewVisibility(R.id.btnPause, 8);
                            this.remoteViews.setViewVisibility(R.id.btnResume, 0);
                        } else {
                            this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.running));
                            this.remoteViews.setViewVisibility(R.id.btnPause, 0);
                            this.remoteViews.setViewVisibility(R.id.btnResume, 8);
                        }
                    } else {
                        stopUpdateUI();
                        this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.stop));
                        this.remoteViews.setTextViewText(R.id.tvTime, GcodePreprocessorUtils.EMPTY);
                        this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", false);
                        this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", false);
                        this.remoteViews.setBoolean(R.id.btnResume, "setEnabled", false);
                    }
                    startForeground(1, this.notificationBuilder.a());
                }
                aVar2 = this.broadcastManager;
                intent = new Intent(RECEIVER_STATUS);
            } else {
                if (b7 == 2) {
                    this.sender.reset();
                    this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.connected));
                    startForeground(1, this.notificationBuilder.a());
                    this.broadcastManager.c(new Intent(RECEIVER_CONNECTED));
                    this.machine.requestStatus();
                    return;
                }
                if (b7 != 3) {
                    return;
                }
                intent = new Intent(RECEIVER_ERROR);
                intent.putExtra("code", (String) ((MachineEvent) aVar).data);
                aVar2 = this.broadcastManager;
            }
        } else {
            if (!(aVar instanceof StreamSenderEvent)) {
                return;
            }
            String type2 = aVar.getType();
            type2.getClass();
            switch (type2.hashCode()) {
                case -1850559411:
                    b6 = !type2.equals(StreamSenderEvent.RESUME) ? (byte) -1 : (byte) 0;
                    break;
                case -936434099:
                    if (type2.equals(StreamSenderEvent.PROGRESS)) {
                        b6 = 1;
                        break;
                    }
                    break;
                case -534801063:
                    if (type2.equals(StreamSenderEvent.COMPLETE)) {
                        b6 = 2;
                        break;
                    }
                    break;
                case 2587682:
                    if (type2.equals(StreamSenderEvent.STOP)) {
                        b6 = 3;
                        break;
                    }
                    break;
                case 76887510:
                    if (type2.equals(StreamSenderEvent.PAUSE)) {
                        b6 = 4;
                        break;
                    }
                    break;
                case 80204866:
                    if (type2.equals(StreamSenderEvent.START)) {
                        b6 = 5;
                        break;
                    }
                    break;
            }
            if (b6 == 0) {
                startUpdateUI();
                this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.running));
                this.remoteViews.setViewVisibility(R.id.btnPause, 0);
                this.remoteViews.setViewVisibility(R.id.btnResume, 8);
                startForeground(1, this.notificationBuilder.a());
                aVar2 = this.broadcastManager;
                intent = new Intent(RECEIVER_STREAM_RESUME);
            } else if (b6 == 1) {
                startUpdateUI();
                aVar2 = this.broadcastManager;
                intent = new Intent(RECEIVER_STREAM_PROGRESS);
            } else {
                if (b6 == 2) {
                    stopUpdateUI();
                    PrintItem printItem = this.currentPrintItem;
                    if (printItem != null) {
                        printItem.status = FileStatus.finished;
                    }
                    this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.complete));
                    this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", false);
                    this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", false);
                    this.remoteViews.setBoolean(R.id.btnResume, "setEnabled", false);
                    startForeground(1, this.notificationBuilder.a());
                    this.broadcastManager.c(new Intent(RECEIVER_STREAM_COMPLETE));
                    sendCompleteNotification();
                    return;
                }
                if (b6 == 3) {
                    PrintItem printItem2 = this.currentPrintItem;
                    if (printItem2 != null) {
                        printItem2.status = FileStatus.wait;
                    }
                    stopUpdateUI();
                    this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.stop));
                    this.remoteViews.setTextViewText(R.id.tvTime, GcodePreprocessorUtils.EMPTY);
                    this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", false);
                    this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", false);
                    this.remoteViews.setBoolean(R.id.btnResume, "setEnabled", false);
                    startForeground(1, this.notificationBuilder.a());
                    aVar2 = this.broadcastManager;
                    intent = new Intent(RECEIVER_STREAM_STOP);
                } else if (b6 == 4) {
                    stopUpdateUI();
                    this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.pause));
                    this.remoteViews.setViewVisibility(R.id.btnPause, 8);
                    this.remoteViews.setViewVisibility(R.id.btnResume, 0);
                    startForeground(1, this.notificationBuilder.a());
                    aVar2 = this.broadcastManager;
                    intent = new Intent(RECEIVER_STREAM_PAUSE);
                } else {
                    if (b6 != 5) {
                        return;
                    }
                    startUpdateUI();
                    this.remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.running));
                    this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", true);
                    this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", true);
                    this.remoteViews.setBoolean(R.id.btnResume, "setEnabled", true);
                    startForeground(1, this.notificationBuilder.a());
                    aVar2 = this.broadcastManager;
                    intent = new Intent(RECEIVER_STREAM_START);
                }
            }
        }
        aVar2.c(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        if (intent != null) {
            if (Objects.equals(intent.getAction(), ACTION_BUTTON)) {
                int intExtra = intent.getIntExtra(BUTTON, 0);
                if (intExtra == 1) {
                    if (this.offlinePrint) {
                        this.machine.getConnection().sendByteImmediately(GrblMachine.STOP_COMMAND);
                        Machine machine = this.machine;
                        machine.sendCommand(machine.buildPenCommand(true));
                        Machine machine2 = this.machine;
                        machine2.sendCommand(machine2.buildGoZeroCommand());
                    } else {
                        this.sender.stop(true);
                    }
                } else if (intExtra == 2) {
                    if (this.offlinePrint) {
                        this.machine.pausePrintFile();
                    } else {
                        this.sender.pause();
                    }
                } else if (intExtra == 3) {
                    if (this.offlinePrint) {
                        this.machine.resumePrintFile();
                    } else {
                        this.sender.resume();
                    }
                }
            } else if (Objects.equals(intent.getAction(), AlarmTickManager.ACTION_ALARM)) {
                AlarmTickManager.getInstance(this).getUpAlarmManagerWorkOnOthers(1000L);
            } else {
                createMachine(MachineType.valueOf(intent.getStringExtra(PictureFragment.KEY_TYPE)));
            }
        }
        return 2;
    }

    public void print(List<File> list, w wVar) {
        this.printItems.clear();
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            this.printItems.add(new PrintItem(it.next()));
        }
        if (!this.machine.isConnected()) {
            Toast.makeText(this, R.string.not_connect, 0).show();
        } else {
            if (list.isEmpty()) {
                return;
            }
            print(this.printItems.get(0), wVar);
        }
    }

    public void startKeepAvailable() {
        if (this.keepAvailableTicker == null) {
            this.keepAvailableTicker = new KeepAvailableTicker();
            AlarmTickManager.getInstance(this).addTicker(this.keepAvailableTicker);
        }
    }

    public void stopKeepAvailable() {
        if (this.keepAvailableTicker != null) {
            AlarmTickManager.getInstance(this).removeTicker(this.keepAvailableTicker);
            this.keepAvailableTicker = null;
        }
    }

    private void sendCompleteNotification() {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel("draw_complete", "draw complete", 4));
        }
        w.i iVar = new w.i(this, "draw_complete");
        String string = getString(R.string.draw_complete);
        String strSubSequence = string;
        if (string != null) {
            int length = string.length();
            strSubSequence = string;
            if (length > 5120) {
                strSubSequence = string.subSequence(0, 5120);
            }
        }
        iVar.f5388e = strSubSequence;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Notification notification = iVar.f5394l;
        notification.when = jCurrentTimeMillis;
        notification.icon = R.drawable.logo_kvenjoy;
        notification.flags |= 16;
        int i5 = this.completeNotificationId;
        this.completeNotificationId = i5 + 1;
        notificationManager.notify(i5, iVar.a());
        if (Settings.getInst().doneSound) {
            RingtoneManager.getRingtone(StubApp.getOrigApplicationContext(getApplicationContext()), RingtoneManager.getDefaultUri(2)).play();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        int i5;
        this.broadcastManager = q0.a.a(this);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            createNotificationChannel();
        }
        this.notificationBuilder = new w.i(StubApp.getOrigApplicationContext(getApplicationContext()), CHANNELID);
        if (i6 >= 31) {
            i5 = 67108864;
        } else {
            i5 = 268435456;
        }
        PendingIntent activity = PendingIntent.getActivity(this, 100, new Intent(this, (Class<?>) HomeActivity.class), i5);
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.core_service_layout);
        this.remoteViews = remoteViews;
        remoteViews.setTextViewText(R.id.tvTitle, getString(R.string.disconnected));
        this.remoteViews.setBoolean(R.id.btnStop, "setEnabled", false);
        this.remoteViews.setBoolean(R.id.btnPause, "setEnabled", false);
        this.remoteViews.setViewVisibility(R.id.btnResume, 8);
        Intent intent = new Intent(this, (Class<?>) CoreService.class);
        intent.setAction(ACTION_BUTTON);
        intent.putExtra(BUTTON, 1);
        this.remoteViews.setOnClickPendingIntent(R.id.btnStop, PendingIntent.getService(this, 1, intent, i5));
        intent.putExtra(BUTTON, 2);
        this.remoteViews.setOnClickPendingIntent(R.id.btnPause, PendingIntent.getService(this, 2, intent, i5));
        intent.putExtra(BUTTON, 3);
        this.remoteViews.setOnClickPendingIntent(R.id.btnResume, PendingIntent.getService(this, 3, intent, i5));
        w.i iVar = this.notificationBuilder;
        Notification notification = iVar.f5394l;
        notification.icon = R.drawable.logo_kvenjoy;
        iVar.f5389g = 1;
        notification.contentView = this.remoteViews;
        iVar.f = activity;
        startForeground(1, iVar.a());
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "kdraw:connectTag");
        this.wakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire(3600000L);
        AlarmTickManager.getInstance(this).getUpAlarmManagerWorkOnOthers(1000L);
    }
}
