package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum mo1 extends oo1 {
    public mo1() {
        super("Text", 7);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (zhVar.S == 5) {
            pn1Var.D((bf4) zhVar);
            return true;
        }
        if (zhVar.p()) {
            pn1Var.u(this);
            pn1Var.h();
            pn1Var.l = pn1Var.m;
            return pn1Var.i(zhVar);
        }
        if (!zhVar.r()) {
            return true;
        }
        pn1Var.h();
        pn1Var.l = pn1Var.m;
        return true;
    }
}
