package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p1.l;
import v1.f;
import v1.i;
import y1.g;
import y1.h;
import y1.i;
import y1.j;
import y1.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f2427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0028b f2428e;
    public final c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f2429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    public final e f2430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public StateListDrawable f2434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v1.f f2435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AccessibilityManager f2436n;
    public ValueAnimator o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f2437p;

    public class a extends l {

        /* JADX INFO: renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0027a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2439a;

            public RunnableC0027a(AutoCompleteTextView autoCompleteTextView) {
                this.f2439a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsPopupShowing = this.f2439a.isPopupShowing();
                a aVar = a.this;
                b.this.f(zIsPopupShowing);
                b.this.f2431i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // p1.l, android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            b bVar = b.this;
            EditText editText = bVar.f6087a.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (bVar.f2436n.isTouchExplorationEnabled()) {
                if ((autoCompleteTextView.getKeyListener() != null) && !bVar.f6089c.hasFocus()) {
                    autoCompleteTextView.dismissDropDown();
                }
            }
            autoCompleteTextView.post(new RunnableC0027a(autoCompleteTextView));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class ViewOnFocusChangeListenerC0028b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0028b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z5) {
            b bVar = b.this;
            bVar.f6087a.setEndIconActivated(z5);
            if (z5) {
                return;
            }
            bVar.f(false);
            bVar.f2431i = false;
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = b.this;
            b.d(bVar, (AutoCompleteTextView) bVar.f6087a.getEditText());
        }
    }

    public b(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2427d = new a();
        this.f2428e = new ViewOnFocusChangeListenerC0028b();
        this.f = new c(textInputLayout);
        this.f2429g = new d();
        this.f2430h = new e();
        this.f2431i = false;
        this.f2432j = false;
        this.f2433k = Long.MAX_VALUE;
    }

    @Override // y1.k
    public final boolean b(int i5) {
        return i5 != 0;
    }

    public final void f(boolean z5) {
        if (this.f2432j != z5) {
            this.f2432j = z5;
            this.f2437p.cancel();
            this.o.start();
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, g0.a
        public final void d(View view, h0.d dVar) {
            boolean z5;
            super.d(view, dVar);
            boolean zIsShowingHintText = true;
            if (b.this.f6087a.getEditText().getKeyListener() != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                dVar.g(Spinner.class.getName());
            }
            int i5 = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            if (i5 >= 26) {
                zIsShowingHintText = accessibilityNodeInfo.isShowingHintText();
            } else {
                Bundle extras = accessibilityNodeInfo.getExtras();
                if (extras == null || (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) != 4) {
                    zIsShowingHintText = false;
                }
            }
            if (zIsShowingHintText) {
                dVar.i(null);
            }
        }

        @Override // g0.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            b bVar = b.this;
            EditText editText = bVar.f6087a.getEditText();
            if (editText instanceof AutoCompleteTextView) {
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                boolean z5 = true;
                if (accessibilityEvent.getEventType() == 1 && bVar.f2436n.isTouchExplorationEnabled()) {
                    if (bVar.f6087a.getEditText().getKeyListener() == null) {
                        z5 = false;
                    }
                    if (!z5) {
                        b.d(bVar, autoCompleteTextView);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f5  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(TextInputLayout textInputLayout) {
            Drawable drawable;
            boolean z5;
            boolean z6;
            EditText editText = textInputLayout.getEditText();
            if (editText instanceof AutoCompleteTextView) {
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                b bVar = b.this;
                int boxBackgroundMode = bVar.f6087a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    drawable = bVar.f2435m;
                } else {
                    if (boxBackgroundMode == 1) {
                        drawable = bVar.f2434l;
                    }
                    z5 = false;
                    if (autoCompleteTextView.getKeyListener() == null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        TextInputLayout textInputLayout2 = bVar.f6087a;
                        int boxBackgroundMode2 = textInputLayout2.getBoxBackgroundMode();
                        v1.f boxBackground = textInputLayout2.getBoxBackground();
                        int iE = c.a.E(autoCompleteTextView, R.attr.colorControlHighlight);
                        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
                        if (boxBackgroundMode2 == 2) {
                            int iE2 = c.a.E(autoCompleteTextView, R.attr.colorSurface);
                            v1.f fVar = new v1.f(boxBackground.f5220a.f5240a);
                            int iS = c.a.S(iE, iE2, 0.1f);
                            fVar.j(new ColorStateList(iArr, new int[]{iS, 0}));
                            fVar.setTint(iE2);
                            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iS, iE2});
                            v1.f fVar2 = new v1.f(boxBackground.f5220a.f5240a);
                            fVar2.setTint(-1);
                            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, fVar, fVar2), boxBackground});
                            WeakHashMap<View, v> weakHashMap = p.f3208a;
                            autoCompleteTextView.setBackground(layerDrawable);
                        } else if (boxBackgroundMode2 == 1) {
                            int boxBackgroundColor = textInputLayout2.getBoxBackgroundColor();
                            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{c.a.S(iE, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                            autoCompleteTextView.setBackground(rippleDrawable);
                        }
                    }
                    autoCompleteTextView.setOnTouchListener(new h(bVar, autoCompleteTextView));
                    autoCompleteTextView.setOnFocusChangeListener(bVar.f2428e);
                    autoCompleteTextView.setOnDismissListener(new i(bVar));
                    autoCompleteTextView.setThreshold(0);
                    a aVar = bVar.f2427d;
                    autoCompleteTextView.removeTextChangedListener(aVar);
                    autoCompleteTextView.addTextChangedListener(aVar);
                    textInputLayout.setEndIconCheckable(true);
                    textInputLayout.setErrorIconDrawable((Drawable) null);
                    if (autoCompleteTextView.getKeyListener() != null) {
                        z5 = true;
                    }
                    if (!z5) {
                        WeakHashMap<View, v> weakHashMap3 = p.f3208a;
                        bVar.f6089c.setImportantForAccessibility(2);
                    }
                    textInputLayout.setTextInputAccessibilityDelegate(bVar.f);
                    textInputLayout.setEndIconVisible(true);
                    return;
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
                z5 = false;
                if (autoCompleteTextView.getKeyListener() == null) {
                }
                if (!z6) {
                }
                autoCompleteTextView.setOnTouchListener(new h(bVar, autoCompleteTextView));
                autoCompleteTextView.setOnFocusChangeListener(bVar.f2428e);
                autoCompleteTextView.setOnDismissListener(new i(bVar));
                autoCompleteTextView.setThreshold(0);
                a aVar2 = bVar.f2427d;
                autoCompleteTextView.removeTextChangedListener(aVar2);
                autoCompleteTextView.addTextChangedListener(aVar2);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                if (autoCompleteTextView.getKeyListener() != null) {
                }
                if (!z5) {
                }
                textInputLayout.setTextInputAccessibilityDelegate(bVar.f);
                textInputLayout.setEndIconVisible(true);
                return;
            }
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2445a;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.f2445a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2445a.removeTextChangedListener(b.this.f2427d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i5) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i5 == 3) {
                autoCompleteTextView.post(new a(autoCompleteTextView));
                if (autoCompleteTextView.getOnFocusChangeListener() == b.this.f2428e) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    public static void d(b bVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            bVar.getClass();
            return;
        }
        bVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f2433k;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            bVar.f2431i = false;
        }
        if (bVar.f2431i) {
            bVar.f2431i = false;
            return;
        }
        bVar.f(!bVar.f2432j);
        if (!bVar.f2432j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // y1.k
    public final void a() {
        Context context = this.f6088b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        v1.f fVarE = e(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        v1.f fVarE2 = e(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f2435m = fVarE;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f2434l = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, fVarE);
        this.f2434l.addState(new int[0], fVarE2);
        Drawable drawableC = d.a.c(context, R.drawable.mtrl_dropdown_arrow);
        TextInputLayout textInputLayout = this.f6087a;
        textInputLayout.setEndIconDrawable(drawableC);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new f());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f2370f0;
        d dVar = this.f2429g;
        linkedHashSet.add(dVar);
        if (textInputLayout.f != null) {
            dVar.a(textInputLayout);
        }
        textInputLayout.f2378j0.add(this.f2430h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = y0.a.f6057a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new g(this));
        this.f2437p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new g(this));
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new j(this));
        this.f2436n = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public final v1.f e(float f5, float f6, float f7, int i5) {
        i.a aVar = new i.a();
        aVar.f5275e = new v1.a(f5);
        aVar.f = new v1.a(f5);
        aVar.f5277h = new v1.a(f6);
        aVar.f5276g = new v1.a(f6);
        v1.i iVar = new v1.i(aVar);
        Paint paint = v1.f.f5219x;
        String simpleName = v1.f.class.getSimpleName();
        Context context = this.f6088b;
        int iB = s1.b.b(context, R.attr.colorSurface, simpleName);
        v1.f fVar = new v1.f();
        fVar.h(context);
        fVar.j(ColorStateList.valueOf(iB));
        fVar.i(f7);
        fVar.setShapeAppearanceModel(iVar);
        f.b bVar = fVar.f5220a;
        if (bVar.f5246h == null) {
            bVar.f5246h = new Rect();
        }
        fVar.f5220a.f5246h.set(0, i5, 0, i5);
        fVar.invalidateSelf();
        return fVar;
    }
}
