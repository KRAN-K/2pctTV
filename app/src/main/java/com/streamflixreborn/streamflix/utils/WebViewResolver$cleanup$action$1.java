package com.streamflixreborn.streamflix.utils;

import android.app.AlertDialog;
import android.webkit.WebView;
import defpackage.bf1;
import defpackage.k21;
import defpackage.pu4;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewResolver$cleanup$action$1 extends u02 implements bf1 {
    final /* synthetic */ WebViewResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewResolver$cleanup$action$1(WebViewResolver webViewResolver) {
        super(0);
        this.this$0 = webViewResolver;
    }

    @Override // defpackage.bf1
    public /* bridge */ /* synthetic */ Object invoke() {
        m3invoke();
        return pu4.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m3invoke() {
        try {
            this.this$0.deferredLoadUrl = null;
            this.this$0.deferredLoadHeaders = k21.R;
            AlertDialog alertDialog = this.this$0.dialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            this.this$0.dialog = null;
            WebView webView = this.this$0.webView;
            if (webView != null) {
                webView.stopLoading();
            }
            WebView webView2 = this.this$0.webView;
            if (webView2 != null) {
                webView2.destroy();
            }
            this.this$0.webView = null;
            this.this$0.virtualCursor = null;
            String unused = this.this$0.TAG;
        } catch (Exception unused2) {
        }
    }
}
