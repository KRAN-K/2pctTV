package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wr1 {
    public static final ds1 a;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static {
        Object size = new Size(640, 480);
        v01 v01Var = v01.S;
        Size size2 = qw3.b;
        wk3 wk3Var = new wk3();
        wk3Var.a = size2;
        wk3Var.b = 1;
        Object vk3Var = new vk3(v01Var, wk3Var);
        g10 g10Var = new g10(1);
        pl plVar = us1.s;
        co2 co2Var = g10Var.S;
        co2Var.m(plVar, size);
        co2Var.m(xv4.J, 1);
        co2Var.m(us1.n, 0);
        co2Var.m(us1.v, vk3Var);
        e01 e01Var = e01.d;
        if (!e01Var.equals(e01Var)) {
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }
        co2Var.m(ss1.m, e01Var);
        a = new ds1(mv2.d(co2Var));
    }
}
