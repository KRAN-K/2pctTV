package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.c11;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.mk1;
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
public final class MoviesapiExtractor extends Extractor {
    private final String name = "Moviesapi";
    private final String mainUrl = "https://moviesapi.club/";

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

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MoviesapiExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MoviesapiExtractor", f = "MoviesapiExtractor.kt", l = {32, 37}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MoviesapiExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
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
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, "https://pressplay.top/", anonymousClass1);
            if (obj != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        c11 c11VarB0 = ((bx0) obj).b0("iframe");
        String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
        if (strH == null) {
            throw new Exception("Can't retrieve iframe");
        }
        VidoraExtractor vidoraExtractor = new VidoraExtractor();
        anonymousClass1.label = 2;
        Object objExtract = vidoraExtractor.extract(strH, anonymousClass1);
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
        if (type instanceof Video.Type.Movie) {
            strF = sc0.f(getMainUrl(), "/movie/", ((Video.Type.Movie) type).getId());
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            strF = "";
        }
        return new Video.Server(name, name2, strF);
    }
}
