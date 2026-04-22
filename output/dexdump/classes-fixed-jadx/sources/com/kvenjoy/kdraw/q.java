package com.kvenjoy.kdraw;

import android.widget.CompoundButton;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class q implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2773b;

    public /* synthetic */ q(int i5, Object obj) {
        this.f2772a = i5;
        this.f2773b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        int i5 = this.f2772a;
        Object obj = this.f2773b;
        switch (i5) {
            case 0:
                ((LoginActivity) obj).lambda$onCreate$1(compoundButton, z5);
                break;
            case 1:
                ((MachineFragment) obj).onJogDistanceChange(compoundButton, z5);
                break;
            default:
                ((EditNoteForamtFragment) obj).onMixLinesChanged(compoundButton, z5);
                break;
        }
    }
}
