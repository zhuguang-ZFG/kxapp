package d0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n.f<String, Typeface> f2878a = new n.f<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f2879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n.h<String, ArrayList<f0.a<a>>> f2881d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f2882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2883b;

        public a(int i5) {
            this.f2882a = null;
            this.f2883b = i5;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f2882a = typeface;
            this.f2883b = 0;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new m());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2879b = threadPoolExecutor;
        f2880c = new Object();
        f2881d = new n.h<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(String str, Context context, e eVar, int i5) {
        int i6;
        n.f<String, Typeface> fVar = f2878a;
        Typeface typefaceA = fVar.a(str);
        if (typefaceA != null) {
            return new a(typefaceA);
        }
        try {
            k kVarA = d.a(context, eVar);
            int i7 = 1;
            l[] lVarArr = kVarA.f2885b;
            int i8 = kVarA.f2884a;
            if (i8 != 0) {
                i6 = i8 != 1 ? -3 : -2;
            } else if (lVarArr == null || lVarArr.length == 0) {
                i6 = i7;
            } else {
                i7 = 0;
                for (l lVar : lVarArr) {
                    int i9 = lVar.f2890e;
                    if (i9 != 0) {
                        if (i9 >= 0) {
                            i6 = i9;
                        }
                    }
                }
                i6 = i7;
            }
            if (i6 != 0) {
                return new a(i6);
            }
            Typeface typefaceB = z.d.f6176a.b(context, lVarArr, i5);
            if (typefaceB == null) {
                return new a(-3);
            }
            fVar.b(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }
}
