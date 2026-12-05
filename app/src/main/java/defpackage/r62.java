package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r62 implements al3, a81 {
    public static final l65 V = uh5.b(20, new im0(18));
    public final h04 R = new h04();
    public al3 S;
    public boolean T;
    public boolean U;

    @Override // defpackage.a81
    public final h04 a() {
        return this.R;
    }

    @Override // defpackage.al3
    public final synchronized void b() {
        this.R.a();
        this.U = true;
        if (!this.T) {
            this.S.b();
            this.S = null;
            V.a(this);
        }
    }

    @Override // defpackage.al3
    public final int c() {
        return this.S.c();
    }

    @Override // defpackage.al3
    public final Class d() {
        return this.S.d();
    }

    public final synchronized void e() {
        this.R.a();
        if (!this.T) {
            throw new IllegalStateException("Already unlocked");
        }
        this.T = false;
        if (this.U) {
            b();
        }
    }

    @Override // defpackage.al3
    public final Object get() {
        return this.S.get();
    }
}
