package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class so1 extends po1 {
    public long U;
    public final /* synthetic */ vo1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so1(vo1 vo1Var, long j) {
        super(vo1Var);
        this.V = vo1Var;
        this.U = j;
        if (j == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.S) {
            return;
        }
        if (this.U != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = kw4.a;
            xv1.f(timeUnit, "timeUnit");
            try {
                zT = kw4.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.V.b.k();
                a();
            }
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
        long j2 = this.U;
        if (j2 == 0) {
            return -1L;
        }
        long jS = super.s(hxVar, Math.min(j2, j));
        if (jS == -1) {
            this.V.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j3 = this.U - jS;
        this.U = j3;
        if (j3 == 0) {
            a();
        }
        return jS;
    }
}
