package com.kvenjoy.kdraw.machine.machines;

import c4.b;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.machine.connection.BluetoothConnection;
import com.kvenjoy.kdraw.machine.connection.Connection;
import com.kvenjoy.kdraw.machine.connection.ConnectionListener;
import com.kvenjoy.kdraw.machine.connection.NetConnection;
import com.kvenjoy.kdraw.machine.connection.Type;
import com.kvenjoy.kdraw.machine.connection.UsbConnection;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class Machine extends b implements ConnectionListener {
    protected Connection connection;
    private boolean isConnected;
    protected boolean isOfflinePrint;
    protected float offlinePrintProgress;
    protected boolean penUp;
    protected MachineSettings settings;
    protected String status;

    public static String buildCommand(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }

    public void addCommandLog(String str) {
        MachineEvent machineEvent = new MachineEvent(MachineEvent.TYPE_COMMAND_LOG, this);
        machineEvent.data = str;
        dispatchEvent(machineEvent);
    }

    public abstract String buildGoZeroCommand();

    public abstract String buildPenCommand(boolean z5);

    public abstract String buildSetAsZeroCommand();

    public void closeConnection() {
        if (this.isConnected) {
            this.connection.close();
        }
    }

    public void destroy() {
        closeConnection();
    }

    public int firmwareBufferSize() {
        return R.styleable.AppCompatTheme_windowFixedWidthMinor;
    }

    public abstract String getCommandCreater();

    public Connection getConnection() {
        return this.connection;
    }

    public Type getConnectionType() {
        Connection connection = this.connection;
        if (connection instanceof NetConnection) {
            return Type.Net;
        }
        if (connection instanceof BluetoothConnection) {
            return Type.Ble;
        }
        if (connection instanceof UsbConnection) {
            return Type.Usb;
        }
        return null;
    }

    public MachineSettings getMachineSettings() {
        return this.settings;
    }

    public abstract String getName();

    public float getOfflinePrintProgress() {
        return this.offlinePrintProgress;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public abstract boolean isMatchMachine(String str);

    public abstract boolean isMatchStatus(String str);

    public boolean isOfflinePrint() {
        return this.isOfflinePrint;
    }

    public boolean isOfflinePrintPaused() {
        return false;
    }

    public boolean isPenUp() {
        return this.penUp;
    }

    public abstract void jog(float f, float f5, float f6, float f7);

    public void offlinePrint(String str) {
    }

    public void onConnected() {
        this.isConnected = true;
        dispatchEvent(new MachineEvent(MachineEvent.TYPE_CONNECTED, this));
    }

    @Override // com.kvenjoy.kdraw.machine.connection.ConnectionListener
    public void onDisconnected() {
        this.isConnected = false;
        this.isOfflinePrint = false;
        this.connection = null;
        dispatchEvent(new MachineEvent(MachineEvent.TYPE_DISCONNECTED, this));
    }

    public void onReceiveMessage(String str) {
        if (!this.isConnected && isMatchMachine(str)) {
            onConnected();
        }
        MachineEvent machineEvent = new MachineEvent(MachineEvent.RECEIVE_MESSAGE, this);
        machineEvent.data = str;
        dispatchEvent(machineEvent);
    }

    public void onSendCommand(String str) {
        addCommandLog(">>> " + str);
    }

    public void pausePrintFile() {
    }

    public abstract void penState(boolean z5);

    public String processCommand(String str) {
        return str;
    }

    public abstract void requestStatus();

    public abstract void reset();

    public void resetWaitParser() {
    }

    public void resumePrintFile() {
    }

    public final void sendCommand(String str) {
        if (!this.isConnected) {
            addCommandLog("没有连接机器");
            return;
        }
        String strProcessCommand = processCommand(str);
        this.connection.sendStringToComm(strProcessCommand + "\n");
        onSendCommand(strProcessCommand);
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public void unlock() {
    }
}
