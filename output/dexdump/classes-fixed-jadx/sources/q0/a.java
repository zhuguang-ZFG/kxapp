package q0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f4441g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f4443b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, ArrayList<c>> f4444c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<b> f4445d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0060a f4446e;

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    public class HandlerC0060a extends Handler {
        public HandlerC0060a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int size;
            b[] bVarArr;
            if (message.what != 1) {
                super.handleMessage(message);
                return;
            }
            a aVar = a.this;
            while (true) {
                synchronized (aVar.f4443b) {
                    size = aVar.f4445d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    aVar.f4445d.toArray(bVarArr);
                    aVar.f4445d.clear();
                }
                for (int i5 = 0; i5 < size; i5++) {
                    b bVar = bVarArr[i5];
                    int size2 = bVar.f4449b.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        c cVar = bVar.f4449b.get(i6);
                        if (!cVar.f4453d) {
                            cVar.f4451b.onReceive(aVar.f4442a, bVar.f4448a);
                        }
                    }
                }
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f4448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f4449b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f4448a = intent;
            this.f4449b = arrayList;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IntentFilter f4450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f4451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4453d;

        public c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            this.f4450a = intentFilter;
            this.f4451b = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f4451b);
            sb.append(" filter=");
            sb.append(this.f4450a);
            if (this.f4453d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public a(Context context) {
        this.f4442a = context;
        this.f4446e = new HandlerC0060a(context.getMainLooper());
    }

    public static a a(Context context) {
        a aVar;
        synchronized (f) {
            if (f4441g == null) {
                f4441g = new a(StubApp.getOrigApplicationContext(context.getApplicationContext()));
            }
            aVar = f4441g;
        }
        return aVar;
    }

    public final void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f4443b) {
            c cVar = new c(broadcastReceiver, intentFilter);
            ArrayList<c> arrayList = this.f4443b.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f4443b.put(broadcastReceiver, arrayList);
            }
            arrayList.add(cVar);
            for (int i5 = 0; i5 < intentFilter.countActions(); i5++) {
                String action = intentFilter.getAction(i5);
                ArrayList<c> arrayList2 = this.f4444c.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f4444c.put(action, arrayList2);
                }
                arrayList2.add(cVar);
            }
        }
    }

    public final void c(Intent intent) {
        ArrayList<c> arrayList;
        int i5;
        String str;
        synchronized (this.f4443b) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f4442a.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z5 = (intent.getFlags() & 8) != 0;
            if (z5) {
                Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<c> arrayList2 = this.f4444c.get(intent.getAction());
            if (arrayList2 != null) {
                if (z5) {
                    Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                }
                ArrayList arrayList3 = null;
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    c cVar = arrayList2.get(i6);
                    if (z5) {
                        Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f4450a);
                    }
                    if (cVar.f4452c) {
                        if (z5) {
                            Log.v("LocalBroadcastManager", "  Filter's target already added");
                        }
                        arrayList = arrayList2;
                        i5 = i6;
                        str = action;
                    } else {
                        arrayList = arrayList2;
                        i5 = i6;
                        str = action;
                        int iMatch = cVar.f4450a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                        if (iMatch >= 0) {
                            if (z5) {
                                Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                            }
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(cVar);
                            cVar.f4452c = true;
                        } else if (z5) {
                            Log.v("LocalBroadcastManager", "  Filter did not match: " + (iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : PictureFragment.KEY_TYPE : "data" : "action" : "category"));
                        }
                    }
                    i6 = i5 + 1;
                    arrayList2 = arrayList;
                    action = str;
                }
                if (arrayList3 != null) {
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        ((c) arrayList3.get(i7)).f4452c = false;
                    }
                    this.f4445d.add(new b(intent, arrayList3));
                    if (!this.f4446e.hasMessages(1)) {
                        this.f4446e.sendEmptyMessage(1);
                    }
                }
            }
        }
    }

    public final void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f4443b) {
            ArrayList<c> arrayListRemove = this.f4443b.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                c cVar = arrayListRemove.get(size);
                cVar.f4453d = true;
                for (int i5 = 0; i5 < cVar.f4450a.countActions(); i5++) {
                    String action = cVar.f4450a.getAction(i5);
                    ArrayList<c> arrayList = this.f4444c.get(action);
                    if (arrayList != null) {
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            c cVar2 = arrayList.get(size2);
                            if (cVar2.f4451b == broadcastReceiver) {
                                cVar2.f4453d = true;
                                arrayList.remove(size2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.f4444c.remove(action);
                        }
                    }
                }
            }
        }
    }
}
