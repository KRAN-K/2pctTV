package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.cd2;
import defpackage.f11;
import defpackage.jc0;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ApiVoirFilmExtractor extends Extractor {
    private final String name = "ApiVoirFilm";
    private final String mainUrl = "https://api.voirfilm.cam";
    private final List<String> aliasUrls = v66.p("https://api.voirfilm.");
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
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2VarE;
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 4) != 0) {
                    str3 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64)";
                }
                return service.get(str, str2, str3, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("User-agent") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.ApiVoirFilmExtractor$expand$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.ApiVoirFilmExtractor", f = "ApiVoirFilmExtractor.kt", l = {23}, m = "expand")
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
            return ApiVoirFilmExtractor.this.expand(null, null, null, this);
        }
    }

    public static /* synthetic */ Object expand$default(ApiVoirFilmExtractor apiVoirFilmExtractor, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = apiVoirFilmExtractor.getMainUrl();
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        return apiVoirFilmExtractor.expand(str, str2, str3, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object expand(String str, String str2, String str3, qj0<? super List<Video.Server>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        ApiVoirFilmExtractor apiVoirFilmExtractor;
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
            Service service = this.service;
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str3;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(service, str, str2, null, anonymousClass2, 4, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
            apiVoirFilmExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass2.L$1;
            apiVoirFilmExtractor = (ApiVoirFilmExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        f11 f11VarA0 = ((bx0) obj).a0("div.top ul.content > li");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            int i5 = i3 + 1;
            Video.Server server = null;
            if (i3 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var = (c11) obj2;
            String strH = c11Var.h("data-url");
            xv1.c(strH);
            if (strH.length() != 0) {
                String strD0 = c11Var.d0();
                if (strD0 == null) {
                    strD0 = cd2.l(i3, "Server");
                }
                server = new Video.Server(cd2.m(i3, apiVoirFilmExtractor.getName(), "_"), t00.p(str3, strD0), strH);
            }
            if (server != null) {
                arrayListU.add(server);
            }
            i3 = i5;
        }
        return arrayListU;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        throw new Exception("None");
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
