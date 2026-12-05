package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ti0 extends ds {
    public final int f0;
    public final long g0;
    public final p90 h0;
    public long i0;
    public volatile boolean j0;
    public boolean k0;

    public ti0(bn0 bn0Var, in0 in0Var, mc1 mc1Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, p90 p90Var) {
        super(bn0Var, in0Var, mc1Var, i, obj, j, j2, j3, j4, j5);
        this.f0 = i2;
        this.g0 = j6;
        this.h0 = p90Var;
    }

    @Override // defpackage.ma2
    public final long a() {
        return this.a0 + ((long) this.f0);
    }

    @Override // defpackage.ma2
    public final boolean b() {
        return this.k0;
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
        this.j0 = true;
    }

    @Override // defpackage.x52
    public final void load() {
        sp5 sp5Var = this.d0;
        r26.h(sp5Var);
        if (this.i0 == 0) {
            long j = this.g0;
            for (mo3 mo3Var : (mo3[]) sp5Var.S) {
                if (mo3Var.F != j) {
                    mo3Var.F = j;
                    mo3Var.z = true;
                }
            }
            p90 p90Var = this.h0;
            long j2 = this.b0;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.g0;
            long j4 = this.c0;
            ((cy) p90Var).a(sp5Var, j3, j4 != -9223372036854775807L ? j4 - this.g0 : -9223372036854775807L);
        }
        try {
            in0 in0VarC = this.S.c(this.i0);
            k04 k04Var = this.Z;
            mq0 mq0Var = new mq0(k04Var, in0VarC.e, k04Var.e(in0VarC));
            while (!this.j0) {
                try {
                    int iD = ((cy) this.h0).R.d(mq0Var, cy.b0);
                    r26.g(iD != 1);
                    if (!(iD == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.i0 = mq0Var.U - this.S.e;
                    throw th;
                }
            }
            mc1 mc1Var = this.U;
            String str = mc1Var.l;
            int i = mc1Var.H;
            int i2 = mc1Var.I;
            if (nl2.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                dj4 dj4VarN = sp5Var.n(4);
                int i3 = i * i2;
                long j5 = (this.Y - this.X) / ((long) i3);
                for (int i4 = 1; i4 < i3; i4++) {
                    dj4VarN.b(new jx2(), 0, 0);
                    dj4VarN.a(((long) i4) * j5, 0, 0, 0, null);
                }
            }
            this.i0 = mq0Var.U - this.S.e;
            q86.c(this.Z);
            this.k0 = !this.j0;
        } catch (Throwable th2) {
            q86.c(this.Z);
            throw th2;
        }
    }
}
