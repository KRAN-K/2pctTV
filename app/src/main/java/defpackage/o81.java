package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ qw2 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o81(Context context, qw2 qw2Var, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = context;
        this.V = qw2Var;
        this.W = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                o81 o81Var = new o81(this.U, this.V, this.W, qj0Var, 0);
                o81Var.T = obj;
                return o81Var;
            default:
                o81 o81Var2 = new o81(this.U, this.V, this.W, qj0Var, 1);
                o81Var2.T = obj;
                return o81Var2;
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
        return ((o81) create(movieInfo, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objB;
        int i = this.R;
        qw2 qw2Var = this.V;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo = (MovieInfo) this.T;
                LinkedHashMap linkedHashMap = kb.a;
                Context context = this.U;
                xv1.e(context, "$app2");
                String str = (String) qw2Var.R;
                this.S = 1;
                b41 b41VarD = c41.d();
                lb lbVarK = b41VarD != null ? b41VarD.k() : null;
                if (lbVarK != null) {
                    objB = lbVarK.b(context, movieInfo, str, this.W, false, this);
                } else {
                    objB = null;
                }
                return objB == tk0Var ? tk0Var : objB;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                LinkedHashMap linkedHashMap2 = kb.a;
                Context context2 = this.U;
                xv1.e(context2, "$app2");
                String str2 = (String) qw2Var.R;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                lb lbVarK2 = b41VarD2 != null ? b41VarD2.k() : null;
                Object objB2 = lbVarK2 != null ? lbVarK2.b(context2, movieInfo2, str2, this.W, true, this) : null;
                return objB2 == tk0Var2 ? tk0Var2 : objB2;
        }
    }
}
