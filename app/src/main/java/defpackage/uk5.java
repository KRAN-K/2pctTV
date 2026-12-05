package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uk5 implements t96, uu2, qu2, iu2 {
    public final /* synthetic */ int R;
    public final Executor S;
    public final rj0 T;
    public final pi6 U;

    public /* synthetic */ uk5(Executor executor, rj0 rj0Var, pi6 pi6Var, int i) {
        this.R = i;
        this.S = executor;
        this.T = rj0Var;
        this.U = pi6Var;
    }

    @Override // defpackage.t96
    public final void a(g94 g94Var) {
        switch (this.R) {
            case 0:
                this.S.execute(new lg1(17, this, g94Var, false));
                break;
            default:
                this.S.execute(new kg1(16, this, g94Var, false));
                break;
        }
    }

    @Override // defpackage.iu2
    public void b() {
        this.U.o();
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        this.U.m(exc);
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        this.U.n(obj);
    }
}
