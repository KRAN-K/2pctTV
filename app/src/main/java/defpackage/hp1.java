package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hp1 implements rx3 {
    public final rx R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;

    public hp1(rx rxVar) {
        xv1.f(rxVar, "source");
        this.R = rxVar;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        int i;
        int i2;
        xv1.f(hxVar, "sink");
        do {
            int i3 = this.V;
            rx rxVar = this.R;
            if (i3 == 0) {
                rxVar.skip(this.W);
                this.W = 0;
                if ((this.T & 4) == 0) {
                    i = this.U;
                    int iS = kw4.s(rxVar);
                    this.V = iS;
                    this.S = iS;
                    int i4 = rxVar.readByte() & 255;
                    this.T = rxVar.readByte() & 255;
                    Logger logger = ip1.U;
                    if (logger.isLoggable(Level.FINE)) {
                        uy uyVar = wo1.a;
                        logger.fine(wo1.a(this.U, this.S, i4, this.T, true));
                    }
                    i2 = rxVar.readInt() & Integer.MAX_VALUE;
                    this.U = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jS = rxVar.s(hxVar, Math.min(j, i3));
                if (jS != -1) {
                    this.V -= (int) jS;
                    return jS;
                }
            }
            return -1L;
        } while (i2 == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
