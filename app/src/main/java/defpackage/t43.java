package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t43 extends WebViewClient {
    public final /* synthetic */ String a;
    public final /* synthetic */ PlayerActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ th3 d;
    public final /* synthetic */ StreamSource e;
    public final /* synthetic */ String f;
    public final /* synthetic */ AtomicBoolean g;

    public t43(int i, th3 th3Var, String str, String str2, AtomicBoolean atomicBoolean, StreamSource streamSource, PlayerActivity playerActivity) {
        this.a = str;
        this.b = playerActivity;
        this.c = i;
        this.d = th3Var;
        this.e = streamSource;
        this.f = str2;
        this.g = atomicBoolean;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        xv1.f(webView, "view");
        xv1.f(str, "url");
        webView.evaluateJavascript("(function() {\n    var selectors = [\n        '.play-button', '#play-button',\n        '[class*=\"play-btn\"]', '[class*=\"PlayButton\"]',\n        '[class*=\"play_button\"]', '[id*=\"play\"]',\n        '.jw-icon-playback', '.vjs-big-play-button',\n        'button[aria-label*=\"play\" i]', 'button[aria-label*=\"Play\" i]',\n        'button'\n    ];\n    function tryPlay() {\n        var v = document.querySelector('video');\n        if (v) { try { v.play(); } catch(e) {} }\n        for (var i = 0; i < selectors.length; i++) {\n            var el = document.querySelector(selectors[i]);\n            if (el && el.tagName !== 'VIDEO') {\n                try { el.click(); } catch(e) {}\n                break;\n            }\n        }\n    }\n    [500, 1500, 3000, 5000, 8000].forEach(function(t) {\n        setTimeout(tryPlay, t);\n    });\n})();", null);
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
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        xv1.f(webView, "view");
        xv1.f(renderProcessGoneDetail, "detail");
        int i = this.c;
        PlayerActivity playerActivity = this.b;
        playerActivity.runOnUiThread(new qh2(i, playerActivity, this.d, this.a));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String host;
        String host2;
        String str = this.f;
        xv1.f(webView, "view");
        xv1.f(webResourceRequest, "request");
        String string = webResourceRequest.getUrl().toString();
        xv1.e(string, "toString(...)");
        PlayerActivity playerActivity = this.b;
        mi3 mi3Var = PlayerActivity.b9;
        playerActivity.t4 = SystemClock.elapsedRealtime();
        PlayerActivity.A(playerActivity, string, this.e);
        WebResourceResponse webResourceResponseG = PlayerActivity.G(playerActivity, webResourceRequest, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
        if (webResourceResponseG != null) {
            return webResourceResponseG;
        }
        if ((c24.w(string, ".m3u8", false) || c24.w(string, "/hls/", false) || c24.w(string, "/playlist", false) || c24.w(string, ".mpd", false) || c24.w(string, ".mp4", false) || c24.w(string, ".mkv", false) || c24.w(string, "/stream", false)) && !playerActivity.v2(string) && (ez3.a("vidlink").length() == 0 || !c24.w(string, ez3.a("vidlink"), false))) {
            c24.m0(60, string);
            try {
                host = new URI(string).getHost();
            } catch (Exception unused) {
                host = "";
            }
            try {
                host2 = new URI(str).getHost();
            } catch (Exception unused2) {
                host2 = "";
            }
            xv1.c(host2);
            if (!c24.J(host2)) {
                host = host2;
            }
            String cookie = CookieManager.getInstance().getCookie(str);
            if (cookie == null) {
                cookie = "";
            }
            String cookie2 = CookieManager.getInstance().getCookie(string);
            List listV = jc0.v(cookie, cookie2 != null ? cookie2 : "");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV) {
                if (!c24.J((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strA0 = ic0.a0(arrayList, "; ", null, null, null, 62);
            String str2 = (c24.w(string, ".mp4", false) || c24.w(string, ".mkv", false)) ? "Mp4" : "Hls";
            String str3 = this.a;
            y72 y72Var = new y72();
            xv1.c(host);
            if (!c24.J(host)) {
                y72Var.put("Referer", "https://" + host + "/");
                y72Var.put("Origin", "https://".concat(host));
            }
            y72Var.put("User-Agent", "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
            if (!c24.J(strA0)) {
                y72Var.put("Cookie", strA0);
            }
            StreamSource streamSource = new StreamSource(str3, string, null, str2, y72Var.b(), null, 0, 100, null);
            if (this.g.compareAndSet(false, true)) {
                new Thread(new q03(this.b, streamSource, this.c, this.d, this.e)).start();
            }
        }
        return null;
    }
}
