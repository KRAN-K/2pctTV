package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uz extends sj0 {
    public ib3 R;
    public /* synthetic */ Object S;
    public final /* synthetic */ vz T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz(vz vzVar, sj0 sj0Var) {
        super(sj0Var);
        this.T = vzVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.a(null, this);
    }
}
