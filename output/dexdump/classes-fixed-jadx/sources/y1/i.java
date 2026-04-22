package y1;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f6085a;

    public i(com.google.android.material.textfield.b bVar) {
        this.f6085a = bVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        com.google.android.material.textfield.b bVar = this.f6085a;
        bVar.f2431i = true;
        bVar.f2433k = System.currentTimeMillis();
        bVar.f(false);
    }
}
