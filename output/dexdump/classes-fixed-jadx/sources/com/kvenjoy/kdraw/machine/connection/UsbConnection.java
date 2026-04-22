package com.kvenjoy.kdraw.machine.connection;

import android.hardware.usb.UsbManager;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UsbConnection extends Connection {
    private final int baud;
    private final UsbSerialPort port;
    private final UsbManager usbManager;

    public UsbConnection(Machine machine, UsbManager usbManager, UsbSerialPort usbSerialPort, int i5) {
        super(machine);
        this.port = usbSerialPort;
        this.baud = i5;
        this.usbManager = usbManager;
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public void close() {
        if (isOpen()) {
            super.close();
            try {
                this.port.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public boolean open() {
        try {
            this.port.open(this.usbManager.openDevice(this.port.getDriver().getDevice()));
            this.port.setParameters(this.baud, 8, 1, 0);
            return super.open();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public int readData() {
        try {
            return this.port.read(this.readBuffer, 0);
        } catch (IOException unused) {
            close();
            return 0;
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public void sendBytes(byte[] bArr) {
        this.port.write(bArr, 0);
    }
}
