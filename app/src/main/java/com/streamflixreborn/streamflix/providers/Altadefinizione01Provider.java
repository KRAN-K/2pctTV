package com.streamflixreborn.streamflix.providers;

import android.net.Uri;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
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
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d76;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.k24;
import defpackage.kc0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.nc0;
import defpackage.o56;
import defpackage.qi;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.vk4;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Altadefinizione01Provider implements Provider {
    public static final Altadefinizione01Provider INSTANCE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final String language;
    private static final String name;
    private static final Altadefinizione01Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Altadefinizione01Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Altadefinizione01Service build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2VarE;
                return (Altadefinizione01Service) t00.i(r74VarF, Altadefinizione01Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getPage$default(Altadefinizione01Service altadefinizione01Service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPage");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                if ((i & 4) != 0) {
                    str3 = "document";
                }
                return altadefinizione01Service.getPage(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getVidxGoSeasons$default(Altadefinizione01Service altadefinizione01Service, String str, int i, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVidxGoSeasons");
                }
                if ((i2 & 4) != 0) {
                    str2 = "";
                }
                String str4 = str2;
                if ((i2 & 8) != 0) {
                    str3 = "empty";
                }
                return altadefinizione01Service.getVidxGoSeasons(str, i, str4, str3, qj0Var);
            }

            public static /* synthetic */ Object searchFirst$default(Altadefinizione01Service altadefinizione01Service, String str, String str2, int i, String str3, int i2, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchFirst");
                }
                if ((i3 & 1) != 0) {
                    str = "search";
                }
                if ((i3 & 2) != 0) {
                    str2 = "search";
                }
                if ((i3 & 4) != 0) {
                    i = 3;
                }
                if ((i3 & 16) != 0) {
                    i2 = 0;
                }
                return altadefinizione01Service.searchFirst(str, str2, i, str3, i2, qj0Var);
            }

            public static /* synthetic */ Object searchPaged$default(Altadefinizione01Service altadefinizione01Service, String str, String str2, int i, int i2, int i3, int i4, String str3, qj0 qj0Var, int i5, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchPaged");
                }
                if ((i5 & 1) != 0) {
                    str = "search";
                }
                if ((i5 & 2) != 0) {
                    str2 = "search";
                }
                if ((i5 & 4) != 0) {
                    i = 3;
                }
                if ((i5 & 8) != 0) {
                    i2 = 0;
                }
                return altadefinizione01Service.searchPaged(str, str2, i, i2, i3, i4, str3, qj0Var);
            }
        }

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("cinema/page/{page}/")
        Object getCinema(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("cinema/")
        Object getCinema(qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1
        Object getPage(@qv4 String str, @mk1("Referer") String str2, @mk1("sec-fetch-dest") String str3, qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("serie-tv/page/{page}/")
        Object getSerieTv(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("serie-tv/")
        Object getSerieTv(qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("https://v.vidxgo.co/seasons.php")
        Object getVidxGoSeasons(@me3("imdb") String str, @me3("season") int i, @mk1("Referer") String str2, @mk1("sec-fetch-dest") String str3, qj0<? super wl3> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("index.php")
        Object searchFirst(@me3("do") String str, @me3("subaction") String str2, @me3("titleonly") int i, @me3(encoded = true, value = "story") String str3, @me3("full_search") int i2, qj0<? super bx0> qj0Var);

        @tk1({Altadefinizione01Provider.USER_AGENT})
        @mg1("index.php")
        Object searchPaged(@me3("do") String str, @me3("subaction") String str2, @me3("titleonly") int i, @me3("full_search") int i2, @me3("search_start") int i3, @me3("result_from") int i4, @me3(encoded = true, value = "story") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {420, 458, 478}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {511}, m = "getGenre")
    public static final class C00161 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00161(qj0<? super C00161> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {126}, m = "getHome")
    public static final class C00171 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00171(qj0<? super C00171> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {251, 259}, m = "getMovie")
    public static final class C00181 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C00181(qj0<? super C00181> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {237, 237}, m = "getMovies")
    public static final class C00191 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00191(qj0<? super C00191> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {522, 530}, m = "getPeople")
    public static final class C00201 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00201(qj0<? super C00201> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {552, 601, 608}, m = "getServers")
    public static final class C00211 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00211(qj0<? super C00211> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {286, 295, 340}, m = "getTvShow")
    public static final class C00221 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C00221(qj0<? super C00221> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {244, 244}, m = "getTvShows")
    public static final class C00231 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00231(qj0<? super C00231> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Altadefinizione01Provider", f = "Altadefinizione01Provider.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 222, 229}, m = "search")
    public static final class C00241 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00241(qj0<? super C00241> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Altadefinizione01Provider.this.search(null, 0, this);
        }
    }

    static {
        Altadefinizione01Provider altadefinizione01Provider = new Altadefinizione01Provider();
        INSTANCE = altadefinizione01Provider;
        name = "Altadefinizione01";
        baseUrl = "https://altadefinizione-01.fun";
        language = TranslateLanguage.ITALIAN;
        service = Altadefinizione01Service.Companion.build(altadefinizione01Provider.getBaseUrl());
    }

    private Altadefinizione01Provider() {
    }

    private final String normalizeUrl(String str) {
        if (k24.u(str, "http", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        if (k24.u(str, "/", false)) {
            return t00.p(c24.s0(getBaseUrl(), '/'), str);
        }
        return c24.J(str) ? "" : str;
    }

    private final qw2 parseEpisodeTitleAndOverview(String str) {
        String string = c24.p0(str).toString();
        if (!c24.w(string, ":", false)) {
            if (c24.J(string)) {
                string = null;
            }
            return new qw2(string, null);
        }
        String string2 = c24.p0(c24.i0(string, ":", string)).toString();
        if (c24.J(string2)) {
            string2 = null;
        }
        String string3 = c24.p0(c24.f0(string, ":", string)).toString();
        return new qw2(string2, c24.J(string3) ? null : string3);
    }

    private final AppAdapter.Item parseGridItem(c11 c11Var) {
        c11 c11VarB0 = c11Var.b0(".cover.boxcaption h2 a, h3 a, .boxcaption h2 a");
        if (c11VarB0 == null) {
            return null;
        }
        String strM = t00.m(c11VarB0, "text(...)");
        String strO = cd2.o(c11VarB0, "href", "attr(...)");
        c11 c11VarB1 = c11Var.b0("a > img");
        String strH = c11VarB1 != null ? c11VarB1.h("data-src") : null;
        if (strH == null) {
            strH = "";
        }
        String strNormalizeUrl = normalizeUrl(strH);
        if (c11Var.b0(".se_num") == null && c11Var.b0(".ml-cat a[href*='/serie-tv/']") == null) {
            return new Movie(strO, strM, null, null, null, null, null, null, strNormalizeUrl, null, null, null, null, null, null, null, false, 130172, null);
        }
        return new TvShow(strO, strM, null, null, null, null, null, null, strNormalizeUrl, null, null, null, null, null, null, null, null, false, 261244, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c0 A[Catch: Exception -> 0x0075, TryCatch #2 {Exception -> 0x0075, blocks: (B:22:0x006f, B:99:0x02ab, B:101:0x02c0, B:103:0x02d4, B:105:0x0322), top: B:155:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02d4 A[Catch: Exception -> 0x0075, LOOP:1: B:102:0x02d2->B:103:0x02d4, LOOP_END, TryCatch #2 {Exception -> 0x0075, blocks: (B:22:0x006f, B:99:0x02ab, B:101:0x02c0, B:103:0x02d4, B:105:0x0322), top: B:155:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0322 A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #2 {Exception -> 0x0075, blocks: (B:22:0x006f, B:99:0x02ab, B:101:0x02c0, B:103:0x02d4, B:105:0x0322), top: B:155:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x034c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0368 A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0395  */
    /* JADX WARN: Code duplicated, block: B:114:0x0398 A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03b5 A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:120:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:121:0x03bc A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03c4 A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:129:0x03df A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fa A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0403  */
    /* JADX WARN: Code duplicated, block: B:139:0x0432 A[Catch: Exception -> 0x0052, TryCatch #5 {Exception -> 0x0052, blocks: (B:15:0x004a, B:109:0x034f, B:111:0x0368, B:139:0x0432, B:114:0x0398, B:116:0x03a4, B:118:0x03b5, B:121:0x03bc, B:123:0x03c4, B:125:0x03ca, B:127:0x03d7, B:129:0x03df, B:131:0x03e5, B:133:0x03f2, B:135:0x03fa, B:137:0x0405, B:141:0x0439), top: B:160:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0469  */
    /* JADX WARN: Code duplicated, block: B:164:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0122 A[PHI: r1
  0x0122: PHI (r1v22 java.lang.Integer) = (r1v13 java.lang.Integer), (r1v17 java.lang.Integer) binds: [B:53:0x0120, B:56:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x02d4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0322, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String strI0;
        int iIntValue;
        Object page$default;
        String str2;
        int i;
        String str3;
        bx0 bx0Var;
        List list;
        String str4;
        List list2;
        int i2;
        String str5;
        List list3;
        int i3;
        String str6;
        String str7;
        f11 f11VarA0;
        int iIntValue2;
        ?? arrayList;
        String strH;
        f11 f11VarA1;
        tw1 tw1Var;
        int i4;
        String str8;
        rw1 rw1VarH;
        ArrayList arrayList2;
        int size;
        int i5;
        f11 f11VarA2;
        ArrayList arrayList3;
        int size2;
        int i6;
        c11 c11Var;
        List listZ;
        Integer numK;
        int iIntValue3;
        Integer numK2;
        int iIntValue4;
        c11 c11VarB0;
        String string;
        c11 c11VarB1;
        String string2;
        c11 c11VarB2;
        String strH2;
        Episode episode;
        String strD0;
        String strD1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object page = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i8 = anonymousClass2.label;
        j21 j21Var = j21.R;
        if (i8 == 0) {
            o56.d(page);
            strI0 = c24.i0(str, "#", str);
            Integer numK3 = j24.k(c24.f0(str, "#season-", str));
            iIntValue = numK3 != null ? numK3.intValue() : 0;
            try {
                Altadefinizione01Service altadefinizione01Service = service;
                anonymousClass2.L$0 = strI0;
                anonymousClass2.I$0 = iIntValue;
                anonymousClass2.label = 1;
                try {
                    page$default = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, strI0, null, null, anonymousClass2, 6, null);
                    if (page$default == tk0Var) {
                    }
                } catch (Exception unused) {
                    str2 = strI0;
                    i = iIntValue;
                    str3 = str2;
                    bx0Var = null;
                }
            } catch (Exception unused2) {
                str2 = strI0;
                i = iIntValue;
                str3 = str2;
                bx0Var = null;
            }
            return tk0Var;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = anonymousClass2.I$0;
                list2 = (List) anonymousClass2.L$1;
                str8 = (String) anonymousClass2.L$0;
                try {
                    o56.d(page);
                    i4 = 3;
                    f11VarA2 = ((bx0) page).a0("#episodesList a.ep-item");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList();
                    size2 = f11VarA2.size();
                    i6 = 0;
                    while (i6 < size2) {
                        Object obj = f11VarA2.get(i6);
                        i6++;
                        c11Var = (c11) obj;
                        String strH3 = c11Var.h("href");
                        xv1.c(strH3);
                        listZ = c24.Z(c24.q0(strH3, '/'), new char[]{'/'}, 6);
                        if (listZ.size() < i4 && (numK = j24.k((String) listZ.get(1))) != null) {
                            iIntValue3 = numK.intValue();
                            numK2 = j24.k((String) listZ.get(2));
                            if (numK2 != null) {
                                iIntValue4 = numK2.intValue();
                                if (iIntValue3 != i2) {
                                    episode = null;
                                } else {
                                    c11VarB0 = c11Var.b0(".ep-name");
                                    if (c11VarB0 != null || (strD1 = c11VarB0.d0()) == null) {
                                        string = null;
                                    } else {
                                        string = c24.p0(strD1).toString();
                                    }
                                    c11VarB1 = c11Var.b0(".ep-plot");
                                    if (c11VarB1 != null || (strD0 = c11VarB1.d0()) == null) {
                                        string2 = null;
                                    } else {
                                        string2 = c24.p0(strD0).toString();
                                    }
                                    c11VarB2 = c11Var.b0("img.ep-thumb");
                                    if (c11VarB2 != null) {
                                        strH2 = c11VarB2.h("src");
                                    } else {
                                        strH2 = null;
                                    }
                                    episode = new Episode(str8 + "#s" + iIntValue3 + "e" + iIntValue4, iIntValue4, string, null, strH2, string2, null, null, 200, null);
                                }
                            } else {
                                episode = null;
                            }
                        } else {
                            episode = null;
                        }
                        if (episode != null) {
                            arrayList3.add(episode);
                        }
                    }
                    return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getEpisodesBySeason$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    }, arrayList3);
                } catch (Exception e) {
                    e = e;
                    Log.e("Altadefinizione01", "Error fetching VidxGo episodes for season " + i2 + ": " + e.getMessage());
                    list = list2;
                    if (list == null) {
                        return j21Var;
                    }
                    return list;
                }
            }
            i3 = anonymousClass2.I$0;
            str7 = (String) anonymousClass2.L$3;
            str5 = (String) anonymousClass2.L$2;
            list3 = (List) anonymousClass2.L$1;
            str6 = (String) anonymousClass2.L$0;
            try {
                o56.d(page);
                tw1Var = new tw1(((wl3) page).q());
                if (tw1Var.r(0, "ok") == 1) {
                    rw1VarH = tw1Var.h("episodes");
                    arrayList2 = new ArrayList();
                    size = rw1VarH.R.size();
                    for (i5 = 0; i5 < size; i5++) {
                        tw1 tw1VarF = rw1VarH.f(i5);
                        int iG = tw1VarF.g("number");
                        arrayList2.add(new Episode(str6 + "#s" + i3 + "e" + iG, iG, tw1VarF.w("name", ""), null, tw1VarF.w("still", ""), tw1VarF.w("overview", ""), null, null, 200, null));
                    }
                    return arrayList2;
                }
                anonymousClass2.L$0 = str6;
                anonymousClass2.L$1 = list3;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.I$0 = i3;
                i4 = 3;
                anonymousClass2.label = 3;
                page = service.getPage("https://v.vidxgo.co/" + str5, str7, "iframe", anonymousClass2);
                if (page != tk0Var) {
                    i2 = i3;
                    list2 = list3;
                    str8 = str6;
                    f11VarA2 = ((bx0) page).a0("#episodesList a.ep-item");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList();
                    size2 = f11VarA2.size();
                    i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = f11VarA2.get(i6);
                        i6++;
                        c11Var = (c11) obj2;
                        String strH4 = c11Var.h("href");
                        xv1.c(strH4);
                        listZ = c24.Z(c24.q0(strH4, '/'), new char[]{'/'}, 6);
                        if (listZ.size() < i4) {
                            episode = null;
                        } else {
                            iIntValue3 = numK.intValue();
                            numK2 = j24.k((String) listZ.get(2));
                            if (numK2 != null) {
                                iIntValue4 = numK2.intValue();
                                if (iIntValue3 != i2) {
                                    episode = null;
                                } else {
                                    c11VarB0 = c11Var.b0(".ep-name");
                                    if (c11VarB0 != null) {
                                        string = null;
                                    } else {
                                        string = null;
                                    }
                                    c11VarB1 = c11Var.b0(".ep-plot");
                                    if (c11VarB1 != null) {
                                        string2 = null;
                                    } else {
                                        string2 = null;
                                    }
                                    c11VarB2 = c11Var.b0("img.ep-thumb");
                                    if (c11VarB2 != null) {
                                        strH2 = c11VarB2.h("src");
                                    } else {
                                        strH2 = null;
                                    }
                                    episode = new Episode(str8 + "#s" + iIntValue3 + "e" + iIntValue4, iIntValue4, string, null, strH2, string2, null, null, 200, null);
                                }
                            } else {
                                episode = null;
                            }
                        }
                        if (episode != null) {
                            arrayList3.add(episode);
                        }
                    }
                    return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getEpisodesBySeason$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    }, arrayList3);
                }
                return tk0Var;
            } catch (Exception e2) {
                e = e2;
                i2 = i3;
                list2 = list3;
                Log.e("Altadefinizione01", "Error fetching VidxGo episodes for season " + i2 + ": " + e.getMessage());
                list = list2;
                if (list == null) {
                    return j21Var;
                }
                return list;
            }
        }
        iIntValue = anonymousClass2.I$0;
        str2 = (String) anonymousClass2.L$0;
        try {
            o56.d(page);
            strI0 = str2;
            page$default = page;
        } catch (Exception unused3) {
            i = iIntValue;
            str3 = str2;
            bx0Var = null;
        }
        bx0Var = (bx0) page$default;
        i = iIntValue;
        str3 = strI0;
        if (bx0Var == null) {
            return j21Var;
        }
        c11 c11VarB3 = bx0Var.b0("#" + cd2.l(i, "season-"));
        if (c11VarB3 == null || (f11VarA0 = c11VarB3.a0("ul > li > a[allowfullscreen][data-link]")) == null) {
            list = null;
        } else {
            ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA0, 10));
            int size3 = f11VarA0.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = f11VarA0.get(i9);
                int i10 = i9 + 1;
                c11 c11Var2 = (c11) obj3;
                String strH5 = c11Var2.h("data-num");
                xv1.e(strH5, "attr(...)");
                f11 f11Var = f11VarA0;
                Integer numK4 = j24.k(c24.e0(strH5, 'x', strH5));
                String str9 = "text(...)";
                if (numK4 != null) {
                    iIntValue2 = numK4.intValue();
                } else {
                    String strD2 = c11Var2.d0();
                    xv1.e(strD2, "text(...)");
                    numK4 = j24.k(c24.p0(strD2).toString());
                    if (numK4 != null) {
                        iIntValue2 = numK4.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                }
                Altadefinizione01Provider altadefinizione01Provider = INSTANCE;
                String strH6 = c11Var2.h("data-title");
                xv1.e(strH6, "attr(...)");
                qw2 episodeTitleAndOverview = altadefinizione01Provider.parseEpisodeTitleAndOverview(strH6);
                String str10 = (String) episodeTitleAndOverview.R;
                String str11 = (String) episodeTitleAndOverview.S;
                c11 c11Var3 = (c11) c11Var2.R;
                if (c11Var3 == null || (f11VarA1 = c11Var3.a0("a[data-link]")) == null) {
                    arrayList = j21Var;
                } else {
                    arrayList = new ArrayList();
                    int size4 = f11VarA1.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        int i12 = size4;
                        Object obj4 = f11VarA1.get(i11);
                        int i13 = i11 + 1;
                        f11 f11Var2 = f11VarA1;
                        String strD3 = ((c11) obj4).d0();
                        xv1.e(strD3, str9);
                        String str12 = str9;
                        if (c24.w(strD3, "Dropload", true)) {
                            arrayList.add(obj4);
                        }
                        size4 = i12;
                        str9 = str12;
                        f11VarA1 = f11Var2;
                        i11 = i13;
                    }
                }
                c11 c11Var4 = (c11) ic0.V(arrayList);
                arrayList4.add(new Episode(str3 + "#s" + i + "e" + iIntValue2, iIntValue2, str10, null, (c11Var4 == null || (strH = c11Var4.h("data-link")) == null) ? null : cd2.p("https://img.dropcdn.io/", c24.f0(strH, "/e/", strH), ".jpg"), str11, null, null, 200, null));
                f11VarA0 = f11Var;
                size3 = size3;
                i9 = i10;
            }
            list = arrayList4;
        }
        if ((list == null || list.isEmpty()) && bx0Var.b0("iframe#vidxgo-player") != null) {
            f11 f11VarA3 = bx0Var.a0("script");
            xv1.c(f11VarA3);
            int size5 = f11VarA3.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size5) {
                    str4 = null;
                    break;
                }
                Object obj5 = f11VarA3.get(i14);
                i14++;
                Pattern patternCompile = Pattern.compile("var\\s+imdb\\s*=\\s*['\"]tt(\\d+)['\"]");
                xv1.e(patternCompile, "compile(...)");
                String strV = ((c11) obj5).V();
                xv1.e(strV, "html(...)");
                b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
                String str13 = b92VarD != null ? (String) ((z82) b92VarD.a()).get(1) : null;
                if (str13 != null) {
                    str4 = str13;
                    break;
                }
            }
            if (str4 != null) {
                try {
                    Uri uri = Uri.parse(str3);
                    String str14 = uri.getScheme() + "://" + uri.getHost() + "/";
                    Altadefinizione01Service altadefinizione01Service2 = service;
                    anonymousClass2.L$0 = str3;
                    anonymousClass2.L$1 = list;
                    anonymousClass2.L$2 = str4;
                    anonymousClass2.L$3 = str14;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.label = 2;
                    Object vidxGoSeasons$default = Altadefinizione01Service.DefaultImpls.getVidxGoSeasons$default(altadefinizione01Service2, str4, i, str14, null, anonymousClass2, 8, null);
                    anonymousClass2 = anonymousClass2;
                    if (vidxGoSeasons$default != tk0Var) {
                        str5 = str4;
                        list3 = list;
                        page = vidxGoSeasons$default;
                        i3 = i;
                        str6 = str3;
                        str7 = str14;
                        tw1Var = new tw1(((wl3) page).q());
                        if (tw1Var.r(0, "ok") == 1) {
                            rw1VarH = tw1Var.h("episodes");
                            arrayList2 = new ArrayList();
                            size = rw1VarH.R.size();
                            while (i5 < size) {
                                tw1 tw1VarF2 = rw1VarH.f(i5);
                                int iG2 = tw1VarF2.g("number");
                                arrayList2.add(new Episode(str6 + "#s" + i3 + "e" + iG2, iG2, tw1VarF2.w("name", ""), null, tw1VarF2.w("still", ""), tw1VarF2.w("overview", ""), null, null, 200, null));
                            }
                            return arrayList2;
                        }
                        anonymousClass2.L$0 = str6;
                        anonymousClass2.L$1 = list3;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.I$0 = i3;
                        i4 = 3;
                        anonymousClass2.label = 3;
                        page = service.getPage("https://v.vidxgo.co/" + str5, str7, "iframe", anonymousClass2);
                        if (page != tk0Var) {
                            i2 = i3;
                            list2 = list3;
                            str8 = str6;
                            f11VarA2 = ((bx0) page).a0("#episodesList a.ep-item");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList();
                            size2 = f11VarA2.size();
                            i6 = 0;
                            while (i6 < size2) {
                                Object obj6 = f11VarA2.get(i6);
                                i6++;
                                c11Var = (c11) obj6;
                                String strH7 = c11Var.h("href");
                                xv1.c(strH7);
                                listZ = c24.Z(c24.q0(strH7, '/'), new char[]{'/'}, 6);
                                if (listZ.size() < i4) {
                                    episode = null;
                                } else {
                                    iIntValue3 = numK.intValue();
                                    numK2 = j24.k((String) listZ.get(2));
                                    if (numK2 != null) {
                                        iIntValue4 = numK2.intValue();
                                        if (iIntValue3 != i2) {
                                            episode = null;
                                        } else {
                                            c11VarB0 = c11Var.b0(".ep-name");
                                            if (c11VarB0 != null) {
                                                string = null;
                                            } else {
                                                string = null;
                                            }
                                            c11VarB1 = c11Var.b0(".ep-plot");
                                            if (c11VarB1 != null) {
                                                string2 = null;
                                            } else {
                                                string2 = null;
                                            }
                                            c11VarB2 = c11Var.b0("img.ep-thumb");
                                            if (c11VarB2 != null) {
                                                strH2 = c11VarB2.h("src");
                                            } else {
                                                strH2 = null;
                                            }
                                            episode = new Episode(str8 + "#s" + iIntValue3 + "e" + iIntValue4, iIntValue4, string, null, strH2, string2, null, null, 200, null);
                                        }
                                    } else {
                                        episode = null;
                                    }
                                }
                                if (episode != null) {
                                    arrayList3.add(episode);
                                }
                            }
                            return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getEpisodesBySeason$$inlined$sortedBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                }
                            }, arrayList3);
                        }
                    }
                    return tk0Var;
                } catch (Exception e3) {
                    e = e3;
                    list2 = list;
                    i2 = i;
                    Log.e("Altadefinizione01", "Error fetching VidxGo episodes for season " + i2 + ": " + e.getMessage());
                    list = list2;
                    if (list == null) {
                        return j21Var;
                    }
                    return list;
                }
            }
        }
        if (list == null) {
            return j21Var;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00161 c00161;
        String str2;
        if (qj0Var instanceof C00161) {
            c00161 = (C00161) qj0Var;
            int i2 = c00161.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00161.label = i2 - Integer.MIN_VALUE;
            } else {
                c00161 = new C00161(qj0Var);
            }
        } else {
            c00161 = new C00161(qj0Var);
        }
        C00161 c00162 = c00161;
        Object page$default = c00162.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00162.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(page$default);
            if (i <= 1) {
                str2 = str;
            } else {
                str2 = c24.s0(str, '/') + "/page/" + i + "/";
            }
            Altadefinizione01Service altadefinizione01Service = service;
            c00162.L$0 = str;
            c00162.label = 1;
            page$default = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, str2, null, null, c00162, 6, null);
            if (page$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c00162.L$0;
            o56.d(page$default);
        }
        f11 f11VarA0 = ((bx0) page$default).a0("#dle-content .boxgrid.caption");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            Altadefinizione01Provider altadefinizione01Provider = INSTANCE;
            xv1.c(c11Var);
            AppAdapter.Item gridItem = altadefinizione01Provider.parseGridItem(c11Var);
            Show show = gridItem instanceof Show ? (Show) gridItem : null;
            if (show != null) {
                arrayListU.add(show);
            }
        }
        return new Genre(str, "", arrayListU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [j21] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00171 c00171;
        String strM;
        ?? arrayList;
        f11 f11VarA0;
        c11 c11VarB0;
        String strD0;
        String string;
        if (qj0Var instanceof C00171) {
            c00171 = (C00171) qj0Var;
            int i = c00171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00171.label = i - Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(qj0Var);
            }
        } else {
            c00171 = new C00171(qj0Var);
        }
        Object home = c00171.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00171.label;
        if (i2 == 0) {
            o56.d(home);
            Altadefinizione01Service altadefinizione01Service = service;
            c00171.label = 1;
            home = altadefinizione01Service.getHome(c00171);
            if (home == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(home);
        }
        bx0 bx0Var = (bx0) home;
        ArrayList arrayList2 = new ArrayList();
        c11 c11VarB1 = bx0Var.b0("div.slider");
        int i3 = 0;
        if (c11VarB1 != null && (c11VarB0 = c11VarB1.b0(".slider-strip b")) != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(strD0).toString()) != null) {
            f11 f11VarA1 = c11VarB1.a0("#slider .boxgrid.caption, .boxgrid.caption");
            ArrayList arrayListU = t00.u(f11VarA1, "select(...)");
            int size = f11VarA1.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA1.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                Altadefinizione01Provider altadefinizione01Provider = INSTANCE;
                xv1.c(c11Var);
                AppAdapter.Item gridItem = altadefinizione01Provider.parseGridItem(c11Var);
                if (gridItem != null) {
                    arrayListU.add(gridItem);
                }
            }
            if (!arrayListU.isEmpty()) {
                arrayList2.add(new Category(string, arrayListU));
            }
        }
        c11 c11VarB2 = bx0Var.b0("div.son_eklenen_head");
        if (c11VarB2 != null) {
            c11 c11VarW = c11VarB2.W();
            if (c11VarW != null) {
                qi qiVar = c11VarW.X;
                strM = qiVar != null ? qiVar.m(TranslateLanguage.INDONESIAN) : "";
            } else {
                strM = null;
            }
            if (!xv1.a(strM, "son_eklenen_kapsul")) {
                c11 c11Var2 = (c11) c11VarB2.R;
                c11VarW = c11Var2 != null ? c11Var2.b0("#son_eklenen_kapsul") : null;
            }
            if (c11VarW == null || (f11VarA0 = c11VarW.a0(".boxgrid.caption")) == null) {
                arrayList = j21.R;
            } else {
                arrayList = new ArrayList();
                int size2 = f11VarA0.size();
                while (i3 < size2) {
                    Object obj2 = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var3 = (c11) obj2;
                    Altadefinizione01Provider altadefinizione01Provider2 = INSTANCE;
                    xv1.c(c11Var3);
                    AppAdapter.Item gridItem2 = altadefinizione01Provider2.parseGridItem(c11Var3);
                    if (gridItem2 != null) {
                        arrayList.add(gridItem2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList2.add(new Category("Ultimi inseriti", arrayList));
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/templates/altadefinizione01/images/logo.png");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0208  */
    /* JADX WARN: Code duplicated, block: B:107:0x0210  */
    /* JADX WARN: Code duplicated, block: B:115:0x0248  */
    /* JADX WARN: Code duplicated, block: B:116:0x024b  */
    /* JADX WARN: Code duplicated, block: B:118:0x024f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0256  */
    /* JADX WARN: Code duplicated, block: B:121:0x025a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0261  */
    /* JADX WARN: Code duplicated, block: B:129:0x0275  */
    /* JADX WARN: Code duplicated, block: B:131:0x0286  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x032b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0330  */
    /* JADX WARN: Code duplicated, block: B:158:0x0337  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0188 A[PHI: r7
  0x0188: PHI (r7v13 java.lang.String) = (r7v4 java.lang.String), (r7v16 java.lang.String) binds: [B:77:0x01a0, B:73:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x018b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C00181 c00181;
        Altadefinizione01Provider altadefinizione01Provider;
        Object obj;
        String str2;
        String string;
        String strD0;
        String strH;
        String str3;
        bx0 bx0Var;
        String str4;
        Altadefinizione01Provider altadefinizione01Provider2;
        String strD1;
        Movie movie;
        c11 c11VarB0;
        String strH2;
        String strNormalizeUrl;
        c11 c11VarB1;
        String str5;
        String strX;
        String strR;
        String str6;
        Integer numK;
        c11 c11VarB2;
        String strH3;
        c11 c11VarB3;
        Double d;
        String strD2;
        String string2;
        String string3;
        String str7;
        String banner;
        String imdbId;
        c11 c11Var;
        c11 c11Var2;
        f11 f11VarA0;
        List list;
        f11 f11VarA1;
        ArrayList arrayList;
        int size;
        People people;
        String image;
        List<People> cast;
        Object next;
        Calendar released;
        if (qj0Var instanceof C00181) {
            c00181 = (C00181) qj0Var;
            int i = c00181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00181.label = i - Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(qj0Var);
            }
        } else {
            c00181 = new C00181(qj0Var);
        }
        C00181 c00182 = c00181;
        Object obj2 = c00182.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00182.label;
        int i3 = 0;
        if (i2 == 0) {
            o56.d(obj2);
            Altadefinizione01Service altadefinizione01Service = service;
            c00182.L$0 = this;
            c00182.L$1 = str;
            c00182.label = 1;
            Object page$default = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, str, null, null, c00182, 6, null);
            if (page$default != tk0Var) {
                altadefinizione01Provider = this;
                obj = page$default;
                str2 = str;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            String str8 = (String) c00182.L$1;
            Altadefinizione01Provider altadefinizione01Provider3 = (Altadefinizione01Provider) c00182.L$0;
            o56.d(obj2);
            obj = obj2;
            str2 = str8;
            altadefinizione01Provider = altadefinizione01Provider3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str9 = (String) c00182.L$3;
            bx0Var = (bx0) c00182.L$2;
            String str10 = (String) c00182.L$1;
            altadefinizione01Provider2 = (Altadefinizione01Provider) c00182.L$0;
            o56.d(obj2);
            str4 = str9;
            str3 = str10;
        }
        movie = (Movie) obj2;
        if (movie != null || (strNormalizeUrl = movie.getPoster()) == null) {
            c11VarB0 = bx0Var.b0(".fix img");
            if (c11VarB0 != null) {
                strH2 = c11VarB0.h("data-src");
            } else {
                strH2 = null;
            }
            if (strH2 == null) {
                strH2 = "";
            }
            strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2);
        }
        String str11 = strNormalizeUrl;
        if (movie != null || (string = movie.getOverview()) == null) {
            c11VarB1 = bx0Var.b0(".sbox .entry-content p");
            if (c11VarB1 != null || (strX = c11VarB1.X()) == null) {
                str5 = null;
            } else {
                String string4 = c24.p0(strX).toString();
                str5 = string4;
            }
        } else {
            str5 = string4;
        }
        if (movie != null || (released = movie.getReleased()) == null) {
            String strL = bx0Var.a0("p.meta_dd:has(b.icon-clock)").l();
            xv1.e(strL, "text(...)");
            strR = cd2.r("[^0-9]", "compile(...)", strL, "", "replaceAll(...)");
            if (c24.J(strR)) {
                str6 = null;
            } else {
                str6 = strR;
            }
        } else {
            strR = released.get(1) + "-" + (released.get(2) + 1) + "-" + released.get(5);
            if (strR == null) {
                String strL2 = bx0Var.a0("p.meta_dd:has(b.icon-clock)").l();
                xv1.e(strL2, "text(...)");
                strR = cd2.r("[^0-9]", "compile(...)", strL2, "", "replaceAll(...)");
                if (c24.J(strR)) {
                    str6 = strR;
                } else {
                    str6 = null;
                }
            } else {
                str6 = strR;
            }
        }
        if (movie != null || (numK = movie.getRuntime()) == null) {
            String strL3 = bx0Var.a0("p.meta_dd:has(b.icon-time)").l();
            xv1.e(strL3, "text(...)");
            Pattern patternCompile = Pattern.compile("[^0-9]");
            xv1.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(strL3).replaceAll("");
            xv1.e(strReplaceAll, "replaceAll(...)");
            numK = j24.k(strReplaceAll);
        }
        Integer num = numK;
        String str12 = ((movie != null || (strH3 = movie.getTrailer()) == null) && ((c11VarB2 = bx0Var.b0(".btn_trailer a[href]")) == null || (strH3 = c11VarB2.h("href")) == null || !c24.w(strH3, "youtube", true))) ? null : strH3;
        if (movie != null || (dG = movie.getRating()) == null) {
            c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
            if (c11VarB3 != null || (strD2 = c11VarB3.d0()) == null || (string2 = c24.p0(strD2).toString()) == null) {
                d = null;
            } else {
                Double dG = i24.g(string2);
                d = dG;
            }
        } else {
            d = dG;
        }
        String strL4 = bx0Var.a0("p.meta_dd:has(b.icon-playback-play)").l();
        xv1.e(strL4, "text(...)");
        string3 = c24.p0(k24.q(strL4, "Qualita", "", false)).toString();
        if (c24.J(string3)) {
            str7 = null;
        } else {
            str7 = string3;
        }
        if (movie != null) {
            banner = movie.getBanner();
        } else {
            banner = null;
        }
        if (movie != null) {
            imdbId = movie.getImdbId();
        } else {
            imdbId = null;
        }
        if (movie != null || (genres = movie.getGenres()) == null) {
            f11 f11VarA2 = bx0Var.a0("p.meta_dd b[title=Genere]");
            xv1.e(f11VarA2, "select(...)");
            c11Var = (c11) ic0.V(f11VarA2);
            if (c11Var != null || (c11Var2 = (c11) c11Var.R) == null || (f11VarA0 = c11Var2.a0("a")) == null) {
                List<Genre> genres = j21.R;
                list = genres;
            } else {
                ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
                int size2 = f11VarA0.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = f11VarA0.get(i4);
                    i4++;
                    c11 c11Var3 = (c11) obj3;
                    String strH4 = c11Var3.h("href");
                    xv1.e(strH4, "attr(...)");
                    String strD3 = c11Var3.d0();
                    xv1.e(strD3, "text(...)");
                    arrayList2.add(new Genre(strH4, c24.p0(strD3).toString(), null, 4, null));
                }
                list = arrayList2;
            }
        } else {
            list = genres;
        }
        f11VarA1 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
        xv1.e(f11VarA1, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA1, 10));
        size = f11VarA1.size();
        while (i3 < size) {
            Object obj4 = f11VarA1.get(i3);
            i3++;
            c11 c11Var4 = (c11) obj4;
            String strO = cd2.o(c11Var4, "href", "attr(...)");
            String strM = t00.m(c11Var4, "text(...)");
            if (movie != null || (cast = movie.getCast()) == null) {
                people = null;
            } else {
                Iterator<T> it = cast.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!k24.n(((People) next).getName(), strM));
                people = (People) next;
            }
            if (people != null) {
                image = people.getImage();
            } else {
                image = null;
            }
            arrayList.add(new People(strO, strM, image, null, null, null, null, null, 248, null));
        }
        return new Movie(str3, str4, str5, str6, num, str12, str7, d, str11, banner, imdbId, null, list, null, arrayList, null, false, 108544, null);
        bx0 bx0Var2 = (bx0) obj;
        c11 c11VarB4 = bx0Var2.b0("#single .data h1");
        if (c11VarB4 == null || (strD1 = c11VarB4.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
            c11 c11VarB5 = bx0Var2.b0("meta[property=og:title]");
            if (c11VarB5 == null || (strH = c11VarB5.h("content")) == null) {
                c11 c11VarB6 = bx0Var2.b0("h1,h2,title");
                string = (c11VarB6 == null || (strD0 = c11VarB6.d0()) == null) ? null : c24.p0(strD0).toString();
                if (string == null) {
                    string = "";
                }
            } else {
                string = c24.p0(strH).toString();
            }
        }
        String string5 = c24.p0(k24.q(string, "Streaming HD - Altadefinizione01", "", false)).toString();
        TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
        String language2 = altadefinizione01Provider.getLanguage();
        c00182.L$0 = altadefinizione01Provider;
        c00182.L$1 = str2;
        c00182.L$2 = bx0Var2;
        c00182.L$3 = string5;
        c00182.label = 2;
        Object movie$default = TmdbUtils.getMovie$default(tmdbUtils, string5, null, language2, c00182, 2, null);
        if (movie$default != tk0Var) {
            str3 = str2;
            obj2 = movie$default;
            bx0Var = bx0Var2;
            str4 = string5;
            altadefinizione01Provider2 = altadefinizione01Provider;
            movie = (Movie) obj2;
            if (movie != null) {
                c11VarB0 = bx0Var.b0(".fix img");
                if (c11VarB0 != null) {
                    strH2 = c11VarB0.h("data-src");
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    strH2 = "";
                }
                strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2);
            } else {
                c11VarB0 = bx0Var.b0(".fix img");
                if (c11VarB0 != null) {
                    strH2 = c11VarB0.h("data-src");
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    strH2 = "";
                }
                strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2);
            }
            String str13 = strNormalizeUrl;
            if (movie != null) {
                c11VarB1 = bx0Var.b0(".sbox .entry-content p");
                if (c11VarB1 != null) {
                }
                str5 = null;
            } else {
                c11VarB1 = bx0Var.b0(".sbox .entry-content p");
                if (c11VarB1 != null) {
                }
                str5 = null;
            }
            if (movie != null) {
                String strL5 = bx0Var.a0("p.meta_dd:has(b.icon-clock)").l();
                xv1.e(strL5, "text(...)");
                strR = cd2.r("[^0-9]", "compile(...)", strL5, "", "replaceAll(...)");
                if (c24.J(strR)) {
                    str6 = strR;
                } else {
                    str6 = null;
                }
            } else {
                String strL6 = bx0Var.a0("p.meta_dd:has(b.icon-clock)").l();
                xv1.e(strL6, "text(...)");
                strR = cd2.r("[^0-9]", "compile(...)", strL6, "", "replaceAll(...)");
                if (c24.J(strR)) {
                    str6 = strR;
                } else {
                    str6 = null;
                }
            }
            if (movie != null) {
                String strL7 = bx0Var.a0("p.meta_dd:has(b.icon-time)").l();
                xv1.e(strL7, "text(...)");
                Pattern patternCompile2 = Pattern.compile("[^0-9]");
                xv1.e(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(strL7).replaceAll("");
                xv1.e(strReplaceAll2, "replaceAll(...)");
                numK = j24.k(strReplaceAll2);
            } else {
                String strL8 = bx0Var.a0("p.meta_dd:has(b.icon-time)").l();
                xv1.e(strL8, "text(...)");
                Pattern patternCompile3 = Pattern.compile("[^0-9]");
                xv1.e(patternCompile3, "compile(...)");
                String strReplaceAll3 = patternCompile3.matcher(strL8).replaceAll("");
                xv1.e(strReplaceAll3, "replaceAll(...)");
                numK = j24.k(strReplaceAll3);
            }
            Integer num2 = numK;
            if (movie != null) {
            }
            if (movie != null) {
                c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                if (c11VarB3 != null) {
                }
                d = null;
            } else {
                c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                if (c11VarB3 != null) {
                }
                d = null;
            }
            String strL9 = bx0Var.a0("p.meta_dd:has(b.icon-playback-play)").l();
            xv1.e(strL9, "text(...)");
            string3 = c24.p0(k24.q(strL9, "Qualita", "", false)).toString();
            if (c24.J(string3)) {
                str7 = string3;
            } else {
                str7 = null;
            }
            if (movie != null) {
                banner = movie.getBanner();
            } else {
                banner = null;
            }
            if (movie != null) {
                imdbId = movie.getImdbId();
            } else {
                imdbId = null;
            }
            if (movie != null) {
                f11 f11VarA3 = bx0Var.a0("p.meta_dd b[title=Genere]");
                xv1.e(f11VarA3, "select(...)");
                c11Var = (c11) ic0.V(f11VarA3);
                if (c11Var != null) {
                }
                List<Genre> genres2 = j21.R;
                list = genres2;
            } else {
                f11 f11VarA4 = bx0Var.a0("p.meta_dd b[title=Genere]");
                xv1.e(f11VarA4, "select(...)");
                c11Var = (c11) ic0.V(f11VarA4);
                if (c11Var != null) {
                }
                List<Genre> genres3 = j21.R;
                list = genres3;
            }
            f11VarA1 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
            xv1.e(f11VarA1, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA1, 10));
            size = f11VarA1.size();
            while (i3 < size) {
                Object obj5 = f11VarA1.get(i3);
                i3++;
                c11 c11Var5 = (c11) obj5;
                String strO2 = cd2.o(c11Var5, "href", "attr(...)");
                String strM2 = t00.m(c11Var5, "text(...)");
                if (movie != null) {
                    people = null;
                } else {
                    people = null;
                }
                if (people != null) {
                    image = people.getImage();
                } else {
                    image = null;
                }
                arrayList.add(new People(strO2, strM2, image, null, null, null, null, null, 248, null));
            }
            return new Movie(str3, str4, str5, str6, num2, str12, str7, d, str13, banner, imdbId, null, list, null, arrayList, null, false, 108544, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r7 == r1) goto L24;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r6, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.C00191
            if (r0 == 0) goto L13
            r0 = r7
            com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getMovies$1 r0 = (com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.C00191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getMovies$1 r0 = new com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getMovies$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.o56.d(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.o56.d(r7)
            goto L46
        L36:
            defpackage.o56.d(r7)
            if (r6 <= r4) goto L49
            com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$Altadefinizione01Service r7 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.service
            r0.label = r4
            java.lang.Object r7 = r7.getCinema(r6, r0)
            if (r7 != r1) goto L46
            goto L53
        L46:
            bx0 r7 = (defpackage.bx0) r7
            goto L56
        L49:
            com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$Altadefinizione01Service r6 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.service
            r0.label = r3
            java.lang.Object r7 = r6.getCinema(r0)
            if (r7 != r1) goto L54
        L53:
            return r1
        L54:
            bx0 r7 = (defpackage.bx0) r7
        L56:
            java.lang.String r6 = "#dle-content .boxgrid.caption"
            f11 r6 = r7.a0(r6)
            java.lang.String r7 = "select(...)"
            java.util.ArrayList r7 = defpackage.t00.u(r6, r7)
            int r0 = r6.size()
            r1 = 0
        L67:
            if (r1 >= r0) goto L88
            java.lang.Object r2 = r6.get(r1)
            int r1 = r1 + 1
            c11 r2 = (defpackage.c11) r2
            com.streamflixreborn.streamflix.providers.Altadefinizione01Provider r3 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.INSTANCE
            defpackage.xv1.c(r2)
            com.streamflixreborn.streamflix.adapters.AppAdapter$Item r2 = r3.parseGridItem(r2)
            boolean r3 = r2 instanceof com.streamflixreborn.streamflix.models.Movie
            if (r3 == 0) goto L81
            com.streamflixreborn.streamflix.models.Movie r2 = (com.streamflixreborn.streamflix.models.Movie) r2
            goto L82
        L81:
            r2 = 0
        L82:
            if (r2 == 0) goto L67
            r7.add(r2)
            goto L67
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0112  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C00201 c00201;
        int i2;
        Object page$default;
        String str2;
        bx0 bx0Var;
        String str3;
        String str4;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size;
        AppAdapter.Item gridItem;
        Show show;
        if (qj0Var instanceof C00201) {
            c00201 = (C00201) qj0Var;
            int i3 = c00201.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00201.label = i3 - Integer.MIN_VALUE;
            } else {
                c00201 = new C00201(qj0Var);
            }
        } else {
            c00201 = new C00201(qj0Var);
        }
        C00201 c00202 = c00201;
        Object page$default2 = c00202.result;
        tk0 tk0Var = tk0.R;
        int i4 = c00202.label;
        int i5 = 0;
        if (i4 == 0) {
            o56.d(page$default2);
            Altadefinizione01Service altadefinizione01Service = service;
            c00202.L$0 = this;
            c00202.L$1 = str;
            i2 = i;
            c00202.I$0 = i2;
            c00202.label = 1;
            page$default = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, str, null, null, c00202, 6, null);
            if (page$default != tk0Var) {
                str2 = str;
            }
            return tk0Var;
        }
        if (i4 == 1) {
            int i6 = c00202.I$0;
            String str5 = (String) c00202.L$1;
            o56.d(page$default2);
            page$default = page$default2;
            i2 = i6;
            str2 = str5;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c00202.L$0;
            o56.d(page$default2);
        }
        bx0Var = (bx0) page$default2;
        str4 = str3;
        f11VarA0 = bx0Var.a0("#dle-content .boxgrid.caption");
        arrayListU = t00.u(f11VarA0, "select(...)");
        size = f11VarA0.size();
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj;
            Altadefinizione01Provider altadefinizione01Provider = INSTANCE;
            xv1.c(c11Var);
            gridItem = altadefinizione01Provider.parseGridItem(c11Var);
            if (gridItem instanceof Show) {
                show = (Show) gridItem;
            } else {
                show = null;
            }
            if (show != null) {
                arrayListU.add(show);
            }
        }
        return new People(str4, "", null, null, null, null, null, arrayListU, 124, null);
        bx0Var = (bx0) page$default;
        boolean z = bx0Var.b0("div.page_nav") != null;
        if (i2 > 1 && !z) {
            return new People(str2, "", null, null, null, null, null, j21.R, 124, null);
        }
        if (i2 > 1) {
            String strS0 = c24.s0(str2, '/');
            if (c24.w(strS0, "/xfsearch/attori/", false)) {
                strS0 = k24.q(strS0, "/xfsearch/attori/", "/find/", false);
            }
            c00202.L$0 = str2;
            c00202.L$1 = null;
            c00202.label = 2;
            page$default2 = Altadefinizione01Service.DefaultImpls.getPage$default(service, strS0 + "/page/" + i2 + "/", null, null, c00202, 6, null);
            if (page$default2 != tk0Var) {
                str3 = str2;
                bx0Var = (bx0) page$default2;
                str4 = str3;
            }
            return tk0Var;
        }
        str4 = str2;
        f11VarA0 = bx0Var.a0("#dle-content .boxgrid.caption");
        arrayListU = t00.u(f11VarA0, "select(...)");
        size = f11VarA0.size();
        while (i5 < size) {
            Object obj2 = f11VarA0.get(i5);
            i5++;
            c11 c11Var2 = (c11) obj2;
            Altadefinizione01Provider altadefinizione01Provider2 = INSTANCE;
            xv1.c(c11Var2);
            gridItem = altadefinizione01Provider2.parseGridItem(c11Var2);
            if (gridItem instanceof Show) {
                show = (Show) gridItem;
            } else {
                show = null;
            }
            if (show != null) {
                arrayListU.add(show);
            }
        }
        return new People(str4, "", null, null, null, null, null, arrayListU, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c7 A[Catch: Exception -> 0x0347, TryCatch #5 {Exception -> 0x0347, blocks: (B:27:0x00d1, B:45:0x0171, B:98:0x02bf, B:100:0x02c7, B:102:0x02d7, B:104:0x02ff, B:111:0x031c, B:32:0x00fe, B:34:0x011a, B:36:0x0120, B:38:0x012a, B:41:0x0132), top: B:223:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:102:0x02d7 A[Catch: Exception -> 0x0347, TryCatch #5 {Exception -> 0x0347, blocks: (B:27:0x00d1, B:45:0x0171, B:98:0x02bf, B:100:0x02c7, B:102:0x02d7, B:104:0x02ff, B:111:0x031c, B:32:0x00fe, B:34:0x011a, B:36:0x0120, B:38:0x012a, B:41:0x0132), top: B:223:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02ff A[Catch: Exception -> 0x0347, TryCatch #5 {Exception -> 0x0347, blocks: (B:27:0x00d1, B:45:0x0171, B:98:0x02bf, B:100:0x02c7, B:102:0x02d7, B:104:0x02ff, B:111:0x031c, B:32:0x00fe, B:34:0x011a, B:36:0x0120, B:38:0x012a, B:41:0x0132), top: B:223:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:105:0x030d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0313 A[LOOP:8: B:101:0x02d5->B:108:0x0313, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x031c A[Catch: Exception -> 0x0347, TRY_LEAVE, TryCatch #5 {Exception -> 0x0347, blocks: (B:27:0x00d1, B:45:0x0171, B:98:0x02bf, B:100:0x02c7, B:102:0x02d7, B:104:0x02ff, B:111:0x031c, B:32:0x00fe, B:34:0x011a, B:36:0x0120, B:38:0x012a, B:41:0x0132), top: B:223:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:128:0x039b  */
    /* JADX WARN: Code duplicated, block: B:130:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0425 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0446  */
    /* JADX WARN: Code duplicated, block: B:158:0x044b A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0452 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0464 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x046a  */
    /* JADX WARN: Code duplicated, block: B:165:0x046b A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0488 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x049f  */
    /* JADX WARN: Code duplicated, block: B:174:0x04a8 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x04c0 A[Catch: Exception -> 0x040f, TryCatch #2 {Exception -> 0x040f, blocks: (B:137:0x03d2, B:144:0x0404, B:147:0x040b, B:153:0x0418, B:155:0x0425, B:174:0x04a8, B:158:0x044b, B:160:0x0452, B:166:0x047e, B:168:0x0488, B:169:0x048c, B:172:0x04a1, B:162:0x0464, B:165:0x046b, B:176:0x04b4, B:178:0x04c0, B:180:0x04d3, B:181:0x04d7), top: B:217:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:184:0x04de  */
    /* JADX WARN: Code duplicated, block: B:190:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:193:0x0501  */
    /* JADX WARN: Code duplicated, block: B:195:0x050f  */
    /* JADX WARN: Code duplicated, block: B:197:0x052e  */
    /* JADX WARN: Code duplicated, block: B:198:0x053c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0542 A[LOOP:1: B:194:0x050d->B:201:0x0542, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0549  */
    /* JADX WARN: Code duplicated, block: B:208:0x0563  */
    /* JADX WARN: Code duplicated, block: B:231:0x03eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x040a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0547 A[EDGE_INSN: B:245:0x0547->B:203:0x0547 BREAK  A[LOOP:1: B:194:0x050d->B:201:0x0542], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x04be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0207 A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x022c A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0249  */
    /* JADX WARN: Code duplicated, block: B:83:0x0254 A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x025b A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0273 A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0294  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:92:0x029f A[Catch: Exception -> 0x02bf, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02b3 A[Catch: Exception -> 0x02bf, TRY_LEAVE, TryCatch #1 {Exception -> 0x02bf, blocks: (B:46:0x0178, B:48:0x018a, B:50:0x0192, B:52:0x0199, B:54:0x01b9, B:63:0x01de, B:66:0x01e5, B:68:0x01eb, B:72:0x01f8, B:73:0x0201, B:75:0x0207, B:77:0x021c, B:78:0x0220, B:80:0x022c, B:92:0x029f, B:83:0x0254, B:85:0x025b, B:87:0x027f, B:90:0x0296, B:86:0x0273, B:94:0x02ac, B:96:0x02b3, B:55:0x01be), top: B:215:0x0178 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x031c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:160:0x0452, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x046b, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) throws Exception {
        C00211 c00211;
        C00211 c00212;
        String str2;
        String str3;
        CharSequence charSequence;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        String str10;
        Altadefinizione01Provider altadefinizione01Provider;
        Object page$default;
        Altadefinizione01Provider altadefinizione01Provider2;
        String str11;
        String str12;
        String str13;
        String str14;
        Object page$default2;
        int i2;
        int i3;
        bx0 bx0Var;
        ArrayList arrayList;
        f11 f11VarA0;
        int size;
        int i4;
        String str15;
        String str16;
        String str17;
        b92 b92VarA;
        c11 c11VarB0;
        c11 c11Var;
        Iterable iterableA0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size2;
        int i5;
        int size3;
        int i6;
        c11 c11Var2;
        String string;
        String str18;
        String str19;
        String string2;
        Video.Server server;
        String strD0;
        c11 c11Var3;
        f11 f11VarA1;
        Object obj;
        int iIntValue;
        bx0 bx0Var2;
        c11 c11VarB1;
        String str20;
        String str21;
        bx0 bx0Var3;
        String str22;
        String str23;
        Object page$default3;
        bx0 bx0Var4;
        f11 f11VarA2;
        int size4;
        int i7;
        String str24;
        String str25;
        b92 b92VarD;
        f11 f11VarA3;
        ArrayList arrayList4;
        int size5;
        int i8;
        ArrayList arrayList5;
        int size6;
        int i9;
        ArrayList arrayList6;
        int size7;
        int i10;
        Object obj2;
        c11 c11Var4;
        String string3;
        String strX;
        String string4;
        Video.Server server2;
        Object obj3;
        c11 c11Var5;
        String strD1;
        if (qj0Var instanceof C00211) {
            c00211 = (C00211) qj0Var;
            int i11 = c00211.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c00211.label = i11 - Integer.MIN_VALUE;
            } else {
                c00211 = new C00211(qj0Var);
            }
        } else {
            c00211 = new C00211(qj0Var);
        }
        C00211 c00213 = c00211;
        Object obj4 = c00213.result;
        tk0 tk0Var = tk0.R;
        int i12 = c00213.label;
        j21 j21Var = j21.R;
        String str26 = "compile(...)";
        String str27 = "http";
        try {
            if (i12 == 0) {
                o56.d(obj4);
                if (type instanceof Video.Type.Episode) {
                    String strJ0 = c24.j0(str, '#');
                    String strE0 = c24.e0(str, '#', "");
                    Integer numK = j24.k(c24.j0(c24.e0(strE0, 's', strE0), 'e'));
                    int iIntValue2 = numK != null ? numK.intValue() : 0;
                    Integer numK2 = j24.k(c24.e0(strE0, 'e', strE0));
                    int iIntValue3 = numK2 != null ? numK2.intValue() : 0;
                    Altadefinizione01Service altadefinizione01Service = service;
                    c00213.I$0 = iIntValue2;
                    c00213.I$1 = iIntValue3;
                    c00213.label = 1;
                    int i13 = iIntValue2;
                    str11 = "data-link";
                    str12 = "html(...)";
                    str13 = "https:";
                    int i14 = iIntValue3;
                    str14 = "//";
                    page$default2 = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, strJ0, null, null, c00213, 6, null);
                    if (page$default2 != tk0Var) {
                        i2 = i14;
                        i3 = i13;
                        bx0Var = (bx0) page$default2;
                        arrayList = new ArrayList();
                        c11VarB0 = bx0Var.b0("#season-" + i3);
                        if (c11VarB0 != null) {
                            c11Var = null;
                        } else {
                            c11Var = null;
                        }
                        if (c11Var != null) {
                            iterableA0 = null;
                        } else {
                            iterableA0 = null;
                        }
                        if (iterableA0 == null) {
                            iterableA0 = j21Var;
                        }
                        arrayList2 = new ArrayList();
                        for (Object obj5 : iterableA0) {
                            strD0 = ((c11) obj5).d0();
                            xv1.e(strD0, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0212: INVOKE (r11v11 'strD0' java.lang.String), (r24v0 ?? I:??[OBJECT, ARRAY]) STATIC call: xv1.e(java.lang.Object, java.lang.String):void A[Catch: Exception -> 0x02bf, MD:(java.lang.Object, java.lang.String):void (m)] (LINE:531) in method: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video$Server>>):java.lang.Object, file: classes2.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 1387
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x02da  */
                        /* JADX WARN: Code duplicated, block: B:109:0x0330  */
                        /* JADX WARN: Code duplicated, block: B:111:0x0359  */
                        /* JADX WARN: Code duplicated, block: B:112:0x0367  */
                        /* JADX WARN: Code duplicated, block: B:115:0x036c A[LOOP:13: B:108:0x032e->B:115:0x036c, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:122:0x03c7  */
                        /* JADX WARN: Code duplicated, block: B:127:0x03e4 A[Catch: Exception -> 0x0433, TryCatch #9 {Exception -> 0x0433, blocks: (B:125:0x03dd, B:127:0x03e4, B:129:0x03fb, B:131:0x0415, B:133:0x041b, B:134:0x041f, B:136:0x0425, B:143:0x043c, B:145:0x0440, B:147:0x0449, B:148:0x045e, B:150:0x0465), top: B:351:0x03dd }] */
                        /* JADX WARN: Code duplicated, block: B:131:0x0415 A[Catch: Exception -> 0x0433, TryCatch #9 {Exception -> 0x0433, blocks: (B:125:0x03dd, B:127:0x03e4, B:129:0x03fb, B:131:0x0415, B:133:0x041b, B:134:0x041f, B:136:0x0425, B:143:0x043c, B:145:0x0440, B:147:0x0449, B:148:0x045e, B:150:0x0465), top: B:351:0x03dd }] */
                        /* JADX WARN: Code duplicated, block: B:146:0x0447  */
                        /* JADX WARN: Code duplicated, block: B:150:0x0465 A[Catch: Exception -> 0x0433, TRY_LEAVE, TryCatch #9 {Exception -> 0x0433, blocks: (B:125:0x03dd, B:127:0x03e4, B:129:0x03fb, B:131:0x0415, B:133:0x041b, B:134:0x041f, B:136:0x0425, B:143:0x043c, B:145:0x0440, B:147:0x0449, B:148:0x045e, B:150:0x0465), top: B:351:0x03dd }] */
                        /* JADX WARN: Code duplicated, block: B:152:0x0479 A[Catch: Exception -> 0x05af, TRY_ENTER, TryCatch #1 {Exception -> 0x05af, blocks: (B:123:0x03cc, B:152:0x0479, B:154:0x048e), top: B:335:0x03cc }] */
                        /* JADX WARN: Code duplicated, block: B:154:0x048e A[Catch: Exception -> 0x05af, TRY_LEAVE, TryCatch #1 {Exception -> 0x05af, blocks: (B:123:0x03cc, B:152:0x0479, B:154:0x048e), top: B:335:0x03cc }] */
                        /* JADX WARN: Code duplicated, block: B:166:0x04c2  */
                        /* JADX WARN: Code duplicated, block: B:167:0x04ca A[Catch: Exception -> 0x0588, TryCatch #4 {Exception -> 0x0588, blocks: (B:161:0x04ae, B:164:0x04b7, B:167:0x04ca, B:169:0x04d7, B:171:0x04e8, B:180:0x050e, B:187:0x0529, B:192:0x053c), top: B:341:0x04ae }] */
                        /* JADX WARN: Code duplicated, block: B:171:0x04e8 A[Catch: Exception -> 0x0588, TRY_LEAVE, TryCatch #4 {Exception -> 0x0588, blocks: (B:161:0x04ae, B:164:0x04b7, B:167:0x04ca, B:169:0x04d7, B:171:0x04e8, B:180:0x050e, B:187:0x0529, B:192:0x053c), top: B:341:0x04ae }] */
                        /* JADX WARN: Code duplicated, block: B:175:0x04fa A[Catch: Exception -> 0x0505, TRY_LEAVE, TryCatch #7 {Exception -> 0x0505, blocks: (B:173:0x04f4, B:175:0x04fa, B:182:0x0516, B:184:0x051c, B:189:0x0531), top: B:347:0x04f4 }] */
                        /* JADX WARN: Code duplicated, block: B:179:0x050c  */
                        /* JADX WARN: Code duplicated, block: B:182:0x0516 A[Catch: Exception -> 0x0505, TRY_ENTER, TryCatch #7 {Exception -> 0x0505, blocks: (B:173:0x04f4, B:175:0x04fa, B:182:0x0516, B:184:0x051c, B:189:0x0531), top: B:347:0x04f4 }] */
                        /* JADX WARN: Code duplicated, block: B:186:0x0527  */
                        /* JADX WARN: Code duplicated, block: B:189:0x0531 A[Catch: Exception -> 0x0505, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0505, blocks: (B:173:0x04f4, B:175:0x04fa, B:182:0x0516, B:184:0x051c, B:189:0x0531), top: B:347:0x04f4 }] */
                        /* JADX WARN: Code duplicated, block: B:191:0x053a  */
                        /* JADX WARN: Code duplicated, block: B:215:0x05cf A[Catch: Exception -> 0x057b, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:217:0x05eb A[Catch: Exception -> 0x057b, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:222:0x0607 A[Catch: Exception -> 0x057b, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:225:0x0644 A[Catch: Exception -> 0x057b, LOOP:6: B:223:0x063e->B:225:0x0644, LOOP_END, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:228:0x065d A[Catch: Exception -> 0x057b, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:240:0x0688  */
                        /* JADX WARN: Code duplicated, block: B:244:0x06a7 A[Catch: Exception -> 0x057b, TRY_LEAVE, TryCatch #3 {Exception -> 0x057b, blocks: (B:203:0x058f, B:195:0x054c, B:213:0x05b8, B:215:0x05cf, B:217:0x05eb, B:218:0x05f3, B:219:0x05f9, B:220:0x0601, B:222:0x0607, B:223:0x063e, B:225:0x0644, B:226:0x0652, B:228:0x065d, B:230:0x0663, B:231:0x0667, B:233:0x066d, B:237:0x067d, B:239:0x0681, B:241:0x068a, B:242:0x06a0, B:244:0x06a7), top: B:339:0x058f }] */
                        /* JADX WARN: Code duplicated, block: B:251:0x06e9  */
                        /* JADX WARN: Code duplicated, block: B:255:0x06f3  */
                        /* JADX WARN: Code duplicated, block: B:257:0x06fb  */
                        /* JADX WARN: Code duplicated, block: B:262:0x070e  */
                        /* JADX WARN: Code duplicated, block: B:265:0x0741  */
                        /* JADX WARN: Code duplicated, block: B:267:0x0745  */
                        /* JADX WARN: Code duplicated, block: B:268:0x074c  */
                        /* JADX WARN: Code duplicated, block: B:270:0x0750  */
                        /* JADX WARN: Code duplicated, block: B:274:0x075a  */
                        /* JADX WARN: Code duplicated, block: B:283:0x0776  */
                        /* JADX WARN: Code duplicated, block: B:287:0x0780  */
                        /* JADX WARN: Code duplicated, block: B:289:0x0788  */
                        /* JADX WARN: Code duplicated, block: B:296:0x07a1  */
                        /* JADX WARN: Code duplicated, block: B:297:0x07a8  */
                        /* JADX WARN: Code duplicated, block: B:299:0x07ac  */
                        /* JADX WARN: Code duplicated, block: B:300:0x07b3  */
                        /* JADX WARN: Code duplicated, block: B:302:0x07b7  */
                        /* JADX WARN: Code duplicated, block: B:307:0x07c5  */
                        /* JADX WARN: Code duplicated, block: B:309:0x07e3 A[LOOP:3: B:308:0x07e1->B:309:0x07e3, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:313:0x0835  */
                        /* JADX WARN: Code duplicated, block: B:315:0x0847  */
                        /* JADX WARN: Code duplicated, block: B:325:0x086e  */
                        /* JADX WARN: Code duplicated, block: B:328:0x0874  */
                        /* JADX WARN: Code duplicated, block: B:329:0x087b  */
                        /* JADX WARN: Code duplicated, block: B:337:0x0375 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:339:0x058f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:347:0x04f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:351:0x03dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:357:0x0592 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:367:0x05f3 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:375:0x03fb A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:378:0x03e2 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:392:0x0373 A[EDGE_INSN: B:392:0x0373->B:117:0x0373 BREAK  A[LOOP:13: B:108:0x032e->B:115:0x036c], SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:393:0x0371 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:56:0x017a  */
                        /* JADX WARN: Code duplicated, block: B:58:0x0182  */
                        /* JADX WARN: Code duplicated, block: B:59:0x0189  */
                        /* JADX WARN: Code duplicated, block: B:62:0x018e  */
                        /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
                        /* JADX WARN: Code duplicated, block: B:68:0x01e0  */
                        /* JADX WARN: Code duplicated, block: B:70:0x01e7  */
                        /* JADX WARN: Code duplicated, block: B:79:0x022e A[PHI: r2
  0x022e: PHI (r2v36 java.lang.Integer) = (r2v28 java.lang.Integer), (r2v32 java.lang.Integer) binds: [B:78:0x022c, B:81:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Code duplicated, block: B:86:0x02a6  */
                        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                        /* JADX WARN: Instruction removed from duplicated block: B:222:0x0607, please report this as an issue */
                        @Override // com.streamflixreborn.streamflix.providers.Provider
                        public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
                            C00221 c00221;
                            String str2;
                            String str3;
                            String str4;
                            int i;
                            Altadefinizione01Provider altadefinizione01Provider;
                            Object obj;
                            String str5;
                            String string;
                            String strD0;
                            String strH;
                            String str6;
                            Object tvShow$default;
                            Altadefinizione01Provider altadefinizione01Provider2;
                            String str7;
                            bx0 bx0Var;
                            String strD1;
                            TvShow tvShow;
                            c11 c11VarB0;
                            String strH2;
                            String strNormalizeUrl;
                            ArrayList arrayList;
                            f11 f11VarA0;
                            int size;
                            int i2;
                            tk0 tk0Var;
                            String str8;
                            String str9;
                            String str10;
                            String str11;
                            String str12;
                            String str13;
                            int i3;
                            String str14;
                            String str15;
                            String str16;
                            List list;
                            f11 f11VarA1;
                            int size2;
                            int i4;
                            String str17;
                            TvShow tvShow2;
                            String str18;
                            String str19;
                            List list2;
                            bx0 bx0Var2;
                            Object page;
                            f11 f11Var;
                            int i5;
                            b92 b92VarD;
                            Integer numK;
                            int iIntValue;
                            c11 c11VarB1;
                            String poster;
                            List<Season> seasons;
                            Object next;
                            f11 f11VarA2;
                            int iIntValue2;
                            String poster2;
                            c11 c11VarB2;
                            String str20;
                            String strX;
                            String str21;
                            Integer runtime;
                            c11 c11VarB3;
                            String strH3;
                            String str22;
                            c11 c11VarB4;
                            Double d;
                            String strD2;
                            String string2;
                            String banner;
                            String imdbId;
                            f11 f11VarA3;
                            String str23;
                            ArrayList arrayList2;
                            int size3;
                            int i6;
                            List list3;
                            String str24;
                            f11 f11VarA4;
                            ArrayList arrayList3;
                            int size4;
                            int i7;
                            People people;
                            String image;
                            List<People> cast;
                            Object next2;
                            List<Genre> genres;
                            Calendar released;
                            bx0 bx0Var3;
                            f11 f11VarA5;
                            int size5;
                            int i8;
                            String str25;
                            String str26;
                            Integer numK2;
                            String poster3;
                            List<Season> seasons2;
                            Object next3;
                            f11 f11VarA6;
                            ArrayList arrayList4;
                            int size6;
                            int i9;
                            LinkedHashMap linkedHashMap;
                            int size7;
                            int i10;
                            ArrayList arrayList5;
                            Iterator it;
                            String poster4;
                            List<Season> seasons3;
                            Object next4;
                            Integer num;
                            Object arrayList6;
                            c11 c11Var;
                            List listZ;
                            Integer numK3;
                            int iIntValue3;
                            Integer numK4;
                            c11 c11VarB5;
                            String strD3;
                            String string3;
                            c11 c11VarB6;
                            String string4;
                            c11 c11VarB7;
                            String strH4;
                            vk4 vk4Var;
                            String strD4;
                            if (qj0Var instanceof C00221) {
                                c00221 = (C00221) qj0Var;
                                int i11 = c00221.label;
                                if ((i11 & Integer.MIN_VALUE) != 0) {
                                    c00221.label = i11 - Integer.MIN_VALUE;
                                } else {
                                    c00221 = new C00221(qj0Var);
                                }
                            } else {
                                c00221 = new C00221(qj0Var);
                            }
                            C00221 c00222 = c00221;
                            Object obj2 = c00222.result;
                            tk0 tk0Var2 = tk0.R;
                            int i12 = c00222.label;
                            String str27 = "#season-";
                            String str28 = "select(...)";
                            if (i12 == 0) {
                                o56.d(obj2);
                                Altadefinizione01Service altadefinizione01Service = service;
                                c00222.L$0 = this;
                                c00222.L$1 = str;
                                c00222.label = 1;
                                str2 = "href";
                                str3 = "text(...)";
                                str4 = "attr(...)";
                                i = 2;
                                Object page$default = Altadefinizione01Service.DefaultImpls.getPage$default(altadefinizione01Service, str, null, null, c00222, 6, null);
                                if (page$default != tk0Var2) {
                                    altadefinizione01Provider = this;
                                    obj = page$default;
                                    str5 = str;
                                }
                                return tk0Var2;
                            }
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    String str29 = (String) c00222.L$3;
                                    bx0 bx0Var4 = (bx0) c00222.L$2;
                                    str7 = (String) c00222.L$1;
                                    Altadefinizione01Provider altadefinizione01Provider3 = (Altadefinizione01Provider) c00222.L$0;
                                    o56.d(obj2);
                                    str2 = "href";
                                    str4 = "attr(...)";
                                    altadefinizione01Provider2 = altadefinizione01Provider3;
                                    str27 = "#season-";
                                    str3 = "text(...)";
                                    bx0Var = bx0Var4;
                                    str6 = str29;
                                    tvShow$default = obj2;
                                    tvShow = (TvShow) tvShow$default;
                                    if (tvShow != null || (poster2 = tvShow.getPoster()) == null) {
                                        c11VarB0 = bx0Var.b0(".fix img");
                                        if (c11VarB0 != null) {
                                            strH2 = c11VarB0.h("data-src");
                                        } else {
                                            strH2 = null;
                                        }
                                        strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2 != null ? strH2 : "");
                                    } else {
                                        strNormalizeUrl = poster2;
                                    }
                                    arrayList = new ArrayList();
                                    f11VarA0 = bx0Var.a0("#tt_holder .tt_season ul li a[data-toggle=tab]");
                                    xv1.e(f11VarA0, "select(...)");
                                    size = f11VarA0.size();
                                    i2 = 0;
                                    while (i2 < size) {
                                        Object obj3 = f11VarA0.get(i2);
                                        int i13 = i2 + 1;
                                        c11 c11Var2 = (c11) obj3;
                                        f11 f11Var2 = f11VarA0;
                                        String strH5 = c11Var2.h(str2);
                                        int i14 = size;
                                        String str30 = str4;
                                        xv1.e(strH5, str30);
                                        String strS = c24.S(strH5, "#");
                                        String str31 = str28;
                                        String strD5 = c11Var2.d0();
                                        xv1.e(strD5, str3);
                                        numK = j24.k(c24.p0(strD5).toString());
                                        if (numK != null) {
                                            iIntValue = numK.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        String str32 = str2;
                                        ArrayList arrayList7 = new ArrayList();
                                        c11VarB1 = bx0Var.b0("#".concat(strS));
                                        if (c11VarB1 == null && (f11VarA2 = c11VarB1.a0("ul > li > a[allowfullscreen][data-link]")) != null) {
                                            int size8 = f11VarA2.size();
                                            int i15 = 0;
                                            while (i15 < size8) {
                                                Object obj4 = f11VarA2.get(i15);
                                                int i16 = i15 + 1;
                                                f11 f11Var3 = f11VarA2;
                                                c11 c11Var3 = (c11) obj4;
                                                String strH6 = c11Var3.h("data-num");
                                                xv1.e(strH6, str30);
                                                int i17 = size8;
                                                Integer numK5 = j24.k(c24.e0(strH6, 'x', strH6));
                                                if (numK5 != null) {
                                                    iIntValue2 = numK5.intValue();
                                                } else {
                                                    String strD6 = c11Var3.d0();
                                                    xv1.e(strD6, str3);
                                                    numK5 = j24.k(c24.p0(strD6).toString());
                                                    if (numK5 != null) {
                                                        iIntValue2 = numK5.intValue();
                                                    } else {
                                                        iIntValue2 = 0;
                                                    }
                                                }
                                                Altadefinizione01Provider altadefinizione01Provider4 = INSTANCE;
                                                String strH7 = c11Var3.h("data-title");
                                                xv1.e(strH7, str30);
                                                qw2 episodeTitleAndOverview = altadefinizione01Provider4.parseEpisodeTitleAndOverview(strH7);
                                                arrayList7.add(new Episode(str7 + "#s" + iIntValue + "e" + iIntValue2, iIntValue2, (String) episodeTitleAndOverview.R, null, null, (String) episodeTitleAndOverview.S, null, null, 200, null));
                                                i15 = i16;
                                                f11VarA2 = f11Var3;
                                                size8 = i17;
                                                str3 = str3;
                                            }
                                        }
                                        String str33 = str3;
                                        String str34 = str27;
                                        String strM = cd2.m(iIntValue, str7, str34);
                                        if (tvShow != null || (seasons = tvShow.getSeasons()) == null) {
                                            poster = null;
                                        } else {
                                            Iterator<T> it2 = seasons.iterator();
                                            do {
                                                if (!it2.hasNext()) {
                                                    next = null;
                                                    break;
                                                }
                                                next = it2.next();
                                            } while (((Season) next).getNumber() != iIntValue);
                                            Season season = (Season) next;
                                            if (season != null) {
                                                poster = season.getPoster();
                                            } else {
                                                poster = null;
                                            }
                                        }
                                        arrayList.add(new Season(strM, iIntValue, null, poster, null, arrayList7, 20, null));
                                        str27 = str34;
                                        f11VarA0 = f11Var2;
                                        str2 = str32;
                                        str28 = str31;
                                        tk0Var2 = tk0Var2;
                                        str3 = str33;
                                        i2 = i13;
                                        str4 = str30;
                                        size = i14;
                                    }
                                    tk0Var = tk0Var2;
                                    str8 = str3;
                                    str9 = str28;
                                    str10 = str27;
                                    str11 = str4;
                                    str12 = str2;
                                    if (arrayList.isEmpty() && bx0Var.b0("iframe#vidxgo-player") != null) {
                                        f11VarA1 = bx0Var.a0("script");
                                        xv1.c(f11VarA1);
                                        size2 = f11VarA1.size();
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < size2) {
                                                str17 = null;
                                                break;
                                            }
                                            Object obj5 = f11VarA1.get(i4);
                                            i4++;
                                            Pattern patternCompile = Pattern.compile("var\\s+imdb\\s*=\\s*['\"]tt(\\d+)['\"]");
                                            f11Var = f11VarA1;
                                            xv1.e(patternCompile, "compile(...)");
                                            String strV = ((c11) obj5).V();
                                            xv1.e(strV, "html(...)");
                                            i5 = size2;
                                            b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
                                            if (b92VarD != null) {
                                                str17 = (String) ((z82) b92VarD.a()).get(1);
                                            } else {
                                                str17 = null;
                                            }
                                            if (str17 != null) {
                                                break;
                                            }
                                            f11VarA1 = f11Var;
                                            size2 = i5;
                                        }
                                        if (str17 != null) {
                                            try {
                                                Uri uri = Uri.parse(str7);
                                                String str35 = uri.getScheme() + "://" + uri.getHost() + "/";
                                                c00222.L$0 = str7;
                                                c00222.L$1 = bx0Var;
                                                c00222.L$2 = str6;
                                                c00222.L$3 = tvShow;
                                                c00222.L$4 = strNormalizeUrl;
                                                c00222.L$5 = arrayList;
                                                c00222.label = 3;
                                                page = service.getPage("https://v.vidxgo.co/" + str17, str35, "iframe", c00222);
                                                tk0Var2 = tk0Var;
                                                if (page != tk0Var2) {
                                                    tvShow2 = tvShow;
                                                    str18 = strNormalizeUrl;
                                                    str19 = str7;
                                                    list2 = arrayList;
                                                    bx0Var2 = bx0Var;
                                                    bx0Var3 = (bx0) page;
                                                    f11VarA5 = bx0Var3.a0(".ep-season-tab");
                                                    xv1.c(f11VarA5);
                                                    if (f11VarA5.isEmpty()) {
                                                        f11VarA6 = bx0Var3.a0("#episodesList a.ep-item");
                                                        xv1.c(f11VarA6);
                                                        arrayList4 = new ArrayList();
                                                        size6 = f11VarA6.size();
                                                        i9 = 0;
                                                        while (i9 < size6) {
                                                            Object obj6 = f11VarA6.get(i9);
                                                            i9++;
                                                            c11Var = (c11) obj6;
                                                            f11 f11Var4 = f11VarA6;
                                                            str13 = str12;
                                                            String strH8 = c11Var.h(str13);
                                                            xv1.c(strH8);
                                                            str25 = str18;
                                                            str26 = str6;
                                                            char[] cArr = new char[1];
                                                            i3 = 0;
                                                            cArr[0] = '/';
                                                            listZ = c24.Z(c24.q0(strH8, cArr), new char[]{'/'}, 6);
                                                            if (listZ.size() < 3) {
                                                                vk4Var = null;
                                                            } else {
                                                                iIntValue3 = numK3.intValue();
                                                                numK4 = j24.k((String) listZ.get(2));
                                                                if (numK4 != null) {
                                                                    int iIntValue4 = numK4.intValue();
                                                                    c11VarB5 = c11Var.b0(".ep-name");
                                                                    if (c11VarB5 != null) {
                                                                        strD3 = c11VarB5.d0();
                                                                        if (strD3 != null) {
                                                                            string3 = c24.p0(strD3).toString();
                                                                        } else {
                                                                            string3 = null;
                                                                        }
                                                                    } else {
                                                                        string3 = null;
                                                                    }
                                                                    c11VarB6 = c11Var.b0(".ep-plot");
                                                                    if (c11VarB6 != null) {
                                                                        string4 = null;
                                                                    } else {
                                                                        string4 = null;
                                                                    }
                                                                    c11VarB7 = c11Var.b0("img.ep-thumb");
                                                                    if (c11VarB7 != null) {
                                                                        strH4 = c11VarB7.h("src");
                                                                    } else {
                                                                        strH4 = null;
                                                                    }
                                                                    vk4Var = new vk4(new Integer(iIntValue3), new Integer(iIntValue4), new Episode(str19 + "#s" + iIntValue3 + "e" + iIntValue4, iIntValue4, string3, null, strH4, string4, null, null, 200, null));
                                                                } else {
                                                                    vk4Var = null;
                                                                }
                                                            }
                                                            if (vk4Var != null) {
                                                                arrayList4.add(vk4Var);
                                                            }
                                                            f11VarA6 = f11Var4;
                                                            str18 = str25;
                                                            str6 = str26;
                                                            size6 = size6;
                                                            bx0Var2 = bx0Var2;
                                                            str12 = str13;
                                                        }
                                                        str25 = str18;
                                                        str26 = str6;
                                                        bx0Var2 = bx0Var2;
                                                        str13 = str12;
                                                        i3 = 0;
                                                        linkedHashMap = new LinkedHashMap();
                                                        size7 = arrayList4.size();
                                                        i10 = 0;
                                                        while (i10 < size7) {
                                                            Object obj7 = arrayList4.get(i10);
                                                            i10++;
                                                            num = new Integer(((Number) ((vk4) obj7).R).intValue());
                                                            arrayList6 = linkedHashMap.get(num);
                                                            if (arrayList6 == null) {
                                                                arrayList6 = new ArrayList();
                                                                linkedHashMap.put(num, arrayList6);
                                                            }
                                                            ((List) arrayList6).add(obj7);
                                                        }
                                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                            int iIntValue5 = ((Number) entry.getKey()).intValue();
                                                            List list4 = (List) entry.getValue();
                                                            String str36 = str19 + str10 + iIntValue5;
                                                            arrayList5 = new ArrayList(kc0.B(list4, 10));
                                                            it = list4.iterator();
                                                            while (it.hasNext()) {
                                                                arrayList5.add((Episode) ((vk4) it.next()).T);
                                                            }
                                                            List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$lambda$31$$inlined$sortedBy$1
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.Comparator
                                                                public final int compare(T t, T t2) {
                                                                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                                                }
                                                            }, arrayList5);
                                                            if (tvShow2 != null) {
                                                                poster4 = null;
                                                            } else {
                                                                poster4 = null;
                                                            }
                                                            list2.add(new Season(str36, iIntValue5, null, poster4, null, listO0, 20, null));
                                                        }
                                                        if (list2.size() > 1) {
                                                            nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$2
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.Comparator
                                                                public final int compare(T t, T t2) {
                                                                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                                }
                                                            });
                                                        }
                                                    } else {
                                                        size5 = f11VarA5.size();
                                                        i8 = 0;
                                                        while (i8 < size5) {
                                                            Object obj8 = f11VarA5.get(i8);
                                                            i8++;
                                                            String strH9 = ((c11) obj8).h("data-season");
                                                            xv1.e(strH9, str11);
                                                            numK2 = j24.k(strH9);
                                                            if (numK2 != null) {
                                                                int iIntValue6 = numK2.intValue();
                                                                String str37 = str19 + str10 + iIntValue6;
                                                                j21 j21Var = j21.R;
                                                                if (tvShow2 != null) {
                                                                    poster3 = null;
                                                                } else {
                                                                    poster3 = null;
                                                                }
                                                                list2.add(new Season(str37, iIntValue6, null, poster3, null, j21Var, 20, null));
                                                            }
                                                        }
                                                        if (list2.size() > 1) {
                                                            nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$1
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.Comparator
                                                                public final int compare(T t, T t2) {
                                                                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                                }
                                                            });
                                                        }
                                                        str25 = str18;
                                                        str26 = str6;
                                                        bx0Var2 = bx0Var2;
                                                        str13 = str12;
                                                        i3 = 0;
                                                    }
                                                    list = list2;
                                                    str16 = str19;
                                                    tvShow = tvShow2;
                                                    str15 = str25;
                                                    str14 = str26;
                                                    bx0Var = bx0Var2;
                                                }
                                                return tk0Var2;
                                            } catch (Exception e) {
                                                e = e;
                                                str13 = str12;
                                                i3 = 0;
                                                tvShow2 = tvShow;
                                                str18 = strNormalizeUrl;
                                                str19 = str7;
                                                list2 = arrayList;
                                                bx0Var2 = bx0Var;
                                                sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                list = list2;
                                                str15 = str18;
                                                str14 = str6;
                                                str16 = str19;
                                                bx0Var = bx0Var2;
                                                tvShow = tvShow2;
                                                if (tvShow != null) {
                                                    c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                    if (c11VarB2 != null) {
                                                    }
                                                    str20 = null;
                                                } else {
                                                    c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                    if (c11VarB2 != null) {
                                                    }
                                                    str20 = null;
                                                }
                                                if (tvShow != null) {
                                                    str21 = null;
                                                } else {
                                                    str21 = null;
                                                }
                                                if (tvShow != null) {
                                                    runtime = tvShow.getRuntime();
                                                } else {
                                                    runtime = null;
                                                }
                                                if (tvShow == null) {
                                                }
                                                if (tvShow != null) {
                                                    c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                    if (c11VarB4 != null) {
                                                    }
                                                    d = null;
                                                } else {
                                                    c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                    if (c11VarB4 != null) {
                                                    }
                                                    d = null;
                                                }
                                                if (tvShow != null) {
                                                    banner = tvShow.getBanner();
                                                } else {
                                                    banner = null;
                                                }
                                                if (tvShow != null) {
                                                    imdbId = tvShow.getImdbId();
                                                } else {
                                                    imdbId = null;
                                                }
                                                if (tvShow != null) {
                                                    f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                    str23 = str9;
                                                    xv1.e(f11VarA3, str23);
                                                    arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                    size3 = f11VarA3.size();
                                                    i6 = i3;
                                                    while (i6 < size3) {
                                                        Object obj9 = f11VarA3.get(i6);
                                                        i6++;
                                                        c11 c11Var4 = (c11) obj9;
                                                        String strH10 = c11Var4.h(str13);
                                                        xv1.e(strH10, str11);
                                                        String strD7 = c11Var4.d0();
                                                        xv1.e(strD7, str8);
                                                        arrayList2.add(new Genre(strH10, c24.p0(strD7).toString(), null, 4, null));
                                                    }
                                                    list3 = arrayList2;
                                                } else {
                                                    f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                    str23 = str9;
                                                    xv1.e(f11VarA3, str23);
                                                    arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                    size3 = f11VarA3.size();
                                                    i6 = i3;
                                                    while (i6 < size3) {
                                                        Object obj10 = f11VarA3.get(i6);
                                                        i6++;
                                                        c11 c11Var5 = (c11) obj10;
                                                        String strH11 = c11Var5.h(str13);
                                                        xv1.e(strH11, str11);
                                                        String strD8 = c11Var5.d0();
                                                        xv1.e(strD8, str8);
                                                        arrayList2.add(new Genre(strH11, c24.p0(strD8).toString(), null, 4, null));
                                                    }
                                                    list3 = arrayList2;
                                                }
                                                str24 = str8;
                                                f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                                xv1.e(f11VarA4, str23);
                                                arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                                size4 = f11VarA4.size();
                                                i7 = i3;
                                                while (i7 < size4) {
                                                    Object obj11 = f11VarA4.get(i7);
                                                    i7++;
                                                    c11 c11Var6 = (c11) obj11;
                                                    String strO = cd2.o(c11Var6, str13, str11);
                                                    String strM2 = t00.m(c11Var6, str24);
                                                    if (tvShow != null) {
                                                        people = null;
                                                    } else {
                                                        people = null;
                                                    }
                                                    if (people != null) {
                                                        image = people.getImage();
                                                    } else {
                                                        image = null;
                                                    }
                                                    arrayList3.add(new People(strO, strM2, image, null, null, null, null, null, 248, null));
                                                }
                                                return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                            }
                                        }
                                        if (tvShow != null) {
                                            c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                            if (c11VarB2 != null) {
                                            }
                                            str20 = null;
                                        } else {
                                            c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                            if (c11VarB2 != null) {
                                            }
                                            str20 = null;
                                        }
                                        if (tvShow != null) {
                                            str21 = null;
                                        } else {
                                            str21 = null;
                                        }
                                        if (tvShow != null) {
                                            runtime = tvShow.getRuntime();
                                        } else {
                                            runtime = null;
                                        }
                                        if (tvShow == null) {
                                        }
                                        if (tvShow != null) {
                                            c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                            if (c11VarB4 != null) {
                                            }
                                            d = null;
                                        } else {
                                            c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                            if (c11VarB4 != null) {
                                            }
                                            d = null;
                                        }
                                        if (tvShow != null) {
                                            banner = tvShow.getBanner();
                                        } else {
                                            banner = null;
                                        }
                                        if (tvShow != null) {
                                            imdbId = tvShow.getImdbId();
                                        } else {
                                            imdbId = null;
                                        }
                                        if (tvShow != null) {
                                            f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                            str23 = str9;
                                            xv1.e(f11VarA3, str23);
                                            arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                            size3 = f11VarA3.size();
                                            i6 = i3;
                                            while (i6 < size3) {
                                                Object obj12 = f11VarA3.get(i6);
                                                i6++;
                                                c11 c11Var7 = (c11) obj12;
                                                String strH12 = c11Var7.h(str13);
                                                xv1.e(strH12, str11);
                                                String strD9 = c11Var7.d0();
                                                xv1.e(strD9, str8);
                                                arrayList2.add(new Genre(strH12, c24.p0(strD9).toString(), null, 4, null));
                                            }
                                            list3 = arrayList2;
                                        } else {
                                            f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                            str23 = str9;
                                            xv1.e(f11VarA3, str23);
                                            arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                            size3 = f11VarA3.size();
                                            i6 = i3;
                                            while (i6 < size3) {
                                                Object obj13 = f11VarA3.get(i6);
                                                i6++;
                                                c11 c11Var8 = (c11) obj13;
                                                String strH13 = c11Var8.h(str13);
                                                xv1.e(strH13, str11);
                                                String strD10 = c11Var8.d0();
                                                xv1.e(strD10, str8);
                                                arrayList2.add(new Genre(strH13, c24.p0(strD10).toString(), null, 4, null));
                                            }
                                            list3 = arrayList2;
                                        }
                                        str24 = str8;
                                        f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                        xv1.e(f11VarA4, str23);
                                        arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                        size4 = f11VarA4.size();
                                        i7 = i3;
                                        while (i7 < size4) {
                                            Object obj14 = f11VarA4.get(i7);
                                            i7++;
                                            c11 c11Var9 = (c11) obj14;
                                            String strO2 = cd2.o(c11Var9, str13, str11);
                                            String strM3 = t00.m(c11Var9, str24);
                                            if (tvShow != null) {
                                                people = null;
                                            } else {
                                                people = null;
                                            }
                                            if (people != null) {
                                                image = people.getImage();
                                            } else {
                                                image = null;
                                            }
                                            arrayList3.add(new People(strO2, strM3, image, null, null, null, null, null, 248, null));
                                        }
                                        return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                    }
                                    str13 = str12;
                                    i3 = 0;
                                    str14 = str6;
                                    str15 = strNormalizeUrl;
                                    str16 = str7;
                                    list = arrayList;
                                    if (tvShow != null) {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    } else {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    }
                                    if (tvShow != null) {
                                        str21 = null;
                                    } else {
                                        str21 = null;
                                    }
                                    if (tvShow != null) {
                                        runtime = tvShow.getRuntime();
                                    } else {
                                        runtime = null;
                                    }
                                    if (tvShow == null) {
                                    }
                                    if (tvShow != null) {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    } else {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    }
                                    if (tvShow != null) {
                                        banner = tvShow.getBanner();
                                    } else {
                                        banner = null;
                                    }
                                    if (tvShow != null) {
                                        imdbId = tvShow.getImdbId();
                                    } else {
                                        imdbId = null;
                                    }
                                    if (tvShow != null) {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj15 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var10 = (c11) obj15;
                                            String strH14 = c11Var10.h(str13);
                                            xv1.e(strH14, str11);
                                            String strD11 = c11Var10.d0();
                                            xv1.e(strD11, str8);
                                            arrayList2.add(new Genre(strH14, c24.p0(strD11).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    } else {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj16 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var11 = (c11) obj16;
                                            String strH15 = c11Var11.h(str13);
                                            xv1.e(strH15, str11);
                                            String strD12 = c11Var11.d0();
                                            xv1.e(strD12, str8);
                                            arrayList2.add(new Genre(strH15, c24.p0(strD12).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    }
                                    str24 = str8;
                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                    xv1.e(f11VarA4, str23);
                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                    size4 = f11VarA4.size();
                                    i7 = i3;
                                    while (i7 < size4) {
                                        Object obj17 = f11VarA4.get(i7);
                                        i7++;
                                        c11 c11Var12 = (c11) obj17;
                                        String strO3 = cd2.o(c11Var12, str13, str11);
                                        String strM4 = t00.m(c11Var12, str24);
                                        if (tvShow != null) {
                                            people = null;
                                        } else {
                                            people = null;
                                        }
                                        if (people != null) {
                                            image = people.getImage();
                                        } else {
                                            image = null;
                                        }
                                        arrayList3.add(new People(strO3, strM4, image, null, null, null, null, null, 248, null));
                                    }
                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                }
                                if (i12 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                list2 = (List) c00222.L$5;
                                str18 = (String) c00222.L$4;
                                tvShow2 = (TvShow) c00222.L$3;
                                str6 = (String) c00222.L$2;
                                bx0Var2 = (bx0) c00222.L$1;
                                str19 = (String) c00222.L$0;
                                try {
                                    o56.d(obj2);
                                    page = obj2;
                                    str8 = "text(...)";
                                    str12 = "href";
                                    str10 = "#season-";
                                    str9 = "select(...)";
                                    str11 = "attr(...)";
                                    try {
                                        bx0Var3 = (bx0) page;
                                        f11VarA5 = bx0Var3.a0(".ep-season-tab");
                                        xv1.c(f11VarA5);
                                        if (f11VarA5.isEmpty()) {
                                            try {
                                                size5 = f11VarA5.size();
                                                i8 = 0;
                                                while (i8 < size5) {
                                                    Object obj18 = f11VarA5.get(i8);
                                                    i8++;
                                                    String strH16 = ((c11) obj18).h("data-season");
                                                    xv1.e(strH16, str11);
                                                    numK2 = j24.k(strH16);
                                                    if (numK2 != null) {
                                                        int iIntValue7 = numK2.intValue();
                                                        String str38 = str19 + str10 + iIntValue7;
                                                        j21 j21Var2 = j21.R;
                                                        if (tvShow2 != null || (seasons2 = tvShow2.getSeasons()) == null) {
                                                            poster3 = null;
                                                        } else {
                                                            Iterator<T> it3 = seasons2.iterator();
                                                            do {
                                                                if (!it3.hasNext()) {
                                                                    next3 = null;
                                                                    break;
                                                                }
                                                                next3 = it3.next();
                                                            } while (((Season) next3).getNumber() != iIntValue7);
                                                            Season season2 = (Season) next3;
                                                            if (season2 != null) {
                                                                poster3 = season2.getPoster();
                                                            } else {
                                                                poster3 = null;
                                                            }
                                                        }
                                                        list2.add(new Season(str38, iIntValue7, null, poster3, null, j21Var2, 20, null));
                                                    }
                                                }
                                                if (list2.size() > 1) {
                                                    nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$1
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                        }
                                                    });
                                                }
                                                str25 = str18;
                                                str26 = str6;
                                                bx0Var2 = bx0Var2;
                                                str13 = str12;
                                                i3 = 0;
                                            } catch (Exception e2) {
                                                e = e2;
                                                str13 = str12;
                                                i3 = 0;
                                                sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                list = list2;
                                                str15 = str18;
                                                str14 = str6;
                                                str16 = str19;
                                                bx0Var = bx0Var2;
                                                tvShow = tvShow2;
                                            }
                                        } else {
                                            f11VarA6 = bx0Var3.a0("#episodesList a.ep-item");
                                            xv1.c(f11VarA6);
                                            arrayList4 = new ArrayList();
                                            size6 = f11VarA6.size();
                                            i9 = 0;
                                            while (i9 < size6) {
                                                Object obj19 = f11VarA6.get(i9);
                                                i9++;
                                                c11Var = (c11) obj19;
                                                f11 f11Var5 = f11VarA6;
                                                str13 = str12;
                                                try {
                                                    String strH17 = c11Var.h(str13);
                                                    xv1.c(strH17);
                                                    str25 = str18;
                                                    str26 = str6;
                                                    try {
                                                        char[] cArr2 = new char[1];
                                                        i3 = 0;
                                                        try {
                                                            cArr2[0] = '/';
                                                            try {
                                                                try {
                                                                    listZ = c24.Z(c24.q0(strH17, cArr2), new char[]{'/'}, 6);
                                                                    if (listZ.size() < 3 && (numK3 = j24.k((String) listZ.get(1))) != null) {
                                                                        iIntValue3 = numK3.intValue();
                                                                        numK4 = j24.k((String) listZ.get(2));
                                                                        if (numK4 != null) {
                                                                            int iIntValue8 = numK4.intValue();
                                                                            c11VarB5 = c11Var.b0(".ep-name");
                                                                            if (c11VarB5 != null) {
                                                                                try {
                                                                                    strD3 = c11VarB5.d0();
                                                                                    if (strD3 != null) {
                                                                                        string3 = c24.p0(strD3).toString();
                                                                                    } else {
                                                                                        string3 = null;
                                                                                    }
                                                                                } catch (Exception e3) {
                                                                                    e = e3;
                                                                                    str18 = str25;
                                                                                    str6 = str26;
                                                                                    sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                                                    list = list2;
                                                                                    str15 = str18;
                                                                                    str14 = str6;
                                                                                    str16 = str19;
                                                                                    bx0Var = bx0Var2;
                                                                                    tvShow = tvShow2;
                                                                                    if (tvShow != null) {
                                                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                                        if (c11VarB2 != null) {
                                                                                        }
                                                                                        str20 = null;
                                                                                    } else {
                                                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                                        if (c11VarB2 != null) {
                                                                                        }
                                                                                        str20 = null;
                                                                                    }
                                                                                    if (tvShow != null) {
                                                                                        str21 = null;
                                                                                    } else {
                                                                                        str21 = null;
                                                                                    }
                                                                                    if (tvShow != null) {
                                                                                        runtime = tvShow.getRuntime();
                                                                                    } else {
                                                                                        runtime = null;
                                                                                    }
                                                                                    str22 = tvShow == null ? null : null;
                                                                                    if (tvShow != null) {
                                                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                                        if (c11VarB4 != null) {
                                                                                        }
                                                                                        d = null;
                                                                                    } else {
                                                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                                        if (c11VarB4 != null) {
                                                                                        }
                                                                                        d = null;
                                                                                    }
                                                                                    if (tvShow != null) {
                                                                                        banner = tvShow.getBanner();
                                                                                    } else {
                                                                                        banner = null;
                                                                                    }
                                                                                    if (tvShow != null) {
                                                                                        imdbId = tvShow.getImdbId();
                                                                                    } else {
                                                                                        imdbId = null;
                                                                                    }
                                                                                    if (tvShow != null) {
                                                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                                        str23 = str9;
                                                                                        xv1.e(f11VarA3, str23);
                                                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                                        size3 = f11VarA3.size();
                                                                                        i6 = i3;
                                                                                        while (i6 < size3) {
                                                                                            Object obj110 = f11VarA3.get(i6);
                                                                                            i6++;
                                                                                            c11 c11Var13 = (c11) obj110;
                                                                                            String strH18 = c11Var13.h(str13);
                                                                                            xv1.e(strH18, str11);
                                                                                            String strD13 = c11Var13.d0();
                                                                                            xv1.e(strD13, str8);
                                                                                            arrayList2.add(new Genre(strH18, c24.p0(strD13).toString(), null, 4, null));
                                                                                        }
                                                                                        list3 = arrayList2;
                                                                                    } else {
                                                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                                        str23 = str9;
                                                                                        xv1.e(f11VarA3, str23);
                                                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                                        size3 = f11VarA3.size();
                                                                                        i6 = i3;
                                                                                        while (i6 < size3) {
                                                                                            Object obj111 = f11VarA3.get(i6);
                                                                                            i6++;
                                                                                            c11 c11Var14 = (c11) obj111;
                                                                                            String strH19 = c11Var14.h(str13);
                                                                                            xv1.e(strH19, str11);
                                                                                            String strD14 = c11Var14.d0();
                                                                                            xv1.e(strD14, str8);
                                                                                            arrayList2.add(new Genre(strH19, c24.p0(strD14).toString(), null, 4, null));
                                                                                        }
                                                                                        list3 = arrayList2;
                                                                                    }
                                                                                    str24 = str8;
                                                                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                                                                    xv1.e(f11VarA4, str23);
                                                                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                                                                    size4 = f11VarA4.size();
                                                                                    i7 = i3;
                                                                                    while (i7 < size4) {
                                                                                        Object obj112 = f11VarA4.get(i7);
                                                                                        i7++;
                                                                                        c11 c11Var15 = (c11) obj112;
                                                                                        String strO4 = cd2.o(c11Var15, str13, str11);
                                                                                        String strM5 = t00.m(c11Var15, str24);
                                                                                        if (tvShow != null) {
                                                                                            people = null;
                                                                                        } else {
                                                                                            people = null;
                                                                                        }
                                                                                        if (people != null) {
                                                                                            image = people.getImage();
                                                                                        } else {
                                                                                            image = null;
                                                                                        }
                                                                                        arrayList3.add(new People(strO4, strM5, image, null, null, null, null, null, 248, null));
                                                                                    }
                                                                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                                                                }
                                                                            } else {
                                                                                string3 = null;
                                                                            }
                                                                            c11VarB6 = c11Var.b0(".ep-plot");
                                                                            if (c11VarB6 != null || (strD4 = c11VarB6.d0()) == null) {
                                                                                string4 = null;
                                                                            } else {
                                                                                string4 = c24.p0(strD4).toString();
                                                                            }
                                                                            c11VarB7 = c11Var.b0("img.ep-thumb");
                                                                            if (c11VarB7 != null) {
                                                                                strH4 = c11VarB7.h("src");
                                                                            } else {
                                                                                strH4 = null;
                                                                            }
                                                                            vk4Var = new vk4(new Integer(iIntValue3), new Integer(iIntValue8), new Episode(str19 + "#s" + iIntValue3 + "e" + iIntValue8, iIntValue8, string3, null, strH4, string4, null, null, 200, null));
                                                                        } else {
                                                                            vk4Var = null;
                                                                        }
                                                                    } else {
                                                                        vk4Var = null;
                                                                    }
                                                                    if (vk4Var != null) {
                                                                        try {
                                                                            arrayList4.add(vk4Var);
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            str18 = str25;
                                                                            str6 = str26;
                                                                            bx0Var2 = bx0Var2;
                                                                            sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                                            list = list2;
                                                                            str15 = str18;
                                                                            str14 = str6;
                                                                            str16 = str19;
                                                                            bx0Var = bx0Var2;
                                                                            tvShow = tvShow2;
                                                                            if (tvShow != null) {
                                                                                c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                                if (c11VarB2 != null) {
                                                                                }
                                                                                str20 = null;
                                                                            } else {
                                                                                c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                                if (c11VarB2 != null) {
                                                                                }
                                                                                str20 = null;
                                                                            }
                                                                            if (tvShow != null) {
                                                                                str21 = null;
                                                                            } else {
                                                                                str21 = null;
                                                                            }
                                                                            if (tvShow != null) {
                                                                                runtime = tvShow.getRuntime();
                                                                            } else {
                                                                                runtime = null;
                                                                            }
                                                                            if (tvShow == null) {
                                                                            }
                                                                            if (tvShow != null) {
                                                                                c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                                if (c11VarB4 != null) {
                                                                                }
                                                                                d = null;
                                                                            } else {
                                                                                c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                                if (c11VarB4 != null) {
                                                                                }
                                                                                d = null;
                                                                            }
                                                                            if (tvShow != null) {
                                                                                banner = tvShow.getBanner();
                                                                            } else {
                                                                                banner = null;
                                                                            }
                                                                            if (tvShow != null) {
                                                                                imdbId = tvShow.getImdbId();
                                                                            } else {
                                                                                imdbId = null;
                                                                            }
                                                                            if (tvShow != null) {
                                                                                f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                                str23 = str9;
                                                                                xv1.e(f11VarA3, str23);
                                                                                arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                                size3 = f11VarA3.size();
                                                                                i6 = i3;
                                                                                while (i6 < size3) {
                                                                                    Object obj113 = f11VarA3.get(i6);
                                                                                    i6++;
                                                                                    c11 c11Var16 = (c11) obj113;
                                                                                    String strH110 = c11Var16.h(str13);
                                                                                    xv1.e(strH110, str11);
                                                                                    String strD15 = c11Var16.d0();
                                                                                    xv1.e(strD15, str8);
                                                                                    arrayList2.add(new Genre(strH110, c24.p0(strD15).toString(), null, 4, null));
                                                                                }
                                                                                list3 = arrayList2;
                                                                            } else {
                                                                                f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                                str23 = str9;
                                                                                xv1.e(f11VarA3, str23);
                                                                                arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                                size3 = f11VarA3.size();
                                                                                i6 = i3;
                                                                                while (i6 < size3) {
                                                                                    Object obj114 = f11VarA3.get(i6);
                                                                                    i6++;
                                                                                    c11 c11Var17 = (c11) obj114;
                                                                                    String strH111 = c11Var17.h(str13);
                                                                                    xv1.e(strH111, str11);
                                                                                    String strD16 = c11Var17.d0();
                                                                                    xv1.e(strD16, str8);
                                                                                    arrayList2.add(new Genre(strH111, c24.p0(strD16).toString(), null, 4, null));
                                                                                }
                                                                                list3 = arrayList2;
                                                                            }
                                                                            str24 = str8;
                                                                            f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                                                            xv1.e(f11VarA4, str23);
                                                                            arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                                                            size4 = f11VarA4.size();
                                                                            i7 = i3;
                                                                            while (i7 < size4) {
                                                                                Object obj115 = f11VarA4.get(i7);
                                                                                i7++;
                                                                                c11 c11Var18 = (c11) obj115;
                                                                                String strO5 = cd2.o(c11Var18, str13, str11);
                                                                                String strM6 = t00.m(c11Var18, str24);
                                                                                if (tvShow != null) {
                                                                                    people = null;
                                                                                } else {
                                                                                    people = null;
                                                                                }
                                                                                if (people != null) {
                                                                                    image = people.getImage();
                                                                                } else {
                                                                                    image = null;
                                                                                }
                                                                                arrayList3.add(new People(strO5, strM6, image, null, null, null, null, null, 248, null));
                                                                            }
                                                                            return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                                                        }
                                                                    }
                                                                    f11VarA6 = f11Var5;
                                                                    str18 = str25;
                                                                    str6 = str26;
                                                                    size6 = size6;
                                                                    bx0Var2 = bx0Var2;
                                                                    str12 = str13;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    bx0Var2 = bx0Var2;
                                                                    str18 = str25;
                                                                    str6 = str26;
                                                                    bx0Var2 = bx0Var2;
                                                                    sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                                    list = list2;
                                                                    str15 = str18;
                                                                    str14 = str6;
                                                                    str16 = str19;
                                                                    bx0Var = bx0Var2;
                                                                    tvShow = tvShow2;
                                                                    if (tvShow != null) {
                                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                        if (c11VarB2 != null) {
                                                                        }
                                                                        str20 = null;
                                                                    } else {
                                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                                        if (c11VarB2 != null) {
                                                                        }
                                                                        str20 = null;
                                                                    }
                                                                    if (tvShow != null) {
                                                                        str21 = null;
                                                                    } else {
                                                                        str21 = null;
                                                                    }
                                                                    if (tvShow != null) {
                                                                        runtime = tvShow.getRuntime();
                                                                    } else {
                                                                        runtime = null;
                                                                    }
                                                                    if (tvShow == null) {
                                                                    }
                                                                    if (tvShow != null) {
                                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                        if (c11VarB4 != null) {
                                                                        }
                                                                        d = null;
                                                                    } else {
                                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                                        if (c11VarB4 != null) {
                                                                        }
                                                                        d = null;
                                                                    }
                                                                    if (tvShow != null) {
                                                                        banner = tvShow.getBanner();
                                                                    } else {
                                                                        banner = null;
                                                                    }
                                                                    if (tvShow != null) {
                                                                        imdbId = tvShow.getImdbId();
                                                                    } else {
                                                                        imdbId = null;
                                                                    }
                                                                    if (tvShow != null) {
                                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                        str23 = str9;
                                                                        xv1.e(f11VarA3, str23);
                                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                        size3 = f11VarA3.size();
                                                                        i6 = i3;
                                                                        while (i6 < size3) {
                                                                            Object obj116 = f11VarA3.get(i6);
                                                                            i6++;
                                                                            c11 c11Var19 = (c11) obj116;
                                                                            String strH112 = c11Var19.h(str13);
                                                                            xv1.e(strH112, str11);
                                                                            String strD17 = c11Var19.d0();
                                                                            xv1.e(strD17, str8);
                                                                            arrayList2.add(new Genre(strH112, c24.p0(strD17).toString(), null, 4, null));
                                                                        }
                                                                        list3 = arrayList2;
                                                                    } else {
                                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                                        str23 = str9;
                                                                        xv1.e(f11VarA3, str23);
                                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                                        size3 = f11VarA3.size();
                                                                        i6 = i3;
                                                                        while (i6 < size3) {
                                                                            Object obj117 = f11VarA3.get(i6);
                                                                            i6++;
                                                                            c11 c11Var110 = (c11) obj117;
                                                                            String strH113 = c11Var110.h(str13);
                                                                            xv1.e(strH113, str11);
                                                                            String strD18 = c11Var110.d0();
                                                                            xv1.e(strD18, str8);
                                                                            arrayList2.add(new Genre(strH113, c24.p0(strD18).toString(), null, 4, null));
                                                                        }
                                                                        list3 = arrayList2;
                                                                    }
                                                                    str24 = str8;
                                                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                                                    xv1.e(f11VarA4, str23);
                                                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                                                    size4 = f11VarA4.size();
                                                                    i7 = i3;
                                                                    while (i7 < size4) {
                                                                        Object obj118 = f11VarA4.get(i7);
                                                                        i7++;
                                                                        c11 c11Var111 = (c11) obj118;
                                                                        String strO6 = cd2.o(c11Var111, str13, str11);
                                                                        String strM7 = t00.m(c11Var111, str24);
                                                                        if (tvShow != null) {
                                                                            people = null;
                                                                        } else {
                                                                            people = null;
                                                                        }
                                                                        if (people != null) {
                                                                            image = people.getImage();
                                                                        } else {
                                                                            image = null;
                                                                        }
                                                                        arrayList3.add(new People(strO6, strM7, image, null, null, null, null, null, 248, null));
                                                                    }
                                                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        i3 = 0;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    i3 = 0;
                                                    sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                                    list = list2;
                                                    str15 = str18;
                                                    str14 = str6;
                                                    str16 = str19;
                                                    bx0Var = bx0Var2;
                                                    tvShow = tvShow2;
                                                    if (tvShow != null) {
                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                        if (c11VarB2 != null) {
                                                        }
                                                        str20 = null;
                                                    } else {
                                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                                        if (c11VarB2 != null) {
                                                        }
                                                        str20 = null;
                                                    }
                                                    if (tvShow != null) {
                                                        str21 = null;
                                                    } else {
                                                        str21 = null;
                                                    }
                                                    if (tvShow != null) {
                                                        runtime = tvShow.getRuntime();
                                                    } else {
                                                        runtime = null;
                                                    }
                                                    if (tvShow == null) {
                                                    }
                                                    if (tvShow != null) {
                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                        if (c11VarB4 != null) {
                                                        }
                                                        d = null;
                                                    } else {
                                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                                        if (c11VarB4 != null) {
                                                        }
                                                        d = null;
                                                    }
                                                    if (tvShow != null) {
                                                        banner = tvShow.getBanner();
                                                    } else {
                                                        banner = null;
                                                    }
                                                    if (tvShow != null) {
                                                        imdbId = tvShow.getImdbId();
                                                    } else {
                                                        imdbId = null;
                                                    }
                                                    if (tvShow != null) {
                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                        str23 = str9;
                                                        xv1.e(f11VarA3, str23);
                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                        size3 = f11VarA3.size();
                                                        i6 = i3;
                                                        while (i6 < size3) {
                                                            Object obj119 = f11VarA3.get(i6);
                                                            i6++;
                                                            c11 c11Var112 = (c11) obj119;
                                                            String strH114 = c11Var112.h(str13);
                                                            xv1.e(strH114, str11);
                                                            String strD19 = c11Var112.d0();
                                                            xv1.e(strD19, str8);
                                                            arrayList2.add(new Genre(strH114, c24.p0(strD19).toString(), null, 4, null));
                                                        }
                                                        list3 = arrayList2;
                                                    } else {
                                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                                        str23 = str9;
                                                        xv1.e(f11VarA3, str23);
                                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                                        size3 = f11VarA3.size();
                                                        i6 = i3;
                                                        while (i6 < size3) {
                                                            Object obj1110 = f11VarA3.get(i6);
                                                            i6++;
                                                            c11 c11Var113 = (c11) obj1110;
                                                            String strH115 = c11Var113.h(str13);
                                                            xv1.e(strH115, str11);
                                                            String strD110 = c11Var113.d0();
                                                            xv1.e(strD110, str8);
                                                            arrayList2.add(new Genre(strH115, c24.p0(strD110).toString(), null, 4, null));
                                                        }
                                                        list3 = arrayList2;
                                                    }
                                                    str24 = str8;
                                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                                    xv1.e(f11VarA4, str23);
                                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                                    size4 = f11VarA4.size();
                                                    i7 = i3;
                                                    while (i7 < size4) {
                                                        Object obj1111 = f11VarA4.get(i7);
                                                        i7++;
                                                        c11 c11Var114 = (c11) obj1111;
                                                        String strO7 = cd2.o(c11Var114, str13, str11);
                                                        String strM8 = t00.m(c11Var114, str24);
                                                        if (tvShow != null) {
                                                            people = null;
                                                        } else {
                                                            people = null;
                                                        }
                                                        if (people != null) {
                                                            image = people.getImage();
                                                        } else {
                                                            image = null;
                                                        }
                                                        arrayList3.add(new People(strO7, strM8, image, null, null, null, null, null, 248, null));
                                                    }
                                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                                }
                                            }
                                            str25 = str18;
                                            str26 = str6;
                                            bx0Var2 = bx0Var2;
                                            str13 = str12;
                                            i3 = 0;
                                            linkedHashMap = new LinkedHashMap();
                                            size7 = arrayList4.size();
                                            i10 = 0;
                                            while (i10 < size7) {
                                                Object obj20 = arrayList4.get(i10);
                                                i10++;
                                                num = new Integer(((Number) ((vk4) obj20).R).intValue());
                                                arrayList6 = linkedHashMap.get(num);
                                                if (arrayList6 == null) {
                                                    arrayList6 = new ArrayList();
                                                    linkedHashMap.put(num, arrayList6);
                                                }
                                                ((List) arrayList6).add(obj20);
                                            }
                                            while (r1.hasNext()) {
                                                int iIntValue9 = ((Number) entry.getKey()).intValue();
                                                List list5 = (List) entry.getValue();
                                                String str39 = str19 + str10 + iIntValue9;
                                                arrayList5 = new ArrayList(kc0.B(list5, 10));
                                                it = list5.iterator();
                                                while (it.hasNext()) {
                                                    arrayList5.add((Episode) ((vk4) it.next()).T);
                                                }
                                                List listO1 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$lambda$31$$inlined$sortedBy$1
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // java.util.Comparator
                                                    public final int compare(T t, T t2) {
                                                        return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                                    }
                                                }, arrayList5);
                                                if (tvShow2 != null || (seasons3 = tvShow2.getSeasons()) == null) {
                                                    poster4 = null;
                                                } else {
                                                    Iterator<T> it4 = seasons3.iterator();
                                                    do {
                                                        if (!it4.hasNext()) {
                                                            next4 = null;
                                                            break;
                                                        }
                                                        next4 = it4.next();
                                                    } while (((Season) next4).getNumber() != iIntValue9);
                                                    Season season3 = (Season) next4;
                                                    if (season3 != null) {
                                                        poster4 = season3.getPoster();
                                                    } else {
                                                        poster4 = null;
                                                    }
                                                }
                                                list2.add(new Season(str39, iIntValue9, null, poster4, null, listO1, 20, null));
                                            }
                                            if (list2.size() > 1) {
                                                nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$2
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // java.util.Comparator
                                                    public final int compare(T t, T t2) {
                                                        return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                    }
                                                });
                                            }
                                        }
                                        list = list2;
                                        str16 = str19;
                                        tvShow = tvShow2;
                                        str15 = str25;
                                        str14 = str26;
                                        bx0Var = bx0Var2;
                                    } catch (Exception e10) {
                                        e = e10;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    str8 = "text(...)";
                                    str11 = "attr(...)";
                                    str9 = "select(...)";
                                    i3 = 0;
                                    str13 = "href";
                                    sc0.r("Error fetching VidxGo episodes: ", e.getMessage(), "Altadefinizione01");
                                    list = list2;
                                    str15 = str18;
                                    str14 = str6;
                                    str16 = str19;
                                    bx0Var = bx0Var2;
                                    tvShow = tvShow2;
                                    if (tvShow != null) {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    } else {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    }
                                    if (tvShow != null) {
                                        str21 = null;
                                    } else {
                                        str21 = null;
                                    }
                                    if (tvShow != null) {
                                        runtime = tvShow.getRuntime();
                                    } else {
                                        runtime = null;
                                    }
                                    if (tvShow == null) {
                                    }
                                    if (tvShow != null) {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    } else {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    }
                                    if (tvShow != null) {
                                        banner = tvShow.getBanner();
                                    } else {
                                        banner = null;
                                    }
                                    if (tvShow != null) {
                                        imdbId = tvShow.getImdbId();
                                    } else {
                                        imdbId = null;
                                    }
                                    if (tvShow != null) {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj1112 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var115 = (c11) obj1112;
                                            String strH116 = c11Var115.h(str13);
                                            xv1.e(strH116, str11);
                                            String strD111 = c11Var115.d0();
                                            xv1.e(strD111, str8);
                                            arrayList2.add(new Genre(strH116, c24.p0(strD111).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    } else {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj1113 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var116 = (c11) obj1113;
                                            String strH117 = c11Var116.h(str13);
                                            xv1.e(strH117, str11);
                                            String strD112 = c11Var116.d0();
                                            xv1.e(strD112, str8);
                                            arrayList2.add(new Genre(strH117, c24.p0(strD112).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    }
                                    str24 = str8;
                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                    xv1.e(f11VarA4, str23);
                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                    size4 = f11VarA4.size();
                                    i7 = i3;
                                    while (i7 < size4) {
                                        Object obj1114 = f11VarA4.get(i7);
                                        i7++;
                                        c11 c11Var117 = (c11) obj1114;
                                        String strO8 = cd2.o(c11Var117, str13, str11);
                                        String strM9 = t00.m(c11Var117, str24);
                                        if (tvShow != null) {
                                            people = null;
                                        } else {
                                            people = null;
                                        }
                                        if (people != null) {
                                            image = people.getImage();
                                        } else {
                                            image = null;
                                        }
                                        arrayList3.add(new People(strO8, strM9, image, null, null, null, null, null, 248, null));
                                    }
                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                }
                                if (tvShow != null || (string = tvShow.getOverview()) == null) {
                                    c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                    if (c11VarB2 != null || (strX = c11VarB2.X()) == null) {
                                        str20 = null;
                                    } else {
                                        String string5 = c24.p0(strX).toString();
                                        str20 = string5;
                                    }
                                } else {
                                    str20 = string5;
                                }
                                if (tvShow != null || (released = tvShow.getReleased()) == null) {
                                    str21 = null;
                                } else {
                                    str21 = released.get(1) + "-" + (released.get(2) + 1) + "-" + released.get(5);
                                }
                                if (tvShow != null) {
                                    runtime = tvShow.getRuntime();
                                } else {
                                    runtime = null;
                                }
                                if ((tvShow == null && (strH3 = tvShow.getTrailer()) != null) || ((c11VarB3 = bx0Var.b0(".btn_trailer a[href]")) != null && (strH3 = c11VarB3.h(str13)) != null && c24.w(strH3, "youtube", true))) {
                                    str22 = strH3;
                                }
                                if (tvShow != null || (dG = tvShow.getRating()) == null) {
                                    c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                    if (c11VarB4 != null || (strD2 = c11VarB4.d0()) == null || (string2 = c24.p0(strD2).toString()) == null) {
                                        d = null;
                                    } else {
                                        Double dG = i24.g(string2);
                                        d = dG;
                                    }
                                } else {
                                    d = dG;
                                }
                                if (tvShow != null) {
                                    banner = tvShow.getBanner();
                                } else {
                                    banner = null;
                                }
                                if (tvShow != null) {
                                    imdbId = tvShow.getImdbId();
                                } else {
                                    imdbId = null;
                                }
                                if (tvShow != null || (genres = tvShow.getGenres()) == null) {
                                    f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                    str23 = str9;
                                    xv1.e(f11VarA3, str23);
                                    arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                    size3 = f11VarA3.size();
                                    i6 = i3;
                                    while (i6 < size3) {
                                        Object obj1115 = f11VarA3.get(i6);
                                        i6++;
                                        c11 c11Var118 = (c11) obj1115;
                                        String strH118 = c11Var118.h(str13);
                                        xv1.e(strH118, str11);
                                        String strD113 = c11Var118.d0();
                                        xv1.e(strD113, str8);
                                        arrayList2.add(new Genre(strH118, c24.p0(strD113).toString(), null, 4, null));
                                    }
                                    list3 = arrayList2;
                                } else {
                                    list3 = genres;
                                    str23 = str9;
                                }
                                str24 = str8;
                                f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                xv1.e(f11VarA4, str23);
                                arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                size4 = f11VarA4.size();
                                i7 = i3;
                                while (i7 < size4) {
                                    Object obj1116 = f11VarA4.get(i7);
                                    i7++;
                                    c11 c11Var119 = (c11) obj1116;
                                    String strO9 = cd2.o(c11Var119, str13, str11);
                                    String strM10 = t00.m(c11Var119, str24);
                                    if (tvShow != null || (cast = tvShow.getCast()) == null) {
                                        people = null;
                                    } else {
                                        Iterator<T> it5 = cast.iterator();
                                        do {
                                            if (!it5.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it5.next();
                                        } while (!k24.n(((People) next2).getName(), strM10));
                                        people = (People) next2;
                                    }
                                    if (people != null) {
                                        image = people.getImage();
                                    } else {
                                        image = null;
                                    }
                                    arrayList3.add(new People(strO9, strM10, image, null, null, null, null, null, 248, null));
                                }
                                return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                            }
                            str5 = (String) c00222.L$1;
                            Altadefinizione01Provider altadefinizione01Provider5 = (Altadefinizione01Provider) c00222.L$0;
                            o56.d(obj2);
                            str3 = "text(...)";
                            str2 = "href";
                            str4 = "attr(...)";
                            i = 2;
                            altadefinizione01Provider = altadefinizione01Provider5;
                            obj = obj2;
                            bx0 bx0Var5 = (bx0) obj;
                            c11 c11VarB8 = bx0Var5.b0("#single .data h1");
                            if (c11VarB8 == null || (strD1 = c11VarB8.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                                c11 c11VarB9 = bx0Var5.b0("meta[property=og:title]");
                                if (c11VarB9 == null || (strH = c11VarB9.h("content")) == null) {
                                    c11 c11VarB10 = bx0Var5.b0("h1,h2,title");
                                    string = (c11VarB10 == null || (strD0 = c11VarB10.d0()) == null) ? null : c24.p0(strD0).toString();
                                    if (string == null) {
                                        string = "";
                                    }
                                } else {
                                    string = c24.p0(strH).toString();
                                }
                            }
                            String string6 = c24.p0(k24.q(k24.q(string, "Streaming Gratis - Serie TV - Altadefinizione01", "", false), " - Serie TV", "", false)).toString();
                            TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                            String language2 = altadefinizione01Provider.getLanguage();
                            c00222.L$0 = altadefinizione01Provider;
                            c00222.L$1 = str5;
                            c00222.L$2 = bx0Var5;
                            c00222.L$3 = string6;
                            c00222.label = i;
                            Altadefinizione01Provider altadefinizione01Provider6 = altadefinizione01Provider;
                            String str40 = str5;
                            str6 = string6;
                            tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils, str6, null, language2, c00222, 2, null);
                            if (tvShow$default != tk0Var2) {
                                altadefinizione01Provider2 = altadefinizione01Provider6;
                                str7 = str40;
                                bx0Var = bx0Var5;
                                tvShow = (TvShow) tvShow$default;
                                if (tvShow != null) {
                                    c11VarB0 = bx0Var.b0(".fix img");
                                    if (c11VarB0 != null) {
                                        strH2 = c11VarB0.h("data-src");
                                    } else {
                                        strH2 = null;
                                    }
                                    strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2 != null ? strH2 : "");
                                } else {
                                    c11VarB0 = bx0Var.b0(".fix img");
                                    if (c11VarB0 != null) {
                                        strH2 = c11VarB0.h("data-src");
                                    } else {
                                        strH2 = null;
                                    }
                                    strNormalizeUrl = altadefinizione01Provider2.normalizeUrl(strH2 != null ? strH2 : "");
                                }
                                arrayList = new ArrayList();
                                f11VarA0 = bx0Var.a0("#tt_holder .tt_season ul li a[data-toggle=tab]");
                                xv1.e(f11VarA0, "select(...)");
                                size = f11VarA0.size();
                                i2 = 0;
                                while (i2 < size) {
                                    Object obj21 = f11VarA0.get(i2);
                                    int i18 = i2 + 1;
                                    c11 c11Var20 = (c11) obj21;
                                    f11 f11Var6 = f11VarA0;
                                    String strH20 = c11Var20.h(str2);
                                    int i19 = size;
                                    String str310 = str4;
                                    xv1.e(strH20, str310);
                                    String strS2 = c24.S(strH20, "#");
                                    String str311 = str28;
                                    String strD20 = c11Var20.d0();
                                    xv1.e(strD20, str3);
                                    numK = j24.k(c24.p0(strD20).toString());
                                    if (numK != null) {
                                        iIntValue = numK.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    String str312 = str2;
                                    ArrayList arrayList8 = new ArrayList();
                                    c11VarB1 = bx0Var.b0("#".concat(strS2));
                                    if (c11VarB1 == null) {
                                    }
                                    String str313 = str3;
                                    String str314 = str27;
                                    String strM11 = cd2.m(iIntValue, str7, str314);
                                    if (tvShow != null) {
                                        poster = null;
                                    } else {
                                        poster = null;
                                    }
                                    arrayList.add(new Season(strM11, iIntValue, null, poster, null, arrayList8, 20, null));
                                    str27 = str314;
                                    f11VarA0 = f11Var6;
                                    str2 = str312;
                                    str28 = str311;
                                    tk0Var2 = tk0Var2;
                                    str3 = str313;
                                    i2 = i18;
                                    str4 = str310;
                                    size = i19;
                                }
                                tk0Var = tk0Var2;
                                str8 = str3;
                                str9 = str28;
                                str10 = str27;
                                str11 = str4;
                                str12 = str2;
                                if (arrayList.isEmpty()) {
                                    f11VarA1 = bx0Var.a0("script");
                                    xv1.c(f11VarA1);
                                    size2 = f11VarA1.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size2) {
                                            str17 = null;
                                            break;
                                        }
                                        Object obj22 = f11VarA1.get(i4);
                                        i4++;
                                        Pattern patternCompile2 = Pattern.compile("var\\s+imdb\\s*=\\s*['\"]tt(\\d+)['\"]");
                                        f11Var = f11VarA1;
                                        xv1.e(patternCompile2, "compile(...)");
                                        String strV2 = ((c11) obj22).V();
                                        xv1.e(strV2, "html(...)");
                                        i5 = size2;
                                        b92VarD = t00.d(patternCompile2, strV2, "matcher(...)", 0, strV2);
                                        if (b92VarD != null) {
                                            str17 = (String) ((z82) b92VarD.a()).get(1);
                                        } else {
                                            str17 = null;
                                        }
                                        if (str17 != null) {
                                            break;
                                            break;
                                        }
                                        f11VarA1 = f11Var;
                                        size2 = i5;
                                    }
                                    if (str17 != null) {
                                        Uri uri2 = Uri.parse(str7);
                                        String str315 = uri2.getScheme() + "://" + uri2.getHost() + "/";
                                        c00222.L$0 = str7;
                                        c00222.L$1 = bx0Var;
                                        c00222.L$2 = str6;
                                        c00222.L$3 = tvShow;
                                        c00222.L$4 = strNormalizeUrl;
                                        c00222.L$5 = arrayList;
                                        c00222.label = 3;
                                        page = service.getPage("https://v.vidxgo.co/" + str17, str315, "iframe", c00222);
                                        tk0Var2 = tk0Var;
                                        if (page != tk0Var2) {
                                            tvShow2 = tvShow;
                                            str18 = strNormalizeUrl;
                                            str19 = str7;
                                            list2 = arrayList;
                                            bx0Var2 = bx0Var;
                                            bx0Var3 = (bx0) page;
                                            f11VarA5 = bx0Var3.a0(".ep-season-tab");
                                            xv1.c(f11VarA5);
                                            if (f11VarA5.isEmpty()) {
                                                size5 = f11VarA5.size();
                                                i8 = 0;
                                                while (i8 < size5) {
                                                    Object obj120 = f11VarA5.get(i8);
                                                    i8++;
                                                    String strH119 = ((c11) obj120).h("data-season");
                                                    xv1.e(strH119, str11);
                                                    numK2 = j24.k(strH119);
                                                    if (numK2 != null) {
                                                        int iIntValue10 = numK2.intValue();
                                                        String str316 = str19 + str10 + iIntValue10;
                                                        j21 j21Var3 = j21.R;
                                                        if (tvShow2 != null) {
                                                            poster3 = null;
                                                        } else {
                                                            poster3 = null;
                                                        }
                                                        list2.add(new Season(str316, iIntValue10, null, poster3, null, j21Var3, 20, null));
                                                    }
                                                }
                                                if (list2.size() > 1) {
                                                    nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$1
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                        }
                                                    });
                                                }
                                                str25 = str18;
                                                str26 = str6;
                                                bx0Var2 = bx0Var2;
                                                str13 = str12;
                                                i3 = 0;
                                            } else {
                                                f11VarA6 = bx0Var3.a0("#episodesList a.ep-item");
                                                xv1.c(f11VarA6);
                                                arrayList4 = new ArrayList();
                                                size6 = f11VarA6.size();
                                                i9 = 0;
                                                while (i9 < size6) {
                                                    Object obj121 = f11VarA6.get(i9);
                                                    i9++;
                                                    c11Var = (c11) obj121;
                                                    f11 f11Var7 = f11VarA6;
                                                    str13 = str12;
                                                    String strH120 = c11Var.h(str13);
                                                    xv1.c(strH120);
                                                    str25 = str18;
                                                    str26 = str6;
                                                    char[] cArr3 = new char[1];
                                                    i3 = 0;
                                                    cArr3[0] = '/';
                                                    listZ = c24.Z(c24.q0(strH120, cArr3), new char[]{'/'}, 6);
                                                    if (listZ.size() < 3) {
                                                        vk4Var = null;
                                                    } else {
                                                        iIntValue3 = numK3.intValue();
                                                        numK4 = j24.k((String) listZ.get(2));
                                                        if (numK4 != null) {
                                                            int iIntValue11 = numK4.intValue();
                                                            c11VarB5 = c11Var.b0(".ep-name");
                                                            if (c11VarB5 != null) {
                                                                strD3 = c11VarB5.d0();
                                                                if (strD3 != null) {
                                                                    string3 = c24.p0(strD3).toString();
                                                                } else {
                                                                    string3 = null;
                                                                }
                                                            } else {
                                                                string3 = null;
                                                            }
                                                            c11VarB6 = c11Var.b0(".ep-plot");
                                                            if (c11VarB6 != null) {
                                                                string4 = null;
                                                            } else {
                                                                string4 = null;
                                                            }
                                                            c11VarB7 = c11Var.b0("img.ep-thumb");
                                                            if (c11VarB7 != null) {
                                                                strH4 = c11VarB7.h("src");
                                                            } else {
                                                                strH4 = null;
                                                            }
                                                            vk4Var = new vk4(new Integer(iIntValue3), new Integer(iIntValue11), new Episode(str19 + "#s" + iIntValue3 + "e" + iIntValue11, iIntValue11, string3, null, strH4, string4, null, null, 200, null));
                                                        } else {
                                                            vk4Var = null;
                                                        }
                                                    }
                                                    if (vk4Var != null) {
                                                        arrayList4.add(vk4Var);
                                                    }
                                                    f11VarA6 = f11Var7;
                                                    str18 = str25;
                                                    str6 = str26;
                                                    size6 = size6;
                                                    bx0Var2 = bx0Var2;
                                                    str12 = str13;
                                                }
                                                str25 = str18;
                                                str26 = str6;
                                                bx0Var2 = bx0Var2;
                                                str13 = str12;
                                                i3 = 0;
                                                linkedHashMap = new LinkedHashMap();
                                                size7 = arrayList4.size();
                                                i10 = 0;
                                                while (i10 < size7) {
                                                    Object obj23 = arrayList4.get(i10);
                                                    i10++;
                                                    num = new Integer(((Number) ((vk4) obj23).R).intValue());
                                                    arrayList6 = linkedHashMap.get(num);
                                                    if (arrayList6 == null) {
                                                        arrayList6 = new ArrayList();
                                                        linkedHashMap.put(num, arrayList6);
                                                    }
                                                    ((List) arrayList6).add(obj23);
                                                }
                                                while (r1.hasNext()) {
                                                    int iIntValue12 = ((Number) entry.getKey()).intValue();
                                                    List list6 = (List) entry.getValue();
                                                    String str317 = str19 + str10 + iIntValue12;
                                                    arrayList5 = new ArrayList(kc0.B(list6, 10));
                                                    it = list6.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList5.add((Episode) ((vk4) it.next()).T);
                                                    }
                                                    List listO2 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$lambda$31$$inlined$sortedBy$1
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                                        }
                                                    }, arrayList5);
                                                    if (tvShow2 != null) {
                                                        poster4 = null;
                                                    } else {
                                                        poster4 = null;
                                                    }
                                                    list2.add(new Season(str317, iIntValue12, null, poster4, null, listO2, 20, null));
                                                }
                                                if (list2.size() > 1) {
                                                    nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShow$$inlined$sortBy$2
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                        }
                                                    });
                                                }
                                            }
                                            list = list2;
                                            str16 = str19;
                                            tvShow = tvShow2;
                                            str15 = str25;
                                            str14 = str26;
                                            bx0Var = bx0Var2;
                                        }
                                    }
                                    if (tvShow != null) {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    } else {
                                        c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                        if (c11VarB2 != null) {
                                        }
                                        str20 = null;
                                    }
                                    if (tvShow != null) {
                                        str21 = null;
                                    } else {
                                        str21 = null;
                                    }
                                    if (tvShow != null) {
                                        runtime = tvShow.getRuntime();
                                    } else {
                                        runtime = null;
                                    }
                                    if (tvShow == null) {
                                    }
                                    if (tvShow != null) {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    } else {
                                        c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                        if (c11VarB4 != null) {
                                        }
                                        d = null;
                                    }
                                    if (tvShow != null) {
                                        banner = tvShow.getBanner();
                                    } else {
                                        banner = null;
                                    }
                                    if (tvShow != null) {
                                        imdbId = tvShow.getImdbId();
                                    } else {
                                        imdbId = null;
                                    }
                                    if (tvShow != null) {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj1117 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var1110 = (c11) obj1117;
                                            String strH1110 = c11Var1110.h(str13);
                                            xv1.e(strH1110, str11);
                                            String strD114 = c11Var1110.d0();
                                            xv1.e(strD114, str8);
                                            arrayList2.add(new Genre(strH1110, c24.p0(strD114).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    } else {
                                        f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                        str23 = str9;
                                        xv1.e(f11VarA3, str23);
                                        arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                        size3 = f11VarA3.size();
                                        i6 = i3;
                                        while (i6 < size3) {
                                            Object obj1118 = f11VarA3.get(i6);
                                            i6++;
                                            c11 c11Var1111 = (c11) obj1118;
                                            String strH1111 = c11Var1111.h(str13);
                                            xv1.e(strH1111, str11);
                                            String strD115 = c11Var1111.d0();
                                            xv1.e(strD115, str8);
                                            arrayList2.add(new Genre(strH1111, c24.p0(strD115).toString(), null, 4, null));
                                        }
                                        list3 = arrayList2;
                                    }
                                    str24 = str8;
                                    f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                    xv1.e(f11VarA4, str23);
                                    arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                    size4 = f11VarA4.size();
                                    i7 = i3;
                                    while (i7 < size4) {
                                        Object obj1119 = f11VarA4.get(i7);
                                        i7++;
                                        c11 c11Var1112 = (c11) obj1119;
                                        String strO10 = cd2.o(c11Var1112, str13, str11);
                                        String strM12 = t00.m(c11Var1112, str24);
                                        if (tvShow != null) {
                                            people = null;
                                        } else {
                                            people = null;
                                        }
                                        if (people != null) {
                                            image = people.getImage();
                                        } else {
                                            image = null;
                                        }
                                        arrayList3.add(new People(strO10, strM12, image, null, null, null, null, null, 248, null));
                                    }
                                    return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                                }
                                str13 = str12;
                                i3 = 0;
                                str14 = str6;
                                str15 = strNormalizeUrl;
                                str16 = str7;
                                list = arrayList;
                                if (tvShow != null) {
                                    c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                    if (c11VarB2 != null) {
                                    }
                                    str20 = null;
                                } else {
                                    c11VarB2 = bx0Var.b0(".sbox .entry-content p");
                                    if (c11VarB2 != null) {
                                    }
                                    str20 = null;
                                }
                                if (tvShow != null) {
                                    str21 = null;
                                } else {
                                    str21 = null;
                                }
                                if (tvShow != null) {
                                    runtime = tvShow.getRuntime();
                                } else {
                                    runtime = null;
                                }
                                if (tvShow == null) {
                                }
                                if (tvShow != null) {
                                    c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                    if (c11VarB4 != null) {
                                    }
                                    d = null;
                                } else {
                                    c11VarB4 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                                    if (c11VarB4 != null) {
                                    }
                                    d = null;
                                }
                                if (tvShow != null) {
                                    banner = tvShow.getBanner();
                                } else {
                                    banner = null;
                                }
                                if (tvShow != null) {
                                    imdbId = tvShow.getImdbId();
                                } else {
                                    imdbId = null;
                                }
                                if (tvShow != null) {
                                    f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                    str23 = str9;
                                    xv1.e(f11VarA3, str23);
                                    arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                    size3 = f11VarA3.size();
                                    i6 = i3;
                                    while (i6 < size3) {
                                        Object obj11110 = f11VarA3.get(i6);
                                        i6++;
                                        c11 c11Var1113 = (c11) obj11110;
                                        String strH1112 = c11Var1113.h(str13);
                                        xv1.e(strH1112, str11);
                                        String strD116 = c11Var1113.d0();
                                        xv1.e(strD116, str8);
                                        arrayList2.add(new Genre(strH1112, c24.p0(strD116).toString(), null, 4, null));
                                    }
                                    list3 = arrayList2;
                                } else {
                                    f11VarA3 = bx0Var.a0("p.meta_dd:has(b.icon-medal) a[href]");
                                    str23 = str9;
                                    xv1.e(f11VarA3, str23);
                                    arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
                                    size3 = f11VarA3.size();
                                    i6 = i3;
                                    while (i6 < size3) {
                                        Object obj11111 = f11VarA3.get(i6);
                                        i6++;
                                        c11 c11Var1114 = (c11) obj11111;
                                        String strH1113 = c11Var1114.h(str13);
                                        xv1.e(strH1113, str11);
                                        String strD117 = c11Var1114.d0();
                                        xv1.e(strD117, str8);
                                        arrayList2.add(new Genre(strH1113, c24.p0(strD117).toString(), null, 4, null));
                                    }
                                    list3 = arrayList2;
                                }
                                str24 = str8;
                                f11VarA4 = bx0Var.a0("p.meta_dd.limpiar:has(b.icon-male) a[href]");
                                xv1.e(f11VarA4, str23);
                                arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
                                size4 = f11VarA4.size();
                                i7 = i3;
                                while (i7 < size4) {
                                    Object obj11112 = f11VarA4.get(i7);
                                    i7++;
                                    c11 c11Var1115 = (c11) obj11112;
                                    String strO11 = cd2.o(c11Var1115, str13, str11);
                                    String strM13 = t00.m(c11Var1115, str24);
                                    if (tvShow != null) {
                                        people = null;
                                    } else {
                                        people = null;
                                    }
                                    if (people != null) {
                                        image = people.getImage();
                                    } else {
                                        image = null;
                                    }
                                    arrayList3.add(new People(strO11, strM13, image, null, null, null, null, null, 248, null));
                                }
                                return new TvShow(str16, str14, str20, str21, runtime, str22, null, d, str15, banner, imdbId, null, list, list3, null, arrayList3, null, false, 215104, null);
                            }
                            return tk0Var2;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
                        
                            if (r7 == r1) goto L24;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
                        
                            if (r7 == r1) goto L24;
                         */
                        @Override // com.streamflixreborn.streamflix.providers.Provider
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public java.lang.Object getTvShows(int r6, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.C00231
                                if (r0 == 0) goto L13
                                r0 = r7
                                com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShows$1 r0 = (com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.C00231) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShows$1 r0 = new com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$getTvShows$1
                                r0.<init>(r7)
                            L18:
                                java.lang.Object r7 = r0.result
                                tk0 r1 = defpackage.tk0.R
                                int r2 = r0.label
                                r3 = 2
                                r4 = 1
                                if (r2 == 0) goto L36
                                if (r2 == r4) goto L32
                                if (r2 != r3) goto L2a
                                defpackage.o56.d(r7)
                                goto L54
                            L2a:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L32:
                                defpackage.o56.d(r7)
                                goto L46
                            L36:
                                defpackage.o56.d(r7)
                                if (r6 <= r4) goto L49
                                com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$Altadefinizione01Service r7 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.service
                                r0.label = r4
                                java.lang.Object r7 = r7.getSerieTv(r6, r0)
                                if (r7 != r1) goto L46
                                goto L53
                            L46:
                                bx0 r7 = (defpackage.bx0) r7
                                goto L56
                            L49:
                                com.streamflixreborn.streamflix.providers.Altadefinizione01Provider$Altadefinizione01Service r6 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.service
                                r0.label = r3
                                java.lang.Object r7 = r6.getSerieTv(r0)
                                if (r7 != r1) goto L54
                            L53:
                                return r1
                            L54:
                                bx0 r7 = (defpackage.bx0) r7
                            L56:
                                java.lang.String r6 = "#dle-content .boxgrid.caption"
                                f11 r6 = r7.a0(r6)
                                java.lang.String r7 = "select(...)"
                                java.util.ArrayList r7 = defpackage.t00.u(r6, r7)
                                int r0 = r6.size()
                                r1 = 0
                            L67:
                                if (r1 >= r0) goto L88
                                java.lang.Object r2 = r6.get(r1)
                                int r1 = r1 + 1
                                c11 r2 = (defpackage.c11) r2
                                com.streamflixreborn.streamflix.providers.Altadefinizione01Provider r3 = com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.INSTANCE
                                defpackage.xv1.c(r2)
                                com.streamflixreborn.streamflix.adapters.AppAdapter$Item r2 = r3.parseGridItem(r2)
                                boolean r3 = r2 instanceof com.streamflixreborn.streamflix.models.TvShow
                                if (r3 == 0) goto L81
                                com.streamflixreborn.streamflix.models.TvShow r2 = (com.streamflixreborn.streamflix.models.TvShow) r2
                                goto L82
                            L81:
                                r2 = 0
                            L82:
                                if (r2 == 0) goto L67
                                r7.add(r2)
                                goto L67
                            L88:
                                return r7
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.getTvShows(int, qj0):java.lang.Object");
                        }

                        @Override // com.streamflixreborn.streamflix.providers.Provider
                        public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
                            return Extractor.Companion.extract$default(Extractor.Companion, server.getSrc(), null, qj0Var, 2, null);
                        }

                        /* JADX WARN: Code duplicated, block: B:60:0x0143  */
                        /* JADX WARN: Code duplicated, block: B:61:0x0145  */
                        /* JADX WARN: Code duplicated, block: B:66:0x014d  */
                        /* JADX WARN: Code duplicated, block: B:67:0x014f  */
                        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
                        /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
                        
                            if (r1 == r2) goto L69;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:68:0x016b, code lost:
                        
                            if (r1 == r2) goto L69;
                         */
                        @Override // com.streamflixreborn.streamflix.providers.Provider
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public java.lang.Object search(java.lang.String r19, int r20, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r21) throws java.io.UnsupportedEncodingException {
                            /*
                                Method dump skipped, instruction units count: 410
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Altadefinizione01Provider.search(java.lang.String, int, qj0):java.lang.Object");
                        }
                    }
