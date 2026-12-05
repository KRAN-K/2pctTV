package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAboutActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ol4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvAboutActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ol4(TvAboutActivity tvAboutActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvAboutActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        Object objA;
        switch (this.R) {
            case 0:
                TvAboutActivity.w(this.S, "licenses/apache2.txt", "Apache License 2.0");
                return pu4.a;
            case 1:
                TvAboutActivity.w(this.S, "licenses/bsd3.txt", "BSD 3-Clause License");
                return pu4.a;
            case 2:
                pu4 pu4Var = pu4.a;
                TvAboutActivity tvAboutActivity = this.S;
                try {
                    tvAboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/privacy")).addFlags(268435456));
                    objA = pu4Var;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (em3.a(objA) != null) {
                    df6.m(tvAboutActivity, R.string.error_no_browser, false);
                }
                return pu4Var;
            default:
                TvAboutActivity tvAboutActivity2 = this.S;
                tvAboutActivity2.startActivity(new Intent(tvAboutActivity2, (Class<?>) TvAboutActivity.class).putExtra("tv_about_attributions", true));
                return pu4.a;
        }
    }
}
