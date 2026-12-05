package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i80 extends ma3 {
    public static final i80 c = new i80(q80.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        h80 h80Var = (h80) obj;
        xv1.f(h80Var, "builder");
        char cG = hf0Var.g(this.b, i);
        h80Var.b(h80Var.d() + 1);
        char[] cArr = h80Var.a;
        int i2 = h80Var.b;
        h80Var.b = i2 + 1;
        cArr[i2] = cG;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        char[] cArr = (char[]) obj;
        xv1.f(cArr, "<this>");
        h80 h80Var = new h80();
        h80Var.a = cArr;
        h80Var.b = cArr.length;
        h80Var.b(10);
        return h80Var;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new char[0];
    }
}
