package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ma3 extends gc0 {
    public final la3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(e02 e02Var) {
        super(e02Var);
        xv1.f(e02Var, "primitiveSerializer");
        this.b = new la3(e02Var.getDescriptor());
    }

    @Override // defpackage.a0
    public final Object a() {
        return (ka3) e(h());
    }

    @Override // defpackage.a0
    public final int b(Object obj) {
        ka3 ka3Var = (ka3) obj;
        xv1.f(ka3Var, "<this>");
        return ka3Var.d();
    }

    @Override // defpackage.a0, defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return c(zn0Var);
    }

    @Override // defpackage.a0
    public final Object f(Object obj) {
        ka3 ka3Var = (ka3) obj;
        xv1.f(ka3Var, "<this>");
        return ka3Var.a();
    }

    @Override // defpackage.gc0
    public final void g(int i, Object obj, Object obj2) {
        xv1.f((ka3) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return this.b;
    }

    public abstract Object h();
}
