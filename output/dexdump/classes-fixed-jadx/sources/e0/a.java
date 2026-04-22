package e0;

import android.text.SpannableStringBuilder;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import e0.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f3013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f3014e;
    public static final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3015g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f3018c;

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    public static class C0036a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f3019e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f3020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f3023d;

        static {
            for (int i5 = 0; i5 < 1792; i5++) {
                f3019e[i5] = Character.getDirectionality(i5);
            }
        }

        public C0036a(CharSequence charSequence) {
            this.f3020a = charSequence;
            this.f3021b = charSequence.length();
        }

        public final byte a() {
            int i5 = this.f3022c - 1;
            CharSequence charSequence = this.f3020a;
            char cCharAt = charSequence.charAt(i5);
            this.f3023d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f3022c);
                this.f3022c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f3022c--;
            char c6 = this.f3023d;
            return c6 < 1792 ? f3019e[c6] : Character.getDirectionality(c6);
        }
    }

    static {
        d.C0037d c0037d = d.f3030c;
        f3013d = Character.toString((char) 8206);
        f3014e = Character.toString((char) 8207);
        f = new a(false, 2, c0037d);
        f3015g = new a(true, 2, c0037d);
    }

    public a(boolean z5, int i5, d.C0037d c0037d) {
        this.f3016a = z5;
        this.f3017b = i5;
        this.f3018c = c0037d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r0.f3022c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0084, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (r1 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008c, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(CharSequence charSequence) {
        byte directionality;
        C0036a c0036a = new C0036a(charSequence);
        c0036a.f3022c = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = c0036a.f3022c;
            if (i8 < c0036a.f3021b && i5 == 0) {
                CharSequence charSequence2 = c0036a.f3020a;
                char cCharAt = charSequence2.charAt(i8);
                c0036a.f3023d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, c0036a.f3022c);
                    c0036a.f3022c = Character.charCount(iCodePointAt) + c0036a.f3022c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0036a.f3022c++;
                    char c6 = c0036a.f3023d;
                    directionality = c6 < 1792 ? C0036a.f3019e[c6] : Character.getDirectionality(c6);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i7 == 0) {
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i7++;
                                i6 = -1;
                                continue;
                            case 16:
                            case 17:
                                i7++;
                                i6 = 1;
                                continue;
                            case 18:
                                i7--;
                                i6 = 0;
                                continue;
                        }
                    }
                } else if (i7 == 0) {
                }
                i5 = i7;
            }
        }
        return -1;
    }

    public static int b(CharSequence charSequence) {
        C0036a c0036a = new C0036a(charSequence);
        c0036a.f3022c = c0036a.f3021b;
        int i5 = 0;
        int i6 = 0;
        while (c0036a.f3022c > 0) {
            byte bA = c0036a.a();
            if (bA == 0) {
                if (i5 == 0) {
                    return -1;
                }
                if (i6 == 0) {
                    i6 = i5;
                }
            } else if (bA == 1 || bA == 2) {
                if (i5 == 0) {
                    return 1;
                }
                if (i6 == 0) {
                    i6 = i5;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i6 == i5) {
                            return -1;
                        }
                        i5--;
                        break;
                    case 16:
                    case 17:
                        if (i6 == i5) {
                            return 1;
                        }
                        i5--;
                        break;
                    case 18:
                        i5++;
                        break;
                    default:
                        if (i6 == 0) {
                            i6 = i5;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, c cVar) {
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((d.c) cVar).b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z5 = (this.f3017b & 2) != 0;
        String str = f3014e;
        String str2 = f3013d;
        boolean z6 = this.f3016a;
        if (z5) {
            boolean zB2 = (zB ? d.f3029b : d.f3028a).b(charSequence, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((z6 || !(zB2 || a(charSequence) == 1)) ? (!z6 || (zB2 && a(charSequence) != -1)) ? GcodePreprocessorUtils.EMPTY : str : str2));
        }
        if (zB != z6) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? d.f3029b : d.f3028a).b(charSequence, charSequence.length());
        if (!z6 && (zB3 || b(charSequence) == 1)) {
            str = str2;
        } else if (!z6 || (zB3 && b(charSequence) != -1)) {
            str = GcodePreprocessorUtils.EMPTY;
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
