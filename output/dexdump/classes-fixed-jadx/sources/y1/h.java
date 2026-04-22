package y1;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f6083a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f6084c;

    public h(com.google.android.material.textfield.b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.f6084c = bVar;
        this.f6083a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action == 1) {
            com.google.android.material.textfield.b bVar = this.f6084c;
            bVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f2433k;
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 300) {
                z5 = false;
            }
            if (z5) {
                bVar.f2431i = false;
            }
            com.google.android.material.textfield.b.d(bVar, this.f6083a);
        }
        return false;
    }
}
