package androidx.lifecycle;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s extends c {
    final /* synthetic */ r this$0;

    public class a extends c {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            s.this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            r rVar = s.this.this$0;
            int i5 = rVar.f1491a + 1;
            rVar.f1491a = i5;
            if (i5 == 1 && rVar.f1494e) {
                rVar.f1495g.e(f.b.ON_START);
                rVar.f1494e = false;
            }
        }
    }

    public s(r rVar) {
        this.this$0 = rVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new a());
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i5 = t.f1500c;
            ((t) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).f1501a = this.this$0.f1497i;
        }
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        r rVar = this.this$0;
        int i5 = rVar.f1492c - 1;
        rVar.f1492c = i5;
        if (i5 == 0) {
            rVar.f.postDelayed(rVar.f1496h, 700L);
        }
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        r rVar = this.this$0;
        int i5 = rVar.f1491a - 1;
        rVar.f1491a = i5;
        if (i5 == 0 && rVar.f1493d) {
            rVar.f1495g.e(f.b.ON_STOP);
            rVar.f1494e = true;
        }
    }
}
