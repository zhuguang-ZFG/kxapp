package com.kvenjoy.kdraw.imageMath;

import com.kvenjoy.drawsoft.lib.font.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LinesPath {
    private boolean canceled = false;
    private final int height;
    private byte[] image;
    private int toolSize;
    private final int width;

    public LinesPath(byte[] bArr, int i5, int i6) {
        this.image = bArr;
        this.width = i5;
        this.height = bArr.length / i5;
        this.toolSize = i6;
        if (i6 <= 0) {
            this.toolSize = 1;
        }
    }

    public void cancel() {
        this.canceled = true;
    }

    public void dispose() {
        this.image = null;
        this.canceled = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r4 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r4.k(r7, r3);
        r0.add(r4);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r5 = !r5;
        r3 = r3 + r10.toolSize;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<j> horizontalScan() {
        ArrayList arrayList = new ArrayList();
        j jVar = null;
        int i5 = 0;
        boolean z5 = false;
        while (i5 < this.height) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int i8 = this.width;
                if (i6 >= i8) {
                    break;
                }
                if (this.canceled) {
                    return arrayList;
                }
                i7 = z5 ? (i8 - 1) - i6 : i6;
                if (this.image[(i8 * i5) + i7] == 1) {
                    if (jVar == null) {
                        jVar = new j();
                        jVar.l(i7, i5);
                    }
                } else if (jVar != null) {
                    jVar.k(i7, i5);
                    arrayList.add(jVar);
                    jVar = null;
                }
                i6++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r4 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        r4.k(r3, r7);
        r0.add(r4);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        r5 = !r5;
        r3 = r3 + r10.toolSize;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<j> verticalScan() {
        ArrayList arrayList = new ArrayList();
        j jVar = null;
        int i5 = 0;
        boolean z5 = false;
        while (i5 < this.width) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int i8 = this.height;
                if (i6 >= i8) {
                    break;
                }
                if (this.canceled) {
                    return arrayList;
                }
                i7 = z5 ? (i8 - 1) - i6 : i6;
                if (this.image[(this.width * i7) + i5] == 1) {
                    if (jVar == null) {
                        jVar = new j();
                        jVar.l(i5, i7);
                    }
                } else if (jVar != null) {
                    jVar.k(i5, i7);
                    arrayList.add(jVar);
                    jVar = null;
                }
                i6++;
            }
        }
        return arrayList;
    }
}
