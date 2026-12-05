package defpackage;

import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wo4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;
    public final /* synthetic */ q6 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo4(TvHomeActivity tvHomeActivity, q6 q6Var, int i) {
        super(0);
        this.R = i;
        this.S = tvHomeActivity;
        this.T = q6Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                TvHomeActivity tvHomeActivity = this.S;
                if (tvHomeActivity.P0 == this.T) {
                    lr4 lr4Var = tvHomeActivity.C0;
                    if (lr4Var == null) {
                        xv1.q("rowsAdapter");
                        throw null;
                    }
                    lr4Var.d(null);
                }
                return pu4.a;
            default:
                TvHomeActivity tvHomeActivity2 = this.S;
                if (tvHomeActivity2.Q0 == this.T) {
                    lr4 lr4Var2 = tvHomeActivity2.C0;
                    if (lr4Var2 == null) {
                        xv1.q("rowsAdapter");
                        throw null;
                    }
                    lr4Var2.e(null);
                }
                return pu4.a;
        }
    }
}
