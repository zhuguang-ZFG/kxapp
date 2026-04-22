package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.e0;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1236a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<String> f1237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1239e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f1243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f1245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f1246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<String> f1247n;
    public final boolean o;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i5) {
            return new b[i5];
        }
    }

    public b(Parcel parcel) {
        this.f1236a = parcel.createIntArray();
        this.f1237c = parcel.createStringArrayList();
        this.f1238d = parcel.createIntArray();
        this.f1239e = parcel.createIntArray();
        this.f = parcel.readInt();
        this.f1240g = parcel.readString();
        this.f1241h = parcel.readInt();
        this.f1242i = parcel.readInt();
        this.f1243j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1244k = parcel.readInt();
        this.f1245l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1246m = parcel.createStringArrayList();
        this.f1247n = parcel.createStringArrayList();
        this.o = parcel.readInt() != 0;
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f1278a.size();
        this.f1236a = new int[size * 5];
        if (!aVar.f1283g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1237c = new ArrayList<>(size);
        this.f1238d = new int[size];
        this.f1239e = new int[size];
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            e0.a aVar2 = aVar.f1278a.get(i5);
            int i7 = i6 + 1;
            this.f1236a[i6] = aVar2.f1291a;
            ArrayList<String> arrayList = this.f1237c;
            Fragment fragment = aVar2.f1292b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1236a;
            int i8 = i7 + 1;
            iArr[i7] = aVar2.f1293c;
            int i9 = i8 + 1;
            iArr[i8] = aVar2.f1294d;
            int i10 = i9 + 1;
            iArr[i9] = aVar2.f1295e;
            iArr[i10] = aVar2.f;
            this.f1238d[i5] = aVar2.f1296g.ordinal();
            this.f1239e[i5] = aVar2.f1297h.ordinal();
            i5++;
            i6 = i10 + 1;
        }
        this.f = aVar.f;
        this.f1240g = aVar.f1284h;
        this.f1241h = aVar.f1235r;
        this.f1242i = aVar.f1285i;
        this.f1243j = aVar.f1286j;
        this.f1244k = aVar.f1287k;
        this.f1245l = aVar.f1288l;
        this.f1246m = aVar.f1289m;
        this.f1247n = aVar.f1290n;
        this.o = aVar.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeIntArray(this.f1236a);
        parcel.writeStringList(this.f1237c);
        parcel.writeIntArray(this.f1238d);
        parcel.writeIntArray(this.f1239e);
        parcel.writeInt(this.f);
        parcel.writeString(this.f1240g);
        parcel.writeInt(this.f1241h);
        parcel.writeInt(this.f1242i);
        TextUtils.writeToParcel(this.f1243j, parcel, 0);
        parcel.writeInt(this.f1244k);
        TextUtils.writeToParcel(this.f1245l, parcel, 0);
        parcel.writeStringList(this.f1246m);
        parcel.writeStringList(this.f1247n);
        parcel.writeInt(this.o ? 1 : 0);
    }
}
