package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.List;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qu3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ SettingsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu3(SettingsActivity settingsActivity) {
        super(1);
        this.R = 0;
        List list = ix2.a;
        this.S = settingsActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                String str = (String) obj;
                xv1.f(str, TranslateLanguage.ITALIAN);
                List list = ix2.a;
                return Boolean.valueOf(ix2.d(this.S, str));
            case 1:
                xv1.f((String) obj, TranslateLanguage.ITALIAN);
                SettingsActivity settingsActivity = this.S;
                int i = SettingsActivity.z0;
                settingsActivity.I();
                return pu4.a;
            case 2:
                String str2 = (String) obj;
                xv1.f(str2, "code");
                j93 j93Var = j93.a;
                SettingsActivity settingsActivity2 = this.S;
                if (!str2.equals(j93.B(settingsActivity2))) {
                    j93.v(settingsActivity2).edit().putString(TMDb3.Params.Key.LANGUAGE, str2).apply();
                    j62 j62VarA = str2.equals("system") ? j62.b : j62.a(str2);
                    xv1.c(j62VarA);
                    jd.i(j62VarA);
                    me4 me4Var = me4.a;
                    me4.f.clear();
                    ye1 ye1Var = me4.I;
                    synchronized (ye1Var) {
                        ye1Var.clear();
                    }
                    int i2 = SettingsActivity.z0;
                    settingsActivity2.z();
                    settingsActivity2.recreate();
                }
                return pu4.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                j93 j93Var2 = j93.a;
                SettingsActivity settingsActivity3 = this.S;
                j93.v(settingsActivity3).edit().putInt("subtitle_color", iIntValue).apply();
                int i3 = SettingsActivity.z0;
                settingsActivity3.C();
                return pu4.a;
            default:
                String str3 = (String) obj;
                xv1.f(str3, "code");
                j93 j93Var3 = j93.a;
                SettingsActivity settingsActivity4 = this.S;
                j93.v(settingsActivity4).edit().putString("pref_subtitle_lang", str3).apply();
                int i4 = SettingsActivity.z0;
                settingsActivity4.D();
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu3(SettingsActivity settingsActivity, int i) {
        super(1);
        this.R = i;
        this.S = settingsActivity;
    }
}
