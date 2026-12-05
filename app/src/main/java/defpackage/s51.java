package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s51 extends xc1 {
    public final long S;
    public boolean T;
    public long U;
    public boolean V;
    public final /* synthetic */ dy W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s51(dy dyVar, kw3 kw3Var, long j) {
        super(kw3Var);
        xv1.f(kw3Var, "delegate");
        this.W = dyVar;
        this.S = j;
    }

    @Override // defpackage.xc1, defpackage.kw3
    public final void M(hx hxVar, long j) throws IOException {
        if (this.V) {
            throw new IllegalStateException("closed");
        }
        long j2 = this.S;
        if (j2 != -1 && this.U + j > j2) {
            StringBuilder sbR = t00.r("expected ", j2, " bytes but received ");
            sbR.append(this.U + j);
            throw new ProtocolException(sbR.toString());
        }
        try {
            super.M(hxVar, j);
            this.U += j;
        } catch (IOException e) {
            throw a(e);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.T) {
            return iOException;
        }
        this.T = true;
        return this.W.b(false, true, iOException);
    }

    @Override // defpackage.xc1, defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.V) {
            return;
        }
        this.V = true;
        long j = this.S;
        if (j != -1 && this.U != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // defpackage.xc1, defpackage.kw3, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            throw a(e);
        }
    }
}
