package defpackage;

import java.io.Reader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h75 extends rk4 {
    @Override // defpackage.rk4
    public final String c() {
        return "http://www.w3.org/XML/1998/namespace";
    }

    @Override // defpackage.rk4
    public final lx2 d() {
        return lx2.d;
    }

    @Override // defpackage.rk4
    public final void e(Reader reader, String str, mx2 mx2Var) {
        super.e(reader, str, mx2Var);
        ax0 ax0Var = this.d.b0;
        ax0Var.W = 2;
        ax0Var.R = f41.xhtml;
        ax0Var.T = false;
    }

    @Override // defpackage.rk4
    public final rk4 f() {
        return new h75();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    @Override // defpackage.rk4
    public final boolean i(zh zhVar) {
        int size;
        g75 g75VarO;
        this.g = zhVar;
        c11 c11Var = null;
        switch (t00.B(zhVar.S)) {
            case 0:
                df4 df4Var = (df4) zhVar;
                lx2 lx2Var = this.h;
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
                a().M(cx0Var);
                return true;
            case 1:
                gf4 gf4Var = (gf4) zhVar;
                w84 w84VarL = l(gf4Var.D(), gf4Var.U, "http://www.w3.org/XML/1998/namespace", this.h);
                qi qiVar = gf4Var.W;
                if (qiVar != null) {
                    qiVar.j(this.h);
                }
                lx2 lx2Var2 = this.h;
                qi qiVar2 = gf4Var.W;
                lx2Var2.a(qiVar2);
                c11 c11Var2 = new c11(w84VarL, null, qiVar2);
                a().M(c11Var2);
                this.e.add(c11Var2);
                if (gf4Var.V) {
                    w84VarL.X = true;
                    h();
                }
                return true;
            case 2:
                lx2 lx2Var3 = this.h;
                String str2 = ((ff4) zhVar).T;
                lx2Var3.getClass();
                String strTrim2 = str2.trim();
                if (!lx2Var3.a) {
                    strTrim2 = y06.a(strTrim2);
                }
                int size2 = this.e.size();
                int i = size2 + (-1) >= 256 ? size2 - 257 : 0;
                for (int size3 = this.e.size() - 1; size3 >= i; size3--) {
                    c11 c11Var3 = (c11) this.e.get(size3);
                    if (c11Var3.z().equals(strTrim2)) {
                        c11Var = c11Var3;
                        if (c11Var != null) {
                            for (size = this.e.size() - 1; size >= 0 && h() != c11Var; size--) {
                            }
                        }
                        return true;
                    }
                }
                if (c11Var != null) {
                    while (size >= 0) {
                    }
                }
                return true;
            case 3:
                cf4 cf4Var = (cf4) zhVar;
                String string2 = cf4Var.U;
                if (string2 == null) {
                    string2 = cf4Var.T.toString();
                }
                qd0 qd0Var = new qd0(string2);
                if (cf4Var.V) {
                    String strM = qd0Var.M();
                    if (strM.length() > 1 && ((strM.startsWith("!") || strM.startsWith("?")) && (g75VarO = qd0Var.O()) != null)) {
                        qd0Var = g75VarO;
                    }
                }
                a().M(qd0Var);
                return true;
            case 4:
                bf4 bf4Var = (bf4) zhVar;
                String str3 = bf4Var.T;
                a().M(bf4Var instanceof af4 ? new yy(str3) : new ha4(str3));
                return true;
            case 5:
                if4 if4Var = (if4) zhVar;
                g75 g75Var = new g75(if4Var.D(), if4Var.e0);
                if (if4Var.W != null) {
                    g75Var.j().e(if4Var.W);
                }
                a().M(g75Var);
                return true;
            case 6:
                return true;
            default:
                throw new rw4("Unexpected token type: ".concat(cd2.D(zhVar.S)));
        }
    }
}
