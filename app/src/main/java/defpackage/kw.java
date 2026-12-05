package defpackage;

import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kw extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw(BrowseActivity browseActivity, int i) {
        super(0);
        this.R = i;
        this.S = browseActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        BrowseActivity browseActivity = this.S;
        switch (i) {
            case 0:
                browseActivity.runOnUiThread(new mv(browseActivity, 7));
                return pu4Var;
            case 1:
                x4 x4Var = browseActivity.q0;
                if (x4Var != null) {
                    x4Var.e.o(x4Var.g);
                    return pu4Var;
                }
                xv1.q("binding");
                throw null;
            case 2:
                x4 x4Var2 = browseActivity.q0;
                if (x4Var2 != null) {
                    x4Var2.k.performClick();
                    return pu4Var;
                }
                xv1.q("binding");
                throw null;
            case 3:
                int i2 = BrowseActivity.p1;
                browseActivity.Q();
                return pu4Var;
            case 4:
                browseActivity.runOnUiThread(new mv(browseActivity, 8));
                return pu4Var;
            case 5:
                if (!browseActivity.isFinishing()) {
                    browseActivity.e0();
                }
                return pu4Var;
            default:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D(browseActivity));
        }
    }
}
