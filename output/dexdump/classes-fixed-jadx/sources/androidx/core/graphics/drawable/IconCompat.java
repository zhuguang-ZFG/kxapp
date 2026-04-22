package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1167k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1169b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1176j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1168a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1170c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1171d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1172e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1173g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1174h = f1167k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1175i = null;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        int height;
        int iIntValue;
        int i5;
        if (this.f1168a == -1) {
            return String.valueOf(this.f1169b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1168a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1168a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1169b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f1169b).getHeight();
                sb.append(height);
                if (this.f1173g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1173g);
                }
                if (this.f1174h != f1167k) {
                    sb.append(" mode=");
                    sb.append(this.f1174h);
                }
                sb.append(")");
                return sb.toString();
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1176j);
                sb.append(" id=");
                Object[] objArr = new Object[1];
                int i6 = this.f1168a;
                if (i6 == -1 && (i5 = Build.VERSION.SDK_INT) >= 23) {
                    Icon icon = (Icon) this.f1169b;
                    if (i5 >= 28) {
                        iIntValue = icon.getResId();
                    } else {
                        try {
                            iIntValue = ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
                            Log.e("IconCompat", "Unable to get icon resource", e5);
                            iIntValue = 0;
                        }
                    }
                    break;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f1172e;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                sb.append(String.format("0x%08x", objArr));
                if (this.f1173g != null) {
                }
                if (this.f1174h != f1167k) {
                }
                sb.append(")");
                return sb.toString();
            case 3:
                sb.append(" len=");
                sb.append(this.f1172e);
                if (this.f != 0) {
                    sb.append(" off=");
                    height = this.f;
                    sb.append(height);
                }
                if (this.f1173g != null) {
                }
                if (this.f1174h != f1167k) {
                }
                sb.append(")");
                return sb.toString();
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1169b);
                if (this.f1173g != null) {
                }
                if (this.f1174h != f1167k) {
                }
                sb.append(")");
                return sb.toString();
            default:
                if (this.f1173g != null) {
                }
                if (this.f1174h != f1167k) {
                }
                sb.append(")");
                return sb.toString();
        }
    }
}
