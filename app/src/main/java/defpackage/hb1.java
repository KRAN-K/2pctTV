package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hb1 implements e02 {
    public static final hb1 a = new hb1();
    public static final pa3 b = new pa3("kotlin.Float", na3.f);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return Float.valueOf(zn0Var.A());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
