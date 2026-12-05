package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ek5 extends hi5 {
    public static final Logger Q = Logger.getLogger(ek5.class.getName());
    public static final boolean R = cs5.e;
    public j85 M;
    public final byte[] N;
    public final int O;
    public int P;

    public ek5(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.N = bArr;
        this.P = 0;
        this.O = i;
    }

    public static int n(int i, fj5 fj5Var, mp5 mp5Var) {
        int iA = fj5Var.a(mp5Var);
        int iQ = q(i << 3);
        return iQ + iQ + iA;
    }

    public static int o(int i) {
        if (i >= 0) {
            return q(i);
        }
        return 10;
    }

    public static int p(String str) {
        int length;
        try {
            length = ps5.c(str);
        } catch (ms5 unused) {
            length = str.getBytes(im5.a).length;
        }
        return q(length) + length;
    }

    public static int q(int i) {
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

    public static int r(long j) {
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

    public final void b(byte b) throws am0 {
        try {
            byte[] bArr = this.N;
            int i = this.P;
            this.P = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), 1), e, 9);
        }
    }

    public final void c(int i, byte[] bArr) throws am0 {
        try {
            System.arraycopy(bArr, 0, this.N, this.P, i);
            this.P += i;
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), Integer.valueOf(i)), e, 9);
        }
    }

    public final void d(int i, rj5 rj5Var) throws am0 {
        k((i << 3) | 2);
        k(rj5Var.f());
        c(rj5Var.f(), rj5Var.S);
    }

    public final void e(int i, int i2) throws am0 {
        k((i << 3) | 5);
        f(i2);
    }

    public final void f(int i) throws am0 {
        try {
            byte[] bArr = this.N;
            int i2 = this.P;
            int i3 = i2 + 1;
            this.P = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.P = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.P = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.P = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), 1), e, 9);
        }
    }

    public final void g(int i, long j) throws am0 {
        k((i << 3) | 1);
        h(j);
    }

    public final void h(long j) throws am0 {
        try {
            byte[] bArr = this.N;
            int i = this.P;
            int i2 = i + 1;
            this.P = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.P = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.P = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.P = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.P = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.P = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.P = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.P = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), 1), e, 9);
        }
    }

    public final void i(int i, String str) throws am0 {
        k((i << 3) | 2);
        int i2 = this.P;
        try {
            int iQ = q(str.length() * 3);
            int iQ2 = q(str.length());
            int i3 = this.O;
            byte[] bArr = this.N;
            if (iQ2 != iQ) {
                k(ps5.c(str));
                int i4 = this.P;
                this.P = ps5.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iQ2;
                this.P = i5;
                int iB = ps5.b(str, bArr, i5, i3 - i5);
                this.P = i2;
                k((iB - i2) - iQ2);
                this.P = iB;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new am0(e);
        } catch (ms5 e2) {
            this.P = i2;
            Q.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(im5.a);
            try {
                int length = bytes.length;
                k(length);
                c(length, bytes);
            } catch (IndexOutOfBoundsException e3) {
                throw new am0(e3);
            }
        }
    }

    public final void j(int i, int i2) {
        k((i << 3) | i2);
    }

    public final void k(int i) {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.N;
            if (i2 == 0) {
                int i3 = this.P;
                this.P = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.P;
                    this.P = i4 + 1;
                    bArr[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), 1), e, 9);
                }
            }
            throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(this.O), 1), e, 9);
        }
    }

    public final void l(int i, long j) {
        k(i << 3);
        m(j);
    }

    public final void m(long j) throws am0 {
        boolean z = R;
        int i = this.O;
        byte[] bArr = this.N;
        if (!z || i - this.P < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i2 = this.P;
                    this.P = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new am0(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.P), Integer.valueOf(i), 1), e, 9);
                }
            }
            int i3 = this.P;
            this.P = i3 + 1;
            bArr[i3] = (byte) j;
            return;
        }
        while ((j & (-128)) != 0) {
            int i4 = this.P;
            this.P = i4 + 1;
            cs5.c.d(bArr, cs5.f + ((long) i4), (byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        int i5 = this.P;
        this.P = i5 + 1;
        cs5.c.d(bArr, cs5.f + ((long) i5), (byte) j);
    }
}
