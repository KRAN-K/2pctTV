package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uu extends ma3 {
    public static final uu c = new uu(vu.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        tu tuVar = (tu) obj;
        xv1.f(tuVar, "builder");
        boolean zX = hf0Var.x(this.b, i);
        tuVar.b(tuVar.d() + 1);
        boolean[] zArr = tuVar.a;
        int i2 = tuVar.b;
        tuVar.b = i2 + 1;
        zArr[i2] = zX;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        xv1.f(zArr, "<this>");
        tu tuVar = new tu();
        tuVar.a = zArr;
        tuVar.b = zArr.length;
        tuVar.b(10);
        return tuVar;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new boolean[0];
    }
}
