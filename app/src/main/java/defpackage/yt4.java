package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yt4 extends ma3 {
    public static final yt4 c = new yt4(zt4.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        xt4 xt4Var = (xt4) obj;
        xv1.f(xt4Var, "builder");
        int iK = hf0Var.b(this.b, i).k();
        xt4Var.b(xt4Var.d() + 1);
        int[] iArr = xt4Var.a;
        int i2 = xt4Var.b;
        xt4Var.b = i2 + 1;
        iArr[i2] = iK;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        int[] iArr = ((wt4) obj).R;
        xv1.f(iArr, "$this$toBuilder");
        xt4 xt4Var = new xt4();
        xt4Var.a = iArr;
        xt4Var.b = iArr.length;
        xt4Var.b(10);
        return xt4Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new wt4(new int[0]);
    }
}
