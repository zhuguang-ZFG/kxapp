package t2;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w extends CharacterCodingException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4961a;

    public w(String str) {
        this.f4961a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f4961a;
    }
}
