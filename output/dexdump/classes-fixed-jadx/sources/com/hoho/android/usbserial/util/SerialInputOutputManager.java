package com.hoho.android.usbserial.util;

import android.util.Log;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SerialInputOutputManager implements Runnable {
    private static final int BUFSIZ = 128;
    private static final boolean DEBUG = false;
    private static final int READ_WAIT_MILLIS = 0;
    private static final String TAG = "SerialInputOutputManager";
    private final UsbSerialPort mDriver;
    private Listener mListener;
    private final ByteBuffer mReadBuffer;
    private State mState;
    private final ByteBuffer mWriteBuffer;

    public interface Listener {
        void onNewData(byte[] bArr);

        void onRunError(Exception exc);
    }

    public enum State {
        STOPPED,
        RUNNING,
        STOPPING
    }

    public SerialInputOutputManager(UsbSerialPort usbSerialPort) {
        this(usbSerialPort, null);
    }

    public SerialInputOutputManager(UsbSerialPort usbSerialPort, Listener listener) {
        this.mReadBuffer = ByteBuffer.allocate(128);
        this.mWriteBuffer = ByteBuffer.allocate(128);
        this.mState = State.STOPPED;
        this.mDriver = usbSerialPort;
        this.mListener = listener;
    }

    private synchronized State getState() {
        return this.mState;
    }

    private void step() {
        byte[] bArr;
        int i5 = this.mDriver.read(this.mReadBuffer.array(), 0);
        if (i5 > 0) {
            Listener listener = getListener();
            if (listener != null) {
                byte[] bArr2 = new byte[i5];
                this.mReadBuffer.get(bArr2, 0, i5);
                listener.onNewData(bArr2);
            }
            this.mReadBuffer.clear();
        }
        synchronized (this.mWriteBuffer) {
            int iPosition = this.mWriteBuffer.position();
            if (iPosition > 0) {
                bArr = new byte[iPosition];
                this.mWriteBuffer.rewind();
                this.mWriteBuffer.get(bArr, 0, iPosition);
                this.mWriteBuffer.clear();
            } else {
                bArr = null;
            }
        }
        if (bArr != null) {
            this.mDriver.write(bArr, 0);
        }
    }

    public synchronized Listener getListener() {
        return this.mListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            if (getState() != State.STOPPED) {
                throw new IllegalStateException("Already running.");
            }
            this.mState = State.RUNNING;
        }
        Log.i(TAG, "Running ..");
        while (getState() == State.RUNNING) {
            try {
                try {
                    step();
                } catch (Exception e5) {
                    String str = TAG;
                    Log.w(str, "Run ending due to exception: " + e5.getMessage(), e5);
                    Listener listener = getListener();
                    if (listener != null) {
                        listener.onRunError(e5);
                    }
                    synchronized (this) {
                        this.mState = State.STOPPED;
                        Log.i(str, "Stopped.");
                        return;
                    }
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.mState = State.STOPPED;
                    Log.i(TAG, "Stopped.");
                    throw th;
                }
            }
        }
        String str2 = TAG;
        Log.i(str2, "Stopping mState=" + getState());
        synchronized (this) {
            this.mState = State.STOPPED;
            Log.i(str2, "Stopped.");
        }
    }

    public synchronized void setListener(Listener listener) {
        this.mListener = listener;
    }

    public synchronized void stop() {
        if (getState() == State.RUNNING) {
            Log.i(TAG, "Stop requested");
            this.mState = State.STOPPING;
        }
    }

    public void writeAsync(byte[] bArr) {
        synchronized (this.mWriteBuffer) {
            this.mWriteBuffer.put(bArr);
        }
    }
}
