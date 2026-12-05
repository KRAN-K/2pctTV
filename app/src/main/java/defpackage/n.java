package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.AttributionsActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CaptureBlockedActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfileEditActivity;
import org.clipbox.player.ui.ProfilesActivity;
import org.clipbox.player.ui.RegisterActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.ServerGateActivity;
import org.clipbox.player.ui.SettingsActivity;
import org.clipbox.player.ui.SupportActivity;
import org.clipbox.player.ui.TermsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n extends dg1 implements df1 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.R = i3;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((AboutActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 1:
                ((AccountActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 2:
                ((AttributionsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 3:
                ((BrowseActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 4:
                ((CaptureBlockedActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 5:
                ((CategoryActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 6:
                ((DetailActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 7:
                ((DevicesActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 8:
                ((ForceUpdateActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 9:
                ((HistoryActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 10:
                ((sv1) this.receiver).b((Throwable) obj);
                return pu4.a;
            case 11:
                ((LockActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 12:
                ((MyListActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 13:
                ((PlayerActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 14:
                ((PluginsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 15:
                ((PremiumActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 16:
                ((ProfileEditActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 17:
                ((ProfilesActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 18:
                ((RegisterActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((SearchActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 20:
                ((ServerGateActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 21:
                ((SettingsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 22:
                ((SupportActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 23:
                Context context = (Context) obj;
                xv1.f(context, "p0");
                ((oo2) this.receiver).getClass();
                return oo2.a(context);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Context context2 = (Context) obj;
                xv1.f(context2, "p0");
                ((f91) this.receiver).getClass();
                return f91.a(context2);
            case 25:
                ((TermsActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                ((TvAboutActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 27:
                ((TvAccountActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            case 28:
                ((TvDetailActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
            default:
                ((TvDevicesActivity) this.receiver).applyOverrideConfiguration((Configuration) obj);
                return pu4.a;
        }
    }
}
