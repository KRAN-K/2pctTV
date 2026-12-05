package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kh2 implements th2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ uh2 S;

    public /* synthetic */ kh2(uh2 uh2Var, int i) {
        this.R = i;
        this.S = uh2Var;
    }

    @Override // defpackage.th2
    public final void a(gg2 gg2Var) {
        switch (this.R) {
            case 0:
                ih2 ih2Var = this.S.h;
                if (ih2Var.s.i1() != null) {
                    hl0 hl0Var = ih2Var.e;
                    ih2Var.q(gg2Var);
                    hl0Var.getClass();
                    dc6.f(new tt3(-6));
                    break;
                }
                break;
            case 1:
                this.S.h.s.V();
                break;
            case 2:
                this.S.h.s.E();
                break;
            case 3:
                this.S.h.s.M0();
                break;
            case 4:
                this.S.h.s.K0();
                break;
            case 5:
                this.S.h.s.a();
                break;
            case 6:
                this.S.h.s.stop();
                break;
            case 7:
                ih2 ih2Var2 = this.S.h;
                lw4.I(ih2Var2.s, ih2Var2.p);
                break;
            case 8:
                this.S.h.s.J0();
                break;
            case 9:
                this.S.h.s.g0();
                break;
            case 10:
                this.S.h.f(gg2Var, true);
                break;
            default:
                lw4.G(this.S.h.s);
                break;
        }
    }

    public /* synthetic */ kh2(uh2 uh2Var, tf3 tf3Var) {
        this.R = 0;
        this.S = uh2Var;
    }
}
