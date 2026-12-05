package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fi2 implements vi2, wi2 {
    public final /* synthetic */ yi2 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    public /* synthetic */ fi2(yi2 yi2Var, int i, int i2) {
        this.R = yi2Var;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.wi2
    public void a(l73 l73Var, gg2 gg2Var, List list) {
        yi2 yi2Var = this.R;
        l73Var.u0(list, yi2Var.D0(gg2Var, l73Var, this.S), yi2Var.D0(gg2Var, l73Var, this.T));
    }

    @Override // defpackage.vi2
    public void b(l73 l73Var, gg2 gg2Var) {
        yi2 yi2Var = this.R;
        l73Var.T(yi2Var.D0(gg2Var, l73Var, this.S), yi2Var.D0(gg2Var, l73Var, this.T));
    }
}
