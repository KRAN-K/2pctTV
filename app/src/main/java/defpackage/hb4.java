package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hb4 implements no3 {
    public final no3 R;
    public final long S;

    public hb4(no3 no3Var, long j) {
        this.R = no3Var;
        this.S = j;
    }

    @Override // defpackage.no3
    public final void a() {
        this.R.a();
    }

    @Override // defpackage.no3
    public final boolean f() {
        return this.R.f();
    }

    @Override // defpackage.no3
    public final int k(long j) {
        return this.R.k(j - this.S);
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        int iL = this.R.l(rt0Var, io0Var, i);
        if (iL == -4) {
            io0Var.X += this.S;
        }
        return iL;
    }
}
