package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ku1 extends o90 {
    public final p90 a0;
    public sp5 b0;
    public long c0;
    public volatile boolean d0;

    public ku1(bn0 bn0Var, in0 in0Var, mc1 mc1Var, int i, Object obj, p90 p90Var) {
        super(bn0Var, in0Var, 2, mc1Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.a0 = p90Var;
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
        this.d0 = true;
    }

    @Override // defpackage.x52
    public final void load() {
        if (this.c0 == 0) {
            ((cy) this.a0).a(this.b0, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            in0 in0VarC = this.S.c(this.c0);
            k04 k04Var = this.Z;
            mq0 mq0Var = new mq0(k04Var, in0VarC.e, k04Var.e(in0VarC));
            while (!this.d0) {
                try {
                    int iD = ((cy) this.a0).R.d(mq0Var, cy.b0);
                    boolean z = false;
                    r26.g(iD != 1);
                    if (iD == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } catch (Throwable th) {
                    this.c0 = mq0Var.U - this.S.e;
                    throw th;
                }
            }
            this.c0 = mq0Var.U - this.S.e;
            q86.c(this.Z);
        } catch (Throwable th2) {
            q86.c(this.Z);
            throw th2;
        }
    }
}
