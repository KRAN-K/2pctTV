package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.ew2;
import defpackage.f11;
import defpackage.go2;
import defpackage.hl0;
import defpackage.i91;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.ke0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tp0;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FrenchMangaProvider implements Provider, ProviderPortalUrl, ProviderConfigUrl {
    public static final FrenchMangaProvider INSTANCE;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static final String defaultPortalUrl;
    private static final go2 initializationMutex;
    private static final String language;
    private static final String name;
    private static final String portalUrl;
    private static FrenchMangaService service;
    private static boolean serviceInitialized;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class EpisodeInfo {
        private final String poster;
        private final String synopsis;
        private final String title;

        public EpisodeInfo() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ EpisodeInfo copy$default(EpisodeInfo episodeInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = episodeInfo.title;
            }
            if ((i & 2) != 0) {
                str2 = episodeInfo.synopsis;
            }
            if ((i & 4) != 0) {
                str3 = episodeInfo.poster;
            }
            return episodeInfo.copy(str, str2, str3);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.synopsis;
        }

        public final String component3() {
            return this.poster;
        }

        public final EpisodeInfo copy(String str, String str2, String str3) {
            return new EpisodeInfo(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EpisodeInfo)) {
                return false;
            }
            EpisodeInfo episodeInfo = (EpisodeInfo) obj;
            return xv1.a(this.title, episodeInfo.title) && xv1.a(this.synopsis, episodeInfo.synopsis) && xv1.a(this.poster, episodeInfo.poster);
        }

        public final String getPoster() {
            return this.poster;
        }

        public final String getSynopsis() {
            return this.synopsis;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.synopsis;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.poster;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.synopsis;
            return sc0.i(t00.t("EpisodeInfo(title=", str, ", synopsis=", str2, ", poster="), this.poster, ")");
        }

        public EpisodeInfo(String str, String str2, String str3) {
            this.title = str;
            this.synopsis = str2;
            this.poster = str3;
        }

        public /* synthetic */ EpisodeInfo(String str, String str2, String str3, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class EpisodesData {
        private final Map<String, EpisodeInfo> info;
        private final Map<String, Map<String, String>> vf;
        private final Map<String, Map<String, String>> vo;
        private final Map<String, Map<String, String>> vostfr;

        public EpisodesData() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EpisodesData copy$default(EpisodesData episodesData, Map map, Map map2, Map map3, Map map4, int i, Object obj) {
            if ((i & 1) != 0) {
                map = episodesData.vf;
            }
            if ((i & 2) != 0) {
                map2 = episodesData.vostfr;
            }
            if ((i & 4) != 0) {
                map3 = episodesData.vo;
            }
            if ((i & 8) != 0) {
                map4 = episodesData.info;
            }
            return episodesData.copy(map, map2, map3, map4);
        }

        public final Map<String, Map<String, String>> component1() {
            return this.vf;
        }

        public final Map<String, Map<String, String>> component2() {
            return this.vostfr;
        }

        public final Map<String, Map<String, String>> component3() {
            return this.vo;
        }

        public final Map<String, EpisodeInfo> component4() {
            return this.info;
        }

        public final EpisodesData copy(Map<String, ? extends Map<String, String>> map, Map<String, ? extends Map<String, String>> map2, Map<String, ? extends Map<String, String>> map3, Map<String, EpisodeInfo> map4) {
            return new EpisodesData(map, map2, map3, map4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EpisodesData)) {
                return false;
            }
            EpisodesData episodesData = (EpisodesData) obj;
            return xv1.a(this.vf, episodesData.vf) && xv1.a(this.vostfr, episodesData.vostfr) && xv1.a(this.vo, episodesData.vo) && xv1.a(this.info, episodesData.info);
        }

        public final Map<String, EpisodeInfo> getInfo() {
            return this.info;
        }

        public final Map<String, Map<String, String>> getVf() {
            return this.vf;
        }

        public final Map<String, Map<String, String>> getVo() {
            return this.vo;
        }

        public final Map<String, Map<String, String>> getVostfr() {
            return this.vostfr;
        }

        public int hashCode() {
            Map<String, Map<String, String>> map = this.vf;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map<String, Map<String, String>> map2 = this.vostfr;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map<String, Map<String, String>> map3 = this.vo;
            int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
            Map<String, EpisodeInfo> map4 = this.info;
            return iHashCode3 + (map4 != null ? map4.hashCode() : 0);
        }

        public String toString() {
            return "EpisodesData(vf=" + this.vf + ", vostfr=" + this.vostfr + ", vo=" + this.vo + ", info=" + this.info + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public EpisodesData(Map<String, ? extends Map<String, String>> map, Map<String, ? extends Map<String, String>> map2, Map<String, ? extends Map<String, String>> map3, Map<String, EpisodeInfo> map4) {
            this.vf = map;
            this.vostfr = map2;
            this.vo = map3;
            this.info = map4;
        }

        public /* synthetic */ EpisodesData(Map map, Map map2, Map map3, Map map4, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, (i & 4) != 0 ? null : map3, (i & 8) != 0 ? null : map4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FrenchMangaService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ut2 client = new ut2(NetworkClient.INSTANCE.getDefault().a());

            private Companion() {
            }

            public final FrenchMangaService build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.p(dj1.a());
                r74VarG.D(client);
                Object objB = r74VarG.z().b(FrenchMangaService.class);
                xv1.e(objB, "create(...)");
                return (FrenchMangaService) objB;
            }

            public final FrenchMangaService buildAddressFetcher() {
                r74 r74Var = new r74(21);
                r74Var.w(FrenchStreamProvider.INSTANCE.getPortalUrl());
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.D(client);
                Object objB = r74Var.z().b(FrenchMangaService.class);
                xv1.e(objB, "create(...)");
                return (FrenchMangaService) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getCategorie$default(FrenchMangaService frenchMangaService, int i, String str, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCategorie");
                }
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                if ((i2 & 2) != 0) {
                    str = "cat";
                }
                if ((i2 & 4) != 0) {
                    str2 = "manga-streaming-1";
                }
                if ((i2 & 8) != 0) {
                    str3 = "dle_skin=MGM";
                }
                String str4 = str2;
                return frenchMangaService.getCategorie(i, str, str4, str3, qj0Var);
            }

            public static /* synthetic */ Object getEpisodesData$default(FrenchMangaService frenchMangaService, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEpisodesData");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=MGV1";
                }
                if ((i & 4) != 0) {
                    str3 = "XMLHttpRequest";
                }
                return frenchMangaService.getEpisodesData(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getHome$default(FrenchMangaService frenchMangaService, String str, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHome");
                }
                if ((i & 1) != 0) {
                    str = "dle_skin=MGM";
                }
                return frenchMangaService.getHome(str, qj0Var);
            }

            public static /* synthetic */ Object getItem$default(FrenchMangaService frenchMangaService, String str, String str2, String str3, String str4, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItem");
                }
                if ((i & 2) != 0) {
                    str2 = "skin_name=MGV3";
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    str3 = "action_skin_change=yes";
                }
                String str6 = str3;
                if ((i & 8) != 0) {
                    str4 = "dle_skin=MGV1";
                }
                return frenchMangaService.getItem(str, str5, str6, str4, qj0Var);
            }

            public static /* synthetic */ Object search$default(FrenchMangaService frenchMangaService, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                return frenchMangaService.search(str, i, qj0Var);
            }
        }

        @mg1
        Object followPage(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);

        @mg1("index.php")
        Object getCategorie(@me3("cstart") int i, @me3("do") String str, @me3("category") String str2, @mk1("cookie") String str3, qj0<? super bx0> qj0Var);

        @mg1("engine/ajax/manga_episodes_api.php")
        Object getEpisodesData(@me3(TranslateLanguage.INDONESIAN) String str, @mk1("Cookie") String str2, @mk1("X-Requested-With") String str3, qj0<? super EpisodesData> qj0Var);

        @mg1(".")
        Object getHome(@mk1("cookie") String str, qj0<? super bx0> qj0Var);

        @ew2("index.php")
        @kc1
        Object getItem(@me3("newsid") String str, @i91("cookie") String str2, @i91("cookie") String str3, @mk1("cookie") String str4, qj0<? super bx0> qj0Var);

        @mg1
        Object loadPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @ew2("engine/ajax/search.php")
        @kc1
        Object search(@i91("query") String str, @i91(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {340, 343}, m = "getEpisodesBySeason")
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
            return FrenchMangaProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {78, 79}, m = "getHome")
    public static final class C02351 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02351(qj0<? super C02351> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {200, MlKitException.CODE_SCANNER_CANCELLED}, m = "getMovie")
    public static final class C02361 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02361(qj0<? super C02361> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {149, 151}, m = "getMovies")
    public static final class C02371 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02371(qj0<? super C02371> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {378, 384, 416}, m = "getServers")
    public static final class C02381 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02381(qj0<? super C02381> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {283, 284}, m = "getTvShow")
    public static final class C02391 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02391(qj0<? super C02391> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {176, 178}, m = "getTvShows")
    public static final class C02401 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02401(qj0<? super C02401> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {452}, m = "getVideo")
    public static final class C02411 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02411(qj0<? super C02411> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$initializeService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {596, 513}, m = "initializeService")
    public static final class C02421 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02421(qj0<? super C02421> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.initializeService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {596, 477, 484, 489}, m = "onChangeUrl")
    public static final class C02431 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C02431(qj0<? super C02431> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchMangaProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchMangaProvider", f = "FrenchMangaProvider.kt", l = {114, 115}, m = "search")
    public static final class C02441 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02441(qj0<? super C02441> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchMangaProvider.this.search(null, 0, this);
        }
    }

    static {
        FrenchMangaProvider frenchMangaProvider = new FrenchMangaProvider();
        INSTANCE = frenchMangaProvider;
        name = "FrenchManga";
        defaultBaseUrl = "https://w16.french-manga.net/";
        defaultPortalUrl = "http://fstream.info/";
        portalUrl = frenchMangaProvider.getDefaultPortalUrl();
        baseUrl = frenchMangaProvider.getDefaultBaseUrl();
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        initializationMutex = new jo2();
    }

    private FrenchMangaProvider() {
    }

    private static final void getServers$addServers(Map<String, Integer> map, List<Video.Server> list, Map<String, ? extends Map<String, String>> map2, String str) {
        Collection<? extends Map<String, String>> collectionValues;
        if (map2 == null || (collectionValues = map2.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Map) it.next()).entrySet()) {
                String string = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String strF = sc0.f(string, "_", str);
                int iIntValue = map.getOrDefault(strF, 0).intValue() + 1;
                map.put(strF, Integer.valueOf(iIntValue));
                String strL = iIntValue > 1 ? cd2.l(iIntValue, " ") : "";
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                xv1.e(lowerCase, "toLowerCase(...)");
                String str3 = lowerCase + string + iIntValue;
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(locale);
                    xv1.e(upperCase, "toUpperCase(...)");
                    sb.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    xv1.e(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    string = sb.toString();
                }
                list.add(new Video.Server(str3, string + " (" + str + ")" + strL, str2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initializeService(qj0<? super pu4> qj0Var) throws Throwable {
        C02421 c02421;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C02421) {
            c02421 = (C02421) qj0Var;
            int i = c02421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02421.label = i - Integer.MIN_VALUE;
            } else {
                c02421 = new C02421(qj0Var);
            }
        } else {
            c02421 = new C02421(qj0Var);
        }
        Object obj = c02421.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02421.label;
        pu4 pu4Var = pu4.a;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = initializationMutex;
                c02421.L$0 = go2Var3;
                c02421.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c02421);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02421.L$0;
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
            go2 go2Var4 = (go2) c02421.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            if (serviceInitialized) {
                ((jo2) go2Var).e(null);
                return pu4Var;
            }
            FrenchMangaProvider frenchMangaProvider = INSTANCE;
            c02421.L$0 = go2Var;
            c02421.label = 2;
            Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(frenchMangaProvider, false, c02421, 1, null);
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

    public final List<List<String>> extractActors(bx0 bx0Var) {
        String str;
        xv1.f(bx0Var, "document");
        f11 f11VarA0 = bx0Var.a0("script");
        xv1.e(f11VarA0, "select(...)");
        String strA0 = ic0.a0(f11VarA0, "\n", null, null, FrenchMangaProvider$extractActors$scriptContent$1.INSTANCE, 30);
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("actorData\\s*=\\s*\\[(.*?)];", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(strA0);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strA0);
        return (b92VarA == null || (str = (String) ((z82) b92VarA.a()).get(1)) == null) ? j21.R : as3.o(as3.k(t00.c("\"(.+?)\\s*\\(.*?\\)\\s*-\\s*([^\"]+)\"", str), FrenchMangaProvider$extractActors$1$1.INSTANCE));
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

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
        List<Map> listV;
        String synopsis;
        String title;
        String poster;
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
        Object episodesData$default = anonymousClass2.result;
        Object obj = tk0.R;
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                o56.d(episodesData$default);
                anonymousClass2.L$0 = str;
                anonymousClass2.label = 1;
                if (initializeService(anonymousClass2) != obj) {
                    str2 = str;
                }
                return obj;
            }
            if (i2 == 1) {
                String str4 = (String) anonymousClass2.L$0;
                o56.d(episodesData$default);
                str2 = str4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) anonymousClass2.L$0;
                o56.d(episodesData$default);
            }
            EpisodesData episodesData = (EpisodesData) episodesData$default;
            ArrayList arrayList = new ArrayList();
            listV = jc0.v(episodesData.getVf(), episodesData.getVostfr(), episodesData.getVo());
            int i3 = 1;
            loop0: while (!listV.isEmpty()) {
                for (Map map : listV) {
                    if (map == null && map.containsKey(String.valueOf(i3))) {
                        Map<String, EpisodeInfo> info = episodesData.getInfo();
                        EpisodeInfo episodeInfo = info != null ? info.get(String.valueOf(i3)) : null;
                        String strM = cd2.m(i3, str3, "/");
                        String strQ = "";
                        String str5 = (episodeInfo == null || (poster = episodeInfo.getPoster()) == null) ? "" : poster;
                        String strL = (episodeInfo == null || (title = episodeInfo.getTitle()) == null) ? cd2.l(i3, "Episode ") : k24.q(title, "\\'", "'", false);
                        if (episodeInfo != null && (synopsis = episodeInfo.getSynopsis()) != null) {
                            strQ = k24.q(synopsis, "\\'", "'", false);
                        }
                        arrayList.add(new Episode(strM, i3, strL, null, str5, strQ, null, null, 200, null));
                        i3++;
                    }
                }
            }
            return arrayList;
            FrenchMangaService frenchMangaService = service;
            if (frenchMangaService == null) {
                xv1.q("service");
                throw null;
            }
            anonymousClass2.L$0 = str2;
            anonymousClass2.label = 2;
            episodesData$default = FrenchMangaService.DefaultImpls.getEpisodesData$default(frenchMangaService, str2, null, null, anonymousClass2, 6, null);
            if (episodesData$default != obj) {
                str3 = str2;
                EpisodesData episodesData2 = (EpisodesData) episodesData$default;
                ArrayList arrayList2 = new ArrayList();
                listV = jc0.v(episodesData2.getVf(), episodesData2.getVostfr(), episodesData2.getVo());
                int i4 = 1;
                loop0: while (!listV.isEmpty()) {
                    while (r5.hasNext()) {
                        if (map == null) {
                        }
                    }
                }
                return arrayList2;
            }
            return obj;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        return new Genre("", "", j21.R);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r1 == r3) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getHome(defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Category>> r39) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchMangaProvider.getHome(qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/logo.png");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x010f  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c A[LOOP:0: B:48:0x0128->B:50:0x012c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x020a A[LOOP:3: B:75:0x0204->B:77:0x020a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v17, types: [j21] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Throwable {
        C02361 c02361;
        String str2;
        FrenchMangaProvider frenchMangaProvider;
        FrenchMangaProvider frenchMangaProvider2;
        bx0 bx0Var;
        c11 c11VarB0;
        c11 c11VarB1;
        Double d;
        String strH;
        c11 c11VarB2;
        String strD0;
        c11 c11VarB3;
        String strD1;
        f11 f11VarI;
        ArrayList arrayList;
        int size;
        int i;
        Throwable th;
        f11 f11VarA0;
        int size2;
        int i2;
        Object obj;
        c11 c11Var;
        ?? arrayList2;
        ArrayList arrayList3;
        Iterator it;
        f11 f11VarA1;
        c11 c11VarB4;
        String strD2;
        if (qj0Var instanceof C02361) {
            c02361 = (C02361) qj0Var;
            int i3 = c02361.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02361.label = i3 - Integer.MIN_VALUE;
            } else {
                c02361 = new C02361(qj0Var);
            }
        } else {
            c02361 = new C02361(qj0Var);
        }
        C02361 c02362 = c02361;
        Object item$default = c02362.result;
        tk0 tk0Var = tk0.R;
        int i4 = c02362.label;
        Throwable th2 = null;
        if (i4 == 0) {
            o56.d(item$default);
            c02362.L$0 = this;
            str2 = str;
            c02362.L$1 = str2;
            c02362.label = 1;
            if (initializeService(c02362) != tk0Var) {
                frenchMangaProvider = this;
            }
            return tk0Var;
        }
        if (i4 == 1) {
            String str3 = (String) c02362.L$1;
            FrenchMangaProvider frenchMangaProvider3 = (FrenchMangaProvider) c02362.L$0;
            o56.d(item$default);
            str2 = str3;
            frenchMangaProvider = frenchMangaProvider3;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            frenchMangaProvider2 = (FrenchMangaProvider) c02362.L$0;
            o56.d(item$default);
        }
        bx0Var = (bx0) item$default;
        c11VarB0 = bx0Var.b0("div#manga-data");
        if (c11VarB0 == null) {
            return new Movie(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131071, null);
        }
        c11VarB1 = bx0Var.b0("div.fr-votes");
        if (c11VarB1 != null) {
            d = new Double(frenchMangaProvider2.getRating(c11VarB1));
        } else {
            d = null;
        }
        List<List<String>> listExtractActors = frenchMangaProvider2.extractActors(bx0Var);
        String strH2 = c11VarB0.h("data-title");
        String strH3 = c11VarB0.h("data-affiche");
        String strH4 = c11VarB0.h("data-newsid");
        strH = c11VarB0.h("data-trailer");
        xv1.c(strH);
        if (c24.J(strH)) {
            strH = null;
        }
        String strZ = t00.z("https://www.youtube.com/watch?v=", strH);
        c11VarB2 = bx0Var.b0("span.release");
        if (c11VarB2 != null) {
            strD0 = c11VarB2.d0();
        } else {
            strD0 = null;
        }
        c11VarB3 = bx0Var.b0("div.fdesc");
        if (c11VarB3 != null) {
            strD1 = c11VarB3.d0();
        } else {
            strD1 = null;
        }
        f11VarI = bx0Var.a0("span.genres").i("a");
        arrayList = new ArrayList();
        size = f11VarI.size();
        i = 0;
        while (i < size) {
            Object obj2 = f11VarI.get(i);
            i++;
            c11 c11Var2 = (c11) obj2;
            String strH5 = c11Var2.h("href");
            xv1.e(strH5, "attr(...)");
            String strH0 = c24.h0(c24.l0(strH5, "/"), "/");
            String strD3 = c11Var2.d0();
            xv1.e(strD3, "text(...)");
            arrayList.add(new Genre(strH0, strD3, null, 4, null));
            th2 = th2;
        }
        th = th2;
        f11VarA0 = bx0Var.a0("ul#s-list li");
        xv1.e(f11VarA0, "select(...)");
        size2 = f11VarA0.size();
        i2 = 0;
        while (true) {
            if (i2 < size2) {
                obj = th;
                break;
            }
            obj = f11VarA0.get(i2);
            i2++;
            c11VarB4 = ((c11) obj).b0("span");
            if (c11VarB4 == null && (strD2 = c11VarB4.d0()) != null && c24.w(strD2, "Director:", false)) {
                break;
            }
        }
        c11Var = (c11) obj;
        if (c11Var != null || (f11VarA1 = c11Var.a0("a")) == null) {
            arrayList2 = j21.R;
        } else {
            arrayList2 = new ArrayList();
            int size3 = f11VarA1.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = f11VarA1.get(i6);
                i6++;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    jc0.A();
                    throw th;
                }
                String strL = cd2.l(i5, "director");
                String strD4 = ((c11) obj3).d0();
                xv1.e(strD4, "text(...)");
                arrayList2.add(new People(strL, strD4, null, null, null, null, null, null, 252, null));
                i5 = i7;
            }
        }
        ?? r27 = arrayList2;
        arrayList3 = new ArrayList(kc0.B(listExtractActors, 10));
        it = listExtractActors.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            arrayList3.add(new People((String) list.get(0), (String) list.get(0), (String) list.get(1), null, null, null, null, null, 248, null));
        }
        xv1.c(strH4);
        xv1.c(strH2);
        return new Movie(strH4, strH2, strD1, strD0, null, strZ, null, d, strH3, null, null, null, arrayList, r27, arrayList3, null, false, 101968, null);
        FrenchMangaService frenchMangaService = service;
        if (frenchMangaService == null) {
            xv1.q("service");
            throw null;
        }
        c02362.L$0 = frenchMangaProvider;
        c02362.L$1 = null;
        c02362.label = 2;
        item$default = FrenchMangaService.DefaultImpls.getItem$default(frenchMangaService, str2, null, null, null, c02362, 14, null);
        if (item$default != tk0Var) {
            frenchMangaProvider2 = frenchMangaProvider;
            bx0Var = (bx0) item$default;
            c11VarB0 = bx0Var.b0("div#manga-data");
            if (c11VarB0 == null) {
                return new Movie(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131071, null);
            }
            c11VarB1 = bx0Var.b0("div.fr-votes");
            if (c11VarB1 != null) {
                d = new Double(frenchMangaProvider2.getRating(c11VarB1));
            } else {
                d = null;
            }
            List<List<String>> listExtractActors2 = frenchMangaProvider2.extractActors(bx0Var);
            String strH6 = c11VarB0.h("data-title");
            String strH7 = c11VarB0.h("data-affiche");
            String strH8 = c11VarB0.h("data-newsid");
            strH = c11VarB0.h("data-trailer");
            xv1.c(strH);
            if (c24.J(strH)) {
                strH = null;
            }
            String strZ2 = t00.z("https://www.youtube.com/watch?v=", strH);
            c11VarB2 = bx0Var.b0("span.release");
            if (c11VarB2 != null) {
                strD0 = c11VarB2.d0();
            } else {
                strD0 = null;
            }
            c11VarB3 = bx0Var.b0("div.fdesc");
            if (c11VarB3 != null) {
                strD1 = c11VarB3.d0();
            } else {
                strD1 = null;
            }
            f11VarI = bx0Var.a0("span.genres").i("a");
            arrayList = new ArrayList();
            size = f11VarI.size();
            i = 0;
            while (i < size) {
                Object obj4 = f11VarI.get(i);
                i++;
                c11 c11Var3 = (c11) obj4;
                String strH9 = c11Var3.h("href");
                xv1.e(strH9, "attr(...)");
                String strH1 = c24.h0(c24.l0(strH9, "/"), "/");
                String strD5 = c11Var3.d0();
                xv1.e(strD5, "text(...)");
                arrayList.add(new Genre(strH1, strD5, null, 4, null));
                th2 = th2;
            }
            th = th2;
            f11VarA0 = bx0Var.a0("ul#s-list li");
            xv1.e(f11VarA0, "select(...)");
            size2 = f11VarA0.size();
            i2 = 0;
            while (true) {
                if (i2 < size2) {
                    obj = th;
                    break;
                }
                obj = f11VarA0.get(i2);
                i2++;
                c11VarB4 = ((c11) obj).b0("span");
                if (c11VarB4 == null) {
                }
            }
            c11Var = (c11) obj;
            if (c11Var != null) {
                arrayList2 = j21.R;
            } else {
                arrayList2 = j21.R;
            }
            ?? r28 = arrayList2;
            arrayList3 = new ArrayList(kc0.B(listExtractActors2, 10));
            it = listExtractActors2.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                arrayList3.add(new People((String) list2.get(0), (String) list2.get(0), (String) list2.get(1), null, null, null, null, null, 248, null));
            }
            xv1.c(strH8);
            xv1.c(strH6);
            return new Movie(strH8, strH6, strD1, strD0, null, strZ2, null, d, strH7, null, null, null, arrayList, r28, arrayList3, null, false, 101968, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r0 == r2) goto L27;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r33, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r34) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchMangaProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, str, null, null, null, null, null, null, 252, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderPortalUrl
    public String getPortalUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_PORTAL_URL);
        return providerCache.length() == 0 ? portalUrl : providerCache;
    }

    public final double getRating(c11 c11Var) {
        String strD0;
        Integer numK;
        String strD1;
        Integer numK2;
        xv1.f(c11Var, "votes");
        c11 c11VarB0 = c11Var.b0("span.ratingtypeplusminus");
        int iIntValue = 0;
        int iIntValue2 = (c11VarB0 == null || (strD1 = c11VarB0.d0()) == null || (numK2 = j24.k(strD1)) == null) ? 0 : numK2.intValue();
        c11 c11VarG = c11Var.a0("span[id]").g();
        if (c11VarG != null && (strD0 = c11VarG.d0()) != null && (numK = j24.k(strD0)) != null) {
            iIntValue = numK.intValue();
        }
        if (iIntValue < iIntValue2 || iIntValue <= 0) {
            return 0.0d;
        }
        double d = iIntValue;
        return Math.rint(((d - (((double) (iIntValue - iIntValue2)) / 2.0d)) / d) * ((double) 100)) / ((double) 10);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0194  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:91:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0214  */
    /* JADX WARN: Code duplicated, block: B:95:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0221  */
    /* JADX WARN: Code duplicated, block: B:99:0x0229  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C02381 c02381;
        ArrayList arrayList;
        Map<String, Map<String, String>> vo;
        Map<String, String> map;
        String key;
        Map<String, Map<String, String>> vostfr;
        Map<String, String> map2;
        String key2;
        Map<String, Map<String, String>> vf;
        Map<String, String> map3;
        String key3;
        List list;
        EpisodesData episodesData;
        Map<String, Map<String, String>> vf2;
        Map<String, Map<String, String>> vostfr2;
        if (qj0Var instanceof C02381) {
            c02381 = (C02381) qj0Var;
            int i = c02381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02381.label = i - Integer.MIN_VALUE;
            } else {
                c02381 = new C02381(qj0Var);
            }
        } else {
            c02381 = new C02381(qj0Var);
        }
        C02381 c02382 = c02381;
        Object episodesData$default = c02382.result;
        Object obj = tk0.R;
        int i2 = c02382.label;
        EpisodesData episodesData2 = null;
        try {
            if (i2 == 0) {
                o56.d(episodesData$default);
                c02382.L$0 = str;
                c02382.L$1 = type;
                c02382.label = 1;
                if (initializeService(c02382) != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) c02382.L$0;
                    try {
                        o56.d(episodesData$default);
                        episodesData = (EpisodesData) episodesData$default;
                    } catch (Exception unused) {
                        episodesData = null;
                    }
                    arrayList = list;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (episodesData != null) {
                        vf2 = episodesData.getVf();
                    } else {
                        vf2 = null;
                    }
                    getServers$addServers(linkedHashMap, arrayList, vf2, "VF");
                    if (episodesData != null) {
                        vostfr2 = episodesData.getVostfr();
                    } else {
                        vostfr2 = null;
                    }
                    getServers$addServers(linkedHashMap, arrayList, vostfr2, "VOSTFR");
                    getServers$addServers(linkedHashMap, arrayList, episodesData != null ? episodesData.getVo() : null, "VO");
                    return arrayList;
                }
                str = (String) c02382.L$0;
                o56.d(episodesData$default);
                episodesData2 = (EpisodesData) episodesData$default;
                arrayList = new ArrayList();
                if (episodesData2 != null && (vf = episodesData2.getVf()) != null && (map3 = vf.get(str)) != null) {
                    for (Map.Entry<String, String> entry : map3.entrySet()) {
                        key3 = entry.getKey();
                        String value = entry.getValue();
                        String strZ = t00.z("vf", key3);
                        if (key3.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(key3.charAt(0));
                            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                            key3 = sc0.e(key3, 1, "substring(...)", sb);
                        }
                        arrayList.add(new Video.Server(strZ, t00.p(key3, " (VF)"), value));
                    }
                }
                if (episodesData2 != null && (vostfr = episodesData2.getVostfr()) != null && (map2 = vostfr.get(str)) != null) {
                    for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                        key2 = entry2.getKey();
                        String value2 = entry2.getValue();
                        String strZ2 = t00.z("vostfr", key2);
                        if (key2.length() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            String strValueOf2 = String.valueOf(key2.charAt(0));
                            xv1.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf2, Locale.ROOT, "toUpperCase(...)", sb2);
                            key2 = sc0.e(key2, 1, "substring(...)", sb2);
                        }
                        arrayList.add(new Video.Server(strZ2, t00.p(key2, " (VOSTFR)"), value2));
                    }
                }
                if (episodesData2 != null && (vo = episodesData2.getVo()) != null && (map = vo.get(str)) != null) {
                    for (Map.Entry<String, String> entry3 : map.entrySet()) {
                        key = entry3.getKey();
                        String value3 = entry3.getValue();
                        String strZ3 = t00.z("vo", key);
                        if (key.length() > 0) {
                            StringBuilder sb3 = new StringBuilder();
                            String strValueOf3 = String.valueOf(key.charAt(0));
                            xv1.d(strValueOf3, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf3, Locale.ROOT, "toUpperCase(...)", sb3);
                            key = sc0.e(key, 1, "substring(...)", sb3);
                        }
                        arrayList.add(new Video.Server(strZ3, t00.p(key, " (VO)"), value3));
                    }
                }
                return arrayList;
            }
            type = (Video.Type) c02382.L$1;
            str = (String) c02382.L$0;
            o56.d(episodesData$default);
            if (type instanceof Video.Type.Episode) {
                List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
                String str2 = (String) listA0.get(0);
                str = (String) listA0.get(1);
                FrenchMangaService frenchMangaService = service;
                if (frenchMangaService == null) {
                    xv1.q("service");
                    throw null;
                }
                c02382.L$0 = str;
                c02382.L$1 = null;
                c02382.label = 2;
                episodesData$default = FrenchMangaService.DefaultImpls.getEpisodesData$default(frenchMangaService, str2, null, null, c02382, 6, null);
                if (episodesData$default == obj) {
                }
                episodesData2 = (EpisodesData) episodesData$default;
                arrayList = new ArrayList();
                if (episodesData2 != null) {
                    while (r2.hasNext()) {
                        key3 = entry.getKey();
                        String value4 = entry.getValue();
                        String strZ4 = t00.z("vf", key3);
                        if (key3.length() > 0) {
                            StringBuilder sb4 = new StringBuilder();
                            String strValueOf4 = String.valueOf(key3.charAt(0));
                            xv1.d(strValueOf4, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf4, Locale.ROOT, "toUpperCase(...)", sb4);
                            key3 = sc0.e(key3, 1, "substring(...)", sb4);
                        }
                        arrayList.add(new Video.Server(strZ4, t00.p(key3, " (VF)"), value4));
                    }
                }
                if (episodesData2 != null) {
                    while (r2.hasNext()) {
                        key2 = entry2.getKey();
                        String value5 = entry2.getValue();
                        String strZ5 = t00.z("vostfr", key2);
                        if (key2.length() > 0) {
                            StringBuilder sb5 = new StringBuilder();
                            String strValueOf5 = String.valueOf(key2.charAt(0));
                            xv1.d(strValueOf5, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf5, Locale.ROOT, "toUpperCase(...)", sb5);
                            key2 = sc0.e(key2, 1, "substring(...)", sb5);
                        }
                        arrayList.add(new Video.Server(strZ5, t00.p(key2, " (VOSTFR)"), value5));
                    }
                }
                if (episodesData2 != null) {
                    while (r13.hasNext()) {
                        key = entry3.getKey();
                        String value6 = entry3.getValue();
                        String strZ6 = t00.z("vo", key);
                        if (key.length() > 0) {
                            StringBuilder sb6 = new StringBuilder();
                            String strValueOf6 = String.valueOf(key.charAt(0));
                            xv1.d(strValueOf6, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf6, Locale.ROOT, "toUpperCase(...)", sb6);
                            key = sc0.e(key, 1, "substring(...)", sb6);
                        }
                        arrayList.add(new Video.Server(strZ6, t00.p(key, " (VO)"), value6));
                    }
                }
                return arrayList;
            }
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                FrenchMangaService frenchMangaService2 = service;
                if (frenchMangaService2 == null) {
                    xv1.q("service");
                    throw null;
                }
                c02382.L$0 = arrayList2;
                c02382.L$1 = null;
                c02382.label = 3;
                episodesData$default = FrenchMangaService.DefaultImpls.getEpisodesData$default(frenchMangaService2, str, null, null, c02382, 6, null);
                if (episodesData$default != obj) {
                    list = arrayList2;
                    episodesData = (EpisodesData) episodesData$default;
                    arrayList = list;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (episodesData != null) {
                        vf2 = episodesData.getVf();
                    } else {
                        vf2 = null;
                    }
                    getServers$addServers(linkedHashMap2, arrayList, vf2, "VF");
                    if (episodesData != null) {
                        vostfr2 = episodesData.getVostfr();
                    } else {
                        vostfr2 = null;
                    }
                    getServers$addServers(linkedHashMap2, arrayList, vostfr2, "VOSTFR");
                    getServers$addServers(linkedHashMap2, arrayList, episodesData != null ? episodesData.getVo() : null, "VO");
                    return arrayList;
                }
            } catch (Exception unused2) {
                list = arrayList2;
                episodesData = null;
            }
            return obj;
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152 A[LOOP:0: B:52:0x014e->B:54:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0227  */
    /* JADX WARN: Code duplicated, block: B:83:0x023f A[LOOP:3: B:81:0x0239->B:83:0x023f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x0283  */
    /* JADX WARN: Code duplicated, block: B:87:0x028f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [j21] */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02391 c02391;
        String str2;
        FrenchMangaProvider frenchMangaProvider;
        String str3;
        bx0 bx0Var;
        c11 c11VarB0;
        c11 c11VarB1;
        Double d;
        String strH;
        Integer numK;
        int iIntValue;
        String strH2;
        c11 c11VarB2;
        String strD0;
        c11 c11VarB3;
        String strD1;
        f11 f11VarI;
        ArrayList arrayList;
        int size;
        int i;
        f11 f11VarA0;
        int size2;
        int i2;
        Object obj;
        c11 c11Var;
        ?? arrayList2;
        ArrayList arrayList3;
        Iterator it;
        String strConcat;
        f11 f11VarA1;
        c11 c11VarB4;
        String strD2;
        if (qj0Var instanceof C02391) {
            c02391 = (C02391) qj0Var;
            int i3 = c02391.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02391.label = i3 - Integer.MIN_VALUE;
            } else {
                c02391 = new C02391(qj0Var);
            }
        } else {
            c02391 = new C02391(qj0Var);
        }
        C02391 c02392 = c02391;
        Object item$default = c02392.result;
        tk0 tk0Var = tk0.R;
        int i4 = c02392.label;
        if (i4 == 0) {
            o56.d(item$default);
            c02392.L$0 = this;
            str2 = str;
            c02392.L$1 = str2;
            c02392.label = 1;
            if (initializeService(c02392) != tk0Var) {
                frenchMangaProvider = this;
            }
            return tk0Var;
        }
        if (i4 == 1) {
            String str4 = (String) c02392.L$1;
            FrenchMangaProvider frenchMangaProvider2 = (FrenchMangaProvider) c02392.L$0;
            o56.d(item$default);
            str2 = str4;
            frenchMangaProvider = frenchMangaProvider2;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) c02392.L$1;
            FrenchMangaProvider frenchMangaProvider3 = (FrenchMangaProvider) c02392.L$0;
            o56.d(item$default);
            frenchMangaProvider = frenchMangaProvider3;
            str3 = str5;
        }
        bx0Var = (bx0) item$default;
        c11VarB0 = bx0Var.b0("div#manga-data");
        if (c11VarB0 == null) {
            return new TvShow(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262143, null);
        }
        c11VarB1 = bx0Var.b0("div.fr-votes");
        if (c11VarB1 != null) {
            d = new Double(frenchMangaProvider.getRating(c11VarB1));
        } else {
            d = null;
        }
        List<List<String>> listExtractActors = frenchMangaProvider.extractActors(bx0Var);
        strH = c11VarB0.h("data-title");
        String strH3 = c11VarB0.h("data-affiche");
        xv1.c(strH);
        numK = j24.k(c24.p0(c24.f0(strH, "Saison ", strH)).toString());
        if (numK != null) {
            iIntValue = numK.intValue();
        } else {
            iIntValue = 0;
        }
        String strH4 = c11VarB0.h("data-newsid");
        strH2 = c11VarB0.h("data-trailer");
        xv1.c(strH2);
        if (c24.J(strH2)) {
            strH2 = null;
        }
        String strZ = t00.z("https://www.youtube.com/watch?v=", strH2);
        c11VarB2 = bx0Var.b0("span.release");
        if (c11VarB2 != null) {
            strD0 = c11VarB2.d0();
        } else {
            strD0 = null;
        }
        c11VarB3 = bx0Var.b0("div.fdesc");
        if (c11VarB3 != null) {
            strD1 = c11VarB3.d0();
        } else {
            strD1 = null;
        }
        f11VarI = bx0Var.a0("span.genres").i("a");
        arrayList = new ArrayList();
        size = f11VarI.size();
        i = 0;
        while (i < size) {
            Object obj2 = f11VarI.get(i);
            i++;
            c11 c11Var2 = (c11) obj2;
            String strH5 = c11Var2.h("href");
            xv1.e(strH5, "attr(...)");
            String strH0 = c24.h0(c24.l0(strH5, "/"), "/");
            String strD3 = c11Var2.d0();
            xv1.e(strD3, "text(...)");
            arrayList.add(new Genre(strH0, strD3, null, 4, null));
            f11VarI = f11VarI;
        }
        f11VarA0 = bx0Var.a0("ul#s-list li");
        xv1.e(f11VarA0, "select(...)");
        size2 = f11VarA0.size();
        i2 = 0;
        while (true) {
            if (i2 < size2) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i2);
            i2++;
            c11VarB4 = ((c11) obj).b0("span");
            if (c11VarB4 == null && (strD2 = c11VarB4.d0()) != null) {
                if (c24.w(strD2, "Director:", false)) {
                    break;
                }
            }
            f11VarA0 = f11VarA0;
        }
        c11Var = (c11) obj;
        if (c11Var != null || (f11VarA1 = c11Var.a0("a")) == null) {
            arrayList2 = j21.R;
        } else {
            arrayList2 = new ArrayList();
            int size3 = f11VarA1.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = f11VarA1.get(i6);
                i6++;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    jc0.A();
                    throw null;
                }
                f11 f11Var = f11VarA1;
                String strL = cd2.l(i5, "director");
                String strD4 = ((c11) obj3).d0();
                xv1.e(strD4, "text(...)");
                arrayList2.add(new People(strL, strD4, null, null, null, null, null, null, 252, null));
                i5 = i7;
                f11VarA1 = f11Var;
            }
        }
        ?? r29 = arrayList2;
        arrayList3 = new ArrayList(kc0.B(listExtractActors, 10));
        it = listExtractActors.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            arrayList3.add(new People((String) list.get(0), (String) list.get(0), (String) list.get(1), null, null, null, null, null, 248, null));
        }
        if (c24.w(strH, "- Saison", false)) {
            strConcat = "Saison ".concat(c24.f0(strH, "- Saison ", strH));
        } else {
            strConcat = strH;
        }
        List listP = v66.p(new Season(str3, iIntValue, strConcat, strH3, null, null, 48, null));
        xv1.c(strH4);
        return new TvShow(strH4, strH, strD1, strD0, null, strZ, null, d, strH3, null, null, null, listP, arrayList, r29, arrayList3, null, false, 200272, null);
        FrenchMangaService frenchMangaService = service;
        if (frenchMangaService == null) {
            xv1.q("service");
            throw null;
        }
        c02392.L$0 = frenchMangaProvider;
        c02392.L$1 = str2;
        c02392.label = 2;
        String str6 = str2;
        item$default = FrenchMangaService.DefaultImpls.getItem$default(frenchMangaService, str6, null, null, null, c02392, 14, null);
        if (item$default != tk0Var) {
            str3 = str6;
            bx0Var = (bx0) item$default;
            c11VarB0 = bx0Var.b0("div#manga-data");
            if (c11VarB0 == null) {
                return new TvShow(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262143, null);
            }
            c11VarB1 = bx0Var.b0("div.fr-votes");
            if (c11VarB1 != null) {
                d = new Double(frenchMangaProvider.getRating(c11VarB1));
            } else {
                d = null;
            }
            List<List<String>> listExtractActors2 = frenchMangaProvider.extractActors(bx0Var);
            strH = c11VarB0.h("data-title");
            String strH6 = c11VarB0.h("data-affiche");
            xv1.c(strH);
            numK = j24.k(c24.p0(c24.f0(strH, "Saison ", strH)).toString());
            if (numK != null) {
                iIntValue = numK.intValue();
            } else {
                iIntValue = 0;
            }
            String strH7 = c11VarB0.h("data-newsid");
            strH2 = c11VarB0.h("data-trailer");
            xv1.c(strH2);
            if (c24.J(strH2)) {
                strH2 = null;
            }
            String strZ2 = t00.z("https://www.youtube.com/watch?v=", strH2);
            c11VarB2 = bx0Var.b0("span.release");
            if (c11VarB2 != null) {
                strD0 = c11VarB2.d0();
            } else {
                strD0 = null;
            }
            c11VarB3 = bx0Var.b0("div.fdesc");
            if (c11VarB3 != null) {
                strD1 = c11VarB3.d0();
            } else {
                strD1 = null;
            }
            f11VarI = bx0Var.a0("span.genres").i("a");
            arrayList = new ArrayList();
            size = f11VarI.size();
            i = 0;
            while (i < size) {
                Object obj4 = f11VarI.get(i);
                i++;
                c11 c11Var3 = (c11) obj4;
                String strH8 = c11Var3.h("href");
                xv1.e(strH8, "attr(...)");
                String strH1 = c24.h0(c24.l0(strH8, "/"), "/");
                String strD5 = c11Var3.d0();
                xv1.e(strD5, "text(...)");
                arrayList.add(new Genre(strH1, strD5, null, 4, null));
                f11VarI = f11VarI;
            }
            f11VarA0 = bx0Var.a0("ul#s-list li");
            xv1.e(f11VarA0, "select(...)");
            size2 = f11VarA0.size();
            i2 = 0;
            while (true) {
                if (i2 < size2) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i2);
                i2++;
                c11VarB4 = ((c11) obj).b0("span");
                if (c11VarB4 == null) {
                }
                f11VarA0 = f11VarA0;
            }
            c11Var = (c11) obj;
            if (c11Var != null) {
                arrayList2 = j21.R;
            } else {
                arrayList2 = j21.R;
            }
            ?? r210 = arrayList2;
            arrayList3 = new ArrayList(kc0.B(listExtractActors2, 10));
            it = listExtractActors2.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                arrayList3.add(new People((String) list2.get(0), (String) list2.get(0), (String) list2.get(1), null, null, null, null, null, 248, null));
            }
            if (c24.w(strH, "- Saison", false)) {
                strConcat = "Saison ".concat(c24.f0(strH, "- Saison ", strH));
            } else {
                strConcat = strH;
            }
            List listP2 = v66.p(new Season(str3, iIntValue, strConcat, strH6, null, null, 48, null));
            xv1.c(strH7);
            return new TvShow(strH7, strH, strD1, strD0, null, strZ2, null, d, strH6, null, null, null, listP2, arrayList, r210, arrayList3, null, false, 200272, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r0 == r2) goto L27;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r34, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r35) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchMangaProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        C02411 c02411;
        Video.Server server2;
        Object objExtract$default;
        if (qj0Var instanceof C02411) {
            c02411 = (C02411) qj0Var;
            int i = c02411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02411.label = i - Integer.MIN_VALUE;
            } else {
                c02411 = new C02411(qj0Var);
            }
        } else {
            c02411 = new C02411(qj0Var);
        }
        C02411 c02412 = c02411;
        Object obj = c02412.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02412.label;
        if (i2 == 0) {
            o56.d(obj);
            Extractor.Companion companion = Extractor.Companion;
            String src = server.getSrc();
            server2 = server;
            c02412.L$0 = server2;
            c02412.label = 1;
            objExtract$default = Extractor.Companion.extract$default(companion, src, null, c02412, 2, null);
            if (objExtract$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Video.Server server3 = (Video.Server) c02412.L$0;
            o56.d(obj);
            objExtract$default = obj;
            server2 = server3;
        }
        Video video = (Video) objExtract$default;
        if (!video.getSubtitles().isEmpty()) {
            if (!c24.w(server2.getName(), "VOSTFR", false)) {
                return Video.copy$default(video, null, j21.R, null, null, false, false, false, 125, null);
            }
            for (Video.Subtitle subtitle : video.getSubtitles()) {
                if (subtitle.getInitialDefault()) {
                    subtitle.setDefault(true);
                }
            }
        }
        return video;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122 A[Catch: all -> 0x005a, Exception -> 0x005e, TryCatch #1 {Exception -> 0x005e, blocks: (B:22:0x0055, B:63:0x0118, B:65:0x0122, B:68:0x012a, B:70:0x0130, B:80:0x0176, B:81:0x017b), top: B:93:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x0153 A[Catch: all -> 0x003e, Exception -> 0x0174, TryCatch #6 {Exception -> 0x0174, blocks: (B:15:0x0039, B:74:0x0141, B:78:0x0157, B:77:0x0153), top: B:100:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) throws Throwable {
        C02431 c02431;
        FrenchMangaProvider frenchMangaProvider;
        go2 go2Var;
        ?? r13;
        FrenchMangaService frenchMangaServiceBuildAddressFetcher;
        go2 go2Var2;
        FrenchMangaProvider frenchMangaProvider2;
        Object home$default;
        FrenchMangaService frenchMangaService;
        FrenchMangaProvider frenchMangaProvider3;
        c11 c11VarJ;
        String string;
        go2 go2Var3;
        FrenchMangaService frenchMangaService2;
        FrenchMangaProvider frenchMangaProvider4;
        String strH;
        c11 c11VarB0;
        String strH2;
        String strConcat;
        if (qj0Var instanceof C02431) {
            c02431 = (C02431) qj0Var;
            int i = c02431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02431.label = i - Integer.MIN_VALUE;
            } else {
                c02431 = new C02431(qj0Var);
            }
        } else {
            c02431 = new C02431(qj0Var);
        }
        Object objFollowPage = c02431.result;
        tk0 tk0Var = tk0.R;
        ?? r3 = c02431.label;
        try {
            try {
                try {
                    if (r3 == 0) {
                        o56.d(objFollowPage);
                        go2 changeUrlMutex2 = FrenchStreamProvider.INSTANCE.getChangeUrlMutex();
                        c02431.L$0 = this;
                        c02431.L$1 = changeUrlMutex2;
                        c02431.Z$0 = z;
                        c02431.label = 1;
                        jo2 jo2Var = (jo2) changeUrlMutex2;
                        if (jo2Var.d(c02431) != tk0Var) {
                            frenchMangaProvider = this;
                            r13 = z;
                            go2Var = jo2Var;
                        }
                        return tk0Var;
                    }
                    if (r3 == 1) {
                        boolean z2 = c02431.Z$0;
                        go2 go2Var4 = (go2) c02431.L$1;
                        frenchMangaProvider = (FrenchMangaProvider) c02431.L$0;
                        o56.d(objFollowPage);
                        go2Var = go2Var4;
                        r13 = z2;
                    } else {
                        if (r3 == 2) {
                            FrenchMangaService frenchMangaService3 = (FrenchMangaService) c02431.L$2;
                            go2 go2Var5 = (go2) c02431.L$1;
                            frenchMangaProvider3 = (FrenchMangaProvider) c02431.L$0;
                            try {
                                o56.d(objFollowPage);
                                frenchMangaService = frenchMangaService3;
                                go2Var2 = go2Var5;
                                home$default = objFollowPage;
                                try {
                                    c11VarJ = ((bx0) home$default).a0("div.container > div.url-card").j();
                                    if (c11VarJ != null || (strH = c11VarJ.h("href")) == null) {
                                        string = null;
                                    } else {
                                        string = c24.p0(strH).toString();
                                    }
                                    if (string == null && string.length() != 0) {
                                        c02431.L$0 = frenchMangaProvider3;
                                        c02431.L$1 = go2Var2;
                                        c02431.L$2 = frenchMangaService;
                                        c02431.label = 3;
                                        Object objLoadPage = frenchMangaService.loadPage(string, c02431);
                                        if (objLoadPage != tk0Var) {
                                            go2Var3 = go2Var2;
                                            frenchMangaService2 = frenchMangaService;
                                            objFollowPage = objLoadPage;
                                            frenchMangaProvider4 = frenchMangaProvider3;
                                            c11VarB0 = ((bx0) objFollowPage).b0("li.submenu:has(a:contains(ANIMES)) a");
                                            if (c11VarB0 != null) {
                                                strH2 = c11VarB0.h("href");
                                            } else {
                                                strH2 = null;
                                            }
                                            if (strH2 != null) {
                                            }
                                            throw new Exception();
                                        }
                                        return tk0Var;
                                    }
                                    frenchMangaProvider = frenchMangaProvider3;
                                    z = go2Var2;
                                } catch (Exception unused) {
                                    frenchMangaProvider2 = frenchMangaProvider3;
                                }
                            } catch (Exception unused2) {
                                go2Var2 = go2Var5;
                                frenchMangaProvider2 = frenchMangaProvider3;
                                frenchMangaProvider = frenchMangaProvider2;
                                z = go2Var2;
                                service = FrenchMangaService.Companion.build(INSTANCE.getBaseUrl());
                                serviceInitialized = true;
                                ((jo2) z).e(null);
                                return frenchMangaProvider.getBaseUrl();
                            }
                            service = FrenchMangaService.Companion.build(INSTANCE.getBaseUrl());
                            serviceInitialized = true;
                            ((jo2) z).e(null);
                            return frenchMangaProvider.getBaseUrl();
                        }
                        if (r3 == 3) {
                            frenchMangaService2 = (FrenchMangaService) c02431.L$2;
                            go2 go2Var6 = (go2) c02431.L$1;
                            frenchMangaProvider4 = (FrenchMangaProvider) c02431.L$0;
                            try {
                                o56.d(objFollowPage);
                                go2Var3 = go2Var6;
                                c11VarB0 = ((bx0) objFollowPage).b0("li.submenu:has(a:contains(ANIMES)) a");
                                if (c11VarB0 != null) {
                                    strH2 = c11VarB0.h("href");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 != null || strH2.length() == 0) {
                                    throw new Exception();
                                }
                                c02431.L$0 = frenchMangaProvider4;
                                c02431.L$1 = go2Var3;
                                c02431.L$2 = null;
                                c02431.label = 4;
                                objFollowPage = frenchMangaService2.followPage(strH2, c02431);
                                if (objFollowPage != tk0Var) {
                                    go2Var2 = go2Var3;
                                    frenchMangaProvider2 = frenchMangaProvider4;
                                    strConcat = ((tl3) objFollowPage).a.R.a.i;
                                    if (k24.m(strConcat, "/", false)) {
                                        strConcat = strConcat.concat("/");
                                    }
                                    UserPreferences userPreferences = UserPreferences.INSTANCE;
                                    userPreferences.setProviderCache(frenchMangaProvider2, UserPreferences.PROVIDER_URL, strConcat);
                                    userPreferences.setProviderCache(frenchMangaProvider2, UserPreferences.PROVIDER_LOGO, strConcat + "favicon-96x96.png");
                                }
                                return tk0Var;
                            } catch (Exception unused3) {
                                go2Var2 = go2Var6;
                                frenchMangaProvider2 = frenchMangaProvider4;
                            }
                        } else {
                            if (r3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            go2Var2 = (go2) c02431.L$1;
                            frenchMangaProvider2 = (FrenchMangaProvider) c02431.L$0;
                            try {
                                o56.d(objFollowPage);
                                go2Var2 = go2Var2;
                                strConcat = ((tl3) objFollowPage).a.R.a.i;
                                if (k24.m(strConcat, "/", false)) {
                                    strConcat = strConcat.concat("/");
                                }
                                UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                                userPreferences2.setProviderCache(frenchMangaProvider2, UserPreferences.PROVIDER_URL, strConcat);
                                userPreferences2.setProviderCache(frenchMangaProvider2, UserPreferences.PROVIDER_LOGO, strConcat + "favicon-96x96.png");
                            } catch (Exception unused4) {
                            }
                        }
                    }
                    frenchMangaProvider = frenchMangaProvider2;
                    z = go2Var2;
                    service = FrenchMangaService.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) z).e(null);
                    return frenchMangaProvider.getBaseUrl();
                    if (r13 == 0) {
                        try {
                            if (xv1.a(UserPreferences.INSTANCE.getProviderCache(frenchMangaProvider, UserPreferences.PROVIDER_AUTOUPDATE), "false")) {
                                z = go2Var;
                            }
                            service = FrenchMangaService.Companion.build(INSTANCE.getBaseUrl());
                            serviceInitialized = true;
                            ((jo2) z).e(null);
                            return frenchMangaProvider.getBaseUrl();
                        } catch (Throwable th) {
                            go2 go2Var7 = go2Var;
                            th = th;
                            z = go2Var7;
                            ((jo2) z).e(null);
                            throw th;
                        }
                    }
                    c02431.L$0 = frenchMangaProvider;
                    c02431.L$1 = go2Var;
                    c02431.L$2 = frenchMangaServiceBuildAddressFetcher;
                    c02431.label = 2;
                    home$default = FrenchMangaService.DefaultImpls.getHome$default(frenchMangaServiceBuildAddressFetcher, null, c02431, 1, null);
                    if (home$default != tk0Var) {
                        go2 go2Var8 = go2Var;
                        frenchMangaService = frenchMangaServiceBuildAddressFetcher;
                        go2Var2 = go2Var8;
                        frenchMangaProvider3 = frenchMangaProvider;
                        c11VarJ = ((bx0) home$default).a0("div.container > div.url-card").j();
                        if (c11VarJ != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        if (string == null) {
                        }
                        frenchMangaProvider = frenchMangaProvider3;
                        z = go2Var2;
                        service = FrenchMangaService.Companion.build(INSTANCE.getBaseUrl());
                        serviceInitialized = true;
                        ((jo2) z).e(null);
                        return frenchMangaProvider.getBaseUrl();
                    }
                    return tk0Var;
                } catch (Exception unused5) {
                    go2Var2 = go2Var;
                    frenchMangaProvider2 = frenchMangaProvider;
                }
                frenchMangaServiceBuildAddressFetcher = FrenchMangaService.Companion.buildAddressFetcher();
            } catch (Throwable th2) {
                th = th2;
                z = r3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r1 == r2) goto L32;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r32, int r33, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r34) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchMangaProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
