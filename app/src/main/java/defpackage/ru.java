package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ru implements u71 {
    public final /* synthetic */ int a;
    public final cw3 b;

    public ru(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new cw3(35152, 2, "image/png");
                break;
            default:
                this.b = new cw3(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.d(v71Var, za1Var);
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.f(v71Var);
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        switch (this.a) {
            case 0:
                this.b.g(j, j2);
                break;
            default:
                this.b.g(j, j2);
                break;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        switch (this.a) {
            case 0:
                this.b.l(w71Var);
                break;
            default:
                this.b.l(w71Var);
                break;
        }
    }

    @Override // defpackage.u71
    public final void release() {
        int i = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
