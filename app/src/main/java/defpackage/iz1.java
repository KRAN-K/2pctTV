package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iz1 implements e02 {
    public static final iz1 a = new iz1();
    public static final gs3 b = n66.c("kotlinx.serialization.json.JsonPrimitive", na3.j, new es3[0]);

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        jy1 jy1VarG = e65.a(zn0Var).G();
        if (jy1VarG instanceof gz1) {
            return (gz1) jy1VarG;
        }
        throw a85.b("Unexpected JSON element, expected JsonPrimitive, had " + bi3.a(jy1VarG.getClass()), jy1VarG.toString(), -1);
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
