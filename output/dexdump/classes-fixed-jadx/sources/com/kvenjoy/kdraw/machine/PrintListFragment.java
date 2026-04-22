package com.kvenjoy.kdraw.machine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.OSSObjectSummary;
import com.kvenjoy.drawsoft.lib.remote.FileStatus;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.d0;
import com.kvenjoy.kdraw.gcode.PrintItem;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.net.BosUtils;
import com.kvenjoy.kdraw.virtual.VirtualActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PrintListFragment extends BasicFragment {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ArrayAdapter<PrintItem> itemAdapter;
    private ListView lvPrintList;
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.kvenjoy.kdraw.machine.PrintListFragment.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PrintListFragment.this.itemAdapter.notifyDataSetChanged();
        }
    };
    private WaitingDialog waitingDialog;

    public static class DeleteCloudTask extends AsyncTask<Object, Float, Boolean> {
        private final Callback callback;

        public interface Callback {
            void call(Boolean bool);

            void updateProgress(float f);
        }

        public DeleteCloudTask(Callback callback) {
            this.callback = callback;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Object... objArr) {
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(KDrawApp.getContext());
            if (oSSClientBuildClientWithoutExp == null) {
                return Boolean.FALSE;
            }
            ListObjectsRequest listObjectsRequest = new ListObjectsRequest(Constants.BLUCK_NAME);
            listObjectsRequest.setPrefix("user_cloud/" + KDrawApp.getInst().getNetUtils().getUin() + "/gcode");
            try {
                ListObjectsResult listObjectsResultListObjects = oSSClientBuildClientWithoutExp.listObjects(listObjectsRequest);
                ArrayList arrayList = new ArrayList();
                List<OSSObjectSummary> objectSummaries = listObjectsResultListObjects.getObjectSummaries();
                for (int i5 = 0; i5 < objectSummaries.size(); i5++) {
                    arrayList.add(objectSummaries.get(i5).getKey());
                }
                String str = Constants.BLUCK_NAME;
                Boolean bool = Boolean.TRUE;
                try {
                    oSSClientBuildClientWithoutExp.deleteMultipleObject(new DeleteMultipleObjectRequest(str, arrayList, bool));
                    return bool;
                } catch (ClientException | ServiceException e5) {
                    e5.printStackTrace();
                    return Boolean.FALSE;
                }
            } catch (ClientException | ServiceException unused) {
                return Boolean.FALSE;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            this.callback.call(bool);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Float... fArr) {
            this.callback.updateProgress(fArr[0].floatValue());
        }
    }

    public static class LoadCloudTask extends AsyncTask<Object, Float, List<PrintItem>> {
        private final Callback callback;

        public interface Callback {
            void call(List<PrintItem> list);

            void updateProgress(float f);
        }

        public LoadCloudTask(Callback callback) {
            this.callback = callback;
        }

        @Override // android.os.AsyncTask
        public List<PrintItem> doInBackground(Object... objArr) {
            ListObjectsResult listObjectsResultListObjects;
            File file;
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(KDrawApp.getContext());
            ArrayList arrayList = null;
            if (oSSClientBuildClientWithoutExp == null) {
                return null;
            }
            ListObjectsRequest listObjectsRequest = new ListObjectsRequest(Constants.BLUCK_NAME);
            listObjectsRequest.setPrefix("user_cloud/" + KDrawApp.getInst().getNetUtils().getUin() + "/gcode");
            try {
                listObjectsResultListObjects = oSSClientBuildClientWithoutExp.listObjects(listObjectsRequest);
                file = new File(Utils.getGcodeFilePaths(), "cloud");
                try {
                    a5.c.d(file);
                } catch (IOException unused) {
                }
            } catch (ClientException | ServiceException unused2) {
            }
            if (!file.exists() && !file.mkdir()) {
                return null;
            }
            arrayList = new ArrayList();
            List<OSSObjectSummary> objectSummaries = listObjectsResultListObjects.getObjectSummaries();
            for (int i5 = 0; i5 < objectSummaries.size(); i5++) {
                OSSObjectSummary oSSObjectSummary = objectSummaries.get(i5);
                String key = oSSObjectSummary.getKey();
                if (key.contains(".gcode")) {
                    try {
                        GetObjectResult object = oSSClientBuildClientWithoutExp.getObject(new GetObjectRequest(oSSObjectSummary.getBucketName(), key));
                        File file2 = new File(file, key.substring(key.lastIndexOf("/") + 1));
                        a5.c.c(file2, object.getObjectContent());
                        PrintItem printItem = new PrintItem(file2);
                        printItem.cloudFile = true;
                        arrayList.add(printItem);
                    } catch (ClientException | ServiceException | IOException e5) {
                        e5.printStackTrace();
                    }
                    publishProgress(Float.valueOf((i5 + 1) / objectSummaries.size()));
                }
            }
            return arrayList;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<PrintItem> list) {
            this.callback.call(list);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Float... fArr) {
            this.callback.updateProgress(fArr[0].floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickCloud(View view) {
        loadCloudGcode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickDelete(View view) {
        int checkedItemPosition = this.lvPrintList.getCheckedItemPosition();
        if (checkedItemPosition < 0 || checkedItemPosition >= this.itemAdapter.getCount()) {
            Toast.makeText(requireContext(), R.string.choose_item, 0).show();
            return;
        }
        PrintItem item = this.itemAdapter.getItem(checkedItemPosition);
        if (item == null) {
            return;
        }
        Utils.showChooseDialog(requireContext(), R.string.delete_reconfirm, new com.kvenjoy.kdraw.editor.f(3, this, item));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickDeleteCloud(View view) {
        Utils.showChooseDialog(requireContext(), R.string.delete_reconfirm, new com.kvenjoy.kdraw.h(3, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickDeleteLocal(View view) {
        Utils.showChooseDialog(requireContext(), R.string.delete_reconfirm, new d0(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPreview(View view) {
        int checkedItemPosition = this.lvPrintList.getCheckedItemPosition();
        if (checkedItemPosition < 0 || checkedItemPosition >= this.itemAdapter.getCount()) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) VirtualActivity.class);
        intent.putExtra("file", this.itemAdapter.getItem(checkedItemPosition).file.getPath());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickWrite(View view) {
        Context context;
        int i5;
        CoreService.CoreServiceBinder binder = this.homeActivity.getBinder();
        if (binder.getSender().isStreaming() || binder.getMachine().isOfflinePrint()) {
            context = getContext();
            i5 = R.string.running;
        } else if (binder.getMachine().isConnected()) {
            int checkedItemPosition = this.lvPrintList.getCheckedItemPosition();
            if (checkedItemPosition != -1) {
                if (checkedItemPosition < 0 || checkedItemPosition >= binder.getPrintList().size() || binder.getPrintList().get(checkedItemPosition).status == FileStatus.error) {
                    return;
                }
                binder.print(checkedItemPosition, this.homeActivity.getSupportFragmentManager());
                onBack();
                return;
            }
            context = getContext();
            i5 = R.string.select_item_first;
        } else {
            context = getContext();
            i5 = R.string.disconnected;
        }
        Toast.makeText(context, i5, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickDelete$0(PrintItem printItem, DialogInterface dialogInterface, int i5) {
        if (i5 == -1 && a5.c.e(printItem.file)) {
            this.itemAdapter.remove(printItem);
            this.itemAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickDeleteCloud$2(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            DeleteCloudTask deleteCloudTask = new DeleteCloudTask(new DeleteCloudTask.Callback() { // from class: com.kvenjoy.kdraw.machine.PrintListFragment.2
                @Override // com.kvenjoy.kdraw.machine.PrintListFragment.DeleteCloudTask.Callback
                public void call(Boolean bool) {
                    PrintListFragment.this.waitingDialog.dismissAllowingStateLoss();
                    Toast.makeText(PrintListFragment.this.requireContext(), bool != null ? R.string.delete_success : R.string.delete_fail, 0).show();
                }

                @Override // com.kvenjoy.kdraw.machine.PrintListFragment.DeleteCloudTask.Callback
                public void updateProgress(float f) {
                    PrintListFragment.this.waitingDialog.setProgress(f, 1.0f);
                }
            });
            WaitingDialog waitingDialog = new WaitingDialog(deleteCloudTask, false);
            this.waitingDialog = waitingDialog;
            waitingDialog.show(this.homeActivity.getSupportFragmentManager(), "load cloud gcode");
            deleteCloudTask.execute(new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickDeleteLocal$1(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            for (int i6 = 0; i6 < this.itemAdapter.getCount(); i6++) {
                PrintItem item = this.itemAdapter.getItem(i6);
                if (item != null) {
                    a5.c.e(item.file);
                }
            }
            this.itemAdapter.clear();
            this.itemAdapter.notifyDataSetChanged();
        }
    }

    private void loadCloudGcode() {
        LoadCloudTask loadCloudTask = new LoadCloudTask(new LoadCloudTask.Callback() { // from class: com.kvenjoy.kdraw.machine.PrintListFragment.1
            @Override // com.kvenjoy.kdraw.machine.PrintListFragment.LoadCloudTask.Callback
            public void call(List<PrintItem> list) {
                PrintListFragment.this.waitingDialog.dismissAllowingStateLoss();
                if (list != null) {
                    PrintListFragment.this.itemAdapter.addAll(list);
                    PrintListFragment.this.itemAdapter.notifyDataSetChanged();
                }
            }

            @Override // com.kvenjoy.kdraw.machine.PrintListFragment.LoadCloudTask.Callback
            public void updateProgress(float f) {
                PrintListFragment.this.waitingDialog.setProgress(f, 1.0f);
            }
        });
        WaitingDialog waitingDialog = new WaitingDialog(loadCloudTask, true);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(this.homeActivity.getSupportFragmentManager(), "load cloud gcode");
        loadCloudTask.execute(new Object[0]);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new MachineFragment());
        return false;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.layout_print_list_dialog, viewGroup, false);
        ListView listView = (ListView) viewInflate.findViewById(R.id.lvPrintList);
        this.lvPrintList = listView;
        final int i6 = 1;
        if (listView != null) {
            listView.setChoiceMode(1);
            this.itemAdapter = this.homeActivity.getBinder() != null ? new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, this.homeActivity.getBinder().getPrintList()) : new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1);
            this.lvPrintList.setAdapter((ListAdapter) this.itemAdapter);
        }
        viewInflate.findViewById(R.id.btnWrite).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.i

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2739c;

            {
                this.f2739c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i5;
                PrintListFragment printListFragment = this.f2739c;
                switch (i7) {
                    case 0:
                        printListFragment.clickWrite(view);
                        break;
                    default:
                        printListFragment.clickDelete(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnPreview).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.j

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2741c;

            {
                this.f2741c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i5;
                PrintListFragment printListFragment = this.f2741c;
                switch (i7) {
                    case 0:
                        printListFragment.clickPreview(view);
                        break;
                    default:
                        printListFragment.clickDeleteLocal(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnCloud).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.k

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2743c;

            {
                this.f2743c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i5;
                PrintListFragment printListFragment = this.f2743c;
                switch (i7) {
                    case 0:
                        printListFragment.clickCloud(view);
                        break;
                    default:
                        printListFragment.clickDeleteCloud(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnAction).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.i

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2739c;

            {
                this.f2739c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                PrintListFragment printListFragment = this.f2739c;
                switch (i7) {
                    case 0:
                        printListFragment.clickWrite(view);
                        break;
                    default:
                        printListFragment.clickDelete(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnDeleteLocal).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.j

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2741c;

            {
                this.f2741c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                PrintListFragment printListFragment = this.f2741c;
                switch (i7) {
                    case 0:
                        printListFragment.clickPreview(view);
                        break;
                    default:
                        printListFragment.clickDeleteLocal(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnDeleteCloud).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.k

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PrintListFragment f2743c;

            {
                this.f2743c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                PrintListFragment printListFragment = this.f2743c;
                switch (i7) {
                    case 0:
                        printListFragment.clickCloud(view);
                        break;
                    default:
                        printListFragment.clickDeleteCloud(view);
                        break;
                }
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CoreService.RECEIVER_STREAM_COMPLETE);
        intentFilter.addAction(CoreService.RECEIVER_STREAM_STOP);
        q0.a.a(this.homeActivity).b(this.receiver, intentFilter);
        this.itemAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        q0.a.a(this.homeActivity).d(this.receiver);
    }
}
