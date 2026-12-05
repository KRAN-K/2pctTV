package defpackage;

import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x43 extends WebViewClient {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ th3 c;
    public final /* synthetic */ StreamSource d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Set g;
    public final /* synthetic */ String h;
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ AtomicBoolean j;
    public final /* synthetic */ AtomicInteger k;
    public final /* synthetic */ Set l;

    public x43(PlayerActivity playerActivity, int i, th3 th3Var, StreamSource streamSource, String str, String str2, Set set, String str3, AtomicReference atomicReference, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, Set set2) {
        this.a = playerActivity;
        this.b = i;
        this.c = th3Var;
        this.d = streamSource;
        this.e = str;
        this.f = str2;
        this.g = set;
        this.h = str3;
        this.i = atomicReference;
        this.j = atomicBoolean;
        this.k = atomicInteger;
        this.l = set2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        xv1.f(webView, "view");
        xv1.f(str, "url");
        webView.evaluateJavascript("(function(){\n    if(window.__vnPatch)return; window.__vnPatch=true;\n    function isStream(u){\n        if(!u||typeof u!==\"string\"||!u.startsWith(\"http\"))return false;\n        var p=u.split(\"?\")[0].toLowerCase();\n        if(/\\.(m4s|ts)$/.test(p))return false;\n        return p.indexOf(\".m3u8\")>=0||p.indexOf(\".mpd\")>=0\n            ||p.indexOf(\".mp4\")>=0||p.indexOf(\"/hls/\")>=0\n            ||/\\/(videos?|media|stream|play)\\/[A-Za-z0-9_-]{8,}\\/?$/.test(p);\n    }\n    function rpt(u){ try{VidNestBridge.report(u);}catch(e){} }\n    var _f=window.fetch;\n    window.fetch=function(i,o){\n        var u=typeof i===\"string\"?i:(i&&i.url)||\"\";\n        if(isStream(u))rpt(u);\n        return _f?_f.apply(this,arguments):new Promise(function(){});\n    };\n    var _xo=XMLHttpRequest.prototype.open;\n    XMLHttpRequest.prototype.open=function(m,u){\n        if(isStream(u))rpt(u);\n        return _xo.apply(this,arguments);\n    };\n    setInterval(function(){\n        document.querySelectorAll(\"video\").forEach(function(v){\n            if(v.src&&!v.src.startsWith(\"blob:\"))rpt(v.src);\n            v.querySelectorAll(\"source\").forEach(function(s){if(s.src)rpt(s.src);});\n        });\n    },600);\n    Object.defineProperty(window,\"Artplayer\",{\n        set:function(A){\n            var oC=A.prototype.constructor;\n            A.prototype.constructor=function(cfg){\n                if(cfg&&cfg.url)rpt(cfg.url);\n                return oC.apply(this,arguments);\n            };\n            window._Artplayer=A;\n        },get:function(){return window._Artplayer;}\n    });\n    function tryPlay(){\n        var v=document.querySelector(\"video\");\n        if(v){try{v.play();}catch(e){}}\n    }\n    tryPlay();\n    [500,1500,3000,5000,8000].forEach(function(t){setTimeout(tryPlay,t);});\n})();", null);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        xv1.f(webView, "view");
        xv1.f(webResourceRequest, "request");
        xv1.f(webResourceError, "error");
        if (webResourceRequest.isForMainFrame()) {
            int i = this.b;
            PlayerActivity playerActivity = this.a;
            playerActivity.runOnUiThread(new w43(i, playerActivity, this.c, 1));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        xv1.f(webView, "view");
        xv1.f(renderProcessGoneDetail, "detail");
        int i = this.b;
        PlayerActivity playerActivity = this.a;
        playerActivity.runOnUiThread(new w43(i, playerActivity, this.c, 0));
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
            PlayerActivity.Z(this.c, this.l, this.a, this.b, this.k, this.h, this.e, this.g, this.f, this.d, this.i, this.j, webResourceRequest);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        th3 th3Var = this.c;
        Set set = this.g;
        int i = this.b;
        PlayerActivity playerActivity2 = this.a;
        PlayerActivity.q4(i, th3Var, this.f, this.h, this.e, string, null, set, this.j, this.k, this.i, this.d, playerActivity2, (8192 & 4096) == 0);
        return new WebResourceResponse("application/octet-stream", null, new ByteArrayInputStream(new byte[0]));
    }
}
