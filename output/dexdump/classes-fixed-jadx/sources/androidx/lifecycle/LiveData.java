package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.m;
import androidx.lifecycle.f;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1442j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1443a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.b<p<? super T>, LiveData<T>.b> f1444b = new k.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1445c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1447e;
    public volatile Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1450i;

    public class LifecycleBoundObserver extends LiveData<T>.b implements h {
        public LifecycleBoundObserver() {
            throw null;
        }

        @Override // androidx.lifecycle.h
        public final void a(j jVar, f.b bVar) {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final void i() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean j() {
            throw null;
        }
    }

    public class a extends LiveData<T>.b {
        public a(LiveData liveData, p<? super T> pVar) {
            super(pVar);
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean j() {
            return true;
        }
    }

    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p<? super T> f1451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1453c = -1;

        public b(p<? super T> pVar) {
            this.f1451a = pVar;
        }

        public void i() {
        }

        public abstract boolean j();

        public final void h(boolean z5) {
            if (z5 == this.f1452b) {
                return;
            }
            this.f1452b = z5;
            int i5 = z5 ? 1 : -1;
            LiveData liveData = LiveData.this;
            int i6 = liveData.f1445c;
            liveData.f1445c = i5 + i6;
            if (!liveData.f1446d) {
                liveData.f1446d = true;
                while (true) {
                    try {
                        int i7 = liveData.f1445c;
                        if (i6 == i7) {
                            break;
                        }
                        boolean z6 = i6 == 0 && i7 > 0;
                        boolean z7 = i6 > 0 && i7 == 0;
                        if (z6) {
                            liveData.e();
                        } else if (z7) {
                            liveData.f();
                        }
                        i6 = i7;
                    } finally {
                        liveData.f1446d = false;
                    }
                }
            }
            if (this.f1452b) {
                liveData.c(this);
            }
        }
    }

    public LiveData() {
        Object obj = f1442j;
        this.f = obj;
        this.f1447e = obj;
        this.f1448g = -1;
    }

    public void e() {
    }

    public void f() {
    }

    public void g(p<? super T> pVar) {
        a("removeObserver");
        LiveData<T>.b bVarB = this.f1444b.b(pVar);
        if (bVarB == null) {
            return;
        }
        bVarB.i();
        bVarB.h(false);
    }

    public final void b(LiveData<T>.b bVar) {
        if (bVar.f1452b) {
            if (!bVar.j()) {
                bVar.h(false);
                return;
            }
            int i5 = bVar.f1453c;
            int i6 = this.f1448g;
            if (i5 >= i6) {
                return;
            }
            bVar.f1453c = i6;
            p<? super T> pVar = bVar.f1451a;
            Object obj = this.f1447e;
            m.d dVar = (m.d) pVar;
            dVar.getClass();
            if (((j) obj) != null) {
                androidx.fragment.app.m mVar = androidx.fragment.app.m.this;
                if (mVar.mShowsDialog) {
                    View viewRequireView = mVar.requireView();
                    if (viewRequireView.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (mVar.mDialog != null) {
                        if (androidx.fragment.app.w.G(3)) {
                            Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + mVar.mDialog);
                        }
                        mVar.mDialog.setContentView(viewRequireView);
                    }
                }
            }
        }
    }

    public final void c(LiveData<T>.b bVar) {
        if (this.f1449h) {
            this.f1450i = true;
            return;
        }
        this.f1449h = true;
        do {
            this.f1450i = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                k.b<p<? super T>, LiveData<T>.b> bVar2 = this.f1444b;
                bVar2.getClass();
                b.d dVar = new b.d();
                bVar2.f3533d.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((b) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1450i) {
                        break;
                    }
                }
            }
        } while (this.f1450i);
        this.f1449h = false;
    }

    public final void d(p<? super T> pVar) {
        LiveData<T>.b bVar;
        a("observeForever");
        a aVar = new a(this, pVar);
        k.b<p<? super T>, LiveData<T>.b> bVar2 = this.f1444b;
        b.c<p<? super T>, LiveData<T>.b> cVarA = bVar2.a(pVar);
        if (cVarA != null) {
            bVar = cVarA.f3536c;
        } else {
            b.c<K, V> cVar = new b.c<>(pVar, aVar);
            bVar2.f3534e++;
            b.c<p<? super T>, LiveData<T>.b> cVar2 = bVar2.f3532c;
            if (cVar2 == 0) {
                bVar2.f3531a = cVar;
            } else {
                cVar2.f3537d = cVar;
                cVar.f3538e = cVar2;
            }
            bVar2.f3532c = cVar;
            bVar = null;
        }
        LiveData<T>.b bVar3 = bVar;
        if (bVar3 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVar3 != null) {
            return;
        }
        aVar.h(true);
    }

    public static void a(String str) {
        boolean z5;
        j.a.k().f3447b.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
        } else {
            throw new IllegalStateException(androidx.activity.b.l("Cannot invoke ", str, " on a background thread"));
        }
    }
}
