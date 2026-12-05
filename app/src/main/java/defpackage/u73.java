package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u73 extends sj0 {
    public y73 R;
    public ce0 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ y73 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u73(y73 y73Var, sj0 sj0Var) {
        super(sj0Var);
        this.V = y73Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.d(null, this);
    }
}
