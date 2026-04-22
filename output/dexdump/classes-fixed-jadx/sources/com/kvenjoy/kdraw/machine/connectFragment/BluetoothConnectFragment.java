package com.kvenjoy.kdraw.machine.connectFragment;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.h;
import com.kvenjoy.kdraw.machine.connection.BluetoothConnection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BluetoothConnectFragment extends BasicConnectFragment implements AdapterView.OnItemClickListener {
    private static final int REQUEST_ENABLE_BT = 1;
    private BluetoothAdapter bluetoothAdapter;
    public BroadcastReceiver bluetoothReceiver = new BroadcastReceiver() { // from class: com.kvenjoy.kdraw.machine.connectFragment.BluetoothConnectFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                BluetoothConnectFragment.this.deviceAdapter.addDevice((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"));
            } else if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                BluetoothConnectFragment.this.mScanning = false;
            }
        }
    };
    private String currentAddress;
    private BluetoothDeviceListAdapter deviceAdapter;
    private Set<String> historySet;
    private boolean mScanning;
    private SharedPreferences preferences;

    private void check() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.bluetoothAdapter = defaultAdapter;
        if (defaultAdapter == null) {
            Toast.makeText(getContext(), R.string.bluetooth_not_supported, 0).show();
            return;
        }
        if (!defaultAdapter.isEnabled()) {
            Utils.showChooseDialog(getContext(), R.string.bluetooth_not_enable, new h(4, this));
            return;
        }
        Iterator<BluetoothDevice> it = this.bluetoothAdapter.getBondedDevices().iterator();
        while (it.hasNext()) {
            this.deviceAdapter.addDevice(it.next());
        }
        scan();
    }

    private void connect(BluetoothDevice bluetoothDevice) {
        this.currentAddress = bluetoothDevice.getAddress();
        connect(new BluetoothConnection(this.homeActivity.getMachine(), bluetoothDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$check$0(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1);
        }
        dialogInterface.dismiss();
    }

    public static BluetoothConnectFragment newInstance() {
        return new BluetoothConnectFragment();
    }

    @SuppressLint({"MissingPermission"})
    private void scan() {
        if (this.mScanning) {
            return;
        }
        this.mScanning = true;
        this.bluetoothAdapter.startDiscovery();
    }

    @SuppressLint({"MissingPermission"})
    private void stopScan() {
        if (this.mScanning) {
            this.mScanning = false;
            this.bluetoothAdapter.cancelDiscovery();
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment
    public void dispose() {
        if (!this.isDestroyed) {
            this.homeActivity.unregisterReceiver(this.bluetoothReceiver);
            stopScan();
        }
        super.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i5, int i6, Intent intent) {
        if (i6 == -1 && i5 == 1) {
            check();
        }
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment
    public void onConnected() {
        super.onConnected();
        if (this.deviceAdapter.inHistory(this.currentAddress)) {
            return;
        }
        if (this.historySet == null) {
            this.historySet = new HashSet();
        }
        this.historySet.add(this.currentAddress);
        this.preferences.edit().putStringSet("ble_address", this.historySet).apply();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_bluetooth, viewGroup, false);
        SharedPreferences preferences = this.homeActivity.getPreferences(0);
        this.preferences = preferences;
        this.historySet = preferences.getStringSet("ble_address", null);
        ListView listView = (ListView) viewInflate.findViewById(R.id.listViewDevice);
        BluetoothDeviceListAdapter bluetoothDeviceListAdapter = new BluetoothDeviceListAdapter(getContext(), this.historySet);
        this.deviceAdapter = bluetoothDeviceListAdapter;
        listView.setAdapter((ListAdapter) bluetoothDeviceListAdapter);
        listView.setOnItemClickListener(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        this.homeActivity.registerReceiver(this.bluetoothReceiver, intentFilter);
        check();
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    @SuppressLint({"MissingPermission"})
    public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        BluetoothDevice device = this.deviceAdapter.getDevice(i5);
        if (device.getBondState() == 12) {
            connect(device);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.BLUETOOTH_SETTINGS");
        intent.setFlags(268435456);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e5) {
            e5.printStackTrace();
        }
    }
}
