package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum of4 extends bi4 {
    public of4() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(kf4 kf4Var, s80 s80Var) {
        kf4Var.h("</");
        kf4Var.i(kf4Var.h);
        s80Var.y();
        kf4Var.p(bi4.T);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        if (s80Var.s()) {
            String strH = s80Var.h();
            kf4Var.l.A(strH);
            kf4Var.h.append(strH);
            return;
        }
        char cE = s80Var.e();
        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r' || cE == ' ') {
            if (kf4Var.o()) {
                kf4Var.p(bi4.y0);
                return;
            } else {
                e(kf4Var, s80Var);
                return;
            }
        }
        if (cE == '/') {
            if (kf4Var.o()) {
                kf4Var.p(bi4.G0);
                return;
            } else {
                e(kf4Var, s80Var);
                return;
            }
        }
        if (cE != '>') {
            e(kf4Var, s80Var);
        } else if (!kf4Var.o()) {
            e(kf4Var, s80Var);
        } else {
            kf4Var.l();
            kf4Var.p(bi4.R);
        }
    }
}
