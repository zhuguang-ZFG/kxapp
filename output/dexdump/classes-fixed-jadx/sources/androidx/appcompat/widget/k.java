package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.kvenjoy.kdraw.R;
import g0.c;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class k extends EditText implements g0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f830a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0.g f833e;

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, R.attr.editTextStyle);
        w0.a(context);
        u0.a(getContext(), this);
        e eVar = new e(this);
        this.f830a = eVar;
        eVar.d(attributeSet, R.attr.editTextStyle);
        y yVar = new y(this);
        this.f831c = yVar;
        yVar.d(attributeSet, R.attr.editTextStyle);
        yVar.b();
        this.f832d = new x(this);
        this.f833e = new j0.g();
    }

    @Override // g0.m
    public final g0.c a(g0.c cVar) {
        return this.f833e.a(this, cVar);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f830a;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f831c;
        if (yVar != null) {
            yVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f830a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f830a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        x xVar;
        return (Build.VERSION.SDK_INT >= 28 || (xVar = this.f832d) == null) ? super.getTextClassifier() : xVar.h();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i5) {
        if (i5 == 16908322 || i5 == 16908337) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (((String[]) getTag(R.id.tag_on_receive_content_mime_types)) != null) {
                ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    c.a aVar = new c.a(primaryClip, 1);
                    aVar.f3189c = i5 != 16908322 ? 1 : 0;
                    g0.p.j(this, new g0.c(aVar));
                }
                i = 1;
            }
        }
        if (i != 0) {
            return true;
        }
        return super.onTextContextMenuItem(i5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f830a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        e eVar = this.f830a;
        if (eVar != null) {
            eVar.f(i5);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.f(callback, this));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f830a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f830a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        y yVar = this.f831c;
        if (yVar != null) {
            yVar.e(context, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDragEvent(DragEvent dragEvent) {
        boolean z5;
        Activity activity;
        if (Build.VERSION.SDK_INT < 24 || dragEvent.getLocalState() != null) {
            z5 = false;
        } else {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (((String[]) getTag(R.id.tag_on_receive_content_mime_types)) != null) {
                Context context = getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
                if (activity == null) {
                    Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
                } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                    activity.requestDragAndDropPermissions(dragEvent);
                    int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                    beginBatchEdit();
                    try {
                        Selection.setSelection((Spannable) getText(), offsetForPosition);
                        g0.p.j(this, new g0.c(new c.a(dragEvent.getClipData(), 3)));
                        endBatchEdit();
                        z5 = true;
                    } catch (Throwable th) {
                        endBatchEdit();
                        throw th;
                    }
                }
                z5 = false;
            }
        }
        if (z5) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        x xVar;
        if (Build.VERSION.SDK_INT >= 28 || (xVar = this.f832d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            xVar.f943b = textClassifier;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection dVar;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f831c.getClass();
        y.f(this, inputConnectionOnCreateInputConnection, editorInfo);
        c.a.b0(inputConnectionOnCreateInputConnection, editorInfo, this);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        String[] strArr = (String[]) getTag(R.id.tag_on_receive_content_mime_types);
        if (inputConnectionOnCreateInputConnection != null && strArr != null) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 25) {
                editorInfo.contentMimeTypes = strArr;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            }
            t tVar = new t(this);
            if (i5 >= 25) {
                dVar = new i0.c(inputConnectionOnCreateInputConnection, tVar);
            } else {
                String[] strArr2 = i0.b.f3408a;
                if (i5 >= 25) {
                    String[] strArr3 = editorInfo.contentMimeTypes;
                    if (strArr3 != null) {
                        strArr2 = strArr3;
                    }
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                        if (stringArray != null) {
                            strArr2 = stringArray;
                        }
                    }
                }
                if (strArr2.length != 0) {
                    dVar = new i0.d(inputConnectionOnCreateInputConnection, tVar);
                } else {
                    return inputConnectionOnCreateInputConnection;
                }
            }
            return dVar;
        }
        return inputConnectionOnCreateInputConnection;
    }
}
