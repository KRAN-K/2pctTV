package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kt2 implements u71 {
    public w71 a;
    public h14 b;
    public boolean c;

    public final boolean a(v71 v71Var) {
        boolean zF;
        nt2 nt2Var = new nt2();
        if (nt2Var.a(v71Var, true) && (nt2Var.a & 2) == 2) {
            int iMin = Math.min(nt2Var.e, 8);
            jx2 jx2Var = new jx2(iMin);
            v71Var.d(0, jx2Var.a, iMin);
            jx2Var.G(0);
            if (jx2Var.a() >= 5 && jx2Var.u() == 127 && jx2Var.w() == 1179402563) {
                this.b = new ab1();
                return true;
            }
            jx2Var.G(0);
            try {
                zF = xc6.f(1, jx2Var, true);
            } catch (nx2 unused) {
                zF = false;
            }
            if (zF) {
                this.b = new k25();
            } else {
                jx2Var.G(0);
                if (nv2.e(jx2Var, nv2.o)) {
                    this.b = new nv2();
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        byte[] bArr;
        r26.h(this.a);
        if (this.b == null) {
            if (!a(v71Var)) {
                throw nx2.a(null, "Failed to determine bitstream type");
            }
            v71Var.q();
        }
        if (!this.c) {
            dj4 dj4VarZ = this.a.z(0, 1);
            this.a.r();
            h14 h14Var = this.b;
            h14Var.c = this.a;
            h14Var.b = dj4VarZ;
            h14Var.d(true);
            this.c = true;
        }
        h14 h14Var2 = this.b;
        mt2 mt2Var = h14Var2.a;
        r26.h(h14Var2.b);
        int i = lw4.a;
        int i2 = h14Var2.h;
        long j = -1;
        if (i2 != 0) {
            if (i2 == 1) {
                v71Var.s((int) h14Var2.f);
                h14Var2.h = 2;
                return 0;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            long jB = h14Var2.d.b(v71Var);
            if (jB >= 0) {
                za1Var.a = jB;
                return 1;
            }
            if (jB < -1) {
                h14Var2.a(-(jB + 2));
            }
            if (!h14Var2.l) {
                vq3 vq3VarM = h14Var2.d.m();
                r26.h(vq3VarM);
                h14Var2.c.A(vq3VarM);
                h14Var2.l = true;
            }
            if (h14Var2.k <= 0 && !mt2Var.b(v71Var)) {
                h14Var2.h = 3;
                return -1;
            }
            h14Var2.k = 0L;
            jx2 jx2Var = mt2Var.b;
            long jB2 = h14Var2.b(jx2Var);
            if (jB2 >= 0) {
                long j2 = h14Var2.g;
                if (j2 + jB2 >= h14Var2.e) {
                    long j3 = (j2 * 1000000) / ((long) h14Var2.i);
                    h14Var2.b.b(jx2Var, jx2Var.c, 0);
                    h14Var2.b.a(j3, 1, jx2Var.c, 0, null);
                    h14Var2.e = -1L;
                }
            }
            h14Var2.g += jB2;
            return 0;
        }
        while (true) {
            boolean zB = mt2Var.b(v71Var);
            jx2 jx2Var2 = mt2Var.b;
            if (!zB) {
                h14Var2.h = 3;
                return -1;
            }
            long position = v71Var.getPosition();
            long j4 = j;
            long j5 = h14Var2.f;
            h14Var2.k = position - j5;
            if (!h14Var2.c(jx2Var2, j5, h14Var2.j)) {
                mc1 mc1Var = (mc1) h14Var2.j.S;
                h14Var2.i = mc1Var.B;
                if (!h14Var2.m) {
                    h14Var2.b.d(mc1Var);
                    h14Var2.m = true;
                }
                bi biVar = (bi) h14Var2.j.T;
                if (biVar == null) {
                    if (v71Var.getLength() == j4) {
                        h14Var2.d = new hl0(29);
                    } else {
                        nt2 nt2Var = mt2Var.a;
                        h14Var2.d = new ur0(h14Var2, h14Var2.f, v71Var.getLength(), nt2Var.d + nt2Var.e, nt2Var.b, (nt2Var.a & 4) != 0);
                    }
                    h14Var2.h = 2;
                    bArr = jx2Var2.a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    jx2Var2.E(jx2Var2.c, Arrays.copyOf(bArr, Math.max(65025, jx2Var2.c)));
                    return 0;
                }
                h14Var2.d = biVar;
                h14Var2.h = 2;
                bArr = jx2Var2.a;
                if (bArr.length == 65025) {
                    return 0;
                }
                jx2Var2.E(jx2Var2.c, Arrays.copyOf(bArr, Math.max(65025, jx2Var2.c)));
                return 0;
            }
            h14Var2.f = v71Var.getPosition();
            j = j4;
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        try {
            return a(v71Var);
        } catch (nx2 unused) {
            return false;
        }
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        h14 h14Var = this.b;
        if (h14Var != null) {
            mt2 mt2Var = h14Var.a;
            nt2 nt2Var = mt2Var.a;
            nt2Var.a = 0;
            nt2Var.b = 0L;
            nt2Var.c = 0;
            nt2Var.d = 0;
            nt2Var.e = 0;
            mt2Var.b.D(0);
            mt2Var.c = -1;
            mt2Var.e = false;
            if (j == 0) {
                h14Var.d(!h14Var.l);
                return;
            }
            if (h14Var.h != 0) {
                long j3 = (((long) h14Var.i) * j2) / 1000000;
                h14Var.e = j3;
                ot2 ot2Var = h14Var.d;
                int i = lw4.a;
                ot2Var.u(j3);
                h14Var.h = 2;
            }
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.a = w71Var;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
