package h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.z0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f3301e;
    public static final Class<?>[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3305d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f3306c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f3308b;

        public a(Object obj, String str) {
            this.f3307a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3308b = cls.getMethod(str, f3306c);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f3308b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f3307a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public class b {
        public CharSequence A;
        public CharSequence B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Menu f3309a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f3318k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f3319l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3320m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f3321n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f3322p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3323q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3324r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f3325s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3326u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f3327v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3328w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f3329x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f3330y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public g0.b f3331z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3310b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3311c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3312d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3313e = 0;
        public boolean f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f3314g = true;

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f3304c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e5) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
                return null;
            }
        }

        public b(Menu menu) {
            this.f3309a = menu;
        }

        public final void b(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f3325s).setVisible(this.t).setEnabled(this.f3326u).setCheckable(this.f3324r >= 1).setTitleCondensed(this.f3319l).setIcon(this.f3320m);
            int i5 = this.f3327v;
            if (i5 >= 0) {
                menuItem.setShowAsAction(i5);
            }
            String str = this.f3330y;
            f fVar = f.this;
            if (str != null) {
                if (fVar.f3304c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (fVar.f3305d == null) {
                    fVar.f3305d = f.a(fVar.f3304c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f3305d, this.f3330y));
            }
            if (this.f3324r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) menuItem;
                    hVar.f460x = (hVar.f460x & (-5)) | 4;
                } else if (menuItem instanceof i.c) {
                    i.c cVar = (i.c) menuItem;
                    try {
                        Method method = cVar.f3396e;
                        b0.b bVar = cVar.f3395d;
                        if (method == null) {
                            cVar.f3396e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f3396e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception e5) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e5);
                    }
                }
            }
            String str2 = this.f3329x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, f.f3301e, fVar.f3302a));
                z5 = true;
            }
            int i6 = this.f3328w;
            if (i6 > 0) {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i6);
                }
            }
            g0.b bVar2 = this.f3331z;
            if (bVar2 != null) {
                if (menuItem instanceof b0.b) {
                    ((b0.b) menuItem).a(bVar2);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z6 = menuItem instanceof b0.b;
            if (z6) {
                ((b0.b) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z6) {
                ((b0.b) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c6 = this.f3321n;
            int i7 = this.o;
            if (z6) {
                ((b0.b) menuItem).setAlphabeticShortcut(c6, i7);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c6, i7);
            }
            char c7 = this.f3322p;
            int i8 = this.f3323q;
            if (z6) {
                ((b0.b) menuItem).setNumericShortcut(c7, i8);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setNumericShortcut(c7, i8);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z6) {
                    ((b0.b) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z6) {
                    ((b0.b) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f3301e = clsArr;
        f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f3304c = context;
        Object[] objArr = {context};
        this.f3302a = objArr;
        this.f3303b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i5, Menu menu) {
        if (!(menu instanceof b0.a)) {
            super.inflate(i5, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f3304c.getResources().getLayout(i5);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e5) {
                    throw new InflateException("Error inflating menu XML", e5);
                }
            } catch (IOException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i5;
        g0.b bVar;
        ColorStateList colorStateList;
        b bVar2 = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            i5 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z5 = false;
        boolean z6 = false;
        String str = null;
        while (!z5) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = bVar2.f3309a;
            if (eventType != i5) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z6 && name2.equals(str)) {
                        z6 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar2.f3310b = 0;
                        bVar2.f3311c = 0;
                        bVar2.f3312d = 0;
                        bVar2.f3313e = 0;
                        bVar2.f = true;
                        bVar2.f3314g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.f3315h) {
                            g0.b bVar3 = bVar2.f3331z;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.f3315h = true;
                                bVar2.b(menu2.add(bVar2.f3310b, bVar2.f3316i, bVar2.f3317j, bVar2.f3318k));
                            } else {
                                bVar2.f3315h = true;
                                bVar2.b(menu2.addSubMenu(bVar2.f3310b, bVar2.f3316i, bVar2.f3317j, bVar2.f3318k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z5 = true;
                    }
                }
            } else if (!z6) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                f fVar = f.this;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = fVar.f3304c.obtainStyledAttributes(attributeSet, c.a.o);
                    bVar2.f3310b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar2.f3311c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar2.f3312d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar2.f3313e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar2.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar2.f3314g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = fVar.f3304c;
                    z0 z0Var = new z0(context, context.obtainStyledAttributes(attributeSet, c.a.f1947p));
                    bVar2.f3316i = z0Var.i(2, 0);
                    bVar2.f3317j = (z0Var.h(5, bVar2.f3311c) & (-65536)) | (z0Var.h(6, bVar2.f3312d) & 65535);
                    bVar2.f3318k = z0Var.k(7);
                    bVar2.f3319l = z0Var.k(8);
                    bVar2.f3320m = z0Var.i(0, 0);
                    String strJ = z0Var.j(9);
                    bVar2.f3321n = strJ == null ? (char) 0 : strJ.charAt(0);
                    bVar2.o = z0Var.h(16, 4096);
                    String strJ2 = z0Var.j(10);
                    bVar2.f3322p = strJ2 == null ? (char) 0 : strJ2.charAt(0);
                    bVar2.f3323q = z0Var.h(20, 4096);
                    bVar2.f3324r = z0Var.l(11) ? z0Var.a(11, false) : bVar2.f3313e;
                    bVar2.f3325s = z0Var.a(3, false);
                    bVar2.t = z0Var.a(4, bVar2.f);
                    bVar2.f3326u = z0Var.a(1, bVar2.f3314g);
                    bVar2.f3327v = z0Var.h(21, -1);
                    bVar2.f3330y = z0Var.j(12);
                    bVar2.f3328w = z0Var.i(13, 0);
                    bVar2.f3329x = z0Var.j(15);
                    String strJ3 = z0Var.j(14);
                    boolean z7 = strJ3 != null;
                    if (z7 && bVar2.f3328w == 0 && bVar2.f3329x == null) {
                        bVar = (g0.b) bVar2.a(strJ3, f, fVar.f3303b);
                    } else {
                        if (z7) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.f3331z = bVar;
                    bVar2.A = z0Var.k(17);
                    bVar2.B = z0Var.k(22);
                    if (z0Var.l(19)) {
                        bVar2.D = g0.d(z0Var.h(19, -1), bVar2.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        bVar2.D = null;
                    }
                    if (z0Var.l(18)) {
                        bVar2.C = z0Var.b(18);
                    } else {
                        bVar2.C = colorStateList;
                    }
                    z0Var.n();
                    bVar2.f3315h = false;
                } else if (name3.equals("menu")) {
                    bVar2.f3315h = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(bVar2.f3310b, bVar2.f3316i, bVar2.f3317j, bVar2.f3318k);
                    bVar2.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    str = name3;
                    z6 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i5 = 2;
        }
    }
}
