package y;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {
    public static float b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i5, float f) {
        return !e(xmlPullParser, str) ? f : typedArray.getFloat(i5, f);
    }

    public static int c(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i5, int i6) {
        return !e(xmlPullParser, str) ? i6 : typedArray.getInt(i5, i6);
    }

    public static String d(TypedArray typedArray, XmlResourceParser xmlResourceParser, String str, int i5) {
        if (e(xmlResourceParser, str)) {
            return typedArray.getString(i5);
        }
        return null;
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray f(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static b a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i5) {
        b bVarA;
        if (e(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i5, typedValue);
            int i6 = typedValue.type;
            if (i6 >= 28 && i6 <= 31) {
                return new b(null, null, typedValue.data);
            }
            try {
                bVarA = b.a(typedArray.getResources(), typedArray.getResourceId(i5, 0), theme);
            } catch (Exception e5) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e5);
                bVarA = null;
            }
            if (bVarA != null) {
                return bVarA;
            }
        }
        return new b(null, null, 0);
    }
}
