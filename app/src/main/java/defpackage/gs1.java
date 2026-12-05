package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gs1 extends bs1 {
    public final Executor k0;
    public final Object l0 = new Object();
    public ws1 m0;
    public fs1 n0;

    public gs1(Executor executor) {
        this.k0 = executor;
    }

    @Override // defpackage.bs1
    public final ws1 a(zs1 zs1Var) {
        return zs1Var.h();
    }

    @Override // defpackage.bs1
    public final void c() {
        synchronized (this.l0) {
            try {
                ws1 ws1Var = this.m0;
                if (ws1Var != null) {
                    ws1Var.close();
                    this.m0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bs1
    public final void e(ws1 ws1Var) {
        synchronized (this.l0) {
            try {
                if (!this.j0) {
                    ws1Var.close();
                    return;
                }
                if (this.n0 != null) {
                    if (ws1Var.D().b() <= this.n0.S.D().b()) {
                        ws1Var.close();
                    } else {
                        ws1 ws1Var2 = this.m0;
                        if (ws1Var2 != null) {
                            ws1Var2.close();
                        }
                        this.m0 = ws1Var;
                    }
                    return;
                }
                fs1 fs1Var = new fs1(ws1Var, this);
                this.n0 = fs1Var;
                s42 s42VarB = b(fs1Var);
                b11 b11Var = new b11(fs1Var, 8);
                s42VarB.a(new lg1(s42VarB, b11Var, 0), a66.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
