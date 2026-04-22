package com.kvenjoy.kdraw.settings.machineSettings;

import android.content.Context;
import androidx.fragment.app.Fragment;
import c4.a;
import c4.d;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.events.MainEvent;
import com.kvenjoy.kdraw.gcode.sender.b;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class ControllerFragment extends Fragment {
    private final d eventListener = new b(2, this);
    private HomeActivity homeActivity;
    protected MachineSettings machineSettings;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(a aVar) {
        if ((aVar instanceof MainEvent) && Objects.equals(((MainEvent) aVar).getType(), MainEvent.SERVICE_CONNECTED_TYPE)) {
            this.machineSettings = this.homeActivity.getMachine().getMachineSettings();
            init();
        }
    }

    public void init() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        HomeActivity homeActivity = (HomeActivity) context;
        this.homeActivity = homeActivity;
        if (homeActivity.getMachine() == null) {
            this.homeActivity.getEventDispatcher().addEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
        } else {
            this.machineSettings = this.homeActivity.getMachine().getMachineSettings();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        HomeActivity homeActivity = this.homeActivity;
        if (homeActivity == null || !homeActivity.getEventDispatcher().hasEventListener(MainEvent.SERVICE_CONNECTED_TYPE)) {
            return;
        }
        this.homeActivity.getEventDispatcher().removeEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
    }
}
