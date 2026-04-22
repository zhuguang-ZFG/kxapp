package com.hoho.android.usbserial.driver;

import android.hardware.usb.UsbDeviceConnection;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface UsbSerialPort {
    public static final int DATABITS_5 = 5;
    public static final int DATABITS_6 = 6;
    public static final int DATABITS_7 = 7;
    public static final int DATABITS_8 = 8;
    public static final int FLOWCONTROL_NONE = 0;
    public static final int FLOWCONTROL_RTSCTS_IN = 1;
    public static final int FLOWCONTROL_RTSCTS_OUT = 2;
    public static final int FLOWCONTROL_XONXOFF_IN = 4;
    public static final int FLOWCONTROL_XONXOFF_OUT = 8;
    public static final int PARITY_EVEN = 2;
    public static final int PARITY_MARK = 3;
    public static final int PARITY_NONE = 0;
    public static final int PARITY_ODD = 1;
    public static final int PARITY_SPACE = 4;
    public static final int STOPBITS_1 = 1;
    public static final int STOPBITS_1_5 = 3;
    public static final int STOPBITS_2 = 2;

    void close();

    boolean getCD();

    boolean getCTS();

    boolean getDSR();

    boolean getDTR();

    UsbSerialDriver getDriver();

    int getPortNumber();

    boolean getRI();

    boolean getRTS();

    String getSerial();

    void open(UsbDeviceConnection usbDeviceConnection);

    boolean purgeHwBuffers(boolean z5, boolean z6);

    int read(byte[] bArr, int i5);

    void setDTR(boolean z5);

    void setParameters(int i5, int i6, int i7, int i8);

    void setRTS(boolean z5);

    int write(byte[] bArr, int i5);
}
