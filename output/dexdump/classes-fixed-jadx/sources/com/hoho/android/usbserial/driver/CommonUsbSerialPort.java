package com.hoho.android.usbserial.driver;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
abstract class CommonUsbSerialPort implements UsbSerialPort {
    public static final int DEFAULT_READ_BUFFER_SIZE = 16384;
    public static final int DEFAULT_WRITE_BUFFER_SIZE = 16384;
    protected final UsbDevice mDevice;
    protected final int mPortNumber;
    protected UsbDeviceConnection mConnection = null;
    protected final Object mReadBufferLock = new Object();
    protected final Object mWriteBufferLock = new Object();
    protected byte[] mReadBuffer = new byte[16384];
    protected byte[] mWriteBuffer = new byte[16384];

    public CommonUsbSerialPort(UsbDevice usbDevice, int i5) {
        this.mDevice = usbDevice;
        this.mPortNumber = i5;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract void close();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getCD();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getCTS();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getDSR();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getDTR();

    public final UsbDevice getDevice() {
        return this.mDevice;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public int getPortNumber() {
        return this.mPortNumber;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getRI();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract boolean getRTS();

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public String getSerial() {
        return this.mConnection.getSerial();
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract void open(UsbDeviceConnection usbDeviceConnection);

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public boolean purgeHwBuffers(boolean z5, boolean z6) {
        return (z5 || z6) ? false : true;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract int read(byte[] bArr, int i5);

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract void setDTR(boolean z5);

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract void setParameters(int i5, int i6, int i7, int i8);

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract void setRTS(boolean z5);

    public final void setReadBufferSize(int i5) {
        synchronized (this.mReadBufferLock) {
            if (i5 == this.mReadBuffer.length) {
                return;
            }
            this.mReadBuffer = new byte[i5];
        }
    }

    public final void setWriteBufferSize(int i5) {
        synchronized (this.mWriteBufferLock) {
            if (i5 == this.mWriteBuffer.length) {
                return;
            }
            this.mWriteBuffer = new byte[i5];
        }
    }

    public String toString() {
        return String.format("<%s device_name=%s device_id=%s port_number=%s>", getClass().getSimpleName(), this.mDevice.getDeviceName(), Integer.valueOf(this.mDevice.getDeviceId()), Integer.valueOf(this.mPortNumber));
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialPort
    public abstract int write(byte[] bArr, int i5);
}
