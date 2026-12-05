package defpackage;

import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kz0 implements e11 {
    public final jx2 a;
    public final String c;
    public final int d;
    public String e;
    public dj4 f;
    public int h;
    public int i;
    public long j;
    public mc1 k;
    public int l;
    public int m;
    public int g = 0;
    public long p = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int n = -1;
    public int o = -1;

    public kz0(String str, int i, int i2) {
        this.a = new jx2(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    public final boolean a(jx2 jx2Var, byte[] bArr, int i) {
        int iMin = Math.min(jx2Var.a(), i - this.h);
        jx2Var.e(this.h, bArr, iMin);
        int i2 = this.h + iMin;
        this.h = i2;
        return i2 == i;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0478  */
    /* JADX WARN: Code duplicated, block: B:181:0x0480  */
    /* JADX WARN: Code duplicated, block: B:183:0x0483 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0485  */
    /* JADX WARN: Code duplicated, block: B:187:0x0495  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b2  */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) throws nx2 {
        int i;
        int i2;
        byte b;
        boolean z;
        int i3;
        int i4;
        byte b2;
        int i5;
        byte b3;
        int i6;
        byte b4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long jY;
        int i13;
        long jY2;
        int i14;
        int i15;
        int i16;
        int i17;
        r26.h(this.f);
        while (jx2Var.a() > 0) {
            int i18 = this.g;
            int i19 = 8;
            jx2 jx2Var2 = this.a;
            switch (i18) {
                case 0:
                    while (jx2Var.a() > 0) {
                        int i20 = this.i << 8;
                        this.i = i20;
                        int iU = i20 | jx2Var.u();
                        this.i = iU;
                        if (iU == 2147385345 || iU == -25230976 || iU == 536864768 || iU == -14745368) {
                            i = 1;
                        } else if (iU == 1683496997 || iU == 622876772) {
                            i = 2;
                        } else if (iU == 1078008818 || iU == -233094848) {
                            i = 3;
                        } else {
                            i = (iU == 1908687592 || iU == -398277519) ? 4 : 0;
                        }
                        this.m = i;
                        if (i != 0) {
                            byte[] bArr = jx2Var2.a;
                            bArr[0] = (byte) ((iU >> 24) & 255);
                            bArr[1] = (byte) ((iU >> 16) & 255);
                            bArr[2] = (byte) ((iU >> 8) & 255);
                            bArr[3] = (byte) (iU & 255);
                            this.h = 4;
                            this.i = 0;
                            if (i != 3 && i != 4) {
                                if (i == 1) {
                                    this.g = 1;
                                } else {
                                    this.g = 2;
                                }
                            }
                            this.g = 4;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (a(jx2Var, jx2Var2.a, 18)) {
                        byte[] bArr2 = jx2Var2.a;
                        if (this.k == null) {
                            String str = this.e;
                            j70 j70VarB = ig5.b(bArr2);
                            j70VarB.t(60);
                            int i21 = ig5.c[j70VarB.i(6)];
                            int i22 = ig5.d[j70VarB.i(4)];
                            int i23 = j70VarB.i(5);
                            int i24 = i23 >= 29 ? -1 : (ig5.e[i23] * 1000) / 2;
                            j70VarB.t(10);
                            int i25 = i21 + (j70VarB.i(2) > 0 ? 1 : 0);
                            lc1 lc1Var = new lc1();
                            lc1Var.a = str;
                            lc1Var.l = nl2.n("audio/vnd.dts");
                            lc1Var.g = i24;
                            lc1Var.z = i25;
                            lc1Var.A = i22;
                            lc1Var.p = null;
                            lc1Var.d = this.c;
                            lc1Var.f = this.d;
                            mc1 mc1Var = new mc1(lc1Var);
                            this.k = mc1Var;
                            this.f.d(mc1Var);
                        }
                        byte b5 = bArr2[0];
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i6 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b4 = bArr2[9];
                            } else if (b5 != 31) {
                                i2 = ((bArr2[5] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b = bArr2[7];
                            } else {
                                i6 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                b4 = bArr2[8];
                            }
                            i3 = (i6 | ((b4 & 60) >> 2)) + 1;
                            z = true;
                            if (z) {
                                i3 = (i3 * 16) / 14;
                            }
                            this.l = i3;
                            if (b5 != -2) {
                                if (b5 != -1) {
                                    i4 = (bArr2[4] & 7) << 4;
                                    b3 = bArr2[7];
                                } else if (b5 != 31) {
                                    i4 = (bArr2[4] & 1) << 6;
                                    b2 = bArr2[5];
                                } else {
                                    i4 = (bArr2[5] & 7) << 4;
                                    b3 = bArr2[6];
                                }
                                i5 = b3 & 60;
                                this.j = ex2.d(lw4.W(this.k.B, (((i5 >> 2) | i4) + 1) * 32));
                                jx2Var2.G(0);
                                this.f.b(jx2Var2, 18, 0);
                                this.g = 6;
                            } else {
                                i4 = (bArr2[5] & 1) << 6;
                                b2 = bArr2[4];
                            }
                            i5 = b2 & 252;
                            this.j = ex2.d(lw4.W(this.k.B, (((i5 >> 2) | i4) + 1) * 32));
                            jx2Var2.G(0);
                            this.f.b(jx2Var2, 18, 0);
                            this.g = 6;
                        } else {
                            i2 = ((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4);
                            b = bArr2[6];
                        }
                        i3 = (i2 | ((b & 240) >> 4)) + 1;
                        z = false;
                        if (z) {
                            i3 = (i3 * 16) / 14;
                        }
                        this.l = i3;
                        if (b5 != -2) {
                            if (b5 != -1) {
                                i4 = (bArr2[4] & 7) << 4;
                                b3 = bArr2[7];
                            } else if (b5 != 31) {
                                i4 = (bArr2[4] & 1) << 6;
                                b2 = bArr2[5];
                            } else {
                                i4 = (bArr2[5] & 7) << 4;
                                b3 = bArr2[6];
                            }
                            i5 = b3 & 60;
                            this.j = ex2.d(lw4.W(this.k.B, (((i5 >> 2) | i4) + 1) * 32));
                            jx2Var2.G(0);
                            this.f.b(jx2Var2, 18, 0);
                            this.g = 6;
                        } else {
                            i4 = (bArr2[5] & 1) << 6;
                            b2 = bArr2[4];
                        }
                        i5 = b2 & 252;
                        this.j = ex2.d(lw4.W(this.k.B, (((i5 >> 2) | i4) + 1) * 32));
                        jx2Var2.G(0);
                        this.f.b(jx2Var2, 18, 0);
                        this.g = 6;
                        break;
                    }
                    break;
                case 2:
                    if (a(jx2Var, jx2Var2.a, 7)) {
                        j70 j70VarB2 = ig5.b(jx2Var2.a);
                        j70VarB2.t(42);
                        this.n = j70VarB2.i(j70VarB2.h() ? 12 : 8) + 1;
                        this.g = 3;
                    }
                    break;
                case 3:
                    if (a(jx2Var, jx2Var2.a, this.n)) {
                        j70 j70VarB3 = ig5.b(jx2Var2.a);
                        j70VarB3.t(40);
                        int i26 = j70VarB3.i(2);
                        if (j70VarB3.h()) {
                            i7 = 20;
                            i8 = 12;
                        } else {
                            i7 = 16;
                            i8 = 8;
                        }
                        j70VarB3.t(i8);
                        int i27 = j70VarB3.i(i7) + 1;
                        boolean zH = j70VarB3.h();
                        if (zH) {
                            i9 = j70VarB3.i(2);
                            i10 = (j70VarB3.i(3) + 1) * 512;
                            if (j70VarB3.h()) {
                                j70VarB3.t(36);
                            }
                            int i28 = j70VarB3.i(3) + 1;
                            int i29 = j70VarB3.i(3) + 1;
                            if (i28 != 1 || i29 != 1) {
                                throw nx2.c("Multiple audio presentations or assets not supported");
                            }
                            int i30 = i26 + 1;
                            int i31 = j70VarB3.i(i30);
                            int i32 = 0;
                            while (i32 < i30) {
                                if (((i31 >> i32) & 1) == 1) {
                                    j70VarB3.t(i19);
                                }
                                i32++;
                                i19 = 8;
                            }
                            if (j70VarB3.h()) {
                                j70VarB3.t(2);
                                int i33 = (j70VarB3.i(2) + 1) << 2;
                                int i34 = j70VarB3.i(2) + 1;
                                for (int i35 = 0; i35 < i34; i35++) {
                                    j70VarB3.t(i33);
                                }
                            }
                        } else {
                            i9 = -1;
                            i10 = 0;
                        }
                        j70VarB3.t(i7);
                        j70VarB3.t(12);
                        if (zH) {
                            if (j70VarB3.h()) {
                                j70VarB3.t(4);
                            }
                            if (j70VarB3.h()) {
                                j70VarB3.t(24);
                            }
                            if (j70VarB3.h()) {
                                j70VarB3.u(j70VarB3.i(10) + 1);
                            }
                            j70VarB3.t(5);
                            i12 = ig5.f[j70VarB3.i(4)];
                            i11 = j70VarB3.i(8) + 1;
                        } else {
                            i11 = -1;
                            i12 = -2147483647;
                        }
                        if (zH) {
                            if (i9 == 0) {
                                i13 = 32000;
                            } else if (i9 == 1) {
                                i13 = 44100;
                            } else {
                                if (i9 != 2) {
                                    throw nx2.a(null, "Unsupported reference clock code in DTS HD header: " + i9);
                                }
                                i13 = 48000;
                            }
                            int i36 = lw4.a;
                            jY = lw4.Y(i10, 1000000L, i13, RoundingMode.FLOOR);
                        } else {
                            jY = -9223372036854775807L;
                        }
                        c(new f(i11, i12, i27, jY, "audio/vnd.dts.hd;profile=lbr"));
                        this.l = i27;
                        this.j = jY == -9223372036854775807L ? 0L : jY;
                        jx2Var2.G(0);
                        this.f.b(jx2Var2, this.n, 0);
                        this.g = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (a(jx2Var, jx2Var2.a, 6)) {
                        j70 j70VarB4 = ig5.b(jx2Var2.a);
                        j70VarB4.t(32);
                        int iC = ig5.c(j70VarB4, ig5.k) + 1;
                        this.o = iC;
                        int i37 = this.h;
                        if (i37 > iC) {
                            int i38 = i37 - iC;
                            this.h = i37 - i38;
                            jx2Var.G(jx2Var.b - i38);
                        }
                        this.g = 5;
                    }
                    break;
                case 5:
                    if (a(jx2Var, jx2Var2.a, this.o)) {
                        byte[] bArr3 = jx2Var2.a;
                        j70 j70VarB5 = ig5.b(bArr3);
                        int i39 = j70VarB5.i(32) == 1078008818 ? 1 : 0;
                        int iC2 = ig5.c(j70VarB5, ig5.g);
                        int i40 = iC2 + 1;
                        if (i39 == 0) {
                            jY2 = -9223372036854775807L;
                            i14 = -2147483647;
                        } else {
                            if (!j70VarB5.h()) {
                                throw nx2.c("Only supports full channel mask-based audio presentation");
                            }
                            int i41 = iC2 - 1;
                            int i42 = ((bArr3[i41] << 8) & 65535) | (bArr3[iC2] & 255);
                            int i43 = lw4.a;
                            int i44 = 65535;
                            for (int i45 = 0; i45 < i41; i45++) {
                                byte b6 = bArr3[i45];
                                int i46 = (((i44 >> 12) & 255) ^ ((b6 & 255) >> 4)) & 255;
                                int i47 = (i44 << 4) & 65535;
                                int[] iArr = lw4.o;
                                int i48 = (iArr[i46] ^ i47) & 65535;
                                i44 = (((i48 << 4) & 65535) ^ iArr[((b6 & 15) ^ ((i48 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i42 != i44) {
                                throw nx2.a(null, "CRC check failed");
                            }
                            int i49 = j70VarB5.i(2);
                            if (i49 != 0) {
                                if (i49 == 1) {
                                    i16 = 480;
                                } else {
                                    if (i49 != 2) {
                                        throw nx2.a(null, "Unsupported base duration index in DTS UHD header: " + i49);
                                    }
                                    i16 = 384;
                                }
                                i15 = 3;
                            } else {
                                i15 = 3;
                                i16 = 512;
                            }
                            int i50 = (j70VarB5.i(i15) + 1) * i16;
                            int i51 = j70VarB5.i(2);
                            if (i51 == 0) {
                                i17 = 32000;
                            } else if (i51 == 1) {
                                i17 = 44100;
                            } else {
                                if (i51 != 2) {
                                    throw nx2.a(null, "Unsupported clock rate index in DTS UHD header: " + i51);
                                }
                                i17 = 48000;
                            }
                            if (j70VarB5.h()) {
                                j70VarB5.t(36);
                            }
                            int i52 = i17 * (1 << j70VarB5.i(2));
                            jY2 = lw4.Y(i50, 1000000L, i17, RoundingMode.FLOOR);
                            i14 = i52;
                        }
                        int iC3 = 0;
                        for (int i53 = 0; i53 < i39; i53++) {
                            iC3 += ig5.c(j70VarB5, ig5.h);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i39 != 0) {
                            atomicInteger.set(ig5.c(j70VarB5, ig5.i));
                        }
                        int iC4 = iC3 + (atomicInteger.get() != 0 ? ig5.c(j70VarB5, ig5.j) : 0) + i40;
                        long j = jY2;
                        f fVar = new f(2, i14, iC4, j, "audio/vnd.dts.uhd;profile=p2");
                        if (this.m == 3) {
                            c(fVar);
                        }
                        this.l = iC4;
                        this.j = j == -9223372036854775807L ? 0L : j;
                        jx2Var2.G(0);
                        this.f.b(jx2Var2, this.o, 0);
                        this.g = 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(jx2Var.a(), this.l - this.h);
                    this.f.b(jx2Var, iMin, 0);
                    int i54 = this.h + iMin;
                    this.h = i54;
                    if (i54 == this.l) {
                        r26.g(this.p != -9223372036854775807L);
                        this.f.a(this.p, this.m == 4 ? 0 : 1, this.l, 0, null);
                        this.p += this.j;
                        this.g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public final void c(f fVar) {
        int i = fVar.b;
        String str = fVar.a;
        int i2 = fVar.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        mc1 mc1Var = this.k;
        if (mc1Var != null && i2 == mc1Var.A && i == mc1Var.B && str.equals(mc1Var.m)) {
            return;
        }
        mc1 mc1Var2 = this.k;
        lc1 lc1Var = mc1Var2 == null ? new lc1() : mc1Var2.a();
        lc1Var.a = this.e;
        lc1Var.l = nl2.n(str);
        lc1Var.z = i2;
        lc1Var.A = i;
        lc1Var.d = this.c;
        lc1Var.f = this.d;
        mc1 mc1Var3 = new mc1(lc1Var);
        this.k = mc1Var3;
        this.f.d(mc1Var3);
    }

    @Override // defpackage.e11
    public final void d() {
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.p = -9223372036854775807L;
        this.b.set(0);
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.p = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.e = cl4Var.e;
        cl4Var.b();
        this.f = w71Var.z(cl4Var.d, 1);
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
    }
}
