package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import java.io.UnsupportedEncodingException;
import m2.a;
import r2.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class PrintPck extends UUIDPck {
    private boolean error;
    public int repeat;
    public String singleGcode;

    public PrintPck(int i5) {
        super(i5);
    }

    public boolean hasErro() {
        return this.error;
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        super.read(bVar);
        byte bD = bVar.f2962a.d();
        if (bD == 1) {
            this.uuid = bVar.f();
            this.repeat = bVar.e();
        } else if (bD == 0) {
            int iE = bVar.e();
            byte[] bArr = new byte[iE];
            bVar.f2962a.f(iE, bArr);
            try {
                this.singleGcode = new String(bArr, "utf-8");
            } catch (UnsupportedEncodingException e5) {
                e5.printStackTrace();
            }
        }
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        boolean z5;
        super.write(bVar);
        String str = this.uuid;
        int i5 = c.f4753a;
        if (str != null && str.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            bVar.h((byte) 1);
            bVar.m(this.uuid);
            bVar.l(this.repeat);
            return;
        }
        bVar.h((byte) 0);
        try {
            byte[] bytes = this.singleGcode.getBytes("utf-8");
            bVar.l(bytes.length);
            bVar.j(bytes);
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
        }
    }
}
