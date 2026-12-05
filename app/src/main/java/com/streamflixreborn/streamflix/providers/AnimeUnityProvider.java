package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.VixcloudExtractor;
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
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.d24;
import defpackage.di5;
import defpackage.dk3;
import defpackage.ew2;
import defpackage.f11;
import defpackage.gk3;
import defpackage.hk3;
import defpackage.hl0;
import defpackage.i24;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k21;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l56;
import defpackage.lg3;
import defpackage.lv1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mv1;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.ok5;
import defpackage.pv1;
import defpackage.q46;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sl3;
import defpackage.su;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.vk4;
import defpackage.wl3;
import defpackage.x12;
import defpackage.xv1;
import defpackage.z82;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeUnityProvider implements Provider {
    public static final AnimeUnityProvider INSTANCE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final x12 kitsuService$delegate;
    private static final String language;
    private static final String name;
    private static String savedCookieHeader;
    private static String savedCsrfToken;
    private static final AnimeUnityService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimeUnityService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final AnimeUnityService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$AnimeUnityService$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        ck3 ck3VarB = dk3Var.b();
                        cq1 cq1Var = dk3Var.a;
                        if (k24.m(cq1Var.i, "/archivio/get-animes", false)) {
                            ck3VarB.d("Cookie", AnimeUnityProvider.savedCookieHeader);
                            ck3VarB.d("X-CSRF-TOKEN", AnimeUnityProvider.savedCsrfToken);
                        }
                        ul3 ul3VarB = kg3Var.b(ck3VarB.b());
                        if (!k24.m(cq1Var.i, "/archivio", false)) {
                            return ul3VarB;
                        }
                        List listI = ul3VarB.W.i("Set-Cookie");
                        AnimeUnityProvider animeUnityProvider = AnimeUnityProvider.INSTANCE;
                        AnimeUnityProvider.savedCookieHeader = ic0.a0(listI, "; ", null, null, AnimeUnityProvider$AnimeUnityService$Companion$build$client$1$1.INSTANCE, 30);
                        wl3 wl3Var = ul3VarB.X;
                        if (wl3Var == null) {
                            return ul3VarB;
                        }
                        String strQ = wl3Var.q();
                        c11 c11VarB0 = mx2.b(strQ, "").b0("meta[name=csrf-token]");
                        String strH = c11VarB0 != null ? c11VarB0.h("content") : null;
                        AnimeUnityProvider.savedCsrfToken = strH != null ? strH : "";
                        lg3 lg3VarA = l56.a(strQ, wl3Var.k());
                        sl3 sl3VarK = ul3VarB.k();
                        sl3VarK.g = lg3VarA;
                        return sl3VarK.a();
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2Var;
                return (AnimeUnityService) t00.i(r74VarF, AnimeUnityService.class, "create(...)");
            }

            public final String getImageUrl(String str, String str2) {
                List listP;
                xv1.f(str, "imageurl");
                xv1.f(str2, "baseUrl");
                if (str.length() == 0) {
                    return "";
                }
                Pattern patternCompile = Pattern.compile("[\\\\/]");
                xv1.e(patternCompile, "compile(...)");
                c24.W(0);
                Matcher matcher = patternCompile.matcher(str);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(str.subSequence(iEnd, str.length()).toString());
                    listP = arrayList;
                } else {
                    listP = v66.p(str.toString());
                }
                String str3 = (String) ic0.c0(listP);
                if (str3 == null) {
                    str3 = "";
                }
                return sc0.g("https://img.", k24.q(k24.q(str2, "https://", "", false), "www.", "", false), "/anime/", str3);
            }
        }

        @tk1({AnimeUnityProvider.USER_AGENT})
        @mg1("anime/{id}")
        Object getAnime(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @tk1({AnimeUnityProvider.USER_AGENT, "Content-Type: application/json"})
        @ew2("archivio/get-animes")
        Object getAnimes(@su hk3 hk3Var, qj0<? super wl3> qj0Var);

        @tk1({AnimeUnityProvider.USER_AGENT})
        @mg1("archivio")
        Object getArchivio(qj0<? super bx0> qj0Var);

        @tk1({AnimeUnityProvider.USER_AGENT})
        @mg1("embed-url/{episodeId}")
        Object getEmbedUrl(@tx2("episodeId") String str, qj0<? super bx0> qj0Var);

        @tk1({AnimeUnityProvider.USER_AGENT})
        @mg1("info_api/{animeId}/1")
        Object getEpisodesByRange(@tx2("animeId") String str, @me3("start_range") int i, @me3("end_range") int i2, qj0<? super wl3> qj0Var);

        @tk1({AnimeUnityProvider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface KitsuService {
        @ew2("graphql")
        Object getEpisodes(@su hk3 hk3Var, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$fetchEpisodeThumbnails$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {95}, m = "fetchEpisodeThumbnails")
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
            return AnimeUnityProvider.this.fetchEpisodeThumbnails(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$findEpisodeInPaginatedData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {1107}, m = "findEpisodeInPaginatedData")
    public static final class C00741 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00741(qj0<? super C00741> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.findEpisodeInPaginatedData(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getAnimeByGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {507, 530}, m = "getAnimeByGenre")
    public static final class C00751 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00751(qj0<? super C00751> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getAnimeByGenre(0, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {936, 945, 949}, m = "getEpisodesBySeason")
    public static final class C00761 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C00761(qj0<? super C00761> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getEpisodesFromApiRange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {1034, 1048, 1053}, m = "getEpisodesFromApiRange")
    public static final class C00771 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00771(qj0<? super C00771> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getEpisodesFromApiRange(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getEpisodesNormal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {974}, m = "getEpisodesNormal")
    public static final class C00781 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00781(qj0<? super C00781> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getEpisodesNormal(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {1176, 1199}, m = "getGenre")
    public static final class C00791 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00791(qj0<? super C00791> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {232}, m = "getHome")
    public static final class C00801 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00801(qj0<? super C00801> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {700}, m = "getMovie")
    public static final class C00811 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00811(qj0<? super C00811> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {588, 606}, m = "getMovies")
    public static final class C00821 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00821(qj0<? super C00821> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {1241, 1284, 1297}, m = "getServers")
    public static final class C00831 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C00831(qj0<? super C00831> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {799}, m = "getTvShow")
    public static final class C00841 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00841(qj0<? super C00841> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {644, 662}, m = "getTvShows")
    public static final class C00851 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00851(qj0<? super C00851> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeUnityProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeUnityProvider", f = "AnimeUnityProvider.kt", l = {548, 556, 573}, m = "search")
    public static final class C00861 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00861(qj0<? super C00861> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeUnityProvider.this.search(null, 0, this);
        }
    }

    static {
        AnimeUnityProvider animeUnityProvider = new AnimeUnityProvider();
        INSTANCE = animeUnityProvider;
        name = "AnimeUnity";
        baseUrl = "https://www.animeunity.so";
        language = TranslateLanguage.ITALIAN;
        kitsuService$delegate = di5.e(AnimeUnityProvider$kitsuService$2.INSTANCE);
        savedCookieHeader = "";
        savedCsrfToken = "";
        service = AnimeUnityService.Companion.build(animeUnityProvider.getBaseUrl());
    }

    private AnimeUnityProvider() {
    }

    private final List<qw2> calculateEpisodeRanges(int i) {
        if (i <= 120) {
            return v66.p(new qw2(1, Integer.valueOf(i)));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qw2(1, 120));
        int i2 = i - 120;
        int i3 = (i2 / 120) + (i2 % 120 <= 0 ? 0 : 1);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 120;
            arrayList.add(new qw2(Integer.valueOf(i5 + 121), Integer.valueOf(Math.min(i5 + 240, i))));
        }
        return arrayList;
    }

    private final String extractEpisodeNameFromFileName(String str) {
        if (str.length() != 0) {
            try {
                Pattern patternCompile = Pattern.compile("(?:\\.S\\d+E\\d+\\.(.+?)(?:\\.\\d+p|\\.CR\\.WEB-DL|\\.WEB-DL|\\.JPN|\\.ITA|\\.AAC2\\.0|\\.H\\.264|\\.mkv|\\.AMZN)|Ep_\\d+_(.+?)(?:_SUB_ITA|\\.mp4|\\.mkv)|ep\\s+\\d+\\s+(.+?)(?:\\.mp4|\\.mkv))");
                xv1.e(patternCompile, "compile(...)");
                Matcher matcher = patternCompile.matcher(str);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, str);
                if (b92VarA != null) {
                    CharSequence charSequence = (CharSequence) ((z82) b92VarA.a()).get(1);
                    if (charSequence.length() == 0) {
                        CharSequence charSequence2 = (CharSequence) ((z82) b92VarA.a()).get(2);
                        if (charSequence2.length() == 0) {
                            charSequence2 = (String) ((z82) b92VarA.a()).get(3);
                        }
                        charSequence = (String) charSequence2;
                    }
                    String string = c24.p0(k24.q(k24.q((String) charSequence, ".", " ", false), "_", " ", false)).toString();
                    ni3 ni3Var = ni3.IGNORE_CASE;
                    Pattern patternCompile2 = Pattern.compile("^Episodio\\s+\\d+\\s*-?\\s*", hl0.y(2));
                    xv1.e(patternCompile2, "compile(...)");
                    xv1.f(string, "input");
                    String strReplaceAll = patternCompile2.matcher(string).replaceAll("");
                    xv1.e(strReplaceAll, "replaceAll(...)");
                    String string2 = c24.p0(strReplaceAll).toString();
                    List listV = jc0.v("CR", "WEB-DL", "JPN", "ITA", "AAC2.0", "H.264", "mkv", "AMZN", "SUB", "mp4");
                    List listA0 = c24.a0(string2, new String[]{" "}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listA0) {
                        String str2 = (String) obj;
                        if (str2.length() > 2) {
                            if (!listV.isEmpty()) {
                                Iterator it = listV.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (str2.equalsIgnoreCase((String) it.next())) {
                                        }
                                    }
                                }
                            }
                            Pattern patternCompile3 = Pattern.compile("\\d+p");
                            xv1.e(patternCompile3, "compile(...)");
                            if (!patternCompile3.matcher(str2).find()) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return string2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object fetchEpisodeThumbnails(int i, qj0<? super Map<Integer, String>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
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
        Object episodes = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        k21 k21Var = k21.R;
        try {
            if (i3 == 0) {
                o56.d(episodes);
                String strE = d24.e("\n                query {\n                  lookupMapping(externalId: " + i + ", externalSite: ANILIST_ANIME) {\n                    __typename\n                    ... on Anime {\n                      id\n                      episodes(first: 2000) {\n                        nodes {\n                          number\n                          thumbnail {\n                            original {\n                              url\n                            }\n                          }\n                        }\n                      }\n                    }\n                  }\n                }\n            ");
                tw1 tw1Var = new tw1();
                tw1Var.y(strE, "query");
                String string = tw1Var.toString();
                xv1.e(string, "toString(...)");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
                KitsuService kitsuService = getKitsuService();
                anonymousClass1.label = 1;
                episodes = kitsuService.getEpisodes(gk3VarN, anonymousClass1);
                if (episodes == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(episodes);
            }
            tw1 tw1VarT4 = new tw1(((wl3) episodes).q()).t("data");
            rw1 rw1VarS = (tw1VarT4 == null || (tw1VarT2 = tw1VarT4.t("lookupMapping")) == null || (tw1VarT3 = tw1VarT2.t("episodes")) == null) ? null : tw1VarT3.s("nodes");
            if (rw1VarS == null) {
                return k21Var;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = rw1VarS.R.size();
            for (int i4 = 0; i4 < size; i4++) {
                try {
                    tw1 tw1VarJ = rw1VarS.j(i4);
                    if (tw1VarJ != null) {
                        int iR = tw1VarJ.r(0, "number");
                        tw1 tw1VarT5 = tw1VarJ.t("thumbnail");
                        String str = "";
                        String strW = (tw1VarT5 == null || (tw1VarT = tw1VarT5.t("original")) == null) ? null : tw1VarT.w("url", "");
                        if (strW != null) {
                            str = strW;
                        }
                        if (iR > 0 && str.length() > 0) {
                            linkedHashMap.put(new Integer(iR), str);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Exception unused2) {
            return k21Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:12:0x0033, B:27:0x008d, B:18:0x0057, B:20:0x005d, B:23:0x0077, B:30:0x00a1, B:32:0x00ab, B:34:0x00c0, B:36:0x00d5, B:40:0x00de, B:43:0x00e5, B:17:0x0049), top: B:51:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0088 -> B:27:0x008d). Please report as a decompilation issue!!! */
    public final Object findEpisodeInPaginatedData(String str, int i, int i2, qj0<? super tw1> qj0Var) {
        C00741 c00741;
        Iterator<qw2> it;
        C00741 c00742;
        String str2;
        int i3;
        int iIntValue;
        String str3;
        if (qj0Var instanceof C00741) {
            c00741 = (C00741) qj0Var;
            int i4 = c00741.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00741.label = i4 - Integer.MIN_VALUE;
            } else {
                c00741 = new C00741(qj0Var);
            }
        } else {
            c00741 = new C00741(qj0Var);
        }
        Object obj = c00741.result;
        tk0 tk0Var = tk0.R;
        int i5 = c00741.label;
        try {
            if (i5 == 0) {
                o56.d(obj);
                it = calculateEpisodeRanges(i2).iterator();
                c00742 = c00741;
                str2 = str;
                i3 = i;
                while (it.hasNext()) {
                    qw2 next = it.next();
                    iIntValue = ((Number) next.R).intValue();
                    int iIntValue2 = ((Number) next.S).intValue();
                    if (iIntValue > i3 && i3 <= iIntValue2) {
                        AnimeUnityService animeUnityService = service;
                        c00742.L$0 = str2;
                        c00742.L$1 = it;
                        c00742.I$0 = i3;
                        c00742.label = 1;
                        Object episodesByRange = animeUnityService.getEpisodesByRange(str2, iIntValue, iIntValue2, c00742);
                        if (episodesByRange == tk0Var) {
                            return tk0Var;
                        }
                        str3 = str2;
                        obj = episodesByRange;
                    }
                }
                return null;
            }
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = c00741.I$0;
            it = (Iterator) c00741.L$1;
            str3 = (String) c00741.L$0;
            o56.d(obj);
            c00742 = c00741;
            i3 = i6;
            rw1 rw1VarS = new tw1(((wl3) obj).q()).s("episodes");
            if (rw1VarS != null) {
                int size = rw1VarS.R.size();
                for (int i7 = 0; i7 < size; i7++) {
                    tw1 tw1VarF = rw1VarS.f(i7);
                    String strW = tw1VarF.w("number", "0");
                    xv1.c(strW);
                    if (c24.w(strW, "-", false)) {
                        Integer numK = j24.k((String) c24.a0(strW, new String[]{"-"}, 0, 6).get(0));
                        if ((numK != null ? numK.intValue() : 0) == i3) {
                            return tw1VarF;
                        }
                    } else {
                        Integer numK2 = j24.k(strW);
                        if (numK2 != null && numK2.intValue() == i3) {
                            return tw1VarF;
                        }
                    }
                }
            }
            str2 = str3;
            while (it.hasNext()) {
                qw2 next2 = it.next();
                iIntValue = ((Number) next2.R).intValue();
                int iIntValue3 = ((Number) next2.S).intValue();
                if (iIntValue > i3) {
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAnimeByGenre(int i, String str, int i2, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C00751 c00751;
        AnimeUnityProvider animeUnityProvider;
        AnimeUnityProvider animeUnityProvider2;
        if (qj0Var instanceof C00751) {
            c00751 = (C00751) qj0Var;
            int i3 = c00751.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00751.label = i3 - Integer.MIN_VALUE;
            } else {
                c00751 = new C00751(qj0Var);
            }
        } else {
            c00751 = new C00751(qj0Var);
        }
        Object animes = c00751.result;
        tk0 tk0Var = tk0.R;
        int i4 = c00751.label;
        try {
            if (i4 == 0) {
                o56.d(animes);
                AnimeUnityService animeUnityService = service;
                c00751.L$0 = this;
                c00751.L$1 = str;
                c00751.I$0 = i;
                c00751.I$1 = i2;
                c00751.label = 1;
                if (animeUnityService.getArchivio(c00751) != tk0Var) {
                    animeUnityProvider = this;
                }
                return tk0Var;
            }
            if (i4 == 1) {
                i2 = c00751.I$1;
                i = c00751.I$0;
                str = (String) c00751.L$1;
                animeUnityProvider = (AnimeUnityProvider) c00751.L$0;
                o56.d(animes);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animeUnityProvider2 = (AnimeUnityProvider) c00751.L$0;
                o56.d(animes);
            }
            return animeUnityProvider2.parseAnimeFromJson(new tw1(((wl3) animes).q()).h("records"));
            tw1 tw1Var = new tw1();
            tw1Var.z("title", false);
            tw1Var.z("type", false);
            tw1Var.z(TMDb3.Params.Key.YEAR, false);
            tw1Var.z("order", false);
            tw1Var.z("status", false);
            tw1Var.y(Integer.valueOf(i2), "offset");
            tw1Var.z("dubbed", false);
            tw1Var.z("season", false);
            rw1 rw1Var = new rw1();
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(Integer.valueOf(i), TranslateLanguage.INDONESIAN);
            tw1Var2.y(str, "name");
            rw1Var.put(tw1Var2);
            tw1Var.y(rw1Var, "genres");
            String string = tw1Var.toString();
            xv1.e(string, "toString(...)");
            Pattern pattern = tj2.d;
            gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
            AnimeUnityService animeUnityService2 = service;
            c00751.L$0 = animeUnityProvider;
            c00751.L$1 = null;
            c00751.label = 2;
            animes = animeUnityService2.getAnimes(gk3VarN, c00751);
            if (animes != tk0Var) {
                animeUnityProvider2 = animeUnityProvider;
                return animeUnityProvider2.parseAnimeFromJson(new tw1(((wl3) animes).q()).h("records"));
            }
            return tk0Var;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    public static /* synthetic */ Object getAnimeByGenre$default(AnimeUnityProvider animeUnityProvider, int i, String str, int i2, qj0 qj0Var, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return animeUnityProvider.getAnimeByGenre(i, str, i2, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x011a A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x013a A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0165 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x017a A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0181 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0187 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0191 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b3 A[Catch: Exception -> 0x021b, TRY_LEAVE, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb A[Catch: Exception -> 0x021b, TRY_ENTER, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:14:0x003f, B:54:0x0106, B:57:0x011a, B:58:0x0133, B:60:0x013a, B:62:0x0165, B:64:0x017a, B:69:0x018b, B:71:0x0191, B:73:0x0197, B:80:0x01db, B:75:0x01b3, B:78:0x01bb, B:79:0x01cb, B:66:0x0181, B:68:0x0187, B:19:0x0058, B:47:0x00e9, B:50:0x00f3, B:22:0x006d, B:29:0x009a, B:31:0x00a4, B:43:0x00cf, B:49:0x00ef, B:25:0x007a), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0197, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01bb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01cb, please report this as an issue */
    public final Object getEpisodesFromApiRange(String str, String str2, int i, int i2, qj0<? super List<Episode>> qj0Var) {
        C00771 c00771;
        int i3;
        String str3;
        int i4;
        AnimeUnityProvider animeUnityProvider;
        String strH;
        Integer num;
        Map map;
        String str4;
        String str5;
        int i5;
        Map map2;
        String str6;
        rw1 rw1VarS;
        ArrayList arrayList;
        Iterator it;
        String strExtractEpisodeNameFromFileName;
        String strW;
        Integer numK;
        int iIntValue;
        Integer numK2;
        String str7 = str2;
        if (qj0Var instanceof C00771) {
            c00771 = (C00771) qj0Var;
            int i6 = c00771.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c00771.label = i6 - Integer.MIN_VALUE;
            } else {
                c00771 = new C00771(qj0Var);
            }
        } else {
            c00771 = new C00771(qj0Var);
        }
        Object anime = c00771.result;
        tk0 tk0Var = tk0.R;
        int i7 = c00771.label;
        j21 j21Var = j21.R;
        try {
            try {
                if (i7 == 0) {
                    o56.d(anime);
                    AnimeUnityService animeUnityService = service;
                    c00771.L$0 = this;
                    c00771.L$1 = str;
                    c00771.L$2 = str7;
                    c00771.I$0 = i;
                    i3 = i2;
                    c00771.I$1 = i3;
                    c00771.label = 1;
                    anime = animeUnityService.getAnime(str7, c00771);
                    if (anime != tk0Var) {
                        str3 = str;
                        i4 = i;
                        animeUnityProvider = this;
                    }
                    return tk0Var;
                }
                if (i7 == 1) {
                    int i8 = c00771.I$1;
                    i4 = c00771.I$0;
                    String str8 = (String) c00771.L$2;
                    str3 = (String) c00771.L$1;
                    AnimeUnityProvider animeUnityProvider2 = (AnimeUnityProvider) c00771.L$0;
                    o56.d(anime);
                    i3 = i8;
                    str7 = str8;
                    animeUnityProvider = animeUnityProvider2;
                } else {
                    if (i7 == 2) {
                        i5 = c00771.I$1;
                        i4 = c00771.I$0;
                        str4 = (String) c00771.L$1;
                        str5 = (String) c00771.L$0;
                        o56.d(anime);
                        map = (Map) anime;
                        i3 = i5;
                        str3 = str5;
                        map2 = map;
                        AnimeUnityService animeUnityService2 = service;
                        c00771.L$0 = str4;
                        c00771.L$1 = map2;
                        c00771.L$2 = null;
                        c00771.label = 3;
                        anime = animeUnityService2.getEpisodesByRange(str3, i4, i3, c00771);
                        if (anime != tk0Var) {
                            str6 = str4;
                        }
                        return tk0Var;
                    }
                    if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map2 = (Map) c00771.L$1;
                    str6 = (String) c00771.L$0;
                    o56.d(anime);
                }
                rw1VarS = new tw1(((wl3) anime).q()).s("episodes");
                if (rw1VarS == null) {
                    return j21Var;
                }
                mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                it = mv1VarH.iterator();
                while (((lv1) it).T) {
                    tw1 tw1VarF = rw1VarS.f(((lv1) it).nextInt());
                    String strW2 = tw1VarF.w("file_name", "");
                    AnimeUnityProvider animeUnityProvider3 = INSTANCE;
                    xv1.c(strW2);
                    strExtractEpisodeNameFromFileName = animeUnityProvider3.extractEpisodeNameFromFileName(strW2);
                    strW = tw1VarF.w("number", "0");
                    xv1.c(strW);
                    if (c24.w(strW, "-", false)) {
                        numK2 = j24.k((String) c24.a0(strW, new String[]{"-"}, 0, 6).get(0));
                        if (numK2 != null) {
                            iIntValue = numK2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        numK = j24.k(strW);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                    if (strExtractEpisodeNameFromFileName.length() > 0) {
                        if (c24.w(strW, "-", false)) {
                            strExtractEpisodeNameFromFileName = strExtractEpisodeNameFromFileName + " (" + strW + ")";
                        }
                    } else if (c24.w(strW, "-", false)) {
                        strExtractEpisodeNameFromFileName = "Episodio " + strW;
                    } else {
                        strExtractEpisodeNameFromFileName = "Episodio " + iIntValue;
                    }
                    String str9 = strExtractEpisodeNameFromFileName;
                    String strW3 = tw1VarF.w(TranslateLanguage.INDONESIAN, "");
                    arrayList.add(new Episode(str6 + "/" + strW3, iIntValue, str9, null, (String) map2.get(new Integer(iIntValue)), null, null, null, 232, null));
                }
                return arrayList;
                if (strH.length() > 0) {
                    num = new Integer(new tw1(strH).r(0, "anilist_id"));
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                } else {
                    num = null;
                }
            } catch (Exception unused) {
            }
            c11 c11VarB0 = ((bx0) anime).b0("video-player");
            strH = c11VarB0 != null ? c11VarB0.h("anime") : null;
            if (strH == null) {
                strH = "";
            }
            if (num != null) {
                int iIntValue2 = num.intValue();
                c00771.L$0 = str3;
                c00771.L$1 = str7;
                c00771.L$2 = null;
                c00771.I$0 = i4;
                c00771.I$1 = i3;
                c00771.label = 2;
                anime = animeUnityProvider.fetchEpisodeThumbnails(iIntValue2, c00771);
                if (anime != tk0Var) {
                    str4 = str7;
                    str5 = str3;
                    i5 = i3;
                    map = (Map) anime;
                    i3 = i5;
                    str3 = str5;
                    map2 = map;
                    AnimeUnityService animeUnityService3 = service;
                    c00771.L$0 = str4;
                    c00771.L$1 = map2;
                    c00771.L$2 = null;
                    c00771.label = 3;
                    anime = animeUnityService3.getEpisodesByRange(str3, i4, i3, c00771);
                    if (anime != tk0Var) {
                        str6 = str4;
                        rw1VarS = new tw1(((wl3) anime).q()).s("episodes");
                        if (rw1VarS == null) {
                            return j21Var;
                        }
                        mv1 mv1VarH2 = q46.h(0, rw1VarS.R.size());
                        arrayList = new ArrayList(kc0.B(mv1VarH2, 10));
                        it = mv1VarH2.iterator();
                        while (((lv1) it).T) {
                            tw1 tw1VarF2 = rw1VarS.f(((lv1) it).nextInt());
                            String strW4 = tw1VarF2.w("file_name", "");
                            AnimeUnityProvider animeUnityProvider4 = INSTANCE;
                            xv1.c(strW4);
                            strExtractEpisodeNameFromFileName = animeUnityProvider4.extractEpisodeNameFromFileName(strW4);
                            strW = tw1VarF2.w("number", "0");
                            xv1.c(strW);
                            if (c24.w(strW, "-", false)) {
                                numK2 = j24.k((String) c24.a0(strW, new String[]{"-"}, 0, 6).get(0));
                                if (numK2 != null) {
                                    iIntValue = numK2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                numK = j24.k(strW);
                                if (numK != null) {
                                    iIntValue = numK.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (strExtractEpisodeNameFromFileName.length() > 0) {
                                if (c24.w(strW, "-", false)) {
                                    strExtractEpisodeNameFromFileName = strExtractEpisodeNameFromFileName + " (" + strW + ")";
                                }
                            } else if (c24.w(strW, "-", false)) {
                                strExtractEpisodeNameFromFileName = "Episodio " + strW;
                            } else {
                                strExtractEpisodeNameFromFileName = "Episodio " + iIntValue;
                            }
                            String str10 = strExtractEpisodeNameFromFileName;
                            String strW5 = tw1VarF2.w(TranslateLanguage.INDONESIAN, "");
                            arrayList.add(new Episode(str6 + "/" + strW5, iIntValue, str10, null, (String) map2.get(new Integer(iIntValue)), null, null, null, 232, null));
                        }
                        return arrayList;
                    }
                }
            } else {
                map = k21.R;
                str4 = str7;
                map2 = map;
                AnimeUnityService animeUnityService4 = service;
                c00771.L$0 = str4;
                c00771.L$1 = map2;
                c00771.L$2 = null;
                c00771.label = 3;
                anime = animeUnityService4.getEpisodesByRange(str3, i4, i3, c00771);
                if (anime != tk0Var) {
                    str6 = str4;
                    rw1VarS = new tw1(((wl3) anime).q()).s("episodes");
                    if (rw1VarS == null) {
                        return j21Var;
                    }
                    mv1 mv1VarH3 = q46.h(0, rw1VarS.R.size());
                    arrayList = new ArrayList(kc0.B(mv1VarH3, 10));
                    it = mv1VarH3.iterator();
                    while (((lv1) it).T) {
                        tw1 tw1VarF3 = rw1VarS.f(((lv1) it).nextInt());
                        String strW6 = tw1VarF3.w("file_name", "");
                        AnimeUnityProvider animeUnityProvider5 = INSTANCE;
                        xv1.c(strW6);
                        strExtractEpisodeNameFromFileName = animeUnityProvider5.extractEpisodeNameFromFileName(strW6);
                        strW = tw1VarF3.w("number", "0");
                        xv1.c(strW);
                        if (c24.w(strW, "-", false)) {
                            numK2 = j24.k((String) c24.a0(strW, new String[]{"-"}, 0, 6).get(0));
                            if (numK2 != null) {
                                iIntValue = numK2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        } else {
                            numK = j24.k(strW);
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                        }
                        if (strExtractEpisodeNameFromFileName.length() > 0) {
                            if (c24.w(strW, "-", false)) {
                                strExtractEpisodeNameFromFileName = strExtractEpisodeNameFromFileName + " (" + strW + ")";
                            }
                        } else if (c24.w(strW, "-", false)) {
                            strExtractEpisodeNameFromFileName = "Episodio " + strW;
                        } else {
                            strExtractEpisodeNameFromFileName = "Episodio " + iIntValue;
                        }
                        String str11 = strExtractEpisodeNameFromFileName;
                        String strW7 = tw1VarF3.w(TranslateLanguage.INDONESIAN, "");
                        arrayList.add(new Episode(str6 + "/" + strW7, iIntValue, str11, null, (String) map2.get(new Integer(iIntValue)), null, null, null, 232, null));
                    }
                    return arrayList;
                }
            }
            return tk0Var;
        } catch (Exception unused2) {
            return j21Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1 A[Catch: Exception -> 0x014c, TryCatch #0 {Exception -> 0x014c, blocks: (B:12:0x0036, B:30:0x008c, B:32:0x0097, B:33:0x00bb, B:35:0x00c1, B:37:0x00ec, B:40:0x00f5, B:44:0x010f, B:43:0x00fd, B:39:0x00f2, B:17:0x0045, B:20:0x0055, B:26:0x0075, B:31:0x008f), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec A[Catch: Exception -> 0x014c, TryCatch #0 {Exception -> 0x014c, blocks: (B:12:0x0036, B:30:0x008c, B:32:0x0097, B:33:0x00bb, B:35:0x00c1, B:37:0x00ec, B:40:0x00f5, B:44:0x010f, B:43:0x00fd, B:39:0x00f2, B:17:0x0045, B:20:0x0055, B:26:0x0075, B:31:0x008f), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2 A[Catch: Exception -> 0x014c, TryCatch #0 {Exception -> 0x014c, blocks: (B:12:0x0036, B:30:0x008c, B:32:0x0097, B:33:0x00bb, B:35:0x00c1, B:37:0x00ec, B:40:0x00f5, B:44:0x010f, B:43:0x00fd, B:39:0x00f2, B:17:0x0045, B:20:0x0055, B:26:0x0075, B:31:0x008f), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd A[Catch: Exception -> 0x014c, TryCatch #0 {Exception -> 0x014c, blocks: (B:12:0x0036, B:30:0x008c, B:32:0x0097, B:33:0x00bb, B:35:0x00c1, B:37:0x00ec, B:40:0x00f5, B:44:0x010f, B:43:0x00fd, B:39:0x00f2, B:17:0x0045, B:20:0x0055, B:26:0x0075, B:31:0x008f), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00fd, please report this as an issue */
    public final Object getEpisodesNormal(String str, c11 c11Var, qj0<? super List<Episode>> qj0Var) {
        C00781 c00781;
        Map map;
        String str2;
        String str3;
        rw1 rw1Var;
        ArrayList arrayList;
        Iterator it;
        int iNextInt;
        String strExtractEpisodeNameFromFileName;
        Integer numK;
        int iIntValue;
        int i;
        if (qj0Var instanceof C00781) {
            c00781 = (C00781) qj0Var;
            int i2 = c00781.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00781.label = i2 - Integer.MIN_VALUE;
            } else {
                c00781 = new C00781(qj0Var);
            }
        } else {
            c00781 = new C00781(qj0Var);
        }
        Object obj = c00781.result;
        Object obj2 = tk0.R;
        int i3 = c00781.label;
        j21 j21Var = j21.R;
        try {
            if (i3 == 0) {
                o56.d(obj);
                String strH = c11Var.h("episodes");
                xv1.c(strH);
                if (strH.length() == 0) {
                    return j21Var;
                }
                Integer num = null;
                try {
                    Integer num2 = new Integer(new tw1(c11Var.h("anime")).r(0, "anilist_id"));
                    if (num2.intValue() > 0) {
                        num = num2;
                    }
                } catch (Exception unused) {
                }
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    c00781.L$0 = str;
                    c00781.L$1 = strH;
                    c00781.label = 1;
                    Object objFetchEpisodeThumbnails = fetchEpisodeThumbnails(iIntValue2, c00781);
                    if (objFetchEpisodeThumbnails == obj2) {
                        return obj2;
                    }
                    obj = objFetchEpisodeThumbnails;
                    str2 = strH;
                    str3 = str;
                } else {
                    map = k21.R;
                    str2 = strH;
                    str3 = str;
                }
                rw1Var = new rw1(URLDecoder.decode(str2, "UTF-8"));
                mv1 mv1VarH = q46.h(0, rw1Var.R.size());
                arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                it = mv1VarH.iterator();
                while (it.hasNext()) {
                    iNextInt = ((lv1) it).nextInt();
                    tw1 tw1VarF = rw1Var.f(iNextInt);
                    String strW = tw1VarF.w("file_name", "");
                    AnimeUnityProvider animeUnityProvider = INSTANCE;
                    xv1.c(strW);
                    strExtractEpisodeNameFromFileName = animeUnityProvider.extractEpisodeNameFromFileName(strW);
                    String strW2 = tw1VarF.w("number", "");
                    xv1.e(strW2, "optString(...)");
                    numK = j24.k(strW2);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = iNextInt + 1;
                    }
                    i = iIntValue;
                    if (strExtractEpisodeNameFromFileName.length() <= 0) {
                        strExtractEpisodeNameFromFileName = "Episodio " + i;
                    }
                    String str4 = strExtractEpisodeNameFromFileName;
                    String strW3 = tw1VarF.w(TranslateLanguage.INDONESIAN, "");
                    arrayList.add(new Episode(str3 + "/" + strW3, i, str4, null, (String) map.get(new Integer(i)), null, null, null, 232, null));
                }
                return arrayList;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c00781.L$1;
            str3 = (String) c00781.L$0;
            o56.d(obj);
            map = (Map) obj;
            rw1Var = new rw1(URLDecoder.decode(str2, "UTF-8"));
            mv1 mv1VarH2 = q46.h(0, rw1Var.R.size());
            arrayList = new ArrayList(kc0.B(mv1VarH2, 10));
            it = mv1VarH2.iterator();
            while (it.hasNext()) {
                iNextInt = ((lv1) it).nextInt();
                tw1 tw1VarF2 = rw1Var.f(iNextInt);
                String strW4 = tw1VarF2.w("file_name", "");
                AnimeUnityProvider animeUnityProvider2 = INSTANCE;
                xv1.c(strW4);
                strExtractEpisodeNameFromFileName = animeUnityProvider2.extractEpisodeNameFromFileName(strW4);
                String strW5 = tw1VarF2.w("number", "");
                xv1.e(strW5, "optString(...)");
                numK = j24.k(strW5);
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = iNextInt + 1;
                }
                i = iIntValue;
                if (strExtractEpisodeNameFromFileName.length() <= 0) {
                    strExtractEpisodeNameFromFileName = "Episodio " + i;
                }
                String str5 = strExtractEpisodeNameFromFileName;
                String strW6 = tw1VarF2.w(TranslateLanguage.INDONESIAN, "");
                arrayList.add(new Episode(str3 + "/" + strW6, i, str5, null, (String) map.get(new Integer(i)), null, null, null, 232, null));
            }
            return arrayList;
        } catch (Exception unused2) {
            return j21Var;
        }
    }

    private final String getImageUrl(String str) {
        return AnimeUnityService.Companion.getImageUrl(str, getBaseUrl());
    }

    private final KitsuService getKitsuService() {
        return (KitsuService) kitsuService$delegate.getValue();
    }

    private final List<AppAdapter.Item> parseAnimeFromJson(rw1 rw1Var) {
        ArrayList arrayList = new ArrayList();
        int size = rw1Var.R.size();
        for (int i = 0; i < size; i++) {
            try {
                tw1 tw1VarF = rw1Var.f(i);
                int iR = tw1VarF.r(0, TranslateLanguage.INDONESIAN);
                String strW = tw1VarF.w("slug", "");
                String strW2 = tw1VarF.w("title_eng", "");
                String strW3 = tw1VarF.w("imageurl", "");
                String strW4 = tw1VarF.w("type", "");
                xv1.c(strW2);
                if (strW2.length() <= 0) {
                    strW2 = tw1VarF.w("title", "");
                }
                String str = strW2;
                if (iR > 0) {
                    xv1.c(strW);
                    if (strW.length() > 0) {
                        xv1.c(str);
                        if (str.length() > 0) {
                            String str2 = iR + "-" + strW;
                            xv1.c(strW4);
                            if (c24.w(strW4, "Movie", true)) {
                                xv1.c(strW3);
                                arrayList.add(new Movie(str2, str, null, null, null, null, null, null, getImageUrl(strW3), null, null, null, null, null, null, null, false, 130812, null));
                            } else {
                                xv1.c(strW3);
                                arrayList.add(new TvShow(str2, str, null, null, null, null, null, null, getImageUrl(strW3), null, null, null, null, null, null, null, null, false, 261884, null));
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    private final List<AppAdapter.Item> parseFeaturedAnime(c11 c11Var) {
        AppAdapter.Item tvShow;
        ArrayList arrayList = new ArrayList();
        try {
            f11 f11VarA0 = c11Var.a0("the-carousel[animes]");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var2 = (c11) ic0.V(f11VarA0);
            if (c11Var2 != null) {
                String strH = c11Var2.h("animes");
                xv1.c(strH);
                if (strH.length() != 0) {
                    rw1 rw1Var = new rw1(k24.q(strH, "&quot;", "\"", false));
                    int size = rw1Var.R.size();
                    for (int i = 0; i < size; i++) {
                        try {
                            tw1 tw1VarF = rw1Var.f(i);
                            int iG = tw1VarF.g(TranslateLanguage.INDONESIAN);
                            String strK = tw1VarF.k("slug");
                            String strW = tw1VarF.w("title_eng", "");
                            String strW2 = tw1VarF.w("imageurl_cover", "");
                            String strW3 = tw1VarF.w("plot", "");
                            String strW4 = tw1VarF.w("date", "");
                            String strW5 = tw1VarF.w("type", "");
                            String strW6 = tw1VarF.w("score", "");
                            xv1.e(strW6, "optString(...)");
                            Double dG = i24.g(strW6);
                            xv1.c(strW);
                            if (strW.length() <= 0) {
                                strW = tw1VarF.w("title", "");
                            }
                            String str = strW;
                            if (iG > 0 && strK.length() > 0) {
                                xv1.c(str);
                                if (str.length() > 0) {
                                    if (xv1.a(strW5, "Movie")) {
                                        xv1.c(strW2);
                                        tvShow = new Movie(iG + "-" + strK, str, strW3, strW4, null, null, null, dG, null, getImageUrl(strW2), null, null, null, null, null, null, false, 130416, null);
                                    } else {
                                        xv1.c(strW2);
                                        tvShow = new TvShow(iG + "-" + strK, str, strW3, strW4, null, null, null, dG, null, getImageUrl(strW2), null, null, null, null, null, null, null, false, 261488, null);
                                    }
                                    arrayList.add(tvShow);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return arrayList;
                }
            }
            return j21.R;
        } catch (Exception unused2) {
        }
    }

    private final List<Genre> parseGenresFromJson(String str) {
        if (str.length() == 0) {
            return j21.R;
        }
        rw1 rw1Var = new rw1(k24.q(str, "&quot;", "\"", false));
        ArrayList arrayList = new ArrayList();
        int size = rw1Var.R.size();
        for (int i = 0; i < size; i++) {
            try {
                tw1 tw1VarF = rw1Var.f(i);
                int iG = tw1VarF.g(TranslateLanguage.INDONESIAN);
                arrayList.add(new Genre(String.valueOf(iG), tw1VarF.k("name"), null, 4, null));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    private final List<AppAdapter.Item> parseLatestAdditions(c11 c11Var) {
        String strD0;
        String string;
        ArrayList arrayList = new ArrayList();
        try {
            f11 f11VarA0 = c11Var.a0("div.home-sidebar");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var2 = (c11) ic0.V(f11VarA0);
            if (c11Var2 == null) {
                return j21.R;
            }
            f11 f11VarA1 = c11Var2.a0("div.latest-anime-container");
            int size = f11VarA1.size();
            int i = 0;
            while (i < size) {
                Object obj = f11VarA1.get(i);
                i++;
                c11 c11Var3 = (c11) obj;
                try {
                    f11 f11VarA2 = c11Var3.a0("a.unstile-a");
                    xv1.e(f11VarA2, "select(...)");
                    c11 c11Var4 = (c11) ic0.V(f11VarA2);
                    if (c11Var4 != null) {
                        String strH = c11Var4.h("href");
                        xv1.c(strH);
                        if (strH.length() != 0) {
                            String strH0 = c24.h0(strH, "/");
                            f11 f11VarA3 = c11Var3.a0("strong.latest-anime-title");
                            xv1.e(f11VarA3, "select(...)");
                            c11 c11Var5 = (c11) ic0.V(f11VarA3);
                            if (c11Var5 != null && (strD0 = c11Var5.d0()) != null && (string = c24.p0(strD0).toString()) != null) {
                                f11 f11VarA4 = c11Var3.a0("img");
                                xv1.e(f11VarA4, "select(...)");
                                c11 c11Var6 = (c11) ic0.V(f11VarA4);
                                String strH2 = c11Var6 != null ? c11Var6.h("src") : null;
                                String str = "";
                                if (strH2 == null) {
                                    strH2 = "";
                                }
                                f11 f11VarA5 = c11Var3.a0("div.latest-anime-info.mt-2.mb-2");
                                xv1.e(f11VarA5, "select(...)");
                                c11 c11Var7 = (c11) ic0.V(f11VarA5);
                                String strD1 = c11Var7 != null ? c11Var7.d0() : null;
                                if (strD1 != null) {
                                    str = strD1;
                                }
                                if (c24.w(str, "Movie", true)) {
                                    arrayList.add(new Movie(strH0, string, null, null, null, null, null, null, getImageUrl(strH2), null, null, null, null, null, null, null, false, 130812, null));
                                } else {
                                    arrayList.add(new TvShow(strH0, string, null, null, null, null, null, null, getImageUrl(strH2), null, null, null, null, null, null, null, null, false, 261884, null));
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return arrayList;
        } catch (Exception unused2) {
        }
    }

    private final List<TvShow> parseLatestEpisodes(c11 c11Var) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            f11 f11VarA0 = c11Var.a0("layout-items[items-json]");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var2 = (c11) ic0.V(f11VarA0);
            if (c11Var2 != null) {
                String strH = c11Var2.h("items-json");
                xv1.c(strH);
                if (strH.length() != 0) {
                    rw1 rw1VarH = new tw1(strH).h("data");
                    int size = rw1VarH.R.size();
                    for (int i = 0; i < size; i++) {
                        try {
                            tw1 tw1VarI = rw1VarH.f(i).i("anime");
                            String strK = tw1VarI.k(TranslateLanguage.INDONESIAN);
                            String strK2 = tw1VarI.k("slug");
                            if (!linkedHashSet.contains(strK)) {
                                linkedHashSet.add(strK);
                                try {
                                    arrayList.add(new TvShow(strK + "-" + strK2, (!tw1VarI.a.containsKey("title_eng") || tw1VarI.m("title_eng")) ? tw1VarI.k("title") : tw1VarI.k("title_eng"), null, null, null, null, null, null, getImageUrl(tw1VarI.k("imageurl")), null, null, null, null, null, null, null, null, false, 261884, null));
                                } catch (Exception unused) {
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    return arrayList;
                }
            }
            return j21.R;
        } catch (Exception unused3) {
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C00761 c00761;
        vk4 vk4Var;
        Integer num;
        String str2;
        String str3;
        Integer num2;
        AnimeUnityProvider animeUnityProvider;
        if (qj0Var instanceof C00761) {
            c00761 = (C00761) qj0Var;
            int i = c00761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00761.label = i - Integer.MIN_VALUE;
            } else {
                c00761 = new C00761(qj0Var);
            }
        } else {
            c00761 = new C00761(qj0Var);
        }
        C00761 c00762 = c00761;
        Object obj = c00762.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00762.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                List listA0 = c24.a0(str, new String[]{"-"}, 0, 6);
                if (listA0.size() < 4 || j24.k((String) listA0.get(listA0.size() - 2)) == null || j24.k((String) listA0.get(listA0.size() - 1)) == null) {
                    vk4Var = new vk4(str, null, null);
                } else {
                    vk4Var = new vk4(ic0.a0(ic0.Q(2, listA0), "-", null, null, null, 62), new Integer(Integer.parseInt((String) listA0.get(listA0.size() - 2))), new Integer(Integer.parseInt((String) listA0.get(listA0.size() - 1))));
                }
                String str4 = (String) vk4Var.R;
                Integer num3 = (Integer) vk4Var.S;
                Integer num4 = (Integer) vk4Var.T;
                String str5 = (String) c24.a0(str4, new String[]{"-"}, 0, 6).get(0);
                AnimeUnityService animeUnityService = service;
                c00762.L$0 = this;
                c00762.L$1 = str4;
                c00762.L$2 = num3;
                c00762.L$3 = num4;
                c00762.L$4 = str5;
                c00762.label = 1;
                Object anime = animeUnityService.getAnime(str4, c00762);
                if (anime != tk0Var) {
                    num = num3;
                    obj = anime;
                    str2 = str4;
                    str3 = str5;
                    num2 = num4;
                    animeUnityProvider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                return obj;
            }
            str3 = (String) c00762.L$4;
            num2 = (Integer) c00762.L$3;
            num = (Integer) c00762.L$2;
            str2 = (String) c00762.L$1;
            animeUnityProvider = (AnimeUnityProvider) c00762.L$0;
            o56.d(obj);
            c11 c11VarB0 = ((bx0) obj).b0("video-player");
            if (c11VarB0 != null) {
                String strH = c11VarB0.h("episodes_count");
                xv1.e(strH, "attr(...)");
                Integer numK = j24.k(strH);
                int iIntValue = numK != null ? numK.intValue() : 0;
                if (num == null || num2 == null) {
                    String str6 = str2;
                    AnimeUnityProvider animeUnityProvider2 = animeUnityProvider;
                    if (iIntValue <= 120) {
                        c00762.L$0 = null;
                        c00762.L$1 = null;
                        c00762.L$2 = null;
                        c00762.L$3 = null;
                        c00762.L$4 = null;
                        c00762.label = 3;
                        Object episodesNormal = animeUnityProvider2.getEpisodesNormal(str6, c11VarB0, c00762);
                        if (episodesNormal != tk0Var) {
                            return episodesNormal;
                        }
                    }
                } else {
                    int iIntValue2 = num.intValue();
                    int iIntValue3 = num2.intValue();
                    c00762.L$0 = null;
                    c00762.L$1 = null;
                    c00762.L$2 = null;
                    c00762.L$3 = null;
                    c00762.L$4 = null;
                    c00762.label = 2;
                    Object episodesFromApiRange = animeUnityProvider.getEpisodesFromApiRange(str3, str2, iIntValue2, iIntValue3, c00762);
                    if (episodesFromApiRange != tk0Var) {
                        return episodesFromApiRange;
                    }
                }
                return tk0Var;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: Exception -> 0x0121, TryCatch #4 {Exception -> 0x0121, blocks: (B:29:0x0075, B:31:0x007f, B:33:0x0087, B:35:0x0096, B:38:0x009d, B:46:0x00d2, B:48:0x00d8, B:49:0x00dc, B:25:0x0064), top: B:80:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: Exception -> 0x00cf, TRY_LEAVE, TryCatch #1 {Exception -> 0x00cf, blocks: (B:41:0x00b3, B:43:0x00c7), top: B:74:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[Catch: Exception -> 0x0121, TryCatch #4 {Exception -> 0x0121, blocks: (B:29:0x0075, B:31:0x007f, B:33:0x0087, B:35:0x0096, B:38:0x009d, B:46:0x00d2, B:48:0x00d8, B:49:0x00dc, B:25:0x0064), top: B:80:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe A[Catch: Exception -> 0x003a, TryCatch #2 {Exception -> 0x003a, blocks: (B:13:0x0035, B:53:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0108, B:64:0x0115, B:59:0x010b, B:61:0x010f, B:65:0x0119), top: B:76:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0108 A[ADDED_TO_REGION, Catch: Exception -> 0x003a, REMOVE, TryCatch #2 {Exception -> 0x003a, blocks: (B:13:0x0035, B:53:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0108, B:64:0x0115, B:59:0x010b, B:61:0x010f, B:65:0x0119), top: B:76:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010b A[Catch: Exception -> 0x003a, TryCatch #2 {Exception -> 0x003a, blocks: (B:13:0x0035, B:53:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0108, B:64:0x0115, B:59:0x010b, B:61:0x010f, B:65:0x0119), top: B:76:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00cf A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00791 c00791;
        String str2;
        int i2;
        AnimeUnityProvider animeUnityProvider;
        c11 c11VarB0;
        String strH;
        String strK;
        String str3;
        rw1 rw1Var;
        int size;
        int i3;
        tw1 tw1VarF;
        ArrayList arrayList;
        Show show;
        if (qj0Var instanceof C00791) {
            c00791 = (C00791) qj0Var;
            int i4 = c00791.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00791.label = i4 - Integer.MIN_VALUE;
            } else {
                c00791 = new C00791(qj0Var);
            }
        } else {
            c00791 = new C00791(qj0Var);
        }
        Object archivio = c00791.result;
        tk0 tk0Var = tk0.R;
        int i5 = c00791.label;
        if (i5 == 0) {
            o56.d(archivio);
            try {
                AnimeUnityService animeUnityService = service;
                c00791.L$0 = this;
                str2 = str;
                try {
                    c00791.L$1 = str2;
                    i2 = i;
                    c00791.I$0 = i2;
                    c00791.label = 1;
                    archivio = animeUnityService.getArchivio(c00791);
                    if (archivio != tk0Var) {
                        animeUnityProvider = this;
                        c11VarB0 = ((bx0) archivio).b0("archivio");
                        if (c11VarB0 != null) {
                            strH = c11VarB0.h("all_genres");
                        } else {
                            strH = null;
                        }
                        strK = "Genre " + str2;
                        if (strH != null) {
                            rw1Var = new rw1(k24.q(strH, "&quot;", "\"", false));
                            size = rw1Var.R.size();
                            for (i3 = 0; i3 < size; i3++) {
                                tw1VarF = rw1Var.f(i3);
                                if (xv1.a(String.valueOf(tw1VarF.g(TranslateLanguage.INDONESIAN)), str2)) {
                                    strK = tw1VarF.k("name");
                                    break;
                                }
                                continue;
                            }
                        }
                        Integer numK = j24.k(str2);
                        if (numK != null) {
                        }
                        c00791.L$0 = str2;
                        c00791.L$1 = strK;
                        c00791.label = 2;
                        archivio = animeUnityProvider.getAnimeByGenre(iIntValue, strK, (i2 - 1) * 30, c00791);
                        if (archivio != tk0Var) {
                            str3 = str2;
                            arrayList = new ArrayList();
                            for (AppAdapter.Item item : (List) archivio) {
                                if (item instanceof Movie) {
                                    show = (Show) item;
                                }
                                if (show != null) {
                                    arrayList.add(show);
                                }
                            }
                            return new Genre(str3, strK, arrayList);
                        }
                    }
                    return tk0Var;
                } catch (Exception unused) {
                    return new Genre(str2, "", j21.R);
                }
            } catch (Exception unused2) {
                str2 = str;
                return new Genre(str2, "", j21.R);
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strK = (String) c00791.L$1;
            str3 = (String) c00791.L$0;
            try {
                o56.d(archivio);
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    show = ((item instanceof Movie) && !(item instanceof TvShow)) ? null : (Show) item;
                    if (show != null) {
                        arrayList.add(show);
                    }
                }
                return new Genre(str3, strK, arrayList);
            } catch (Exception unused3) {
                str2 = str3;
                return new Genre(str2, "", j21.R);
            }
        }
        int i6 = c00791.I$0;
        String str4 = (String) c00791.L$1;
        animeUnityProvider = (AnimeUnityProvider) c00791.L$0;
        try {
            o56.d(archivio);
            i2 = i6;
            str2 = str4;
            c11VarB0 = ((bx0) archivio).b0("archivio");
            if (c11VarB0 != null) {
                strH = c11VarB0.h("all_genres");
            } else {
                strH = null;
            }
            strK = "Genre " + str2;
            if (strH != null && strH.length() != 0) {
                rw1Var = new rw1(k24.q(strH, "&quot;", "\"", false));
                size = rw1Var.R.size();
                while (i3 < size) {
                    try {
                        tw1VarF = rw1Var.f(i3);
                        if (xv1.a(String.valueOf(tw1VarF.g(TranslateLanguage.INDONESIAN)), str2)) {
                            strK = tw1VarF.k("name");
                            break;
                        }
                        continue;
                    } catch (Exception unused4) {
                    }
                }
            }
            Integer numK2 = j24.k(str2);
            int iIntValue = numK2 != null ? numK2.intValue() : 0;
            c00791.L$0 = str2;
            c00791.L$1 = strK;
            c00791.label = 2;
            archivio = animeUnityProvider.getAnimeByGenre(iIntValue, strK, (i2 - 1) * 30, c00791);
            if (archivio != tk0Var) {
                str3 = str2;
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (item instanceof Movie) {
                        show = (Show) item;
                    }
                    if (show != null) {
                        arrayList.add(show);
                    }
                }
                return new Genre(str3, strK, arrayList);
            }
            return tk0Var;
        } catch (Exception unused5) {
            str2 = str4;
            return new Genre(str2, "", j21.R);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00801 c00801;
        AnimeUnityProvider animeUnityProvider;
        if (qj0Var instanceof C00801) {
            c00801 = (C00801) qj0Var;
            int i = c00801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00801.label = i - Integer.MIN_VALUE;
            } else {
                c00801 = new C00801(qj0Var);
            }
        } else {
            c00801 = new C00801(qj0Var);
        }
        Object home = c00801.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00801.label;
        try {
            if (i2 == 0) {
                o56.d(home);
                AnimeUnityService animeUnityService = service;
                c00801.L$0 = this;
                c00801.label = 1;
                home = animeUnityService.getHome(c00801);
                if (home == tk0Var) {
                    return tk0Var;
                }
                animeUnityProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animeUnityProvider = (AnimeUnityProvider) c00801.L$0;
                o56.d(home);
            }
            bx0 bx0Var = (bx0) home;
            List<TvShow> latestEpisodes = animeUnityProvider.parseLatestEpisodes(bx0Var);
            List<AppAdapter.Item> latestAdditions = animeUnityProvider.parseLatestAdditions(bx0Var);
            List<AppAdapter.Item> featuredAnime = animeUnityProvider.parseFeaturedAnime(bx0Var);
            ArrayList arrayList = new ArrayList();
            if (!latestEpisodes.isEmpty()) {
                arrayList.add(new Category("Ultimi Episodi", latestEpisodes));
            }
            if (!latestAdditions.isEmpty()) {
                arrayList.add(new Category("Ultime Aggiunte", latestAdditions));
            }
            if (!featuredAnime.isEmpty()) {
                arrayList.add(new Category("", featuredAnime));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/images/scritta2.png");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C00811 c00811;
        String str2;
        AnimeUnityProvider animeUnityProvider;
        String string;
        int i;
        ArrayList arrayList;
        String strD0;
        String string2;
        String strD1;
        String string3;
        String str3;
        String strD2;
        String strD3;
        String string4;
        String strD4;
        String string5;
        String strD5;
        String string6;
        String str4 = str;
        if (qj0Var instanceof C00811) {
            c00811 = (C00811) qj0Var;
            int i2 = c00811.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00811.label = i2 - Integer.MIN_VALUE;
            } else {
                c00811 = new C00811(qj0Var);
            }
        } else {
            c00811 = new C00811(qj0Var);
        }
        Object anime = c00811.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00811.label;
        try {
            if (i3 == 0) {
                o56.d(anime);
                AnimeUnityService animeUnityService = service;
                c00811.L$0 = this;
                c00811.L$1 = str4;
                c00811.label = 1;
                anime = animeUnityService.getAnime(str4, c00811);
                if (anime == tk0Var) {
                    return tk0Var;
                }
                animeUnityProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c00811.L$1;
                animeUnityProvider = (AnimeUnityProvider) c00811.L$0;
                o56.d(anime);
            }
            String str5 = str4;
            try {
                bx0 bx0Var = (bx0) anime;
                c11 c11VarB0 = bx0Var.b0("h1.title");
                String str6 = "";
                String str7 = (c11VarB0 == null || (strD5 = c11VarB0.d0()) == null || (string6 = c24.p0(strD5).toString()) == null) ? "" : string6;
                c11 c11VarB1 = bx0Var.b0("div.description");
                String str8 = (c11VarB1 == null || (strD4 = c11VarB1.d0()) == null || (string5 = c24.p0(strD4).toString()) == null) ? "" : string5;
                c11 c11VarB2 = bx0Var.b0("img.cover");
                String str9 = "src";
                String strH = c11VarB2 != null ? c11VarB2.h("src") : null;
                if (strH == null) {
                    strH = "";
                }
                c11 c11VarB3 = bx0Var.b0("div.info-item:has(strong:contains(Valutazione)) small");
                Double dG = (c11VarB3 == null || (strD3 = c11VarB3.d0()) == null || (string4 = c24.p0(strD3).toString()) == null) ? null : i24.g(string4);
                c11 c11VarB4 = bx0Var.b0("div.info-item:has(strong:contains(Anno)) small");
                if (c11VarB4 == null || (strD2 = c11VarB4.d0()) == null || (string = c24.p0(strD2).toString()) == null) {
                    string = "";
                }
                c11 c11VarB5 = bx0Var.b0("div.info-item:has(strong:contains(Durata)) small");
                Integer numK = (c11VarB5 == null || (strD1 = c11VarB5.d0()) == null || (string3 = c24.p0(strD1).toString()) == null || (str3 = (String) ic0.V(c24.a0(string3, new String[]{" "}, 0, 6))) == null) ? null : j24.k(str3);
                ArrayList arrayList2 = new ArrayList();
                c11 c11VarB6 = bx0Var.b0("div.info-wrapper:has(strong:contains(Generi))");
                if (c11VarB6 != null) {
                    boolean z = false;
                    f11 f11VarA0 = c11VarB6.a0("a.genre-link");
                    int size = f11VarA0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = f11VarA0.get(i4);
                        int i5 = i4 + 1;
                        String strD6 = ((c11) obj).d0();
                        String str10 = str6;
                        xv1.e(strD6, "text(...)");
                        String string7 = c24.p0(strD6).toString();
                        f11 f11Var = f11VarA0;
                        char[] cArr = new char[1];
                        cArr[z ? 1 : 0] = ',';
                        String strS0 = c24.s0(string7, cArr);
                        if (strS0.length() > 0) {
                            String lowerCase = strS0.toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            boolean z2 = z ? 1 : 0;
                            arrayList2.add(new Genre(k24.q(lowerCase, " ", "-", z2), strS0, null, 4, null));
                            z = z2 ? 1 : 0;
                        }
                        str6 = str10;
                        i4 = i5;
                        f11VarA0 = f11Var;
                        z = z;
                    }
                    i = z ? 1 : 0;
                } else {
                    i = 0;
                }
                String str11 = str6;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                c11 c11VarB7 = bx0Var.b0("div.related-wrapper");
                if (c11VarB7 != null) {
                    f11 f11VarA1 = c11VarB7.a0("div.related-item");
                    int size2 = f11VarA1.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj2 = f11VarA1.get(i6);
                        i6++;
                        c11 c11Var = (c11) obj2;
                        f11VarA1 = f11VarA1;
                        try {
                            c11 c11VarB8 = c11Var.b0("a.unstile-a");
                            if (c11VarB8 != null) {
                                arrayList = arrayList2;
                                try {
                                    String strH2 = c11VarB8.h("href");
                                    xv1.c(strH2);
                                    if (strH2.length() > 0) {
                                        String strH0 = c24.h0(strH2, "/");
                                        c11 c11VarB9 = c11Var.b0("strong.related-anime-title");
                                        String str12 = (c11VarB9 == null || (strD0 = c11VarB9.d0()) == null || (string2 = c24.p0(strD0).toString()) == null) ? str11 : string2;
                                        c11 c11VarB10 = c11Var.b0("img");
                                        String strH3 = c11VarB10 != null ? c11VarB10.h(str9) : null;
                                        if (strH3 == null) {
                                            strH3 = str11;
                                        }
                                        c11 c11VarB11 = c11Var.b0("div.related-info");
                                        String strD7 = c11VarB11 != null ? c11VarB11.d0() : null;
                                        if (strD7 == null) {
                                            strD7 = str11;
                                        }
                                        str9 = str9;
                                        try {
                                            boolean zW = c24.w(strD7, "Movie", true);
                                            if (str12.length() > 0) {
                                                if (zW) {
                                                    arrayList3.add(new Movie(strH0, str12, null, null, null, null, null, null, animeUnityProvider.getImageUrl(strH3), null, null, null, null, null, null, null, false, 130812, null));
                                                } else {
                                                    arrayList4.add(new TvShow(strH0, str12, null, null, null, null, null, null, animeUnityProvider.getImageUrl(strH3), null, null, null, null, null, null, null, null, false, 261884, null));
                                                }
                                            }
                                        } catch (Exception unused) {
                                        }
                                        str9 = str9;
                                    }
                                } catch (Exception unused2) {
                                }
                                arrayList2 = arrayList;
                            } else {
                                f11VarA1 = f11VarA1;
                            }
                        } catch (Exception unused3) {
                            arrayList = arrayList2;
                        }
                    }
                }
                return new Movie(str5, str7, str8, string, numK, null, null, dG, animeUnityProvider.getImageUrl(strH), null, null, null, arrayList2, null, null, ic0.i0(arrayList4, arrayList3), false, 93792, null);
            } catch (Exception unused4) {
                str2 = str5;
                return new Movie(str2, "", null, null, null, null, null, null, "", null, null, null, null, null, null, null, false, 130812, null);
            }
        } catch (Exception unused5) {
            str2 = str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        if (r0 == r4) goto L25;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r34, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r35) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeUnityProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("AnimeUnity doesn't support people search");
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168 A[Catch: Exception -> 0x01bc, TryCatch #0 {Exception -> 0x01bc, blocks: (B:14:0x0040, B:80:0x018d, B:82:0x01aa, B:84:0x01b0, B:19:0x0051, B:71:0x0162, B:74:0x0168, B:77:0x0178, B:22:0x0068, B:37:0x00c1, B:40:0x00cd, B:42:0x00dc, B:44:0x00e2, B:50:0x00ee, B:53:0x00ff, B:55:0x0113, B:57:0x0124, B:59:0x0139, B:66:0x014a, B:63:0x0142, B:68:0x014f, B:81:0x01a1, B:25:0x0077, B:27:0x007b, B:29:0x0084, B:31:0x008a, B:33:0x009b), top: B:89:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178 A[Catch: Exception -> 0x01bc, TryCatch #0 {Exception -> 0x01bc, blocks: (B:14:0x0040, B:80:0x018d, B:82:0x01aa, B:84:0x01b0, B:19:0x0051, B:71:0x0162, B:74:0x0168, B:77:0x0178, B:22:0x0068, B:37:0x00c1, B:40:0x00cd, B:42:0x00dc, B:44:0x00e2, B:50:0x00ee, B:53:0x00ff, B:55:0x0113, B:57:0x0124, B:59:0x0139, B:66:0x014a, B:63:0x0142, B:68:0x014f, B:81:0x01a1, B:25:0x0077, B:27:0x007b, B:29:0x0084, B:31:0x008a, B:33:0x009b), top: B:89:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0 A[Catch: Exception -> 0x01bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x01bc, blocks: (B:14:0x0040, B:80:0x018d, B:82:0x01aa, B:84:0x01b0, B:19:0x0051, B:71:0x0162, B:74:0x0168, B:77:0x0178, B:22:0x0068, B:37:0x00c1, B:40:0x00cd, B:42:0x00dc, B:44:0x00e2, B:50:0x00ee, B:53:0x00ff, B:55:0x0113, B:57:0x0124, B:59:0x0139, B:66:0x014a, B:63:0x0142, B:68:0x014f, B:81:0x01a1, B:25:0x0077, B:27:0x007b, B:29:0x0084, B:31:0x008a, B:33:0x009b), top: B:89:0x0034 }] */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018a, code lost:
    
        if (r3 == r8) goto L79;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r18, com.streamflixreborn.streamflix.models.Video.Type r19, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r20) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeUnityProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.streamflixreborn.streamflix.providers.AnimeUnityProvider] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v27 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Throwable {
        C00841 c00841;
        String str2;
        ?? r3;
        String string;
        String string2;
        int i;
        Throwable th;
        List listP;
        String strH;
        Integer numK;
        String str3;
        String str4;
        String strD0;
        String string3;
        String strD1;
        String string4;
        String str5;
        String strD2;
        String string5;
        String strD3;
        String string6;
        String strD4;
        String strD5;
        String str6 = str;
        if (qj0Var instanceof C00841) {
            c00841 = (C00841) qj0Var;
            int i2 = c00841.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00841.label = i2 - Integer.MIN_VALUE;
            } else {
                c00841 = new C00841(qj0Var);
            }
        } else {
            c00841 = new C00841(qj0Var);
        }
        Object anime = c00841.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00841.label;
        try {
            if (i3 == 0) {
                o56.d(anime);
                AnimeUnityService animeUnityService = service;
                c00841.L$0 = this;
                c00841.L$1 = str6;
                c00841.label = 1;
                anime = animeUnityService.getAnime(str6, c00841);
                if (anime == tk0Var) {
                    return tk0Var;
                }
                r3 = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str6 = (String) c00841.L$1;
                AnimeUnityProvider animeUnityProvider = (AnimeUnityProvider) c00841.L$0;
                o56.d(anime);
                r3 = animeUnityProvider;
            }
            String str7 = str6;
            try {
                bx0 bx0Var = (bx0) anime;
                c11 c11VarB0 = bx0Var.b0("h1.title");
                String str8 = "";
                if (c11VarB0 == null || (strD5 = c11VarB0.d0()) == null || (string = c24.p0(strD5).toString()) == null) {
                    string = "";
                }
                c11 c11VarB1 = bx0Var.b0("div.description");
                if (c11VarB1 == null || (strD4 = c11VarB1.d0()) == null || (string2 = c24.p0(strD4).toString()) == null) {
                    string2 = "";
                }
                c11 c11VarB2 = bx0Var.b0("img.cover");
                String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                if (strH2 == null) {
                    strH2 = "";
                }
                c11 c11VarB3 = bx0Var.b0("div.info-item:has(strong:contains(Valutazione)) small");
                Double dG = (c11VarB3 == null || (strD3 = c11VarB3.d0()) == null || (string6 = c24.p0(strD3).toString()) == null) ? null : i24.g(string6);
                c11 c11VarB4 = bx0Var.b0("div.info-item:has(strong:contains(Anno)) small");
                String str9 = (c11VarB4 == null || (strD2 = c11VarB4.d0()) == null || (string5 = c24.p0(strD2).toString()) == null) ? "" : string5;
                c11 c11VarB5 = bx0Var.b0("div.info-item:has(strong:contains(Durata)) small");
                int i4 = 0;
                Integer numK2 = (c11VarB5 == null || (strD1 = c11VarB5.d0()) == null || (string4 = c24.p0(strD1).toString()) == null || (str5 = (String) ic0.V(c24.a0(string4, new String[]{" "}, 0, 6))) == null) ? null : j24.k(str5);
                ArrayList arrayList = new ArrayList();
                c11 c11VarB6 = bx0Var.b0("div.info-wrapper:has(strong:contains(Generi))");
                if (c11VarB6 != null) {
                    th = null;
                    f11 f11VarA0 = c11VarB6.a0("a.genre-link");
                    int size = f11VarA0.size();
                    boolean z = false;
                    while (i4 < size) {
                        Object obj = f11VarA0.get(i4);
                        i4++;
                        String strD6 = ((c11) obj).d0();
                        xv1.e(strD6, "text(...)");
                        String string7 = c24.p0(strD6).toString();
                        String str10 = string;
                        char[] cArr = new char[1];
                        cArr[z ? 1 : 0] = ',';
                        String strS0 = c24.s0(string7, cArr);
                        if (strS0.length() > 0) {
                            String lowerCase = strS0.toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            boolean z2 = z ? 1 : 0;
                            arrayList.add(new Genre(k24.q(lowerCase, " ", "-", z2), strS0, null, 4, null));
                            z = z2 ? 1 : 0;
                        }
                        string = str10;
                        z = z;
                    }
                    i = z ? 1 : 0;
                } else {
                    i = 0;
                    th = null;
                }
                String str11 = string;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                c11 c11VarB7 = bx0Var.b0("div.related-wrapper");
                if (c11VarB7 != null) {
                    f11 f11VarA1 = c11VarB7.a0("div.related-item");
                    int size2 = f11VarA1.size();
                    int i5 = i;
                    while (i5 < size2) {
                        Object obj2 = f11VarA1.get(i5);
                        i5++;
                        c11 c11Var = (c11) obj2;
                        try {
                            c11 c11VarB8 = c11Var.b0("a.unstile-a");
                            if (c11VarB8 != null) {
                                str3 = str8;
                                try {
                                    String strH3 = c11VarB8.h("href");
                                    xv1.c(strH3);
                                    if (strH3.length() > 0) {
                                        String strH0 = c24.h0(strH3, "/");
                                        c11 c11VarB9 = c11Var.b0("strong.related-anime-title");
                                        String str12 = (c11VarB9 == null || (strD0 = c11VarB9.d0()) == null || (string3 = c24.p0(strD0).toString()) == null) ? str3 : string3;
                                        c11 c11VarB10 = c11Var.b0("img");
                                        ?? H = c11VarB10 != null ? c11VarB10.h("src") : th;
                                        if (H == 0) {
                                            H = str3;
                                        }
                                        c11 c11VarB11 = c11Var.b0("div.related-info");
                                        ?? D0 = c11VarB11 != null ? c11VarB11.d0() : th;
                                        if (D0 == 0) {
                                            D0 = str3;
                                        }
                                        str4 = string2;
                                        try {
                                            boolean zW = c24.w(D0, "Movie", true);
                                            if (str12.length() > 0) {
                                                if (zW) {
                                                    arrayList2.add(new Movie(strH0, str12, null, null, null, null, null, null, r3.getImageUrl(H), null, null, null, null, null, null, null, false, 130812, null));
                                                } else {
                                                    arrayList3.add(new TvShow(strH0, str12, null, null, null, null, null, null, r3.getImageUrl(H), null, null, null, null, null, null, null, null, false, 261884, null));
                                                }
                                            }
                                        } catch (Exception unused) {
                                        }
                                        str8 = str3;
                                        string2 = str4;
                                    } else {
                                        str8 = str3;
                                    }
                                } catch (Exception unused2) {
                                    str4 = string2;
                                }
                            }
                        } catch (Exception unused3) {
                            str3 = str8;
                        }
                    }
                }
                String str13 = string2;
                ArrayList arrayListI0 = ic0.i0(arrayList3, arrayList2);
                c11 c11VarB12 = bx0Var.b0("video-player");
                int iIntValue = (c11VarB12 == null || (strH = c11VarB12.h("episodes_count")) == null || (numK = j24.k(strH)) == null) ? 0 : numK.intValue();
                if (iIntValue > 120) {
                    List<qw2> listCalculateEpisodeRanges = r3.calculateEpisodeRanges(iIntValue);
                    ArrayList arrayList4 = new ArrayList(kc0.B(listCalculateEpisodeRanges, 10));
                    int i6 = 0;
                    for (Object obj3 : listCalculateEpisodeRanges) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            jc0.A();
                            throw th;
                        }
                        qw2 qw2Var = (qw2) obj3;
                        int iIntValue2 = ((Number) qw2Var.R).intValue();
                        int iIntValue3 = ((Number) qw2Var.S).intValue();
                        arrayList4.add(new Season(str7 + "-" + iIntValue2 + "-" + iIntValue3, 0, iIntValue2 + "-" + iIntValue3, null, null, null, 56, null));
                        i6 = i7;
                    }
                    listP = arrayList4;
                } else {
                    listP = v66.p(new Season(str7, 0, "Episodi", null, null, null, 56, null));
                }
                return new TvShow(str7, str11, str13, str9, numK2, null, null, dG, r3.getImageUrl(strH2), null, null, null, listP, arrayList, null, null, arrayListI0, false, 183904, null);
            } catch (Exception unused4) {
                str2 = str7;
                return new TvShow(str2, "", null, null, null, null, null, null, "", null, null, null, null, null, null, null, null, false, 261884, null);
            }
        } catch (Exception unused5) {
            str2 = str6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        if (r0 == r4) goto L25;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r35, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r36) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeUnityProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return new VixcloudExtractor(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).extract(server.getSrc(), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:14:0x002e, B:48:0x00f7, B:19:0x0045, B:44:0x0098, B:22:0x004d, B:33:0x006d, B:35:0x0077, B:38:0x0081, B:25:0x0054, B:29:0x005e, B:40:0x0086), top: B:53:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C00861 c00861;
        AnimeUnityProvider animeUnityProvider;
        AnimeUnityProvider animeUnityProvider2;
        String strH;
        AnimeUnityProvider animeUnityProvider3;
        if (qj0Var instanceof C00861) {
            c00861 = (C00861) qj0Var;
            int i2 = c00861.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00861.label = i2 - Integer.MIN_VALUE;
            } else {
                c00861 = new C00861(qj0Var);
            }
        } else {
            c00861 = new C00861(qj0Var);
        }
        Object archivio = c00861.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00861.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    animeUnityProvider2 = (AnimeUnityProvider) c00861.L$0;
                    o56.d(archivio);
                    c11 c11VarB0 = ((bx0) archivio).b0("archivio");
                    strH = c11VarB0 != null ? c11VarB0.h("all_genres") : null;
                    if (strH == null) {
                        strH = "";
                    }
                    return animeUnityProvider2.parseGenresFromJson(strH);
                }
                if (i3 == 2) {
                    i = c00861.I$0;
                    str = (String) c00861.L$1;
                    animeUnityProvider = (AnimeUnityProvider) c00861.L$0;
                    o56.d(archivio);
                    tw1 tw1Var = new tw1();
                    tw1Var.y(str, "title");
                    tw1Var.z("type", false);
                    tw1Var.z(TMDb3.Params.Key.YEAR, false);
                    tw1Var.z("order", false);
                    tw1Var.z("status", false);
                    tw1Var.z("genres", false);
                    tw1Var.y(Integer.valueOf((i - 1) * 30), "offset");
                    tw1Var.z("dubbed", false);
                    tw1Var.z("season", false);
                    String string = tw1Var.toString();
                    xv1.e(string, "toString(...)");
                    Pattern pattern = tj2.d;
                    gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
                    AnimeUnityService animeUnityService = service;
                    c00861.L$0 = animeUnityProvider;
                    c00861.L$1 = null;
                    c00861.label = 3;
                    archivio = animeUnityService.getAnimes(gk3VarN, c00861);
                    if (archivio != tk0Var) {
                        animeUnityProvider3 = animeUnityProvider;
                    }
                    return tk0Var;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animeUnityProvider3 = (AnimeUnityProvider) c00861.L$0;
                o56.d(archivio);
                return animeUnityProvider3.parseAnimeFromJson(new tw1(((wl3) archivio).q()).h("records"));
            }
            o56.d(archivio);
            if (!c24.J(str)) {
                AnimeUnityService animeUnityService2 = service;
                c00861.L$0 = this;
                c00861.L$1 = str;
                c00861.I$0 = i;
                c00861.label = 2;
                if (animeUnityService2.getArchivio(c00861) != tk0Var) {
                    animeUnityProvider = this;
                    tw1 tw1Var2 = new tw1();
                    tw1Var2.y(str, "title");
                    tw1Var2.z("type", false);
                    tw1Var2.z(TMDb3.Params.Key.YEAR, false);
                    tw1Var2.z("order", false);
                    tw1Var2.z("status", false);
                    tw1Var2.z("genres", false);
                    tw1Var2.y(Integer.valueOf((i - 1) * 30), "offset");
                    tw1Var2.z("dubbed", false);
                    tw1Var2.z("season", false);
                    String string2 = tw1Var2.toString();
                    xv1.e(string2, "toString(...)");
                    Pattern pattern2 = tj2.d;
                    gk3 gk3VarN2 = im0.n(string2, ok5.a("application/json"));
                    AnimeUnityService animeUnityService3 = service;
                    c00861.L$0 = animeUnityProvider;
                    c00861.L$1 = null;
                    c00861.label = 3;
                    archivio = animeUnityService3.getAnimes(gk3VarN2, c00861);
                    if (archivio != tk0Var) {
                        animeUnityProvider3 = animeUnityProvider;
                        return animeUnityProvider3.parseAnimeFromJson(new tw1(((wl3) archivio).q()).h("records"));
                    }
                }
            } else {
                if (i > 1) {
                    return j21.R;
                }
                AnimeUnityService animeUnityService4 = service;
                c00861.L$0 = this;
                c00861.label = 1;
                archivio = animeUnityService4.getArchivio(c00861);
                if (archivio != tk0Var) {
                    animeUnityProvider2 = this;
                    c11 c11VarB1 = ((bx0) archivio).b0("archivio");
                    if (c11VarB1 != null) {
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    return animeUnityProvider2.parseGenresFromJson(strH);
                }
            }
            return tk0Var;
        } catch (Exception unused) {
        }
    }
}
