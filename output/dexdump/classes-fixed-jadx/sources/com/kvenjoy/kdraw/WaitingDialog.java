package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class WaitingDialog extends androidx.fragment.app.m {
    private OnCancelListener onCancelListener;
    private boolean predicable;
    private ProgressBar progressBar2;
    private AsyncTask<?, ?, ?> task;
    private String title;

    public interface OnCancelListener {
        void onCancel();
    }

    public WaitingDialog() {
    }

    public WaitingDialog(AsyncTask<?, ?, ?> asyncTask) {
        this.task = asyncTask;
    }

    public WaitingDialog(AsyncTask<?, ?, ?> asyncTask, boolean z5) {
        this(asyncTask);
        this.predicable = z5;
    }

    public WaitingDialog(OnCancelListener onCancelListener) {
        this.onCancelListener = onCancelListener;
    }

    public WaitingDialog(String str, AsyncTask<?, ?, ?> asyncTask, boolean z5) {
        this(asyncTask, z5);
        this.title = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickCancel(View view) {
        OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel();
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.waiting_layout, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvTitle);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressBar);
        this.progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.progressBar2);
        viewInflate.findViewById(R.id.btnCancel).setOnClickListener(new t(3, this));
        setCancelable(false);
        if (!this.predicable) {
            progressBar = this.progressBar2;
        }
        progressBar.setVisibility(4);
        if (this.title == null) {
            this.title = getString(R.string.waiting);
        }
        textView.setText(this.title);
        return viewInflate;
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        AsyncTask<?, ?, ?> asyncTask = this.task;
        if (asyncTask == null || asyncTask.getStatus() == AsyncTask.Status.FINISHED) {
            return;
        }
        this.task.cancel(true);
    }

    public void setProgress(float f, float f5) {
        ProgressBar progressBar = this.progressBar2;
        if (progressBar != null) {
            progressBar.setProgress(Math.round((f / f5) * progressBar.getMax()));
        }
    }

    public void showAllowingStateLoss(androidx.fragment.app.w wVar, String str) {
        try {
            Field declaredField = androidx.fragment.app.m.class.getDeclaredField("mDismissed");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.FALSE);
        } catch (IllegalAccessException | NoSuchFieldException e5) {
            e5.printStackTrace();
        }
        try {
            Field declaredField2 = androidx.fragment.app.m.class.getDeclaredField("mShownByMe");
            declaredField2.setAccessible(true);
            declaredField2.set(this, Boolean.TRUE);
        } catch (IllegalAccessException | NoSuchFieldException e6) {
            e6.printStackTrace();
        }
        wVar.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(wVar);
        aVar.c(0, this, str, 1);
        aVar.f(true);
    }
}
