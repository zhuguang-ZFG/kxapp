package com.kvenjoy.kdraw.machine.connectFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.w;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.machine.MachineFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ConnectFragment extends BasicFragment {
    private BasicConnectFragment currentFragment;
    private RadioButton rbNet;

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new MachineFragment());
        return false;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_connect, viewGroup, false);
        this.rbNet = (RadioButton) viewInflate.findViewById(R.id.rbNet);
        ((RadioGroup) viewInflate.findViewById(R.id.groupCon)).setOnCheckedChangeListener(new com.kvenjoy.kdraw.font.b(this, 1));
        onServiceConnected();
        return viewInflate;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public void onServiceConnected() {
        this.rbNet.setChecked(true);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.currentFragment != null) {
            w supportFragmentManager = this.homeActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            aVar.j(this.currentFragment);
            aVar.f(true);
            this.currentFragment = null;
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnTypeChange(RadioGroup radioGroup, int i5) {
        if (i5 == 2131296778) {
            this.currentFragment = NetConnectFragment.newInstance();
        }
        if (i5 == 2131296763) {
            this.currentFragment = BluetoothConnectFragment.newInstance();
        }
        if (i5 == 2131296785) {
            this.currentFragment = UsbConnectFragment.newInstance();
        }
        w supportFragmentManager = this.homeActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.d(this.currentFragment, R.id.container);
        aVar.f(false);
    }
}
