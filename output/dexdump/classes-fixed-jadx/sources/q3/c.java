package q3;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class c implements i3.c, i3.a, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4505a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f4506c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4508e;
    public Date f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Date f4512j;

    public c(String str, String str2) {
        this.f4505a = str;
        this.f4507d = str2;
    }

    @Override // i3.c
    public final boolean a() {
        return this.f4510h;
    }

    @Override // i3.a
    public final boolean b(String str) {
        return this.f4506c.containsKey(str);
    }

    @Override // i3.c
    public final int c() {
        return this.f4511i;
    }

    public Object clone() {
        c cVar = (c) super.clone();
        cVar.f4506c = new HashMap(this.f4506c);
        return cVar;
    }

    @Override // i3.c
    public boolean d(Date date) {
        Date date2 = this.f;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    @Override // i3.c
    public final String e() {
        return this.f4509g;
    }

    @Override // i3.c
    public final String f() {
        return this.f4508e;
    }

    @Override // i3.c
    public final String getName() {
        return this.f4505a;
    }

    @Override // i3.c
    public int[] getPorts() {
        return null;
    }

    @Override // i3.c
    public final String getValue() {
        return this.f4507d;
    }

    @Override // i3.a
    public final String j() {
        return (String) this.f4506c.get("port");
    }

    public final void k(String str) {
        this.f4508e = str != null ? str.toLowerCase(Locale.ROOT) : null;
    }

    public final String toString() {
        return "[version: " + Integer.toString(this.f4511i) + "][name: " + this.f4505a + "][value: " + this.f4507d + "][domain: " + this.f4508e + "][path: " + this.f4509g + "][expiry: " + this.f + "]";
    }
}
