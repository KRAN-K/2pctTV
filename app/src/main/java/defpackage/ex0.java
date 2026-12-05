package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ex0 extends ma3 {
    public static final ex0 c = new ex0(ix0.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        dx0 dx0Var = (dx0) obj;
        xv1.f(dx0Var, "builder");
        double dF = hf0Var.f(this.b, i);
        dx0Var.b(dx0Var.d() + 1);
        double[] dArr = dx0Var.a;
        int i2 = dx0Var.b;
        dx0Var.b = i2 + 1;
        dArr[i2] = dF;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        double[] dArr = (double[]) obj;
        xv1.f(dArr, "<this>");
        dx0 dx0Var = new dx0();
        dx0Var.a = dArr;
        dx0Var.b = dArr.length;
        dx0Var.b(10);
        return dx0Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new double[0];
    }
}
