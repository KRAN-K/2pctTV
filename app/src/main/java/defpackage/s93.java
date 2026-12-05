package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.clipbox.player.R;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s93 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PremiumActivity S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s93(PremiumActivity premiumActivity, String str, int i) {
        super(0);
        this.R = i;
        this.S = premiumActivity;
        this.T = str;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        String str = this.T;
        PremiumActivity premiumActivity = this.S;
        switch (i) {
            case 0:
                int i2 = PremiumActivity.G0;
                if (premiumActivity.K() || !PremiumActivity.x(premiumActivity, str)) {
                    PremiumActivity.B(premiumActivity, str);
                }
                break;
            default:
                try {
                    Object systemService = premiumActivity.getSystemService("clipboard");
                    xv1.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Bitcoin", str));
                } catch (Throwable th) {
                    o56.a(th);
                }
                df6.o(premiumActivity, R.string.voucher_self_copied, false);
                break;
        }
        return pu4Var;
    }
}
