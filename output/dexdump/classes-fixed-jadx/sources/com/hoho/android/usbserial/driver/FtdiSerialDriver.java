package com.hoho.android.usbserial.driver;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.util.Log;
import androidx.activity.b;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FtdiSerialDriver implements UsbSerialDriver {
    private final UsbDevice mDevice;
    private final UsbSerialPort mPort;

    public enum DeviceType {
        TYPE_BM,
        TYPE_AM,
        TYPE_2232C,
        TYPE_R,
        TYPE_2232H,
        TYPE_4232H
    }

    public class FtdiSerialPort extends CommonUsbSerialPort {
        private static final boolean ENABLE_ASYNC_READS = false;
        public static final int FTDI_DEVICE_IN_REQTYPE = 192;
        public static final int FTDI_DEVICE_OUT_REQTYPE = 64;
        private static final int MODEM_STATUS_HEADER_LENGTH = 2;
        private static final int SIO_MODEM_CTRL_REQUEST = 1;
        private static final int SIO_RESET_PURGE_RX = 1;
        private static final int SIO_RESET_PURGE_TX = 2;
        private static final int SIO_RESET_REQUEST = 0;
        private static final int SIO_RESET_SIO = 0;
        private static final int SIO_SET_BAUD_RATE_REQUEST = 3;
        private static final int SIO_SET_DATA_REQUEST = 4;
        private static final int SIO_SET_FLOW_CTRL_REQUEST = 2;
        public static final int USB_ENDPOINT_IN = 128;
        public static final int USB_ENDPOINT_OUT = 0;
        public static final int USB_READ_TIMEOUT_MILLIS = 5000;
        public static final int USB_RECIP_DEVICE = 0;
        public static final int USB_RECIP_ENDPOINT = 2;
        public static final int USB_RECIP_INTERFACE = 1;
        public static final int USB_RECIP_OTHER = 3;
        public static final int USB_TYPE_CLASS = 0;
        public static final int USB_TYPE_RESERVED = 0;
        public static final int USB_TYPE_STANDARD = 0;
        public static final int USB_TYPE_VENDOR = 0;
        public static final int USB_WRITE_TIMEOUT_MILLIS = 5000;
        private final String TAG;
        private final int mInterface;
        private final int mMaxPacketSize;
        private DeviceType mType;

        public FtdiSerialPort(UsbDevice usbDevice, int i5) {
            super(usbDevice, i5);
            this.TAG = "FtdiSerialDriver";
            this.mInterface = 0;
            this.mMaxPacketSize = 64;
        }

        private long[] convertBaudrate(int i5) {
            int i6 = 24000000 / i5;
            int[] iArr = {0, 3, 2, 4, 1, 5, 6, 7};
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < 2; i10++) {
                int i11 = i6 + i10;
                if (i11 <= 8) {
                    i11 = 8;
                } else {
                    DeviceType deviceType = this.mType;
                    DeviceType deviceType2 = DeviceType.TYPE_AM;
                    if (deviceType != deviceType2 && i11 < 12) {
                        i11 = 12;
                    } else if (i6 < 16) {
                        i11 = 16;
                    } else if (deviceType != deviceType2 && i11 > 131071) {
                        i11 = 131071;
                    }
                }
                int i12 = ((i11 / 2) + 24000000) / i11;
                int i13 = i12 < i5 ? i5 - i12 : i12 - i5;
                if (i10 == 0 || i13 < i7) {
                    i9 = i12;
                    i8 = i11;
                    if (i13 == 0) {
                        break;
                    }
                    i7 = i13;
                }
            }
            long j5 = (i8 >> 3) | (iArr[i8 & 7] << 14);
            if (j5 == 1) {
                j5 = 0;
            } else if (j5 == 16385) {
                j5 = 1;
            }
            long j6 = j5 & 65535;
            DeviceType deviceType3 = this.mType;
            return new long[]{i9, (deviceType3 == DeviceType.TYPE_2232C || deviceType3 == DeviceType.TYPE_2232H || deviceType3 == DeviceType.TYPE_4232H) ? ((j5 >> 8) & 65535 & 65280) | 0 : (j5 >> 16) & 65535, j6};
        }

        private final int filterStatusBytes(byte[] bArr, byte[] bArr2, int i5, int i6) {
            int i7 = i5 % i6;
            int i8 = 0;
            int i9 = (i5 / i6) + (i7 == 0 ? 0 : 1);
            while (i8 < i9) {
                int i10 = i8 == i9 + (-1) ? i7 - 2 : i6 - 2;
                if (i10 > 0) {
                    System.arraycopy(bArr, (i8 * i6) + 2, bArr2, (i6 - 2) * i8, i10);
                }
                i8++;
            }
            return i5 - (i9 * 2);
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public void close() throws IOException {
            UsbDeviceConnection usbDeviceConnection = this.mConnection;
            if (usbDeviceConnection == null) {
                throw new IOException("Already closed");
            }
            try {
                usbDeviceConnection.close();
            } finally {
                this.mConnection = null;
            }
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getCD() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getCTS() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getDSR() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getDTR() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.UsbSerialPort
        public UsbSerialDriver getDriver() {
            return FtdiSerialDriver.this;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getRI() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean getRTS() {
            return false;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public void open(UsbDeviceConnection usbDeviceConnection) throws IOException {
            if (this.mConnection != null) {
                throw new IOException("Already open");
            }
            this.mConnection = usbDeviceConnection;
            for (int i5 = 0; i5 < this.mDevice.getInterfaceCount(); i5++) {
                try {
                    if (!usbDeviceConnection.claimInterface(this.mDevice.getInterface(i5), true)) {
                        throw new IOException("Error claiming interface " + i5);
                    }
                    Log.d(this.TAG, "claimInterface " + i5 + " SUCCESS");
                } catch (Throwable th) {
                    close();
                    this.mConnection = null;
                    throw th;
                }
            }
            reset();
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public int read(byte[] bArr, int i5) {
            int iFilterStatusBytes;
            UsbEndpoint endpoint = this.mDevice.getInterface(0).getEndpoint(0);
            synchronized (this.mReadBufferLock) {
                int iBulkTransfer = this.mConnection.bulkTransfer(endpoint, this.mReadBuffer, Math.min(bArr.length, this.mReadBuffer.length), i5);
                if (iBulkTransfer < 2) {
                    throw new IOException("Expected at least 2 bytes");
                }
                iFilterStatusBytes = filterStatusBytes(this.mReadBuffer, bArr, iBulkTransfer, endpoint.getMaxPacketSize());
            }
            return iFilterStatusBytes;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public void setDTR(boolean z5) {
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public void setRTS(boolean z5) {
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public int write(byte[] bArr, int i5) throws IOException {
            int iMin;
            byte[] bArr2;
            int iBulkTransfer;
            UsbEndpoint endpoint = this.mDevice.getInterface(0).getEndpoint(1);
            int i6 = 0;
            while (i6 < bArr.length) {
                synchronized (this.mWriteBufferLock) {
                    iMin = Math.min(bArr.length - i6, this.mWriteBuffer.length);
                    if (i6 == 0) {
                        bArr2 = bArr;
                    } else {
                        System.arraycopy(bArr, i6, this.mWriteBuffer, 0, iMin);
                        bArr2 = this.mWriteBuffer;
                    }
                    iBulkTransfer = this.mConnection.bulkTransfer(endpoint, bArr2, iMin, i5);
                }
                if (iBulkTransfer <= 0) {
                    throw new IOException("Error writing " + iMin + " bytes at offset " + i6 + " length=" + bArr.length);
                }
                Log.d(this.TAG, "Wrote amtWritten=" + iBulkTransfer + " attempted=" + iMin);
                i6 += iBulkTransfer;
            }
            return i6;
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public boolean purgeHwBuffers(boolean z5, boolean z6) throws IOException {
            int iControlTransfer;
            int iControlTransfer2;
            if (z5 && (iControlTransfer2 = this.mConnection.controlTransfer(64, 0, 1, 0, null, 0, 5000)) != 0) {
                throw new IOException(b.i("Flushing RX failed: result=", iControlTransfer2));
            }
            if (!z6 || (iControlTransfer = this.mConnection.controlTransfer(64, 0, 2, 0, null, 0, 5000)) == 0) {
                return true;
            }
            throw new IOException(b.i("Flushing RX failed: result=", iControlTransfer));
        }

        public void reset() throws IOException {
            int iControlTransfer = this.mConnection.controlTransfer(64, 0, 0, 0, null, 0, 5000);
            if (iControlTransfer != 0) {
                throw new IOException(b.i("Reset failed: result=", iControlTransfer));
            }
            this.mType = DeviceType.TYPE_R;
        }

        private int setBaudRate(int i5) throws IOException {
            long[] jArrConvertBaudrate = convertBaudrate(i5);
            long j5 = jArrConvertBaudrate[0];
            long j6 = jArrConvertBaudrate[1];
            int iControlTransfer = this.mConnection.controlTransfer(64, 3, (int) jArrConvertBaudrate[2], (int) j6, null, 0, 5000);
            if (iControlTransfer == 0) {
                return (int) j5;
            }
            throw new IOException(b.i("Setting baudrate failed: result=", iControlTransfer));
        }

        @Override // com.hoho.android.usbserial.driver.CommonUsbSerialPort, com.hoho.android.usbserial.driver.UsbSerialPort
        public void setParameters(int i5, int i6, int i7, int i8) throws IOException {
            int i9;
            int i10;
            setBaudRate(i5);
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 4) {
                                i9 = i6 | 1024;
                            } else {
                                throw new IllegalArgumentException(b.i("Unknown parity value: ", i8));
                            }
                        } else {
                            i9 = i6 | 768;
                        }
                    } else {
                        i9 = i6 | 512;
                    }
                } else {
                    i9 = i6 | 256;
                }
            } else {
                i9 = i6 | 0;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 == 3) {
                        i10 = i9 | 2048;
                    } else {
                        throw new IllegalArgumentException(b.i("Unknown stopBits value: ", i7));
                    }
                } else {
                    i10 = i9 | 4096;
                }
            } else {
                i10 = i9 | 0;
            }
            int iControlTransfer = this.mConnection.controlTransfer(64, 4, i10, 0, null, 0, 5000);
            if (iControlTransfer == 0) {
            } else {
                throw new IOException(b.i("Setting parameters failed: result=", iControlTransfer));
            }
        }
    }

    public FtdiSerialDriver(UsbDevice usbDevice) {
        this.mDevice = usbDevice;
        this.mPort = new FtdiSerialPort(usbDevice, 0);
    }

    public static Map<Integer, int[]> getSupportedDevices() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(UsbId.VENDOR_FTDI), new int[]{UsbId.FTDI_FT232R, UsbId.FTDI_FT231X});
        return linkedHashMap;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialDriver
    public UsbDevice getDevice() {
        return this.mDevice;
    }

    @Override // com.hoho.android.usbserial.driver.UsbSerialDriver
    public List<UsbSerialPort> getPorts() {
        return Collections.singletonList(this.mPort);
    }
}
