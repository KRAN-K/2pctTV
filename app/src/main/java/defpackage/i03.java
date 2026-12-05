package defpackage;

import android.webkit.WebView;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i03 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ th3 T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;
    public final /* synthetic */ StreamSource X;

    public /* synthetic */ i03(int i, th3 th3Var, String str, String str2, StreamSource streamSource, PlayerActivity playerActivity) {
        this.R = 0;
        this.W = i;
        this.U = playerActivity;
        this.S = str;
        this.V = str2;
        this.T = th3Var;
        this.X = streamSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                int i = this.W;
                PlayerActivity playerActivity = this.U;
                String str = this.S;
                String str2 = this.V;
                th3 th3Var = this.T;
                StreamSource streamSource = this.X;
                mi3 mi3Var = PlayerActivity.b9;
                if (i == playerActivity.o4) {
                    playerActivity.m1();
                    WebView webViewW2 = playerActivity.W2();
                    if (webViewW2 != null) {
                        playerActivity.v0 = webViewW2;
                        PlayerActivity.B3(webViewW2);
                        playerActivity.l5();
                        webViewW2.getSettings().setJavaScriptEnabled(true);
                        webViewW2.getSettings().setDomStorageEnabled(true);
                        webViewW2.getSettings().setMediaPlaybackRequiresUserGesture(false);
                        webViewW2.getSettings().setMixedContentMode(playerActivity.x4);
                        webViewW2.getSettings().setUserAgentString(str);
                        webViewW2.setWebChromeClient(new d53(i, playerActivity));
                        webViewW2.addJavascriptInterface(new l13(playerActivity, str, webViewW2), "ClipBoxNet");
                        webViewW2.addJavascriptInterface(new z43(i, th3Var, str, streamSource, playerActivity), "VidCoreBridge");
                        webViewW2.setWebViewClient(new a53(i, th3Var, str, str2, streamSource, playerActivity));
                        webViewW2.loadUrl(str2);
                    } else {
                        playerActivity.D5("no-webview");
                    }
                    break;
                }
                break;
            case 1:
                String str3 = this.S;
                th3 th3Var2 = this.T;
                PlayerActivity playerActivity2 = this.U;
                String str4 = this.V;
                int i2 = this.W;
                StreamSource streamSource2 = this.X;
                xv1.f(str3, "$url");
                xv1.f(th3Var2, "$delivered");
                xv1.f(playerActivity2, "this$0");
                xv1.f(str4, "$ua");
                xv1.f(streamSource2, "$sentinel");
                PlayerActivity.a0(i2, th3Var2, str4, str3, streamSource2, playerActivity2);
                break;
            default:
                String str5 = this.S;
                th3 th3Var3 = this.T;
                PlayerActivity playerActivity3 = this.U;
                String str6 = this.V;
                int i3 = this.W;
                StreamSource streamSource3 = this.X;
                xv1.f(str5, "$url");
                xv1.f(th3Var3, "$delivered");
                xv1.f(playerActivity3, "this$0");
                xv1.f(str6, "$ua");
                xv1.f(streamSource3, "$sentinel");
                PlayerActivity.a0(i3, th3Var3, str6, str5, streamSource3, playerActivity3);
                break;
        }
    }

    public /* synthetic */ i03(String str, th3 th3Var, PlayerActivity playerActivity, String str2, int i, StreamSource streamSource, int i2) {
        this.R = i2;
        this.S = str;
        this.T = th3Var;
        this.U = playerActivity;
        this.V = str2;
        this.W = i;
        this.X = streamSource;
    }
}
