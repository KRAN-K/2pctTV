package defpackage;

import android.content.res.Configuration;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.TvProfileEditActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class go4 extends dg1 implements df1 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go4(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.R = i3;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((lo4) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            case 1:
                ((TvHomeActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            case 2:
                ((TvPluginsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            case 3:
                ((TvPremiumActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            case 4:
                ((TvProfileEditActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            case 5:
                ((TvProfilesActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
            default:
                ((TvSettingsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                break;
        }
        return pu4.a;
    }
}
