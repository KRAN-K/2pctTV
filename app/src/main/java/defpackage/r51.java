package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r51 extends InputStream {
    public static final ArrayDeque T;
    public tg3 R;
    public IOException S;

    static {
        char[] cArr = jw4.a;
        T = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.R.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.R.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.R.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.R.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try {
            return this.R.read(bArr);
        } catch (IOException e) {
            this.S = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.R.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        try {
            return this.R.skip(j);
        } catch (IOException e) {
            this.S = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        try {
            return this.R.read(bArr, i, i2);
        } catch (IOException e) {
            this.S = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        try {
            return this.R.read();
        } catch (IOException e) {
            this.S = e;
            return -1;
        }
    }
}
