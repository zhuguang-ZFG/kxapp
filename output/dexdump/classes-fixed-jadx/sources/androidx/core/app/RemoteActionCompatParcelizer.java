package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import v0.a;
import v0.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarL = remoteActionCompat.f1156a;
        if (aVar.h(1)) {
            cVarL = aVar.l();
        }
        remoteActionCompat.f1156a = (IconCompat) cVarL;
        CharSequence charSequenceG = remoteActionCompat.f1157b;
        if (aVar.h(2)) {
            charSequenceG = aVar.g();
        }
        remoteActionCompat.f1157b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f1158c;
        if (aVar.h(3)) {
            charSequenceG2 = aVar.g();
        }
        remoteActionCompat.f1158c = charSequenceG2;
        Parcelable parcelableJ = remoteActionCompat.f1159d;
        if (aVar.h(4)) {
            parcelableJ = aVar.j();
        }
        remoteActionCompat.f1159d = (PendingIntent) parcelableJ;
        boolean zE = remoteActionCompat.f1160e;
        if (aVar.h(5)) {
            zE = aVar.e();
        }
        remoteActionCompat.f1160e = zE;
        boolean zE2 = remoteActionCompat.f;
        if (aVar.h(6)) {
            zE2 = aVar.e();
        }
        remoteActionCompat.f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1156a;
        aVar.m(1);
        aVar.t(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1157b;
        aVar.m(2);
        aVar.p(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f1158c;
        aVar.m(3);
        aVar.p(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f1159d;
        aVar.m(4);
        aVar.r(pendingIntent);
        boolean z5 = remoteActionCompat.f1160e;
        aVar.m(5);
        aVar.n(z5);
        boolean z6 = remoteActionCompat.f;
        aVar.m(6);
        aVar.n(z6);
    }
}
