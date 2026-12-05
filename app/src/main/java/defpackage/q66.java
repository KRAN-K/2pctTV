package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class q66 {
    public static final byte[] a = b(1, 0);
    public static final byte[] b = b(2, 32);
    public static final byte[] c = b(2, 16);
    public static final byte[] d = b(2, 17);
    public static final byte[] e = b(2, 18);
    public static final byte[] f = b(2, 1);
    public static final byte[] g = b(2, 2);
    public static final byte[] h = b(2, 3);
    public static final byte[] i = b(2, 1);
    public static final byte[] j = b(2, 2);
    public static final byte[] k = b(2, 3);
    public static final byte[] l = new byte[0];
    public static final byte[] m;
    public static final byte[] n;
    public static final byte[] o;

    static {
        Charset charset = StandardCharsets.UTF_8;
        m = "KEM".getBytes(charset);
        n = "HPKE".getBytes(charset);
        o = "HPKE-v1".getBytes(charset);
    }

    public static void a(th6 th6Var) throws GeneralSecurityException {
        if (th6Var.q() == 2 || th6Var.q() == 1) {
            throw new GeneralSecurityException("Invalid KEM param: ".concat(o06.e(th6Var.q())));
        }
        String str = "UNRECOGNIZED";
        if (th6Var.p() == 2 || th6Var.p() == 1) {
            int iP = th6Var.p();
            if (iP == 2) {
                str = "KDF_UNKNOWN";
            } else if (iP == 3) {
                str = "HKDF_SHA256";
            } else if (iP == 4) {
                str = "HKDF_SHA384";
            } else if (iP == 5) {
                str = "HKDF_SHA512";
            }
            throw new GeneralSecurityException("Invalid KDF param: ".concat(str));
        }
        if (th6Var.o() == 2 || th6Var.o() == 1) {
            int iO = th6Var.o();
            if (iO == 2) {
                str = "AEAD_UNKNOWN";
            } else if (iO == 3) {
                str = "AES_128_GCM";
            } else if (iO == 4) {
                str = "AES_256_GCM";
            } else if (iO == 5) {
                str = "CHACHA20_POLY1305";
            }
            throw new GeneralSecurityException("Invalid AEAD param: ".concat(str));
        }
    }

    public static byte[] b(int i2, int i3) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) ((i3 >> (((i2 - i4) - 1) * 8)) & 255);
        }
        return bArr;
    }
}
