package v0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f5209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f5210e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5215k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), GcodePreprocessorUtils.EMPTY, new n.b(), new n.b(), new n.b());
    }

    public b(Parcel parcel, int i5, int i6, String str, n.b<String, Method> bVar, n.b<String, Method> bVar2, n.b<String, Class> bVar3) {
        super(bVar, bVar2, bVar3);
        this.f5209d = new SparseIntArray();
        this.f5213i = -1;
        this.f5215k = -1;
        this.f5210e = parcel;
        this.f = i5;
        this.f5211g = i6;
        this.f5214j = i5;
        this.f5212h = str;
    }

    @Override // v0.a
    public final boolean e() {
        return this.f5210e.readInt() != 0;
    }

    @Override // v0.a
    public final byte[] f() {
        Parcel parcel = this.f5210e;
        int i5 = parcel.readInt();
        if (i5 < 0) {
            return null;
        }
        byte[] bArr = new byte[i5];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // v0.a
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5210e);
    }

    @Override // v0.a
    public final boolean h(int i5) {
        while (this.f5214j < this.f5211g) {
            int i6 = this.f5215k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            int i7 = this.f5214j;
            Parcel parcel = this.f5210e;
            parcel.setDataPosition(i7);
            int i8 = parcel.readInt();
            this.f5215k = parcel.readInt();
            this.f5214j += i8;
        }
        return this.f5215k == i5;
    }

    @Override // v0.a
    public final int i() {
        return this.f5210e.readInt();
    }

    @Override // v0.a
    public final <T extends Parcelable> T j() {
        return (T) this.f5210e.readParcelable(b.class.getClassLoader());
    }

    @Override // v0.a
    public final String k() {
        return this.f5210e.readString();
    }

    @Override // v0.a
    public final void m(int i5) {
        u();
        this.f5213i = i5;
        this.f5209d.put(i5, this.f5210e.dataPosition());
        q(0);
        q(i5);
    }

    @Override // v0.a
    public final void n(boolean z5) {
        this.f5210e.writeInt(z5 ? 1 : 0);
    }

    @Override // v0.a
    public final void o(byte[] bArr) {
        Parcel parcel = this.f5210e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // v0.a
    public final void p(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5210e, 0);
    }

    @Override // v0.a
    public final void q(int i5) {
        this.f5210e.writeInt(i5);
    }

    @Override // v0.a
    public final void r(Parcelable parcelable) {
        this.f5210e.writeParcelable(parcelable, 0);
    }

    @Override // v0.a
    public final void s(String str) {
        this.f5210e.writeString(str);
    }

    public final void u() {
        int i5 = this.f5213i;
        if (i5 >= 0) {
            int i6 = this.f5209d.get(i5);
            Parcel parcel = this.f5210e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
    }

    @Override // v0.a
    public final b a() {
        Parcel parcel = this.f5210e;
        int iDataPosition = parcel.dataPosition();
        int i5 = this.f5214j;
        if (i5 == this.f) {
            i5 = this.f5211g;
        }
        return new b(parcel, iDataPosition, i5, androidx.activity.b.m(new StringBuilder(), this.f5212h, "  "), this.f5206a, this.f5207b, this.f5208c);
    }
}
