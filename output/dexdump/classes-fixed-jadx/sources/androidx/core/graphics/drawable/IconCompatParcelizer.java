package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.kvenjoy.kdraw.svg.SVG;
import java.nio.charset.Charset;
import v0.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i5 = iconCompat.f1168a;
        if (aVar.h(1)) {
            i5 = aVar.i();
        }
        iconCompat.f1168a = i5;
        byte[] bArrF = iconCompat.f1170c;
        if (aVar.h(2)) {
            bArrF = aVar.f();
        }
        iconCompat.f1170c = bArrF;
        Parcelable parcelableJ = iconCompat.f1171d;
        if (aVar.h(3)) {
            parcelableJ = aVar.j();
        }
        iconCompat.f1171d = parcelableJ;
        int i6 = iconCompat.f1172e;
        if (aVar.h(4)) {
            i6 = aVar.i();
        }
        iconCompat.f1172e = i6;
        int i7 = iconCompat.f;
        if (aVar.h(5)) {
            i7 = aVar.i();
        }
        iconCompat.f = i7;
        Parcelable parcelableJ2 = iconCompat.f1173g;
        if (aVar.h(6)) {
            parcelableJ2 = aVar.j();
        }
        iconCompat.f1173g = (ColorStateList) parcelableJ2;
        String strK = iconCompat.f1175i;
        if (aVar.h(7)) {
            strK = aVar.k();
        }
        iconCompat.f1175i = strK;
        String strK2 = iconCompat.f1176j;
        if (aVar.h(8)) {
            strK2 = aVar.k();
        }
        iconCompat.f1176j = strK2;
        iconCompat.f1174h = PorterDuff.Mode.valueOf(iconCompat.f1175i);
        switch (iconCompat.f1168a) {
            case SVG.Style.FONT_WEIGHT_LIGHTER /* -1 */:
                parcelable = iconCompat.f1171d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1169b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f1171d;
                if (parcelable != null) {
                    iconCompat.f1169b = parcelable;
                } else {
                    byte[] bArr = iconCompat.f1170c;
                    iconCompat.f1169b = bArr;
                    iconCompat.f1168a = 3;
                    iconCompat.f1172e = 0;
                    iconCompat.f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1170c, Charset.forName("UTF-16"));
                iconCompat.f1169b = str;
                if (iconCompat.f1168a == 2 && iconCompat.f1176j == null) {
                    iconCompat.f1176j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1169b = iconCompat.f1170c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1175i = iconCompat.f1174h.name();
        switch (iconCompat.f1168a) {
            case SVG.Style.FONT_WEIGHT_LIGHTER /* -1 */:
            case 1:
            case 5:
                iconCompat.f1171d = (Parcelable) iconCompat.f1169b;
                break;
            case 2:
                iconCompat.f1170c = ((String) iconCompat.f1169b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1170c = (byte[]) iconCompat.f1169b;
                break;
            case 4:
            case 6:
                iconCompat.f1170c = iconCompat.f1169b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i5 = iconCompat.f1168a;
        if (-1 != i5) {
            aVar.m(1);
            aVar.q(i5);
        }
        byte[] bArr = iconCompat.f1170c;
        if (bArr != null) {
            aVar.m(2);
            aVar.o(bArr);
        }
        Parcelable parcelable = iconCompat.f1171d;
        if (parcelable != null) {
            aVar.m(3);
            aVar.r(parcelable);
        }
        int i6 = iconCompat.f1172e;
        if (i6 != 0) {
            aVar.m(4);
            aVar.q(i6);
        }
        int i7 = iconCompat.f;
        if (i7 != 0) {
            aVar.m(5);
            aVar.q(i7);
        }
        ColorStateList colorStateList = iconCompat.f1173g;
        if (colorStateList != null) {
            aVar.m(6);
            aVar.r(colorStateList);
        }
        String str = iconCompat.f1175i;
        if (str != null) {
            aVar.m(7);
            aVar.s(str);
        }
        String str2 = iconCompat.f1176j;
        if (str2 != null) {
            aVar.m(8);
            aVar.s(str2);
        }
    }
}
