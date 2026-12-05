package defpackage;

import org.clipbox.player.tv.TvSearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tr4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSearchActivity S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr4(TvSearchActivity tvSearchActivity, String str, int i) {
        super(0);
        this.R = i;
        this.S = tvSearchActivity;
        this.T = str;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        String str = this.T;
        TvSearchActivity tvSearchActivity = this.S;
        switch (i) {
            case 0:
                h66.d(tvSearchActivity, str);
                int i2 = TvSearchActivity.z1;
                tvSearchActivity.Q0();
                break;
            case 1:
                int i3 = TvSearchActivity.z1;
                tvSearchActivity.M0(str);
                break;
            default:
                int i4 = TvSearchActivity.z1;
                tvSearchActivity.M0(str);
                break;
        }
        return pu4Var;
    }
}
