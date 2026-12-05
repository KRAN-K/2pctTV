package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class t76 {
    public static int a(int i, int i2, String str, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static boolean b(String str, String str2) {
        if (!xv1.a(str, str2)) {
            if (k24.m(str, str2, false) && str.charAt((str.length() - str2.length()) - 1) == '.') {
                byte[] bArr = kw4.a;
                if (!kw4.f.d(str)) {
                }
            }
            return false;
        }
        return true;
    }

    public static int c(long j, List list) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = (i + size) >>> 1;
            if (((Number) list.get(i2)).longValue() < j) {
                i = i2 + 1;
            } else {
                size = i2;
            }
        }
        return i;
    }

    public static z24 d(List list, ArrayList arrayList, long j, long j2) {
        xv1.f(list, "reference");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (Math.abs(((Number) obj).longValue() - j) <= 300000) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (Math.abs(((Number) obj2).longValue() - j) <= j2 + 300000) {
                arrayList3.add(obj2);
            }
        }
        List listN0 = ic0.n0(arrayList3);
        if (arrayList2.size() < 20 || listN0.size() < 20) {
            arrayList2.size();
            listN0.size();
            long j3 = j / ((long) 1000);
            return null;
        }
        HashMap map = new HashMap(arrayList2.size() * 8);
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            long jLongValue = ((Number) obj3).longValue();
            for (int iC = c(jLongValue - j2, listN0); iC < listN0.size() && ((Number) listN0.get(iC)).longValue() <= jLongValue + j2; iC++) {
                long jFloorDiv = Math.floorDiv(jLongValue - ((Number) listN0.get(iC)).longValue(), 50L);
                Long lValueOf = Long.valueOf(jFloorDiv);
                Integer num = (Integer) map.get(Long.valueOf(jFloorDiv));
                if (num == null) {
                    num = 0;
                }
                map.put(lValueOf, Integer.valueOf(num.intValue() + 1));
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        long j4 = 0;
        int i3 = 0;
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue2 = ((Number) entry.getKey()).longValue();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (iIntValue > i3) {
                i3 = iIntValue;
                j4 = jLongValue2;
            }
        }
        int i4 = 0;
        for (Map.Entry entry2 : map.entrySet()) {
            long jLongValue3 = ((Number) entry2.getKey()).longValue();
            int iIntValue2 = ((Number) entry2.getValue()).intValue();
            if (Math.abs(jLongValue3 - j4) * 50 > 2000 && iIntValue2 > i4) {
                i4 = iIntValue2;
            }
        }
        long j5 = j4 * 50;
        ArrayList arrayList4 = new ArrayList(i3 * 2);
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList2.get(i5);
            i5++;
            long jLongValue4 = ((Number) obj4).longValue();
            long j6 = jLongValue4 - j5;
            int i6 = size3;
            long j7 = 400;
            long j8 = j5;
            for (int iC2 = c(j6 - j7, listN0); iC2 < listN0.size() && ((Number) listN0.get(iC2)).longValue() <= j6 + j7; iC2++) {
                arrayList4.add(Long.valueOf(jLongValue4 - ((Number) listN0.get(iC2)).longValue()));
            }
            size3 = i6;
            j5 = j8;
        }
        if (arrayList4.isEmpty()) {
            return null;
        }
        nc0.D(arrayList4);
        Object obj5 = arrayList4.get(arrayList4.size() / 2);
        xv1.e(obj5, "get(...)");
        long jLongValue5 = ((Number) obj5).longValue();
        int size4 = arrayList2.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size4) {
            Object obj6 = arrayList2.get(i8);
            i8++;
            long jLongValue6 = ((Number) obj6).longValue() - jLongValue5;
            int iC3 = c(jLongValue6 - 250, listN0);
            if (iC3 < listN0.size() && ((Number) listN0.get(iC3)).longValue() <= jLongValue6 + 250) {
                i7++;
            }
        }
        double size5 = ((double) i7) / ((double) arrayList2.size());
        double d = i3 == 0 ? 0.0d : 1.0d - (((double) i4) / ((double) i3));
        boolean z = (size5 >= 0.45d && d >= 0.25d) || (size5 >= 0.35d && d >= 0.32d);
        String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(size5)}, 1));
        String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        arrayList2.size();
        long j9 = j / ((long) 1000);
        if (z) {
            return new z24(size5, d, jLongValue5);
        }
        return null;
    }

    public static yj0 e(cq1 cq1Var, String str) {
        long j;
        String str2;
        xv1.f(cq1Var, "url");
        xv1.f(str, "setCookie");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = kw4.a;
        char c = ';';
        int iG = kw4.g(str, ';', 0, str.length());
        char c2 = '=';
        int iG2 = kw4.g(str, '=', 0, iG);
        String str3 = null;
        if (iG2 != iG) {
            String strY = kw4.y(0, iG2, str);
            if (strY.length() != 0 && kw4.l(strY) == -1) {
                String strY2 = kw4.y(iG2 + 1, iG, str);
                if (kw4.l(strY2) == -1) {
                    int i = iG + 1;
                    int length = str.length();
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = true;
                    long jF = 253402300799999L;
                    long j2 = -1;
                    String str4 = null;
                    while (true) {
                        if (i >= length) {
                            if (j2 == Long.MIN_VALUE) {
                                j = Long.MIN_VALUE;
                            } else if (j2 != -1) {
                                long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * ((long) 1000) : Long.MAX_VALUE);
                                j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                            } else {
                                j = jF;
                            }
                            String str5 = cq1Var.d;
                            if (str3 != null) {
                                if (b(str5, str3)) {
                                    str2 = str3;
                                }
                                return null;
                            }
                            str2 = str5;
                            if (str5.length() == str2.length() || PublicSuffixDatabase.g.a(str2) != null) {
                                String strSubstring = "/";
                                if (str4 == null || !k24.u(str4, "/", false)) {
                                    String strB = cq1Var.b();
                                    int iL = c24.L(strB, '/', 0, 6);
                                    if (iL != 0) {
                                        strSubstring = strB.substring(0, iL);
                                        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    }
                                    str4 = strSubstring;
                                }
                                return new yj0(strY, strY2, j, str2, str4, z3, z, z2, z4);
                            }
                            return null;
                        }
                        int iG3 = kw4.g(str, c, i, length);
                        int iG4 = kw4.g(str, c2, i, iG3);
                        String strY3 = kw4.y(i, iG4, str);
                        String strY4 = iG4 < iG3 ? kw4.y(iG4 + 1, iG3, str) : "";
                        if (strY3.equalsIgnoreCase("expires")) {
                            try {
                                jF = f(strY4.length(), strY4);
                                z2 = true;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                            }
                        } else if (strY3.equalsIgnoreCase("max-age")) {
                            try {
                                j2 = Long.parseLong(strY4);
                                if (j2 <= 0) {
                                    j2 = Long.MIN_VALUE;
                                }
                            } catch (NumberFormatException e) {
                                Pattern patternCompile = Pattern.compile("-?\\d+");
                                xv1.e(patternCompile, "compile(...)");
                                if (!patternCompile.matcher(strY4).matches()) {
                                    throw e;
                                }
                                j2 = k24.u(strY4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            z2 = true;
                        } else if (strY3.equalsIgnoreCase("domain")) {
                            if (k24.m(strY4, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strC = ye6.c(c24.S(strY4, "."));
                            if (strC == null) {
                                throw new IllegalArgumentException();
                            }
                            str3 = strC;
                            z4 = false;
                        } else if (strY3.equalsIgnoreCase("path")) {
                            str4 = strY4;
                        } else if (strY3.equalsIgnoreCase("secure")) {
                            z3 = true;
                        } else if (strY3.equalsIgnoreCase("httponly")) {
                            z = true;
                        }
                        i = iG3 + 1;
                        c = ';';
                        c2 = '=';
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    public static long f(int i, String str) {
        int iA = a(0, i, str, false);
        Matcher matcher = yj0.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iH = -1;
        int i5 = -1;
        int i6 = -1;
        while (iA < i) {
            int iA2 = a(iA + 1, i, str, true);
            matcher.region(iA, iA2);
            if (i3 == -1 && matcher.usePattern(yj0.m).matches()) {
                String strGroup = matcher.group(1);
                xv1.e(strGroup, "matcher.group(1)");
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                xv1.e(strGroup2, "matcher.group(2)");
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                xv1.e(strGroup3, "matcher.group(3)");
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(yj0.l).matches()) {
                String strGroup4 = matcher.group(1);
                xv1.e(strGroup4, "matcher.group(1)");
                i4 = Integer.parseInt(strGroup4);
            } else if (iH == -1) {
                Pattern pattern = yj0.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    xv1.e(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    String strJ = sc0.j(locale, "US", strGroup5, locale, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    xv1.e(strPattern, "MONTH_PATTERN.pattern()");
                    iH = c24.H(strPattern, strJ, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(yj0.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    xv1.e(strGroup6, "matcher.group(1)");
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iA = a(iA2 + 1, i, str, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iH == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i5 < 0 || i5 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(kw4.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iH - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}
