package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f108a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f110d;

    public d(ComponentActivity.b bVar, int i5, IntentSender.SendIntentException sendIntentException) {
        this.f110d = bVar;
        this.f108a = i5;
        this.f109c = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f110d.a(this.f108a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f109c));
    }
}
