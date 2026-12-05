package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vo0 implements b52, xi2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ List S;

    public /* synthetic */ vo0(u9 u9Var, List list) {
        this.R = 0;
        this.S = list;
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((v9) obj).getClass();
                break;
            default:
                ((qz2) obj).onCues(this.S);
                break;
        }
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        switch (this.R) {
            case 2:
                break;
        }
        return ih2Var.j(gg2Var, this.S);
    }

    public /* synthetic */ vo0(List list, int i) {
        this.R = i;
        this.S = list;
    }
}
