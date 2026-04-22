package w0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<Double> f5690a = c("gcs_tolerances.txt");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList<Double> f5691b = c("pcs_tolerances.txt");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f5692c = b("gcs_id_to_tolerance.txt");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f5693d = b("pcs_id_to_tolerance.txt");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f5694e;
    public static final HashMap<Integer, Integer> f;

    static {
        try {
            f5694e = new HashMap<>(100);
            f = new HashMap<>(100);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(q4.class.getResourceAsStream("new_to_old_wkid.txt")));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strTrim = line.trim();
                if (strTrim.length() != 0) {
                    int iIndexOf = strTrim.indexOf(9, 0);
                    int i5 = Integer.parseInt(strTrim.substring(0, iIndexOf));
                    int i6 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
                    f5694e.put(Integer.valueOf(i6), Integer.valueOf(i5));
                    f.put(Integer.valueOf(i5), Integer.valueOf(i6));
                }
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(q4.class.getResourceAsStream("intermediate_to_old_wkid.txt")));
            while (true) {
                String line2 = bufferedReader2.readLine();
                if (line2 == null) {
                    return;
                }
                String strTrim2 = line2.trim();
                if (strTrim2.length() != 0) {
                    int iIndexOf2 = strTrim2.indexOf(9, 0);
                    int i7 = Integer.parseInt(strTrim2.substring(0, iIndexOf2));
                    int i8 = Integer.parseInt(strTrim2.substring(iIndexOf2 + 1, strTrim2.length()));
                    f.put(Integer.valueOf(i7), Integer.valueOf(i8));
                    HashMap<Integer, Integer> map = f5694e;
                    map.put(Integer.valueOf(i7), map.get(Integer.valueOf(i8)));
                }
            }
        } catch (IOException unused) {
        }
    }

    public static double a(int i5) {
        ArrayList<Double> arrayList;
        HashMap<Integer, Integer> map = f5692c;
        if (map.containsKey(Integer.valueOf(i5))) {
            arrayList = f5690a;
        } else {
            map = f5693d;
            if (!map.containsKey(Integer.valueOf(i5))) {
                return 1.0E38d;
            }
            arrayList = f5691b;
        }
        return arrayList.get(map.get(Integer.valueOf(i5)).intValue()).doubleValue();
    }

    public static HashMap<Integer, Integer> b(String str) {
        try {
            HashMap<Integer, Integer> map = new HashMap<>(600);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(q4.class.getResourceAsStream(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return map;
                }
                int iIndexOf = line.indexOf(9, 0);
                map.put(Integer.valueOf(Integer.parseInt(line.substring(0, iIndexOf))), Integer.valueOf(Integer.parseInt(line.substring(iIndexOf + 1, line.length()))));
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static ArrayList<Double> c(String str) {
        try {
            ArrayList<Double> arrayList = new ArrayList<>();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(q4.class.getResourceAsStream(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return arrayList;
                }
                int iIndexOf = line.indexOf(9, 0);
                if (Integer.parseInt(line.substring(0, iIndexOf)) != arrayList.size()) {
                    throw new IllegalArgumentException("Wkid.readTolerances");
                }
                arrayList.add(Double.valueOf(Double.parseDouble(line.substring(iIndexOf + 1, line.length()))));
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
