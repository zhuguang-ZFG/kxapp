package com.kvenjoy.kdraw.machine.connectFragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.machine.connection.Connection;
import com.kvenjoy.kdraw.machine.connection.NetConnection;
import com.kvenjoy.kdraw.machine.machines.EspGrblMachine;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class BasicConnectFragment extends Fragment {
    private WaitingDialog connectDialog;
    protected HomeActivity homeActivity;
    protected boolean isDestroyed;
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BasicConnectFragment.this.onConnected();
            BasicConnectFragment.this.homeActivity.setContent(new MachineFragment());
        }
    };

    public static class ConnectAsyncTask extends AsyncTask<Connection, Integer, Boolean> {
        private final Callback callback;

        public interface Callback {
            void call(boolean z5);
        }

        public ConnectAsyncTask(Callback callback) {
            this.callback = callback;
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(Connection... connectionArr) {
            return Boolean.valueOf(connectionArr[0].open());
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            this.callback.call(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$0(Connection connection, boolean z5) {
        boolean z6 = false;
        if (!z5) {
            this.connectDialog.dismissAllowingStateLoss();
            this.connectDialog = null;
            Toast.makeText(getContext(), R.string.connection_fail, 0).show();
        } else {
            CoreService.CoreServiceBinder binder = this.homeActivity.getBinder();
            if ((this.homeActivity.getMachine() instanceof EspGrblMachine) && (connection instanceof NetConnection)) {
                z6 = true;
            }
            binder.setOffsetPrint(z6);
        }
    }

    public void connect(Connection connection) {
        Machine machine = this.homeActivity.getMachine();
        if (machine == null) {
            this.homeActivity.setContent(new MachineFragment());
            this.homeActivity.checkService();
            return;
        }
        machine.setConnection(connection);
        ConnectAsyncTask connectAsyncTask = new ConnectAsyncTask(new com.kvenjoy.kdraw.d(this, connection));
        WaitingDialog waitingDialog = new WaitingDialog(connectAsyncTask);
        this.connectDialog = waitingDialog;
        waitingDialog.show(getParentFragmentManager(), "waiting");
        connectAsyncTask.execute(connection);
    }

    public void dispose() {
        q0.a.a(this.homeActivity).d(this.receiver);
        this.isDestroyed = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.homeActivity = (HomeActivity) context;
        q0.a.a(context).b(this.receiver, new IntentFilter(CoreService.RECEIVER_CONNECTED));
    }

    public void onConnected() {
        WaitingDialog waitingDialog = this.connectDialog;
        if (waitingDialog != null) {
            waitingDialog.dismissAllowingStateLoss();
            this.connectDialog = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.isDestroyed) {
            return;
        }
        dispose();
    }
}
