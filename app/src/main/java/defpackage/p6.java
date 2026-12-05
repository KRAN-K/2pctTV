package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Base64;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.ui.AdPageActivity;
import org.clipbox.player.ui.SupportActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p6 extends WebViewClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public static final void a(q6 q6Var, xh3 xh3Var) {
        if (q6Var.g || q6Var.j) {
            return;
        }
        q6Var.e.evaluateJavascript("(function(){var s=document.querySelector('.slot');if(!s)return (/just a moment|attention required|cloudflare/i.test(document.title)||document.querySelector('#challenge-form,#cf-wrapper,.cf-browser-verification'))?'cf':'0';return String(s.querySelectorAll('iframe,img,a,ins,canvas,video').length)})()", new o6(q6Var, xh3Var, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.a) {
            case 0:
                q6 q6Var = (q6) this.b;
                q6Var.e.postDelayed(new n6(q6Var, new xh3(), 0), 300L);
                return;
            case 1:
                TextView textView = ((AdPageActivity) this.b).s0;
                if (textView == null) {
                    xv1.q("hostText");
                    throw null;
                }
                String host = str != null ? Uri.parse(str).getHost() : null;
                if (host == null) {
                    host = "";
                }
                textView.setText(host);
                return;
            case 2:
                xv1.f(webView, "view");
                SupportActivity supportActivity = (SupportActivity) this.b;
                jl2 jl2Var = supportActivity.q0;
                if (jl2Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                ((ProgressBar) jl2Var.c).setVisibility(8);
                if (!supportActivity.r0) {
                    jl2 jl2Var2 = supportActivity.q0;
                    if (jl2Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((LinearLayout) jl2Var2.b).setVisibility(8);
                }
                if (!supportActivity.u0 || supportActivity.r0) {
                    return;
                }
                jl2 jl2Var3 = supportActivity.q0;
                if (jl2Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ((WebView) jl2Var3.f).requestFocus();
                jl2 jl2Var4 = supportActivity.q0;
                if (jl2Var4 != null) {
                    ((WebView) jl2Var4.f).evaluateJavascript("(function(){var e=document.getElementById('qq');if(e){try{e.focus({preventScroll:true})}catch(x){}}})()", null);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                f40 f40Var = (f40) this.b;
                if (f40Var.a()) {
                    f40Var.resumeWith(pu4.a);
                    return;
                }
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.a) {
            case 2:
                xv1.f(webView, "view");
                jl2 jl2Var = ((SupportActivity) this.b).q0;
                if (jl2Var != null) {
                    ((ProgressBar) jl2Var.c).setVisibility(0);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                super.onPageStarted(webView, str, bitmap);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.a) {
            case 0:
                if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
                    return;
                }
                q6.b((q6) this.b);
                return;
            case 1:
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
            case 2:
                SupportActivity supportActivity = (SupportActivity) this.b;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                xv1.f(webResourceError, "error");
                if (webResourceRequest.isForMainFrame()) {
                    supportActivity.r0 = true;
                    jl2 jl2Var = supportActivity.q0;
                    if (jl2Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ((ProgressBar) jl2Var.c).setVisibility(8);
                    jl2 jl2Var2 = supportActivity.q0;
                    if (jl2Var2 != null) {
                        ((LinearLayout) jl2Var2.b).setVisibility(0);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.a) {
            case 0:
                q6.b((q6) this.b);
                return true;
            case 1:
                ((AdPageActivity) this.b).finish();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws NoSuchAlgorithmException {
        Object objA;
        wl3 wl3Var;
        switch (this.a) {
            case 2:
                SupportActivity supportActivity = (SupportActivity) this.b;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                if (!webResourceRequest.isForMainFrame() || !k24.n(webResourceRequest.getMethod(), "GET")) {
                    return null;
                }
                Uri url = webResourceRequest.getUrl();
                xv1.e(url, "getUrl(...)");
                if (!SupportActivity.w(supportActivity, url)) {
                    return null;
                }
                String string = webResourceRequest.getUrl().toString();
                xv1.e(string, "toString(...)");
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(string);
                    ck3Var.d("User-Agent", supportActivity.s0);
                    ck3Var.d("Accept", "text/html,application/xhtml+xml,*/*");
                    ck3Var.d("Accept-Language", supportActivity.t0);
                    dk3 dk3VarB = ck3Var.b();
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    tt2 tt2VarA = v04.c().a();
                    tt2VarA.a(20L, TimeUnit.SECONDS);
                    ul3 ul3VarG = new ut2(tt2VarA).b(dk3VarB).g();
                    try {
                        objA = (ul3VarG.f() && (wl3Var = ul3VarG.X) != null) ? wl3Var.q() : null;
                        ul3VarG.close();
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                String str = (String) objA;
                if (str == null || !c24.w(str, "</head>", false) || !c24.w(str, "script-src ", false) || !c24.w(str, "clipbox_lang", false)) {
                    return null;
                }
                String strP = cd2.p("try{localStorage.setItem('clipbox_lang','", supportActivity.t0, "')}catch(e){}");
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Charset charset = u80.a;
                byte[] bytes = strP.getBytes(charset);
                xv1.e(bytes, "getBytes(...)");
                byte[] bytes2 = k24.s(k24.s(str, "script-src ", "script-src 'sha256-" + Base64.encodeToString(messageDigest.digest(bytes), 2) + "' "), "</head>", "<style>#nav,#mobileMenu,.footer{display:none!important}.hero{padding-top:56px!important}main{padding-bottom:40px!important}html{scroll-padding-top:16px!important}</style><script>" + strP + "</script></head>").getBytes(charset);
                xv1.e(bytes2, "getBytes(...)");
                return new WebResourceResponse(NanoHTTPD.MIME_HTML, "utf-8", new ByteArrayInputStream(bytes2));
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        int i;
        int i2 = this.a;
        String lowerCase = null;
        boolean z = false;
        Object obj = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                q6 q6Var = (q6) obj;
                zc zcVar = q6Var.a;
                boolean z2 = q6Var.b;
                f8 f8Var = q6Var.i;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                if (!webResourceRequest.isForMainFrame()) {
                    return false;
                }
                Uri url = webResourceRequest.getUrl();
                if (!o26.g(url)) {
                    if (webResourceRequest.hasGesture() || (z2 && SystemClock.uptimeMillis() < q6Var.k)) {
                        z = true;
                    }
                    String scheme = url.getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                    }
                    if (xv1.a(lowerCase, "https") || xv1.a(lowerCase, "http")) {
                        i = 1;
                        if (!xv1.a(f8Var.h, "block") && f8Var.b(z)) {
                            q6.a(q6Var, url);
                        }
                    } else {
                        i = 1;
                        f8Var.c(zcVar, url, z, new l6(q6Var, i));
                    }
                } else {
                    if (webResourceRequest.hasGesture() || (z2 && SystemClock.uptimeMillis() < q6Var.k)) {
                        q6Var.k = 0L;
                        q6Var.l = true;
                        o26.j(zcVar);
                        return true;
                    }
                    i = 1;
                }
                return i;
            case 1:
                AdPageActivity adPageActivity = (AdPageActivity) obj;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                if (!o26.g(webResourceRequest.getUrl())) {
                    String scheme2 = webResourceRequest.getUrl().getScheme();
                    if (scheme2 != null) {
                        lowerCase = scheme2.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                    }
                    if (xv1.a(lowerCase, "https") || xv1.a(lowerCase, "http")) {
                        int i4 = AdPageActivity.D0;
                        if (!xv1.a(adPageActivity.w().h, "block") || !webResourceRequest.hasGesture()) {
                            return false;
                        }
                    } else {
                        int i5 = AdPageActivity.D0;
                        f8 f8VarW = adPageActivity.w();
                        Uri url2 = webResourceRequest.getUrl();
                        xv1.e(url2, "getUrl(...)");
                        f8VarW.c(adPageActivity, url2, webResourceRequest.hasGesture(), new b7(adPageActivity, i3));
                    }
                } else if (o26.j(adPageActivity)) {
                    adPageActivity.finish();
                }
                return true;
            case 2:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                Uri url3 = webResourceRequest.getUrl();
                SupportActivity supportActivity = (SupportActivity) obj;
                xv1.c(url3);
                if (SupportActivity.w(supportActivity, url3)) {
                    return false;
                }
                supportActivity.y(url3);
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
