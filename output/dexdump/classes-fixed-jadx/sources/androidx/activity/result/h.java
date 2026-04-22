package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"BanParcelableUsage"})
public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f138a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f141e;

    public class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public final h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final h[] newArray(int i5) {
            return new h[i5];
        }
    }

    public h(IntentSender intentSender, Intent intent, int i5, int i6) {
        this.f138a = intentSender;
        this.f139c = intent;
        this.f140d = i5;
        this.f141e = i6;
    }

    public h(Parcel parcel) {
        this.f138a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f139c = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f140d = parcel.readInt();
        this.f141e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(this.f138a, i5);
        parcel.writeParcelable(this.f139c, i5);
        parcel.writeInt(this.f140d);
        parcel.writeInt(this.f141e);
    }
}
