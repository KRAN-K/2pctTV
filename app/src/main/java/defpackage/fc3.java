package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fc3 extends sj0 {
    public Object R;
    public Context S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ic3 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc3(ic3 ic3Var, sj0 sj0Var) {
        super(sj0Var);
        this.V = ic3Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        Object objP = this.V.p(0, this, null, null);
        return objP == tk0.R ? objP : new em3(objP);
    }
}
