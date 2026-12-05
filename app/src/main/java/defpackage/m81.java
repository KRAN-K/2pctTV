package defpackage;

import android.content.Context;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m81(int i, qj0 qj0Var, Context context, boolean z) {
        super(2, qj0Var);
        this.R = i;
        this.U = context;
        this.V = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                m81 m81Var = new m81(0, qj0Var, this.U, this.V);
                m81Var.T = obj;
                return m81Var;
            default:
                m81 m81Var2 = new m81(1, qj0Var, this.U, this.V);
                m81Var2.T = obj;
                return m81Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        MovieInfo movieInfo = (MovieInfo) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((m81) create(movieInfo, qj0Var)).invokeSuspend(pu4.a);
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
                MovieInfo movieInfo = (MovieInfo) this.T;
                Context context = this.U;
                xv1.e(context, "$app");
                this.S = 1;
                b41 b41VarD = c41.d();
                qx4 qx4VarN = b41VarD != null ? b41VarD.n() : null;
                Object objB = qx4VarN != null ? qx4VarN.b(context, movieInfo, this.V, this) : null;
                return objB == tk0Var ? tk0Var : objB;
            default:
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
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                Context context2 = this.U;
                xv1.e(context2, "$app");
                this.S = 1;
                b41 b41VarD2 = c41.d();
                jw2 jw2VarS = b41VarD2 != null ? b41VarD2.s() : null;
                Object objB2 = jw2VarS != null ? jw2VarS.b(context2, movieInfo2, this.V, this) : null;
                return objB2 == tk0Var2 ? tk0Var2 : objB2;
        }
    }
}
