package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u7 extends WebViewClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u7(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.a) {
            case 0:
                ((ProgressBar) this.c).setVisibility(8);
                v7 v7Var = (v7) this.b;
                v7Var.getClass();
                if (v7Var.q == 0) {
                    v7Var.q = SystemClock.uptimeMillis();
                }
                break;
            default:
                xv1.f(webView, "view");
                webView.evaluateJavascript("typeof __cbRun === 'function' ? 'ok' : [typeof CryptoJS, typeof __cbCheerio, typeof __cbRun, location.href].join(' ')", new h6((ce0) this.c, 1));
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url;
        String host;
        int errorCode;
        switch (this.a) {
            case 0:
                v7 v7Var = (v7) this.b;
                PlayerActivity playerActivity = v7Var.a;
                int i = 1;
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    v7Var.d(true);
                } else {
                    List list = r6.a;
                    String str = v7Var.l;
                    boolean zA = false;
                    if (webResourceRequest != null && webResourceError != null && !webResourceRequest.isForMainFrame() && (url = webResourceRequest.getUrl()) != null && (host = url.getHost()) != null) {
                        String lowerCase = host.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        if (!lowerCase.equals(str) && !lowerCase.equals("127.0.0.1") && !lowerCase.equals("localhost") && ((str == null || !k24.m(lowerCase, ".".concat(str), false)) && ((errorCode = webResourceError.getErrorCode()) == -2 || errorCode == -6))) {
                            zA = wg0.a(playerActivity);
                        }
                    }
                    if (zA) {
                        if (!v7Var.k && !v7Var.H) {
                            v7Var.k = true;
                            playerActivity.runOnUiThread(new f7(v7Var, 1));
                        }
                        playerActivity.runOnUiThread(new g(v7Var, "blocked", i));
                    }
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.a) {
            case 0:
                ((v7) this.b).d(true);
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        String path;
        Uri url2;
        switch (this.a) {
            case 0:
                v7 v7Var = (v7) this.b;
                if (webResourceRequest != null && (url2 = webResourceRequest.getUrl()) != null) {
                    url2.getHost();
                }
                if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (path = url.getPath()) != null) {
                    c24.m0(40, path);
                }
                v7Var.getClass();
                return null;
            default:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                if (!webResourceRequest.isForMainFrame() || !xv1.a(webResourceRequest.getUrl().toString(), "https://appassets.androidplatform.net/clipbox-plugins.html")) {
                    return new WebResourceResponse(NanoHTTPD.MIME_PLAINTEXT, "utf-8", 403, "blocked", k21.R, null);
                }
                byte[] bytes = ((String) this.b).getBytes(u80.a);
                xv1.e(bytes, "getBytes(...)");
                return new WebResourceResponse(NanoHTTPD.MIME_HTML, "utf-8", new ByteArrayInputStream(bytes));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String lowerCase;
        switch (this.a) {
            case 0:
                v7 v7Var = (v7) this.b;
                boolean z = v7Var.e;
                f8 f8Var = v7Var.E;
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                boolean zHasGesture = false;
                if (!webResourceRequest.isForMainFrame()) {
                    return false;
                }
                Uri url = webResourceRequest.getUrl();
                if (o26.g(url)) {
                    if (!z) {
                        zHasGesture = webResourceRequest.hasGesture();
                    } else if (SystemClock.uptimeMillis() < v7Var.u) {
                        zHasGesture = true;
                    }
                    if (zHasGesture) {
                        xv1.c(url);
                        v7Var.i(url);
                    }
                } else {
                    boolean zHasGesture2 = webResourceRequest.hasGesture();
                    if (z) {
                        zHasGesture2 = SystemClock.uptimeMillis() < v7Var.u;
                    }
                    String scheme = url.getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (xv1.a(lowerCase, "https") || xv1.a(lowerCase, "http")) {
                        String str = f8Var.h;
                        if (!xv1.a(str, "block")) {
                            if (xv1.a(str, "inapp")) {
                                if (f8Var.b(zHasGesture2)) {
                                    if (!z || !zHasGesture2) {
                                        return false;
                                    }
                                    v7Var.i(url);
                                }
                            } else if (f8Var.b(zHasGesture2)) {
                                v7.a(v7Var, url, false);
                            }
                        }
                    } else {
                        f8Var.c(v7Var.a, url, zHasGesture2, new s7(v7Var, 1));
                    }
                }
                return true;
            default:
                xv1.f(webView, "view");
                xv1.f(webResourceRequest, "request");
                return true;
        }
    }
}
