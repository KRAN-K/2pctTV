package defpackage;

import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mx2 implements Cloneable {
    public rk4 R;
    public kx2 S = new kx2(0);
    public lx2 T;

    public mx2(rk4 rk4Var) {
        this.R = rk4Var;
        this.T = rk4Var.d();
    }

    public static bx0 b(String str, String str2) {
        pn1 pn1Var = new pn1();
        return pn1Var.g(new StringReader(str), str2, new mx2(pn1Var));
    }

    public static String c(String str) {
        pn1 pn1Var = new pn1();
        pn1Var.e(new StringReader(str), "", new mx2(pn1Var));
        kf4 kf4Var = new kf4(pn1Var);
        StringBuilder sbB = a24.b();
        while (true) {
            s80 s80Var = kf4Var.a;
            if (s80Var.m()) {
                return a24.i(sbB);
            }
            sbB.append(s80Var.i('&'));
            if (s80Var.q('&')) {
                s80Var.e();
                int[] iArrC = kf4Var.c(null, false);
                if (iArrC == null || iArrC.length == 0) {
                    sbB.append('&');
                } else {
                    sbB.appendCodePoint(iArrC[0]);
                    if (iArrC.length == 2) {
                        sbB.appendCodePoint(iArrC[1]);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final mx2 clone() {
        mx2 mx2Var = new mx2();
        mx2Var.R = this.R.f();
        this.S.getClass();
        mx2Var.S = new kx2(0);
        lx2 lx2Var = this.T;
        mx2Var.T = new lx2(lx2Var.a, lx2Var.b);
        return mx2Var;
    }
}
