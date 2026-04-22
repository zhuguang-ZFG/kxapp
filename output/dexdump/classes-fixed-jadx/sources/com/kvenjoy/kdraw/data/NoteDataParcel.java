package com.kvenjoy.kdraw.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.kvenjoy.drawsoft.lib.data.NoteData;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class NoteDataParcel extends NoteData implements Parcelable {
    public static final Parcelable.Creator<NoteDataParcel> CREATOR = new Parcelable.Creator<NoteDataParcel>() { // from class: com.kvenjoy.kdraw.data.NoteDataParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NoteDataParcel createFromParcel(Parcel parcel) {
            try {
                return new NoteDataParcel(parcel);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NoteDataParcel[] newArray(int i5) {
            return new NoteDataParcel[i5];
        }
    };

    public NoteDataParcel() {
    }

    public NoteDataParcel(Parcel parcel) {
        byte[] bArr = new byte[parcel.dataAvail()];
        parcel.readByteArray(bArr);
        read(new d4.b(bArr));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        d4.b bVar = new d4.b();
        write(bVar);
        parcel.writeByteArray(bVar.g());
    }
}
