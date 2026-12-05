package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 implements pm3 {
    public final long b;
    public final pm3 c;

    public wb4(long j, pm3 pm3Var) {
        n26.a("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = pm3Var;
    }

    @Override // defpackage.pm3
    public final long a() {
        return this.b;
    }

    @Override // defpackage.pm3
    public final om3 b(h30 h30Var) {
        om3 om3VarB = this.c.b(h30Var);
        long j = this.b;
        return (j <= 0 || h30Var.b < j - om3VarB.a) ? om3VarB : om3.d;
    }
}
