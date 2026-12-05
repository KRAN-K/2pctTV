package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g46 extends iv3 {
    public static final byte[] e = new byte[0];
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g46(Class cls, q16[] q16VarArr, int i) {
        super(cls, q16VarArr);
        this.d = i;
    }

    public static l76 l(int i, int i2, int i3, int i4) {
        rh6 rh6VarM = th6.m();
        if (rh6VarM.T) {
            rh6VarM.h();
            rh6VarM.T = false;
        }
        ((th6) rh6VarM.S).zze = i - 2;
        if (rh6VarM.T) {
            rh6VarM.h();
            rh6VarM.T = false;
        }
        ((th6) rh6VarM.S).zzf = i2 - 2;
        if (rh6VarM.T) {
            rh6VarM.h();
            rh6VarM.T = false;
        }
        ((th6) rh6VarM.S).zzg = i3 - 2;
        th6 th6Var = (th6) rh6VarM.e();
        jh6 jh6VarM = oh6.m();
        if (jh6VarM.T) {
            jh6VarM.h();
            jh6VarM.T = false;
        }
        ((oh6) jh6VarM.S).zze = th6Var;
        return new l76((oh6) jh6VarM.e(), i4);
    }

    public static l76 m(int i, a06 a06Var, byte[] bArr, int i2) {
        int i3;
        cg6 cg6VarM = eg6.m();
        tg6 tg6VarM = vg6.m();
        if (tg6VarM.T) {
            tg6VarM.h();
            tg6VarM.T = false;
        }
        vg6.s((vg6) tg6VarM.S);
        if (tg6VarM.T) {
            tg6VarM.h();
            tg6VarM.T = false;
        }
        vg6.t((vg6) tg6VarM.S);
        ua5 ua5VarI = va5.i(0, bArr, bArr.length);
        if (tg6VarM.T) {
            tg6VarM.h();
            tg6VarM.T = false;
        }
        ((vg6) tg6VarM.S).zzg = ua5VarI;
        vg6 vg6Var = (vg6) tg6VarM.e();
        hi6 hi6VarM = ii6.m();
        ii6 ii6Var = a06Var.a;
        String strP = ii6Var.p();
        if (hi6VarM.T) {
            hi6VarM.h();
            hi6VarM.T = false;
        }
        ii6.q((ii6) hi6VarM.S, strP);
        byte[] bArrJ = ii6Var.o().j();
        ua5 ua5VarI2 = va5.i(0, bArrJ, bArrJ.length);
        if (hi6VarM.T) {
            hi6VarM.h();
            hi6VarM.T = false;
        }
        ((ii6) hi6VarM.S).zzf = ua5VarI2;
        int iS = ii6Var.s() - 2;
        int i4 = 3;
        if (iS == 1) {
            i3 = 1;
        } else if (iS == 2) {
            i3 = 2;
        } else if (iS == 3) {
            i3 = 3;
        } else {
            if (iS != 4) {
                throw new IllegalArgumentException("Unknown output prefix type");
            }
            i3 = 4;
        }
        int i5 = i3 - 1;
        if (i5 != 0) {
            if (i5 != 1) {
                i4 = i5 != 2 ? 6 : 5;
            } else {
                i4 = 4;
            }
        }
        if (hi6VarM.T) {
            hi6VarM.h();
            hi6VarM.T = false;
        }
        ((ii6) hi6VarM.S).zzg = q06.d(i4);
        ii6 ii6Var2 = (ii6) hi6VarM.e();
        zf6 zf6VarM = ag6.m();
        if (zf6VarM.T) {
            zf6VarM.h();
            zf6VarM.T = false;
        }
        ((ag6) zf6VarM.S).zze = ii6Var2;
        ag6 ag6Var = (ag6) zf6VarM.e();
        hg6 hg6VarN = jg6.n();
        if (hg6VarN.T) {
            hg6VarN.h();
            hg6VarN.T = false;
        }
        ((jg6) hg6VarN.S).zze = vg6Var;
        if (hg6VarN.T) {
            hg6VarN.h();
            hg6VarN.T = false;
        }
        ((jg6) hg6VarN.S).zzf = ag6Var;
        if (hg6VarN.T) {
            hg6VarN.h();
            hg6VarN.T = false;
        }
        jg6.t((jg6) hg6VarN.S, i);
        jg6 jg6Var = (jg6) hg6VarN.e();
        if (cg6VarM.T) {
            cg6VarM.h();
            cg6VarM.T = false;
        }
        ((eg6) cg6VarM.S).zze = jg6Var;
        return new l76((eg6) cg6VarM.e(), i2);
    }

    @Override // defpackage.iv3
    public final cs e() {
        switch (this.d) {
            case 0:
                return new r16(9, eg6.class);
            default:
                return new r16(10, oh6.class);
        }
    }

    @Override // defpackage.iv3
    public final int f() {
        switch (this.d) {
        }
        return 3;
    }

    @Override // defpackage.iv3
    public final /* synthetic */ qa5 g(va5 va5Var) {
        switch (this.d) {
            case 0:
                return og6.o(va5Var, bb5.a());
            default:
                return yh6.o(va5Var, bb5.a());
        }
    }

    @Override // defpackage.iv3
    public final String h() {
        switch (this.d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HpkePrivateKey";
        }
    }

    @Override // defpackage.iv3
    public final void i(qa5 qa5Var) throws GeneralSecurityException {
        switch (this.d) {
            case 0:
                og6 og6Var = (og6) qa5Var;
                if (og6Var.q().f() == 0) {
                    throw new GeneralSecurityException("invalid ECIES private key");
                }
                hk6.b(og6Var.m());
                ak5.c(og6Var.p().n());
                return;
            default:
                yh6 yh6Var = (yh6) qa5Var;
                if (yh6Var.q().f() == 0) {
                    throw new GeneralSecurityException("Private key is empty.");
                }
                if (!yh6Var.u()) {
                    throw new GeneralSecurityException("Missing public key.");
                }
                hk6.b(yh6Var.m());
                q66.a(yh6Var.p().n());
                return;
        }
    }
}
