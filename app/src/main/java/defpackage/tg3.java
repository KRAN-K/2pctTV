package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tg3 extends FilterInputStream {
    public volatile byte[] R;
    public int S;
    public int T;
    public int U;
    public int V;
    public final b96 W;

    public tg3(InputStream inputStream, b96 b96Var) {
        super(inputStream);
        this.U = -1;
        this.W = b96Var;
        this.R = (byte[]) b96Var.e(65536, byte[].class);
    }

    public static void f() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.U;
        if (i != -1) {
            int i2 = this.V - i;
            int i3 = this.T;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.S == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.W.e(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.R = bArr2;
                    this.W.i(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.V - this.U;
                this.V = i4;
                this.U = 0;
                this.S = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.V;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.S = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.U = -1;
            this.V = 0;
            this.S = i7;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.R == null || inputStream == null) {
            f();
            throw null;
        }
        return (this.S - this.V) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.R != null) {
            this.W.i(this.R);
            this.R = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void d() {
        if (this.R != null) {
            this.W.i(this.R);
            this.R = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.T = Math.max(this.T, i);
        this.U = this.V;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.R;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            f();
            throw null;
        }
        if (this.V >= this.S && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.R && (bArr = this.R) == null) {
            f();
            throw null;
        }
        int i = this.S;
        int i2 = this.V;
        if (i - i2 <= 0) {
            return -1;
        }
        this.V = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.R == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.U;
        if (-1 == i) {
            throw new am0("Mark has been invalidated, pos: " + this.V + " markLimit: " + this.T);
        }
        this.V = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.R;
        if (bArr == null) {
            f();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            f();
            throw null;
        }
        int i = this.S;
        int i2 = this.V;
        if (i - i2 >= j) {
            this.V = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.V = i;
        if (this.U == -1 || j > this.T) {
            return j2 + inputStream.skip(j - j2);
        }
        if (a(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.S;
        int i4 = this.V;
        if (i3 - i4 >= j - j2) {
            this.V = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.V = i3;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.R;
        if (bArr2 == null) {
            f();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i5 = this.V;
            int i6 = this.S;
            if (i5 < i6) {
                int i7 = i6 - i5;
                if (i7 >= i2) {
                    i7 = i2;
                }
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.V += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.U == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.R && (bArr2 = this.R) == null) {
                        f();
                        throw null;
                    }
                    int i8 = this.S;
                    int i9 = this.V;
                    i4 = i8 - i9;
                    if (i4 >= i3) {
                        i4 = i3;
                    }
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.V += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            f();
            throw null;
        }
    }
}
