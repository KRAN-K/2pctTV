package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ch4 extends bi4 {
    public ch4() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        int[] iArrC = kf4Var.c(null, false);
        if (iArrC == null) {
            kf4Var.f('&');
        } else {
            kf4Var.h(new String(iArrC, 0, iArrC.length));
        }
        kf4Var.p(bi4.T);
    }
}
