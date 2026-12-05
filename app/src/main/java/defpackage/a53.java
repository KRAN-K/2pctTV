package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.util.Objects;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a53 extends WebViewClient {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ th3 c;
    public final /* synthetic */ StreamSource d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    public a53(int i, th3 th3Var, String str, String str2, StreamSource streamSource, PlayerActivity playerActivity) {
        this.a = playerActivity;
        this.b = i;
        this.c = th3Var;
        this.d = streamSource;
        this.e = str;
        this.f = str2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        xv1.f(webView, "view");
        xv1.f(str, "url");
        webView.evaluateJavascript("(function(){\n    if(window.__vcPatch)return;window.__vcPatch=true;\n    function chk(u){var p=u&&u.split(\"?\")[0].toLowerCase();if(u&&u.startsWith(\"http\")&&!/\\.(m4s|ts)$/.test(p)&&(p.indexOf(\".m3u8\")>=0||p.indexOf(\".mpd\")>=0||p.indexOf(\".mp4\")>=0))\n        try{VidCoreBridge.report(u);}catch(e){}}\n    var _f=window.fetch;window.fetch=function(i,o){chk(typeof i===\"string\"?i:i&&i.url);return _f?_f.apply(this,arguments):new Promise(function(){});};\n    var _xo=XMLHttpRequest.prototype.open;XMLHttpRequest.prototype.open=function(m,u){chk(u);return _xo.apply(this,arguments);};\n    setInterval(function(){document.querySelectorAll(\"video\").forEach(function(v){chk(v.src);});},800);\n    var sels=[\"video\",\".play-button\",\"#play-button\",\"button[aria-label*=\\\"play\\\" i]\",\".vjs-big-play-button\",\"button\"];\n    function tryPlay(){\n        var v=document.querySelector(\"video\");\n        if(v){try{v.play();}catch(e){}}\n        for(var i=0;i<sels.length;i++){\n            var el=document.querySelector(sels[i]);\n            if(el&&el.tagName!==\"VIDEO\"){el.click();break;}\n        }\n    }\n    [1000, 3000, 5000, 8000].forEach(function(t){setTimeout(tryPlay,t);});\n})();", null);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        xv1.f(webView, "view");
        xv1.f(webResourceRequest, "request");
        xv1.f(webResourceError, "error");
        if (webResourceRequest.isForMainFrame()) {
            CharSequence description = webResourceError.getDescription();
            webResourceError.getErrorCode();
            Uri url = webResourceRequest.getUrl();
            Objects.toString(description);
            Objects.toString(url);
            int i = this.b;
            PlayerActivity playerActivity = this.a;
            playerActivity.runOnUiThread(new w43(i, playerActivity, this.c, 2));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        xv1.f(webView, "view");
        xv1.f(renderProcessGoneDetail, "detail");
        int i = this.b;
        PlayerActivity playerActivity = this.a;
        playerActivity.runOnUiThread(new w43(i, playerActivity, this.c, 3));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Object objA;
        xv1.f(webView, "view");
        xv1.f(webResourceRequest, "request");
        String string = webResourceRequest.getUrl().toString();
        xv1.e(string, "toString(...)");
        PlayerActivity playerActivity = this.a;
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.t4 = SystemClock.elapsedRealtime();
        PlayerActivity.A(playerActivity, string, this.d);
        WebResourceResponse webResourceResponseG = PlayerActivity.G(playerActivity, webResourceRequest, this.e);
        if (webResourceResponseG != null) {
            return webResourceResponseG;
        }
        try {
            objA = new URI(this.f).getHost();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        if (!playerActivity.H2(string, (String) objA)) {
            return null;
        }
        PlayerActivity playerActivity2 = this.a;
        playerActivity2.runOnUiThread(new i03(string, this.c, playerActivity2, this.e, this.b, this.d, 2));
        return new WebResourceResponse("application/octet-stream", null, new ByteArrayInputStream(new byte[0]));
    }
}
