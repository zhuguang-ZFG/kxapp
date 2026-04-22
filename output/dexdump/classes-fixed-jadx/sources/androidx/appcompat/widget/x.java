package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f943b;

    public x(int i5) {
        if (i5 != 2) {
            this.f942a = new StringBuilder();
            w0.e eVar = new w0.e(0);
            this.f943b = eVar;
            eVar.m(0);
            ((w0.e) this.f943b).m(1);
        }
    }

    public final void a(String str) {
        i(64);
        e(str);
        ((StringBuilder) this.f942a).append(":");
    }

    public final void e(String str) {
        StringBuilder sb;
        String str2;
        int length = str.length();
        ((StringBuilder) this.f942a).append('\"');
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '\f') {
                if (i5 > 0) {
                    ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                    i5 = 0;
                }
                sb = (StringBuilder) this.f942a;
                str2 = "\\f";
            } else if (cCharAt == '\r') {
                if (i5 > 0) {
                    ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                    i5 = 0;
                }
                sb = (StringBuilder) this.f942a;
                str2 = "\\r";
            } else if (cCharAt != '\"') {
                if (cCharAt == '/') {
                    if (i7 > 0 && str.charAt(i7 - 1) == '<') {
                        if (i5 > 0) {
                            ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                            i5 = 0;
                        }
                        sb = (StringBuilder) this.f942a;
                        str2 = "\\/";
                    }
                    i5++;
                    continue;
                } else if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            if (i5 > 0) {
                                ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                                i5 = 0;
                            }
                            sb = (StringBuilder) this.f942a;
                            str2 = "\\b";
                            break;
                        case '\t':
                            if (i5 > 0) {
                                ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                                i5 = 0;
                            }
                            sb = (StringBuilder) this.f942a;
                            str2 = "\\t";
                            break;
                        case '\n':
                            if (i5 > 0) {
                                ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                                i5 = 0;
                            }
                            sb = (StringBuilder) this.f942a;
                            str2 = "\\n";
                            break;
                        default:
                            i5++;
                            continue;
                    }
                } else {
                    if (i5 > 0) {
                        ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                        i5 = 0;
                    }
                    sb = (StringBuilder) this.f942a;
                    str2 = "\\\\";
                }
            } else {
                if (i5 > 0) {
                    ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
                    i5 = 0;
                }
                sb = (StringBuilder) this.f942a;
                str2 = "\\\"";
            }
            sb.append(str2);
            i6 = i7 + 1;
        }
        if (i5 > 0) {
            ((StringBuilder) this.f942a).append((CharSequence) str, i6, i5 + i6);
        }
        ((StringBuilder) this.f942a).append('\"');
    }

    public final void f() {
        i(8);
        ((StringBuilder) this.f942a).append(']');
    }

    public final void g() {
        i(4);
        ((StringBuilder) this.f942a).append('}');
    }

    public final TextClassifier h() {
        Object obj = this.f943b;
        if (((TextClassifier) obj) != null) {
            return (TextClassifier) obj;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((TextView) this.f942a).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public final void j() {
        i(1);
        ((StringBuilder) this.f942a).append('{');
        ((w0.e) this.f943b).m(2);
    }

    public final void b(String str, double d5) {
        i(64);
        e(str);
        ((StringBuilder) this.f942a).append(":");
        if (Double.isNaN(d5)) {
            ((StringBuilder) this.f942a).append("null");
        } else {
            c.a.h(d5, 17, (StringBuilder) this.f942a);
        }
    }

    public final void c(String str) {
        i(64);
        e(str);
        ((StringBuilder) this.f942a).append(":");
        ((StringBuilder) this.f942a).append("null");
    }

    public final void d(double d5) {
        i(32);
        if (Double.isNaN(d5)) {
            ((StringBuilder) this.f942a).append("null");
        } else {
            c.a.h(d5, 17, (StringBuilder) this.f942a);
        }
    }

    public final void i(int i5) {
        switch (((w0.e) this.f943b).n()) {
            case 0:
                if (i5 != 0) {
                    throw new w0.r("invalid call");
                }
                return;
            case 1:
                if ((i5 & 3) == 0) {
                    throw new w0.r("invalid call");
                }
                ((w0.e) this.f943b).q();
                return;
            case 2:
                if (i5 != 4 && i5 != 64 && i5 != 16) {
                    throw new w0.r("invalid call");
                }
                ((w0.e) this.f943b).q();
                if (i5 == 64) {
                    ((w0.e) this.f943b).m(4);
                    return;
                } else {
                    if (i5 == 16) {
                        ((w0.e) this.f943b).m(4);
                        ((w0.e) this.f943b).m(6);
                        return;
                    }
                    return;
                }
            case 3:
                int i6 = i5 & 35;
                if (i6 == 0 && i5 != 8) {
                    throw new w0.r("invalid call");
                }
                ((w0.e) this.f943b).q();
                if (i6 != 0) {
                    ((w0.e) this.f943b).m(5);
                    return;
                }
                return;
            case 4:
                if (i5 == 64) {
                    ((StringBuilder) this.f942a).append(',');
                    return;
                }
                if (i5 == 16) {
                    ((StringBuilder) this.f942a).append(',');
                    ((w0.e) this.f943b).m(6);
                    return;
                } else {
                    if (i5 != 4) {
                        throw new w0.r("invalid call");
                    }
                    ((w0.e) this.f943b).q();
                    return;
                }
            case 5:
                if ((i5 & 35) != 0) {
                    ((StringBuilder) this.f942a).append(',');
                    return;
                } else {
                    if (i5 != 8) {
                        throw new w0.r("invalid call");
                    }
                    ((w0.e) this.f943b).q();
                    return;
                }
            case 6:
                if ((i5 & 35) == 0) {
                    throw new w0.r("invalid call");
                }
                ((w0.e) this.f943b).q();
                ((StringBuilder) this.f942a).append(':');
                return;
            default:
                throw new w0.r("internal error");
        }
    }

    public x(TextView textView) {
        textView.getClass();
        this.f942a = textView;
    }
}
