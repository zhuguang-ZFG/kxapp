package com.kvenjoy.kdraw;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.data.MachineData;
import com.kvenjoy.kdraw.data.MachineType;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SetMachineActivity extends androidx.appcompat.app.i {
    private EditText etName;
    private ArrayAdapter<MachineData> machineAdapter;
    private Spinner spinnerMachine;
    private Spinner spinnerType;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.SetMachineActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ TextView val$tvDesc;

        public AnonymousClass1(TextView textView) {
            this.val$tvDesc = textView;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            TextView textView;
            int i6;
            MachineType machineType = (MachineType) SetMachineActivity.this.spinnerType.getSelectedItem();
            if (machineType == MachineType.Esp32_Grbl) {
                textView = this.val$tvDesc;
                i6 = R.string.esp32_borad_desc;
            } else if (machineType != MachineType.Grbl) {
                this.val$tvDesc.setText(GcodePreprocessorUtils.EMPTY);
                return;
            } else {
                textView = this.val$tvDesc;
                i6 = R.string.grbl_board_desc;
            }
            textView.setText(i6);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            this.val$tvDesc.setText(GcodePreprocessorUtils.EMPTY);
        }
    }

    static {
        StubApp.interface11(1261);
    }

    private void save() {
        MachineData[] machineDataArr = new MachineData[this.machineAdapter.getCount()];
        for (int i5 = 0; i5 < this.machineAdapter.getCount(); i5++) {
            machineDataArr[i5] = this.machineAdapter.getItem(i5);
        }
        Storage.flashStore(machineDataArr);
    }

    public void clickCreate(View view) {
        String string = this.etName.getText().toString();
        if (TextUtils.isEmpty(string)) {
            Toast.makeText(this, R.string.input_machine_name, 0).show();
            return;
        }
        this.machineAdapter.insert(new MachineData(string, (MachineType) this.spinnerType.getSelectedItem(), false), 0);
        save();
        finish();
    }

    public void clickDelete(View view) {
        MachineData machineData = (MachineData) this.spinnerMachine.getSelectedItem();
        if (machineData != null) {
            this.machineAdapter.remove(machineData);
            save();
        }
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);
}
