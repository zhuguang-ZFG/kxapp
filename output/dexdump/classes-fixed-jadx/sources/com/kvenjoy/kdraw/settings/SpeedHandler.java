package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class SpeedHandler extends BasicSetHandler {
    private final EditText etDownPenTime;
    private final EditText etDrawSpeed;
    private final EditText etJogSpeed;
    private final EditText etUpPenTime;
    private final MachineSettings machineSettings;

    public SpeedHandler(Context context, View view, Machine machine) {
        super(context, view, machine);
        EditText editText = (EditText) view.findViewById(R.id.etDrawSpeed);
        this.etDrawSpeed = editText;
        EditText editText2 = (EditText) view.findViewById(R.id.etJogSpeed);
        this.etJogSpeed = editText2;
        EditText editText3 = (EditText) view.findViewById(R.id.etDownPenTime);
        this.etDownPenTime = editText3;
        EditText editText4 = (EditText) view.findViewById(R.id.etUpPenTime);
        this.etUpPenTime = editText4;
        MachineSettings machineSettings = machine.getMachineSettings();
        this.machineSettings = machineSettings;
        editText.setText(String.valueOf(machineSettings.feedRate));
        editText2.setText(String.valueOf(machineSettings.jogSpeed));
        editText3.setText(String.valueOf(machineSettings.toolOnDelay));
        editText4.setText(String.valueOf(machineSettings.toolOffDelay));
    }

    @Override // com.kvenjoy.kdraw.settings.BasicSetHandler
    public void destroy() {
        super.destroy();
        this.machineSettings.feedRate = Utils.getIntValue(this.etDrawSpeed);
        this.machineSettings.jogSpeed = Utils.getIntValue(this.etJogSpeed);
        this.machineSettings.toolOnDelay = Utils.getFloatValue(this.etDownPenTime);
        this.machineSettings.toolOffDelay = Utils.getFloatValue(this.etUpPenTime);
    }
}
