package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class c62 extends j05 {
    public static final xd1 c = new xd1(1);
    public final xx3 b = new xx3();

    @Override // defpackage.j05
    public final void b() {
        xx3 xx3Var = this.b;
        int i = xx3Var.T;
        if (i > 0) {
            throw sc0.d(xx3Var.S[0]);
        }
        Object[] objArr = xx3Var.S;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        xx3Var.T = 0;
    }
}
