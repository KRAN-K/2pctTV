package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ry implements e02 {
    public static final ry a = new ry();
    public static final pa3 b = new pa3("kotlin.Byte", na3.c);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return Byte.valueOf(zn0Var.y());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
