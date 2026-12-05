package defpackage;

import android.content.Intent;
import java.util.List;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rs4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs4(List list, TvSettingsActivity tvSettingsActivity) {
        super(1);
        this.R = 0;
        this.T = list;
        this.S = tvSettingsActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        List list = this.T;
        TvSettingsActivity tvSettingsActivity = this.S;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                if (list.get(iIntValue) != wa6.f(tvSettingsActivity)) {
                    wa6.h(tvSettingsActivity, (ws4) list.get(iIntValue));
                    Intent launchIntentForPackage = tvSettingsActivity.getPackageManager().getLaunchIntentForPackage(tvSettingsActivity.getPackageName());
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = tvSettingsActivity.getPackageManager().getLeanbackLaunchIntentForPackage(tvSettingsActivity.getPackageName());
                    }
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.setFlags(launchIntentForPackage.getFlags() & (-268468225));
                        tvSettingsActivity.startActivity(launchIntentForPackage);
                        tvSettingsActivity.finishAffinity();
                    } else {
                        tvSettingsActivity.recreate();
                    }
                }
                break;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                j93 j93Var = j93.a;
                j93.v(tvSettingsActivity).edit().putInt("credits_countdown", ((Number) list.get(iIntValue2)).intValue()).apply();
                Integer num = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                break;
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                j93 j93Var2 = j93.a;
                j93.v(tvSettingsActivity).edit().putString("pref_subtitle_lang", (String) list.get(iIntValue3)).apply();
                Integer num2 = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                break;
            default:
                int iIntValue4 = ((Number) obj).intValue();
                j93 j93Var3 = j93.a;
                j93.b0(tvSettingsActivity, ((Number) list.get(iIntValue4)).intValue());
                Integer num3 = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                break;
        }
        return pu4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs4(TvSettingsActivity tvSettingsActivity, List list, int i) {
        super(1);
        this.R = i;
        this.S = tvSettingsActivity;
        this.T = list;
    }
}
