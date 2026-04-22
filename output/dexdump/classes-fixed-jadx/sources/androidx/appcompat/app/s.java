package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.kdraw.R;
import g0.e;
import h.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class s extends Dialog implements j {
    private k mDelegate;
    private final e.a mKeyDispatcher;

    public class a implements e.a {
        public a() {
        }

        @Override // g0.e.a
        public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return s.this.superDispatchKeyEvent(keyEvent);
        }
    }

    public s(Context context) {
        this(context, 0);
    }

    public s(Context context, int i5) {
        super(context, getThemeResId(context, i5));
        this.mKeyDispatcher = new a();
        k delegate = getDelegate();
        delegate.z(getThemeResId(context, i5));
        delegate.m();
    }

    public s(Context context, boolean z5, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z5, onCancelListener);
        this.mKeyDispatcher = new a();
    }

    private static int getThemeResId(Context context, int i5) {
        if (i5 != 0) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().c(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().n();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return g0.e.b(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i5) {
        return (T) getDelegate().e(i5);
    }

    public androidx.appcompat.app.a getSupportActionBar() {
        return getDelegate().i();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().k();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().j();
        super.onCreate(bundle);
        getDelegate().m();
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().s();
    }

    @Override // androidx.appcompat.app.j
    public void onSupportActionModeFinished(h.a aVar) {
    }

    @Override // androidx.appcompat.app.j
    public void onSupportActionModeStarted(h.a aVar) {
    }

    @Override // androidx.appcompat.app.j
    public h.a onWindowStartingSupportActionMode(a.InterfaceC0044a interfaceC0044a) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(int i5) {
        getDelegate().v(i5);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        getDelegate().w(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().x(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i5) {
        super.setTitle(i5);
        getDelegate().A(getContext().getString(i5));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().A(charSequence);
    }

    boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i5) {
        return getDelegate().u(i5);
    }

    public k getDelegate() {
        if (this.mDelegate == null) {
            n.d<WeakReference<k>> dVar = k.f205a;
            this.mDelegate = new l(getContext(), getWindow(), this, this);
        }
        return this.mDelegate;
    }
}
