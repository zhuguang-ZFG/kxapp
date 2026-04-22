package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.kvenjoy.drawsoft.lib.data.AxesData;
import com.kvenjoy.drawsoft.lib.data.Position;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class AxesHandler extends BasicSetHandler {
    private final AxesData axesData;
    private final CheckBox cbLockAxes;
    private final CheckBox cbRevX;
    private final CheckBox cbRevY;
    private final CheckBox cbSwapXY;
    private final Spinner spinnerPosition;

    public AxesHandler(Context context, View view, Machine machine) {
        super(context, view, machine);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.cbRevX);
        this.cbRevX = checkBox;
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.cbRevY);
        this.cbRevY = checkBox2;
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.cbSwapXY);
        this.cbSwapXY = checkBox3;
        Spinner spinner = (Spinner) view.findViewById(R.id.spinnerAxesPosition);
        this.spinnerPosition = spinner;
        int i5 = 0;
        view.findViewById(R.id.btnResetAxes).setOnClickListener(new a(i5, this));
        AxesData axesData = (AxesData) Storage.getStore(AxesData.class);
        this.axesData = axesData;
        checkBox.setChecked(axesData.xAxeRev);
        checkBox2.setChecked(axesData.yAxeRev);
        checkBox3.setChecked(axesData.revxy);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item, Position.valuesCustom());
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        while (true) {
            if (i5 >= arrayAdapter.getCount()) {
                break;
            }
            if (((Position) arrayAdapter.getItem(i5)) == this.axesData.pos) {
                this.spinnerPosition.setSelection(i5);
                break;
            }
            i5++;
        }
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.cbLockCoord);
        this.cbLockAxes = checkBox4;
        checkBox4.setChecked(this.axesData.lock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickReset(View view) {
        this.cbRevX.setChecked(false);
        this.cbRevY.setChecked(false);
        this.cbSwapXY.setChecked(false);
        this.cbLockAxes.setChecked(false);
        this.spinnerPosition.setSelection(0);
    }

    @Override // com.kvenjoy.kdraw.settings.BasicSetHandler
    public void destroy() {
        super.destroy();
        this.axesData.xAxeRev = this.cbRevX.isChecked();
        this.axesData.yAxeRev = this.cbRevY.isChecked();
        this.axesData.revxy = this.cbSwapXY.isChecked();
        this.axesData.pos = (Position) this.spinnerPosition.getSelectedItem();
        this.axesData.lock = this.cbLockAxes.isChecked();
    }
}
