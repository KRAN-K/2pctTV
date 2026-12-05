package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d8 extends WebViewClient {
    public final /* synthetic */ th3 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ u02 c;

    /* JADX WARN: Multi-variable type inference failed */
    public d8(th3 th3Var, WebView webView, df1 df1Var) {
        this.a = th3Var;
        this.b = webView;
        this.c = (u02) df1Var;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [df1, u02] */
    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (str == null || str.equals("about:blank")) {
            return;
        }
        d26.c(this.a, this.b, this.c, Uri.parse(str));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [df1, u02] */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        xv1.f(webView, "view");
        xv1.f(webResourceRequest, "request");
        d26.c(this.a, this.b, this.c, webResourceRequest.getUrl());
        return true;
    }
}
