package com.kvenjoy.kdraw.machine.machines;

import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.grbl.Type;
import com.kvenjoy.kdraw.data.GrblSettings;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.machine.connection.Connection;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GrblMachine extends Machine {
    private static final String ERROR = "error";
    private static final byte GRBL_STATUS_COMMAND = 63;
    private static final String OK = "ok";
    public static final byte RESET_COMMAND = 24;
    public static final byte STOP_COMMAND = -123;
    private String version;
    private boolean waitReadSettings;
    private static final Pattern VERSIN_MACHER = Pattern.compile("[0-9]*\\.[0-9]*");
    private static final Pattern MESSAGE_REGEX = Pattern.compile("\\$(\\d+)=([^ ]*)\\s?\\(?([^\\)]*)?\\)?");
    private static final Pattern statusMacher = Pattern.compile("<(.*?)>");

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.machines.GrblMachine$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type;

        static {
            int[] iArr = new int[Type.valuesCustom().length];
            $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type = iArr;
            try {
                iArr[Type.Servo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[Type.Laser.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[Type.Stepper.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[Type.Servo_bachin.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[Type.Custom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public GrblMachine() {
        this.settings = (MachineSettings) Storage.getStore(GrblSettings.class);
    }

    private void parseSettings(String str) {
        Matcher matcher = MESSAGE_REGEX.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup == null || strGroup2 == null) {
                return;
            }
            ((GrblSettings) this.settings).readFromMachine(Integer.parseInt(strGroup), Float.parseFloat(strGroup2));
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String buildGoZeroCommand() {
        return "G90G0 X0Y0";
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String buildPenCommand(boolean z5) {
        String str;
        GrblSettings grblSettings = (GrblSettings) this.settings;
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[grblSettings.type.ordinal()];
        if (i5 == 1 || i5 == 2) {
            Object[] objArr = new Object[1];
            if (z5) {
                str = grblSettings.gcode_toolOff;
            } else {
                str = grblSettings.gcode_toolOn + "S" + grblSettings.laserS;
            }
            objArr[0] = str;
            return Machine.buildCommand(objArr);
        }
        if (i5 == 3) {
            if (z5 && grblSettings.enableLongPenUp) {
                return Machine.buildCommand("G1G90 Z", Float.valueOf(grblSettings.longPenUpMM), "F" + grblSettings.zSpeed);
            }
            Object[] objArr2 = new Object[4];
            objArr2[0] = "G1G90 Z";
            objArr2[1] = Float.valueOf(z5 ? grblSettings.zOff : grblSettings.zOn);
            objArr2[2] = "F";
            objArr2[3] = Integer.valueOf(grblSettings.zSpeed);
            return Machine.buildCommand(objArr2);
        }
        if (i5 != 4) {
            if (i5 != 5) {
                return GcodePreprocessorUtils.EMPTY;
            }
            Object[] objArr3 = new Object[1];
            objArr3[0] = z5 ? grblSettings.customOffCode : grblSettings.customOnCode;
            return Machine.buildCommand(objArr3);
        }
        Object[] objArr4 = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append(grblSettings.gcode_toolOn);
        sb.append("S");
        sb.append(z5 ? grblSettings.penUpPos : grblSettings.penDownPos);
        objArr4[0] = sb.toString();
        return Machine.buildCommand(objArr4);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String buildSetAsZeroCommand() {
        return "G92 X0 Y0 Z0";
    }

    public void connectCheckMachineType() {
        Connection connection = this.connection;
        if (connection != null) {
            connection.sendByteImmediately(RESET_COMMAND);
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String getCommandCreater() {
        return "com.kvenjoy.server.drawsoft.logic.cmdCreater.grbl.GrblCommandCreater";
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String getName() {
        return "Grbl";
    }

    public String getVersion() {
        return this.version;
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public boolean isMatchMachine(String str) {
        Matcher matcher = VERSIN_MACHER.matcher(str);
        if (matcher.find()) {
            this.version = matcher.group(0);
        }
        return str.startsWith("Grbl");
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public boolean isMatchStatus(String str) {
        return str.startsWith("<");
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void jog(float f, float f5, float f6, float f7) {
        String strBuildCommand;
        if (this.version != null) {
            if (Float.parseFloat(r4) >= 1.1d) {
                strBuildCommand = Machine.buildCommand("$J=", "G21G91", "X" + f, "Y" + f5, "Z" + f6, "F" + f7);
            } else {
                strBuildCommand = Machine.buildCommand("G21G91", "X" + f, "Y" + f5, "Z", Float.valueOf(f6), "F" + f7);
            }
            sendCommand(strBuildCommand);
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void onConnected() {
        super.onConnected();
        resetWaitParser();
    }

    public void onOk() {
        dispatchEvent(new MachineEvent(MachineEvent.RESPONSE_OK, this));
        if (this.waitReadSettings) {
            dispatchEvent(new MachineEvent(MachineEvent.SETTINGS, this));
            this.waitReadSettings = false;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine, com.kvenjoy.kdraw.machine.connection.ConnectionListener
    public void onReceiveMessage(String str) {
        if (str.equalsIgnoreCase(OK)) {
            onOk();
        } else if (this.waitReadSettings && MESSAGE_REGEX.matcher(str).find()) {
            parseSettings(str);
        } else {
            if (isMatchStatus(str)) {
                Matcher matcher = statusMacher.matcher(str);
                if (matcher.find()) {
                    onStatusUpdated(matcher.group(1));
                    return;
                }
                return;
            }
            if (str.startsWith(ERROR) && isConnected()) {
                MachineEvent machineEvent = new MachineEvent(MachineEvent.ERROR, this);
                machineEvent.data = str.substring(6);
                dispatchEvent(machineEvent);
            }
        }
        super.onReceiveMessage(str);
    }

    public void onStatusUpdated(String str) {
        this.status = str.contains("|") ? str.replace(":", "|").split("\\|")[0] : str.split(",")[0];
        GrblStatus grblStatusValueOf = GrblStatus.valueOf(this.status);
        MachineEvent machineEvent = new MachineEvent(MachineEvent.STATUS, this);
        machineEvent.data = grblStatusValueOf;
        dispatchEvent(machineEvent);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void penState(boolean z5) {
        sendCommand(buildPenCommand(z5));
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public String processCommand(String str) {
        this.penUp = buildPenCommand(true).equals(str);
        return super.processCommand(str);
    }

    public void requestSettings() {
        ((GrblSettings) this.settings).kv.clear();
        sendCommand("$$");
        this.waitReadSettings = true;
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void requestStatus() {
        if (isConnected()) {
            this.connection.sendByteImmediately(GRBL_STATUS_COMMAND);
        }
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void reset() {
        this.connection.sendByteImmediately(RESET_COMMAND);
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void resetWaitParser() {
        this.waitReadSettings = false;
    }

    @Override // com.kvenjoy.kdraw.machine.machines.Machine
    public void unlock() {
        sendCommand("$X");
    }
}
