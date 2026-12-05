package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iv1 extends ma3 {
    public static final iv1 c = new iv1(nv1.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        hv1 hv1Var = (hv1) obj;
        xv1.f(hv1Var, "builder");
        int iQ = hf0Var.q(this.b, i);
        hv1Var.b(hv1Var.d() + 1);
        int[] iArr = hv1Var.a;
        int i2 = hv1Var.b;
        hv1Var.b = i2 + 1;
        iArr[i2] = iQ;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        int[] iArr = (int[]) obj;
        xv1.f(iArr, "<this>");
        hv1 hv1Var = new hv1();
        hv1Var.a = iArr;
        hv1Var.b = iArr.length;
        hv1Var.b(10);
        return hv1Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new int[0];
    }
}
