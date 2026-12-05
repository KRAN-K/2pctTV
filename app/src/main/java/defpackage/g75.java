package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g75 extends f22 {
    public final boolean V;

    public g75(String str, boolean z) {
        super(str);
        this.V = z;
    }

    @Override // defpackage.rq2
    public final void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        Appendable appendableAppend = appendable.append("<");
        boolean z = this.V;
        appendableAppend.append(z ? "!" : "?").append(M());
        qi qiVarJ = j();
        qiVarJ.getClass();
        pi piVar = new pi(qiVarJ);
        while (true) {
            if (!piVar.hasNext()) {
                break;
            }
            oi oiVar = (oi) piVar.next();
            String str = oiVar.R;
            String str2 = oiVar.S;
            String str3 = str2 != null ? str2 : "";
            if (!str.equals("#declaration")) {
                appendable.append(' ');
                appendable.append(str);
                if (!str3.isEmpty()) {
                    appendable.append("=\"");
                    g41.c(appendable, str3, ax0Var, 2);
                    appendable.append('\"');
                }
            }
        }
        appendable.append(z ? "" : "?").append(">");
    }

    @Override // defpackage.rq2
    /* JADX INFO: renamed from: clone */
    public final Object o() {
        return (g75) super.o();
    }

    @Override // defpackage.rq2
    public final rq2 o() {
        return (g75) super.o();
    }

    @Override // defpackage.rq2
    public final String toString() {
        return B();
    }

    @Override // defpackage.rq2
    public final String z() {
        return "#declaration";
    }

    @Override // defpackage.rq2
    public final void D(Appendable appendable, int i, ax0 ax0Var) {
    }
}
