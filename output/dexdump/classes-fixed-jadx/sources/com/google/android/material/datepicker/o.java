package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o<S> extends androidx.fragment.app.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f2242s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet<q<? super S>> f2243a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f2244c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f2245d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f2246e = new LinkedHashSet<>();
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d<S> f2247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x<S> f2248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g<S> f2250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f2252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2254n;
    public TextView o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CheckableImageButton f2255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v1.f f2256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Button f2257r;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = o.this;
            for (q<? super S> qVar : oVar.f2243a) {
                oVar.f2247g.h();
                qVar.a();
            }
            oVar.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = o.this;
            Iterator<View.OnClickListener> it = oVar.f2244c.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            oVar.dismiss();
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.w
        public final void a(S s5) {
            int i5 = o.f2242s;
            o oVar = o.this;
            oVar.e();
            oVar.f2257r.setEnabled(oVar.f2247g.f());
        }
    }

    public static boolean b(Context context) {
        return c(context, R.attr.windowFullscreen);
    }

    public static boolean c(Context context, int i5) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(s1.b.b(context, com.kvenjoy.kdraw.R.attr.materialCalendarStyle, g.class.getCanonicalName()), new int[]{i5});
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z5;
    }

    public final void f(CheckableImageButton checkableImageButton) {
        this.f2255p.setContentDescription(checkableImageButton.getContext().getString(this.f2255p.isChecked() ? com.kvenjoy.kdraw.R.string.mtrl_picker_toggle_to_calendar_input_mode : com.kvenjoy.kdraw.R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f2245d.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f2247g = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f2249i = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f2251k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f2252l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f2254n = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f2246e.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f2253m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f2256q);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f2256q, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new l1.a(requireDialog(), rect));
        }
        d();
    }

    public final void e() {
        d<S> dVar = this.f2247g;
        getContext();
        String strB = dVar.b();
        this.o.setContentDescription(String.format(getString(com.kvenjoy.kdraw.R.string.mtrl_picker_announce_current_selection), strB));
        this.o.setText(strB);
    }

    @Override // androidx.fragment.app.m
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int iC = this.f;
        if (iC == 0) {
            iC = this.f2247g.c();
        }
        Dialog dialog = new Dialog(contextRequireContext, iC);
        Context context = dialog.getContext();
        this.f2253m = b(context);
        int iB = s1.b.b(context, com.kvenjoy.kdraw.R.attr.colorSurface, o.class.getCanonicalName());
        v1.f fVar = new v1.f(context, null, com.kvenjoy.kdraw.R.attr.materialCalendarStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_MaterialCalendar);
        this.f2256q = fVar;
        fVar.h(context);
        this.f2256q.j(ColorStateList.valueOf(iB));
        v1.f fVar2 = this.f2256q;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        fVar2.i(decorView.getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f2253m ? com.kvenjoy.kdraw.R.layout.mtrl_picker_fullscreen : com.kvenjoy.kdraw.R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f2253m) {
            viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(a(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(a(context), -1));
            Resources resources = requireContext().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_days_of_week_height);
            int i5 = t.f2272g;
            viewFindViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_month_vertical_padding) * (i5 - 1)) + (resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_day_height) * i5) + resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_picker_header_selection_text);
        this.o = textView;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        textView.setAccessibilityLiveRegion(1);
        this.f2255p = (CheckableImageButton) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f2252l;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f2251k);
        }
        this.f2255p.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f2255p;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, d.a.c(context, com.kvenjoy.kdraw.R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], d.a.c(context, com.kvenjoy.kdraw.R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f2255p.setChecked(this.f2254n != 0);
        g0.p.n(this.f2255p, null);
        f(this.f2255p);
        this.f2255p.setOnClickListener(new p(this));
        this.f2257r = (Button) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.confirm_button);
        if (this.f2247g.f()) {
            this.f2257r.setEnabled(true);
        } else {
            this.f2257r.setEnabled(false);
        }
        this.f2257r.setTag("CONFIRM_BUTTON_TAG");
        this.f2257r.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(com.kvenjoy.kdraw.R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void onStop() {
        this.f2248h.f2284a.clear();
        super.onStop();
    }

    public static int a(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_content_padding);
        s sVar = new s(b0.c());
        int dimensionPixelSize = resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.mtrl_calendar_month_horizontal_padding);
        int i5 = sVar.f2269e;
        return ((i5 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i5) + (dimensionPixelOffset * 2);
    }

    public final void d() {
        x<S> rVar;
        requireContext();
        int iC = this.f;
        if (iC == 0) {
            iC = this.f2247g.c();
        }
        d<S> dVar = this.f2247g;
        com.google.android.material.datepicker.a aVar = this.f2249i;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iC);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f2189e);
        gVar.setArguments(bundle);
        this.f2250j = gVar;
        if (this.f2255p.isChecked()) {
            d<S> dVar2 = this.f2247g;
            com.google.android.material.datepicker.a aVar2 = this.f2249i;
            rVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iC);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            rVar.setArguments(bundle2);
        } else {
            rVar = this.f2250j;
        }
        this.f2248h = rVar;
        e();
        androidx.fragment.app.w childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(childFragmentManager);
        aVar3.d(this.f2248h, com.kvenjoy.kdraw.R.id.mtrl_calendar_frame);
        if (!aVar3.f1283g) {
            aVar3.f1233p.y(aVar3, false);
            this.f2248h.a(new c());
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        s sVarK;
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f2247g);
        a.b bVar = new a.b(this.f2249i);
        s sVar = this.f2250j.f;
        if (sVar != null) {
            bVar.f2194c = Long.valueOf(sVar.f2270g);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f2195d);
        s sVarK2 = s.k(bVar.f2192a);
        s sVarK3 = s.k(bVar.f2193b);
        a.c cVar = (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l5 = bVar.f2194c;
        if (l5 == null) {
            sVarK = null;
        } else {
            sVarK = s.k(l5.longValue());
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(sVarK2, sVarK3, cVar, sVarK));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f2251k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f2252l);
    }
}
