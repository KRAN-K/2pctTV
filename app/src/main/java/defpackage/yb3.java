package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yb3 extends sj0 {
    public Object R;
    public Context S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ic3 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb3(ic3 ic3Var, sj0 sj0Var) {
        super(sj0Var);
        this.U = ic3Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        Object objG = this.U.g(null, null, null, 0, this);
        return objG == tk0.R ? objG : new em3(objG);
    }
}
