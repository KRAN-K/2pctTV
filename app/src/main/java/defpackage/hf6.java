package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hf6 extends ok5 {
    public static final Logger f = Logger.getLogger(hf6.class.getName());
    public static final boolean g = ej6.e;
    public j85 b;
    public final byte[] c;
    public final int d;
    public int e;

    public hf6(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    public static int p(int i) {
        if (i >= 0) {
            return r(i);
        }
        return 10;
    }

    public static int q(String str) {
        int length;
        try {
            length = hj6.c(str);
        } catch (gj6 unused) {
            length = str.getBytes(ig6.a).length;
        }
        return r(length) + length;
    }

    public static int r(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int s(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            j >>>= 14;
            i += 2;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public final void d(byte b) throws am0 {
        try {
            byte[] bArr = this.c;
            int i = this.e;
            this.e = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e, 10);
        }
    }

    public final void e(int i, byte[] bArr) throws am0 {
        try {
            System.arraycopy(bArr, 0, this.c, this.e, i);
            this.e += i;
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), Integer.valueOf(i)), e, 10);
        }
    }

    public final void f(int i, we6 we6Var) throws am0 {
        m((i << 3) | 2);
        m(we6Var.f());
        e(we6Var.f(), we6Var.S);
    }

    public final void g(int i, int i2) throws am0 {
        m((i << 3) | 5);
        h(i2);
    }

    public final void h(int i) throws am0 {
        try {
            byte[] bArr = this.c;
            int i2 = this.e;
            int i3 = i2 + 1;
            this.e = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.e = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.e = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.e = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e, 10);
        }
    }

    public final void i(int i, long j) throws am0 {
        m((i << 3) | 1);
        j(j);
    }

    public final void j(long j) throws am0 {
        try {
            byte[] bArr = this.c;
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.e = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.e = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.e = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.e = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.e = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.e = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.e = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e, 10);
        }
    }

    public final void k(int i, String str) throws am0 {
        m((i << 3) | 2);
        int i2 = this.e;
        try {
            int iR = r(str.length() * 3);
            int iR2 = r(str.length());
            int i3 = this.d;
            byte[] bArr = this.c;
            if (iR2 != iR) {
                m(hj6.c(str));
                int i4 = this.e;
                this.e = hj6.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iR2;
                this.e = i5;
                int iB = hj6.b(str, bArr, i5, i3 - i5);
                this.e = i2;
                m((iB - i2) - iR2);
                this.e = iB;
            }
        } catch (gj6 e) {
            this.e = i2;
            f.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(ig6.a);
            try {
                int length = bytes.length;
                m(length);
                e(length, bytes);
            } catch (IndexOutOfBoundsException e2) {
                throw new am0(e2);
            }
        } catch (IndexOutOfBoundsException e3) {
            throw new am0(e3);
        }
    }

    public final void l(int i, int i2) {
        m((i << 3) | i2);
    }

    public final void m(int i) {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.c;
            if (i2 == 0) {
                int i3 = this.e;
                this.e = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.e;
                    this.e = i4 + 1;
                    bArr[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e, 10);
                }
            }
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e, 10);
        }
    }

    public final void n(int i, long j) throws am0 {
        m(i << 3);
        o(j);
    }

    public final void o(long j) throws am0 {
        boolean z = g;
        int i = this.d;
        byte[] bArr = this.c;
        if (!z || i - this.e < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i2 = this.e;
                    this.e = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(i), 1), e, 10);
                }
            }
            int i3 = this.e;
            this.e = i3 + 1;
            bArr[i3] = (byte) j;
            return;
        }
        while (true) {
            int i4 = (int) j;
            if ((j & (-128)) == 0) {
                int i5 = this.e;
                this.e = i5 + 1;
                ej6.c.d(bArr, ej6.f + ((long) i5), (byte) i4);
                return;
            }
            int i6 = this.e;
            this.e = i6 + 1;
            ej6.c.d(bArr, ej6.f + i6, (byte) ((i4 & 127) | 128));
            j >>>= 7;
        }
    }
}
