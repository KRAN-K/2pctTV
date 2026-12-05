package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh2 implements th2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ uh2 S;
    public final /* synthetic */ long T;

    public /* synthetic */ jh2(uh2 uh2Var, long j, int i) {
        this.R = i;
        this.S = uh2Var;
        this.T = j;
    }

    @Override // defpackage.th2
    public final void a(gg2 gg2Var) {
        switch (this.R) {
            case 0:
                this.S.h.s.a0((int) this.T);
                break;
            default:
                this.S.h.s.c(this.T);
                break;
        }
    }
}
