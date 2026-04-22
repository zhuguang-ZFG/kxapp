package com.kvenjoy.kdraw.machine.connection;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BluetoothConnection extends Connection {
    private static final UUID RXTX_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    private final BluetoothDevice device;
    private InputStream inputStream;
    private OutputStream outputStream;
    private BluetoothSocket socket;

    public BluetoothConnection(Machine machine, BluetoothDevice bluetoothDevice) {
        super(machine);
        this.device = bluetoothDevice;
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public void close() {
        if (isOpen()) {
            super.close();
            try {
                this.inputStream.close();
                this.outputStream.close();
                this.socket.close();
            } catch (IOException unused) {
            }
            this.socket = null;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    @SuppressLint({"MissingPermission"})
    public boolean open() {
        try {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = this.device.createRfcommSocketToServiceRecord(RXTX_UUID);
            this.socket = bluetoothSocketCreateRfcommSocketToServiceRecord;
            bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
            this.inputStream = this.socket.getInputStream();
            this.outputStream = this.socket.getOutputStream();
            return super.open();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public int readData() {
        try {
            if (this.inputStream.available() > 0) {
                return this.inputStream.read(this.readBuffer);
            }
            return 0;
        } catch (IOException unused) {
            close();
            return 0;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public void sendBytes(byte[] bArr) throws IOException {
        this.outputStream.write(bArr);
        this.outputStream.flush();
    }
}
