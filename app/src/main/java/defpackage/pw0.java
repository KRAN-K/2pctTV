package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pw0 extends ix1 {
    public final /* synthetic */ int V;
    public final Object W;

    public /* synthetic */ pw0(Object obj, int i) {
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        switch (this.V) {
            case 0:
                ((ow0) this.W).e();
                break;
            case 1:
                ((sv1) this.W).b(th);
                break;
            case 2:
                jx1 jx1Var = (jx1) this.W;
                Object objI = k().I();
                if (!(objI instanceof ie0)) {
                    jx1Var.resumeWith(ki5.c(objI));
                } else {
                    jx1Var.resumeWith(o56.a(((ie0) objI).a));
                }
                break;
            default:
                ((f40) this.W).resumeWith(pu4.a);
                break;
        }
    }
}
