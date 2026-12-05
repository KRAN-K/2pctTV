package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zt5 implements t96, uu2, qu2, iu2 {
    public final /* synthetic */ int R;
    public final Executor S;
    public final Object T;
    public final Object U;

    public zt5(Executor executor, iu2 iu2Var) {
        this.R = 0;
        this.T = new Object();
        this.S = executor;
        this.U = iu2Var;
    }

    @Override // defpackage.t96
    public final void a(g94 g94Var) {
        switch (this.R) {
            case 0:
                if (((pi6) g94Var).d) {
                    synchronized (this.T) {
                        break;
                    }
                    this.S.execute(new ii4(this, 14));
                    return;
                }
                return;
            case 1:
                synchronized (this.T) {
                    break;
                }
                this.S.execute(new lg1(19, this, g94Var, false));
                return;
            case 2:
                if (g94Var.l() || ((pi6) g94Var).d) {
                    return;
                }
                synchronized (this.T) {
                    break;
                }
                this.S.execute(new kg1(18, this, g94Var, false));
                return;
            case 3:
                if (g94Var.l()) {
                    synchronized (this.T) {
                        break;
                    }
                    this.S.execute(new lg1(20, this, g94Var, false));
                    return;
                }
                return;
            default:
                this.S.execute(new kg1(19, this, g94Var, false));
                return;
        }
    }

    @Override // defpackage.iu2
    public void b() {
        ((pi6) this.U).o();
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        ((pi6) this.U).m(exc);
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        ((pi6) this.U).n(obj);
    }

    public zt5(Executor executor, mu2 mu2Var) {
        this.R = 1;
        this.T = new Object();
        this.S = executor;
        this.U = mu2Var;
    }

    public zt5(Executor executor, qu2 qu2Var) {
        this.R = 2;
        this.T = new Object();
        this.S = executor;
        this.U = qu2Var;
    }

    public zt5(Executor executor, uu2 uu2Var) {
        this.R = 3;
        this.T = new Object();
        this.S = executor;
        this.U = uu2Var;
    }

    public zt5(Executor executor, j44 j44Var, pi6 pi6Var) {
        this.R = 4;
        this.S = executor;
        this.T = j44Var;
        this.U = pi6Var;
    }
}
