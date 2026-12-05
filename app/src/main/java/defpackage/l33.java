package defpackage;

import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ at0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l33(at0 at0Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = at0Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new l33(this.T, qj0Var, 0);
            case 1:
                return new l33(this.T, qj0Var, 1);
            default:
                return new l33(this.T, qj0Var, 2);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((l33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((l33) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((l33) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                this.S = 1;
                Object objL = this.T.L(this);
                return objL == tk0Var ? tk0Var : objL;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                this.S = 1;
                Object objL2 = this.T.L(this);
                return objL2 == tk0Var2 ? tk0Var2 : objL2;
            default:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                this.S = 1;
                Object objL3 = this.T.L(this);
                return objL3 == tk0Var3 ? tk0Var3 : objL3;
        }
    }
}
