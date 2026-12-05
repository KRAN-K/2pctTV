package defpackage;

import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gn4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ TvDetailActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn4(TvDetailActivity tvDetailActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = tvDetailActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new gn4(this.T, qj0Var, 0);
            default:
                return new gn4(this.T, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((gn4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                gp4 gp4Var = gp4.a;
                TvDetailActivity tvDetailActivity = this.T;
                int i2 = tvDetailActivity.y0;
                String str = tvDetailActivity.z0;
                this.S = 1;
                Object objD = gp4Var.d(i2, this, str);
                return objD == tk0Var ? tk0Var : objD;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                gn4 gn4Var = new gn4(this.T, null, 0);
                this.S = 1;
                Object objF = d96.f(2500L, gn4Var, this);
                return objF == tk0Var2 ? tk0Var2 : objF;
        }
    }
}
