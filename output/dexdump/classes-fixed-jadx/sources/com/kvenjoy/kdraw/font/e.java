package com.kvenjoy.kdraw.font;

import android.widget.CompoundButton;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class e implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasicFragment f2645b;

    public /* synthetic */ e(BasicFragment basicFragment, int i5) {
        this.f2644a = i5;
        this.f2645b = basicFragment;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        int i5 = this.f2644a;
        BasicFragment basicFragment = this.f2645b;
        switch (i5) {
            case 0:
                ((FontFragment) basicFragment).lambda$onCreateView$1(compoundButton, z5);
                break;
            default:
                ((EditGridFormatFragment) basicFragment).lambda$onCreateView$0(compoundButton, z5);
                break;
        }
    }
}
