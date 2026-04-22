package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.t;
import androidx.appcompat.app.y;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.d.a;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.g1;
import androidx.lifecycle.f;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import g0.e;
import g0.p;
import h.a;
import h.e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends androidx.appcompat.app.k implements f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final n.h<String, Integer> f207a0 = new n.h<>();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[] f208b0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final boolean f209c0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final boolean f210d0 = true;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public j[] G;
    public j H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final int N;
    public int O;
    public boolean P;
    public boolean Q;
    public h R;
    public f S;
    public boolean T;
    public int U;
    public boolean W;
    public Rect X;
    public Rect Y;
    public t Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f212e;
    public Window f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.app.j f214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.app.a f215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h.f f216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e0 f218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f219m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k f220n;
    public h.a o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ActionBarContextView f221p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PopupWindow f222q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public o f223r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f225u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ViewGroup f226v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f227w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f228x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f229y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f230z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g0.v f224s = null;
    public final boolean t = true;
    public final a V = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            if ((lVar.U & 1) != 0) {
                lVar.J(0);
            }
            if ((lVar.U & 4096) != 0) {
                lVar.J(108);
            }
            lVar.T = false;
            lVar.U = 0;
        }
    }

    public class b implements androidx.appcompat.app.b {
    }

    public final class c implements j.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
            l.this.F(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackO = l.this.O();
            if (callbackO == null) {
                return true;
            }
            callbackO.onMenuOpened(108, fVar);
            return true;
        }
    }

    public class d implements a.InterfaceC0044a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0044a f233a;

        public class a extends c.a {
            public a() {
            }

            @Override // g0.w
            public final void a() {
                d dVar = d.this;
                l.this.f221p.setVisibility(8);
                l lVar = l.this;
                PopupWindow popupWindow = lVar.f222q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (lVar.f221p.getParent() instanceof View) {
                    View view = (View) lVar.f221p.getParent();
                    WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                    view.requestApplyInsets();
                }
                lVar.f221p.h();
                lVar.f224s.d(null);
                lVar.f224s = null;
                ViewGroup viewGroup = lVar.f226v;
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                viewGroup.requestApplyInsets();
            }
        }

        public d(a.InterfaceC0044a interfaceC0044a) {
            this.f233a = interfaceC0044a;
        }

        @Override // h.a.InterfaceC0044a
        public final boolean a(h.a aVar, MenuItem menuItem) {
            return this.f233a.a(aVar, menuItem);
        }

        @Override // h.a.InterfaceC0044a
        public final boolean d(h.a aVar, androidx.appcompat.view.menu.f fVar) {
            return this.f233a.d(aVar, fVar);
        }

        @Override // h.a.InterfaceC0044a
        public final boolean b(h.a aVar, androidx.appcompat.view.menu.f fVar) {
            ViewGroup viewGroup = l.this.f226v;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            viewGroup.requestApplyInsets();
            return this.f233a.b(aVar, fVar);
        }

        @Override // h.a.InterfaceC0044a
        public final void c(h.a aVar) {
            this.f233a.c(aVar);
            l lVar = l.this;
            if (lVar.f222q != null) {
                lVar.f.getDecorView().removeCallbacks(lVar.f223r);
            }
            if (lVar.f221p != null) {
                g0.v vVar = lVar.f224s;
                if (vVar != null) {
                    vVar.b();
                }
                g0.v vVarA = g0.p.a(lVar.f221p);
                vVarA.a(0.0f);
                lVar.f224s = vVarA;
                vVarA.d(new a());
            }
            androidx.appcompat.app.j jVar = lVar.f214h;
            if (jVar != null) {
                jVar.onSupportActionModeFinished(lVar.o);
            }
            lVar.o = null;
            ViewGroup viewGroup = lVar.f226v;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            viewGroup.requestApplyInsets();
        }
    }

    public class e extends h.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return l.this.I(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // h.h, android.view.Window.Callback
        public final void onContentChanged() {
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i5, Menu menu) {
            if (i5 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return super.onCreatePanelMenu(i5, menu);
            }
            return false;
        }

        @Override // h.h, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i5) {
            androidx.appcompat.view.menu.f fVar = l.this.N(0).f251h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i5);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i5);
            }
        }

        @Override // h.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            l lVar = l.this;
            if (!lVar.t) {
                return super.onWindowStartingActionMode(callback);
            }
            e.a aVar = new e.a(lVar.f212e, callback);
            h.a aVarB = lVar.B(aVar);
            if (aVarB != null) {
                return aVar.e(aVarB);
            }
            return null;
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i5, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i5 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.f436x = true;
            }
            boolean zOnPreparePanel = super.onPreparePanel(i5, view, menu);
            if (fVar != null) {
                fVar.f436x = false;
            }
            return zOnPreparePanel;
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z5;
            if (super.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            l lVar = l.this;
            lVar.P();
            androidx.appcompat.app.a aVar = lVar.f215i;
            if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                j jVar = lVar.H;
                if (jVar != null && lVar.S(jVar, keyEvent.getKeyCode(), keyEvent)) {
                    j jVar2 = lVar.H;
                    if (jVar2 != null) {
                        jVar2.f255l = true;
                    }
                } else {
                    if (lVar.H == null) {
                        j jVarN = lVar.N(0);
                        lVar.T(jVarN, keyEvent);
                        boolean zS = lVar.S(jVarN, keyEvent.getKeyCode(), keyEvent);
                        jVarN.f254k = false;
                        if (zS) {
                        }
                    }
                    z5 = false;
                }
                z5 = true;
            } else {
                z5 = true;
            }
            if (z5) {
                return true;
            }
            return false;
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean onMenuOpened(int i5, Menu menu) {
            super.onMenuOpened(i5, menu);
            l lVar = l.this;
            if (i5 == 108) {
                lVar.P();
                androidx.appcompat.app.a aVar = lVar.f215i;
                if (aVar != null) {
                    aVar.c(true);
                }
            } else {
                lVar.getClass();
            }
            return true;
        }

        @Override // h.h, android.view.Window.Callback
        public final void onPanelClosed(int i5, Menu menu) {
            super.onPanelClosed(i5, menu);
            l lVar = l.this;
            if (i5 == 108) {
                lVar.P();
                androidx.appcompat.app.a aVar = lVar.f215i;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i5 == 0) {
                j jVarN = lVar.N(i5);
                if (jVarN.f256m) {
                    lVar.G(jVarN, false);
                    return;
                }
                return;
            }
            lVar.getClass();
        }

        @Override // h.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i5) {
            l lVar = l.this;
            if (lVar.t && i5 == 0) {
                e.a aVar = new e.a(lVar.f212e, callback);
                h.a aVarB = lVar.B(aVar);
                if (aVarB != null) {
                    return aVar.e(aVarB);
                }
                return null;
            }
            return super.onWindowStartingActionMode(callback, i5);
        }
    }

    public class f extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f237c;

        public f(Context context) {
            super();
            this.f237c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.l.g
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.l.g
        public final int c() {
            return this.f237c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.l.g
        public final void d() throws IllegalAccessException {
            l.this.C(true);
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f239a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                g.this.d();
            }
        }

        public g() {
        }

        public final void a() {
            a aVar = this.f239a;
            if (aVar != null) {
                try {
                    l.this.f212e.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f239a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f239a == null) {
                this.f239a = new a();
            }
            l.this.f212e.registerReceiver(this.f239a, intentFilterB);
        }
    }

    public class h extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final y f242c;

        public h(y yVar) {
            super();
            this.f242c = yVar;
        }

        @Override // androidx.appcompat.app.l.g
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.l.g
        public final void d() throws IllegalAccessException {
            l.this.C(true);
        }

        @Override // androidx.appcompat.app.l.g
        public final int c() {
            Location location;
            boolean z5;
            long j5;
            y yVar = this.f242c;
            y.a aVar = yVar.f303c;
            if (aVar.f305b > System.currentTimeMillis()) {
                z5 = aVar.f304a;
            } else {
                Context context = yVar.f301a;
                int iS = c.a.s(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation = null;
                LocationManager locationManager = yVar.f302b;
                if (iS == 0) {
                    try {
                    } catch (Exception e5) {
                        Log.d("TwilightManager", "Failed to get last known location", e5);
                    }
                    Location lastKnownLocation2 = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                    location = lastKnownLocation2;
                } else {
                    location = null;
                }
                if (c.a.s(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e6) {
                        Log.d("TwilightManager", "Failed to get last known location", e6);
                    }
                }
                if (lastKnownLocation == null || location == null ? lastKnownLocation != null : lastKnownLocation.getTime() > location.getTime()) {
                    location = lastKnownLocation;
                }
                if (location != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (x.f296d == null) {
                        x.f296d = new x();
                    }
                    x xVar = x.f296d;
                    xVar.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                    xVar.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                    z = xVar.f299c == 1;
                    long j6 = xVar.f298b;
                    long j7 = xVar.f297a;
                    xVar.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                    long j8 = xVar.f298b;
                    if (j6 == -1 || j7 == -1) {
                        j5 = 43200000 + jCurrentTimeMillis;
                    } else {
                        j5 = (jCurrentTimeMillis > j7 ? j8 + 0 : jCurrentTimeMillis > j6 ? j7 + 0 : j6 + 0) + 60000;
                    }
                    aVar.f304a = z;
                    aVar.f305b = j5;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i5 = Calendar.getInstance().get(11);
                    if (i5 < 6 || i5 >= 22) {
                        z = true;
                    }
                }
                z5 = z;
            }
            return z5 ? 2 : 1;
        }
    }

    public class i extends ContentFrameLayout {
        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return l.this.I(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i5) {
            setBackgroundDrawable(d.a.c(getContext(), i5));
        }

        public i(h.c cVar) {
            super(cVar, null);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            boolean z5;
            if (motionEvent.getAction() == 0) {
                int x5 = (int) motionEvent.getX();
                int y5 = (int) motionEvent.getY();
                if (x5 >= -5 && y5 >= -5 && x5 <= getWidth() + 5 && y5 <= getHeight() + 5) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    l lVar = l.this;
                    lVar.G(lVar.N(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public i f249e;
        public View f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f250g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f251h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.d f252i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public h.c f253j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f254k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f255l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f256m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f257n = false;
        public boolean o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f258p;

        public j(int i5) {
            this.f245a = i5;
        }
    }

    public static Configuration H(Context context, int i5, Configuration configuration) {
        int i6 = i5 != 1 ? i5 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i6 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    public final void F(androidx.appcompat.view.menu.f fVar) {
        if (this.F) {
            return;
        }
        this.F = true;
        this.f218l.l();
        Window.Callback callbackO = O();
        if (callbackO != null && !this.M) {
            callbackO.onPanelClosed(108, fVar);
        }
        this.F = false;
    }

    public final void G(j jVar, boolean z5) {
        i iVar;
        e0 e0Var;
        if (z5 && jVar.f245a == 0 && (e0Var = this.f218l) != null && e0Var.a()) {
            F(jVar.f251h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f212e.getSystemService("window");
        if (windowManager != null && jVar.f256m && (iVar = jVar.f249e) != null) {
            windowManager.removeView(iVar);
            if (z5) {
                E(jVar.f245a, jVar, null);
            }
        }
        jVar.f254k = false;
        jVar.f255l = false;
        jVar.f256m = false;
        jVar.f = null;
        jVar.f257n = true;
        if (this.H == jVar) {
            this.H = null;
        }
    }

    public final void J(int i5) {
        j jVarN = N(i5);
        if (jVarN.f251h != null) {
            Bundle bundle = new Bundle();
            jVarN.f251h.t(bundle);
            if (bundle.size() > 0) {
                jVarN.f258p = bundle;
            }
            jVarN.f251h.w();
            jVarN.f251h.clear();
        }
        jVarN.o = true;
        jVarN.f257n = true;
        if ((i5 == 108 || i5 == 0) && this.f218l != null) {
            j jVarN2 = N(0);
            jVarN2.f254k = false;
            T(jVarN2, null);
        }
    }

    public final void L() {
        if (this.f == null) {
            Object obj = this.f211d;
            if (obj instanceof Activity) {
                D(((Activity) obj).getWindow());
            }
        }
        if (this.f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final j N(int i5) {
        j[] jVarArr = this.G;
        if (jVarArr == null || jVarArr.length <= i5) {
            j[] jVarArr2 = new j[i5 + 1];
            if (jVarArr != null) {
                System.arraycopy(jVarArr, 0, jVarArr2, 0, jVarArr.length);
            }
            this.G = jVarArr2;
            jVarArr = jVarArr2;
        }
        j jVar = jVarArr[i5];
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(i5);
        jVarArr[i5] = jVar2;
        return jVar2;
    }

    public final Window.Callback O() {
        return this.f.getCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P() {
        z zVar;
        androidx.appcompat.app.a aVar;
        K();
        if (!this.A || this.f215i != null) {
            return;
        }
        Object obj = this.f211d;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                zVar = new z((Dialog) obj);
            }
            aVar = this.f215i;
            if (aVar == null) {
                aVar.l(this.W);
                return;
            }
            return;
        }
        zVar = new z((Activity) obj, this.B);
        this.f215i = zVar;
        aVar = this.f215i;
        if (aVar == null) {
        }
    }

    public final boolean S(j jVar, int i5, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((jVar.f254k || T(jVar, keyEvent)) && (fVar = jVar.f251h) != null) {
            return fVar.performShortcut(i5, keyEvent, 1);
        }
        return false;
    }

    public final void U() {
        if (this.f225u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        e0 e0Var = this.f218l;
        if (e0Var == null || !e0Var.g() || (ViewConfiguration.get(this.f212e).hasPermanentMenuKey() && !this.f218l.c())) {
            j jVarN = N(0);
            jVarN.f257n = true;
            G(jVarN, false);
            R(jVarN, null);
            return;
        }
        Window.Callback callbackO = O();
        if (this.f218l.a()) {
            this.f218l.e();
            if (this.M) {
                return;
            }
            callbackO.onPanelClosed(108, N(0).f251h);
            return;
        }
        if (callbackO == null || this.M) {
            return;
        }
        if (this.T && (1 & this.U) != 0) {
            View decorView = this.f.getDecorView();
            a aVar = this.V;
            decorView.removeCallbacks(aVar);
            aVar.run();
        }
        j jVarN2 = N(0);
        androidx.appcompat.view.menu.f fVar2 = jVarN2.f251h;
        if (fVar2 == null || jVarN2.o || !callbackO.onPreparePanel(0, jVarN2.f250g, fVar2)) {
            return;
        }
        callbackO.onMenuOpened(108, jVarN2.f251h);
        this.f218l.f();
    }

    @Override // androidx.appcompat.app.k
    public final Context d(Context context) {
        Configuration configuration;
        this.J = true;
        int i5 = this.N;
        if (i5 == -100) {
            i5 = -100;
        }
        int iQ = Q(context, i5);
        if (f210d0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(H(context, iQ, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof h.c) {
            try {
                ((h.c) context).a(H(context, iQ, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f209c0) {
            return context;
        }
        int i6 = Build.VERSION.SDK_INT;
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (configuration3.equals(configuration4)) {
            configuration = null;
        } else {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f5 = configuration3.fontScale;
                float f6 = configuration4.fontScale;
                if (f5 != f6) {
                    configuration.fontScale = f6;
                }
                int i7 = configuration3.mcc;
                int i8 = configuration4.mcc;
                if (i7 != i8) {
                    configuration.mcc = i8;
                }
                int i9 = configuration3.mnc;
                int i10 = configuration4.mnc;
                if (i9 != i10) {
                    configuration.mnc = i10;
                }
                if (i6 >= 24) {
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                    configuration.locale = configuration4.locale;
                }
                int i11 = configuration3.touchscreen;
                int i12 = configuration4.touchscreen;
                if (i11 != i12) {
                    configuration.touchscreen = i12;
                }
                int i13 = configuration3.keyboard;
                int i14 = configuration4.keyboard;
                if (i13 != i14) {
                    configuration.keyboard = i14;
                }
                int i15 = configuration3.keyboardHidden;
                int i16 = configuration4.keyboardHidden;
                if (i15 != i16) {
                    configuration.keyboardHidden = i16;
                }
                int i17 = configuration3.navigation;
                int i18 = configuration4.navigation;
                if (i17 != i18) {
                    configuration.navigation = i18;
                }
                int i19 = configuration3.navigationHidden;
                int i20 = configuration4.navigationHidden;
                if (i19 != i20) {
                    configuration.navigationHidden = i20;
                }
                int i21 = configuration3.orientation;
                int i22 = configuration4.orientation;
                if (i21 != i22) {
                    configuration.orientation = i22;
                }
                int i23 = configuration3.screenLayout & 15;
                int i24 = configuration4.screenLayout & 15;
                if (i23 != i24) {
                    configuration.screenLayout |= i24;
                }
                int i25 = configuration3.screenLayout & FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
                int i26 = configuration4.screenLayout & FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
                if (i25 != i26) {
                    configuration.screenLayout |= i26;
                }
                int i27 = configuration3.screenLayout & 48;
                int i28 = configuration4.screenLayout & 48;
                if (i27 != i28) {
                    configuration.screenLayout |= i28;
                }
                int i29 = configuration3.screenLayout & 768;
                int i30 = configuration4.screenLayout & 768;
                if (i29 != i30) {
                    configuration.screenLayout |= i30;
                }
                if (i6 >= 26) {
                    if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                        configuration.colorMode |= configuration4.colorMode & 3;
                    }
                    if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                        configuration.colorMode |= configuration4.colorMode & 12;
                    }
                }
                int i31 = configuration3.uiMode & 15;
                int i32 = configuration4.uiMode & 15;
                if (i31 != i32) {
                    configuration.uiMode |= i32;
                }
                int i33 = configuration3.uiMode & 48;
                int i34 = configuration4.uiMode & 48;
                if (i33 != i34) {
                    configuration.uiMode |= i34;
                }
                int i35 = configuration3.screenWidthDp;
                int i36 = configuration4.screenWidthDp;
                if (i35 != i36) {
                    configuration.screenWidthDp = i36;
                }
                int i37 = configuration3.screenHeightDp;
                int i38 = configuration4.screenHeightDp;
                if (i37 != i38) {
                    configuration.screenHeightDp = i38;
                }
                int i39 = configuration3.smallestScreenWidthDp;
                int i40 = configuration4.smallestScreenWidthDp;
                if (i39 != i40) {
                    configuration.smallestScreenWidthDp = i40;
                }
                int i41 = configuration3.densityDpi;
                int i42 = configuration4.densityDpi;
                if (i41 != i42) {
                    configuration.densityDpi = i42;
                }
            }
        }
        Configuration configurationH = H(context, iQ, configuration);
        h.c cVar = new h.c(context, com.kvenjoy.kdraw.R.style.Theme_AppCompat_Empty);
        cVar.a(configurationH);
        boolean z5 = context.getTheme() != null;
        if (z5) {
            Resources.Theme theme = cVar.getTheme();
            int i43 = Build.VERSION.SDK_INT;
            if (i43 >= 29) {
                theme.rebase();
            } else if (i43 >= 23) {
                synchronized (y.h.f6054a) {
                    if (!y.h.f6056c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            y.h.f6055b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e5) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e5);
                        }
                        y.h.f6056c = true;
                    }
                    Method method = y.h.f6055b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e6) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e6);
                            y.h.f6055b = null;
                        }
                    }
                }
            }
        }
        return cVar;
    }

    @Override // androidx.appcompat.app.k
    public final <T extends View> T e(int i5) {
        K();
        return (T) this.f.findViewById(i5);
    }

    @Override // androidx.appcompat.app.k
    public final b f() {
        return new b();
    }

    @Override // androidx.appcompat.app.k
    public final int g() {
        return this.N;
    }

    @Override // androidx.appcompat.app.k
    public final MenuInflater h() {
        if (this.f216j == null) {
            P();
            androidx.appcompat.app.a aVar = this.f215i;
            this.f216j = new h.f(aVar != null ? aVar.e() : this.f212e);
        }
        return this.f216j;
    }

    @Override // androidx.appcompat.app.k
    public final androidx.appcompat.app.a i() {
        P();
        return this.f215i;
    }

    @Override // androidx.appcompat.app.k
    public final void m() throws IllegalAccessException {
        String strB;
        this.J = true;
        C(false);
        L();
        Object obj = this.f211d;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strB = w.g.b(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new IllegalArgumentException(e5);
                }
            } catch (IllegalArgumentException unused) {
                strB = null;
            }
            if (strB != null) {
                androidx.appcompat.app.a aVar = this.f215i;
                if (aVar == null) {
                    this.W = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (androidx.appcompat.app.k.f206c) {
                androidx.appcompat.app.k.t(this);
                androidx.appcompat.app.k.f205a.add(new WeakReference<>(this));
            }
        }
        this.K = true;
    }

    @Override // androidx.appcompat.app.k
    public final void o() {
        K();
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.k
    public final void q() {
    }

    @Override // androidx.appcompat.app.k
    public final void r() throws IllegalAccessException {
        this.L = true;
        C(true);
    }

    @Override // androidx.appcompat.app.k
    public final void s() {
        this.L = false;
        P();
        androidx.appcompat.app.a aVar = this.f215i;
        if (aVar != null) {
            aVar.m(false);
        }
    }

    @Override // androidx.appcompat.app.k
    public final void z(int i5) {
        this.O = i5;
    }

    public final class k implements j.a {
        public k() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackO;
            if (fVar != fVar.k()) {
                return true;
            }
            l lVar = l.this;
            if (!lVar.A || (callbackO = lVar.O()) == null || lVar.M) {
                return true;
            }
            callbackO.onMenuOpened(108, fVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
            boolean z6;
            int length;
            j jVar;
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            int i5 = 0;
            if (fVarK != fVar) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                fVar = fVarK;
            }
            l lVar = l.this;
            j[] jVarArr = lVar.G;
            if (jVarArr != null) {
                length = jVarArr.length;
            } else {
                length = 0;
            }
            while (true) {
                if (i5 < length) {
                    jVar = jVarArr[i5];
                    if (jVar != null && jVar.f251h == fVar) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    jVar = null;
                    break;
                }
            }
            if (jVar != null) {
                if (z6) {
                    lVar.E(jVar.f245a, jVar, fVarK);
                    lVar.G(jVar, true);
                } else {
                    lVar.G(jVar, z5);
                }
            }
        }
    }

    @Override // androidx.appcompat.app.k
    public final void A(CharSequence charSequence) {
        this.f217k = charSequence;
        e0 e0Var = this.f218l;
        if (e0Var != null) {
            e0Var.setWindowTitle(charSequence);
            return;
        }
        androidx.appcompat.app.a aVar = this.f215i;
        if (aVar != null) {
            aVar.n(charSequence);
            return;
        }
        TextView textView = this.f227w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.app.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h.a B(a.InterfaceC0044a interfaceC0044a) {
        h.a aVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        h.a aVar;
        if (interfaceC0044a == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        h.a aVar2 = this.o;
        if (aVar2 != null) {
            aVar2.c();
        }
        d dVar = new d(interfaceC0044a);
        P();
        androidx.appcompat.app.a aVar3 = this.f215i;
        androidx.appcompat.app.j jVar = this.f214h;
        if (aVar3 != null) {
            h.a aVarO = aVar3.o(dVar);
            this.o = aVarO;
            if (aVarO != null && jVar != null) {
                jVar.onSupportActionModeStarted(aVarO);
            }
        }
        if (this.o == null) {
            g0.v vVar = this.f224s;
            if (vVar != null) {
                vVar.b();
            }
            h.a aVar4 = this.o;
            if (aVar4 != null) {
                aVar4.c();
            }
            if (jVar == null || this.M) {
                aVarOnWindowStartingSupportActionMode = null;
                if (aVarOnWindowStartingSupportActionMode == null) {
                    this.o = aVarOnWindowStartingSupportActionMode;
                } else {
                    boolean z5 = true;
                    if (this.f221p == null) {
                        boolean z6 = this.D;
                        Context context = this.f212e;
                        if (z6) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                h.c cVar = new h.c(context, 0);
                                cVar.getTheme().setTo(themeNewTheme);
                                context = cVar;
                            }
                            this.f221p = new ActionBarContextView(context, null);
                            PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.kvenjoy.kdraw.R.attr.actionModePopupWindowStyle);
                            this.f222q = popupWindow;
                            j0.e.b(popupWindow, 2);
                            this.f222q.setContentView(this.f221p);
                            this.f222q.setWidth(-1);
                            context.getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarSize, typedValue, true);
                            this.f221p.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                            this.f222q.setHeight(-2);
                            this.f223r = new o(this);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) this.f226v.findViewById(com.kvenjoy.kdraw.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                P();
                                androidx.appcompat.app.a aVar5 = this.f215i;
                                Context contextE = aVar5 != null ? aVar5.e() : null;
                                if (contextE != null) {
                                    context = contextE;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                                this.f221p = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (this.f221p != null) {
                        g0.v vVar2 = this.f224s;
                        if (vVar2 != null) {
                            vVar2.b();
                        }
                        this.f221p.h();
                        h.d dVar2 = new h.d(this.f221p.getContext(), this.f221p, dVar);
                        if (dVar.d(dVar2, dVar2.f3294i)) {
                            dVar2.i();
                            this.f221p.f(dVar2);
                            this.o = dVar2;
                            if (!this.f225u || (viewGroup = this.f226v) == null) {
                                z5 = false;
                                ActionBarContextView actionBarContextView = this.f221p;
                                if (z5) {
                                    actionBarContextView.setAlpha(1.0f);
                                    this.f221p.setVisibility(0);
                                    this.f221p.sendAccessibilityEvent(32);
                                    if (this.f221p.getParent() instanceof View) {
                                        View view = (View) this.f221p.getParent();
                                        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                                        view.requestApplyInsets();
                                    }
                                } else {
                                    actionBarContextView.setAlpha(0.0f);
                                    g0.v vVarA = g0.p.a(this.f221p);
                                    vVarA.a(1.0f);
                                    this.f224s = vVarA;
                                    vVarA.d(new p(this));
                                }
                                if (this.f222q != null) {
                                    this.f.getDecorView().post(this.f223r);
                                }
                            } else {
                                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                                if (!viewGroup.isLaidOut()) {
                                }
                                ActionBarContextView actionBarContextView2 = this.f221p;
                                if (z5) {
                                }
                                if (this.f222q != null) {
                                }
                            }
                        } else {
                            this.o = null;
                        }
                    }
                }
                aVar = this.o;
                if (aVar != null && jVar != null) {
                    jVar.onSupportActionModeStarted(aVar);
                }
                this.o = this.o;
            } else {
                try {
                    aVarOnWindowStartingSupportActionMode = jVar.onWindowStartingSupportActionMode(dVar);
                } catch (AbstractMethodError unused) {
                    aVarOnWindowStartingSupportActionMode = null;
                }
                if (aVarOnWindowStartingSupportActionMode == null) {
                }
                aVar = this.o;
                if (aVar != null) {
                    jVar.onSupportActionModeStarted(aVar);
                }
                this.o = this.o;
            }
        }
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C(boolean z5) throws IllegalAccessException {
        boolean z6;
        Map map;
        Object obj;
        Object obj2;
        boolean z7 = false;
        if (this.M) {
            return false;
        }
        int i5 = this.N;
        if (i5 == -100) {
            i5 = -100;
        }
        Context context = this.f212e;
        int iQ = Q(context, i5);
        Object obj3 = null;
        Configuration configurationH = H(context, iQ, null);
        boolean z8 = this.Q;
        boolean z9 = true;
        Object obj4 = this.f211d;
        if (z8 || !(obj4 instanceof Activity)) {
            this.Q = true;
            z6 = this.P;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z6 = false;
            } else {
                try {
                    int i6 = Build.VERSION.SDK_INT;
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i6 >= 29 ? 269221888 : i6 >= 24 ? 786432 : 0);
                    this.P = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e5) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e5);
                    this.P = false;
                }
                this.Q = true;
                z6 = this.P;
            }
        }
        int i7 = context.getResources().getConfiguration().uiMode & 48;
        int i8 = configurationH.uiMode & 48;
        if (i7 != i8 && z5 && !z6 && this.J && ((f209c0 || this.K) && (obj4 instanceof Activity))) {
            Activity activity = (Activity) obj4;
            if (!activity.isChild()) {
                int i9 = w.c.f5366b;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 28) {
                    if (i10 <= 23) {
                        new Handler(activity.getMainLooper()).post(new w.b(activity));
                    } else if (!w.d.a(activity)) {
                        activity.recreate();
                    }
                    z7 = true;
                }
            }
        }
        if (z7 || i7 == i8) {
            z9 = z7;
        } else {
            Resources resources = context.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = (resources.getConfiguration().uiMode & (-49)) | i8;
            resources.updateConfiguration(configuration, null);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 26 && i11 < 28) {
                if (i11 >= 24) {
                    if (!v.f283h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            v.f282g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e6);
                        }
                        v.f283h = true;
                    }
                    Field field = v.f282g;
                    if (field != null) {
                        try {
                            obj2 = field.get(resources);
                        } catch (IllegalAccessException e7) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e7);
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!v.f278b) {
                                try {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                    v.f277a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e8) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e8);
                                }
                                v.f278b = true;
                            }
                            Field field2 = v.f277a;
                            if (field2 != null) {
                                try {
                                    obj3 = field2.get(obj2);
                                } catch (IllegalAccessException e9) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e9);
                                }
                            }
                            if (obj3 != null) {
                                v.a(obj3);
                            }
                        }
                    }
                } else if (i11 >= 23) {
                    if (!v.f278b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            v.f277a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e10);
                        }
                        v.f278b = true;
                    }
                    Field field3 = v.f277a;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
                            obj = null;
                        }
                        if (obj != null) {
                            v.a(obj);
                        }
                    } else {
                        obj = null;
                        if (obj != null) {
                        }
                    }
                } else {
                    if (!v.f278b) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            v.f277a = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e12) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e12);
                        }
                        v.f278b = true;
                    }
                    Field field4 = v.f277a;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e13) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e13);
                            map = null;
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i12 = this.O;
            if (i12 != 0) {
                context.setTheme(i12);
                if (Build.VERSION.SDK_INT >= 23) {
                    context.getTheme().applyStyle(this.O, true);
                }
            }
            if (z6 && (obj4 instanceof Activity)) {
                Activity activity2 = (Activity) obj4;
                if (!(activity2 instanceof androidx.lifecycle.j) ? this.L : ((androidx.lifecycle.k) ((androidx.lifecycle.j) activity2).getLifecycle()).f1479b.a(f.c.STARTED)) {
                    activity2.onConfigurationChanged(configuration);
                }
            }
        }
        if (z9 && (obj4 instanceof androidx.appcompat.app.i)) {
            ((androidx.appcompat.app.i) obj4).onNightModeChanged(iQ);
        }
        if (i5 == 0) {
            M(context).e();
        } else {
            h hVar = this.R;
            if (hVar != null) {
                hVar.a();
            }
        }
        if (i5 == 3) {
            if (this.S == null) {
                this.S = new f(context);
            }
            this.S.e();
        } else {
            f fVar = this.S;
            if (fVar != null) {
                fVar.a();
            }
        }
        return z9;
    }

    public final void D(Window window) {
        int resourceId;
        Drawable drawableG;
        if (this.f != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof e) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        e eVar = new e(callback);
        this.f213g = eVar;
        window.setCallback(eVar);
        int[] iArr = f208b0;
        Context context = this.f212e;
        Drawable drawable = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            androidx.appcompat.widget.j jVarA = androidx.appcompat.widget.j.a();
            synchronized (jVarA) {
                drawableG = jVarA.f814a.g(context, resourceId, true);
            }
            drawable = drawableG;
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f = window;
    }

    public final void E(int i5, j jVar, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (jVar == null && i5 >= 0) {
                j[] jVarArr = this.G;
                if (i5 < jVarArr.length) {
                    jVar = jVarArr[i5];
                }
            }
            if (jVar != null) {
                fVar = jVar.f251h;
            }
        }
        if ((jVar == null || jVar.f256m) && !this.M) {
            this.f213g.f3340a.onPanelClosed(i5, fVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I(KeyEvent keyEvent) {
        View decorView;
        boolean z5;
        boolean zE;
        boolean zT;
        Object obj = this.f211d;
        if (((obj instanceof e.a) || (obj instanceof s)) && (decorView = this.f.getDecorView()) != null && g0.e.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f213g.f3340a.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.I = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                j jVarN = N(0);
                if (jVarN.f256m) {
                    return true;
                }
                T(jVarN, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z6 = this.I;
            this.I = false;
            j jVarN2 = N(0);
            if (jVarN2.f256m) {
                if (z6) {
                    return true;
                }
                G(jVarN2, true);
                return true;
            }
            h.a aVar = this.o;
            if (aVar != null) {
                aVar.c();
            } else {
                P();
                androidx.appcompat.app.a aVar2 = this.f215i;
                z5 = aVar2 != null && aVar2.b();
                if (!z5) {
                    return true;
                }
            }
            if (!z5) {
            }
        } else if (keyCode == 82) {
            if (this.o != null) {
                return true;
            }
            j jVarN3 = N(0);
            e0 e0Var = this.f218l;
            Context context = this.f212e;
            if (e0Var == null || !e0Var.g() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                boolean z7 = jVarN3.f256m;
                if (z7 || jVarN3.f255l) {
                    G(jVarN3, true);
                    zE = z7;
                } else if (jVarN3.f254k) {
                    if (jVarN3.o) {
                        jVarN3.f254k = false;
                        zT = T(jVarN3, keyEvent);
                    } else {
                        zT = true;
                    }
                    if (zT) {
                        R(jVarN3, keyEvent);
                        zE = true;
                    }
                } else {
                    zE = false;
                }
            } else if (this.f218l.a()) {
                zE = this.f218l.e();
            } else if (!this.M && T(jVarN3, keyEvent)) {
                zE = this.f218l.f();
            }
            if (!zE) {
                return true;
            }
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public final void K() {
        ViewGroup viewGroup;
        if (this.f225u) {
            return;
        }
        int[] iArr = c.a.f1942j;
        Context context = this.f212e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowNoTitle, false)) {
            u(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowActionBar, false)) {
            u(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            u(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            u(10);
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        L();
        this.f.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.C ? com.kvenjoy.kdraw.R.layout.abc_screen_simple_overlay_action_mode : com.kvenjoy.kdraw.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.D) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.kvenjoy.kdraw.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new h.c(context, typedValue.resourceId) : context).inflate(com.kvenjoy.kdraw.R.layout.abc_screen_toolbar, (ViewGroup) null);
            e0 e0Var = (e0) viewGroup.findViewById(com.kvenjoy.kdraw.R.id.decor_content_parent);
            this.f218l = e0Var;
            e0Var.setWindowCallback(O());
            if (this.B) {
                this.f218l.k(109);
            }
            if (this.f229y) {
                this.f218l.k(2);
            }
            if (this.f230z) {
                this.f218l.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.A + ", windowActionBarOverlay: " + this.B + ", android:windowIsFloating: " + this.D + ", windowActionModeOverlay: " + this.C + ", windowNoTitle: " + this.E + " }");
        }
        m mVar = new m(this);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        p.c.d(viewGroup, mVar);
        if (this.f218l == null) {
            this.f227w = (TextView) viewGroup.findViewById(com.kvenjoy.kdraw.R.id.title);
        }
        Method method = g1.f790a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e5) {
            e = e5;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e6) {
            e = e6;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.kvenjoy.kdraw.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new n(this));
        this.f226v = viewGroup;
        Object obj = this.f211d;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f217k;
        if (!TextUtils.isEmpty(title)) {
            e0 e0Var2 = this.f218l;
            if (e0Var2 != null) {
                e0Var2.setWindowTitle(title);
            } else {
                androidx.appcompat.app.a aVar = this.f215i;
                if (aVar != null) {
                    aVar.n(title);
                } else {
                    TextView textView = this.f227w;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f226v.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout2.f584h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes2.getValue(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f225u = true;
        j jVarN = N(0);
        if (this.M || jVarN.f251h != null) {
            return;
        }
        this.U |= 4096;
        if (this.T) {
            return;
        }
        this.f.getDecorView().postOnAnimation(this.V);
        this.T = true;
    }

    public final g M(Context context) {
        if (this.R == null) {
            if (y.f300d == null) {
                Context applicationContext = context.getApplicationContext();
                y.f300d = new y(applicationContext, (LocationManager) applicationContext.getSystemService(RequestParameters.SUBRESOURCE_LOCATION));
            }
            this.R = new h(y.f300d);
        }
        return this.R;
    }

    public final int Q(Context context, int i5) {
        g gVarM;
        if (i5 == -100) {
            return -1;
        }
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 != 1 && i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.S == null) {
                        this.S = new f(context);
                    }
                    gVarM = this.S;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                gVarM = M(context);
            }
            return gVarM.c();
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(j jVar, KeyEvent keyEvent) {
        boolean z5;
        boolean z6;
        int i5;
        ViewGroup.LayoutParams layoutParams;
        if (jVar.f256m || this.M) {
            return;
        }
        Context context = this.f212e;
        int i6 = jVar.f245a;
        if (i6 == 0) {
            if ((context.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackO = O();
        if (callbackO != null && !callbackO.onMenuOpened(i6, jVar.f251h)) {
            G(jVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && T(jVar, keyEvent)) {
            i iVar = jVar.f249e;
            if (iVar != null && !jVar.f257n) {
                View view = jVar.f250g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i5 = -1;
                }
                jVar.f255l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i5, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = jVar.f247c;
                layoutParams2.windowAnimations = jVar.f248d;
                windowManager.addView(jVar.f249e, layoutParams2);
                jVar.f256m = true;
            }
            if (iVar == null) {
                P();
                androidx.appcompat.app.a aVar = this.f215i;
                Context contextE = aVar != null ? aVar.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarPopupTheme, typedValue, true);
                int i7 = typedValue.resourceId;
                if (i7 != 0) {
                    themeNewTheme.applyStyle(i7, true);
                }
                themeNewTheme.resolveAttribute(com.kvenjoy.kdraw.R.attr.panelMenuListTheme, typedValue, true);
                int i8 = typedValue.resourceId;
                if (i8 == 0) {
                    i8 = com.kvenjoy.kdraw.R.style.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i8, true);
                h.c cVar = new h.c(context, 0);
                cVar.getTheme().setTo(themeNewTheme);
                jVar.f253j = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(c.a.f1942j);
                jVar.f246b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                jVar.f248d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                jVar.f249e = new i(jVar.f253j);
                jVar.f247c = 81;
            } else if (jVar.f257n && iVar.getChildCount() > 0) {
                jVar.f249e.removeAllViews();
            }
            View view2 = jVar.f250g;
            if (view2 == null) {
                if (jVar.f251h != null) {
                    if (this.f220n == null) {
                        this.f220n = new k();
                    }
                    k kVar = this.f220n;
                    if (jVar.f252i == null) {
                        androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(jVar.f253j);
                        jVar.f252i = dVar;
                        dVar.f = kVar;
                        androidx.appcompat.view.menu.f fVar = jVar.f251h;
                        fVar.b(dVar, fVar.f416a);
                    }
                    androidx.appcompat.view.menu.d dVar2 = jVar.f252i;
                    i iVar2 = jVar.f249e;
                    if (dVar2.f406e == null) {
                        dVar2.f406e = (ExpandedMenuView) dVar2.f404c.inflate(com.kvenjoy.kdraw.R.layout.abc_expanded_menu_layout, (ViewGroup) iVar2, false);
                        if (dVar2.f407g == null) {
                            dVar2.f407g = dVar2.new a();
                        }
                        dVar2.f406e.setAdapter((ListAdapter) dVar2.f407g);
                        dVar2.f406e.setOnItemClickListener(dVar2);
                    }
                    ExpandedMenuView expandedMenuView = dVar2.f406e;
                    jVar.f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z5) {
                        if (jVar.f != null) {
                            if (jVar.f250g == null) {
                                androidx.appcompat.view.menu.d dVar3 = jVar.f252i;
                                if (dVar3.f407g == null) {
                                    dVar3.f407g = dVar3.new a();
                                }
                                if (dVar3.f407g.getCount() <= 0) {
                                    z6 = false;
                                }
                                if (z6) {
                                    ViewGroup.LayoutParams layoutParams3 = jVar.f.getLayoutParams();
                                    if (layoutParams3 == null) {
                                        layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                                    }
                                    jVar.f249e.setBackgroundResource(jVar.f246b);
                                    ViewParent parent = jVar.f.getParent();
                                    if (parent instanceof ViewGroup) {
                                        ((ViewGroup) parent).removeView(jVar.f);
                                    }
                                    jVar.f249e.addView(jVar.f, layoutParams3);
                                    if (!jVar.f.hasFocus()) {
                                        jVar.f.requestFocus();
                                    }
                                }
                            }
                            z6 = true;
                            if (z6) {
                            }
                        }
                        jVar.f255l = false;
                        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i5, -2, 0, 0, 1002, 8519680, -3);
                        layoutParams22.gravity = jVar.f247c;
                        layoutParams22.windowAnimations = jVar.f248d;
                        windowManager.addView(jVar.f249e, layoutParams22);
                        jVar.f256m = true;
                    }
                    jVar.f257n = true;
                    return;
                }
                z5 = false;
                if (z5) {
                }
                jVar.f257n = true;
                return;
            }
            jVar.f = view2;
            z5 = true;
            if (z5) {
            }
            jVar.f257n = true;
            return;
            i5 = -2;
            jVar.f255l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i5, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = jVar.f247c;
            layoutParams222.windowAnimations = jVar.f248d;
            windowManager.addView(jVar.f249e, layoutParams222);
            jVar.f256m = true;
        }
    }

    public final boolean T(j jVar, KeyEvent keyEvent) {
        e0 e0Var;
        e0 e0Var2;
        Resources.Theme themeNewTheme;
        e0 e0Var3;
        e0 e0Var4;
        if (this.M) {
            return false;
        }
        if (jVar.f254k) {
            return true;
        }
        j jVar2 = this.H;
        if (jVar2 != null && jVar2 != jVar) {
            G(jVar2, false);
        }
        Window.Callback callbackO = O();
        int i5 = jVar.f245a;
        if (callbackO != null) {
            jVar.f250g = callbackO.onCreatePanelView(i5);
        }
        boolean z5 = i5 == 0 || i5 == 108;
        if (z5 && (e0Var4 = this.f218l) != null) {
            e0Var4.b();
        }
        if (jVar.f250g == null && (!z5 || !(this.f215i instanceof w))) {
            androidx.appcompat.view.menu.f fVar = jVar.f251h;
            if (fVar == null || jVar.o) {
                if (fVar == null) {
                    Context context = this.f212e;
                    if ((i5 == 0 || i5 == 108) && this.f218l != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            h.c cVar = new h.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(context);
                    fVar2.f420e = this;
                    androidx.appcompat.view.menu.f fVar3 = jVar.f251h;
                    if (fVar2 != fVar3) {
                        if (fVar3 != null) {
                            fVar3.r(jVar.f252i);
                        }
                        jVar.f251h = fVar2;
                        androidx.appcompat.view.menu.d dVar = jVar.f252i;
                        if (dVar != null) {
                            fVar2.b(dVar, fVar2.f416a);
                        }
                    }
                    if (jVar.f251h == null) {
                        return false;
                    }
                }
                if (z5 && (e0Var2 = this.f218l) != null) {
                    if (this.f219m == null) {
                        this.f219m = new c();
                    }
                    e0Var2.d(jVar.f251h, this.f219m);
                }
                jVar.f251h.w();
                if (!callbackO.onCreatePanelMenu(i5, jVar.f251h)) {
                    androidx.appcompat.view.menu.f fVar4 = jVar.f251h;
                    if (fVar4 != null) {
                        if (fVar4 != null) {
                            fVar4.r(jVar.f252i);
                        }
                        jVar.f251h = null;
                    }
                    if (z5 && (e0Var = this.f218l) != null) {
                        e0Var.d(null, this.f219m);
                    }
                    return false;
                }
                jVar.o = false;
            }
            jVar.f251h.w();
            Bundle bundle = jVar.f258p;
            if (bundle != null) {
                jVar.f251h.s(bundle);
                jVar.f258p = null;
            }
            if (!callbackO.onPreparePanel(0, jVar.f250g, jVar.f251h)) {
                if (z5 && (e0Var3 = this.f218l) != null) {
                    e0Var3.d(null, this.f219m);
                }
                jVar.f251h.v();
                return false;
            }
            jVar.f251h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            jVar.f251h.v();
        }
        jVar.f254k = true;
        jVar.f255l = false;
        this.H = jVar;
        return true;
    }

    @Override // androidx.appcompat.app.k
    public final void j() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f212e);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof l) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.k
    public final void l(Configuration configuration) throws IllegalAccessException {
        if (this.A && this.f225u) {
            P();
            androidx.appcompat.app.a aVar = this.f215i;
            if (aVar != null) {
                aVar.g();
            }
        }
        androidx.appcompat.widget.j jVarA = androidx.appcompat.widget.j.a();
        Context context = this.f212e;
        synchronized (jVarA) {
            jVarA.f814a.k(context);
        }
        C(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    @Override // androidx.appcompat.app.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        if (this.f211d instanceof Activity) {
            synchronized (androidx.appcompat.app.k.f206c) {
                androidx.appcompat.app.k.t(this);
            }
        }
        if (this.T) {
            this.f.getDecorView().removeCallbacks(this.V);
        }
        this.L = false;
        this.M = true;
        if (this.N != -100) {
            Object obj = this.f211d;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f207a0.put(this.f211d.getClass().getName(), Integer.valueOf(this.N));
            } else {
                f207a0.remove(this.f211d.getClass().getName());
            }
        }
        androidx.appcompat.app.a aVar = this.f215i;
        if (aVar != null) {
            aVar.h();
        }
        h hVar = this.R;
        if (hVar != null) {
            hVar.a();
        }
        f fVar = this.S;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f6 A[Catch: all -> 0x0200, Exception -> 0x0206, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0206, all -> 0x0200, blocks: (B:108:0x01cf, B:111:0x01dc, B:113:0x01e0, B:118:0x01f6), top: B:138:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0183  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View sVar;
        Object[] objArr;
        t tVar;
        if (this.Z == null) {
            String string = this.f212e.obtainStyledAttributes(c.a.f1942j).getString(com.kvenjoy.kdraw.R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                tVar = new t();
            } else {
                try {
                    this.Z = (t) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    tVar = new t();
                    this.Z = tVar;
                }
            }
            this.Z = tVar;
        }
        t tVar2 = this.Z;
        int i5 = f1.f782a;
        tVar2.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1955y, 0, 0);
        byte b6 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof h.c) && ((h.c) context).f3285a == resourceId)) ? context : new h.c(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b6 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b6 = 1;
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b6 = 2;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b6 = 3;
                    break;
                }
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b6 = 5;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b6 = 6;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b6 = 7;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b6 = 8;
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b6 = 9;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b6 = 10;
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b6 = 11;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b6 = 12;
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b6 = 13;
                    break;
                }
                break;
        }
        View view2 = null;
        switch (b6) {
            case 0:
                sVar = new androidx.appcompat.widget.s(cVar, attributeSet);
                if (sVar == null && context != cVar) {
                    objArr = tVar2.f270a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    try {
                        objArr[0] = cVar;
                        objArr[1] = attributeSet;
                        if (-1 != str.indexOf(46)) {
                            int i6 = 0;
                            while (true) {
                                String[] strArr = t.f268d;
                                if (i6 < 3) {
                                    View viewF = tVar2.f(cVar, str, strArr[i6]);
                                    if (viewF != null) {
                                        objArr[0] = null;
                                        objArr[1] = null;
                                        view2 = viewF;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                        } else {
                            View viewF2 = tVar2.f(cVar, str, null);
                            objArr[0] = null;
                            objArr[1] = null;
                            view2 = viewF2;
                        }
                    } catch (Exception unused) {
                    } finally {
                        objArr[0] = null;
                        objArr[1] = null;
                    }
                    sVar = view2;
                }
                if (sVar != null) {
                    Context context2 = sVar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                        if (sVar.hasOnClickListeners()) {
                            TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, t.f267c);
                            String string2 = typedArrayObtainStyledAttributes2.getString(0);
                            if (string2 != null) {
                                sVar.setOnClickListener(new t.a(sVar, string2));
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                        }
                    }
                }
                return sVar;
            case 1:
                sVar = new androidx.appcompat.widget.h(cVar, attributeSet);
                if (sVar == null) {
                    objArr = tVar2.f270a;
                    if (str.equals("view")) {
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 != str.indexOf(46)) {
                    }
                    sVar = view2;
                }
                if (sVar != null) {
                }
                return sVar;
            case 2:
                sVar = new androidx.appcompat.widget.o(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 3:
                sVar = tVar2.e(cVar, attributeSet);
                if (sVar == null) {
                    throw new IllegalStateException(tVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 4:
                sVar = new androidx.appcompat.widget.l(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 5:
                sVar = new androidx.appcompat.widget.u(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 6:
                sVar = new AppCompatSpinner(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 7:
                sVar = tVar2.d(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 8:
                sVar = new d0(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 9:
                sVar = new androidx.appcompat.widget.n(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 10:
                sVar = tVar2.a(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 11:
                sVar = tVar2.c(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 12:
                sVar = new androidx.appcompat.widget.k(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            case 13:
                sVar = tVar2.b(cVar, attributeSet);
                if (sVar == null) {
                }
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
            default:
                sVar = null;
                if (sVar == null) {
                }
                if (sVar != null) {
                }
                return sVar;
        }
    }

    @Override // androidx.appcompat.app.k
    public final boolean u(int i5) {
        if (i5 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i5 = 108;
        } else if (i5 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i5 = 109;
        }
        if (this.E && i5 == 108) {
            return false;
        }
        if (this.A && i5 == 1) {
            this.A = false;
        }
        if (i5 == 1) {
            U();
            this.E = true;
            return true;
        }
        if (i5 == 2) {
            U();
            this.f229y = true;
            return true;
        }
        if (i5 == 5) {
            U();
            this.f230z = true;
            return true;
        }
        if (i5 == 10) {
            U();
            this.C = true;
            return true;
        }
        if (i5 == 108) {
            U();
            this.A = true;
            return true;
        }
        if (i5 != 109) {
            return this.f.requestFeature(i5);
        }
        U();
        this.B = true;
        return true;
    }

    @Override // androidx.appcompat.app.k
    public final void y(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        Object obj = this.f211d;
        if (obj instanceof Activity) {
            P();
            androidx.appcompat.app.a aVar = this.f215i;
            if (aVar instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f216j = null;
            if (aVar != null) {
                aVar.h();
            }
            if (toolbar != null) {
                w wVar = new w(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.f217k, this.f213g);
                this.f215i = wVar;
                window = this.f;
                callback = wVar.f286c;
            } else {
                this.f215i = null;
                window = this.f;
                callback = this.f213g;
            }
            window.setCallback(callback);
            k();
        }
    }

    public l(Context context, Window window, androidx.appcompat.app.j jVar, Object obj) {
        n.h<String, Integer> hVar;
        Integer orDefault;
        androidx.appcompat.app.i iVar;
        this.N = -100;
        this.f212e = context;
        this.f214h = jVar;
        this.f211d = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (context instanceof androidx.appcompat.app.i) {
                    iVar = (androidx.appcompat.app.i) context;
                    break;
                } else if (!(context instanceof ContextWrapper)) {
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            iVar = null;
            if (iVar != null) {
                this.N = iVar.getDelegate().g();
            }
        }
        if (this.N == -100 && (orDefault = (hVar = f207a0).getOrDefault(this.f211d.getClass().getName(), null)) != null) {
            this.N = orDefault.intValue();
            hVar.remove(this.f211d.getClass().getName());
        }
        if (window != null) {
            D(window);
        }
        androidx.appcompat.widget.j.d();
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        int length;
        j jVar;
        Window.Callback callbackO = O();
        if (callbackO != null && !this.M) {
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            j[] jVarArr = this.G;
            if (jVarArr != null) {
                length = jVarArr.length;
            } else {
                length = 0;
            }
            int i5 = 0;
            while (true) {
                if (i5 < length) {
                    jVar = jVarArr[i5];
                    if (jVar != null && jVar.f251h == fVarK) {
                        break;
                    }
                    i5++;
                } else {
                    jVar = null;
                    break;
                }
            }
            if (jVar != null) {
                return callbackO.onMenuItemSelected(jVar.f245a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.k
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ((ViewGroup) this.f226v.findViewById(R.id.content)).addView(view, layoutParams);
        this.f213g.f3340a.onContentChanged();
    }

    @Override // androidx.appcompat.app.k
    public final void k() {
        P();
        androidx.appcompat.app.a aVar = this.f215i;
        if (aVar != null && aVar.f()) {
            return;
        }
        this.U |= 1;
        if (!this.T) {
            View decorView = this.f.getDecorView();
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            decorView.postOnAnimation(this.V);
            this.T = true;
        }
    }

    @Override // androidx.appcompat.app.k
    public final void p() {
        P();
        androidx.appcompat.app.a aVar = this.f215i;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    @Override // androidx.appcompat.app.k
    public final void v(int i5) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.f226v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f212e).inflate(i5, viewGroup);
        this.f213g.f3340a.onContentChanged();
    }

    @Override // androidx.appcompat.app.k
    public final void w(View view) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.f226v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f213g.f3340a.onContentChanged();
    }

    @Override // androidx.appcompat.app.k
    public final void x(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.f226v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f213g.f3340a.onContentChanged();
    }
}
