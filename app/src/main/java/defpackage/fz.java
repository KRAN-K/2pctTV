package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fz implements rx3 {
    public boolean R;
    public final /* synthetic */ rx S;
    public final /* synthetic */ dy T;
    public final /* synthetic */ bg3 U;

    public fz(rx rxVar, dy dyVar, bg3 bg3Var) {
        this.S = rxVar;
        this.T = dyVar;
        this.U = bg3Var;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.S.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        boolean zT;
        if (!this.R) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = kw4.a;
            xv1.f(timeUnit, "timeUnit");
            try {
                zT = kw4.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.R = true;
                this.T.a();
            }
        }
        this.S.close();
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws Throwable {
        xv1.f(hxVar, "sink");
        try {
            long jS = this.S.s(hxVar, j);
            bg3 bg3Var = this.U;
            if (jS != -1) {
                hxVar.r(bg3Var.S, hxVar.S - jS, jS);
                bg3Var.a();
                return jS;
            }
            if (!this.R) {
                this.R = true;
                bg3Var.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.R) {
                throw e;
            }
            this.R = true;
            this.T.a();
            throw e;
        }
    }
}
