package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class je4 extends sj0 {
    public me4 R;
    public ArrayList S;
    public /* synthetic */ Object T;
    public final /* synthetic */ me4 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.U = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.J0(null, this);
    }
}
