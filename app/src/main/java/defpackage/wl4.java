package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wl4 extends v54 implements df1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ TvAccountActivity V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wl4(String str, String str2, TvAccountActivity tvAccountActivity, qj0 qj0Var, int i) {
        super(1, qj0Var);
        this.R = i;
        this.T = str;
        this.U = str2;
        this.V = tvAccountActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new wl4(this.T, this.U, this.V, qj0Var, 0);
            case 1:
                return new wl4(this.T, this.U, this.V, qj0Var, 1);
            case 2:
                return new wl4(this.T, this.U, this.V, qj0Var, 2);
            default:
                return new wl4(this.T, this.U, this.V, qj0Var, 3);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((wl4) create(qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objG0;
        Object objJ;
        Object objL;
        Object objS;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvAccountActivity tvAccountActivity = this.V;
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
                    objG0 = crVar.g0(str2, str, this);
                    if (objG0 == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objG0 = ((em3) obj).R;
                }
                Throwable thA = em3.a(objG0);
                if (thA != null) {
                    df6.n(tvAccountActivity, TvAccountActivity.x(tvAccountActivity, thA.getMessage(), R.string.msg_failed), false);
                    return pu4Var;
                }
                j93.a.V(tvAccountActivity, (String) objG0);
                l46.c(pi5.a(tvAccountActivity), null, new p3(tvAccountActivity, null, 9), 3);
                int i3 = TvAccountActivity.T0;
                tvAccountActivity.F();
                return pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                if (i4 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objJ = crVar2.j(str2, str, this);
                    if (objJ == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objJ = ((em3) obj).R;
                }
                Throwable thA2 = em3.a(objJ);
                if (thA2 != null) {
                    df6.n(tvAccountActivity, TvAccountActivity.x(tvAccountActivity, thA2.getMessage(), R.string.msg_failed), false);
                    return pu4Var;
                }
                j93 j93Var = j93.a;
                j93Var.O(tvAccountActivity, (String) objJ, str, j93Var.e(tvAccountActivity));
                int i5 = TvAccountActivity.T0;
                tvAccountActivity.F();
                df6.m(tvAccountActivity, R.string.tv_account_saved, false);
                return pu4Var;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i6 = this.S;
                if (i6 == 0) {
                    o56.d(obj);
                    cr crVar3 = cr.a;
                    this.S = 1;
                    objL = crVar3.l(str2, str, this);
                    if (objL == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objL = ((em3) obj).R;
                }
                Throwable thA3 = em3.a(objL);
                if (thA3 != null) {
                    df6.n(tvAccountActivity, TvAccountActivity.x(tvAccountActivity, thA3.getMessage(), R.string.msg_failed), false);
                    return pu4Var;
                }
                x64 x64Var = x64.a;
                x64.k(tvAccountActivity);
                int i7 = TvAccountActivity.T0;
                tvAccountActivity.F();
                return pu4Var;
            default:
                tk0 tk0Var4 = tk0.R;
                int i8 = this.S;
                if (i8 == 0) {
                    o56.d(obj);
                    cr crVar4 = cr.a;
                    this.S = 1;
                    objS = crVar4.s(str2, str, this);
                    if (objS == tk0Var4) {
                        return tk0Var4;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objS = ((em3) obj).R;
                }
                Throwable thA4 = em3.a(objS);
                if (thA4 == null) {
                    TvAccountActivity.y(tvAccountActivity, (String) objS, ic4.W);
                    return pu4Var;
                }
                df6.n(tvAccountActivity, TvAccountActivity.x(tvAccountActivity, thA4.getMessage(), R.string.msg_failed), false);
                return pu4Var;
        }
    }
}
