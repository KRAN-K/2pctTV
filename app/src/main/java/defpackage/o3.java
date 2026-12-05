package defpackage;

import android.app.Dialog;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ yh3 V;
    public final /* synthetic */ AccountActivity W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String str, String str2, yh3 yh3Var, AccountActivity accountActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = str;
        this.U = str2;
        this.V = yh3Var;
        this.W = accountActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new o3(this.T, this.U, this.W, this.V, qj0Var);
            default:
                return new o3(this.T, this.U, this.V, this.W, qj0Var);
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
        return ((o3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objL;
        Object objS;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        AccountActivity accountActivity = this.W;
        yh3 yh3Var = this.V;
        String str = this.U;
        String str2 = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objL = crVar.l(str2, str, this);
                    if (objL == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objL = ((em3) obj).R;
                }
                Throwable thA = em3.a(objL);
                if (thA != null) {
                    t46.c(accountActivity, "delete_acc_attempts");
                    df6.p(accountActivity, AccountActivity.w(accountActivity, thA.getMessage()), false);
                    return pu4Var;
                }
                accountActivity.getSharedPreferences("rate_limiter", 0).edit().remove("delete_acc_attempts".concat("_n")).remove("delete_acc_attempts".concat("_t")).apply();
                x64 x64Var = x64.a;
                x64.k(accountActivity);
                Dialog dialog = (Dialog) yh3Var.R;
                if (dialog != null) {
                    dialog.dismiss();
                }
                int i3 = AccountActivity.x0;
                accountActivity.I();
                return pu4Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                if (i4 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objS = crVar2.s(str2, str, this);
                    if (objS == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objS = ((em3) obj).R;
                }
                Throwable thA2 = em3.a(objS);
                if (thA2 != null) {
                    df6.p(accountActivity, AccountActivity.w(accountActivity, thA2.getMessage()), false);
                    return pu4Var;
                }
                String str3 = (String) objS;
                Dialog dialog2 = (Dialog) yh3Var.R;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                AccountActivity.x(accountActivity, str3);
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(String str, String str2, AccountActivity accountActivity, yh3 yh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = str;
        this.U = str2;
        this.W = accountActivity;
        this.V = yh3Var;
    }
}
