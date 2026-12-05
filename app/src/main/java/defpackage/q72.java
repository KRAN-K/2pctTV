package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q72 extends u00 {
    public t31 d;

    @Override // defpackage.u00
    public final int d(Object obj) {
        al3 al3Var = (al3) obj;
        if (al3Var == null) {
            return 1;
        }
        return al3Var.c();
    }

    @Override // defpackage.u00
    public final void e(Object obj, Object obj2) {
        al3 al3Var = (al3) obj2;
        t31 t31Var = this.d;
        if (t31Var == null || al3Var == null) {
            return;
        }
        t31Var.e.i(al3Var, true);
    }
}
