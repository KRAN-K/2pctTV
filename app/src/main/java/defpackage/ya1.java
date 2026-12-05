package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 implements u71 {
    public w71 e;
    public dj4 f;
    public zk2 h;
    public bb1 i;
    public int j;
    public int k;
    public xa1 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final jx2 b = new jx2(new byte[32768], 0);
    public final boolean c = false;
    public final za1 d = new za1();
    public int g = 0;

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        bb1 bb1Var;
        vq3 cnVar;
        long j;
        long j2;
        boolean zA;
        int i = this.g;
        boolean z = true;
        int i2 = 0;
        if (i == 0) {
            boolean z2 = !this.c;
            v71Var.q();
            long jK = v71Var.k();
            zk2 zk2VarF = bb6.f(v71Var, z2);
            v71Var.s((int) (v71Var.k() - jK));
            this.h = zk2VarF;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (i == 1) {
            v71Var.d(0, bArr, bArr.length);
            v71Var.q();
            this.g = 2;
            return 0;
        }
        int i3 = 4;
        int i4 = 3;
        if (i == 2) {
            jx2 jx2Var = new jx2(4);
            v71Var.readFully(jx2Var.a, 0, 4);
            if (jx2Var.w() != 1716281667) {
                throw nx2.a(null, "Failed to read FLAC stream marker.");
            }
            this.g = 3;
            return 0;
        }
        int i5 = 7;
        int i6 = 6;
        if (i == 3) {
            int i7 = 0;
            bb1 bb1Var2 = this.i;
            boolean z3 = false;
            while (!z3) {
                v71Var.q();
                byte[] bArr2 = new byte[i3];
                j70 j70Var = new j70(bArr2, i3);
                int i8 = i7;
                v71Var.d(i8, bArr2, i3);
                boolean zH = j70Var.h();
                int i9 = j70Var.i(i5);
                int i10 = j70Var.i(24) + i3;
                if (i9 == 0) {
                    byte[] bArr3 = new byte[38];
                    v71Var.readFully(bArr3, i8, 38);
                    bb1Var2 = new bb1(bArr3, i3);
                } else {
                    if (bb1Var2 == null) {
                        throw new IllegalArgumentException();
                    }
                    zk2 zk2Var = bb1Var2.l;
                    if (i9 == i4) {
                        jx2 jx2Var2 = new jx2(i10);
                        v71Var.readFully(jx2Var2.a, i8, i10);
                        bb1Var2 = new bb1(bb1Var2.a, bb1Var2.b, bb1Var2.c, bb1Var2.d, bb1Var2.e, bb1Var2.g, bb1Var2.h, bb1Var2.j, bb6.g(jx2Var2), bb1Var2.l);
                    } else {
                        if (i9 == i3) {
                            jx2 jx2Var3 = new jx2(i10);
                            v71Var.readFully(jx2Var3.a, 0, i10);
                            jx2Var3.H(i3);
                            zk2 zk2VarB = xc6.b(Arrays.asList(xc6.c(jx2Var3, false, false).R));
                            if (zk2Var != null) {
                                zk2VarB = zk2Var.e(zk2VarB);
                            }
                            bb1Var = new bb1(bb1Var2.a, bb1Var2.b, bb1Var2.c, bb1Var2.d, bb1Var2.e, bb1Var2.g, bb1Var2.h, bb1Var2.j, bb1Var2.k, zk2VarB);
                        } else if (i9 == i6) {
                            jx2 jx2Var4 = new jx2(i10);
                            v71Var.readFully(jx2Var4.a, 0, i10);
                            jx2Var4.H(4);
                            zk2 zk2Var2 = new zk2(st1.q(ny2.d(jx2Var4)));
                            if (zk2Var != null) {
                                zk2Var2 = zk2Var.e(zk2Var2);
                            }
                            bb1Var = new bb1(bb1Var2.a, bb1Var2.b, bb1Var2.c, bb1Var2.d, bb1Var2.e, bb1Var2.g, bb1Var2.h, bb1Var2.j, bb1Var2.k, zk2Var2);
                        } else {
                            v71Var.s(i10);
                        }
                        bb1Var2 = bb1Var;
                    }
                }
                int i11 = lw4.a;
                this.i = bb1Var2;
                z3 = zH;
                i3 = 4;
                i4 = 3;
                i5 = 7;
                i6 = 6;
                i7 = 0;
            }
            this.i.getClass();
            this.j = Math.max(this.i.c, 6);
            dj4 dj4Var = this.f;
            int i12 = lw4.a;
            dj4Var.d(this.i.c(bArr, this.h));
            this.g = 4;
            return 0;
        }
        long j3 = 0;
        if (i == 4) {
            v71Var.q();
            jx2 jx2Var5 = new jx2(2);
            v71Var.d(0, jx2Var5.a, 2);
            int iA = jx2Var5.A();
            if ((iA >> 2) != 16382) {
                v71Var.q();
                throw nx2.a(null, "First frame does not start with sync code.");
            }
            v71Var.q();
            this.k = iA;
            w71 w71Var = this.e;
            int i13 = lw4.a;
            long position = v71Var.getPosition();
            long length = v71Var.getLength();
            this.i.getClass();
            bb1 bb1Var3 = this.i;
            if (bb1Var3.k != null) {
                cnVar = new cn(bb1Var3, position, 1);
                i2 = 0;
            } else if (length == -1 || bb1Var3.j <= 0) {
                i2 = 0;
                cnVar = new cn(bb1Var3.b());
            } else {
                int i14 = this.k;
                int i15 = bb1Var3.c;
                l7 l7Var = new l7(bb1Var3, 22);
                wa1 wa1Var = new wa1(bb1Var3, i14);
                long jB = bb1Var3.b();
                long j4 = bb1Var3.j;
                int i16 = bb1Var3.d;
                if (i16 > 0) {
                    j = ((((long) i16) + ((long) i15)) / 2) + 1;
                } else {
                    int i17 = bb1Var3.a;
                    j = 64 + (((((i17 != bb1Var3.b || i17 <= 0) ? 4096L : i17) * ((long) bb1Var3.g)) * ((long) bb1Var3.h)) / 8);
                }
                xa1 xa1Var = new xa1(l7Var, wa1Var, jB, j4, position, length, j, Math.max(6, i15));
                this.l = xa1Var;
                cnVar = xa1Var.a;
            }
            w71Var.A(cnVar);
            this.g = 5;
            return i2;
        }
        if (i != 5) {
            throw new IllegalStateException();
        }
        this.f.getClass();
        this.i.getClass();
        xa1 xa1Var2 = this.l;
        if (xa1Var2 != null && xa1Var2.c != null) {
            return xa1Var2.b(v71Var, za1Var);
        }
        if (this.n == -1) {
            bb1 bb1Var4 = this.i;
            v71Var.q();
            v71Var.l(1);
            byte[] bArr4 = new byte[1];
            v71Var.d(0, bArr4, 1);
            boolean z4 = (bArr4[0] & 1) == 1;
            v71Var.l(2);
            i5 = z4 ? 7 : 6;
            jx2 jx2Var6 = new jx2(i5);
            byte[] bArr5 = jx2Var6.a;
            int i18 = 0;
            while (i18 < i5) {
                int iM = v71Var.m(i18, bArr5, i5 - i18);
                if (iM == -1) {
                    break;
                }
                i18 += iM;
            }
            jx2Var6.F(i18);
            v71Var.q();
            try {
                long jB2 = jx2Var6.B();
                if (!z4) {
                    jB2 *= (long) bb1Var4.b;
                }
                j3 = jB2;
            } catch (NumberFormatException unused) {
                z = false;
            }
            if (!z) {
                throw nx2.a(null, null);
            }
            this.n = j3;
        } else {
            jx2 jx2Var7 = this.b;
            int i19 = jx2Var7.c;
            if (i19 < 32768) {
                int i20 = v71Var.read(jx2Var7.a, i19, 32768 - i19);
                z = i20 == -1;
                if (!z) {
                    jx2Var7.F(i19 + i20);
                } else if (jx2Var7.a() == 0) {
                    long j5 = this.n * 1000000;
                    bb1 bb1Var5 = this.i;
                    int i21 = lw4.a;
                    this.f.a(j5 / ((long) bb1Var5.e), 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z = false;
            }
            int i22 = jx2Var7.b;
            int i23 = this.m;
            int i24 = this.j;
            if (i23 < i24) {
                jx2Var7.H(Math.min(i24 - i23, jx2Var7.a()));
            }
            this.i.getClass();
            int i25 = jx2Var7.b;
            while (true) {
                int i26 = jx2Var7.c - 16;
                za1 za1Var2 = this.d;
                if (i25 > i26) {
                    if (z) {
                        while (true) {
                            int i27 = jx2Var7.c;
                            if (i25 <= i27 - this.j) {
                                jx2Var7.G(i25);
                                try {
                                    zA = za6.a(jx2Var7, this.i, this.k, za1Var2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zA = false;
                                }
                                if (jx2Var7.b > jx2Var7.c) {
                                    zA = false;
                                }
                                if (zA) {
                                    jx2Var7.G(i25);
                                    j2 = za1Var2.a;
                                    break;
                                }
                                i25++;
                            } else {
                                jx2Var7.G(i27);
                            }
                        }
                    } else {
                        jx2Var7.G(i25);
                    }
                    j2 = -1;
                    break;
                }
                jx2Var7.G(i25);
                if (za6.a(jx2Var7, this.i, this.k, za1Var2)) {
                    jx2Var7.G(i25);
                    j2 = za1Var2.a;
                    break;
                }
                i25++;
            }
            int i28 = jx2Var7.b - i22;
            jx2Var7.G(i22);
            this.f.b(jx2Var7, i28, 0);
            int i29 = this.m + i28;
            this.m = i29;
            if (j2 != -1) {
                long j6 = this.n * 1000000;
                bb1 bb1Var6 = this.i;
                int i30 = lw4.a;
                this.f.a(j6 / ((long) bb1Var6.e), 1, i29, 0, null);
                this.m = 0;
                this.n = j2;
            }
            if (jx2Var7.a() < 16) {
                int iA2 = jx2Var7.a();
                byte[] bArr6 = jx2Var7.a;
                System.arraycopy(bArr6, jx2Var7.b, bArr6, 0, iA2);
                jx2Var7.G(0);
                jx2Var7.F(iA2);
            }
        }
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        bb6.f(v71Var, false);
        jx2 jx2Var = new jx2(4);
        ((mq0) v71Var).j(jx2Var.a, 0, 4, false);
        return jx2Var.w() == 1716281667;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            xa1 xa1Var = this.l;
            if (xa1Var != null) {
                xa1Var.d(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.D(0);
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.e = w71Var;
        this.f = w71Var.z(0, 1);
        w71Var.r();
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
