package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class du4 extends ma3 {
    public static final du4 c = new du4(eu4.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        cu4 cu4Var = (cu4) obj;
        xv1.f(cu4Var, "builder");
        long jT = hf0Var.b(this.b, i).t();
        cu4Var.b(cu4Var.d() + 1);
        long[] jArr = cu4Var.a;
        int i2 = cu4Var.b;
        cu4Var.b = i2 + 1;
        jArr[i2] = jT;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        long[] jArr = ((bu4) obj).R;
        xv1.f(jArr, "$this$toBuilder");
        cu4 cu4Var = new cu4();
        cu4Var.a = jArr;
        cu4Var.b = jArr.length;
        cu4Var.b(10);
        return cu4Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new bu4(new long[0]);
    }
}
