package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b53 extends WebViewClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ th3 d;
    public final /* synthetic */ StreamSource e;
    public final /* synthetic */ String f;

    public /* synthetic */ b53(int i, int i2, th3 th3Var, String str, StreamSource streamSource, PlayerActivity playerActivity) {
        this.a = i2;
        this.b = playerActivity;
        this.c = i;
        this.d = th3Var;
        this.e = streamSource;
        this.f = str;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.a) {
            case 1:
                xv1.f(webView, "view");
                xv1.f(str, "url");
                webView.evaluateJavascript("(function(){\n    if(window.__vnPatch)return; window.__vnPatch=true;\n    function isStream(u){\n        if(!u||typeof u!==\"string\"||!u.startsWith(\"http\"))return false;\n        var p=u.split(\"?\")[0].toLowerCase();\n        if(/\\.(m4s|ts)$/.test(p))return false;\n        return p.indexOf(\".m3u8\")>=0||p.indexOf(\".mpd\")>=0\n            ||p.indexOf(\".mp4\")>=0||p.indexOf(\"/hls/\")>=0\n            ||/\\/(videos?|media|stream|play)\\/[A-Za-z0-9_-]{8,}\\/?$/.test(p);\n    }\n    function rpt(u){ try{VidNestBridge.report(u);}catch(e){} }\n    var _f=window.fetch;\n    window.fetch=function(i,o){\n        var u=typeof i===\"string\"?i:(i&&i.url)||\"\";\n        if(isStream(u))rpt(u);\n        return _f?_f.apply(this,arguments):new Promise(function(){});\n    };\n    var _xo=XMLHttpRequest.prototype.open;\n    XMLHttpRequest.prototype.open=function(m,u){\n        if(isStream(u))rpt(u);\n        return _xo.apply(this,arguments);\n    };\n    setInterval(function(){\n        document.querySelectorAll(\"video\").forEach(function(v){\n            if(v.src&&!v.src.startsWith(\"blob:\"))rpt(v.src);\n            v.querySelectorAll(\"source\").forEach(function(s){if(s.src)rpt(s.src);});\n        });\n    },600);\n    Object.defineProperty(window,\"Artplayer\",{\n        set:function(A){\n            var oC=A.prototype.constructor;\n            A.prototype.constructor=function(cfg){\n                if(cfg&&cfg.url)rpt(cfg.url);\n                return oC.apply(this,arguments);\n            };\n            window._Artplayer=A;\n        },get:function(){return window._Artplayer;}\n    });\n    var sels=[\"video\",\".play-btn\",\"#play\",\"[class*=play]\",\n        \"button[aria-label*=play i]\",\".art-icon-play\",\n        \".jw-icon-playback\",\".vjs-big-play-button\",\"button\"];\n    function tryPlay(){\n        var v=document.querySelector(\"video\");\n        if(v){try{v.play();}catch(e){}}\n        for(var i=0;i<sels.length;i++){\n            var el=document.querySelector(sels[i]);\n            if(el&&el.tagName!==\"VIDEO\"){el.click();break;}\n        }\n    }\n    tryPlay();\n    [500,1500,3000,5000].forEach(function(t){setTimeout(tryPlay,t);});\n})();", null);
                break;
            case 2:
                xv1.f(webView, "view");
                xv1.f(str, "url");
                if (ez3.a("videasyTag").length() > 0 && c24.w(str, ez3.a("videasyTag"), false)) {
                    webView.evaluateJavascript("(function() {\n    var selectors = [\n        '.play-button', '#play-button',\n        '[class*=\"play-btn\"]', '[class*=\"PlayButton\"]',\n        '[class*=\"play_button\"]', '[id*=\"play\"]',\n        '.jw-icon-playback', '.vjs-big-play-button',\n        'button[aria-label*=\"play\" i]', 'button[aria-label*=\"Play\" i]',\n        'button'\n    ];\n    function tryPlay() {\n        var v = document.querySelector('video');\n        if (v) { try { v.play(); } catch(e) {} }\n        for (var i = 0; i < selectors.length; i++) {\n            var el = document.querySelector(selectors[i]);\n            if (el && el.tagName !== 'VIDEO') {\n                try { el.click(); } catch(e) {}\n                break;\n            }\n        }\n    }\n    [500, 1500, 3000, 5000].forEach(function(t) {\n        setTimeout(tryPlay, t);\n    });\n})();", null);
                    break;
                }
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.a) {
            case 1:
                xv1.f(webView, "view");
                webView.evaluateJavascript("(function(){\n  if(window.__cbRescue)return; window.__cbRescue=true;\n  function isStream(u){return u&&typeof u===\"string\"&&u.indexOf(\"http\")===0&&(u.indexOf(\".m3u8\")>-1||u.indexOf(\".mp4\")>-1||u.indexOf(\"/hls/\")>-1);}\n  function rpt(u){try{VidNestBridge.report(u);}catch(e){}}\n  try{\n    var proto=HTMLMediaElement.prototype;\n    var d=Object.getOwnPropertyDescriptor(proto,\"src\");\n    Object.defineProperty(proto,\"src\",{configurable:true,\n      get:function(){return this.__cbSrc||\"\";},\n      set:function(v){this.__cbSrc=v; if(isStream(v)){rpt(v);return;} if(d&&d.set)d.set.call(this,v);}});\n    proto.play=function(){return Promise.resolve();};\n    proto.load=function(){};\n    var sa=Element.prototype.setAttribute;\n    Element.prototype.setAttribute=function(n,v){if(n===\"src\"&&isStream(v)){rpt(v);return;} return sa.apply(this,arguments);};\n  }catch(e){}\n  try{\n    var _f=window.fetch;\n    window.fetch=function(){var a=arguments;\n      return _f.apply(this,a).then(function(res){\n        try{var u=(typeof a[0]===\"string\")?a[0]:(a[0]&&a[0].url); if(isStream(u))rpt(u);\n          res.clone().text().then(function(t){var m=t.match(/https?:\\/\\/[^\\s\"']+\\.(?:m3u8|mp4)[^\\s\"']*/g); if(m)m.forEach(rpt);}).catch(function(){});\n        }catch(e){} return res;});};\n  }catch(e){}\n})();", null);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.a) {
            case 0:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                xv1.f(webResourceError, "error");
                if (webResourceRequest.isForMainFrame()) {
                    CharSequence description = webResourceError.getDescription();
                    webResourceError.getErrorCode();
                    Uri url = webResourceRequest.getUrl();
                    Objects.toString(description);
                    Objects.toString(url);
                    int i = this.c;
                    PlayerActivity playerActivity = this.b;
                    playerActivity.runOnUiThread(new w43(i, playerActivity, this.d, 5));
                }
                break;
            case 1:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                xv1.f(webResourceError, "error");
                if (webResourceRequest.isForMainFrame()) {
                    CharSequence description2 = webResourceError.getDescription();
                    webResourceError.getErrorCode();
                    Uri url2 = webResourceRequest.getUrl();
                    Objects.toString(description2);
                    Objects.toString(url2);
                    int i2 = this.c;
                    PlayerActivity playerActivity2 = this.b;
                    playerActivity2.runOnUiThread(new w43(i2, playerActivity2, this.d, 7));
                }
                break;
            default:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                xv1.f(webResourceError, "error");
                if (webResourceRequest.isForMainFrame()) {
                    CharSequence description3 = webResourceError.getDescription();
                    webResourceError.getErrorCode();
                    Uri url3 = webResourceRequest.getUrl();
                    Objects.toString(description3);
                    Objects.toString(url3);
                    int i3 = this.c;
                    PlayerActivity playerActivity3 = this.b;
                    playerActivity3.runOnUiThread(new w43(i3, playerActivity3, this.d, 9));
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.a) {
            case 0:
            case 1:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                xv1.f(webResourceResponse, "errorResponse");
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.a) {
            case 0:
                xv1.f(webView, "view");
                xv1.f(renderProcessGoneDetail, "detail");
                renderProcessGoneDetail.didCrash();
                int i = this.c;
                PlayerActivity playerActivity = this.b;
                playerActivity.runOnUiThread(new w43(i, playerActivity, this.d, 4));
                break;
            case 1:
                xv1.f(webView, "view");
                xv1.f(renderProcessGoneDetail, "detail");
                int i2 = this.c;
                PlayerActivity playerActivity2 = this.b;
                playerActivity2.runOnUiThread(new w43(i2, playerActivity2, this.d, 6));
                break;
            default:
                xv1.f(webView, "view");
                xv1.f(renderProcessGoneDetail, "detail");
                renderProcessGoneDetail.didCrash();
                int i3 = this.c;
                PlayerActivity playerActivity3 = this.b;
                playerActivity3.runOnUiThread(new w43(i3, playerActivity3, this.d, 8));
                break;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        String host;
        String host2;
        switch (this.a) {
            case 0:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                String string = webResourceRequest.getUrl().toString();
                xv1.e(string, "toString(...)");
                PlayerActivity playerActivity = this.b;
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity.t4 = SystemClock.elapsedRealtime();
                PlayerActivity.A(playerActivity, string, this.e);
                WebResourceResponse webResourceResponseG = PlayerActivity.G(playerActivity, webResourceRequest, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                if (webResourceResponseG == null) {
                    try {
                        objA = new URI(this.f).getHost();
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    Object obj = objA;
                    if (obj instanceof dm3) {
                        obj = null;
                    }
                    if (!playerActivity.H2(string, (String) obj)) {
                        return null;
                    }
                    try {
                        objA2 = CookieManager.getInstance().getCookie(string);
                    } catch (Throwable th2) {
                        objA2 = o56.a(th2);
                    }
                    Object obj2 = objA2;
                    if (obj2 instanceof dm3) {
                        obj2 = null;
                    }
                    String str = (String) obj2;
                    String strE1 = PlayerActivity.e1(string);
                    y72 y72Var = new y72();
                    y72Var.put("User-Agent", "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                    y72Var.put("Accept", "*/*");
                    try {
                        objA3 = new URI(string).getHost();
                    } catch (Throwable th3) {
                        objA3 = o56.a(th3);
                    }
                    if (objA3 instanceof dm3) {
                        objA3 = null;
                    }
                    String str2 = (String) objA3;
                    if (!k24.m(str2 != null ? str2 : "", "hakunaymatata.com", false)) {
                        y72Var.put("Referer", "https://" + ez3.a("vidlink") + "/");
                        if (str != null && !c24.J(str)) {
                            y72Var.put("Cookie", str);
                        }
                    }
                    StreamSource streamSource = new StreamSource("VidLink", string, null, strE1, y72Var.b(), null, 0, 100, null);
                    PlayerActivity playerActivity2 = this.b;
                    playerActivity2.runOnUiThread(new q03(this.c, playerActivity2, this.d, streamSource, this.e, 3));
                    webResourceResponseG = new WebResourceResponse("application/octet-stream", null, new ByteArrayInputStream(new byte[0]));
                    break;
                    break;
                }
                return webResourceResponseG;
            case 1:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                String string2 = webResourceRequest.getUrl().toString();
                xv1.e(string2, "toString(...)");
                PlayerActivity playerActivity3 = this.b;
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity3.t4 = SystemClock.elapsedRealtime();
                PlayerActivity.A(playerActivity3, string2, this.e);
                WebResourceResponse webResourceResponseG2 = PlayerActivity.G(playerActivity3, webResourceRequest, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                if (webResourceResponseG2 == null) {
                    try {
                        objA4 = new URI(this.f).getHost();
                    } catch (Throwable th4) {
                        objA4 = o56.a(th4);
                    }
                    if (objA4 instanceof dm3) {
                        objA4 = null;
                    }
                    if (!playerActivity3.H2(string2, (String) objA4)) {
                        return null;
                    }
                    PlayerActivity.b0(this.c, this.d, string2, this.e, this.b);
                    webResourceResponseG2 = new WebResourceResponse("application/octet-stream", null, new ByteArrayInputStream(new byte[0]));
                    break;
                }
                return webResourceResponseG2;
            default:
                String str3 = this.f;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                String string3 = webResourceRequest.getUrl().toString();
                xv1.e(string3, "toString(...)");
                PlayerActivity playerActivity4 = this.b;
                mi3 mi3Var3 = PlayerActivity.b9;
                playerActivity4.t4 = SystemClock.elapsedRealtime();
                PlayerActivity.A(playerActivity4, string3, this.e);
                WebResourceResponse webResourceResponseG3 = PlayerActivity.G(playerActivity4, webResourceRequest, "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                if (webResourceResponseG3 != null) {
                    return webResourceResponseG3;
                }
                if ((c24.w(string3, ".m3u8", false) || c24.w(string3, "/hls/", false) || c24.w(string3, "/playlist", false) || c24.w(string3, ".mpd", false) || c24.w(string3, ".mp4", false) || c24.w(string3, ".mkv", false) || c24.w(string3, "/stream", false)) && !playerActivity4.v2(string3) && (ez3.a("vidlink").length() == 0 || !c24.w(string3, ez3.a("vidlink"), false))) {
                    c24.m0(60, string3);
                    try {
                        host = new URI(string3).getHost();
                    } catch (Exception unused) {
                        host = "";
                    }
                    try {
                        host2 = new URI(str3).getHost();
                    } catch (Exception unused2) {
                        host2 = "";
                    }
                    xv1.c(host2);
                    if (!c24.J(host2)) {
                        host = host2;
                    }
                    String cookie = CookieManager.getInstance().getCookie(str3);
                    if (cookie == null) {
                        cookie = "";
                    }
                    String cookie2 = CookieManager.getInstance().getCookie(string3);
                    List listV = jc0.v(cookie, cookie2 != null ? cookie2 : "");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listV) {
                        if (!c24.J((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    String strA0 = ic0.a0(arrayList, "; ", null, null, null, 62);
                    String str4 = (c24.w(string3, ".mp4", false) || c24.w(string3, ".mkv", false)) ? "Mp4" : "Hls";
                    y72 y72Var2 = new y72();
                    xv1.c(host);
                    if (!c24.J(host)) {
                        y72Var2.put("Referer", "https://" + host + "/");
                        y72Var2.put("Origin", "https://".concat(host));
                    }
                    y72Var2.put("User-Agent", "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
                    if (!c24.J(strA0)) {
                        y72Var2.put("Cookie", strA0);
                    }
                    StreamSource streamSource2 = new StreamSource("Videasy", string3, null, str4, y72Var2.b(), null, 0, 100, null);
                    PlayerActivity playerActivity5 = this.b;
                    playerActivity5.runOnUiThread(new q03(this.c, playerActivity5, this.d, streamSource2, this.e, 4));
                    break;
                }
                return null;
        }
    }
}
