package com.kvenjoy.kdraw.settings.machineSettings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.GrblSettings;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.settings.machineSettings.StepperControllerFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class StepperControllerFragment extends ControllerFragment {
    private CheckBox cbEnableLongMove;
    private EditText etLongPenUpPos;
    private EditText etMinLong;
    private EditText etPenDownPos;
    private EditText etPenMoveSpeed;
    private EditText etPenUpPos;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(CompoundButton compoundButton, boolean z5) {
        this.etLongPenUpPos.setEnabled(z5);
        this.etMinLong.setEnabled(z5);
    }

    @Override // com.kvenjoy.kdraw.settings.machineSettings.ControllerFragment
    public void init() {
        MachineSettings machineSettings = this.machineSettings;
        if (machineSettings == null) {
            return;
        }
        if (machineSettings instanceof GrblSettings) {
            GrblSettings grblSettings = (GrblSettings) machineSettings;
            this.etPenUpPos.setText(String.valueOf(grblSettings.zOff));
            this.etPenDownPos.setText(String.valueOf(grblSettings.zOn));
            this.etPenMoveSpeed.setText(String.valueOf(grblSettings.zSpeed));
        }
        final int i5 = 2;
        this.cbEnableLongMove.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kvenjoy.kdraw.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i6 = i5;
                Object obj = this;
                switch (i6) {
                    case 0:
                        ((LoginActivity) obj).lambda$onCreate$0(compoundButton, z5);
                        break;
                    case 1:
                        ((LoginActivity) obj).lambda$onCreate$3(compoundButton, z5);
                        break;
                    default:
                        ((StepperControllerFragment) obj).lambda$init$0(compoundButton, z5);
                        break;
                }
            }
        });
        this.cbEnableLongMove.setChecked(this.machineSettings.enableLongPenUp);
        this.etLongPenUpPos.setEnabled(this.machineSettings.enableLongPenUp);
        this.etMinLong.setEnabled(this.machineSettings.enableLongPenUp);
        this.etLongPenUpPos.setText(String.valueOf(this.machineSettings.longPenUpMM));
        this.etMinLong.setText(String.valueOf(this.machineSettings.longMoveDist));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_stepper_controller, viewGroup, false);
        this.etPenUpPos = (EditText) viewInflate.findViewById(R.id.etPenUpPos);
        this.etPenDownPos = (EditText) viewInflate.findViewById(R.id.etPenDownPos);
        this.etPenMoveSpeed = (EditText) viewInflate.findViewById(R.id.etPenMoveSpeed);
        this.cbEnableLongMove = (CheckBox) viewInflate.findViewById(R.id.cbEnableLongMove);
        this.etLongPenUpPos = (EditText) viewInflate.findViewById(R.id.etLongPenUpPos);
        this.etMinLong = (EditText) viewInflate.findViewById(R.id.etMinLong);
        init();
        return viewInflate;
    }

    @Override // com.kvenjoy.kdraw.settings.machineSettings.ControllerFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        MachineSettings machineSettings = this.machineSettings;
        if (machineSettings instanceof GrblSettings) {
            GrblSettings grblSettings = (GrblSettings) machineSettings;
            grblSettings.zOff = Utils.getFloatValue(this.etPenUpPos);
            grblSettings.zOn = Utils.getFloatValue(this.etPenDownPos);
            grblSettings.zSpeed = Utils.getIntValue(this.etPenMoveSpeed);
        }
        this.machineSettings.enableLongPenUp = this.cbEnableLongMove.isChecked();
        MachineSettings machineSettings2 = this.machineSettings;
        if (machineSettings2.enableLongPenUp) {
            machineSettings2.longPenUpMM = Utils.getFloatValue(this.etLongPenUpPos);
            this.machineSettings.longMoveDist = Utils.getFloatValue(this.etMinLong);
        }
    }
}
