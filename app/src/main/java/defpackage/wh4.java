package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum wh4 extends bi4 {
    public wh4() {
        super("CdataSection", 67);
    }

    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        String strC;
        int iU = s80Var.u("]]>");
        if (iU != -1) {
            strC = s80.c(s80Var.c, s80Var.a, s80Var.d, iU);
            s80Var.d += iU;
        } else {
            int i = s80Var.e;
            int i2 = s80Var.d;
            if (i - i2 < 3) {
                s80Var.b();
                char[] cArr = s80Var.c;
                String[] strArr = s80Var.a;
                int i3 = s80Var.d;
                strC = s80.c(cArr, strArr, i3, s80Var.e - i3);
                s80Var.d = s80Var.e;
            } else {
                int i4 = i - 2;
                strC = s80.c(s80Var.c, s80Var.a, i2, i4 - i2);
                s80Var.d = i4;
            }
        }
        kf4Var.h.append(strC);
        if (s80Var.o("]]>") || s80Var.m()) {
            String string = kf4Var.h.toString();
            af4 af4Var = new af4(5, 3);
            af4Var.T = string;
            kf4Var.g(af4Var);
            kf4Var.p(bi4.R);
        }
    }
}
