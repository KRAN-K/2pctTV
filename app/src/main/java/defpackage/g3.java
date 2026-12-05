package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ AccountActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3(AccountActivity accountActivity, int i) {
        super(1);
        this.R = i;
        this.S = accountActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        AccountActivity accountActivity = this.S;
        switch (i) {
            case 0:
                xn xnVar = (xn) obj;
                xv1.f(xnVar, "d");
                Integer numValueOf = Integer.valueOf(xnVar.a);
                int i2 = AccountActivity.x0;
                accountActivity.z(numValueOf);
                return pu4Var;
            default:
                e64 e64Var = (e64) obj;
                xv1.f(e64Var, "result");
                if (!accountActivity.isFinishing() && !accountActivity.isDestroyed()) {
                    accountActivity.I();
                    if (e64Var == e64.S) {
                        v4 v4Var = accountActivity.q0;
                        if (v4Var == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        cx3.f(v4Var.a, R.string.account_signed_out_offline, 0).h();
                    }
                }
                return pu4Var;
        }
    }
}
