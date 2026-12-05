package defpackage;

import org.clipbox.player.api.TmdbDetail;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k81(int i, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = i2;
        this.U = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                k81 k81Var = new k81(this.U, 0, qj0Var);
                k81Var.T = obj;
                return k81Var;
            case 1:
                k81 k81Var2 = new k81(this.U, 1, qj0Var);
                k81Var2.T = obj;
                return k81Var2;
            default:
                k81 k81Var3 = new k81(this.U, 2, qj0Var);
                k81Var3.T = obj;
                return k81Var3;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((k81) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((k81) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((k81) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int i = this.R;
        int i2 = this.U;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD = c41.d();
                o70 o70VarC = b41VarD != null ? b41VarD.c() : null;
                Object objB = o70VarC != null ? o70VarC.b(movieInfo, i2, this) : null;
                return objB == tk0Var ? tk0Var : objB;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i4 = this.S;
                try {
                    if (i4 == 0) {
                        o56.d(obj);
                        me4 me4Var = me4.a;
                        this.S = 1;
                        obj = me4.z(i2, "movie", this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    TmdbDetail tmdbDetail = (TmdbDetail) obj;
                    objA = tmdbDetail != null ? new Integer(tmdbDetail.getRuntime()) : null;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return objA instanceof dm3 ? null : objA;
            default:
                tk0 tk0Var3 = tk0.R;
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                o70 o70VarC2 = b41VarD2 != null ? b41VarD2.c() : null;
                Object objB2 = o70VarC2 != null ? o70VarC2.b(movieInfo2, i2, this) : null;
                return objB2 == tk0Var3 ? tk0Var3 : objB2;
        }
    }
}
