package defpackage;

import android.os.RemoteException;
import android.webkit.WebView;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j03 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ j03(int i, int i2, th3 th3Var, String str, StreamSource streamSource, PlayerActivity playerActivity) {
        this.R = i2;
        this.S = i;
        this.T = playerActivity;
        this.U = str;
        this.V = th3Var;
        this.W = streamSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                int i = this.S;
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                String str = (String) this.U;
                th3 th3Var = (th3) this.V;
                StreamSource streamSource = (StreamSource) this.W;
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
                        webViewW2.getSettings().setDatabaseEnabled(true);
                        webViewW2.getSettings().setMediaPlaybackRequiresUserGesture(false);
                        webViewW2.getSettings().setMixedContentMode(playerActivity.x4);
                        webViewW2.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                        webViewW2.setWebChromeClient(new d53(i, playerActivity));
                        webViewW2.addJavascriptInterface(new l13(playerActivity, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", webViewW2), "ClipBoxNet");
                        webViewW2.addJavascriptInterface(new c53(th3Var, i, playerActivity, streamSource), "VidNestBridge");
                        webViewW2.setWebViewClient(new b53(i, 1, th3Var, str, streamSource, playerActivity));
                        webViewW2.loadUrl(str);
                    } else {
                        playerActivity.D5("no-webview");
                    }
                    break;
                }
                break;
            case 1:
                int i2 = this.S;
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                String str2 = (String) this.U;
                th3 th3Var2 = (th3) this.V;
                StreamSource streamSource2 = (StreamSource) this.W;
                mi3 mi3Var2 = PlayerActivity.b9;
                if (i2 == playerActivity2.o4) {
                    playerActivity2.m1();
                    WebView webViewW3 = playerActivity2.W2();
                    if (webViewW3 != null) {
                        playerActivity2.v0 = webViewW3;
                        PlayerActivity.B3(webViewW3);
                        playerActivity2.l5();
                        webViewW3.getSettings().setJavaScriptEnabled(true);
                        webViewW3.getSettings().setDomStorageEnabled(true);
                        webViewW3.getSettings().setMixedContentMode(playerActivity2.x4);
                        webViewW3.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
                        webViewW3.getSettings().setMediaPlaybackRequiresUserGesture(false);
                        webViewW3.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                        webViewW3.addJavascriptInterface(new l13(playerActivity2, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", webViewW3), "ClipBoxNet");
                        webViewW3.setWebChromeClient(new d53(i2, playerActivity2));
                        webViewW3.setWebViewClient(new b53(i2, 2, th3Var2, str2, streamSource2, playerActivity2));
                        webViewW3.loadUrl(str2);
                    } else {
                        playerActivity2.D5("no-webview");
                    }
                    break;
                }
                break;
            case 2:
                int i3 = this.S;
                PlayerActivity playerActivity3 = (PlayerActivity) this.T;
                String str3 = (String) this.U;
                th3 th3Var3 = (th3) this.V;
                StreamSource streamSource3 = (StreamSource) this.W;
                mi3 mi3Var3 = PlayerActivity.b9;
                if (i3 == playerActivity3.o4) {
                    playerActivity3.m1();
                    WebView webViewW4 = playerActivity3.W2();
                    if (webViewW4 != null) {
                        playerActivity3.v0 = webViewW4;
                        PlayerActivity.B3(webViewW4);
                        playerActivity3.l5();
                        webViewW4.getSettings().setJavaScriptEnabled(true);
                        webViewW4.getSettings().setDomStorageEnabled(true);
                        webViewW4.getSettings().setMediaPlaybackRequiresUserGesture(false);
                        webViewW4.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                        webViewW4.setWebChromeClient(new d53(i3, playerActivity3));
                        webViewW4.setWebViewClient(new b53(i3, 0, th3Var3, str3, streamSource3, playerActivity3));
                        webViewW4.loadUrl(str3);
                    } else {
                        playerActivity3.D5("no-webview");
                    }
                    break;
                }
                break;
            default:
                uh2 uh2Var = (uh2) this.T;
                bt3 bt3Var = (bt3) this.U;
                int i4 = this.S;
                ai2 ai2Var = (ai2) this.V;
                th2 th2Var = (th2) this.W;
                r74 r74Var = uh2Var.g;
                if (!uh2Var.h.h()) {
                    if (!uh2Var.l.a.a.isActive()) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(bt3Var == null ? Integer.valueOf(i4) : bt3Var.b);
                        sb.append(", pid=");
                        sb.append(ai2Var.a.b);
                        qi5.g(sb.toString());
                    } else {
                        gg2 gg2VarY = uh2Var.Y(ai2Var);
                        if (bt3Var != null) {
                            if (!r74Var.d0(gg2VarY, bt3Var)) {
                            }
                        } else if (!r74Var.c0(gg2VarY, i4)) {
                        }
                        try {
                            th2Var.a(gg2VarY);
                        } catch (RemoteException e) {
                            qi5.h("Exception in " + gg2VarY, e);
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j03(uh2 uh2Var, bt3 bt3Var, int i, ai2 ai2Var, th2 th2Var) {
        this.R = 3;
        this.T = uh2Var;
        this.U = bt3Var;
        this.S = i;
        this.V = ai2Var;
        this.W = th2Var;
    }
}
