package defpackage;

import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x23 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ rf1 U;
    public final /* synthetic */ MovieInfo V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x23(rf1 rf1Var, MovieInfo movieInfo, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = rf1Var;
        this.V = movieInfo;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                x23 x23Var = new x23(this.U, this.V, qj0Var, 0);
                x23Var.T = obj;
                return x23Var;
            default:
                x23 x23Var2 = new x23(this.U, this.V, qj0Var, 1);
                x23Var2.T = obj;
                return x23Var2;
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
        return ((x23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        rf1 rf1Var = this.U;
                        MovieInfo movieInfo = this.V;
                        this.S = 1;
                        obj = rf1Var.invoke(movieInfo, this);
                        if (obj == tk0Var) {
                            return tk0Var;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA = (StreamSource) obj;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                return objA;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        rq rqVar = new rq(this.U, this.V, (qj0) null, 21);
                        this.S = 1;
                        obj = d96.f(20000L, rqVar, this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA2 = (StreamSource) obj;
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                if (objA2 instanceof dm3) {
                    return null;
                }
                return objA2;
        }
    }
}
