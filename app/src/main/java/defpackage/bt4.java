package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bt4 implements zs4 {
    public final /* synthetic */ Class R;
    public final /* synthetic */ Class S;
    public final /* synthetic */ ys4 T;

    public bt4(Class cls, Class cls2, ys4 ys4Var) {
        this.R = cls;
        this.S = cls2;
        this.T = ys4Var;
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        Class<Object> rawType = gt4Var.getRawType();
        if (rawType == this.R || rawType == this.S) {
            return this.T;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.S.getName() + "+" + this.R.getName() + ",adapter=" + this.T + "]";
    }
}
