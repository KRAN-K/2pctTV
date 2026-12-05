package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s06 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;

    public static void a(uq2 uq2Var, rq2 rq2Var) {
        rq2 rq2VarM = rq2Var;
        int i = 0;
        while (rq2VarM != null) {
            rq2 rq2Var2 = rq2VarM.R;
            int iN = rq2Var2 != null ? rq2Var2.n() : 0;
            rq2 rq2VarY = rq2VarM.y();
            uq2Var.e(rq2VarM, i);
            if (rq2Var2 != null && rq2VarM.R == null) {
                if (iN == rq2Var2.n()) {
                    rq2VarM = rq2Var2.m(rq2VarM.S);
                } else if (rq2VarY == null) {
                    i--;
                    rq2VarM = rq2Var2;
                } else {
                    rq2VarM = rq2VarY;
                }
            }
            if (rq2VarM.n() > 0) {
                rq2VarM = rq2VarM.m(0);
                i++;
            } else {
                while (rq2VarM.y() == null && i > 0) {
                    uq2Var.k(rq2VarM, i);
                    rq2VarM = rq2VarM.R;
                    i--;
                }
                uq2Var.k(rq2VarM, i);
                if (rq2VarM == rq2Var) {
                    return;
                } else {
                    rq2VarM = rq2VarM.y();
                }
            }
        }
    }

    public static final void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i2 = 0; i2 < i; i2++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static final boolean c(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length == bArr2.length) {
            int i = 0;
            for (int i2 = 0; i2 < bArr.length; i2++) {
                i |= bArr[i2] ^ bArr2[i2];
            }
            if (i == 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] d(byte[]... bArr) {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            int length = bArr2.length;
            if (i > Integer.MAX_VALUE - length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i += length;
        }
        byte[] bArr3 = new byte[i];
        int i2 = 0;
        for (byte[] bArr4 : bArr) {
            int length2 = bArr4.length;
            System.arraycopy(bArr4, 0, bArr3, i2, length2);
            i2 += length2;
        }
        return bArr3;
    }

    public static final byte[] e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length == bArr2.length) {
            return f(bArr, 0, bArr2, 0, length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final byte[] f(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (bArr.length - i3 < i || bArr2.length - i3 < i2) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr3[i4] = (byte) (bArr[i4 + i] ^ bArr2[i4 + i2]);
        }
        return bArr3;
    }
}
