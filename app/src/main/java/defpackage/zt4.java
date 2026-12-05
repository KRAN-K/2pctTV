package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zt4 implements e02 {
    public static final zt4 a = new zt4();
    public static final nu1 b = s72.a(nv1.a, "kotlin.UInt");

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return new vt4(zn0Var.o(b).k());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
