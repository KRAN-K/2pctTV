package com.streamflixreborn.streamflix.extractors;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import com.streamflixreborn.streamflix.StreamFlixApp;
import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d76;
import defpackage.d96;
import defpackage.ia1;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.l46;
import defpackage.ma1;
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
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;
import defpackage.yr0;
import defpackage.z82;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class StreamWishExtractor extends Extractor {
    private final String name = "Streamwish";
    private final String mainUrl = "https://streamwish.to";
    private final List<String> aliasUrls = jc0.v("https://streamwish.com", "https://streamwish.to", "https://ajmidyad.sbs", "https://khadhnayad.sbs", "https://yadmalik.sbs", "https://hayaatieadhab.sbs", "https://kharabnahs.sbs", "https://atabkhha.sbs", "https://atabknha.sbs", "https://atabknhk.sbs", "https://atabknhs.sbs", "https://abkrzkr.sbs", "https://abkrzkz.sbs", "https://wishembed.pro", "https://mwish.pro", "https://strmwis.xyz", "https://awish.pro", "https://dwish.pro", "https://vidmoviesb.xyz", "https://embedwish.com", "https://cilootv.store", "https://uqloads.xyz", "https://tuktukcinema.store", "https://doodporn.xyz", "https://ankrzkz.sbs", "https://volvovideo.top", "https://streamwish.site", "https://wishfast.top", "https://ankrznm.sbs", "https://sfastwish.com", "https://eghjrutf.sbs", "https://eghzrutw.sbs", "https://playembed.online", "https://egsyxurh.sbs", "https://egtpgrvh.sbs", "https://flaswish.com", "https://obeywish.com", "https://cdnwish.com", "https://javsw.me", "https://cinemathek.online", "https://trgsfjll.sbs", "https://fsdcmo.sbs", "https://anime4low.sbs", "https://mohahhda.site", "https://ma2d.store", "https://dancima.shop", "https://swhoi.com", "https://gsfqzmqu.sbs", "https://jodwish.com", "https://swdyu.com", "https://strwish.com", "https://asnwish.com", "https://wishonly.site", "https://playerwish.com", "https://katomen.store", "https://streamwish.fun", "https://swishsrv.com", "https://iplayerhls.com", "https://hlsflast.com", "https://4yftwvrdz7.sbs", "https://ghbrisk.com", "https://eb8gfmjn71.sbs", "https://cybervynx.com", "https://edbrdl7pab.sbs", "https://stbhg.click", "https://dhcplay.com", "https://gradehgplus.com", "https://ultpreplayer.com", "https://hglink.to", "https://haxloppd.com", "https://streamwish.club", "https://streamwish.cc", "https://streamwish.biz", "https://swish.site", "https://wishon.site", "https://vidwish.site", "https://awish.top", "https://dwish.top", "https://mwish.top", "https://streamwish.info", "https://streamwish.net", "https://streamwish.org", "https://streamwish.live", "https://streamwish.me", "https://hanerix.com");
    private String referer = "";
    private final Context context = StreamFlixApp.INSTANCE.getInstance().getApplicationContext();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class HlswishExtractor extends StreamWishExtractor {
        private final String name = "Hlswish";
        private final String mainUrl = "https://hlswish.com/";

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PlayerwishExtractor extends StreamWishExtractor {
        private final String name = "Playerwish";
        private final String mainUrl = "https://playerwish.com/";

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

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

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                return service.get(str, str2, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("referer") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class SwiftPlayersExtractor extends StreamWishExtractor {
        private final String name = "SwiftPlayer";
        private final String mainUrl = "https://swiftplayers.com/";

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class SwishExtractor extends StreamWishExtractor {
        private final String name = "Swish";
        private final String mainUrl = "https://swishsrv.com/";

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class UqloadsXyz extends StreamWishExtractor {
        private final String name = "Uqloads";
        private final String mainUrl = "https://uqloads.xyz";

        public final Object extract(String str, String str2, qj0<? super Video> qj0Var) {
            setReferer(str2);
            return extract(str, qj0Var);
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.StreamWishExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamWishExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamWishExtractor", f = "StreamWishExtractor.kt", l = {129, 130}, m = "extract$suspendImpl")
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
            return StreamWishExtractor.extract$suspendImpl(StreamWishExtractor.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamWishExtractor$resolveRedirectWithWebView$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamWishExtractor$resolveRedirectWithWebView$2", f = "StreamWishExtractor.kt", l = {190}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $mainUrl;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Context context, String str2, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$url = str;
            this.$context = context;
            this.$mainUrl = str2;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$url, this.$context, this.$mainUrl, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                StreamWishExtractor$resolveRedirectWithWebView$2$result$1 streamWishExtractor$resolveRedirectWithWebView$2$result$1 = new StreamWishExtractor$resolveRedirectWithWebView$2$result$1(this.$context, this.$url, this.$mainUrl, null);
                this.label = 1;
                obj = d96.f(30000L, streamWishExtractor$resolveRedirectWithWebView$2$result$1, this);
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

    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0153  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static Object extract$suspendImpl(StreamWishExtractor streamWishExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        Object objResolveRedirectWithWebView;
        StreamWishExtractor streamWishExtractor2;
        String str2;
        ma1 ma1Var;
        Object next;
        String str3;
        String strQ;
        b92 b92VarA;
        String str4;
        StreamWishExtractor streamWishExtractor3 = streamWishExtractor;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = streamWishExtractor3.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = streamWishExtractor3.new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            if (streamWishExtractor3.referer.length() == 0) {
                Uri uri = Uri.parse(str);
                if (uri.getScheme() != null && uri.getHost() != null) {
                    streamWishExtractor3.referer = cd2.q(uri.getScheme(), "://", uri.getHost(), "/");
                }
            }
            serviceBuild = Service.Companion.build(streamWishExtractor3.getMainUrl());
            Context context = streamWishExtractor3.context;
            xv1.c(context);
            String mainUrl = streamWishExtractor3.getMainUrl();
            anonymousClass1.L$0 = streamWishExtractor3;
            anonymousClass1.L$1 = serviceBuild;
            anonymousClass1.label = 1;
            objResolveRedirectWithWebView = streamWishExtractor3.resolveRedirectWithWebView(context, str, mainUrl, anonymousClass1);
            if (objResolveRedirectWithWebView != tk0Var) {
            }
            return tk0Var;
        }
        if (i2 == 1) {
            Service service = (Service) anonymousClass1.L$1;
            StreamWishExtractor streamWishExtractor4 = (StreamWishExtractor) anonymousClass1.L$0;
            o56.d(obj);
            serviceBuild = service;
            streamWishExtractor3 = streamWishExtractor4;
            objResolveRedirectWithWebView = obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$1;
            streamWishExtractor2 = (StreamWishExtractor) anonymousClass1.L$0;
            o56.d(obj);
        }
        mi3 mi3Var = new mi3("<script .*>(eval.*?)</script>", ni3.DOT_MATCHES_ALL);
        String strV = ((bx0) obj).V();
        xv1.e(strV, "toString(...)");
        ma1Var = new ma1(as3.l(mi3.c(mi3Var, strV), StreamWishExtractor$extract$script$1.INSTANCE));
        do {
            if (ma1Var.hasNext()) {
                next = null;
                break;
            }
            next = ma1Var.next();
        } while (!c24.w((String) next, "m3u8", false));
        str3 = (String) next;
        if (str3 != null) {
            throw new Exception("Can't retrieve script");
        }
        strQ = (String) as3.g(as3.k(new ia1(as3.k(t00.c("(?:[\"']?hls(\\d*)[\"']?|[\"']?file[\"']?)\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']", str3), StreamWishExtractor$extract$source$1.INSTANCE), new Comparator() { // from class: com.streamflixreborn.streamflix.extractors.StreamWishExtractor$extract$suspendImpl$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b((Integer) ((qw2) t2).R, (Integer) ((qw2) t).R);
            }
        }), StreamWishExtractor$extract$source$3.INSTANCE));
        if (strQ != null) {
            throw new Exception("Can't retrieve m3u8");
        }
        if (k24.u(strQ, "/", false)) {
            Uri uri2 = Uri.parse(str2);
            strQ = cd2.q(uri2.getScheme(), "://", uri2.getHost(), strQ);
        }
        String str5 = strQ;
        mi3 mi3Var2 = new mi3("file:\\s*\"(.*?)\"(?:,label:\\s*\"(.*?)\")?,kind:\\s*\"(.*?)\"");
        b92VarA = b56.a(t00.x("tracks:\\s*\\[(.*?)]", "compile(...)", str3, "matcher(...)"), 0, str3);
        if (b92VarA != null || (str4 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            str4 = "";
        }
        return new Video(str5, as3.o(as3.k(as3.e(mi3.c(mi3Var2, str4), StreamWishExtractor$extract$subtitles$1.INSTANCE), StreamWishExtractor$extract$subtitles$2.INSTANCE)), q82.e(new qw2("Referer", streamWishExtractor2.referer), new qw2("Origin", t00.z("https://", Uri.parse(str2).getHost())), new qw2("User-Agent", NekostreamExtractor.USER_AGENT), new qw2("Accept", "*/*"), new qw2("Accept-Language", "en-US,en;q=0.5"), new qw2("Connection", "keep-alive")), null, false, false, false, 120, null);
        String str6 = (String) objResolveRedirectWithWebView;
        String str7 = streamWishExtractor3.referer;
        anonymousClass1.L$0 = streamWishExtractor3;
        anonymousClass1.L$1 = str6;
        anonymousClass1.label = 2;
        obj = serviceBuild.get(str6, str7, anonymousClass1);
        if (obj != tk0Var) {
            streamWishExtractor2 = streamWishExtractor3;
            str2 = str6;
            mi3 mi3Var3 = new mi3("<script .*>(eval.*?)</script>", ni3.DOT_MATCHES_ALL);
            String strV2 = ((bx0) obj).V();
            xv1.e(strV2, "toString(...)");
            ma1Var = new ma1(as3.l(mi3.c(mi3Var3, strV2), StreamWishExtractor$extract$script$1.INSTANCE));
            do {
                if (ma1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = ma1Var.next();
            } while (!c24.w((String) next, "m3u8", false));
            str3 = (String) next;
            if (str3 != null) {
                throw new Exception("Can't retrieve script");
            }
            strQ = (String) as3.g(as3.k(new ia1(as3.k(t00.c("(?:[\"']?hls(\\d*)[\"']?|[\"']?file[\"']?)\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']", str3), StreamWishExtractor$extract$source$1.INSTANCE), new Comparator() { // from class: com.streamflixreborn.streamflix.extractors.StreamWishExtractor$extract$suspendImpl$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b((Integer) ((qw2) t2).R, (Integer) ((qw2) t).R);
                }
            }), StreamWishExtractor$extract$source$3.INSTANCE));
            if (strQ != null) {
                throw new Exception("Can't retrieve m3u8");
            }
            if (k24.u(strQ, "/", false)) {
                Uri uri3 = Uri.parse(str2);
                strQ = cd2.q(uri3.getScheme(), "://", uri3.getHost(), strQ);
            }
            String str8 = strQ;
            mi3 mi3Var4 = new mi3("file:\\s*\"(.*?)\"(?:,label:\\s*\"(.*?)\")?,kind:\\s*\"(.*?)\"");
            b92VarA = b56.a(t00.x("tracks:\\s*\\[(.*?)]", "compile(...)", str3, "matcher(...)"), 0, str3);
            if (b92VarA != null) {
                str4 = "";
            } else {
                str4 = "";
            }
            return new Video(str8, as3.o(as3.k(as3.e(mi3.c(mi3Var4, str4), StreamWishExtractor$extract$subtitles$1.INSTANCE), StreamWishExtractor$extract$subtitles$2.INSTANCE)), q82.e(new qw2("Referer", streamWishExtractor2.referer), new qw2("Origin", t00.z("https://", Uri.parse(str2).getHost())), new qw2("User-Agent", NekostreamExtractor.USER_AGENT), new qw2("Accept", "*/*"), new qw2("Accept-Language", "en-US,en;q=0.5"), new qw2("Connection", "keep-alive")), null, false, false, false, 120, null);
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final String getReferer() {
        return this.referer;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final Object resolveRedirectWithWebView(Context context, String str, String str2, qj0<? super String> qj0Var) {
        yr0 yr0Var = jw0.a;
        return l46.g(r72.a, new AnonymousClass2(str, context, str2, null), qj0Var);
    }

    public final void setReferer(String str) {
        xv1.f(str, "<set-?>");
        this.referer = str;
    }
}
