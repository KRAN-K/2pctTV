package defpackage;

import android.content.Context;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n81(Context context, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = context;
        this.V = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                n81 n81Var = new n81(this.U, this.V, qj0Var, 0);
                n81Var.T = obj;
                return n81Var;
            default:
                n81 n81Var2 = new n81(this.U, this.V, qj0Var, 1);
                n81Var2.T = obj;
                return n81Var2;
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
        return ((n81) create(movieInfo, qj0Var)).invokeSuspend(pu4.a);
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
                Set set = q21.a;
                Context context = this.U;
                xv1.e(context, "$app");
                this.S = 1;
                Object objK = null;
                p21 p21VarA = q21.a();
                if (p21VarA != null) {
                    objK = p21VarA.k(context, movieInfo, this.V, "dub", this);
                }
                return objK == tk0Var ? tk0Var : objK;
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
                Set set2 = q21.a;
                Context context2 = this.U;
                xv1.e(context2, "$app");
                this.S = 1;
                p21 p21VarA2 = q21.a();
                Object objK2 = p21VarA2 != null ? p21VarA2.k(context2, movieInfo2, this.V, "sub", this) : null;
                return objK2 == tk0Var2 ? tk0Var2 : objK2;
        }
    }
}
