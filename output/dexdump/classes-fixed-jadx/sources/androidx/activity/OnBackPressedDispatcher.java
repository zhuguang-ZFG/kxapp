package androidx.activity;

import android.annotation.SuppressLint;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f97a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<e> f98b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements h, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.f f99a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f101c;

        public LifecycleOnBackPressedCancellable(androidx.lifecycle.f fVar, w.c cVar) {
            this.f99a = fVar;
            this.f100b = cVar;
            fVar.a(this);
        }

        @Override // androidx.lifecycle.h
        public final void a(j jVar, f.b bVar) {
            if (bVar == f.b.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                ArrayDeque<e> arrayDeque = onBackPressedDispatcher.f98b;
                e eVar = this.f100b;
                arrayDeque.add(eVar);
                a aVar = onBackPressedDispatcher.new a(eVar);
                eVar.f112b.add(aVar);
                this.f101c = aVar;
                return;
            }
            if (bVar != f.b.ON_STOP) {
                if (bVar == f.b.ON_DESTROY) {
                    cancel();
                }
            } else {
                a aVar2 = this.f101c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public final void cancel() {
            this.f99a.b(this);
            this.f100b.f112b.remove(this);
            a aVar = this.f101c;
            if (aVar != null) {
                aVar.cancel();
                this.f101c = null;
            }
        }
    }

    public class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f103a;

        public a(e eVar) {
            this.f103a = eVar;
        }

        @Override // androidx.activity.a
        public final void cancel() {
            ArrayDeque<e> arrayDeque = OnBackPressedDispatcher.this.f98b;
            e eVar = this.f103a;
            arrayDeque.remove(eVar);
            eVar.f112b.remove(this);
        }
    }

    public OnBackPressedDispatcher(ComponentActivity.a aVar) {
        this.f97a = aVar;
    }

    public final void b() {
        Iterator<e> itDescendingIterator = this.f98b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            e next = itDescendingIterator.next();
            if (next.f111a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f97a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @SuppressLint({"LambdaLast"})
    public final void a(j jVar, w.c cVar) {
        androidx.lifecycle.f lifecycle = jVar.getLifecycle();
        if (((k) lifecycle).f1479b == f.c.DESTROYED) {
            return;
        }
        cVar.f112b.add(new LifecycleOnBackPressedCancellable(lifecycle, cVar));
    }
}
