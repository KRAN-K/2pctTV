package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t51 extends yc1 {
    public final long S;
    public long T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final /* synthetic */ dy X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t51(dy dyVar, rx3 rx3Var, long j) {
        super(rx3Var);
        xv1.f(rx3Var, "delegate");
        this.X = dyVar;
        this.S = j;
        this.U = true;
        if (j == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.V) {
            return iOException;
        }
        this.V = true;
        if (iOException == null && this.U) {
            this.U = false;
        }
        return this.X.b(true, false, iOException);
    }

    @Override // defpackage.yc1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.W) {
            return;
        }
        this.W = true;
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // defpackage.yc1, defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        xv1.f(hxVar, "sink");
        if (this.W) {
            throw new IllegalStateException("closed");
        }
        try {
            long jS = this.R.s(hxVar, j);
            if (this.U) {
                this.U = false;
            }
            if (jS == -1) {
                a(null);
                return -1L;
            }
            long j2 = this.T + jS;
            long j3 = this.S;
            if (j3 == -1 || j2 <= j3) {
                this.T = j2;
                if (j2 == j3) {
                    a(null);
                }
                return jS;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw a(e);
        }
    }
}
