package g0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipData f3182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f3185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f3186e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ClipData f3187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f3190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f3191e;

        public a(ClipData clipData, int i5) {
            this.f3187a = clipData;
            this.f3188b = i5;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.f3182a);
        sb.append(", source=");
        int i5 = this.f3183b;
        sb.append(i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? String.valueOf(i5) : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sb.append(", flags=");
        int i6 = this.f3184c;
        sb.append((i6 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i6));
        sb.append(", linkUri=");
        sb.append(this.f3185d);
        sb.append(", extras=");
        sb.append(this.f3186e);
        sb.append("}");
        return sb.toString();
    }

    public c(a aVar) {
        ClipData clipData = aVar.f3187a;
        clipData.getClass();
        this.f3182a = clipData;
        int i5 = aVar.f3188b;
        if (i5 >= 0) {
            if (i5 <= 3) {
                this.f3183b = i5;
                int i6 = aVar.f3189c;
                if ((i6 & 1) == i6) {
                    this.f3184c = i6;
                    this.f3185d = aVar.f3190d;
                    this.f3186e = aVar.f3191e;
                    return;
                } else {
                    throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i6) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
                }
            }
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
    }
}
