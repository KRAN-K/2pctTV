package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z12 extends bt0 {
    public final qj0 U;

    public z12(kk0 kk0Var, rf1 rf1Var) {
        super(kk0Var, false);
        this.U = bv2.a(this, this, rf1Var);
    }

    @Override // defpackage.nx1
    public final void X() {
        try {
            e65.c(pu4.a, bv2.d(this.U));
        } catch (Throwable th) {
            resumeWith(o56.a(th));
            throw th;
        }
    }
}
