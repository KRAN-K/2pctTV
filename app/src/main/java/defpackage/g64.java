package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g64 extends sj0 {
    public x64 R;
    public Context S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ x64 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.V = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.j(null, this);
    }
}
