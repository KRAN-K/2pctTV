package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vu implements e02 {
    public static final vu a = new vu();
    public static final pa3 b = new pa3("kotlin.Boolean", na3.b);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return Boolean.valueOf(zn0Var.c());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
