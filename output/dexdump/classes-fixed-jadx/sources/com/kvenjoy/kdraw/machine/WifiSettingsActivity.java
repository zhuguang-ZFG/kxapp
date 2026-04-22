package com.kvenjoy.kdraw.machine;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.events.StreamSenderEvent;
import com.kvenjoy.kdraw.gcode.sender.CommandsSender;
import com.kvenjoy.kdraw.gcode.sender.ListCommandsProvider;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class WifiSettingsActivity extends androidx.appcompat.app.i implements ServiceConnection {
    private ArrayAdapter<String> apAdapter;
    private CoreService.CoreServiceBinder binder;
    private Button btnOk;
    private EditText etPassword;
    private Spinner spinnerWifi;
    private TextView tvIp;
    private final List<String> apList = new ArrayList();
    private final c4.d messageListener = new com.kvenjoy.kdraw.gcode.sender.a(2, this);

    static {
        StubApp.interface11(1526);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(String str) {
        if (str.matches("((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})(\\.((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})){3}")) {
            this.tvIp.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(String str) {
        if (str.startsWith("Connected with")) {
            this.tvIp.setText(str.replace("Connected with", GcodePreprocessorUtils.EMPTY).trim());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6() {
        this.apAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$7(c4.a aVar) {
        Runnable cVar;
        MachineEvent machineEvent = (MachineEvent) aVar;
        int i5 = 1;
        if (Objects.equals(machineEvent.getType(), MachineEvent.RECEIVE_MESSAGE)) {
            cVar = new com.kvenjoy.kdraw.editor.a(i5, this, (String) machineEvent.data);
        } else {
            if (!Objects.equals(machineEvent.getType(), MachineEvent.ESP_MSG)) {
                if (machineEvent.getType().equals(MachineEvent.JSON)) {
                    try {
                        JSONArray jSONArray = new JSONObject((String) machineEvent.data).getJSONArray("AP_LIST");
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            String string = jSONArray.getJSONObject(i6).getString("SSID");
                            if (!this.apList.contains(string)) {
                                this.apList.add(string);
                            }
                        }
                    } catch (JSONException e5) {
                        e5.printStackTrace();
                    }
                    runOnUiThread(new l(this, i5));
                    return;
                }
                return;
            }
            cVar = new com.kvenjoy.kdraw.font.c(i5, this, (String) machineEvent.data);
        }
        runOnUiThread(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        this.btnOk.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(c4.a aVar) {
        runOnUiThread(new l(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Machine machine, c4.a aVar) {
        machine.sendCommand("[ESP115]ON");
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(View view) {
        String str = (String) this.spinnerWifi.getSelectedItem();
        if (str == null) {
            return;
        }
        String string = this.etPassword.getText().toString();
        final Machine machine = this.binder.getMachine();
        this.tvIp.setText(R.string.waiting);
        CommandsSender commandsSender = new CommandsSender(true, true, machine);
        commandsSender.setSelfDestroy(true);
        commandsSender.addEventListener(StreamSenderEvent.COMPLETE, new com.kvenjoy.kdraw.gcode.sender.b(1, this));
        commandsSender.setCommandsProvider(new ListCommandsProvider(k2.a.a(110, "STA"), k2.a.a(100, str), k2.a.a(101, string)));
        commandsSender.addEventListener(StreamSenderEvent.COMPLETE, new c4.d() { // from class: com.kvenjoy.kdraw.machine.m
            @Override // c4.d
            public final void onEvent(c4.a aVar) {
                this.f2746a.lambda$onCreate$2(machine, aVar);
            }
        });
        commandsSender.start(false);
        this.btnOk.setEnabled(false);
    }

    @Override // androidx.fragment.app.n, androidx.activity.ComponentActivity, w.f, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // androidx.appcompat.app.i, androidx.fragment.app.n, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Machine machine = this.binder.getMachine();
        if (machine != null) {
            machine.removeEventListener(MachineEvent.RECEIVE_MESSAGE, this.messageListener);
            machine.removeEventListener(MachineEvent.ESP_MSG, this.messageListener);
            machine.removeEventListener(MachineEvent.JSON, this.messageListener);
        }
        unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.binder = (CoreService.CoreServiceBinder) iBinder;
        loadData();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.binder = null;
    }

    private void loadData() {
        Machine machine = this.binder.getMachine();
        if (!machine.isConnected()) {
            Toast.makeText(this, R.string.disconnected, 0).show();
            return;
        }
        machine.removeEventListener(MachineEvent.RECEIVE_MESSAGE, this.messageListener);
        machine.removeEventListener(MachineEvent.ESP_MSG, this.messageListener);
        machine.removeEventListener(MachineEvent.JSON, this.messageListener);
        machine.addEventListener(MachineEvent.RECEIVE_MESSAGE, this.messageListener);
        machine.addEventListener(MachineEvent.ESP_MSG, this.messageListener);
        machine.addEventListener(MachineEvent.JSON, this.messageListener);
        this.tvIp.setText(GcodePreprocessorUtils.EMPTY);
        machine.sendCommand(k2.a.a(111, GcodePreprocessorUtils.EMPTY));
        machine.resetWaitParser();
        machine.sendCommand(k2.a.a(410, GcodePreprocessorUtils.EMPTY));
    }
}
