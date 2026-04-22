package b2;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class c implements b2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1903a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f1904c;

    public enum a extends c {
        public a() {
            super("IDENTITY", 0);
        }

        @Override // b2.d
        public final String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a();
        f1903a = aVar;
        f1904c = new c[]{aVar, new c() { // from class: b2.c.b
            @Override // b2.d
            public final String a(Field field) {
                return c.c(field.getName());
            }
        }, new c() { // from class: b2.c.c
            @Override // b2.d
            public final String a(Field field) {
                return c.c(c.b(field.getName(), " "));
            }
        }, new c() { // from class: b2.c.d
            @Override // b2.d
            public final String a(Field field) {
                return c.b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        }, new c() { // from class: b2.c.e
            @Override // b2.d
            public final String a(Field field) {
                return c.b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        }, new c() { // from class: b2.c.f
            @Override // b2.d
            public final String a(Field field) {
                return c.b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    public c() {
        throw null;
    }

    public c(String str, int i5) {
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length() - 1;
        int i5 = 0;
        while (!Character.isLetter(str.charAt(i5)) && i5 < length) {
            i5++;
        }
        char cCharAt = str.charAt(i5);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i5 == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i5) + upperCase + str.substring(i5 + 1);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1904c.clone();
    }
}
