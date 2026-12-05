package defpackage;

import java.io.EOFException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class en2 implements u71 {
    public final long a;
    public final jx2 b;
    public final kn2 c;
    public final ug1 d;
    public final qd1 e;
    public final sv0 f;
    public w71 g;
    public dj4 h;
    public dj4 i;
    public int j;
    public zk2 k;
    public long l;
    public long m;
    public long n;
    public int o;
    public zq3 p;
    public boolean q;
    public boolean r;
    public long s;

    public en2(int i) {
        this(-9223372036854775807L);
    }

    public final boolean a(v71 v71Var) {
        zq3 zq3Var = this.p;
        if (zq3Var != null) {
            long jC = zq3Var.c();
            if (jC == -1 || v71Var.k() <= jC - 4) {
            }
            return true;
        }
        try {
            return !v71Var.j(this.b.a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean c(v71 v71Var, boolean z) throws nx2, EOFException {
        int iK;
        int i;
        int iD;
        int i2 = z ? 32768 : 131072;
        v71Var.q();
        if (v71Var.getPosition() == 0) {
            jx2 jx2Var = (jx2) this.e.S;
            zk2 zk2VarD = null;
            int i3 = 0;
            while (true) {
                try {
                    v71Var.d(0, jx2Var.a, 10);
                    jx2Var.G(0);
                    if (jx2Var.x() != 4801587) {
                        break;
                    }
                    jx2Var.H(3);
                    int iT = jx2Var.t();
                    int i4 = iT + 10;
                    if (zk2VarD == null) {
                        byte[] bArr = new byte[i4];
                        System.arraycopy(jx2Var.a, 0, bArr, 0, 10);
                        v71Var.d(10, bArr, iT);
                        zk2VarD = new nr1(null).d(i4, bArr);
                    } else {
                        v71Var.l(iT);
                    }
                    i3 += i4;
                } catch (EOFException unused) {
                }
            }
            v71Var.q();
            v71Var.l(i3);
            this.k = zk2VarD;
            if (zk2VarD != null) {
                this.d.b(zk2VarD);
            }
            iK = (int) v71Var.k();
            if (!z) {
                v71Var.s(iK);
            }
            i = 0;
        } else {
            iK = 0;
            i = 0;
        }
        int i5 = i;
        int i6 = i5;
        while (true) {
            if (a(v71Var)) {
                if (i5 > 0) {
                    break;
                }
                throw new EOFException();
            }
            jx2 jx2Var2 = this.b;
            jx2Var2.G(0);
            int iG = jx2Var2.g();
            if ((i == 0 || ((-128000) & iG) == (((long) i) & (-128000))) && (iD = ej5.d(iG)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.c.a(iG);
                    i = iG;
                }
                v71Var.l(iD - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == i2) {
                    if (z) {
                        return false;
                    }
                    throw nx2.a(null, "Searched too many bytes.");
                }
                if (z) {
                    v71Var.q();
                    v71Var.l(iK + i7);
                } else {
                    v71Var.s(1);
                }
                i5 = 0;
                i6 = i7;
                i = 0;
            }
        }
        if (z) {
            v71Var.s(iK + i6);
        } else {
            v71Var.q();
        }
        this.j = i;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x020a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219  */
    /* JADX WARN: Code duplicated, block: B:115:0x022c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x0236  */
    /* JADX WARN: Code duplicated, block: B:122:0x023c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0262  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0281  */
    /* JADX WARN: Code duplicated, block: B:137:0x0285  */
    /* JADX WARN: Code duplicated, block: B:139:0x028f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0293  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:214:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:218:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:222:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x0161  */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x0179  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180 A[LOOP:4: B:80:0x017e->B:81:0x0180, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0193  */
    /* JADX WARN: Code duplicated, block: B:89:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01af  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws Throwable {
        int i;
        int i2;
        long j;
        Throwable th;
        long j2;
        int iC;
        int i3;
        int i4;
        int i5;
        int i6;
        int iG;
        int iG2;
        int iY;
        long jW;
        long[] jArr;
        int i7;
        int i8;
        long j3;
        int i9;
        int i10;
        int i11;
        long position;
        int i12;
        long length;
        long jW2;
        long j4;
        zq3 mh0Var;
        long jW3;
        long[] jArr2;
        int i13;
        cm2 cm2Var;
        zq3 mh0Var2;
        long jQ;
        int iU;
        en2 en2Var = this;
        v71 v71Var2 = v71Var;
        r26.h(en2Var.h);
        int i14 = lw4.a;
        int i15 = en2Var.j;
        kn2 kn2Var = en2Var.c;
        if (i15 == 0) {
            try {
                en2Var.c(v71Var2, false);
            } catch (EOFException unused) {
                i = -1;
                i2 = -1;
                j = 1000000;
            }
        }
        zq3 zq3Var = en2Var.p;
        jx2 jx2Var = en2Var.b;
        if (zq3Var == null) {
            jx2 jx2Var2 = new jx2(kn2Var.b);
            j = 1000000;
            v71Var2.d(0, jx2Var2.a, kn2Var.b);
            if ((kn2Var.a & 1) != 0) {
                if (kn2Var.d != 1) {
                    i6 = 36;
                } else {
                    i6 = 21;
                }
            } else if (kn2Var.d != 1) {
                i6 = 21;
            } else {
                i6 = 13;
            }
            th = null;
            j2 = 0;
            if (jx2Var2.c >= i6 + 4) {
                jx2Var2.G(i6);
                iG = jx2Var2.g();
                if (iG != 1483304551 && iG != 1231971951) {
                    if (jx2Var2.c >= 40) {
                        jx2Var2.G(36);
                        if (jx2Var2.g() == 1447187017) {
                            iG = 1447187017;
                        } else {
                            iG = 0;
                        }
                    } else {
                        iG = 0;
                    }
                }
            } else if (jx2Var2.c >= 40) {
                jx2Var2.G(36);
                if (jx2Var2.g() == 1447187017) {
                    iG = 1447187017;
                } else {
                    iG = 0;
                }
            } else {
                iG = 0;
            }
            ug1 ug1Var = en2Var.d;
            if (iG == 1231971951) {
                iG2 = jx2Var2.g();
                if ((iG2 & 1) != 0) {
                    iY = jx2Var2.y();
                } else {
                    iY = -1;
                }
                if ((iG2 & 2) != 0) {
                    jW = jx2Var2.w();
                } else {
                    jW = -1;
                }
                if ((iG2 & 4) == 4) {
                    jArr2 = new long[100];
                    for (i13 = 0; i13 < 100; i13++) {
                        jArr2[i13] = jx2Var2.u();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iG2 & 8) != 0) {
                    jx2Var2.H(4);
                }
                if (jx2Var2.a() >= 24) {
                    jx2Var2.H(21);
                    int iX = jx2Var2.x();
                    i8 = (16773120 & iX) >> 12;
                    i7 = iX & 4095;
                } else {
                    i7 = -1;
                    i8 = -1;
                }
                j3 = iY;
                i9 = kn2Var.b;
                int i16 = kn2Var.c;
                i10 = kn2Var.e;
                i11 = kn2Var.f;
                if ((ug1Var.a != -1 || ug1Var.b == -1) && i8 != -1 && i7 != -1) {
                    ug1Var.a = i8;
                    ug1Var.b = i7;
                }
                position = v71Var2.getPosition();
                if (v71Var2.getLength() != -1 || jW == -1) {
                    i12 = i11;
                } else {
                    i12 = i11;
                    long j5 = position + jW;
                    if (v71Var2.getLength() != j5) {
                        qi5.f("Data size mismatch between stream (" + v71Var.getLength() + ") and Xing frame (" + j5 + "), using Xing value.");
                    }
                }
                v71Var2 = v71Var;
                v71Var2.s(kn2Var.b);
                if (iG == 1483304551) {
                    if (j3 != -1 || j3 == 0) {
                        jW3 = -9223372036854775807L;
                    } else {
                        jW3 = lw4.W(i16, (j3 * ((long) i12)) - 1);
                    }
                    if (jW3 == -9223372036854775807L) {
                        en2Var = this;
                        mh0Var = null;
                    } else if (jW != -1 || jArr == null) {
                        en2Var = this;
                        mh0Var = new f75(position, i9, jW3, i10, -1L, null);
                    } else {
                        en2Var = this;
                        mh0Var = new f75(position, i9, jW3, i10, jW, jArr);
                    }
                } else {
                    length = v71Var2.getLength();
                    if (j3 != -1 || j3 == 0) {
                        jW2 = -9223372036854775807L;
                    } else {
                        jW2 = lw4.W(i16, (((long) i12) * j3) - 1);
                    }
                    if (jW2 != -9223372036854775807L) {
                        if (jW != -1) {
                            length = position + jW;
                            j4 = jW - ((long) i9);
                        } else if (length != -1) {
                            j4 = (length - position) - ((long) i9);
                        }
                        long j6 = length;
                        long j7 = j4;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        en2Var = this;
                        mh0Var = new mh0(j6, position + ((long) i9), ex2.d(lw4.Y(j7, 8000000L, jW2, roundingMode)), ex2.d(jj5.c(j7, j3, roundingMode)), false);
                    }
                    en2Var = this;
                    mh0Var = null;
                }
            } else if (iG != 1447187017) {
                if (iG != 1483304551) {
                    v71Var2.q();
                } else {
                    iG2 = jx2Var2.g();
                    if ((iG2 & 1) != 0) {
                        iY = jx2Var2.y();
                    } else {
                        iY = -1;
                    }
                    if ((iG2 & 2) != 0) {
                        jW = jx2Var2.w();
                    } else {
                        jW = -1;
                    }
                    if ((iG2 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i13 < 100) {
                            jArr2[i13] = jx2Var2.u();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iG2 & 8) != 0) {
                        jx2Var2.H(4);
                    }
                    if (jx2Var2.a() >= 24) {
                        jx2Var2.H(21);
                        int iX2 = jx2Var2.x();
                        i8 = (16773120 & iX2) >> 12;
                        i7 = iX2 & 4095;
                    } else {
                        i7 = -1;
                        i8 = -1;
                    }
                    j3 = iY;
                    i9 = kn2Var.b;
                    int i17 = kn2Var.c;
                    i10 = kn2Var.e;
                    i11 = kn2Var.f;
                    if (ug1Var.a != -1) {
                        ug1Var.a = i8;
                        ug1Var.b = i7;
                    } else {
                        ug1Var.a = i8;
                        ug1Var.b = i7;
                    }
                    position = v71Var2.getPosition();
                    if (v71Var2.getLength() != -1) {
                        i12 = i11;
                    } else {
                        i12 = i11;
                    }
                    v71Var2 = v71Var;
                    v71Var2.s(kn2Var.b);
                    if (iG == 1483304551) {
                        if (j3 != -1) {
                            jW3 = -9223372036854775807L;
                        } else {
                            jW3 = -9223372036854775807L;
                        }
                        if (jW3 == -9223372036854775807L) {
                            en2Var = this;
                        } else if (jW != -1) {
                            en2Var = this;
                            mh0Var = new f75(position, i9, jW3, i10, -1L, null);
                        } else {
                            en2Var = this;
                            mh0Var = new f75(position, i9, jW3, i10, -1L, null);
                        }
                    } else {
                        length = v71Var2.getLength();
                        if (j3 != -1) {
                            jW2 = -9223372036854775807L;
                        } else {
                            jW2 = -9223372036854775807L;
                        }
                        if (jW2 != -9223372036854775807L) {
                            if (jW != -1) {
                                length = position + jW;
                                j4 = jW - ((long) i9);
                            } else if (length != -1) {
                                j4 = (length - position) - ((long) i9);
                            }
                            long j8 = length;
                            long j9 = j4;
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            en2Var = this;
                            mh0Var = new mh0(j8, position + ((long) i9), ex2.d(lw4.Y(j9, 8000000L, jW2, roundingMode2)), ex2.d(jj5.c(j9, j3, roundingMode2)), false);
                        }
                        en2Var = this;
                    }
                }
                mh0Var = null;
            } else {
                long length2 = v71Var2.getLength();
                long position2 = v71Var2.getPosition();
                jx2Var2.H(10);
                int iG3 = jx2Var2.g();
                if (iG3 <= 0) {
                    mh0Var = null;
                    break;
                }
                int i18 = kn2Var.c;
                long jY = lw4.Y(iG3, ((long) (i18 >= 32000 ? 1152 : 576)) * 1000000, i18, RoundingMode.FLOOR);
                int iA = jx2Var2.A();
                int iA2 = jx2Var2.A();
                int iA3 = jx2Var2.A();
                jx2Var2.H(2);
                long j10 = ((long) kn2Var.b) + position2;
                long[] jArr3 = new long[iA];
                long[] jArr4 = new long[iA];
                int i19 = 0;
                while (true) {
                    if (i19 >= iA) {
                        if (length2 != -1 && length2 != position2) {
                            StringBuilder sbR = t00.r("VBRI data size mismatch: ", length2, ", ");
                            sbR.append(position2);
                            qi5.g(sbR.toString());
                        }
                        mh0Var = new ww4(jArr3, jArr4, jY, position2, kn2Var.e);
                        break;
                    }
                    jArr3[i19] = (((long) i19) * jY) / ((long) iA);
                    jArr4[i19] = Math.max(position2, j10);
                    if (iA3 == 1) {
                        iU = jx2Var2.u();
                    } else if (iA3 == 2) {
                        iU = jx2Var2.A();
                    } else if (iA3 == 3) {
                        iU = jx2Var2.x();
                    } else {
                        if (iA3 != 4) {
                            mh0Var = null;
                            break;
                        }
                        iU = jx2Var2.y();
                    }
                    position2 += ((long) iA2) * ((long) iU);
                    i19++;
                }
                v71Var2 = v71Var;
                v71Var2.s(kn2Var.b);
                en2Var = this;
            }
            zk2 zk2Var = en2Var.k;
            long position3 = v71Var2.getPosition();
            if (zk2Var == null) {
                cm2Var = null;
                break;
            }
            yk2[] yk2VarArr = zk2Var.R;
            int length3 = yk2VarArr.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length3) {
                    cm2Var = null;
                    break;
                }
                yk2 yk2Var = yk2VarArr[i20];
                if (yk2Var instanceof bm2) {
                    bm2 bm2Var = (bm2) yk2Var;
                    int[] iArr = bm2Var.V;
                    if (zk2Var == null) {
                        jQ = -9223372036854775807L;
                        break;
                    }
                    yk2[] yk2VarArr2 = zk2Var.R;
                    int length4 = yk2VarArr2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= length4) {
                            jQ = -9223372036854775807L;
                            break;
                        }
                        yk2 yk2Var2 = yk2VarArr2[i21];
                        if (yk2Var2 instanceof ba4) {
                            ba4 ba4Var = (ba4) yk2Var2;
                            if (ba4Var.R.equals("TLEN")) {
                                jQ = lw4.Q(Long.parseLong((String) ba4Var.T.get(0)));
                                break;
                            }
                        }
                        i21++;
                    }
                    int length5 = iArr.length;
                    int i22 = length5 + 1;
                    long[] jArr5 = new long[i22];
                    long[] jArr6 = new long[i22];
                    jArr5[0] = position3;
                    jArr6[0] = 0;
                    long j11 = position3;
                    long j12 = 0;
                    int i23 = 1;
                    while (i23 <= length5) {
                        int i24 = i23 - 1;
                        j11 += (long) (bm2Var.T + iArr[i24]);
                        j12 += (long) (bm2Var.U + bm2Var.W[i24]);
                        jArr5[i23] = j11;
                        jArr6[i23] = j12;
                        i23++;
                        iArr = iArr;
                        length5 = length5;
                    }
                    cm2Var = new cm2(jArr5, jArr6, jQ);
                    break;
                }
                i20++;
            }
            if (en2Var.q) {
                mh0Var2 = new yq3(-9223372036854775807L);
            } else {
                if (cm2Var != null) {
                    mh0Var = cm2Var;
                } else if (mh0Var == null) {
                    mh0Var = null;
                }
                if (mh0Var != null) {
                    mh0Var.e();
                    mh0Var2 = mh0Var;
                } else {
                    v71Var2.d(0, jx2Var.a, 4);
                    jx2Var.G(0);
                    kn2Var.a(jx2Var.g());
                    mh0Var2 = new mh0(v71Var2.getLength(), v71Var2.getPosition(), kn2Var.e, kn2Var.b, false);
                }
            }
            en2Var.p = mh0Var2;
            en2Var.g.A(mh0Var2);
            lc1 lc1Var = new lc1();
            lc1Var.l = nl2.n((String) kn2Var.g);
            lc1Var.m = 4096;
            lc1Var.z = kn2Var.d;
            lc1Var.A = kn2Var.c;
            lc1Var.C = ug1Var.a;
            lc1Var.D = ug1Var.b;
            lc1Var.j = en2Var.k;
            if (en2Var.p.j() != -2147483647) {
                lc1Var.g = en2Var.p.j();
            }
            en2Var.i.d(new mc1(lc1Var));
            en2Var.n = v71Var2.getPosition();
        } else {
            th = null;
            j = 1000000;
            j2 = 0;
            if (en2Var.n != 0) {
                long position4 = v71Var2.getPosition();
                long j13 = en2Var.n;
                if (position4 < j13) {
                    v71Var2.s((int) (j13 - position4));
                }
            }
        }
        if (en2Var.o == 0) {
            v71Var2.q();
            if (a(v71Var)) {
                i = -1;
            } else {
                jx2Var.G(0);
                int iG4 = jx2Var.g();
                if (((-128000) & iG4) != (((long) en2Var.j) & (-128000))) {
                    i4 = 0;
                    i5 = 1;
                } else if (ej5.d(iG4) == -1) {
                    i5 = 1;
                    i4 = 0;
                } else {
                    kn2Var.a(iG4);
                    if (en2Var.l == -9223372036854775807L) {
                        en2Var.l = en2Var.p.a(v71Var2.getPosition());
                        long j14 = en2Var.a;
                        if (j14 != -9223372036854775807L) {
                            en2Var.l = (j14 - en2Var.p.a(j2)) + en2Var.l;
                        }
                    }
                    en2Var.o = kn2Var.b;
                    zq3 zq3Var2 = en2Var.p;
                    if (zq3Var2 instanceof cu1) {
                        cu1 cu1Var = (cu1) zq3Var2;
                        long j15 = (((en2Var.m + ((long) kn2Var.f)) * j) / ((long) kn2Var.c)) + en2Var.l;
                        v71Var2.getPosition();
                        if (!cu1Var.b(j15)) {
                            throw th;
                        }
                        if (en2Var.r && cu1Var.b(en2Var.s)) {
                            en2Var.r = false;
                            en2Var.i = en2Var.h;
                        }
                    }
                    iC = en2Var.i.c(v71Var2, en2Var.o, true);
                    if (iC == -1) {
                        i = -1;
                    } else {
                        i3 = en2Var.o - iC;
                        en2Var.o = i3;
                        if (i3 > 0) {
                            i = 0;
                        } else {
                            en2Var.i.a(((en2Var.m * j) / ((long) kn2Var.c)) + en2Var.l, 1, kn2Var.b, 0, null);
                            en2Var.m += (long) kn2Var.f;
                            en2Var.o = 0;
                            i = 0;
                        }
                    }
                }
                v71Var2.s(i5);
                en2Var.j = i4;
                i = 0;
            }
        } else {
            iC = en2Var.i.c(v71Var2, en2Var.o, true);
            if (iC == -1) {
                i = -1;
            } else {
                i3 = en2Var.o - iC;
                en2Var.o = i3;
                if (i3 > 0) {
                    i = 0;
                } else {
                    en2Var.i.a(((en2Var.m * j) / ((long) kn2Var.c)) + en2Var.l, 1, kn2Var.b, 0, null);
                    en2Var.m += (long) kn2Var.f;
                    en2Var.o = 0;
                    i = 0;
                }
            }
        }
        i2 = -1;
        if (i == i2) {
            zq3 zq3Var3 = en2Var.p;
            if (zq3Var3 instanceof cu1) {
                if (zq3Var3.k() != ((en2Var.m * j) / ((long) kn2Var.c)) + en2Var.l) {
                    zq3 zq3Var4 = en2Var.p;
                    ((cu1) zq3Var4).getClass();
                    en2Var.g.A(zq3Var4);
                }
            }
        }
        return i;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        return c(v71Var, true);
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.j = 0;
        this.l = -9223372036854775807L;
        this.m = 0L;
        this.o = 0;
        this.s = j2;
        zq3 zq3Var = this.p;
        if (!(zq3Var instanceof cu1) || ((cu1) zq3Var).b(j2)) {
            return;
        }
        this.r = true;
        this.i = this.f;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.g = w71Var;
        dj4 dj4VarZ = w71Var.z(0, 1);
        this.h = dj4VarZ;
        this.i = dj4VarZ;
        this.g.r();
    }

    public en2(long j) {
        this.a = j;
        this.b = new jx2(10);
        this.c = new kn2();
        this.d = new ug1();
        this.l = -9223372036854775807L;
        this.e = new qd1(4);
        sv0 sv0Var = new sv0();
        this.f = sv0Var;
        this.i = sv0Var;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
