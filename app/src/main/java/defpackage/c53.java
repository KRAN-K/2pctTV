package defpackage;

import android.webkit.JavascriptInterface;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c53 {
    public final /* synthetic */ th3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ PlayerActivity c;
    public final /* synthetic */ StreamSource d;

    public c53(th3 th3Var, int i, PlayerActivity playerActivity, StreamSource streamSource) {
        this.a = th3Var;
        this.b = i;
        this.c = playerActivity;
        this.d = streamSource;
    }

    @JavascriptInterface
    public final void report(String str) {
        xv1.f(str, "url");
        PlayerActivity playerActivity = this.c;
        PlayerActivity.b0(this.b, this.a, str, this.d, playerActivity);
    }
}
