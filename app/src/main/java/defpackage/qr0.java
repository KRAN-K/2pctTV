package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qr0 implements u71 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public qr0(int i) {
        if ((i & 1) != 0) {
            this.b = new cw3(65496, 2, "image/jpeg");
        } else {
            this.b = new ox1();
        }
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        switch (this.a) {
            case 0:
                return v71Var.n(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((u71) this.b).d(v71Var, za1Var);
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((u71) this.b).f(v71Var);
        }
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((u71) this.b).g(j, j2);
                break;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        switch (this.a) {
            case 0:
                dj4 dj4VarZ = w71Var.z(0, 3);
                w71Var.A(new cn(-9223372036854775807L));
                w71Var.r();
                mc1 mc1Var = (mc1) this.b;
                lc1 lc1VarA = mc1Var.a();
                lc1VarA.l = nl2.n("text/x-unknown");
                lc1VarA.i = mc1Var.m;
                cd2.x(lc1VarA, dj4VarZ);
                break;
            default:
                ((u71) this.b).l(w71Var);
                break;
        }
    }

    @Override // defpackage.u71
    public final void release() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((u71) this.b).release();
                break;
        }
    }

    public qr0(mc1 mc1Var) {
        this.b = mc1Var;
    }

    private final void a() {
    }

    private final void c(long j, long j2) {
    }
}
