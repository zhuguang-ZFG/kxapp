package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f2472u = 0;
    public final MaterialButtonToggleGroup t;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i5 = TimePickerView.f2472u;
            TimePickerView.this.getClass();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar = new a();
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.t = materialButtonToggleGroup;
        materialButtonToggleGroup.f2117e.add(new d(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        f fVar = new f(new GestureDetector(getContext(), new e(this)));
        chip.setOnTouchListener(fVar);
        chip2.setOnTouchListener(fVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i5) {
        super.onVisibilityChanged(view, i5);
        if (view == this && i5 == 0) {
            h();
        }
    }

    public final void h() {
        if (this.t.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.b(this);
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            char c6 = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            HashMap<Integer, b.a> map = bVar.f1042c;
            if (map.containsKey(Integer.valueOf(R.id.material_clock_display))) {
                b.a aVar = map.get(Integer.valueOf(R.id.material_clock_display));
                switch (c6) {
                    case 1:
                        b.C0010b c0010b = aVar.f1046d;
                        c0010b.f1062h = -1;
                        c0010b.f1060g = -1;
                        c0010b.C = -1;
                        c0010b.I = -1;
                        break;
                    case 2:
                        b.C0010b c0010b2 = aVar.f1046d;
                        c0010b2.f1066j = -1;
                        c0010b2.f1064i = -1;
                        c0010b2.D = -1;
                        c0010b2.K = -1;
                        break;
                    case 3:
                        b.C0010b c0010b3 = aVar.f1046d;
                        c0010b3.f1068l = -1;
                        c0010b3.f1067k = -1;
                        c0010b3.E = -1;
                        c0010b3.J = -1;
                        break;
                    case 4:
                        b.C0010b c0010b4 = aVar.f1046d;
                        c0010b4.f1069m = -1;
                        c0010b4.f1070n = -1;
                        c0010b4.F = -1;
                        c0010b4.L = -1;
                        break;
                    case 5:
                        aVar.f1046d.o = -1;
                        break;
                    case 6:
                        b.C0010b c0010b5 = aVar.f1046d;
                        c0010b5.f1071p = -1;
                        c0010b5.f1072q = -1;
                        c0010b5.H = -1;
                        c0010b5.N = -1;
                        break;
                    case 7:
                        b.C0010b c0010b6 = aVar.f1046d;
                        c0010b6.f1073r = -1;
                        c0010b6.f1074s = -1;
                        c0010b6.G = -1;
                        c0010b6.M = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.a(this);
            setConstraintSet(null);
            requestLayout();
        }
    }
}
