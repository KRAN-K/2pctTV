package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xj6 implements az5 {
    public static final byte[] f = new byte[0];
    public final f34 a;
    public final String b;
    public final byte[] c;
    public final b96 d;
    public final int e;

    public xj6(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, b96 b96Var) throws GeneralSecurityException {
        u06.d(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.a = new f34(eCPublicKey, 20);
        this.c = bArr;
        this.b = str;
        this.e = i;
        this.d = b96Var;
    }

    @Override // defpackage.az5
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        t65 t65Var;
        b96 b96Var = this.d;
        int i = b96Var.a;
        ECPublicKey eCPublicKey = (ECPublicKey) this.a.S;
        ECParameterSpec params = eCPublicKey.getParams();
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zj6.h.a("EC");
        keyPairGenerator.initialize(params);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        ECPublicKey eCPublicKey2 = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
        byte[] bArrF = u06.f((ECPrivateKey) keyPairGenerateKeyPair.getPrivate(), eCPublicKey);
        byte[] bArrJ = u06.j(eCPublicKey2.getParams().getCurve(), this.e, eCPublicKey2.getW());
        byte[] bArrD = s06.d(bArrJ, bArrF);
        zj6 zj6Var = zj6.f;
        String str = this.b;
        Mac mac = (Mac) zj6Var.a(str);
        if (i > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr3 = this.c;
        if (bArr3 == null || bArr3.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr3, str));
        }
        byte[] bArr4 = new byte[i];
        mac.init(new SecretKeySpec(mac.doFinal(bArrD), str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i4 = i3 + length;
            if (i4 >= i) {
                break;
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, i3, length);
            i2++;
            i3 = i4;
        }
        System.arraycopy(bArrDoFinal, 0, bArr4, i3, i - i3);
        ik6 ik6VarA = ik6.a(bArrJ);
        byte[] bArr5 = ik6.a(bArr4).a;
        int length2 = bArr5.length;
        byte[] bArr6 = new byte[length2];
        System.arraycopy(bArr5, 0, bArr6, 0, length2);
        int i5 = b96Var.b;
        nd6 nd6Var = (nd6) b96Var.e;
        String str2 = (String) b96Var.c;
        int i6 = b96Var.a;
        if (length2 != i6) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (str2.equals(j16.b)) {
            xe6 xe6VarN = ze6.n();
            xe6VarN.b((ze6) b96Var.d);
            ua5 ua5VarI = va5.i(0, bArr6, i6);
            if (xe6VarN.T) {
                xe6VarN.h();
                xe6VarN.T = false;
            }
            ((ze6) xe6VarN.S).zzf = ua5VarI;
            t65Var = new t65((ty5) e16.c(str2, (ze6) xe6VarN.e(), ty5.class));
        } else if (str2.equals(j16.a)) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr6, 0, i5);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr6, i5, i6);
            yd6 yd6VarN = ae6.n();
            yd6VarN.b(nd6Var.p());
            ua5 ua5VarI2 = va5.i(0, bArrCopyOfRange, bArrCopyOfRange.length);
            if (yd6VarN.T) {
                yd6VarN.h();
                yd6VarN.T = false;
            }
            ((ae6) yd6VarN.S).zzg = ua5VarI2;
            ae6 ae6Var = (ae6) yd6VarN.e();
            zg6 zg6VarN = bh6.n();
            zg6VarN.b(nd6Var.q());
            ua5 ua5VarI3 = va5.i(0, bArrCopyOfRange2, bArrCopyOfRange2.length);
            if (zg6VarN.T) {
                zg6VarN.h();
                zg6VarN.T = false;
            }
            ((bh6) zg6VarN.S).zzg = ua5VarI3;
            bh6 bh6Var = (bh6) zg6VarN.e();
            kd6 kd6VarN = nd6.n();
            int iM = nd6Var.m();
            if (kd6VarN.T) {
                kd6VarN.h();
                kd6VarN.T = false;
            }
            ((nd6) kd6VarN.S).zze = iM;
            if (kd6VarN.T) {
                kd6VarN.h();
                kd6VarN.T = false;
            }
            ((nd6) kd6VarN.S).zzf = ae6Var;
            if (kd6VarN.T) {
                kd6VarN.h();
                kd6VarN.T = false;
            }
            nd6.t((nd6) kd6VarN.S, bh6Var);
            t65Var = new t65((ty5) e16.c(str2, (nd6) kd6VarN.e(), ty5.class));
        } else {
            if (!str2.equals(y36.a)) {
                throw new GeneralSecurityException("unknown DEM key type");
            }
            lf6 lf6VarN = mf6.n();
            lf6VarN.b((mf6) b96Var.f);
            ua5 ua5VarI4 = va5.i(0, bArr6, i6);
            if (lf6VarN.T) {
                lf6VarN.h();
                lf6VarN.T = false;
            }
            ((mf6) lf6VarN.S).zzf = ua5VarI4;
            t65Var = new t65((xy5) e16.c(str2, (mf6) lf6VarN.e(), xy5.class));
        }
        ty5 ty5Var = (ty5) t65Var.S;
        byte[] bArr7 = f;
        byte[] bArrZza = ty5Var != null ? ty5Var.zza(bArr, bArr7) : ((xy5) t65Var.T).zza(bArr, bArr7);
        byte[] bArr8 = ik6VarA.a;
        int length3 = bArr8.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr8, 0, bArr9, 0, length3);
        return ByteBuffer.allocate(length3 + bArrZza.length).put(bArr9).put(bArrZza).array();
    }
}
