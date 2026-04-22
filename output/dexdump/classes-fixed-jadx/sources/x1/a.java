package x1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends l0.a {
    public static final Parcelable.Creator<a> CREATOR = new C0073a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h<String, Bundle> f5998d;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    public static class C0073a implements Parcelable.ClassLoaderCreator<a> {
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

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i5 = parcel.readInt();
        String[] strArr = new String[i5];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i5];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f5998d = new h<>(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5998d.put(strArr[i6], bundleArr[i6]);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f5998d = new h<>();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f5998d + "}";
    }

    @Override // l0.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(this.f3800a, i5);
        h<String, Bundle> hVar = this.f5998d;
        int i6 = hVar.f3928d;
        parcel.writeInt(i6);
        String[] strArr = new String[i6];
        Bundle[] bundleArr = new Bundle[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            strArr[i7] = hVar.h(i7);
            bundleArr[i7] = hVar.j(i7);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
