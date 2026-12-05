package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mn3 extends w76 {
    @Override // defpackage.w76
    public final void c(dv3 dv3Var, float f, float f2) {
        dv3Var.d(0.0f, f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        zu3 zu3Var = new zu3(0.0f, 0.0f, f3, f3);
        zu3Var.f = 180.0f;
        zu3Var.g = 90.0f;
        dv3Var.g.add(zu3Var);
        xu3 xu3Var = new xu3(zu3Var);
        dv3Var.a(180.0f);
        dv3Var.h.add(xu3Var);
        dv3Var.e = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        double d = 270.0f;
        dv3Var.c = (((float) Math.cos(Math.toRadians(d))) * f5) + f4;
        dv3Var.d = (f5 * ((float) Math.sin(Math.toRadians(d)))) + f4;
    }
}
