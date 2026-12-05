package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c33 extends v54 implements df1 {
    public final /* synthetic */ PlayerActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c33(PlayerActivity playerActivity, qj0 qj0Var) {
        super(1, qj0Var);
        this.R = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        return new c33(this.R, qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        return ((c33) create((qj0) obj)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        PlayerActivity playerActivity = this.R;
        g71 g71Var = playerActivity.t0;
        return Boolean.valueOf(g71Var == null || g71Var.e() == 2 || g71Var.e0() - g71Var.P0() < playerActivity.A6);
    }
}
