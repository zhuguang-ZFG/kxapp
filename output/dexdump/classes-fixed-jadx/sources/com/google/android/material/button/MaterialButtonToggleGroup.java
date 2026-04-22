package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import h0.d;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p1.m;
import p1.n;
import v1.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f2113l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2114a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f2115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f2116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<e> f2117e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer[] f2118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2122k;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton3)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton4)));
        }
    }

    public class b extends g0.a {
        public b() {
        }

        @Override // g0.a
        public final void d(View view, h0.d dVar) {
            int i5;
            this.f3178a.onInitializeAccessibilityNodeInfo(view, dVar.f3345a);
            int i6 = MaterialButtonToggleGroup.f2113l;
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            materialButtonToggleGroup.getClass();
            if (view instanceof MaterialButton) {
                i5 = 0;
                for (int i7 = 0; i7 < materialButtonToggleGroup.getChildCount(); i7++) {
                    if (materialButtonToggleGroup.getChildAt(i7) == view) {
                        break;
                    }
                    if ((materialButtonToggleGroup.getChildAt(i7) instanceof MaterialButton) && materialButtonToggleGroup.d(i7)) {
                        i5++;
                    }
                }
                i5 = -1;
            } else {
                i5 = -1;
            }
            dVar.h(d.b.a(0, 1, i5, 1, ((MaterialButton) view).isChecked()));
        }
    }

    public class c implements MaterialButton.a {
        public c() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public final void a(MaterialButton materialButton, boolean z5) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (materialButtonToggleGroup.f2119h) {
                return;
            }
            if (materialButtonToggleGroup.f2120i) {
                materialButtonToggleGroup.f2122k = z5 ? materialButton.getId() : -1;
            }
            if (materialButtonToggleGroup.e(materialButton.getId(), z5)) {
                materialButtonToggleGroup.b(materialButton.getId(), materialButton.isChecked());
            }
            materialButtonToggleGroup.invalidate();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final v1.a f2126e = new v1.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v1.c f2127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v1.c f2128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v1.c f2129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final v1.c f2130d;

        public d(v1.c cVar, v1.c cVar2, v1.c cVar3, v1.c cVar4) {
            this.f2127a = cVar;
            this.f2128b = cVar3;
            this.f2129c = cVar4;
            this.f2130d = cVar2;
        }
    }

    public interface e {
        void a();
    }

    public class f implements MaterialButton.b {
        public f() {
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (d(i5)) {
                return i5;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            if ((getChildAt(i6) instanceof MaterialButton) && d(i6)) {
                i5++;
            }
        }
        return i5;
    }

    private void setCheckedId(int i5) {
        this.f2122k = i5;
        b(i5, true);
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f2102e.add(this.f2115c);
        materialButton.setOnPressedChangeListenerInternal(this.f2116d);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void b(int i5, boolean z5) {
        Iterator<e> it = this.f2117e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final MaterialButton c(int i5) {
        return (MaterialButton) getChildAt(i5);
    }

    public final boolean d(int i5) {
        return getChildAt(i5).getVisibility() != 8;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f2120i) {
            return this.f2122k;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            MaterialButton materialButtonC = c(i5);
            if (materialButtonC.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonC.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i5, int i6) {
        Integer[] numArr = this.f2118g;
        if (numArr != null && i6 < numArr.length) {
            return numArr[i6].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i6;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        f();
        a();
        super.onMeasure(i5, i6);
    }

    public void setSelectionRequired(boolean z5) {
        this.f2121j = z5;
    }

    public void setSingleSelection(int i5) {
        setSingleSelection(getResources().getBoolean(i5));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i5, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            e(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        i shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f2114a.add(new d(shapeAppearanceModel.f5264e, shapeAppearanceModel.f5266h, shapeAppearanceModel.f, shapeAppearanceModel.f5265g));
        p.n(materialButton, new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            treeMap.put(c(i5), Integer.valueOf(i5));
        }
        this.f2118g = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public void setSingleSelection(boolean z5) {
        if (this.f2120i != z5) {
            this.f2120i = z5;
            this.f2119h = true;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                MaterialButton materialButtonC = c(i5);
                materialButtonC.setChecked(false);
                b(materialButtonC.getId(), false);
            }
            this.f2119h = false;
            setCheckedId(-1);
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(z1.a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f2114a = new ArrayList();
        this.f2115c = new c();
        this.f2116d = new f();
        this.f2117e = new LinkedHashSet<>();
        this.f = new a();
        this.f2119h = false;
        TypedArray typedArrayD = m.d(getContext(), attributeSet, v.a.f5201v, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(2, false));
        this.f2122k = typedArrayD.getResourceId(0, -1);
        this.f2121j = typedArrayD.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayD.recycle();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setImportantForAccessibility(1);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            materialButton.setId(View.generateViewId());
        }
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i5 = firstVisibleChildIndex + 1; i5 < getChildCount(); i5++) {
            MaterialButton materialButtonC = c(i5);
            int iMin = Math.min(materialButtonC.getStrokeWidth(), c(i5 - 1).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams2 = materialButtonC.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = new LinearLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
            }
            if (getOrientation() == 0) {
                layoutParams.setMarginEnd(0);
                layoutParams.setMarginStart(-iMin);
                layoutParams.topMargin = 0;
            } else {
                layoutParams.bottomMargin = 0;
                layoutParams.topMargin = -iMin;
                layoutParams.setMarginStart(0);
            }
            materialButtonC.setLayoutParams(layoutParams);
        }
        if (getChildCount() != 0 && firstVisibleChildIndex != -1) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) c(firstVisibleChildIndex).getLayoutParams();
            if (getOrientation() == 1) {
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            } else {
                layoutParams3.setMarginEnd(0);
                layoutParams3.setMarginStart(0);
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
            }
        }
    }

    public final boolean e(int i5, boolean z5) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f2121j && checkedButtonIds.isEmpty()) {
            View viewFindViewById = findViewById(i5);
            if (viewFindViewById instanceof MaterialButton) {
                this.f2119h = true;
                ((MaterialButton) viewFindViewById).setChecked(true);
                this.f2119h = false;
            }
            this.f2122k = i5;
            return false;
        }
        if (z5 && this.f2120i) {
            checkedButtonIds.remove(Integer.valueOf(i5));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                View viewFindViewById2 = findViewById(iIntValue);
                if (viewFindViewById2 instanceof MaterialButton) {
                    this.f2119h = true;
                    ((MaterialButton) viewFindViewById2).setChecked(false);
                    this.f2119h = false;
                }
                b(iIntValue, false);
            }
        }
        return true;
    }

    public final void f() {
        boolean z5;
        d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i5 = 0; i5 < childCount; i5++) {
            MaterialButton materialButtonC = c(i5);
            if (materialButtonC.getVisibility() != 8) {
                i shapeAppearanceModel = materialButtonC.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                i.a aVar = new i.a(shapeAppearanceModel);
                d dVar2 = (d) this.f2114a.get(i5);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    if (getOrientation() == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    v1.a aVar2 = d.f2126e;
                    if (i5 == firstVisibleChildIndex) {
                        if (z5) {
                            if (n.b(this)) {
                                dVar = new d(aVar2, aVar2, dVar2.f2128b, dVar2.f2129c);
                            } else {
                                dVar = new d(dVar2.f2127a, dVar2.f2130d, aVar2, aVar2);
                            }
                        } else {
                            dVar = new d(dVar2.f2127a, aVar2, dVar2.f2128b, aVar2);
                        }
                    } else if (i5 == lastVisibleChildIndex) {
                        if (z5) {
                            if (n.b(this)) {
                                dVar = new d(dVar2.f2127a, dVar2.f2130d, aVar2, aVar2);
                            } else {
                                dVar = new d(aVar2, aVar2, dVar2.f2128b, dVar2.f2129c);
                            }
                        } else {
                            dVar = new d(aVar2, dVar2.f2130d, aVar2, dVar2.f2129c);
                        }
                    } else {
                        dVar2 = null;
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    aVar.f5275e = new v1.a(0.0f);
                    aVar.f = new v1.a(0.0f);
                    aVar.f5276g = new v1.a(0.0f);
                    aVar.f5277h = new v1.a(0.0f);
                } else {
                    aVar.f5275e = dVar2.f2127a;
                    aVar.f5277h = dVar2.f2130d;
                    aVar.f = dVar2.f2128b;
                    aVar.f5276g = dVar2.f2129c;
                }
                materialButtonC.setShapeAppearanceModel(new i(aVar));
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        MaterialButton materialButton;
        super.onFinishInflate();
        int i5 = this.f2122k;
        if (i5 != -1 && (materialButton = (MaterialButton) findViewById(i5)) != null) {
            materialButton.setChecked(true);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i5;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int visibleButtonCount = getVisibleButtonCount();
        if (this.f2120i) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, visibleButtonCount, false, i5));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f2102e.remove(this.f2115c);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f2114a.remove(iIndexOfChild);
        }
        f();
        a();
    }
}
