package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w14 implements e02 {
    public static final w14 a = new w14();
    public static final pa3 b = new pa3("kotlin.String", na3.j);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return zn0Var.r();
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
