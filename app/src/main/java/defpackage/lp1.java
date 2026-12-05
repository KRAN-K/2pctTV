package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lp1 extends oh {
    public final /* synthetic */ mp1 m;

    public lp1(mp1 mp1Var) {
        this.m = mp1Var;
    }

    @Override // defpackage.oh
    public final void j() {
        this.m.e(9);
        fp1 fp1Var = this.m.b;
        synchronized (fp1Var) {
            long j = fp1Var.e0;
            long j2 = fp1Var.d0;
            if (j < j2) {
                return;
            }
            fp1Var.d0 = j2 + 1;
            fp1Var.f0 = System.nanoTime() + ((long) 1000000000);
            fp1Var.Y.c(new cw0(sc0.i(new StringBuilder(), fp1Var.T, " ping"), fp1Var, 1), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
