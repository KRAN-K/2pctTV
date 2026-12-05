package com.streamflixreborn.streamflix.utils;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.streamflixreborn.streamflix.utils.WebViewResolver$setupWebView$1$4;
import defpackage.c24;
import defpackage.e40;
import defpackage.rf1;
import defpackage.tf1;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewResolver$setupWebView$1$4 extends WebViewClient {
    final /* synthetic */ tf1 $completion;
    final /* synthetic */ e40 $continuation;
    final /* synthetic */ tf1 $pageReadyScriptProvider;
    final /* synthetic */ rf1 $shouldAllowNavigation;
    final /* synthetic */ String $url;
    final /* synthetic */ String $valueScript;
    final /* synthetic */ WebViewResolver this$0;

    public WebViewResolver$setupWebView$1$4(rf1 rf1Var, WebViewResolver webViewResolver, String str, tf1 tf1Var, e40 e40Var, String str2, tf1 tf1Var2) {
        this.$shouldAllowNavigation = rf1Var;
        this.this$0 = webViewResolver;
        this.$url = str;
        this.$completion = tf1Var;
        this.$continuation = e40Var;
        this.$valueScript = str2;
        this.$pageReadyScriptProvider = tf1Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinished$lambda$0(WebViewResolver webViewResolver, WebView webView, String str, String str2, tf1 tf1Var, e40 e40Var, String str3, tf1 tf1Var2) {
        xv1.f(webViewResolver, "this$0");
        xv1.f(str2, "$url");
        xv1.f(e40Var, "$continuation");
        if (webViewResolver.webView != null) {
            if (str == null) {
                str = str2;
            }
            webViewResolver.checkChallengeStatus(webView, str, tf1Var, e40Var, str3, tf1Var2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(final WebView webView, final String str) {
        String unused = this.this$0.TAG;
        Handler handler = this.this$0.mainHandler;
        final WebViewResolver webViewResolver = this.this$0;
        final String str2 = this.$url;
        final tf1 tf1Var = this.$completion;
        final e40 e40Var = this.$continuation;
        final String str3 = this.$valueScript;
        final tf1 tf1Var2 = this.$pageReadyScriptProvider;
        handler.postDelayed(new Runnable() { // from class: y35
            @Override // java.lang.Runnable
            public final void run() {
                WebViewResolver$setupWebView$1$4.onPageFinished$lambda$0(webViewResolver, webView, str, str2, tf1Var, e40Var, str3, tf1Var2);
            }
        }, 1500L);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        String string = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
        if (string == null) {
            string = "";
        }
        boolean zIsForMainFrame = webResourceRequest != null ? webResourceRequest.isForMainFrame() : true;
        if (c24.J(string)) {
            return false;
        }
        rf1 rf1Var = this.$shouldAllowNavigation;
        boolean zBooleanValue = rf1Var != null ? ((Boolean) rf1Var.invoke(string, Boolean.valueOf(zIsForMainFrame))).booleanValue() : true;
        if (!zBooleanValue) {
            String unused = this.this$0.TAG;
        }
        return !zBooleanValue;
    }
}
