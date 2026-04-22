package z;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import com.kvenjoy.kdraw.svg.SVG;
import java.io.IOException;
import java.io.InputStream;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends k {
    @Override // z.k
    public final Typeface a(Context context, c.b bVar, Resources resources, int i5) {
        try {
            c.C0075c[] c0075cArr = bVar.f6038a;
            int length = c0075cArr.length;
            FontFamily.Builder builder = null;
            int i6 = 0;
            while (true) {
                int i7 = 1;
                if (i6 >= length) {
                    break;
                }
                c.C0075c c0075c = c0075cArr[i6];
                try {
                    Font.Builder weight = new Font.Builder(resources, c0075c.f).setWeight(c0075c.f6040b);
                    if (!c0075c.f6041c) {
                        i7 = 0;
                    }
                    Font fontBuild = weight.setSlant(i7).setTtcIndex(c0075c.f6043e).setFontVariationSettings(c0075c.f6042d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
                i6++;
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i5 & 1) != 0 ? SVG.Style.FONT_WEIGHT_BOLD : 400, (i5 & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // z.k
    public final Typeface c(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // z.k
    public final Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        try {
            Font fontBuild = new Font.Builder(resources, i5).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // z.k
    public final d0.l f(int i5, d0.l[] lVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // z.k
    public final Typeface b(Context context, d0.l[] lVarArr, int i5) {
        int i6;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = lVarArr.length;
            int i7 = 0;
            FontFamily.Builder builder = null;
            int i8 = 0;
            while (true) {
                int i9 = 1;
                if (i8 < length) {
                    d0.l lVar = lVarArr[i8];
                    try {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(lVar.f2886a, "r", null);
                    } catch (IOException unused) {
                    }
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                        i8++;
                    } else {
                        try {
                            Font.Builder weight = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(lVar.f2888c);
                            if (!lVar.f2889d) {
                                i9 = 0;
                            }
                            Font fontBuild = weight.setSlant(i9).setTtcIndex(lVar.f2887b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                    i8++;
                } else {
                    if (builder == null) {
                        return null;
                    }
                    if ((i5 & 1) != 0) {
                        i6 = SVG.Style.FONT_WEIGHT_BOLD;
                    } else {
                        i6 = 400;
                    }
                    if ((i5 & 2) != 0) {
                        i7 = 1;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i6, i7)).build();
                }
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
