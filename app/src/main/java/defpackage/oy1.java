package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oy1 implements e02 {
    public static final oy1 a = new oy1();
    public static final gs3 b = n66.b("kotlinx.serialization.json.JsonElement", h83.b, new es3[0], jn1.T);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return e65.a(zn0Var).G();
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
