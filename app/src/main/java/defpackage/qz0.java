package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qz0 implements Comparable {
    public static final long S;
    public static final long T;
    public static final /* synthetic */ int U = 0;
    public final long R;

    static {
        int i = rz0.a;
        S = w96.b(4611686018427387903L);
        T = w96.b(-4611686018427387903L);
    }

    public static final long a(long j, long j2) {
        long j3 = 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return w96.b(q46.e(j5, -4611686018427387903L, 4611686018427387903L));
        }
        long j6 = ((j5 * j3) + (j2 - (j4 * j3))) << 1;
        int i = rz0.a;
        return j6;
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strO = c24.O(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strO.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strO.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (i6 < 3) {
                sb.append((CharSequence) strO, 0, i6);
            } else {
                sb.append((CharSequence) strO, 0, ((i4 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    public static final boolean c(long j) {
        return j == S || j == T;
    }

    public static final long d(long j, long j2) {
        if (c(j)) {
            if (!c(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (c(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        if (i != 0) {
            return w96.c(j3);
        }
        if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
            return w96.b(j3 / ((long) 1000000));
        }
        long j4 = j3 << 1;
        int i2 = rz0.a;
        return j4;
    }

    public static final long e(long j, tz0 tz0Var) {
        xv1.f(tz0Var, "unit");
        if (j == S) {
            return Long.MAX_VALUE;
        }
        if (j == T) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        tz0 tz0Var2 = (((int) j) & 1) == 0 ? tz0.NANOSECONDS : tz0.MILLISECONDS;
        xv1.f(tz0Var2, "sourceUnit");
        return tz0Var.R.convert(j2, tz0Var2.R);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((qz0) obj).R;
        long j2 = this.R;
        long j3 = j2 ^ j;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j2) & 1) - (((int) j) & 1);
            return j2 < 0 ? -i : i;
        }
        if (j2 < j) {
            return -1;
        }
        return j2 == j ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qz0) {
            return this.R == ((qz0) obj).R;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.R);
    }

    public final String toString() {
        int i;
        long j;
        int i2;
        int i3;
        long j2 = this.R;
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == S) {
            return "Infinity";
        }
        if (j2 == T) {
            return "-Infinity";
        }
        boolean z = j2 < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j2 < 0) {
            j2 = ((long) (((int) j2) & 1)) + ((-(j2 >> 1)) << 1);
            int i4 = rz0.a;
        }
        long jE = e(j2, tz0.DAYS);
        int iE = c(j2) ? 0 : (int) (e(j2, tz0.HOURS) % ((long) 24));
        int iE2 = c(j2) ? 0 : (int) (e(j2, tz0.MINUTES) % ((long) 60));
        int iE3 = c(j2) ? 0 : (int) (e(j2, tz0.SECONDS) % ((long) 60));
        if (c(j2)) {
            i = 1;
            i2 = 0;
        } else {
            if ((((int) j2) & 1) == 1) {
                i = 1;
                j = ((j2 >> 1) % ((long) 1000)) * ((long) 1000000);
            } else {
                i = 1;
                j = (j2 >> 1) % ((long) 1000000000);
            }
            i2 = (int) j;
        }
        int i5 = jE != 0 ? i : 0;
        int i6 = iE != 0 ? i : 0;
        int i7 = iE2 != 0 ? i : 0;
        int i8 = (iE3 == 0 && i2 == 0) ? 0 : i;
        if (i5 != 0) {
            sb.append(jE);
            sb.append('d');
            i3 = i;
        } else {
            i3 = 0;
        }
        if (i6 != 0 || (i5 != 0 && (i7 != 0 || i8 != 0))) {
            int i9 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iE);
            sb.append('h');
            i3 = i9;
        }
        if (i7 != 0 || (i8 != 0 && (i6 != 0 || i5 != 0))) {
            int i10 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iE2);
            sb.append('m');
            i3 = i10;
        }
        if (i8 != 0) {
            int i11 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            if (iE3 != 0 || i5 != 0 || i6 != 0 || i7 != 0) {
                b(sb, iE3, i2, 9, "s");
            } else if (i2 >= 1000000) {
                b(sb, i2 / 1000000, i2 % 1000000, 6, TranslateLanguage.MALAY);
            } else if (i2 >= 1000) {
                b(sb, i2 / 1000, i2 % 1000, 3, "us");
            } else {
                sb.append(i2);
                sb.append("ns");
            }
            i3 = i11;
        }
        if (z && i3 > i) {
            sb.insert(i, '(').append(')');
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
