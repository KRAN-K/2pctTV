package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vj6 implements xy5 {
    public static final List c = Arrays.asList(64);
    public static final byte[] d = new byte[16];
    public final j45 a;
    public final byte[] b;

    public vj6(byte[] bArr) throws GeneralSecurityException {
        if (!zj5.c(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        int length = bArr.length;
        if (!c.contains(Integer.valueOf(length))) {
            throw new InvalidKeyException(t00.o("invalid key size: ", length, " bytes; key must have 64 bytes"));
        }
        int i = length >> 1;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
        this.b = Arrays.copyOfRange(bArr, i, length);
        this.a = new j45(bArrCopyOfRange);
    }

    @Override // defpackage.xy5
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrE;
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) zj6.e.a("AES/CTR/NoPadding");
        byte[][] bArr3 = {bArr2, bArr};
        byte[] bArr4 = d;
        j45 j45Var = this.a;
        byte[] bArrA = j45Var.a(16, bArr4);
        for (int i = 0; i <= 0; i++) {
            byte[] bArr5 = bArr3[i];
            if (bArr5 == null) {
                bArr5 = new byte[0];
            }
            bArrA = s06.e(ik5.d(bArrA), j45Var.a(16, bArr5));
        }
        byte[] bArr6 = bArr3[1];
        int length = bArr6.length;
        if (length >= 16) {
            int length2 = bArrA.length;
            if (length < length2) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int i2 = length - length2;
            bArrE = Arrays.copyOf(bArr6, length);
            for (int i3 = 0; i3 < bArrA.length; i3++) {
                int i4 = i2 + i3;
                bArrE[i4] = (byte) (bArrE[i4] ^ bArrA[i3]);
            }
        } else {
            int length3 = bArr6.length;
            if (length3 >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr6, 16);
            bArrCopyOf[length3] = -128;
            bArrE = s06.e(bArrCopyOf, ik5.d(bArrA));
        }
        byte[] bArrA2 = j45Var.a(16, bArrE);
        byte[] bArr7 = (byte[]) bArrA2.clone();
        bArr7[8] = (byte) (bArr7[8] & 127);
        bArr7[12] = (byte) (bArr7[12] & 127);
        cipher.init(1, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(bArr7));
        return s06.d(bArrA2, cipher.doFinal(bArr));
    }
}
