package defpackage;

import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b16 {
    public static final byte[] a = new byte[0];

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i = 32;
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] jArr = new long[11];
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        int i2 = 0;
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        int i3 = bArrCopyOf[31] & 127;
        bArrCopyOf[31] = (byte) i3;
        bArrCopyOf[31] = (byte) (i3 | 64);
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, 32);
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        for (int i4 = 0; i4 < 7; i4++) {
            byte[][] bArr3 = d16.a;
            if (s06.c(bArr3[i4], bArrCopyOf2)) {
                throw new InvalidKeyException("Banned public key: ".concat(z06.b(bArr3[i4])));
            }
        }
        int i5 = 10;
        long[] jArr2 = new long[10];
        for (int i6 = 0; i6 < 10; i6++) {
            int i7 = f16.a[i6];
            jArr2[i6] = (((((long) (bArrCopyOf2[i7 + 3] & 255)) << 24) | ((((long) (bArrCopyOf2[i7] & 255)) | (((long) (bArrCopyOf2[i7 + 1] & 255)) << 8)) | (((long) (bArrCopyOf2[i7 + 2] & 255)) << 16))) >> f16.b[i6]) & ((long) f16.c[i6 & 1]);
        }
        long[] jArr3 = new long[19];
        long[] jArr4 = new long[19];
        jArr4[0] = 1;
        long[] jArr5 = new long[19];
        jArr5[0] = 1;
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        long[] jArr8 = new long[19];
        jArr8[0] = 1;
        long[] jArr9 = new long[19];
        long[] jArr10 = new long[19];
        jArr10[0] = 1;
        System.arraycopy(jArr2, 0, jArr3, 0, 10);
        while (i2 < i) {
            int i8 = bArrCopyOf[31 - i2] & 255;
            int i9 = 0;
            while (i9 < 8) {
                int i10 = (i8 >> (7 - i9)) & 1;
                d16.g(jArr5, jArr3, i10);
                d16.g(jArr6, jArr4, i10);
                byte[] bArr4 = bArrCopyOf;
                long[] jArrCopyOf = Arrays.copyOf(jArr5, 10);
                int i11 = i8;
                long[] jArr11 = new long[19];
                int i12 = i2;
                long[] jArr12 = new long[19];
                int i13 = i9;
                long[] jArr13 = new long[19];
                long[] jArr14 = jArr;
                long[] jArr15 = new long[19];
                long[] jArr16 = new long[19];
                long[] jArr17 = jArr10;
                long[] jArr18 = new long[19];
                long[] jArr19 = new long[19];
                f16.g(jArr5, jArr5, jArr6);
                f16.f(jArr6, jArrCopyOf, jArr6);
                long[] jArrCopyOf2 = Arrays.copyOf(jArr3, 10);
                f16.g(jArr3, jArr3, jArr4);
                f16.f(jArr4, jArrCopyOf2, jArr4);
                f16.b(jArr15, jArr3, jArr6);
                f16.b(jArr16, jArr5, jArr4);
                f16.d(jArr15);
                f16.c(jArr15);
                f16.d(jArr16);
                f16.c(jArr16);
                long[] jArr20 = jArr3;
                System.arraycopy(jArr15, 0, jArrCopyOf2, 0, 10);
                f16.g(jArr15, jArr15, jArr16);
                f16.f(jArr16, jArrCopyOf2, jArr16);
                f16.e(jArr19, jArr15);
                f16.e(jArr18, jArr16);
                f16.b(jArr16, jArr18, jArr2);
                f16.d(jArr16);
                f16.c(jArr16);
                System.arraycopy(jArr19, 0, jArr7, 0, 10);
                System.arraycopy(jArr16, 0, jArr8, 0, 10);
                f16.e(jArr12, jArr5);
                f16.e(jArr13, jArr6);
                f16.b(jArr9, jArr12, jArr13);
                f16.d(jArr9);
                f16.c(jArr9);
                f16.f(jArr13, jArr12, jArr13);
                Arrays.fill(jArr11, 10, 18, 0L);
                int i14 = 0;
                for (int i15 = 10; i14 < i15; i15 = 10) {
                    jArr11[i14] = jArr13[i14] * 121665;
                    i14++;
                }
                f16.c(jArr11);
                f16.g(jArr11, jArr11, jArr12);
                f16.b(jArr17, jArr13, jArr11);
                f16.d(jArr17);
                f16.c(jArr17);
                d16.g(jArr9, jArr7, i10);
                d16.g(jArr17, jArr8, i10);
                i9 = i13 + 1;
                long[] jArr21 = jArr5;
                jArr5 = jArr9;
                jArr9 = jArr21;
                long[] jArr22 = jArr6;
                jArr6 = jArr17;
                jArr10 = jArr22;
                long[] jArr23 = jArr8;
                jArr8 = jArr4;
                jArr4 = jArr23;
                i8 = i11;
                jArr3 = jArr7;
                bArrCopyOf = bArr4;
                i2 = i12;
                jArr = jArr14;
                jArr7 = jArr20;
            }
            i2++;
            i = 32;
            i5 = 10;
        }
        long[] jArr24 = jArr;
        int i16 = i5;
        long[] jArr25 = new long[i16];
        long[] jArr26 = new long[i16];
        long[] jArr27 = new long[i16];
        long[] jArr28 = new long[i16];
        long[] jArr29 = new long[i16];
        long[] jArr30 = new long[i16];
        long[] jArr31 = new long[i16];
        long[] jArr32 = new long[i16];
        long[] jArr33 = new long[i16];
        long[] jArr34 = new long[i16];
        long[] jArr35 = jArr3;
        long[] jArr36 = new long[i16];
        f16.e(jArr26, jArr6);
        f16.e(jArr36, jArr26);
        f16.e(jArr34, jArr36);
        f16.a(jArr27, jArr34, jArr6);
        f16.a(jArr28, jArr27, jArr26);
        f16.e(jArr34, jArr28);
        f16.a(jArr29, jArr34, jArr27);
        f16.e(jArr34, jArr29);
        f16.e(jArr36, jArr34);
        f16.e(jArr34, jArr36);
        f16.e(jArr36, jArr34);
        f16.e(jArr34, jArr36);
        f16.a(jArr30, jArr34, jArr29);
        f16.e(jArr34, jArr30);
        f16.e(jArr36, jArr34);
        for (int i17 = 2; i17 < 10; i17 += 2) {
            f16.e(jArr34, jArr36);
            f16.e(jArr36, jArr34);
        }
        f16.a(jArr31, jArr36, jArr30);
        f16.e(jArr34, jArr31);
        f16.e(jArr36, jArr34);
        for (int i18 = 2; i18 < 20; i18 += 2) {
            f16.e(jArr34, jArr36);
            f16.e(jArr36, jArr34);
        }
        f16.a(jArr34, jArr36, jArr31);
        f16.e(jArr36, jArr34);
        f16.e(jArr34, jArr36);
        for (int i19 = 2; i19 < 10; i19 += 2) {
            f16.e(jArr36, jArr34);
            f16.e(jArr34, jArr36);
        }
        f16.a(jArr32, jArr34, jArr30);
        f16.e(jArr34, jArr32);
        f16.e(jArr36, jArr34);
        for (int i20 = 2; i20 < 50; i20 += 2) {
            f16.e(jArr34, jArr36);
            f16.e(jArr36, jArr34);
        }
        f16.a(jArr33, jArr36, jArr32);
        f16.e(jArr36, jArr33);
        f16.e(jArr34, jArr36);
        for (int i21 = 2; i21 < 100; i21 += 2) {
            f16.e(jArr36, jArr34);
            f16.e(jArr34, jArr36);
        }
        f16.a(jArr36, jArr34, jArr33);
        f16.e(jArr34, jArr36);
        f16.e(jArr36, jArr34);
        for (int i22 = 2; i22 < 50; i22 += 2) {
            f16.e(jArr34, jArr36);
            f16.e(jArr36, jArr34);
        }
        f16.a(jArr34, jArr36, jArr32);
        f16.e(jArr36, jArr34);
        f16.e(jArr34, jArr36);
        f16.e(jArr36, jArr34);
        f16.e(jArr34, jArr36);
        f16.e(jArr36, jArr34);
        f16.a(jArr25, jArr36, jArr28);
        f16.a(jArr24, jArr5, jArr25);
        long[] jArr37 = new long[10];
        long[] jArr38 = new long[10];
        long[] jArr39 = new long[11];
        long[] jArr40 = new long[11];
        long[] jArr41 = new long[11];
        f16.a(jArr37, jArr2, jArr24);
        f16.g(jArr38, jArr2, jArr24);
        long[] jArr42 = new long[10];
        jArr42[0] = 486662;
        f16.g(jArr40, jArr38, jArr42);
        f16.a(jArr40, jArr40, jArr4);
        f16.g(jArr40, jArr40, jArr35);
        f16.a(jArr40, jArr40, jArr37);
        f16.a(jArr40, jArr40, jArr35);
        for (int i23 = 0; i23 < 10; i23++) {
            jArr39[i23] = jArr40[i23] * 4;
        }
        f16.c(jArr39);
        f16.a(jArr40, jArr37, jArr4);
        f16.f(jArr40, jArr40, jArr4);
        f16.a(jArr41, jArr38, jArr35);
        f16.g(jArr40, jArr40, jArr41);
        f16.e(jArr40, jArr40);
        if (s06.c(f16.h(jArr39), f16.h(jArr40))) {
            return f16.h(jArr24);
        }
        throw new IllegalStateException("Arithmetic error in curve multiplication with the public key: ".concat(z06.b(bArr2)));
    }

    public static byte[] c() {
        byte[] bArrA = gk6.a(32);
        bArrA[0] = (byte) (bArrA[0] | 7);
        int i = bArrA[31] & 63;
        bArrA[31] = (byte) i;
        bArrA[31] = (byte) (i | 128);
        return bArrA;
    }

    public static byte[] d(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] bArr2 = new byte[32];
        bArr2[0] = 9;
        return b(bArr, bArr2);
    }
}
