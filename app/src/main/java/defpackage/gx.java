package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gx extends OutputStream {
    public final /* synthetic */ hx R;

    public gx(hx hxVar) {
        this.R = hxVar;
    }

    public final String toString() {
        return this.R + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.R.Y(i);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        xv1.f(bArr, "data");
        this.R.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }
}
