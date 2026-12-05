package defpackage;

import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class en4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDetailActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en4(TvDetailActivity tvDetailActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvDetailActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvDetailActivity tvDetailActivity = this.S;
        switch (i) {
            case 0:
                ln4 ln4Var = (ln4) ic0.c0(tvDetailActivity.v0);
                if (ln4Var != null) {
                    ln4Var.b.notifyDataSetChanged();
                }
                return pu4Var;
            case 1:
                int i2 = TvDetailActivity.Y0;
                tvDetailActivity.J();
                return pu4Var;
            case 2:
                int i3 = TvDetailActivity.Y0;
                tvDetailActivity.J();
                return pu4Var;
            default:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D(tvDetailActivity));
        }
    }
}
