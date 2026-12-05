package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q16 {
    public final Class a;
    public final /* synthetic */ int b;

    public q16(int i, Class cls) {
        this.b = i;
        this.a = cls;
    }

    public final Object a(qa5 qa5Var) throws GeneralSecurityException {
        switch (this.b) {
            case 0:
                nd6 nd6Var = (nd6) qa5Var;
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
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                ae6 ae6VarP = nd6Var.p();
                q16 q16Var2 = (q16) mapUnmodifiableMap.get(dk6.class);
                if (q16Var2 == null) {
                    throw new IllegalArgumentException(cd2.p("Requested primitive class ", dk6.class.getCanonicalName(), " not supported."));
                }
                dk6 dk6Var = (dk6) q16Var2.a(ae6VarP);
                q16[] q16VarArr2 = {new q16(15, i06.class)};
                HashMap map2 = new HashMap();
                for (int i2 = 0; i2 <= 0; i2++) {
                    q16 q16Var3 = q16VarArr2[i2];
                    Class cls3 = q16Var3.a;
                    if (map2.containsKey(cls3)) {
                        throw new IllegalArgumentException(u95.f(cls3, "KeyTypeManager constructed with duplicate factories for primitive "));
                    }
                    map2.put(cls3, q16Var3);
                }
                Class cls4 = q16VarArr2[0].a;
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
                bh6 bh6VarQ = nd6Var.q();
                q16 q16Var4 = (q16) mapUnmodifiableMap2.get(i06.class);
                if (q16Var4 == null) {
                    throw new IllegalArgumentException(cd2.p("Requested primitive class ", i06.class.getCanonicalName(), " not supported."));
                }
                i06 i06Var = (i06) q16Var4.a(bh6VarQ);
                nd6Var.q().q().getClass();
                return new yj6(dk6Var, i06Var);
            case 1:
                ae6 ae6Var = (ae6) qa5Var;
                return new tj6(ae6Var.q().j(), ae6Var.p().m());
            case 2:
                ne6 ne6Var = (ne6) qa5Var;
                return new uj6(ne6Var.q().j(), ne6Var.p().m());
            case 3:
                return new m16(((ze6) qa5Var).p().j(), 1);
            case 4:
                return new k36(((gf6) qa5Var).p().j());
            case 5:
                return new m16(((tf6) qa5Var).p().j(), 2);
            case 6:
                g06.a(((dj6) qa5Var).p().o());
                throw null;
            case 7:
                g06.a(((jj6) qa5Var).p().o());
                throw null;
            case 8:
                return new m16(((rj6) qa5Var).p().j(), 3);
            case 9:
                return new vj6(((mf6) qa5Var).p().j());
            case 10:
                og6 og6Var = (og6) qa5Var;
                jg6 jg6VarN = og6Var.p().n();
                vg6 vg6VarP = jg6VarN.p();
                u06.g(ak5.e(vg6VarP.q()), og6Var.q().j());
                new b96(jg6VarN.m().o());
                vg6VarP.o().j();
                ak5.d(vg6VarP.r());
                ak5.f(jg6VarN.s());
                return new t14(17);
            case 11:
                rg6 rg6Var = (rg6) qa5Var;
                jg6 jg6VarN2 = rg6Var.n();
                vg6 vg6VarP2 = jg6VarN2.p();
                int iE = ak5.e(vg6VarP2.q());
                byte[] bArrJ = rg6Var.r().j();
                byte[] bArrJ2 = rg6Var.s().j();
                ECParameterSpec eCParameterSpecI = u06.i(iE);
                ECPoint eCPoint = new ECPoint(new BigInteger(1, bArrJ), new BigInteger(1, bArrJ2));
                u06.d(eCPoint, eCParameterSpecI.getCurve());
                return new xj6((ECPublicKey) ((KeyFactory) zj6.i.a("EC")).generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecI)), vg6VarP2.o().j(), ak5.d(vg6VarP2.r()), ak5.f(jg6VarN2.s()), new b96(jg6VarN2.m().o()));
            case 12:
                yh6 yh6Var = (yh6) qa5Var;
                if (!yh6Var.u()) {
                    throw new IllegalArgumentException("HpkePrivateKey is missing public_key field.");
                }
                if (!yh6Var.p().v()) {
                    throw new IllegalArgumentException("HpkePrivateKey.public_key is missing params field.");
                }
                if (yh6Var.q().f() == 0) {
                    throw new IllegalArgumentException("HpkePrivateKey.private_key is empty.");
                }
                th6 th6VarN = yh6Var.p().n();
                bk5.d(th6VarN);
                bk5.e(th6VarN);
                bk5.c(th6VarN);
                int iQ = th6VarN.q();
                int i3 = 1;
                if (iQ - 2 != 1) {
                    throw new IllegalArgumentException("Unable to determine KEM-encoding length for ".concat(o06.e(iQ)));
                }
                int iQ2 = yh6Var.p().n().q() - 2;
                if (iQ2 == 1) {
                    byte[] bArrJ3 = yh6Var.q().j();
                    byte[] bArrD = b16.d(bArrJ3);
                    ik6.a(bArrJ3);
                    ik6.a(bArrD);
                } else {
                    if (iQ2 != 2 && iQ2 != 3 && iQ2 != 4) {
                        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
                    }
                    byte[] bArrJ4 = yh6Var.q().j();
                    byte[] bArrJ5 = yh6Var.p().r().j();
                    int iQ3 = yh6Var.p().n().q() - 2;
                    if (iQ3 != 2) {
                        if (iQ3 == 3) {
                            i3 = 2;
                        } else {
                            if (iQ3 != 4) {
                                throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
                            }
                            i3 = 3;
                        }
                    }
                    ECPublicKey eCPublicKeyH = u06.h(u06.i(i3), bArrJ5);
                    ECPrivateKey eCPrivateKeyG = u06.g(i3, bArrJ4);
                    u06.e(eCPrivateKeyG, eCPublicKeyH);
                    u06.d(eCPublicKeyH.getW(), eCPrivateKeyG.getParams().getCurve());
                    ik6.a(bArrJ4);
                    ik6.a(bArrJ5);
                }
                return new t14(15);
            case 13:
                di6 di6Var = (di6) qa5Var;
                if (di6Var.r().f() == 0) {
                    throw new IllegalArgumentException("HpkePublicKey.public_key is empty.");
                }
                th6 th6VarN2 = di6Var.n();
                return new z56(di6Var, bk5.d(th6VarN2), bk5.e(th6VarN2), bk5.c(th6VarN2));
            case 14:
                yc6 yc6Var = (yc6) qa5Var;
                return new fk6(new j45(yc6Var.q().j()), yc6Var.p().m());
            default:
                bh6 bh6Var = (bh6) qa5Var;
                int iQ4 = bh6Var.q().q();
                SecretKeySpec secretKeySpec = new SecretKeySpec(bh6Var.r().j(), "HMAC");
                int iM = bh6Var.q().m();
                int i4 = iQ4 - 2;
                if (i4 == 1) {
                    return new fk6(new pq2("HMACSHA1", secretKeySpec), iM);
                }
                if (i4 == 2) {
                    return new fk6(new pq2("HMACSHA384", secretKeySpec), iM);
                }
                if (i4 == 3) {
                    return new fk6(new pq2("HMACSHA256", secretKeySpec), iM);
                }
                if (i4 == 4) {
                    return new fk6(new pq2("HMACSHA512", secretKeySpec), iM);
                }
                if (i4 == 5) {
                    return new fk6(new pq2("HMACSHA224", secretKeySpec), iM);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}
