package w;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Notification.Builder f5396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f5397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f5398c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public j(i iVar) {
        Notification.Builder builder;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList<String> arrayList;
        Notification.Action.Builder builder2;
        new ArrayList();
        this.f5398c = new Bundle();
        this.f5397b = iVar;
        Context context = iVar.f5384a;
        int i5 = Build.VERSION.SDK_INT;
        String str = iVar.f5392j;
        if (i5 >= 26) {
            builder = new Notification.Builder(context, str);
        } else {
            builder = new Notification.Builder(context);
        }
        this.f5396a = builder;
        Notification notification = iVar.f5394l;
        Notification.Builder lights = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        ?? r7 = 0;
        if ((notification.flags & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z5);
        if ((notification.flags & 8) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z6);
        if ((notification.flags & 16) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        onlyAlertOnce.setAutoCancel(z7).setDefaults(notification.defaults).setContentTitle(null).setContentText(iVar.f5388e).setContentInfo(null).setContentIntent(iVar.f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        builder.setSubText(null).setUsesChronometer(false).setPriority(iVar.f5389g);
        for (h hVar : iVar.f5385b) {
            int i6 = Build.VERSION.SDK_INT;
            hVar.getClass();
            if (i6 >= 23) {
                builder2 = new Notification.Action.Builder((Icon) null, (CharSequence) null, (PendingIntent) null);
            } else {
                builder2 = new Notification.Action.Builder(0, (CharSequence) null, (PendingIntent) null);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", false);
            if (i6 >= 24) {
                builder2.setAllowGeneratedReplies(false);
            }
            bundle.putInt("android.support.action.semanticAction", 0);
            if (i6 >= 28) {
                builder2.setSemanticAction(0);
            }
            if (i6 >= 29) {
                builder2.setContextual(false);
            }
            bundle.putBoolean("android.support.action.showsUserInterface", false);
            builder2.addExtras(bundle);
            this.f5396a.addAction(builder2.build());
        }
        Bundle bundle2 = iVar.f5391i;
        if (bundle2 != null) {
            this.f5398c.putAll(bundle2);
        }
        int i7 = Build.VERSION.SDK_INT;
        this.f5396a.setShowWhen(iVar.f5390h);
        this.f5396a.setLocalOnly(false).setGroup(null).setGroupSummary(false).setSortKey(null);
        this.f5396a.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        ArrayList<l> arrayList2 = iVar.f5386c;
        ArrayList<String> arrayList3 = iVar.f5395m;
        if (i7 < 28) {
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(arrayList2.size());
                Iterator<l> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                    arrayList.add(GcodePreprocessorUtils.EMPTY);
                }
            }
            if (arrayList != null) {
                if (arrayList3 != null) {
                    n.d dVar = new n.d(arrayList3.size() + arrayList.size());
                    dVar.addAll(arrayList);
                    dVar.addAll(arrayList3);
                    arrayList = new ArrayList<>(dVar);
                }
                arrayList3 = arrayList;
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<String> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                this.f5396a.addPerson(it2.next());
            }
        }
        ArrayList<h> arrayList4 = iVar.f5387d;
        if (arrayList4.size() > 0) {
            if (iVar.f5391i == null) {
                iVar.f5391i = new Bundle();
            }
            Bundle bundle3 = iVar.f5391i.getBundle("android.car.EXTENSIONS");
            Bundle bundle4 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList4.size()) {
                String string = Integer.toString(i8);
                h hVar2 = arrayList4.get(i8);
                Object obj = k.f5399a;
                Bundle bundle7 = new Bundle();
                hVar2.getClass();
                bundle7.putInt("icon", r7);
                bundle7.putCharSequence("title", null);
                bundle7.putParcelable("actionIntent", null);
                Bundle bundle8 = new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", r7);
                bundle7.putBundle("extras", bundle8);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", false);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string, bundle7);
                i8++;
                r7 = 0;
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (iVar.f5391i == null) {
                iVar.f5391i = new Bundle();
            }
            iVar.f5391i.putBundle("android.car.EXTENSIONS", bundle4);
            this.f5398c.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 24) {
            this.f5396a.setExtras(iVar.f5391i).setRemoteInputHistory(null);
        }
        if (i9 >= 26) {
            this.f5396a.setBadgeIconType(0).setSettingsText(null).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty(str)) {
                this.f5396a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i9 >= 28) {
            for (l lVar : arrayList2) {
                Notification.Builder builder3 = this.f5396a;
                lVar.getClass();
                builder3.addPerson(l.a());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5396a.setAllowSystemGeneratedContextualActions(iVar.f5393k);
            this.f5396a.setBubbleMetadata(null);
        }
    }
}
