package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.kvenjoy.kdraw.svg.SVG;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import y.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class k {

    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public k() {
        new ConcurrentHashMap();
    }

    public static <T> T e(T[] tArr, int i5, a<T> aVar) {
        int i6 = (i5 & 1) == 0 ? 400 : SVG.Style.FONT_WEIGHT_BOLD;
        boolean z5 = (i5 & 2) != 0;
        T t = null;
        int i7 = Integer.MAX_VALUE;
        for (T t5 : tArr) {
            int iAbs = (Math.abs(aVar.a(t5) - i6) * 2) + (aVar.b(t5) == z5 ? 0 : 1);
            if (t == null || i7 > iAbs) {
                t = t5;
                i7 = iAbs;
            }
        }
        return t;
    }

    public Typeface a(Context context, c.b bVar, Resources resources, int i5) {
        throw null;
    }

    public Typeface b(Context context, d0.l[] lVarArr, int i5) {
        throw null;
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i5, String str, int i6) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.b(fileD, resources, i5)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public d0.l f(int i5, d0.l[] lVarArr) {
        return (d0.l) e(lVarArr, i5, new j());
    }
}
