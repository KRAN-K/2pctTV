package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r64 extends sj0 {
    public Context R;
    public Set S;
    public /* synthetic */ Object T;
    public final /* synthetic */ x64 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.U = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        Object objT = this.U.t(null, null, this);
        return objT == tk0.R ? objT : new em3(objT);
    }
}
