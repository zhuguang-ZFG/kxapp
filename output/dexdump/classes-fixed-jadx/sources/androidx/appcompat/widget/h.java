package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends CheckedTextView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f791c = {R.attr.checkMark};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f792a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        w0.a(context);
        u0.a(getContext(), this);
        y yVar = new y(this);
        this.f792a = yVar;
        yVar.d(attributeSet, R.attr.checkedTextViewStyle);
        yVar.b();
        z0 z0VarM = z0.m(getContext(), attributeSet, f791c, R.attr.checkedTextViewStyle);
        setCheckMarkDrawable(z0VarM.e(0));
        z0VarM.n();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        y yVar = this.f792a;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        c.a.b0(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i5) {
        setCheckMarkDrawable(d.a.c(getContext(), i5));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.f(callback, this));
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        y yVar = this.f792a;
        if (yVar != null) {
            yVar.e(context, i5);
        }
    }
}
