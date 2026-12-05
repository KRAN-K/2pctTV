package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jo5 extends gq5 {
    public final long h;

    public jo5(sm5 sm5Var, sb6 sb6Var, long j, int i) {
        super(sm5Var, "zwwnNjW/9dn+p0q/2u+mmA6XQB8+gtknmtJMKP3tBmoncBehPCILsKxRnck9yFjA", "vpqgk7W2OO4+emKKnTSxckIsP1c64LGVSWcdsnDvr3w=", sb6Var, i, 25);
        this.h = j;
    }

    @Override // defpackage.gq5
    public final void a() {
        long jLongValue = ((Long) this.e.invoke(null, null)).longValue();
        synchronized (this.d) {
            try {
                sb6 sb6Var = this.d;
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.T((uc5) sb6Var.S, jLongValue);
                long j = this.h;
                if (j != 0) {
                    sb6 sb6Var2 = this.d;
                    long j2 = jLongValue - j;
                    if (sb6Var2.T) {
                        sb6Var2.h();
                        sb6Var2.T = false;
                    }
                    uc5.p0((uc5) sb6Var2.S, j2);
                    sb6 sb6Var3 = this.d;
                    long j3 = this.h;
                    if (sb6Var3.T) {
                        sb6Var3.h();
                        sb6Var3.T = false;
                    }
                    uc5.s0((uc5) sb6Var3.S, j3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
