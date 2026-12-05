package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class es5 extends aa5 {
    public final /* synthetic */ tr g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es5(tr trVar, int i) {
        super(trVar, i, null);
        this.g = trVar;
    }

    @Override // defpackage.aa5
    public final void a(yg0 yg0Var) {
        tr trVar = this.g;
        if (trVar.enableLocalFallback() && tr.zzo(trVar)) {
            tr.zzk(trVar, 16);
        } else {
            trVar.zzc.A(yg0Var);
            trVar.onConnectionFailed(yg0Var);
        }
    }

    @Override // defpackage.aa5
    public final boolean b() {
        this.g.zzc.A(yg0.V);
        return true;
    }
}
