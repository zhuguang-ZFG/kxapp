package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Barrier extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q.a f972k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public int getType() {
        return this.f970i;
    }

    public void setType(int i5) {
        this.f970i = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
    
        if (r0 == 6) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
    
        if (r0 == 6) goto L9;
     */
    @Override // androidx.constraintlayout.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(q.d dVar, boolean z5) {
        int i5;
        int i6 = this.f970i;
        this.f971j = i6;
        if (z5) {
            if (i6 != 5) {
            }
            i5 = 1;
        } else {
            if (i6 != 5) {
            }
            i5 = 0;
        }
        this.f971j = i5;
        if (dVar instanceof q.a) {
            ((q.a) dVar).f4356o0 = this.f971j;
        }
    }

    public int getMargin() {
        return this.f972k.f4358q0;
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f972k.f4357p0 = z5;
    }

    public void setMargin(int i5) {
        this.f972k.f4358q0 = i5;
    }

    @Override // androidx.constraintlayout.widget.a
    public final void f(AttributeSet attributeSet) {
        super.f(attributeSet);
        this.f972k = new q.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c.a.T);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f972k.f4357p0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f972k.f4358q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1035e = this.f972k;
        h();
    }

    public void setDpMargin(int i5) {
        this.f972k.f4358q0 = (int) ((i5 * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
