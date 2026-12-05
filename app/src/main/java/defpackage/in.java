package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class in implements a40 {
    public final hn[] a;

    public in(hn[] hnVarArr) {
        this.a = hnVarArr;
    }

    public final void a() {
        for (hn hnVar : this.a) {
            ow0 ow0Var = hnVar.W;
            if (ow0Var == null) {
                xv1.q("handle");
                throw null;
            }
            ow0Var.e();
        }
    }

    @Override // defpackage.a40
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
