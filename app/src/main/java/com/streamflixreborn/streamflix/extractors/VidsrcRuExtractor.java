package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.streamflixreborn.streamflix.StreamFlixApp;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.bv2;
import defpackage.c24;
import defpackage.e40;
import defpackage.f40;
import defpackage.j21;
import defpackage.jw0;
import defpackage.k24;
import defpackage.ke0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.r72;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;
import defpackage.yr0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidsrcRuExtractor extends Extractor {
    private final String name = "Vidsrc.Ru";
    private final String mainUrl = "https://vidsrc.ru";

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidsrcRuExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidsrcRuExtractor$extract$2", f = "VidsrcRuExtractor.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $link;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$link = str;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$link, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Video> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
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
            String str = this.$link;
            this.L$0 = str;
            this.label = 1;
            final f40 f40Var = new f40(1, bv2.d(this));
            f40Var.u();
            final WebView webView = new WebView(StreamFlixApp.INSTANCE.getInstance().getApplicationContext());
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            final Handler handler = new Handler(Looper.getMainLooper());
            final Runnable runnable = new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidsrcRuExtractor$extract$2$1$timeoutRunnable$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (f40Var.a()) {
                        f40Var.resumeWith(o56.a(new Exception("Timeout waiting for VidsrcRu stream")));
                        webView.destroy();
                    }
                }
            };
            handler.postDelayed(runnable, 30000L);
            webView.setWebViewClient(new WebViewClient() { // from class: com.streamflixreborn.streamflix.extractors.VidsrcRuExtractor$extract$2$1$2
                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView2, WebResourceRequest webResourceRequest) {
                    String string;
                    Uri url;
                    if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
                        string = "";
                    }
                    String str2 = string;
                    if (c24.w(str2, "/file2/", false) && k24.m(str2, ".m3u8", false)) {
                        handler.removeCallbacks(runnable);
                        if (f40Var.a()) {
                            final Video video = new Video(str2, j21.R, null, "application/x-mpegURL", false, false, false, 116, null);
                            Handler handler2 = new Handler(Looper.getMainLooper());
                            final e40 e40Var = f40Var;
                            final WebView webView3 = webView;
                            handler2.post(new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidsrcRuExtractor$extract$2$1$2$shouldInterceptRequest$1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    e40Var.resumeWith(video);
                                    webView3.destroy();
                                }
                            });
                        }
                    }
                    return super.shouldInterceptRequest(webView2, webResourceRequest);
                }
            });
            webView.loadUrl(str);
            f40Var.w(new VidsrcRuExtractor$extract$2$1$3(webView));
            Object objT = f40Var.t();
            return objT == tk0Var ? tk0Var : objT;
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        yr0 yr0Var = jw0.a;
        return l46.g(r72.a, new AnonymousClass2(str, null), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final Video.Server server(Video.Type type) {
        String strF;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Movie) {
            strF = sc0.f(getMainUrl(), "/movie/", ((Video.Type.Movie) type).getId());
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/tv/" + episode.getTvShow().getId() + "/" + episode.getSeason().getNumber() + "/" + episode.getNumber();
        }
        return new Video.Server(name, name2, strF);
    }
}
