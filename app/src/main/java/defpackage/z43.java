package defpackage;

import android.webkit.JavascriptInterface;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z43 {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ th3 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ StreamSource e;

    public z43(int i, th3 th3Var, String str, StreamSource streamSource, PlayerActivity playerActivity) {
        this.a = playerActivity;
        this.b = th3Var;
        this.c = str;
        this.d = i;
        this.e = streamSource;
    }

    @JavascriptInterface
    public final void report(String str) {
        xv1.f(str, "url");
        th3 th3Var = this.b;
        PlayerActivity playerActivity = this.a;
        playerActivity.runOnUiThread(new i03(str, th3Var, playerActivity, this.c, this.d, this.e, 1));
    }
}
