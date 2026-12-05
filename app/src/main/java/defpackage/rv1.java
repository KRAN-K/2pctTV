package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rv1 implements sv1 {
    public final df1 R;

    public rv1(df1 df1Var) {
        this.R = df1Var;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        this.R.invoke(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.R.getClass().getSimpleName() + '@' + sn0.b(this) + ']';
    }
}
