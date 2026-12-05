package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jb6 {
    public static final vt4 a(String str) {
        int i;
        p66.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (xv1.g(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            int i4 = i2 ^ Integer.MIN_VALUE;
            if (Integer.compare(i4, i3 ^ Integer.MIN_VALUE) > 0) {
                if (i3 != 119304647) {
                    return null;
                }
                i3 = (int) ((((long) (-1)) & 4294967295L) / (4294967295L & ((long) 10)));
                if (Integer.compare(i4, i3 ^ Integer.MIN_VALUE) > 0) {
                    return null;
                }
            }
            int i5 = i2 * 10;
            int i6 = iDigit + i5;
            if (Integer.compare(i6 ^ Integer.MIN_VALUE, i5 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i++;
            i2 = i6;
        }
        return new vt4(i2);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[PHI: r16
  0x0091: PHI (r16v2 long) = (r16v1 long), (r16v9 long) binds: [B:19:0x0054, B:35:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7 A[LOOP:0: B:14:0x0039->B:40:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0012  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long b(String str) throws Throwable {
        int i;
        Throwable th;
        long j;
        long j2;
        long j3;
        au4 au4Var;
        xv1.f(str, "<this>");
        int i2 = 10;
        p66.a(10);
        int length = str.length();
        if (length == 0) {
            th = null;
            au4Var = th;
        } else {
            char cCharAt = str.charAt(0);
            int i3 = 1;
            if (xv1.g(cCharAt, 48) < 0) {
                if (length == 1 || cCharAt != '+') {
                    th = null;
                } else {
                    i = 1;
                }
                au4Var = th;
            } else {
                i = 0;
            }
            long j4 = 10;
            long j5 = 0;
            long j6 = 0;
            long j7 = 512409557603043100L;
            while (true) {
                if (i >= length) {
                    th = null;
                    au4Var = new au4(j6);
                } else {
                    int iDigit = Character.digit((int) str.charAt(i), i2);
                    if (iDigit < 0) {
                        th = null;
                    } else {
                        int i4 = length;
                        long j8 = j6 ^ Long.MIN_VALUE;
                        th = null;
                        if (Long.compare(j8, j7 ^ Long.MIN_VALUE) <= 0) {
                            j = j6 * j4;
                            j2 = (((long) iDigit) & 4294967295L) + j;
                            if (Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) >= 0) {
                                i++;
                                j6 = j2;
                                length = i4;
                                i2 = 10;
                                i3 = 1;
                                j5 = 0;
                            }
                        } else if (j7 == 512409557603043100L) {
                            if (j4 < j5) {
                                if (Long.MAX_VALUE < (j4 ^ Long.MIN_VALUE)) {
                                    j7 = j5;
                                } else {
                                    j3 = 1;
                                }
                                if (Long.compare(j8, j7 ^ Long.MIN_VALUE) > 0) {
                                    j = j6 * j4;
                                    j2 = (((long) iDigit) & 4294967295L) + j;
                                    if (Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) >= 0) {
                                        i++;
                                        j6 = j2;
                                        length = i4;
                                        i2 = 10;
                                        i3 = 1;
                                        j5 = 0;
                                    }
                                }
                            } else {
                                long j9 = (Long.MAX_VALUE / j4) << i3;
                                if ((((-1) - (j9 * j4)) ^ Long.MIN_VALUE) < (j4 ^ Long.MIN_VALUE)) {
                                    i3 = 0;
                                }
                                j3 = j9 + ((long) i3);
                            }
                            j7 = j3;
                            if (Long.compare(j8, j7 ^ Long.MIN_VALUE) > 0) {
                                j = j6 * j4;
                                j2 = (((long) iDigit) & 4294967295L) + j;
                                if (Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) >= 0) {
                                    i++;
                                    j6 = j2;
                                    length = i4;
                                    i2 = 10;
                                    i3 = 1;
                                    j5 = 0;
                                }
                            }
                        }
                    }
                    au4Var = th;
                }
            }
        }
        if (au4Var != 0) {
            return au4Var.R;
        }
        j24.i(str);
        throw th;
    }
}
