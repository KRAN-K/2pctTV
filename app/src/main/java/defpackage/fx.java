package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fx extends InputStream {
    public final /* synthetic */ int R;
    public final /* synthetic */ rx S;

    public /* synthetic */ fx(rx rxVar, int i) {
        this.R = i;
        this.S = rxVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jMin;
        switch (this.R) {
            case 0:
                jMin = Math.min(((hx) this.S).S, Integer.MAX_VALUE);
                break;
            default:
                cg3 cg3Var = (cg3) this.S;
                if (cg3Var.T) {
                    throw new IOException("closed");
                }
                jMin = Math.min(cg3Var.S.S, Integer.MAX_VALUE);
                break;
        }
        return (int) jMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.R) {
            case 0:
                break;
            default:
                ((cg3) this.S).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.R) {
            case 0:
                hx hxVar = (hx) this.S;
                if (hxVar.S > 0) {
                    return hxVar.readByte() & 255;
                }
                return -1;
            default:
                cg3 cg3Var = (cg3) this.S;
                hx hxVar2 = cg3Var.S;
                if (cg3Var.T) {
                    throw new IOException("closed");
                }
                if (hxVar2.S == 0 && cg3Var.R.s(hxVar2, 8192L) == -1) {
                    return -1;
                }
                return hxVar2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.R) {
            case 0:
                return ((hx) this.S) + ".inputStream()";
            default:
                return ((cg3) this.S) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.R) {
            case 0:
                xv1.f(bArr, "sink");
                return ((hx) this.S).read(bArr, i, i2);
            default:
                xv1.f(bArr, "data");
                cg3 cg3Var = (cg3) this.S;
                hx hxVar = cg3Var.S;
                if (!cg3Var.T) {
                    k16.b(bArr.length, i, i2);
                    if (hxVar.S == 0 && cg3Var.R.s(hxVar, 8192L) == -1) {
                        return -1;
                    }
                    return hxVar.read(bArr, i, i2);
                }
                throw new IOException("closed");
        }
    }

    private final void a() {
    }
}
