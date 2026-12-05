package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.DoodLaExtractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.c24;
import defpackage.ew2;
import defpackage.gk3;
import defpackage.hk3;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.ke0;
import defpackage.lv1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mv1;
import defpackage.o56;
import defpackage.ok5;
import defpackage.q46;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.su;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.ww1;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class EinschaltenProvider implements Provider {
    public static final EinschaltenProvider INSTANCE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final EinschaltenService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface EinschaltenService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final EinschaltenService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                r74 r74Var = new r74(21);
                r74Var.w(str);
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.S = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                return (EinschaltenService) t00.i(r74Var, EinschaltenService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getMovies$default(EinschaltenService einschaltenService, Integer num, int i, String str, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
                }
                if ((i2 & 4) != 0) {
                    str = "new";
                }
                return einschaltenService.getMovies(num, i, str, qj0Var);
            }
        }

        @tk1({EinschaltenProvider.USER_AGENT, "Content-Type: application/json"})
        @mg1("api/genres")
        Object getGenres(qj0<? super wl3> qj0Var);

        @tk1({EinschaltenProvider.USER_AGENT, "Content-Type: application/json"})
        @mg1("api/movies/{id}")
        Object getMovie(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super wl3> qj0Var);

        @tk1({EinschaltenProvider.USER_AGENT, "Content-Type: application/json"})
        @mg1("api/movies")
        Object getMovies(@me3("genreId") Integer num, @me3("pageNumber") int i, @me3("order") String str, qj0<? super wl3> qj0Var);

        @tk1({EinschaltenProvider.USER_AGENT, "Content-Type: application/json"})
        @mg1("api/movies/{id}/watch")
        Object getWatch(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super wl3> qj0Var);

        @tk1({EinschaltenProvider.USER_AGENT, "Content-Type: application/json"})
        @ew2("api/search")
        Object search(@su hk3 hk3Var, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getGenre$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {296, 313, 321}, m = "getGenre")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {146, 149, 155, 158}, m = "getHome")
    public static final class C01611 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01611(qj0<? super C01611> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {237, 249}, m = "getMovie")
    public static final class C01621 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public C01621(qj0<? super C01621> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {217, 226}, m = "getMovies")
    public static final class C01631 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01631(qj0<? super C01631> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getPosterUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {96}, m = "getPosterUrl")
    public static final class C01641 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01641(qj0<? super C01641> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getPosterUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {336}, m = "getServers")
    public static final class C01651 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01651(qj0<? super C01651> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$getTmdbMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {110}, m = "getTmdbMovie")
    public static final class C01661 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01661(qj0<? super C01661> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.getTmdbMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$parseMoviesFromJsonArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {128}, m = "parseMoviesFromJsonArray")
    public static final class C01671 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C01671(qj0<? super C01671> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.parseMoviesFromJsonArray(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.EinschaltenProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.EinschaltenProvider", f = "EinschaltenProvider.kt", l = {174, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 209}, m = "search")
    public static final class C01681 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01681(qj0<? super C01681> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EinschaltenProvider.this.search(null, 0, this);
        }
    }

    static {
        EinschaltenProvider einschaltenProvider = new EinschaltenProvider();
        INSTANCE = einschaltenProvider;
        name = "Einschalten";
        baseUrl = "https://einschalten.in";
        logo = "https://images2.imgbox.com/74/12/NBWU0dNi_o.png";
        language = TranslateLanguage.GERMAN;
        service = EinschaltenService.Companion.build(einschaltenProvider.getBaseUrl());
    }

    private EinschaltenProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPosterUrl(String str, String str2, qj0<? super String> qj0Var) {
        C01641 c01641;
        String poster;
        if (qj0Var instanceof C01641) {
            c01641 = (C01641) qj0Var;
            int i = c01641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01641.label = i - Integer.MIN_VALUE;
            } else {
                c01641 = new C01641(qj0Var);
            }
        } else {
            c01641 = new C01641(qj0Var);
        }
        Object movieById = c01641.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01641.label;
        try {
            if (i2 == 0) {
                o56.d(movieById);
                if (!c24.J(str2)) {
                    return sc0.f(getBaseUrl(), "/api/image/poster", str2);
                }
                Integer numK = j24.k(str);
                if (numK != null) {
                    TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                    int iIntValue = numK.intValue();
                    String language2 = getLanguage();
                    c01641.label = 1;
                    movieById = tmdbUtils.getMovieById(iIntValue, language2, c01641);
                    if (movieById == tk0Var) {
                        return tk0Var;
                    }
                }
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(movieById);
            Movie movie = (Movie) movieById;
            return (movie == null || (poster = movie.getPoster()) == null) ? "" : poster;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTmdbMovie(String str, qj0<? super Movie> qj0Var) {
        C01661 c01661;
        if (qj0Var instanceof C01661) {
            c01661 = (C01661) qj0Var;
            int i = c01661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01661.label = i - Integer.MIN_VALUE;
            } else {
                c01661 = new C01661(qj0Var);
            }
        } else {
            c01661 = new C01661(qj0Var);
        }
        Object movieById = c01661.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01661.label;
        try {
            if (i2 == 0) {
                o56.d(movieById);
                Integer numK = j24.k(str);
                if (numK != null) {
                    TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                    int iIntValue = numK.intValue();
                    String language2 = getLanguage();
                    c01661.label = 1;
                    movieById = tmdbUtils.getMovieById(iIntValue, language2, c01661);
                    if (movieById == tk0Var) {
                        return tk0Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(movieById);
            return (Movie) movieById;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c1 -> B:28:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object parseMoviesFromJsonArray(defpackage.rw1 r29, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r30) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.EinschaltenProvider.parseMoviesFromJsonArray(rw1, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) throws Exception {
        throw new Exception("TV shows not supported");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019d A[Catch: Exception -> 0x0059, TryCatch #5 {Exception -> 0x0059, blocks: (B:19:0x0054, B:99:0x018a, B:101:0x019d, B:102:0x01a2), top: B:125:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:129:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1 A[EDGE_INSN: B:50:0x00f1->B:64:0x0111 BREAK  A[LOOP:0: B:42:0x00cc->B:59:0x0103]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0125 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x013f A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0154  */
    /* JADX WARN: Code duplicated, block: B:87:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0163 A[Catch: Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:35:0x009e, B:37:0x00bf, B:41:0x00c9, B:42:0x00cc, B:44:0x00d4, B:46:0x00e7, B:51:0x00f2, B:52:0x00f6, B:53:0x00f7, B:59:0x0103, B:60:0x0107, B:61:0x010b, B:62:0x010c, B:63:0x0110, B:45:0x00dd, B:64:0x0111, B:65:0x011e, B:67:0x0125, B:69:0x012e, B:72:0x0135, B:74:0x013b, B:76:0x013f, B:79:0x0145, B:81:0x014d, B:89:0x015e, B:90:0x0162, B:91:0x0163, B:92:0x0169), top: B:116:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        AnonymousClass1 anonymousClass1;
        int iIntValue;
        int i2;
        EinschaltenProvider einschaltenProvider;
        Object genres;
        String str2;
        String str3;
        String str4;
        EinschaltenProvider einschaltenProvider2;
        ww1 ww1Var;
        ArrayList arrayList;
        char c;
        Iterator it;
        String strW;
        int iNextInt;
        Object obj;
        tw1 tw1Var;
        char c2;
        char c3;
        rw1 rw1VarS;
        String str5 = str;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object movies = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i4 = anonymousClass1.label;
        j21 j21Var = j21.R;
        String str6 = "";
        if (i4 == 0) {
            o56.d(movies);
            Integer numK = j24.k(str5);
            if (numK == null) {
                return new Genre(str5, "", j21Var);
            }
            iIntValue = numK.intValue();
            try {
                EinschaltenService einschaltenService = service;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = str5;
                i2 = i;
                try {
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.I$1 = iIntValue;
                    anonymousClass1.label = 1;
                    genres = einschaltenService.getGenres(anonymousClass1);
                    if (genres != tk0Var) {
                        einschaltenProvider = this;
                        ww1Var = new ww1(((wl3) genres).q(), new im0(16));
                        arrayList = new ArrayList();
                        if (ww1Var.c() == '[') {
                            throw ww1Var.f("A JSONArray text must start with '['");
                        }
                        c = ww1Var.c();
                        if (c != 0) {
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        if (c != ']') {
                            ww1Var.a();
                            while (true) {
                                if (ww1Var.c() == ',') {
                                    ww1Var.a();
                                    arrayList.add(tw1.c);
                                } else {
                                    ww1Var.a();
                                    arrayList.add(ww1Var.e());
                                }
                                c2 = ww1Var.c();
                                if (c2 != 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c2 != ',') {
                                    if (c2 != ']') {
                                        throw ww1Var.f("Expected a ',' or ']'");
                                    }
                                    break;
                                    break;
                                }
                                c3 = ww1Var.c();
                                if (c3 != 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c3 != ']') {
                                    break;
                                }
                                ww1Var.a();
                            }
                        }
                        it = q46.h(0, arrayList.size()).iterator();
                        do {
                            if (((lv1) it).T) {
                                strW = null;
                                break;
                            }
                            iNextInt = ((lv1) it).nextInt();
                            if (iNextInt >= 0) {
                                obj = null;
                            } else {
                                obj = null;
                            }
                            if (obj instanceof tw1) {
                                tw1Var = (tw1) obj;
                            } else {
                                tw1Var = null;
                            }
                            if (tw1Var == null) {
                                strW = null;
                            } else {
                                strW = null;
                            }
                        } while (strW == null);
                        if (strW == null) {
                            str6 = strW;
                        }
                        EinschaltenService einschaltenService2 = service;
                        Integer num = new Integer(iIntValue);
                        anonymousClass1.L$0 = einschaltenProvider;
                        anonymousClass1.L$1 = str5;
                        anonymousClass1.L$2 = str6;
                        anonymousClass1.label = 2;
                        movies = einschaltenService2.getMovies(num, i2, "new", anonymousClass1);
                        if (movies != tk0Var) {
                            str4 = str5;
                            einschaltenProvider2 = einschaltenProvider;
                            str3 = str6;
                            rw1VarS = new tw1(((wl3) movies).q()).s("data");
                            if (rw1VarS == null) {
                                rw1VarS = new rw1();
                            }
                            anonymousClass1.L$0 = str4;
                            anonymousClass1.L$1 = str3;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 3;
                            movies = einschaltenProvider2.parseMoviesFromJsonArray(rw1VarS, anonymousClass1);
                            if (movies != tk0Var) {
                                str2 = str4;
                                return new Genre(str2, str3, (List) movies);
                            }
                        }
                    }
                } catch (Exception unused) {
                    einschaltenProvider = this;
                }
            } catch (Exception unused2) {
                i2 = i;
            }
            return tk0Var;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) anonymousClass1.L$1;
                str2 = (String) anonymousClass1.L$0;
                try {
                    o56.d(movies);
                    return new Genre(str2, str3, (List) movies);
                } catch (Exception unused3) {
                    return new Genre(str2, str3, j21Var);
                }
            }
            str3 = (String) anonymousClass1.L$2;
            str4 = (String) anonymousClass1.L$1;
            einschaltenProvider2 = (EinschaltenProvider) anonymousClass1.L$0;
            try {
                o56.d(movies);
                rw1VarS = new tw1(((wl3) movies).q()).s("data");
                if (rw1VarS == null) {
                    rw1VarS = new rw1();
                }
                anonymousClass1.L$0 = str4;
                anonymousClass1.L$1 = str3;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                movies = einschaltenProvider2.parseMoviesFromJsonArray(rw1VarS, anonymousClass1);
                if (movies != tk0Var) {
                    str2 = str4;
                    return new Genre(str2, str3, (List) movies);
                }
                return tk0Var;
            } catch (Exception unused4) {
                str2 = str4;
                return new Genre(str2, str3, j21Var);
            }
        }
        int i5 = anonymousClass1.I$1;
        int i6 = anonymousClass1.I$0;
        String str7 = (String) anonymousClass1.L$1;
        EinschaltenProvider einschaltenProvider3 = (EinschaltenProvider) anonymousClass1.L$0;
        try {
            o56.d(movies);
            iIntValue = i5;
            str5 = str7;
            einschaltenProvider = einschaltenProvider3;
            i2 = i6;
            genres = movies;
            try {
                ww1Var = new ww1(((wl3) genres).q(), new im0(16));
                arrayList = new ArrayList();
                if (ww1Var.c() == '[') {
                    throw ww1Var.f("A JSONArray text must start with '['");
                }
                c = ww1Var.c();
                if (c != 0) {
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                if (c != ']') {
                    ww1Var.a();
                    while (true) {
                        if (ww1Var.c() == ',') {
                            ww1Var.a();
                            arrayList.add(tw1.c);
                        } else {
                            ww1Var.a();
                            arrayList.add(ww1Var.e());
                        }
                        c2 = ww1Var.c();
                        if (c2 != 0) {
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        if (c2 != ',') {
                            if (c2 != ']') {
                                break;
                            }
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        c3 = ww1Var.c();
                        if (c3 != 0) {
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        if (c3 != ']' || c3 == ',') {
                            break;
                            break;
                        }
                        ww1Var.a();
                    }
                }
                it = q46.h(0, arrayList.size()).iterator();
                do {
                    if (((lv1) it).T) {
                        strW = null;
                        break;
                    }
                    iNextInt = ((lv1) it).nextInt();
                    if (iNextInt >= 0 || iNextInt >= arrayList.size()) {
                        obj = null;
                    } else {
                        obj = arrayList.get(iNextInt);
                    }
                    if (obj instanceof tw1) {
                        tw1Var = (tw1) obj;
                    } else {
                        tw1Var = null;
                    }
                    if (tw1Var == null && tw1Var.r(0, TranslateLanguage.INDONESIAN) == iIntValue) {
                        strW = tw1Var.w("name", "");
                    } else {
                        strW = null;
                    }
                } while (strW == null);
                if (strW == null) {
                    str6 = strW;
                }
                try {
                    EinschaltenService einschaltenService3 = service;
                    Integer num2 = new Integer(iIntValue);
                    anonymousClass1.L$0 = einschaltenProvider;
                    anonymousClass1.L$1 = str5;
                    anonymousClass1.L$2 = str6;
                    anonymousClass1.label = 2;
                    movies = einschaltenService3.getMovies(num2, i2, "new", anonymousClass1);
                    if (movies != tk0Var) {
                        str4 = str5;
                        einschaltenProvider2 = einschaltenProvider;
                        str3 = str6;
                        rw1VarS = new tw1(((wl3) movies).q()).s("data");
                        if (rw1VarS == null) {
                            rw1VarS = new rw1();
                        }
                        anonymousClass1.L$0 = str4;
                        anonymousClass1.L$1 = str3;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        movies = einschaltenProvider2.parseMoviesFromJsonArray(rw1VarS, anonymousClass1);
                        if (movies != tk0Var) {
                            str2 = str4;
                            return new Genre(str2, str3, (List) movies);
                        }
                    }
                    return tk0Var;
                } catch (Exception unused5) {
                    str2 = str5;
                    str3 = str6;
                    return new Genre(str2, str3, j21Var);
                }
            } catch (Exception unused6) {
            }
        } catch (Exception unused7) {
            iIntValue = i5;
            str5 = str7;
            einschaltenProvider = einschaltenProvider3;
            i2 = i6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2 A[Catch: Exception -> 0x004d, TryCatch #0 {Exception -> 0x004d, blocks: (B:20:0x0048, B:48:0x00ce, B:50:0x00df, B:51:0x00e4, B:24:0x0058, B:41:0x00aa, B:43:0x00b2, B:44:0x00bc, B:27:0x0064, B:34:0x0086, B:36:0x0097, B:37:0x009c), top: B:62:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df A[Catch: Exception -> 0x004d, TryCatch #0 {Exception -> 0x004d, blocks: (B:20:0x0048, B:48:0x00ce, B:50:0x00df, B:51:0x00e4, B:24:0x0058, B:41:0x00aa, B:43:0x00b2, B:44:0x00bc, B:27:0x0064, B:34:0x0086, B:36:0x0097, B:37:0x009c), top: B:62:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa A[Catch: Exception -> 0x0106, TRY_LEAVE, TryCatch #1 {Exception -> 0x0106, blocks: (B:15:0x0033, B:55:0x00f2, B:57:0x00fa), top: B:64:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01611 c01611;
        List list;
        EinschaltenProvider einschaltenProvider;
        EinschaltenProvider einschaltenProvider2;
        List list2;
        List list3;
        EinschaltenProvider einschaltenProvider3;
        rw1 rw1VarS;
        ?? r0;
        List list4;
        if (qj0Var instanceof C01611) {
            c01611 = (C01611) qj0Var;
            int i = c01611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01611.label = i - Integer.MIN_VALUE;
            } else {
                c01611 = new C01611(qj0Var);
            }
        } else {
            c01611 = new C01611(qj0Var);
        }
        Object moviesFromJsonArray = c01611.result;
        tk0 tk0Var = tk0.R;
        ?? r2 = c01611.label;
        try {
            if (r2 == 0) {
                o56.d(moviesFromJsonArray);
                ArrayList arrayList = new ArrayList();
                try {
                    EinschaltenService einschaltenService = service;
                    c01611.L$0 = this;
                    c01611.L$1 = arrayList;
                    c01611.label = 1;
                    Object movies = einschaltenService.getMovies(null, 1, "new", c01611);
                    if (movies != tk0Var) {
                        list = arrayList;
                        moviesFromJsonArray = movies;
                        einschaltenProvider = this;
                    }
                    return tk0Var;
                } catch (Exception unused) {
                    return arrayList;
                }
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    if (r2 != 3) {
                        if (r2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r0 = (List) c01611.L$0;
                        try {
                            o56.d(moviesFromJsonArray);
                            r0 = r0;
                            list4 = (List) moviesFromJsonArray;
                            if (!list4.isEmpty()) {
                                r0.add(new Category("Zuletzt hinzugefügte Filme", list4));
                            }
                            return r0;
                        } catch (Exception unused2) {
                            return r0;
                        }
                    }
                    List list5 = (List) c01611.L$1;
                    einschaltenProvider3 = (EinschaltenProvider) c01611.L$0;
                    o56.d(moviesFromJsonArray);
                    r2 = list5;
                    rw1VarS = new tw1(((wl3) moviesFromJsonArray).q()).s("data");
                    if (rw1VarS == null) {
                        rw1VarS = new rw1();
                    }
                    c01611.L$0 = r2;
                    c01611.L$1 = null;
                    c01611.label = 4;
                    moviesFromJsonArray = einschaltenProvider3.parseMoviesFromJsonArray(rw1VarS, c01611);
                    if (moviesFromJsonArray != tk0Var) {
                        r0 = r2;
                        list4 = (List) moviesFromJsonArray;
                        if (!list4.isEmpty()) {
                            r0.add(new Category("Zuletzt hinzugefügte Filme", list4));
                        }
                        return r0;
                    }
                    return tk0Var;
                }
                List list6 = (List) c01611.L$1;
                einschaltenProvider2 = (EinschaltenProvider) c01611.L$0;
                o56.d(moviesFromJsonArray);
                list2 = list6;
                list3 = (List) moviesFromJsonArray;
                if (!list3.isEmpty()) {
                    list2.add(new Category("Neue Filme", list3));
                }
                EinschaltenService einschaltenService2 = service;
                c01611.L$0 = einschaltenProvider2;
                c01611.L$1 = list2;
                c01611.label = 3;
                moviesFromJsonArray = einschaltenService2.getMovies(null, 1, "added", c01611);
                if (moviesFromJsonArray == tk0Var) {
                    einschaltenProvider3 = einschaltenProvider2;
                    r2 = list2;
                    rw1VarS = new tw1(((wl3) moviesFromJsonArray).q()).s("data");
                    if (rw1VarS == null) {
                        rw1VarS = new rw1();
                    }
                    c01611.L$0 = r2;
                    c01611.L$1 = null;
                    c01611.label = 4;
                    moviesFromJsonArray = einschaltenProvider3.parseMoviesFromJsonArray(rw1VarS, c01611);
                    if (moviesFromJsonArray != tk0Var) {
                        r0 = r2;
                        list4 = (List) moviesFromJsonArray;
                        if (!list4.isEmpty()) {
                            r0.add(new Category("Zuletzt hinzugefügte Filme", list4));
                        }
                        return r0;
                    }
                }
                return tk0Var;
            }
            List list7 = (List) c01611.L$1;
            einschaltenProvider = (EinschaltenProvider) c01611.L$0;
            o56.d(moviesFromJsonArray);
            list = list7;
            rw1 rw1VarS2 = new tw1(((wl3) moviesFromJsonArray).q()).s("data");
            if (rw1VarS2 == null) {
                rw1VarS2 = new rw1();
            }
            c01611.L$0 = einschaltenProvider;
            c01611.L$1 = list;
            c01611.label = 2;
            moviesFromJsonArray = einschaltenProvider.parseMoviesFromJsonArray(rw1VarS2, c01611);
            if (moviesFromJsonArray != tk0Var) {
                einschaltenProvider2 = einschaltenProvider;
                list2 = list;
                list3 = (List) moviesFromJsonArray;
                if (!list3.isEmpty()) {
                    list2.add(new Category("Neue Filme", list3));
                }
                EinschaltenService einschaltenService3 = service;
                c01611.L$0 = einschaltenProvider2;
                c01611.L$1 = list2;
                c01611.label = 3;
                moviesFromJsonArray = einschaltenService3.getMovies(null, 1, "added", c01611);
                if (moviesFromJsonArray == tk0Var) {
                    einschaltenProvider3 = einschaltenProvider2;
                    r2 = list2;
                    rw1VarS = new tw1(((wl3) moviesFromJsonArray).q()).s("data");
                    if (rw1VarS == null) {
                        rw1VarS = new rw1();
                    }
                    c01611.L$0 = r2;
                    c01611.L$1 = null;
                    c01611.label = 4;
                    moviesFromJsonArray = einschaltenProvider3.parseMoviesFromJsonArray(rw1VarS, c01611);
                    if (moviesFromJsonArray != tk0Var) {
                        r0 = r2;
                        list4 = (List) moviesFromJsonArray;
                        if (!list4.isEmpty()) {
                            r0.add(new Category("Zuletzt hinzugefügte Filme", list4));
                        }
                        return r0;
                    }
                }
            }
            return tk0Var;
        } catch (Exception unused3) {
            return r2;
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

    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:103:0x0228  */
    /* JADX WARN: Code duplicated, block: B:106:0x0230  */
    /* JADX WARN: Code duplicated, block: B:110:0x023a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0192 A[EDGE_INSN: B:113:0x0192->B:59:0x0192 BREAK  A[LOOP:0: B:50:0x014d->B:58:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0118  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0154  */
    /* JADX WARN: Code duplicated, block: B:54:0x015e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0163  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0194 A[PHI: r7 r14
  0x0194: PHI (r7v8 java.util.List) = (r7v12 java.util.List), (r7v13 java.util.List) binds: [B:64:0x019f, B:59:0x0192] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r14v4 java.lang.String) = (r14v2 java.lang.String), (r14v5 java.lang.String) binds: [B:64:0x019f, B:59:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0197  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee A[PHI: r11
  0x01ee: PHI (r11v3 java.lang.String) = (r11v2 java.lang.String), (r11v4 java.lang.String) binds: [B:76:0x01ba, B:80:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb A[PHI: r4
  0x01fb: PHI (r4v3 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:83:0x01f3, B:85:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0204  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208 A[PHI: r5
  0x0208: PHI (r5v5 java.lang.Double) = (r5v4 java.lang.Double), (r5v6 java.lang.Double) binds: [B:88:0x0200, B:90:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0216  */
    /* JADX WARN: Code duplicated, block: B:97:0x021a  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01621 c01621;
        EinschaltenProvider einschaltenProvider;
        String strW;
        String strW2;
        String strW3;
        String str2;
        String str3;
        EinschaltenProvider einschaltenProvider2;
        rw1 rw1Var;
        Integer runtime;
        Double rating;
        Movie movie;
        String str4;
        String poster;
        j21 j21Var;
        String str5;
        List list;
        List<Genre> genres;
        String str6;
        String str7;
        Integer num;
        Double d;
        String banner;
        List<People> list2;
        List<Show> list3;
        List<Show> recommendations;
        List<People> cast;
        Calendar released;
        String str8;
        String overview;
        List list4;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        lv1 lv1Var;
        tw1 tw1VarJ;
        String str9;
        Genre genre;
        String str10 = str;
        if (qj0Var instanceof C01621) {
            c01621 = (C01621) qj0Var;
            int i = c01621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01621.label = i - Integer.MIN_VALUE;
            } else {
                c01621 = new C01621(qj0Var);
            }
        } else {
            c01621 = new C01621(qj0Var);
        }
        Object movie2 = c01621.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01621.label;
        String str11 = "";
        if (i2 == 0) {
            o56.d(movie2);
            EinschaltenService einschaltenService = service;
            c01621.L$0 = this;
            c01621.L$1 = str10;
            c01621.label = 1;
            movie2 = einschaltenService.getMovie(str10, c01621);
            if (movie2 != tk0Var) {
                einschaltenProvider = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            str10 = (String) c01621.L$1;
            einschaltenProvider = (EinschaltenProvider) c01621.L$0;
            o56.d(movie2);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rw1Var = (rw1) c01621.L$8;
            runtime = (Integer) c01621.L$7;
            rating = (Double) c01621.L$6;
            str3 = (String) c01621.L$5;
            strW3 = (String) c01621.L$4;
            strW2 = (String) c01621.L$3;
            strW = (String) c01621.L$2;
            String str12 = (String) c01621.L$1;
            einschaltenProvider2 = (EinschaltenProvider) c01621.L$0;
            o56.d(movie2);
            str2 = str12;
        }
        String str13 = strW;
        movie = (Movie) movie2;
        xv1.c(strW3);
        if (!c24.J(strW3)) {
            if (movie != null || (poster = movie.getPoster()) == null) {
                str4 = str11;
            }
            j21Var = j21.R;
            if (rw1Var != null) {
                arrayList = rw1Var.R;
                if (arrayList.size() > 0) {
                    mv1 mv1VarH = q46.h(0, arrayList.size());
                    arrayList2 = new ArrayList();
                    it = mv1VarH.iterator();
                    while (true) {
                        lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            break;
                        }
                        tw1VarJ = rw1Var.j(lv1Var.nextInt());
                        if (tw1VarJ == null) {
                            genre = null;
                            str9 = str11;
                        } else {
                            String strValueOf = String.valueOf(tw1VarJ.r(0, TranslateLanguage.INDONESIAN));
                            str9 = str11;
                            String strW4 = tw1VarJ.w("name", str9);
                            xv1.e(strW4, "optString(...)");
                            genre = new Genre(strValueOf, strW4, null, 4, null);
                        }
                        if (genre != null) {
                            arrayList2.add(genre);
                        }
                        str11 = str9;
                    }
                    str5 = str11;
                    list4 = arrayList2;
                } else {
                    str5 = str11;
                    if (movie != null) {
                        genres = movie.getGenres();
                        list4 = genres;
                        if (genres == null) {
                        }
                    }
                    list = j21Var;
                }
                list = list4;
            } else {
                str5 = str11;
                if (movie != null) {
                    genres = movie.getGenres();
                    list4 = genres;
                    if (genres == null) {
                        list = list4;
                    }
                }
                list = j21Var;
            }
            if (c24.J(strW2)) {
                if (movie != null || (overview = movie.getOverview()) == null) {
                    str8 = str5;
                } else {
                    str8 = overview;
                }
                str6 = str8;
            } else {
                str6 = strW2;
            }
            if (str3 != null) {
                str7 = str3;
            } else if (movie != null || (released = movie.getReleased()) == null) {
                str7 = null;
            } else {
                str3 = released.get(1) + "-" + (released.get(2) + 1) + "-" + released.get(5);
                str7 = str3;
            }
            if (runtime != null) {
                num = runtime;
            } else if (movie != null) {
                runtime = movie.getRuntime();
                num = runtime;
            } else {
                num = null;
            }
            if (rating != null) {
                d = rating;
            } else if (movie != null) {
                rating = movie.getRating();
                d = rating;
            } else {
                d = null;
            }
            if (movie != null) {
                banner = movie.getBanner();
            } else {
                banner = null;
            }
            if (movie != null || (cast = movie.getCast()) == null) {
                list2 = j21Var;
            } else {
                list2 = cast;
            }
            String trailer = movie != null ? movie.getTrailer() : null;
            if (movie != null || (recommendations = movie.getRecommendations()) == null) {
                list3 = j21Var;
            } else {
                list3 = recommendations;
            }
            xv1.c(str13);
            return new Movie(str2, str13, str6, str7, num, trailer, null, d, str4, banner, null, null, list, null, list2, list3, false, 76864, null);
        }
        poster = sc0.f(einschaltenProvider2.getBaseUrl(), "/api/image/poster", strW3);
        str4 = poster;
        j21Var = j21.R;
        if (rw1Var != null) {
            arrayList = rw1Var.R;
            if (arrayList.size() > 0) {
                mv1 mv1VarH2 = q46.h(0, arrayList.size());
                arrayList2 = new ArrayList();
                it = mv1VarH2.iterator();
                while (true) {
                    lv1Var = (lv1) it;
                    if (lv1Var.T) {
                        break;
                        break;
                    }
                    tw1VarJ = rw1Var.j(lv1Var.nextInt());
                    if (tw1VarJ == null) {
                        genre = null;
                        str9 = str11;
                    } else {
                        String strValueOf2 = String.valueOf(tw1VarJ.r(0, TranslateLanguage.INDONESIAN));
                        str9 = str11;
                        String strW5 = tw1VarJ.w("name", str9);
                        xv1.e(strW5, "optString(...)");
                        genre = new Genre(strValueOf2, strW5, null, 4, null);
                    }
                    if (genre != null) {
                        arrayList2.add(genre);
                    }
                    str11 = str9;
                }
                str5 = str11;
                list4 = arrayList2;
            } else {
                str5 = str11;
                if (movie != null) {
                    genres = movie.getGenres();
                    list4 = genres;
                    if (genres == null) {
                    }
                }
                list = j21Var;
            }
            list = list4;
        } else {
            str5 = str11;
            if (movie != null) {
                genres = movie.getGenres();
                list4 = genres;
                if (genres == null) {
                    list = list4;
                }
            }
            list = j21Var;
        }
        if (c24.J(strW2)) {
            if (movie != null) {
                str8 = str5;
            } else {
                str8 = str5;
            }
            str6 = str8;
        } else {
            str6 = strW2;
        }
        if (str3 != null) {
            str7 = str3;
        } else {
            if (movie != null) {
            }
            str7 = null;
        }
        if (runtime != null) {
            num = runtime;
        } else if (movie != null) {
            runtime = movie.getRuntime();
            num = runtime;
        } else {
            num = null;
        }
        if (rating != null) {
            d = rating;
        } else if (movie != null) {
            rating = movie.getRating();
            d = rating;
        } else {
            d = null;
        }
        if (movie != null) {
            banner = movie.getBanner();
        } else {
            banner = null;
        }
        if (movie != null) {
            list2 = j21Var;
        } else {
            list2 = j21Var;
        }
        String trailer2 = movie != null ? movie.getTrailer() : null;
        if (movie != null) {
            list3 = j21Var;
        } else {
            list3 = j21Var;
        }
        xv1.c(str13);
        return new Movie(str2, str13, str6, str7, num, trailer2, null, d, str4, banner, null, null, list, null, list2, list3, false, 76864, null);
        tw1 tw1Var = new tw1(((wl3) movie2).q());
        strW = tw1Var.w("title", "");
        strW2 = tw1Var.w("overview", "");
        strW3 = tw1Var.w("posterPath", "");
        String strW6 = tw1Var.w("releaseDate", "");
        xv1.c(strW6);
        if (c24.J(strW6)) {
            strW6 = null;
        }
        Double d2 = new Double(tw1Var.q("voteAverage", 0.0d));
        if (d2.doubleValue() <= 0.0d) {
            d2 = null;
        }
        Integer num2 = new Integer(tw1Var.r(0, "runtime"));
        if (num2.intValue() <= 0) {
            num2 = null;
        }
        rw1 rw1VarS = tw1Var.s("genres");
        c01621.L$0 = einschaltenProvider;
        c01621.L$1 = str10;
        c01621.L$2 = strW;
        c01621.L$3 = strW2;
        c01621.L$4 = strW3;
        c01621.L$5 = strW6;
        c01621.L$6 = d2;
        c01621.L$7 = num2;
        c01621.L$8 = rw1VarS;
        c01621.label = 2;
        Object tmdbMovie = einschaltenProvider.getTmdbMovie(str10, c01621);
        if (tmdbMovie != tk0Var) {
            str2 = str10;
            str3 = strW6;
            movie2 = tmdbMovie;
            einschaltenProvider2 = einschaltenProvider;
            rw1Var = rw1VarS;
            runtime = num2;
            rating = d2;
            String str14 = strW;
            movie = (Movie) movie2;
            xv1.c(strW3);
            if (!c24.J(strW3)) {
                if (movie != null) {
                }
                str4 = str11;
                j21Var = j21.R;
                if (rw1Var != null) {
                    arrayList = rw1Var.R;
                    if (arrayList.size() > 0) {
                        mv1 mv1VarH3 = q46.h(0, arrayList.size());
                        arrayList2 = new ArrayList();
                        it = mv1VarH3.iterator();
                        while (true) {
                            lv1Var = (lv1) it;
                            if (lv1Var.T) {
                                break;
                                break;
                            }
                            tw1VarJ = rw1Var.j(lv1Var.nextInt());
                            if (tw1VarJ == null) {
                                genre = null;
                                str9 = str11;
                            } else {
                                String strValueOf3 = String.valueOf(tw1VarJ.r(0, TranslateLanguage.INDONESIAN));
                                str9 = str11;
                                String strW7 = tw1VarJ.w("name", str9);
                                xv1.e(strW7, "optString(...)");
                                genre = new Genre(strValueOf3, strW7, null, 4, null);
                            }
                            if (genre != null) {
                                arrayList2.add(genre);
                            }
                            str11 = str9;
                        }
                        str5 = str11;
                        list4 = arrayList2;
                    } else {
                        str5 = str11;
                        if (movie != null) {
                            genres = movie.getGenres();
                            list4 = genres;
                            if (genres == null) {
                            }
                        }
                        list = j21Var;
                    }
                    list = list4;
                } else {
                    str5 = str11;
                    if (movie != null) {
                        genres = movie.getGenres();
                        list4 = genres;
                        if (genres == null) {
                            list = list4;
                        }
                    }
                    list = j21Var;
                }
                if (c24.J(strW2)) {
                    if (movie != null) {
                        str8 = str5;
                    } else {
                        str8 = str5;
                    }
                    str6 = str8;
                } else {
                    str6 = strW2;
                }
                if (str3 != null) {
                    str7 = str3;
                } else {
                    if (movie != null) {
                    }
                    str7 = null;
                }
                if (runtime != null) {
                    num = runtime;
                } else if (movie != null) {
                    runtime = movie.getRuntime();
                    num = runtime;
                } else {
                    num = null;
                }
                if (rating != null) {
                    d = rating;
                } else if (movie != null) {
                    rating = movie.getRating();
                    d = rating;
                } else {
                    d = null;
                }
                if (movie != null) {
                    banner = movie.getBanner();
                } else {
                    banner = null;
                }
                if (movie != null) {
                    list2 = j21Var;
                } else {
                    list2 = j21Var;
                }
                String trailer3 = movie != null ? movie.getTrailer() : null;
                if (movie != null) {
                    list3 = j21Var;
                } else {
                    list3 = j21Var;
                }
                xv1.c(str14);
                return new Movie(str2, str14, str6, str7, num, trailer3, null, d, str4, banner, null, null, list, null, list2, list3, false, 76864, null);
            }
            poster = sc0.f(einschaltenProvider2.getBaseUrl(), "/api/image/poster", strW3);
            str4 = poster;
            j21Var = j21.R;
            if (rw1Var != null) {
                arrayList = rw1Var.R;
                if (arrayList.size() > 0) {
                    mv1 mv1VarH4 = q46.h(0, arrayList.size());
                    arrayList2 = new ArrayList();
                    it = mv1VarH4.iterator();
                    while (true) {
                        lv1Var = (lv1) it;
                        if (lv1Var.T) {
                            break;
                            break;
                        }
                        tw1VarJ = rw1Var.j(lv1Var.nextInt());
                        if (tw1VarJ == null) {
                            genre = null;
                            str9 = str11;
                        } else {
                            String strValueOf4 = String.valueOf(tw1VarJ.r(0, TranslateLanguage.INDONESIAN));
                            str9 = str11;
                            String strW8 = tw1VarJ.w("name", str9);
                            xv1.e(strW8, "optString(...)");
                            genre = new Genre(strValueOf4, strW8, null, 4, null);
                        }
                        if (genre != null) {
                            arrayList2.add(genre);
                        }
                        str11 = str9;
                    }
                    str5 = str11;
                    list4 = arrayList2;
                } else {
                    str5 = str11;
                    if (movie != null) {
                        genres = movie.getGenres();
                        list4 = genres;
                        if (genres == null) {
                        }
                    }
                    list = j21Var;
                }
                list = list4;
            } else {
                str5 = str11;
                if (movie != null) {
                    genres = movie.getGenres();
                    list4 = genres;
                    if (genres == null) {
                        list = list4;
                    }
                }
                list = j21Var;
            }
            if (c24.J(strW2)) {
                if (movie != null) {
                    str8 = str5;
                } else {
                    str8 = str5;
                }
                str6 = str8;
            } else {
                str6 = strW2;
            }
            if (str3 != null) {
                str7 = str3;
            } else {
                if (movie != null) {
                }
                str7 = null;
            }
            if (runtime != null) {
                num = runtime;
            } else if (movie != null) {
                runtime = movie.getRuntime();
                num = runtime;
            } else {
                num = null;
            }
            if (rating != null) {
                d = rating;
            } else if (movie != null) {
                rating = movie.getRating();
                d = rating;
            } else {
                d = null;
            }
            if (movie != null) {
                banner = movie.getBanner();
            } else {
                banner = null;
            }
            if (movie != null) {
                list2 = j21Var;
            } else {
                list2 = j21Var;
            }
            String trailer4 = movie != null ? movie.getTrailer() : null;
            if (movie != null) {
                list3 = j21Var;
            } else {
                list3 = j21Var;
            }
            xv1.c(str14);
            return new Movie(str2, str14, str6, str7, num, trailer4, null, d, str4, banner, null, null, list, null, list2, list3, false, 76864, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01631 c01631;
        EinschaltenProvider einschaltenProvider;
        if (qj0Var instanceof C01631) {
            c01631 = (C01631) qj0Var;
            int i2 = c01631.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01631.label = i2 - Integer.MIN_VALUE;
            } else {
                c01631 = new C01631(qj0Var);
            }
        } else {
            c01631 = new C01631(qj0Var);
        }
        Object movies = c01631.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01631.label;
        try {
            if (i3 == 0) {
                o56.d(movies);
                EinschaltenService einschaltenService = service;
                c01631.L$0 = this;
                c01631.label = 1;
                movies = einschaltenService.getMovies(null, i, "new", c01631);
                if (movies != tk0Var) {
                    einschaltenProvider = this;
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(movies);
                return movies;
            }
            einschaltenProvider = (EinschaltenProvider) c01631.L$0;
            o56.d(movies);
            rw1 rw1VarS = new tw1(((wl3) movies).q()).s("data");
            if (rw1VarS == null) {
                rw1VarS = new rw1();
            }
            c01631.L$0 = null;
            c01631.label = 2;
            Object moviesFromJsonArray = einschaltenProvider.parseMoviesFromJsonArray(rw1VarS, c01631);
            return moviesFromJsonArray == tk0Var ? tk0Var : moviesFromJsonArray;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, "", null, null, null, null, null, j21.R, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C01651 c01651;
        if (qj0Var instanceof C01651) {
            c01651 = (C01651) qj0Var;
            int i = c01651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01651.label = i - Integer.MIN_VALUE;
            } else {
                c01651 = new C01651(qj0Var);
            }
        } else {
            c01651 = new C01651(qj0Var);
        }
        Object watch = c01651.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01651.label;
        j21 j21Var = j21.R;
        if (i2 == 0) {
            o56.d(watch);
            if (!(type instanceof Video.Type.Movie)) {
                if (type instanceof Video.Type.Episode) {
                    return j21Var;
                }
                throw new ke0();
            }
            EinschaltenService einschaltenService = service;
            c01651.label = 1;
            watch = einschaltenService.getWatch(str, c01651);
            if (watch == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(watch);
        }
        String strW = new tw1(((wl3) watch).q()).w("streamUrl", "");
        xv1.e(strW, "optString(...)");
        String string = c24.p0(strW).toString();
        return c24.J(string) ? j21Var : v66.p(new Video.Server(string, "DoodStream", string));
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Exception {
        throw new Exception("TV shows not supported");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return new DoodLaExtractor().extract(server.getSrc(), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0083 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[EDGE_INSN: B:44:0x00b5->B:58:0x00d5 BREAK  A[LOOP:0: B:36:0x0090->B:53:0x00c7]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0120 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0129 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x013c A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0141 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a0 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:13:0x002e, B:18:0x003e, B:90:0x018d, B:92:0x01a0, B:93:0x01a5, B:19:0x0043, B:29:0x0062, B:31:0x0083, B:35:0x008d, B:36:0x0090, B:38:0x0098, B:40:0x00ab, B:45:0x00b6, B:46:0x00ba, B:47:0x00bb, B:53:0x00c7, B:54:0x00cb, B:55:0x00cf, B:56:0x00d0, B:57:0x00d4, B:39:0x00a1, B:58:0x00d5, B:59:0x00e7, B:61:0x00ee, B:63:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0108, B:80:0x0137, B:74:0x0110, B:76:0x0120, B:78:0x0129, B:82:0x013c, B:83:0x0140, B:84:0x0141, B:85:0x0147, B:26:0x0056, B:86:0x0148), top: B:100:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0 A[RETURN] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01681 c01681;
        EinschaltenProvider einschaltenProvider;
        ww1 ww1Var;
        ArrayList arrayList;
        char c;
        ArrayList arrayList2;
        Iterator it;
        int iNextInt;
        Object obj;
        tw1 tw1Var;
        int iR;
        String strW;
        Genre genre;
        char c2;
        char c3;
        rw1 rw1VarS;
        Object moviesFromJsonArray;
        if (qj0Var instanceof C01681) {
            c01681 = (C01681) qj0Var;
            int i2 = c01681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01681.label = i2 - Integer.MIN_VALUE;
            } else {
                c01681 = new C01681(qj0Var);
            }
        } else {
            c01681 = new C01681(qj0Var);
        }
        Object objSearch = c01681.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01681.label;
        try {
            if (i3 == 0) {
                o56.d(objSearch);
                if (c24.J(str)) {
                    if (i <= 1) {
                        EinschaltenService einschaltenService = service;
                        c01681.label = 1;
                        objSearch = einschaltenService.getGenres(c01681);
                        if (objSearch == tk0Var) {
                        }
                        ww1Var = new ww1(((wl3) objSearch).q(), new im0(16));
                        arrayList = new ArrayList();
                        if (ww1Var.c() == '[') {
                            throw ww1Var.f("A JSONArray text must start with '['");
                        }
                        c = ww1Var.c();
                        if (c != 0) {
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        if (c != ']') {
                            ww1Var.a();
                            while (true) {
                                if (ww1Var.c() == ',') {
                                    ww1Var.a();
                                    arrayList.add(tw1.c);
                                } else {
                                    ww1Var.a();
                                    arrayList.add(ww1Var.e());
                                }
                                c2 = ww1Var.c();
                                if (c2 != 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c2 != ',') {
                                    if (c2 != ']') {
                                        throw ww1Var.f("Expected a ',' or ']'");
                                    }
                                    break;
                                    break;
                                }
                                c3 = ww1Var.c();
                                if (c3 != 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c3 != ']') {
                                    break;
                                }
                                ww1Var.a();
                            }
                        }
                        mv1 mv1VarH = q46.h(0, arrayList.size());
                        arrayList2 = new ArrayList();
                        it = mv1VarH.iterator();
                        while (((lv1) it).T) {
                            iNextInt = ((lv1) it).nextInt();
                            if (iNextInt >= 0) {
                                obj = null;
                            } else {
                                obj = null;
                            }
                            if (obj instanceof tw1) {
                                tw1Var = (tw1) obj;
                            } else {
                                tw1Var = null;
                            }
                            if (tw1Var == null) {
                                genre = null;
                            } else {
                                iR = tw1Var.r(0, TranslateLanguage.INDONESIAN);
                                strW = tw1Var.w("name", "");
                                if (iR > 0) {
                                    xv1.c(strW);
                                    if (c24.J(strW)) {
                                        genre = null;
                                    } else {
                                        genre = new Genre(String.valueOf(iR), strW, null, 4, null);
                                    }
                                } else {
                                    genre = null;
                                }
                            }
                            if (genre != null) {
                                arrayList2.add(genre);
                            }
                        }
                        return arrayList2;
                    }
                    return j21.R;
                }
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(str, "query");
                tw1Var2.y(32, "pageSize");
                tw1Var2.y(Integer.valueOf(i), "pageNumber");
                String string = tw1Var2.toString();
                xv1.e(string, "toString(...)");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
                EinschaltenService einschaltenService2 = service;
                c01681.L$0 = this;
                c01681.label = 2;
                objSearch = einschaltenService2.search(gk3VarN, c01681);
                if (objSearch != tk0Var) {
                    einschaltenProvider = this;
                    rw1VarS = new tw1(((wl3) objSearch).q()).s("data");
                    if (rw1VarS == null) {
                        rw1VarS = new rw1();
                    }
                    c01681.L$0 = null;
                    c01681.label = 3;
                    moviesFromJsonArray = einschaltenProvider.parseMoviesFromJsonArray(rw1VarS, c01681);
                    if (moviesFromJsonArray == tk0Var) {
                        return moviesFromJsonArray;
                    }
                }
            } else {
                if (i3 == 1) {
                    o56.d(objSearch);
                    ww1Var = new ww1(((wl3) objSearch).q(), new im0(16));
                    arrayList = new ArrayList();
                    if (ww1Var.c() == '[') {
                        throw ww1Var.f("A JSONArray text must start with '['");
                    }
                    c = ww1Var.c();
                    if (c != 0) {
                        throw ww1Var.f("Expected a ',' or ']'");
                    }
                    if (c != ']') {
                        ww1Var.a();
                        while (true) {
                            if (ww1Var.c() == ',') {
                                ww1Var.a();
                                arrayList.add(tw1.c);
                            } else {
                                ww1Var.a();
                                arrayList.add(ww1Var.e());
                            }
                            c2 = ww1Var.c();
                            if (c2 != 0) {
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                            if (c2 != ',') {
                                if (c2 != ']') {
                                    break;
                                }
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                            c3 = ww1Var.c();
                            if (c3 != 0) {
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                            if (c3 != ']' || c3 == ',') {
                                break;
                                break;
                            }
                            ww1Var.a();
                        }
                    }
                    mv1 mv1VarH2 = q46.h(0, arrayList.size());
                    arrayList2 = new ArrayList();
                    it = mv1VarH2.iterator();
                    while (((lv1) it).T) {
                        iNextInt = ((lv1) it).nextInt();
                        if (iNextInt >= 0 || iNextInt >= arrayList.size()) {
                            obj = null;
                        } else {
                            obj = arrayList.get(iNextInt);
                        }
                        if (obj instanceof tw1) {
                            tw1Var = (tw1) obj;
                        } else {
                            tw1Var = null;
                        }
                        if (tw1Var == null) {
                            genre = null;
                        } else {
                            iR = tw1Var.r(0, TranslateLanguage.INDONESIAN);
                            strW = tw1Var.w("name", "");
                            if (iR > 0) {
                                xv1.c(strW);
                                if (c24.J(strW)) {
                                    genre = new Genre(String.valueOf(iR), strW, null, 4, null);
                                } else {
                                    genre = null;
                                }
                            } else {
                                genre = null;
                            }
                        }
                        if (genre != null) {
                            arrayList2.add(genre);
                        }
                    }
                    return arrayList2;
                }
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(objSearch);
                    return objSearch;
                }
                einschaltenProvider = (EinschaltenProvider) c01681.L$0;
                o56.d(objSearch);
                rw1VarS = new tw1(((wl3) objSearch).q()).s("data");
                if (rw1VarS == null) {
                    rw1VarS = new rw1();
                }
                c01681.L$0 = null;
                c01681.label = 3;
                moviesFromJsonArray = einschaltenProvider.parseMoviesFromJsonArray(rw1VarS, c01681);
                if (moviesFromJsonArray == tk0Var) {
                    return moviesFromJsonArray;
                }
            }
            return tk0Var;
        } catch (Exception unused) {
        }
    }
}
