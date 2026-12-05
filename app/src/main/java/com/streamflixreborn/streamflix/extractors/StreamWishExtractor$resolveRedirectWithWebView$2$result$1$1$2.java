package com.streamflixreborn.streamflix.extractors;

import android.webkit.WebView;
import defpackage.df1;
import defpackage.pu4;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamWishExtractor$resolveRedirectWithWebView$2$result$1$1$2 extends u02 implements df1 {
    final /* synthetic */ WebView $webView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamWishExtractor$resolveRedirectWithWebView$2$result$1$1$2(WebView webView) {
        super(1);
        this.$webView = webView;
    }

    @Override // defpackage.df1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return pu4.a;
    }

    public final void invoke(Throwable th) {
        this.$webView.stopLoading();
        this.$webView.destroy();
    }
}
