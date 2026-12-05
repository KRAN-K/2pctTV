package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sz0 implements e02 {
    public static final sz0 a = new sz0();
    public static final pa3 b = new pa3("kotlin.time.Duration", na3.j);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        int i = qz0.U;
        String strR = zn0Var.r();
        xv1.f(strR, "value");
        try {
            return new qz0(w96.a(strR));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(cd2.p("Invalid ISO duration string format: '", strR, "'."), e);
        }
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
