package defpackage;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Toolbar S;

    public /* synthetic */ ci4(Toolbar toolbar, int i) {
        this.R = i;
        this.S = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ei4 ei4Var = this.S.G0;
                dk2 dk2Var = ei4Var == null ? null : ei4Var.S;
                if (dk2Var != null) {
                    dk2Var.collapseActionView();
                }
                break;
            default:
                this.S.n();
                break;
        }
    }
}
