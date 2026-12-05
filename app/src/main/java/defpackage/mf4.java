package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum mf4 extends bi4 {
    public mf4() {
        super("RcdataLessthanSign", 10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    @Override // defpackage.bi4
    public final void d(kf4 kf4Var, s80 s80Var) {
        Locale locale;
        int iU;
        if (s80Var.q('/')) {
            kf4Var.e();
            kf4Var.a(bi4.c0);
            return;
        }
        if (s80Var.i && s80Var.s() && kf4Var.q != null) {
            if (kf4Var.r == null) {
                kf4Var.r = "</" + kf4Var.q;
            }
            String str = kf4Var.r;
            boolean z = true;
            if (str.equals(s80Var.l)) {
                int i = s80Var.m;
                if (i == -1) {
                    z = false;
                } else if (i < s80Var.d) {
                    s80Var.l = str;
                    locale = Locale.ENGLISH;
                    iU = s80Var.u(str.toLowerCase(locale));
                    if (iU > -1) {
                        s80Var.m = s80Var.d + iU;
                    } else {
                        int iU2 = s80Var.u(str.toUpperCase(locale));
                        if (iU2 > -1) {
                        }
                        s80Var.m = z ? s80Var.d + iU2 : -1;
                    }
                }
            } else {
                s80Var.l = str;
                locale = Locale.ENGLISH;
                iU = s80Var.u(str.toLowerCase(locale));
                if (iU > -1) {
                    s80Var.m = s80Var.d + iU;
                } else {
                    int iU3 = s80Var.u(str.toUpperCase(locale));
                    z = iU3 > -1;
                    s80Var.m = z ? s80Var.d + iU3 : -1;
                }
            }
            if (!z) {
                hf4 hf4VarD = kf4Var.d(false);
                hf4VarD.E(kf4Var.q);
                kf4Var.l = hf4VarD;
                kf4Var.l();
                kf4Var.p(bi4.Y);
                return;
            }
        }
        kf4Var.h("<");
        kf4Var.p(bi4.T);
    }
}
