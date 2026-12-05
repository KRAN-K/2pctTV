package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o46 {
    public static final e02 a(e02 e02Var) {
        xv1.f(e02Var, "<this>");
        return e02Var.getDescriptor().c() ? e02Var : new vs2(e02Var);
    }

    public static final int b(mv1 mv1Var) {
        y1 y1Var = of3.R;
        int i = mv1Var.R;
        if (mv1Var.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + mv1Var);
        }
        int i2 = mv1Var.S;
        if (i2 < Integer.MAX_VALUE) {
            return of3.R.d(i, i2 + 1);
        }
        if (i <= Integer.MIN_VALUE) {
            return of3.R.b();
        }
        return of3.R.d(i - 1, i2) + 1;
    }
}
