package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi2 implements vi2, wi2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ yi2 S;
    public final /* synthetic */ int T;

    public /* synthetic */ gi2(yi2 yi2Var, int i, int i2) {
        this.R = i2;
        this.S = yi2Var;
        this.T = i;
    }

    @Override // defpackage.wi2
    public void a(l73 l73Var, gg2 gg2Var, List list) {
        switch (this.R) {
            case 1:
                l73Var.d0(this.S.D0(gg2Var, l73Var, this.T), list);
                break;
            case 2:
                yi2 yi2Var = this.S;
                yi2Var.getClass();
                int size = list.size();
                int i = this.T;
                if (size != 1) {
                    l73Var.u0(list, yi2Var.D0(gg2Var, l73Var, i), yi2Var.D0(gg2Var, l73Var, i + 1));
                } else {
                    l73Var.W((tc2) list.get(0), yi2Var.D0(gg2Var, l73Var, i));
                }
                break;
            default:
                l73Var.d0(this.S.D0(gg2Var, l73Var, this.T), list);
                break;
        }
    }

    @Override // defpackage.vi2
    public void b(l73 l73Var, gg2 gg2Var) {
        switch (this.R) {
            case 0:
                l73Var.a0(this.S.D0(gg2Var, l73Var, this.T));
                break;
            default:
                l73Var.Q(this.S.D0(gg2Var, l73Var, this.T));
                break;
        }
    }
}
