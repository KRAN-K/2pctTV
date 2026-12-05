package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uo1 extends po1 {
    public boolean U;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.S) {
            return;
        }
        if (!this.U) {
            a();
        }
        this.S = true;
    }

    @Override // defpackage.po1, defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        xv1.f(hxVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        if (this.S) {
            throw new IllegalStateException("closed");
        }
        if (this.U) {
            return -1L;
        }
        long jS = super.s(hxVar, j);
        if (jS != -1) {
            return jS;
        }
        this.U = true;
        a();
        return -1L;
    }
}
