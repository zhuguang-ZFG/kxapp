package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2565a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2567d;

    public /* synthetic */ b(int i5, Object obj, Object obj2) {
        this.f2565a = i5;
        this.f2566c = obj;
        this.f2567d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2565a;
        Object obj = this.f2567d;
        Object obj2 = this.f2566c;
        switch (i6) {
            case 0:
                ((BasicFragment) obj2).lambda$createPaths$1((BasicRenderView) obj, dialogInterface, i5);
                break;
            case 1:
                ((BasicFragment) obj2).lambda$alertSelectFont$0((String) obj, dialogInterface, i5);
                break;
            default:
                ((VersionUpdate) obj2).lambda$checkUpdate$1((Properties) obj, dialogInterface, i5);
                break;
        }
    }
}
