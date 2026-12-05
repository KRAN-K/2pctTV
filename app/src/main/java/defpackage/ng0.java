package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ng0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ih2 S;
    public final /* synthetic */ gg2 T;

    public /* synthetic */ ng0(ih2 ih2Var, gg2 gg2Var, int i) {
        this.R = i;
        this.S = ih2Var;
        this.T = gg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ih2 ih2Var = this.S;
                if (!ih2Var.h()) {
                    if (ih2Var.w) {
                        gg2 gg2Var = this.T;
                        if (!ih2.i(gg2Var)) {
                            if (ih2Var.g(gg2Var)) {
                                ih2Var.w = false;
                            }
                        }
                    }
                    ih2Var.e.getClass();
                    break;
                }
                break;
            case 1:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 7, yi2.I0(new y61(26)));
                break;
            case 2:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 12, yi2.I0(new y61(29)));
                break;
            case 3:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 11, yi2.I0(new y61(24)));
                break;
            case 4:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 3, yi2.I0(new ki2(6)));
                break;
            case 5:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 1, yi2.I0(new y61(21)));
                break;
            case 6:
                yi2 yi2Var = this.S.g;
                yi2Var.getClass();
                gg2 gg2Var2 = this.T;
                yi2Var.G0(gg2Var2, Integer.MIN_VALUE, 1, yi2.I0(new p00(yi2Var, gg2Var2, 16)));
                break;
            case 7:
                yi2 yi2Var2 = this.S.g;
                yi2Var2.getClass();
                gg2 gg2Var3 = this.T;
                yi2Var2.G0(gg2Var3, Integer.MIN_VALUE, 1, yi2.I0(new p00(yi2Var2, gg2Var3, 16)));
                break;
            case 8:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 1, yi2.I0(new y61(21)));
                break;
            default:
                this.S.g.G0(this.T, Integer.MIN_VALUE, 9, yi2.I0(new ki2(0)));
                break;
        }
    }
}
