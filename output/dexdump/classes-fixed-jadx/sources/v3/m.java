package v3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import t2.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t2.g f5353a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5356e = a(-1);

    public m(t2.g gVar) {
        this.f5353a = gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5355d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        String str = this.f5355d;
        if (str == null) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.f5356e = a(this.f5356e);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Removing tokens is not supported.");
    }

    public final int a(int i5) {
        String str;
        t2.g gVar = this.f5353a;
        if (i5 >= 0) {
            c.a.X(i5, "Search position");
            int length = this.f5354c.length();
            boolean z5 = false;
            while (!z5 && i5 < length) {
                char cCharAt = this.f5354c.charAt(i5);
                if (cCharAt == ',') {
                    z5 = true;
                } else {
                    if (!(cCharAt == '\t' || Character.isSpaceChar(cCharAt))) {
                        if (c(cCharAt)) {
                            throw new z("Tokens without separator (pos " + i5 + "): " + this.f5354c);
                        }
                        throw new z("Invalid character after token (pos " + i5 + "): " + this.f5354c);
                    }
                    i5++;
                }
            }
        } else {
            if (!gVar.hasNext()) {
                return -1;
            }
            this.f5354c = gVar.b().getValue();
            i5 = 0;
        }
        c.a.X(i5, "Search position");
        boolean z6 = false;
        while (!z6 && (str = this.f5354c) != null) {
            int length2 = str.length();
            while (!z6 && i5 < length2) {
                char cCharAt2 = this.f5354c.charAt(i5);
                if (!(cCharAt2 == ',')) {
                    if (!(cCharAt2 == '\t' || Character.isSpaceChar(cCharAt2))) {
                        if (!c(this.f5354c.charAt(i5))) {
                            throw new z("Invalid character before token (pos " + i5 + "): " + this.f5354c);
                        }
                        z6 = true;
                    }
                }
                i5++;
            }
            if (!z6) {
                if (gVar.hasNext()) {
                    this.f5354c = gVar.b().getValue();
                    i5 = 0;
                } else {
                    this.f5354c = null;
                }
            }
        }
        if (!z6) {
            i5 = -1;
        }
        if (i5 < 0) {
            this.f5355d = null;
            return -1;
        }
        c.a.X(i5, "Search position");
        int length3 = this.f5354c.length();
        int i6 = i5;
        do {
            i6++;
            if (i6 >= length3) {
                break;
            }
        } while (c(this.f5354c.charAt(i6)));
        this.f5355d = this.f5354c.substring(i5, i6);
        return i6;
    }

    public static boolean c(char c6) {
        boolean z5;
        if (Character.isLetterOrDigit(c6)) {
            return true;
        }
        if (Character.isISOControl(c6)) {
            return false;
        }
        if (" ,;=()<>@:\\\"/[]?{}\t".indexOf(c6) >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return true;
        }
        return false;
    }
}
