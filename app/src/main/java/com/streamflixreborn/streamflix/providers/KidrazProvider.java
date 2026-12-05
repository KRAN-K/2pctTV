package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.dj1;
import defpackage.e86;
import defpackage.go2;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.v54;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class KidrazProvider implements Provider, ProviderPortalUrl, ProviderConfigUrl {
    public static final KidrazProvider INSTANCE;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static final String defaultPortalUrl;
    private static String homePath = null;
    private static final go2 initializationMutex;
    private static final String language;
    private static String moviePath = null;
    private static final String name;
    private static final String portalUrl;
    private static Service service = null;
    private static boolean serviceInitialized = false;
    public static final String user_agent = "Mozilla/5.0 (X11; Ubuntu; Linux x86_64; rv:147.0) Gecko/20100101 Firefox/147.0";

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
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.KidrazProvider$Service$Companion$special$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.a("User-agent", KidrazProvider.user_agent);
                        ck3VarB.a("Cookie", "g=true");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            private Companion() {
            }

            public final Service build(cq1 cq1Var) {
                xv1.f(cq1Var, "url");
                bq1 bq1VarF = cq1Var.f();
                bq1VarF.e("/");
                bq1VarF.g = null;
                r74 r74VarF = t00.f(bq1VarF.c().i);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.D(client);
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }

            public final Service buildAddressFetcher(cq1 cq1Var) {
                xv1.f(cq1Var, "url");
                bq1 bq1VarF = cq1Var.f();
                bq1VarF.e("/");
                bq1VarF.g = null;
                r74 r74VarF = t00.f(bq1VarF.c().i);
                r74VarF.p(new ux(2));
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.D(client);
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @mg1
        Object apiCategory(@qv4 String str, @me3("catid") String str2, @me3("offset") int i, @me3("limit") int i2, @me3("folder") String str3, @me3("pr") String str4, qj0<? super FilmResponse> qj0Var);

        @mg1
        Object apiFilms(@qv4 String str, @me3("offset") int i, @me3("limit") int i2, @me3("folder") String str2, @me3("pr") String str3, qj0<? super FilmResponse> qj0Var);

        @mg1
        Object loadPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1
        Object loadPageRaw(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);

        @mg1
        Object search(@qv4 String str, @me3("searchword") String str2, @me3("offset") int i, @me3("limit") int i2, @me3("folder") String str3, @me3("pr") String str4, qj0<? super FilmResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getGenre$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider$getGenre$2", f = "KidrazProvider.kt", l = {293, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $id;
        final /* synthetic */ int $page;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, int i, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$id = str;
            this.$page = i;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$id, this.$page, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Genre> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x008c, code lost:
        
            if (r0 == r8) goto L17;
         */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.KidrazProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getHome$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider$getHome$2", f = "KidrazProvider.kt", l = {86, 87}, m = "invokeSuspend")
    public static final class C02812 extends v54 implements rf1 {
        int label;

        public C02812(qj0<? super C02812> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C02812(qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((C02812) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:131:0x0291  */
        /* JADX WARN: Code duplicated, block: B:132:0x029f  */
        /* JADX WARN: Code duplicated, block: B:135:0x02a6  */
        /* JADX WARN: Code duplicated, block: B:136:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:138:0x02b1  */
        /* JADX WARN: Code duplicated, block: B:139:0x02b4  */
        /* JADX WARN: Code duplicated, block: B:142:0x02be  */
        /* JADX WARN: Code duplicated, block: B:143:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:80:0x014a  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            if (r2 == r1) goto L17;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v16, types: [c11] */
        /* JADX WARN: Type inference failed for: r10v17, types: [rq2] */
        /* JADX WARN: Type inference failed for: r10v18, types: [rq2] */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v20 */
        /* JADX WARN: Type inference failed for: r10v21, types: [c11] */
        /* JADX WARN: Type inference failed for: r10v25 */
        /* JADX WARN: Type inference failed for: r15v11 */
        /* JADX WARN: Type inference failed for: r15v12 */
        /* JADX WARN: Type inference failed for: r15v16 */
        /* JADX WARN: Type inference failed for: r15v9, types: [c11] */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r42) {
            /*
                Method dump skipped, instruction units count: 861
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.KidrazProvider.C02812.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getMovie$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider", f = "KidrazProvider.kt", l = {258, 259}, m = "getMovie")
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
            return KidrazProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getMovies$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider$getMovies$2", f = "KidrazProvider.kt", l = {226, 232}, m = "invokeSuspend")
    public static final class C02822 extends v54 implements rf1 {
        final /* synthetic */ int $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02822(int i, qj0<? super C02822> qj0Var) {
            super(2, qj0Var);
            this.$page = i;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C02822(this.$page, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Movie>> qj0Var) {
            return ((C02822) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
        
            if (r0 == r7) goto L17;
         */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r33) {
            /*
                Method dump skipped, instruction units count: 315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.KidrazProvider.C02822.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider", f = "KidrazProvider.kt", l = {335, 336}, m = "getServers")
    public static final class C02831 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02831(qj0<? super C02831> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KidrazProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider", f = "KidrazProvider.kt", l = {349}, m = "getVideo")
    public static final class C02841 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02841(qj0<? super C02841> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KidrazProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$initializeService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider", f = "KidrazProvider.kt", l = {508, 409}, m = "initializeService")
    public static final class C02851 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02851(qj0<? super C02851> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KidrazProvider.this.initializeService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider", f = "KidrazProvider.kt", l = {508, 365, 373, 375}, m = "onChangeUrl")
    public static final class C02861 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C02861(qj0<? super C02861> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KidrazProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.KidrazProvider$search$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.KidrazProvider$search$2", f = "KidrazProvider.kt", l = {180, 183, MlKitException.CODE_SCANNER_CANCELLED}, m = "invokeSuspend")
    public static final class C02872 extends v54 implements rf1 {
        final /* synthetic */ int $page;
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02872(String str, int i, qj0<? super C02872> qj0Var) {
            super(2, qj0Var);
            this.$query = str;
            this.$page = i;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C02872(this.$query, this.$page, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
            return ((C02872) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
        
            if (r0 == r8) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0105, code lost:
        
            if (r0 == r8) goto L36;
         */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 472
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.KidrazProvider.C02872.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        KidrazProvider kidrazProvider = new KidrazProvider();
        INSTANCE = kidrazProvider;
        name = "Kidraz";
        defaultPortalUrl = "http://chezlesducs.free.fr/films.php";
        portalUrl = kidrazProvider.getDefaultPortalUrl();
        defaultBaseUrl = "https://www.kidraz.com/saby1jy/home/kidraz";
        baseUrl = kidrazProvider.getDefaultBaseUrl();
        homePath = "";
        moviePath = "";
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        initializationMutex = new jo2();
    }

    private KidrazProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initializeService(qj0<? super pu4> qj0Var) throws Throwable {
        C02851 c02851;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C02851) {
            c02851 = (C02851) qj0Var;
            int i = c02851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02851.label = i - Integer.MIN_VALUE;
            } else {
                c02851 = new C02851(qj0Var);
            }
        } else {
            c02851 = new C02851(qj0Var);
        }
        Object obj = c02851.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02851.label;
        pu4 pu4Var = pu4.a;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = initializationMutex;
                c02851.L$0 = go2Var3;
                c02851.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c02851);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02851.L$0;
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
            go2 go2Var4 = (go2) c02851.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            if (serviceInitialized) {
                ((jo2) go2Var).e(null);
                return pu4Var;
            }
            KidrazProvider kidrazProvider = INSTANCE;
            c02851.L$0 = go2Var;
            c02851.label = 2;
            Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(kidrazProvider, false, c02851, 1, null);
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

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        return e86.b(new AnonymousClass2(str, i, null), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        return e86.b(new C02812(null), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_LOGO);
        return providerCache.length() == 0 ? "https://www.kidraz.com/favicon.png" : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
        bx0 bx0Var;
        c11 c11VarB0;
        c11 c11VarB1;
        String string;
        String strD0;
        b92 b92VarA;
        String str4;
        String str5;
        c11 c11VarB2;
        c11 c11VarB3;
        String strH;
        String strQ;
        c11 c11VarB4;
        String string2;
        c11 c11VarB5;
        String str6;
        List listP;
        String strD1;
        String strD2;
        String str7;
        String string3;
        String strD3;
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
        Object obj2 = tk0.R;
        int i2 = anonymousClass1.label;
        String string4 = null;
        if (i2 == 0) {
            o56.d(obj);
            str2 = str;
            anonymousClass1.L$0 = str2;
            anonymousClass1.label = 1;
            if (initializeService(anonymousClass1) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            String str8 = (String) anonymousClass1.L$0;
            o56.d(obj);
            str2 = str8;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str9 = (String) anonymousClass1.L$0;
            o56.d(obj);
            str3 = str9;
        }
        bx0Var = (bx0) obj;
        c11VarB0 = bx0Var.b0(".film-detail-title");
        if (c11VarB0 != null || (strD3 = c11VarB0.d0()) == null || (string = c24.p0(strD3).toString()) == null) {
            c11VarB1 = bx0Var.b0("title");
            if (c11VarB1 != null || (strD0 = c11VarB1.d0()) == null) {
                string = "";
            } else {
                string = c24.p0(strD0).toString();
            }
        }
        Matcher matcherY = t00.y("^(.*?)\\s*\\((\\d{4})\\)\\s*$", "compile(...)", string, "input", string);
        xv1.e(matcherY, "matcher(...)");
        b92VarA = b56.a(matcherY, 0, string);
        if (b92VarA != null || (str7 = (String) ic0.W(1, b92VarA.a())) == null || (string3 = c24.p0(str7).toString()) == null) {
            str4 = string;
        } else {
            str4 = string3;
        }
        if (b92VarA != null) {
            str5 = (String) ic0.W(2, b92VarA.a());
        } else {
            str5 = null;
        }
        c11VarB2 = bx0Var.b0(".film-detail-poster img");
        if (c11VarB2 != null || (strH = c11VarB2.h("src")) == null) {
            c11VarB3 = bx0Var.b0("img");
            if (c11VarB3 != null) {
                strH = c11VarB3.h("src");
            } else {
                strH = null;
            }
        }
        if (strH != null) {
            strQ = k24.q(strH, "/original/", "/w300/", false);
        } else {
            strQ = null;
        }
        c11VarB4 = bx0Var.b0(".film-synopsis-text, .film-detail-synopsis");
        if (c11VarB4 != null || (strD2 = c11VarB4.d0()) == null) {
            string2 = null;
        } else {
            string2 = c24.p0(strD2).toString();
        }
        c11VarB5 = bx0Var.b0(".film-detail-cat");
        if (c11VarB5 != null && (strD1 = c11VarB5.d0()) != null) {
            string4 = c24.p0(strD1).toString();
        }
        str6 = string4;
        if (str6 != null) {
            listP = v66.p(new Genre(str6, str6, null, 4, null));
        } else {
            listP = j21.R;
        }
        return new Movie(str3, str4, string2, str5, null, null, null, null, strQ, null, null, null, listP, null, null, null, false, 126704, null);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        anonymousClass1.L$0 = str2;
        anonymousClass1.label = 2;
        Object objLoadPage = service2.loadPage(str2, anonymousClass1);
        if (objLoadPage != obj2) {
            str3 = str2;
            obj = objLoadPage;
            bx0Var = (bx0) obj;
            c11VarB0 = bx0Var.b0(".film-detail-title");
            if (c11VarB0 != null) {
                c11VarB1 = bx0Var.b0("title");
                if (c11VarB1 != null) {
                    string = "";
                } else {
                    string = "";
                }
            } else {
                c11VarB1 = bx0Var.b0("title");
                if (c11VarB1 != null) {
                    string = "";
                } else {
                    string = "";
                }
            }
            Matcher matcherY2 = t00.y("^(.*?)\\s*\\((\\d{4})\\)\\s*$", "compile(...)", string, "input", string);
            xv1.e(matcherY2, "matcher(...)");
            b92VarA = b56.a(matcherY2, 0, string);
            if (b92VarA != null) {
                str4 = string;
            } else {
                str4 = string;
            }
            if (b92VarA != null) {
                str5 = (String) ic0.W(2, b92VarA.a());
            } else {
                str5 = null;
            }
            c11VarB2 = bx0Var.b0(".film-detail-poster img");
            if (c11VarB2 != null) {
                c11VarB3 = bx0Var.b0("img");
                if (c11VarB3 != null) {
                    strH = c11VarB3.h("src");
                } else {
                    strH = null;
                }
            } else {
                c11VarB3 = bx0Var.b0("img");
                if (c11VarB3 != null) {
                    strH = c11VarB3.h("src");
                } else {
                    strH = null;
                }
            }
            if (strH != null) {
                strQ = k24.q(strH, "/original/", "/w300/", false);
            } else {
                strQ = null;
            }
            c11VarB4 = bx0Var.b0(".film-synopsis-text, .film-detail-synopsis");
            if (c11VarB4 != null) {
                string2 = null;
            } else {
                string2 = null;
            }
            c11VarB5 = bx0Var.b0(".film-detail-cat");
            if (c11VarB5 != null) {
                string4 = c24.p0(strD1).toString();
            }
            str6 = string4;
            if (str6 != null) {
                listP = v66.p(new Genre(str6, str6, null, 4, null));
            } else {
                listP = j21.R;
            }
            return new Movie(str3, str4, string2, str5, null, null, null, null, strQ, null, null, null, listP, null, null, null, false, 126704, null);
        }
        return obj2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return e86.b(new C02822(i, null), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People("", "", null, null, null, null, null, null, 252, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderPortalUrl
    public String getPortalUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_PORTAL_URL);
        return providerCache.length() == 0 ? portalUrl : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r8 == r0) goto L23;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r6, com.streamflixreborn.streamflix.models.Video.Type r7, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r8) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r7 = r8 instanceof com.streamflixreborn.streamflix.providers.KidrazProvider.C02831
            if (r7 == 0) goto L13
            r7 = r8
            com.streamflixreborn.streamflix.providers.KidrazProvider$getServers$1 r7 = (com.streamflixreborn.streamflix.providers.KidrazProvider.C02831) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.label = r0
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.KidrazProvider$getServers$1 r7 = new com.streamflixreborn.streamflix.providers.KidrazProvider$getServers$1
            r7.<init>(r8)
        L18:
            java.lang.Object r8 = r7.result
            tk0 r0 = defpackage.tk0.R
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2b
            defpackage.o56.d(r8)
            goto L58
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r7.L$0
            java.lang.String r6 = (java.lang.String) r6
            defpackage.o56.d(r8)
            goto L49
        L3b:
            defpackage.o56.d(r8)
            r7.L$0 = r6
            r7.label = r3
            java.lang.Object r8 = r5.initializeService(r7)
            if (r8 != r0) goto L49
            goto L57
        L49:
            com.streamflixreborn.streamflix.providers.KidrazProvider$Service r8 = com.streamflixreborn.streamflix.providers.KidrazProvider.service
            if (r8 == 0) goto L95
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r8 = r8.loadPage(r6, r7)
            if (r8 != r0) goto L58
        L57:
            return r0
        L58:
            bx0 r8 = (defpackage.bx0) r8
            java.lang.String r6 = "iframe"
            c11 r6 = r8.b0(r6)
            if (r6 == 0) goto L69
            java.lang.String r7 = "src"
            java.lang.String r6 = r6.h(r7)
            goto L6a
        L69:
            r6 = r4
        L6a:
            if (r6 == 0) goto L8d
            bq1 r7 = new bq1
            r7.<init>()
            r7.f(r4, r6)
            cq1 r7 = r7.c()
            com.streamflixreborn.streamflix.models.Video$Server r8 = new com.streamflixreborn.streamflix.models.Video$Server
            java.lang.String r7 = r7.d
            java.lang.String r0 = ""
            r1 = 0
            java.lang.String r2 = ".com"
            java.lang.String r0 = defpackage.k24.q(r7, r2, r0, r1)
            r8.<init>(r7, r0, r6)
            java.util.List r6 = defpackage.v66.p(r8)
            return r6
        L8d:
            java.lang.Exception r6 = new java.lang.Exception
            java.lang.String r7 = "Video unavailable"
            r6.<init>(r7)
            throw r6
        L95:
            java.lang.String r6 = "service"
            defpackage.xv1.q(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.KidrazProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        return new TvShow(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262143, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        C02841 c02841;
        if (qj0Var instanceof C02841) {
            c02841 = (C02841) qj0Var;
            int i = c02841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02841.label = i - Integer.MIN_VALUE;
            } else {
                c02841 = new C02841(qj0Var);
            }
        } else {
            c02841 = new C02841(qj0Var);
        }
        C02841 c02842 = c02841;
        Object objExtract$default = c02842.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02842.label;
        if (i2 == 0) {
            o56.d(objExtract$default);
            Extractor.Companion companion = Extractor.Companion;
            String src = server.getSrc();
            c02842.label = 1;
            objExtract$default = Extractor.Companion.extract$default(companion, src, null, c02842, 2, null);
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

    /* JADX WARN: Code duplicated, block: B:50:0x010d A[Catch: all -> 0x004a, Exception -> 0x006f, TryCatch #1 {Exception -> 0x006f, blocks: (B:48:0x0103, B:50:0x010d, B:53:0x0115, B:56:0x011d, B:60:0x0129, B:59:0x0125), top: B:89:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b A[Catch: all -> 0x006a, Exception -> 0x006e, TryCatch #7 {Exception -> 0x006e, all -> 0x006a, blocks: (B:22:0x0065, B:64:0x0141, B:66:0x014b, B:70:0x0154, B:29:0x007e), top: B:94:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181 A[Catch: all -> 0x004a, Exception -> 0x01ac, TRY_LEAVE, TryCatch #3 {Exception -> 0x01ac, blocks: (B:15:0x0045, B:74:0x0177, B:76:0x0181), top: B:91:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0181, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v34, types: [go2] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) throws Throwable {
        C02861 c02861;
        ?? r4;
        KidrazProvider kidrazProvider;
        KidrazProvider kidrazProvider2;
        KidrazProvider kidrazProvider3;
        boolean z2;
        go2 go2Var;
        cq1 cq1VarC;
        Service serviceBuildAddressFetcher;
        Service service2;
        c11 c11VarB0;
        String strConcat;
        String str;
        Service service3;
        c11 c11VarB1;
        String strH;
        String str2;
        tl3 tl3Var;
        if (qj0Var instanceof C02861) {
            c02861 = (C02861) qj0Var;
            int i = c02861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02861.label = i - Integer.MIN_VALUE;
            } else {
                c02861 = new C02861(qj0Var);
            }
        } else {
            c02861 = new C02861(qj0Var);
        }
        Object objLoadPage = c02861.result;
        tk0 tk0Var = tk0.R;
        ?? r5 = c02861.label;
        ?? r10 = 2;
        r10 = 2;
        try {
            try {
                try {
                    if (r5 == 0) {
                        o56.d(objLoadPage);
                        go2 changeUrlMutex2 = getChangeUrlMutex();
                        c02861.L$0 = this;
                        c02861.L$1 = changeUrlMutex2;
                        z2 = z;
                        c02861.Z$0 = z2;
                        c02861.label = 1;
                        jo2 jo2Var = (jo2) changeUrlMutex2;
                        if (jo2Var.d(c02861) != tk0Var) {
                            go2Var = jo2Var;
                            kidrazProvider3 = this;
                        }
                        return tk0Var;
                    }
                    if (r5 != 1) {
                        if (r5 == 2) {
                            Service service4 = (Service) c02861.L$2;
                            go2 go2Var2 = (go2) c02861.L$1;
                            kidrazProvider = (KidrazProvider) c02861.L$0;
                            o56.d(objLoadPage);
                            service2 = service4;
                            r4 = go2Var2;
                            try {
                                c11VarB0 = ((bx0) objLoadPage).b0("a:contains(kidraz)");
                                if (c11VarB0 != null) {
                                    strConcat = c11VarB0.h("href");
                                } else {
                                    strConcat = null;
                                }
                                if (strConcat == null && strConcat.length() != 0) {
                                    if (!k24.m(strConcat, "/", false)) {
                                        strConcat = strConcat.concat("/");
                                    }
                                    c02861.L$0 = kidrazProvider;
                                    c02861.L$1 = r4;
                                    c02861.L$2 = service2;
                                    c02861.L$3 = strConcat;
                                    c02861.label = 3;
                                    Object objLoadPage2 = service2.loadPage(strConcat, c02861);
                                    if (objLoadPage2 != tk0Var) {
                                        ?? r16 = r4;
                                        str = strConcat;
                                        objLoadPage = objLoadPage2;
                                        service3 = service2;
                                        r10 = r16;
                                        c11VarB1 = ((bx0) objLoadPage).b0("a#kidrazc");
                                        if (c11VarB1 != null) {
                                            strH = c11VarB1.h("href");
                                        } else {
                                            strH = null;
                                        }
                                        if (strH == null) {
                                            strH = "";
                                        }
                                        c02861.L$0 = kidrazProvider;
                                        c02861.L$1 = r10;
                                        c02861.L$2 = str;
                                        c02861.L$3 = null;
                                        c02861.label = 4;
                                        objLoadPage = service3.loadPageRaw(str + strH, c02861);
                                        if (objLoadPage != tk0Var) {
                                            str2 = str;
                                            r4 = r10;
                                            kidrazProvider2 = kidrazProvider;
                                            tl3Var = (tl3) objLoadPage;
                                            if (tl3Var.a.f()) {
                                                cq1 cq1Var = tl3Var.a.R.a;
                                                homePath = cq1Var.b();
                                                UserPreferences userPreferences = UserPreferences.INSTANCE;
                                                userPreferences.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_URL, cq1Var.i);
                                                userPreferences.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_LOGO, str2 + "favicon.png");
                                            }
                                            kidrazProvider3 = kidrazProvider2;
                                            r5 = r4;
                                        }
                                    }
                                    return tk0Var;
                                }
                                kidrazProvider3 = kidrazProvider;
                                r5 = r4;
                            } catch (Exception unused) {
                                kidrazProvider2 = kidrazProvider;
                            }
                            String baseUrl2 = INSTANCE.getBaseUrl();
                            xv1.f(baseUrl2, "<this>");
                            bq1 bq1Var = new bq1();
                            bq1Var.f(null, baseUrl2);
                            cq1 cq1VarC2 = bq1Var.c();
                            service = Service.Companion.build(cq1VarC2);
                            homePath = c24.S(cq1VarC2.b(), "/");
                            moviePath = "";
                            serviceInitialized = true;
                            ((jo2) r5).e(null);
                            return kidrazProvider3.getBaseUrl();
                        }
                        if (r5 != 3) {
                            if (r5 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str2 = (String) c02861.L$2;
                            r4 = (go2) c02861.L$1;
                            kidrazProvider2 = (KidrazProvider) c02861.L$0;
                            try {
                                o56.d(objLoadPage);
                                r4 = r4;
                                tl3Var = (tl3) objLoadPage;
                                if (tl3Var.a.f()) {
                                    cq1 cq1Var2 = tl3Var.a.R.a;
                                    homePath = cq1Var2.b();
                                    UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                                    userPreferences2.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_URL, cq1Var2.i);
                                    userPreferences2.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_LOGO, str2 + "favicon.png");
                                }
                            } catch (Exception unused2) {
                            }
                            kidrazProvider3 = kidrazProvider2;
                            r5 = r4;
                            String baseUrl3 = INSTANCE.getBaseUrl();
                            xv1.f(baseUrl3, "<this>");
                            bq1 bq1Var2 = new bq1();
                            bq1Var2.f(null, baseUrl3);
                            cq1 cq1VarC3 = bq1Var2.c();
                            service = Service.Companion.build(cq1VarC3);
                            homePath = c24.S(cq1VarC3.b(), "/");
                            moviePath = "";
                            serviceInitialized = true;
                            ((jo2) r5).e(null);
                            return kidrazProvider3.getBaseUrl();
                        }
                        str = (String) c02861.L$3;
                        service3 = (Service) c02861.L$2;
                        go2 go2Var3 = (go2) c02861.L$1;
                        kidrazProvider = (KidrazProvider) c02861.L$0;
                        o56.d(objLoadPage);
                        r10 = go2Var3;
                        c11VarB1 = ((bx0) objLoadPage).b0("a#kidrazc");
                        if (c11VarB1 != null) {
                            strH = c11VarB1.h("href");
                        } else {
                            strH = null;
                        }
                        if (strH == null) {
                            strH = "";
                        }
                        c02861.L$0 = kidrazProvider;
                        c02861.L$1 = r10;
                        c02861.L$2 = str;
                        c02861.L$3 = null;
                        c02861.label = 4;
                        objLoadPage = service3.loadPageRaw(str + strH, c02861);
                        if (objLoadPage != tk0Var) {
                            str2 = str;
                            r4 = r10;
                            kidrazProvider2 = kidrazProvider;
                            tl3Var = (tl3) objLoadPage;
                            if (tl3Var.a.f()) {
                                cq1 cq1Var3 = tl3Var.a.R.a;
                                homePath = cq1Var3.b();
                                UserPreferences userPreferences3 = UserPreferences.INSTANCE;
                                userPreferences3.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_URL, cq1Var3.i);
                                userPreferences3.setProviderCache(kidrazProvider2, UserPreferences.PROVIDER_LOGO, str2 + "favicon.png");
                            }
                            kidrazProvider3 = kidrazProvider2;
                            r5 = r4;
                            String baseUrl4 = INSTANCE.getBaseUrl();
                            xv1.f(baseUrl4, "<this>");
                            bq1 bq1Var3 = new bq1();
                            bq1Var3.f(null, baseUrl4);
                            cq1 cq1VarC4 = bq1Var3.c();
                            service = Service.Companion.build(cq1VarC4);
                            homePath = c24.S(cq1VarC4.b(), "/");
                            moviePath = "";
                            serviceInitialized = true;
                            ((jo2) r5).e(null);
                            return kidrazProvider3.getBaseUrl();
                        }
                        return tk0Var;
                    }
                    z2 = c02861.Z$0;
                    go2Var = (go2) c02861.L$1;
                    kidrazProvider3 = (KidrazProvider) c02861.L$0;
                    o56.d(objLoadPage);
                    if (!z2) {
                        try {
                            if (xv1.a(UserPreferences.INSTANCE.getProviderCache(kidrazProvider3, UserPreferences.PROVIDER_AUTOUPDATE), "false")) {
                                r5 = go2Var;
                            }
                            String baseUrl5 = INSTANCE.getBaseUrl();
                            xv1.f(baseUrl5, "<this>");
                            bq1 bq1Var4 = new bq1();
                            bq1Var4.f(null, baseUrl5);
                            cq1 cq1VarC5 = bq1Var4.c();
                            service = Service.Companion.build(cq1VarC5);
                            homePath = c24.S(cq1VarC5.b(), "/");
                            moviePath = "";
                            serviceInitialized = true;
                            ((jo2) r5).e(null);
                            return kidrazProvider3.getBaseUrl();
                        } catch (Throwable th) {
                            th = th;
                            r5 = go2Var;
                            ((jo2) r5).e(null);
                            throw th;
                        }
                    }
                    String strS = c24.S(cq1VarC.b(), "/");
                    c02861.L$0 = kidrazProvider3;
                    c02861.L$1 = go2Var;
                    c02861.L$2 = serviceBuildAddressFetcher;
                    c02861.label = 2;
                    objLoadPage = serviceBuildAddressFetcher.loadPage(strS, c02861);
                    if (objLoadPage != tk0Var) {
                        service2 = serviceBuildAddressFetcher;
                        r4 = go2Var;
                        kidrazProvider = kidrazProvider3;
                        c11VarB0 = ((bx0) objLoadPage).b0("a:contains(kidraz)");
                        if (c11VarB0 != null) {
                            strConcat = c11VarB0.h("href");
                        } else {
                            strConcat = null;
                        }
                        if (strConcat == null) {
                        }
                        kidrazProvider3 = kidrazProvider;
                        r5 = r4;
                        String baseUrl6 = INSTANCE.getBaseUrl();
                        xv1.f(baseUrl6, "<this>");
                        bq1 bq1Var5 = new bq1();
                        bq1Var5.f(null, baseUrl6);
                        cq1 cq1VarC6 = bq1Var5.c();
                        service = Service.Companion.build(cq1VarC6);
                        homePath = c24.S(cq1VarC6.b(), "/");
                        moviePath = "";
                        serviceInitialized = true;
                        ((jo2) r5).e(null);
                        return kidrazProvider3.getBaseUrl();
                    }
                    return tk0Var;
                } catch (Exception unused3) {
                    r4 = go2Var;
                    kidrazProvider2 = kidrazProvider3;
                }
                String portalUrl2 = INSTANCE.getPortalUrl();
                xv1.f(portalUrl2, "<this>");
                bq1 bq1Var6 = new bq1();
                bq1Var6.f(null, portalUrl2);
                cq1VarC = bq1Var6.c();
                serviceBuildAddressFetcher = Service.Companion.buildAddressFetcher(cq1VarC);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused4) {
            r4 = r10;
        } catch (Throwable th3) {
            th = th3;
            r5 = r10;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        return e86.b(new C02872(str, i, null), qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FilmResponse {
        private final List<KidrazFilm> films;
        private final Boolean hasMore;
        private final Integer total;

        public FilmResponse(List<KidrazFilm> list, Integer num, Boolean bool) {
            xv1.f(list, "films");
            this.films = list;
            this.total = num;
            this.hasMore = bool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FilmResponse copy$default(FilmResponse filmResponse, List list, Integer num, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                list = filmResponse.films;
            }
            if ((i & 2) != 0) {
                num = filmResponse.total;
            }
            if ((i & 4) != 0) {
                bool = filmResponse.hasMore;
            }
            return filmResponse.copy(list, num, bool);
        }

        public final List<KidrazFilm> component1() {
            return this.films;
        }

        public final Integer component2() {
            return this.total;
        }

        public final Boolean component3() {
            return this.hasMore;
        }

        public final FilmResponse copy(List<KidrazFilm> list, Integer num, Boolean bool) {
            xv1.f(list, "films");
            return new FilmResponse(list, num, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FilmResponse)) {
                return false;
            }
            FilmResponse filmResponse = (FilmResponse) obj;
            return xv1.a(this.films, filmResponse.films) && xv1.a(this.total, filmResponse.total) && xv1.a(this.hasMore, filmResponse.hasMore);
        }

        public final List<KidrazFilm> getFilms() {
            return this.films;
        }

        public final Boolean getHasMore() {
            return this.hasMore;
        }

        public final Integer getTotal() {
            return this.total;
        }

        public int hashCode() {
            int iHashCode = this.films.hashCode() * 31;
            Integer num = this.total;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Boolean bool = this.hasMore;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "FilmResponse(films=" + this.films + ", total=" + this.total + ", hasMore=" + this.hasMore + ")";
        }

        public /* synthetic */ FilmResponse(List list, Integer num, Boolean bool, int i, tp0 tp0Var) {
            this(list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bool);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class KidrazFilm {
        private final String cat;
        private final Boolean hd;
        private final String id;
        private final String link;
        private final String poster;
        private final String title;

        public KidrazFilm(String str, String str2, String str3, String str4, String str5, Boolean bool) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "title");
            this.id = str;
            this.title = str2;
            this.poster = str3;
            this.link = str4;
            this.cat = str5;
            this.hd = bool;
        }

        public static /* synthetic */ KidrazFilm copy$default(KidrazFilm kidrazFilm, String str, String str2, String str3, String str4, String str5, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = kidrazFilm.id;
            }
            if ((i & 2) != 0) {
                str2 = kidrazFilm.title;
            }
            if ((i & 4) != 0) {
                str3 = kidrazFilm.poster;
            }
            if ((i & 8) != 0) {
                str4 = kidrazFilm.link;
            }
            if ((i & 16) != 0) {
                str5 = kidrazFilm.cat;
            }
            if ((i & 32) != 0) {
                bool = kidrazFilm.hd;
            }
            String str6 = str5;
            Boolean bool2 = bool;
            return kidrazFilm.copy(str, str2, str3, str4, str6, bool2);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.poster;
        }

        public final String component4() {
            return this.link;
        }

        public final String component5() {
            return this.cat;
        }

        public final Boolean component6() {
            return this.hd;
        }

        public final KidrazFilm copy(String str, String str2, String str3, String str4, String str5, Boolean bool) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "title");
            return new KidrazFilm(str, str2, str3, str4, str5, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KidrazFilm)) {
                return false;
            }
            KidrazFilm kidrazFilm = (KidrazFilm) obj;
            return xv1.a(this.id, kidrazFilm.id) && xv1.a(this.title, kidrazFilm.title) && xv1.a(this.poster, kidrazFilm.poster) && xv1.a(this.link, kidrazFilm.link) && xv1.a(this.cat, kidrazFilm.cat) && xv1.a(this.hd, kidrazFilm.hd);
        }

        public final String getCat() {
            return this.cat;
        }

        public final Boolean getHd() {
            return this.hd;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLink() {
            return this.link;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iC = sc0.c(this.id.hashCode() * 31, 31, this.title);
            String str = this.poster;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.link;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cat;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.hd;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.poster;
            String str4 = this.link;
            String str5 = this.cat;
            Boolean bool = this.hd;
            StringBuilder sbT = t00.t("KidrazFilm(id=", str, ", title=", str2, ", poster=");
            sc0.u(sbT, str3, ", link=", str4, ", cat=");
            sbT.append(str5);
            sbT.append(", hd=");
            sbT.append(bool);
            sbT.append(")");
            return sbT.toString();
        }

        public /* synthetic */ KidrazFilm(String str, String str2, String str3, String str4, String str5, Boolean bool, int i, tp0 tp0Var) {
            this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : bool);
        }
    }
}
