package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.fragment.app.w;
import com.kvenjoy.drawsoft.lib.grbl.Type;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.data.GrblSettings;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.machine.machines.GrblMachine;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.settings.machineSettings.ControllerFragment;
import com.kvenjoy.kdraw.settings.machineSettings.CustomControllerFragment;
import com.kvenjoy.kdraw.settings.machineSettings.StepperControllerFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class MachineSettingsHandler extends BasicSetHandler {
    private final HomeActivity homeActivity;
    private ControllerFragment settingsFragment;
    private final Spinner spinnerPenType;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.settings.MachineSettingsHandler$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type;

        static {
            int[] iArr = new int[Type.valuesCustom().length];
            $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type = iArr;
            try {
                iArr[Type.Stepper.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[Type.Custom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MachineSettingsHandler(Context context, View view, Machine machine, final HomeActivity homeActivity) {
        super(context, view, machine);
        this.homeActivity = homeActivity;
        Spinner spinner = (Spinner) view.findViewById(R.id.spinnerPenType);
        this.spinnerPenType = spinner;
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.settings.MachineSettingsHandler.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
            @Override // android.widget.AdapterView.OnItemSelectedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onItemSelected(AdapterView<?> adapterView, View view2, int i5, long j5) {
                MachineSettingsHandler machineSettingsHandler;
                ControllerFragment stepperControllerFragment;
                Object selectedItem = MachineSettingsHandler.this.spinnerPenType.getSelectedItem();
                if (!(selectedItem instanceof Type)) {
                    return;
                }
                int i6 = AnonymousClass2.$SwitchMap$com$kvenjoy$drawsoft$lib$grbl$Type[((Type) selectedItem).ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        machineSettingsHandler = MachineSettingsHandler.this;
                        stepperControllerFragment = new CustomControllerFragment();
                    }
                    if (MachineSettingsHandler.this.settingsFragment == null) {
                        w supportFragmentManager = homeActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                        aVar.d(MachineSettingsHandler.this.settingsFragment, R.id.viewPenControllerContainer);
                        if (aVar.f1283g) {
                            throw new IllegalStateException("This transaction is already being added to the back stack");
                        }
                        aVar.f1233p.y(aVar, false);
                        return;
                    }
                    return;
                }
                machineSettingsHandler = MachineSettingsHandler.this;
                stepperControllerFragment = new StepperControllerFragment();
                machineSettingsHandler.settingsFragment = stepperControllerFragment;
                if (MachineSettingsHandler.this.settingsFragment == null) {
                }
            }
        });
        if (machine instanceof GrblMachine) {
            GrblSettings grblSettings = (GrblSettings) machine.getMachineSettings();
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item, new Type[]{Type.Stepper, Type.Custom});
            spinner.setAdapter((SpinnerAdapter) arrayAdapter);
            for (int i5 = 0; i5 < arrayAdapter.getCount(); i5++) {
                if (arrayAdapter.getItem(i5) == grblSettings.type) {
                    this.spinnerPenType.setSelection(i5);
                    return;
                }
            }
        }
    }

    @Override // com.kvenjoy.kdraw.settings.BasicSetHandler
    public void destroy() {
        super.destroy();
        if (this.settingsFragment != null) {
            w supportFragmentManager = this.homeActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            aVar.j(this.settingsFragment);
            aVar.f(true);
        }
        MachineSettings machineSettings = this.machine.getMachineSettings();
        if (machineSettings instanceof GrblSettings) {
            ((GrblSettings) machineSettings).type = (Type) this.spinnerPenType.getSelectedItem();
        }
    }
}
