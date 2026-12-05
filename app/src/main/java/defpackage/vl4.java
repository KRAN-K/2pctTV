package defpackage;

import android.net.Uri;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vl4 extends v54 implements df1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ TvAccountActivity V;
    public final /* synthetic */ Comparable W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl4(String str, String str2, String str3, TvAccountActivity tvAccountActivity, qj0 qj0Var) {
        super(1, qj0Var);
        this.T = str;
        this.U = str2;
        this.W = str3;
        this.V = tvAccountActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new vl4(this.V, this.U, (Uri) this.W, qj0Var);
            default:
                return new vl4(this.T, this.U, (String) this.W, this.V, qj0Var);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
        }
        return ((vl4) create(qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String str;
        Object obj2;
        Object objI;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvAccountActivity tvAccountActivity = this.V;
        Comparable comparable = this.W;
        String str2 = this.U;
        int i2 = 0;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    zq0 zq0Var = jw0.b;
                    ul4 ul4Var = new ul4(tvAccountActivity, (Uri) comparable, null, i2);
                    this.S = 1;
                    obj = l46.g(zq0Var, ul4Var, this);
                    if (obj != tk0Var) {
                    }
                    return tk0Var;
                }
                if (i3 == 1) {
                    o56.d(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = this.T;
                    o56.d(obj);
                    obj2 = ((em3) obj).R;
                }
                if (em3.a(obj2) == null) {
                    int i4 = TvAccountActivity.T0;
                    df6.m(tvAccountActivity, R.string.avatar_upload_failed, false);
                    return pu4Var;
                }
                j93.a.T(tvAccountActivity, str);
                df6.m(tvAccountActivity, R.string.avatar_updated, false);
                tvAccountActivity.F();
                return pu4Var;
                String str3 = (String) obj;
                if (str3 == null) {
                    int i5 = TvAccountActivity.T0;
                    df6.m(tvAccountActivity, R.string.avatar_process_failed, false);
                    return pu4Var;
                }
                cr crVar = cr.a;
                this.T = str3;
                this.S = 2;
                Object objJ0 = crVar.j0(str2, str3, this);
                if (objJ0 != tk0Var) {
                    str = str3;
                    obj2 = objJ0;
                    if (em3.a(obj2) == null) {
                        int i6 = TvAccountActivity.T0;
                        df6.m(tvAccountActivity, R.string.avatar_upload_failed, false);
                        return pu4Var;
                    }
                    j93.a.T(tvAccountActivity, str);
                    df6.m(tvAccountActivity, R.string.avatar_updated, false);
                    tvAccountActivity.F();
                    return pu4Var;
                }
                return tk0Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i7 = this.S;
                if (i7 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    objI = cr.a.i(this.T, str2, (String) comparable, this);
                    if (objI == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objI = ((em3) obj).R;
                }
                Throwable thA = em3.a(objI);
                if (thA != null) {
                    df6.n(tvAccountActivity, TvAccountActivity.x(tvAccountActivity, thA.getMessage(), R.string.msg_failed), false);
                    return pu4Var;
                }
                String str4 = (String) objI;
                if (str4 != null) {
                    j93 j93Var = j93.a;
                    String strF = j93Var.f(tvAccountActivity);
                    if (strF == null) {
                        strF = "";
                    }
                    j93Var.O(tvAccountActivity, str4, strF, j93Var.e(tvAccountActivity));
                }
                int i8 = TvAccountActivity.T0;
                df6.m(tvAccountActivity, R.string.tv_account_saved, false);
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl4(TvAccountActivity tvAccountActivity, String str, Uri uri, qj0 qj0Var) {
        super(1, qj0Var);
        this.V = tvAccountActivity;
        this.U = str;
        this.W = uri;
    }
}
