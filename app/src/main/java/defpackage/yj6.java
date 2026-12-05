package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yj6 implements ty5 {
    public final dk6 a;
    public final i06 b;

    public yj6(dk6 dk6Var, i06 i06Var) {
        this.a = dk6Var;
        this.b = i06Var;
    }

    @Override // defpackage.ty5
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        tj6 tj6Var = (tj6) this.a;
        tj6Var.getClass();
        int length = bArr.length;
        int i = tj6Var.b;
        int i2 = Integer.MAX_VALUE - i;
        if (length > i2) {
            throw new GeneralSecurityException(cd2.l(i2, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[i + length];
        byte[] bArrA = gk6.a(i);
        System.arraycopy(bArrA, 0, bArr3, 0, i);
        int i3 = tj6Var.b;
        Cipher cipher = (Cipher) tj6.d.get();
        byte[] bArr4 = new byte[tj6Var.c];
        System.arraycopy(bArrA, 0, bArr4, 0, i);
        cipher.init(1, tj6Var.a, new IvParameterSpec(bArr4));
        if (cipher.doFinal(bArr, 0, length, bArr3, i3) != length) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
        return s06.d(bArr3, this.b.a(s06.d(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8))));
    }
}
