package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.dj1;
import defpackage.ew2;
import defpackage.f11;
import defpackage.go2;
import defpackage.i91;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.yg;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WiflixProvider implements Provider, ProviderPortalUrl, ProviderConfigUrl {
    public static final WiflixProvider INSTANCE;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static final String defaultPortalUrl;
    private static boolean hasMore;
    private static final go2 initializationMutex;
    private static final String language;
    private static final String name;
    private static final String portalUrl;
    private static Service service;
    private static boolean serviceInitialized;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.WiflixProvider$Service$Companion$special$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("Cookie", "h_check=25");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                client = new ut2(tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.p(dj1.a());
                r74VarG.D(client);
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }

            public final Service buildAddressFetcher() {
                r74 r74Var = new r74(21);
                r74Var.w(WiflixProvider.INSTANCE.getPortalUrl());
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.D(client);
                Object objB = r74Var.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object search$default(Service service, String str, String str2, String str3, int i, int i2, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i3 & 2) != 0) {
                    str2 = "search";
                }
                if ((i3 & 4) != 0) {
                    str3 = "search";
                }
                if ((i3 & 8) != 0) {
                    i = 0;
                }
                if ((i3 & 16) != 0) {
                    i2 = 1;
                }
                return service.search(str, str2, str3, i, i2, qj0Var);
            }
        }

        @mg1("film-en-streaming/{genre}/page/{page}")
        Object getGenre(@tx2("genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("film-en-streaming/{id}")
        Object getMovie(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("film-en-streaming/page/{page}")
        Object getMovies(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("xfsearch/acteurs/{id}/page/{page}")
        Object getPeople(@tx2(TranslateLanguage.INDONESIAN) String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("serie-en-streaming/{id}")
        Object getTvShow(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("serie-en-streaming/page/{page}")
        Object getTvShows(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @ew2("index.php?do=search")
        @kc1
        Object search(@i91("story") String str, @i91("do") String str2, @i91("subaction") String str3, @i91("search_start") int i, @i91("full_search") int i2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {472, 475}, m = "getEpisodesBySeason")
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
            return WiflixProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {489, 490}, m = "getGenre")
    public static final class C04521 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04521(qj0<? super C04521> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {72, 73}, m = "getHome")
    public static final class C04531 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04531(qj0<? super C04531> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {262, 263}, m = "getMovie")
    public static final class C04541 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04541(qj0<? super C04541> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {221, 222}, m = "getMovies")
    public static final class C04551 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C04551(qj0<? super C04551> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {514, 516}, m = "getPeople")
    public static final class C04561 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04561(qj0<? super C04561> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {566, 571, 574, 590, 593}, m = "getServers")
    public static final class C04571 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04571(qj0<? super C04571> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {367, 368}, m = "getTvShow")
    public static final class C04581 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04581(qj0<? super C04581> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {241, 242}, m = "getTvShows")
    public static final class C04591 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C04591(qj0<? super C04591> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {613}, m = "getVideo")
    public static final class C04601 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04601(qj0<? super C04601> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$initializeService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {756, 671}, m = "initializeService")
    public static final class C04611 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04611(qj0<? super C04611> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.initializeService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {756, 629}, m = "onChangeUrl")
    public static final class C04621 extends sj0 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C04621(qj0<? super C04621> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.WiflixProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.WiflixProvider", f = "WiflixProvider.kt", l = {141, 148, 166}, m = "search")
    public static final class C04631 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04631(qj0<? super C04631> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WiflixProvider.this.search(null, 0, this);
        }
    }

    static {
        WiflixProvider wiflixProvider = new WiflixProvider();
        INSTANCE = wiflixProvider;
        name = "Wiflix";
        defaultPortalUrl = "https://ww1.wiflix-adresses.fun/";
        portalUrl = wiflixProvider.getDefaultPortalUrl();
        defaultBaseUrl = "https://flemmix.men/";
        baseUrl = wiflixProvider.getDefaultBaseUrl();
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        initializationMutex = new jo2();
        hasMore = true;
    }

    private WiflixProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initializeService(qj0<? super pu4> qj0Var) throws Throwable {
        C04611 c04611;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C04611) {
            c04611 = (C04611) qj0Var;
            int i = c04611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04611.label = i - Integer.MIN_VALUE;
            } else {
                c04611 = new C04611(qj0Var);
            }
        } else {
            c04611 = new C04611(qj0Var);
        }
        Object obj = c04611.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04611.label;
        pu4 pu4Var = pu4.a;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = initializationMutex;
                c04611.L$0 = go2Var3;
                c04611.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c04611);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c04611.L$0;
                try {
                    o56.d(obj);
                    go2Var2 = go2Var2;
                    ((jo2) go2Var2).e(null);
                    return pu4Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var4 = (go2) c04611.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            if (serviceInitialized) {
                ((jo2) go2Var).e(null);
                return pu4Var;
            }
            WiflixProvider wiflixProvider = INSTANCE;
            c04611.L$0 = go2Var;
            c04611.label = 2;
            Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(wiflixProvider, false, c04611, 1, null);
            if (objOnChangeUrl$default != tk0Var) {
                go2Var2 = go2Var;
                obj = objOnChangeUrl$default;
                ((jo2) go2Var2).e(null);
                return pu4Var;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_URL);
        return providerCache.length() == 0 ? baseUrl : providerCache;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public go2 getChangeUrlMutex() {
        return changeUrlMutex;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public String getDefaultBaseUrl() {
        return defaultBaseUrl;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderPortalUrl
    public String getDefaultPortalUrl() {
        return defaultPortalUrl;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
        String str4;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        Integer numK;
        int iIntValue;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        Object obj2 = tk0.R;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            o56.d(obj);
            str2 = str;
            anonymousClass1.L$0 = str2;
            anonymousClass1.label = 1;
            if (initializeService(anonymousClass1) != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            String str5 = (String) anonymousClass1.L$0;
            o56.d(obj);
            str2 = str5;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass1.L$1;
            str4 = (String) anonymousClass1.L$0;
            o56.d(obj);
        }
        f11VarA0 = ((bx0) obj).a0("div." + str3 + " ul.eplist li");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i = 0;
        while (i < size) {
            Object obj3 = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj3;
            String strF = sc0.f(str4, "/", c11Var.h("rel"));
            String strD0 = c11Var.d0();
            xv1.e(strD0, "text(...)");
            numK = j24.k(c24.f0(strD0, "Episode ", strD0));
            if (numK != null) {
                iIntValue = numK.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new Episode(strF, iIntValue, c11Var.d0(), null, null, null, null, null, 248, null));
        }
        return arrayList;
        List listA0 = c24.a0(str2, new String[]{"/"}, 0, 6);
        String str6 = (String) listA0.get(0);
        String str7 = (String) listA0.get(1);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        anonymousClass1.L$0 = str6;
        anonymousClass1.L$1 = str7;
        anonymousClass1.label = 2;
        Object tvShow = service2.getTvShow(str6, anonymousClass1);
        if (tvShow != obj2) {
            str3 = str7;
            obj = tvShow;
            str4 = str6;
            f11VarA0 = ((bx0) obj).a0("div." + str3 + " ul.eplist li");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj4 = f11VarA0.get(i);
                i++;
                c11 c11Var2 = (c11) obj4;
                String strF2 = sc0.f(str4, "/", c11Var2.h("rel"));
                String strD1 = c11Var2.d0();
                xv1.e(strD1, "text(...)");
                numK = j24.k(c24.f0(strD1, "Episode ", strD1));
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                arrayList.add(new Episode(strF2, iIntValue, c11Var2.d0(), null, null, null, null, null, 248, null));
            }
            return arrayList;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04521 c04521;
        String str2;
        int i2;
        String str3;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i3;
        c11 c11VarB0;
        String strH0;
        c11 c11VarB1;
        String strD0;
        String str4;
        c11 c11VarB2;
        String strP;
        String strH;
        String strH2;
        if (qj0Var instanceof C04521) {
            c04521 = (C04521) qj0Var;
            int i4 = c04521.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c04521.label = i4 - Integer.MIN_VALUE;
            } else {
                c04521 = new C04521(qj0Var);
            }
        } else {
            c04521 = new C04521(qj0Var);
        }
        Object obj = c04521.result;
        Object obj2 = tk0.R;
        int i5 = c04521.label;
        if (i5 == 0) {
            o56.d(obj);
            str2 = str;
            c04521.L$0 = str2;
            i2 = i;
            c04521.I$0 = i2;
            c04521.label = 1;
            if (initializeService(c04521) != obj2) {
            }
            return obj2;
        }
        if (i5 == 1) {
            i2 = c04521.I$0;
            String str5 = (String) c04521.L$0;
            o56.d(obj);
            str2 = str5;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c04521.L$0;
            o56.d(obj);
        }
        f11VarA0 = ((bx0) obj).a0("div.mov");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i3 = 0;
        while (i3 < size) {
            Object obj3 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj3;
            c11VarB0 = c11Var.b0("a.mov-t");
            if (c11VarB0 != null || (strH2 = c11VarB0.h("href")) == null) {
                strH0 = "";
            } else {
                strH0 = c24.h0(strH2, "/");
            }
            c11VarB1 = c11Var.b0("a.mov-t");
            if (c11VarB1 != null) {
                strD0 = c11VarB1.d0();
            } else {
                strD0 = null;
            }
            if (strD0 == null) {
                str4 = "";
            } else {
                str4 = strD0;
            }
            c11VarB2 = c11Var.b0("img");
            if (c11VarB2 != null || (strH = c11VarB2.h("src")) == null) {
                strP = null;
            } else {
                strP = t00.p(INSTANCE.getBaseUrl(), strH);
            }
            arrayList.add(new Movie(strH0, str4, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130812, null));
        }
        return new Genre(str3, "", arrayList);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c04521.L$0 = str2;
        c04521.label = 2;
        Object genre = service2.getGenre(str2, i2, c04521);
        if (genre != obj2) {
            str3 = str2;
            obj = genre;
            f11VarA0 = ((bx0) obj).a0("div.mov");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i3 = 0;
            while (i3 < size) {
                Object obj4 = f11VarA0.get(i3);
                i3++;
                c11 c11Var2 = (c11) obj4;
                c11VarB0 = c11Var2.b0("a.mov-t");
                if (c11VarB0 != null) {
                    strH0 = "";
                } else {
                    strH0 = "";
                }
                c11VarB1 = c11Var2.b0("a.mov-t");
                if (c11VarB1 != null) {
                    strD0 = c11VarB1.d0();
                } else {
                    strD0 = null;
                }
                if (strD0 == null) {
                    str4 = "";
                } else {
                    str4 = strD0;
                }
                c11VarB2 = c11Var2.b0("img");
                if (c11VarB2 != null) {
                    strP = null;
                } else {
                    strP = null;
                }
                arrayList.add(new Movie(strH0, str4, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130812, null));
            }
            return new Genre(str3, "", arrayList);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r1 == r3) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [j21] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r44v0, types: [com.streamflixreborn.streamflix.providers.WiflixProvider] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getHome(defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Category>> r45) {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.WiflixProvider.getHome(qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_LOGO);
        return providerCache.length() == 0 ? "" : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x0218  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:163:0x0356  */
    /* JADX WARN: Code duplicated, block: B:166:0x0366  */
    /* JADX WARN: Code duplicated, block: B:173:0x038c  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b8 A[LOOP:8: B:181:0x03b6->B:182:0x03b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0406  */
    /* JADX WARN: Code duplicated, block: B:188:0x0416  */
    /* JADX WARN: Code duplicated, block: B:189:0x041b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0430  */
    /* JADX WARN: Code duplicated, block: B:197:0x043a  */
    /* JADX WARN: Code duplicated, block: B:198:0x043f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0443  */
    /* JADX WARN: Code duplicated, block: B:201:0x0446  */
    /* JADX WARN: Code duplicated, block: B:207:0x0463  */
    /* JADX WARN: Code duplicated, block: B:210:0x046b  */
    /* JADX WARN: Code duplicated, block: B:211:0x0470  */
    /* JADX WARN: Code duplicated, block: B:213:0x0474  */
    /* JADX WARN: Code duplicated, block: B:226:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:234:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x04ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0123  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x017d  */
    /* JADX WARN: Code duplicated, block: B:91:0x018d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r50v0, types: [com.streamflixreborn.streamflix.providers.WiflixProvider] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Throwable {
        C04541 c04541;
        String str2;
        String str3;
        c11 c11VarB0;
        String strD0;
        String str4;
        String str5;
        c11 c11VarB1;
        String string;
        f11 f11VarA0;
        int size;
        int i;
        Throwable th;
        Object obj;
        c11 c11Var;
        Object string2;
        f11 f11VarA1;
        int size2;
        int i2;
        String str6;
        Object obj2;
        c11 c11Var2;
        ?? r13;
        f11 f11VarA2;
        int size3;
        int i3;
        Object obj3;
        c11 c11Var3;
        ?? D0;
        c11 c11VarB2;
        ?? P;
        f11 f11VarA3;
        int size4;
        int i4;
        Object obj4;
        Object obj5;
        c11 c11Var4;
        List list;
        ?? arrayList;
        f11 f11VarA4;
        int size5;
        int i5;
        ?? r9;
        ?? r26;
        Object obj6;
        c11 c11Var5;
        ?? arrayList2;
        f11 f11VarA5;
        int size6;
        int i6;
        ?? r10;
        ?? r28;
        Object obj7;
        c11 c11Var6;
        f11 f11VarA6;
        ArrayList arrayListU;
        int size7;
        int i7;
        c11 c11Var7;
        c11 c11VarB3;
        String strH0;
        c11 c11VarB4;
        Object objD0;
        ?? r31;
        c11 c11VarB5;
        ?? P2;
        c11 c11VarB6;
        ?? H;
        Object movie;
        Object obj8;
        String strH;
        String strH2;
        f11 f11VarA7;
        ArrayList arrayList3;
        int size8;
        int i8;
        c11 c11VarB7;
        String strD1;
        c11 c11VarB8;
        c11 c11VarB9;
        String strD2;
        f11 f11VarA8;
        Object genre;
        c11 c11VarB10;
        String strD3;
        String strH3;
        c11 c11VarB11;
        c11 c11VarB12;
        String strD4;
        c11 c11VarB13;
        String strD5;
        c11 c11VarB14;
        String strD6;
        c11 c11VarB15;
        String strD7;
        c11 c11VarB16;
        String strD8;
        String strX;
        if (qj0Var instanceof C04541) {
            c04541 = (C04541) qj0Var;
            int i9 = c04541.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c04541.label = i9 - Integer.MIN_VALUE;
            } else {
                c04541 = new C04541(qj0Var);
            }
        } else {
            c04541 = new C04541(qj0Var);
        }
        Object obj9 = c04541.result;
        tk0 tk0Var = tk0.R;
        int i10 = c04541.label;
        if (i10 == 0) {
            o56.d(obj9);
            str2 = str;
            c04541.L$0 = str2;
            c04541.label = 1;
            if (initializeService(c04541) != tk0Var) {
            }
            return tk0Var;
        }
        if (i10 == 1) {
            String str7 = (String) c04541.L$0;
            o56.d(obj9);
            str2 = str7;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str8 = (String) c04541.L$0;
            o56.d(obj9);
            str3 = str8;
        }
        bx0 bx0Var = (bx0) obj9;
        c11VarB0 = bx0Var.b0("header.full-title h1");
        if (c11VarB0 != null) {
            strD0 = c11VarB0.d0();
        } else {
            strD0 = null;
        }
        str4 = "";
        if (strD0 == null) {
            str5 = "";
        } else {
            str5 = strD0;
        }
        c11VarB1 = bx0Var.b0("div.screenshots-full");
        if (c11VarB1 != null || (strX = c11VarB1.X()) == null) {
            string = null;
        } else {
            string = c24.p0(c24.f0(strX, "en Streaming Complet:", strX)).toString();
        }
        f11VarA0 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i = 0;
        while (true) {
            if (i < size) {
                th = null;
                obj = null;
                break;
            }
            obj = f11VarA0.get(i);
            i++;
            th = null;
            c11VarB16 = ((c11) obj).b0("div.mov-label");
            if (c11VarB16 == null && (strD8 = c11VarB16.d0()) != null && c24.w(strD8, "Date de sortie", false)) {
                break;
            }
        }
        c11Var = (c11) obj;
        if (c11Var != null || (c11VarB15 = c11Var.b0("div.mov-desc")) == null || (strD7 = c11VarB15.d0()) == null) {
            string2 = th;
        } else {
            string2 = c24.p0(strD7).toString();
        }
        f11VarA1 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA1, "select(...)");
        size2 = f11VarA1.size();
        i2 = 0;
        while (true) {
            if (i2 < size2) {
                str6 = str4;
                obj2 = th;
                break;
            }
            obj2 = f11VarA1.get(i2);
            i2++;
            c11VarB14 = ((c11) obj2).b0("div.mov-label");
            if (c11VarB14 == null && (strD6 = c11VarB14.d0()) != null) {
                str6 = str4;
                if (c24.w(strD6, "Durée", false)) {
                    break;
                }
            } else {
                str6 = str4;
            }
            str4 = str6;
        }
        c11Var2 = (c11) obj2;
        if (c11Var2 != null || (c11VarB13 = c11Var2.b0("div.mov-desc")) == null || (strD5 = c11VarB13.d0()) == null) {
            r13 = th;
        } else {
            Integer numK = j24.k(c24.i0(strD5, "h", strD5));
            int iIntValue = numK != null ? numK.intValue() : 0;
            Integer numK2 = j24.k(c24.p0(c24.h0(c24.l0(strD5, "min"), "h")).toString());
            Integer num = new Integer((iIntValue * 60) + (numK2 != null ? numK2.intValue() : 0));
            if (num.intValue() != 0) {
                r13 = num;
            } else {
                r13 = th;
            }
        }
        f11VarA2 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA2, "select(...)");
        size3 = f11VarA2.size();
        i3 = 0;
        while (true) {
            if (i3 < size3) {
                obj3 = th;
                break;
            }
            obj3 = f11VarA2.get(i3);
            i3++;
            c11VarB12 = ((c11) obj3).b0("div.mov-label");
            if (c11VarB12 == null && (strD4 = c11VarB12.d0()) != null) {
                if (c24.w(strD4, "Qualité", false)) {
                    break;
                }
            }
            f11VarA2 = f11VarA2;
        }
        c11Var3 = (c11) obj3;
        if (c11Var3 != null || (c11VarB11 = c11Var3.b0("div.mov-desc")) == null) {
            D0 = th;
        } else {
            D0 = c11VarB11.d0();
        }
        c11VarB2 = bx0Var.b0("img#posterimg");
        if (c11VarB2 != null || (strH3 = c11VarB2.h("src")) == null) {
            P = th;
        } else {
            P = t00.p(INSTANCE.getBaseUrl(), strH3);
        }
        f11VarA3 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA3, "select(...)");
        size4 = f11VarA3.size();
        i4 = 0;
        while (true) {
            if (i4 < size4) {
                obj4 = string2;
                obj5 = th;
                break;
            }
            obj5 = f11VarA3.get(i4);
            i4++;
            c11VarB10 = ((c11) obj5).b0("div.mov-label");
            if (c11VarB10 == null && (strD3 = c11VarB10.d0()) != null) {
                obj4 = string2;
                if (c24.w(strD3, "GENRE", false)) {
                    break;
                }
            } else {
                obj4 = string2;
            }
            f11VarA3 = f11VarA3;
            string2 = obj4;
        }
        c11Var4 = (c11) obj5;
        list = j21.R;
        if (c11Var4 != null || (f11VarA8 = c11Var4.a0("div.mov-desc a")) == null) {
            arrayList = list;
        } else {
            arrayList = new ArrayList();
            int size9 = f11VarA8.size();
            int i11 = 0;
            while (i11 < size9) {
                Object obj10 = f11VarA8.get(i11);
                int i12 = i11 + 1;
                f11 f11Var = f11VarA8;
                c11 c11Var8 = (c11) obj10;
                int i13 = size9;
                if (xv1.a(c11Var8.d0(), "Film")) {
                    genre = th;
                } else {
                    String strH4 = c11Var8.h("href");
                    xv1.e(strH4, "attr(...)");
                    String strH1 = c24.h0(c24.l0(strH4, "/"), "/");
                    String strD9 = c11Var8.d0();
                    xv1.e(strD9, "text(...)");
                    genre = new Genre(strH1, strD9, null, 4, null);
                }
                if (genre != null) {
                    arrayList.add(genre);
                }
                size9 = i13;
                f11VarA8 = f11Var;
                i11 = i12;
            }
        }
        f11VarA4 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA4, "select(...)");
        size5 = f11VarA4.size();
        i5 = 0;
        r9 = arrayList;
        while (true) {
            if (i5 < size5) {
                r26 = r9;
                obj6 = th;
                break;
            }
            obj6 = f11VarA4.get(i5);
            i5++;
            f11 f11Var2 = f11VarA4;
            c11VarB9 = ((c11) obj6).b0("div.mov-label");
            if (c11VarB9 == null && (strD2 = c11VarB9.d0()) != null) {
                r26 = r9;
                if (c24.w(strD2, "ALISATEUR", false)) {
                    break;
                }
            } else {
                r26 = r9;
            }
            f11VarA4 = f11Var2;
            r9 = r26;
            size5 = size5;
        }
        c11Var5 = (c11) obj6;
        if (c11Var5 != null || (c11VarB8 = c11Var5.b0("div.mov-desc span")) == null) {
            arrayList2 = list;
        } else {
            String strD10 = c11VarB8.d0();
            xv1.e(strD10, "text(...)");
            List listA0 = c24.a0(strD10, new String[]{", "}, 0, 6);
            arrayList2 = new ArrayList(kc0.B(listA0, 10));
            int i14 = 0;
            for (Object obj11 : listA0) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    jc0.A();
                    throw th;
                }
                arrayList2.add(new People(cd2.l(i14, "director"), (String) obj11, null, null, null, null, null, null, 252, null));
                i14 = i15;
            }
        }
        f11VarA5 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA5, "select(...)");
        size6 = f11VarA5.size();
        i6 = 0;
        r10 = arrayList2;
        while (true) {
            if (i6 < size6) {
                r28 = r10;
                obj7 = th;
                break;
            }
            obj7 = f11VarA5.get(i6);
            i6++;
            f11 f11Var3 = f11VarA5;
            c11VarB7 = ((c11) obj7).b0("div.mov-label");
            if (c11VarB7 == null && (strD1 = c11VarB7.d0()) != null) {
                r28 = r10;
                if (c24.w(strD1, "ACTEURS", false)) {
                    break;
                }
            } else {
                r28 = r10;
            }
            f11VarA5 = f11Var3;
            size6 = size6;
            r10 = r28;
        }
        c11Var6 = (c11) obj7;
        if (c11Var6 != null && (f11VarA7 = c11Var6.a0("div.mov-desc a")) != null) {
            arrayList3 = new ArrayList(kc0.B(f11VarA7, 10));
            size8 = f11VarA7.size();
            i8 = 0;
            while (i8 < size8) {
                Object obj12 = f11VarA7.get(i8);
                i8++;
                c11 c11Var9 = (c11) obj12;
                String strH5 = c11Var9.h("href");
                xv1.e(strH5, "attr(...)");
                String strH6 = c24.h0(c24.l0(strH5, "/"), "/");
                String strD11 = c11Var9.d0();
                xv1.e(strD11, "text(...)");
                arrayList3.add(new People(strH6, strD11, null, null, null, null, null, null, 252, null));
            }
            list = arrayList3;
        }
        f11VarA6 = bx0Var.a0("div.related div.item");
        arrayListU = t00.u(f11VarA6, "select(...)");
        size7 = f11VarA6.size();
        i7 = 0;
        while (i7 < size7) {
            Object obj13 = f11VarA6.get(i7);
            i7++;
            c11Var7 = (c11) obj13;
            if (c11Var7.U("cloned")) {
                obj8 = th;
            } else {
                c11VarB3 = c11Var7.b0("a");
                if (c11VarB3 != null || (strH2 = c11VarB3.h("href")) == null) {
                    strH0 = str6;
                } else {
                    strH0 = c24.h0(strH2, "/");
                }
                c11VarB4 = c11Var7.b0("span.title1");
                if (c11VarB4 != null) {
                    objD0 = c11VarB4.d0();
                } else {
                    objD0 = th;
                }
                if (objD0 == null) {
                    r31 = str6;
                } else {
                    r31 = objD0;
                }
                c11VarB5 = c11Var7.b0("img");
                if (c11VarB5 != null || (strH = c11VarB5.h("src")) == null) {
                    P2 = th;
                } else {
                    P2 = t00.p(INSTANCE.getBaseUrl(), strH);
                }
                c11VarB6 = c11Var7.b0("a");
                if (c11VarB6 != null) {
                    H = c11VarB6.h("href");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = str6;
                }
                if (!c24.w(H, "film-en-streaming/", false) || c24.w(H, "film-ancien/", false)) {
                    movie = new Movie(strH0, r31, null, null, null, null, null, null, P2, null, null, null, null, null, null, null, false, 130812, null);
                } else {
                    movie = (c24.w(H, "serie-en-streaming/", false) || c24.w(H, "vf/", false)) ? new TvShow(strH0, r31, null, null, null, null, null, null, P2, null, null, null, null, null, null, null, null, false, 261884, null) : th;
                }
                obj8 = movie;
            }
            if (obj8 != null) {
                arrayListU.add(obj8);
            }
        }
        return new Movie(str3, str5, string, obj4, r13, null, D0, null, P, null, null, null, r26, r28, list, arrayListU, false, 69280, null);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c04541.L$0 = str2;
        c04541.label = 2;
        Object movie2 = service2.getMovie(str2, c04541);
        if (movie2 != tk0Var) {
            str3 = str2;
            obj9 = movie2;
            bx0 bx0Var2 = (bx0) obj9;
            c11VarB0 = bx0Var2.b0("header.full-title h1");
            if (c11VarB0 != null) {
                strD0 = c11VarB0.d0();
            } else {
                strD0 = null;
            }
            str4 = "";
            if (strD0 == null) {
                str5 = "";
            } else {
                str5 = strD0;
            }
            c11VarB1 = bx0Var2.b0("div.screenshots-full");
            if (c11VarB1 != null) {
                string = null;
            } else {
                string = null;
            }
            f11VarA0 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            while (true) {
                if (i < size) {
                    th = null;
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i);
                i++;
                th = null;
                c11VarB16 = ((c11) obj).b0("div.mov-label");
                if (c11VarB16 == null) {
                }
            }
            c11Var = (c11) obj;
            if (c11Var != null) {
                string2 = th;
            } else {
                string2 = th;
            }
            f11VarA1 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA1, "select(...)");
            size2 = f11VarA1.size();
            i2 = 0;
            while (true) {
                if (i2 < size2) {
                    str6 = str4;
                    obj2 = th;
                    break;
                }
                obj2 = f11VarA1.get(i2);
                i2++;
                c11VarB14 = ((c11) obj2).b0("div.mov-label");
                if (c11VarB14 == null) {
                    str6 = str4;
                } else {
                    str6 = str4;
                }
                str4 = str6;
            }
            c11Var2 = (c11) obj2;
            if (c11Var2 != null) {
                r13 = th;
            } else {
                r13 = th;
            }
            f11VarA2 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA2, "select(...)");
            size3 = f11VarA2.size();
            i3 = 0;
            while (true) {
                if (i3 < size3) {
                    obj3 = th;
                    break;
                }
                obj3 = f11VarA2.get(i3);
                i3++;
                c11VarB12 = ((c11) obj3).b0("div.mov-label");
                if (c11VarB12 == null) {
                }
                f11VarA2 = f11VarA2;
            }
            c11Var3 = (c11) obj3;
            if (c11Var3 != null) {
                D0 = th;
            } else {
                D0 = th;
            }
            c11VarB2 = bx0Var2.b0("img#posterimg");
            if (c11VarB2 != null) {
                P = th;
            } else {
                P = th;
            }
            f11VarA3 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA3, "select(...)");
            size4 = f11VarA3.size();
            i4 = 0;
            while (true) {
                if (i4 < size4) {
                    obj4 = string2;
                    obj5 = th;
                    break;
                }
                obj5 = f11VarA3.get(i4);
                i4++;
                c11VarB10 = ((c11) obj5).b0("div.mov-label");
                if (c11VarB10 == null) {
                    obj4 = string2;
                } else {
                    obj4 = string2;
                }
                f11VarA3 = f11VarA3;
                string2 = obj4;
            }
            c11Var4 = (c11) obj5;
            list = j21.R;
            if (c11Var4 != null) {
                arrayList = list;
            } else {
                arrayList = list;
            }
            f11VarA4 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA4, "select(...)");
            size5 = f11VarA4.size();
            i5 = 0;
            r9 = arrayList;
            while (true) {
                if (i5 < size5) {
                    r26 = r9;
                    obj6 = th;
                    break;
                }
                obj6 = f11VarA4.get(i5);
                i5++;
                f11 f11Var4 = f11VarA4;
                c11VarB9 = ((c11) obj6).b0("div.mov-label");
                if (c11VarB9 == null) {
                    r26 = r9;
                } else {
                    r26 = r9;
                }
                f11VarA4 = f11Var4;
                r9 = r26;
                size5 = size5;
            }
            c11Var5 = (c11) obj6;
            if (c11Var5 != null) {
                arrayList2 = list;
            } else {
                arrayList2 = list;
            }
            f11VarA5 = bx0Var2.a0("ul.mov-list li");
            xv1.e(f11VarA5, "select(...)");
            size6 = f11VarA5.size();
            i6 = 0;
            r10 = arrayList2;
            while (true) {
                if (i6 < size6) {
                    r28 = r10;
                    obj7 = th;
                    break;
                }
                obj7 = f11VarA5.get(i6);
                i6++;
                f11 f11Var5 = f11VarA5;
                c11VarB7 = ((c11) obj7).b0("div.mov-label");
                if (c11VarB7 == null) {
                    r28 = r10;
                } else {
                    r28 = r10;
                }
                f11VarA5 = f11Var5;
                size6 = size6;
                r10 = r28;
            }
            c11Var6 = (c11) obj7;
            if (c11Var6 != null) {
                arrayList3 = new ArrayList(kc0.B(f11VarA7, 10));
                size8 = f11VarA7.size();
                i8 = 0;
                while (i8 < size8) {
                    Object obj14 = f11VarA7.get(i8);
                    i8++;
                    c11 c11Var10 = (c11) obj14;
                    String strH7 = c11Var10.h("href");
                    xv1.e(strH7, "attr(...)");
                    String strH8 = c24.h0(c24.l0(strH7, "/"), "/");
                    String strD12 = c11Var10.d0();
                    xv1.e(strD12, "text(...)");
                    arrayList3.add(new People(strH8, strD12, null, null, null, null, null, null, 252, null));
                }
                list = arrayList3;
            }
            f11VarA6 = bx0Var2.a0("div.related div.item");
            arrayListU = t00.u(f11VarA6, "select(...)");
            size7 = f11VarA6.size();
            i7 = 0;
            while (i7 < size7) {
                Object obj15 = f11VarA6.get(i7);
                i7++;
                c11Var7 = (c11) obj15;
                if (c11Var7.U("cloned")) {
                    obj8 = th;
                } else {
                    c11VarB3 = c11Var7.b0("a");
                    if (c11VarB3 != null) {
                        strH0 = str6;
                    } else {
                        strH0 = str6;
                    }
                    c11VarB4 = c11Var7.b0("span.title1");
                    if (c11VarB4 != null) {
                        objD0 = c11VarB4.d0();
                    } else {
                        objD0 = th;
                    }
                    if (objD0 == null) {
                        r31 = str6;
                    } else {
                        r31 = objD0;
                    }
                    c11VarB5 = c11Var7.b0("img");
                    if (c11VarB5 != null) {
                        P2 = th;
                    } else {
                        P2 = th;
                    }
                    c11VarB6 = c11Var7.b0("a");
                    if (c11VarB6 != null) {
                        H = c11VarB6.h("href");
                    } else {
                        H = th;
                    }
                    if (H == 0) {
                        H = str6;
                    }
                    if (c24.w(H, "film-en-streaming/", false)) {
                        movie = new Movie(strH0, r31, null, null, null, null, null, null, P2, null, null, null, null, null, null, null, false, 130812, null);
                    } else {
                        movie = new Movie(strH0, r31, null, null, null, null, null, null, P2, null, null, null, null, null, null, null, false, 130812, null);
                    }
                    obj8 = movie;
                }
                if (obj8 != null) {
                    arrayListU.add(obj8);
                }
            }
            return new Movie(str3, str5, string, obj4, r13, null, D0, null, P, null, null, null, r26, r28, list, arrayListU, false, 69280, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r1 == r3) goto L23;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r31, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r32) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.WiflixProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:74:0x015b  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0160  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:99:0x0187 A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C04561 c04561;
        int i2;
        String str2;
        String str3;
        String str4;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size;
        int i3;
        c11 c11Var;
        c11 c11VarB0;
        String strH0;
        c11 c11VarB1;
        String strP;
        c11 c11VarB2;
        String strH;
        AppAdapter.Item movie;
        c11 c11VarB3;
        String strD0;
        String str5;
        String strH2;
        String strH3;
        if (qj0Var instanceof C04561) {
            c04561 = (C04561) qj0Var;
            int i4 = c04561.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c04561.label = i4 - Integer.MIN_VALUE;
            } else {
                c04561 = new C04561(qj0Var);
            }
        } else {
            c04561 = new C04561(qj0Var);
        }
        Object people = c04561.result;
        Object obj = tk0.R;
        int i5 = c04561.label;
        try {
            if (i5 == 0) {
                o56.d(people);
                c04561.L$0 = str;
                i2 = i;
                c04561.I$0 = i2;
                c04561.label = 1;
                if (initializeService(c04561) != obj) {
                    str2 = str;
                }
                return obj;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str6 = (String) c04561.L$0;
                try {
                    o56.d(people);
                    str4 = str6;
                    try {
                        f11VarA0 = ((bx0) people).a0("div.mov");
                        arrayListU = t00.u(f11VarA0, "select(...)");
                        size = f11VarA0.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = f11VarA0.get(i3);
                            i3++;
                            c11Var = (c11) obj2;
                            c11VarB0 = c11Var.b0("a.mov-t");
                            if (c11VarB0 != null || (strH3 = c11VarB0.h("href")) == null) {
                                strH0 = "";
                            } else {
                                strH0 = c24.h0(strH3, "/");
                            }
                            c11VarB1 = c11Var.b0("img");
                            if (c11VarB1 != null || (strH2 = c11VarB1.h("src")) == null) {
                                strP = null;
                            } else {
                                strP = t00.p(INSTANCE.getBaseUrl(), strH2);
                            }
                            c11VarB2 = c11Var.b0("a.mov-t");
                            if (c11VarB2 != null) {
                                strH = c11VarB2.h("href");
                            } else {
                                strH = null;
                            }
                            if (strH == null) {
                                strH = "";
                            }
                            if (!c24.w(strH, "film-en-streaming/", false) || c24.w(strH, "film-ancien/", false)) {
                                c11VarB3 = c11Var.b0("a.mov-t");
                                if (c11VarB3 != null) {
                                    strD0 = c11VarB3.d0();
                                } else {
                                    strD0 = null;
                                }
                                if (strD0 == null) {
                                    str5 = "";
                                } else {
                                    str5 = strD0;
                                }
                                movie = new Movie(strH0, str5, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130812, null);
                            } else if (c24.w(strH, "serie-en-streaming/", false) || c24.w(strH, "vf/", false)) {
                                c11 c11VarB4 = c11Var.b0("a.mov-t");
                                String strD1 = c11VarB4 != null ? c11VarB4.d0() : null;
                                c11 c11VarB5 = c11Var.b0("span.block-sai");
                                movie = new TvShow(strH0, ic0.a0(yg.v(new String[]{strD1, c11VarB5 != null ? c11VarB5.d0() : null}), " - ", null, null, null, 62), null, null, null, null, null, null, strP, null, null, null, null, null, null, null, null, false, 261884, null);
                            } else {
                                movie = null;
                            }
                            if (movie != null) {
                                arrayListU.add(movie);
                            }
                        }
                        return new People(str4, "", null, null, null, null, null, arrayListU, 124, null);
                    } catch (sp1 e) {
                        e = e;
                        str3 = str4;
                        if (e.R == 404) {
                            return new People(str3, "", null, null, null, null, null, null, 252, null);
                        }
                        throw e;
                    }
                } catch (sp1 e2) {
                    e = e2;
                    str3 = str6;
                    if (e.R == 404) {
                        return new People(str3, "", null, null, null, null, null, null, 252, null);
                    }
                    throw e;
                }
            }
            i2 = c04561.I$0;
            str2 = (String) c04561.L$0;
            o56.d(people);
            Service service2 = service;
            if (service2 == null) {
                xv1.q("service");
                throw null;
            }
            c04561.L$0 = str2;
            c04561.label = 2;
            people = service2.getPeople(str2, i2, c04561);
            if (people != obj) {
                str4 = str2;
                f11VarA0 = ((bx0) people).a0("div.mov");
                arrayListU = t00.u(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj3 = f11VarA0.get(i3);
                    i3++;
                    c11Var = (c11) obj3;
                    c11VarB0 = c11Var.b0("a.mov-t");
                    if (c11VarB0 != null) {
                        strH0 = "";
                    } else {
                        strH0 = "";
                    }
                    c11VarB1 = c11Var.b0("img");
                    if (c11VarB1 != null) {
                        strP = null;
                    } else {
                        strP = null;
                    }
                    c11VarB2 = c11Var.b0("a.mov-t");
                    if (c11VarB2 != null) {
                        strH = c11VarB2.h("href");
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    if (c24.w(strH, "film-en-streaming/", false)) {
                        c11VarB3 = c11Var.b0("a.mov-t");
                        if (c11VarB3 != null) {
                            strD0 = c11VarB3.d0();
                        } else {
                            strD0 = null;
                        }
                        if (strD0 == null) {
                            str5 = "";
                        } else {
                            str5 = strD0;
                        }
                        movie = new Movie(strH0, str5, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130812, null);
                    } else {
                        c11VarB3 = c11Var.b0("a.mov-t");
                        if (c11VarB3 != null) {
                            strD0 = c11VarB3.d0();
                        } else {
                            strD0 = null;
                        }
                        if (strD0 == null) {
                            str5 = "";
                        } else {
                            str5 = strD0;
                        }
                        movie = new Movie(strH0, str5, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130812, null);
                    }
                    if (movie != null) {
                        arrayListU.add(movie);
                    }
                }
                return new People(str4, "", null, null, null, null, null, arrayListU, 124, null);
            }
            return obj;
        } catch (sp1 e3) {
            e = e3;
            str3 = str2;
            if (e.R == 404) {
                return new People(str3, "", null, null, null, null, null, null, 252, null);
            }
            throw e;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderPortalUrl
    public String getPortalUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_PORTAL_URL);
        return providerCache.length() == 0 ? portalUrl : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:102:0x023c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0147  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0161  */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:63:0x0173  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0210  */
    /* JADX WARN: Code duplicated, block: B:91:0x0218  */
    /* JADX WARN: Code duplicated, block: B:93:0x0222  */
    /* JADX WARN: Code duplicated, block: B:94:0x0227  */
    /* JADX WARN: Code duplicated, block: B:96:0x022a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0234  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011d, code lost:
    
        if (r1 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ab, code lost:
    
        if (r1 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e8, code lost:
    
        if (r1 == r3) goto L82;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x011d -> B:43:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x01e8 -> B:83:0x01eb). Please report as a decompilation issue!!! */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r21, com.streamflixreborn.streamflix.models.Video.Type r22, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r23) {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.WiflixProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:116:0x020e  */
    /* JADX WARN: Code duplicated, block: B:120:0x023d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0255  */
    /* JADX WARN: Code duplicated, block: B:130:0x0279  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:148:0x0303  */
    /* JADX WARN: Code duplicated, block: B:155:0x0327  */
    /* JADX WARN: Code duplicated, block: B:166:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:172:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:190:0x0415  */
    /* JADX WARN: Code duplicated, block: B:193:0x041d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0422  */
    /* JADX WARN: Code duplicated, block: B:196:0x0426  */
    /* JADX WARN: Code duplicated, block: B:209:0x0477  */
    /* JADX WARN: Code duplicated, block: B:217:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x03b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.streamflixreborn.streamflix.models.Season] */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.streamflixreborn.streamflix.models.Season] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r46v0, types: [com.streamflixreborn.streamflix.providers.WiflixProvider] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.CharSequence] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Throwable {
        C04581 c04581;
        String str2;
        String str3;
        bx0 bx0Var;
        c11 c11VarB0;
        String strD0;
        String str4;
        String str5;
        Integer numK;
        int iIntValue;
        f11 f11VarA0;
        int size;
        int i;
        Throwable th;
        Object obj;
        c11 c11Var;
        Object string;
        f11 f11VarA1;
        int size2;
        int i2;
        String str6;
        Object obj2;
        c11 c11Var2;
        Object string2;
        f11 f11VarA2;
        int size3;
        int i3;
        Object obj3;
        Object obj4;
        c11 c11Var3;
        Object obj5;
        c11 c11VarB1;
        Object objP;
        Object season;
        ?? season2;
        List listV;
        f11 f11VarA3;
        int size4;
        int i4;
        ?? r3;
        Object obj6;
        Object obj7;
        ?? r17;
        Object obj8;
        c11 c11Var4;
        j21 j21Var;
        ?? arrayList;
        f11 f11VarA4;
        int size5;
        int i5;
        j21 j21Var2;
        Object obj9;
        c11 c11Var5;
        List list;
        List list2;
        f11 f11VarA5;
        ArrayList arrayListU;
        int size6;
        int i6;
        c11 c11Var6;
        c11 c11VarB2;
        String strH0;
        c11 c11VarB3;
        Object objD0;
        ?? r27;
        c11 c11VarB4;
        ?? P;
        c11 c11VarB5;
        ?? H;
        Object movie;
        Object obj10;
        String strH;
        String strH2;
        f11 f11VarA6;
        c11 c11VarB6;
        String strD1;
        c11 c11VarB7;
        c11 c11VarB8;
        String strD2;
        String strH3;
        c11 c11VarB9;
        String strD3;
        c11 c11VarB10;
        String strD4;
        c11 c11VarB11;
        String strD5;
        c11 c11VarB12;
        String strD6;
        c11 c11VarB13;
        String strD7;
        c11 c11VarB14;
        String strD8;
        if (qj0Var instanceof C04581) {
            c04581 = (C04581) qj0Var;
            int i7 = c04581.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c04581.label = i7 - Integer.MIN_VALUE;
            } else {
                c04581 = new C04581(qj0Var);
            }
        } else {
            c04581 = new C04581(qj0Var);
        }
        Object obj11 = c04581.result;
        tk0 tk0Var = tk0.R;
        int i8 = c04581.label;
        if (i8 == 0) {
            o56.d(obj11);
            str2 = str;
            c04581.L$0 = str2;
            c04581.label = 1;
            if (initializeService(c04581) != tk0Var) {
            }
            return tk0Var;
        }
        if (i8 == 1) {
            String str7 = (String) c04581.L$0;
            o56.d(obj11);
            str2 = str7;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str8 = (String) c04581.L$0;
            o56.d(obj11);
            str3 = str8;
        }
        bx0Var = (bx0) obj11;
        c11VarB0 = bx0Var.b0("header.full-title h1");
        if (c11VarB0 != null) {
            strD0 = c11VarB0.d0();
        } else {
            strD0 = null;
        }
        str4 = "";
        if (strD0 == null) {
            str5 = "";
        } else {
            str5 = strD0;
        }
        numK = j24.k(c24.p0(c24.f0(str5, "Saison ", str5)).toString());
        if (numK != null) {
            iIntValue = numK.intValue();
        } else {
            iIntValue = 0;
        }
        f11VarA0 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i = 0;
        while (true) {
            if (i < size) {
                th = null;
                obj = null;
                break;
            }
            obj = f11VarA0.get(i);
            i++;
            th = null;
            c11VarB14 = ((c11) obj).b0("div.mov-label");
            if (c11VarB14 == null && (strD8 = c11VarB14.d0()) != null && c24.w(strD8, "Synopsis", false)) {
                break;
            }
        }
        c11Var = (c11) obj;
        if (c11Var != null || (c11VarB13 = c11Var.b0("div.mov-desc")) == null || (strD7 = c11VarB13.d0()) == null) {
            string = th;
        } else {
            string = c24.p0(c24.f0(strD7, "en Streaming Complet:", strD7)).toString();
        }
        f11VarA1 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA1, "select(...)");
        size2 = f11VarA1.size();
        i2 = 0;
        while (true) {
            if (i2 < size2) {
                str6 = str4;
                obj2 = th;
                break;
            }
            obj2 = f11VarA1.get(i2);
            i2++;
            c11VarB12 = ((c11) obj2).b0("div.mov-label");
            if (c11VarB12 == null && (strD6 = c11VarB12.d0()) != null) {
                str6 = str4;
                if (c24.w(strD6, "Date de sortie", false)) {
                    break;
                }
            } else {
                str6 = str4;
            }
            str4 = str6;
        }
        c11Var2 = (c11) obj2;
        if (c11Var2 != null || (c11VarB11 = c11Var2.b0("div.mov-desc")) == null || (strD5 = c11VarB11.d0()) == null) {
            string2 = th;
        } else {
            string2 = c24.p0(strD5).toString();
        }
        f11VarA2 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA2, "select(...)");
        size3 = f11VarA2.size();
        i3 = 0;
        while (true) {
            if (i3 < size3) {
                obj3 = string2;
                obj4 = th;
                break;
            }
            obj4 = f11VarA2.get(i3);
            i3++;
            c11VarB10 = ((c11) obj4).b0("div.mov-label");
            if (c11VarB10 == null && (strD4 = c11VarB10.d0()) != null) {
                obj3 = string2;
                if (c24.w(strD4, "Durée", false)) {
                    break;
                }
            } else {
                obj3 = string2;
            }
            string2 = obj3;
        }
        c11Var3 = (c11) obj4;
        if (c11Var3 != null || (c11VarB9 = c11Var3.b0("div.mov-desc")) == null || (strD3 = c11VarB9.d0()) == null) {
            obj5 = th;
        } else {
            Integer numK2 = j24.k(c24.i0(strD3, "h", strD3));
            int iIntValue2 = numK2 != null ? numK2.intValue() : 0;
            Integer numK3 = j24.k(c24.h0(c24.l0(strD3, " mn"), " "));
            Integer num = new Integer((iIntValue2 * 60) + (numK3 != null ? numK3.intValue() : 0));
            int iIntValue3 = num.intValue();
            obj5 = num;
            if (iIntValue3 == 0) {
                obj5 = th;
            }
        }
        c11VarB1 = bx0Var.b0("img#posterimg");
        if (c11VarB1 != null || (strH3 = c11VarB1.h("src")) == null) {
            objP = th;
        } else {
            objP = t00.p(INSTANCE.getBaseUrl(), strH3);
        }
        season = new Season(t00.p(str3, "/blocvostfr"), iIntValue, "Épisodes - VOSTFR", null, null, null, 56, null);
        if (bx0Var.a0("div.blocvostfr ul.eplist li").size() <= 0) {
            season = th;
        }
        ?? r14 = season;
        season2 = new Season(t00.p(str3, "/blocfr"), iIntValue, "Épisodes - VF", null, null, null, 56, null);
        if (bx0Var.a0("div.blocfr ul.eplist li").size() <= 0) {
            season2 = th;
        }
        listV = yg.v(new Season[]{r14, season2});
        f11VarA3 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA3, "select(...)");
        size4 = f11VarA3.size();
        i4 = 0;
        obj6 = obj5;
        r3 = objP;
        while (true) {
            if (i4 < size4) {
                obj7 = obj6;
                r17 = r3;
                obj8 = th;
                break;
            }
            obj8 = f11VarA3.get(i4);
            i4++;
            c11VarB8 = ((c11) obj8).b0("div.mov-label");
            if (c11VarB8 == null && (strD2 = c11VarB8.d0()) != null) {
                obj7 = obj6;
                r17 = r3;
                if (c24.w(strD2, "ALISATEUR", false)) {
                    break;
                }
            } else {
                obj7 = obj6;
                r17 = r3;
            }
            obj6 = obj7;
            r3 = r17;
        }
        c11Var4 = (c11) obj8;
        j21Var = j21.R;
        if (c11Var4 != null || (c11VarB7 = c11Var4.b0("div.mov-desc span")) == null) {
            arrayList = j21Var;
        } else {
            String strD9 = c11VarB7.d0();
            xv1.e(strD9, "text(...)");
            List listA0 = c24.a0(strD9, new String[]{", "}, 0, 6);
            arrayList = new ArrayList(kc0.B(listA0, 10));
            int i9 = 0;
            for (Object obj12 : listA0) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    jc0.A();
                    throw th;
                }
                arrayList.add(new People(cd2.l(i9, "director"), (String) obj12, null, null, null, null, null, null, 252, null));
                i9 = i10;
            }
        }
        f11VarA4 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA4, "select(...)");
        size5 = f11VarA4.size();
        i5 = 0;
        while (true) {
            if (i5 < size5) {
                j21Var2 = j21Var;
                obj9 = th;
                break;
            }
            obj9 = f11VarA4.get(i5);
            i5++;
            c11VarB6 = ((c11) obj9).b0("div.mov-label");
            if (c11VarB6 == null && (strD1 = c11VarB6.d0()) != null) {
                j21Var2 = j21Var;
                if (c24.w(strD1, "ACTEURS", false)) {
                    break;
                }
            } else {
                j21Var2 = j21Var;
            }
            j21Var = j21Var2;
            f11VarA4 = f11VarA4;
        }
        c11Var5 = (c11) obj9;
        if (c11Var5 != null || (f11VarA6 = c11Var5.a0("div.mov-desc a")) == null) {
            list = listV;
            list2 = j21Var2;
        } else {
            ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA6, 10));
            int size7 = f11VarA6.size();
            int i11 = 0;
            while (i11 < size7) {
                Object obj13 = f11VarA6.get(i11);
                i11++;
                c11 c11Var7 = (c11) obj13;
                f11 f11Var = f11VarA6;
                String strH4 = c11Var7.h("href");
                xv1.e(strH4, "attr(...)");
                String strH1 = c24.h0(c24.l0(strH4, "/"), "/");
                String strD10 = c11Var7.d0();
                xv1.e(strD10, "text(...)");
                arrayList2.add(new People(strH1, strD10, null, null, null, null, null, null, 252, null));
                f11VarA6 = f11Var;
                listV = listV;
            }
            list = listV;
            list2 = arrayList2;
        }
        f11VarA5 = bx0Var.a0("div.related div.item");
        arrayListU = t00.u(f11VarA5, "select(...)");
        size6 = f11VarA5.size();
        i6 = 0;
        while (i6 < size6) {
            Object obj14 = f11VarA5.get(i6);
            i6++;
            c11Var6 = (c11) obj14;
            if (c11Var6.U("cloned")) {
                obj10 = th;
            } else {
                c11VarB2 = c11Var6.b0("a");
                if (c11VarB2 != null || (strH2 = c11VarB2.h("href")) == null) {
                    strH0 = str6;
                } else {
                    strH0 = c24.h0(strH2, "/");
                }
                c11VarB3 = c11Var6.b0("span.title1");
                if (c11VarB3 != null) {
                    objD0 = c11VarB3.d0();
                } else {
                    objD0 = th;
                }
                if (objD0 == null) {
                    r27 = str6;
                } else {
                    r27 = objD0;
                }
                c11VarB4 = c11Var6.b0("img");
                if (c11VarB4 != null || (strH = c11VarB4.h("src")) == null) {
                    P = th;
                } else {
                    P = t00.p(INSTANCE.getBaseUrl(), strH);
                }
                c11VarB5 = c11Var6.b0("a");
                if (c11VarB5 != null) {
                    H = c11VarB5.h("href");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = str6;
                }
                if (!c24.w(H, "film-en-streaming/", false) || c24.w(H, "film-ancien/", false)) {
                    movie = new Movie(strH0, r27, null, null, null, null, null, null, P, null, null, null, null, null, null, null, false, 130812, null);
                } else {
                    movie = (c24.w(H, "serie-en-streaming/", false) || c24.w(H, "vf/", false)) ? new TvShow(strH0, r27, null, null, null, null, null, null, P, null, null, null, null, null, null, null, null, false, 261884, null) : th;
                }
                obj10 = movie;
            }
            if (obj10 != null) {
                arrayListU.add(obj10);
            }
        }
        return new TvShow(str3, str5, string, obj3, obj7, null, null, null, r17, null, null, null, list, null, arrayList, list2, arrayListU, false, 143072, null);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c04581.L$0 = str2;
        c04581.label = 2;
        Object tvShow = service2.getTvShow(str2, c04581);
        if (tvShow != tk0Var) {
            str3 = str2;
            obj11 = tvShow;
            bx0Var = (bx0) obj11;
            c11VarB0 = bx0Var.b0("header.full-title h1");
            if (c11VarB0 != null) {
                strD0 = c11VarB0.d0();
            } else {
                strD0 = null;
            }
            str4 = "";
            if (strD0 == null) {
                str5 = "";
            } else {
                str5 = strD0;
            }
            numK = j24.k(c24.p0(c24.f0(str5, "Saison ", str5)).toString());
            if (numK != null) {
                iIntValue = numK.intValue();
            } else {
                iIntValue = 0;
            }
            f11VarA0 = bx0Var.a0("ul.mov-list li");
            xv1.e(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            while (true) {
                if (i < size) {
                    th = null;
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i);
                i++;
                th = null;
                c11VarB14 = ((c11) obj).b0("div.mov-label");
                if (c11VarB14 == null) {
                }
            }
            c11Var = (c11) obj;
            if (c11Var != null) {
                string = th;
            } else {
                string = th;
            }
            f11VarA1 = bx0Var.a0("ul.mov-list li");
            xv1.e(f11VarA1, "select(...)");
            size2 = f11VarA1.size();
            i2 = 0;
            while (true) {
                if (i2 < size2) {
                    str6 = str4;
                    obj2 = th;
                    break;
                }
                obj2 = f11VarA1.get(i2);
                i2++;
                c11VarB12 = ((c11) obj2).b0("div.mov-label");
                if (c11VarB12 == null) {
                    str6 = str4;
                } else {
                    str6 = str4;
                }
                str4 = str6;
            }
            c11Var2 = (c11) obj2;
            if (c11Var2 != null) {
                string2 = th;
            } else {
                string2 = th;
            }
            f11VarA2 = bx0Var.a0("ul.mov-list li");
            xv1.e(f11VarA2, "select(...)");
            size3 = f11VarA2.size();
            i3 = 0;
            while (true) {
                if (i3 < size3) {
                    obj3 = string2;
                    obj4 = th;
                    break;
                }
                obj4 = f11VarA2.get(i3);
                i3++;
                c11VarB10 = ((c11) obj4).b0("div.mov-label");
                if (c11VarB10 == null) {
                    obj3 = string2;
                } else {
                    obj3 = string2;
                }
                string2 = obj3;
            }
            c11Var3 = (c11) obj4;
            if (c11Var3 != null) {
                obj5 = th;
            } else {
                obj5 = th;
            }
            c11VarB1 = bx0Var.b0("img#posterimg");
            if (c11VarB1 != null) {
                objP = th;
            } else {
                objP = th;
            }
            season = new Season(t00.p(str3, "/blocvostfr"), iIntValue, "Épisodes - VOSTFR", null, null, null, 56, null);
            if (bx0Var.a0("div.blocvostfr ul.eplist li").size() <= 0) {
                season = th;
            }
            ?? r15 = season;
            season2 = new Season(t00.p(str3, "/blocfr"), iIntValue, "Épisodes - VF", null, null, null, 56, null);
            if (bx0Var.a0("div.blocfr ul.eplist li").size() <= 0) {
                season2 = th;
            }
            listV = yg.v(new Season[]{r15, season2});
            f11VarA3 = bx0Var.a0("ul.mov-list li");
            xv1.e(f11VarA3, "select(...)");
            size4 = f11VarA3.size();
            i4 = 0;
            obj6 = obj5;
            r3 = objP;
            while (true) {
                if (i4 < size4) {
                    obj7 = obj6;
                    r17 = r3;
                    obj8 = th;
                    break;
                }
                obj8 = f11VarA3.get(i4);
                i4++;
                c11VarB8 = ((c11) obj8).b0("div.mov-label");
                if (c11VarB8 == null) {
                    obj7 = obj6;
                    r17 = r3;
                } else {
                    obj7 = obj6;
                    r17 = r3;
                }
                obj6 = obj7;
                r3 = r17;
            }
            c11Var4 = (c11) obj8;
            j21Var = j21.R;
            if (c11Var4 != null) {
                arrayList = j21Var;
            } else {
                arrayList = j21Var;
            }
            f11VarA4 = bx0Var.a0("ul.mov-list li");
            xv1.e(f11VarA4, "select(...)");
            size5 = f11VarA4.size();
            i5 = 0;
            while (true) {
                if (i5 < size5) {
                    j21Var2 = j21Var;
                    obj9 = th;
                    break;
                }
                obj9 = f11VarA4.get(i5);
                i5++;
                c11VarB6 = ((c11) obj9).b0("div.mov-label");
                if (c11VarB6 == null) {
                    j21Var2 = j21Var;
                } else {
                    j21Var2 = j21Var;
                }
                j21Var = j21Var2;
                f11VarA4 = f11VarA4;
            }
            c11Var5 = (c11) obj9;
            if (c11Var5 != null) {
                list = listV;
                list2 = j21Var2;
            } else {
                list = listV;
                list2 = j21Var2;
            }
            f11VarA5 = bx0Var.a0("div.related div.item");
            arrayListU = t00.u(f11VarA5, "select(...)");
            size6 = f11VarA5.size();
            i6 = 0;
            while (i6 < size6) {
                Object obj15 = f11VarA5.get(i6);
                i6++;
                c11Var6 = (c11) obj15;
                if (c11Var6.U("cloned")) {
                    obj10 = th;
                } else {
                    c11VarB2 = c11Var6.b0("a");
                    if (c11VarB2 != null) {
                        strH0 = str6;
                    } else {
                        strH0 = str6;
                    }
                    c11VarB3 = c11Var6.b0("span.title1");
                    if (c11VarB3 != null) {
                        objD0 = c11VarB3.d0();
                    } else {
                        objD0 = th;
                    }
                    if (objD0 == null) {
                        r27 = str6;
                    } else {
                        r27 = objD0;
                    }
                    c11VarB4 = c11Var6.b0("img");
                    if (c11VarB4 != null) {
                        P = th;
                    } else {
                        P = th;
                    }
                    c11VarB5 = c11Var6.b0("a");
                    if (c11VarB5 != null) {
                        H = c11VarB5.h("href");
                    } else {
                        H = th;
                    }
                    if (H == 0) {
                        H = str6;
                    }
                    if (c24.w(H, "film-en-streaming/", false)) {
                        movie = new Movie(strH0, r27, null, null, null, null, null, null, P, null, null, null, null, null, null, null, false, 130812, null);
                    } else {
                        movie = new Movie(strH0, r27, null, null, null, null, null, null, P, null, null, null, null, null, null, null, false, 130812, null);
                    }
                    obj10 = movie;
                }
                if (obj10 != null) {
                    arrayListU.add(obj10);
                }
            }
            return new TvShow(str3, str5, string, obj3, obj7, null, null, null, r17, null, null, null, list, null, arrayList, list2, arrayListU, false, 143072, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r1 == r3) goto L23;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r31, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r32) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.WiflixProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        C04601 c04601;
        if (qj0Var instanceof C04601) {
            c04601 = (C04601) qj0Var;
            int i = c04601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04601.label = i - Integer.MIN_VALUE;
            } else {
                c04601 = new C04601(qj0Var);
            }
        } else {
            c04601 = new C04601(qj0Var);
        }
        C04601 c04602 = c04601;
        Object objExtract$default = c04602.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04602.label;
        if (i2 == 0) {
            o56.d(objExtract$default);
            Extractor.Companion companion = Extractor.Companion;
            String src = server.getSrc();
            c04602.label = 1;
            objExtract$default = Extractor.Companion.extract$default(companion, src, null, c04602, 2, null);
            if (objExtract$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objExtract$default);
        }
        return (Video) objExtract$default;
    }

    public final Object ignoreSource(String str, qj0<? super Boolean> qj0Var) {
        String[] strArr = {"netu", "vudeo"};
        for (int i = 0; i < 2; i++) {
            if (k24.n(strArr[i], str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bc A[Catch: all -> 0x0036, Exception -> 0x016f, LOOP:0: B:37:0x00ba->B:38:0x00bc, LOOP_END, TryCatch #0 {Exception -> 0x016f, blocks: (B:13:0x0031, B:36:0x009c, B:38:0x00bc, B:39:0x00db, B:41:0x00e2, B:43:0x00f3, B:45:0x00fb, B:47:0x0103, B:49:0x010b, B:51:0x0113, B:53:0x011b, B:57:0x0125, B:59:0x0129, B:62:0x0135, B:65:0x013c, B:69:0x0152, B:68:0x0143), top: B:78:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: all -> 0x0036, Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:13:0x0031, B:36:0x009c, B:38:0x00bc, B:39:0x00db, B:41:0x00e2, B:43:0x00f3, B:45:0x00fb, B:47:0x0103, B:49:0x010b, B:51:0x0113, B:53:0x011b, B:57:0x0125, B:59:0x0129, B:62:0x0135, B:65:0x013c, B:69:0x0152, B:68:0x0143), top: B:78:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129 A[Catch: all -> 0x0036, Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:13:0x0031, B:36:0x009c, B:38:0x00bc, B:39:0x00db, B:41:0x00e2, B:43:0x00f3, B:45:0x00fb, B:47:0x0103, B:49:0x010b, B:51:0x0113, B:53:0x011b, B:57:0x0125, B:59:0x0129, B:62:0x0135, B:65:0x013c, B:69:0x0152, B:68:0x0143), top: B:78:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143 A[Catch: all -> 0x0036, Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:13:0x0031, B:36:0x009c, B:38:0x00bc, B:39:0x00db, B:41:0x00e2, B:43:0x00f3, B:45:0x00fb, B:47:0x0103, B:49:0x010b, B:51:0x0113, B:53:0x011b, B:57:0x0125, B:59:0x0129, B:62:0x0135, B:65:0x013c, B:69:0x0152, B:68:0x0143), top: B:78:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:85:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0143, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) throws Throwable {
        C04621 c04621;
        WiflixProvider wiflixProvider;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        Service serviceBuildAddressFetcher;
        WiflixProvider wiflixProvider2;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        int size2;
        int i2;
        Object obj;
        String str;
        String strQ;
        String str2;
        if (qj0Var instanceof C04621) {
            c04621 = (C04621) qj0Var;
            int i3 = c04621.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c04621.label = i3 - Integer.MIN_VALUE;
            } else {
                c04621 = new C04621(qj0Var);
            }
        } else {
            c04621 = new C04621(qj0Var);
        }
        Object obj2 = c04621.result;
        tk0 tk0Var = tk0.R;
        int i4 = c04621.label;
        try {
            if (i4 == 0) {
                o56.d(obj2);
                go2 changeUrlMutex2 = getChangeUrlMutex();
                c04621.L$0 = this;
                c04621.L$1 = changeUrlMutex2;
                c04621.Z$0 = z;
                c04621.label = 1;
                jo2 jo2Var = (jo2) changeUrlMutex2;
                if (jo2Var.d(c04621) != tk0Var) {
                    wiflixProvider = this;
                    go2Var = jo2Var;
                }
                return tk0Var;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c04621.L$1;
                wiflixProvider2 = (WiflixProvider) c04621.L$0;
                try {
                    try {
                        o56.d(obj2);
                        go2Var2 = go2Var2;
                        f11VarA0 = ((bx0) obj2).a0("div.card-featured-wrap a.card-featured, div.alert-success a, div.alert-info a, a.btn-success, div.entry-content a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                        size = f11VarA0.size();
                        i = 0;
                        while (i < size) {
                            Object obj3 = f11VarA0.get(i);
                            i++;
                            String strH = ((c11) obj3).h("href");
                            xv1.e(strH, "attr(...)");
                            arrayList.add(c24.p0(strH).toString());
                        }
                        size2 = arrayList.size();
                        i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i2);
                            i2++;
                            str2 = (String) obj;
                            if (!k24.u(str2, "http", false) && !c24.w(str2, "wiflix-adresses", false) && !c24.w(str2, "facebook", false) && !c24.w(str2, "twitter", false) && !c24.w(str2, "t.me", false) && !c24.w(str2, "instagram", false) && !c24.w(str2, "pinterest", false)) {
                                break;
                            }
                        }
                        str = (String) obj;
                        if (str != null) {
                            strQ = k24.q(str, "http://", "https://", false);
                        } else {
                            strQ = null;
                        }
                        if (strQ != null && strQ.length() != 0) {
                            if (k24.m(strQ, "/", false)) {
                                strQ = strQ + "/";
                            }
                            UserPreferences userPreferences = UserPreferences.INSTANCE;
                            userPreferences.setProviderCache(wiflixProvider2, UserPreferences.PROVIDER_URL, strQ);
                            userPreferences.setProviderCache(wiflixProvider2, UserPreferences.PROVIDER_LOGO, strQ + "templates/flemmixnew/images/favicon.png");
                        }
                    } catch (Exception unused) {
                    }
                    wiflixProvider = wiflixProvider2;
                    go2Var2 = go2Var2;
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return wiflixProvider.getBaseUrl();
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            z = c04621.Z$0;
            go2 go2Var3 = (go2) c04621.L$1;
            wiflixProvider = (WiflixProvider) c04621.L$0;
            o56.d(obj2);
            go2Var = go2Var3;
            if (!z) {
                try {
                    if (xv1.a(UserPreferences.INSTANCE.getProviderCache(wiflixProvider, UserPreferences.PROVIDER_AUTOUPDATE), "false")) {
                        go2Var2 = go2Var;
                    }
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return wiflixProvider.getBaseUrl();
                } catch (Throwable th3) {
                    go2 go2Var4 = go2Var;
                    th = th3;
                    go2Var2 = go2Var4;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            c04621.L$0 = wiflixProvider;
            c04621.L$1 = go2Var;
            c04621.label = 2;
            Object home = serviceBuildAddressFetcher.getHome(c04621);
            if (home != tk0Var) {
                go2 go2Var5 = go2Var;
                obj2 = home;
                go2Var2 = go2Var5;
                wiflixProvider2 = wiflixProvider;
                f11VarA0 = ((bx0) obj2).a0("div.card-featured-wrap a.card-featured, div.alert-success a, div.alert-info a, a.btn-success, div.entry-content a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj4 = f11VarA0.get(i);
                    i++;
                    String strH2 = ((c11) obj4).h("href");
                    xv1.e(strH2, "attr(...)");
                    arrayList.add(c24.p0(strH2).toString());
                }
                size2 = arrayList.size();
                i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                    str2 = (String) obj;
                    if (!k24.u(str2, "http", false)) {
                    }
                }
                str = (String) obj;
                if (str != null) {
                    strQ = k24.q(str, "http://", "https://", false);
                } else {
                    strQ = null;
                }
                if (strQ != null) {
                    if (k24.m(strQ, "/", false)) {
                        strQ = strQ + "/";
                    }
                    UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                    userPreferences2.setProviderCache(wiflixProvider2, UserPreferences.PROVIDER_URL, strQ);
                    userPreferences2.setProviderCache(wiflixProvider2, UserPreferences.PROVIDER_LOGO, strQ + "templates/flemmixnew/images/favicon.png");
                }
                wiflixProvider = wiflixProvider2;
                go2Var2 = go2Var2;
                service = Service.Companion.build(INSTANCE.getBaseUrl());
                serviceInitialized = true;
                ((jo2) go2Var2).e(null);
                return wiflixProvider.getBaseUrl();
            }
            return tk0Var;
        } catch (Exception unused2) {
            go2Var2 = go2Var;
            wiflixProvider2 = wiflixProvider;
        }
        serviceBuildAddressFetcher = Service.Companion.buildAddressFetcher();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x027f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0284  */
    /* JADX WARN: Code duplicated, block: B:128:0x0288  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0303  */
    /* JADX WARN: Code duplicated, block: B:145:0x0307  */
    /* JADX WARN: Code duplicated, block: B:146:0x030a  */
    /* JADX WARN: Code duplicated, block: B:147:0x030c  */
    /* JADX WARN: Code duplicated, block: B:157:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:75:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f3  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r1 == r2) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r43, int r44, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r45) {
        /*
            Method dump skipped, instruction units count: 798
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.WiflixProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
