package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mv3 implements e02 {
    public static final mv3 a = new mv3();
    public static final pa3 b = new pa3("kotlin.Short", na3.i);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return Short.valueOf(zn0Var.z());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
