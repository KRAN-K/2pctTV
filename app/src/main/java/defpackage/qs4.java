package defpackage;

import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qs4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ TvSettingsActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs4(int i, int i2, TvSettingsActivity tvSettingsActivity) {
        super(1);
        this.R = i2;
        this.S = i;
        this.T = tvSettingsActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        int i2 = this.S;
        TvSettingsActivity tvSettingsActivity = this.T;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != i2) {
                    j93 j93Var = j93.a;
                    j93.v(tvSettingsActivity).edit().putBoolean("tv_card_wide", iIntValue == 1).putInt("layout_generation", j93.v(tvSettingsActivity).getInt("layout_generation", 0) + 1).apply();
                    Integer num = TvSettingsActivity.H0;
                    tvSettingsActivity.G();
                }
                break;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                if (iIntValue2 != i2) {
                    j93 j93Var2 = j93.a;
                    j93.v(tvSettingsActivity).edit().putInt("tv_focus_color", ((Number) ((qw2) tvSettingsActivity.y0.get(iIntValue2)).R).intValue()).putInt("layout_generation", j93.v(tvSettingsActivity).getInt("layout_generation", 0) + 1).apply();
                    TvSettingsActivity.z(tvSettingsActivity);
                }
                break;
        }
        return pu4Var;
    }
}
