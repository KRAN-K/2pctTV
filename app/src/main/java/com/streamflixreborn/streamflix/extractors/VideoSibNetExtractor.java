package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.f11;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.ut2;
import defpackage.xv1;
import fi.iki.elonen.NanoHTTPD;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VideoSibNetExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
    private final String name = "VideoSibNet";
    private final String mainUrl = "https://video.sibnet.ru/";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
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
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.S = new ut2(ae3.a());
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarG, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, String str4, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 4) != 0) {
                    str3 = NanoHTTPD.MIME_HTML;
                }
                String str5 = str3;
                if ((i & 8) != 0) {
                    str4 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
                }
                return service.get(str, str2, str5, str4, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("Accept") String str3, @mk1("User-Agent") String str4, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VideoSibNetExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VideoSibNetExtractor", f = "VideoSibNet.kt", l = {23}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoSibNetExtractor.this.extract(null, this);
        }
    }

    private final String extractRelativeVideoUrl(bx0 bx0Var) {
        f11 f11VarA0 = bx0Var.a0("script");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            String strV = ((c11) obj).V();
            xv1.c(strV);
            if (c24.w(strV, "player.src", false)) {
                Matcher matcher = Pattern.compile("src:\\s*\"([^\"]+)\"").matcher(strV);
                if (matcher.find()) {
                    return matcher.group(1);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        VideoSibNetExtractor videoSibNetExtractor;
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
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            String mainUrl = getMainUrl();
            anonymousClass2.L$0 = this;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(serviceBuild, str, mainUrl, null, null, anonymousClass2, 12, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
            videoSibNetExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            videoSibNetExtractor = (VideoSibNetExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        String strExtractRelativeVideoUrl = videoSibNetExtractor.extractRelativeVideoUrl((bx0) obj);
        if (strExtractRelativeVideoUrl == null) {
            throw new Exception("Could not find video source in the webpage");
        }
        if (k24.u(strExtractRelativeVideoUrl, "/", false)) {
            strExtractRelativeVideoUrl = t00.p(c24.s0(videoSibNetExtractor.getMainUrl(), '/'), strExtractRelativeVideoUrl);
        }
        return new Video(strExtractRelativeVideoUrl, null, q82.e(new qw2("Referer", videoSibNetExtractor.getMainUrl()), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")), null, false, false, false, 122, null);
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
