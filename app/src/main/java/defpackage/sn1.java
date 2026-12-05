package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum sn1 extends oo1 {
    public sn1() {
        super("InColumnGroup", 11);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (oo1.a(zhVar)) {
            pn1Var.D((bf4) zhVar);
            return true;
        }
        int iB = t00.B(zhVar.S);
        if (iB == 0) {
            pn1Var.u(this);
            return true;
        }
        byte b = 0;
        io1 io1Var = oo1.U;
        if (iB != 1) {
            if (iB != 2) {
                if (iB == 3) {
                    pn1Var.F((cf4) zhVar);
                    return true;
                }
                if (iB != 6) {
                    return e(zhVar, pn1Var);
                }
                if (pn1Var.b("html")) {
                    return true;
                }
                return e(zhVar, pn1Var);
            }
            String str = ((ff4) zhVar).U;
            str.getClass();
            if (str.equals("template")) {
                io1Var.d(zhVar, pn1Var);
                return true;
            }
            if (!str.equals("colgroup")) {
                return e(zhVar, pn1Var);
            }
            if (!pn1Var.b(str)) {
                pn1Var.u(this);
                return false;
            }
            pn1Var.h();
            pn1Var.l = oo1.Z;
            return true;
        }
        gf4 gf4Var = (gf4) zhVar;
        String str2 = gf4Var.U;
        str2.getClass();
        switch (str2.hashCode()) {
            case -1321546630:
                if (!str2.equals("template")) {
                    b = -1;
                }
                break;
            case 98688:
                b = !str2.equals("col") ? (byte) -1 : (byte) 1;
                break;
            case 3213227:
                b = !str2.equals("html") ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                io1Var.d(zhVar, pn1Var);
                return true;
            case 1:
                pn1Var.H(gf4Var);
                return true;
            case 2:
                return oo1.X.d(zhVar, pn1Var);
            default:
                return e(zhVar, pn1Var);
        }
    }

    public final boolean e(zh zhVar, pn1 pn1Var) {
        if (!pn1Var.b("colgroup")) {
            pn1Var.u(this);
            return false;
        }
        pn1Var.h();
        pn1Var.l = oo1.Z;
        pn1Var.i(zhVar);
        return true;
    }
}
