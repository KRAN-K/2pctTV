package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bk5 {
    public static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static Boolean b;

    public static boolean a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 = 0; i2 < 29; i2++) {
            if (a[i2] == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0147  */
    /* JADX WARN: Code duplicated, block: B:90:0x014a  */
    /* JADX WARN: Code duplicated, block: B:92:0x014d A[RETURN] */
    public static fx3 b(v71 v71Var, boolean z, boolean z2) {
        fx3 fx3Var;
        int i;
        int i2;
        int i3;
        int[] iArr;
        long length = v71Var.getLength();
        long j = -1;
        int i4 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = 4096;
        if (i4 != 0 && length <= 4096) {
            j2 = length;
        }
        int i5 = (int) j2;
        jx2 jx2Var = new jx2(64);
        int i6 = 0;
        int i7 = 0;
        boolean z3 = false;
        while (true) {
            if (i7 < i5) {
                jx2Var.D(8);
                if (v71Var.j(jx2Var.a, i6, 8, true)) {
                    long jW = jx2Var.w();
                    int iG = jx2Var.g();
                    if (jW == 1) {
                        j = j;
                        v71Var.d(8, jx2Var.a, 8);
                        i2 = 16;
                        jx2Var.F(16);
                        jW = jx2Var.o();
                        i7 = i7;
                    } else {
                        j = j;
                        if (jW == 0) {
                            long length2 = v71Var.getLength();
                            if (length2 != j) {
                                jW = (length2 - v71Var.k()) + ((long) 8);
                            }
                        }
                        i2 = 8;
                    }
                    long j3 = jW;
                    long j4 = i2;
                    fx3Var = null;
                    int i8 = 17;
                    if (j3 < j4) {
                        return new rv5(i8);
                    }
                    int i9 = i7 + i2;
                    if (iG == 1836019574) {
                        i5 += (int) j3;
                        if (i4 != 0 && i5 > length) {
                            i5 = (int) length;
                        }
                        i7 = i9;
                        i6 = 0;
                    } else if (iG == 1836019558 || iG == 1836475768) {
                        i = 1;
                    } else {
                        if (iG == 1835295092) {
                            z3 = true;
                        }
                        int i10 = i4;
                        long j5 = length;
                        if ((((long) i9) + j3) - j4 >= i5) {
                            i = 0;
                        } else {
                            int i11 = (int) (j3 - j4);
                            i7 = i9 + i11;
                            if (iG != 1718909296) {
                                i3 = 0;
                                if (i11 != 0) {
                                    v71Var.l(i11);
                                }
                            } else {
                                if (i11 < 8) {
                                    return new rv5(17);
                                }
                                jx2Var.D(i11);
                                i3 = 0;
                                v71Var.d(0, jx2Var.a, i11);
                                if (a(jx2Var.g(), z2)) {
                                    z3 = true;
                                }
                                jx2Var.H(4);
                                int iA = jx2Var.a() / 4;
                                if (z3 || iA <= 0) {
                                    iArr = null;
                                } else {
                                    iArr = new int[iA];
                                    for (int i12 = 0; i12 < iA; i12++) {
                                        int iG2 = jx2Var.g();
                                        iArr[i12] = iG2;
                                        if (a(iG2, z2)) {
                                            z3 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z3) {
                                    s14 s14Var = new s14(5);
                                    if (iArr == null) {
                                        int i13 = ot1.T;
                                        return s14Var;
                                    }
                                    int i14 = ot1.T;
                                    if (iArr.length == 0) {
                                        return s14Var;
                                    }
                                    new ot1(Arrays.copyOf(iArr, iArr.length));
                                    return s14Var;
                                }
                            }
                            i6 = i3;
                            i4 = i10;
                            length = j5;
                        }
                    }
                }
                if (!z3) {
                    return oi1.b0;
                }
                if (z != i) {
                    return i != 0 ? v01.Z : v01.a0;
                }
                return fx3Var;
            }
            fx3Var = null;
            i = i6;
            if (!z3) {
                return oi1.b0;
            }
            if (z != i) {
                if (i != 0) {
                }
            }
            return fx3Var;
        }
    }

    public static m56 c(th6 th6Var) {
        if (th6Var.o() == 3) {
            return new z62(16);
        }
        if (th6Var.o() == 4) {
            return new z62(32);
        }
        if (th6Var.o() == 5) {
            return new s14(15);
        }
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static b66 d(th6 th6Var) {
        if (th6Var.q() == 3) {
            return new yb4(new yz5("HmacSha256", 3), 10);
        }
        if (th6Var.q() == 4) {
            return jf4.B(1);
        }
        if (th6Var.q() == 5) {
            return jf4.B(2);
        }
        if (th6Var.q() == 6) {
            return jf4.B(3);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }

    public static yz5 e(th6 th6Var) {
        if (th6Var.p() == 3) {
            return new yz5("HmacSha256", 3);
        }
        if (th6Var.p() == 4) {
            return new yz5("HmacSha384", 3);
        }
        if (th6Var.p() == 5) {
            return new yz5("HmacSha512", 3);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
    }
}
