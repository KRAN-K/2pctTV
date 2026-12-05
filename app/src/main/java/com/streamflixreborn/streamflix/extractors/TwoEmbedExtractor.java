package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class TwoEmbedExtractor extends Extractor {
    private final String name = "2Embed";
    private final String mainUrl = "https://www.2embed.cc";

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
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.TwoEmbedExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.TwoEmbedExtractor", f = "TwoEmbedExtractor.kt", l = {31, 42}, m = "extract")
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
            return TwoEmbedExtractor.this.extract(null, this);
        }
    }

    private final String getBaseUrl(String str) {
        int iH = c24.H(str, "/", c24.H(str, "://", 0, false, 6) + 3, false, 4);
        if (iH == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iH);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        TwoEmbedExtractor twoEmbedExtractor;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj != tk0Var) {
                twoEmbedExtractor = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        twoEmbedExtractor = (TwoEmbedExtractor) anonymousClass1.L$0;
        o56.d(obj);
        c11 c11VarB0 = ((bx0) obj).b0("iframe");
        String strH = c11VarB0 != null ? c11VarB0.h("data-src") : null;
        if (strH == null) {
            throw new Exception("Can't retrieve iframe src");
        }
        String baseUrl = twoEmbedExtractor.getBaseUrl(strH);
        String strF0 = c24.f0(strH, "id=", strH);
        String strConcat = "https://uqloads.xyz/e/".concat(c24.i0(strF0, "&", strF0));
        StreamWishExtractor.UqloadsXyz uqloadsXyz = new StreamWishExtractor.UqloadsXyz();
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objExtract = uqloadsXyz.extract(strConcat, baseUrl, anonymousClass1);
        return objExtract == tk0Var ? tk0Var : objExtract;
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
        if (type instanceof Video.Type.Episode) {
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/embedtv/" + episode.getTvShow().getId() + "&s=" + episode.getSeason().getNumber() + "&e=" + episode.getNumber();
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strF = sc0.f(getMainUrl(), "/embed/", ((Video.Type.Movie) type).getId());
        }
        return new Video.Server(name, name2, strF);
    }
}
