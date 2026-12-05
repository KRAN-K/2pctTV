package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yv0 extends yc1 {
    public boolean S;
    public final /* synthetic */ dw0 T;
    public final /* synthetic */ zv0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv0(nh nhVar, dw0 dw0Var, zv0 zv0Var) {
        super(nhVar);
        this.T = dw0Var;
        this.U = zv0Var;
    }

    @Override // defpackage.yc1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.S) {
            return;
        }
        this.S = true;
        dw0 dw0Var = this.T;
        zv0 zv0Var = this.U;
        synchronized (dw0Var) {
            int i = zv0Var.h - 1;
            zv0Var.h = i;
            if (i == 0 && zv0Var.f) {
                dw0Var.J(zv0Var);
            }
        }
    }
}
