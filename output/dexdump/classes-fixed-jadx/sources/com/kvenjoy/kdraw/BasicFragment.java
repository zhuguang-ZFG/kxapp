package com.kvenjoy.kdraw;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.h;
import androidx.fragment.app.Fragment;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.events.MainEvent;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.gcode.GcodeGeneratorFactory;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BasicFragment extends Fragment {
    private final c4.d eventListener = new c4.d() { // from class: com.kvenjoy.kdraw.c
        @Override // c4.d
        public final void onEvent(c4.a aVar) {
            this.f2570a.lambda$new$4(aVar);
        }
    };
    private GcodeCreaterDialog gcodeCreaterDialog;
    protected HomeActivity homeActivity;

    private void createPaths(final BasicRenderView basicRenderView, final boolean z5) {
        this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: com.kvenjoy.kdraw.e
            @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
            public final void onConnected(HomeActivity homeActivity) {
                this.f2577a.lambda$createPaths$3(z5, basicRenderView, homeActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertSelectFont$0(String str, DialogInterface dialogInterface, int i5) {
        dialogInterface.dismiss();
        if (i5 == -1) {
            this.homeActivity.selectButton(R.id.menu_fonts, str);
        } else {
            onBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPaths$1(BasicRenderView basicRenderView, DialogInterface dialogInterface, int i5) {
        createPaths(basicRenderView, i5 == -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPaths$2(HomeActivity homeActivity, List list) {
        if (!list.isEmpty()) {
            homeActivity.getBinder().print((List<File>) list, getParentFragmentManager());
        }
        this.gcodeCreaterDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPaths$3(boolean z5, BasicRenderView basicRenderView, HomeActivity homeActivity) {
        Machine machine = homeActivity.getMachine();
        ArrayList arrayList = new ArrayList();
        if (z5) {
            for (int i5 = 0; i5 < basicRenderView.totalPages(); i5++) {
                arrayList.add(GcodeGeneratorFactory.createGcodeGenerator(machine, basicRenderView.applyPaths(basicRenderView.getPagePaths(i5), i5)));
            }
        } else {
            arrayList.add(GcodeGeneratorFactory.createGcodeGenerator(machine, basicRenderView.getPaths()));
        }
        GcodeCreaterDialog gcodeCreaterDialog = new GcodeCreaterDialog(arrayList, false, new d(this, homeActivity));
        this.gcodeCreaterDialog = gcodeCreaterDialog;
        gcodeCreaterDialog.show(getParentFragmentManager(), "gcode creater");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(c4.a aVar) {
        if ((aVar instanceof MainEvent) && Objects.equals(((MainEvent) aVar).getType(), MainEvent.SERVICE_CONNECTED_TYPE)) {
            onServiceConnected();
        }
    }

    public void createPaths(BasicRenderView basicRenderView) {
        int i5 = 0;
        if (basicRenderView.totalPages() > 1) {
            Utils.showChooseDialog(this.homeActivity, R.string.multi_create_paths_tips, new b(i5, this, basicRenderView));
        } else if (basicRenderView.hasPaths()) {
            createPaths(basicRenderView, false);
        } else {
            Toast.makeText(this.homeActivity, R.string.no_paths, 0).show();
        }
    }

    public HomeActivity getHomeActivity() {
        return this.homeActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        HomeActivity homeActivity = (HomeActivity) context;
        this.homeActivity = homeActivity;
        if (homeActivity.getMachine() == null) {
            this.homeActivity.getEventDispatcher().addEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
        }
    }

    public boolean onBack() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView = new TextView(this.homeActivity);
        textView.setText("功能开发中……");
        return textView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.homeActivity.getEventDispatcher().removeEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
        this.homeActivity = null;
        GcodeCreaterDialog gcodeCreaterDialog = this.gcodeCreaterDialog;
        if (gcodeCreaterDialog == null || !gcodeCreaterDialog.isVisible()) {
            return;
        }
        this.gcodeCreaterDialog.dismissAllowingStateLoss();
        this.gcodeCreaterDialog = null;
    }

    public void onServiceConnected() {
    }

    public void alertSelectFont(String str) {
        h.a aVar = new h.a(this.homeActivity, R.style.AlertDialogStyle);
        aVar.f201a.f180n = false;
        aVar.b(R.string.no_selected_font);
        aVar.f(R.string.tips);
        b bVar = new b(1, this, str);
        aVar.e(R.string.ok, bVar);
        aVar.d(R.string.cancel, bVar);
        aVar.a().show();
    }
}
