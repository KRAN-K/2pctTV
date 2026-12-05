package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dt2 implements e02 {
    public final Object a;

    public dt2() {
        e22[] e22VarArr = e22.R;
        this.a = di5.d(new a7(this, 8));
    }

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor);
        int iE = hf0VarS.e(getDescriptor());
        if (iE != -1) {
            throw new ks3(cd2.l(iE, "Unexpected index "));
        }
        hf0VarS.m(descriptor);
        return pu4.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, x12] */
    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return (es3) this.a.getValue();
    }
}
