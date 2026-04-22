package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b0 implements Parcelable {
    public static final Parcelable.Creator<b0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1248a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1251e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f1256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bundle f1259n;

    public class a implements Parcelable.Creator<b0> {
        @Override // android.os.Parcelable.Creator
        public final b0 createFromParcel(Parcel parcel) {
            return new b0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b0[] newArray(int i5) {
            return new b0[i5];
        }
    }

    public b0(Parcel parcel) {
        this.f1248a = parcel.readString();
        this.f1249c = parcel.readString();
        this.f1250d = parcel.readInt() != 0;
        this.f1251e = parcel.readInt();
        this.f = parcel.readInt();
        this.f1252g = parcel.readString();
        this.f1253h = parcel.readInt() != 0;
        this.f1254i = parcel.readInt() != 0;
        this.f1255j = parcel.readInt() != 0;
        this.f1256k = parcel.readBundle();
        this.f1257l = parcel.readInt() != 0;
        this.f1259n = parcel.readBundle();
        this.f1258m = parcel.readInt();
    }

    public b0(Fragment fragment) {
        this.f1248a = fragment.getClass().getName();
        this.f1249c = fragment.mWho;
        this.f1250d = fragment.mFromLayout;
        this.f1251e = fragment.mFragmentId;
        this.f = fragment.mContainerId;
        this.f1252g = fragment.mTag;
        this.f1253h = fragment.mRetainInstance;
        this.f1254i = fragment.mRemoving;
        this.f1255j = fragment.mDetached;
        this.f1256k = fragment.mArguments;
        this.f1257l = fragment.mHidden;
        this.f1258m = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1248a);
        sb.append(" (");
        sb.append(this.f1249c);
        sb.append(")}:");
        if (this.f1250d) {
            sb.append(" fromLayout");
        }
        int i5 = this.f;
        if (i5 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i5));
        }
        String str = this.f1252g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1253h) {
            sb.append(" retainInstance");
        }
        if (this.f1254i) {
            sb.append(" removing");
        }
        if (this.f1255j) {
            sb.append(" detached");
        }
        if (this.f1257l) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f1248a);
        parcel.writeString(this.f1249c);
        parcel.writeInt(this.f1250d ? 1 : 0);
        parcel.writeInt(this.f1251e);
        parcel.writeInt(this.f);
        parcel.writeString(this.f1252g);
        parcel.writeInt(this.f1253h ? 1 : 0);
        parcel.writeInt(this.f1254i ? 1 : 0);
        parcel.writeInt(this.f1255j ? 1 : 0);
        parcel.writeBundle(this.f1256k);
        parcel.writeInt(this.f1257l ? 1 : 0);
        parcel.writeBundle(this.f1259n);
        parcel.writeInt(this.f1258m);
    }
}
