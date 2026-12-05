package com.streamflixreborn.streamflix.providers;

import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.dj1;
import defpackage.dk3;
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
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.nc0;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u95;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yg;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FrenchStreamProvider implements Provider, ProviderPortalUrl, ProviderConfigUrl {
    public static final FrenchStreamProvider INSTANCE;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static final String defaultPortalUrl;
    private static final go2 initializationMutex;
    private static final String language;
    private static final String name;
    private static final String portalUrl;
    private static Service service;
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
    public static final class FilmData {
        private final FilmMeta meta;
        private final Map<String, Map<String, String>> players;

        /* JADX WARN: Multi-variable type inference failed */
        public FilmData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FilmData copy$default(FilmData filmData, Map map, FilmMeta filmMeta, int i, Object obj) {
            if ((i & 1) != 0) {
                map = filmData.players;
            }
            if ((i & 2) != 0) {
                filmMeta = filmData.meta;
            }
            return filmData.copy(map, filmMeta);
        }

        public final Map<String, Map<String, String>> component1() {
            return this.players;
        }

        public final FilmMeta component2() {
            return this.meta;
        }

        public final FilmData copy(Map<String, ? extends Map<String, String>> map, FilmMeta filmMeta) {
            return new FilmData(map, filmMeta);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FilmData)) {
                return false;
            }
            FilmData filmData = (FilmData) obj;
            return xv1.a(this.players, filmData.players) && xv1.a(this.meta, filmData.meta);
        }

        public final FilmMeta getMeta() {
            return this.meta;
        }

        public final Map<String, Map<String, String>> getPlayers() {
            return this.players;
        }

        public int hashCode() {
            Map<String, Map<String, String>> map = this.players;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            FilmMeta filmMeta = this.meta;
            return iHashCode + (filmMeta != null ? filmMeta.hashCode() : 0);
        }

        public String toString() {
            return "FilmData(players=" + this.players + ", meta=" + this.meta + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FilmData(Map<String, ? extends Map<String, String>> map, FilmMeta filmMeta) {
            this.players = map;
            this.meta = filmMeta;
        }

        public /* synthetic */ FilmData(Map map, FilmMeta filmMeta, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : filmMeta);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FilmMeta {
        private final String affiche;
        private final String affiche2;
        private final String bkp;
        private final String tagz;
        private final String trailer;

        public FilmMeta() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ FilmMeta copy$default(FilmMeta filmMeta, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = filmMeta.affiche;
            }
            if ((i & 2) != 0) {
                str2 = filmMeta.affiche2;
            }
            if ((i & 4) != 0) {
                str3 = filmMeta.trailer;
            }
            if ((i & 8) != 0) {
                str4 = filmMeta.tagz;
            }
            if ((i & 16) != 0) {
                str5 = filmMeta.bkp;
            }
            String str6 = str5;
            String str7 = str3;
            return filmMeta.copy(str, str2, str7, str4, str6);
        }

        public final String component1() {
            return this.affiche;
        }

        public final String component2() {
            return this.affiche2;
        }

        public final String component3() {
            return this.trailer;
        }

        public final String component4() {
            return this.tagz;
        }

        public final String component5() {
            return this.bkp;
        }

        public final FilmMeta copy(String str, String str2, String str3, String str4, String str5) {
            return new FilmMeta(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FilmMeta)) {
                return false;
            }
            FilmMeta filmMeta = (FilmMeta) obj;
            return xv1.a(this.affiche, filmMeta.affiche) && xv1.a(this.affiche2, filmMeta.affiche2) && xv1.a(this.trailer, filmMeta.trailer) && xv1.a(this.tagz, filmMeta.tagz) && xv1.a(this.bkp, filmMeta.bkp);
        }

        public final String getAffiche() {
            return this.affiche;
        }

        public final String getAffiche2() {
            return this.affiche2;
        }

        public final String getBkp() {
            return this.bkp;
        }

        public final String getTagz() {
            return this.tagz;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public int hashCode() {
            String str = this.affiche;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.affiche2;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.trailer;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tagz;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.bkp;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            String str = this.affiche;
            String str2 = this.affiche2;
            String str3 = this.trailer;
            String str4 = this.tagz;
            String str5 = this.bkp;
            StringBuilder sbT = t00.t("FilmMeta(affiche=", str, ", affiche2=", str2, ", trailer=");
            sc0.u(sbT, str3, ", tagz=", str4, ", bkp=");
            return sc0.i(sbT, str5, ")");
        }

        public FilmMeta(String str, String str2, String str3, String str4, String str5) {
            this.affiche = str;
            this.affiche2 = str2;
            this.trailer = str3;
            this.tagz = str4;
            this.bkp = str5;
        }

        public /* synthetic */ FilmMeta(String str, String str2, String str3, String str4, String str5, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class SeasonData {
        private final String affiche;
        private final String alt_name;
        private final String full_url;
        private final String id;
        private final String serie_annee;
        private final String title;

        public SeasonData() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ SeasonData copy$default(SeasonData seasonData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = seasonData.affiche;
            }
            if ((i & 2) != 0) {
                str2 = seasonData.alt_name;
            }
            if ((i & 4) != 0) {
                str3 = seasonData.full_url;
            }
            if ((i & 8) != 0) {
                str4 = seasonData.id;
            }
            if ((i & 16) != 0) {
                str5 = seasonData.serie_annee;
            }
            if ((i & 32) != 0) {
                str6 = seasonData.title;
            }
            String str7 = str5;
            String str8 = str6;
            return seasonData.copy(str, str2, str3, str4, str7, str8);
        }

        public final String component1() {
            return this.affiche;
        }

        public final String component2() {
            return this.alt_name;
        }

        public final String component3() {
            return this.full_url;
        }

        public final String component4() {
            return this.id;
        }

        public final String component5() {
            return this.serie_annee;
        }

        public final String component6() {
            return this.title;
        }

        public final SeasonData copy(String str, String str2, String str3, String str4, String str5, String str6) {
            return new SeasonData(str, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SeasonData)) {
                return false;
            }
            SeasonData seasonData = (SeasonData) obj;
            return xv1.a(this.affiche, seasonData.affiche) && xv1.a(this.alt_name, seasonData.alt_name) && xv1.a(this.full_url, seasonData.full_url) && xv1.a(this.id, seasonData.id) && xv1.a(this.serie_annee, seasonData.serie_annee) && xv1.a(this.title, seasonData.title);
        }

        public final String getAffiche() {
            return this.affiche;
        }

        public final String getAlt_name() {
            return this.alt_name;
        }

        public final String getFull_url() {
            return this.full_url;
        }

        public final String getId() {
            return this.id;
        }

        public final String getSerie_annee() {
            return this.serie_annee;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.affiche;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.alt_name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.full_url;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.id;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.serie_annee;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.title;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            String str = this.affiche;
            String str2 = this.alt_name;
            String str3 = this.full_url;
            String str4 = this.id;
            String str5 = this.serie_annee;
            String str6 = this.title;
            StringBuilder sbT = t00.t("SeasonData(affiche=", str, ", alt_name=", str2, ", full_url=");
            sc0.u(sbT, str3, ", id=", str4, ", serie_annee=");
            return u95.g(sbT, str5, ", title=", str6, ")");
        }

        public SeasonData(String str, String str2, String str3, String str4, String str5, String str6) {
            this.affiche = str;
            this.alt_name = str2;
            this.full_url = str3;
            this.id = str4;
            this.serie_annee = str5;
            this.title = str6;
        }

        public /* synthetic */ SeasonData(String str, String str2, String str3, String str4, String str5, String str6, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
        }
    }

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
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$Service$Companion$special$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        String strA = dk3Var.a("Cookie");
                        ck3 ck3VarB = dk3Var.b();
                        if (strA != null) {
                            ck3VarB.d("Cookie", strA.concat("; fsschal=1"));
                        } else {
                            ck3VarB.d("Cookie", "fsschal=1");
                        }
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
                r74Var.w(FrenchStreamProvider.INSTANCE.getPortalUrl());
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.D(client);
                Object objB = r74Var.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getEpisodesData$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEpisodesData");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                if ((i & 4) != 0) {
                    str3 = "XMLHttpRequest";
                }
                return service.getEpisodesData(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getFilmData$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFilmData");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                if ((i & 4) != 0) {
                    str3 = "XMLHttpRequest";
                }
                return service.getFilmData(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getHome$default(Service service, String str, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHome");
                }
                if ((i & 1) != 0) {
                    str = "dle_skin=VFV1";
                }
                return service.getHome(str, qj0Var);
            }

            public static /* synthetic */ Object getItem$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItem");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                return service.getItem(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getMovie$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovie");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                return service.getMovie(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getRedirectLink$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRedirectLink");
                }
                if ((i & 4) != 0) {
                    str3 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/149.0.0.0 Safari/537.36";
                }
                return service.getRedirectLink(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getSeasonsData$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeasonsData");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                if ((i & 4) != 0) {
                    str3 = "XMLHttpRequest";
                }
                return service.getSeasonsData(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getTvShow$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShow");
                }
                if ((i & 2) != 0) {
                    str2 = "dle_skin=VFV1";
                }
                return service.getTvShow(str, str2, qj0Var);
            }

            public static /* synthetic */ Object postHome$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postHome");
                }
                if ((i & 1) != 0) {
                    str = "VFV25";
                }
                if ((i & 2) != 0) {
                    str2 = "yes";
                }
                if ((i & 4) != 0) {
                    str3 = "dle_skin=VFV25";
                }
                return service.postHome(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object search$default(Service service, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                return service.search(str, i, qj0Var);
            }
        }

        @mg1("engine/ajax/sx.php")
        Object getEpisodesData(@me3(TranslateLanguage.INDONESIAN) String str, @mk1("Cookie") String str2, @mk1("X-Requested-With") String str3, qj0<? super EpisodesData> qj0Var);

        @mg1("engine/ajax/film_api.php")
        Object getFilmData(@me3(TranslateLanguage.INDONESIAN) String str, @mk1("Cookie") String str2, @mk1("X-Requested-With") String str3, qj0<? super FilmData> qj0Var);

        @mg1("film-en-streaming/{genre}/page/{page}")
        Object getGenre(@tx2(encoded = true, value = "genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1(".")
        Object getHome(@mk1("Cookie") String str, qj0<? super bx0> qj0Var);

        @mg1
        Object getItem(@qv4 String str, @mk1("Cookie") String str2, qj0<? super bx0> qj0Var);

        @mg1("films/{id}")
        Object getMovie(@tx2(encoded = true, value = TranslateLanguage.INDONESIAN) String str, @mk1("Cookie") String str2, qj0<? super bx0> qj0Var);

        @mg1("films/page/{page}/")
        Object getMovies(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("xfsearch/actors/{id}/page/{page}")
        Object getPeople(@tx2(encoded = true, value = TranslateLanguage.INDONESIAN) String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1
        Object getRedirectLink(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super tl3<wl3>> qj0Var);

        @ew2("engine/ajax/get_seasons.php")
        @kc1
        Object getSeasonsData(@i91("serie_tag") String str, @mk1("Cookie") String str2, @mk1("X-Requested-With") String str3, qj0<? super List<SeasonData>> qj0Var);

        @mg1("s-tv/{id}")
        Object getTvShow(@tx2(encoded = true, value = TranslateLanguage.INDONESIAN) String str, @mk1("Cookie") String str2, qj0<? super bx0> qj0Var);

        @mg1("s-tv/page/{page}")
        Object getTvShows(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @ew2(".")
        @kc1
        Object postHome(@i91("skin_name") String str, @i91("action_skin_change") String str2, @mk1("Cookie") String str3, qj0<? super bx0> qj0Var);

        @ew2("engine/ajax/search.php")
        @kc1
        Object search(@i91("query") String str, @i91(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class VideoProvider {
        private final Number id;
        private final String lang;
        private final String name;
        private final int order;
        private final String url;

        public VideoProvider(Number number, int i, String str, String str2, String str3) {
            xv1.f(number, TranslateLanguage.INDONESIAN);
            xv1.f(str, "name");
            xv1.f(str2, "lang");
            xv1.f(str3, "url");
            this.id = number;
            this.order = i;
            this.name = str;
            this.lang = str2;
            this.url = str3;
        }

        public static /* synthetic */ VideoProvider copy$default(VideoProvider videoProvider, Number number, int i, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                number = videoProvider.id;
            }
            if ((i2 & 2) != 0) {
                i = videoProvider.order;
            }
            if ((i2 & 4) != 0) {
                str = videoProvider.name;
            }
            if ((i2 & 8) != 0) {
                str2 = videoProvider.lang;
            }
            if ((i2 & 16) != 0) {
                str3 = videoProvider.url;
            }
            String str4 = str3;
            String str5 = str;
            return videoProvider.copy(number, i, str5, str2, str4);
        }

        public final Number component1() {
            return this.id;
        }

        public final int component2() {
            return this.order;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.lang;
        }

        public final String component5() {
            return this.url;
        }

        public final VideoProvider copy(Number number, int i, String str, String str2, String str3) {
            xv1.f(number, TranslateLanguage.INDONESIAN);
            xv1.f(str, "name");
            xv1.f(str2, "lang");
            xv1.f(str3, "url");
            return new VideoProvider(number, i, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoProvider)) {
                return false;
            }
            VideoProvider videoProvider = (VideoProvider) obj;
            return xv1.a(this.id, videoProvider.id) && this.order == videoProvider.order && xv1.a(this.name, videoProvider.name) && xv1.a(this.lang, videoProvider.lang) && xv1.a(this.url, videoProvider.url);
        }

        public final Number getId() {
            return this.id;
        }

        public final String getLang() {
            return this.lang;
        }

        public final String getName() {
            return this.name;
        }

        public final int getOrder() {
            return this.order;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode() + sc0.c(sc0.c(cd2.e(this.order, this.id.hashCode() * 31, 31), 31, this.name), 31, this.lang);
        }

        public String toString() {
            Number number = this.id;
            int i = this.order;
            String str = this.name;
            String str2 = this.lang;
            String str3 = this.url;
            StringBuilder sb = new StringBuilder("VideoProvider(id=");
            sb.append(number);
            sb.append(", order=");
            sb.append(i);
            sb.append(", name=");
            sc0.u(sb, str, ", lang=", str2, ", url=");
            return sc0.i(sb, str3, ")");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {545, 548}, m = "getEpisodesBySeason")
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
            return FrenchStreamProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {575, 576}, m = "getGenre")
    public static final class C02451 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02451(qj0<? super C02451> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {73, 77, 79}, m = "getHome")
    public static final class C02461 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02461(qj0<? super C02461> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {354, 355, 358, 360, 370}, m = "getMovie")
    public static final class C02471 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C02471(qj0<? super C02471> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {294, 296}, m = "getMovies")
    public static final class C02481 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02481(qj0<? super C02481> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {599, 602}, m = "getPeople")
    public static final class C02491 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02491(qj0<? super C02491> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {731, 737, 770}, m = "getServers")
    public static final class C02501 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02501(qj0<? super C02501> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {433, 434, 435, 439, 444, 454}, m = "getTvShow")
    public static final class C02511 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C02511(qj0<? super C02511> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {315, 316}, m = "getTvShows")
    public static final class C02521 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02521(qj0<? super C02521> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {843, 850}, m = "getVideo")
    public static final class C02531 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02531(qj0<? super C02531> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$initializeService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {1034, 894}, m = "initializeService")
    public static final class C02541 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02541(qj0<? super C02541> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.initializeService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {1034, 865}, m = "onChangeUrl")
    public static final class C02551 extends sj0 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C02551(qj0<? super C02551> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchStreamProvider", f = "FrenchStreamProvider.kt", l = {223, 225, 236}, m = "search")
    public static final class C02561 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02561(qj0<? super C02561> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchStreamProvider.this.search(null, 0, this);
        }
    }

    static {
        FrenchStreamProvider frenchStreamProvider = new FrenchStreamProvider();
        INSTANCE = frenchStreamProvider;
        name = "FrenchStream";
        defaultPortalUrl = "https://fstream.info/";
        portalUrl = frenchStreamProvider.getDefaultPortalUrl();
        defaultBaseUrl = "https://fs16.lol/";
        baseUrl = frenchStreamProvider.getDefaultBaseUrl();
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        initializationMutex = new jo2();
    }

    private FrenchStreamProvider() {
    }

    public static /* synthetic */ List extractTvShowVersions$default(FrenchStreamProvider frenchStreamProvider, bx0 bx0Var, EpisodesData episodesData, int i, Object obj) {
        if ((i & 2) != 0) {
            episodesData = null;
        }
        return frenchStreamProvider.extractTvShowVersions(bx0Var, episodesData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initializeService(qj0<? super pu4> qj0Var) throws Throwable {
        C02541 c02541;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C02541) {
            c02541 = (C02541) qj0Var;
            int i = c02541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02541.label = i - Integer.MIN_VALUE;
            } else {
                c02541 = new C02541(qj0Var);
            }
        } else {
            c02541 = new C02541(qj0Var);
        }
        Object obj = c02541.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02541.label;
        pu4 pu4Var = pu4.a;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = initializationMutex;
                c02541.L$0 = go2Var3;
                c02541.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c02541);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02541.L$0;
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
            go2 go2Var4 = (go2) c02541.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            if (serviceInitialized) {
                ((jo2) go2Var).e(null);
                return pu4Var;
            }
            FrenchStreamProvider frenchStreamProvider = INSTANCE;
            c02541.L$0 = go2Var;
            c02541.label = 2;
            Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(frenchStreamProvider, false, c02541, 1, null);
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

    public final Object extractActors(bx0 bx0Var, qj0<? super List<? extends List<String>>> qj0Var) {
        String str;
        f11 f11VarA0 = bx0Var.a0("script");
        xv1.e(f11VarA0, "select(...)");
        String strA0 = ic0.a0(f11VarA0, "\n", null, null, FrenchStreamProvider$extractActors$scriptContent$1.INSTANCE, 30);
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("actorData\\s*=\\s*\\[(.*?)];", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(strA0);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strA0);
        return (b92VarA == null || (str = (String) ((z82) b92VarA.a()).get(1)) == null) ? j21.R : as3.o(as3.k(t00.c("\"(.+?)\\s*\\(.*?\\)\\s*-\\s*([^\"]+)\"", str), FrenchStreamProvider$extractActors$2$1.INSTANCE));
    }

    public final List<String> extractTvShowVersions(bx0 bx0Var, EpisodesData episodesData) {
        Map<String, Map<String, String>> vo;
        Map<String, Map<String, String>> vf;
        Map<String, Map<String, String>> vostfr;
        xv1.f(bx0Var, "document");
        List<String> listV = jc0.v("vostfr", "vf", "vo");
        ArrayList arrayList = new ArrayList();
        for (String str : listV) {
            if (episodesData != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -810675930) {
                    if (iHashCode != 3760) {
                        if (iHashCode == 3769 && str.equals("vo") && (vo = episodesData.getVo()) != null && !vo.isEmpty()) {
                            arrayList.add(str);
                        }
                    } else if (str.equals("vf") && (vf = episodesData.getVf()) != null && !vf.isEmpty()) {
                        arrayList.add(str);
                    }
                } else if (str.equals("vostfr") && (vostfr = episodesData.getVostfr()) != null && !vostfr.isEmpty()) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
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
            Service service2 = service;
            if (service2 == null) {
                xv1.q("service");
                throw null;
            }
            anonymousClass2.L$0 = str2;
            anonymousClass2.label = 2;
            episodesData$default = Service.DefaultImpls.getEpisodesData$default(service2, str2, null, null, anonymousClass2, 6, null);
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

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02451 c02451;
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
        c11 c11VarB2;
        String strH;
        String strH2;
        if (qj0Var instanceof C02451) {
            c02451 = (C02451) qj0Var;
            int i4 = c02451.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c02451.label = i4 - Integer.MIN_VALUE;
            } else {
                c02451 = new C02451(qj0Var);
            }
        } else {
            c02451 = new C02451(qj0Var);
        }
        Object obj = c02451.result;
        Object obj2 = tk0.R;
        int i5 = c02451.label;
        if (i5 == 0) {
            o56.d(obj);
            str2 = str;
            c02451.L$0 = str2;
            i2 = i;
            c02451.I$0 = i2;
            c02451.label = 1;
            if (initializeService(c02451) != obj2) {
            }
            return obj2;
        }
        if (i5 == 1) {
            i2 = c02451.I$0;
            String str4 = (String) c02451.L$0;
            o56.d(obj);
            str2 = str4;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c02451.L$0;
            o56.d(obj);
        }
        f11VarA0 = ((bx0) obj).a0("div#dle-content>div.short");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i3 = 0;
        while (i3 < size) {
            Object obj3 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj3;
            c11VarB0 = c11Var.b0("a.short-poster");
            if (c11VarB0 != null || (strH2 = c11VarB0.h("href")) == null) {
                strH0 = "";
            } else {
                strH0 = c24.h0(strH2, "/");
            }
            c11VarB1 = c11Var.b0("div.short-title");
            if (c11VarB1 != null) {
                strD0 = c11VarB1.d0();
            } else {
                strD0 = null;
            }
            if (strD0 == null) {
                strD0 = "";
            }
            c11VarB2 = c11Var.b0("img");
            if (c11VarB2 != null) {
                strH = c11VarB2.h("src");
            } else {
                strH = null;
            }
            arrayList.add(new Movie(strH0, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, false, 130812, null));
        }
        return new Genre(str3, "", arrayList);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c02451.L$0 = str2;
        c02451.label = 2;
        Object genre = service2.getGenre(str2, i2, c02451);
        if (genre != obj2) {
            str3 = str2;
            obj = genre;
            f11VarA0 = ((bx0) obj).a0("div#dle-content>div.short");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i3 = 0;
            while (i3 < size) {
                Object obj4 = f11VarA0.get(i3);
                i3++;
                c11 c11Var2 = (c11) obj4;
                c11VarB0 = c11Var2.b0("a.short-poster");
                if (c11VarB0 != null) {
                    strH0 = "";
                } else {
                    strH0 = "";
                }
                c11VarB1 = c11Var2.b0("div.short-title");
                if (c11VarB1 != null) {
                    strD0 = c11VarB1.d0();
                } else {
                    strD0 = null;
                }
                if (strD0 == null) {
                    strD0 = "";
                }
                c11VarB2 = c11Var2.b0("img");
                if (c11VarB2 != null) {
                    strH = c11VarB2.h("src");
                } else {
                    strH = null;
                }
                arrayList.add(new Movie(strH0, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, false, 130812, null));
            }
            return new Genre(str3, "", arrayList);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:129:0x030f  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x046f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0514  */
    /* JADX WARN: Code duplicated, block: B:223:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0145  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0162  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:64:0x016f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:67:0x0178  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0219  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0226  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r45v0, types: [com.streamflixreborn.streamflix.providers.FrenchStreamProvider] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02461 c02461;
        int i;
        bx0 bx0Var;
        String str;
        ArrayList arrayList;
        c11 c11Var;
        j21 j21Var;
        j21 j21Var2;
        ?? arrayList2;
        c11 c11Var2;
        ?? arrayList3;
        c11 c11Var3;
        ?? arrayList4;
        c11 c11Var4;
        ?? arrayList5;
        f11 f11VarA0;
        String strH;
        f11 f11VarA1;
        String strH2;
        f11 f11VarA2;
        String strH3;
        f11 f11VarA3;
        String strH4;
        f11 f11VarA4;
        ArrayList arrayList6;
        int size;
        int i2;
        int i3;
        c11 c11VarB0;
        String str2;
        String strA0;
        f11 f11VarA5;
        ArrayList arrayListU;
        int size2;
        int i4;
        boolean z;
        c11 c11Var5;
        c11 c11VarB1;
        String strH5;
        String strH0;
        boolean z2;
        c11 c11VarB2;
        String strD0;
        c11 c11VarB3;
        String strH6;
        String str3;
        c11 c11VarB4;
        String strH7;
        AppAdapter.Item tvShow;
        String str4;
        Object obj;
        c11 c11Var6;
        String string;
        String strD1;
        if (qj0Var instanceof C02461) {
            c02461 = (C02461) qj0Var;
            int i5 = c02461.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c02461.label = i5 - Integer.MIN_VALUE;
            } else {
                c02461 = new C02461(qj0Var);
            }
        } else {
            c02461 = new C02461(qj0Var);
        }
        Object home = c02461.result;
        tk0 tk0Var = tk0.R;
        int i6 = c02461.label;
        boolean z3 = true;
        if (i6 == 0) {
            o56.d(home);
            c02461.label = 1;
            if (initializeService(c02461) != tk0Var) {
            }
            return tk0Var;
        }
        if (i6 == 1) {
            o56.d(home);
        } else if (i6 == 2) {
            i = c02461.I$0;
            o56.d(home);
            bx0Var = (bx0) home;
        } else {
            if (i6 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c02461.I$0;
            o56.d(home);
            bx0Var = (bx0) home;
        }
        str = i != 0 ? "dle_skin=VFV25" : "dle_skin=VFV1";
        arrayList = new ArrayList();
        if (!c24.w(str, "VFV25", false)) {
            f11VarA4 = bx0Var.a0("section.vod-section");
            xv1.e(f11VarA4, "select(...)");
            arrayList6 = new ArrayList(kc0.B(f11VarA4, 10));
            size = f11VarA4.size();
            i2 = 0;
            while (i2 < size) {
                Object obj2 = f11VarA4.get(i2);
                i3 = i2 + 1;
                c11 c11Var7 = (c11) obj2;
                c11VarB0 = c11Var7.b0("> div.vod-header h2.vod-title-section");
                if (c11VarB0 != null) {
                    str2 = null;
                    String strX = c11VarB0.X();
                    xv1.e(strX, "ownText(...)");
                    String string2 = c24.p0(strX).toString();
                    f11 f11VarA6 = c11VarB0.a0("span");
                    xv1.e(f11VarA6, "select(...)");
                    c11Var6 = (c11) ic0.V(f11VarA6);
                    if (c11Var6 != null || (strD1 = c11Var6.d0()) == null) {
                        string = null;
                    } else {
                        string = c24.p0(strD1).toString();
                    }
                    strA0 = ic0.a0(yg.v(new String[]{string2, string}), " ", null, null, null, 62);
                } else {
                    str2 = null;
                    strA0 = "";
                }
                f11VarA5 = c11Var7.a0("> div.vod-wrap > div.vod-slider > article.vod-card");
                arrayListU = t00.u(f11VarA5, "select(...)");
                size2 = f11VarA5.size();
                i4 = 0;
                while (i4 < size2) {
                    Object obj3 = f11VarA5.get(i4);
                    int i7 = i4 + 1;
                    c11Var5 = (c11) obj3;
                    f11 f11Var = f11VarA4;
                    c11VarB1 = c11Var5.b0("a");
                    if (c11VarB1 == null) {
                        obj = str2;
                        z2 = z3;
                    } else {
                        strH5 = c11VarB1.h("href");
                        xv1.c(strH5);
                        strH0 = c24.h0(strH5, "/");
                        z2 = z3;
                        c11VarB2 = c11VarB1.b0("div.vod-name");
                        if (c11VarB2 != null) {
                            strD0 = c11VarB2.d0();
                        } else {
                            strD0 = str2;
                        }
                        if (strD0 == null) {
                            strD0 = "";
                        }
                        c11VarB3 = c11VarB1.b0("div.vod-poster > img");
                        if (c11VarB3 != null) {
                            strH6 = c11VarB3.h("src");
                        } else {
                            strH6 = str2;
                        }
                        if (strH6 == null) {
                            str3 = "";
                        } else {
                            str3 = strH6;
                        }
                        c11VarB4 = c11Var5.b0("> div.vod-br > span.vod-tag a");
                        if (c11VarB4 != null) {
                            strH7 = c11VarB4.h("href");
                        } else {
                            strH7 = str2;
                        }
                        if (strH7 == null) {
                            strH7 = "";
                        }
                        if (!k24.u(strH5, "/s-tv/", false) || c24.w(strH5, "-saison-", false) || c24.w(strD0, " - Saison ", false) || c24.w(strH7, "-serie", false)) {
                            String str5 = strD0;
                            if (z2) {
                                str4 = str3;
                            } else {
                                str4 = str2;
                            }
                            tvShow = new TvShow(strH0, str5, null, null, null, null, null, null, str3, str4, null, null, null, null, null, null, null, false, 261372, null);
                        } else {
                            tvShow = new Movie(strH0, strD0, null, null, null, null, null, null, str3, z2 ? str3 : str2, null, null, null, null, null, null, false, 130300, null);
                        }
                        obj = tvShow;
                    }
                    if (obj != null) {
                        arrayListU.add(obj);
                    }
                    f11VarA4 = f11Var;
                    i4 = i7;
                    size = size;
                    z3 = z2;
                    i3 = i3;
                }
                f11 f11Var2 = f11VarA4;
                int i8 = size;
                z = z3;
                int i9 = i3;
                if (arrayListU.isEmpty()) {
                    z3 = z;
                } else {
                    if (z) {
                        strA0 = "";
                    }
                    arrayList.add(new Category(strA0, arrayListU));
                    z3 = false;
                }
                arrayList6.add(pu4.a);
                f11VarA4 = f11Var2;
                size = i8;
                i2 = i9;
            }
            return arrayList;
        }
        f11 f11VarA7 = bx0Var.a0("div.pages.clearfix");
        xv1.e(f11VarA7, "select(...)");
        c11Var = (c11) ic0.W(1, f11VarA7);
        j21Var = j21.R;
        if (c11Var != null || (f11VarA3 = c11Var.a0("div.short")) == null) {
            j21Var2 = j21Var;
            arrayList2 = j21Var2;
        } else {
            j21Var2 = j21Var;
            arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
            int size3 = f11VarA3.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj4 = f11VarA3.get(i10);
                int i11 = i10 + 1;
                f11 f11Var3 = f11VarA3;
                c11 c11Var8 = (c11) obj4;
                int i12 = size3;
                c11 c11VarB5 = c11Var8.b0("a.short-poster");
                String strH1 = (c11VarB5 == null || (strH4 = c11VarB5.h("href")) == null) ? "" : c24.h0(strH4, "/");
                c11 c11VarB6 = c11Var8.b0("div.short-title");
                String strD2 = c11VarB6 != null ? c11VarB6.d0() : null;
                c11 c11VarB7 = c11Var8.b0("span.film-version");
                String strA1 = ic0.a0(yg.v(new String[]{strD2, c11VarB7 != null ? c11VarB7.d0() : null}), " - ", null, null, null, 62);
                c11 c11VarB8 = c11Var8.b0("img");
                String strH8 = c11VarB8 != null ? c11VarB8.h("src") : null;
                arrayList2.add(new TvShow(strH1, strA1, null, null, null, null, null, null, strH8 == null ? "" : strH8, null, null, null, null, null, null, null, null, false, 261884, null));
                size3 = i12;
                f11VarA3 = f11Var3;
                i10 = i11;
            }
        }
        arrayList.add(new Category("Nouveautés Séries", arrayList2));
        f11 f11VarA8 = bx0Var.a0("div.pages.clearfix");
        xv1.e(f11VarA8, "select(...)");
        c11Var2 = (c11) ic0.W(0, f11VarA8);
        if (c11Var2 != null || (f11VarA2 = c11Var2.a0("div.short")) == null) {
            arrayList3 = j21Var2;
        } else {
            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
            int size4 = f11VarA2.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj5 = f11VarA2.get(i13);
                i13++;
                f11 f11Var4 = f11VarA2;
                c11 c11Var9 = (c11) obj5;
                int i14 = size4;
                c11 c11VarB9 = c11Var9.b0("a.short-poster");
                String strH9 = (c11VarB9 == null || (strH3 = c11VarB9.h("href")) == null) ? "" : c24.h0(strH3, "/");
                c11 c11VarB10 = c11Var9.b0("div.short-title");
                String strD3 = c11VarB10 != null ? c11VarB10.d0() : null;
                String str6 = strD3 == null ? "" : strD3;
                c11 c11VarB11 = c11Var9.b0("img");
                String strH10 = c11VarB11 != null ? c11VarB11.h("src") : null;
                arrayList3.add(new Movie(strH9, str6, null, null, null, null, null, null, strH10 == null ? "" : strH10, null, null, null, null, null, null, null, false, 130812, null));
                size4 = i14;
                f11VarA2 = f11Var4;
            }
        }
        arrayList.add(new Category("Nouveautés Films", arrayList3));
        f11 f11VarA9 = bx0Var.a0("div.pages.clearfix");
        xv1.e(f11VarA9, "select(...)");
        c11Var3 = (c11) ic0.W(2, f11VarA9);
        if (c11Var3 != null || (f11VarA1 = c11Var3.a0("div.short")) == null) {
            arrayList4 = j21Var2;
        } else {
            arrayList4 = new ArrayList(kc0.B(f11VarA1, 10));
            int size5 = f11VarA1.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj6 = f11VarA1.get(i15);
                i15++;
                f11 f11Var5 = f11VarA1;
                c11 c11Var10 = (c11) obj6;
                int i16 = size5;
                c11 c11VarB12 = c11Var10.b0("a.short-poster");
                String strH11 = (c11VarB12 == null || (strH2 = c11VarB12.h("href")) == null) ? "" : c24.h0(strH2, "/");
                c11 c11VarB13 = c11Var10.b0("div.short-title");
                String strD4 = c11VarB13 != null ? c11VarB13.d0() : null;
                String str7 = strD4 == null ? "" : strD4;
                c11 c11VarB14 = c11Var10.b0("img");
                String strH12 = c11VarB14 != null ? c11VarB14.h("src") : null;
                arrayList4.add(new Movie(strH11, str7, null, null, null, null, null, null, strH12 == null ? "" : strH12, null, null, null, null, null, null, null, false, 130812, null));
                size5 = i16;
                f11VarA1 = f11Var5;
            }
        }
        arrayList.add(new Category("Ajouts de la Commu", arrayList4));
        f11 f11VarA10 = bx0Var.a0("div.pages.clearfix");
        xv1.e(f11VarA10, "select(...)");
        c11Var4 = (c11) ic0.W(3, f11VarA10);
        if (c11Var4 != null || (f11VarA0 = c11Var4.a0("div.short")) == null) {
            arrayList5 = j21Var2;
        } else {
            arrayList5 = new ArrayList(kc0.B(f11VarA0, 10));
            int size6 = f11VarA0.size();
            int i17 = 0;
            while (i17 < size6) {
                Object obj7 = f11VarA0.get(i17);
                i17++;
                c11 c11Var11 = (c11) obj7;
                c11 c11VarB15 = c11Var11.b0("a.short-poster");
                String strH13 = (c11VarB15 == null || (strH = c11VarB15.h("href")) == null) ? "" : c24.h0(strH, "/");
                c11 c11VarB16 = c11Var11.b0("div.short-title");
                String strD5 = c11VarB16 != null ? c11VarB16.d0() : null;
                String str8 = strD5 == null ? "" : strD5;
                c11 c11VarB17 = c11Var11.b0("img");
                String strH14 = c11VarB17 != null ? c11VarB17.h("src") : null;
                arrayList5.add(new Movie(strH13, str8, null, null, null, null, null, null, strH14 == null ? "" : strH14, null, null, null, null, null, null, null, false, 130812, null));
            }
        }
        arrayList.add(new Category("BOX OFFICE", arrayList5));
        return arrayList;
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c02461.I$0 = 0;
        c02461.label = 3;
        home = service2.getHome("dle_skin=VFV1", c02461);
        if (home != tk0Var) {
            i = 0;
            bx0Var = (bx0) home;
            if (i != 0) {
            }
            arrayList = new ArrayList();
            if (!c24.w(str, "VFV25", false)) {
                f11 f11VarA11 = bx0Var.a0("div.pages.clearfix");
                xv1.e(f11VarA11, "select(...)");
                c11Var = (c11) ic0.W(1, f11VarA11);
                j21Var = j21.R;
                if (c11Var != null) {
                    j21Var2 = j21Var;
                    arrayList2 = j21Var2;
                } else {
                    j21Var2 = j21Var;
                    arrayList2 = j21Var2;
                }
                arrayList.add(new Category("Nouveautés Séries", arrayList2));
                f11 f11VarA12 = bx0Var.a0("div.pages.clearfix");
                xv1.e(f11VarA12, "select(...)");
                c11Var2 = (c11) ic0.W(0, f11VarA12);
                if (c11Var2 != null) {
                    arrayList3 = j21Var2;
                } else {
                    arrayList3 = j21Var2;
                }
                arrayList.add(new Category("Nouveautés Films", arrayList3));
                f11 f11VarA13 = bx0Var.a0("div.pages.clearfix");
                xv1.e(f11VarA13, "select(...)");
                c11Var3 = (c11) ic0.W(2, f11VarA13);
                if (c11Var3 != null) {
                    arrayList4 = j21Var2;
                } else {
                    arrayList4 = j21Var2;
                }
                arrayList.add(new Category("Ajouts de la Commu", arrayList4));
                f11 f11VarA14 = bx0Var.a0("div.pages.clearfix");
                xv1.e(f11VarA14, "select(...)");
                c11Var4 = (c11) ic0.W(3, f11VarA14);
                if (c11Var4 != null) {
                    arrayList5 = j21Var2;
                } else {
                    arrayList5 = j21Var2;
                }
                arrayList.add(new Category("BOX OFFICE", arrayList5));
                return arrayList;
            }
            f11VarA4 = bx0Var.a0("section.vod-section");
            xv1.e(f11VarA4, "select(...)");
            arrayList6 = new ArrayList(kc0.B(f11VarA4, 10));
            size = f11VarA4.size();
            i2 = 0;
            while (i2 < size) {
                Object obj8 = f11VarA4.get(i2);
                i3 = i2 + 1;
                c11 c11Var12 = (c11) obj8;
                c11VarB0 = c11Var12.b0("> div.vod-header h2.vod-title-section");
                if (c11VarB0 != null) {
                    str2 = null;
                    String strX2 = c11VarB0.X();
                    xv1.e(strX2, "ownText(...)");
                    String string3 = c24.p0(strX2).toString();
                    f11 f11VarA15 = c11VarB0.a0("span");
                    xv1.e(f11VarA15, "select(...)");
                    c11Var6 = (c11) ic0.V(f11VarA15);
                    if (c11Var6 != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    strA0 = ic0.a0(yg.v(new String[]{string3, string}), " ", null, null, null, 62);
                } else {
                    str2 = null;
                    strA0 = "";
                }
                f11VarA5 = c11Var12.a0("> div.vod-wrap > div.vod-slider > article.vod-card");
                arrayListU = t00.u(f11VarA5, "select(...)");
                size2 = f11VarA5.size();
                i4 = 0;
                while (i4 < size2) {
                    Object obj9 = f11VarA5.get(i4);
                    int i18 = i4 + 1;
                    c11Var5 = (c11) obj9;
                    f11 f11Var6 = f11VarA4;
                    c11VarB1 = c11Var5.b0("a");
                    if (c11VarB1 == null) {
                        obj = str2;
                        z2 = z3;
                    } else {
                        strH5 = c11VarB1.h("href");
                        xv1.c(strH5);
                        strH0 = c24.h0(strH5, "/");
                        z2 = z3;
                        c11VarB2 = c11VarB1.b0("div.vod-name");
                        if (c11VarB2 != null) {
                            strD0 = c11VarB2.d0();
                        } else {
                            strD0 = str2;
                        }
                        if (strD0 == null) {
                            strD0 = "";
                        }
                        c11VarB3 = c11VarB1.b0("div.vod-poster > img");
                        if (c11VarB3 != null) {
                            strH6 = c11VarB3.h("src");
                        } else {
                            strH6 = str2;
                        }
                        if (strH6 == null) {
                            str3 = "";
                        } else {
                            str3 = strH6;
                        }
                        c11VarB4 = c11Var5.b0("> div.vod-br > span.vod-tag a");
                        if (c11VarB4 != null) {
                            strH7 = c11VarB4.h("href");
                        } else {
                            strH7 = str2;
                        }
                        if (strH7 == null) {
                            strH7 = "";
                        }
                        if (k24.u(strH5, "/s-tv/", false)) {
                            String str9 = strD0;
                            if (z2) {
                                str4 = str3;
                            } else {
                                str4 = str2;
                            }
                            tvShow = new TvShow(strH0, str9, null, null, null, null, null, null, str3, str4, null, null, null, null, null, null, null, false, 261372, null);
                        } else {
                            String str10 = strD0;
                            if (z2) {
                                str4 = str3;
                            } else {
                                str4 = str2;
                            }
                            tvShow = new TvShow(strH0, str10, null, null, null, null, null, null, str3, str4, null, null, null, null, null, null, null, false, 261372, null);
                        }
                        obj = tvShow;
                    }
                    if (obj != null) {
                        arrayListU.add(obj);
                    }
                    f11VarA4 = f11Var6;
                    i4 = i18;
                    size = size;
                    z3 = z2;
                    i3 = i3;
                }
                f11 f11Var7 = f11VarA4;
                int i19 = size;
                z = z3;
                int i20 = i3;
                if (arrayListU.isEmpty()) {
                    if (z) {
                        strA0 = "";
                    }
                    arrayList.add(new Category(strA0, arrayListU));
                    z3 = false;
                } else {
                    z3 = z;
                }
                arrayList6.add(pu4.a);
                f11VarA4 = f11Var7;
                size = i19;
                i2 = i20;
            }
            return arrayList;
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_LOGO);
        return providerCache.length() == 0 ? t00.p(INSTANCE.getPortalUrl(), "favicon-96x96.png") : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:110:0x0229  */
    /* JADX WARN: Code duplicated, block: B:111:0x022e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0241  */
    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:118:0x0255  */
    /* JADX WARN: Code duplicated, block: B:119:0x0258  */
    /* JADX WARN: Code duplicated, block: B:122:0x0262  */
    /* JADX WARN: Code duplicated, block: B:123:0x0269  */
    /* JADX WARN: Code duplicated, block: B:126:0x0283 A[LOOP:0: B:125:0x0281->B:126:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:142:0x030c  */
    /* JADX WARN: Code duplicated, block: B:152:0x035d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0375 A[LOOP:3: B:154:0x036f->B:156:0x0375, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x02e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6 A[Catch: Exception -> 0x012c, TRY_LEAVE, TryCatch #0 {Exception -> 0x012c, blocks: (B:40:0x00f2, B:42:0x00f6), top: B:163:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x015d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    /* JADX WARN: Code duplicated, block: B:74:0x016b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    /* JADX WARN: Code duplicated, block: B:80:0x0189  */
    /* JADX WARN: Code duplicated, block: B:82:0x019b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v20, types: [j21] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C02471 c02471;
        String str2;
        FrenchStreamProvider frenchStreamProvider;
        String str3;
        FrenchStreamProvider frenchStreamProvider2;
        bx0 bx0Var;
        String strF0;
        Object objExtractActors;
        bx0 bx0Var2;
        String str4;
        FrenchStreamProvider frenchStreamProvider3;
        String str5;
        List list;
        FrenchStreamProvider frenchStreamProvider4;
        List list2;
        FrenchStreamProvider frenchStreamProvider5;
        bx0 bx0Var3;
        String str6;
        Service service2;
        Object filmData$default;
        List<List> list3;
        String str7;
        bx0 bx0Var4;
        FrenchStreamProvider frenchStreamProvider6;
        FilmData filmData;
        String strConcat;
        String affiche;
        String affiche2;
        c11 c11VarB0;
        String str8;
        String str9;
        String str10;
        String str11;
        Double d;
        Object rating;
        String str12;
        String str13;
        String str14;
        String str15;
        FilmMeta meta;
        FilmMeta meta2;
        FilmMeta meta3;
        String trailer;
        c11 c11VarB1;
        String strH;
        String str16;
        c11 c11VarB2;
        String str17;
        c11 c11VarB3;
        String string;
        Integer numK;
        int iIntValue;
        Integer numK2;
        int iIntValue2;
        Integer num;
        Integer num2;
        c11 c11VarB4;
        String strD0;
        f11 f11VarI;
        ArrayList arrayList;
        int size;
        int i;
        boolean zIsEmpty;
        List listP;
        f11 f11VarA0;
        int size2;
        int i2;
        Object obj;
        c11 c11Var;
        ?? arrayList2;
        ArrayList arrayList3;
        f11 f11VarA1;
        c11 c11VarB5;
        String strD1;
        String strD2;
        c11 c11VarB6;
        String strD3;
        String string2;
        if (qj0Var instanceof C02471) {
            c02471 = (C02471) qj0Var;
            int i3 = c02471.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02471.label = i3 - Integer.MIN_VALUE;
            } else {
                c02471 = new C02471(qj0Var);
            }
        } else {
            c02471 = new C02471(qj0Var);
        }
        C02471 c02472 = c02471;
        Object item$default = c02472.result;
        tk0 tk0Var = tk0.R;
        int i4 = c02472.label;
        if (i4 == 0) {
            o56.d(item$default);
            c02472.L$0 = this;
            str2 = str;
            c02472.L$1 = str2;
            c02472.label = 1;
            if (initializeService(c02472) != tk0Var) {
                frenchStreamProvider = this;
            }
            return tk0Var;
        }
        if (i4 == 1) {
            String str18 = (String) c02472.L$1;
            FrenchStreamProvider frenchStreamProvider7 = (FrenchStreamProvider) c02472.L$0;
            o56.d(item$default);
            str2 = str18;
            frenchStreamProvider = frenchStreamProvider7;
        } else {
            if (i4 == 2) {
                str3 = (String) c02472.L$1;
                frenchStreamProvider2 = (FrenchStreamProvider) c02472.L$0;
                o56.d(item$default);
                bx0Var = (bx0) item$default;
                strF0 = c24.f0(str3, "newsid=", str3);
                c02472.L$0 = frenchStreamProvider2;
                c02472.L$1 = str3;
                c02472.L$2 = bx0Var;
                c02472.L$3 = strF0;
                c02472.label = 3;
                objExtractActors = frenchStreamProvider2.extractActors(bx0Var, c02472);
                if (objExtractActors != tk0Var) {
                    bx0Var2 = bx0Var;
                    str4 = str3;
                    frenchStreamProvider3 = frenchStreamProvider2;
                    str5 = strF0;
                    item$default = objExtractActors;
                    list = (List) item$default;
                    service2 = service;
                    if (service2 != null) {
                        frenchStreamProvider4 = frenchStreamProvider3;
                        xv1.q("service");
                        throw null;
                    }
                    c02472.L$0 = frenchStreamProvider3;
                    c02472.L$1 = str4;
                    c02472.L$2 = bx0Var2;
                    c02472.L$3 = list;
                    c02472.label = 4;
                    frenchStreamProvider4 = frenchStreamProvider3;
                    filmData$default = Service.DefaultImpls.getFilmData$default(service2, str5, null, null, c02472, 6, null);
                    c02472 = c02472;
                    if (filmData$default != tk0Var) {
                        list2 = list;
                        item$default = filmData$default;
                        frenchStreamProvider5 = frenchStreamProvider4;
                        bx0Var3 = bx0Var2;
                        str6 = str4;
                        filmData = (FilmData) item$default;
                        String str19 = str6;
                        list3 = list2;
                        str7 = str19;
                        FrenchStreamProvider frenchStreamProvider8 = frenchStreamProvider5;
                        bx0Var4 = bx0Var3;
                        frenchStreamProvider6 = frenchStreamProvider8;
                        if (filmData != null) {
                            strConcat = null;
                        } else {
                            strConcat = null;
                        }
                        if (filmData != null) {
                            affiche = null;
                        } else {
                            affiche = null;
                        }
                        if (filmData != null) {
                            affiche2 = null;
                        } else {
                            affiche2 = null;
                        }
                        c11VarB0 = bx0Var4.b0("div.fr-votes");
                        if (c11VarB0 != null) {
                            c02472.L$0 = str7;
                            c02472.L$1 = bx0Var4;
                            c02472.L$2 = list3;
                            c02472.L$3 = strConcat;
                            c02472.L$4 = affiche;
                            c02472.L$5 = affiche2;
                            c02472.label = 5;
                            rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                            if (rating != tk0Var) {
                                str12 = affiche2;
                                str13 = str7;
                                item$default = rating;
                                str14 = strConcat;
                                str15 = affiche;
                            }
                        } else {
                            str8 = affiche2;
                            str9 = str7;
                            str10 = strConcat;
                            str11 = affiche;
                            d = null;
                        }
                        c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                        if (c11VarB1 != null) {
                            strH = c11VarB1.h("content");
                        } else {
                            strH = null;
                        }
                        if (strH == null) {
                            str16 = "";
                        } else {
                            str16 = strH;
                        }
                        c11VarB2 = bx0Var4.b0("div#s-desc");
                        if (c11VarB2 == null) {
                            str17 = "";
                        } else {
                            c11VarB6 = c11VarB2.b0("p.desc-text");
                            if (c11VarB6 != null) {
                                c11VarB6.H();
                            }
                            strD3 = c11VarB2.d0();
                            if (strD3 != null) {
                                str17 = "";
                            } else {
                                str17 = "";
                            }
                        }
                        c11VarB3 = bx0Var4.b0("span.release_date");
                        if (c11VarB3 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        String strL = bx0Var4.a0("span.runtime").l();
                        xv1.e(strL, "text(...)");
                        String strF1 = c24.f0(strL, " ", strL);
                        numK = j24.k(c24.i0(strF1, "h", strF1));
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        numK2 = j24.k(c24.p0(c24.f0(strF1, "h", strF1)).toString());
                        if (numK2 != null) {
                            iIntValue2 = numK2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        num = new Integer((iIntValue * 60) + iIntValue2);
                        if (num.intValue() != 0) {
                            num2 = num;
                        } else {
                            num2 = null;
                        }
                        c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                        if (c11VarB4 != null) {
                            strD0 = c11VarB4.d0();
                        } else {
                            strD0 = null;
                        }
                        f11VarI = bx0Var4.a0("span.genres").i("a");
                        arrayList = new ArrayList();
                        size = f11VarI.size();
                        i = 0;
                        while (i < size) {
                            Object obj2 = f11VarI.get(i);
                            i++;
                            c11 c11Var2 = (c11) obj2;
                            String strH2 = c11Var2.h("href");
                            xv1.e(strH2, "attr(...)");
                            String strH0 = c24.h0(c24.l0(strH2, "/"), "/");
                            String strD4 = c11Var2.d0();
                            xv1.e(strD4, "text(...)");
                            arrayList.add(new Genre(strH0, strD4, null, 4, null));
                        }
                        zIsEmpty = arrayList.isEmpty();
                        listP = arrayList;
                        if (zIsEmpty) {
                            listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                        }
                        List list4 = listP;
                        f11VarA0 = bx0Var4.a0("ul#s-list li");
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
                            c11VarB5 = ((c11) obj).b0("span");
                            if (c11VarB5 == null) {
                            }
                        }
                        c11Var = (c11) obj;
                        if (c11Var != null) {
                            arrayList2 = j21.R;
                        } else {
                            arrayList2 = j21.R;
                        }
                        ?? r29 = arrayList2;
                        arrayList3 = new ArrayList(kc0.B(list3, 10));
                        for (List list5 : list3) {
                            arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                        }
                        return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list4, r29, arrayList3, null, false, 101376, null);
                    }
                    list2 = list;
                    frenchStreamProvider5 = frenchStreamProvider4;
                    bx0Var3 = bx0Var2;
                    str6 = str4;
                    String str20 = str6;
                    list3 = list2;
                    str7 = str20;
                    FrenchStreamProvider frenchStreamProvider9 = frenchStreamProvider5;
                    bx0Var4 = bx0Var3;
                    frenchStreamProvider6 = frenchStreamProvider9;
                    filmData = null;
                    if (filmData != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                    if (filmData != null) {
                        affiche = null;
                    } else {
                        affiche = null;
                    }
                    if (filmData != null) {
                        affiche2 = null;
                    } else {
                        affiche2 = null;
                    }
                    c11VarB0 = bx0Var4.b0("div.fr-votes");
                    if (c11VarB0 != null) {
                        c02472.L$0 = str7;
                        c02472.L$1 = bx0Var4;
                        c02472.L$2 = list3;
                        c02472.L$3 = strConcat;
                        c02472.L$4 = affiche;
                        c02472.L$5 = affiche2;
                        c02472.label = 5;
                        rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                        if (rating != tk0Var) {
                            str12 = affiche2;
                            str13 = str7;
                            item$default = rating;
                            str14 = strConcat;
                            str15 = affiche;
                        }
                    } else {
                        str8 = affiche2;
                        str9 = str7;
                        str10 = strConcat;
                        str11 = affiche;
                        d = null;
                    }
                    c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                    if (c11VarB1 != null) {
                        strH = c11VarB1.h("content");
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        str16 = "";
                    } else {
                        str16 = strH;
                    }
                    c11VarB2 = bx0Var4.b0("div#s-desc");
                    if (c11VarB2 == null) {
                        str17 = "";
                    } else {
                        c11VarB6 = c11VarB2.b0("p.desc-text");
                        if (c11VarB6 != null) {
                            c11VarB6.H();
                        }
                        strD3 = c11VarB2.d0();
                        if (strD3 != null) {
                            str17 = "";
                        } else {
                            str17 = "";
                        }
                    }
                    c11VarB3 = bx0Var4.b0("span.release_date");
                    if (c11VarB3 != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    String strL2 = bx0Var4.a0("span.runtime").l();
                    xv1.e(strL2, "text(...)");
                    String strF2 = c24.f0(strL2, " ", strL2);
                    numK = j24.k(c24.i0(strF2, "h", strF2));
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    numK2 = j24.k(c24.p0(c24.f0(strF2, "h", strF2)).toString());
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    num = new Integer((iIntValue * 60) + iIntValue2);
                    if (num.intValue() != 0) {
                        num2 = num;
                    } else {
                        num2 = null;
                    }
                    c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                    if (c11VarB4 != null) {
                        strD0 = c11VarB4.d0();
                    } else {
                        strD0 = null;
                    }
                    f11VarI = bx0Var4.a0("span.genres").i("a");
                    arrayList = new ArrayList();
                    size = f11VarI.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = f11VarI.get(i);
                        i++;
                        c11 c11Var3 = (c11) obj3;
                        String strH3 = c11Var3.h("href");
                        xv1.e(strH3, "attr(...)");
                        String strH1 = c24.h0(c24.l0(strH3, "/"), "/");
                        String strD5 = c11Var3.d0();
                        xv1.e(strD5, "text(...)");
                        arrayList.add(new Genre(strH1, strD5, null, 4, null));
                    }
                    zIsEmpty = arrayList.isEmpty();
                    listP = arrayList;
                    if (zIsEmpty) {
                        listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                    }
                    List list6 = listP;
                    f11VarA0 = bx0Var4.a0("ul#s-list li");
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
                        c11VarB5 = ((c11) obj).b0("span");
                        if (c11VarB5 == null) {
                        }
                    }
                    c11Var = (c11) obj;
                    if (c11Var != null) {
                        arrayList2 = j21.R;
                    } else {
                        arrayList2 = j21.R;
                    }
                    ?? r210 = arrayList2;
                    arrayList3 = new ArrayList(kc0.B(list3, 10));
                    while (r2.hasNext()) {
                        arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                    }
                    return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list6, r210, arrayList3, null, false, 101376, null);
                }
                return tk0Var;
            }
            if (i4 == 3) {
                String str21 = (String) c02472.L$3;
                bx0 bx0Var5 = (bx0) c02472.L$2;
                String str22 = (String) c02472.L$1;
                FrenchStreamProvider frenchStreamProvider10 = (FrenchStreamProvider) c02472.L$0;
                o56.d(item$default);
                bx0Var2 = bx0Var5;
                str4 = str22;
                str5 = str21;
                frenchStreamProvider3 = frenchStreamProvider10;
                list = (List) item$default;
                try {
                    service2 = service;
                    if (service2 != null) {
                        c02472.L$0 = frenchStreamProvider3;
                        c02472.L$1 = str4;
                        c02472.L$2 = bx0Var2;
                        c02472.L$3 = list;
                        c02472.label = 4;
                        frenchStreamProvider4 = frenchStreamProvider3;
                        try {
                            filmData$default = Service.DefaultImpls.getFilmData$default(service2, str5, null, null, c02472, 6, null);
                            c02472 = c02472;
                            if (filmData$default != tk0Var) {
                                list2 = list;
                                item$default = filmData$default;
                                frenchStreamProvider5 = frenchStreamProvider4;
                                bx0Var3 = bx0Var2;
                                str6 = str4;
                                filmData = (FilmData) item$default;
                                String str110 = str6;
                                list3 = list2;
                                str7 = str110;
                                FrenchStreamProvider frenchStreamProvider11 = frenchStreamProvider5;
                                bx0Var4 = bx0Var3;
                                frenchStreamProvider6 = frenchStreamProvider11;
                                if (filmData != null) {
                                    strConcat = null;
                                } else {
                                    strConcat = null;
                                }
                                if (filmData != null) {
                                    affiche = null;
                                } else {
                                    affiche = null;
                                }
                                if (filmData != null) {
                                    affiche2 = null;
                                } else {
                                    affiche2 = null;
                                }
                                c11VarB0 = bx0Var4.b0("div.fr-votes");
                                if (c11VarB0 != null) {
                                    c02472.L$0 = str7;
                                    c02472.L$1 = bx0Var4;
                                    c02472.L$2 = list3;
                                    c02472.L$3 = strConcat;
                                    c02472.L$4 = affiche;
                                    c02472.L$5 = affiche2;
                                    c02472.label = 5;
                                    rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                                    if (rating != tk0Var) {
                                        str12 = affiche2;
                                        str13 = str7;
                                        item$default = rating;
                                        str14 = strConcat;
                                        str15 = affiche;
                                    }
                                } else {
                                    str8 = affiche2;
                                    str9 = str7;
                                    str10 = strConcat;
                                    str11 = affiche;
                                    d = null;
                                }
                                c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                                if (c11VarB1 != null) {
                                    strH = c11VarB1.h("content");
                                } else {
                                    strH = null;
                                }
                                if (strH == null) {
                                    str16 = "";
                                } else {
                                    str16 = strH;
                                }
                                c11VarB2 = bx0Var4.b0("div#s-desc");
                                if (c11VarB2 == null) {
                                    str17 = "";
                                } else {
                                    c11VarB6 = c11VarB2.b0("p.desc-text");
                                    if (c11VarB6 != null) {
                                        c11VarB6.H();
                                    }
                                    strD3 = c11VarB2.d0();
                                    if (strD3 != null) {
                                        str17 = "";
                                    } else {
                                        str17 = "";
                                    }
                                }
                                c11VarB3 = bx0Var4.b0("span.release_date");
                                if (c11VarB3 != null) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                String strL3 = bx0Var4.a0("span.runtime").l();
                                xv1.e(strL3, "text(...)");
                                String strF3 = c24.f0(strL3, " ", strL3);
                                numK = j24.k(c24.i0(strF3, "h", strF3));
                                if (numK != null) {
                                    iIntValue = numK.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numK2 = j24.k(c24.p0(c24.f0(strF3, "h", strF3)).toString());
                                if (numK2 != null) {
                                    iIntValue2 = numK2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                num = new Integer((iIntValue * 60) + iIntValue2);
                                if (num.intValue() != 0) {
                                    num2 = num;
                                } else {
                                    num2 = null;
                                }
                                c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                                if (c11VarB4 != null) {
                                    strD0 = c11VarB4.d0();
                                } else {
                                    strD0 = null;
                                }
                                f11VarI = bx0Var4.a0("span.genres").i("a");
                                arrayList = new ArrayList();
                                size = f11VarI.size();
                                i = 0;
                                while (i < size) {
                                    Object obj4 = f11VarI.get(i);
                                    i++;
                                    c11 c11Var4 = (c11) obj4;
                                    String strH4 = c11Var4.h("href");
                                    xv1.e(strH4, "attr(...)");
                                    String strH5 = c24.h0(c24.l0(strH4, "/"), "/");
                                    String strD6 = c11Var4.d0();
                                    xv1.e(strD6, "text(...)");
                                    arrayList.add(new Genre(strH5, strD6, null, 4, null));
                                }
                                zIsEmpty = arrayList.isEmpty();
                                listP = arrayList;
                                if (zIsEmpty) {
                                    listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                                }
                                List list7 = listP;
                                f11VarA0 = bx0Var4.a0("ul#s-list li");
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
                                    c11VarB5 = ((c11) obj).b0("span");
                                    if (c11VarB5 == null) {
                                    }
                                }
                                c11Var = (c11) obj;
                                if (c11Var != null) {
                                    arrayList2 = j21.R;
                                } else {
                                    arrayList2 = j21.R;
                                }
                                ?? r211 = arrayList2;
                                arrayList3 = new ArrayList(kc0.B(list3, 10));
                                while (r2.hasNext()) {
                                    arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                                }
                                return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list7, r211, arrayList3, null, false, 101376, null);
                            }
                        } catch (Exception unused) {
                            c02472 = c02472;
                            list2 = list;
                            frenchStreamProvider5 = frenchStreamProvider4;
                            bx0Var3 = bx0Var2;
                            str6 = str4;
                            String str23 = str6;
                            list3 = list2;
                            str7 = str23;
                            FrenchStreamProvider frenchStreamProvider12 = frenchStreamProvider5;
                            bx0Var4 = bx0Var3;
                            frenchStreamProvider6 = frenchStreamProvider12;
                            filmData = null;
                        }
                        return tk0Var;
                    }
                    frenchStreamProvider4 = frenchStreamProvider3;
                    try {
                        xv1.q("service");
                        throw null;
                    } catch (Exception unused2) {
                    }
                    while (true) {
                        if (i2 < size2) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i2);
                        i2++;
                        c11VarB5 = ((c11) obj).b0("span");
                        if (c11VarB5 == null) {
                        }
                    }
                } catch (Exception unused3) {
                    frenchStreamProvider4 = frenchStreamProvider3;
                }
                list2 = list;
                frenchStreamProvider5 = frenchStreamProvider4;
                bx0Var3 = bx0Var2;
                str6 = str4;
                String str24 = str6;
                list3 = list2;
                str7 = str24;
                FrenchStreamProvider frenchStreamProvider13 = frenchStreamProvider5;
                bx0Var4 = bx0Var3;
                frenchStreamProvider6 = frenchStreamProvider13;
                filmData = null;
                if (filmData != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (filmData != null) {
                    affiche = null;
                } else {
                    affiche = null;
                }
                if (filmData != null) {
                    affiche2 = null;
                } else {
                    affiche2 = null;
                }
                c11VarB0 = bx0Var4.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02472.L$0 = str7;
                    c02472.L$1 = bx0Var4;
                    c02472.L$2 = list3;
                    c02472.L$3 = strConcat;
                    c02472.L$4 = affiche;
                    c02472.L$5 = affiche2;
                    c02472.label = 5;
                    rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        item$default = rating;
                        str14 = strConcat;
                        str15 = affiche;
                    }
                    return tk0Var;
                }
                str8 = affiche2;
                str9 = str7;
                str10 = strConcat;
                str11 = affiche;
                d = null;
                c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    strH = c11VarB1.h("content");
                } else {
                    strH = null;
                }
                if (strH == null) {
                    str16 = "";
                } else {
                    str16 = strH;
                }
                c11VarB2 = bx0Var4.b0("div#s-desc");
                if (c11VarB2 == null) {
                    str17 = "";
                } else {
                    c11VarB6 = c11VarB2.b0("p.desc-text");
                    if (c11VarB6 != null) {
                        c11VarB6.H();
                    }
                    strD3 = c11VarB2.d0();
                    if (strD3 != null) {
                        str17 = "";
                    } else {
                        str17 = "";
                    }
                }
                c11VarB3 = bx0Var4.b0("span.release_date");
                if (c11VarB3 != null) {
                    string = null;
                } else {
                    string = null;
                }
                String strL4 = bx0Var4.a0("span.runtime").l();
                xv1.e(strL4, "text(...)");
                String strF4 = c24.f0(strL4, " ", strL4);
                numK = j24.k(c24.i0(strF4, "h", strF4));
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                numK2 = j24.k(c24.p0(c24.f0(strF4, "h", strF4)).toString());
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                num = new Integer((iIntValue * 60) + iIntValue2);
                if (num.intValue() != 0) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    strD0 = c11VarB4.d0();
                } else {
                    strD0 = null;
                }
                f11VarI = bx0Var4.a0("span.genres").i("a");
                arrayList = new ArrayList();
                size = f11VarI.size();
                i = 0;
                while (i < size) {
                    Object obj5 = f11VarI.get(i);
                    i++;
                    c11 c11Var5 = (c11) obj5;
                    String strH6 = c11Var5.h("href");
                    xv1.e(strH6, "attr(...)");
                    String strH7 = c24.h0(c24.l0(strH6, "/"), "/");
                    String strD7 = c11Var5.d0();
                    xv1.e(strD7, "text(...)");
                    arrayList.add(new Genre(strH7, strD7, null, 4, null));
                }
                zIsEmpty = arrayList.isEmpty();
                listP = arrayList;
                if (zIsEmpty) {
                    listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                }
                List list8 = listP;
                f11VarA0 = bx0Var4.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size2 = f11VarA0.size();
                i2 = 0;
                c11Var = (c11) obj;
                if (c11Var != null) {
                    arrayList2 = j21.R;
                } else {
                    arrayList2 = j21.R;
                }
                ?? r212 = arrayList2;
                arrayList3 = new ArrayList(kc0.B(list3, 10));
                while (r2.hasNext()) {
                    arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                }
                return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list8, r212, arrayList3, null, false, 101376, null);
            }
            if (i4 == 4) {
                list2 = (List) c02472.L$3;
                bx0Var3 = (bx0) c02472.L$2;
                str6 = (String) c02472.L$1;
                frenchStreamProvider5 = (FrenchStreamProvider) c02472.L$0;
                try {
                    o56.d(item$default);
                    filmData = (FilmData) item$default;
                    String str111 = str6;
                    list3 = list2;
                    str7 = str111;
                    FrenchStreamProvider frenchStreamProvider14 = frenchStreamProvider5;
                    bx0Var4 = bx0Var3;
                    frenchStreamProvider6 = frenchStreamProvider14;
                    while (true) {
                        if (i2 < size2) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i2);
                        i2++;
                        c11VarB5 = ((c11) obj).b0("span");
                        if (c11VarB5 == null && (strD1 = c11VarB5.d0()) != null && c24.w(strD1, "alisateur", false)) {
                            break;
                        }
                    }
                } catch (Exception unused4) {
                    String str25 = str6;
                    list3 = list2;
                    str7 = str25;
                    FrenchStreamProvider frenchStreamProvider15 = frenchStreamProvider5;
                    bx0Var4 = bx0Var3;
                    frenchStreamProvider6 = frenchStreamProvider15;
                    filmData = null;
                }
                if (filmData != null || (meta3 = filmData.getMeta()) == null || (trailer = meta3.getTrailer()) == null) {
                    strConcat = null;
                } else {
                    strConcat = "https://www.youtube.com/watch?v=".concat(trailer);
                }
                if (filmData != null || (meta2 = filmData.getMeta()) == null) {
                    affiche = null;
                } else {
                    affiche = meta2.getAffiche();
                }
                if (filmData != null || (meta = filmData.getMeta()) == null) {
                    affiche2 = null;
                } else {
                    affiche2 = meta.getAffiche2();
                }
                c11VarB0 = bx0Var4.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02472.L$0 = str7;
                    c02472.L$1 = bx0Var4;
                    c02472.L$2 = list3;
                    c02472.L$3 = strConcat;
                    c02472.L$4 = affiche;
                    c02472.L$5 = affiche2;
                    c02472.label = 5;
                    rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        item$default = rating;
                        str14 = strConcat;
                        str15 = affiche;
                    }
                    return tk0Var;
                }
                str8 = affiche2;
                str9 = str7;
                str10 = strConcat;
                str11 = affiche;
                d = null;
                c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    strH = c11VarB1.h("content");
                } else {
                    strH = null;
                }
                if (strH == null) {
                    str16 = "";
                } else {
                    str16 = strH;
                }
                c11VarB2 = bx0Var4.b0("div#s-desc");
                if (c11VarB2 == null) {
                    str17 = "";
                } else {
                    c11VarB6 = c11VarB2.b0("p.desc-text");
                    if (c11VarB6 != null) {
                        c11VarB6.H();
                    }
                    strD3 = c11VarB2.d0();
                    if (strD3 != null || (string2 = c24.p0(strD3).toString()) == null) {
                        str17 = "";
                    } else {
                        str17 = string2;
                    }
                }
                c11VarB3 = bx0Var4.b0("span.release_date");
                if (c11VarB3 != null || (strD2 = c11VarB3.d0()) == null) {
                    string = null;
                } else {
                    string = c24.p0(c24.f0(strD2, "-", strD2)).toString();
                }
                String strL5 = bx0Var4.a0("span.runtime").l();
                xv1.e(strL5, "text(...)");
                String strF5 = c24.f0(strL5, " ", strL5);
                numK = j24.k(c24.i0(strF5, "h", strF5));
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                numK2 = j24.k(c24.p0(c24.f0(strF5, "h", strF5)).toString());
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                num = new Integer((iIntValue * 60) + iIntValue2);
                if (num.intValue() != 0) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    strD0 = c11VarB4.d0();
                } else {
                    strD0 = null;
                }
                f11VarI = bx0Var4.a0("span.genres").i("a");
                arrayList = new ArrayList();
                size = f11VarI.size();
                i = 0;
                while (i < size) {
                    Object obj6 = f11VarI.get(i);
                    i++;
                    c11 c11Var6 = (c11) obj6;
                    String strH8 = c11Var6.h("href");
                    xv1.e(strH8, "attr(...)");
                    String strH9 = c24.h0(c24.l0(strH8, "/"), "/");
                    String strD8 = c11Var6.d0();
                    xv1.e(strD8, "text(...)");
                    arrayList.add(new Genre(strH9, strD8, null, 4, null));
                }
                zIsEmpty = arrayList.isEmpty();
                listP = arrayList;
                if (zIsEmpty) {
                    listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                }
                List list9 = listP;
                f11VarA0 = bx0Var4.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size2 = f11VarA0.size();
                i2 = 0;
                c11Var = (c11) obj;
                if (c11Var != null || (f11VarA1 = c11Var.a0("a")) == null) {
                    arrayList2 = j21.R;
                } else {
                    arrayList2 = new ArrayList();
                    int size3 = f11VarA1.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj7 = f11VarA1.get(i6);
                        i6++;
                        int i7 = i5 + 1;
                        if (i5 < 0) {
                            jc0.A();
                            throw null;
                        }
                        String strL6 = cd2.l(i5, "director");
                        String strD9 = ((c11) obj7).d0();
                        xv1.e(strD9, "text(...)");
                        arrayList2.add(new People(strL6, strD9, null, null, null, null, null, null, 252, null));
                        i5 = i7;
                    }
                }
                ?? r213 = arrayList2;
                arrayList3 = new ArrayList(kc0.B(list3, 10));
                while (r2.hasNext()) {
                    arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                }
                return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list9, r213, arrayList3, null, false, 101376, null);
            }
            if (i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str12 = (String) c02472.L$5;
            str15 = (String) c02472.L$4;
            str14 = (String) c02472.L$3;
            list3 = (List) c02472.L$2;
            bx0Var4 = (bx0) c02472.L$1;
            str13 = (String) c02472.L$0;
            o56.d(item$default);
        }
        d = (Double) item$default;
        str8 = str12;
        str11 = str15;
        str10 = str14;
        str9 = str13;
        c11VarB1 = bx0Var4.b0("meta[property=og:title]");
        if (c11VarB1 != null) {
            strH = c11VarB1.h("content");
        } else {
            strH = null;
        }
        if (strH == null) {
            str16 = "";
        } else {
            str16 = strH;
        }
        c11VarB2 = bx0Var4.b0("div#s-desc");
        if (c11VarB2 == null) {
            str17 = "";
        } else {
            c11VarB6 = c11VarB2.b0("p.desc-text");
            if (c11VarB6 != null) {
                c11VarB6.H();
            }
            strD3 = c11VarB2.d0();
            if (strD3 != null) {
                str17 = "";
            } else {
                str17 = "";
            }
        }
        c11VarB3 = bx0Var4.b0("span.release_date");
        if (c11VarB3 != null) {
            string = null;
        } else {
            string = null;
        }
        String strL7 = bx0Var4.a0("span.runtime").l();
        xv1.e(strL7, "text(...)");
        String strF6 = c24.f0(strL7, " ", strL7);
        numK = j24.k(c24.i0(strF6, "h", strF6));
        if (numK != null) {
            iIntValue = numK.intValue();
        } else {
            iIntValue = 0;
        }
        numK2 = j24.k(c24.p0(c24.f0(strF6, "h", strF6)).toString());
        if (numK2 != null) {
            iIntValue2 = numK2.intValue();
        } else {
            iIntValue2 = 0;
        }
        num = new Integer((iIntValue * 60) + iIntValue2);
        if (num.intValue() != 0) {
            num2 = num;
        } else {
            num2 = null;
        }
        c11VarB4 = bx0Var4.b0("span[id=film_quality]");
        if (c11VarB4 != null) {
            strD0 = c11VarB4.d0();
        } else {
            strD0 = null;
        }
        f11VarI = bx0Var4.a0("span.genres").i("a");
        arrayList = new ArrayList();
        size = f11VarI.size();
        i = 0;
        while (i < size) {
            Object obj8 = f11VarI.get(i);
            i++;
            c11 c11Var7 = (c11) obj8;
            String strH10 = c11Var7.h("href");
            xv1.e(strH10, "attr(...)");
            String strH11 = c24.h0(c24.l0(strH10, "/"), "/");
            String strD10 = c11Var7.d0();
            xv1.e(strD10, "text(...)");
            arrayList.add(new Genre(strH11, strD10, null, 4, null));
        }
        zIsEmpty = arrayList.isEmpty();
        listP = arrayList;
        if (zIsEmpty) {
            listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
        }
        List list10 = listP;
        f11VarA0 = bx0Var4.a0("ul#s-list li");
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
            c11VarB5 = ((c11) obj).b0("span");
            if (c11VarB5 == null) {
            }
        }
        c11Var = (c11) obj;
        if (c11Var != null) {
            arrayList2 = j21.R;
        } else {
            arrayList2 = j21.R;
        }
        ?? r214 = arrayList2;
        arrayList3 = new ArrayList(kc0.B(list3, 10));
        while (r2.hasNext()) {
            arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
        }
        return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list10, r214, arrayList3, null, false, 101376, null);
        Service service3 = service;
        if (service3 == null) {
            xv1.q("service");
            throw null;
        }
        c02472.L$0 = frenchStreamProvider;
        c02472.L$1 = str2;
        c02472.label = 2;
        String str26 = str2;
        item$default = Service.DefaultImpls.getItem$default(service3, str26, null, c02472, 2, null);
        if (item$default != tk0Var) {
            str3 = str26;
            frenchStreamProvider2 = frenchStreamProvider;
            bx0Var = (bx0) item$default;
            strF0 = c24.f0(str3, "newsid=", str3);
            c02472.L$0 = frenchStreamProvider2;
            c02472.L$1 = str3;
            c02472.L$2 = bx0Var;
            c02472.L$3 = strF0;
            c02472.label = 3;
            objExtractActors = frenchStreamProvider2.extractActors(bx0Var, c02472);
            if (objExtractActors != tk0Var) {
                bx0Var2 = bx0Var;
                str4 = str3;
                frenchStreamProvider3 = frenchStreamProvider2;
                str5 = strF0;
                item$default = objExtractActors;
                list = (List) item$default;
                service2 = service;
                if (service2 != null) {
                    frenchStreamProvider4 = frenchStreamProvider3;
                    xv1.q("service");
                    throw null;
                }
                c02472.L$0 = frenchStreamProvider3;
                c02472.L$1 = str4;
                c02472.L$2 = bx0Var2;
                c02472.L$3 = list;
                c02472.label = 4;
                frenchStreamProvider4 = frenchStreamProvider3;
                filmData$default = Service.DefaultImpls.getFilmData$default(service2, str5, null, null, c02472, 6, null);
                c02472 = c02472;
                if (filmData$default != tk0Var) {
                    list2 = list;
                    item$default = filmData$default;
                    frenchStreamProvider5 = frenchStreamProvider4;
                    bx0Var3 = bx0Var2;
                    str6 = str4;
                    filmData = (FilmData) item$default;
                    String str112 = str6;
                    list3 = list2;
                    str7 = str112;
                    FrenchStreamProvider frenchStreamProvider16 = frenchStreamProvider5;
                    bx0Var4 = bx0Var3;
                    frenchStreamProvider6 = frenchStreamProvider16;
                    if (filmData != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                    if (filmData != null) {
                        affiche = null;
                    } else {
                        affiche = null;
                    }
                    if (filmData != null) {
                        affiche2 = null;
                    } else {
                        affiche2 = null;
                    }
                    c11VarB0 = bx0Var4.b0("div.fr-votes");
                    if (c11VarB0 != null) {
                        c02472.L$0 = str7;
                        c02472.L$1 = bx0Var4;
                        c02472.L$2 = list3;
                        c02472.L$3 = strConcat;
                        c02472.L$4 = affiche;
                        c02472.L$5 = affiche2;
                        c02472.label = 5;
                        rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                        if (rating != tk0Var) {
                            str12 = affiche2;
                            str13 = str7;
                            item$default = rating;
                            str14 = strConcat;
                            str15 = affiche;
                            d = (Double) item$default;
                            str8 = str12;
                            str11 = str15;
                            str10 = str14;
                            str9 = str13;
                        }
                    } else {
                        str8 = affiche2;
                        str9 = str7;
                        str10 = strConcat;
                        str11 = affiche;
                        d = null;
                    }
                    c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                    if (c11VarB1 != null) {
                        strH = c11VarB1.h("content");
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        str16 = "";
                    } else {
                        str16 = strH;
                    }
                    c11VarB2 = bx0Var4.b0("div#s-desc");
                    if (c11VarB2 == null) {
                        str17 = "";
                    } else {
                        c11VarB6 = c11VarB2.b0("p.desc-text");
                        if (c11VarB6 != null) {
                            c11VarB6.H();
                        }
                        strD3 = c11VarB2.d0();
                        if (strD3 != null) {
                            str17 = "";
                        } else {
                            str17 = "";
                        }
                    }
                    c11VarB3 = bx0Var4.b0("span.release_date");
                    if (c11VarB3 != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    String strL8 = bx0Var4.a0("span.runtime").l();
                    xv1.e(strL8, "text(...)");
                    String strF7 = c24.f0(strL8, " ", strL8);
                    numK = j24.k(c24.i0(strF7, "h", strF7));
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    numK2 = j24.k(c24.p0(c24.f0(strF7, "h", strF7)).toString());
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    num = new Integer((iIntValue * 60) + iIntValue2);
                    if (num.intValue() != 0) {
                        num2 = num;
                    } else {
                        num2 = null;
                    }
                    c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                    if (c11VarB4 != null) {
                        strD0 = c11VarB4.d0();
                    } else {
                        strD0 = null;
                    }
                    f11VarI = bx0Var4.a0("span.genres").i("a");
                    arrayList = new ArrayList();
                    size = f11VarI.size();
                    i = 0;
                    while (i < size) {
                        Object obj9 = f11VarI.get(i);
                        i++;
                        c11 c11Var8 = (c11) obj9;
                        String strH12 = c11Var8.h("href");
                        xv1.e(strH12, "attr(...)");
                        String strH13 = c24.h0(c24.l0(strH12, "/"), "/");
                        String strD11 = c11Var8.d0();
                        xv1.e(strD11, "text(...)");
                        arrayList.add(new Genre(strH13, strD11, null, 4, null));
                    }
                    zIsEmpty = arrayList.isEmpty();
                    listP = arrayList;
                    if (zIsEmpty) {
                        listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                    }
                    List list11 = listP;
                    f11VarA0 = bx0Var4.a0("ul#s-list li");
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
                        c11VarB5 = ((c11) obj).b0("span");
                        if (c11VarB5 == null) {
                        }
                    }
                    c11Var = (c11) obj;
                    if (c11Var != null) {
                        arrayList2 = j21.R;
                    } else {
                        arrayList2 = j21.R;
                    }
                    ?? r215 = arrayList2;
                    arrayList3 = new ArrayList(kc0.B(list3, 10));
                    while (r2.hasNext()) {
                        arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                    }
                    return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list11, r215, arrayList3, null, false, 101376, null);
                }
                list2 = list;
                frenchStreamProvider5 = frenchStreamProvider4;
                bx0Var3 = bx0Var2;
                str6 = str4;
                String str27 = str6;
                list3 = list2;
                str7 = str27;
                FrenchStreamProvider frenchStreamProvider17 = frenchStreamProvider5;
                bx0Var4 = bx0Var3;
                frenchStreamProvider6 = frenchStreamProvider17;
                filmData = null;
                if (filmData != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (filmData != null) {
                    affiche = null;
                } else {
                    affiche = null;
                }
                if (filmData != null) {
                    affiche2 = null;
                } else {
                    affiche2 = null;
                }
                c11VarB0 = bx0Var4.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02472.L$0 = str7;
                    c02472.L$1 = bx0Var4;
                    c02472.L$2 = list3;
                    c02472.L$3 = strConcat;
                    c02472.L$4 = affiche;
                    c02472.L$5 = affiche2;
                    c02472.label = 5;
                    rating = frenchStreamProvider6.getRating(c11VarB0, c02472);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        item$default = rating;
                        str14 = strConcat;
                        str15 = affiche;
                        d = (Double) item$default;
                        str8 = str12;
                        str11 = str15;
                        str10 = str14;
                        str9 = str13;
                    }
                } else {
                    str8 = affiche2;
                    str9 = str7;
                    str10 = strConcat;
                    str11 = affiche;
                    d = null;
                }
                c11VarB1 = bx0Var4.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    strH = c11VarB1.h("content");
                } else {
                    strH = null;
                }
                if (strH == null) {
                    str16 = "";
                } else {
                    str16 = strH;
                }
                c11VarB2 = bx0Var4.b0("div#s-desc");
                if (c11VarB2 == null) {
                    str17 = "";
                } else {
                    c11VarB6 = c11VarB2.b0("p.desc-text");
                    if (c11VarB6 != null) {
                        c11VarB6.H();
                    }
                    strD3 = c11VarB2.d0();
                    if (strD3 != null) {
                        str17 = "";
                    } else {
                        str17 = "";
                    }
                }
                c11VarB3 = bx0Var4.b0("span.release_date");
                if (c11VarB3 != null) {
                    string = null;
                } else {
                    string = null;
                }
                String strL9 = bx0Var4.a0("span.runtime").l();
                xv1.e(strL9, "text(...)");
                String strF8 = c24.f0(strL9, " ", strL9);
                numK = j24.k(c24.i0(strF8, "h", strF8));
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                numK2 = j24.k(c24.p0(c24.f0(strF8, "h", strF8)).toString());
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                num = new Integer((iIntValue * 60) + iIntValue2);
                if (num.intValue() != 0) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                c11VarB4 = bx0Var4.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    strD0 = c11VarB4.d0();
                } else {
                    strD0 = null;
                }
                f11VarI = bx0Var4.a0("span.genres").i("a");
                arrayList = new ArrayList();
                size = f11VarI.size();
                i = 0;
                while (i < size) {
                    Object obj10 = f11VarI.get(i);
                    i++;
                    c11 c11Var9 = (c11) obj10;
                    String strH14 = c11Var9.h("href");
                    xv1.e(strH14, "attr(...)");
                    String strH15 = c24.h0(c24.l0(strH14, "/"), "/");
                    String strD12 = c11Var9.d0();
                    xv1.e(strD12, "text(...)");
                    arrayList.add(new Genre(strH15, strD12, null, 4, null));
                }
                zIsEmpty = arrayList.isEmpty();
                listP = arrayList;
                if (zIsEmpty) {
                    listP = v66.p(new Genre(zzck.UNKNOWN_CONTENT_TYPE, "", null, 4, null));
                }
                List list12 = listP;
                f11VarA0 = bx0Var4.a0("ul#s-list li");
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
                    c11VarB5 = ((c11) obj).b0("span");
                    if (c11VarB5 == null) {
                    }
                }
                c11Var = (c11) obj;
                if (c11Var != null) {
                    arrayList2 = j21.R;
                } else {
                    arrayList2 = j21.R;
                }
                ?? r216 = arrayList2;
                arrayList3 = new ArrayList(kc0.B(list3, 10));
                while (r2.hasNext()) {
                    arrayList3.add(new People(k24.q((String) list5.get(0), " ", "+", false), (String) list5.get(0), (String) list5.get(1), null, null, null, null, null, 248, null));
                }
                return new Movie(str9, str16, str17, string, num2, str10, strD0, d, str11, str8, null, null, list12, r216, arrayList3, null, false, 101376, null);
            }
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
    public java.lang.Object getMovies(int r29, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r30) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchStreamProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0083 A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C02491 c02491;
        int i2;
        String str2;
        String str3;
        String str4;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size;
        int i3;
        c11 c11VarB0;
        String strH;
        String strH0;
        c11 c11VarB1;
        String strD0;
        String str5;
        c11 c11VarB2;
        String strH2;
        String str6;
        AppAdapter.Item tvShow;
        if (qj0Var instanceof C02491) {
            c02491 = (C02491) qj0Var;
            int i4 = c02491.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c02491.label = i4 - Integer.MIN_VALUE;
            } else {
                c02491 = new C02491(qj0Var);
            }
        } else {
            c02491 = new C02491(qj0Var);
        }
        Object people = c02491.result;
        Object obj = tk0.R;
        int i5 = c02491.label;
        try {
            if (i5 == 0) {
                o56.d(people);
                c02491.L$0 = str;
                i2 = i;
                c02491.I$0 = i2;
                c02491.label = 1;
                if (initializeService(c02491) != obj) {
                    str2 = str;
                }
                return obj;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = (String) c02491.L$0;
                try {
                    o56.d(people);
                    str4 = str7;
                    try {
                        f11VarA0 = ((bx0) people).a0("div#dle-content > div.short");
                        arrayListU = t00.u(f11VarA0, "select(...)");
                        size = f11VarA0.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = f11VarA0.get(i3);
                            i3++;
                            c11 c11Var = (c11) obj2;
                            c11VarB0 = c11Var.b0("a.short-poster");
                            if (c11VarB0 != null) {
                                strH = c11VarB0.h("href");
                            } else {
                                strH = null;
                            }
                            if (strH == null) {
                                strH = "";
                            }
                            strH0 = c24.h0(strH, "/");
                            c11VarB1 = c11Var.b0("div.short-title");
                            if (c11VarB1 != null) {
                                strD0 = c11VarB1.d0();
                            } else {
                                strD0 = null;
                            }
                            if (strD0 == null) {
                                str5 = "";
                            } else {
                                str5 = strD0;
                            }
                            c11VarB2 = c11Var.b0("img");
                            if (c11VarB2 != null) {
                                strH2 = c11VarB2.h("src");
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str6 = "";
                            } else {
                                str6 = strH2;
                            }
                            if (!c24.w(strH, "-saison-", false) || c24.w(strH, "s-tv/", false) || c24.w(str5, " - Saison ", false)) {
                                tvShow = new TvShow(strH0, str5, null, null, null, null, null, null, str6, null, null, null, null, null, null, null, null, false, 261884, null);
                            } else {
                                tvShow = !c24.J(strH) ? new Movie(strH0, str5, null, null, null, null, null, null, str6, null, null, null, null, null, null, null, false, 130812, null) : null;
                            }
                            if (tvShow != null) {
                                arrayListU.add(tvShow);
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
                    str3 = str7;
                    if (e.R == 404) {
                        return new People(str3, "", null, null, null, null, null, null, 252, null);
                    }
                    throw e;
                }
            }
            i2 = c02491.I$0;
            str2 = (String) c02491.L$0;
            o56.d(people);
            Service service2 = service;
            if (service2 == null) {
                xv1.q("service");
                throw null;
            }
            c02491.L$0 = str2;
            c02491.label = 2;
            people = service2.getPeople(str2, i2, c02491);
            if (people != obj) {
                str4 = str2;
                f11VarA0 = ((bx0) people).a0("div#dle-content > div.short");
                arrayListU = t00.u(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj3 = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var2 = (c11) obj3;
                    c11VarB0 = c11Var2.b0("a.short-poster");
                    if (c11VarB0 != null) {
                        strH = c11VarB0.h("href");
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    strH0 = c24.h0(strH, "/");
                    c11VarB1 = c11Var2.b0("div.short-title");
                    if (c11VarB1 != null) {
                        strD0 = c11VarB1.d0();
                    } else {
                        strD0 = null;
                    }
                    if (strD0 == null) {
                        str5 = "";
                    } else {
                        str5 = strD0;
                    }
                    c11VarB2 = c11Var2.b0("img");
                    if (c11VarB2 != null) {
                        strH2 = c11VarB2.h("src");
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str6 = "";
                    } else {
                        str6 = strH2;
                    }
                    if (c24.w(strH, "-saison-", false)) {
                        tvShow = new TvShow(strH0, str5, null, null, null, null, null, null, str6, null, null, null, null, null, null, null, null, false, 261884, null);
                    } else {
                        tvShow = new TvShow(strH0, str5, null, null, null, null, null, null, str6, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    if (tvShow != null) {
                        arrayListU.add(tvShow);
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

    public final Object getRating(c11 c11Var, qj0<? super Double> qj0Var) {
        double dRint;
        f11 f11VarA0;
        c11 c11VarG;
        String strD0;
        Integer numK;
        c11 c11VarB0;
        String strD1;
        Integer numK2;
        int iIntValue = 0;
        int iIntValue2 = (c11Var == null || (c11VarB0 = c11Var.b0("span.ratingtypeplusminus")) == null || (strD1 = c11VarB0.d0()) == null || (numK2 = j24.k(strD1)) == null) ? 0 : numK2.intValue();
        if (c11Var != null && (f11VarA0 = c11Var.a0("span[id]")) != null && (c11VarG = f11VarA0.g()) != null && (strD0 = c11VarG.d0()) != null && (numK = j24.k(strD0)) != null) {
            iIntValue = numK.intValue();
        }
        if (iIntValue < iIntValue2 || iIntValue <= 0) {
            dRint = 0.0d;
        } else {
            double d = iIntValue;
            dRint = Math.rint(((d - (((double) (iIntValue - iIntValue2)) / 2.0d)) / d) * ((double) 100)) / ((double) 10);
        }
        return new Double(dRint);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0271  */
    /* JADX WARN: Code duplicated, block: B:105:0x0279  */
    /* JADX WARN: Code duplicated, block: B:108:0x0294  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:131:0x0331  */
    /* JADX WARN: Code duplicated, block: B:134:0x0338  */
    /* JADX WARN: Code duplicated, block: B:135:0x0357  */
    /* JADX WARN: Code duplicated, block: B:138:0x0360  */
    /* JADX WARN: Code duplicated, block: B:139:0x0369  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0178  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0229, code lost:
    
        if (r1 == r2) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r19, com.streamflixreborn.streamflix.models.Video.Type r20, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r21) {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchStreamProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0235  */
    /* JADX WARN: Code duplicated, block: B:103:0x024a  */
    /* JADX WARN: Code duplicated, block: B:106:0x025c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0263  */
    /* JADX WARN: Code duplicated, block: B:109:0x0267  */
    /* JADX WARN: Code duplicated, block: B:112:0x027d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0282  */
    /* JADX WARN: Code duplicated, block: B:116:0x0287  */
    /* JADX WARN: Code duplicated, block: B:119:0x029b  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:141:0x0307  */
    /* JADX WARN: Code duplicated, block: B:143:0x030e  */
    /* JADX WARN: Code duplicated, block: B:146:0x031d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0325  */
    /* JADX WARN: Code duplicated, block: B:149:0x0332  */
    /* JADX WARN: Code duplicated, block: B:153:0x034c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0360  */
    /* JADX WARN: Code duplicated, block: B:161:0x0373  */
    /* JADX WARN: Code duplicated, block: B:164:0x037d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0394  */
    /* JADX WARN: Code duplicated, block: B:170:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:174:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x0425 A[LOOP:2: B:185:0x041f->B:187:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0443  */
    /* JADX WARN: Code duplicated, block: B:195:0x0468 A[LOOP:4: B:194:0x0466->B:195:0x0468, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x0497  */
    /* JADX WARN: Code duplicated, block: B:208:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:217:0x050e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0525 A[LOOP:7: B:219:0x051f->B:221:0x0525, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x057e  */
    /* JADX WARN: Code duplicated, block: B:231:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:? A[LOOP:1: B:142:0x030c->B:248:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0452 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0441 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x04a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0495 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x010e A[Catch: Exception -> 0x0148, TRY_LEAVE, TryCatch #2 {Exception -> 0x0148, blocks: (B:38:0x010a, B:40:0x010e), top: B:233:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0165 A[Catch: Exception -> 0x016c, TRY_LEAVE, TryCatch #1 {Exception -> 0x016c, blocks: (B:57:0x015f, B:59:0x0165), top: B:231:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0200  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x0203  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:97:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v32, types: [com.streamflixreborn.streamflix.providers.FrenchStreamProvider] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r8v37, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Throwable {
        C02511 c02511;
        String str2;
        FrenchStreamProvider frenchStreamProvider;
        Service service2;
        Object item;
        String str3;
        FrenchStreamProvider frenchStreamProvider2;
        bx0 bx0Var;
        Object objExtractActors;
        bx0 bx0Var2;
        Object obj;
        List list;
        String strF0;
        String str4;
        Object obj2;
        Object obj3;
        bx0 bx0Var3;
        Object obj4;
        String str5;
        List list2;
        Service service3;
        Object filmData$default;
        FilmData filmData;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        List list3;
        bx0 bx0Var4;
        String str6;
        Object obj9;
        FilmData filmData2;
        Object obj10;
        Object obj11;
        String str7;
        bx0 bx0Var5;
        List list4;
        Service service4;
        FilmMeta meta;
        String tagz;
        Object seasonsData$default;
        Object obj12;
        ?? r4;
        bx0 bx0Var6;
        List<List> list5;
        List list6;
        String strConcat;
        String affiche;
        Throwable th;
        String affiche2;
        c11 c11VarB0;
        ?? r22;
        String str8;
        String str9;
        String str10;
        String str11;
        Object rating;
        String str12;
        String str13;
        String str14;
        List list7;
        String str15;
        FilmMeta meta2;
        FilmMeta meta3;
        FilmMeta meta4;
        String trailer;
        Object obj13;
        ?? r26;
        c11 c11VarB1;
        ?? H;
        Integer numK;
        int iIntValue;
        ArrayList arrayList;
        ?? Concat;
        c11 c11VarB2;
        String str16;
        c11 c11VarB3;
        ?? string;
        Integer numK2;
        int iIntValue2;
        Integer numK3;
        int iIntValue3;
        Integer num;
        ?? r19;
        c11 c11VarB4;
        ?? D0;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        int size;
        int i;
        ArrayList arrayList4;
        int size2;
        int i2;
        f11 f11VarA0;
        int size3;
        int i3;
        Object obj14;
        c11 c11Var;
        ?? arrayList5;
        ArrayList arrayList6;
        f11 f11VarA1;
        c11 c11VarB5;
        String strD0;
        Object obj15;
        String strD1;
        String strD2;
        String string2;
        int size4;
        int i4;
        Object obj16;
        ArrayList arrayList7;
        int i5;
        int i6;
        String id;
        String title;
        int iIntValue4;
        String title2;
        Integer numK4;
        Object obj17;
        if (qj0Var instanceof C02511) {
            c02511 = (C02511) qj0Var;
            int i7 = c02511.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c02511.label = i7 - Integer.MIN_VALUE;
            } else {
                c02511 = new C02511(qj0Var);
            }
        } else {
            c02511 = new C02511(qj0Var);
        }
        C02511 c02512 = c02511;
        Object obj18 = c02512.result;
        tk0 tk0Var = tk0.R;
        switch (c02512.label) {
            case 0:
                o56.d(obj18);
                c02512.L$0 = this;
                str2 = str;
                c02512.L$1 = str2;
                c02512.label = 1;
                if (initializeService(c02512) != tk0Var) {
                    frenchStreamProvider = this;
                    service2 = service;
                    if (service2 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02512.L$0 = frenchStreamProvider;
                    c02512.L$1 = str2;
                    c02512.label = 2;
                    item = service2.getItem(str2, "dle_skin=VFV25", c02512);
                    if (item != tk0Var) {
                        str3 = str2;
                        obj18 = item;
                        frenchStreamProvider2 = frenchStreamProvider;
                        bx0Var = (bx0) obj18;
                        c02512.L$0 = frenchStreamProvider2;
                        c02512.L$1 = str3;
                        c02512.L$2 = bx0Var;
                        c02512.label = 3;
                        objExtractActors = frenchStreamProvider2.extractActors(bx0Var, c02512);
                        if (objExtractActors != tk0Var) {
                            bx0Var2 = bx0Var;
                            obj18 = objExtractActors;
                            obj = frenchStreamProvider2;
                            list = (List) obj18;
                            strF0 = c24.f0(str3, "newsid=", str3);
                            try {
                                service3 = service;
                                try {
                                    try {
                                        try {
                                            if (service3 != null) {
                                                xv1.q("service");
                                                throw null;
                                            }
                                            c02512.L$0 = obj;
                                            c02512.L$1 = str3;
                                            c02512.L$2 = bx0Var2;
                                            c02512.L$3 = list;
                                            c02512.L$4 = strF0;
                                            c02512.label = 4;
                                            obj2 = obj;
                                            str4 = str3;
                                            filmData$default = Service.DefaultImpls.getFilmData$default(service3, strF0, null, null, c02512, 6, null);
                                            if (filmData$default != tk0Var) {
                                                list2 = list;
                                                obj18 = filmData$default;
                                                obj3 = strF0;
                                                bx0Var3 = bx0Var2;
                                                obj4 = obj2;
                                                str5 = str4;
                                                filmData = (FilmData) obj18;
                                                obj7 = obj3;
                                                obj6 = obj4;
                                                obj5 = obj2;
                                                obj8 = obj7;
                                                list3 = list2;
                                                bx0Var4 = bx0Var3;
                                                str6 = str5;
                                                obj9 = obj6;
                                                service4 = service;
                                                if (service4 == null) {
                                                    xv1.q("service");
                                                    throw null;
                                                }
                                                if (filmData != null) {
                                                    try {
                                                        meta = filmData.getMeta();
                                                        if (meta != null || (tagz = meta.getTagz()) == null) {
                                                            tagz = "";
                                                        }
                                                    } catch (Exception unused) {
                                                        str7 = str6;
                                                        obj11 = obj9;
                                                        list4 = list3;
                                                        bx0Var5 = bx0Var4;
                                                        obj10 = obj8;
                                                        filmData2 = filmData;
                                                        bx0 bx0Var7 = bx0Var5;
                                                        obj12 = obj10;
                                                        r4 = obj11;
                                                        bx0Var6 = bx0Var7;
                                                        list5 = list4;
                                                        list6 = null;
                                                    }
                                                } else {
                                                    tagz = "";
                                                }
                                                c02512.L$0 = obj9;
                                                c02512.L$1 = str6;
                                                c02512.L$2 = bx0Var4;
                                                c02512.L$3 = list3;
                                                c02512.L$4 = obj8;
                                                c02512.L$5 = filmData;
                                                c02512.label = 5;
                                                seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                                                if (seasonsData$default != tk0Var) {
                                                    filmData2 = filmData;
                                                    obj18 = seasonsData$default;
                                                    obj10 = obj8;
                                                    obj11 = obj9;
                                                    str7 = str6;
                                                    bx0Var5 = bx0Var4;
                                                    list4 = list3;
                                                    List list8 = list4;
                                                    list6 = (List) obj18;
                                                    list5 = list8;
                                                    bx0 bx0Var8 = bx0Var5;
                                                    obj12 = obj10;
                                                    r4 = obj11;
                                                    bx0Var6 = bx0Var8;
                                                    if (filmData2 != null || (meta4 = filmData2.getMeta()) == null || (trailer = meta4.getTrailer()) == null) {
                                                        strConcat = null;
                                                    } else {
                                                        strConcat = "https://www.youtube.com/watch?v=".concat(trailer);
                                                    }
                                                    if (filmData2 != null || (meta3 = filmData2.getMeta()) == null) {
                                                        affiche = null;
                                                    } else {
                                                        affiche = meta3.getAffiche();
                                                    }
                                                    if (filmData2 != null || (meta2 = filmData2.getMeta()) == null) {
                                                        th = null;
                                                        affiche2 = null;
                                                    } else {
                                                        affiche2 = meta2.getAffiche2();
                                                        th = null;
                                                    }
                                                    c11VarB0 = bx0Var6.b0("div.fr-votes");
                                                    if (c11VarB0 != null) {
                                                        c02512.L$0 = str7;
                                                        c02512.L$1 = bx0Var6;
                                                        c02512.L$2 = list5;
                                                        c02512.L$3 = obj12;
                                                        c02512.L$4 = list6;
                                                        c02512.L$5 = strConcat;
                                                        c02512.L$6 = affiche;
                                                        c02512.L$7 = affiche2;
                                                        c02512.label = 6;
                                                        rating = r4.getRating(c11VarB0, c02512);
                                                        if (rating != tk0Var) {
                                                            str12 = affiche2;
                                                            str13 = str7;
                                                            str14 = affiche;
                                                            list7 = list5;
                                                            obj18 = rating;
                                                            str15 = strConcat;
                                                            obj17 = obj12;
                                                            r22 = (Double) obj18;
                                                            str8 = str12;
                                                            str10 = str14;
                                                            str9 = str15;
                                                            str11 = str13;
                                                            list5 = list7;
                                                            obj13 = obj17;
                                                        }
                                                    } else {
                                                        r22 = th;
                                                        str8 = affiche2;
                                                        str9 = strConcat;
                                                        str10 = affiche;
                                                        str11 = str7;
                                                        obj13 = obj12;
                                                    }
                                                    r26 = obj13;
                                                    c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                                                    if (c11VarB1 != null) {
                                                        H = c11VarB1.h("content");
                                                    } else {
                                                        H = th;
                                                    }
                                                    if (H == 0) {
                                                        H = "";
                                                    }
                                                    numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                                                    if (numK != null) {
                                                        iIntValue = numK.intValue();
                                                    } else {
                                                        iIntValue = 0;
                                                    }
                                                    if (list6 != null) {
                                                        arrayList7 = new ArrayList(kc0.B(list6, 10));
                                                        i5 = 0;
                                                        for (Object obj19 : list6) {
                                                            i6 = i5 + 1;
                                                            if (i5 >= 0) {
                                                                jc0.A();
                                                                throw th;
                                                            }
                                                            SeasonData seasonData = (SeasonData) obj19;
                                                            id = seasonData.getId();
                                                            if (id == null) {
                                                                id = String.valueOf(i5);
                                                            }
                                                            String str17 = id;
                                                            title = seasonData.getTitle();
                                                            if (title != null || (numK4 = j24.k(c24.f0(title, "Saison ", title))) == null) {
                                                                iIntValue4 = i6;
                                                            } else {
                                                                iIntValue4 = numK4.intValue();
                                                            }
                                                            title2 = seasonData.getTitle();
                                                            if (title2 == null) {
                                                                title2 = cd2.l(i6, "Saison ");
                                                            }
                                                            arrayList7.add(new Season(str17, iIntValue4, title2, seasonData.getAffiche(), null, null, 48, null));
                                                            i5 = i6;
                                                        }
                                                        arrayList = ic0.y0(arrayList7);
                                                    } else {
                                                        arrayList = new ArrayList();
                                                    }
                                                    if (arrayList.isEmpty()) {
                                                        if (c24.w(H, "- Saison", false)) {
                                                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                                        } else {
                                                            Concat = H;
                                                        }
                                                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                                    } else {
                                                        size4 = arrayList.size();
                                                        i4 = 0;
                                                        while (true) {
                                                            if (i4 < size4) {
                                                                obj16 = arrayList.get(i4);
                                                                i4++;
                                                                if (((Season) obj16).getNumber() == iIntValue) {
                                                                }
                                                            } else {
                                                                if (c24.w(H, "- Saison", false)) {
                                                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                                                } else {
                                                                    Concat = H;
                                                                }
                                                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                                            }
                                                        }
                                                    }
                                                    if (arrayList.size() > 1) {
                                                        nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            @Override // java.util.Comparator
                                                            public final int compare(T t, T t2) {
                                                                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                            }
                                                        });
                                                    }
                                                    String strL0 = c24.l0(H, "- Saison");
                                                    c11VarB2 = bx0Var6.b0("div.fdesc > p");
                                                    if (c11VarB2 != null || (strD2 = c11VarB2.d0()) == null || (string2 = c24.p0(strD2).toString()) == null) {
                                                        str16 = "";
                                                    } else {
                                                        str16 = string2;
                                                    }
                                                    c11VarB3 = bx0Var6.b0("span.release");
                                                    if (c11VarB3 != null || (strD1 = c11VarB3.d0()) == null) {
                                                        string = th;
                                                    } else {
                                                        string = c24.p0(c24.i0(strD1, "-", strD1)).toString();
                                                    }
                                                    String strL = bx0Var6.a0("span.runtime").l();
                                                    xv1.e(strL, "text(...)");
                                                    String strF1 = c24.f0(strL, " ", strL);
                                                    numK2 = j24.k(c24.i0(strF1, "h", strF1));
                                                    if (numK2 != null) {
                                                        iIntValue2 = numK2.intValue();
                                                    } else {
                                                        iIntValue2 = 0;
                                                    }
                                                    numK3 = j24.k(c24.p0(c24.f0(strF1, "h", strF1)).toString());
                                                    if (numK3 != null) {
                                                        iIntValue3 = numK3.intValue();
                                                    } else {
                                                        iIntValue3 = 0;
                                                    }
                                                    num = new Integer((iIntValue2 * 60) + iIntValue3);
                                                    if (num.intValue() != 0) {
                                                        r19 = num;
                                                    } else {
                                                        r19 = th;
                                                    }
                                                    c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                                                    if (c11VarB4 != null) {
                                                        D0 = c11VarB4.d0();
                                                    } else {
                                                        D0 = th;
                                                    }
                                                    String strL2 = bx0Var6.a0("span.genres").l();
                                                    xv1.e(strL2, "text(...)");
                                                    List listA0 = c24.a0(strL2, new String[]{","}, 0, 6);
                                                    arrayList2 = new ArrayList(kc0.B(listA0, 10));
                                                    it = listA0.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(c24.p0((String) it.next()).toString());
                                                    }
                                                    arrayList3 = new ArrayList();
                                                    size = arrayList2.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        obj15 = arrayList2.get(i);
                                                        i++;
                                                        if (((String) obj15).length() > 0) {
                                                            arrayList3.add(obj15);
                                                        }
                                                    }
                                                    arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                                                    size2 = arrayList3.size();
                                                    i2 = 0;
                                                    while (i2 < size2) {
                                                        Object obj20 = arrayList3.get(i2);
                                                        i2++;
                                                        String str18 = (String) obj20;
                                                        arrayList4.add(new Genre(str18, str18, null, 4, null));
                                                    }
                                                    f11VarA0 = bx0Var6.a0("ul#s-list li");
                                                    xv1.e(f11VarA0, "select(...)");
                                                    size3 = f11VarA0.size();
                                                    i3 = 0;
                                                    while (true) {
                                                        if (i3 < size3) {
                                                            obj14 = f11VarA0.get(i3);
                                                            i3++;
                                                            c11VarB5 = ((c11) obj14).b0("span");
                                                            if (c11VarB5 != null || (strD0 = c11VarB5.d0()) == null || !c24.w(strD0, "alisateur", false)) {
                                                            }
                                                        } else {
                                                            obj14 = th;
                                                        }
                                                    }
                                                    c11Var = (c11) obj14;
                                                    if (c11Var != null || (f11VarA1 = c11Var.a0("a")) == null) {
                                                        arrayList5 = j21.R;
                                                    } else {
                                                        arrayList5 = new ArrayList();
                                                        int size5 = f11VarA1.size();
                                                        int i8 = 0;
                                                        int i9 = 0;
                                                        while (i9 < size5) {
                                                            Object obj21 = f11VarA1.get(i9);
                                                            i9++;
                                                            int i10 = i8 + 1;
                                                            if (i8 < 0) {
                                                                jc0.A();
                                                                throw th;
                                                            }
                                                            String strL3 = cd2.l(i8, "director");
                                                            String strD3 = ((c11) obj21).d0();
                                                            xv1.e(strD3, "text(...)");
                                                            arrayList5.add(new People(strL3, strD3, null, null, null, null, null, null, 252, null));
                                                            i8 = i10;
                                                        }
                                                    }
                                                    arrayList6 = new ArrayList(kc0.B(list5, 10));
                                                    for (List list9 : list5) {
                                                        arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                                                    }
                                                    return new TvShow(str11, strL0, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                                                }
                                            }
                                            if (service4 == null) {
                                                xv1.q("service");
                                                throw null;
                                            }
                                            if (filmData != null) {
                                                meta = filmData.getMeta();
                                                if (meta != null) {
                                                    tagz = "";
                                                } else {
                                                    tagz = "";
                                                }
                                            } else {
                                                tagz = "";
                                            }
                                            c02512.L$0 = obj9;
                                            c02512.L$1 = str6;
                                            c02512.L$2 = bx0Var4;
                                            c02512.L$3 = list3;
                                            c02512.L$4 = obj8;
                                            c02512.L$5 = filmData;
                                            c02512.label = 5;
                                            seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                                            if (seasonsData$default != tk0Var) {
                                                filmData2 = filmData;
                                                obj18 = seasonsData$default;
                                                obj10 = obj8;
                                                obj11 = obj9;
                                                str7 = str6;
                                                bx0Var5 = bx0Var4;
                                                list4 = list3;
                                                List list10 = list4;
                                                list6 = (List) obj18;
                                                list5 = list10;
                                                bx0 bx0Var9 = bx0Var5;
                                                obj12 = obj10;
                                                r4 = obj11;
                                                bx0Var6 = bx0Var9;
                                                if (filmData2 != null) {
                                                    strConcat = null;
                                                } else {
                                                    strConcat = null;
                                                }
                                                if (filmData2 != null) {
                                                    affiche = null;
                                                } else {
                                                    affiche = null;
                                                }
                                                if (filmData2 != null) {
                                                    th = null;
                                                    affiche2 = null;
                                                } else {
                                                    th = null;
                                                    affiche2 = null;
                                                }
                                                c11VarB0 = bx0Var6.b0("div.fr-votes");
                                                if (c11VarB0 != null) {
                                                    c02512.L$0 = str7;
                                                    c02512.L$1 = bx0Var6;
                                                    c02512.L$2 = list5;
                                                    c02512.L$3 = obj12;
                                                    c02512.L$4 = list6;
                                                    c02512.L$5 = strConcat;
                                                    c02512.L$6 = affiche;
                                                    c02512.L$7 = affiche2;
                                                    c02512.label = 6;
                                                    rating = r4.getRating(c11VarB0, c02512);
                                                    if (rating != tk0Var) {
                                                        str12 = affiche2;
                                                        str13 = str7;
                                                        str14 = affiche;
                                                        list7 = list5;
                                                        obj18 = rating;
                                                        str15 = strConcat;
                                                        obj17 = obj12;
                                                        r22 = (Double) obj18;
                                                        str8 = str12;
                                                        str10 = str14;
                                                        str9 = str15;
                                                        str11 = str13;
                                                        list5 = list7;
                                                        obj13 = obj17;
                                                    }
                                                } else {
                                                    r22 = th;
                                                    str8 = affiche2;
                                                    str9 = strConcat;
                                                    str10 = affiche;
                                                    str11 = str7;
                                                    obj13 = obj12;
                                                }
                                                r26 = obj13;
                                                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                                                if (c11VarB1 != null) {
                                                    H = c11VarB1.h("content");
                                                } else {
                                                    H = th;
                                                }
                                                if (H == 0) {
                                                    H = "";
                                                }
                                                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                                                if (numK != null) {
                                                    iIntValue = numK.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                if (list6 != null) {
                                                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                                                    i5 = 0;
                                                    while (r5.hasNext()) {
                                                        i6 = i5 + 1;
                                                        if (i5 >= 0) {
                                                            jc0.A();
                                                            throw th;
                                                        }
                                                        SeasonData seasonData2 = (SeasonData) obj19;
                                                        id = seasonData2.getId();
                                                        if (id == null) {
                                                            id = String.valueOf(i5);
                                                        }
                                                        String str19 = id;
                                                        title = seasonData2.getTitle();
                                                        if (title != null) {
                                                            iIntValue4 = i6;
                                                        } else {
                                                            iIntValue4 = i6;
                                                        }
                                                        title2 = seasonData2.getTitle();
                                                        if (title2 == null) {
                                                            title2 = cd2.l(i6, "Saison ");
                                                        }
                                                        arrayList7.add(new Season(str19, iIntValue4, title2, seasonData2.getAffiche(), null, null, 48, null));
                                                        i5 = i6;
                                                    }
                                                    arrayList = ic0.y0(arrayList7);
                                                } else {
                                                    arrayList = new ArrayList();
                                                }
                                                if (arrayList.isEmpty()) {
                                                    if (c24.w(H, "- Saison", false)) {
                                                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                                    } else {
                                                        Concat = H;
                                                    }
                                                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                                } else {
                                                    size4 = arrayList.size();
                                                    i4 = 0;
                                                    while (true) {
                                                        if (i4 < size4) {
                                                            obj16 = arrayList.get(i4);
                                                            i4++;
                                                            if (((Season) obj16).getNumber() == iIntValue) {
                                                            }
                                                        } else {
                                                            if (c24.w(H, "- Saison", false)) {
                                                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                                            } else {
                                                                Concat = H;
                                                            }
                                                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                                        }
                                                    }
                                                }
                                                if (arrayList.size() > 1) {
                                                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                                        }
                                                    });
                                                }
                                                String strL1 = c24.l0(H, "- Saison");
                                                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                                                if (c11VarB2 != null) {
                                                    str16 = "";
                                                } else {
                                                    str16 = "";
                                                }
                                                c11VarB3 = bx0Var6.b0("span.release");
                                                if (c11VarB3 != null) {
                                                    string = th;
                                                } else {
                                                    string = th;
                                                }
                                                String strL4 = bx0Var6.a0("span.runtime").l();
                                                xv1.e(strL4, "text(...)");
                                                String strF2 = c24.f0(strL4, " ", strL4);
                                                numK2 = j24.k(c24.i0(strF2, "h", strF2));
                                                if (numK2 != null) {
                                                    iIntValue2 = numK2.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                numK3 = j24.k(c24.p0(c24.f0(strF2, "h", strF2)).toString());
                                                if (numK3 != null) {
                                                    iIntValue3 = numK3.intValue();
                                                } else {
                                                    iIntValue3 = 0;
                                                }
                                                num = new Integer((iIntValue2 * 60) + iIntValue3);
                                                if (num.intValue() != 0) {
                                                    r19 = num;
                                                } else {
                                                    r19 = th;
                                                }
                                                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                                                if (c11VarB4 != null) {
                                                    D0 = c11VarB4.d0();
                                                } else {
                                                    D0 = th;
                                                }
                                                String strL5 = bx0Var6.a0("span.genres").l();
                                                xv1.e(strL5, "text(...)");
                                                List listA1 = c24.a0(strL5, new String[]{","}, 0, 6);
                                                arrayList2 = new ArrayList(kc0.B(listA1, 10));
                                                it = listA1.iterator();
                                                while (it.hasNext()) {
                                                    arrayList2.add(c24.p0((String) it.next()).toString());
                                                }
                                                arrayList3 = new ArrayList();
                                                size = arrayList2.size();
                                                i = 0;
                                                while (i < size) {
                                                    obj15 = arrayList2.get(i);
                                                    i++;
                                                    if (((String) obj15).length() > 0) {
                                                        arrayList3.add(obj15);
                                                    }
                                                }
                                                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                                                size2 = arrayList3.size();
                                                i2 = 0;
                                                while (i2 < size2) {
                                                    Object obj22 = arrayList3.get(i2);
                                                    i2++;
                                                    String str110 = (String) obj22;
                                                    arrayList4.add(new Genre(str110, str110, null, 4, null));
                                                }
                                                f11VarA0 = bx0Var6.a0("ul#s-list li");
                                                xv1.e(f11VarA0, "select(...)");
                                                size3 = f11VarA0.size();
                                                i3 = 0;
                                                while (true) {
                                                    if (i3 < size3) {
                                                        obj14 = f11VarA0.get(i3);
                                                        i3++;
                                                        c11VarB5 = ((c11) obj14).b0("span");
                                                        if (c11VarB5 != null) {
                                                        }
                                                    } else {
                                                        obj14 = th;
                                                    }
                                                }
                                                c11Var = (c11) obj14;
                                                if (c11Var != null) {
                                                    arrayList5 = j21.R;
                                                } else {
                                                    arrayList5 = j21.R;
                                                }
                                                arrayList6 = new ArrayList(kc0.B(list5, 10));
                                                while (r1.hasNext()) {
                                                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                                                }
                                                return new TvShow(str11, strL1, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                                            }
                                            while (true) {
                                                if (i3 < size3) {
                                                    obj14 = f11VarA0.get(i3);
                                                    i3++;
                                                    c11VarB5 = ((c11) obj14).b0("span");
                                                    if (c11VarB5 != null) {
                                                    }
                                                } else {
                                                    obj14 = th;
                                                }
                                            }
                                        } catch (Exception unused2) {
                                            filmData2 = filmData;
                                            obj10 = obj8;
                                            obj11 = obj5;
                                            str7 = str4;
                                            bx0Var5 = bx0Var4;
                                            list4 = list3;
                                        }
                                        service4 = service;
                                    } catch (Exception unused3) {
                                        str4 = str6;
                                        obj5 = obj9;
                                    }
                                } catch (Exception unused4) {
                                    obj3 = obj;
                                    bx0Var3 = bx0Var2;
                                    obj4 = obj2;
                                    str5 = str4;
                                    list2 = list;
                                    filmData = null;
                                    obj7 = obj3;
                                    obj6 = obj4;
                                    obj5 = obj2;
                                }
                            } catch (Exception unused5) {
                                str4 = str3;
                                obj2 = obj;
                                obj = strF0;
                            }
                            obj3 = obj;
                            bx0Var3 = bx0Var2;
                            obj4 = obj2;
                            str5 = str4;
                            list2 = list;
                            filmData = null;
                            obj7 = obj3;
                            obj6 = obj4;
                            obj5 = obj2;
                            obj8 = obj7;
                            list3 = list2;
                            bx0Var4 = bx0Var3;
                            str6 = str5;
                            obj9 = obj6;
                            filmData2 = filmData;
                            obj10 = obj8;
                            obj11 = obj5;
                            str7 = str4;
                            bx0Var5 = bx0Var4;
                            list4 = list3;
                            bx0 bx0Var10 = bx0Var5;
                            obj12 = obj10;
                            r4 = obj11;
                            bx0Var6 = bx0Var10;
                            list5 = list4;
                            list6 = null;
                            if (filmData2 != null) {
                                strConcat = null;
                            } else {
                                strConcat = null;
                            }
                            if (filmData2 != null) {
                                affiche = null;
                            } else {
                                affiche = null;
                            }
                            if (filmData2 != null) {
                                th = null;
                                affiche2 = null;
                            } else {
                                th = null;
                                affiche2 = null;
                            }
                            c11VarB0 = bx0Var6.b0("div.fr-votes");
                            if (c11VarB0 != null) {
                                c02512.L$0 = str7;
                                c02512.L$1 = bx0Var6;
                                c02512.L$2 = list5;
                                c02512.L$3 = obj12;
                                c02512.L$4 = list6;
                                c02512.L$5 = strConcat;
                                c02512.L$6 = affiche;
                                c02512.L$7 = affiche2;
                                c02512.label = 6;
                                rating = r4.getRating(c11VarB0, c02512);
                                if (rating != tk0Var) {
                                    str12 = affiche2;
                                    str13 = str7;
                                    str14 = affiche;
                                    list7 = list5;
                                    obj18 = rating;
                                    str15 = strConcat;
                                    obj17 = obj12;
                                    r22 = (Double) obj18;
                                    str8 = str12;
                                    str10 = str14;
                                    str9 = str15;
                                    str11 = str13;
                                    list5 = list7;
                                    obj13 = obj17;
                                }
                            } else {
                                r22 = th;
                                str8 = affiche2;
                                str9 = strConcat;
                                str10 = affiche;
                                str11 = str7;
                                obj13 = obj12;
                            }
                            r26 = obj13;
                            c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                            if (c11VarB1 != null) {
                                H = c11VarB1.h("content");
                            } else {
                                H = th;
                            }
                            if (H == 0) {
                                H = "";
                            }
                            numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (list6 != null) {
                                arrayList7 = new ArrayList(kc0.B(list6, 10));
                                i5 = 0;
                                while (r5.hasNext()) {
                                    i6 = i5 + 1;
                                    if (i5 >= 0) {
                                        jc0.A();
                                        throw th;
                                    }
                                    SeasonData seasonData3 = (SeasonData) obj19;
                                    id = seasonData3.getId();
                                    if (id == null) {
                                        id = String.valueOf(i5);
                                    }
                                    String str111 = id;
                                    title = seasonData3.getTitle();
                                    if (title != null) {
                                        iIntValue4 = i6;
                                    } else {
                                        iIntValue4 = i6;
                                    }
                                    title2 = seasonData3.getTitle();
                                    if (title2 == null) {
                                        title2 = cd2.l(i6, "Saison ");
                                    }
                                    arrayList7.add(new Season(str111, iIntValue4, title2, seasonData3.getAffiche(), null, null, 48, null));
                                    i5 = i6;
                                }
                                arrayList = ic0.y0(arrayList7);
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (arrayList.isEmpty()) {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            } else {
                                size4 = arrayList.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        obj16 = arrayList.get(i4);
                                        i4++;
                                        if (((Season) obj16).getNumber() == iIntValue) {
                                        }
                                    } else {
                                        if (c24.w(H, "- Saison", false)) {
                                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                        } else {
                                            Concat = H;
                                        }
                                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                    }
                                }
                            }
                            if (arrayList.size() > 1) {
                                nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                    }
                                });
                            }
                            String strL6 = c24.l0(H, "- Saison");
                            c11VarB2 = bx0Var6.b0("div.fdesc > p");
                            if (c11VarB2 != null) {
                                str16 = "";
                            } else {
                                str16 = "";
                            }
                            c11VarB3 = bx0Var6.b0("span.release");
                            if (c11VarB3 != null) {
                                string = th;
                            } else {
                                string = th;
                            }
                            String strL7 = bx0Var6.a0("span.runtime").l();
                            xv1.e(strL7, "text(...)");
                            String strF3 = c24.f0(strL7, " ", strL7);
                            numK2 = j24.k(c24.i0(strF3, "h", strF3));
                            if (numK2 != null) {
                                iIntValue2 = numK2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            numK3 = j24.k(c24.p0(c24.f0(strF3, "h", strF3)).toString());
                            if (numK3 != null) {
                                iIntValue3 = numK3.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            num = new Integer((iIntValue2 * 60) + iIntValue3);
                            if (num.intValue() != 0) {
                                r19 = num;
                            } else {
                                r19 = th;
                            }
                            c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                            if (c11VarB4 != null) {
                                D0 = c11VarB4.d0();
                            } else {
                                D0 = th;
                            }
                            String strL8 = bx0Var6.a0("span.genres").l();
                            xv1.e(strL8, "text(...)");
                            List listA2 = c24.a0(strL8, new String[]{","}, 0, 6);
                            arrayList2 = new ArrayList(kc0.B(listA2, 10));
                            it = listA2.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(c24.p0((String) it.next()).toString());
                            }
                            arrayList3 = new ArrayList();
                            size = arrayList2.size();
                            i = 0;
                            while (i < size) {
                                obj15 = arrayList2.get(i);
                                i++;
                                if (((String) obj15).length() > 0) {
                                    arrayList3.add(obj15);
                                }
                            }
                            arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                            size2 = arrayList3.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj23 = arrayList3.get(i2);
                                i2++;
                                String str112 = (String) obj23;
                                arrayList4.add(new Genre(str112, str112, null, 4, null));
                            }
                            f11VarA0 = bx0Var6.a0("ul#s-list li");
                            xv1.e(f11VarA0, "select(...)");
                            size3 = f11VarA0.size();
                            i3 = 0;
                            c11Var = (c11) obj14;
                            if (c11Var != null) {
                                arrayList5 = j21.R;
                            } else {
                                arrayList5 = j21.R;
                            }
                            arrayList6 = new ArrayList(kc0.B(list5, 10));
                            while (r1.hasNext()) {
                                arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                            }
                            return new TvShow(str11, strL6, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                        }
                    }
                }
                return tk0Var;
            case 1:
                String str20 = (String) c02512.L$1;
                FrenchStreamProvider frenchStreamProvider3 = (FrenchStreamProvider) c02512.L$0;
                o56.d(obj18);
                str2 = str20;
                frenchStreamProvider = frenchStreamProvider3;
                service2 = service;
                if (service2 != null) {
                    xv1.q("service");
                    throw null;
                }
                c02512.L$0 = frenchStreamProvider;
                c02512.L$1 = str2;
                c02512.label = 2;
                item = service2.getItem(str2, "dle_skin=VFV25", c02512);
                if (item != tk0Var) {
                    str3 = str2;
                    obj18 = item;
                    frenchStreamProvider2 = frenchStreamProvider;
                    bx0Var = (bx0) obj18;
                    c02512.L$0 = frenchStreamProvider2;
                    c02512.L$1 = str3;
                    c02512.L$2 = bx0Var;
                    c02512.label = 3;
                    objExtractActors = frenchStreamProvider2.extractActors(bx0Var, c02512);
                    if (objExtractActors != tk0Var) {
                        bx0Var2 = bx0Var;
                        obj18 = objExtractActors;
                        obj = frenchStreamProvider2;
                        list = (List) obj18;
                        strF0 = c24.f0(str3, "newsid=", str3);
                        service3 = service;
                        if (service3 != null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02512.L$0 = obj;
                        c02512.L$1 = str3;
                        c02512.L$2 = bx0Var2;
                        c02512.L$3 = list;
                        c02512.L$4 = strF0;
                        c02512.label = 4;
                        obj2 = obj;
                        str4 = str3;
                        filmData$default = Service.DefaultImpls.getFilmData$default(service3, strF0, null, null, c02512, 6, null);
                        if (filmData$default != tk0Var) {
                            list2 = list;
                            obj18 = filmData$default;
                            obj3 = strF0;
                            bx0Var3 = bx0Var2;
                            obj4 = obj2;
                            str5 = str4;
                            filmData = (FilmData) obj18;
                            obj7 = obj3;
                            obj6 = obj4;
                            obj5 = obj2;
                            obj8 = obj7;
                            list3 = list2;
                            bx0Var4 = bx0Var3;
                            str6 = str5;
                            obj9 = obj6;
                            service4 = service;
                            if (service4 == null) {
                                xv1.q("service");
                                throw null;
                            }
                            if (filmData != null) {
                                meta = filmData.getMeta();
                                if (meta != null) {
                                    tagz = "";
                                } else {
                                    tagz = "";
                                }
                            } else {
                                tagz = "";
                            }
                            c02512.L$0 = obj9;
                            c02512.L$1 = str6;
                            c02512.L$2 = bx0Var4;
                            c02512.L$3 = list3;
                            c02512.L$4 = obj8;
                            c02512.L$5 = filmData;
                            c02512.label = 5;
                            seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                            if (seasonsData$default != tk0Var) {
                                filmData2 = filmData;
                                obj18 = seasonsData$default;
                                obj10 = obj8;
                                obj11 = obj9;
                                str7 = str6;
                                bx0Var5 = bx0Var4;
                                list4 = list3;
                                List list11 = list4;
                                list6 = (List) obj18;
                                list5 = list11;
                                bx0 bx0Var11 = bx0Var5;
                                obj12 = obj10;
                                r4 = obj11;
                                bx0Var6 = bx0Var11;
                                if (filmData2 != null) {
                                    strConcat = null;
                                } else {
                                    strConcat = null;
                                }
                                if (filmData2 != null) {
                                    affiche = null;
                                } else {
                                    affiche = null;
                                }
                                if (filmData2 != null) {
                                    th = null;
                                    affiche2 = null;
                                } else {
                                    th = null;
                                    affiche2 = null;
                                }
                                c11VarB0 = bx0Var6.b0("div.fr-votes");
                                if (c11VarB0 != null) {
                                    c02512.L$0 = str7;
                                    c02512.L$1 = bx0Var6;
                                    c02512.L$2 = list5;
                                    c02512.L$3 = obj12;
                                    c02512.L$4 = list6;
                                    c02512.L$5 = strConcat;
                                    c02512.L$6 = affiche;
                                    c02512.L$7 = affiche2;
                                    c02512.label = 6;
                                    rating = r4.getRating(c11VarB0, c02512);
                                    if (rating != tk0Var) {
                                        str12 = affiche2;
                                        str13 = str7;
                                        str14 = affiche;
                                        list7 = list5;
                                        obj18 = rating;
                                        str15 = strConcat;
                                        obj17 = obj12;
                                        r22 = (Double) obj18;
                                        str8 = str12;
                                        str10 = str14;
                                        str9 = str15;
                                        str11 = str13;
                                        list5 = list7;
                                        obj13 = obj17;
                                    }
                                } else {
                                    r22 = th;
                                    str8 = affiche2;
                                    str9 = strConcat;
                                    str10 = affiche;
                                    str11 = str7;
                                    obj13 = obj12;
                                }
                                r26 = obj13;
                                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                                if (c11VarB1 != null) {
                                    H = c11VarB1.h("content");
                                } else {
                                    H = th;
                                }
                                if (H == 0) {
                                    H = "";
                                }
                                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                                if (numK != null) {
                                    iIntValue = numK.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (list6 != null) {
                                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                                    i5 = 0;
                                    while (r5.hasNext()) {
                                        i6 = i5 + 1;
                                        if (i5 >= 0) {
                                            jc0.A();
                                            throw th;
                                        }
                                        SeasonData seasonData4 = (SeasonData) obj19;
                                        id = seasonData4.getId();
                                        if (id == null) {
                                            id = String.valueOf(i5);
                                        }
                                        String str113 = id;
                                        title = seasonData4.getTitle();
                                        if (title != null) {
                                            iIntValue4 = i6;
                                        } else {
                                            iIntValue4 = i6;
                                        }
                                        title2 = seasonData4.getTitle();
                                        if (title2 == null) {
                                            title2 = cd2.l(i6, "Saison ");
                                        }
                                        arrayList7.add(new Season(str113, iIntValue4, title2, seasonData4.getAffiche(), null, null, 48, null));
                                        i5 = i6;
                                    }
                                    arrayList = ic0.y0(arrayList7);
                                } else {
                                    arrayList = new ArrayList();
                                }
                                if (arrayList.isEmpty()) {
                                    if (c24.w(H, "- Saison", false)) {
                                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                    } else {
                                        Concat = H;
                                    }
                                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                } else {
                                    size4 = arrayList.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size4) {
                                            obj16 = arrayList.get(i4);
                                            i4++;
                                            if (((Season) obj16).getNumber() == iIntValue) {
                                            }
                                        } else {
                                            if (c24.w(H, "- Saison", false)) {
                                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                            } else {
                                                Concat = H;
                                            }
                                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                        }
                                    }
                                }
                                if (arrayList.size() > 1) {
                                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t, T t2) {
                                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                        }
                                    });
                                }
                                String strL9 = c24.l0(H, "- Saison");
                                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                                if (c11VarB2 != null) {
                                    str16 = "";
                                } else {
                                    str16 = "";
                                }
                                c11VarB3 = bx0Var6.b0("span.release");
                                if (c11VarB3 != null) {
                                    string = th;
                                } else {
                                    string = th;
                                }
                                String strL10 = bx0Var6.a0("span.runtime").l();
                                xv1.e(strL10, "text(...)");
                                String strF4 = c24.f0(strL10, " ", strL10);
                                numK2 = j24.k(c24.i0(strF4, "h", strF4));
                                if (numK2 != null) {
                                    iIntValue2 = numK2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                numK3 = j24.k(c24.p0(c24.f0(strF4, "h", strF4)).toString());
                                if (numK3 != null) {
                                    iIntValue3 = numK3.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                num = new Integer((iIntValue2 * 60) + iIntValue3);
                                if (num.intValue() != 0) {
                                    r19 = num;
                                } else {
                                    r19 = th;
                                }
                                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                                if (c11VarB4 != null) {
                                    D0 = c11VarB4.d0();
                                } else {
                                    D0 = th;
                                }
                                String strL11 = bx0Var6.a0("span.genres").l();
                                xv1.e(strL11, "text(...)");
                                List listA3 = c24.a0(strL11, new String[]{","}, 0, 6);
                                arrayList2 = new ArrayList(kc0.B(listA3, 10));
                                it = listA3.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(c24.p0((String) it.next()).toString());
                                }
                                arrayList3 = new ArrayList();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    obj15 = arrayList2.get(i);
                                    i++;
                                    if (((String) obj15).length() > 0) {
                                        arrayList3.add(obj15);
                                    }
                                }
                                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                                size2 = arrayList3.size();
                                i2 = 0;
                                while (i2 < size2) {
                                    Object obj24 = arrayList3.get(i2);
                                    i2++;
                                    String str114 = (String) obj24;
                                    arrayList4.add(new Genre(str114, str114, null, 4, null));
                                }
                                f11VarA0 = bx0Var6.a0("ul#s-list li");
                                xv1.e(f11VarA0, "select(...)");
                                size3 = f11VarA0.size();
                                i3 = 0;
                                while (true) {
                                    if (i3 < size3) {
                                        obj14 = f11VarA0.get(i3);
                                        i3++;
                                        c11VarB5 = ((c11) obj14).b0("span");
                                        if (c11VarB5 != null) {
                                        }
                                    } else {
                                        obj14 = th;
                                    }
                                }
                                c11Var = (c11) obj14;
                                if (c11Var != null) {
                                    arrayList5 = j21.R;
                                } else {
                                    arrayList5 = j21.R;
                                }
                                arrayList6 = new ArrayList(kc0.B(list5, 10));
                                while (r1.hasNext()) {
                                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                                }
                                return new TvShow(str11, strL9, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                            }
                        }
                        obj3 = obj;
                        bx0Var3 = bx0Var2;
                        obj4 = obj2;
                        str5 = str4;
                        list2 = list;
                        filmData = null;
                        obj7 = obj3;
                        obj6 = obj4;
                        obj5 = obj2;
                        obj8 = obj7;
                        list3 = list2;
                        bx0Var4 = bx0Var3;
                        str6 = str5;
                        obj9 = obj6;
                        service4 = service;
                        if (service4 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        if (filmData != null) {
                            meta = filmData.getMeta();
                            if (meta != null) {
                                tagz = "";
                            } else {
                                tagz = "";
                            }
                        } else {
                            tagz = "";
                        }
                        c02512.L$0 = obj9;
                        c02512.L$1 = str6;
                        c02512.L$2 = bx0Var4;
                        c02512.L$3 = list3;
                        c02512.L$4 = obj8;
                        c02512.L$5 = filmData;
                        c02512.label = 5;
                        seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                        if (seasonsData$default != tk0Var) {
                            filmData2 = filmData;
                            obj18 = seasonsData$default;
                            obj10 = obj8;
                            obj11 = obj9;
                            str7 = str6;
                            bx0Var5 = bx0Var4;
                            list4 = list3;
                            List list12 = list4;
                            list6 = (List) obj18;
                            list5 = list12;
                            bx0 bx0Var12 = bx0Var5;
                            obj12 = obj10;
                            r4 = obj11;
                            bx0Var6 = bx0Var12;
                            if (filmData2 != null) {
                                strConcat = null;
                            } else {
                                strConcat = null;
                            }
                            if (filmData2 != null) {
                                affiche = null;
                            } else {
                                affiche = null;
                            }
                            if (filmData2 != null) {
                                th = null;
                                affiche2 = null;
                            } else {
                                th = null;
                                affiche2 = null;
                            }
                            c11VarB0 = bx0Var6.b0("div.fr-votes");
                            if (c11VarB0 != null) {
                                c02512.L$0 = str7;
                                c02512.L$1 = bx0Var6;
                                c02512.L$2 = list5;
                                c02512.L$3 = obj12;
                                c02512.L$4 = list6;
                                c02512.L$5 = strConcat;
                                c02512.L$6 = affiche;
                                c02512.L$7 = affiche2;
                                c02512.label = 6;
                                rating = r4.getRating(c11VarB0, c02512);
                                if (rating != tk0Var) {
                                    str12 = affiche2;
                                    str13 = str7;
                                    str14 = affiche;
                                    list7 = list5;
                                    obj18 = rating;
                                    str15 = strConcat;
                                    obj17 = obj12;
                                    r22 = (Double) obj18;
                                    str8 = str12;
                                    str10 = str14;
                                    str9 = str15;
                                    str11 = str13;
                                    list5 = list7;
                                    obj13 = obj17;
                                }
                            } else {
                                r22 = th;
                                str8 = affiche2;
                                str9 = strConcat;
                                str10 = affiche;
                                str11 = str7;
                                obj13 = obj12;
                            }
                            r26 = obj13;
                            c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                            if (c11VarB1 != null) {
                                H = c11VarB1.h("content");
                            } else {
                                H = th;
                            }
                            if (H == 0) {
                                H = "";
                            }
                            numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (list6 != null) {
                                arrayList7 = new ArrayList(kc0.B(list6, 10));
                                i5 = 0;
                                while (r5.hasNext()) {
                                    i6 = i5 + 1;
                                    if (i5 >= 0) {
                                        jc0.A();
                                        throw th;
                                    }
                                    SeasonData seasonData5 = (SeasonData) obj19;
                                    id = seasonData5.getId();
                                    if (id == null) {
                                        id = String.valueOf(i5);
                                    }
                                    String str115 = id;
                                    title = seasonData5.getTitle();
                                    if (title != null) {
                                        iIntValue4 = i6;
                                    } else {
                                        iIntValue4 = i6;
                                    }
                                    title2 = seasonData5.getTitle();
                                    if (title2 == null) {
                                        title2 = cd2.l(i6, "Saison ");
                                    }
                                    arrayList7.add(new Season(str115, iIntValue4, title2, seasonData5.getAffiche(), null, null, 48, null));
                                    i5 = i6;
                                }
                                arrayList = ic0.y0(arrayList7);
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (arrayList.isEmpty()) {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            } else {
                                size4 = arrayList.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        obj16 = arrayList.get(i4);
                                        i4++;
                                        if (((Season) obj16).getNumber() == iIntValue) {
                                        }
                                    } else {
                                        if (c24.w(H, "- Saison", false)) {
                                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                        } else {
                                            Concat = H;
                                        }
                                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                    }
                                }
                            }
                            if (arrayList.size() > 1) {
                                nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                    }
                                });
                            }
                            String strL12 = c24.l0(H, "- Saison");
                            c11VarB2 = bx0Var6.b0("div.fdesc > p");
                            if (c11VarB2 != null) {
                                str16 = "";
                            } else {
                                str16 = "";
                            }
                            c11VarB3 = bx0Var6.b0("span.release");
                            if (c11VarB3 != null) {
                                string = th;
                            } else {
                                string = th;
                            }
                            String strL13 = bx0Var6.a0("span.runtime").l();
                            xv1.e(strL13, "text(...)");
                            String strF5 = c24.f0(strL13, " ", strL13);
                            numK2 = j24.k(c24.i0(strF5, "h", strF5));
                            if (numK2 != null) {
                                iIntValue2 = numK2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            numK3 = j24.k(c24.p0(c24.f0(strF5, "h", strF5)).toString());
                            if (numK3 != null) {
                                iIntValue3 = numK3.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            num = new Integer((iIntValue2 * 60) + iIntValue3);
                            if (num.intValue() != 0) {
                                r19 = num;
                            } else {
                                r19 = th;
                            }
                            c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                            if (c11VarB4 != null) {
                                D0 = c11VarB4.d0();
                            } else {
                                D0 = th;
                            }
                            String strL14 = bx0Var6.a0("span.genres").l();
                            xv1.e(strL14, "text(...)");
                            List listA4 = c24.a0(strL14, new String[]{","}, 0, 6);
                            arrayList2 = new ArrayList(kc0.B(listA4, 10));
                            it = listA4.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(c24.p0((String) it.next()).toString());
                            }
                            arrayList3 = new ArrayList();
                            size = arrayList2.size();
                            i = 0;
                            while (i < size) {
                                obj15 = arrayList2.get(i);
                                i++;
                                if (((String) obj15).length() > 0) {
                                    arrayList3.add(obj15);
                                }
                            }
                            arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                            size2 = arrayList3.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj25 = arrayList3.get(i2);
                                i2++;
                                String str116 = (String) obj25;
                                arrayList4.add(new Genre(str116, str116, null, 4, null));
                            }
                            f11VarA0 = bx0Var6.a0("ul#s-list li");
                            xv1.e(f11VarA0, "select(...)");
                            size3 = f11VarA0.size();
                            i3 = 0;
                            while (true) {
                                if (i3 < size3) {
                                    obj14 = f11VarA0.get(i3);
                                    i3++;
                                    c11VarB5 = ((c11) obj14).b0("span");
                                    if (c11VarB5 != null) {
                                    }
                                } else {
                                    obj14 = th;
                                }
                            }
                            c11Var = (c11) obj14;
                            if (c11Var != null) {
                                arrayList5 = j21.R;
                            } else {
                                arrayList5 = j21.R;
                            }
                            arrayList6 = new ArrayList(kc0.B(list5, 10));
                            while (r1.hasNext()) {
                                arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                            }
                            return new TvShow(str11, strL12, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                        }
                        filmData2 = filmData;
                        obj10 = obj8;
                        obj11 = obj5;
                        str7 = str4;
                        bx0Var5 = bx0Var4;
                        list4 = list3;
                        bx0 bx0Var13 = bx0Var5;
                        obj12 = obj10;
                        r4 = obj11;
                        bx0Var6 = bx0Var13;
                        list5 = list4;
                        list6 = null;
                        if (filmData2 != null) {
                            strConcat = null;
                        } else {
                            strConcat = null;
                        }
                        if (filmData2 != null) {
                            affiche = null;
                        } else {
                            affiche = null;
                        }
                        if (filmData2 != null) {
                            th = null;
                            affiche2 = null;
                        } else {
                            th = null;
                            affiche2 = null;
                        }
                        c11VarB0 = bx0Var6.b0("div.fr-votes");
                        if (c11VarB0 != null) {
                            c02512.L$0 = str7;
                            c02512.L$1 = bx0Var6;
                            c02512.L$2 = list5;
                            c02512.L$3 = obj12;
                            c02512.L$4 = list6;
                            c02512.L$5 = strConcat;
                            c02512.L$6 = affiche;
                            c02512.L$7 = affiche2;
                            c02512.label = 6;
                            rating = r4.getRating(c11VarB0, c02512);
                            if (rating != tk0Var) {
                                str12 = affiche2;
                                str13 = str7;
                                str14 = affiche;
                                list7 = list5;
                                obj18 = rating;
                                str15 = strConcat;
                                obj17 = obj12;
                                r22 = (Double) obj18;
                                str8 = str12;
                                str10 = str14;
                                str9 = str15;
                                str11 = str13;
                                list5 = list7;
                                obj13 = obj17;
                            }
                        } else {
                            r22 = th;
                            str8 = affiche2;
                            str9 = strConcat;
                            str10 = affiche;
                            str11 = str7;
                            obj13 = obj12;
                        }
                        r26 = obj13;
                        c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                        if (c11VarB1 != null) {
                            H = c11VarB1.h("content");
                        } else {
                            H = th;
                        }
                        if (H == 0) {
                            H = "";
                        }
                        numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (list6 != null) {
                            arrayList7 = new ArrayList(kc0.B(list6, 10));
                            i5 = 0;
                            while (r5.hasNext()) {
                                i6 = i5 + 1;
                                if (i5 >= 0) {
                                    jc0.A();
                                    throw th;
                                }
                                SeasonData seasonData6 = (SeasonData) obj19;
                                id = seasonData6.getId();
                                if (id == null) {
                                    id = String.valueOf(i5);
                                }
                                String str117 = id;
                                title = seasonData6.getTitle();
                                if (title != null) {
                                    iIntValue4 = i6;
                                } else {
                                    iIntValue4 = i6;
                                }
                                title2 = seasonData6.getTitle();
                                if (title2 == null) {
                                    title2 = cd2.l(i6, "Saison ");
                                }
                                arrayList7.add(new Season(str117, iIntValue4, title2, seasonData6.getAffiche(), null, null, 48, null));
                                i5 = i6;
                            }
                            arrayList = ic0.y0(arrayList7);
                        } else {
                            arrayList = new ArrayList();
                        }
                        if (arrayList.isEmpty()) {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        } else {
                            size4 = arrayList.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size4) {
                                    obj16 = arrayList.get(i4);
                                    i4++;
                                    if (((Season) obj16).getNumber() == iIntValue) {
                                    }
                                } else {
                                    if (c24.w(H, "- Saison", false)) {
                                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                    } else {
                                        Concat = H;
                                    }
                                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                }
                            }
                        }
                        if (arrayList.size() > 1) {
                            nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                }
                            });
                        }
                        String strL15 = c24.l0(H, "- Saison");
                        c11VarB2 = bx0Var6.b0("div.fdesc > p");
                        if (c11VarB2 != null) {
                            str16 = "";
                        } else {
                            str16 = "";
                        }
                        c11VarB3 = bx0Var6.b0("span.release");
                        if (c11VarB3 != null) {
                            string = th;
                        } else {
                            string = th;
                        }
                        String strL16 = bx0Var6.a0("span.runtime").l();
                        xv1.e(strL16, "text(...)");
                        String strF6 = c24.f0(strL16, " ", strL16);
                        numK2 = j24.k(c24.i0(strF6, "h", strF6));
                        if (numK2 != null) {
                            iIntValue2 = numK2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        numK3 = j24.k(c24.p0(c24.f0(strF6, "h", strF6)).toString());
                        if (numK3 != null) {
                            iIntValue3 = numK3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        num = new Integer((iIntValue2 * 60) + iIntValue3);
                        if (num.intValue() != 0) {
                            r19 = num;
                        } else {
                            r19 = th;
                        }
                        c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                        if (c11VarB4 != null) {
                            D0 = c11VarB4.d0();
                        } else {
                            D0 = th;
                        }
                        String strL17 = bx0Var6.a0("span.genres").l();
                        xv1.e(strL17, "text(...)");
                        List listA5 = c24.a0(strL17, new String[]{","}, 0, 6);
                        arrayList2 = new ArrayList(kc0.B(listA5, 10));
                        it = listA5.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(c24.p0((String) it.next()).toString());
                        }
                        arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            obj15 = arrayList2.get(i);
                            i++;
                            if (((String) obj15).length() > 0) {
                                arrayList3.add(obj15);
                            }
                        }
                        arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        size2 = arrayList3.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj26 = arrayList3.get(i2);
                            i2++;
                            String str118 = (String) obj26;
                            arrayList4.add(new Genre(str118, str118, null, 4, null));
                        }
                        f11VarA0 = bx0Var6.a0("ul#s-list li");
                        xv1.e(f11VarA0, "select(...)");
                        size3 = f11VarA0.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                obj14 = f11VarA0.get(i3);
                                i3++;
                                c11VarB5 = ((c11) obj14).b0("span");
                                if (c11VarB5 != null) {
                                }
                            } else {
                                obj14 = th;
                            }
                        }
                        c11Var = (c11) obj14;
                        if (c11Var != null) {
                            arrayList5 = j21.R;
                        } else {
                            arrayList5 = j21.R;
                        }
                        arrayList6 = new ArrayList(kc0.B(list5, 10));
                        while (r1.hasNext()) {
                            arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                        }
                        return new TvShow(str11, strL15, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                    }
                }
                return tk0Var;
            case 2:
                str3 = (String) c02512.L$1;
                FrenchStreamProvider frenchStreamProvider4 = (FrenchStreamProvider) c02512.L$0;
                o56.d(obj18);
                frenchStreamProvider2 = frenchStreamProvider4;
                bx0Var = (bx0) obj18;
                c02512.L$0 = frenchStreamProvider2;
                c02512.L$1 = str3;
                c02512.L$2 = bx0Var;
                c02512.label = 3;
                objExtractActors = frenchStreamProvider2.extractActors(bx0Var, c02512);
                if (objExtractActors != tk0Var) {
                    bx0Var2 = bx0Var;
                    obj18 = objExtractActors;
                    obj = frenchStreamProvider2;
                    list = (List) obj18;
                    strF0 = c24.f0(str3, "newsid=", str3);
                    service3 = service;
                    if (service3 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02512.L$0 = obj;
                    c02512.L$1 = str3;
                    c02512.L$2 = bx0Var2;
                    c02512.L$3 = list;
                    c02512.L$4 = strF0;
                    c02512.label = 4;
                    obj2 = obj;
                    str4 = str3;
                    filmData$default = Service.DefaultImpls.getFilmData$default(service3, strF0, null, null, c02512, 6, null);
                    if (filmData$default != tk0Var) {
                        list2 = list;
                        obj18 = filmData$default;
                        obj3 = strF0;
                        bx0Var3 = bx0Var2;
                        obj4 = obj2;
                        str5 = str4;
                        filmData = (FilmData) obj18;
                        obj7 = obj3;
                        obj6 = obj4;
                        obj5 = obj2;
                        obj8 = obj7;
                        list3 = list2;
                        bx0Var4 = bx0Var3;
                        str6 = str5;
                        obj9 = obj6;
                        service4 = service;
                        if (service4 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        if (filmData != null) {
                            meta = filmData.getMeta();
                            if (meta != null) {
                                tagz = "";
                            } else {
                                tagz = "";
                            }
                        } else {
                            tagz = "";
                        }
                        c02512.L$0 = obj9;
                        c02512.L$1 = str6;
                        c02512.L$2 = bx0Var4;
                        c02512.L$3 = list3;
                        c02512.L$4 = obj8;
                        c02512.L$5 = filmData;
                        c02512.label = 5;
                        seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                        if (seasonsData$default != tk0Var) {
                            filmData2 = filmData;
                            obj18 = seasonsData$default;
                            obj10 = obj8;
                            obj11 = obj9;
                            str7 = str6;
                            bx0Var5 = bx0Var4;
                            list4 = list3;
                            List list13 = list4;
                            list6 = (List) obj18;
                            list5 = list13;
                            bx0 bx0Var14 = bx0Var5;
                            obj12 = obj10;
                            r4 = obj11;
                            bx0Var6 = bx0Var14;
                            if (filmData2 != null) {
                                strConcat = null;
                            } else {
                                strConcat = null;
                            }
                            if (filmData2 != null) {
                                affiche = null;
                            } else {
                                affiche = null;
                            }
                            if (filmData2 != null) {
                                th = null;
                                affiche2 = null;
                            } else {
                                th = null;
                                affiche2 = null;
                            }
                            c11VarB0 = bx0Var6.b0("div.fr-votes");
                            if (c11VarB0 != null) {
                                c02512.L$0 = str7;
                                c02512.L$1 = bx0Var6;
                                c02512.L$2 = list5;
                                c02512.L$3 = obj12;
                                c02512.L$4 = list6;
                                c02512.L$5 = strConcat;
                                c02512.L$6 = affiche;
                                c02512.L$7 = affiche2;
                                c02512.label = 6;
                                rating = r4.getRating(c11VarB0, c02512);
                                if (rating != tk0Var) {
                                    str12 = affiche2;
                                    str13 = str7;
                                    str14 = affiche;
                                    list7 = list5;
                                    obj18 = rating;
                                    str15 = strConcat;
                                    obj17 = obj12;
                                    r22 = (Double) obj18;
                                    str8 = str12;
                                    str10 = str14;
                                    str9 = str15;
                                    str11 = str13;
                                    list5 = list7;
                                    obj13 = obj17;
                                }
                            } else {
                                r22 = th;
                                str8 = affiche2;
                                str9 = strConcat;
                                str10 = affiche;
                                str11 = str7;
                                obj13 = obj12;
                            }
                            r26 = obj13;
                            c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                            if (c11VarB1 != null) {
                                H = c11VarB1.h("content");
                            } else {
                                H = th;
                            }
                            if (H == 0) {
                                H = "";
                            }
                            numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (list6 != null) {
                                arrayList7 = new ArrayList(kc0.B(list6, 10));
                                i5 = 0;
                                while (r5.hasNext()) {
                                    i6 = i5 + 1;
                                    if (i5 >= 0) {
                                        jc0.A();
                                        throw th;
                                    }
                                    SeasonData seasonData7 = (SeasonData) obj19;
                                    id = seasonData7.getId();
                                    if (id == null) {
                                        id = String.valueOf(i5);
                                    }
                                    String str119 = id;
                                    title = seasonData7.getTitle();
                                    if (title != null) {
                                        iIntValue4 = i6;
                                    } else {
                                        iIntValue4 = i6;
                                    }
                                    title2 = seasonData7.getTitle();
                                    if (title2 == null) {
                                        title2 = cd2.l(i6, "Saison ");
                                    }
                                    arrayList7.add(new Season(str119, iIntValue4, title2, seasonData7.getAffiche(), null, null, 48, null));
                                    i5 = i6;
                                }
                                arrayList = ic0.y0(arrayList7);
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (arrayList.isEmpty()) {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            } else {
                                size4 = arrayList.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        obj16 = arrayList.get(i4);
                                        i4++;
                                        if (((Season) obj16).getNumber() == iIntValue) {
                                        }
                                    } else {
                                        if (c24.w(H, "- Saison", false)) {
                                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                        } else {
                                            Concat = H;
                                        }
                                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                    }
                                }
                            }
                            if (arrayList.size() > 1) {
                                nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                    }
                                });
                            }
                            String strL18 = c24.l0(H, "- Saison");
                            c11VarB2 = bx0Var6.b0("div.fdesc > p");
                            if (c11VarB2 != null) {
                                str16 = "";
                            } else {
                                str16 = "";
                            }
                            c11VarB3 = bx0Var6.b0("span.release");
                            if (c11VarB3 != null) {
                                string = th;
                            } else {
                                string = th;
                            }
                            String strL19 = bx0Var6.a0("span.runtime").l();
                            xv1.e(strL19, "text(...)");
                            String strF7 = c24.f0(strL19, " ", strL19);
                            numK2 = j24.k(c24.i0(strF7, "h", strF7));
                            if (numK2 != null) {
                                iIntValue2 = numK2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            numK3 = j24.k(c24.p0(c24.f0(strF7, "h", strF7)).toString());
                            if (numK3 != null) {
                                iIntValue3 = numK3.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            num = new Integer((iIntValue2 * 60) + iIntValue3);
                            if (num.intValue() != 0) {
                                r19 = num;
                            } else {
                                r19 = th;
                            }
                            c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                            if (c11VarB4 != null) {
                                D0 = c11VarB4.d0();
                            } else {
                                D0 = th;
                            }
                            String strL110 = bx0Var6.a0("span.genres").l();
                            xv1.e(strL110, "text(...)");
                            List listA6 = c24.a0(strL110, new String[]{","}, 0, 6);
                            arrayList2 = new ArrayList(kc0.B(listA6, 10));
                            it = listA6.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(c24.p0((String) it.next()).toString());
                            }
                            arrayList3 = new ArrayList();
                            size = arrayList2.size();
                            i = 0;
                            while (i < size) {
                                obj15 = arrayList2.get(i);
                                i++;
                                if (((String) obj15).length() > 0) {
                                    arrayList3.add(obj15);
                                }
                            }
                            arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                            size2 = arrayList3.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj27 = arrayList3.get(i2);
                                i2++;
                                String str1110 = (String) obj27;
                                arrayList4.add(new Genre(str1110, str1110, null, 4, null));
                            }
                            f11VarA0 = bx0Var6.a0("ul#s-list li");
                            xv1.e(f11VarA0, "select(...)");
                            size3 = f11VarA0.size();
                            i3 = 0;
                            while (true) {
                                if (i3 < size3) {
                                    obj14 = f11VarA0.get(i3);
                                    i3++;
                                    c11VarB5 = ((c11) obj14).b0("span");
                                    if (c11VarB5 != null) {
                                    }
                                } else {
                                    obj14 = th;
                                }
                            }
                            c11Var = (c11) obj14;
                            if (c11Var != null) {
                                arrayList5 = j21.R;
                            } else {
                                arrayList5 = j21.R;
                            }
                            arrayList6 = new ArrayList(kc0.B(list5, 10));
                            while (r1.hasNext()) {
                                arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                            }
                            return new TvShow(str11, strL18, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                        }
                    }
                    obj3 = obj;
                    bx0Var3 = bx0Var2;
                    obj4 = obj2;
                    str5 = str4;
                    list2 = list;
                    filmData = null;
                    obj7 = obj3;
                    obj6 = obj4;
                    obj5 = obj2;
                    obj8 = obj7;
                    list3 = list2;
                    bx0Var4 = bx0Var3;
                    str6 = str5;
                    obj9 = obj6;
                    service4 = service;
                    if (service4 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    if (filmData != null) {
                        meta = filmData.getMeta();
                        if (meta != null) {
                            tagz = "";
                        } else {
                            tagz = "";
                        }
                    } else {
                        tagz = "";
                    }
                    c02512.L$0 = obj9;
                    c02512.L$1 = str6;
                    c02512.L$2 = bx0Var4;
                    c02512.L$3 = list3;
                    c02512.L$4 = obj8;
                    c02512.L$5 = filmData;
                    c02512.label = 5;
                    seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                    if (seasonsData$default != tk0Var) {
                        filmData2 = filmData;
                        obj18 = seasonsData$default;
                        obj10 = obj8;
                        obj11 = obj9;
                        str7 = str6;
                        bx0Var5 = bx0Var4;
                        list4 = list3;
                        List list14 = list4;
                        list6 = (List) obj18;
                        list5 = list14;
                        bx0 bx0Var15 = bx0Var5;
                        obj12 = obj10;
                        r4 = obj11;
                        bx0Var6 = bx0Var15;
                        if (filmData2 != null) {
                            strConcat = null;
                        } else {
                            strConcat = null;
                        }
                        if (filmData2 != null) {
                            affiche = null;
                        } else {
                            affiche = null;
                        }
                        if (filmData2 != null) {
                            th = null;
                            affiche2 = null;
                        } else {
                            th = null;
                            affiche2 = null;
                        }
                        c11VarB0 = bx0Var6.b0("div.fr-votes");
                        if (c11VarB0 != null) {
                            c02512.L$0 = str7;
                            c02512.L$1 = bx0Var6;
                            c02512.L$2 = list5;
                            c02512.L$3 = obj12;
                            c02512.L$4 = list6;
                            c02512.L$5 = strConcat;
                            c02512.L$6 = affiche;
                            c02512.L$7 = affiche2;
                            c02512.label = 6;
                            rating = r4.getRating(c11VarB0, c02512);
                            if (rating != tk0Var) {
                                str12 = affiche2;
                                str13 = str7;
                                str14 = affiche;
                                list7 = list5;
                                obj18 = rating;
                                str15 = strConcat;
                                obj17 = obj12;
                                r22 = (Double) obj18;
                                str8 = str12;
                                str10 = str14;
                                str9 = str15;
                                str11 = str13;
                                list5 = list7;
                                obj13 = obj17;
                            }
                        } else {
                            r22 = th;
                            str8 = affiche2;
                            str9 = strConcat;
                            str10 = affiche;
                            str11 = str7;
                            obj13 = obj12;
                        }
                        r26 = obj13;
                        c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                        if (c11VarB1 != null) {
                            H = c11VarB1.h("content");
                        } else {
                            H = th;
                        }
                        if (H == 0) {
                            H = "";
                        }
                        numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (list6 != null) {
                            arrayList7 = new ArrayList(kc0.B(list6, 10));
                            i5 = 0;
                            while (r5.hasNext()) {
                                i6 = i5 + 1;
                                if (i5 >= 0) {
                                    jc0.A();
                                    throw th;
                                }
                                SeasonData seasonData8 = (SeasonData) obj19;
                                id = seasonData8.getId();
                                if (id == null) {
                                    id = String.valueOf(i5);
                                }
                                String str1111 = id;
                                title = seasonData8.getTitle();
                                if (title != null) {
                                    iIntValue4 = i6;
                                } else {
                                    iIntValue4 = i6;
                                }
                                title2 = seasonData8.getTitle();
                                if (title2 == null) {
                                    title2 = cd2.l(i6, "Saison ");
                                }
                                arrayList7.add(new Season(str1111, iIntValue4, title2, seasonData8.getAffiche(), null, null, 48, null));
                                i5 = i6;
                            }
                            arrayList = ic0.y0(arrayList7);
                        } else {
                            arrayList = new ArrayList();
                        }
                        if (arrayList.isEmpty()) {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        } else {
                            size4 = arrayList.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size4) {
                                    obj16 = arrayList.get(i4);
                                    i4++;
                                    if (((Season) obj16).getNumber() == iIntValue) {
                                    }
                                } else {
                                    if (c24.w(H, "- Saison", false)) {
                                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                    } else {
                                        Concat = H;
                                    }
                                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                }
                            }
                        }
                        if (arrayList.size() > 1) {
                            nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                }
                            });
                        }
                        String strL111 = c24.l0(H, "- Saison");
                        c11VarB2 = bx0Var6.b0("div.fdesc > p");
                        if (c11VarB2 != null) {
                            str16 = "";
                        } else {
                            str16 = "";
                        }
                        c11VarB3 = bx0Var6.b0("span.release");
                        if (c11VarB3 != null) {
                            string = th;
                        } else {
                            string = th;
                        }
                        String strL112 = bx0Var6.a0("span.runtime").l();
                        xv1.e(strL112, "text(...)");
                        String strF8 = c24.f0(strL112, " ", strL112);
                        numK2 = j24.k(c24.i0(strF8, "h", strF8));
                        if (numK2 != null) {
                            iIntValue2 = numK2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        numK3 = j24.k(c24.p0(c24.f0(strF8, "h", strF8)).toString());
                        if (numK3 != null) {
                            iIntValue3 = numK3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        num = new Integer((iIntValue2 * 60) + iIntValue3);
                        if (num.intValue() != 0) {
                            r19 = num;
                        } else {
                            r19 = th;
                        }
                        c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                        if (c11VarB4 != null) {
                            D0 = c11VarB4.d0();
                        } else {
                            D0 = th;
                        }
                        String strL113 = bx0Var6.a0("span.genres").l();
                        xv1.e(strL113, "text(...)");
                        List listA7 = c24.a0(strL113, new String[]{","}, 0, 6);
                        arrayList2 = new ArrayList(kc0.B(listA7, 10));
                        it = listA7.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(c24.p0((String) it.next()).toString());
                        }
                        arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            obj15 = arrayList2.get(i);
                            i++;
                            if (((String) obj15).length() > 0) {
                                arrayList3.add(obj15);
                            }
                        }
                        arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        size2 = arrayList3.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj28 = arrayList3.get(i2);
                            i2++;
                            String str1112 = (String) obj28;
                            arrayList4.add(new Genre(str1112, str1112, null, 4, null));
                        }
                        f11VarA0 = bx0Var6.a0("ul#s-list li");
                        xv1.e(f11VarA0, "select(...)");
                        size3 = f11VarA0.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                obj14 = f11VarA0.get(i3);
                                i3++;
                                c11VarB5 = ((c11) obj14).b0("span");
                                if (c11VarB5 != null) {
                                }
                            } else {
                                obj14 = th;
                            }
                        }
                        c11Var = (c11) obj14;
                        if (c11Var != null) {
                            arrayList5 = j21.R;
                        } else {
                            arrayList5 = j21.R;
                        }
                        arrayList6 = new ArrayList(kc0.B(list5, 10));
                        while (r1.hasNext()) {
                            arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                        }
                        return new TvShow(str11, strL111, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                    }
                    filmData2 = filmData;
                    obj10 = obj8;
                    obj11 = obj5;
                    str7 = str4;
                    bx0Var5 = bx0Var4;
                    list4 = list3;
                    bx0 bx0Var16 = bx0Var5;
                    obj12 = obj10;
                    r4 = obj11;
                    bx0Var6 = bx0Var16;
                    list5 = list4;
                    list6 = null;
                    if (filmData2 != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                    if (filmData2 != null) {
                        affiche = null;
                    } else {
                        affiche = null;
                    }
                    if (filmData2 != null) {
                        th = null;
                        affiche2 = null;
                    } else {
                        th = null;
                        affiche2 = null;
                    }
                    c11VarB0 = bx0Var6.b0("div.fr-votes");
                    if (c11VarB0 != null) {
                        c02512.L$0 = str7;
                        c02512.L$1 = bx0Var6;
                        c02512.L$2 = list5;
                        c02512.L$3 = obj12;
                        c02512.L$4 = list6;
                        c02512.L$5 = strConcat;
                        c02512.L$6 = affiche;
                        c02512.L$7 = affiche2;
                        c02512.label = 6;
                        rating = r4.getRating(c11VarB0, c02512);
                        if (rating != tk0Var) {
                            str12 = affiche2;
                            str13 = str7;
                            str14 = affiche;
                            list7 = list5;
                            obj18 = rating;
                            str15 = strConcat;
                            obj17 = obj12;
                            r22 = (Double) obj18;
                            str8 = str12;
                            str10 = str14;
                            str9 = str15;
                            str11 = str13;
                            list5 = list7;
                            obj13 = obj17;
                        }
                    } else {
                        r22 = th;
                        str8 = affiche2;
                        str9 = strConcat;
                        str10 = affiche;
                        str11 = str7;
                        obj13 = obj12;
                    }
                    r26 = obj13;
                    c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                    if (c11VarB1 != null) {
                        H = c11VarB1.h("content");
                    } else {
                        H = th;
                    }
                    if (H == 0) {
                        H = "";
                    }
                    numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (list6 != null) {
                        arrayList7 = new ArrayList(kc0.B(list6, 10));
                        i5 = 0;
                        while (r5.hasNext()) {
                            i6 = i5 + 1;
                            if (i5 >= 0) {
                                jc0.A();
                                throw th;
                            }
                            SeasonData seasonData9 = (SeasonData) obj19;
                            id = seasonData9.getId();
                            if (id == null) {
                                id = String.valueOf(i5);
                            }
                            String str1113 = id;
                            title = seasonData9.getTitle();
                            if (title != null) {
                                iIntValue4 = i6;
                            } else {
                                iIntValue4 = i6;
                            }
                            title2 = seasonData9.getTitle();
                            if (title2 == null) {
                                title2 = cd2.l(i6, "Saison ");
                            }
                            arrayList7.add(new Season(str1113, iIntValue4, title2, seasonData9.getAffiche(), null, null, 48, null));
                            i5 = i6;
                        }
                        arrayList = ic0.y0(arrayList7);
                    } else {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        if (c24.w(H, "- Saison", false)) {
                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                        } else {
                            Concat = H;
                        }
                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                    } else {
                        size4 = arrayList.size();
                        i4 = 0;
                        while (true) {
                            if (i4 < size4) {
                                obj16 = arrayList.get(i4);
                                i4++;
                                if (((Season) obj16).getNumber() == iIntValue) {
                                }
                            } else {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            }
                        }
                    }
                    if (arrayList.size() > 1) {
                        nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                            }
                        });
                    }
                    String strL114 = c24.l0(H, "- Saison");
                    c11VarB2 = bx0Var6.b0("div.fdesc > p");
                    if (c11VarB2 != null) {
                        str16 = "";
                    } else {
                        str16 = "";
                    }
                    c11VarB3 = bx0Var6.b0("span.release");
                    if (c11VarB3 != null) {
                        string = th;
                    } else {
                        string = th;
                    }
                    String strL115 = bx0Var6.a0("span.runtime").l();
                    xv1.e(strL115, "text(...)");
                    String strF9 = c24.f0(strL115, " ", strL115);
                    numK2 = j24.k(c24.i0(strF9, "h", strF9));
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    numK3 = j24.k(c24.p0(c24.f0(strF9, "h", strF9)).toString());
                    if (numK3 != null) {
                        iIntValue3 = numK3.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    num = new Integer((iIntValue2 * 60) + iIntValue3);
                    if (num.intValue() != 0) {
                        r19 = num;
                    } else {
                        r19 = th;
                    }
                    c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                    if (c11VarB4 != null) {
                        D0 = c11VarB4.d0();
                    } else {
                        D0 = th;
                    }
                    String strL116 = bx0Var6.a0("span.genres").l();
                    xv1.e(strL116, "text(...)");
                    List listA8 = c24.a0(strL116, new String[]{","}, 0, 6);
                    arrayList2 = new ArrayList(kc0.B(listA8, 10));
                    it = listA8.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(c24.p0((String) it.next()).toString());
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj15 = arrayList2.get(i);
                        i++;
                        if (((String) obj15).length() > 0) {
                            arrayList3.add(obj15);
                        }
                    }
                    arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    size2 = arrayList3.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj29 = arrayList3.get(i2);
                        i2++;
                        String str1114 = (String) obj29;
                        arrayList4.add(new Genre(str1114, str1114, null, 4, null));
                    }
                    f11VarA0 = bx0Var6.a0("ul#s-list li");
                    xv1.e(f11VarA0, "select(...)");
                    size3 = f11VarA0.size();
                    i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            obj14 = f11VarA0.get(i3);
                            i3++;
                            c11VarB5 = ((c11) obj14).b0("span");
                            if (c11VarB5 != null) {
                            }
                        } else {
                            obj14 = th;
                        }
                    }
                    c11Var = (c11) obj14;
                    if (c11Var != null) {
                        arrayList5 = j21.R;
                    } else {
                        arrayList5 = j21.R;
                    }
                    arrayList6 = new ArrayList(kc0.B(list5, 10));
                    while (r1.hasNext()) {
                        arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                    }
                    return new TvShow(str11, strL114, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                }
                return tk0Var;
            case 3:
                bx0 bx0Var17 = (bx0) c02512.L$2;
                String str21 = (String) c02512.L$1;
                FrenchStreamProvider frenchStreamProvider5 = (FrenchStreamProvider) c02512.L$0;
                o56.d(obj18);
                bx0Var2 = bx0Var17;
                str3 = str21;
                obj = frenchStreamProvider5;
                list = (List) obj18;
                strF0 = c24.f0(str3, "newsid=", str3);
                service3 = service;
                if (service3 != null) {
                    xv1.q("service");
                    throw null;
                }
                c02512.L$0 = obj;
                c02512.L$1 = str3;
                c02512.L$2 = bx0Var2;
                c02512.L$3 = list;
                c02512.L$4 = strF0;
                c02512.label = 4;
                obj2 = obj;
                str4 = str3;
                filmData$default = Service.DefaultImpls.getFilmData$default(service3, strF0, null, null, c02512, 6, null);
                if (filmData$default != tk0Var) {
                    list2 = list;
                    obj18 = filmData$default;
                    obj3 = strF0;
                    bx0Var3 = bx0Var2;
                    obj4 = obj2;
                    str5 = str4;
                    filmData = (FilmData) obj18;
                    obj7 = obj3;
                    obj6 = obj4;
                    obj5 = obj2;
                    obj8 = obj7;
                    list3 = list2;
                    bx0Var4 = bx0Var3;
                    str6 = str5;
                    obj9 = obj6;
                    service4 = service;
                    if (service4 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    if (filmData != null) {
                        meta = filmData.getMeta();
                        if (meta != null) {
                            tagz = "";
                        } else {
                            tagz = "";
                        }
                    } else {
                        tagz = "";
                    }
                    c02512.L$0 = obj9;
                    c02512.L$1 = str6;
                    c02512.L$2 = bx0Var4;
                    c02512.L$3 = list3;
                    c02512.L$4 = obj8;
                    c02512.L$5 = filmData;
                    c02512.label = 5;
                    seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                    if (seasonsData$default != tk0Var) {
                        filmData2 = filmData;
                        obj18 = seasonsData$default;
                        obj10 = obj8;
                        obj11 = obj9;
                        str7 = str6;
                        bx0Var5 = bx0Var4;
                        list4 = list3;
                        List list15 = list4;
                        list6 = (List) obj18;
                        list5 = list15;
                        bx0 bx0Var18 = bx0Var5;
                        obj12 = obj10;
                        r4 = obj11;
                        bx0Var6 = bx0Var18;
                        if (filmData2 != null) {
                            strConcat = null;
                        } else {
                            strConcat = null;
                        }
                        if (filmData2 != null) {
                            affiche = null;
                        } else {
                            affiche = null;
                        }
                        if (filmData2 != null) {
                            th = null;
                            affiche2 = null;
                        } else {
                            th = null;
                            affiche2 = null;
                        }
                        c11VarB0 = bx0Var6.b0("div.fr-votes");
                        if (c11VarB0 != null) {
                            c02512.L$0 = str7;
                            c02512.L$1 = bx0Var6;
                            c02512.L$2 = list5;
                            c02512.L$3 = obj12;
                            c02512.L$4 = list6;
                            c02512.L$5 = strConcat;
                            c02512.L$6 = affiche;
                            c02512.L$7 = affiche2;
                            c02512.label = 6;
                            rating = r4.getRating(c11VarB0, c02512);
                            if (rating != tk0Var) {
                                str12 = affiche2;
                                str13 = str7;
                                str14 = affiche;
                                list7 = list5;
                                obj18 = rating;
                                str15 = strConcat;
                                obj17 = obj12;
                                r22 = (Double) obj18;
                                str8 = str12;
                                str10 = str14;
                                str9 = str15;
                                str11 = str13;
                                list5 = list7;
                                obj13 = obj17;
                            }
                        } else {
                            r22 = th;
                            str8 = affiche2;
                            str9 = strConcat;
                            str10 = affiche;
                            str11 = str7;
                            obj13 = obj12;
                        }
                        r26 = obj13;
                        c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                        if (c11VarB1 != null) {
                            H = c11VarB1.h("content");
                        } else {
                            H = th;
                        }
                        if (H == 0) {
                            H = "";
                        }
                        numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (list6 != null) {
                            arrayList7 = new ArrayList(kc0.B(list6, 10));
                            i5 = 0;
                            while (r5.hasNext()) {
                                i6 = i5 + 1;
                                if (i5 >= 0) {
                                    jc0.A();
                                    throw th;
                                }
                                SeasonData seasonData10 = (SeasonData) obj19;
                                id = seasonData10.getId();
                                if (id == null) {
                                    id = String.valueOf(i5);
                                }
                                String str1115 = id;
                                title = seasonData10.getTitle();
                                if (title != null) {
                                    iIntValue4 = i6;
                                } else {
                                    iIntValue4 = i6;
                                }
                                title2 = seasonData10.getTitle();
                                if (title2 == null) {
                                    title2 = cd2.l(i6, "Saison ");
                                }
                                arrayList7.add(new Season(str1115, iIntValue4, title2, seasonData10.getAffiche(), null, null, 48, null));
                                i5 = i6;
                            }
                            arrayList = ic0.y0(arrayList7);
                        } else {
                            arrayList = new ArrayList();
                        }
                        if (arrayList.isEmpty()) {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        } else {
                            size4 = arrayList.size();
                            i4 = 0;
                            while (true) {
                                if (i4 < size4) {
                                    obj16 = arrayList.get(i4);
                                    i4++;
                                    if (((Season) obj16).getNumber() == iIntValue) {
                                    }
                                } else {
                                    if (c24.w(H, "- Saison", false)) {
                                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                    } else {
                                        Concat = H;
                                    }
                                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                                }
                            }
                        }
                        if (arrayList.size() > 1) {
                            nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                                }
                            });
                        }
                        String strL117 = c24.l0(H, "- Saison");
                        c11VarB2 = bx0Var6.b0("div.fdesc > p");
                        if (c11VarB2 != null) {
                            str16 = "";
                        } else {
                            str16 = "";
                        }
                        c11VarB3 = bx0Var6.b0("span.release");
                        if (c11VarB3 != null) {
                            string = th;
                        } else {
                            string = th;
                        }
                        String strL118 = bx0Var6.a0("span.runtime").l();
                        xv1.e(strL118, "text(...)");
                        String strF10 = c24.f0(strL118, " ", strL118);
                        numK2 = j24.k(c24.i0(strF10, "h", strF10));
                        if (numK2 != null) {
                            iIntValue2 = numK2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        numK3 = j24.k(c24.p0(c24.f0(strF10, "h", strF10)).toString());
                        if (numK3 != null) {
                            iIntValue3 = numK3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        num = new Integer((iIntValue2 * 60) + iIntValue3);
                        if (num.intValue() != 0) {
                            r19 = num;
                        } else {
                            r19 = th;
                        }
                        c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                        if (c11VarB4 != null) {
                            D0 = c11VarB4.d0();
                        } else {
                            D0 = th;
                        }
                        String strL119 = bx0Var6.a0("span.genres").l();
                        xv1.e(strL119, "text(...)");
                        List listA9 = c24.a0(strL119, new String[]{","}, 0, 6);
                        arrayList2 = new ArrayList(kc0.B(listA9, 10));
                        it = listA9.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(c24.p0((String) it.next()).toString());
                        }
                        arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            obj15 = arrayList2.get(i);
                            i++;
                            if (((String) obj15).length() > 0) {
                                arrayList3.add(obj15);
                            }
                        }
                        arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        size2 = arrayList3.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj210 = arrayList3.get(i2);
                            i2++;
                            String str1116 = (String) obj210;
                            arrayList4.add(new Genre(str1116, str1116, null, 4, null));
                        }
                        f11VarA0 = bx0Var6.a0("ul#s-list li");
                        xv1.e(f11VarA0, "select(...)");
                        size3 = f11VarA0.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                obj14 = f11VarA0.get(i3);
                                i3++;
                                c11VarB5 = ((c11) obj14).b0("span");
                                if (c11VarB5 != null) {
                                }
                            } else {
                                obj14 = th;
                            }
                        }
                        c11Var = (c11) obj14;
                        if (c11Var != null) {
                            arrayList5 = j21.R;
                        } else {
                            arrayList5 = j21.R;
                        }
                        arrayList6 = new ArrayList(kc0.B(list5, 10));
                        while (r1.hasNext()) {
                            arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                        }
                        return new TvShow(str11, strL117, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                    }
                }
                return tk0Var;
                obj3 = obj;
                bx0Var3 = bx0Var2;
                obj4 = obj2;
                str5 = str4;
                list2 = list;
                filmData = null;
                obj7 = obj3;
                obj6 = obj4;
                obj5 = obj2;
                obj8 = obj7;
                list3 = list2;
                bx0Var4 = bx0Var3;
                str6 = str5;
                obj9 = obj6;
                service4 = service;
                if (service4 == null) {
                    xv1.q("service");
                    throw null;
                }
                if (filmData != null) {
                    meta = filmData.getMeta();
                    if (meta != null) {
                        tagz = "";
                    } else {
                        tagz = "";
                    }
                } else {
                    tagz = "";
                }
                c02512.L$0 = obj9;
                c02512.L$1 = str6;
                c02512.L$2 = bx0Var4;
                c02512.L$3 = list3;
                c02512.L$4 = obj8;
                c02512.L$5 = filmData;
                c02512.label = 5;
                seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                if (seasonsData$default != tk0Var) {
                    filmData2 = filmData;
                    obj18 = seasonsData$default;
                    obj10 = obj8;
                    obj11 = obj9;
                    str7 = str6;
                    bx0Var5 = bx0Var4;
                    list4 = list3;
                    List list16 = list4;
                    list6 = (List) obj18;
                    list5 = list16;
                    bx0 bx0Var19 = bx0Var5;
                    obj12 = obj10;
                    r4 = obj11;
                    bx0Var6 = bx0Var19;
                    if (filmData2 != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                    if (filmData2 != null) {
                        affiche = null;
                    } else {
                        affiche = null;
                    }
                    if (filmData2 != null) {
                        th = null;
                        affiche2 = null;
                    } else {
                        th = null;
                        affiche2 = null;
                    }
                    c11VarB0 = bx0Var6.b0("div.fr-votes");
                    if (c11VarB0 != null) {
                        c02512.L$0 = str7;
                        c02512.L$1 = bx0Var6;
                        c02512.L$2 = list5;
                        c02512.L$3 = obj12;
                        c02512.L$4 = list6;
                        c02512.L$5 = strConcat;
                        c02512.L$6 = affiche;
                        c02512.L$7 = affiche2;
                        c02512.label = 6;
                        rating = r4.getRating(c11VarB0, c02512);
                        if (rating != tk0Var) {
                            str12 = affiche2;
                            str13 = str7;
                            str14 = affiche;
                            list7 = list5;
                            obj18 = rating;
                            str15 = strConcat;
                            obj17 = obj12;
                            r22 = (Double) obj18;
                            str8 = str12;
                            str10 = str14;
                            str9 = str15;
                            str11 = str13;
                            list5 = list7;
                            obj13 = obj17;
                        }
                    } else {
                        r22 = th;
                        str8 = affiche2;
                        str9 = strConcat;
                        str10 = affiche;
                        str11 = str7;
                        obj13 = obj12;
                    }
                    r26 = obj13;
                    c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                    if (c11VarB1 != null) {
                        H = c11VarB1.h("content");
                    } else {
                        H = th;
                    }
                    if (H == 0) {
                        H = "";
                    }
                    numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (list6 != null) {
                        arrayList7 = new ArrayList(kc0.B(list6, 10));
                        i5 = 0;
                        while (r5.hasNext()) {
                            i6 = i5 + 1;
                            if (i5 >= 0) {
                                jc0.A();
                                throw th;
                            }
                            SeasonData seasonData11 = (SeasonData) obj19;
                            id = seasonData11.getId();
                            if (id == null) {
                                id = String.valueOf(i5);
                            }
                            String str1117 = id;
                            title = seasonData11.getTitle();
                            if (title != null) {
                                iIntValue4 = i6;
                            } else {
                                iIntValue4 = i6;
                            }
                            title2 = seasonData11.getTitle();
                            if (title2 == null) {
                                title2 = cd2.l(i6, "Saison ");
                            }
                            arrayList7.add(new Season(str1117, iIntValue4, title2, seasonData11.getAffiche(), null, null, 48, null));
                            i5 = i6;
                        }
                        arrayList = ic0.y0(arrayList7);
                    } else {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        if (c24.w(H, "- Saison", false)) {
                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                        } else {
                            Concat = H;
                        }
                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                    } else {
                        size4 = arrayList.size();
                        i4 = 0;
                        while (true) {
                            if (i4 < size4) {
                                obj16 = arrayList.get(i4);
                                i4++;
                                if (((Season) obj16).getNumber() == iIntValue) {
                                }
                            } else {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            }
                        }
                    }
                    if (arrayList.size() > 1) {
                        nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                            }
                        });
                    }
                    String strL1110 = c24.l0(H, "- Saison");
                    c11VarB2 = bx0Var6.b0("div.fdesc > p");
                    if (c11VarB2 != null) {
                        str16 = "";
                    } else {
                        str16 = "";
                    }
                    c11VarB3 = bx0Var6.b0("span.release");
                    if (c11VarB3 != null) {
                        string = th;
                    } else {
                        string = th;
                    }
                    String strL1111 = bx0Var6.a0("span.runtime").l();
                    xv1.e(strL1111, "text(...)");
                    String strF11 = c24.f0(strL1111, " ", strL1111);
                    numK2 = j24.k(c24.i0(strF11, "h", strF11));
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    numK3 = j24.k(c24.p0(c24.f0(strF11, "h", strF11)).toString());
                    if (numK3 != null) {
                        iIntValue3 = numK3.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    num = new Integer((iIntValue2 * 60) + iIntValue3);
                    if (num.intValue() != 0) {
                        r19 = num;
                    } else {
                        r19 = th;
                    }
                    c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                    if (c11VarB4 != null) {
                        D0 = c11VarB4.d0();
                    } else {
                        D0 = th;
                    }
                    String strL1112 = bx0Var6.a0("span.genres").l();
                    xv1.e(strL1112, "text(...)");
                    List listA10 = c24.a0(strL1112, new String[]{","}, 0, 6);
                    arrayList2 = new ArrayList(kc0.B(listA10, 10));
                    it = listA10.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(c24.p0((String) it.next()).toString());
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj15 = arrayList2.get(i);
                        i++;
                        if (((String) obj15).length() > 0) {
                            arrayList3.add(obj15);
                        }
                    }
                    arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    size2 = arrayList3.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj211 = arrayList3.get(i2);
                        i2++;
                        String str1118 = (String) obj211;
                        arrayList4.add(new Genre(str1118, str1118, null, 4, null));
                    }
                    f11VarA0 = bx0Var6.a0("ul#s-list li");
                    xv1.e(f11VarA0, "select(...)");
                    size3 = f11VarA0.size();
                    i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            obj14 = f11VarA0.get(i3);
                            i3++;
                            c11VarB5 = ((c11) obj14).b0("span");
                            if (c11VarB5 != null) {
                            }
                        } else {
                            obj14 = th;
                        }
                    }
                    c11Var = (c11) obj14;
                    if (c11Var != null) {
                        arrayList5 = j21.R;
                    } else {
                        arrayList5 = j21.R;
                    }
                    arrayList6 = new ArrayList(kc0.B(list5, 10));
                    while (r1.hasNext()) {
                        arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                    }
                    return new TvShow(str11, strL1110, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                }
                return tk0Var;
                filmData2 = filmData;
                obj10 = obj8;
                obj11 = obj5;
                str7 = str4;
                bx0Var5 = bx0Var4;
                list4 = list3;
                bx0 bx0Var110 = bx0Var5;
                obj12 = obj10;
                r4 = obj11;
                bx0Var6 = bx0Var110;
                list5 = list4;
                list6 = null;
                if (filmData2 != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (filmData2 != null) {
                    affiche = null;
                } else {
                    affiche = null;
                }
                if (filmData2 != null) {
                    th = null;
                    affiche2 = null;
                } else {
                    th = null;
                    affiche2 = null;
                }
                c11VarB0 = bx0Var6.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02512.L$0 = str7;
                    c02512.L$1 = bx0Var6;
                    c02512.L$2 = list5;
                    c02512.L$3 = obj12;
                    c02512.L$4 = list6;
                    c02512.L$5 = strConcat;
                    c02512.L$6 = affiche;
                    c02512.L$7 = affiche2;
                    c02512.label = 6;
                    rating = r4.getRating(c11VarB0, c02512);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        str14 = affiche;
                        list7 = list5;
                        obj18 = rating;
                        str15 = strConcat;
                        obj17 = obj12;
                        r22 = (Double) obj18;
                        str8 = str12;
                        str10 = str14;
                        str9 = str15;
                        str11 = str13;
                        list5 = list7;
                        obj13 = obj17;
                    }
                    return tk0Var;
                }
                r22 = th;
                str8 = affiche2;
                str9 = strConcat;
                str10 = affiche;
                str11 = str7;
                obj13 = obj12;
                r26 = obj13;
                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    H = c11VarB1.h("content");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = "";
                }
                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                if (list6 != null) {
                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                    i5 = 0;
                    while (r5.hasNext()) {
                        i6 = i5 + 1;
                        if (i5 >= 0) {
                            jc0.A();
                            throw th;
                        }
                        SeasonData seasonData12 = (SeasonData) obj19;
                        id = seasonData12.getId();
                        if (id == null) {
                            id = String.valueOf(i5);
                        }
                        String str1119 = id;
                        title = seasonData12.getTitle();
                        if (title != null) {
                            iIntValue4 = i6;
                        } else {
                            iIntValue4 = i6;
                        }
                        title2 = seasonData12.getTitle();
                        if (title2 == null) {
                            title2 = cd2.l(i6, "Saison ");
                        }
                        arrayList7.add(new Season(str1119, iIntValue4, title2, seasonData12.getAffiche(), null, null, 48, null));
                        i5 = i6;
                    }
                    arrayList = ic0.y0(arrayList7);
                } else {
                    arrayList = new ArrayList();
                }
                if (arrayList.isEmpty()) {
                    if (c24.w(H, "- Saison", false)) {
                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                    } else {
                        Concat = H;
                    }
                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                } else {
                    size4 = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            obj16 = arrayList.get(i4);
                            i4++;
                            if (((Season) obj16).getNumber() == iIntValue) {
                            }
                        } else {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                        }
                    });
                }
                String strL1113 = c24.l0(H, "- Saison");
                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                if (c11VarB2 != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                c11VarB3 = bx0Var6.b0("span.release");
                if (c11VarB3 != null) {
                    string = th;
                } else {
                    string = th;
                }
                String strL1114 = bx0Var6.a0("span.runtime").l();
                xv1.e(strL1114, "text(...)");
                String strF12 = c24.f0(strL1114, " ", strL1114);
                numK2 = j24.k(c24.i0(strF12, "h", strF12));
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numK3 = j24.k(c24.p0(c24.f0(strF12, "h", strF12)).toString());
                if (numK3 != null) {
                    iIntValue3 = numK3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                num = new Integer((iIntValue2 * 60) + iIntValue3);
                if (num.intValue() != 0) {
                    r19 = num;
                } else {
                    r19 = th;
                }
                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    D0 = c11VarB4.d0();
                } else {
                    D0 = th;
                }
                String strL1115 = bx0Var6.a0("span.genres").l();
                xv1.e(strL1115, "text(...)");
                List listA11 = c24.a0(strL1115, new String[]{","}, 0, 6);
                arrayList2 = new ArrayList(kc0.B(listA11, 10));
                it = listA11.iterator();
                while (it.hasNext()) {
                    arrayList2.add(c24.p0((String) it.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj15 = arrayList2.get(i);
                    i++;
                    if (((String) obj15).length() > 0) {
                        arrayList3.add(obj15);
                    }
                }
                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                size2 = arrayList3.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj212 = arrayList3.get(i2);
                    i2++;
                    String str11110 = (String) obj212;
                    arrayList4.add(new Genre(str11110, str11110, null, 4, null));
                }
                f11VarA0 = bx0Var6.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size3 = f11VarA0.size();
                i3 = 0;
                while (true) {
                    if (i3 < size3) {
                        obj14 = f11VarA0.get(i3);
                        i3++;
                        c11VarB5 = ((c11) obj14).b0("span");
                        if (c11VarB5 != null) {
                        }
                    } else {
                        obj14 = th;
                    }
                }
                c11Var = (c11) obj14;
                if (c11Var != null) {
                    arrayList5 = j21.R;
                } else {
                    arrayList5 = j21.R;
                }
                arrayList6 = new ArrayList(kc0.B(list5, 10));
                while (r1.hasNext()) {
                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                }
                return new TvShow(str11, strL1113, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
            case 4:
                obj3 = (String) c02512.L$4;
                list2 = (List) c02512.L$3;
                bx0Var3 = (bx0) c02512.L$2;
                str5 = (String) c02512.L$1;
                obj4 = (FrenchStreamProvider) c02512.L$0;
                try {
                    o56.d(obj18);
                    obj3 = obj3;
                    obj4 = obj4;
                    filmData = (FilmData) obj18;
                    obj7 = obj3;
                    obj6 = obj4;
                    obj5 = obj2;
                    while (true) {
                        if (i3 < size3) {
                            obj14 = f11VarA0.get(i3);
                            i3++;
                            c11VarB5 = ((c11) obj14).b0("span");
                            if (c11VarB5 != null) {
                            }
                        } else {
                            obj14 = th;
                        }
                    }
                } catch (Exception unused6) {
                    filmData = null;
                    obj7 = obj3;
                    obj6 = obj4;
                    obj5 = obj2;
                }
                obj8 = obj7;
                list3 = list2;
                bx0Var4 = bx0Var3;
                str6 = str5;
                obj9 = obj6;
                service4 = service;
                if (service4 == null) {
                    xv1.q("service");
                    throw null;
                }
                if (filmData != null) {
                    meta = filmData.getMeta();
                    if (meta != null) {
                        tagz = "";
                    } else {
                        tagz = "";
                    }
                } else {
                    tagz = "";
                }
                c02512.L$0 = obj9;
                c02512.L$1 = str6;
                c02512.L$2 = bx0Var4;
                c02512.L$3 = list3;
                c02512.L$4 = obj8;
                c02512.L$5 = filmData;
                c02512.label = 5;
                seasonsData$default = Service.DefaultImpls.getSeasonsData$default(service4, tagz, null, null, c02512, 6, null);
                if (seasonsData$default != tk0Var) {
                    filmData2 = filmData;
                    obj18 = seasonsData$default;
                    obj10 = obj8;
                    obj11 = obj9;
                    str7 = str6;
                    bx0Var5 = bx0Var4;
                    list4 = list3;
                    List list17 = list4;
                    list6 = (List) obj18;
                    list5 = list17;
                    bx0 bx0Var111 = bx0Var5;
                    obj12 = obj10;
                    r4 = obj11;
                    bx0Var6 = bx0Var111;
                    if (filmData2 != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                    if (filmData2 != null) {
                        affiche = null;
                    } else {
                        affiche = null;
                    }
                    if (filmData2 != null) {
                        th = null;
                        affiche2 = null;
                    } else {
                        th = null;
                        affiche2 = null;
                    }
                    c11VarB0 = bx0Var6.b0("div.fr-votes");
                    if (c11VarB0 != null) {
                        c02512.L$0 = str7;
                        c02512.L$1 = bx0Var6;
                        c02512.L$2 = list5;
                        c02512.L$3 = obj12;
                        c02512.L$4 = list6;
                        c02512.L$5 = strConcat;
                        c02512.L$6 = affiche;
                        c02512.L$7 = affiche2;
                        c02512.label = 6;
                        rating = r4.getRating(c11VarB0, c02512);
                        if (rating != tk0Var) {
                            str12 = affiche2;
                            str13 = str7;
                            str14 = affiche;
                            list7 = list5;
                            obj18 = rating;
                            str15 = strConcat;
                            obj17 = obj12;
                            r22 = (Double) obj18;
                            str8 = str12;
                            str10 = str14;
                            str9 = str15;
                            str11 = str13;
                            list5 = list7;
                            obj13 = obj17;
                        }
                    } else {
                        r22 = th;
                        str8 = affiche2;
                        str9 = strConcat;
                        str10 = affiche;
                        str11 = str7;
                        obj13 = obj12;
                    }
                    r26 = obj13;
                    c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                    if (c11VarB1 != null) {
                        H = c11VarB1.h("content");
                    } else {
                        H = th;
                    }
                    if (H == 0) {
                        H = "";
                    }
                    numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (list6 != null) {
                        arrayList7 = new ArrayList(kc0.B(list6, 10));
                        i5 = 0;
                        while (r5.hasNext()) {
                            i6 = i5 + 1;
                            if (i5 >= 0) {
                                jc0.A();
                                throw th;
                            }
                            SeasonData seasonData13 = (SeasonData) obj19;
                            id = seasonData13.getId();
                            if (id == null) {
                                id = String.valueOf(i5);
                            }
                            String str11111 = id;
                            title = seasonData13.getTitle();
                            if (title != null) {
                                iIntValue4 = i6;
                            } else {
                                iIntValue4 = i6;
                            }
                            title2 = seasonData13.getTitle();
                            if (title2 == null) {
                                title2 = cd2.l(i6, "Saison ");
                            }
                            arrayList7.add(new Season(str11111, iIntValue4, title2, seasonData13.getAffiche(), null, null, 48, null));
                            i5 = i6;
                        }
                        arrayList = ic0.y0(arrayList7);
                    } else {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        if (c24.w(H, "- Saison", false)) {
                            Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                        } else {
                            Concat = H;
                        }
                        arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                    } else {
                        size4 = arrayList.size();
                        i4 = 0;
                        while (true) {
                            if (i4 < size4) {
                                obj16 = arrayList.get(i4);
                                i4++;
                                if (((Season) obj16).getNumber() == iIntValue) {
                                }
                            } else {
                                if (c24.w(H, "- Saison", false)) {
                                    Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                                } else {
                                    Concat = H;
                                }
                                arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                            }
                        }
                    }
                    if (arrayList.size() > 1) {
                        nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                            }
                        });
                    }
                    String strL1116 = c24.l0(H, "- Saison");
                    c11VarB2 = bx0Var6.b0("div.fdesc > p");
                    if (c11VarB2 != null) {
                        str16 = "";
                    } else {
                        str16 = "";
                    }
                    c11VarB3 = bx0Var6.b0("span.release");
                    if (c11VarB3 != null) {
                        string = th;
                    } else {
                        string = th;
                    }
                    String strL1117 = bx0Var6.a0("span.runtime").l();
                    xv1.e(strL1117, "text(...)");
                    String strF13 = c24.f0(strL1117, " ", strL1117);
                    numK2 = j24.k(c24.i0(strF13, "h", strF13));
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    numK3 = j24.k(c24.p0(c24.f0(strF13, "h", strF13)).toString());
                    if (numK3 != null) {
                        iIntValue3 = numK3.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    num = new Integer((iIntValue2 * 60) + iIntValue3);
                    if (num.intValue() != 0) {
                        r19 = num;
                    } else {
                        r19 = th;
                    }
                    c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                    if (c11VarB4 != null) {
                        D0 = c11VarB4.d0();
                    } else {
                        D0 = th;
                    }
                    String strL1118 = bx0Var6.a0("span.genres").l();
                    xv1.e(strL1118, "text(...)");
                    List listA12 = c24.a0(strL1118, new String[]{","}, 0, 6);
                    arrayList2 = new ArrayList(kc0.B(listA12, 10));
                    it = listA12.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(c24.p0((String) it.next()).toString());
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj15 = arrayList2.get(i);
                        i++;
                        if (((String) obj15).length() > 0) {
                            arrayList3.add(obj15);
                        }
                    }
                    arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    size2 = arrayList3.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj213 = arrayList3.get(i2);
                        i2++;
                        String str11112 = (String) obj213;
                        arrayList4.add(new Genre(str11112, str11112, null, 4, null));
                    }
                    f11VarA0 = bx0Var6.a0("ul#s-list li");
                    xv1.e(f11VarA0, "select(...)");
                    size3 = f11VarA0.size();
                    i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            obj14 = f11VarA0.get(i3);
                            i3++;
                            c11VarB5 = ((c11) obj14).b0("span");
                            if (c11VarB5 != null) {
                            }
                        } else {
                            obj14 = th;
                        }
                    }
                    c11Var = (c11) obj14;
                    if (c11Var != null) {
                        arrayList5 = j21.R;
                    } else {
                        arrayList5 = j21.R;
                    }
                    arrayList6 = new ArrayList(kc0.B(list5, 10));
                    while (r1.hasNext()) {
                        arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                    }
                    return new TvShow(str11, strL1116, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
                }
                return tk0Var;
                filmData2 = filmData;
                obj10 = obj8;
                obj11 = obj5;
                str7 = str4;
                bx0Var5 = bx0Var4;
                list4 = list3;
                bx0 bx0Var112 = bx0Var5;
                obj12 = obj10;
                r4 = obj11;
                bx0Var6 = bx0Var112;
                list5 = list4;
                list6 = null;
                if (filmData2 != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (filmData2 != null) {
                    affiche = null;
                } else {
                    affiche = null;
                }
                if (filmData2 != null) {
                    th = null;
                    affiche2 = null;
                } else {
                    th = null;
                    affiche2 = null;
                }
                c11VarB0 = bx0Var6.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02512.L$0 = str7;
                    c02512.L$1 = bx0Var6;
                    c02512.L$2 = list5;
                    c02512.L$3 = obj12;
                    c02512.L$4 = list6;
                    c02512.L$5 = strConcat;
                    c02512.L$6 = affiche;
                    c02512.L$7 = affiche2;
                    c02512.label = 6;
                    rating = r4.getRating(c11VarB0, c02512);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        str14 = affiche;
                        list7 = list5;
                        obj18 = rating;
                        str15 = strConcat;
                        obj17 = obj12;
                        r22 = (Double) obj18;
                        str8 = str12;
                        str10 = str14;
                        str9 = str15;
                        str11 = str13;
                        list5 = list7;
                        obj13 = obj17;
                    }
                    return tk0Var;
                }
                r22 = th;
                str8 = affiche2;
                str9 = strConcat;
                str10 = affiche;
                str11 = str7;
                obj13 = obj12;
                r26 = obj13;
                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    H = c11VarB1.h("content");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = "";
                }
                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                if (list6 != null) {
                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                    i5 = 0;
                    while (r5.hasNext()) {
                        i6 = i5 + 1;
                        if (i5 >= 0) {
                            jc0.A();
                            throw th;
                        }
                        SeasonData seasonData14 = (SeasonData) obj19;
                        id = seasonData14.getId();
                        if (id == null) {
                            id = String.valueOf(i5);
                        }
                        String str11113 = id;
                        title = seasonData14.getTitle();
                        if (title != null) {
                            iIntValue4 = i6;
                        } else {
                            iIntValue4 = i6;
                        }
                        title2 = seasonData14.getTitle();
                        if (title2 == null) {
                            title2 = cd2.l(i6, "Saison ");
                        }
                        arrayList7.add(new Season(str11113, iIntValue4, title2, seasonData14.getAffiche(), null, null, 48, null));
                        i5 = i6;
                    }
                    arrayList = ic0.y0(arrayList7);
                } else {
                    arrayList = new ArrayList();
                }
                if (arrayList.isEmpty()) {
                    if (c24.w(H, "- Saison", false)) {
                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                    } else {
                        Concat = H;
                    }
                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                } else {
                    size4 = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            obj16 = arrayList.get(i4);
                            i4++;
                            if (((Season) obj16).getNumber() == iIntValue) {
                            }
                        } else {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                        }
                    });
                }
                String strL1119 = c24.l0(H, "- Saison");
                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                if (c11VarB2 != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                c11VarB3 = bx0Var6.b0("span.release");
                if (c11VarB3 != null) {
                    string = th;
                } else {
                    string = th;
                }
                String strL11110 = bx0Var6.a0("span.runtime").l();
                xv1.e(strL11110, "text(...)");
                String strF14 = c24.f0(strL11110, " ", strL11110);
                numK2 = j24.k(c24.i0(strF14, "h", strF14));
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numK3 = j24.k(c24.p0(c24.f0(strF14, "h", strF14)).toString());
                if (numK3 != null) {
                    iIntValue3 = numK3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                num = new Integer((iIntValue2 * 60) + iIntValue3);
                if (num.intValue() != 0) {
                    r19 = num;
                } else {
                    r19 = th;
                }
                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    D0 = c11VarB4.d0();
                } else {
                    D0 = th;
                }
                String strL11111 = bx0Var6.a0("span.genres").l();
                xv1.e(strL11111, "text(...)");
                List listA13 = c24.a0(strL11111, new String[]{","}, 0, 6);
                arrayList2 = new ArrayList(kc0.B(listA13, 10));
                it = listA13.iterator();
                while (it.hasNext()) {
                    arrayList2.add(c24.p0((String) it.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj15 = arrayList2.get(i);
                    i++;
                    if (((String) obj15).length() > 0) {
                        arrayList3.add(obj15);
                    }
                }
                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                size2 = arrayList3.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj214 = arrayList3.get(i2);
                    i2++;
                    String str11114 = (String) obj214;
                    arrayList4.add(new Genre(str11114, str11114, null, 4, null));
                }
                f11VarA0 = bx0Var6.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size3 = f11VarA0.size();
                i3 = 0;
                c11Var = (c11) obj14;
                if (c11Var != null) {
                    arrayList5 = j21.R;
                } else {
                    arrayList5 = j21.R;
                }
                arrayList6 = new ArrayList(kc0.B(list5, 10));
                while (r1.hasNext()) {
                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                }
                return new TvShow(str11, strL1119, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
            case 5:
                filmData2 = (FilmData) c02512.L$5;
                obj10 = (String) c02512.L$4;
                list4 = (List) c02512.L$3;
                bx0Var5 = (bx0) c02512.L$2;
                str7 = (String) c02512.L$1;
                obj11 = (FrenchStreamProvider) c02512.L$0;
                try {
                    o56.d(obj18);
                    obj10 = obj10;
                    obj11 = obj11;
                    List list18 = list4;
                    list6 = (List) obj18;
                    list5 = list18;
                    bx0 bx0Var113 = bx0Var5;
                    obj12 = obj10;
                    r4 = obj11;
                    bx0Var6 = bx0Var113;
                    while (true) {
                        if (i3 < size3) {
                            obj14 = f11VarA0.get(i3);
                            i3++;
                            c11VarB5 = ((c11) obj14).b0("span");
                            if (c11VarB5 != null) {
                            }
                        } else {
                            obj14 = th;
                        }
                    }
                } catch (Exception unused7) {
                    bx0 bx0Var114 = bx0Var5;
                    obj12 = obj10;
                    r4 = obj11;
                    bx0Var6 = bx0Var114;
                    list5 = list4;
                    list6 = null;
                }
                if (filmData2 != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (filmData2 != null) {
                    affiche = null;
                } else {
                    affiche = null;
                }
                if (filmData2 != null) {
                    th = null;
                    affiche2 = null;
                } else {
                    th = null;
                    affiche2 = null;
                }
                c11VarB0 = bx0Var6.b0("div.fr-votes");
                if (c11VarB0 != null) {
                    c02512.L$0 = str7;
                    c02512.L$1 = bx0Var6;
                    c02512.L$2 = list5;
                    c02512.L$3 = obj12;
                    c02512.L$4 = list6;
                    c02512.L$5 = strConcat;
                    c02512.L$6 = affiche;
                    c02512.L$7 = affiche2;
                    c02512.label = 6;
                    rating = r4.getRating(c11VarB0, c02512);
                    if (rating != tk0Var) {
                        str12 = affiche2;
                        str13 = str7;
                        str14 = affiche;
                        list7 = list5;
                        obj18 = rating;
                        str15 = strConcat;
                        obj17 = obj12;
                        r22 = (Double) obj18;
                        str8 = str12;
                        str10 = str14;
                        str9 = str15;
                        str11 = str13;
                        list5 = list7;
                        obj13 = obj17;
                    }
                    return tk0Var;
                }
                r22 = th;
                str8 = affiche2;
                str9 = strConcat;
                str10 = affiche;
                str11 = str7;
                obj13 = obj12;
                r26 = obj13;
                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    H = c11VarB1.h("content");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = "";
                }
                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                if (list6 != null) {
                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                    i5 = 0;
                    while (r5.hasNext()) {
                        i6 = i5 + 1;
                        if (i5 >= 0) {
                            jc0.A();
                            throw th;
                        }
                        SeasonData seasonData15 = (SeasonData) obj19;
                        id = seasonData15.getId();
                        if (id == null) {
                            id = String.valueOf(i5);
                        }
                        String str11115 = id;
                        title = seasonData15.getTitle();
                        if (title != null) {
                            iIntValue4 = i6;
                        } else {
                            iIntValue4 = i6;
                        }
                        title2 = seasonData15.getTitle();
                        if (title2 == null) {
                            title2 = cd2.l(i6, "Saison ");
                        }
                        arrayList7.add(new Season(str11115, iIntValue4, title2, seasonData15.getAffiche(), null, null, 48, null));
                        i5 = i6;
                    }
                    arrayList = ic0.y0(arrayList7);
                } else {
                    arrayList = new ArrayList();
                }
                if (arrayList.isEmpty()) {
                    if (c24.w(H, "- Saison", false)) {
                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                    } else {
                        Concat = H;
                    }
                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                } else {
                    size4 = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            obj16 = arrayList.get(i4);
                            i4++;
                            if (((Season) obj16).getNumber() == iIntValue) {
                            }
                        } else {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                        }
                    });
                }
                String strL11112 = c24.l0(H, "- Saison");
                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                if (c11VarB2 != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                c11VarB3 = bx0Var6.b0("span.release");
                if (c11VarB3 != null) {
                    string = th;
                } else {
                    string = th;
                }
                String strL11113 = bx0Var6.a0("span.runtime").l();
                xv1.e(strL11113, "text(...)");
                String strF15 = c24.f0(strL11113, " ", strL11113);
                numK2 = j24.k(c24.i0(strF15, "h", strF15));
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numK3 = j24.k(c24.p0(c24.f0(strF15, "h", strF15)).toString());
                if (numK3 != null) {
                    iIntValue3 = numK3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                num = new Integer((iIntValue2 * 60) + iIntValue3);
                if (num.intValue() != 0) {
                    r19 = num;
                } else {
                    r19 = th;
                }
                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    D0 = c11VarB4.d0();
                } else {
                    D0 = th;
                }
                String strL11114 = bx0Var6.a0("span.genres").l();
                xv1.e(strL11114, "text(...)");
                List listA14 = c24.a0(strL11114, new String[]{","}, 0, 6);
                arrayList2 = new ArrayList(kc0.B(listA14, 10));
                it = listA14.iterator();
                while (it.hasNext()) {
                    arrayList2.add(c24.p0((String) it.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj15 = arrayList2.get(i);
                    i++;
                    if (((String) obj15).length() > 0) {
                        arrayList3.add(obj15);
                    }
                }
                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                size2 = arrayList3.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj215 = arrayList3.get(i2);
                    i2++;
                    String str11116 = (String) obj215;
                    arrayList4.add(new Genre(str11116, str11116, null, 4, null));
                }
                f11VarA0 = bx0Var6.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size3 = f11VarA0.size();
                i3 = 0;
                c11Var = (c11) obj14;
                if (c11Var != null) {
                    arrayList5 = j21.R;
                } else {
                    arrayList5 = j21.R;
                }
                arrayList6 = new ArrayList(kc0.B(list5, 10));
                while (r1.hasNext()) {
                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                }
                return new TvShow(str11, strL11112, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
            case 6:
                str12 = (String) c02512.L$7;
                str14 = (String) c02512.L$6;
                str15 = (String) c02512.L$5;
                list6 = (List) c02512.L$4;
                String str22 = (String) c02512.L$3;
                list7 = (List) c02512.L$2;
                bx0Var6 = (bx0) c02512.L$1;
                str13 = (String) c02512.L$0;
                o56.d(obj18);
                th = null;
                obj17 = str22;
                r22 = (Double) obj18;
                str8 = str12;
                str10 = str14;
                str9 = str15;
                str11 = str13;
                list5 = list7;
                obj13 = obj17;
                r26 = obj13;
                c11VarB1 = bx0Var6.b0("meta[property=og:title]");
                if (c11VarB1 != null) {
                    H = c11VarB1.h("content");
                } else {
                    H = th;
                }
                if (H == 0) {
                    H = "";
                }
                numK = j24.k(c24.p0(c24.f0(H, "Saison ", H)).toString());
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                if (list6 != null) {
                    arrayList7 = new ArrayList(kc0.B(list6, 10));
                    i5 = 0;
                    while (r5.hasNext()) {
                        i6 = i5 + 1;
                        if (i5 >= 0) {
                            jc0.A();
                            throw th;
                        }
                        SeasonData seasonData16 = (SeasonData) obj19;
                        id = seasonData16.getId();
                        if (id == null) {
                            id = String.valueOf(i5);
                        }
                        String str11117 = id;
                        title = seasonData16.getTitle();
                        if (title != null) {
                            iIntValue4 = i6;
                        } else {
                            iIntValue4 = i6;
                        }
                        title2 = seasonData16.getTitle();
                        if (title2 == null) {
                            title2 = cd2.l(i6, "Saison ");
                        }
                        arrayList7.add(new Season(str11117, iIntValue4, title2, seasonData16.getAffiche(), null, null, 48, null));
                        i5 = i6;
                    }
                    arrayList = ic0.y0(arrayList7);
                } else {
                    arrayList = new ArrayList();
                }
                if (arrayList.isEmpty()) {
                    if (c24.w(H, "- Saison", false)) {
                        Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                    } else {
                        Concat = H;
                    }
                    arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                } else {
                    size4 = arrayList.size();
                    i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            obj16 = arrayList.get(i4);
                            i4++;
                            if (((Season) obj16).getNumber() == iIntValue) {
                            }
                        } else {
                            if (c24.w(H, "- Saison", false)) {
                                Concat = "Saison ".concat(c24.f0(H, "- Saison ", H));
                            } else {
                                Concat = H;
                            }
                            arrayList.add(new Season(r26, iIntValue, Concat, str10, null, null, 48, null));
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    nc0.E(arrayList, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                        }
                    });
                }
                String strL11115 = c24.l0(H, "- Saison");
                c11VarB2 = bx0Var6.b0("div.fdesc > p");
                if (c11VarB2 != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                c11VarB3 = bx0Var6.b0("span.release");
                if (c11VarB3 != null) {
                    string = th;
                } else {
                    string = th;
                }
                String strL11116 = bx0Var6.a0("span.runtime").l();
                xv1.e(strL11116, "text(...)");
                String strF16 = c24.f0(strL11116, " ", strL11116);
                numK2 = j24.k(c24.i0(strF16, "h", strF16));
                if (numK2 != null) {
                    iIntValue2 = numK2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                numK3 = j24.k(c24.p0(c24.f0(strF16, "h", strF16)).toString());
                if (numK3 != null) {
                    iIntValue3 = numK3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                num = new Integer((iIntValue2 * 60) + iIntValue3);
                if (num.intValue() != 0) {
                    r19 = num;
                } else {
                    r19 = th;
                }
                c11VarB4 = bx0Var6.b0("span[id=film_quality]");
                if (c11VarB4 != null) {
                    D0 = c11VarB4.d0();
                } else {
                    D0 = th;
                }
                String strL11117 = bx0Var6.a0("span.genres").l();
                xv1.e(strL11117, "text(...)");
                List listA15 = c24.a0(strL11117, new String[]{","}, 0, 6);
                arrayList2 = new ArrayList(kc0.B(listA15, 10));
                it = listA15.iterator();
                while (it.hasNext()) {
                    arrayList2.add(c24.p0((String) it.next()).toString());
                }
                arrayList3 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj15 = arrayList2.get(i);
                    i++;
                    if (((String) obj15).length() > 0) {
                        arrayList3.add(obj15);
                    }
                }
                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                size2 = arrayList3.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj216 = arrayList3.get(i2);
                    i2++;
                    String str11118 = (String) obj216;
                    arrayList4.add(new Genre(str11118, str11118, null, 4, null));
                }
                f11VarA0 = bx0Var6.a0("ul#s-list li");
                xv1.e(f11VarA0, "select(...)");
                size3 = f11VarA0.size();
                i3 = 0;
                while (true) {
                    if (i3 < size3) {
                        obj14 = f11VarA0.get(i3);
                        i3++;
                        c11VarB5 = ((c11) obj14).b0("span");
                        if (c11VarB5 != null) {
                        }
                    } else {
                        obj14 = th;
                    }
                }
                c11Var = (c11) obj14;
                if (c11Var != null) {
                    arrayList5 = j21.R;
                } else {
                    arrayList5 = j21.R;
                }
                arrayList6 = new ArrayList(kc0.B(list5, 10));
                while (r1.hasNext()) {
                    arrayList6.add(new People(k24.q((String) list9.get(0), " ", "+", false), (String) list9.get(0), (String) list9.get(1), null, null, null, null, null, 248, null));
                }
                return new TvShow(str11, strL11115, str16, string, r19, str9, D0, r22, str10, str8, null, null, arrayList, arrayList4, arrayList5, arrayList6, null, false, 199680, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
    public java.lang.Object getTvShows(int r30, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r31) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchStreamProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r11 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        if (r11 == r0) goto L34;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getVideo(com.streamflixreborn.streamflix.models.Video.Server r10, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.streamflixreborn.streamflix.providers.FrenchStreamProvider.C02531
            if (r0 == 0) goto L14
            r0 = r11
            com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getVideo$1 r0 = (com.streamflixreborn.streamflix.providers.FrenchStreamProvider.C02531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getVideo$1 r0 = new com.streamflixreborn.streamflix.providers.FrenchStreamProvider$getVideo$1
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r4.result
            tk0 r0 = defpackage.tk0.R
            int r1 = r4.label
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 == r2) goto L35
            if (r1 != r8) goto L2d
            defpackage.o56.d(r11)
            goto La2
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            defpackage.o56.d(r11)
            r5 = r4
            goto L83
        L3a:
            defpackage.o56.d(r11)
            java.lang.String r11 = r10.getSrc()
            java.lang.String r1 = "kokoflix.lol"
            boolean r11 = defpackage.c24.w(r11, r1, r2)
            if (r11 != 0) goto L69
            java.lang.String r11 = r10.getSrc()
            java.lang.String r1 = "kakaflix.lol"
            boolean r11 = defpackage.c24.w(r11, r1, r2)
            if (r11 != 0) goto L69
            java.lang.String r11 = r10.getSrc()
            java.lang.String r1 = "newPlayer.php"
            boolean r11 = defpackage.c24.w(r11, r1, r2)
            if (r11 == 0) goto L62
            goto L69
        L62:
            java.lang.String r10 = r10.getSrc()
            r5 = r4
        L67:
            r2 = r10
            goto L93
        L69:
            com.streamflixreborn.streamflix.providers.FrenchStreamProvider$Service r1 = com.streamflixreborn.streamflix.providers.FrenchStreamProvider.service
            if (r1 == 0) goto La5
            java.lang.String r10 = r10.getSrc()
            java.lang.String r3 = r9.getBaseUrl()
            r4.label = r2
            r5 = r4
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r10
            java.lang.Object r11 = com.streamflixreborn.streamflix.providers.FrenchStreamProvider.Service.DefaultImpls.getRedirectLink$default(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto L83
            goto La1
        L83:
            tl3 r11 = (defpackage.tl3) r11
            ul3 r10 = r11.a
            java.lang.String r11 = "null cannot be cast to non-null type okhttp3.Response"
            defpackage.xv1.d(r10, r11)
            dk3 r10 = r10.R
            cq1 r10 = r10.a
            java.lang.String r10 = r10.i
            goto L67
        L93:
            com.streamflixreborn.streamflix.extractors.Extractor$Companion r1 = com.streamflixreborn.streamflix.extractors.Extractor.Companion
            r5.label = r8
            r3 = 0
            r4 = r5
            r5 = 2
            r6 = 0
            java.lang.Object r11 = com.streamflixreborn.streamflix.extractors.Extractor.Companion.extract$default(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto La2
        La1:
            return r0
        La2:
            com.streamflixreborn.streamflix.models.Video r11 = (com.streamflixreborn.streamflix.models.Video) r11
            return r11
        La5:
            java.lang.String r10 = "service"
            defpackage.xv1.q(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchStreamProvider.getVideo(com.streamflixreborn.streamflix.models.Video$Server, qj0):java.lang.Object");
    }

    public final boolean ignoreSource(String str, String str2) {
        xv1.f(str, "source");
        xv1.f(str2, "href");
        return k24.n(c24.p0(str).toString(), "Dood.Stream") && c24.w(str2, "/bigwar5/", false);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd A[Catch: all -> 0x0036, Exception -> 0x00ee, TryCatch #1 {Exception -> 0x00ee, blocks: (B:13:0x0031, B:36:0x009c, B:38:0x00aa, B:40:0x00b2, B:43:0x00be, B:46:0x00c5, B:50:0x00d1, B:49:0x00cd), top: B:61:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) throws Throwable {
        C02551 c02551;
        FrenchStreamProvider frenchStreamProvider;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        Service serviceBuildAddressFetcher;
        FrenchStreamProvider frenchStreamProvider2;
        c11 c11VarJ;
        String strConcat;
        String strH;
        if (qj0Var instanceof C02551) {
            c02551 = (C02551) qj0Var;
            int i = c02551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02551.label = i - Integer.MIN_VALUE;
            } else {
                c02551 = new C02551(qj0Var);
            }
        } else {
            c02551 = new C02551(qj0Var);
        }
        Object obj = c02551.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02551.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 changeUrlMutex2 = getChangeUrlMutex();
                c02551.L$0 = this;
                c02551.L$1 = changeUrlMutex2;
                c02551.Z$0 = z;
                c02551.label = 1;
                jo2 jo2Var = (jo2) changeUrlMutex2;
                if (jo2Var.d(c02551) != tk0Var) {
                    frenchStreamProvider = this;
                    go2Var = jo2Var;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02551.L$1;
                frenchStreamProvider2 = (FrenchStreamProvider) c02551.L$0;
                try {
                    try {
                        o56.d(obj);
                        go2Var2 = go2Var2;
                        c11VarJ = ((bx0) obj).a0("div.container > div.url-card").j();
                        if (c11VarJ != null || (strH = c11VarJ.h("href")) == null) {
                            strConcat = null;
                        } else {
                            strConcat = c24.p0(strH).toString();
                        }
                        if (strConcat != null && strConcat.length() != 0) {
                            if (k24.m(strConcat, "/", false)) {
                                strConcat = strConcat.concat("/");
                            }
                            UserPreferences userPreferences = UserPreferences.INSTANCE;
                            userPreferences.setProviderCache(frenchStreamProvider2, UserPreferences.PROVIDER_URL, strConcat);
                            userPreferences.setProviderCache(frenchStreamProvider2, UserPreferences.PROVIDER_LOGO, strConcat + "favicon-96x96.png");
                        }
                    } catch (Exception unused) {
                    }
                    frenchStreamProvider = frenchStreamProvider2;
                    go2Var2 = go2Var2;
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frenchStreamProvider.getBaseUrl();
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            z = c02551.Z$0;
            go2 go2Var3 = (go2) c02551.L$1;
            frenchStreamProvider = (FrenchStreamProvider) c02551.L$0;
            o56.d(obj);
            go2Var = go2Var3;
            if (!z) {
                try {
                    if (xv1.a(UserPreferences.INSTANCE.getProviderCache(frenchStreamProvider, UserPreferences.PROVIDER_AUTOUPDATE), "false")) {
                        go2Var2 = go2Var;
                    }
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frenchStreamProvider.getBaseUrl();
                } catch (Throwable th3) {
                    go2 go2Var4 = go2Var;
                    th = th3;
                    go2Var2 = go2Var4;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            c02551.L$0 = frenchStreamProvider;
            c02551.L$1 = go2Var;
            c02551.label = 2;
            Object home$default = Service.DefaultImpls.getHome$default(serviceBuildAddressFetcher, null, c02551, 1, null);
            if (home$default != tk0Var) {
                go2 go2Var5 = go2Var;
                obj = home$default;
                go2Var2 = go2Var5;
                frenchStreamProvider2 = frenchStreamProvider;
                c11VarJ = ((bx0) obj).a0("div.container > div.url-card").j();
                if (c11VarJ != null) {
                    strConcat = null;
                } else {
                    strConcat = null;
                }
                if (strConcat != null) {
                    if (k24.m(strConcat, "/", false)) {
                        strConcat = strConcat.concat("/");
                    }
                    UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                    userPreferences2.setProviderCache(frenchStreamProvider2, UserPreferences.PROVIDER_URL, strConcat);
                    userPreferences2.setProviderCache(frenchStreamProvider2, UserPreferences.PROVIDER_LOGO, strConcat + "favicon-96x96.png");
                }
                frenchStreamProvider = frenchStreamProvider2;
                go2Var2 = go2Var2;
                service = Service.Companion.build(INSTANCE.getBaseUrl());
                serviceInitialized = true;
                ((jo2) go2Var2).e(null);
                return frenchStreamProvider.getBaseUrl();
            }
            return tk0Var;
        } catch (Exception unused2) {
            go2Var2 = go2Var;
            frenchStreamProvider2 = frenchStreamProvider;
        }
        serviceBuildAddressFetcher = Service.Companion.buildAddressFetcher();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02df  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r1 == r2) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e7, code lost:
    
        if (r1 == r2) goto L48;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r40, int r41, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r42) {
        /*
            Method dump skipped, instruction units count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchStreamProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
