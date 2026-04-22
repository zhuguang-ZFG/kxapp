package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r<S> extends x<S> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d<S> f2263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2264e;

    public class a extends w<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.w
        public final void a(S s5) {
            Iterator<w<S>> it = r.this.f2284a.iterator();
            while (it.hasNext()) {
                it.next().a(s5);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f2262c = bundle.getInt("THEME_RES_ID_KEY");
        this.f2263d = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f2264e = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f2262c));
        d<S> dVar = this.f2263d;
        new a();
        return dVar.i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f2262c);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f2263d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2264e);
    }
}
