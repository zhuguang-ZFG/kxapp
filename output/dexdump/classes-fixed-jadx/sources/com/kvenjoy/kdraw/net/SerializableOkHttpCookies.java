package com.kvenjoy.kdraw.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import k4.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SerializableOkHttpCookies implements Serializable {
    private static final long serialVersionUID = 1;
    private transient j clientCookies;
    private final transient j cookies;

    public SerializableOkHttpCookies(j jVar) {
        this.cookies = jVar;
    }

    public j getCookies() {
        j jVar = this.cookies;
        j jVar2 = this.clientCookies;
        return jVar2 != null ? jVar2 : jVar;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookies.f3638a);
        objectOutputStream.writeObject(this.cookies.f3639b);
        objectOutputStream.writeLong(this.cookies.f3640c);
        objectOutputStream.writeObject(this.cookies.f3641d);
        objectOutputStream.writeObject(this.cookies.f3642e);
        objectOutputStream.writeBoolean(this.cookies.f);
        objectOutputStream.writeBoolean(this.cookies.f3643g);
        objectOutputStream.writeBoolean(this.cookies.f3645i);
        objectOutputStream.writeBoolean(this.cookies.f3644h);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        String str = (String) objectInputStream.readObject();
        String str2 = (String) objectInputStream.readObject();
        long j5 = objectInputStream.readLong();
        String str3 = (String) objectInputStream.readObject();
        String str4 = (String) objectInputStream.readObject();
        boolean z5 = objectInputStream.readBoolean();
        boolean z6 = objectInputStream.readBoolean();
        boolean z7 = objectInputStream.readBoolean();
        objectInputStream.readBoolean();
        j.a aVar = new j.a();
        if (str != null) {
            if (str.trim().equals(str)) {
                aVar.f3646a = str;
                if (str2 != null) {
                    if (str2.trim().equals(str2)) {
                        aVar.f3647b = str2;
                        if (j5 <= 0) {
                            j5 = Long.MIN_VALUE;
                        }
                        if (j5 > 253402300799999L) {
                            j5 = 253402300799999L;
                        }
                        aVar.f3648c = j5;
                        aVar.f3652h = true;
                        if (z7) {
                            aVar.a(str3, true);
                        } else {
                            aVar.a(str3, false);
                        }
                        if (str4.startsWith("/")) {
                            aVar.f3650e = str4;
                            if (z5) {
                                aVar.f = true;
                            }
                            if (z6) {
                                aVar.f3651g = true;
                            }
                            this.clientCookies = new j(aVar);
                            return;
                        }
                        throw new IllegalArgumentException("path must start with '/'");
                    }
                    throw new IllegalArgumentException("value is not trimmed");
                }
                throw new NullPointerException("value == null");
            }
            throw new IllegalArgumentException("name is not trimmed");
        }
        throw new NullPointerException("name == null");
    }
}
