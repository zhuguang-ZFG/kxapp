package com.kvenjoy.kdraw.note;

import java.util.concurrent.ThreadPoolExecutor;
import n4.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2754a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2755c;

    public /* synthetic */ a(int i5, Object obj) {
        this.f2754a = i5;
        this.f2755c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2754a) {
            case 0:
                ((EditNoteForamtFragment) this.f2755c).lambda$onCreateView$0();
                return;
            default:
                f fVar = (f) this.f2755c;
                ThreadPoolExecutor threadPoolExecutor = f.f4043g;
                fVar.getClass();
                while (true) {
                    long jA = fVar.a(System.nanoTime());
                    if (jA == -1) {
                        return;
                    }
                    if (jA > 0) {
                        long j5 = jA / 1000000;
                        long j6 = jA - (1000000 * j5);
                        synchronized (fVar) {
                            try {
                                fVar.wait(j5, (int) j6);
                                break;
                            } catch (InterruptedException unused) {
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
