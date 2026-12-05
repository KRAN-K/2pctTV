package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jj5 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();
    public static int[] d = new int[10];

    public static long a(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(cd2.t(t00.r("overflow: checkedAdd(", j, ", "), j2, ")"));
    }

    public static void b(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r8 > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r8 < 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long c(long r8, long r10, java.math.RoundingMode r12) {
        /*
            r12.getClass()
            long r0 = r8 / r10
            long r2 = r10 * r0
            long r2 = r8 - r2
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            goto L53
        L10:
            long r8 = r8 ^ r10
            r7 = 63
            long r8 = r8 >> r7
            int r8 = (int) r8
            r8 = r8 | 1
            int[] r9 = defpackage.d72.a
            int r7 = r12.ordinal()
            r9 = r9[r7]
            switch(r9) {
                case 1: goto L51;
                case 2: goto L53;
                case 3: goto L4c;
                case 4: goto L4e;
                case 5: goto L49;
                case 6: goto L28;
                case 7: goto L28;
                case 8: goto L28;
                default: goto L22;
            }
        L22:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L28:
            long r2 = java.lang.Math.abs(r2)
            long r9 = java.lang.Math.abs(r10)
            long r9 = r9 - r2
            long r2 = r2 - r9
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L46
            java.math.RoundingMode r9 = java.math.RoundingMode.HALF_UP
            if (r12 == r9) goto L4e
            java.math.RoundingMode r9 = java.math.RoundingMode.HALF_EVEN
            if (r12 != r9) goto L53
            r9 = 1
            long r9 = r9 & r0
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L53
            goto L4e
        L46:
            if (r9 <= 0) goto L53
            goto L4e
        L49:
            if (r8 <= 0) goto L53
            goto L4e
        L4c:
            if (r8 >= 0) goto L53
        L4e:
            long r8 = (long) r8
            long r0 = r0 + r8
            return r0
        L51:
            if (r6 != 0) goto L54
        L53:
            return r0
        L54:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "mode was UNNECESSARY, but rounding was necessary"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj5.c(long, long, java.math.RoundingMode):long");
    }

    public static int d(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        r26.g(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            b(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            b(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            b(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    b(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static long e(long j, long j2) {
        vj5.a(j, "a");
        vj5.a(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static ap2 f(int i, byte[] bArr, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iG;
        j70 j70Var = new j70(bArr, i + 2, i2);
        int i7 = 4;
        j70Var.t(4);
        int i8 = j70Var.i(3);
        j70Var.s();
        int i9 = j70Var.i(2);
        boolean zH = j70Var.h();
        int i10 = j70Var.i(5);
        int i11 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (j70Var.h()) {
                i11 |= 1 << i12;
            }
        }
        int[] iArr = new int[6];
        for (int i13 = 0; i13 < 6; i13++) {
            iArr[i13] = j70Var.i(8);
        }
        int i14 = j70Var.i(8);
        int i15 = 0;
        for (int i16 = 0; i16 < i8; i16++) {
            if (j70Var.h()) {
                i15 += 89;
            }
            if (j70Var.h()) {
                i15 += 8;
            }
        }
        j70Var.t(i15);
        if (i8 > 0) {
            j70Var.t((8 - i8) * 2);
        }
        j70Var.m();
        int iM = j70Var.m();
        if (iM == 3) {
            j70Var.s();
        }
        int iM2 = j70Var.m();
        int iM3 = j70Var.m();
        if (j70Var.h()) {
            int iM4 = j70Var.m();
            int iM5 = j70Var.m();
            int iM6 = j70Var.m();
            int iM7 = j70Var.m();
            iM2 -= (iM4 + iM5) * ((iM == 1 || iM == 2) ? 2 : 1);
            iM3 -= (iM6 + iM7) * (iM == 1 ? 2 : 1);
        }
        int iM8 = j70Var.m();
        int i17 = iM2;
        int i18 = i11;
        int iM9 = j70Var.m();
        int iM10 = j70Var.m();
        int iF = -1;
        int iMax = -1;
        for (int i19 = j70Var.h() ? 0 : i8; i19 <= i8; i19++) {
            j70Var.m();
            iMax = Math.max(j70Var.m(), iMax);
            j70Var.m();
        }
        j70Var.m();
        j70Var.m();
        j70Var.m();
        j70Var.m();
        j70Var.m();
        j70Var.m();
        if (j70Var.h() && j70Var.h()) {
            int i20 = 0;
            while (i20 < i7) {
                int i21 = 0;
                while (i21 < 6) {
                    if (j70Var.h()) {
                        int iMin = Math.min(64, 1 << ((i20 << 1) + i7));
                        if (i20 > 1) {
                            j70Var.n();
                        }
                        for (int i22 = 0; i22 < iMin; i22++) {
                            j70Var.n();
                        }
                    } else {
                        j70Var.m();
                    }
                    i21 += i20 == 3 ? 3 : 1;
                    i7 = 4;
                }
                i20++;
                i7 = 4;
            }
        }
        j70Var.t(2);
        if (j70Var.h()) {
            j70Var.t(8);
            j70Var.m();
            j70Var.m();
            j70Var.s();
        }
        int iM11 = j70Var.m();
        int[] iArrCopyOf = new int[0];
        int[] iArrCopyOf2 = new int[0];
        int i23 = 0;
        int i24 = -1;
        int i25 = -1;
        while (i23 < iM11) {
            if (i23 == 0 || !j70Var.h()) {
                int iM12 = j70Var.m();
                int iM13 = j70Var.m();
                int[] iArr2 = new int[iM12];
                int i26 = 0;
                while (i26 < iM12) {
                    iArr2[i26] = (i26 > 0 ? iArr2[i26 - 1] : 0) - (j70Var.m() + 1);
                    j70Var.s();
                    i26++;
                }
                int[] iArr3 = new int[iM13];
                int i27 = 0;
                while (i27 < iM13) {
                    iArr3[i27] = j70Var.m() + 1 + (i27 > 0 ? iArr3[i27 - 1] : 0);
                    j70Var.s();
                    i27++;
                }
                i25 = iM13;
                iArrCopyOf2 = iArr3;
                iArrCopyOf = iArr2;
                i24 = iM12;
            } else {
                int i28 = i24 + i25;
                int iM14 = (1 - ((j70Var.h() ? 1 : 0) * 2)) * (j70Var.m() + 1);
                int i29 = i28 + 1;
                int[] iArr4 = iArrCopyOf;
                boolean[] zArr = new boolean[i29];
                for (int i30 = 0; i30 <= i28; i30++) {
                    if (j70Var.h()) {
                        zArr[i30] = true;
                    } else {
                        zArr[i30] = j70Var.h();
                    }
                }
                int[] iArr5 = new int[i29];
                int[] iArr6 = new int[i29];
                int i31 = 0;
                for (int i32 = i25 - 1; i32 >= 0; i32--) {
                    int i33 = iArrCopyOf2[i32] + iM14;
                    if (i33 < 0 && zArr[i24 + i32]) {
                        iArr5[i31] = i33;
                        i31++;
                    }
                }
                if (iM14 < 0 && zArr[i28]) {
                    iArr5[i31] = iM14;
                    i31++;
                }
                int i34 = i31;
                for (int i35 = 0; i35 < i24; i35++) {
                    int i36 = iArr4[i35] + iM14;
                    if (i36 < 0 && zArr[i35]) {
                        iArr5[i34] = i36;
                        i34++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i34);
                int i37 = 0;
                for (int i38 = i24 - 1; i38 >= 0; i38--) {
                    int i39 = iArr4[i38] + iM14;
                    if (i39 > 0 && zArr[i38]) {
                        iArr6[i37] = i39;
                        i37++;
                    }
                }
                if (iM14 > 0 && zArr[i28]) {
                    iArr6[i37] = iM14;
                    i37++;
                }
                int i40 = i34;
                int i41 = i37;
                for (int i42 = 0; i42 < i25; i42++) {
                    int i43 = iArrCopyOf2[i42] + iM14;
                    if (i43 > 0 && zArr[i24 + i42]) {
                        iArr6[i41] = i43;
                        i41++;
                    }
                }
                iArrCopyOf2 = Arrays.copyOf(iArr6, i41);
                i25 = i41;
                i24 = i40;
            }
            i23++;
            iMax = iMax;
            iM11 = iM11;
            iM8 = iM8;
        }
        int i44 = iMax;
        int i45 = iM8;
        if (j70Var.h()) {
            int iM15 = j70Var.m();
            for (int i46 = 0; i46 < iM15; i46++) {
                j70Var.t(iM10 + 5);
            }
        }
        j70Var.t(2);
        float f = 1.0f;
        if (j70Var.h()) {
            if (j70Var.h()) {
                int i47 = j70Var.i(8);
                if (i47 == 255) {
                    int i48 = j70Var.i(16);
                    int i49 = j70Var.i(16);
                    if (i48 != 0 && i49 != 0) {
                        f = i48 / i49;
                    }
                } else if (i47 < 17) {
                    f = b[i47];
                } else {
                    cd2.w(i47, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (j70Var.h()) {
                j70Var.s();
            }
            if (j70Var.h()) {
                j70Var.t(3);
                i6 = j70Var.h() ? 1 : 2;
                if (j70Var.h()) {
                    int i50 = j70Var.i(8);
                    int i51 = j70Var.i(8);
                    j70Var.t(8);
                    iF = rc0.f(i50);
                    iG = rc0.g(i51);
                } else {
                    iG = -1;
                }
            } else {
                i6 = -1;
                iG = -1;
            }
            if (j70Var.h()) {
                j70Var.m();
                j70Var.m();
            }
            j70Var.s();
            if (j70Var.h()) {
                iM3 *= 2;
            }
            i5 = i6;
            i3 = iM3;
            i4 = iF;
            iF = iG;
        } else {
            i3 = iM3;
            i4 = -1;
            i5 = -1;
        }
        return new ap2(i9, zH, i10, i18, i45, iM9, iArr, i14, i17, i3, f, i44, i4, i5, iF);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01af  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0208  */
    /* JADX WARN: Code duplicated, block: B:124:0x0216  */
    /* JADX WARN: Code duplicated, block: B:127:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x022a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0231  */
    /* JADX WARN: Code duplicated, block: B:136:0x023d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0263  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static cp2 g(int i, byte[] bArr, int i2) {
        int iM;
        int iM2;
        int i3;
        boolean z;
        int i4;
        int iM3;
        boolean z2;
        boolean zH;
        int i5;
        int i6;
        int i7;
        int iM4;
        int i8;
        float f;
        int i9;
        int i10;
        int i11;
        float f2;
        int i12;
        int i13;
        int i14;
        boolean zH2;
        boolean zH3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        j70 j70Var = new j70(bArr, i + 1, i2);
        int i20 = j70Var.i(8);
        int i21 = j70Var.i(8);
        int i22 = j70Var.i(8);
        int iM5 = j70Var.m();
        if (i20 == 100 || i20 == 110 || i20 == 122 || i20 == 244 || i20 == 44 || i20 == 83 || i20 == 86 || i20 == 118 || i20 == 128 || i20 == 138) {
            iM = j70Var.m();
            boolean zH4 = iM == 3 ? j70Var.h() : false;
            int iM6 = j70Var.m();
            iM2 = j70Var.m();
            j70Var.s();
            if (j70Var.h()) {
                int i23 = iM != 3 ? 8 : 12;
                i3 = 16;
                int i24 = 0;
                while (i24 < i23) {
                    if (j70Var.h()) {
                        int i25 = i24 < 6 ? 16 : 64;
                        int iN = 8;
                        int i26 = 8;
                        for (int i27 = 0; i27 < i25; i27++) {
                            if (iN != 0) {
                                iN = ((j70Var.n() + i26) + 256) % 256;
                            }
                            if (iN != 0) {
                                i26 = iN;
                            }
                        }
                    }
                    i24++;
                }
            } else {
                i3 = 16;
            }
            z = zH4;
            i4 = iM6;
        } else {
            iM = 1;
            i3 = 16;
            i4 = 0;
            z = false;
            iM2 = 0;
        }
        int iM7 = j70Var.m() + 4;
        int iM8 = j70Var.m();
        if (iM8 != 0) {
            if (iM8 == 1) {
                boolean zH5 = j70Var.h();
                j70Var.n();
                j70Var.n();
                i20 = i20;
                long jM = j70Var.m();
                iM8 = iM8;
                for (int i28 = 0; i28 < jM; i28++) {
                    j70Var.m();
                }
                iM2 = iM2;
                z2 = zH5;
                iM3 = 0;
            } else {
                iM3 = 0;
            }
            j70Var.m();
            j70Var.s();
            int iM9 = j70Var.m() + 1;
            int iM10 = j70Var.m() + 1;
            zH = j70Var.h();
            i5 = 2 - (zH ? 1 : 0);
            int i29 = iM10 * i5;
            if (!zH) {
                j70Var.s();
            }
            j70Var.s();
            i6 = iM9 * 16;
            i7 = i29 * 16;
            if (j70Var.h()) {
                int iM11 = j70Var.m();
                int iM12 = j70Var.m();
                int iM13 = j70Var.m();
                int iM14 = j70Var.m();
                if (iM == 0) {
                    i18 = 1;
                } else {
                    if (iM == 3) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                    if (iM == 1) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    i5 *= i19;
                }
                i6 -= (iM11 + iM12) * i18;
                i7 -= (iM13 + iM14) * i5;
            }
            int i30 = i7;
            int i31 = i6;
            int i32 = i20;
            iM4 = ((i32 != 44 || i32 == 86 || i32 == 100 || i32 == 110 || i32 == 122 || i32 == 244) && (i21 & 16) != 0) ? 0 : i3;
            i8 = -1;
            f = 1.0f;
            if (j70Var.h()) {
                if (j70Var.h()) {
                    i15 = j70Var.i(8);
                    if (i15 == 255) {
                        int i33 = i3;
                        i16 = j70Var.i(i33);
                        i17 = j70Var.i(i33);
                        if (i16 != 0 && i17 != 0) {
                            f = i16 / i17;
                        }
                    } else if (i15 < 17) {
                        f = b[i15];
                    } else {
                        cd2.w(i15, "Unexpected aspect_ratio_idc value: ");
                    }
                }
                if (j70Var.h()) {
                    j70Var.s();
                }
                if (j70Var.h()) {
                    j70Var.t(3);
                    if (j70Var.h()) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    if (j70Var.h()) {
                        int i34 = j70Var.i(8);
                        int i35 = j70Var.i(8);
                        j70Var.t(8);
                        int iF = rc0.f(i34);
                        int iG = rc0.g(i35);
                        i8 = iF;
                        i14 = iG;
                    } else {
                        i14 = -1;
                    }
                } else {
                    i13 = -1;
                    i14 = -1;
                }
                if (j70Var.h()) {
                    j70Var.m();
                    j70Var.m();
                }
                int i36 = i13;
                if (j70Var.h()) {
                    j70Var.t(65);
                }
                zH2 = j70Var.h();
                if (zH2) {
                    i(j70Var);
                }
                zH3 = j70Var.h();
                if (zH3) {
                    i(j70Var);
                }
                if (zH2 || zH3) {
                    j70Var.s();
                }
                j70Var.s();
                if (j70Var.h()) {
                    j70Var.s();
                    j70Var.m();
                    j70Var.m();
                    j70Var.m();
                    j70Var.m();
                    iM4 = j70Var.m();
                    j70Var.m();
                }
                f2 = f;
                i12 = i8;
                i10 = i36;
                i11 = i14;
                i9 = iM4;
            } else {
                i9 = iM4;
                i10 = -1;
                i11 = -1;
                f2 = 1.0f;
                i12 = -1;
            }
            return new cp2(i32, i21, i22, iM5, i31, i30, f2, i4, iM2, z, zH, iM7, iM8, iM3, z2, i12, i10, i11, i9);
        }
        iM3 = j70Var.m() + 4;
        z2 = false;
        j70Var.m();
        j70Var.s();
        int iM15 = j70Var.m() + 1;
        int iM16 = j70Var.m() + 1;
        zH = j70Var.h();
        i5 = 2 - (zH ? 1 : 0);
        int i210 = iM16 * i5;
        if (!zH) {
            j70Var.s();
        }
        j70Var.s();
        i6 = iM15 * 16;
        i7 = i210 * 16;
        if (j70Var.h()) {
            int iM17 = j70Var.m();
            int iM18 = j70Var.m();
            int iM19 = j70Var.m();
            int iM110 = j70Var.m();
            if (iM == 0) {
                i18 = 1;
            } else {
                if (iM == 3) {
                    i18 = 1;
                } else {
                    i18 = 2;
                }
                if (iM == 1) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                i5 *= i19;
            }
            i6 -= (iM17 + iM18) * i18;
            i7 -= (iM19 + iM110) * i5;
        }
        int i37 = i7;
        int i38 = i6;
        int i39 = i20;
        if (i39 != 44) {
        }
        i8 = -1;
        f = 1.0f;
        if (j70Var.h()) {
            if (j70Var.h()) {
                i15 = j70Var.i(8);
                if (i15 == 255) {
                    int i310 = i3;
                    i16 = j70Var.i(i310);
                    i17 = j70Var.i(i310);
                    if (i16 != 0) {
                        f = i16 / i17;
                    }
                } else if (i15 < 17) {
                    f = b[i15];
                } else {
                    cd2.w(i15, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (j70Var.h()) {
                j70Var.s();
            }
            if (j70Var.h()) {
                j70Var.t(3);
                if (j70Var.h()) {
                    i13 = 1;
                } else {
                    i13 = 2;
                }
                if (j70Var.h()) {
                    int i311 = j70Var.i(8);
                    int i312 = j70Var.i(8);
                    j70Var.t(8);
                    int iF2 = rc0.f(i311);
                    int iG2 = rc0.g(i312);
                    i8 = iF2;
                    i14 = iG2;
                } else {
                    i14 = -1;
                }
            } else {
                i13 = -1;
                i14 = -1;
            }
            if (j70Var.h()) {
                j70Var.m();
                j70Var.m();
            }
            int i313 = i13;
            if (j70Var.h()) {
                j70Var.t(65);
            }
            zH2 = j70Var.h();
            if (zH2) {
                i(j70Var);
            }
            zH3 = j70Var.h();
            if (zH3) {
                i(j70Var);
            }
            if (zH2) {
                j70Var.s();
            } else {
                j70Var.s();
            }
            j70Var.s();
            if (j70Var.h()) {
                j70Var.s();
                j70Var.m();
                j70Var.m();
                j70Var.m();
                j70Var.m();
                iM4 = j70Var.m();
                j70Var.m();
            }
            f2 = f;
            i12 = i8;
            i10 = i313;
            i11 = i14;
            i9 = iM4;
        } else {
            i9 = iM4;
            i10 = -1;
            i11 = -1;
            f2 = 1.0f;
            i12 = -1;
        }
        return new cp2(i39, i21, i22, iM5, i38, i37, f2, i4, iM2, z, zH, iM7, iM8, iM3, z2, i12, i10, i11, i9);
    }

    public static long h(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    public static void i(j70 j70Var) {
        int iM = j70Var.m() + 1;
        j70Var.t(8);
        for (int i = 0; i < iM; i++) {
            j70Var.m();
            j70Var.m();
            j70Var.s();
        }
        j70Var.t(20);
    }

    public static int j(int i, byte[] bArr) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = d;
                    if (iArr.length <= i4) {
                        d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    d[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    public static String k(rj5 rj5Var) {
        StringBuilder sb = new StringBuilder(rj5Var.f());
        for (int i = 0; i < rj5Var.f(); i++) {
            byte bD = rj5Var.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append('\\');
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
