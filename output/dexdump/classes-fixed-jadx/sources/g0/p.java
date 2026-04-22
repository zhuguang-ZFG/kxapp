package g0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.kvenjoy.kdraw.R;
import g0.a;
import g0.y;
import h0.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, v> f3208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f3209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f3210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ThreadLocal<Rect> f3211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3212e;
    public static final a f;

    public class a implements m {
        @Override // g0.m
        public final g0.c a(g0.c cVar) {
            return cVar;
        }
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f3214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3216d;

        public b(int i5, Class<T> cls, int i6, int i7) {
            this.f3213a = i5;
            this.f3214b = cls;
            this.f3216d = i6;
            this.f3215c = i7;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t);

        public abstract boolean e(T t, T t5);

        public final T c(View view) {
            if (Build.VERSION.SDK_INT >= this.f3215c) {
                return a(view);
            }
            T t = (T) view.getTag(this.f3213a);
            if (this.f3214b.isInstance(t)) {
                return t;
            }
            return null;
        }

        public final void d(View view, T t) {
            if (Build.VERSION.SDK_INT >= this.f3215c) {
                b(view, t);
                return;
            }
            if (e(c(view), t)) {
                View.AccessibilityDelegate accessibilityDelegateC = p.c(view);
                g0.a aVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a.C0042a ? ((a.C0042a) accessibilityDelegateC).f3180a : new g0.a(accessibilityDelegateC);
                if (aVar == null) {
                    aVar = new g0.a();
                }
                p.n(view, aVar);
                view.setTag(this.f3213a, t);
                p.g(view, this.f3216d);
            }
        }
    }

    public static class c {
        public static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static y b(View view, y yVar, Rect rect) {
            WindowInsets windowInsetsF = yVar.f();
            if (windowInsetsF != null) {
                return y.g(view.computeSystemWindowInsets(windowInsetsF, rect), view);
            }
            rect.setEmpty();
            return yVar;
        }

        public static void d(View view, k kVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, kVar);
            }
            if (kVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, kVar));
            }
        }

        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public y f3217a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f3218b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ k f3219c;

            public a(View view, k kVar) {
                this.f3218b = view;
                this.f3219c = kVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                y yVarG = y.g(windowInsets, view);
                int i5 = Build.VERSION.SDK_INT;
                k kVar = this.f3219c;
                if (i5 < 30) {
                    c.a(windowInsets, this.f3218b);
                    if (yVarG.equals(this.f3217a)) {
                        return kVar.a(view, yVarG).f();
                    }
                }
                this.f3217a = yVarG;
                y yVarA = kVar.a(view, yVarG);
                if (i5 >= 30) {
                    return yVarA.f();
                }
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                view.requestApplyInsets();
                return yVarA.f();
            }
        }

        public static y c(View view) {
            if (y.a.f3234d && view.isAttachedToWindow()) {
                try {
                    Object obj = y.a.f3231a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) y.a.f3232b.get(obj);
                        Rect rect2 = (Rect) y.a.f3233c.get(obj);
                        if (rect != null && rect2 != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            y.e dVar = i5 >= 30 ? new y.d() : i5 >= 29 ? new y.c() : new y.b();
                            dVar.c(z.b.a(rect.left, rect.top, rect.right, rect.bottom));
                            dVar.d(z.b.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                            y yVarB = dVar.b();
                            yVarB.f3230a.m(yVarB);
                            yVarB.f3230a.d(view.getRootView());
                            return yVarB;
                        }
                    }
                } catch (IllegalAccessException e5) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e5.getMessage(), e5);
                }
            }
            return null;
        }
    }

    public static class e {
        public static void a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5, int i6) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i5, i6);
        }
    }

    public interface f {
        boolean a();
    }

    public static class g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f3220d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f3221a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f3222b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f3223c = null;

        public static boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((f) arrayList.get(size)).a()) {
                    return true;
                }
            }
            return false;
        }

        public final View a(View view, KeyEvent keyEvent) {
            View viewA;
            WeakHashMap<View, Boolean> weakHashMap = this.f3221a;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                do {
                    childCount--;
                    if (childCount >= 0) {
                        viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                    }
                } while (viewA == null);
                return viewA;
            }
            if (b(view, keyEvent)) {
                return view;
            }
            return null;
        }
    }

    public static v a(View view) {
        if (f3208a == null) {
            f3208a = new WeakHashMap<>();
        }
        v vVar = f3208a.get(view);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(view);
        f3208a.put(view, vVar2);
        return vVar2;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static Rect f() {
        if (f3211d == null) {
            f3211d = new ThreadLocal<>();
        }
        Rect rect = f3211d.get();
        if (rect == null) {
            rect = new Rect();
            f3211d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void k(View view, int i5) {
        ArrayList arrayListE = e(view);
        for (int i6 = 0; i6 < arrayListE.size(); i6++) {
            if (((d.a) arrayListE.get(i6)).a() == i5) {
                arrayListE.remove(i6);
                return;
            }
        }
    }

    public static void m(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            e.a(view, context, iArr, attributeSet, typedArray, i5, 0);
        }
    }

    public static void o(View view, o oVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            view.setPointerIcon((PointerIcon) (oVar != null ? oVar.f3207a : null));
        }
    }

    public static void p(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static class d {
        public static y a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            y yVarG = y.g(rootWindowInsets, null);
            y.k kVar = yVarG.f3230a;
            kVar.m(yVarG);
            kVar.d(view.getRootView());
            return yVarG;
        }
    }

    static {
        new AtomicInteger(1);
        f3208a = null;
        f3210c = false;
        f3212e = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f = new a();
        new WeakHashMap();
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = g.f3220d;
        g gVar = (g) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (gVar == null) {
            gVar = new g();
            view.setTag(R.id.tag_unhandled_key_event_manager, gVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = gVar.f3221a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = g.f3220d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (gVar.f3221a == null) {
                        gVar.f3221a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = g.f3220d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            gVar.f3221a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                gVar.f3221a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View viewA = gVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (gVar.f3222b == null) {
                    gVar.f3222b = new SparseArray<>();
                }
                gVar.f3222b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f3210c) {
            return null;
        }
        if (f3209b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3209b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3210c = true;
                return null;
            }
        }
        Object obj = f3209b.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = view.getAccessibilityPaneTitle();
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static void h(View view, int i5) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i5);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        view.offsetLeftAndRight(i5);
        if (view.getVisibility() == 0) {
            p(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                p((View) parent2);
            }
        }
        if (z5 && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    public static void i(View view, int i5) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i5);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        view.offsetTopAndBottom(i5);
        if (view.getVisibility() == 0) {
            p(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                p((View) parent2);
            }
        }
        if (z5 && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g0.c j(View view, g0.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        l lVar = (l) view.getTag(R.id.tag_on_receive_content_listener);
        m mVar = f;
        if (lVar == null) {
            if (view instanceof m) {
                mVar = (m) view;
            }
            return mVar.a(cVar);
        }
        g0.c cVarA = lVar.a(view, cVar);
        if (cVarA == null) {
            return null;
        }
        if (view instanceof m) {
            mVar = (m) view;
        }
        return mVar.a(cVarA);
    }

    public static void l(View view, d.a aVar, h0.f fVar) {
        d.a aVar2 = new d.a(null, aVar.f3356b, null, fVar, aVar.f3357c);
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        g0.a aVar3 = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a.C0042a ? ((a.C0042a) accessibilityDelegateC).f3180a : new g0.a(accessibilityDelegateC);
        if (aVar3 == null) {
            aVar3 = new g0.a();
        }
        n(view, aVar3);
        k(view, aVar2.a());
        e(view).add(aVar2);
        g(view, 0);
    }

    public static void n(View view, g0.a aVar) {
        if (aVar == null && (c(view) instanceof a.C0042a)) {
            aVar = new g0.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f3179b);
    }

    public static void g(View view, int i5) {
        boolean z5;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (!accessibilityManager.isEnabled()) {
            return;
        }
        if (d(view) != null && view.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i6 = 32;
        if (view.getAccessibilityLiveRegion() == 0 && !z5) {
            if (i5 == 32) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.setEventType(32);
                accessibilityEventObtain.setContentChangeTypes(i5);
                accessibilityEventObtain.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.getText().add(d(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i5);
                    return;
                } catch (AbstractMethodError e5) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e5);
                    return;
                }
            }
            return;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
        if (!z5) {
            i6 = 2048;
        }
        accessibilityEventObtain2.setEventType(i6);
        accessibilityEventObtain2.setContentChangeTypes(i5);
        if (z5) {
            accessibilityEventObtain2.getText().add(d(view));
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (((View) parent).getImportantForAccessibility() == 4) {
                    view.setImportantForAccessibility(2);
                    break;
                }
                parent = parent.getParent();
            }
        }
        view.sendAccessibilityEventUnchecked(accessibilityEventObtain2);
    }
}
