package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yy1 implements e02 {
    public static final yy1 a = new yy1();
    public static final gs3 b = n66.c("kotlinx.serialization.json.JsonNull", hs3.c, new es3[0]);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        e65.a(zn0Var);
        if (zn0Var.u()) {
            throw new fy1("Expected 'null' literal");
        }
        return wy1.INSTANCE;
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
