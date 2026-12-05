package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lv3 extends ma3 {
    public static final lv3 c = new lv3(mv3.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        kv3 kv3Var = (kv3) obj;
        xv1.f(kv3Var, "builder");
        short sL = hf0Var.l(this.b, i);
        kv3Var.b(kv3Var.d() + 1);
        short[] sArr = kv3Var.a;
        int i2 = kv3Var.b;
        kv3Var.b = i2 + 1;
        sArr[i2] = sL;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        short[] sArr = (short[]) obj;
        xv1.f(sArr, "<this>");
        kv3 kv3Var = new kv3();
        kv3Var.a = sArr;
        kv3Var.b = sArr.length;
        kv3Var.b(10);
        return kv3Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new short[0];
    }
}
