package com.kvenjoy.kdraw.machine.connection;

import d4.b;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class Connection {
    private static final String LINE_TER = "\n";
    private static final String TAG = "com.kvenjoy.kdraw.machine.connection.Connection";
    private final ConnectionListener listener;
    private Thread readThread;
    protected boolean connected = false;
    protected final b inputBuffer = new b();
    protected final b outputBuffer = new b();
    private final LinkedBlockingDeque<String> readCommandQueue = new LinkedBlockingDeque<>();
    protected final byte[] readBuffer = new byte[128];
    private boolean flashData = false;
    private final Pattern pattern = Pattern.compile(LINE_TER);

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.connection.Connection$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public class ReadThread extends Thread {
        private ReadThread() {
        }

        public /* synthetic */ ReadThread(Connection connection, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                Connection connection = Connection.this;
                if (!connection.connected) {
                    return;
                }
                try {
                    Connection.this.listener.onReceiveMessage((String) connection.readCommandQueue.take());
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public class StreamThread extends Thread {
        private StreamThread() {
        }

        public /* synthetic */ StreamThread(Connection connection, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                Connection connection = Connection.this;
                if (!connection.connected) {
                    return;
                }
                int data = connection.readData();
                if (data > 0) {
                    Connection.this.dataAvailable(data);
                }
            }
        }
    }

    public class WriteThread extends Thread {
        private WriteThread() {
        }

        public /* synthetic */ WriteThread(Connection connection, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                Connection connection = Connection.this;
                if (!connection.connected) {
                    return;
                }
                synchronized (connection.outputBuffer) {
                    if (Connection.this.flashData) {
                        int iB = Connection.this.outputBuffer.b();
                        byte[] bArr = new byte[iB];
                        Connection.this.outputBuffer.c();
                        b bVar = Connection.this.outputBuffer;
                        bVar.getClass();
                        bVar.f2962a.f(iB + 0, bArr);
                        b bVar2 = Connection.this.outputBuffer;
                        bVar2.f2962a.b();
                        bVar2.f2962a.l(0);
                        try {
                            Connection.this.sendBytes(bArr);
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            Connection.this.close();
                        }
                        Connection.this.flashData = false;
                    }
                }
            }
        }
    }

    public Connection(ConnectionListener connectionListener) {
        this.listener = connectionListener;
    }

    public synchronized void dataAvailable(int i5) {
        if (i5 <= 0) {
            return;
        }
        this.inputBuffer.i(i5, this.readBuffer);
        int iB = this.inputBuffer.b();
        byte[] bArr = new byte[iB];
        this.inputBuffer.c();
        b bVar = this.inputBuffer;
        bVar.getClass();
        int iEnd = 0;
        bVar.f2962a.f(iB - 0, bArr);
        b bVar2 = this.inputBuffer;
        bVar2.f2962a.b();
        bVar2.f2962a.l(0);
        String str = new String(bArr);
        Matcher matcher = this.pattern.matcher(str);
        while (matcher.find()) {
            String strTrim = str.substring(iEnd, matcher.start()).trim();
            if (strTrim.length() > 0) {
                this.readCommandQueue.add(strTrim);
            }
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            this.inputBuffer.j(str.substring(iEnd).getBytes());
        }
    }

    public void flush() {
        synchronized (this.outputBuffer) {
            this.flashData = true;
        }
    }

    public boolean isOpen() {
        return this.connected;
    }

    public boolean open() {
        this.connected = true;
        AnonymousClass1 anonymousClass1 = null;
        ReadThread readThread = new ReadThread(this, anonymousClass1);
        this.readThread = readThread;
        readThread.setName("Read Thread");
        this.readThread.start();
        WriteThread writeThread = new WriteThread(this, anonymousClass1);
        writeThread.setName("Write Thread");
        writeThread.start();
        StreamThread streamThread = new StreamThread(this, anonymousClass1);
        streamThread.setName("Stream Thread");
        streamThread.start();
        this.listener.connectCheckMachineType();
        return true;
    }

    public abstract int readData();

    public void sendByteImmediately(byte b6) {
        synchronized (this.outputBuffer) {
            this.outputBuffer.h(b6);
        }
        flush();
    }

    public abstract void sendBytes(byte[] bArr);

    public void sendStringToComm(String str) {
        synchronized (this.outputBuffer) {
            this.outputBuffer.j(str.getBytes());
        }
        flush();
    }

    public void close() {
        if (isOpen()) {
            this.connected = false;
            this.listener.onDisconnected();
            b bVar = this.inputBuffer;
            bVar.f2962a.b();
            bVar.f2962a.l(0);
            b bVar2 = this.outputBuffer;
            bVar2.f2962a.b();
            bVar2.f2962a.l(0);
            this.readCommandQueue.clear();
            this.readThread.interrupt();
        }
    }
}
