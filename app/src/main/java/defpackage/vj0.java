package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vj0 extends FilterInputStream {
    public static final /* synthetic */ int Y = 0;
    public final wv3 R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public int X;

    public vj0(wv3 wv3Var) {
        super(wv3Var);
        this.W = true;
        this.X = 0;
        this.R = wv3Var;
        this.S = 0;
        this.T = 0;
        this.U = -1;
        System.nanoTime();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.W) {
            super.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        super.mark(i);
        this.U = this.S - this.T;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        boolean z = this.S != 0;
        if (this.V || (z && this.T <= 0)) {
            return -1;
        }
        if (Thread.currentThread().isInterrupted()) {
            this.V = true;
            return -1;
        }
        if (z && i2 > (i3 = this.T)) {
            i2 = i3;
        }
        int i4 = super.read(bArr, i, i2);
        if (i4 == -1) {
            return i4;
        }
        this.T -= i4;
        this.X += i4;
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        super.reset();
        int i = this.S;
        int i2 = this.U;
        this.T = i - i2;
        this.X = i2;
    }
}
