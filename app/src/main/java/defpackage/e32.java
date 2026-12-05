package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e32 {
    public r22 a;
    public z22 b;

    public final void a(d32 d32Var, q22 q22Var) {
        r22 r22VarA = q22Var.a();
        r22 r22Var = this.a;
        xv1.f(r22Var, "state1");
        if (r22VarA.compareTo(r22Var) < 0) {
            r22Var = r22VarA;
        }
        this.a = r22Var;
        this.b.d(d32Var, q22Var);
        this.a = r22VarA;
    }
}
