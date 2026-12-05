package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s82 extends v01 {
    public final float v0;

    public s82(float f) {
        super(0);
        this.v0 = f - 0.001f;
    }

    @Override // defpackage.v01
    public final void m(float f, float f2, float f3, dv3 dv3Var) {
        double d = this.v0;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        dv3Var.d(f2 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        dv3Var.c(f2, (float) (-((Math.sqrt(2.0d) * d) - d)));
        dv3Var.c(f2 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
