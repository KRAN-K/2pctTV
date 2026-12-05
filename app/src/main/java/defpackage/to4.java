package defpackage;

import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class to4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ TvHomeActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ to4(TvHomeActivity tvHomeActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = tvHomeActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new to4(this.T, qj0Var, 0);
            default:
                return new to4(this.T, qj0Var, 1);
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
        return ((to4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvHomeActivity tvHomeActivity = this.T;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    oo2 oo2Var = oo2.a;
                    ww wwVar = new ww(3, 3, null);
                    this.S = 1;
                    if (oo2.a.b(tvHomeActivity, jn1.W, jd0.W, wwVar, this) != tk0Var) {
                    }
                    return tk0Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                d35 d35Var = d35.a;
                ww wwVar2 = new ww(3, 4, null);
                this.S = 2;
                if (d35.a.c(tvHomeActivity, 40, wwVar2, this) != tk0Var) {
                    return pu4Var;
                }
                return tk0Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                f74 f74Var = sp3.a;
                this.S = 1;
                return l46.g(jw0.b, new rp3(tvHomeActivity, null, 0), this) == tk0Var2 ? tk0Var2 : pu4Var;
        }
    }
}
