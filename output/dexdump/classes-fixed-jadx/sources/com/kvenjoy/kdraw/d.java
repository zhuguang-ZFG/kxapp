package com.kvenjoy.kdraw;

import androidx.fragment.app.Fragment;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment;
import com.kvenjoy.kdraw.machine.connection.Connection;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class d implements GcodeCreaterDialog.Callback, BasicConnectFragment.ConnectAsyncTask.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f2573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2574d;

    public /* synthetic */ d(Fragment fragment, Object obj) {
        this.f2573c = fragment;
        this.f2574d = obj;
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment.ConnectAsyncTask.Callback
    public final void call(boolean z5) {
        ((BasicConnectFragment) this.f2573c).lambda$connect$0((Connection) this.f2574d, z5);
    }

    @Override // com.kvenjoy.kdraw.gcode.GcodeCreaterDialog.Callback
    public final void onComplete(List list) {
        ((BasicFragment) this.f2573c).lambda$createPaths$2((HomeActivity) this.f2574d, list);
    }
}
