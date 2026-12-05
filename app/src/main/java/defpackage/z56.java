package defpackage;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z56 implements az5 {
    public static final byte[] e = new byte[0];
    public final di6 a;
    public final b66 b;
    public final m56 c;
    public final yz5 d;

    public z56(di6 di6Var, b66 b66Var, yz5 yz5Var, m56 m56Var) {
        this.a = di6Var;
        this.b = b66Var;
        this.d = yz5Var;
        this.c = m56Var;
    }

    @Override // defpackage.az5
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrE;
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        di6 di6Var = this.a;
        b66 b66Var = this.b;
        yz5 yz5Var = this.d;
        m56 m56Var = this.c;
        k65 k65VarA = b66Var.a(di6Var.r().j());
        byte[] bArr3 = (byte[]) k65VarA.T;
        byte[] bArr4 = (byte[]) k65VarA.S;
        byte[] bArrD = s06.d(q66.n, b66Var.zzb(), yz5Var.b(), m56Var.zzb());
        byte[] bArr5 = q66.l;
        byte[] bArr6 = ah2.X;
        byte[] bArr7 = q66.o;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrD2 = s06.d(q66.a, yz5Var.d(s06.d(bArr7, bArrD, "psk_id_hash".getBytes(charset), bArr6), bArr5), yz5Var.d(s06.d(bArr7, bArrD, "info_hash".getBytes(charset), bArr2), bArr5));
        byte[] bArrD3 = yz5Var.d(s06.d(bArr7, bArrD, "secret".getBytes(charset), bArr6), bArr4);
        int iZza = m56Var.zza();
        byte[] bArrC = yz5Var.c(bArrD3, s06.d(q66.b(2, iZza), bArr7, bArrD, "key".getBytes(charset), bArrD2), iZza);
        byte[] bArrC2 = yz5Var.c(bArrD3, s06.d(q66.b(2, 12), bArr7, bArrD, "base_nonce".getBytes(charset), bArrD2), 12);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(96).subtract(bigInteger);
        ah2 ah2Var = new ah2();
        ah2Var.T = BigInteger.ZERO;
        ah2Var.S = bigIntegerSubtract;
        ah2Var.R = m56Var;
        byte[] bArr8 = e;
        synchronized (ah2Var) {
            try {
                byte[] byteArray = ((BigInteger) ah2Var.T).toByteArray();
                int length = byteArray.length;
                if (length != 12) {
                    if (length > 13) {
                        throw new GeneralSecurityException("integer too large");
                    }
                    if (length != 13) {
                        byte[] bArr9 = new byte[12];
                        System.arraycopy(byteArray, 0, bArr9, 12 - length, length);
                        byteArray = bArr9;
                    } else {
                        if (byteArray[0] != 0) {
                            throw new GeneralSecurityException("integer too large");
                        }
                        byteArray = Arrays.copyOfRange(byteArray, 1, 13);
                    }
                }
                bArrE = s06.e(bArrC2, byteArray);
                if (((BigInteger) ah2Var.T).compareTo((BigInteger) ah2Var.S) >= 0) {
                    throw new GeneralSecurityException("message limit reached");
                }
                ah2Var.T = ((BigInteger) ah2Var.T).add(bigInteger);
            } catch (Throwable th) {
                throw th;
            }
        }
        return s06.d(bArr3, ((m56) ah2Var.R).c(bArrC, bArrE, bArr, bArr8));
    }
}
