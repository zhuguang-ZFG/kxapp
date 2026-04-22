package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"BanParcelableUsage"})
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<b0> f1425a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<String> f1426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f1427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1428e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<String> f1429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<Bundle> f1430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<w.k> f1431i;

    public class a implements Parcelable.Creator<y> {
        @Override // android.os.Parcelable.Creator
        public final y createFromParcel(Parcel parcel) {
            return new y(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final y[] newArray(int i5) {
            return new y[i5];
        }
    }

    public y() {
        this.f = null;
        this.f1429g = new ArrayList<>();
        this.f1430h = new ArrayList<>();
    }

    public y(Parcel parcel) {
        this.f = null;
        this.f1429g = new ArrayList<>();
        this.f1430h = new ArrayList<>();
        this.f1425a = parcel.createTypedArrayList(b0.CREATOR);
        this.f1426c = parcel.createStringArrayList();
        this.f1427d = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f1428e = parcel.readInt();
        this.f = parcel.readString();
        this.f1429g = parcel.createStringArrayList();
        this.f1430h = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f1431i = parcel.createTypedArrayList(w.k.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeTypedList(this.f1425a);
        parcel.writeStringList(this.f1426c);
        parcel.writeTypedArray(this.f1427d, i5);
        parcel.writeInt(this.f1428e);
        parcel.writeString(this.f);
        parcel.writeStringList(this.f1429g);
        parcel.writeTypedList(this.f1430h);
        parcel.writeTypedList(this.f1431i);
    }
}
