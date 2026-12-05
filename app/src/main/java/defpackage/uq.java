package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uq extends sj0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ cr S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq(cr crVar, sj0 sj0Var) {
        super(sj0Var);
        this.S = crVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objD0 = this.S.d0(null, null, false, null, this);
        return objD0 == tk0.R ? objD0 : new em3(objD0);
    }
}
