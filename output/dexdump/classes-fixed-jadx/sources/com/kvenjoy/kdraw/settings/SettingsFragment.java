package com.kvenjoy.kdraw.settings;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.SmoothScrollView;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SettingsFragment extends BasicFragment {
    private final List<BasicSetHandler> handlers = new ArrayList();
    private SharedPreferences preferences;
    private SmoothScrollView scrollView;
    private View view;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnected$0(int i5) {
        int height = this.scrollView.getChildAt(0).getHeight() - ((this.scrollView.getHeight() - this.scrollView.getPaddingTop()) - this.scrollView.getPaddingBottom());
        if (i5 == 0) {
            this.scrollView.scrollTo(0, height);
        }
        this.scrollView.setSmoothScrollTo(0, i5);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings, viewGroup, false);
        this.view = viewInflate;
        this.scrollView = (SmoothScrollView) viewInflate.findViewById(R.id.scrollView);
        this.preferences = this.homeActivity.getSharedPreferences("settings_activity", 0);
        onServiceConnected();
        return this.view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Iterator<BasicSetHandler> it = this.handlers.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        Storage.flashAll();
        this.preferences.edit().putInt("scroll_pos", this.scrollView.getScrollY()).apply();
        super.onDestroyView();
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public void onServiceConnected() {
        Machine machine = this.homeActivity.getMachine();
        if (machine == null) {
            return;
        }
        this.handlers.add(new MachineSettingsHandler(getContext(), this.view, machine, this.homeActivity));
        this.handlers.add(new SpeedHandler(getContext(), this.view, machine));
        this.handlers.add(new AxesHandler(getContext(), this.view, machine));
        this.handlers.add(new CharsHandler(getContext(), this.view, machine));
        this.handlers.add(new SoftwareHandler(getContext(), this.view, machine, this.homeActivity));
        final int i5 = this.preferences.getInt("scroll_pos", 0);
        this.scrollView.post(new Runnable() { // from class: com.kvenjoy.kdraw.settings.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f2780a.lambda$onServiceConnected$0(i5);
            }
        });
    }
}
