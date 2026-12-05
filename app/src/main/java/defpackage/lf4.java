package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum lf4 extends bi4 {
    public lf4() {
        super("TagName", 9);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        char c;
        s80Var.b();
        int i = s80Var.d;
        int i2 = s80Var.e;
        char[] cArr = s80Var.c;
        int i3 = i;
        while (i3 < i2 && (c = cArr[i3]) != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ' && c != '/' && c != '>') {
            i3++;
        }
        s80Var.d = i3;
        kf4Var.l.A(i3 > i ? s80.c(s80Var.c, s80Var.a, i, i3 - i) : "");
        char cE = s80Var.e();
        if (cE == 0) {
            kf4Var.l.A(bi4.j1);
            return;
        }
        if (cE != ' ') {
            if (cE == '/') {
                kf4Var.p(bi4.G0);
                return;
            }
            vf4 vf4Var = bi4.R;
            if (cE == '>') {
                kf4Var.l();
                kf4Var.p(vf4Var);
                return;
            }
            if (cE == 65535) {
                kf4Var.m(this);
                kf4Var.p(vf4Var);
                return;
            } else if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                hf4 hf4Var = kf4Var.l;
                hf4Var.getClass();
                hf4Var.A(String.valueOf(cE));
                return;
            }
        }
        kf4Var.p(bi4.y0);
    }
}
