package com.streamflixreborn.streamflix.utils;

import defpackage.bv2;
import defpackage.f40;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tf1;
import defpackage.tk0;
import defpackage.v54;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.utils.WebViewResolver$getResult$2$result$1", f = "WebViewResolver.kt", l = {530}, m = "invokeSuspend")
public final class WebViewResolver$getResult$2$result$1 extends v54 implements rf1 {
    final /* synthetic */ tf1 $completion;
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ tf1 $pageReadyScriptProvider;
    final /* synthetic */ rf1 $shouldAllowNavigation;
    final /* synthetic */ boolean $showImmediately;
    final /* synthetic */ String $url;
    final /* synthetic */ String $valueScript;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    final /* synthetic */ WebViewResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewResolver$getResult$2$result$1(WebViewResolver webViewResolver, String str, Map<String, String> map, tf1 tf1Var, rf1 rf1Var, String str2, tf1 tf1Var2, boolean z, qj0<? super WebViewResolver$getResult$2$result$1> qj0Var) {
        super(2, qj0Var);
        this.this$0 = webViewResolver;
        this.$url = str;
        this.$headers = map;
        this.$completion = tf1Var;
        this.$shouldAllowNavigation = rf1Var;
        this.$valueScript = str2;
        this.$pageReadyScriptProvider = tf1Var2;
        this.$showImmediately = z;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new WebViewResolver$getResult$2$result$1(this.this$0, this.$url, this.$headers, this.$completion, this.$shouldAllowNavigation, this.$valueScript, this.$pageReadyScriptProvider, this.$showImmediately, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super WebViewResolver.Result> qj0Var) {
        return ((WebViewResolver$getResult$2$result$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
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
        final WebViewResolver webViewResolver = this.this$0;
        final String str = this.$url;
        final Map<String, String> map = this.$headers;
        final tf1 tf1Var = this.$completion;
        final rf1 rf1Var = this.$shouldAllowNavigation;
        final String str2 = this.$valueScript;
        final tf1 tf1Var2 = this.$pageReadyScriptProvider;
        final boolean z = this.$showImmediately;
        this.L$0 = webViewResolver;
        this.L$1 = str;
        this.L$2 = map;
        this.L$3 = tf1Var;
        this.L$4 = rf1Var;
        this.L$5 = str2;
        this.L$6 = tf1Var2;
        this.Z$0 = z;
        this.label = 1;
        final f40 f40Var = new f40(1, bv2.d(this));
        f40Var.u();
        webViewResolver.mainHandler.post(new Runnable() { // from class: com.streamflixreborn.streamflix.utils.WebViewResolver$getResult$2$result$1$1$1
            @Override // java.lang.Runnable
            public final void run() {
                webViewResolver.setupWebView(str, map, tf1Var, rf1Var, str2, tf1Var2, z, f40Var);
            }
        });
        f40Var.w(new WebViewResolver$getResult$2$result$1$1$2(webViewResolver));
        Object objT = f40Var.t();
        return objT == tk0Var ? tk0Var : objT;
    }
}
