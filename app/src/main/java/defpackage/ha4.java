package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class ha4 extends f22 {
    public static boolean P(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    @Override // defpackage.rq2
    public void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        int i2 = 1;
        if (ax0Var.T && !c11.Z(this.R)) {
            rq2 rq2Var = this.R;
            c11 c11Var = rq2Var instanceof c11 ? (c11) rq2Var : null;
            if (c11Var != null) {
                w84 w84Var = c11Var.U;
                if (!w84Var.U && !w84Var.V) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            int i3 = ((i2 == 0 || this.S != 0) && !(rq2Var instanceof bx0)) ? 5 : 13;
            if (i2 != 0 && y() == null) {
                i3 |= 16;
            }
            i2 = i3;
            rq2 rq2VarY = y();
            rq2 rq2VarF = F();
            boolean zE = a24.e(M());
            if ((((rq2VarY instanceof c11) && ((c11) rq2VarY).c0(ax0Var)) || (((rq2VarY instanceof ha4) && a24.e(((ha4) rq2VarY).M())) || ((rq2VarF instanceof c11) && (((c11) rq2VarF).U.U || rq2VarF.x("br"))))) && zE) {
                return;
            }
            if ((rq2VarF == null && c11Var != null && c11Var.U.V && !zE) || (rq2VarF != null && rq2VarF.x("br"))) {
                rq2.w(appendable, i, ax0Var);
            }
        }
        g41.c(appendable, M(), ax0Var, i2);
    }

    @Override // defpackage.rq2
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public ha4 o() {
        return (ha4) super.o();
    }

    @Override // defpackage.rq2
    public final String toString() {
        return B();
    }

    @Override // defpackage.rq2
    public String z() {
        return "#text";
    }

    @Override // defpackage.rq2
    public void D(Appendable appendable, int i, ax0 ax0Var) {
    }
}
