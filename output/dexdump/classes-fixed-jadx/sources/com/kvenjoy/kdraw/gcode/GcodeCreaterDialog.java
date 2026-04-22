package com.kvenjoy.kdraw.gcode;

import a5.c;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.m;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.LoginDialog;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.font.h;
import com.kvenjoy.kdraw.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeCreaterDialog extends m {
    private Button btnLogin;
    private Button btnRetry;
    private Callback callback;
    private boolean export;
    private final List<File> gcodeFiles = new ArrayList();
    private j2.a gcodeGenerator;
    private List<j2.a> gcodeGenerators;
    private int generatorSize;
    private ProgressBar progressBar;
    private ProgressBar progressBar2;
    private GeneratorTask task;
    private TextView tvTitle;

    public interface Callback {
        void onComplete(List<File> list);
    }

    public static class GeneratorTask extends AsyncTask<Object, Float, TaskResult> {
        private final TaskCallback taskCallback;

        public GeneratorTask(TaskCallback taskCallback) {
            this.taskCallback = taskCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$doInBackground$0(GeneratorTask generatorTask, Float f) {
            generatorTask.publishProgress(f);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public TaskResult doInBackground(Object... objArr) {
            TaskResult taskResult = new TaskResult();
            j2.a aVar = (j2.a) objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
            aVar.setProcessListener(new b(this));
            File file = new File(Utils.getGcodeFilePaths(), zBooleanValue ? DateFormat.format("yy-MM-dd-HH:mm:ss", System.currentTimeMillis()).toString() : Constants.TEMP_GCODE_FOLDER);
            if (!file.exists() && !file.mkdirs()) {
                return taskResult;
            }
            File file2 = new File(file, iIntValue + ".gcode");
            try {
                aVar.genernal(new FileOutputStream(file2));
                taskResult.file = file2;
                taskResult.status = aVar.getStatus();
            } catch (FileNotFoundException unused) {
            }
            return taskResult;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(TaskResult taskResult) {
            this.taskCallback.onResult(taskResult);
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Float... fArr) {
            this.taskCallback.onProgress(fArr[0].floatValue());
        }
    }

    public interface TaskCallback {
        void onProgress(float f);

        void onResult(TaskResult taskResult);
    }

    public static class TaskResult {
        File file;
        int status;

        private TaskResult() {
            this.status = -1;
        }
    }

    public GcodeCreaterDialog() {
    }

    public GcodeCreaterDialog(List<j2.a> list, boolean z5, Callback callback) {
        this.gcodeGenerators = list;
        this.export = z5;
        this.callback = callback;
        this.generatorSize = list.size();
        if (z5) {
            return;
        }
        File file = new File(Utils.getGcodeFilePaths(), Constants.TEMP_GCODE_FOLDER);
        if (file.exists()) {
            try {
                c.d(file);
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickCancel(View view) {
        GeneratorTask generatorTask = this.task;
        if (generatorTask != null) {
            generatorTask.cancel(true);
            this.task = null;
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickLogin(View view) {
        new LoginDialog(new w(3, this)).show(getParentFragmentManager(), "login");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickRetry(View view) {
        this.tvTitle.setText(R.string.waiting);
        this.btnRetry.setVisibility(4);
        execute(this.gcodeGenerator);
    }

    private void execute(final j2.a aVar) {
        GeneratorTask generatorTask = new GeneratorTask(new TaskCallback() { // from class: com.kvenjoy.kdraw.gcode.GcodeCreaterDialog.1
            @Override // com.kvenjoy.kdraw.gcode.GcodeCreaterDialog.TaskCallback
            public void onProgress(float f) {
                GcodeCreaterDialog.this.progressBar.setProgress(Math.round(f * GcodeCreaterDialog.this.progressBar.getMax()));
            }

            @Override // com.kvenjoy.kdraw.gcode.GcodeCreaterDialog.TaskCallback
            public void onResult(TaskResult taskResult) {
                TextView textView;
                int i5;
                GcodeCreaterDialog.this.progressBar2.setProgress(Math.round(((GcodeCreaterDialog.this.generatorSize - GcodeCreaterDialog.this.gcodeGenerators.size()) / GcodeCreaterDialog.this.generatorSize) * GcodeCreaterDialog.this.progressBar2.getMax()));
                int i6 = taskResult.status;
                if (i6 == -1) {
                    textView = GcodeCreaterDialog.this.tvTitle;
                    i5 = R.string.file_error;
                } else if (i6 == 1) {
                    GcodeCreaterDialog.this.btnRetry.setVisibility(0);
                    textView = GcodeCreaterDialog.this.tvTitle;
                    i5 = R.string.check_network;
                } else if (i6 != 2) {
                    GcodeCreaterDialog.this.gcodeFiles.add(taskResult.file);
                    GcodeCreaterDialog.this.next();
                    return;
                } else {
                    GcodeCreaterDialog.this.gcodeGenerators.add(0, aVar);
                    GcodeCreaterDialog.this.btnLogin.setVisibility(0);
                    textView = GcodeCreaterDialog.this.tvTitle;
                    i5 = R.string.login;
                }
                textView.setText(i5);
            }
        });
        this.task = generatorTask;
        generatorTask.execute(aVar, Integer.valueOf(this.generatorSize - this.gcodeGenerators.size()), Boolean.valueOf(this.export));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickLogin$0() {
        this.btnLogin.setVisibility(4);
        clickRetry(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void next() {
        if (isRemoving()) {
            return;
        }
        List<j2.a> list = this.gcodeGenerators;
        if (list != null && !list.isEmpty()) {
            j2.a aVarRemove = this.gcodeGenerators.remove(0);
            this.gcodeGenerator = aVarRemove;
            execute(aVarRemove);
        } else {
            dismissAllowingStateLoss();
            Callback callback = this.callback;
            if (callback != null) {
                callback.onComplete(this.gcodeFiles);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.gcode_creater_layout, viewGroup, false);
        this.progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressBar);
        this.progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.progressBar2);
        this.btnLogin = (Button) viewInflate.findViewById(R.id.btnLogin);
        Button button = (Button) viewInflate.findViewById(R.id.btnCancel);
        this.btnRetry = (Button) viewInflate.findViewById(R.id.btnRetry);
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tvTitle);
        this.btnLogin.setVisibility(4);
        this.btnRetry.setVisibility(4);
        this.btnRetry.setOnClickListener(new b0(3, this));
        this.btnLogin.setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.gcode.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f2668a.clickLogin(view);
            }
        });
        button.setOnClickListener(new h(1, this));
        setCancelable(false);
        getActivity().getWindow().addFlags(128);
        this.tvTitle.setText(R.string.waiting);
        next();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GeneratorTask generatorTask = this.task;
        if (generatorTask != null) {
            generatorTask.cancel(true);
        }
        getActivity().getWindow().clearFlags(128);
    }
}
