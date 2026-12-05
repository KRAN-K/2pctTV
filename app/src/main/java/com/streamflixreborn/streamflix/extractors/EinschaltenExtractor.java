package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.wl3;
import defpackage.xv1;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class EinschaltenExtractor extends Extractor {
    private final String name = "Einschalten";
    private final String mainUrl = "https://einschalten.in";
    private final Service service = Service.Companion.build(getMainUrl());

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                r74 r74Var = new r74(21);
                r74Var.w(str);
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.S = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                return (Service) t00.i(r74Var, Service.class, "create(...)");
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36", "Content-Type: application/json"})
        @mg1
        Object getWatch(@qv4 String str, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.EinschaltenExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.EinschaltenExtractor", f = "EinschaltenExtractor.kt", l = {63, 72}, m = "extract")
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
            return EinschaltenExtractor.this.extract(null, this);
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
        Object watch = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(watch);
            if (str.length() == 0) {
                throw new Exception("Invalid link");
            }
            Service service = this.service;
            anonymousClass1.label = 1;
            watch = service.getWatch(str, anonymousClass1);
            if (watch != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(watch);
            return watch;
        }
        o56.d(watch);
        String strW = new tw1(((wl3) watch).q()).w("streamUrl", "");
        xv1.e(strW, "optString(...)");
        String string = c24.p0(strW).toString();
        if (c24.J(string)) {
            throw new Exception("No stream found");
        }
        DoodLaExtractor doodLaExtractor = new DoodLaExtractor();
        anonymousClass1.label = 2;
        Object objExtract = doodLaExtractor.extract(string, anonymousClass1);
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
        String strQ;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Movie) {
            strQ = cd2.q(getMainUrl(), "/api/movies/", ((Video.Type.Movie) type).getId(), "/watch");
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            strQ = "";
        }
        return new Video.Server(name, name2, strQ);
    }
}
