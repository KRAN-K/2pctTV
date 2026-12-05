package defpackage;

import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qd0 extends f22 {
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // defpackage.rq2
    public final void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        rq2 rq2Var;
        if (ax0Var.T) {
            int i2 = this.S;
            if (i2 == 0) {
                rq2Var = this.R;
                if (rq2Var instanceof c11) {
                    rq2.w(appendable, i, ax0Var);
                }
            } else if (i2 == 1) {
                rq2 rq2VarF = F();
                if ((rq2VarF instanceof ha4) && a24.e(((ha4) rq2VarF).M())) {
                    rq2Var = this.R;
                    if ((rq2Var instanceof c11) && ((c11) rq2Var).U.V) {
                        rq2.w(appendable, i, ax0Var);
                    }
                }
            }
        }
        appendable.append("<!--").append(M()).append("-->");
    }

    public final g75 O() {
        String strM = M();
        String strSubstring = strM.substring(1, strM.length() - 1);
        if (strSubstring.length() > 1 && (strSubstring.startsWith("!") || strSubstring.startsWith("?"))) {
            return null;
        }
        String strP = cd2.p("<", strSubstring, ">");
        pn1 pn1Var = new pn1();
        mx2 mx2Var = new mx2(pn1Var);
        mx2Var.T = lx2.d;
        bx0 bx0VarG = pn1Var.g(new StringReader(strP), l(), mx2Var);
        if (bx0VarG.e0().O().size() <= 0) {
            return null;
        }
        c11 c11Var = (c11) bx0VarG.e0().O().get(0);
        lx2 lx2Var = u06.a(bx0VarG).T;
        String str = c11Var.U.R;
        lx2Var.getClass();
        String strTrim = str.trim();
        if (!lx2Var.a) {
            strTrim = y06.a(strTrim);
        }
        g75 g75Var = new g75(strTrim, strM.startsWith("!"));
        g75Var.j().e(c11Var.j());
        return g75Var;
    }

    @Override // defpackage.rq2
    /* JADX INFO: renamed from: clone */
    public final Object o() {
        return (qd0) super.o();
    }

    @Override // defpackage.rq2
    public final rq2 o() {
        return (qd0) super.o();
    }

    @Override // defpackage.rq2
    public final String z() {
        return "#comment";
    }

    @Override // defpackage.rq2
    public final void D(Appendable appendable, int i, ax0 ax0Var) {
    }
}
