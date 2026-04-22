package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class ExpandedMenuView extends ListView implements f.b, k, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f347c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f348a;

    @Override // androidx.appcompat.view.menu.k
    public final void b(f fVar) {
        this.f348a = fVar;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
        a((h) getAdapter().getItem(i5));
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean a(h hVar) {
        return this.f348a.q(hVar, null, 0);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        int resourceId;
        Drawable drawable2;
        int resourceId2;
        super(context, attributeSet);
        setOnItemClickListener(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f347c, R.attr.listViewStyle, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
                drawable2 = d.a.c(context, resourceId2);
            } else {
                drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
            }
            setBackgroundDrawable(drawable2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            if (typedArrayObtainStyledAttributes.hasValue(1) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0)) != 0) {
                drawable = d.a.c(context, resourceId);
            } else {
                drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            }
            setDivider(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
