package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qx1 {
    public static final px1 d = new px1(new zx1(false, true, "    ", false, "type", true, wa0.R), zj5.a);
    public final zx1 a;
    public final hl0 b;
    public final wt0 c = new wt0(0);

    public qx1(zx1 zx1Var, hl0 hl0Var) {
        this.a = zx1Var;
        this.b = hl0Var;
    }

    public final Object a(e02 e02Var, String str) {
        xv1.f(e02Var, "deserializer");
        xv1.f(str, "string");
        kj4 kj4Var = new kj4(str);
        Object objA = new o14(this, e75.OBJ, kj4Var, e02Var.getDescriptor()).a(e02Var);
        if (kj4Var.j() == 10) {
            return objA;
        }
        kj4.s(kj4Var, "Expected EOF after parsing, but had " + str.charAt(kj4Var.S - 1) + " instead", 0, null, 6);
        throw null;
    }
}
