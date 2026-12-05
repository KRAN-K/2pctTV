package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wv3 extends FilterInputStream {
    public static final rt0 W = new rt0(new r80(4));
    public byte[] R;
    public int S;
    public int T;
    public int U;
    public boolean V;

    public wv3(InputStream inputStream) {
        super(inputStream);
        this.U = -1;
        this.V = false;
        if (inputStream == null) {
            this.V = true;
        }
    }

    public final void a() throws IOException {
        if (this.V) {
            return;
        }
        if (this.R == null) {
            this.R = (byte[]) W.h();
        }
        int i = this.U;
        if (i < 0) {
            this.S = 0;
        } else {
            int i2 = this.S;
            if (i2 >= 8192) {
                if (i > 0) {
                    int i3 = i2 - i;
                    byte[] bArr = this.R;
                    System.arraycopy(bArr, i, bArr, 0, i3);
                    this.S = i3;
                    this.U = 0;
                } else {
                    this.U = -1;
                    this.S = 0;
                }
            }
        }
        this.T = this.S;
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr2 = this.R;
        int i4 = this.S;
        int i5 = inputStream.read(bArr2, i4, bArr2.length - i4);
        if (i5 > 0) {
            this.T = this.S + i5;
            while (this.R.length - this.T > 0 && ((FilterInputStream) this).in.available() >= 1) {
                InputStream inputStream2 = ((FilterInputStream) this).in;
                byte[] bArr3 = this.R;
                int i6 = this.T;
                i5 = inputStream2.read(bArr3, i6, bArr3.length - i6);
                if (i5 <= 0) {
                    break;
                } else {
                    this.T += i5;
                }
            }
        }
        if (i5 == -1) {
            this.V = true;
            super.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i;
        if (this.R != null && (i = this.T - this.S) > 0) {
            return i;
        }
        if (this.V) {
            return 0;
        }
        return ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (((FilterInputStream) this).in != null) {
            super.close();
        }
        byte[] bArr = this.R;
        if (bArr == null) {
            return;
        }
        W.D(bArr);
        this.R = null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        if (i > 8192) {
            throw new IllegalArgumentException("Read-ahead limit is greater than buffer size");
        }
        this.U = this.S;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.S >= this.T) {
            a();
            if (this.S >= this.T) {
                return -1;
            }
        }
        qw4.h(this.R);
        byte[] bArr = this.R;
        int i = this.S;
        this.S = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        int i = this.U;
        if (i < 0) {
            throw new IOException("Resetting to invalid mark");
        }
        this.S = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        qw4.h(bArr);
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.T - this.S;
        if (i3 <= 0) {
            if (!this.V && this.U < 0) {
                int i4 = ((FilterInputStream) this).in.read(bArr, i, i2);
                if (i4 == -1) {
                    this.V = true;
                    super.close();
                }
                return i4;
            }
            a();
            i3 = this.T - this.S;
        }
        int iMin = Math.min(i3, i2);
        if (iMin <= 0) {
            return -1;
        }
        qw4.h(this.R);
        System.arraycopy(this.R, this.S, bArr, i, iMin);
        this.S += iMin;
        return iMin;
    }
}
