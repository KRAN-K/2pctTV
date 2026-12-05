package com.streamflixreborn.streamflix.extractors;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.bv2;
import defpackage.c24;
import defpackage.f40;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.UpzoneExtractor$resolveRedirectWithWebView$2$result$1", f = "UpzoneExtractor.kt", l = {228}, m = "invokeSuspend")
public final class UpzoneExtractor$resolveRedirectWithWebView$2$result$1 extends v54 implements rf1 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UpzoneExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpzoneExtractor$resolveRedirectWithWebView$2$result$1(Context context, UpzoneExtractor upzoneExtractor, String str, qj0<? super UpzoneExtractor$resolveRedirectWithWebView$2$result$1> qj0Var) {
        super(2, qj0Var);
        this.$context = context;
        this.this$0 = upzoneExtractor;
        this.$url = str;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new UpzoneExtractor$resolveRedirectWithWebView$2$result$1(this.$context, this.this$0, this.$url, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
        return ((UpzoneExtractor$resolveRedirectWithWebView$2$result$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        Context context = this.$context;
        UpzoneExtractor upzoneExtractor = this.this$0;
        String str = this.$url;
        this.L$0 = context;
        this.L$1 = upzoneExtractor;
        this.L$2 = str;
        this.label = 1;
        final f40 f40Var = new f40(1, bv2.d(this));
        f40Var.u();
        final WebView webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setUserAgentString(upzoneExtractor.userAgent);
        webView.setWebViewClient(new WebViewClient() { // from class: com.streamflixreborn.streamflix.extractors.UpzoneExtractor$resolveRedirectWithWebView$2$result$1$1$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str2) {
                if (str2 == null || c24.J(str2) || !f40Var.a()) {
                    return;
                }
                f40Var.resumeWith(str2);
                webView.destroy();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                Uri url;
                String string = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
                if (string == null) {
                    string = "";
                }
                if (c24.J(string) || !f40Var.a()) {
                    return false;
                }
                f40Var.resumeWith(string);
                webView.destroy();
                return true;
            }
        });
        webView.loadUrl(str, q82.e(new qw2("Referer", upzoneExtractor.buildReferer(str)), new qw2("User-Agent", upzoneExtractor.userAgent)));
        f40Var.w(new UpzoneExtractor$resolveRedirectWithWebView$2$result$1$1$2(webView));
        Object objT = f40Var.t();
        return objT == tk0Var ? tk0Var : objT;
    }
}
