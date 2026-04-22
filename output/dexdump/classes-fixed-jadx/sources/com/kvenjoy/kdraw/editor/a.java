package com.kvenjoy.kdraw.editor;

import com.kvenjoy.kdraw.machine.WifiSettingsActivity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2582a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2584d;

    public /* synthetic */ a(int i5, Object obj, Object obj2) {
        this.f2582a = i5;
        this.f2583c = obj;
        this.f2584d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f2582a;
        Object obj = this.f2584d;
        Object obj2 = this.f2583c;
        switch (i5) {
            case 0:
                ((CloudSettingsDialog) obj2).lambda$doRegister$2(obj);
                break;
            default:
                ((WifiSettingsActivity) obj2).lambda$new$4((String) obj);
                break;
        }
    }
}
