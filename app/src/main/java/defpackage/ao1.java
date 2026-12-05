package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum ao1 extends oo1 {
    public ao1() {
        super("Initial", 0);
    }

    @Override // defpackage.oo1
    public final boolean d(zh zhVar, pn1 pn1Var) {
        if (oo1.a(zhVar)) {
            return true;
        }
        if (zhVar.n()) {
            pn1Var.F((cf4) zhVar);
            return true;
        }
        boolean zO = zhVar.o();
        go1 go1Var = oo1.S;
        if (!zO) {
            pn1Var.d.d0 = 2;
            pn1Var.l = go1Var;
            return pn1Var.i(zhVar);
        }
        df4 df4Var = (df4) zhVar;
        lx2 lx2Var = pn1Var.h;
        String string = df4Var.T.toString();
        lx2Var.getClass();
        String strTrim = string.trim();
        if (!lx2Var.a) {
            strTrim = y06.a(strTrim);
        }
        cx0 cx0Var = new cx0(strTrim, df4Var.V.toString(), df4Var.W.toString());
        String str = df4Var.U;
        if (str != null) {
            cx0Var.i("pubSysKey", str);
        }
        pn1Var.d.M(cx0Var);
        if (df4Var.X || !cx0Var.h("name").equals("html") || cx0Var.h("publicId").equalsIgnoreCase("HTML")) {
            pn1Var.d.d0 = 2;
        }
        pn1Var.l = go1Var;
        return true;
    }
}
