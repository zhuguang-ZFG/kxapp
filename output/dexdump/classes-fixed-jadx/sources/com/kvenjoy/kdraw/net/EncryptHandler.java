package com.kvenjoy.kdraw.net;

import d4.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EncryptHandler {
    private static int[] concatKey(int[] iArr) {
        int[] iArr2 = new int[16];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            iArr2[i5] = iArr[i5] ^ "lindkkulovelliby".charAt(i5);
        }
        return iArr2;
    }

    public static b decrypt(int[] iArr, int[] iArr2) {
        return n2.a.c(iArr, concatKey(iArr2));
    }

    public static byte[] encrypt(int[] iArr, int[] iArr2) {
        return n2.a.d(iArr, concatKey(iArr2)).g();
    }
}
