package com.kvenjoy.kdraw.virtual;

import com.kvenjoy.kdraw.virtual.model.PlaneFormatter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o2.d;
import o2.h;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodePreprocessorUtils {
    public static final String EMPTY = "";
    private static DecimalFormat decimalFormatter;
    private static Pattern decimalPattern;
    public static final Pattern COMMENT = Pattern.compile("\\([^\\(]*\\)|\\s*;.*|%$");
    private static final Pattern COMMENTPARSE = Pattern.compile("(?<=\\()[^\\(\\)]*|(?<=\\;).*|%");
    private static final Pattern GCODE_PATTERN = Pattern.compile("[Gg]0*(\\d+)");
    private static int decimalLength = -1;
    private static final Pattern mPattern = Pattern.compile("[Mm]0*(\\d+)");

    private static float calculateSweep(float f, float f5, boolean z5) {
        if (f == f5) {
            return 6.2831855f;
        }
        if (f5 == 0.0f) {
            f5 = 6.2831855f;
        }
        return (z5 || f5 >= f) ? (!z5 || f5 <= f) ? Math.abs(f5 - f) : (6.2831855f - f5) + f : (6.2831855f - f) + f5;
    }

    public static List<String> convertArcsToLines(k kVar, k kVar2) {
        return new ArrayList();
    }

    private static k convertRToCenter(k kVar, k kVar2, float f, boolean z5, boolean z6, PlaneFormatter planeFormatter) {
        k kVar3 = new k();
        float fAxis0 = planeFormatter.axis0(kVar2) - planeFormatter.axis0(kVar);
        float fAxis1 = planeFormatter.axis1(kVar2) - planeFormatter.axis1(kVar);
        float f5 = (((4.0f * f) * f) - (fAxis0 * fAxis0)) - (fAxis1 * fAxis1);
        if (f5 < 0.0f) {
            System.out.println("Error computing arc radius.");
        }
        float fHypot = (float) ((-Math.sqrt(f5)) / Math.hypot(fAxis0, fAxis1));
        if (!z6) {
            fHypot = -fHypot;
        }
        if (f < 0.0f) {
            fHypot = -fHypot;
        }
        float f6 = (fAxis0 - (fAxis1 * fHypot)) * 0.5f;
        float f7 = ((fAxis0 * fHypot) + fAxis1) * 0.5f;
        if (z5) {
            planeFormatter.setAxis0(kVar3, f6);
            planeFormatter.setAxis1(kVar3, f7);
        } else {
            planeFormatter.setAxis0(kVar3, planeFormatter.axis0(kVar) + f6);
            planeFormatter.setAxis1(kVar3, planeFormatter.axis1(kVar) + f7);
        }
        return kVar3;
    }

    public static String generateG1FromPoints(k kVar, k kVar2, boolean z5, DecimalFormat decimalFormat) {
        double d5;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#.####");
        }
        StringBuilder sb = new StringBuilder("G1");
        if (z5) {
            if (!Double.isNaN(kVar2.f4116x)) {
                sb.append("X");
                sb.append(decimalFormat.format(kVar2.f4116x));
            }
            if (!Double.isNaN(kVar2.f4117y)) {
                sb.append("Y");
                sb.append(decimalFormat.format(kVar2.f4117y));
            }
            if (!Double.isNaN(kVar2.f4118z)) {
                sb.append("Z");
                d5 = kVar2.f4118z;
                sb.append(decimalFormat.format(d5));
            }
        } else {
            if (!Double.isNaN(kVar2.f4116x)) {
                sb.append("X");
                sb.append(decimalFormat.format(kVar2.f4116x - kVar.f4116x));
            }
            if (!Double.isNaN(kVar2.f4117y)) {
                sb.append("Y");
                sb.append(decimalFormat.format(kVar2.f4117y - kVar.f4116x));
            }
            if (!Double.isNaN(kVar2.f4118z)) {
                sb.append("Z");
                d5 = kVar2.f4118z - kVar.f4116x;
                sb.append(decimalFormat.format(d5));
            }
        }
        return sb.toString();
    }

    private static List<k> generatePointsAlongArcBDring(k kVar, k kVar2, k kVar3, boolean z5, float f, float f5, float f6, int i5, PlaneFormatter planeFormatter) {
        k kVar4 = new k(kVar.f4116x, kVar.f4117y, kVar.f4118z);
        ArrayList arrayList = new ArrayList();
        float fSqrt = f == 0.0f ? (float) Math.sqrt(Math.pow(planeFormatter.axis1(kVar) - planeFormatter.axis1(kVar3), 2.0d) + Math.pow(planeFormatter.axis0(kVar) - planeFormatter.axis1(kVar3), 2.0d)) : f;
        float f7 = i5;
        float fLinear = (planeFormatter.linear(kVar2) - planeFormatter.linear(kVar)) / f7;
        for (int i6 = 0; i6 < i5; i6++) {
            float f8 = (i6 * f6) / f7;
            float f9 = z5 ? f5 - f8 : f8 + f5;
            if (f9 >= 6.283185307179586d) {
                f9 -= 6.2831855f;
            }
            h hVar = d.f4101a;
            float[] fArr = d.a.f4102a;
            planeFormatter.setAxis0(kVar4, planeFormatter.axis0(kVar3) + (fArr[((int) ((1.5707964f + f9) * 2607.5945f)) & 16383] * fSqrt));
            planeFormatter.setAxis1(kVar4, planeFormatter.axis1(kVar3) + (fArr[((int) (f9 * 2607.5945f)) & 16383] * fSqrt));
            planeFormatter.setLinear(kVar4, planeFormatter.linear(kVar4) + fLinear);
            arrayList.add(new k(kVar4));
        }
        arrayList.add(new k(kVar2));
        return arrayList;
    }

    public static List<k> generatePointsAlongArcBDring(k kVar, k kVar2, k kVar3, boolean z5, float f, float f5, float f6, PlaneFormatter planeFormatter) {
        float fSqrt = f == 0.0f ? (float) Math.sqrt(Math.pow(planeFormatter.axis1(kVar2) - planeFormatter.axis1(kVar3), 2.0d) + Math.pow(planeFormatter.axis0(kVar) - planeFormatter.axis0(kVar3), 2.0d)) : f;
        float angle = getAngle(kVar3, kVar, planeFormatter);
        float fCalculateSweep = calculateSweep(angle, getAngle(kVar3, kVar2, planeFormatter), z5);
        float f7 = fCalculateSweep * fSqrt;
        if (f5 > 0.0f && f7 < f5) {
            return null;
        }
        return generatePointsAlongArcBDring(kVar, kVar2, kVar3, z5, fSqrt, angle, fCalculateSweep, ((f6 > 0.0f || f5 <= 0.0f) ? f6 : f7 / f5) > 0.0f ? (int) Math.ceil(f7 / r10) : 20, planeFormatter);
    }

    private static float getAngle(k kVar, k kVar2, PlaneFormatter planeFormatter) {
        float fAxis0 = planeFormatter.axis0(kVar2) - planeFormatter.axis0(kVar);
        float fAxis1 = planeFormatter.axis1(kVar2) - planeFormatter.axis1(kVar);
        if (fAxis0 == 0.0f) {
            return fAxis1 > 0.0f ? 1.5707964f : 4.712389f;
        }
        if (fAxis0 > 0.0f && fAxis1 >= 0.0f) {
            return (float) Math.atan(fAxis1 / fAxis0);
        }
        if (fAxis0 < 0.0f && fAxis1 >= 0.0f) {
            return 3.1415927f - Math.abs((float) Math.atan(fAxis1 / fAxis0));
        }
        if (fAxis0 < 0.0f && fAxis1 < 0.0f) {
            return Math.abs((float) Math.atan(fAxis1 / fAxis0)) + 3.1415927f;
        }
        if (fAxis0 <= 0.0f || fAxis1 >= 0.0f) {
            return 0.0f;
        }
        return 6.2831855f - Math.abs((float) Math.atan(fAxis1 / fAxis0));
    }

    public static String overrideSpeed(String str, double d5) {
        Matcher matcher = Pattern.compile("F([0-9.]+)", 2).matcher(str);
        if (!matcher.find()) {
            return str;
        }
        return matcher.replaceAll("F" + Double.valueOf((Double.valueOf(Double.parseDouble(matcher.group(1))).doubleValue() * d5) / 100.0d));
    }

    public static List<String> parseCodes(List<String> list, char c6) {
        ArrayList arrayList = new ArrayList();
        char upperCase = Character.toUpperCase(c6);
        for (String str : list) {
            if (str.length() > 0 && Character.toUpperCase(str.charAt(0)) == upperCase) {
                arrayList.add(str.substring(1));
            }
        }
        return arrayList;
    }

    public static String parseComment(String str) {
        Matcher matcher = COMMENTPARSE.matcher(str);
        return matcher.find() ? matcher.group(0) : EMPTY;
    }

    public static float parseCoord(List<String> list, char c6) {
        char upperCase = Character.toUpperCase(c6);
        Iterator<String> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.length() > 1 && Character.toUpperCase(next.charAt(0)) == upperCase) {
                try {
                    return Float.parseFloat(next.substring(1));
                } catch (NumberFormatException unused) {
                    return Float.NaN;
                }
            }
        }
    }

    public static List<Integer> parseGCodes(String str) {
        Matcher matcher = GCODE_PATTERN.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(matcher.group(1))));
        }
        return arrayList;
    }

    public static List<Integer> parseMCodes(String str) {
        Matcher matcher = GCODE_PATTERN.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(matcher.group(1))));
        }
        return arrayList;
    }

    public static String removeComment(String str) {
        return COMMENT.matcher(str).replaceAll(EMPTY);
    }

    public static List<String> splitCommand(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z5 = false;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (z5 && !Character.isDigit(cCharAt) && cCharAt != '.') {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
                if (Character.isLetter(cCharAt)) {
                    sb.append(cCharAt);
                }
                z5 = false;
            } else if (Character.isDigit(cCharAt) || cCharAt == '.' || cCharAt == '-') {
                sb.append(cCharAt);
                z5 = true;
            } else if (Character.isLetter(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static String truncateDecimals(int i5, String str) {
        if (i5 != decimalLength) {
            updateDecimalFormatter(i5);
        }
        Matcher matcher = decimalPattern.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, decimalFormatter.format(Double.valueOf(Double.parseDouble(matcher.group()))));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static k updateCenterWithCommand(List<String> list, k kVar, k kVar2, boolean z5, boolean z6, PlaneFormatter planeFormatter) {
        float coord = parseCoord(list, 'I');
        float coord2 = parseCoord(list, 'J');
        float coord3 = parseCoord(list, 'K');
        return (Double.isNaN((double) coord) && Double.isNaN((double) coord2) && Double.isNaN((double) coord3)) ? convertRToCenter(kVar, kVar2, parseCoord(list, 'R'), z5, z6, planeFormatter) : updatePointWithCommand(kVar, coord, coord2, coord3, z5);
    }

    private static void updateDecimalFormatter(int i5) {
        StringBuilder sb = new StringBuilder("#");
        if (i5 != 0) {
            sb.append(".");
        }
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append('#');
        }
        decimalFormatter = new DecimalFormat(sb.toString(), DecimalFormatSymbols.getInstance());
        StringBuilder sb2 = new StringBuilder("\\d+\\.\\d");
        for (int i7 = 0; i7 < i5; i7++) {
            sb2.append("\\d");
        }
        sb2.append('+');
        decimalPattern = Pattern.compile(sb2.toString());
        decimalLength = i5;
    }

    public static k updatePointWithCommand(String str, k kVar, boolean z5) {
        return updatePointWithCommand(splitCommand(str), kVar, z5);
    }

    public static k updatePointWithCommand(List<String> list, k kVar, boolean z5) {
        return updatePointWithCommand(kVar, parseCoord(list, 'X'), parseCoord(list, 'Y'), parseCoord(list, 'Z'), z5);
    }

    public static k updatePointWithCommand(k kVar, float f, float f5, float f6, boolean z5) {
        k kVar2 = new k(kVar.f4116x, kVar.f4117y, kVar.f4118z);
        boolean zIsNaN = Double.isNaN(f);
        if (z5) {
            if (!zIsNaN) {
                kVar2.f4116x = f;
            }
            if (!Double.isNaN(f5)) {
                kVar2.f4117y = f5;
            }
            if (!Double.isNaN(f6)) {
                kVar2.f4118z = f6;
            }
        } else {
            if (!zIsNaN) {
                kVar2.f4116x += f;
            }
            if (!Double.isNaN(f5)) {
                kVar2.f4117y += f5;
            }
            if (!Double.isNaN(f6)) {
                kVar2.f4118z += f6;
            }
        }
        return kVar2;
    }
}
