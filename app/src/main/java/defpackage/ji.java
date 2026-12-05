package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ji extends sj0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ ni S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(ni niVar, sj0 sj0Var) {
        super(sj0Var);
        this.S = niVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.c(false, false, this);
    }
}
