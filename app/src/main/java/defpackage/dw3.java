package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dw3 extends ds {
    public final int f0;
    public final mc1 g0;
    public long h0;
    public boolean i0;

    public dw3(bn0 bn0Var, in0 in0Var, mc1 mc1Var, int i, Object obj, long j, long j2, long j3, int i2, mc1 mc1Var2) {
        super(bn0Var, in0Var, mc1Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f0 = i2;
        this.g0 = mc1Var2;
    }

    @Override // defpackage.ma2
    public final boolean b() {
        return this.i0;
    }

    @Override // defpackage.x52
    public final void load() {
        k04 k04Var = this.Z;
        sp5 sp5Var = this.d0;
        r26.h(sp5Var);
        for (mo3 mo3Var : (mo3[]) sp5Var.S) {
            if (mo3Var.F != 0) {
                mo3Var.F = 0L;
                mo3Var.z = true;
            }
        }
        dj4 dj4VarN = sp5Var.n(this.f0);
        dj4VarN.d(this.g0);
        try {
            long jE = k04Var.e(this.S.c(this.h0));
            if (jE != -1) {
                jE += this.h0;
            }
            mq0 mq0Var = new mq0(this.Z, this.h0, jE);
            for (int iC = 0; iC != -1; iC = dj4VarN.c(mq0Var, Integer.MAX_VALUE, true)) {
                this.h0 += (long) iC;
            }
            dj4VarN.a(this.X, 1, (int) this.h0, 0, null);
            q86.c(k04Var);
            this.i0 = true;
        } catch (Throwable th) {
            q86.c(k04Var);
            throw th;
        }
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
    }
}
