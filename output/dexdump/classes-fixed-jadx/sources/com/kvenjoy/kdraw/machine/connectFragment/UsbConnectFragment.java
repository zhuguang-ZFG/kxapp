package com.kvenjoy.kdraw.machine.connectFragment;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.TwoLineListItem;
import com.hoho.android.usbserial.driver.UsbSerialDriver;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.hoho.android.usbserial.driver.UsbSerialProber;
import com.hoho.android.usbserial.util.HexDump;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.machine.connection.UsbConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class UsbConnectFragment extends BasicConnectFragment implements AdapterView.OnItemClickListener {
    private static final String ACTION_USB_PERMISSION = "com.kvenjoy.draw.USB_PERMISSION";
    private FindDeviceTask findDeviceTask;
    private boolean hasRegisterReceiver;
    private ArrayAdapter<UsbSerialPort> mAdapter;
    private UsbManager mUsbManager;
    private ProgressBar progressBar;
    private TextView textViewEmptyDevice;
    private UsbSerialPort usbSerialPort;
    private final List<UsbSerialPort> mEntries = new ArrayList();
    private final BroadcastReceiver usbPermissionActionReceiver = new BroadcastReceiver() { // from class: com.kvenjoy.kdraw.machine.connectFragment.UsbConnectFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (UsbConnectFragment.ACTION_USB_PERMISSION.equals(intent.getAction())) {
                synchronized (this) {
                    if (intent.getBooleanExtra("permission", false)) {
                        UsbConnectFragment.this.openConnection(null);
                    } else {
                        Toast.makeText(UsbConnectFragment.this.getContext(), R.string.connection_fail, 0).show();
                    }
                }
            }
        }
    };

    public class DeviceAdapter extends ArrayAdapter<UsbSerialPort> {
        public DeviceAdapter(Context context) {
            super(context, android.R.layout.simple_list_item_2, UsbConnectFragment.this.mEntries);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_2, viewGroup, false);
            }
            TwoLineListItem twoLineListItem = (TwoLineListItem) view;
            UsbSerialDriver driver = ((UsbSerialPort) UsbConnectFragment.this.mEntries.get(i5)).getDriver();
            UsbDevice device = driver.getDevice();
            twoLineListItem.getText1().setText(String.format("Vendor %s Product %s", HexDump.toHexString((short) device.getVendorId()), HexDump.toHexString((short) device.getProductId())));
            twoLineListItem.getText2().setText(driver.getClass().getSimpleName());
            return twoLineListItem;
        }
    }

    public static class FindDeviceTask extends AsyncTask<Object, Object, List<UsbSerialPort>> {
        private final Callback callback;
        private final UsbManager usbManager;

        public interface Callback {
            void call(List<UsbSerialPort> list);
        }

        public FindDeviceTask(UsbManager usbManager, Callback callback) {
            this.usbManager = usbManager;
            this.callback = callback;
        }

        @Override // android.os.AsyncTask
        public List<UsbSerialPort> doInBackground(Object[] objArr) {
            List<UsbSerialDriver> listFindAllDrivers = UsbSerialProber.getDefaultProber().findAllDrivers(this.usbManager);
            ArrayList arrayList = new ArrayList();
            Iterator<UsbSerialDriver> it = listFindAllDrivers.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getPorts());
            }
            return arrayList;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<UsbSerialPort> list) {
            this.callback.call(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshDeviceList$0(List list) {
        this.progressBar.setVisibility(8);
        this.mEntries.clear();
        this.mEntries.addAll(list);
        this.mAdapter.notifyDataSetChanged();
        if (list.isEmpty()) {
            this.textViewEmptyDevice.setVisibility(0);
        } else {
            this.textViewEmptyDevice.setVisibility(8);
        }
    }

    public static UsbConnectFragment newInstance() {
        return new UsbConnectFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openConnection(UsbSerialPort usbSerialPort) {
        if (usbSerialPort == null) {
            usbSerialPort = this.usbSerialPort;
        } else {
            this.usbSerialPort = usbSerialPort;
        }
        if (this.mUsbManager.hasPermission(usbSerialPort.getDriver().getDevice())) {
            connect(new UsbConnection(this.homeActivity.getMachine(), this.mUsbManager, usbSerialPort, Constants.USB_BAUD));
            return;
        }
        this.hasRegisterReceiver = true;
        IntentFilter intentFilter = new IntentFilter(ACTION_USB_PERMISSION);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 33) {
            this.homeActivity.registerReceiver(this.usbPermissionActionReceiver, intentFilter, 4);
        } else {
            this.homeActivity.registerReceiver(this.usbPermissionActionReceiver, intentFilter);
        }
        this.mUsbManager.requestPermission(usbSerialPort.getDriver().getDevice(), PendingIntent.getBroadcast(getContext(), 0, new Intent(ACTION_USB_PERMISSION), i5 >= 31 ? 67108864 : 134217728));
    }

    private void refreshDeviceList() {
        this.progressBar.setVisibility(0);
        FindDeviceTask findDeviceTask = new FindDeviceTask(this.mUsbManager, new FindDeviceTask.Callback() { // from class: com.kvenjoy.kdraw.machine.connectFragment.f
            @Override // com.kvenjoy.kdraw.machine.connectFragment.UsbConnectFragment.FindDeviceTask.Callback
            public final void call(List list) {
                this.f2726a.lambda$refreshDeviceList$0(list);
            }
        });
        this.findDeviceTask = findDeviceTask;
        findDeviceTask.execute(new Object[0]);
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment
    public void dispose() {
        super.dispose();
        if (this.hasRegisterReceiver) {
            this.homeActivity.unregisterReceiver(this.usbPermissionActionReceiver);
        }
        this.findDeviceTask.cancel(true);
        this.findDeviceTask = null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_usb_connect, viewGroup, false);
        ListView listView = (ListView) viewInflate.findViewById(R.id.listViewDevice);
        this.progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressBar2);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textViewEmptyDevice);
        this.textViewEmptyDevice = textView;
        textView.setVisibility(8);
        DeviceAdapter deviceAdapter = new DeviceAdapter(requireContext());
        this.mAdapter = deviceAdapter;
        listView.setAdapter((ListAdapter) deviceAdapter);
        listView.setOnItemClickListener(this);
        this.mUsbManager = (UsbManager) this.homeActivity.getSystemService("usb");
        refreshDeviceList();
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        openConnection(this.mEntries.get(i5));
    }
}
