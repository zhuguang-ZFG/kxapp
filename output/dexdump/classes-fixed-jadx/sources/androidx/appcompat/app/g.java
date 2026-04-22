package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController f198a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f199c;

    public g(AlertController.b bVar, AlertController alertController) {
        this.f199c = bVar;
        this.f198a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        AlertController.b bVar = this.f199c;
        DialogInterface.OnClickListener onClickListener = bVar.f183r;
        AlertController alertController = this.f198a;
        onClickListener.onClick(alertController.f143b, i5);
        if (bVar.t) {
            return;
        }
        alertController.f143b.dismiss();
    }
}
