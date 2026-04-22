package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import m2.a;
import r2.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class FilePck extends UUIDPck {
    public static final int TYPE_CANCEL = 2;
    public static final int TYPE_START = 1;
    public static File cacheFolder;
    public File file;
    public int type;

    public FilePck(int i5) {
        super(i5);
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        super.read(bVar);
        int iE = bVar.e();
        this.type = iE;
        if (iE != 2) {
            throw null;
        }
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        byte[] bArrG;
        super.write(bVar);
        bVar.l(this.type);
        if (this.type != 2) {
            bVar.m(this.file.getName());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                FileInputStream fileInputStream = new FileInputStream(this.file);
                int i5 = c.f4753a;
                b bVar2 = new b();
                byte[] bArr = new byte[128];
                while (true) {
                    try {
                        int i6 = fileInputStream.read(bArr);
                        if (i6 == -1) {
                            break;
                        } else {
                            bVar2.i(i6, bArr);
                        }
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        bArrG = null;
                    }
                    gZIPOutputStream.write(bArrG);
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    bVar.l(byteArray.length);
                    bVar.j(byteArray);
                }
                bVar2.a();
                bArrG = bVar2.g();
                gZIPOutputStream.write(bArrG);
                gZIPOutputStream.close();
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                bVar.l(byteArray2.length);
                bVar.j(byteArray2);
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
    }
}
