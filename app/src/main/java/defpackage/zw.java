package defpackage;

import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zw extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;
    public final /* synthetic */ q6 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw(BrowseActivity browseActivity, q6 q6Var, int i) {
        super(0);
        this.R = i;
        this.S = browseActivity;
        this.T = q6Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        fw fwVar;
        fw fwVar2;
        switch (this.R) {
            case 0:
                BrowseActivity browseActivity = this.S;
                if (browseActivity.b1 == this.T && (fwVar = browseActivity.K0) != null) {
                    fwVar.h(null);
                }
                break;
            default:
                BrowseActivity browseActivity2 = this.S;
                if (browseActivity2.c1 == this.T && (fwVar2 = browseActivity2.K0) != null) {
                    fwVar2.i(null);
                }
                break;
        }
        return pu4.a;
    }
}
