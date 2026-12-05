package defpackage;

import java.util.Map;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n64 extends v54 implements df1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n64(int i, qj0 qj0Var, Object obj, String str) {
        super(1, qj0Var);
        this.R = i;
        this.T = str;
        this.U = obj;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new n64(0, qj0Var, (Map) this.U, this.T);
            default:
                return new n64(1, qj0Var, (TvAccountActivity) this.U, this.T);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
        }
        return ((n64) create(qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objW;
        Object objJ0;
        int i = this.R;
        Object obj2 = this.U;
        String str = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objW = cr.W(str, (Map) obj2, null, this, 12);
                    if (objW == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objW = ((em3) obj).R;
                }
                return new em3(objW);
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objJ0 = crVar2.j0(str, null, this);
                    if (objJ0 == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objJ0 = ((em3) obj).R;
                }
                TvAccountActivity tvAccountActivity = (TvAccountActivity) obj2;
                if (em3.a(objJ0) == null) {
                    j93.a.T(tvAccountActivity, null);
                    df6.m(tvAccountActivity, R.string.avatar_removed, false);
                    tvAccountActivity.F();
                } else {
                    int i4 = TvAccountActivity.T0;
                    df6.m(tvAccountActivity, R.string.avatar_remove_failed, false);
                }
                return pu4.a;
        }
    }
}
