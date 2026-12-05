package defpackage;

import android.text.TextUtils;
import android.widget.Button;
import com.google.android.material.snackbar.SnackbarContentLayout;
import org.clipbox.player.R;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ AccountActivity T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(String str, AccountActivity accountActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.U = str;
        this.T = accountActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new k3(this.U, this.T, qj0Var);
            case 1:
                return new k3(this.T, this.U, qj0Var, 1);
            default:
                return new k3(this.T, this.U, qj0Var, 2);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((k3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objT;
        int i;
        Object objJ0;
        int i2 = this.R;
        pu4 pu4Var = pu4.a;
        String str = this.U;
        AccountActivity accountActivity = this.T;
        switch (i2) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objT = crVar.t(str, this);
                    if (objT == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objT = ((em3) obj).R;
                }
                Throwable thA = em3.a(objT);
                if (thA == null) {
                    oo ooVar = (oo) objT;
                    j93 j93Var = j93.a;
                    j93Var.P(accountActivity, ooVar.c);
                    j93Var.W(accountActivity, ooVar.i);
                    j93Var.V(accountActivity, ooVar.j);
                    j93Var.O(accountActivity, str, ooVar.b, j93Var.e(accountActivity));
                    j93Var.T(accountActivity, ooVar.e);
                    j93Var.U(accountActivity, ooVar.d);
                    int i4 = AccountActivity.x0;
                    accountActivity.C();
                    if (ooVar.h) {
                        v4 v4Var = accountActivity.q0;
                        if (v4Var == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        cx3 cx3VarF = cx3.f(v4Var.a, R.string.devices_limit_on_me, -2);
                        x2 x2Var = new x2(accountActivity, 19);
                        CharSequence text = cx3VarF.h.getText(R.string.devices_manage);
                        Button actionView = ((SnackbarContentLayout) cx3VarF.i.getChildAt(0)).getActionView();
                        if (TextUtils.isEmpty(text)) {
                            actionView.setVisibility(8);
                            actionView.setOnClickListener(null);
                            cx3VarF.A = false;
                        } else {
                            cx3VarF.A = true;
                            actionView.setVisibility(0);
                            actionView.setText(text);
                            actionView.setOnClickListener(new v5(cx3VarF, x2Var, 20));
                        }
                        cx3VarF.h();
                    }
                } else if (thA instanceof pn) {
                    pn pnVar = (pn) thA;
                    if (pnVar.S && ((i = pnVar.R) == 401 || i == 403 || i == 404)) {
                        j93 j93Var2 = j93.a;
                        if (j93.i(accountActivity) >= 2) {
                            x64 x64Var = x64.a;
                            x64.k(accountActivity);
                            v4 v4Var2 = accountActivity.q0;
                            if (v4Var2 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            cx3.f(v4Var2.a, R.string.account_session_ended, 0).h();
                            accountActivity.I();
                        }
                    }
                }
                v4 v4Var3 = accountActivity.q0;
                if (v4Var3 != null) {
                    v4Var3.G.setRefreshing(false);
                    return pu4Var;
                }
                xv1.q("binding");
                throw null;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i5 = this.S;
                if (i5 == 0) {
                    o56.d(obj);
                    int i6 = AccountActivity.x0;
                    accountActivity.D(true);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objJ0 = crVar2.j0(str, null, this);
                    if (objJ0 == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objJ0 = ((em3) obj).R;
                }
                Throwable thA2 = em3.a(objJ0);
                if (thA2 == null) {
                    j93.a.T(accountActivity, null);
                    int i7 = AccountActivity.x0;
                    accountActivity.C();
                    v4 v4Var4 = accountActivity.q0;
                    if (v4Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    cx3.f(v4Var4.a, R.string.avatar_removed, -1).h();
                } else {
                    String message = thA2.getMessage();
                    if (message == null) {
                        message = accountActivity.getString(R.string.avatar_remove_failed);
                        xv1.e(message, "getString(...)");
                    }
                    AccountActivity.y(accountActivity, message);
                }
                accountActivity.D(false);
                return pu4Var;
            default:
                tk0 tk0Var3 = tk0.R;
                int i8 = this.S;
                if (i8 == 0) {
                    o56.d(obj);
                    mk4 mk4Var = mk4.a;
                    this.S = 1;
                    obj = mk4.b(accountActivity, str, this);
                    if (obj == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                String str2 = (String) obj;
                if (accountActivity.isFinishing() || accountActivity.isDestroyed()) {
                    return pu4Var;
                }
                v4 v4Var5 = accountActivity.q0;
                if (v4Var5 != null) {
                    v4Var5.m.setText(str2);
                    return pu4Var;
                }
                xv1.q("binding");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3(AccountActivity accountActivity, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = accountActivity;
        this.U = str;
    }
}
