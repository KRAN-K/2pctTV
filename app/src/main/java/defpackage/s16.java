package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s16 extends iv3 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s16(Class cls, q16[] q16VarArr, int i) {
        super(cls, q16VarArr);
        this.d = i;
    }

    public static l76 l(int i, int i2) {
        oe6 oe6VarN = qe6.n();
        if (oe6VarN.T) {
            oe6VarN.h();
            oe6VarN.T = false;
        }
        ((qe6) oe6VarN.S).zzf = i;
        se6 se6VarN = ue6.n();
        if (se6VarN.T) {
            se6VarN.h();
            se6VarN.T = false;
        }
        ((ue6) se6VarN.S).zze = 16;
        ue6 ue6Var = (ue6) se6VarN.e();
        if (oe6VarN.T) {
            oe6VarN.h();
            oe6VarN.T = false;
        }
        ((qe6) oe6VarN.S).zze = ue6Var;
        return new l76((qe6) oe6VarN.e(), i2);
    }

    public static l76 m(int i, int i2, int i3) {
        de6 de6VarN = ee6.n();
        ge6 ge6VarN = ie6.n();
        if (ge6VarN.T) {
            ge6VarN.h();
            ge6VarN.T = false;
        }
        ((ie6) ge6VarN.S).zze = 16;
        ie6 ie6Var = (ie6) ge6VarN.e();
        if (de6VarN.T) {
            de6VarN.h();
            de6VarN.T = false;
        }
        ((ee6) de6VarN.S).zze = ie6Var;
        if (de6VarN.T) {
            de6VarN.h();
            de6VarN.T = false;
        }
        ((ee6) de6VarN.S).zzf = i;
        ee6 ee6Var = (ee6) de6VarN.e();
        ch6 ch6VarN = dh6.n();
        gh6 gh6VarN = hh6.n();
        if (gh6VarN.T) {
            gh6VarN.h();
            gh6VarN.T = false;
        }
        hh6.r((hh6) gh6VarN.S, 5);
        if (gh6VarN.T) {
            gh6VarN.h();
            gh6VarN.T = false;
        }
        ((hh6) gh6VarN.S).zzf = i2;
        hh6 hh6Var = (hh6) gh6VarN.e();
        if (ch6VarN.T) {
            ch6VarN.h();
            ch6VarN.T = false;
        }
        ((dh6) ch6VarN.S).zze = hh6Var;
        if (ch6VarN.T) {
            ch6VarN.h();
            ch6VarN.T = false;
        }
        ((dh6) ch6VarN.S).zzf = 32;
        dh6 dh6Var = (dh6) ch6VarN.e();
        pd6 pd6VarM = rd6.m();
        if (pd6VarM.T) {
            pd6VarM.h();
            pd6VarM.T = false;
        }
        ((rd6) pd6VarM.S).zze = ee6Var;
        if (pd6VarM.T) {
            pd6VarM.h();
            pd6VarM.T = false;
        }
        ((rd6) pd6VarM.S).zzf = dh6Var;
        return new l76((rd6) pd6VarM.e(), i3);
    }

    public static l76 n(int i, int i2) {
        cf6 cf6VarN = ef6.n();
        if (cf6VarN.T) {
            cf6VarN.h();
            cf6VarN.T = false;
        }
        ((ef6) cf6VarN.S).zze = i;
        return new l76((ef6) cf6VarN.e(), i2);
    }

    public static l76 o(int i, int i2) {
        jf6 jf6VarN = kf6.n();
        if (jf6VarN.T) {
            jf6VarN.h();
            jf6VarN.T = false;
        }
        ((kf6) jf6VarN.S).zze = i;
        return new l76((kf6) jf6VarN.e(), i2);
    }

    public static final void p(bh6 bh6Var) throws GeneralSecurityException {
        hk6.b(bh6Var.m());
        if (bh6Var.r().f() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        s(bh6Var.q());
    }

    public static l76 q(int i, int i2, int i3, int i4) {
        ch6 ch6VarN = dh6.n();
        gh6 gh6VarN = hh6.n();
        if (gh6VarN.T) {
            gh6VarN.h();
            gh6VarN.T = false;
        }
        hh6.r((hh6) gh6VarN.S, i3);
        if (gh6VarN.T) {
            gh6VarN.h();
            gh6VarN.T = false;
        }
        ((hh6) gh6VarN.S).zzf = i2;
        hh6 hh6Var = (hh6) gh6VarN.e();
        if (ch6VarN.T) {
            ch6VarN.h();
            ch6VarN.T = false;
        }
        ((dh6) ch6VarN.S).zze = hh6Var;
        if (ch6VarN.T) {
            ch6VarN.h();
            ch6VarN.T = false;
        }
        ((dh6) ch6VarN.S).zzf = i;
        return new l76((dh6) ch6VarN.e(), i4);
    }

    public static void r(hd6 hd6Var) {
        if (hd6Var.m() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (hd6Var.m() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void s(hh6 hh6Var) {
        if (hh6Var.m() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int iQ = hh6Var.q() - 2;
        if (iQ == 1) {
            if (hh6Var.m() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iQ == 2) {
            if (hh6Var.m() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iQ == 3) {
            if (hh6Var.m() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iQ == 4) {
            if (hh6Var.m() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iQ != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (hh6Var.m() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // defpackage.iv3
    public cs e() {
        switch (this.d) {
            case 0:
                return new r16(0, rd6.class);
            case 1:
                return new r16(1, qe6.class);
            case 2:
                return new r16(2, ef6.class);
            case 3:
                return new r16(3, kf6.class);
            case 4:
                return new r16(4, wf6.class);
            case 5:
                return new r16(5, fj6.class);
            case 6:
                return new r16(6, kj6.class);
            case 7:
                return new r16(7, sj6.class);
            case 8:
                return new r16(8, qf6.class);
            case 9:
            case 10:
            default:
                return super.e();
            case 11:
                return new r16(11, dd6.class);
            case 12:
                return new r16(12, dh6.class);
        }
    }

    @Override // defpackage.iv3
    public final int f() {
        switch (this.d) {
            case 0:
                return 2;
            case 1:
                return 2;
            case 2:
                return 2;
            case 3:
                return 2;
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
                return 5;
            case 7:
                return 2;
            case 8:
                return 2;
            case 9:
                return 4;
            case 10:
                return 4;
            case 11:
                return 2;
            default:
                return 2;
        }
    }

    @Override // defpackage.iv3
    public final /* synthetic */ qa5 g(va5 va5Var) {
        switch (this.d) {
            case 0:
                return nd6.o(va5Var, bb5.a());
            case 1:
                return ne6.o(va5Var, bb5.a());
            case 2:
                return ze6.o(va5Var, bb5.a());
            case 3:
                return gf6.o(va5Var, bb5.a());
            case 4:
                return tf6.o(va5Var, bb5.a());
            case 5:
                return dj6.o(va5Var, bb5.a());
            case 6:
                return jj6.o(va5Var, bb5.a());
            case 7:
                return rj6.o(va5Var, bb5.a());
            case 8:
                return mf6.o(va5Var, bb5.a());
            case 9:
                return rg6.q(va5Var, bb5.a());
            case 10:
                return di6.q(va5Var, bb5.a());
            case 11:
                return yc6.o(va5Var, bb5.a());
            default:
                return bh6.p(va5Var, bb5.a());
        }
    }

    @Override // defpackage.iv3
    public final String h() {
        switch (this.d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case 6:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case 7:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            case 8:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
            case 9:
                return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";
            case 10:
                return "type.googleapis.com/google.crypto.tink.HpkePublicKey";
            case 11:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // defpackage.iv3
    public final void i(qa5 qa5Var) throws GeneralSecurityException {
        switch (this.d) {
            case 0:
                nd6 nd6Var = (nd6) qa5Var;
                hk6.b(nd6Var.m());
                q16[] q16VarArr = {new q16(1, dk6.class)};
                HashMap map = new HashMap();
                for (int i = 0; i <= 0; i++) {
                    q16 q16Var = q16VarArr[i];
                    Class cls = q16Var.a;
                    if (map.containsKey(cls)) {
                        throw new IllegalArgumentException(u95.f(cls, "KeyTypeManager constructed with duplicate factories for primitive "));
                    }
                    map.put(cls, q16Var);
                }
                Class cls2 = q16VarArr[0].a;
                Collections.unmodifiableMap(map);
                ae6 ae6VarP = nd6Var.p();
                hk6.b(ae6VarP.m());
                hk6.a(ae6VarP.q().f());
                ie6 ie6VarP = ae6VarP.p();
                if (ie6VarP.m() < 12 || ie6VarP.m() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                q16[] q16VarArr2 = {new q16(15, i06.class)};
                HashMap map2 = new HashMap();
                for (int i2 = 0; i2 <= 0; i2++) {
                    q16 q16Var2 = q16VarArr2[i2];
                    Class cls3 = q16Var2.a;
                    if (map2.containsKey(cls3)) {
                        throw new IllegalArgumentException(u95.f(cls3, "KeyTypeManager constructed with duplicate factories for primitive "));
                    }
                    map2.put(cls3, q16Var2);
                }
                Class cls4 = q16VarArr2[0].a;
                Collections.unmodifiableMap(map2);
                p(nd6Var.q());
                return;
            case 1:
                ne6 ne6Var = (ne6) qa5Var;
                hk6.b(ne6Var.m());
                hk6.a(ne6Var.q().f());
                if (ne6Var.p().m() != 12 && ne6Var.p().m() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                ze6 ze6Var = (ze6) qa5Var;
                hk6.b(ze6Var.m());
                hk6.a(ze6Var.p().f());
                return;
            case 3:
                gf6 gf6Var = (gf6) qa5Var;
                hk6.b(gf6Var.m());
                hk6.a(gf6Var.p().f());
                return;
            case 4:
                tf6 tf6Var = (tf6) qa5Var;
                hk6.b(tf6Var.m());
                if (tf6Var.p().f() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                hk6.b(((dj6) qa5Var).m());
                return;
            case 6:
                hk6.b(((jj6) qa5Var).m());
                return;
            case 7:
                rj6 rj6Var = (rj6) qa5Var;
                hk6.b(rj6Var.m());
                if (rj6Var.p().f() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 8:
                mf6 mf6Var = (mf6) qa5Var;
                hk6.b(mf6Var.m());
                if (mf6Var.p().f() != 64) {
                    throw new InvalidKeyException(t00.o("invalid key size: ", mf6Var.p().f(), ". Valid keys must have 64 bytes."));
                }
                return;
            case 9:
                rg6 rg6Var = (rg6) qa5Var;
                hk6.b(rg6Var.m());
                ak5.c(rg6Var.n());
                return;
            case 10:
                di6 di6Var = (di6) qa5Var;
                hk6.b(di6Var.m());
                if (!di6Var.v()) {
                    throw new GeneralSecurityException("Missing HPKE key params.");
                }
                q66.a(di6Var.n());
                return;
            case 11:
                yc6 yc6Var = (yc6) qa5Var;
                hk6.b(yc6Var.m());
                if (yc6Var.q().f() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                r(yc6Var.p());
                return;
            default:
                p((bh6) qa5Var);
                return;
        }
    }

    @Override // defpackage.iv3
    public int j() {
        switch (this.d) {
            case 0:
                return 2;
            case 2:
                return 2;
            case 12:
                return 2;
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s16() {
        super(bh6.class, new q16(15, i06.class));
        this.d = 12;
    }
}
