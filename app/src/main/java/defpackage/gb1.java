package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gb1 extends ma3 {
    public static final gb1 c = new gb1(hb1.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        fb1 fb1Var = (fb1) obj;
        xv1.f(fb1Var, "builder");
        float fH = hf0Var.h(this.b, i);
        fb1Var.b(fb1Var.d() + 1);
        float[] fArr = fb1Var.a;
        int i2 = fb1Var.b;
        fb1Var.b = i2 + 1;
        fArr[i2] = fH;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        float[] fArr = (float[]) obj;
        xv1.f(fArr, "<this>");
        fb1 fb1Var = new fb1();
        fb1Var.a = fArr;
        fb1Var.b = fArr.length;
        fb1Var.b(10);
        return fb1Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new float[0];
    }
}
