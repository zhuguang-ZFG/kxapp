package com.kvenjoy.kdraw.machine.machines;

import androidx.activity.b;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.machine.connection.Connection;
import com.kvenjoy.kdraw.machine.connection.NetConnection;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EspGrblMachine extends GrblMachine {
    private static final String MSG_MATCHER = "\\[MSG:(.*?)\\]";
    public static final byte PAUSE_COMMAND = 33;
    public static final byte RESUME_COMMAND = 126;
    private String jsonData = GcodePreprocessorUtils.EMPTY;
    private boolean waitReadJsonData;

    @Override // com.kvenjoy.kdraw.machine.machines.GrblMachine, com.kvenjoy.kdraw.machine.connection.ConnectionListener
    public void connectCheckMachineType() {
        Connection connection = this.connection;
        if (connection instanceof NetConnection) {
            return;
        }
        connection.sendByteImmediately(GrblMachine.RESET_COMMAND);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public boolean isOfflinePrintPaused() {
        return GrblStatus.Hold.name().equals(this.status);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void offlinePrint(String str) {
        sendCommand(a.a(220, str));
    }

    @Override // com.kvenjoy.kdraw.machine.machines.GrblMachine
    public void onOk() {
        super.onOk();
        if (this.waitReadJsonData) {
            MachineEvent machineEvent = new MachineEvent(MachineEvent.JSON, this);
            machineEvent.data = this.jsonData;
            dispatchEvent(machineEvent);
            this.waitReadJsonData = false;
            this.jsonData = GcodePreprocessorUtils.EMPTY;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.GrblMachine
    public void onStatusUpdated(String str) {
        boolean z5;
        String[] strArrSplit = str.split("\\|");
        int length = strArrSplit.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                z5 = false;
                break;
            }
            String str2 = strArrSplit[i5];
            if (str2.contains("SD")) {
                this.offlinePrintProgress = Float.parseFloat(str2.substring(3, str2.indexOf(44))) / 100.0f;
                z5 = true;
                break;
            }
            i5++;
        }
        this.isOfflinePrint = z5 || isOfflinePrintPaused();
        super.onStatusUpdated(str);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void pausePrintFile() {
        this.connection.sendByteImmediately(PAUSE_COMMAND);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.GrblMachine, com.kvenjoy.kdraw.machine.machines.Machine
    public void resetWaitParser() {
        super.resetWaitParser();
        this.waitReadJsonData = false;
        this.jsonData = GcodePreprocessorUtils.EMPTY;
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void resumePrintFile() {
        this.connection.sendByteImmediately(RESUME_COMMAND);
    }

    public static String getUrl(String str, String str2) {
        String strL = b.l("http://", str, "/upload");
        if (str2 == null) {
            return strL;
        }
        return strL + "?" + str2;
    }

    @Override // com.kvenjoy.kdraw.machine.machines.GrblMachine, com.kvenjoy.kdraw.machine.machines.Machine, com.kvenjoy.kdraw.machine.connection.ConnectionListener
    public void onReceiveMessage(String str) {
        MachineEvent machineEvent;
        super.onReceiveMessage(str);
        if (Pattern.matches(MSG_MATCHER, str)) {
            Matcher matcher = Pattern.compile(MSG_MATCHER).matcher(str);
            if (matcher.find()) {
                machineEvent = new MachineEvent(MachineEvent.ESP_MSG, this);
                str = matcher.group(1);
            } else {
                return;
            }
        } else if (str.startsWith("$ESP")) {
            machineEvent = new MachineEvent(MachineEvent.ESP_CMD, this);
        } else {
            if (str.startsWith("{") || this.waitReadJsonData) {
                this.waitReadJsonData = true;
                this.jsonData = b.m(new StringBuilder(), this.jsonData, str);
                return;
            }
            return;
        }
        machineEvent.data = str;
        dispatchEvent(machineEvent);
    }
}
