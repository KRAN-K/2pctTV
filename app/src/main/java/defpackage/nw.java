package defpackage;

import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nw extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ BrowseActivity T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw(BrowseActivity browseActivity, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = browseActivity;
        this.U = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new nw(this.T, this.U, qj0Var, 0);
            case 1:
                return new nw(this.T, this.U, qj0Var, 1);
            default:
                return new nw(this.T, this.U, qj0Var, 2);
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
        return ((nw) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (BrowseActivity.y(this.T, this.U, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    ((em3) obj).getClass();
                }
                return pu4.a;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (BrowseActivity.y(this.T, this.U, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    ((em3) obj).getClass();
                }
                return pu4.a;
            default:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (BrowseActivity.y(this.T, this.U, this) == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    ((em3) obj).getClass();
                }
                return pu4.a;
        }
    }
}
