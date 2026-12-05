package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q80 implements e02 {
    public static final q80 a = new q80();
    public static final pa3 b = new pa3("kotlin.Char", na3.d);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return Character.valueOf(zn0Var.d());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
