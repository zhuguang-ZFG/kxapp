package z;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import d0.j;
import d0.n;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y.c;
import y.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"NewApi"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f6176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n.f<String, Typeface> f6177b;

    public static class a extends c.a {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final g.a f6178j0;

        public a(g.a aVar) {
            this.f6178j0 = aVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, c.a aVar, Resources resources, int i5, int i6, g.a aVar2, boolean z5) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        if (aVar instanceof c.d) {
            c.d dVar = (c.d) aVar;
            String str = dVar.f6047d;
            typefaceA = null;
            boolean z6 = false;
            if (str == null || str.isEmpty()) {
                typefaceCreate = null;
                if (typefaceCreate == null) {
                    if (aVar2 != null) {
                        aVar2.b(typefaceCreate);
                    }
                    return typefaceCreate;
                }
                if (!z5 ? aVar2 == null : dVar.f6046c == 0) {
                    z6 = true;
                }
                int i7 = z5 ? dVar.f6045b : -1;
                Handler handler = new Handler(Looper.getMainLooper());
                a aVar3 = new a(aVar2);
                d0.e eVar = dVar.f6044a;
                d0.c cVar = new d0.c(aVar3, handler);
                if (z6) {
                    n.f<String, Typeface> fVar = d0.j.f2878a;
                    String str2 = eVar.f2867e + "-" + i6;
                    Typeface typefaceA2 = d0.j.f2878a.a(str2);
                    if (typefaceA2 != null) {
                        handler.post(new d0.a(aVar3, typefaceA2));
                        typefaceA = typefaceA2;
                    } else if (i7 == -1) {
                        j.a aVarA = d0.j.a(str2, context, eVar, i6);
                        cVar.a(aVarA);
                        typefaceA = aVarA.f2882a;
                    } else {
                        try {
                            try {
                                try {
                                    j.a aVar4 = (j.a) d0.j.f2879b.submit(new d0.f(str2, context, eVar, i6)).get(i7, TimeUnit.MILLISECONDS);
                                    cVar.a(aVar4);
                                    typefaceA = aVar4.f2882a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e5) {
                                throw e5;
                            } catch (ExecutionException e6) {
                                throw new RuntimeException(e6);
                            }
                        } catch (InterruptedException unused2) {
                            cVar.f2861b.post(new d0.b(cVar.f2860a, -3));
                        }
                    }
                } else {
                    n.f<String, Typeface> fVar2 = d0.j.f2878a;
                    String str3 = eVar.f2867e + "-" + i6;
                    Typeface typefaceA3 = d0.j.f2878a.a(str3);
                    if (typefaceA3 != null) {
                        handler.post(new d0.a(aVar3, typefaceA3));
                        typefaceA = typefaceA3;
                    } else {
                        d0.g gVar = new d0.g(cVar);
                        synchronized (d0.j.f2880c) {
                            n.h<String, ArrayList<f0.a<j.a>>> hVar = d0.j.f2881d;
                            ArrayList<f0.a<j.a>> orDefault = hVar.getOrDefault(str3, null);
                            if (orDefault != null) {
                                orDefault.add(gVar);
                            } else {
                                ArrayList<f0.a<j.a>> arrayList = new ArrayList<>();
                                arrayList.add(gVar);
                                hVar.put(str3, arrayList);
                                d0.j.f2879b.execute(new n(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new d0.h(str3, context, eVar, i6), new d0.i(str3)));
                            }
                        }
                    }
                }
            } else {
                typefaceCreate = Typeface.create(str, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                }
                if (typefaceCreate == null) {
                }
            }
        } else {
            typefaceA = f6176a.a(context, (c.b) aVar, resources, i6);
            if (aVar2 != null) {
                if (typefaceA != null) {
                    aVar2.b(typefaceA);
                } else {
                    aVar2.a(-3);
                }
            }
        }
        if (typefaceA != null) {
            f6177b.b(b(resources, i5, i6), typefaceA);
        }
        return typefaceA;
    }

    public static String b(Resources resources, int i5, int i6) {
        return resources.getResourcePackageName(i5) + "-" + i5 + "-" + i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    static {
        k eVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            eVar = new i();
        } else if (i5 >= 28) {
            eVar = new h();
        } else if (i5 >= 26) {
            eVar = new g();
        } else if (i5 < 24) {
            eVar = new e();
        } else {
            Method method = f.f6186c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                eVar = new f();
            }
        }
        f6176a = eVar;
        f6177b = new n.f<>(16);
    }
}
