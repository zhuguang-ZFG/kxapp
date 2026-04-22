package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.kvenjoy.kdraw.R;
import g0.j;
import g0.k;
import g0.p;
import g0.v;
import g0.y;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CoordinatorLayout extends ViewGroup implements g0.h, g0.i {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f1116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Class<?>[] f1117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Constructor<c>>> f1118w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i f1119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final f0.e f1120y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1121a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.a f1122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1124e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f1128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f1130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f1131m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1132n;
    public y o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1133p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Drawable f1134q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f1135r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f1136s;
    public final j t;

    public class a implements k {
        public a() {
        }

        @Override // g0.k
        public final y a(View view, y yVar) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.o, yVar)) {
                coordinatorLayout.o = yVar;
                boolean z5 = yVar.d() > 0;
                coordinatorLayout.f1133p = z5;
                coordinatorLayout.setWillNotDraw(!z5 && coordinatorLayout.getBackground() == null);
                y.k kVar = yVar.f3230a;
                if (!kVar.j()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i5 = 0; i5 < childCount; i5++) {
                        View childAt = coordinatorLayout.getChildAt(i5);
                        WeakHashMap<View, v> weakHashMap = p.f3208a;
                        if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f1139a != null && kVar.j()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return yVar;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean a(View view, Rect rect) {
            return false;
        }

        public boolean b(View view, View view2) {
            return false;
        }

        public void c(f fVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v5, View view) {
            return false;
        }

        public void e(CoordinatorLayout coordinatorLayout, View view) {
        }

        public void f() {
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v5, int i5) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7) {
            return false;
        }

        public boolean j(View view) {
            return false;
        }

        public void k(CoordinatorLayout coordinatorLayout, V v5, View view, int i5, int i6, int[] iArr, int i7) {
        }

        public void l(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int[] iArr) {
            iArr[0] = iArr[0] + i6;
            iArr[1] = iArr[1] + i7;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v5, Rect rect, boolean z5) {
            return false;
        }

        public void n(View view, Parcelable parcelable) {
        }

        public Parcelable o(View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i5, int i6) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v5, View view, int i5) {
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1135r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.q(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f1135r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f1139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1143e;
        public final int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f1144g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1145h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1146i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1147j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f1148k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View f1149l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f1150m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1151n;
        public boolean o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1152p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Rect f1153q;

        public f() {
            super(-2, -2);
            this.f1140b = false;
            this.f1141c = 0;
            this.f1142d = 0;
            this.f1143e = -1;
            this.f = -1;
            this.f1144g = 0;
            this.f1145h = 0;
            this.f1153q = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            c cVarNewInstance;
            super(context, attributeSet);
            this.f1140b = false;
            this.f1141c = 0;
            this.f1142d = 0;
            this.f1143e = -1;
            this.f = -1;
            this.f1144g = 0;
            this.f1145h = 0;
            this.f1153q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1932d0);
            this.f1141c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f1142d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f1143e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f1144g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f1145h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f1140b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f1116u;
                if (TextUtils.isEmpty(string)) {
                    cVarNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f1116u;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.f1118w;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1117v);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVarNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e5) {
                        throw new RuntimeException(androidx.activity.b.k("Could not inflate Behavior subclass ", string), e5);
                    }
                }
                this.f1139a = cVarNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f1139a;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1140b = false;
            this.f1141c = 0;
            this.f1142d = 0;
            this.f1143e = -1;
            this.f = -1;
            this.f1144g = 0;
            this.f1145h = 0;
            this.f1153q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1140b = false;
            this.f1141c = 0;
            this.f1142d = 0;
            this.f1143e = -1;
            this.f = -1;
            this.f1144g = 0;
            this.f1145h = 0;
            this.f1153q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f1140b = false;
            this.f1141c = 0;
            this.f1142d = 0;
            this.f1143e = -1;
            this.f = -1;
            this.f1144g = 0;
            this.f1145h = 0;
            this.f1153q = new Rect();
        }

        public final boolean a(int i5) {
            if (i5 == 0) {
                return this.f1151n;
            }
            if (i5 != 1) {
                return false;
            }
            return this.o;
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.q(0);
            return true;
        }
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SparseArray<Parcelable> f1155d;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new h[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i5 = parcel.readInt();
            int[] iArr = new int[i5];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1155d = new SparseArray<>(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                this.f1155d.append(iArr[i6], parcelableArray[i6]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            SparseArray<Parcelable> sparseArray = this.f1155d;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i6 = 0; i6 < size; i6++) {
                iArr[i6] = this.f1155d.keyAt(i6);
                parcelableArr[i6] = this.f1155d.valueAt(i6);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i5);
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            float z5 = view.getZ();
            float z6 = view2.getZ();
            if (z5 > z6) {
                return -1;
            }
            return z5 < z6 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f1116u = r0 != null ? r0.getName() : null;
        f1119x = new i();
        f1117v = new Class[]{Context.class, AttributeSet.class};
        f1118w = new ThreadLocal<>();
        f1120y = new f0.e(12);
    }

    public static Rect a() {
        Rect rect = (Rect) f1120y.b();
        return rect == null ? new Rect() : rect;
    }

    public static void w(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f1146i;
        if (i6 != i5) {
            p.h(view, i5 - i6);
            fVar.f1146i = i5;
        }
    }

    public static void x(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f1147j;
        if (i6 != i5) {
            p.i(view, i5 - i6);
            fVar.f1147j = i5;
        }
    }

    public final void b(f fVar, Rect rect, int i5, int i6) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i5 + iMax, i6 + iMax2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final void d(View view, Rect rect, boolean z5) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z5) {
            f(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        c cVar = ((f) view.getLayoutParams()).f1139a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1134q;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.f1121a);
    }

    public final y getLastWindowInsets() {
        return this.o;
    }

    public Drawable getStatusBarBackground() {
        return this.f1134q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // g0.h
    public final void h(View view, View view2, int i5, int i6) {
        j jVar = this.t;
        if (i6 == 1) {
            jVar.f3203b = i5;
        } else {
            jVar.f3202a = i5;
        }
        this.f1130l = view2;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ((f) getChildAt(i7).getLayoutParams()).getClass();
        }
    }

    @Override // g0.h
    public final void i(View view, int i5) {
        j jVar = this.t;
        if (i5 == 1) {
            jVar.f3203b = 0;
        } else {
            jVar.f3202a = 0;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i5)) {
                c cVar = fVar.f1139a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i5);
                }
                if (i5 == 0) {
                    fVar.f1151n = false;
                } else if (i5 == 1) {
                    fVar.o = false;
                }
                fVar.f1152p = false;
            }
        }
        this.f1130l = null;
    }

    public final int k(int i5) {
        StringBuilder sb;
        int[] iArr = this.f1128j;
        if (iArr == null) {
            sb = new StringBuilder("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i5);
        } else {
            if (i5 >= 0 && i5 < iArr.length) {
                return iArr[i5];
            }
            sb = new StringBuilder("Keyline index ");
            sb.append(i5);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    @Override // g0.i
    public final void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z5 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i9) && (cVar = fVar.f1139a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, i6, i7, i8, iArr2);
                    iMax = i7 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i8 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z5) {
            q(1);
        }
    }

    @Override // g0.h
    public final void n(View view, int i5, int i6, int i7, int i8, int i9) {
        m(view, i5, i6, i7, i8, 0, this.f1125g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.f1132n && this.f1131m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1131m);
        }
        View view = this.f1130l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1127i = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1133p || this.f1134q == null) {
            return;
        }
        y yVar = this.o;
        int iD = yVar != null ? yVar.d() : 0;
        if (iD > 0) {
            this.f1134q.setBounds(0, 0, getWidth(), iD);
            this.f1134q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        j(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        n(view, i5, i6, i7, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i5) {
        h(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i5) {
        return o(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        i(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (!z5 || this.f1126h) {
            return;
        }
        v(false);
        this.f1126h = true;
    }

    public final void s(View view, int i5, int i6, int i7) {
        measureChildWithMargins(view, i5, i6, i7, 0);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1135r = onHierarchyChangeListener;
    }

    public void setStatusBarBackgroundColor(int i5) {
        setStatusBarBackground(new ColorDrawable(i5));
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.f1134q;
        if (drawable == null || drawable.isVisible() == z5) {
            return;
        }
        this.f1134q.setVisible(z5, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1134q;
    }

    public static void g(int i5, Rect rect, Rect rect2, f fVar, int i6, int i7) {
        int i8 = fVar.f1141c;
        if (i8 == 0) {
            i8 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, i5);
        int i9 = fVar.f1142d;
        if ((i9 & 7) == 0) {
            i9 |= 8388611;
        }
        if ((i9 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i9 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i9, i5);
        int i10 = absoluteGravity & 7;
        int i11 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i12 = absoluteGravity2 & 7;
        int i13 = absoluteGravity2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int iWidth = i12 != 1 ? i12 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i13 != 16 ? i13 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i10 == 1) {
            iWidth -= i6 / 2;
        } else if (i10 != 5) {
            iWidth -= i6;
        }
        if (i11 == 16) {
            iHeight -= i7 / 2;
        } else if (i11 != 80) {
            iHeight -= i7;
        }
        rect2.set(iWidth, iHeight, i6 + iWidth, i7 + iHeight);
    }

    public final void c(View view) {
        List list = (List) ((n.h) this.f1122c.f5017b).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            View view2 = (View) list.get(i5);
            c cVar = ((f) view2.getLayoutParams()).f1139a;
            if (cVar != null) {
                cVar.d(this, view2, view);
            }
        }
    }

    public final ArrayList e(View view) {
        n.h hVar = (n.h) this.f1122c.f5017b;
        int i5 = hVar.f3928d;
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < i5; i6++) {
            ArrayList arrayList2 = (ArrayList) hVar.j(i6);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(hVar.h(i6));
            }
        }
        ArrayList arrayList3 = this.f1124e;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void f(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = u.b.f5020a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = u.b.f5020a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        u.b.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = u.b.f5021b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        j jVar = this.t;
        return jVar.f3203b | jVar.f3202a;
    }

    @Override // g0.h
    public final void j(View view, int i5, int i6, int[] iArr, int i7) {
        c cVar;
        int childCount = getChildCount();
        boolean z5 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i7) && (cVar = fVar.f1139a) != null) {
                    int[] iArr2 = this.f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i5, i6, iArr2, i7);
                    int[] iArr3 = this.f;
                    iMax = i5 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i6 > 0 ? Math.max(iMax2, iArr3[1]) : Math.min(iMax2, iArr3[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z5) {
            q(1);
        }
    }

    @Override // g0.h
    public final boolean o(View view, View view2, int i5, int i6) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f1139a;
                if (cVar != null) {
                    boolean zP = cVar.p(this, childAt, view, view2, i5, i6);
                    z5 |= zP;
                    if (i6 == 0) {
                        fVar.f1151n = zP;
                    } else if (i6 == 1) {
                        fVar.o = zP;
                    }
                } else if (i6 == 0) {
                    fVar.f1151n = false;
                } else if (i6 == 1) {
                    fVar.o = false;
                }
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        c cVar;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f1121a;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) arrayList.get(i9);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f1139a) == null || !cVar.h(this, view, layoutDirection))) {
                r(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0196  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i5, int i6) {
        boolean z5;
        int i7;
        int i8;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVar;
        int i9;
        ArrayList arrayList;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z6;
        u();
        int childCount = getChildCount();
        int i17 = 0;
        while (true) {
            if (i17 >= childCount) {
                z5 = false;
                break;
            }
            View childAt = getChildAt(i17);
            n.h hVar = (n.h) this.f1122c.f5017b;
            int i18 = hVar.f3928d;
            int i19 = 0;
            while (true) {
                if (i19 < i18) {
                    ArrayList arrayList2 = (ArrayList) hVar.j(i19);
                    if (arrayList2 != null && arrayList2.contains(childAt)) {
                        z6 = true;
                        break;
                    }
                    i19++;
                } else {
                    z6 = false;
                    break;
                }
            }
            if (z6) {
                z5 = true;
                break;
            }
            i17++;
        }
        if (z5 != this.f1132n) {
            if (z5) {
                if (this.f1127i) {
                    if (this.f1131m == null) {
                        this.f1131m = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f1131m);
                }
                this.f1132n = true;
            } else {
                if (this.f1127i && this.f1131m != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f1131m);
                }
                this.f1132n = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int layoutDirection = getLayoutDirection();
        boolean z7 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z8 = this.o != null && getFitsSystemWindows();
        ArrayList arrayList3 = this.f1121a;
        int size3 = arrayList3.size();
        int i22 = suggestedMinimumWidth;
        int i23 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (i24 < size3) {
            View view = (View) arrayList3.get(i24);
            int i25 = iCombineMeasuredStates;
            if (view.getVisibility() == 8) {
                i9 = size3;
                arrayList = arrayList3;
                i12 = paddingLeft;
                i15 = paddingRight;
                i10 = layoutDirection;
                iCombineMeasuredStates = i25;
                i14 = i24;
            } else {
                f fVar = (f) view.getLayoutParams();
                int i26 = fVar.f1143e;
                if (i26 < 0 || mode == 0) {
                    i7 = i24;
                    i8 = i23;
                } else {
                    int iK = k(i26);
                    i7 = i24;
                    int i27 = fVar.f1141c;
                    if (i27 == 0) {
                        i27 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i27, layoutDirection) & 7;
                    i8 = i23;
                    if ((absoluteGravity == 3 && !z7) || (absoluteGravity == 5 && z7)) {
                        iMax = Math.max(0, (size - paddingRight) - iK);
                    } else if ((absoluteGravity == 5 && !z7) || (absoluteGravity == 3 && z7)) {
                        iMax = Math.max(0, iK - paddingLeft);
                    }
                    if (z8 || view.getFitsSystemWindows()) {
                        iMakeMeasureSpec = i5;
                        iMakeMeasureSpec2 = i6;
                    } else {
                        int iC = this.o.c() + this.o.b();
                        int iA = this.o.a() + this.o.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                    }
                    cVar = fVar.f1139a;
                    if (cVar == null) {
                        i14 = i7;
                        i12 = paddingLeft;
                        i13 = i25;
                        int i28 = i8;
                        i15 = paddingRight;
                        i16 = i28;
                        i10 = layoutDirection;
                        i11 = i22;
                        i9 = size3;
                        arrayList = arrayList3;
                        if (!cVar.i(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                        }
                        int iMax2 = Math.max(i11, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i16, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        i22 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i13, view.getMeasuredState());
                        i23 = iMax3;
                    } else {
                        i9 = size3;
                        arrayList = arrayList3;
                        i10 = layoutDirection;
                        i11 = i22;
                        int i29 = i7;
                        i12 = paddingLeft;
                        i13 = i25;
                        i14 = i29;
                        int i30 = i8;
                        i15 = paddingRight;
                        i16 = i30;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax22 = Math.max(i11, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax32 = Math.max(i16, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i22 = iMax22;
                    iCombineMeasuredStates = View.combineMeasuredStates(i13, view.getMeasuredState());
                    i23 = iMax32;
                }
                iMax = 0;
                if (z8) {
                    iMakeMeasureSpec = i5;
                    iMakeMeasureSpec2 = i6;
                    cVar = fVar.f1139a;
                    if (cVar == null) {
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax222 = Math.max(i11, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax322 = Math.max(i16, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i22 = iMax222;
                    iCombineMeasuredStates = View.combineMeasuredStates(i13, view.getMeasuredState());
                    i23 = iMax322;
                }
            }
            i24 = i14 + 1;
            paddingLeft = i12;
            paddingRight = i15;
            layoutDirection = i10;
            size3 = i9;
            arrayList3 = arrayList;
        }
        int i31 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i22, i5, (-16777216) & i31), View.resolveSizeAndState(i23, i6, i31 << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f3800a);
        SparseArray<Parcelable> sparseArray = hVar.f1155d;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c cVar = l(childAt).f1139a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f1139a;
            if (id != -1 && cVar != null && (parcelableO = cVar.o(childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        hVar.f1155d = sparseArray;
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[PHI: r3
  0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0020, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1129k == null) {
            zT = t(motionEvent, 1);
            if (!zT) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.f1129k != null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zT) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return zR;
        }
        zT = false;
        c cVar = ((f) this.f1129k.getLayoutParams()).f1139a;
        if (cVar != null) {
            zR = cVar.r(this, this.f1129k, motionEvent);
        }
        motionEventObtain = null;
        if (this.f1129k != null) {
        }
        if (motionEventObtain != null) {
        }
        if (actionMasked != 1) {
            v(false);
        }
        return zR;
    }

    public final boolean p(View view, int i5, int i6) {
        f0.e eVar = f1120y;
        Rect rectA = a();
        f(view, rectA);
        try {
            return rectA.contains(i5, i6);
        } finally {
            rectA.setEmpty();
            eVar.a(rectA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i5) {
        int i6;
        Rect rect;
        int i7;
        ArrayList arrayList;
        boolean zD;
        boolean z5;
        boolean z6;
        boolean z7;
        int width;
        int i8;
        int i9;
        int i10;
        int height;
        int i11;
        int i12;
        int i13;
        int i14;
        f fVar;
        ArrayList arrayList2;
        int i15;
        Rect rect2;
        int i16;
        View view;
        f0.e eVar;
        f fVar2;
        int i17;
        boolean z8;
        c cVar;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.f1121a;
        int size = arrayList3.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i18 = i5;
        int i19 = 0;
        while (true) {
            f0.e eVar2 = f1120y;
            if (i19 >= size) {
                Rect rect3 = rectA3;
                rectA.setEmpty();
                eVar2.a(rectA);
                rectA2.setEmpty();
                eVar2.a(rectA2);
                rect3.setEmpty();
                eVar2.a(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i19);
            f fVar3 = (f) view2.getLayoutParams();
            if (i18 == 0 && view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i7 = size;
                rect = rectA3;
                i6 = i19;
            } else {
                int i20 = 0;
                while (i20 < i19) {
                    if (fVar3.f1149l == ((View) arrayList3.get(i20))) {
                        f fVar4 = (f) view2.getLayoutParams();
                        if (fVar4.f1148k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            arrayList2 = arrayList3;
                            Rect rectA6 = a();
                            i14 = i20;
                            f(fVar4.f1148k, rectA4);
                            d(view2, rectA5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            i15 = size;
                            int measuredHeight = view2.getMeasuredHeight();
                            i16 = i19;
                            fVar = fVar3;
                            view = view2;
                            rect2 = rectA3;
                            eVar = eVar2;
                            g(layoutDirection, rectA4, rectA6, fVar4, measuredWidth, measuredHeight);
                            if (rectA6.left == rectA5.left && rectA6.top == rectA5.top) {
                                fVar2 = fVar4;
                                i17 = measuredWidth;
                                z8 = false;
                            } else {
                                fVar2 = fVar4;
                                i17 = measuredWidth;
                                z8 = true;
                            }
                            b(fVar2, rectA6, i17, measuredHeight);
                            int i21 = rectA6.left - rectA5.left;
                            int i22 = rectA6.top - rectA5.top;
                            if (i21 != 0) {
                                p.h(view, i21);
                            }
                            if (i22 != 0) {
                                p.i(view, i22);
                            }
                            if (z8 && (cVar = fVar2.f1139a) != null) {
                                cVar.d(this, view, fVar2.f1148k);
                            }
                            rectA4.setEmpty();
                            eVar.a(rectA4);
                            rectA5.setEmpty();
                            eVar.a(rectA5);
                            rectA6.setEmpty();
                            eVar.a(rectA6);
                        } else {
                            i14 = i20;
                            fVar = fVar3;
                            arrayList2 = arrayList3;
                            i15 = size;
                            rect2 = rectA3;
                            i16 = i19;
                            view = view2;
                            eVar = eVar2;
                        }
                    }
                    i20 = i14 + 1;
                    eVar2 = eVar;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i15;
                    i19 = i16;
                    fVar3 = fVar;
                    rectA3 = rect2;
                }
                f fVar5 = fVar3;
                ArrayList arrayList4 = arrayList3;
                int i23 = size;
                Rect rect4 = rectA3;
                i6 = i19;
                View view3 = view2;
                f0.e eVar3 = eVar2;
                d(view3, rectA2, true);
                if (fVar5.f1144g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar5.f1144g, layoutDirection);
                    int i24 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    if (i24 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i24 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i25 = absoluteGravity & 7;
                    if (i25 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i25 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar5.f1145h != 0 && view3.getVisibility() == 0) {
                    WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                    if (view3.isLaidOut() && view3.getWidth() > 0 && view3.getHeight() > 0) {
                        f fVar6 = (f) view3.getLayoutParams();
                        c cVar2 = fVar6.f1139a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                        if (cVar2 == null || !cVar2.a(view3, rectA7)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA7.toShortString() + " | Bounds:" + rectA8.toShortString());
                        }
                        rectA8.setEmpty();
                        eVar3.a(rectA8);
                        if (!rectA7.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar6.f1145h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i12 = (rectA7.top - ((ViewGroup.MarginLayoutParams) fVar6).topMargin) - fVar6.f1147j) >= (i13 = rectA.top)) {
                                z5 = false;
                            } else {
                                x(view3, i13 - i12);
                                z5 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) fVar6).bottomMargin) + fVar6.f1147j) < (i11 = rectA.bottom)) {
                                x(view3, height - i11);
                                z5 = true;
                            }
                            if (!z5) {
                                x(view3, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i9 = (rectA7.left - ((ViewGroup.MarginLayoutParams) fVar6).leftMargin) - fVar6.f1146i) >= (i10 = rectA.left)) {
                                z6 = false;
                            } else {
                                w(view3, i10 - i9);
                                z6 = true;
                            }
                            if ((absoluteGravity2 & 5) != 5 || (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) fVar6).rightMargin) + fVar6.f1146i) >= (i8 = rectA.right)) {
                                z7 = z6;
                            } else {
                                w(view3, width - i8);
                                z7 = true;
                            }
                            if (!z7) {
                                w(view3, 0);
                            }
                        }
                        rectA7.setEmpty();
                        eVar3.a(rectA7);
                    }
                }
                if (i5 != 2) {
                    rect = rect4;
                    rect.set(((f) view3.getLayoutParams()).f1153q);
                    if (rect.equals(rectA2)) {
                        arrayList = arrayList4;
                        i7 = i23;
                        i18 = i5;
                    } else {
                        ((f) view3.getLayoutParams()).f1153q.set(rectA2);
                    }
                } else {
                    rect = rect4;
                }
                int i26 = i6 + 1;
                i7 = i23;
                while (true) {
                    arrayList = arrayList4;
                    if (i26 >= i7) {
                        break;
                    }
                    View view4 = (View) arrayList.get(i26);
                    f fVar7 = (f) view4.getLayoutParams();
                    c cVar3 = fVar7.f1139a;
                    if (cVar3 != null && cVar3.b(view4, view3)) {
                        if (i5 == 0 && fVar7.f1152p) {
                            fVar7.f1152p = false;
                        } else {
                            if (i5 != 2) {
                                zD = cVar3.d(this, view4, view3);
                            } else {
                                cVar3.e(this, view3);
                                zD = true;
                            }
                            if (i5 == 1) {
                                fVar7.f1152p = zD;
                            }
                        }
                    }
                    i26++;
                    arrayList4 = arrayList;
                }
                i18 = i5;
            }
            i19 = i6 + 1;
            rectA3 = rect;
            size = i7;
            arrayList3 = arrayList;
        }
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1134q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1134q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1134q.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1134q;
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                a0.b.c(drawable3, getLayoutDirection());
                this.f1134q.setVisible(getVisibility() == 0, false);
                this.f1134q.setCallback(this);
            }
            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundResource(int i5) {
        Drawable drawable;
        if (i5 != 0) {
            Context context = getContext();
            Object obj = x.a.f5997a;
            drawable = context.getDrawable(i5);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    public final boolean t(MotionEvent motionEvent, int i5) {
        boolean z5;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1123d;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i6) : i6));
        }
        i iVar = f1119x;
        if (iVar != null) {
            Collections.sort(arrayList, iVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zG = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) arrayList.get(i7);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f1139a;
            if (!(zG || z6) || actionMasked == 0) {
                if (!zG && cVar != null) {
                    if (i5 == 0) {
                        zG = cVar.g(this, view, motionEvent);
                    } else if (i5 == 1) {
                        zG = cVar.r(this, view, motionEvent);
                    }
                    if (zG) {
                        this.f1129k = view;
                    }
                }
                if (fVar.f1139a == null) {
                    fVar.f1150m = false;
                }
                boolean z7 = fVar.f1150m;
                if (z7) {
                    z5 = true;
                } else {
                    z5 = z7 | false;
                    fVar.f1150m = z5;
                }
                z6 = z5 && !z7;
                if (z5 && !z6) {
                    break;
                }
            } else if (cVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i5 == 0) {
                    cVar.g(this, view, motionEventObtain);
                } else if (i5 == 1) {
                    cVar.r(this, view, motionEventObtain);
                }
            }
        }
        arrayList.clear();
        return zG;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        Object obj;
        boolean z5;
        c cVar;
        ArrayList arrayList = this.f1121a;
        arrayList.clear();
        u.a aVar = this.f1122c;
        n.h hVar = (n.h) aVar.f5017b;
        int i5 = hVar.f3928d;
        int i6 = 0;
        while (true) {
            obj = aVar.f5016a;
            if (i6 >= i5) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) hVar.j(i6);
            if (arrayList2 != null) {
                arrayList2.clear();
                ((f0.c) obj).a(arrayList2);
            }
            i6++;
        }
        hVar.clear();
        int childCount = getChildCount();
        int i7 = 0;
        loop1: while (true) {
            Object obj2 = aVar.f5017b;
            if (i7 >= childCount) {
                ArrayList arrayList3 = (ArrayList) aVar.f5018c;
                arrayList3.clear();
                HashSet hashSet = (HashSet) aVar.f5019d;
                hashSet.clear();
                n.h hVar2 = (n.h) obj2;
                int i8 = hVar2.f3928d;
                for (int i9 = 0; i9 < i8; i9++) {
                    aVar.b(hVar2.h(i9), arrayList3, hashSet);
                }
                arrayList.addAll(arrayList3);
                Collections.reverse(arrayList);
                return;
            }
            View childAt = getChildAt(i7);
            f fVarL = l(childAt);
            int i10 = fVarL.f;
            if (i10 == -1) {
                fVarL.f1149l = null;
                fVarL.f1148k = null;
            } else {
                View view = fVarL.f1148k;
                if (view == null) {
                    View viewFindViewById = findViewById(i10);
                    fVarL.f1148k = viewFindViewById;
                    if (viewFindViewById != null) {
                        if (viewFindViewById != this) {
                            for (ViewParent parent = viewFindViewById.getParent(); parent != this && parent != null; parent = parent.getParent()) {
                                if (parent != childAt) {
                                    if (parent instanceof View) {
                                        viewFindViewById = parent;
                                    }
                                } else if (!isInEditMode()) {
                                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                }
                            }
                            fVarL.f1149l = viewFindViewById;
                        } else if (!isInEditMode()) {
                            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                        }
                    } else if (!isInEditMode()) {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i10) + " to anchor view " + childAt);
                    }
                    fVarL.f1149l = null;
                    fVarL.f1148k = null;
                } else if (view.getId() != i10) {
                    z5 = false;
                    if (!z5) {
                    }
                } else {
                    View view2 = fVarL.f1148k;
                    for (ViewParent parent2 = view2.getParent(); parent2 != this; parent2 = parent2.getParent()) {
                        if (parent2 == null || parent2 == childAt) {
                            fVarL.f1149l = null;
                            fVarL.f1148k = null;
                            z5 = false;
                            break;
                        }
                        if (parent2 instanceof View) {
                            view2 = parent2;
                        }
                    }
                    fVarL.f1149l = view2;
                    z5 = true;
                    if (!z5) {
                    }
                }
            }
            n.h hVar3 = (n.h) obj2;
            if (!hVar3.containsKey(childAt)) {
                hVar3.put(childAt, null);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i7) {
                    View childAt2 = getChildAt(i11);
                    if (childAt2 != fVarL.f1149l) {
                        WeakHashMap<View, v> weakHashMap = p.f3208a;
                        int layoutDirection = getLayoutDirection();
                        int absoluteGravity = Gravity.getAbsoluteGravity(((f) childAt2.getLayoutParams()).f1144g, layoutDirection);
                        boolean z6 = (absoluteGravity != 0 && (Gravity.getAbsoluteGravity(fVarL.f1145h, layoutDirection) & absoluteGravity) == absoluteGravity) || ((cVar = fVarL.f1139a) != null && cVar.b(childAt, childAt2));
                        if (z6) {
                            if (!((n.h) obj2).containsKey(childAt2)) {
                                n.h hVar4 = (n.h) obj2;
                                if (!hVar4.containsKey(childAt2)) {
                                    hVar4.put(childAt2, null);
                                }
                            }
                            n.h hVar5 = (n.h) obj2;
                            if (!hVar5.containsKey(childAt2) || !hVar5.containsKey(childAt)) {
                                break loop1;
                            }
                            ArrayList arrayList4 = (ArrayList) hVar5.getOrDefault(childAt2, null);
                            if (arrayList4 == null) {
                                arrayList4 = (ArrayList) ((f0.c) obj).b();
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                hVar5.put(childAt2, arrayList4);
                            }
                            arrayList4.add(childAt);
                        } else {
                            continue;
                        }
                    }
                }
            }
            i7++;
        }
        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
    }

    public final void y() {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (!getFitsSystemWindows()) {
            p.c.d(this, null);
            return;
        }
        if (this.f1136s == null) {
            this.f1136s = new a();
        }
        p.c.d(this, this.f1136s);
        setSystemUiVisibility(1280);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f1121a = new ArrayList();
        this.f1122c = new u.a();
        this.f1123d = new ArrayList();
        this.f1124e = new ArrayList();
        this.f = new int[2];
        this.f1125g = new int[2];
        this.t = new j();
        int[] iArr = c.a.f1930c0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f1128j = intArray;
            float f5 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i5 = 0; i5 < length; i5++) {
                this.f1128j[i5] = (int) (r2[i5] * f5);
            }
        }
        this.f1134q = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f l(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f1140b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.f1139a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.f();
                    }
                    fVar.f1139a = behavior;
                    fVar.f1140b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c cVarNewInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        c cVar2 = fVar.f1139a;
                        if (cVar2 != cVarNewInstance) {
                            if (cVar2 != null) {
                                cVar2.f();
                            }
                            fVar.f1139a = cVarNewInstance;
                            fVar.f1140b = true;
                            if (cVarNewInstance != null) {
                                cVarNewInstance.c(fVar);
                            }
                        }
                    } catch (Exception e5) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e5);
                    }
                }
            }
            fVar.f1140b = true;
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v(false);
        if (this.f1132n) {
            if (this.f1131m == null) {
                this.f1131m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1131m);
        }
        if (this.o == null) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.f1127i = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f5, float f6, boolean z5) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f1139a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f5, float f6) {
        c cVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f1139a) != null) {
                    zJ |= cVar.j(view);
                }
            }
        }
        return zJ;
    }

    public final void r(View view, int i5) {
        boolean z5;
        Rect rectA;
        Rect rectA2;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f1148k;
        int i6 = 0;
        if (view2 == null && fVar.f != -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            f0.e eVar = f1120y;
            if (view2 != null) {
                rectA = a();
                rectA2 = a();
                try {
                    f(view2, rectA);
                    f fVar2 = (f) view.getLayoutParams();
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    g(i5, rectA, rectA2, fVar2, measuredWidth, measuredHeight);
                    b(fVar2, rectA2, measuredWidth, measuredHeight);
                    view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                    return;
                } finally {
                    rectA.setEmpty();
                    eVar.a(rectA);
                    rectA2.setEmpty();
                    eVar.a(rectA2);
                }
            }
            int i7 = fVar.f1143e;
            if (i7 >= 0) {
                f fVar3 = (f) view.getLayoutParams();
                int i8 = fVar3.f1141c;
                if (i8 == 0) {
                    i8 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i8, i5);
                int i9 = absoluteGravity & 7;
                int i10 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i5 == 1) {
                    i7 = width - i7;
                }
                int iK = k(i7) - measuredWidth2;
                if (i9 != 1) {
                    if (i9 == 5) {
                        iK += measuredWidth2;
                    }
                } else {
                    iK += measuredWidth2 / 2;
                }
                if (i10 != 16) {
                    if (i10 == 80) {
                        i6 = measuredHeight2 + 0;
                    }
                } else {
                    i6 = 0 + (measuredHeight2 / 2);
                }
                int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(iK, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
                int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i6, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
                view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                return;
            }
            f fVar4 = (f) view.getLayoutParams();
            rectA = a();
            rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
            if (this.o != null) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA.left = this.o.b() + rectA.left;
                    rectA.top = this.o.d() + rectA.top;
                    rectA.right -= this.o.c();
                    rectA.bottom -= this.o.a();
                }
            }
            rectA2 = a();
            int i11 = fVar4.f1141c;
            if ((i11 & 7) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i11 |= 48;
            }
            Gravity.apply(i11, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i5);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
            return;
        }
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        c cVar = ((f) view.getLayoutParams()).f1139a;
        if (cVar != null && cVar.m(this, view, rect, z5)) {
            return true;
        }
        return super.requestChildRectangleOnScreen(view, rect, z5);
    }

    public final void v(boolean z5) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            c cVar = ((f) childAt.getLayoutParams()).f1139a;
            if (cVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z5) {
                    cVar.g(this, childAt, motionEventObtain);
                } else {
                    cVar.r(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            ((f) getChildAt(i6).getLayoutParams()).f1150m = false;
        }
        this.f1129k = null;
        this.f1126h = false;
    }
}
