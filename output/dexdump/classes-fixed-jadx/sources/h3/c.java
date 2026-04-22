package h3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f3372a;

    public static b a() {
        if (f3372a == null) {
            synchronized (c.class) {
                if (f3372a == null) {
                    URL resource = c.class.getResource("/mozilla/public-suffix-list.txt");
                    if (resource != null) {
                        try {
                            InputStream inputStreamOpenStream = resource.openStream();
                            try {
                                b bVarB = b(inputStreamOpenStream);
                                inputStreamOpenStream.close();
                                f3372a = bVarB;
                            } catch (Throwable th) {
                                inputStreamOpenStream.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                            c.class.toString();
                        }
                    } else {
                        f3372a = new b(Arrays.asList("com"), null);
                    }
                }
            }
        }
        return f3372a;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b b(InputStream inputStream) throws IOException {
        String string;
        boolean zStartsWith;
        char c6;
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, t2.c.f4952a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        StringBuilder sb = new StringBuilder(256);
        boolean z5 = true;
        while (z5) {
            z5 = false;
            sb.setLength(0);
            boolean z6 = false;
            do {
                int i5 = bufferedReader.read();
                if (i5 == -1 || (c6 = (char) i5) == '\n') {
                    if (i5 != -1) {
                        z5 = true;
                    }
                    string = sb.toString();
                    if (!string.isEmpty() && !string.startsWith("//")) {
                        if (string.startsWith(".")) {
                            string = string.substring(1);
                        }
                        zStartsWith = string.startsWith("!");
                        if (zStartsWith) {
                            string = string.substring(1);
                        }
                        if (zStartsWith) {
                            arrayList.add(string);
                        } else {
                            arrayList2.add(string);
                        }
                    }
                } else {
                    if (Character.isWhitespace(c6)) {
                        z6 = true;
                    }
                    if (!z6) {
                        sb.append(c6);
                    }
                }
            } while (sb.length() <= 256);
            string = sb.toString();
            if (!string.isEmpty()) {
                if (string.startsWith(".")) {
                }
                zStartsWith = string.startsWith("!");
                if (zStartsWith) {
                }
                if (zStartsWith) {
                }
            }
        }
        return new b(Collections.unmodifiableList(arrayList), Collections.unmodifiableList(arrayList2));
    }
}
