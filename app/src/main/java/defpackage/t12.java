package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t12 implements e11 {
    public final String a;
    public final int b;
    public final jx2 c;
    public final j70 d;
    public dj4 e;
    public String f;
    public mc1 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public t12(String str, int i) {
        this.a = str;
        this.b = i;
        jx2 jx2Var = new jx2(1024);
        this.c = jx2Var;
        byte[] bArr = jx2Var.a;
        this.d = new j70(bArr, bArr.length);
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.e11
    public final void b(jx2 jx2Var) throws nx2 {
        int i;
        int i2;
        boolean zH;
        r26.h(this.e);
        while (jx2Var.a() > 0) {
            int i3 = this.h;
            if (i3 != 0) {
                if (i3 != 1) {
                    jx2 jx2Var2 = this.c;
                    j70 j70Var = this.d;
                    if (i3 == 2) {
                        int iU = ((this.k & (-225)) << 8) | jx2Var.u();
                        this.j = iU;
                        if (iU > jx2Var2.a.length) {
                            jx2Var2.D(iU);
                            byte[] bArr = jx2Var2.a;
                            j70Var.getClass();
                            j70Var.o(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = 3;
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(jx2Var.a(), this.j - this.i);
                        jx2Var.e(this.i, j70Var.b, iMin);
                        int i4 = this.i + iMin;
                        this.i = i4;
                        if (i4 == this.j) {
                            j70Var.q(0);
                            if (j70Var.h()) {
                                if (this.m) {
                                }
                                this.h = 0;
                            } else {
                                this.m = true;
                                int i5 = j70Var.i(1);
                                int i6 = i5 == 1 ? j70Var.i(1) : 0;
                                this.n = i6;
                                if (i6 != 0) {
                                    throw nx2.a(null, null);
                                }
                                if (i5 == 1) {
                                    j70Var.i((j70Var.i(2) + 1) * 8);
                                }
                                if (!j70Var.h()) {
                                    throw nx2.a(null, null);
                                }
                                this.o = j70Var.i(6);
                                int i7 = j70Var.i(4);
                                int i8 = j70Var.i(3);
                                if (i7 != 0 || i8 != 0) {
                                    throw nx2.a(null, null);
                                }
                                if (i5 == 0) {
                                    int iG = j70Var.g();
                                    int iB = j70Var.b();
                                    f fVarD = s55.d(j70Var, true);
                                    this.v = fVarD.a;
                                    this.s = fVarD.b;
                                    this.u = fVarD.c;
                                    int iB2 = iB - j70Var.b();
                                    j70Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    j70Var.j(iB2, bArr2);
                                    lc1 lc1Var = new lc1();
                                    lc1Var.a = this.f;
                                    lc1Var.l = nl2.n("audio/mp4a-latm");
                                    lc1Var.i = this.v;
                                    lc1Var.z = this.u;
                                    lc1Var.A = this.s;
                                    lc1Var.o = Collections.singletonList(bArr2);
                                    lc1Var.d = this.a;
                                    lc1Var.f = this.b;
                                    mc1 mc1Var = new mc1(lc1Var);
                                    if (!mc1Var.equals(this.g)) {
                                        this.g = mc1Var;
                                        this.t = 1024000000 / ((long) mc1Var.B);
                                        this.e.d(mc1Var);
                                    }
                                } else {
                                    int i9 = j70Var.i((j70Var.i(2) + 1) * 8);
                                    int iB3 = j70Var.b();
                                    f fVarD2 = s55.d(j70Var, true);
                                    this.v = fVarD2.a;
                                    this.s = fVarD2.b;
                                    this.u = fVarD2.c;
                                    j70Var.t(i9 - (iB3 - j70Var.b()));
                                }
                                int i10 = j70Var.i(3);
                                this.p = i10;
                                if (i10 == 0) {
                                    j70Var.t(8);
                                } else if (i10 == 1) {
                                    j70Var.t(9);
                                } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                                    j70Var.t(6);
                                } else {
                                    if (i10 != 6 && i10 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    j70Var.t(1);
                                }
                                boolean zH2 = j70Var.h();
                                this.q = zH2;
                                this.r = 0L;
                                if (zH2) {
                                    if (i5 == 1) {
                                        this.r = j70Var.i((j70Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = j70Var.h();
                                            this.r = (this.r << 8) + ((long) j70Var.i(8));
                                        } while (zH);
                                    }
                                }
                                if (j70Var.h()) {
                                    j70Var.t(8);
                                }
                            }
                            if (this.n != 0) {
                                throw nx2.a(null, null);
                            }
                            if (this.o != 0) {
                                throw nx2.a(null, null);
                            }
                            if (this.p != 0) {
                                throw nx2.a(null, null);
                            }
                            int i11 = 0;
                            do {
                                i = j70Var.i(8);
                                i11 += i;
                            } while (i == 255);
                            int iG2 = j70Var.g();
                            if ((iG2 & 7) == 0) {
                                jx2Var2.G(iG2 >> 3);
                                i2 = 0;
                            } else {
                                j70Var.j(i11 * 8, jx2Var2.a);
                                i2 = 0;
                                jx2Var2.G(0);
                            }
                            this.e.b(jx2Var2, i11, i2);
                            r26.g(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i11, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                j70Var.t((int) this.r);
                            }
                            this.h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iU2 = jx2Var.u();
                    if ((iU2 & 224) == 224) {
                        this.k = iU2;
                        this.h = 2;
                    } else if (iU2 != 86) {
                        this.h = 0;
                    }
                }
            } else if (jx2Var.u() == 86) {
                this.h = 1;
            }
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.h = 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.e = w71Var.z(cl4Var.d, 1);
        cl4Var.b();
        this.f = cl4Var.e;
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
    }
}
