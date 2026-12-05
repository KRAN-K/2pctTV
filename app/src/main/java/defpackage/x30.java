package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x30 implements wv4 {
    public final co2 R;

    public x30(co2 co2Var) {
        Object objE;
        this.R = co2Var;
        Object objE2 = null;
        try {
            objE = co2Var.e(c94.D);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        Class cls = (Class) objE;
        if (cls != null && !cls.equals(k14.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        this.R.m(xv4.N, zv4.V);
        co2 co2Var2 = this.R;
        co2Var2.m(c94.D, k14.class);
        try {
            objE2 = co2Var2.e(c94.C);
        } catch (IllegalArgumentException unused2) {
        }
        if (objE2 == null) {
            co2Var2.m(c94.C, k14.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    @Override // defpackage.s71
    public zn2 a() {
        return this.R;
    }

    @Override // defpackage.wv4
    public xv4 e() {
        return new l14(mv2.d(this.R));
    }

    public x30() {
        Object objE;
        co2 co2VarJ = co2.j();
        this.R = co2VarJ;
        Object objE2 = null;
        try {
            objE = co2VarJ.e(c94.D);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        Class cls = (Class) objE;
        if (cls != null && !cls.equals(w30.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        co2 co2Var = this.R;
        co2Var.m(c94.D, w30.class);
        try {
            objE2 = co2Var.e(c94.C);
        } catch (IllegalArgumentException unused2) {
        }
        if (objE2 == null) {
            co2Var.m(c94.C, w30.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
