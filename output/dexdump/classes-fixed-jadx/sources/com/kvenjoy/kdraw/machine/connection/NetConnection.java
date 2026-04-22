package com.kvenjoy.kdraw.machine.connection;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetConnection extends Connection {
    private final String address;
    private Socket client;
    private InputStream inputStream;
    private OutputStream outputStream;
    private final int port;

    public NetConnection(ConnectionListener connectionListener, String str, int i5) {
        super(connectionListener);
        this.address = str;
        this.port = i5;
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public void close() {
        if (isOpen()) {
            super.close();
            try {
                this.client.shutdownInput();
                this.client.shutdownOutput();
                this.client.close();
                this.inputStream.close();
                this.outputStream.close();
            } catch (IOException unused) {
            }
            this.client = null;
            this.outputStream = null;
            this.inputStream = null;
        }
    }

    public String getAddress() {
        return this.address;
    }

    @Override // com.kvenjoy.kdraw.machine.connection.Connection
    public boolean open() {
        Socket socket = new Socket();
        this.client = socket;
        try {
            socket.connect(new InetSocketAddress(this.address, this.port), 10000);
            this.inputStream = this.client.getInputStream();
            this.outputStream = this.client.getOutputStream();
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
