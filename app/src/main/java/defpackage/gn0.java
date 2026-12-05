package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gn0 extends InputStream {
    public final bn0 R;
    public final in0 S;
    public boolean U = false;
    public boolean V = false;
    public final byte[] T = new byte[1];

    public gn0(bn0 bn0Var, in0 in0Var) {
        this.R = bn0Var;
        this.S = in0Var;
    }

    public final void a() {
        if (this.U) {
            return;
        }
        this.R.e(this.S);
        this.U = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.V) {
            return;
        }
        this.R.close();
        this.V = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.T;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        r26.g(!this.V);
        a();
        int i3 = this.R.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }
}
