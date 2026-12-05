package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tm0 extends f22 {
    @Override // defpackage.rq2
    public final void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        String strM = M();
        if (ax0Var.W != 2 || strM.contains("<![CDATA[")) {
            appendable.append(M());
            return;
        }
        rq2 rq2Var = this.R;
        if (rq2Var != null && rq2Var.A().equals("script")) {
            appendable.append("//<![CDATA[\n").append(strM).append("\n//]]>");
            return;
        }
        rq2 rq2Var2 = this.R;
        if (rq2Var2 == null || !rq2Var2.A().equals("style")) {
            appendable.append("<![CDATA[").append(strM).append("]]>");
        } else {
            appendable.append("/*<![CDATA[*/\n").append(strM).append("\n/*]]>*/");
        }
    }

    @Override // defpackage.rq2
    /* JADX INFO: renamed from: clone */
    public final Object o() {
        return (tm0) super.o();
    }

    @Override // defpackage.rq2
    public final rq2 o() {
        return (tm0) super.o();
    }

    @Override // defpackage.rq2
    public final String z() {
        return "#data";
    }

    @Override // defpackage.rq2
    public final void D(Appendable appendable, int i, ax0 ax0Var) {
    }
}
