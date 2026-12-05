package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c72 extends ma3 {
    public static final c72 c = new c72(g72.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        b72 b72Var = (b72) obj;
        xv1.f(b72Var, "builder");
        long jW = hf0Var.w(this.b, i);
        b72Var.b(b72Var.d() + 1);
        long[] jArr = b72Var.a;
        int i2 = b72Var.b;
        b72Var.b = i2 + 1;
        jArr[i2] = jW;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        long[] jArr = (long[]) obj;
        xv1.f(jArr, "<this>");
        b72 b72Var = new b72();
        b72Var.a = jArr;
        b72Var.b = jArr.length;
        b72Var.b(10);
        return b72Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new long[0];
    }
}
