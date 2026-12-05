package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tt4 extends ma3 {
    public static final tt4 c = new tt4(ut4.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        st4 st4Var = (st4) obj;
        xv1.f(st4Var, "builder");
        byte bY = hf0Var.b(this.b, i).y();
        st4Var.b(st4Var.d() + 1);
        byte[] bArr = st4Var.a;
        int i2 = st4Var.b;
        st4Var.b = i2 + 1;
        bArr[i2] = bY;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        byte[] bArr = ((rt4) obj).R;
        xv1.f(bArr, "$this$toBuilder");
        st4 st4Var = new st4();
        st4Var.a = bArr;
        st4Var.b = bArr.length;
        st4Var.b(10);
        return st4Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new rt4(new byte[0]);
    }
}
