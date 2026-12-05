package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jt2 extends v01 {
    public final s82 v0;
    public final float w0;

    public jt2(s82 s82Var, float f) {
        super(0);
        this.v0 = s82Var;
        this.w0 = f;
    }

    @Override // defpackage.v01
    public final boolean l() {
        return true;
    }

    @Override // defpackage.v01
    public final void m(float f, float f2, float f3, dv3 dv3Var) {
        this.v0.m(f, f2 - this.w0, f3, dv3Var);
    }
}
