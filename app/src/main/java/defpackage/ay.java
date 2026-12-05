package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ay implements dj4 {
    public final int a;
    public final mc1 b;
    public final sv0 c = new sv0();
    public mc1 d;
    public dj4 e;
    public long f;

    public ay(int i, int i2, mc1 mc1Var) {
        this.a = i2;
        this.b = mc1Var;
    }

    @Override // defpackage.dj4
    public final void a(long j, int i, int i2, int i3, cj4 cj4Var) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        dj4 dj4Var = this.e;
        int i4 = lw4.a;
        dj4Var.a(j, i, i2, i3, cj4Var);
    }

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        dj4 dj4Var = this.e;
        int i3 = lw4.a;
        dj4Var.b(jx2Var, i, 0);
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) {
        dj4 dj4Var = this.e;
        int i2 = lw4.a;
        return dj4Var.c(um0Var, i, z);
    }

    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
        mc1 mc1Var2 = this.b;
        if (mc1Var2 != null) {
            mc1Var = mc1Var.d(mc1Var2);
        }
        this.d = mc1Var;
        dj4 dj4Var = this.e;
        int i = lw4.a;
        dj4Var.d(mc1Var);
    }
}
