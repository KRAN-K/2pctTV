package defpackage;

import android.content.SharedPreferences;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.ArrayList;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ps4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;
    public final /* synthetic */ ArrayList T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps4(TvSettingsActivity tvSettingsActivity, ArrayList arrayList, int i) {
        super(1);
        this.R = i;
        this.S = tvSettingsActivity;
        this.T = arrayList;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ArrayList arrayList = this.T;
        TvSettingsActivity tvSettingsActivity = this.S;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                j93 j93Var = j93.a;
                String str = (String) arrayList.get(iIntValue);
                xv1.f(str, "v");
                j93.v(tvSettingsActivity).edit().putString("tv_backdrop_style", str).putInt("layout_generation", j93.v(tvSettingsActivity).getInt("layout_generation", 0) + 1).apply();
                ao4.a.h();
                Integer num = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                break;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                j93 j93Var2 = j93.a;
                j93.v(tvSettingsActivity).edit().putString(TMDb3.Params.Key.LANGUAGE, (String) arrayList.get(iIntValue2)).apply();
                TvSettingsActivity.z(tvSettingsActivity);
                break;
            default:
                int iIntValue3 = ((Number) obj).intValue();
                j93 j93Var3 = j93.a;
                SharedPreferences.Editor editorEdit = j93.v(tvSettingsActivity).edit();
                String str2 = (String) ((qw2) arrayList.get(iIntValue3)).R;
                if (str2 == null) {
                    str2 = "";
                }
                editorEdit.putString("preferred_server", str2).apply();
                Integer num2 = TvSettingsActivity.H0;
                tvSettingsActivity.G();
                break;
        }
        return pu4Var;
    }
}
