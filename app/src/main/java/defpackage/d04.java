package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d04 extends sj0 {
    public e04 R;
    public lb1 S;
    public f04 T;
    public dx1 U;
    public Object V;
    public /* synthetic */ Object W;
    public final /* synthetic */ e04 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(e04 e04Var, sj0 sj0Var) {
        super(sj0Var);
        this.X = e04Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        this.X.collect(null, this);
        return tk0.R;
    }
}
