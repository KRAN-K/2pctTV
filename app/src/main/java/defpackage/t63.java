package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t63 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ n13 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ df1 V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t63(PlayerActivity playerActivity, n13 n13Var, String str, df1 df1Var, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = playerActivity;
        this.T = n13Var;
        this.U = str;
        this.V = df1Var;
        this.W = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new t63(this.S, this.T, this.U, this.V, this.W, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((t63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        this.R = 1;
        Object objM0 = PlayerActivity.m0(this.S, this.T, this.U, this.V, this.W, this);
        return objM0 == tk0Var ? tk0Var : objM0;
    }
}
