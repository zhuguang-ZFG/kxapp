package y1;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.m0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f6113a;

    public n(o oVar) {
        this.f6113a = oVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        Object item;
        o oVar = this.f6113a;
        if (i5 < 0) {
            m0 m0Var = oVar.f6114e;
            item = !m0Var.b() ? null : m0Var.f855d.getSelectedItem();
        } else {
            item = oVar.getAdapter().getItem(i5);
        }
        o.a(oVar, item);
        AdapterView.OnItemClickListener onItemClickListener = oVar.getOnItemClickListener();
        m0 m0Var2 = oVar.f6114e;
        if (onItemClickListener != null) {
            if (view == null || i5 < 0) {
                view = m0Var2.b() ? m0Var2.f855d.getSelectedView() : null;
                i5 = !m0Var2.b() ? -1 : m0Var2.f855d.getSelectedItemPosition();
                j5 = !m0Var2.b() ? Long.MIN_VALUE : m0Var2.f855d.getSelectedItemId();
            }
            onItemClickListener.onItemClick(m0Var2.f855d, view, i5, j5);
        }
        m0Var2.dismiss();
    }
}
