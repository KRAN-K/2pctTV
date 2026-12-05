package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cc;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.lo2;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.net.URLDecoder;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertPathValidatorException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeWorldProvider implements Provider {
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64)";
    public static final AnimeWorldProvider INSTANCE = new AnimeWorldProvider();
    private static final String URL = "https://www.animeworld.ac";
    private static final String baseUrl = URL;
    private static final String name = "AnimeWorld";
    private static final String logo = "https://static.animeworld.ac/assets/images/favicon/android-icon-192x192.png?4";
    private static final String language = TranslateLanguage.ITALIAN;
    private static AnimeWorldService service = AnimeWorldService.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimeWorldService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean buildUnsafe$lambda$0(String str, SSLSession sSLSession) {
                return true;
            }

            public final AnimeWorldService build() {
                tt2 tt2VarA = ae3.a();
                tt2VarA.j = new lo2();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(AnimeWorldProvider.URL);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2VarE;
                return (AnimeWorldService) t00.i(r74VarF, AnimeWorldService.class, "create(...)");
            }

            public final AnimeWorldService buildUnsafe() throws NoSuchAlgorithmException, KeyManagementException {
                TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$AnimeWorldService$Companion$buildUnsafe$trustAllCerts$1
                    @Override // javax.net.ssl.X509TrustManager
                    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                        xv1.f(x509CertificateArr, "chain");
                        xv1.f(str, "authType");
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                        xv1.f(x509CertificateArr, "chain");
                        xv1.f(str, "authType");
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }
                }};
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                TrustManager trustManager = trustManagerArr[0];
                xv1.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                tt2 tt2VarA = ae3.a();
                tt2VarA.j = new lo2();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                xv1.e(socketFactory, "getSocketFactory(...)");
                tt2VarA.f(socketFactory, (X509TrustManager) trustManager);
                tt2VarA.d(new cc(0));
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(AnimeWorldProvider.URL);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (AnimeWorldService) t00.i(r74VarF, AnimeWorldService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Link {
            private final String grabber;

            /* JADX WARN: Multi-variable type inference failed */
            public Link() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Link copy$default(Link link, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = link.grabber;
                }
                return link.copy(str);
            }

            public final String component1() {
                return this.grabber;
            }

            public final Link copy(String str) {
                xv1.f(str, "grabber");
                return new Link(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Link) && xv1.a(this.grabber, ((Link) obj).grabber);
            }

            public final String getGrabber() {
                return this.grabber;
            }

            public int hashCode() {
                return this.grabber.hashCode();
            }

            public String toString() {
                return cd2.p("Link(grabber=", this.grabber, ")");
            }

            public Link(String str) {
                xv1.f(str, "grabber");
                this.grabber = str;
            }

            public /* synthetic */ Link(String str, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? "" : str);
            }
        }

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("play/{id}")
        Object getDetails(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("genre/{id}")
        Object getGenre(@tx2(TranslateLanguage.INDONESIAN) String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("api/episode/info")
        Object getLink(@me3(TranslateLanguage.INDONESIAN) String str, @me3("alt") Number number, qj0<? super Link> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("filter?type=4&sort=0")
        Object getMovies(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("filter")
        Object getPeople(@me3("studio") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("filter?type=0&sort=0")
        Object getTvSeries(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({AnimeWorldProvider.USER_AGENT})
        @mg1("search")
        Object search(@me3(encoded = true, value = "keyword") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {500}, m = "getEpisodesBySeason")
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
            return AnimeWorldProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {546}, m = "getGenre")
    public static final class C00871 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00871(qj0<? super C00871> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {65}, m = "getHome")
    public static final class C00881 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00881(qj0<? super C00881> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {317}, m = "getMovie")
    public static final class C00891 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00891(qj0<? super C00891> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {268}, m = "getMovies")
    public static final class C00901 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00901(qj0<? super C00901> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {596}, m = "getPeople")
    public static final class C00911 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00911(qj0<? super C00911> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {646}, m = "getServers")
    public static final class C00921 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00921(qj0<? super C00921> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {399}, m = "getTvShow")
    public static final class C00931 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00931(qj0<? super C00931> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {292}, m = "getTvShows")
    public static final class C00941 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00941(qj0<? super C00941> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {678, 681}, m = "getVideo")
    public static final class C00951 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00951(qj0<? super C00951> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {215, 229}, m = "search")
    public static final class C00961 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00961(qj0<? super C00961> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.search(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeWorldProvider$withSslFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider", f = "AnimeWorldProvider.kt", l = {54, 59}, m = "withSslFallback")
    public static final class C00971<T> extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00971(qj0<? super C00971> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeWorldProvider.this.withSslFallback(null, this);
        }
    }

    private AnimeWorldProvider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getCookieValue(bx0 bx0Var) {
        String strGroup;
        f11 f11VarA0 = bx0Var.a0("script");
        c11 c11Var = f11VarA0.isEmpty() ? null : (c11) f11VarA0.get(0);
        String strR = c11Var != null ? c11Var.R() : null;
        if (strR != null) {
            Matcher matcher = Pattern.compile("document\\.cookie\\s*=\\s*\"([^\";]+)").matcher(strR);
            return (!matcher.find() || (strGroup = matcher.group(1)) == null) ? "" : strGroup;
        }
        return "";
    }

    private final void rebuildServiceUnsafe() {
        service = AnimeWorldService.Companion.buildUnsafe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072 A[PHI: r7
  0x0072: PHI (r7v7 java.lang.Object) = (r7v6 java.lang.Object), (r7v1 java.lang.Object) binds: [B:34:0x006f, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object withSslFallback(rf1 rf1Var, qj0<? super T> qj0Var) throws Exception {
        C00971 c00971;
        AnimeWorldProvider animeWorldProvider;
        if (qj0Var instanceof C00971) {
            c00971 = (C00971) qj0Var;
            int i = c00971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00971.label = i - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(qj0Var);
            }
        } else {
            c00971 = new C00971(qj0Var);
        }
        Object objInvoke = c00971.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00971.label;
        if (i2 == 0) {
            o56.d(objInvoke);
            try {
                AnimeWorldService animeWorldService = service;
                c00971.L$0 = this;
                c00971.L$1 = rf1Var;
                c00971.label = 1;
                Object objInvoke2 = rf1Var.invoke(animeWorldService, c00971);
                if (objInvoke2 == tk0Var) {
                    return tk0Var;
                }
                return objInvoke2;
            } catch (Exception e) {
                e = e;
                animeWorldProvider = this;
                if (e instanceof SSLHandshakeException) {
                }
                animeWorldProvider.rebuildServiceUnsafe();
                AnimeWorldService animeWorldService2 = service;
                c00971.L$0 = null;
                c00971.L$1 = null;
                c00971.label = 2;
                objInvoke = rf1Var.invoke(animeWorldService2, c00971);
                if (objInvoke != tk0Var) {
                    return objInvoke;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objInvoke);
                return objInvoke;
            }
            rf1Var = (rf1) c00971.L$1;
            animeWorldProvider = (AnimeWorldProvider) c00971.L$0;
            try {
                o56.d(objInvoke);
                return objInvoke;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if ((e instanceof SSLHandshakeException) && !(e instanceof CertPathValidatorException)) {
            throw e;
        }
        animeWorldProvider.rebuildServiceUnsafe();
        AnimeWorldService animeWorldService3 = service;
        c00971.L$0 = null;
        c00971.L$1 = null;
        c00971.label = 2;
        objInvoke = rf1Var.invoke(animeWorldService3, c00971);
        if (objInvoke != tk0Var) {
            return tk0Var;
        }
        return objInvoke;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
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
            List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
            String str4 = (String) listA0.get(0);
            String str5 = listA0.size() > 1 ? (String) listA0.get(1) : "";
            AnimeWorldService animeWorldService = service;
            anonymousClass1.L$0 = str4;
            anonymousClass1.L$1 = str5;
            anonymousClass1.label = 1;
            Object details = animeWorldService.getDetails(str4, anonymousClass1);
            if (details == tk0Var) {
                return tk0Var;
            }
            str2 = str5;
            obj = details;
            str3 = str4;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$1;
            str3 = (String) anonymousClass1.L$0;
            o56.d(obj);
        }
        bx0 bx0Var = (bx0) obj;
        f11 f11VarA0 = bx0Var.a0((!xv1.a(str2, "") ? cd2.p("#animeId > div.widget-body > div[data-id=\"9\"] ul.episodes.range[data-range-id=\"", str2, "\"]") : "#animeId > div.widget-body > div[data-id=\"9\"]") + " a");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            f11 f11Var = f11VarA0;
            c11 c11Var = (c11) obj2;
            String strF = sc0.f(str3, "/", c11Var.h("data-episode-id"));
            String strD0 = c11Var.d0();
            xv1.e(strD0, "text(...)");
            Integer numK = j24.k(c24.l0(c24.l0(strD0, "-"), "."));
            arrayList.add(new Episode(strF, numK != null ? numK.intValue() : 0, c11Var.d0(), null, null, null, null, null, 248, null));
            f11VarA0 = f11Var;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        f11 f11VarA1 = bx0Var.a0((!xv1.a(str2, "") ? cd2.p("#animeId > div.widget-body > div[data-id=\"8\"] ul.episodes.range[data-range-id=\"", str2, "\"]") : "#animeId > div.widget-body > div[data-id=\"8\"]") + " a");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = f11VarA1.get(i4);
            i4++;
            c11 c11Var2 = (c11) obj3;
            String strF2 = sc0.f(str3, "/", c11Var2.h("data-episode-id"));
            String strD1 = c11Var2.d0();
            xv1.e(strD1, "text(...)");
            Integer numK2 = j24.k(c24.l0(c24.l0(strD1, "-"), "."));
            arrayList2.add(new Episode(strF2, numK2 != null ? numK2.intValue() : 0, c11Var2.d0(), null, null, null, null, null, 248, null));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r1 > ((r6 == null || (r6 = r6.d0()) == null) ? 0 : java.lang.Integer.parseInt(r6))) goto L29;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGenre(java.lang.String r33, int r34, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Genre> r35) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeWorldProvider.getGenre(java.lang.String, int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) throws Exception {
        C00881 c00881;
        String str;
        String title;
        String strH;
        String title2;
        String strH2;
        String title3;
        String strH3;
        String strH4;
        if (qj0Var instanceof C00881) {
            c00881 = (C00881) qj0Var;
            int i = c00881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00881.label = i - Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(qj0Var);
            }
        } else {
            c00881 = new C00881(qj0Var);
        }
        Object objWithSslFallback = c00881.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00881.label;
        if (i2 == 0) {
            o56.d(objWithSslFallback);
            AnimeWorldProvider$getHome$document$1 animeWorldProvider$getHome$document$1 = new AnimeWorldProvider$getHome$document$1(null);
            c00881.label = 1;
            objWithSslFallback = withSslFallback(animeWorldProvider$getHome$document$1, c00881);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objWithSslFallback);
        }
        bx0 bx0Var = (bx0) objWithSslFallback;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = bx0Var.a0("#swiper-container > div.swiper-wrapper div.swiper-slide");
        String str2 = "select(...)";
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            str = "";
            if (i3 >= size) {
                break;
            }
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a");
            String strH0 = (c11VarB0 == null || (strH4 = c11VarB0.h("href")) == null) ? "" : c24.h0(strH4, "/");
            c11 c11VarB1 = c11Var.b0("a");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str3 = strD0 == null ? "" : strD0;
            c11 c11VarB2 = c11Var.b0("p");
            String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
            String strH5 = c11Var.h("style");
            xv1.e(strH5, "attr(...)");
            String strF0 = c24.f0(strH5, "url(", strH5);
            arrayList2.add(new TvShow(strH0, str3, strD1, null, null, null, null, null, null, c24.i0(strF0, ")", strF0), null, null, null, null, null, null, null, false, 261624, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            if (hashSet.add(((TvShow) obj2).getTitle())) {
                arrayList3.add(obj2);
            }
        }
        arrayList.add(new Category("", arrayList3));
        f11 f11VarA1 = bx0Var.a0("#main div.widget.hotnew > div.widget-body > div:nth-child(4)");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA1, 10));
        int size3 = f11VarA1.size();
        int i5 = 0;
        while (true) {
            String str4 = "Movie";
            String str5 = "a.name";
            String str6 = str;
            String str7 = "div.item";
            if (i5 >= size3) {
                arrayList.addAll(arrayList4);
                f11 f11VarA2 = bx0Var.a0("#main div.widget.hotnew > div.widget-body > div:nth-child(3)");
                xv1.e(f11VarA2, "select(...)");
                ArrayList arrayList5 = new ArrayList(kc0.B(f11VarA2, 10));
                int size4 = f11VarA2.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj3 = f11VarA2.get(i6);
                    int i7 = i6 + 1;
                    f11 f11Var = f11VarA2;
                    f11 f11VarA3 = ((c11) obj3).a0(str7);
                    xv1.e(f11VarA3, "select(...)");
                    int i8 = size4;
                    String str8 = str7;
                    ArrayList arrayList6 = new ArrayList(kc0.B(f11VarA3, 10));
                    int size5 = f11VarA3.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj4 = f11VarA3.get(i9);
                        i9++;
                        f11 f11Var2 = f11VarA3;
                        c11 c11Var2 = (c11) obj4;
                        int i10 = size5;
                        c11 c11VarB3 = c11Var2.b0("a");
                        String strH1 = (c11VarB3 == null || (strH2 = c11VarB3.h("href")) == null) ? str6 : c24.h0(c24.l0(strH2, "/"), "/");
                        c11 c11VarB4 = c11Var2.b0("a.name");
                        String strD2 = c11VarB4 != null ? c11VarB4.d0() : null;
                        String str9 = strD2 == null ? str6 : strD2;
                        c11 c11VarB5 = c11Var2.b0("img");
                        String strH6 = c11VarB5 != null ? c11VarB5.h("src") : null;
                        c11 c11VarB6 = c11Var2.b0("div.status > div.movie");
                        arrayList6.add(xv1.a(c11VarB6 != null ? c11VarB6.d0() : null, str4) ? new Movie(strH1, str9, null, null, null, null, null, null, strH6, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strH1, str9, null, null, null, null, null, null, strH6, null, null, null, null, null, null, null, null, false, 261884, null));
                        size5 = i10;
                        f11VarA3 = f11Var2;
                    }
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList7 = new ArrayList();
                    int size6 = arrayList6.size();
                    String str10 = str4;
                    int i11 = 0;
                    while (i11 < size6) {
                        int i12 = size6;
                        Object obj5 = arrayList6.get(i11);
                        int i13 = i11 + 1;
                        ArrayList arrayList8 = arrayList6;
                        Show show = (Show) obj5;
                        if (show instanceof Movie) {
                            title2 = ((Movie) show).getTitle();
                        } else {
                            if (!(show instanceof TvShow)) {
                                throw new ke0();
                            }
                            title2 = ((TvShow) show).getTitle();
                        }
                        if (hashSet2.add(title2)) {
                            arrayList7.add(obj5);
                        }
                        size6 = i12;
                        arrayList6 = arrayList8;
                        i11 = i13;
                    }
                    arrayList5.add(new Category("Ultimi episodi (Doppiati)", arrayList7));
                    size4 = i8;
                    f11VarA2 = f11Var;
                    i6 = i7;
                    str7 = str8;
                    str4 = str10;
                }
                String str11 = str4;
                String str12 = str7;
                arrayList.addAll(arrayList5);
                f11 f11VarA4 = bx0Var.a0("#main div.widget.hotnew > div.widget-body > div:nth-child(2)");
                xv1.e(f11VarA4, "select(...)");
                ArrayList arrayList9 = new ArrayList(kc0.B(f11VarA4, 10));
                int size7 = f11VarA4.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj6 = f11VarA4.get(i14);
                    i14++;
                    String str13 = str12;
                    f11 f11VarA5 = ((c11) obj6).a0(str13);
                    xv1.e(f11VarA5, str2);
                    f11 f11Var3 = f11VarA4;
                    String str14 = str2;
                    ArrayList arrayList10 = new ArrayList(kc0.B(f11VarA5, 10));
                    int size8 = f11VarA5.size();
                    int i15 = 0;
                    while (i15 < size8) {
                        Object obj7 = f11VarA5.get(i15);
                        int i16 = i15 + 1;
                        c11 c11Var3 = (c11) obj7;
                        int i17 = size8;
                        c11 c11VarB7 = c11Var3.b0("a");
                        String strH7 = (c11VarB7 == null || (strH = c11VarB7.h("href")) == null) ? str6 : c24.h0(c24.l0(strH, "/"), "/");
                        c11 c11VarB8 = c11Var3.b0(str5);
                        String strD3 = c11VarB8 != null ? c11VarB8.d0() : null;
                        String str15 = strD3 == null ? str6 : strD3;
                        c11 c11VarB9 = c11Var3.b0("img");
                        String strH8 = c11VarB9 != null ? c11VarB9.h("src") : null;
                        c11 c11VarB10 = c11Var3.b0("div.status > div.movie");
                        String str16 = str11;
                        arrayList10.add(xv1.a(c11VarB10 != null ? c11VarB10.d0() : null, str16) ? new Movie(strH7, str15, null, null, null, null, null, null, strH8, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strH7, str15, null, null, null, null, null, null, strH8, null, null, null, null, null, null, null, null, false, 261884, null));
                        str11 = str16;
                        size8 = i17;
                        i15 = i16;
                    }
                    HashSet hashSet3 = new HashSet();
                    ArrayList arrayList11 = new ArrayList();
                    String str17 = str5;
                    int size9 = arrayList10.size();
                    int i18 = 0;
                    while (i18 < size9) {
                        int i19 = size9;
                        Object obj8 = arrayList10.get(i18);
                        int i20 = i18 + 1;
                        Show show2 = (Show) obj8;
                        int i21 = size7;
                        if (show2 instanceof Movie) {
                            title = ((Movie) show2).getTitle();
                        } else {
                            if (!(show2 instanceof TvShow)) {
                                throw new ke0();
                            }
                            title = ((TvShow) show2).getTitle();
                        }
                        if (hashSet3.add(title)) {
                            arrayList11.add(obj8);
                        }
                        size9 = i19;
                        i18 = i20;
                        size7 = i21;
                    }
                    arrayList9.add(new Category("Ultimi episodi (Sottotitolati)", arrayList11));
                    str12 = str13;
                    str2 = str14;
                    f11VarA4 = f11Var3;
                    str5 = str17;
                }
                arrayList.addAll(arrayList9);
                return arrayList;
            }
            Object obj9 = f11VarA1.get(i5);
            int i22 = i5 + 1;
            f11 f11Var4 = f11VarA1;
            f11 f11VarA6 = ((c11) obj9).a0("div.item");
            xv1.e(f11VarA6, "select(...)");
            int i23 = size3;
            ArrayList arrayList12 = new ArrayList(kc0.B(f11VarA6, 10));
            int size10 = f11VarA6.size();
            int i24 = 0;
            while (i24 < size10) {
                Object obj10 = f11VarA6.get(i24);
                i24++;
                f11 f11Var5 = f11VarA6;
                c11 c11Var4 = (c11) obj10;
                int i25 = size10;
                c11 c11VarB11 = c11Var4.b0("a");
                String strH9 = (c11VarB11 == null || (strH3 = c11VarB11.h("href")) == null) ? str6 : c24.h0(c24.l0(strH3, "/"), "/");
                c11 c11VarB12 = c11Var4.b0("a.name");
                String strD4 = c11VarB12 != null ? c11VarB12.d0() : null;
                String str18 = strD4 == null ? str6 : strD4;
                c11 c11VarB13 = c11Var4.b0("img");
                String strH10 = c11VarB13 != null ? c11VarB13.h("src") : null;
                c11 c11VarB14 = c11Var4.b0("div.status > div.movie");
                arrayList12.add(xv1.a(c11VarB14 != null ? c11VarB14.d0() : null, "Movie") ? new Movie(strH9, str18, null, null, null, null, null, null, strH10, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strH9, str18, null, null, null, null, null, null, strH10, null, null, null, null, null, null, null, null, false, 261884, null));
                size10 = i25;
                f11VarA6 = f11Var5;
            }
            HashSet hashSet4 = new HashSet();
            ArrayList arrayList13 = new ArrayList();
            int size11 = arrayList12.size();
            int i26 = 0;
            while (i26 < size11) {
                Object obj11 = arrayList12.get(i26);
                i26++;
                Show show3 = (Show) obj11;
                if (show3 instanceof Movie) {
                    title3 = ((Movie) show3).getTitle();
                } else {
                    if (!(show3 instanceof TvShow)) {
                        throw new ke0();
                    }
                    title3 = ((TvShow) show3).getTitle();
                }
                if (hashSet4.add(title3)) {
                    arrayList13.add(obj11);
                }
            }
            arrayList4.add(new Category("Tendenze", arrayList13));
            str = str6;
            size3 = i23;
            f11VarA1 = f11Var4;
            i5 = i22;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:113:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x030d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        C00891 c00891;
        String str2;
        Integer num;
        Object obj;
        f11 f11Var;
        Integer numK;
        c11 c11VarB0;
        String strH;
        c11 c11VarB1;
        String strI0;
        AppAdapter.Item tvShow;
        String strD0;
        String strH2;
        String strH3;
        String strH4;
        String str3 = str;
        if (qj0Var instanceof C00891) {
            c00891 = (C00891) qj0Var;
            int i = c00891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00891.label = i - Integer.MIN_VALUE;
            } else {
                c00891 = new C00891(qj0Var);
            }
        } else {
            c00891 = new C00891(qj0Var);
        }
        Object objWithSslFallback = c00891.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00891.label;
        if (i2 == 0) {
            o56.d(objWithSslFallback);
            AnimeWorldProvider$getMovie$document$1 animeWorldProvider$getMovie$document$1 = new AnimeWorldProvider$getMovie$document$1(str3, null);
            c00891.L$0 = this;
            c00891.L$1 = str3;
            c00891.label = 1;
            objWithSslFallback = withSslFallback(animeWorldProvider$getMovie$document$1, c00891);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c00891.L$1;
            o56.d(objWithSslFallback);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) objWithSslFallback;
        c11 c11VarB2 = bx0Var.b0("#anime-title");
        String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
        if (strD1 == null) {
            strD1 = "errore";
        }
        String str5 = strD1;
        c11 c11VarB3 = bx0Var.b0("#main div.widget.info div.info div.desc > div.long");
        String strD2 = c11VarB3 != null ? c11VarB3.d0() : null;
        if (strD2 == null || strD2.length() <= 0) {
            c11 c11VarB4 = bx0Var.b0("#main div.widget.info div.info div.desc");
            if (c11VarB4 != null) {
                strD2 = c11VarB4.d0();
                str2 = strD2;
            } else {
                str2 = null;
            }
        } else {
            str2 = strD2;
        }
        String strL = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(6)").l();
        xv1.e(strL, "text(...)");
        String strH0 = c24.h0(strL, " ");
        String strL2 = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(2) > dd:nth-child(4)").l();
        if (strL2 != null) {
            Integer numK2 = j24.k(c24.i0(strL2, "h", strL2));
            int iIntValue = numK2 != null ? numK2.intValue() : 0;
            Integer numK3 = j24.k(c24.h0(c24.l0(strL2, " min"), " "));
            int iIntValue2 = (iIntValue * 60) + (numK3 != null ? numK3.intValue() : 0);
            num = iIntValue2 != 0 ? new Integer(iIntValue2) : null;
        } else {
            num = null;
        }
        f11 f11VarA0 = bx0Var.a0("#controls div.trailer.control");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i3);
            i3++;
            strH4 = ((c11) obj).h("data-url");
            xv1.e(strH4, "attr(...)");
        } while (!c24.w(strH4, "youtube", false));
        c11 c11Var = (c11) obj;
        String str6 = "/";
        String strConcat = (c11Var == null || (strH3 = c11Var.h("data-url")) == null) ? null : "https://www.youtube.com/watch?v=".concat(c24.h0(strH3, "/"));
        String strL3 = bx0Var.a0(".rating #average-vote").l();
        xv1.e(strL3, "text(...)");
        Double dG = i24.g(strL3);
        c11 c11VarB5 = bx0Var.b0("#thumbnail-watch > img");
        String strH5 = c11VarB5 != null ? c11VarB5.h("src") : null;
        f11 f11VarI = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(12)").i("a");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarI, 10));
        int size2 = f11VarI.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = f11VarI.get(i4);
            i4++;
            f11 f11Var2 = f11VarI;
            c11 c11Var2 = (c11) obj2;
            String strH6 = c11Var2.h("href");
            xv1.e(strH6, "attr(...)");
            String strF0 = c24.f0(strH6, "/genre/", strH6);
            String strD3 = c11Var2.d0();
            xv1.e(strD3, "text(...)");
            arrayList.add(new Genre(strF0, strD3, null, 4, null));
            f11VarI = f11Var2;
        }
        f11 f11VarI2 = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(10) > a").i("a");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarI2, 10));
        int size3 = f11VarI2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = f11VarI2.get(i5);
            i5++;
            f11 f11Var3 = f11VarI2;
            c11 c11Var3 = (c11) obj3;
            int i6 = size3;
            String strH7 = c11Var3.h("href");
            xv1.e(strH7, "attr(...)");
            arrayList2.add(new People(c24.h0(strH7, "="), t00.z("Studio: ", c11Var3.d0()), null, null, null, null, null, null, 252, null));
            size3 = i6;
            f11VarI2 = f11Var3;
        }
        ArrayList arrayList3 = new ArrayList();
        int size4 = arrayList2.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj4 = arrayList2.get(i7);
            i7++;
            if (((People) obj4).getName().length() > 0) {
                arrayList3.add(obj4);
            }
        }
        f11 f11VarI3 = bx0Var.a0("#sidebar > div > div.related").i("div.item");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarI3, 10));
        int size5 = f11VarI3.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj5 = f11VarI3.get(i8);
            i8++;
            c11 c11Var4 = (c11) obj5;
            ArrayList arrayList5 = arrayList3;
            c11 c11VarB6 = c11Var4.b0("a");
            String strH1 = (c11VarB6 == null || (strH2 = c11VarB6.h("href")) == null) ? "" : c24.h0(strH2, str6);
            c11 c11VarB7 = c11Var4.b0("a");
            String strD4 = c11VarB7 != null ? c11VarB7.d0() : null;
            String str7 = strD4 == null ? "" : strD4;
            c11 c11VarB8 = c11Var4.b0("p");
            String str8 = str6;
            if (c11VarB8 != null) {
                String strD5 = c11VarB8.d0();
                f11Var = f11VarI3;
                if (strD5 != null) {
                    String strL0 = c24.l0(strD5, "- ");
                    numK = j24.k(c24.i0(strL0, "min", strL0));
                }
                c11VarB0 = c11Var4.b0("img");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h("src");
                } else {
                    strH = null;
                }
                c11VarB1 = c11Var4.b0("p");
                if (c11VarB1 != null || (strD0 = c11VarB1.d0()) == null) {
                    strI0 = null;
                } else {
                    strI0 = c24.i0(strD0, " ", strD0);
                }
                if (xv1.a(strI0, "Movie")) {
                    tvShow = new Movie(strH1, str7, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, false, 130796, null);
                } else {
                    tvShow = new TvShow(strH1, str7, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261868, null);
                }
                arrayList4.add(tvShow);
                str6 = str8;
                f11VarI3 = f11Var;
                arrayList3 = arrayList5;
            } else {
                f11Var = f11VarI3;
            }
            numK = null;
            c11VarB0 = c11Var4.b0("img");
            if (c11VarB0 != null) {
                strH = c11VarB0.h("src");
            } else {
                strH = null;
            }
            c11VarB1 = c11Var4.b0("p");
            if (c11VarB1 != null) {
                strI0 = null;
            } else {
                strI0 = null;
            }
            if (xv1.a(strI0, "Movie")) {
                tvShow = new Movie(strH1, str7, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, false, 130796, null);
            } else {
                tvShow = new TvShow(strH1, str7, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261868, null);
            }
            arrayList4.add(tvShow);
            str6 = str8;
            f11VarI3 = f11Var;
            arrayList3 = arrayList5;
        }
        return new Movie(str4, str5, str2, strH0, num, strConcat, null, dG, strH5, null, null, null, arrayList, null, arrayList3, arrayList4, false, 77376, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r1 > ((r4 == null || (r4 = r4.d0()) == null) ? 0 : java.lang.Integer.parseInt(r4))) goto L28;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r29, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r30) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeWorldProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        if (r1 > ((r7 == null || (r7 = r7.d0()) == null) ? 0 : java.lang.Integer.parseInt(r7))) goto L29;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getPeople(java.lang.String r34, int r35, defpackage.qj0<? super com.streamflixreborn.streamflix.models.People> r36) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeWorldProvider.getPeople(java.lang.String, int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) throws Exception {
        C00921 c00921;
        List listA0;
        String strH;
        String str2;
        String str3;
        if (qj0Var instanceof C00921) {
            c00921 = (C00921) qj0Var;
            int i = c00921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00921.label = i - Integer.MIN_VALUE;
            } else {
                c00921 = new C00921(qj0Var);
            }
        } else {
            c00921 = new C00921(qj0Var);
        }
        Object objWithSslFallback = c00921.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00921.label;
        int i3 = 0;
        if (i2 == 0) {
            o56.d(objWithSslFallback);
            listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
            AnimeWorldProvider$getServers$document$1 animeWorldProvider$getServers$document$1 = new AnimeWorldProvider$getServers$document$1((String) listA0.get(0), null);
            c00921.L$0 = type;
            c00921.L$1 = listA0;
            c00921.label = 1;
            objWithSslFallback = withSslFallback(animeWorldProvider$getServers$document$1, c00921);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listA0 = (List) c00921.L$1;
            type = (Video.Type) c00921.L$0;
            o56.d(objWithSslFallback);
        }
        bx0 bx0Var = (bx0) objWithSslFallback;
        if (type instanceof Video.Type.Movie) {
            f11 f11VarA0 = bx0Var.a0("#animeId > div.widget-body > div[data-id=\"9\"] a");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var = (c11) ic0.V(f11VarA0);
            strH = c11Var != null ? c11Var.h("data-episode-id") : null;
            if (strH == null) {
                strH = "";
            }
            if (strH.equals("")) {
                f11 f11VarA1 = bx0Var.a0("#animeId > div.widget-body > div[data-id=\"8\"] a");
                xv1.e(f11VarA1, "select(...)");
                c11 c11Var2 = (c11) ic0.V(f11VarA1);
                strH = c11Var2 != null ? c11Var2.h("data-episode-id") : null;
                if (strH == null) {
                    strH = "";
                }
            }
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            if (listA0.size() > 1) {
                strH = (String) listA0.get(1);
            } else {
                strH = "";
            }
        }
        f11 f11VarA2 = bx0Var.a0("#animeId div.widget-body div.server");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA2, 10));
        int size = f11VarA2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA2.get(i4);
            i4++;
            c11 c11Var3 = (c11) obj;
            c11 c11VarB0 = c11Var3.b0("a[data-episode-id=\"" + strH + "\"]");
            String strH2 = c11VarB0 != null ? c11VarB0.h("data-id") : null;
            if (strH2 == null) {
                strH2 = "";
            }
            String strH3 = c11Var3.h("data-id");
            if (xv1.a(strH3, "9")) {
                str3 = "AnimeWorld Server";
            } else {
                if (xv1.a(strH3, "8")) {
                    str3 = "Streamtape";
                } else {
                    str2 = "";
                }
                arrayList.add(new Video.Server(strH2, str2, null, 4, null));
            }
            str2 = str3;
            arrayList.add(new Video.Server(strH2, str2, null, 4, null));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((Video.Server) obj2).getId().length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:113:0x030a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x033a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Exception {
        C00931 c00931;
        String str2;
        Integer num;
        Object obj;
        f11 f11Var;
        Integer numK;
        c11 c11VarB0;
        String strH;
        c11 c11VarB1;
        String strI0;
        AppAdapter.Item tvShow;
        String strD0;
        String strH2;
        String strH3;
        String str3 = str;
        if (qj0Var instanceof C00931) {
            c00931 = (C00931) qj0Var;
            int i = c00931.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00931.label = i - Integer.MIN_VALUE;
            } else {
                c00931 = new C00931(qj0Var);
            }
        } else {
            c00931 = new C00931(qj0Var);
        }
        Object objWithSslFallback = c00931.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00931.label;
        if (i2 == 0) {
            o56.d(objWithSslFallback);
            AnimeWorldProvider$getTvShow$document$1 animeWorldProvider$getTvShow$document$1 = new AnimeWorldProvider$getTvShow$document$1(str3, null);
            c00931.L$0 = this;
            c00931.L$1 = str3;
            c00931.label = 1;
            objWithSslFallback = withSslFallback(animeWorldProvider$getTvShow$document$1, c00931);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c00931.L$1;
            o56.d(objWithSslFallback);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) objWithSslFallback;
        c11 c11VarB2 = bx0Var.b0("#anime-title");
        String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
        if (strD1 == null) {
            strD1 = "errore";
        }
        String str5 = strD1;
        c11 c11VarB3 = bx0Var.b0("#main div.widget.info div.info div.desc > div.long");
        String strD2 = c11VarB3 != null ? c11VarB3.d0() : null;
        if (strD2 == null || strD2.length() <= 0) {
            c11 c11VarB4 = bx0Var.b0("#main div.widget.info div.info div.desc");
            if (c11VarB4 != null) {
                strD2 = c11VarB4.d0();
                str2 = strD2;
            } else {
                str2 = null;
            }
        } else {
            str2 = strD2;
        }
        String strL = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(6)").l();
        xv1.e(strL, "text(...)");
        String strH0 = c24.h0(strL, " ");
        String strL2 = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(2) > dd:nth-child(4)").l();
        if (strL2 != null) {
            Integer numK2 = j24.k(c24.i0(strL2, "h", strL2));
            int iIntValue = numK2 != null ? numK2.intValue() : 0;
            Integer numK3 = j24.k(c24.h0(c24.l0(strL2, " min"), " "));
            int iIntValue2 = (iIntValue * 60) + (numK3 != null ? numK3.intValue() : 0);
            num = iIntValue2 != 0 ? new Integer(iIntValue2) : null;
        } else {
            num = null;
        }
        f11 f11VarA0 = bx0Var.a0("#controls div.trailer.control");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i3);
            i3++;
            String strH4 = ((c11) obj).h("data-url");
            xv1.e(strH4, "attr(...)");
            f11 f11Var2 = f11VarA0;
            if (c24.w(strH4, "youtube", false)) {
                break;
            }
            f11VarA0 = f11Var2;
        }
        c11 c11Var = (c11) obj;
        String strConcat = (c11Var == null || (strH3 = c11Var.h("data-url")) == null) ? null : "https://www.youtube.com/watch?v=".concat(c24.h0(strH3, "/"));
        String strL3 = bx0Var.a0(".rating #average-vote").l();
        xv1.e(strL3, "text(...)");
        Double dG = i24.g(strL3);
        c11 c11VarB5 = bx0Var.b0("#thumbnail-watch > img");
        String strH5 = c11VarB5 != null ? c11VarB5.h("src") : null;
        String str6 = "a";
        f11 f11VarI = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(12)").i("a");
        String str7 = str2;
        ArrayList arrayList = new ArrayList(kc0.B(f11VarI, 10));
        int size2 = f11VarI.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = f11VarI.get(i4);
            i4++;
            f11 f11Var3 = f11VarI;
            c11 c11Var2 = (c11) obj2;
            String strH6 = c11Var2.h("href");
            xv1.e(strH6, "attr(...)");
            String strF0 = c24.f0(strH6, "/genre/", strH6);
            String strD3 = c11Var2.d0();
            xv1.e(strD3, "text(...)");
            arrayList.add(new Genre(strF0, strD3, null, 4, null));
            f11VarI = f11Var3;
        }
        f11 f11VarI2 = bx0Var.a0("#main div.widget.info div.info > div.row > dl:nth-child(1) > dd:nth-child(10) > a").i("a");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarI2, 10));
        int size3 = f11VarI2.size();
        int i5 = 0;
        while (i5 < size3) {
            ArrayList arrayList3 = arrayList;
            c11 c11Var3 = (c11) f11VarI2.get(i5);
            f11 f11Var4 = f11VarI2;
            String strH7 = c11Var3.h("href");
            xv1.e(strH7, "attr(...)");
            String strDecode = URLDecoder.decode(c24.h0(strH7, "="), "UTF-8");
            xv1.e(strDecode, "decode(...)");
            String strH8 = c11Var3.h("href");
            xv1.e(strH8, "attr(...)");
            String strDecode2 = URLDecoder.decode(c24.h0(strH8, "="), "UTF-8");
            xv1.e(strDecode2, "decode(...)");
            arrayList2.add(new People(strDecode, strDecode2, null, null, null, null, null, null, 252, null));
            f11VarI2 = f11Var4;
            arrayList = arrayList3;
            size3 = size3;
            i5++;
            num = num;
        }
        ArrayList arrayList4 = arrayList;
        Integer num2 = num;
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList2.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj3 = arrayList2.get(i6);
            i6++;
            if (((People) obj3).getName().length() > 0) {
                arrayList5.add(obj3);
            }
        }
        f11 f11VarI3 = bx0Var.a0("#sidebar > div > div.related").i("div.item");
        ArrayList arrayList6 = new ArrayList(kc0.B(f11VarI3, 10));
        int size5 = f11VarI3.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj4 = f11VarI3.get(i7);
            i7++;
            c11 c11Var4 = (c11) obj4;
            ArrayList arrayList7 = arrayList5;
            c11 c11VarB6 = c11Var4.b0(str6);
            String strH1 = (c11VarB6 == null || (strH2 = c11VarB6.h("href")) == null) ? "" : c24.h0(strH2, "/");
            c11 c11VarB7 = c11Var4.b0(str6);
            String strD4 = c11VarB7 != null ? c11VarB7.d0() : null;
            String str8 = strD4 == null ? "" : strD4;
            c11 c11VarB8 = c11Var4.b0("p");
            String str9 = str6;
            if (c11VarB8 != null) {
                String strD5 = c11VarB8.d0();
                f11Var = f11VarI3;
                if (strD5 != null) {
                    String strL0 = c24.l0(strD5, "- ");
                    numK = j24.k(c24.i0(strL0, "min", strL0));
                }
                c11VarB0 = c11Var4.b0("img");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h("src");
                } else {
                    strH = null;
                }
                c11VarB1 = c11Var4.b0("p");
                if (c11VarB1 != null || (strD0 = c11VarB1.d0()) == null) {
                    strI0 = null;
                } else {
                    strI0 = c24.i0(strD0, " ", strD0);
                }
                if (xv1.a(strI0, "Movie")) {
                    tvShow = new Movie(strH1, str8, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, false, 130796, null);
                } else {
                    tvShow = new TvShow(strH1, str8, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261868, null);
                }
                arrayList6.add(tvShow);
                arrayList5 = arrayList7;
                f11VarI3 = f11Var;
                str6 = str9;
            } else {
                f11Var = f11VarI3;
            }
            numK = null;
            c11VarB0 = c11Var4.b0("img");
            if (c11VarB0 != null) {
                strH = c11VarB0.h("src");
            } else {
                strH = null;
            }
            c11VarB1 = c11Var4.b0("p");
            if (c11VarB1 != null) {
                strI0 = null;
            } else {
                strI0 = null;
            }
            if (xv1.a(strI0, "Movie")) {
                tvShow = new Movie(strH1, str8, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, false, 130796, null);
            } else {
                tvShow = new TvShow(strH1, str8, null, null, numK, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261868, null);
            }
            arrayList6.add(tvShow);
            arrayList5 = arrayList7;
            f11VarI3 = f11Var;
            str6 = str9;
        }
        ArrayList arrayList8 = arrayList5;
        f11 f11VarA1 = bx0Var.a0("#animeId div.widget-body div.server[data-id=\"9\"] div.range span");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList9 = new ArrayList(kc0.B(f11VarA1, 10));
        int size6 = f11VarA1.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj5 = f11VarA1.get(i8);
            i8++;
            c11 c11Var5 = (c11) obj5;
            String strF = sc0.f(str4, "/", c11Var5.h("data-range-id"));
            String strH9 = c11Var5.h("data-range-id");
            xv1.e(strH9, "attr(...)");
            arrayList9.add(new Season(strF, Integer.parseInt(strH9) + 1, t00.z("Episodi: ", c11Var5.d0()), null, null, null, 56, null));
        }
        boolean zIsEmpty = arrayList9.isEmpty();
        List listP = arrayList9;
        if (zIsEmpty) {
            listP = v66.p(new Season(t00.p(str4, "/"), 0, "Episodi", null, null, null, 56, null));
        }
        return new TvShow(str4, str5, str7, strH0, num2, strConcat, null, dG, strH5, null, null, null, listP, arrayList4, null, arrayList8, arrayList6, false, 151104, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r1 > ((r4 == null || (r4 = r4.d0()) == null) ? 0 : java.lang.Integer.parseInt(r4))) goto L28;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r30, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r31) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeWorldProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C00951 c00951;
        if (qj0Var instanceof C00951) {
            c00951 = (C00951) qj0Var;
            int i = c00951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00951.label = i - Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(qj0Var);
            }
        } else {
            c00951 = new C00951(qj0Var);
        }
        C00951 c00952 = c00951;
        Object objWithSslFallback = c00952.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00952.label;
        if (i2 == 0) {
            o56.d(objWithSslFallback);
            AnimeWorldProvider$getVideo$link$1 animeWorldProvider$getVideo$link$1 = new AnimeWorldProvider$getVideo$link$1(server, null);
            c00952.L$0 = server;
            c00952.label = 1;
            objWithSslFallback = withSslFallback(animeWorldProvider$getVideo$link$1, c00952);
            if (objWithSslFallback != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objWithSslFallback);
            return objWithSslFallback;
        }
        server = (Video.Server) c00952.L$0;
        o56.d(objWithSslFallback);
        AnimeWorldService.Link link = (AnimeWorldService.Link) objWithSslFallback;
        if (!xv1.a(server.getName(), "Streamtape")) {
            return new Video(link.getGrabber(), j21.R, null, null, false, false, false, 124, null);
        }
        Extractor.Companion companion = Extractor.Companion;
        String strL0 = c24.l0(link.getGrabber(), "/");
        c00952.L$0 = null;
        c00952.label = 2;
        Object objExtract$default = Extractor.Companion.extract$default(companion, strL0, null, c00952, 2, null);
        return objExtract$default == tk0Var ? tk0Var : objExtract$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r2 == r4) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bd, code lost:
    
        if (r2 == r4) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e4, code lost:
    
        if (r1 > ((r3 == null || (r3 = r3.d0()) == null) ? 0 : java.lang.Integer.parseInt(r3))) goto L40;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r35, int r36, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r37) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeWorldProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
