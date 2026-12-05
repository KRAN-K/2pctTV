package defpackage;

import com.streamflixreborn.streamflix.providers.Provider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vd3 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Provider T;
    public final /* synthetic */ qw2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd3(Provider provider, qw2 qw2Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = provider;
        this.U = qw2Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        vd3 vd3Var = new vd3(this.T, this.U, qj0Var);
        vd3Var.S = obj;
        return vd3Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((vd3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        qj0 qj0Var = null;
        try {
            if (i == 0) {
                o56.d(obj);
                Provider provider = this.T;
                qw2 qw2Var = this.U;
                zq0 zq0Var = jw0.b;
                ud3 ud3Var = new ud3(provider, qw2Var);
                this.R = 1;
                obj = l46.g(zq0Var, new zm(ud3Var, qj0Var, 5), this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            objA = (List) obj;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            return null;
        }
        return objA;
    }
}
