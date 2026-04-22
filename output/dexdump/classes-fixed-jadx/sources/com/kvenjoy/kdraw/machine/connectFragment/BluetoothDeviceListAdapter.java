package com.kvenjoy.kdraw.machine.connectFragment;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BluetoothDeviceListAdapter extends BaseAdapter {
    private final Context context;
    private final Set<String> historySet;
    private final ArrayList<BluetoothDevice> mLeDevices = new ArrayList<>();

    public static class ViewHolder {
        TextView deviceAddress;
        TextView deviceName;
    }

    public BluetoothDeviceListAdapter(Context context, Set<String> set) {
        this.context = context;
        this.historySet = set;
    }

    public void addDevice(BluetoothDevice bluetoothDevice) {
        if (!this.mLeDevices.contains(bluetoothDevice)) {
            this.mLeDevices.add(bluetoothDevice);
        }
        notifyDataSetChanged();
    }

    public void clear() {
        this.mLeDevices.clear();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mLeDevices.size();
    }

    public BluetoothDevice getDevice(int i5) {
        return this.mLeDevices.get(i5);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        return this.mLeDevices.get(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"MissingPermission"})
    public View getView(int i5, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.listitem_device, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.deviceAddress = (TextView) view.findViewById(R.id.textViewAddress);
            viewHolder.deviceName = (TextView) view.findViewById(R.id.textViewName);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        BluetoothDevice bluetoothDevice = this.mLeDevices.get(i5);
        String name = bluetoothDevice.getName();
        if (name == null || name.length() <= 0) {
            viewHolder.deviceName.setText(R.string.unknown_device);
        } else {
            viewHolder.deviceName.setText(name);
        }
        if (bluetoothDevice.getBondState() == 12) {
            viewHolder.deviceAddress.setText(bluetoothDevice.getAddress());
            viewHolder.deviceName.setTextColor(inHistory(bluetoothDevice.getAddress()) ? -65536 : -16777216);
        } else {
            viewHolder.deviceAddress.setText(R.string.bluetooth_device_not_adapter);
            viewHolder.deviceName.setTextColor(-16777216);
        }
        return view;
    }

    public boolean inHistory(String str) {
        Set<String> set = this.historySet;
        return set != null && set.contains(str);
    }
}
