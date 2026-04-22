package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4781e;
    public int f;

    public a(String str, int i5, Object obj) {
        this.f4777a = i5;
        b(obj);
    }

    public a(a aVar, Object obj) {
        aVar.getClass();
        this.f4777a = aVar.f4777a;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        int integer;
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), c.a.V);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object string2 = null;
        int i5 = 0;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            int i7 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 1) {
                string2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i5 = 6;
            } else {
                if (index == 3) {
                    i7 = 3;
                } else if (index == 2) {
                    i7 = 4;
                } else {
                    if (index == 7) {
                        dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == 4) {
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == 5) {
                        string2 = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                        i5 = 2;
                    } else if (index == 6) {
                        integer = typedArrayObtainStyledAttributes.getInteger(index, -1);
                        string2 = Integer.valueOf(integer);
                        i5 = i7;
                    } else if (index == 8) {
                        string2 = typedArrayObtainStyledAttributes.getString(index);
                        i5 = 5;
                    }
                    string2 = Float.valueOf(dimension);
                    i5 = 7;
                }
                integer = typedArrayObtainStyledAttributes.getColor(index, 0);
                string2 = Integer.valueOf(integer);
                i5 = i7;
            }
        }
        if (string != null && string2 != null) {
            map.put(string, new a(string, i5, string2));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (f.d(this.f4777a)) {
            case 0:
                this.f4778b = ((Integer) obj).intValue();
                break;
            case 1:
            case 6:
                this.f4779c = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f = ((Integer) obj).intValue();
                break;
            case 4:
                this.f4780d = (String) obj;
                break;
            case 5:
                this.f4781e = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
