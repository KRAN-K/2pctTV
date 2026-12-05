package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z26 {
    public final int[] a;
    public final int b;
    public final /* synthetic */ int c;

    public z26(byte[] bArr, int i, int i2) throws InvalidKeyException {
        this.c = i2;
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.a = v26.c(bArr);
        this.b = i;
    }

    public final int a() {
        switch (this.c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    public final ByteBuffer b(int i, byte[] bArr) {
        int[] iArr;
        int[] iArrC = v26.c(bArr);
        switch (this.c) {
            case 0:
                int length = iArrC.length;
                if (length != 3) {
                    throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
                }
                iArr = new int[16];
                int[] iArr2 = v26.a;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                System.arraycopy(this.a, 0, iArr, iArr2.length, 8);
                iArr[12] = i;
                System.arraycopy(iArrC, 0, iArr, 13, 3);
                break;
                break;
            default:
                int length2 = iArrC.length;
                if (length2 != 6) {
                    throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(length2 * 32)));
                }
                iArr = new int[16];
                int[] iArr3 = new int[16];
                int[] iArr4 = v26.a;
                System.arraycopy(iArr4, 0, iArr3, 0, iArr4.length);
                System.arraycopy(this.a, 0, iArr3, iArr4.length, 8);
                iArr3[12] = iArrC[0];
                iArr3[13] = iArrC[1];
                iArr3[14] = iArrC[2];
                iArr3[15] = iArrC[3];
                v26.b(iArr3);
                iArr3[4] = iArr3[12];
                iArr3[5] = iArr3[13];
                iArr3[6] = iArr3[14];
                iArr3[7] = iArr3[15];
                int[] iArrCopyOf = Arrays.copyOf(iArr3, 8);
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                System.arraycopy(iArrCopyOf, 0, iArr, iArr4.length, 8);
                iArr[12] = i;
                iArr[13] = 0;
                iArr[14] = iArrC[4];
                iArr[15] = iArrC[5];
                break;
                break;
        }
        int[] iArr5 = (int[]) iArr.clone();
        v26.b(iArr5);
        for (int i2 = 0; i2 < 16; i2++) {
            iArr[i2] = iArr[i2] + iArr5[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr, 0, 16);
        return byteBufferOrder;
    }
}
