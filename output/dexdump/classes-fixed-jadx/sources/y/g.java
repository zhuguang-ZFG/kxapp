package y;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {

    public static abstract class a {
        public abstract void c(int i5);

        public abstract void d(Typeface typeface);

        public final void a(int i5) {
            new Handler(Looper.getMainLooper()).post(new f(this, i5));
        }

        public final void b(Typeface typeface) {
            new Handler(Looper.getMainLooper()).post(new e(this, typeface));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, int i5, TypedValue typedValue, int i6, a aVar, boolean z5, boolean z6) {
        String str;
        Typeface typefaceA;
        Resources resources = context.getResources();
        resources.getValue(i5, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i5) + "\" (" + Integer.toHexString(i5) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (string.startsWith("res/")) {
            n.f<String, Typeface> fVar = z.d.f6177b;
            Typeface typefaceA2 = fVar.a(z.d.b(resources, i5, i6));
            if (typefaceA2 != null) {
                if (aVar != null) {
                    aVar.b(typefaceA2);
                }
            } else if (z6) {
                typefaceA = null;
            } else {
                try {
                } catch (IOException e5) {
                    e = e5;
                    str = "Failed to read xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (aVar != null) {
                    }
                } catch (XmlPullParserException e6) {
                    e = e6;
                    str = "Failed to parse xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (aVar != null) {
                    }
                }
                if (string.toLowerCase().endsWith(".xml")) {
                    c.a aVarA = c.a(resources.getXml(i5), resources);
                    if (aVarA == null) {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        if (aVar != null) {
                            aVar.a(-3);
                        }
                        typefaceA = null;
                    } else {
                        typefaceA = z.d.a(context, aVarA, resources, i5, i6, aVar, z5);
                    }
                } else {
                    typefaceA2 = z.d.f6176a.d(context, resources, i5, string, i6);
                    if (typefaceA2 != null) {
                        fVar.b(z.d.b(resources, i5, i6), typefaceA2);
                    }
                    if (aVar != null) {
                        if (typefaceA2 != null) {
                            aVar.b(typefaceA2);
                        } else {
                            aVar.a(-3);
                        }
                    }
                }
            }
            typefaceA = typefaceA2;
        } else {
            if (aVar != null) {
                aVar.a(-3);
            }
            typefaceA = null;
        }
        if (typefaceA != null || aVar != null || z6) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i5) + " could not be retrieved.");
    }
}
