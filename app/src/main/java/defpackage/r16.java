package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r16 extends cs {
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r16(int i, Class cls) {
        super(cls, 5);
        this.T = i;
    }

    @Override // defpackage.cs
    public final qa5 a1(qa5 qa5Var) throws InvalidKeyException, InvalidAlgorithmParameterException {
        switch (this.T) {
            case 0:
                rd6 rd6Var = (rd6) qa5Var;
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
                ee6 ee6VarO = rd6Var.o();
                yd6 yd6VarN = ae6.n();
                ie6 ie6VarP = ee6VarO.p();
                if (yd6VarN.T) {
                    yd6VarN.h();
                    yd6VarN.T = false;
                }
                ae6.s((ae6) yd6VarN.S, ie6VarP);
                byte[] bArrA = gk6.a(ee6VarO.m());
                ua5 ua5VarI = va5.i(0, bArrA, bArrA.length);
                if (yd6VarN.T) {
                    yd6VarN.h();
                    yd6VarN.T = false;
                }
                ((ae6) yd6VarN.S).zzg = ua5VarI;
                if (yd6VarN.T) {
                    yd6VarN.h();
                    yd6VarN.T = false;
                }
                ((ae6) yd6VarN.S).zze = 0;
                ae6 ae6Var = (ae6) yd6VarN.e();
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
                qa5 qa5VarA1 = new r16(12, dh6.class).a1(rd6Var.p());
                kd6 kd6VarN = nd6.n();
                if (kd6VarN.T) {
                    kd6VarN.h();
                    kd6VarN.T = false;
                }
                ((nd6) kd6VarN.S).zzf = ae6Var;
                bh6 bh6Var = (bh6) qa5VarA1;
                if (kd6VarN.T) {
                    kd6VarN.h();
                    kd6VarN.T = false;
                }
                nd6.t((nd6) kd6VarN.S, bh6Var);
                if (kd6VarN.T) {
                    kd6VarN.h();
                    kd6VarN.T = false;
                }
                ((nd6) kd6VarN.S).zze = 0;
                return (nd6) kd6VarN.e();
            case 1:
                qe6 qe6Var = (qe6) qa5Var;
                le6 le6VarN = ne6.n();
                byte[] bArrA2 = gk6.a(qe6Var.m());
                ua5 ua5VarI2 = va5.i(0, bArrA2, bArrA2.length);
                if (le6VarN.T) {
                    le6VarN.h();
                    le6VarN.T = false;
                }
                ((ne6) le6VarN.S).zzg = ua5VarI2;
                ue6 ue6VarP = qe6Var.p();
                if (le6VarN.T) {
                    le6VarN.h();
                    le6VarN.T = false;
                }
                ne6.s((ne6) le6VarN.S, ue6VarP);
                if (le6VarN.T) {
                    le6VarN.h();
                    le6VarN.T = false;
                }
                ((ne6) le6VarN.S).zze = 0;
                return (ne6) le6VarN.e();
            case 2:
                xe6 xe6VarN = ze6.n();
                byte[] bArrA3 = gk6.a(((ef6) qa5Var).m());
                ua5 ua5VarI3 = va5.i(0, bArrA3, bArrA3.length);
                if (xe6VarN.T) {
                    xe6VarN.h();
                    xe6VarN.T = false;
                }
                ((ze6) xe6VarN.S).zzf = ua5VarI3;
                if (xe6VarN.T) {
                    xe6VarN.h();
                    xe6VarN.T = false;
                }
                ((ze6) xe6VarN.S).zze = 0;
                return (ze6) xe6VarN.e();
            case 3:
                ff6 ff6VarN = gf6.n();
                byte[] bArrA4 = gk6.a(((kf6) qa5Var).m());
                ua5 ua5VarI4 = va5.i(0, bArrA4, bArrA4.length);
                if (ff6VarN.T) {
                    ff6VarN.h();
                    ff6VarN.T = false;
                }
                ((gf6) ff6VarN.S).zzf = ua5VarI4;
                if (ff6VarN.T) {
                    ff6VarN.h();
                    ff6VarN.T = false;
                }
                ((gf6) ff6VarN.S).zze = 0;
                return (gf6) ff6VarN.e();
            case 4:
                rf6 rf6VarN = tf6.n();
                if (rf6VarN.T) {
                    rf6VarN.h();
                    rf6VarN.T = false;
                }
                ((tf6) rf6VarN.S).zze = 0;
                byte[] bArrA5 = gk6.a(32);
                ua5 ua5VarI5 = va5.i(0, bArrA5, bArrA5.length);
                if (rf6VarN.T) {
                    rf6VarN.h();
                    rf6VarN.T = false;
                }
                ((tf6) rf6VarN.S).zzf = ua5VarI5;
                return (tf6) rf6VarN.e();
            case 5:
                fj6 fj6Var = (fj6) qa5Var;
                cj6 cj6VarN = dj6.n();
                if (cj6VarN.T) {
                    cj6VarN.h();
                    cj6VarN.T = false;
                }
                dj6.r((dj6) cj6VarN.S, fj6Var);
                if (cj6VarN.T) {
                    cj6VarN.h();
                    cj6VarN.T = false;
                }
                ((dj6) cj6VarN.S).zze = 0;
                return (dj6) cj6VarN.e();
            case 6:
                kj6 kj6Var = (kj6) qa5Var;
                ij6 ij6VarN = jj6.n();
                if (ij6VarN.T) {
                    ij6VarN.h();
                    ij6VarN.T = false;
                }
                jj6.r((jj6) ij6VarN.S, kj6Var);
                if (ij6VarN.T) {
                    ij6VarN.h();
                    ij6VarN.T = false;
                }
                ((jj6) ij6VarN.S).zze = 0;
                return (jj6) ij6VarN.e();
            case 7:
                mj6 mj6VarN = rj6.n();
                if (mj6VarN.T) {
                    mj6VarN.h();
                    mj6VarN.T = false;
                }
                ((rj6) mj6VarN.S).zze = 0;
                byte[] bArrA6 = gk6.a(32);
                ua5 ua5VarI6 = va5.i(0, bArrA6, bArrA6.length);
                if (mj6VarN.T) {
                    mj6VarN.h();
                    mj6VarN.T = false;
                }
                ((rj6) mj6VarN.S).zzf = ua5VarI6;
                return (rj6) mj6VarN.e();
            case 8:
                lf6 lf6VarN = mf6.n();
                byte[] bArrA7 = gk6.a(((qf6) qa5Var).m());
                ua5 ua5VarI7 = va5.i(0, bArrA7, bArrA7.length);
                if (lf6VarN.T) {
                    lf6VarN.h();
                    lf6VarN.T = false;
                }
                ((mf6) lf6VarN.S).zzf = ua5VarI7;
                if (lf6VarN.T) {
                    lf6VarN.h();
                    lf6VarN.T = false;
                }
                ((mf6) lf6VarN.S).zze = 0;
                return (mf6) lf6VarN.e();
            case 9:
                eg6 eg6Var = (eg6) qa5Var;
                ECParameterSpec eCParameterSpecI = u06.i(ak5.e(eg6Var.o().p().q()));
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zj6.h.a("EC");
                keyPairGenerator.initialize(eCParameterSpecI);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                ECPoint w = eCPublicKey.getW();
                pg6 pg6VarO = rg6.o();
                if (pg6VarO.T) {
                    pg6VarO.h();
                    pg6VarO.T = false;
                }
                ((rg6) pg6VarO.S).zze = 0;
                jg6 jg6VarO = eg6Var.o();
                if (pg6VarO.T) {
                    pg6VarO.h();
                    pg6VarO.T = false;
                }
                rg6.u((rg6) pg6VarO.S, jg6VarO);
                byte[] byteArray = w.getAffineX().toByteArray();
                ua5 ua5VarI8 = va5.i(0, byteArray, byteArray.length);
                if (pg6VarO.T) {
                    pg6VarO.h();
                    pg6VarO.T = false;
                }
                ((rg6) pg6VarO.S).zzg = ua5VarI8;
                byte[] byteArray2 = w.getAffineY().toByteArray();
                ua5 ua5VarI9 = va5.i(0, byteArray2, byteArray2.length);
                if (pg6VarO.T) {
                    pg6VarO.h();
                    pg6VarO.T = false;
                }
                ((rg6) pg6VarO.S).zzh = ua5VarI9;
                rg6 rg6Var = (rg6) pg6VarO.e();
                mg6 mg6VarN = og6.n();
                if (mg6VarN.T) {
                    mg6VarN.h();
                    mg6VarN.T = false;
                }
                ((og6) mg6VarN.S).zze = 0;
                if (mg6VarN.T) {
                    mg6VarN.h();
                    mg6VarN.T = false;
                }
                ((og6) mg6VarN.S).zzf = rg6Var;
                byte[] byteArray3 = eCPrivateKey.getS().toByteArray();
                ua5 ua5VarI10 = va5.i(0, byteArray3, byteArray3.length);
                if (mg6VarN.T) {
                    mg6VarN.h();
                    mg6VarN.T = false;
                }
                ((og6) mg6VarN.S).zzg = ua5VarI10;
                return (og6) mg6VarN.e();
            case 10:
                oh6 oh6Var = (oh6) qa5Var;
                byte[] bArrC = b16.c();
                byte[] bArrD = b16.d(bArrC);
                bi6 bi6VarO = di6.o();
                if (bi6VarO.T) {
                    bi6VarO.h();
                    bi6VarO.T = false;
                }
                ((di6) bi6VarO.S).zze = 0;
                th6 th6VarO = oh6Var.o();
                if (bi6VarO.T) {
                    bi6VarO.h();
                    bi6VarO.T = false;
                }
                di6.t((di6) bi6VarO.S, th6VarO);
                ua5 ua5VarI11 = va5.i(0, bArrD, 32);
                if (bi6VarO.T) {
                    bi6VarO.h();
                    bi6VarO.T = false;
                }
                ((di6) bi6VarO.S).zzg = ua5VarI11;
                di6 di6Var = (di6) bi6VarO.e();
                wh6 wh6VarN = yh6.n();
                if (wh6VarN.T) {
                    wh6VarN.h();
                    wh6VarN.T = false;
                }
                ((yh6) wh6VarN.S).zze = 0;
                if (wh6VarN.T) {
                    wh6VarN.h();
                    wh6VarN.T = false;
                }
                ((yh6) wh6VarN.S).zzf = di6Var;
                ua5 ua5VarI12 = va5.i(0, bArrC, bArrC.length);
                if (wh6VarN.T) {
                    wh6VarN.h();
                    wh6VarN.T = false;
                }
                ((yh6) wh6VarN.S).zzg = ua5VarI12;
                return (yh6) wh6VarN.e();
            case 11:
                dd6 dd6Var = (dd6) qa5Var;
                wc6 wc6VarN = yc6.n();
                if (wc6VarN.T) {
                    wc6VarN.h();
                    wc6VarN.T = false;
                }
                ((yc6) wc6VarN.S).zze = 0;
                byte[] bArrA8 = gk6.a(dd6Var.m());
                ua5 ua5VarI13 = va5.i(0, bArrA8, bArrA8.length);
                if (wc6VarN.T) {
                    wc6VarN.h();
                    wc6VarN.T = false;
                }
                ((yc6) wc6VarN.S).zzf = ua5VarI13;
                hd6 hd6VarP = dd6Var.p();
                if (wc6VarN.T) {
                    wc6VarN.h();
                    wc6VarN.T = false;
                }
                yc6.t((yc6) wc6VarN.S, hd6VarP);
                return (yc6) wc6VarN.e();
            default:
                dh6 dh6Var = (dh6) qa5Var;
                zg6 zg6VarN = bh6.n();
                if (zg6VarN.T) {
                    zg6VarN.h();
                    zg6VarN.T = false;
                }
                ((bh6) zg6VarN.S).zze = 0;
                hh6 hh6VarQ = dh6Var.q();
                if (zg6VarN.T) {
                    zg6VarN.h();
                    zg6VarN.T = false;
                }
                bh6.t((bh6) zg6VarN.S, hh6VarQ);
                byte[] bArrA9 = gk6.a(dh6Var.m());
                ua5 ua5VarI14 = va5.i(0, bArrA9, bArrA9.length);
                if (zg6VarN.T) {
                    zg6VarN.h();
                    zg6VarN.T = false;
                }
                ((bh6) zg6VarN.S).zzg = ua5VarI14;
                return (bh6) zg6VarN.e();
        }
    }

    @Override // defpackage.cs
    public final /* synthetic */ qa5 b1(va5 va5Var) {
        switch (this.T) {
            case 0:
                return rd6.n(va5Var, bb5.a());
            case 1:
                return qe6.o(va5Var, bb5.a());
            case 2:
                return ef6.o(va5Var, bb5.a());
            case 3:
                return kf6.o(va5Var, bb5.a());
            case 4:
                return wf6.n(va5Var, bb5.a());
            case 5:
                return fj6.n(va5Var, bb5.a());
            case 6:
                return kj6.n(va5Var, bb5.a());
            case 7:
                return sj6.n(va5Var, bb5.a());
            case 8:
                return qf6.o(va5Var, bb5.a());
            case 9:
                return eg6.n(va5Var, bb5.a());
            case 10:
                return oh6.n(va5Var, bb5.a());
            case 11:
                return dd6.o(va5Var, bb5.a());
            default:
                return dh6.p(va5Var, bb5.a());
        }
    }

    @Override // defpackage.cs
    public Map c1() throws GeneralSecurityException {
        switch (this.T) {
            case 0:
                HashMap map = new HashMap();
                map.put("AES128_CTR_HMAC_SHA256", s16.m(16, 16, 1));
                map.put("AES128_CTR_HMAC_SHA256_RAW", s16.m(16, 16, 3));
                map.put("AES256_CTR_HMAC_SHA256", s16.m(32, 32, 1));
                map.put("AES256_CTR_HMAC_SHA256_RAW", s16.m(32, 32, 3));
                return Collections.unmodifiableMap(map);
            case 1:
                HashMap map2 = new HashMap();
                map2.put("AES128_EAX", s16.l(16, 1));
                map2.put("AES128_EAX_RAW", s16.l(16, 3));
                map2.put("AES256_EAX", s16.l(32, 1));
                map2.put("AES256_EAX_RAW", s16.l(32, 3));
                return Collections.unmodifiableMap(map2);
            case 2:
                HashMap map3 = new HashMap();
                map3.put("AES128_GCM", s16.n(16, 1));
                map3.put("AES128_GCM_RAW", s16.n(16, 3));
                map3.put("AES256_GCM", s16.n(32, 1));
                map3.put("AES256_GCM_RAW", s16.n(32, 3));
                return Collections.unmodifiableMap(map3);
            case 3:
                HashMap map4 = new HashMap();
                map4.put("AES128_GCM_SIV", s16.o(16, 1));
                map4.put("AES128_GCM_SIV_RAW", s16.o(16, 3));
                map4.put("AES256_GCM_SIV", s16.o(32, 1));
                map4.put("AES256_GCM_SIV_RAW", s16.o(32, 3));
                return Collections.unmodifiableMap(map4);
            case 4:
                HashMap map5 = new HashMap();
                map5.put("CHACHA20_POLY1305", new l76(wf6.m(), 1));
                map5.put("CHACHA20_POLY1305_RAW", new l76(wf6.m(), 3));
                return Collections.unmodifiableMap(map5);
            case 5:
            case 6:
            default:
                return super.c1();
            case 7:
                HashMap map6 = new HashMap();
                map6.put("XCHACHA20_POLY1305", new l76(sj6.m(), 1));
                map6.put("XCHACHA20_POLY1305_RAW", new l76(sj6.m(), 3));
                return Collections.unmodifiableMap(map6);
            case 8:
                HashMap map7 = new HashMap();
                of6 of6VarN = qf6.n();
                if (of6VarN.T) {
                    of6VarN.h();
                    of6VarN.T = false;
                }
                ((qf6) of6VarN.S).zze = 64;
                map7.put("AES256_SIV", new l76((qf6) of6VarN.e(), 1));
                of6 of6VarN2 = qf6.n();
                if (of6VarN2.T) {
                    of6VarN2.h();
                    of6VarN2.T = false;
                }
                ((qf6) of6VarN2.S).zze = 64;
                map7.put("AES256_SIV_RAW", new l76((qf6) of6VarN2.e(), 3));
                return Collections.unmodifiableMap(map7);
            case 9:
                HashMap map8 = new HashMap();
                a06 a06VarF = tj5.f("AES128_GCM");
                byte[] bArr = g46.e;
                map8.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", g46.m(3, a06VarF, bArr, 1));
                map8.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", g46.m(3, tj5.f("AES128_GCM"), bArr, 3));
                map8.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", g46.m(4, tj5.f("AES128_GCM"), bArr, 1));
                map8.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", g46.m(4, tj5.f("AES128_GCM"), bArr, 3));
                map8.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", g46.m(4, tj5.f("AES128_GCM"), bArr, 3));
                map8.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", g46.m(3, tj5.f("AES128_CTR_HMAC_SHA256"), bArr, 1));
                map8.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", g46.m(3, tj5.f("AES128_CTR_HMAC_SHA256"), bArr, 3));
                map8.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", g46.m(4, tj5.f("AES128_CTR_HMAC_SHA256"), bArr, 1));
                map8.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", g46.m(4, tj5.f("AES128_CTR_HMAC_SHA256"), bArr, 3));
                return Collections.unmodifiableMap(map8);
            case 10:
                HashMap map9 = new HashMap();
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", g46.l(3, 3, 3, 1));
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", g46.l(3, 3, 3, 3));
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", g46.l(3, 3, 4, 1));
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", g46.l(3, 3, 4, 3));
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", g46.l(3, 3, 5, 1));
                map9.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", g46.l(3, 3, 5, 3));
                map9.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", g46.l(4, 3, 3, 1));
                map9.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", g46.l(4, 3, 3, 3));
                map9.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", g46.l(4, 3, 4, 1));
                map9.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", g46.l(4, 3, 4, 3));
                map9.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", g46.l(5, 4, 3, 1));
                map9.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", g46.l(5, 4, 3, 3));
                map9.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", g46.l(5, 4, 4, 1));
                map9.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", g46.l(5, 4, 4, 3));
                map9.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", g46.l(6, 5, 3, 1));
                map9.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", g46.l(6, 5, 3, 3));
                map9.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", g46.l(6, 5, 4, 1));
                map9.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", g46.l(6, 5, 4, 3));
                return Collections.unmodifiableMap(map9);
            case 11:
                HashMap map10 = new HashMap();
                cd6 cd6VarN = dd6.n();
                cd6VarN.i();
                gd6 gd6VarN = hd6.n();
                gd6VarN.i();
                cd6VarN.j((hd6) gd6VarN.e());
                map10.put("AES_CMAC", new l76((dd6) cd6VarN.e(), 1));
                cd6 cd6VarN2 = dd6.n();
                cd6VarN2.i();
                gd6 gd6VarN2 = hd6.n();
                gd6VarN2.i();
                cd6VarN2.j((hd6) gd6VarN2.e());
                map10.put("AES256_CMAC", new l76((dd6) cd6VarN2.e(), 1));
                cd6 cd6VarN3 = dd6.n();
                cd6VarN3.i();
                gd6 gd6VarN3 = hd6.n();
                gd6VarN3.i();
                cd6VarN3.j((hd6) gd6VarN3.e());
                map10.put("AES256_CMAC_RAW", new l76((dd6) cd6VarN3.e(), 3));
                return Collections.unmodifiableMap(map10);
            case 12:
                HashMap map11 = new HashMap();
                map11.put("HMAC_SHA256_128BITTAG", s16.q(32, 16, 5, 1));
                map11.put("HMAC_SHA256_128BITTAG_RAW", s16.q(32, 16, 5, 3));
                map11.put("HMAC_SHA256_256BITTAG", s16.q(32, 32, 5, 1));
                map11.put("HMAC_SHA256_256BITTAG_RAW", s16.q(32, 32, 5, 3));
                map11.put("HMAC_SHA512_128BITTAG", s16.q(64, 16, 6, 1));
                map11.put("HMAC_SHA512_128BITTAG_RAW", s16.q(64, 16, 6, 3));
                map11.put("HMAC_SHA512_256BITTAG", s16.q(64, 32, 6, 1));
                map11.put("HMAC_SHA512_256BITTAG_RAW", s16.q(64, 32, 6, 3));
                map11.put("HMAC_SHA512_512BITTAG", s16.q(64, 64, 6, 1));
                map11.put("HMAC_SHA512_512BITTAG_RAW", s16.q(64, 64, 6, 3));
                return Collections.unmodifiableMap(map11);
        }
    }

    @Override // defpackage.cs
    public final void d1(qa5 qa5Var) throws GeneralSecurityException {
        switch (this.T) {
            case 0:
                rd6 rd6Var = (rd6) qa5Var;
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
                ee6 ee6VarO = rd6Var.o();
                hk6.a(ee6VarO.m());
                ie6 ie6VarP = ee6VarO.p();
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
                dh6 dh6VarP = rd6Var.p();
                if (dh6VarP.m() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                s16.s(dh6VarP.q());
                hk6.a(rd6Var.o().m());
                return;
            case 1:
                qe6 qe6Var = (qe6) qa5Var;
                hk6.a(qe6Var.m());
                if (qe6Var.p().m() != 12 && qe6Var.p().m() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                hk6.a(((ef6) qa5Var).m());
                return;
            case 3:
                hk6.a(((kf6) qa5Var).m());
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                kj6 kj6Var = (kj6) qa5Var;
                if (kj6Var.o().isEmpty() || !kj6Var.p()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case 7:
                return;
            case 8:
                qf6 qf6Var = (qf6) qa5Var;
                if (qf6Var.m() != 64) {
                    throw new InvalidAlgorithmParameterException(t00.o("invalid key size: ", qf6Var.m(), ". Valid keys must have 64 bytes."));
                }
                return;
            case 9:
                ak5.c(((eg6) qa5Var).o());
                return;
            case 10:
                q66.a(((oh6) qa5Var).o());
                return;
            case 11:
                dd6 dd6Var = (dd6) qa5Var;
                s16.r(dd6Var.p());
                if (dd6Var.m() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                return;
            default:
                dh6 dh6Var = (dh6) qa5Var;
                if (dh6Var.m() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                s16.s(dh6Var.q());
                return;
        }
    }
}
