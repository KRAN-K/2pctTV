package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ms implements g73 {
    public final int S;
    public uj3 U;
    public int V;
    public c73 W;
    public yb0 X;
    public int Y;
    public no3 Z;
    public mc1[] a0;
    public long b0;
    public long c0;
    public boolean e0;
    public boolean f0;
    public ws0 h0;
    public final Object R = new Object();
    public final rt0 T = new rt0(9, false);
    public long d0 = Long.MIN_VALUE;
    public qb4 g0 = qb4.EMPTY;

    public ms(int i) {
        this.S = i;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean m(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public abstract int B(mc1 mc1Var);

    public int C() {
        return 0;
    }

    public final q61 d(Throwable th, mc1 mc1Var, boolean z, int i) {
        int iB;
        if (mc1Var == null || this.f0) {
            iB = 4;
        } else {
            this.f0 = true;
            try {
                iB = B(mc1Var) & 7;
                this.f0 = false;
            } catch (q61 unused) {
                this.f0 = false;
                iB = 4;
            } catch (Throwable th2) {
                this.f0 = false;
                throw th2;
            }
        }
        return new q61(1, th, i, g(), this.V, mc1Var, mc1Var == null ? 4 : iB, z);
    }

    public oa2 f() {
        return null;
    }

    public abstract String g();

    public final boolean h() {
        return this.d0 == Long.MIN_VALUE;
    }

    public abstract boolean i();

    public abstract boolean n();

    public abstract void o();

    public abstract void q(long j, boolean z);

    public abstract void v(mc1[] mc1VarArr, long j, long j2);

    public final int w(rt0 rt0Var, io0 io0Var, int i) {
        no3 no3Var = this.Z;
        no3Var.getClass();
        int iL = no3Var.l(rt0Var, io0Var, i);
        if (iL == -4) {
            if (io0Var.c(4)) {
                this.d0 = Long.MIN_VALUE;
                return this.e0 ? -4 : -3;
            }
            long j = io0Var.X + this.b0;
            io0Var.X = j;
            this.d0 = Math.max(this.d0, j);
            return iL;
        }
        if (iL == -5) {
            mc1 mc1Var = (mc1) rt0Var.T;
            mc1Var.getClass();
            long j2 = mc1Var.r;
            if (j2 != Long.MAX_VALUE) {
                lc1 lc1VarA = mc1Var.a();
                lc1VarA.q = j2 + this.b0;
                rt0Var.T = new mc1(lc1VarA);
            }
        }
        return iL;
    }

    public abstract void x(long j, long j2);

    public final void y(mc1[] mc1VarArr, no3 no3Var, long j, long j2, aj2 aj2Var) {
        r26.g(!this.e0);
        this.Z = no3Var;
        if (this.d0 == Long.MIN_VALUE) {
            this.d0 = j;
        }
        this.a0 = mc1VarArr;
        this.b0 = j2;
        v(mc1VarArr, j, j2);
    }

    public final void z() {
        r26.g(this.Y == 0);
        this.T.p();
        s();
    }

    public void e() {
    }

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void A(float f, float f2) {
    }

    @Override // defpackage.g73
    public void c(int i, Object obj) {
    }

    public void p(boolean z, boolean z2) {
    }
}
