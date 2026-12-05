package defpackage;

import android.webkit.WebView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k03 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ th3 V;
    public final /* synthetic */ StreamSource W;
    public final /* synthetic */ AtomicBoolean X;

    public /* synthetic */ k03(int i, th3 th3Var, String str, String str2, AtomicBoolean atomicBoolean, StreamSource streamSource, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
        this.T = str;
        this.U = str2;
        this.V = th3Var;
        this.W = streamSource;
        this.X = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        PlayerActivity playerActivity = this.S;
        String str = this.T;
        String str2 = this.U;
        th3 th3Var = this.V;
        StreamSource streamSource = this.W;
        AtomicBoolean atomicBoolean = this.X;
        mi3 mi3Var = PlayerActivity.b9;
        if (i != playerActivity.o4) {
            return;
        }
        playerActivity.m1();
        WebView webViewW2 = playerActivity.W2();
        if (webViewW2 == null) {
            playerActivity.D5("no-webview");
            return;
        }
        playerActivity.v0 = webViewW2;
        PlayerActivity.B3(webViewW2);
        playerActivity.l5();
        webViewW2.getSettings().setJavaScriptEnabled(true);
        webViewW2.getSettings().setDomStorageEnabled(true);
        webViewW2.getSettings().setMixedContentMode(playerActivity.x4);
        webViewW2.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        webViewW2.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webViewW2.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
        webViewW2.addJavascriptInterface(new l13(playerActivity, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", webViewW2), "ClipBoxNet");
        webViewW2.setWebChromeClient(new d53(i, playerActivity));
        webViewW2.setWebViewClient(new t43(i, th3Var, str2, str, atomicBoolean, streamSource, playerActivity));
        webViewW2.loadUrl(str);
    }
}
