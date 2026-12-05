package com.streamflixreborn.streamflix.extractors;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.StreamFlixApp;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.bv2;
import defpackage.f40;
import defpackage.jw0;
import defpackage.ke0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.r72;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.v54;
import defpackage.xv1;
import defpackage.yr0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidLinkExtractor extends Extractor {
    private final String name = "VidLink";
    private final String mainUrl = "https://vidlink.pro";

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2", f = "VidLinkExtractor.kt", l = {138}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $link;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VidLinkExtractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, VidLinkExtractor vidLinkExtractor, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$link = str;
            this.this$0 = vidLinkExtractor;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$link, this.this$0, qj0Var);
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
            final VidLinkExtractor vidLinkExtractor = this.this$0;
            this.L$0 = str;
            this.L$1 = vidLinkExtractor;
            this.label = 1;
            final f40 f40Var = new f40(1, bv2.d(this));
            f40Var.u();
            final WebView webView = new WebView(StreamFlixApp.INSTANCE.getInstance().getApplicationContext());
            webView.getSettings().setJavaScriptEnabled(true);
            final Handler handler = new Handler(Looper.getMainLooper());
            final Runnable runnable = new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$timeoutRunnable$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (f40Var.a()) {
                        f40Var.resumeWith(o56.a(new Exception("Timeout waiting for stream")));
                        webView.destroy();
                    }
                }
            };
            handler.postDelayed(runnable, 30000L);
            f40Var.w(new VidLinkExtractor$extract$2$1$1(webView));
            webView.setWebViewClient(new WebViewClient() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$2
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView2, String str2) {
                    super.onPageFinished(webView2, str2);
                    if (webView2 != null) {
                        webView2.evaluateJavascript("(function() {\n    const originalFetch = window.fetch;\n    window.fetch = async function(...args) {\n        const response = await originalFetch(...args);\n        const clone = response.clone();\n        const url = response.url;\n        \n        if (url.includes('/api/b/')) {\n            clone.json().then(data => {\n                 window.Android.onStreamFound(JSON.stringify(data));\n            }).catch(err => {});\n        }\n        return response;\n    };\n})();", null);
                    }
                }
            });
            webView.addJavascriptInterface(new Object() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$3
                @JavascriptInterface
                public final void onStreamFound(String str2) {
                    Handler handler2;
                    Runnable runnable2;
                    xv1.f(str2, "jsonData");
                    handler.removeCallbacks(runnable);
                    try {
                        if (f40Var.a()) {
                            try {
                                tw1 tw1Var = new tw1(str2);
                                if (tw1Var.a.containsKey("stream")) {
                                    tw1 tw1VarI = tw1Var.i("stream");
                                    String strW = tw1VarI.w("playlist", "");
                                    ArrayList arrayList = new ArrayList();
                                    rw1 rw1VarS = tw1VarI.s("captions");
                                    if (rw1VarS != null) {
                                        int size = rw1VarS.R.size();
                                        for (int i2 = 0; i2 < size; i2++) {
                                            tw1 tw1VarF = rw1VarS.f(i2);
                                            String strW2 = tw1VarF.w(TranslateLanguage.INDONESIAN, "");
                                            String strW3 = tw1VarF.w(TMDb3.Params.Key.LANGUAGE, "");
                                            xv1.c(strW3);
                                            xv1.c(strW2);
                                            arrayList.add(new Video.Subtitle(strW3, strW2, false, false, 12, null));
                                        }
                                    }
                                    xv1.c(strW);
                                    f40Var.resumeWith(new Video(strW, arrayList, q82.d(new qw2("Referer", vidLinkExtractor.getMainUrl())), null, false, false, false, 120, null));
                                } else {
                                    f40Var.resumeWith(o56.a(new Exception("Stream data missing in response")));
                                }
                                handler2 = new Handler(Looper.getMainLooper());
                                final WebView webView2 = webView;
                                runnable2 = new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$3$onStreamFound$1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        webView2.destroy();
                                    }
                                };
                            } catch (Exception e) {
                                f40Var.resumeWith(o56.a(e));
                                handler2 = new Handler(Looper.getMainLooper());
                                final WebView webView3 = webView;
                                runnable2 = new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$3$onStreamFound$1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        webView3.destroy();
                                    }
                                };
                            }
                            handler2.post(runnable2);
                        }
                    } catch (Throwable th) {
                        Handler handler3 = new Handler(Looper.getMainLooper());
                        final WebView webView4 = webView;
                        handler3.post(new Runnable() { // from class: com.streamflixreborn.streamflix.extractors.VidLinkExtractor$extract$2$1$3$onStreamFound$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                webView4.destroy();
                            }
                        });
                        throw th;
                    }
                }
            }, "Android");
            webView.loadUrl(str);
            Object objT = f40Var.t();
            return objT == tk0Var ? tk0Var : objT;
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        yr0 yr0Var = jw0.a;
        return l46.g(r72.a, new AnonymousClass2(str, this, null), qj0Var);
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
