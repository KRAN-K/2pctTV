package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ec3 extends sj0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ ic3 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(ic3 ic3Var, sj0 sj0Var) {
        super(sj0Var);
        this.S = ic3Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objO = this.S.o(null, this);
        return objO == tk0.R ? objO : new em3(objO);
    }
}
