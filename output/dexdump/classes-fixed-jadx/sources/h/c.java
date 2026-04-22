package h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f3286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f3287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f3288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f3289e;

    public c() {
        super(null);
    }

    public c(Context context, int i5) {
        super(context);
        this.f3285a = i5;
    }

    public final void a(Configuration configuration) {
        if (this.f3289e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f3288d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f3288d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f3289e == null) {
            Configuration configuration = this.f3288d;
            this.f3289e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f3289e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f3287c == null) {
            this.f3287c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f3287c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f3286b;
        if (theme != null) {
            return theme;
        }
        if (this.f3285a == 0) {
            this.f3285a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f3286b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i5) {
        if (this.f3285a != i5) {
            this.f3285a = i5;
            b();
        }
    }

    public final void b() {
        if (this.f3286b == null) {
            this.f3286b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f3286b.setTo(theme);
            }
        }
        this.f3286b.applyStyle(this.f3285a, true);
    }
}
