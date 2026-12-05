package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iu4 extends ma3 {
    public static final iu4 c = new iu4(ju4.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        hu4 hu4Var = (hu4) obj;
        xv1.f(hu4Var, "builder");
        short sZ = hf0Var.b(this.b, i).z();
        hu4Var.b(hu4Var.d() + 1);
        short[] sArr = hu4Var.a;
        int i2 = hu4Var.b;
        hu4Var.b = i2 + 1;
        sArr[i2] = sZ;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        short[] sArr = ((gu4) obj).R;
        xv1.f(sArr, "$this$toBuilder");
        hu4 hu4Var = new hu4();
        hu4Var.a = sArr;
        hu4Var.b = sArr.length;
        hu4Var.b(10);
        return hu4Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new gu4(new short[0]);
    }
}
