package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.l;
import g0.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CheckableImageButton extends l implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f2346g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2348e;
    public boolean f;

    public static class a extends l0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0024a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2349d;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a$a, reason: collision with other inner class name */
        public static class C0024a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new a[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeInt(this.f2349d ? 1 : 0);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2349d = parcel.readInt() == 1;
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.kvenjoy.kdraw.R.attr.imageButtonStyle);
        this.f2348e = true;
        this.f = true;
        p.n(this, new p1.a(this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f2347d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        return this.f2347d ? View.mergeDrawableStates(super.onCreateDrawableState(i5 + 1), f2346g) : super.onCreateDrawableState(i5);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f2349d = this.f2347d;
        return aVar;
    }

    public void setCheckable(boolean z5) {
        if (this.f2348e != z5) {
            this.f2348e = z5;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (!this.f2348e || this.f2347d == z5) {
            return;
        }
        this.f2347d = z5;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z5) {
        this.f = z5;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        if (this.f) {
            super.setPressed(z5);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f2347d);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f3800a);
        setChecked(aVar.f2349d);
    }
}
