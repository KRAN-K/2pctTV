package com.streamflixreborn.streamflix.utils;

import defpackage.df1;
import defpackage.pu4;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewResolver$getResult$2$result$1$1$2 extends u02 implements df1 {
    final /* synthetic */ WebViewResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewResolver$getResult$2$result$1$1$2(WebViewResolver webViewResolver) {
        super(1);
        this.this$0 = webViewResolver;
    }

    @Override // defpackage.df1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return pu4.a;
    }

    public final void invoke(Throwable th) {
        this.this$0.cleanup();
    }
}
