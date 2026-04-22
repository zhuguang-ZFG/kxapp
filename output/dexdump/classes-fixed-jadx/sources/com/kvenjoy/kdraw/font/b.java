package com.kvenjoy.kdraw.font;

import android.widget.RadioGroup;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.machine.connectFragment.ConnectFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasicFragment f2639b;

    public /* synthetic */ b(BasicFragment basicFragment, int i5) {
        this.f2638a = i5;
        this.f2639b = basicFragment;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i5) {
        int i6 = this.f2638a;
        BasicFragment basicFragment = this.f2639b;
        switch (i6) {
            case 0:
                ((FontFragment) basicFragment).lambda$new$14(radioGroup, i5);
                break;
            default:
                ((ConnectFragment) basicFragment).onConnTypeChange(radioGroup, i5);
                break;
        }
    }
}
