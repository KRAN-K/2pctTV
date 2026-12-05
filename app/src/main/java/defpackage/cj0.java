package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cj0 extends FilterInputStream {
    public final long R;
    public int S;

    public cj0(InputStream inputStream, long j) {
        super(inputStream);
        this.R = j;
    }

    public final void a(int i) throws IOException {
        if (i >= 0) {
            this.S += i;
            return;
        }
        long j = this.S;
        long j2 = this.R;
        if (j2 - j <= 0) {
            return;
        }
        StringBuilder sbR = t00.r("Failed to read all expected data, expected: ", j2, ", but read: ");
        sbR.append(this.S);
        throw new IOException(sbR.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.R - ((long) this.S), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        i = super.read();
        a(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        a(i3);
        return i3;
    }
}
