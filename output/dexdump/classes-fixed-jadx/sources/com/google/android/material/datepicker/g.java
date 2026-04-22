package com.google.android.material.datepicker;

import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.o;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g<S> extends x<S> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2219m = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.datepicker.d<S> f2221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2222e;
    public s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.datepicker.c f2224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f2225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f2226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f2227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f2228l;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2229a;

        public a(int i5) {
            this.f2229a = i5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = g.this.f2226j;
            if (recyclerView.f1596v) {
                return;
            }
            RecyclerView.l lVar = recyclerView.f1584m;
            if (lVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                lVar.s0(recyclerView, this.f2229a);
            }
        }
    }

    public class b extends g0.a {
        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCollectionInfo(null);
        }
    }

    public class c extends z {
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i5, int i6) {
            super(i5);
            this.E = i6;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void v0(RecyclerView.w wVar, int[] iArr) {
            int i5 = this.E;
            g gVar = g.this;
            if (i5 == 0) {
                iArr[0] = gVar.f2226j.getWidth();
                iArr[1] = gVar.f2226j.getWidth();
            } else {
                iArr[0] = gVar.f2226j.getHeight();
                iArr[1] = gVar.f2226j.getHeight();
            }
        }
    }

    public class d implements e {
        public d() {
        }
    }

    public interface e {
    }

    @Override // com.google.android.material.datepicker.x
    public final boolean a(o.c cVar) {
        return super.a(cVar);
    }

    public final void b(int i5) {
        this.f2226j.post(new a(i5));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f2220c = bundle.getInt("THEME_RES_ID_KEY");
        this.f2221d = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f2222e = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f2220c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f2221d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2222e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f);
    }

    public final void c(s sVar) {
        RecyclerView recyclerView;
        int i5;
        s sVar2 = ((v) this.f2226j.getAdapter()).f2280d.f2186a;
        Calendar calendar = sVar2.f2266a;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i6 = sVar.f2268d;
        int i7 = sVar2.f2268d;
        int i8 = sVar.f2267c;
        int i9 = sVar2.f2267c;
        int i10 = (i8 - i9) + ((i6 - i7) * 12);
        s sVar3 = this.f;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i11 = i10 - ((sVar3.f2267c - i9) + ((sVar3.f2268d - i7) * 12));
        boolean z5 = Math.abs(i11) > 3;
        boolean z6 = i11 > 0;
        this.f = sVar;
        if (!z5 || !z6) {
            if (z5) {
                recyclerView = this.f2226j;
                i5 = i10 + 3;
            }
            b(i10);
        }
        recyclerView = this.f2226j;
        i5 = i10 - 3;
        recyclerView.Z(i5);
        b(i10);
    }

    public final void d(int i5) {
        this.f2223g = i5;
        if (i5 == 2) {
            this.f2225i.getLayoutManager().i0(this.f.f2268d - ((d0) this.f2225i.getAdapter()).f2213c.f2222e.f2186a.f2268d);
            this.f2227k.setVisibility(0);
            this.f2228l.setVisibility(8);
            return;
        }
        if (i5 == 1) {
            this.f2227k.setVisibility(8);
            this.f2228l.setVisibility(0);
            c(this.f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x013a, code lost:
    
        r9 = new androidx.recyclerview.widget.u();
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5;
        int i6;
        androidx.recyclerview.widget.u uVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f2220c);
        this.f2224h = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.f2222e.f2186a;
        if (o.b(contextThemeWrapper)) {
            i5 = R.layout.mtrl_calendar_vertical;
            i6 = 1;
        } else {
            i5 = R.layout.mtrl_calendar_horizontal;
            i6 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i5, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        g0.p.n(gridView, new b());
        gridView.setAdapter((ListAdapter) new f());
        gridView.setNumColumns(sVar.f2269e);
        gridView.setEnabled(false);
        this.f2226j = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        getContext();
        this.f2226j.setLayoutManager(new c(i6, i6));
        this.f2226j.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.f2221d, this.f2222e, new d());
        this.f2226j.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f2225i = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f2225i.setLayoutManager(new GridLayoutManager(integer));
            this.f2225i.setAdapter(new d0(this));
            this.f2225i.g(new h(this));
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            g0.p.n(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f2227k = viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f2228l = viewInflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            d(1);
            materialButton.setText(this.f.m(viewInflate.getContext()));
            this.f2226j.h(new j(this, vVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, vVar));
            materialButton2.setOnClickListener(new m(this, vVar));
        }
        if (!o.b(contextThemeWrapper) && (recyclerView2 = uVar.f1747a) != (recyclerView = this.f2226j)) {
            a0.a aVar = uVar.f1748b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f1571f0;
                if (arrayList != null) {
                    arrayList.remove(aVar);
                }
                uVar.f1747a.setOnFlingListener(null);
            }
            uVar.f1747a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                uVar.f1747a.h(aVar);
                uVar.f1747a.setOnFlingListener(uVar);
                new Scroller(uVar.f1747a.getContext(), new DecelerateInterpolator());
                uVar.b();
            }
        }
        RecyclerView recyclerView4 = this.f2226j;
        s sVar2 = this.f;
        s sVar3 = vVar.f2280d.f2186a;
        if (!(sVar3.f2266a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        recyclerView4.Z((sVar2.f2267c - sVar3.f2267c) + ((sVar2.f2268d - sVar3.f2268d) * 12));
        return viewInflate;
    }
}
