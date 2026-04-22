package com.kvenjoy.kdraw.settings.machineSettings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CustomControllerFragment extends ControllerFragment {
    private EditText etDownCode;
    private EditText etUpCode;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_custom_pen_controller, viewGroup, false);
        this.etUpCode = (EditText) viewInflate.findViewById(R.id.etUpCode);
        this.etDownCode = (EditText) viewInflate.findViewById(R.id.etDownCode);
        this.etUpCode.setText(this.machineSettings.customOffCode);
        this.etDownCode.setText(this.machineSettings.customOnCode);
        return viewInflate;
    }

    @Override // com.kvenjoy.kdraw.settings.machineSettings.ControllerFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.machineSettings.customOffCode = this.etUpCode.getText().toString().trim();
        this.machineSettings.customOnCode = this.etDownCode.getText().toString().trim();
    }
}
