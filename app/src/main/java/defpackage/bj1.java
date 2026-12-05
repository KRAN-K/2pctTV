package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bj1 extends js3 {
    public ys4 a;

    @Override // defpackage.js3
    public final ys4 a() {
        ys4 ys4Var = this.a;
        if (ys4Var != null) {
            return ys4Var;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        ys4 ys4Var = this.a;
        if (ys4Var != null) {
            return ys4Var.read(jz1Var);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) {
        ys4 ys4Var = this.a;
        if (ys4Var == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        ys4Var.write(tz1Var, obj);
    }
}
