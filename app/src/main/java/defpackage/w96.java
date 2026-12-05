package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w96 {
    public static final long a(String str) {
        tz0 tz0Var;
        long jC;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i = qz0.U;
        char cCharAt2 = str.charAt(0);
        int i2 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z = i2 > 0 && c24.c0(str, '-');
        if (length <= i2) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i2) != 'P') {
            throw new IllegalArgumentException();
        }
        int i3 = i2 + 1;
        if (i3 == length) {
            throw new IllegalArgumentException();
        }
        tz0 tz0Var2 = null;
        long jD = 0;
        boolean z2 = false;
        while (i3 < length) {
            if (str.charAt(i3) != 'T') {
                int i4 = i3;
                while (i4 < str.length() && (('0' <= (cCharAt = str.charAt(i4)) && cCharAt < ':') || c24.x("+-.", cCharAt))) {
                    i4++;
                }
                String strSubstring = str.substring(i3, i4);
                xv1.e(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i3;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i5 = length2 + 1;
                if (z2) {
                    if (cCharAt3 == 'H') {
                        tz0Var = tz0.HOURS;
                    } else if (cCharAt3 == 'M') {
                        tz0Var = tz0.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        tz0Var = tz0.SECONDS;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    tz0Var = tz0.DAYS;
                }
                if (tz0Var2 != null && tz0Var2.compareTo(tz0Var) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iG = c24.G(strSubstring, '.', 0, 6);
                if (tz0Var != tz0.SECONDS || iG <= 0) {
                    jD = qz0.d(jD, f(d(strSubstring), tz0Var));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iG);
                    xv1.e(strSubstring2, "substring(...)");
                    long jD2 = qz0.d(jD, f(d(strSubstring2), tz0Var));
                    String strSubstring3 = strSubstring.substring(iG);
                    xv1.e(strSubstring3, "substring(...)");
                    double d = Double.parseDouble(strSubstring3);
                    double dA = z96.a(d, tz0Var, tz0.NANOSECONDS);
                    if (Double.isNaN(dA)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    if (Double.isNaN(dA)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    long jRound = Math.round(dA);
                    if (-4611686018426999999L > jRound || jRound >= 4611686018427000000L) {
                        double dA2 = z96.a(d, tz0Var, tz0.MILLISECONDS);
                        if (Double.isNaN(dA2)) {
                            throw new IllegalArgumentException("Cannot round NaN value.");
                        }
                        jC = c(Math.round(dA2));
                    } else {
                        jC = jRound << 1;
                        int i6 = qz0.U;
                        int i7 = rz0.a;
                    }
                    jD = qz0.d(jD2, jC);
                }
                tz0Var2 = tz0Var;
                i3 = i5;
            } else {
                if (z2 || (i3 = i3 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z2 = true;
            }
        }
        if (!z) {
            return jD;
        }
        long j = ((-(jD >> 1)) << 1) + ((long) (((int) jD) & 1));
        int i8 = rz0.a;
        return j;
    }

    public static final long b(long j) {
        long j2 = (j << 1) + 1;
        int i = qz0.U;
        int i2 = rz0.a;
        return j2;
    }

    public static final long c(long j) {
        if (-4611686018426L > j || j >= 4611686018427L) {
            return b(q46.e(j, -4611686018427387903L, 4611686018427387903L));
        }
        long j2 = (j * ((long) 1000000)) << 1;
        int i = qz0.U;
        int i2 = rz0.a;
        return j2;
    }

    public static final long d(String str) {
        int length = str.length();
        int i = (length <= 0 || !c24.x("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            Iterable mv1Var = new mv1(i, c24.D(str), 1);
            if (!(mv1Var instanceof Collection) || !((Collection) mv1Var).isEmpty()) {
                Iterator it = mv1Var.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (lv1Var.T) {
                        char cCharAt = str.charAt(lv1Var.nextInt());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return k24.u(str, "+", false) ? Long.parseLong(c24.z(1, str)) : Long.parseLong(str);
    }

    public static hl4 e(hl4 hl4Var, String[] strArr, Map map) {
        int i = 0;
        if (hl4Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (hl4) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                hl4 hl4Var2 = new hl4();
                int length = strArr.length;
                while (i < length) {
                    hl4Var2.a((hl4) map.get(strArr[i]));
                    i++;
                }
                return hl4Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                hl4Var.a((hl4) map.get(strArr[0]));
                return hl4Var;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    hl4Var.a((hl4) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return hl4Var;
    }

    public static final long f(long j, tz0 tz0Var) {
        xv1.f(tz0Var, "unit");
        tz0 tz0Var2 = tz0.NANOSECONDS;
        xv1.f(tz0Var2, "sourceUnit");
        TimeUnit timeUnit = tz0Var.R;
        TimeUnit timeUnit2 = tz0Var2.R;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) > j || j > jConvert) {
            tz0 tz0Var3 = tz0.MILLISECONDS;
            xv1.f(tz0Var3, "targetUnit");
            return b(q46.e(tz0Var3.R.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jConvert2 = timeUnit2.convert(j, timeUnit) << 1;
        int i = qz0.U;
        int i2 = rz0.a;
        return jConvert2;
    }
}
