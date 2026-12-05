package com.streamflixreborn.streamflix.extractors;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.StreamFlixApp;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d96;
import defpackage.df1;
import defpackage.f11;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.l46;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r72;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u02;
import defpackage.v54;
import defpackage.xv1;
import defpackage.yg;
import defpackage.yr0;
import defpackage.z82;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class UpzoneExtractor extends Extractor {
    private final Context context;
    private final String userAgent;
    private final String name = "Upzone";
    private final String mainUrl = "https://upzone.cc";
    private final List<String> aliasUrls = jc0.v("https://upzone.to", "https://upzone.net", "https://upzone.link");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                return (Service) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), Service.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UpzoneExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.UpzoneExtractor", f = "UpzoneExtractor.kt", l = {42, 47, 61}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpzoneExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UpzoneExtractor$extractDelegatedLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00091 extends u02 implements df1 {
        public static final C00091 INSTANCE = new C00091();

        public C00091() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            if (c24.J(str)) {
                return null;
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UpzoneExtractor$extractDelegatedLink$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        final /* synthetic */ String $pageUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str) {
            super(1);
            this.$pageUrl = str;
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            return UpzoneExtractor.this.absolutize(str, this.$pageUrl);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UpzoneExtractor$resolveRedirectWithWebView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.UpzoneExtractor$resolveRedirectWithWebView$2", f = "UpzoneExtractor.kt", l = {162}, m = "invokeSuspend")
    public static final class C00102 extends v54 implements rf1 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ UpzoneExtractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00102(String str, Context context, UpzoneExtractor upzoneExtractor, qj0<? super C00102> qj0Var) {
            super(2, qj0Var);
            this.$url = str;
            this.$context = context;
            this.this$0 = upzoneExtractor;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C00102(this.$url, this.$context, this.this$0, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
            return ((C00102) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                UpzoneExtractor$resolveRedirectWithWebView$2$result$1 upzoneExtractor$resolveRedirectWithWebView$2$result$1 = new UpzoneExtractor$resolveRedirectWithWebView$2$result$1(this.$context, this.this$0, this.$url, null);
                this.label = 1;
                obj = d96.f(30000L, upzoneExtractor$resolveRedirectWithWebView$2$result$1, this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            String str = (String) obj;
            return str == null ? this.$url : str;
        }
    }

    public UpzoneExtractor() {
        Context applicationContext = StreamFlixApp.INSTANCE.getInstance().getApplicationContext();
        xv1.e(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        this.userAgent = NekostreamExtractor.USER_AGENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String absolutize(String str, String str2) {
        if (k24.u(str, "http://", false) || k24.u(str, "https://", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        if (!k24.u(str, "/", false)) {
            return str;
        }
        URL url = new URL(str2);
        return cd2.q(url.getProtocol(), "://", url.getHost(), str);
    }

    private final String baseUrlOf(String str) {
        URL url = new URL(str);
        return cd2.q(url.getProtocol(), "://", url.getHost(), "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildReferer(String str) {
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("reff");
        if (queryParameter != null && !c24.J(queryParameter) && k24.u(queryParameter, "http", false)) {
            return queryParameter;
        }
        if (queryParameter == null || c24.J(queryParameter)) {
            return (uri.getScheme() == null || uri.getHost() == null) ? getMainUrl() : cd2.q(uri.getScheme(), "://", uri.getHost(), "/");
        }
        return cd2.p("https://", queryParameter, "/");
    }

    private final Video buildVideo(String str, String str2) {
        Uri uri = Uri.parse(str2);
        return new Video(str, null, q82.e(new qw2("Referer", cd2.q(uri.getScheme(), "://", uri.getHost(), "/")), new qw2("Origin", sc0.f(uri.getScheme(), "://", uri.getHost())), new qw2("User-Agent", this.userAgent), new qw2("Accept", "*/*")), null, false, false, false, 122, null);
    }

    private final String extractDelegatedLink(bx0 bx0Var, String str) {
        c11 c11VarB0 = bx0Var.b0("a.buttonprch[href]");
        String str2 = null;
        String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
        c11 c11VarB1 = bx0Var.b0("iframe[src]");
        String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
        c11 c11VarB2 = bx0Var.b0("source[src]");
        String strH3 = c11VarB2 != null ? c11VarB2.h("src") : null;
        f11 f11VarA0 = bx0Var.a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            String strR = ((c11) obj).R();
            Pattern patternCompile = Pattern.compile("https?://[^\"'\\\\\\s<]+");
            xv1.e(patternCompile, "compile(...)");
            xv1.c(strR);
            Matcher matcher = patternCompile.matcher(strR);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA = b56.a(matcher, 0, strR);
            String strC = b92VarA != null ? b92VarA.c() : null;
            if (strC != null) {
                str2 = strC;
                break;
            }
        }
        return (String) as3.g(as3.k(as3.l(ic0.L(yg.v(new String[]{strH, strH2, strH3, str2})), C00091.INSTANCE), new AnonymousClass2(str)));
    }

    private final String extractDirectSource(bx0 bx0Var, String str) {
        String str2;
        String strV = bx0Var.V();
        List listV = jc0.v(new mi3("[\"']file[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']"), new mi3("[\"']src[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']"), new mi3("[\"']hls\\d*[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']"), new mi3("source\\s*=\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']"), new mi3("https?://[^\"'\\\\\\s]+\\.m3u8[^\"'\\\\\\s<]*"));
        Iterator it = listV.iterator();
        while (true) {
            if (!it.hasNext()) {
                ni3 ni3Var = ni3.IGNORE_CASE;
                Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\).*?</script>)", hl0.y(32));
                xv1.e(patternCompile, "compile(...)");
                xv1.c(strV);
                Matcher matcher = patternCompile.matcher(strV);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, strV);
                String strI0 = (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) ? null : c24.i0(str2, "</script>", str2);
                if (strI0 != null && !c24.J(strI0)) {
                    String strUnpack = new JsUnpacker(strI0).unpack();
                    if (strUnpack == null) {
                        strUnpack = "";
                    }
                    Iterator it2 = listV.iterator();
                    while (it2.hasNext()) {
                        b92 b92VarB = ((mi3) it2.next()).b(strUnpack);
                        String str3 = b92VarB != null ? (String) ic0.c0(b92VarB.a()) : null;
                        if (str3 != null && !c24.J(str3)) {
                            return absolutize(str3, str);
                        }
                    }
                }
                return null;
            }
            mi3 mi3Var = (mi3) it.next();
            xv1.c(strV);
            b92 b92VarB2 = mi3Var.b(strV);
            String str4 = b92VarB2 != null ? (String) ic0.c0(b92VarB2.a()) : null;
            if (str4 != null && !c24.J(str4)) {
                return absolutize(str4, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final Object resolveRedirectWithWebView(Context context, String str, qj0<? super String> qj0Var) {
        yr0 yr0Var = jw0.a;
        return l46.g(r72.a, new C00102(str, context, this, null), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        UpzoneExtractor upzoneExtractor;
        String str2;
        bx0 bx0Var;
        String strExtractDirectSource;
        String strExtractDelegatedLink;
        Object objExtract$default;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objResolveRedirectWithWebView = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(objResolveRedirectWithWebView);
            Context context = this.context;
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str;
            anonymousClass2.label = 1;
            objResolveRedirectWithWebView = resolveRedirectWithWebView(context, str, anonymousClass2);
            if (objResolveRedirectWithWebView != tk0Var) {
                upzoneExtractor = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            str = (String) anonymousClass2.L$1;
            upzoneExtractor = (UpzoneExtractor) anonymousClass2.L$0;
            o56.d(objResolveRedirectWithWebView);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objResolveRedirectWithWebView);
                return objResolveRedirectWithWebView;
            }
            str2 = (String) anonymousClass2.L$1;
            upzoneExtractor = (UpzoneExtractor) anonymousClass2.L$0;
            o56.d(objResolveRedirectWithWebView);
        }
        bx0Var = (bx0) objResolveRedirectWithWebView;
        strExtractDirectSource = upzoneExtractor.extractDirectSource(bx0Var, str2);
        if (strExtractDirectSource != null) {
            return upzoneExtractor.buildVideo(strExtractDirectSource, str2);
        }
        strExtractDelegatedLink = upzoneExtractor.extractDelegatedLink(bx0Var, str2);
        if (strExtractDelegatedLink != null) {
            throw new Exception("Upzone source not found");
        }
        Extractor.Companion companion = Extractor.Companion;
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.label = 3;
        objExtract$default = Extractor.Companion.extract$default(companion, strExtractDelegatedLink, null, anonymousClass2, 2, null);
        if (objExtract$default != tk0Var) {
            return tk0Var;
        }
        return objExtract$default;
        String str3 = (String) objResolveRedirectWithWebView;
        if (!c24.w(str3, "upzone", false)) {
            str3 = str;
        }
        Service serviceBuild = Service.Companion.build(upzoneExtractor.baseUrlOf(str3));
        String strBuildReferer = upzoneExtractor.buildReferer(str);
        String str4 = upzoneExtractor.userAgent;
        anonymousClass2.L$0 = upzoneExtractor;
        anonymousClass2.L$1 = str3;
        anonymousClass2.label = 2;
        Object obj = serviceBuild.get(str3, strBuildReferer, str4, anonymousClass2);
        if (obj != tk0Var) {
            String str5 = str3;
            objResolveRedirectWithWebView = obj;
            str2 = str5;
            bx0Var = (bx0) objResolveRedirectWithWebView;
            strExtractDirectSource = upzoneExtractor.extractDirectSource(bx0Var, str2);
            if (strExtractDirectSource != null) {
                return upzoneExtractor.buildVideo(strExtractDirectSource, str2);
            }
            strExtractDelegatedLink = upzoneExtractor.extractDelegatedLink(bx0Var, str2);
            if (strExtractDelegatedLink != null) {
                throw new Exception("Upzone source not found");
            }
            Extractor.Companion companion2 = Extractor.Companion;
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.label = 3;
            objExtract$default = Extractor.Companion.extract$default(companion2, strExtractDelegatedLink, null, anonymousClass2, 2, null);
            if (objExtract$default != tk0Var) {
                return objExtract$default;
            }
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }
}
