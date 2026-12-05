package com.streamflixreborn.streamflix.utils;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.bq1;
import defpackage.bz1;
import defpackage.cd2;
import defpackage.cj1;
import defpackage.ck3;
import defpackage.dj1;
import defpackage.dk3;
import defpackage.gy1;
import defpackage.h41;
import defpackage.hy1;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jj;
import defpackage.k21;
import defpackage.k24;
import defpackage.kg3;
import defpackage.ky1;
import defpackage.ls3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.ne3;
import defpackage.oa6;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.r74;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u95;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TMDb3 {
    private static final String URL = "https://api.themoviedb.org/3/";
    public static final TMDb3 INSTANCE = new TMDb3();
    private static ApiService service = ApiService.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface ApiService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final ApiService build() {
                final String tmdbApiKey = UserPreferences.INSTANCE.getTmdbApiKey();
                if (tmdbApiKey.length() == 0) {
                    tmdbApiKey = "";
                }
                tt2 tt2Var = new tt2();
                tt2Var.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.utils.TMDb3$ApiService$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        ck3 ck3VarB = dk3Var.b();
                        bq1 bq1VarF = dk3Var.a.f();
                        bq1VarF.b("api_key", tmdbApiKey);
                        ck3VarB.a = bq1VarF.c();
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2Var);
                r74 r74VarF = t00.f(TMDb3.URL);
                r74VarF.S = ut2Var;
                cj1 cj1Var = new cj1();
                cj1Var.b(MultiItem.class, new MultiItem.Deserializer());
                r74VarF.p(new dj1(cj1Var.a()));
                Object objB = r74VarF.z().b(ApiService.class);
                xv1.e(objB, "create(...)");
                return (ApiService) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getAiringTodayTv$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAiringTodayTv");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getAiringTodayTv(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getDiscoverMovies$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDiscoverMovies");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getDiscoverMovies(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getDiscoverTv$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDiscoverTv");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getDiscoverTv(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getGenreMoviesList$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGenreMoviesList");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getGenreMoviesList(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getGenreTvList$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGenreTvList");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getGenreTvList(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getMovieDetails$default(ApiService apiService, int i, Map map, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovieDetails");
                }
                if ((i2 & 2) != 0) {
                    map = k21.R;
                }
                return apiService.getMovieDetails(i, map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getPersonDetails$default(ApiService apiService, int i, Map map, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPersonDetails");
                }
                if ((i2 & 2) != 0) {
                    map = k21.R;
                }
                return apiService.getPersonDetails(i, map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getPopularMovies$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPopularMovies");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getPopularMovies(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getPopularTv$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPopularTv");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getPopularTv(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getTopRatedMovies$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopRatedMovies");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getTopRatedMovies(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getTopRatedTv$default(ApiService apiService, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopRatedTv");
                }
                if ((i & 1) != 0) {
                    map = k21.R;
                }
                return apiService.getTopRatedTv(map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getTrendingAll$default(ApiService apiService, String str, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTrendingAll");
                }
                if ((i & 2) != 0) {
                    map = k21.R;
                }
                return apiService.getTrendingAll(str, map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getTvDetails$default(ApiService apiService, int i, Map map, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvDetails");
                }
                if ((i2 & 2) != 0) {
                    map = k21.R;
                }
                return apiService.getTvDetails(i, map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object getTvSeasonDetails$default(ApiService apiService, int i, int i2, Map map, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvSeasonDetails");
                }
                if ((i3 & 4) != 0) {
                    map = k21.R;
                }
                return apiService.getTvSeasonDetails(i, i2, map, qj0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object searchMulti$default(ApiService apiService, String str, Map map, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchMulti");
                }
                if ((i & 2) != 0) {
                    map = k21.R;
                }
                return apiService.searchMulti(str, map, qj0Var);
            }
        }

        @mg1("tv/airing_today")
        Object getAiringTodayTv(@ne3 Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var);

        @mg1("discover/movie")
        Object getDiscoverMovies(@ne3 Map<String, String> map, qj0<? super PageResult<Movie>> qj0Var);

        @mg1("discover/tv")
        Object getDiscoverTv(@ne3 Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var);

        @mg1("genre/movie/list")
        Object getGenreMoviesList(@ne3 Map<String, String> map, qj0<? super GenresResponse> qj0Var);

        @mg1("genre/tv/list")
        Object getGenreTvList(@ne3 Map<String, String> map, qj0<? super GenresResponse> qj0Var);

        @mg1("movie/{movie_id}")
        Object getMovieDetails(@tx2("movie_id") int i, @ne3 Map<String, String> map, qj0<? super Movie.Detail> qj0Var);

        @mg1("person/{person_id}")
        Object getPersonDetails(@tx2("person_id") int i, @ne3 Map<String, String> map, qj0<? super Person.Detail> qj0Var);

        @mg1("movie/popular")
        Object getPopularMovies(@ne3 Map<String, String> map, qj0<? super PageResult<Movie>> qj0Var);

        @mg1("tv/popular")
        Object getPopularTv(@ne3 Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var);

        @mg1("movie/top_rated")
        Object getTopRatedMovies(@ne3 Map<String, String> map, qj0<? super PageResult<Movie>> qj0Var);

        @mg1("tv/top_rated")
        Object getTopRatedTv(@ne3 Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var);

        @mg1("trending/all/{time_window}")
        Object getTrendingAll(@tx2("time_window") String str, @ne3 Map<String, String> map, qj0<? super PageResult<MultiItem>> qj0Var);

        @mg1("tv/{series_id}")
        Object getTvDetails(@tx2("series_id") int i, @ne3 Map<String, String> map, qj0<? super Tv.Detail> qj0Var);

        @mg1("tv/{series_id}/season/{season_number}")
        Object getTvSeasonDetails(@tx2("series_id") int i, @tx2("season_number") int i2, @ne3 Map<String, String> map, qj0<? super Season.Detail> qj0Var);

        @mg1("search/multi")
        Object searchMulti(@me3("query") String str, @ne3 Map<String, String> map, qj0<? super PageResult<MultiItem>> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Credits {

        @ls3("cast")
        private final List<Cast> cast;

        @ls3("crew")
        private final List<Crew> crew;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class AggregateCredits {

            @ls3("cast")
            private final List<Cast.AggregateCast> cast;

            @ls3("crew")
            private final List<Crew.AggregateCrew> crew;

            public AggregateCredits(List<Cast.AggregateCast> list, List<Crew.AggregateCrew> list2) {
                xv1.f(list, "cast");
                xv1.f(list2, "crew");
                this.cast = list;
                this.crew = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AggregateCredits copy$default(AggregateCredits aggregateCredits, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = aggregateCredits.cast;
                }
                if ((i & 2) != 0) {
                    list2 = aggregateCredits.crew;
                }
                return aggregateCredits.copy(list, list2);
            }

            public final List<Cast.AggregateCast> component1() {
                return this.cast;
            }

            public final List<Crew.AggregateCrew> component2() {
                return this.crew;
            }

            public final AggregateCredits copy(List<Cast.AggregateCast> list, List<Crew.AggregateCrew> list2) {
                xv1.f(list, "cast");
                xv1.f(list2, "crew");
                return new AggregateCredits(list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AggregateCredits)) {
                    return false;
                }
                AggregateCredits aggregateCredits = (AggregateCredits) obj;
                return xv1.a(this.cast, aggregateCredits.cast) && xv1.a(this.crew, aggregateCredits.crew);
            }

            public final List<Cast.AggregateCast> getCast() {
                return this.cast;
            }

            public final List<Crew.AggregateCrew> getCrew() {
                return this.crew;
            }

            public int hashCode() {
                return this.crew.hashCode() + (this.cast.hashCode() * 31);
            }

            public String toString() {
                return "AggregateCredits(cast=" + this.cast + ", crew=" + this.crew + ")";
            }
        }

        public Credits(List<Cast> list, List<Crew> list2) {
            xv1.f(list, "cast");
            xv1.f(list2, "crew");
            this.cast = list;
            this.crew = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Credits copy$default(Credits credits, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = credits.cast;
            }
            if ((i & 2) != 0) {
                list2 = credits.crew;
            }
            return credits.copy(list, list2);
        }

        public final List<Cast> component1() {
            return this.cast;
        }

        public final List<Crew> component2() {
            return this.crew;
        }

        public final Credits copy(List<Cast> list, List<Crew> list2) {
            xv1.f(list, "cast");
            xv1.f(list2, "crew");
            return new Credits(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Credits)) {
                return false;
            }
            Credits credits = (Credits) obj;
            return xv1.a(this.cast, credits.cast) && xv1.a(this.crew, credits.crew);
        }

        public final List<Cast> getCast() {
            return this.cast;
        }

        public final List<Crew> getCrew() {
            return this.crew;
        }

        public int hashCode() {
            return this.crew.hashCode() + (this.cast.hashCode() * 31);
        }

        public String toString() {
            return "Credits(cast=" + this.cast + ", crew=" + this.crew + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ExternalIds {

        @ls3("facebook_id")
        private final String facebook;

        @ls3("freebase_id")
        private final String freebaseId;

        @ls3("freebase_mid")
        private final String freebaseMid;

        @ls3(TranslateLanguage.INDONESIAN)
        private final Integer id;

        @ls3("imdb_id")
        private final String imdbId;

        @ls3("instagram_id")
        private final String instagram;

        @ls3("tiktok_id")
        private final String tiktok;

        @ls3("tvdb_id")
        private final Integer tvdbId;

        @ls3("tvrage_id")
        private final Integer tvrageId;

        @ls3("twitter_id")
        private final String twitter;

        @ls3("wikidata_id")
        private final String wikidata;

        @ls3("youtube_id")
        private final String youtube;

        public ExternalIds() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }

        public static /* synthetic */ ExternalIds copy$default(ExternalIds externalIds, String str, String str2, String str3, Integer num, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
            if ((i & 1) != 0) {
                str = externalIds.imdbId;
            }
            if ((i & 2) != 0) {
                str2 = externalIds.freebaseMid;
            }
            if ((i & 4) != 0) {
                str3 = externalIds.freebaseId;
            }
            if ((i & 8) != 0) {
                num = externalIds.tvdbId;
            }
            if ((i & 16) != 0) {
                num2 = externalIds.tvrageId;
            }
            if ((i & 32) != 0) {
                num3 = externalIds.id;
            }
            if ((i & 64) != 0) {
                str4 = externalIds.facebook;
            }
            if ((i & 128) != 0) {
                str5 = externalIds.instagram;
            }
            if ((i & 256) != 0) {
                str6 = externalIds.tiktok;
            }
            if ((i & 512) != 0) {
                str7 = externalIds.twitter;
            }
            if ((i & 1024) != 0) {
                str8 = externalIds.wikidata;
            }
            if ((i & 2048) != 0) {
                str9 = externalIds.youtube;
            }
            String str10 = str8;
            String str11 = str9;
            String str12 = str6;
            String str13 = str7;
            String str14 = str4;
            String str15 = str5;
            Integer num4 = num2;
            Integer num5 = num3;
            return externalIds.copy(str, str2, str3, num, num4, num5, str14, str15, str12, str13, str10, str11);
        }

        public final String component1() {
            return this.imdbId;
        }

        public final String component10() {
            return this.twitter;
        }

        public final String component11() {
            return this.wikidata;
        }

        public final String component12() {
            return this.youtube;
        }

        public final String component2() {
            return this.freebaseMid;
        }

        public final String component3() {
            return this.freebaseId;
        }

        public final Integer component4() {
            return this.tvdbId;
        }

        public final Integer component5() {
            return this.tvrageId;
        }

        public final Integer component6() {
            return this.id;
        }

        public final String component7() {
            return this.facebook;
        }

        public final String component8() {
            return this.instagram;
        }

        public final String component9() {
            return this.tiktok;
        }

        public final ExternalIds copy(String str, String str2, String str3, Integer num, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9) {
            return new ExternalIds(str, str2, str3, num, num2, num3, str4, str5, str6, str7, str8, str9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExternalIds)) {
                return false;
            }
            ExternalIds externalIds = (ExternalIds) obj;
            return xv1.a(this.imdbId, externalIds.imdbId) && xv1.a(this.freebaseMid, externalIds.freebaseMid) && xv1.a(this.freebaseId, externalIds.freebaseId) && xv1.a(this.tvdbId, externalIds.tvdbId) && xv1.a(this.tvrageId, externalIds.tvrageId) && xv1.a(this.id, externalIds.id) && xv1.a(this.facebook, externalIds.facebook) && xv1.a(this.instagram, externalIds.instagram) && xv1.a(this.tiktok, externalIds.tiktok) && xv1.a(this.twitter, externalIds.twitter) && xv1.a(this.wikidata, externalIds.wikidata) && xv1.a(this.youtube, externalIds.youtube);
        }

        public final String getFacebook() {
            return this.facebook;
        }

        public final String getFreebaseId() {
            return this.freebaseId;
        }

        public final String getFreebaseMid() {
            return this.freebaseMid;
        }

        public final Integer getId() {
            return this.id;
        }

        public final String getImdbId() {
            return this.imdbId;
        }

        public final String getInstagram() {
            return this.instagram;
        }

        public final String getTiktok() {
            return this.tiktok;
        }

        public final Integer getTvdbId() {
            return this.tvdbId;
        }

        public final Integer getTvrageId() {
            return this.tvrageId;
        }

        public final String getTwitter() {
            return this.twitter;
        }

        public final String getWikidata() {
            return this.wikidata;
        }

        public final String getYoutube() {
            return this.youtube;
        }

        public int hashCode() {
            String str = this.imdbId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.freebaseMid;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.freebaseId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.tvdbId;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.tvrageId;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.id;
            int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str4 = this.facebook;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.instagram;
            int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.tiktok;
            int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.twitter;
            int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.wikidata;
            int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.youtube;
            return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
        }

        public String toString() {
            String str = this.imdbId;
            String str2 = this.freebaseMid;
            String str3 = this.freebaseId;
            Integer num = this.tvdbId;
            Integer num2 = this.tvrageId;
            Integer num3 = this.id;
            String str4 = this.facebook;
            String str5 = this.instagram;
            String str6 = this.tiktok;
            String str7 = this.twitter;
            String str8 = this.wikidata;
            String str9 = this.youtube;
            StringBuilder sbT = t00.t("ExternalIds(imdbId=", str, ", freebaseMid=", str2, ", freebaseId=");
            sbT.append(str3);
            sbT.append(", tvdbId=");
            sbT.append(num);
            sbT.append(", tvrageId=");
            sbT.append(num2);
            sbT.append(", id=");
            sbT.append(num3);
            sbT.append(", facebook=");
            sc0.u(sbT, str4, ", instagram=", str5, ", tiktok=");
            sc0.u(sbT, str6, ", twitter=", str7, ", wikidata=");
            return u95.g(sbT, str8, ", youtube=", str9, ")");
        }

        public ExternalIds(String str, String str2, String str3, Integer num, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.imdbId = str;
            this.freebaseMid = str2;
            this.freebaseId = str3;
            this.tvdbId = num;
            this.tvrageId = num2;
            this.id = num3;
            this.facebook = str4;
            this.instagram = str5;
            this.tiktok = str6;
            this.twitter = str7;
            this.wikidata = str8;
            this.youtube = str9;
        }

        public /* synthetic */ ExternalIds(String str, String str2, String str3, Integer num, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, String str9, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Genre {
        private final int id;
        private final String name;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Movie {
            ACTION(28),
            ADVENTURE(12),
            ANIMATION(16),
            COMEDY(35),
            CRIME(80),
            DOCUMENTARY(99),
            DRAMA(18),
            FAMILY(10751),
            FANTASY(14),
            HISTORY(36),
            HORROR(27),
            MUSIC(10402),
            MYSTERY(9648),
            ROMANCE(10749),
            SCIENCE_FICTION(878),
            TV_MOVIE(10770),
            THRILLER(53),
            WAR(10752),
            WESTERN(37);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            Movie(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Tv {
            ACTION_ADVENTURE(10759),
            ANIMATION(16),
            COMEDY(35),
            CRIME(80),
            DOCUMENTARY(99),
            DRAMA(18),
            FAMILY(10751),
            KIDS(10762),
            MYSTERY(9648),
            NEWS(10763),
            REALITY(10764),
            SCIENCE_FICTION_FANTASY(10765),
            SOAP(10766),
            TALK(10767),
            WAR_POLITICS(10768),
            WESTERN(37);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            Tv(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        public Genre(int i, String str) {
            xv1.f(str, "name");
            this.id = i;
            this.name = str;
        }

        public static /* synthetic */ Genre copy$default(Genre genre, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = genre.id;
            }
            if ((i2 & 2) != 0) {
                str = genre.name;
            }
            return genre.copy(i, str);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final Genre copy(int i, String str) {
            xv1.f(str, "name");
            return new Genre(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Genre)) {
                return false;
            }
            Genre genre = (Genre) obj;
            return this.id == genre.id && xv1.a(this.name, genre.name);
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode() + (Integer.hashCode(this.id) * 31);
        }

        public String toString() {
            return "Genre(id=" + this.id + ", name=" + this.name + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Genres {
        public static final Genres INSTANCE = new Genres();

        private Genres() {
        }

        public static /* synthetic */ Object movieList$default(Genres genres, String str, qj0 qj0Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return genres.movieList(str, qj0Var);
        }

        public static /* synthetic */ Object tvList$default(Genres genres, String str, qj0 qj0Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return genres.tvList(str, qj0Var);
        }

        public final Object movieList(String str, qj0<? super GenresResponse> qj0Var) {
            return TMDb3.service.getGenreMoviesList(ExtensionsKt.filterNotNullValues(t00.v(Params.Key.LANGUAGE, str)), qj0Var);
        }

        public final Object tvList(String str, qj0<? super GenresResponse> qj0Var) {
            return TMDb3.service.getGenreTvList(ExtensionsKt.filterNotNullValues(t00.v(Params.Key.LANGUAGE, str)), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class GenresResponse {
        private final List<Genre> genres;

        public GenresResponse(List<Genre> list) {
            xv1.f(list, "genres");
            this.genres = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GenresResponse copy$default(GenresResponse genresResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = genresResponse.genres;
            }
            return genresResponse.copy(list);
        }

        public final List<Genre> component1() {
            return this.genres;
        }

        public final GenresResponse copy(List<Genre> list) {
            xv1.f(list, "genres");
            return new GenresResponse(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GenresResponse) && xv1.a(this.genres, ((GenresResponse) obj).genres);
        }

        public final List<Genre> getGenres() {
            return this.genres;
        }

        public int hashCode() {
            return this.genres.hashCode();
        }

        public String toString() {
            return "GenresResponse(genres=" + this.genres + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Images {

        @ls3("backdrops")
        private final List<FileImage> backdrops;

        @ls3(TranslateLanguage.INDONESIAN)
        private final Integer id;

        @ls3("posters")
        private final List<FileImage> posters;

        public Images() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Images copy$default(Images images, Integer num, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = images.id;
            }
            if ((i & 2) != 0) {
                list = images.posters;
            }
            if ((i & 4) != 0) {
                list2 = images.backdrops;
            }
            return images.copy(num, list, list2);
        }

        public final Integer component1() {
            return this.id;
        }

        public final List<FileImage> component2() {
            return this.posters;
        }

        public final List<FileImage> component3() {
            return this.backdrops;
        }

        public final Images copy(Integer num, List<FileImage> list, List<FileImage> list2) {
            xv1.f(list, "posters");
            xv1.f(list2, "backdrops");
            return new Images(num, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Images)) {
                return false;
            }
            Images images = (Images) obj;
            return xv1.a(this.id, images.id) && xv1.a(this.posters, images.posters) && xv1.a(this.backdrops, images.backdrops);
        }

        public final List<FileImage> getBackdrops() {
            return this.backdrops;
        }

        public final Integer getId() {
            return this.id;
        }

        public final List<FileImage> getPosters() {
            return this.posters;
        }

        public int hashCode() {
            Integer num = this.id;
            return this.backdrops.hashCode() + cd2.i(this.posters, (num == null ? 0 : num.hashCode()) * 31, 31);
        }

        public String toString() {
            return "Images(id=" + this.id + ", posters=" + this.posters + ", backdrops=" + this.backdrops + ")";
        }

        public Images(Integer num, List<FileImage> list, List<FileImage> list2) {
            xv1.f(list, "posters");
            xv1.f(list2, "backdrops");
            this.id = num;
            this.posters = list;
            this.backdrops = list2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Images(Integer num, List list, List list2, int i, tp0 tp0Var) {
            num = (i & 1) != 0 ? null : num;
            int i2 = i & 2;
            j21 j21Var = j21.R;
            this(num, i2 != 0 ? j21Var : list, (i & 4) != 0 ? j21Var : list2);
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class FileImage {

            @ls3("aspect_ratio")
            private final float aspectRation;

            @ls3("file_path")
            private final String filePath;

            @ls3("height")
            private final int height;

            @ls3("iso_639_1")
            private final String iso639;

            @ls3("vote_average")
            private final Float voteAverage;

            @ls3("vote_count")
            private final Integer voteCount;

            @ls3("width")
            private final int width;

            public FileImage(String str, float f, int i, int i2, String str2, Float f2, Integer num) {
                xv1.f(str, "filePath");
                this.filePath = str;
                this.aspectRation = f;
                this.height = i;
                this.width = i2;
                this.iso639 = str2;
                this.voteAverage = f2;
                this.voteCount = num;
            }

            public static /* synthetic */ FileImage copy$default(FileImage fileImage, String str, float f, int i, int i2, String str2, Float f2, Integer num, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = fileImage.filePath;
                }
                if ((i3 & 2) != 0) {
                    f = fileImage.aspectRation;
                }
                if ((i3 & 4) != 0) {
                    i = fileImage.height;
                }
                if ((i3 & 8) != 0) {
                    i2 = fileImage.width;
                }
                if ((i3 & 16) != 0) {
                    str2 = fileImage.iso639;
                }
                if ((i3 & 32) != 0) {
                    f2 = fileImage.voteAverage;
                }
                if ((i3 & 64) != 0) {
                    num = fileImage.voteCount;
                }
                Float f3 = f2;
                Integer num2 = num;
                String str3 = str2;
                int i4 = i;
                return fileImage.copy(str, f, i4, i2, str3, f3, num2);
            }

            public final String component1() {
                return this.filePath;
            }

            public final float component2() {
                return this.aspectRation;
            }

            public final int component3() {
                return this.height;
            }

            public final int component4() {
                return this.width;
            }

            public final String component5() {
                return this.iso639;
            }

            public final Float component6() {
                return this.voteAverage;
            }

            public final Integer component7() {
                return this.voteCount;
            }

            public final FileImage copy(String str, float f, int i, int i2, String str2, Float f2, Integer num) {
                xv1.f(str, "filePath");
                return new FileImage(str, f, i, i2, str2, f2, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FileImage)) {
                    return false;
                }
                FileImage fileImage = (FileImage) obj;
                return xv1.a(this.filePath, fileImage.filePath) && Float.compare(this.aspectRation, fileImage.aspectRation) == 0 && this.height == fileImage.height && this.width == fileImage.width && xv1.a(this.iso639, fileImage.iso639) && xv1.a(this.voteAverage, fileImage.voteAverage) && xv1.a(this.voteCount, fileImage.voteCount);
            }

            public final float getAspectRation() {
                return this.aspectRation;
            }

            public final String getFilePath() {
                return this.filePath;
            }

            public final int getHeight() {
                return this.height;
            }

            public final String getIso639() {
                return this.iso639;
            }

            public final Float getVoteAverage() {
                return this.voteAverage;
            }

            public final Integer getVoteCount() {
                return this.voteCount;
            }

            public final int getWidth() {
                return this.width;
            }

            public int hashCode() {
                int iE = cd2.e(this.width, cd2.e(this.height, (Float.hashCode(this.aspectRation) + (this.filePath.hashCode() * 31)) * 31, 31), 31);
                String str = this.iso639;
                int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
                Float f = this.voteAverage;
                int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
                Integer num = this.voteCount;
                return iHashCode2 + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                String str = this.filePath;
                float f = this.aspectRation;
                int i = this.height;
                int i2 = this.width;
                String str2 = this.iso639;
                Float f2 = this.voteAverage;
                Integer num = this.voteCount;
                StringBuilder sb = new StringBuilder("FileImage(filePath=");
                sb.append(str);
                sb.append(", aspectRation=");
                sb.append(f);
                sb.append(", height=");
                sc0.t(sb, i, ", width=", i2, ", iso639=");
                sb.append(str2);
                sb.append(", voteAverage=");
                sb.append(f2);
                sb.append(", voteCount=");
                sb.append(num);
                sb.append(")");
                return sb.toString();
            }

            public /* synthetic */ FileImage(String str, float f, int i, int i2, String str2, Float f2, Integer num, int i3, tp0 tp0Var) {
                this(str, f, i, i2, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : f2, (i3 & 64) != 0 ? null : num);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Keyword {
        private final int id;
        private final String name;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum KeywordId {
            ANIME(210024),
            BASED_ON_ANIME(222243);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            KeywordId(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        public Keyword(int i, String str) {
            xv1.f(str, "name");
            this.id = i;
            this.name = str;
        }

        public static /* synthetic */ Keyword copy$default(Keyword keyword, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = keyword.id;
            }
            if ((i2 & 2) != 0) {
                str = keyword.name;
            }
            return keyword.copy(i, str);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final Keyword copy(int i, String str) {
            xv1.f(str, "name");
            return new Keyword(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Keyword)) {
                return false;
            }
            Keyword keyword = (Keyword) obj;
            return this.id == keyword.id && xv1.a(this.name, keyword.name);
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode() + (Integer.hashCode(this.id) * 31);
        }

        public String toString() {
            return "Keyword(id=" + this.id + ", name=" + this.name + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Movie extends MultiItem {

        @ls3("adult")
        private final boolean adult;

        @ls3("backdrop_path")
        private final String backdropPath;

        @ls3("genre_ids")
        private final List<Integer> genresIds;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("original_language")
        private final String originalLanguage;

        @ls3("original_title")
        private final String originalTitle;

        @ls3("overview")
        private final String overview;

        @ls3("popularity")
        private final float popularity;

        @ls3("poster_path")
        private final String posterPath;

        @ls3("release_date")
        private final String releaseDate;

        @ls3("title")
        private final String title;

        @ls3("video")
        private final boolean video;

        @ls3("vote_average")
        private final float voteAverage;

        @ls3("vote_count")
        private final int voteCount;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Country {

            @ls3("iso_3166_1")
            private final String iso3166;
            private final String name;

            public Country(String str, String str2) {
                xv1.f(str, "iso3166");
                xv1.f(str2, "name");
                this.iso3166 = str;
                this.name = str2;
            }

            public static /* synthetic */ Country copy$default(Country country, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = country.iso3166;
                }
                if ((i & 2) != 0) {
                    str2 = country.name;
                }
                return country.copy(str, str2);
            }

            public final String component1() {
                return this.iso3166;
            }

            public final String component2() {
                return this.name;
            }

            public final Country copy(String str, String str2) {
                xv1.f(str, "iso3166");
                xv1.f(str2, "name");
                return new Country(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Country)) {
                    return false;
                }
                Country country = (Country) obj;
                return xv1.a(this.iso3166, country.iso3166) && xv1.a(this.name, country.name);
            }

            public final String getIso3166() {
                return this.iso3166;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                return this.name.hashCode() + (this.iso3166.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("Country(iso3166=", this.iso3166, ", name=", this.name, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ReleaseDates {

            @ls3("iso_3166_1")
            private final String iso3166;

            @ls3("release_dates")
            private final List<ReleaseDate> releaseDates;

            public ReleaseDates(String str, List<ReleaseDate> list) {
                xv1.f(str, "iso3166");
                xv1.f(list, "releaseDates");
                this.iso3166 = str;
                this.releaseDates = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ReleaseDates copy$default(ReleaseDates releaseDates, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = releaseDates.iso3166;
                }
                if ((i & 2) != 0) {
                    list = releaseDates.releaseDates;
                }
                return releaseDates.copy(str, list);
            }

            public final String component1() {
                return this.iso3166;
            }

            public final List<ReleaseDate> component2() {
                return this.releaseDates;
            }

            public final ReleaseDates copy(String str, List<ReleaseDate> list) {
                xv1.f(str, "iso3166");
                xv1.f(list, "releaseDates");
                return new ReleaseDates(str, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ReleaseDates)) {
                    return false;
                }
                ReleaseDates releaseDates = (ReleaseDates) obj;
                return xv1.a(this.iso3166, releaseDates.iso3166) && xv1.a(this.releaseDates, releaseDates.releaseDates);
            }

            public final String getIso3166() {
                return this.iso3166;
            }

            public final List<ReleaseDate> getReleaseDates() {
                return this.releaseDates;
            }

            public int hashCode() {
                return this.releaseDates.hashCode() + (this.iso3166.hashCode() * 31);
            }

            public String toString() {
                return "ReleaseDates(iso3166=" + this.iso3166 + ", releaseDates=" + this.releaseDates + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum ReleaseType {
            PREMIERE(1),
            THEATRICAL_LIMITED(2),
            THEATRICAL(3),
            DIGITAL(4),
            PHYSICAL(5),
            TV(6);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int value;

            ReleaseType(int i) {
                this.value = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Status {
            RUMORED("Rumored"),
            PLANNED("Planned"),
            IN_PRODUCTION("In Production"),
            POST_PRODUCTION("Post Production"),
            RELEASED("Released"),
            CANCELED("Canceled");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            Status(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Movie(String str, boolean z, String str2, String str3, List list, int i, String str4, String str5, String str6, String str7, float f, int i2, boolean z2, float f2, int i3, tp0 tp0Var) {
            this(str, (i3 & 2) != 0 ? false : z, str2, (i3 & 8) != 0 ? null : str3, list, i, str4, str5, str6, str7, f, i2, z2, f2);
        }

        public final String component1() {
            return this.posterPath;
        }

        public final String component10() {
            return this.backdropPath;
        }

        public final float component11() {
            return this.popularity;
        }

        public final int component12() {
            return this.voteCount;
        }

        public final boolean component13() {
            return this.video;
        }

        public final float component14() {
            return this.voteAverage;
        }

        public final boolean component2() {
            return this.adult;
        }

        public final String component3() {
            return this.overview;
        }

        public final String component4() {
            return this.releaseDate;
        }

        public final List<Integer> component5() {
            return this.genresIds;
        }

        public final int component6() {
            return this.id;
        }

        public final String component7() {
            return this.originalTitle;
        }

        public final String component8() {
            return this.originalLanguage;
        }

        public final String component9() {
            return this.title;
        }

        public final Movie copy(String str, boolean z, String str2, String str3, List<Integer> list, int i, String str4, String str5, String str6, String str7, float f, int i2, boolean z2, float f2) {
            xv1.f(str2, "overview");
            xv1.f(list, "genresIds");
            xv1.f(str4, "originalTitle");
            xv1.f(str5, "originalLanguage");
            xv1.f(str6, "title");
            return new Movie(str, z, str2, str3, list, i, str4, str5, str6, str7, f, i2, z2, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Movie)) {
                return false;
            }
            Movie movie = (Movie) obj;
            return xv1.a(this.posterPath, movie.posterPath) && this.adult == movie.adult && xv1.a(this.overview, movie.overview) && xv1.a(this.releaseDate, movie.releaseDate) && xv1.a(this.genresIds, movie.genresIds) && this.id == movie.id && xv1.a(this.originalTitle, movie.originalTitle) && xv1.a(this.originalLanguage, movie.originalLanguage) && xv1.a(this.title, movie.title) && xv1.a(this.backdropPath, movie.backdropPath) && Float.compare(this.popularity, movie.popularity) == 0 && this.voteCount == movie.voteCount && this.video == movie.video && Float.compare(this.voteAverage, movie.voteAverage) == 0;
        }

        public final boolean getAdult() {
            return this.adult;
        }

        public final String getBackdropPath() {
            return this.backdropPath;
        }

        public final List<Integer> getGenresIds() {
            return this.genresIds;
        }

        public final int getId() {
            return this.id;
        }

        public final String getOriginalLanguage() {
            return this.originalLanguage;
        }

        public final String getOriginalTitle() {
            return this.originalTitle;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final float getPopularity() {
            return this.popularity;
        }

        public final String getPosterPath() {
            return this.posterPath;
        }

        public final String getReleaseDate() {
            return this.releaseDate;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getVideo() {
            return this.video;
        }

        public final float getVoteAverage() {
            return this.voteAverage;
        }

        public final int getVoteCount() {
            return this.voteCount;
        }

        public int hashCode() {
            String str = this.posterPath;
            int iC = sc0.c(cd2.g((str == null ? 0 : str.hashCode()) * 31, 31, this.adult), 31, this.overview);
            String str2 = this.releaseDate;
            int iC2 = sc0.c(sc0.c(sc0.c(cd2.e(this.id, cd2.i(this.genresIds, (iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.originalTitle), 31, this.originalLanguage), 31, this.title);
            String str3 = this.backdropPath;
            return Float.hashCode(this.voteAverage) + cd2.g(cd2.e(this.voteCount, (Float.hashCode(this.popularity) + ((iC2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31, 31), 31, this.video);
        }

        public String toString() {
            String str = this.posterPath;
            boolean z = this.adult;
            String str2 = this.overview;
            String str3 = this.releaseDate;
            List<Integer> list = this.genresIds;
            int i = this.id;
            String str4 = this.originalTitle;
            String str5 = this.originalLanguage;
            String str6 = this.title;
            String str7 = this.backdropPath;
            float f = this.popularity;
            int i2 = this.voteCount;
            boolean z2 = this.video;
            float f2 = this.voteAverage;
            StringBuilder sb = new StringBuilder("Movie(posterPath=");
            sb.append(str);
            sb.append(", adult=");
            sb.append(z);
            sb.append(", overview=");
            sc0.u(sb, str2, ", releaseDate=", str3, ", genresIds=");
            sb.append(list);
            sb.append(", id=");
            sb.append(i);
            sb.append(", originalTitle=");
            sc0.u(sb, str4, ", originalLanguage=", str5, ", title=");
            sc0.u(sb, str6, ", backdropPath=", str7, ", popularity=");
            sb.append(f);
            sb.append(", voteCount=");
            sb.append(i2);
            sb.append(", video=");
            sb.append(z2);
            sb.append(", voteAverage=");
            sb.append(f2);
            sb.append(")");
            return sb.toString();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Movie(String str, boolean z, String str2, String str3, List<Integer> list, int i, String str4, String str5, String str6, String str7, float f, int i2, boolean z2, float f2) {
            super(null);
            xv1.f(str2, "overview");
            xv1.f(list, "genresIds");
            xv1.f(str4, "originalTitle");
            xv1.f(str5, "originalLanguage");
            xv1.f(str6, "title");
            this.posterPath = str;
            this.adult = z;
            this.overview = str2;
            this.releaseDate = str3;
            this.genresIds = list;
            this.id = i;
            this.originalTitle = str4;
            this.originalLanguage = str5;
            this.title = str6;
            this.backdropPath = str7;
            this.popularity = f;
            this.voteCount = i2;
            this.video = z2;
            this.voteAverage = f2;
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ReleaseDate {
            private final String certification;

            @ls3("iso_639_1")
            private final String iso639;

            @ls3("release_date")
            private final String releaseDate;
            private final ReleaseType type;

            public ReleaseDate(String str, String str2, String str3, ReleaseType releaseType) {
                xv1.f(releaseType, "type");
                this.iso639 = str;
                this.releaseDate = str2;
                this.certification = str3;
                this.type = releaseType;
            }

            public static /* synthetic */ ReleaseDate copy$default(ReleaseDate releaseDate, String str, String str2, String str3, ReleaseType releaseType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = releaseDate.iso639;
                }
                if ((i & 2) != 0) {
                    str2 = releaseDate.releaseDate;
                }
                if ((i & 4) != 0) {
                    str3 = releaseDate.certification;
                }
                if ((i & 8) != 0) {
                    releaseType = releaseDate.type;
                }
                return releaseDate.copy(str, str2, str3, releaseType);
            }

            public final String component1() {
                return this.iso639;
            }

            public final String component2() {
                return this.releaseDate;
            }

            public final String component3() {
                return this.certification;
            }

            public final ReleaseType component4() {
                return this.type;
            }

            public final ReleaseDate copy(String str, String str2, String str3, ReleaseType releaseType) {
                xv1.f(releaseType, "type");
                return new ReleaseDate(str, str2, str3, releaseType);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ReleaseDate)) {
                    return false;
                }
                ReleaseDate releaseDate = (ReleaseDate) obj;
                return xv1.a(this.iso639, releaseDate.iso639) && xv1.a(this.releaseDate, releaseDate.releaseDate) && xv1.a(this.certification, releaseDate.certification) && this.type == releaseDate.type;
            }

            public final String getCertification() {
                return this.certification;
            }

            public final String getIso639() {
                return this.iso639;
            }

            public final String getReleaseDate() {
                return this.releaseDate;
            }

            public final ReleaseType getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.iso639;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.releaseDate;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.certification;
                return this.type.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
            }

            public String toString() {
                String str = this.iso639;
                String str2 = this.releaseDate;
                String str3 = this.certification;
                ReleaseType releaseType = this.type;
                StringBuilder sbT = t00.t("ReleaseDate(iso639=", str, ", releaseDate=", str2, ", certification=");
                sbT.append(str3);
                sbT.append(", type=");
                sbT.append(releaseType);
                sbT.append(")");
                return sbT.toString();
            }

            public /* synthetic */ ReleaseDate(String str, String str2, String str3, ReleaseType releaseType, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? null : str3, releaseType);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Detail {
            private final boolean adult;

            @ls3("backdrop_path")
            private final String backdropPath;
            private final long budget;

            @ls3("credits")
            private final Credits credits;

            @ls3("external_ids")
            private final ExternalIds externalIds;

            @ls3("genres")
            private final List<Genre> genres;
            private final String homepage;
            private final int id;

            @ls3("images")
            private final Images images;

            @ls3("imdb_id")
            private final String imdbId;

            @ls3("original_language")
            private final String originalLanguage;

            @ls3("original_title")
            private final String originalTitle;
            private final String overview;
            private final float popularity;

            @ls3("poster_path")
            private final String posterPath;

            @ls3("production_companies")
            private final List<Company> productionCompanies;

            @ls3("production_countries")
            private final List<Country> productionCountries;

            @ls3("recommendations")
            private final PageResult<MultiItem> recommendations;

            @ls3("release_date")
            private final String releaseDate;

            @ls3("release_dates")
            private final Result<ReleaseDates> releaseDates;
            private final long revenue;
            private final Integer runtime;
            private final Status status;
            private final String tagline;
            private final String title;
            private final boolean video;

            @ls3("videos")
            private final Result<Video> videos;

            @ls3("vote_average")
            private final float voteAverage;

            @ls3("vote_count")
            private final int voteCount;

            @ls3("watch/providers")
            private final WatchProviderResult watchProviders;

            public Detail(boolean z, String str, long j, List<Genre> list, String str2, int i, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, float f, int i2, ExternalIds externalIds, Status status, String str9, boolean z2, float f2, String str10, long j2, Result<ReleaseDates> result, List<Company> list2, List<Country> list3, WatchProviderResult watchProviderResult, Credits credits, Result<Video> result2, Images images, PageResult<MultiItem> pageResult) {
                xv1.f(list, "genres");
                xv1.f(str4, "title");
                xv1.f(str5, "originalTitle");
                xv1.f(str6, "originalLanguage");
                xv1.f(str7, "overview");
                xv1.f(status, "status");
                xv1.f(str9, "tagline");
                this.adult = z;
                this.backdropPath = str;
                this.budget = j;
                this.genres = list;
                this.homepage = str2;
                this.id = i;
                this.imdbId = str3;
                this.title = str4;
                this.runtime = num;
                this.originalTitle = str5;
                this.originalLanguage = str6;
                this.overview = str7;
                this.posterPath = str8;
                this.voteAverage = f;
                this.voteCount = i2;
                this.externalIds = externalIds;
                this.status = status;
                this.tagline = str9;
                this.video = z2;
                this.popularity = f2;
                this.releaseDate = str10;
                this.revenue = j2;
                this.releaseDates = result;
                this.productionCompanies = list2;
                this.productionCountries = list3;
                this.watchProviders = watchProviderResult;
                this.credits = credits;
                this.videos = result2;
                this.images = images;
                this.recommendations = pageResult;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Detail copy$default(Detail detail, boolean z, String str, long j, List list, String str2, int i, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, float f, int i2, ExternalIds externalIds, Status status, String str9, boolean z2, float f2, String str10, long j2, Result result, List list2, List list3, WatchProviderResult watchProviderResult, Credits credits, Result result2, Images images, PageResult pageResult, int i3, Object obj) {
                PageResult pageResult2;
                Images images2;
                boolean z3 = (i3 & 1) != 0 ? detail.adult : z;
                String str11 = (i3 & 2) != 0 ? detail.backdropPath : str;
                long j3 = (i3 & 4) != 0 ? detail.budget : j;
                List list4 = (i3 & 8) != 0 ? detail.genres : list;
                String str12 = (i3 & 16) != 0 ? detail.homepage : str2;
                int i4 = (i3 & 32) != 0 ? detail.id : i;
                String str13 = (i3 & 64) != 0 ? detail.imdbId : str3;
                String str14 = (i3 & 128) != 0 ? detail.title : str4;
                Integer num2 = (i3 & 256) != 0 ? detail.runtime : num;
                String str15 = (i3 & 512) != 0 ? detail.originalTitle : str5;
                String str16 = (i3 & 1024) != 0 ? detail.originalLanguage : str6;
                String str17 = (i3 & 2048) != 0 ? detail.overview : str7;
                String str18 = (i3 & 4096) != 0 ? detail.posterPath : str8;
                boolean z4 = z3;
                float f3 = (i3 & 8192) != 0 ? detail.voteAverage : f;
                int i5 = (i3 & 16384) != 0 ? detail.voteCount : i2;
                ExternalIds externalIds2 = (i3 & 32768) != 0 ? detail.externalIds : externalIds;
                Status status2 = (i3 & 65536) != 0 ? detail.status : status;
                String str19 = (i3 & 131072) != 0 ? detail.tagline : str9;
                boolean z5 = (i3 & 262144) != 0 ? detail.video : z2;
                float f4 = (i3 & 524288) != 0 ? detail.popularity : f2;
                String str20 = (i3 & 1048576) != 0 ? detail.releaseDate : str10;
                int i6 = i5;
                long j4 = (i3 & 2097152) != 0 ? detail.revenue : j2;
                Result result3 = (i3 & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0 ? detail.releaseDates : result;
                List list5 = (i3 & AccessibilityEventCompat.TYPE_VIEW_CONTEXT_CLICKED) != 0 ? detail.productionCompanies : list2;
                Result result4 = result3;
                List list6 = (i3 & AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT) != 0 ? detail.productionCountries : list3;
                WatchProviderResult watchProviderResult2 = (i3 & 33554432) != 0 ? detail.watchProviders : watchProviderResult;
                Credits credits2 = (i3 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? detail.credits : credits;
                Result result5 = (i3 & 134217728) != 0 ? detail.videos : result2;
                Images images3 = (i3 & 268435456) != 0 ? detail.images : images;
                if ((i3 & 536870912) != 0) {
                    images2 = images3;
                    pageResult2 = detail.recommendations;
                } else {
                    pageResult2 = pageResult;
                    images2 = images3;
                }
                return detail.copy(z4, str11, j3, list4, str12, i4, str13, str14, num2, str15, str16, str17, str18, f3, i6, externalIds2, status2, str19, z5, f4, str20, j4, result4, list5, list6, watchProviderResult2, credits2, result5, images2, pageResult2);
            }

            public final boolean component1() {
                return this.adult;
            }

            public final String component10() {
                return this.originalTitle;
            }

            public final String component11() {
                return this.originalLanguage;
            }

            public final String component12() {
                return this.overview;
            }

            public final String component13() {
                return this.posterPath;
            }

            public final float component14() {
                return this.voteAverage;
            }

            public final int component15() {
                return this.voteCount;
            }

            public final ExternalIds component16() {
                return this.externalIds;
            }

            public final Status component17() {
                return this.status;
            }

            public final String component18() {
                return this.tagline;
            }

            public final boolean component19() {
                return this.video;
            }

            public final String component2() {
                return this.backdropPath;
            }

            public final float component20() {
                return this.popularity;
            }

            public final String component21() {
                return this.releaseDate;
            }

            public final long component22() {
                return this.revenue;
            }

            public final Result<ReleaseDates> component23() {
                return this.releaseDates;
            }

            public final List<Company> component24() {
                return this.productionCompanies;
            }

            public final List<Country> component25() {
                return this.productionCountries;
            }

            public final WatchProviderResult component26() {
                return this.watchProviders;
            }

            public final Credits component27() {
                return this.credits;
            }

            public final Result<Video> component28() {
                return this.videos;
            }

            public final Images component29() {
                return this.images;
            }

            public final long component3() {
                return this.budget;
            }

            public final PageResult<MultiItem> component30() {
                return this.recommendations;
            }

            public final List<Genre> component4() {
                return this.genres;
            }

            public final String component5() {
                return this.homepage;
            }

            public final int component6() {
                return this.id;
            }

            public final String component7() {
                return this.imdbId;
            }

            public final String component8() {
                return this.title;
            }

            public final Integer component9() {
                return this.runtime;
            }

            public final Detail copy(boolean z, String str, long j, List<Genre> list, String str2, int i, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, float f, int i2, ExternalIds externalIds, Status status, String str9, boolean z2, float f2, String str10, long j2, Result<ReleaseDates> result, List<Company> list2, List<Country> list3, WatchProviderResult watchProviderResult, Credits credits, Result<Video> result2, Images images, PageResult<MultiItem> pageResult) {
                xv1.f(list, "genres");
                xv1.f(str4, "title");
                xv1.f(str5, "originalTitle");
                xv1.f(str6, "originalLanguage");
                xv1.f(str7, "overview");
                xv1.f(status, "status");
                xv1.f(str9, "tagline");
                return new Detail(z, str, j, list, str2, i, str3, str4, num, str5, str6, str7, str8, f, i2, externalIds, status, str9, z2, f2, str10, j2, result, list2, list3, watchProviderResult, credits, result2, images, pageResult);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Detail)) {
                    return false;
                }
                Detail detail = (Detail) obj;
                return this.adult == detail.adult && xv1.a(this.backdropPath, detail.backdropPath) && this.budget == detail.budget && xv1.a(this.genres, detail.genres) && xv1.a(this.homepage, detail.homepage) && this.id == detail.id && xv1.a(this.imdbId, detail.imdbId) && xv1.a(this.title, detail.title) && xv1.a(this.runtime, detail.runtime) && xv1.a(this.originalTitle, detail.originalTitle) && xv1.a(this.originalLanguage, detail.originalLanguage) && xv1.a(this.overview, detail.overview) && xv1.a(this.posterPath, detail.posterPath) && Float.compare(this.voteAverage, detail.voteAverage) == 0 && this.voteCount == detail.voteCount && xv1.a(this.externalIds, detail.externalIds) && this.status == detail.status && xv1.a(this.tagline, detail.tagline) && this.video == detail.video && Float.compare(this.popularity, detail.popularity) == 0 && xv1.a(this.releaseDate, detail.releaseDate) && this.revenue == detail.revenue && xv1.a(this.releaseDates, detail.releaseDates) && xv1.a(this.productionCompanies, detail.productionCompanies) && xv1.a(this.productionCountries, detail.productionCountries) && xv1.a(this.watchProviders, detail.watchProviders) && xv1.a(this.credits, detail.credits) && xv1.a(this.videos, detail.videos) && xv1.a(this.images, detail.images) && xv1.a(this.recommendations, detail.recommendations);
            }

            public final boolean getAdult() {
                return this.adult;
            }

            public final String getBackdropPath() {
                return this.backdropPath;
            }

            public final long getBudget() {
                return this.budget;
            }

            public final Credits getCredits() {
                return this.credits;
            }

            public final ExternalIds getExternalIds() {
                return this.externalIds;
            }

            public final List<Genre> getGenres() {
                return this.genres;
            }

            public final String getHomepage() {
                return this.homepage;
            }

            public final int getId() {
                return this.id;
            }

            public final Images getImages() {
                return this.images;
            }

            public final String getImdbId() {
                return this.imdbId;
            }

            public final String getOriginalLanguage() {
                return this.originalLanguage;
            }

            public final String getOriginalTitle() {
                return this.originalTitle;
            }

            public final String getOverview() {
                return this.overview;
            }

            public final float getPopularity() {
                return this.popularity;
            }

            public final String getPosterPath() {
                return this.posterPath;
            }

            public final List<Company> getProductionCompanies() {
                return this.productionCompanies;
            }

            public final List<Country> getProductionCountries() {
                return this.productionCountries;
            }

            public final PageResult<MultiItem> getRecommendations() {
                return this.recommendations;
            }

            public final String getReleaseDate() {
                return this.releaseDate;
            }

            public final Result<ReleaseDates> getReleaseDates() {
                return this.releaseDates;
            }

            public final long getRevenue() {
                return this.revenue;
            }

            public final Integer getRuntime() {
                return this.runtime;
            }

            public final Status getStatus() {
                return this.status;
            }

            public final String getTagline() {
                return this.tagline;
            }

            public final String getTitle() {
                return this.title;
            }

            public final boolean getVideo() {
                return this.video;
            }

            public final Result<Video> getVideos() {
                return this.videos;
            }

            public final float getVoteAverage() {
                return this.voteAverage;
            }

            public final int getVoteCount() {
                return this.voteCount;
            }

            public final WatchProviderResult getWatchProviders() {
                return this.watchProviders;
            }

            public int hashCode() {
                int iHashCode = Boolean.hashCode(this.adult) * 31;
                String str = this.backdropPath;
                int i = cd2.i(this.genres, cd2.h(this.budget, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
                String str2 = this.homepage;
                int iE = cd2.e(this.id, (i + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
                String str3 = this.imdbId;
                int iC = sc0.c((iE + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.title);
                Integer num = this.runtime;
                int iC2 = sc0.c(sc0.c(sc0.c((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.originalTitle), 31, this.originalLanguage), 31, this.overview);
                String str4 = this.posterPath;
                int iE2 = cd2.e(this.voteCount, (Float.hashCode(this.voteAverage) + ((iC2 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31, 31);
                ExternalIds externalIds = this.externalIds;
                int iHashCode2 = (Float.hashCode(this.popularity) + cd2.g(sc0.c((this.status.hashCode() + ((iE2 + (externalIds == null ? 0 : externalIds.hashCode())) * 31)) * 31, 31, this.tagline), 31, this.video)) * 31;
                String str5 = this.releaseDate;
                int iH = cd2.h(this.revenue, (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
                Result<ReleaseDates> result = this.releaseDates;
                int iHashCode3 = (iH + (result == null ? 0 : result.hashCode())) * 31;
                List<Company> list = this.productionCompanies;
                int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                List<Country> list2 = this.productionCountries;
                int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
                WatchProviderResult watchProviderResult = this.watchProviders;
                int iHashCode6 = (iHashCode5 + (watchProviderResult == null ? 0 : watchProviderResult.hashCode())) * 31;
                Credits credits = this.credits;
                int iHashCode7 = (iHashCode6 + (credits == null ? 0 : credits.hashCode())) * 31;
                Result<Video> result2 = this.videos;
                int iHashCode8 = (iHashCode7 + (result2 == null ? 0 : result2.hashCode())) * 31;
                Images images = this.images;
                int iHashCode9 = (iHashCode8 + (images == null ? 0 : images.hashCode())) * 31;
                PageResult<MultiItem> pageResult = this.recommendations;
                return iHashCode9 + (pageResult != null ? pageResult.hashCode() : 0);
            }

            public String toString() {
                boolean z = this.adult;
                String str = this.backdropPath;
                long j = this.budget;
                List<Genre> list = this.genres;
                String str2 = this.homepage;
                int i = this.id;
                String str3 = this.imdbId;
                String str4 = this.title;
                Integer num = this.runtime;
                String str5 = this.originalTitle;
                String str6 = this.originalLanguage;
                String str7 = this.overview;
                String str8 = this.posterPath;
                float f = this.voteAverage;
                int i2 = this.voteCount;
                ExternalIds externalIds = this.externalIds;
                Status status = this.status;
                String str9 = this.tagline;
                boolean z2 = this.video;
                float f2 = this.popularity;
                String str10 = this.releaseDate;
                long j2 = this.revenue;
                Result<ReleaseDates> result = this.releaseDates;
                List<Company> list2 = this.productionCompanies;
                List<Country> list3 = this.productionCountries;
                WatchProviderResult watchProviderResult = this.watchProviders;
                Credits credits = this.credits;
                Result<Video> result2 = this.videos;
                Images images = this.images;
                PageResult<MultiItem> pageResult = this.recommendations;
                StringBuilder sb = new StringBuilder("Detail(adult=");
                sb.append(z);
                sb.append(", backdropPath=");
                sb.append(str);
                sb.append(", budget=");
                sb.append(j);
                sb.append(", genres=");
                sb.append(list);
                sb.append(", homepage=");
                sb.append(str2);
                sb.append(", id=");
                sb.append(i);
                sc0.u(sb, ", imdbId=", str3, ", title=", str4);
                sb.append(", runtime=");
                sb.append(num);
                sb.append(", originalTitle=");
                sb.append(str5);
                sc0.u(sb, ", originalLanguage=", str6, ", overview=", str7);
                sb.append(", posterPath=");
                sb.append(str8);
                sb.append(", voteAverage=");
                sb.append(f);
                sb.append(", voteCount=");
                sb.append(i2);
                sb.append(", externalIds=");
                sb.append(externalIds);
                sb.append(", status=");
                sb.append(status);
                sb.append(", tagline=");
                sb.append(str9);
                sb.append(", video=");
                sb.append(z2);
                sb.append(", popularity=");
                sb.append(f2);
                sb.append(", releaseDate=");
                sb.append(str10);
                sb.append(", revenue=");
                sb.append(j2);
                sb.append(", releaseDates=");
                sb.append(result);
                sb.append(", productionCompanies=");
                sb.append(list2);
                sb.append(", productionCountries=");
                sb.append(list3);
                sb.append(", watchProviders=");
                sb.append(watchProviderResult);
                sb.append(", credits=");
                sb.append(credits);
                sb.append(", videos=");
                sb.append(result2);
                sb.append(", images=");
                sb.append(images);
                sb.append(", recommendations=");
                sb.append(pageResult);
                sb.append(")");
                return sb.toString();
            }

            public /* synthetic */ Detail(boolean z, String str, long j, List list, String str2, int i, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, float f, int i2, ExternalIds externalIds, Status status, String str9, boolean z2, float f2, String str10, long j2, Result result, List list2, List list3, WatchProviderResult watchProviderResult, Credits credits, Result result2, Images images, PageResult pageResult, int i3, tp0 tp0Var) {
                this(z, str, j, list, (i3 & 16) != 0 ? null : str2, i, (i3 & 64) != 0 ? null : str3, str4, (i3 & 256) != 0 ? null : num, str5, str6, str7, str8, f, i2, (32768 & i3) != 0 ? null : externalIds, status, str9, z2, f2, str10, j2, (4194304 & i3) != 0 ? null : result, (8388608 & i3) != 0 ? null : list2, (16777216 & i3) != 0 ? null : list3, (33554432 & i3) != 0 ? null : watchProviderResult, (67108864 & i3) != 0 ? null : credits, (134217728 & i3) != 0 ? null : result2, (268435456 & i3) != 0 ? null : images, (i3 & 536870912) != 0 ? null : pageResult);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Movies {
        public static final Movies INSTANCE = new Movies();

        private Movies() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object details$default(Movies movies, int i, List list, String str, qj0 qj0Var, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                list = null;
            }
            if ((i2 & 4) != 0) {
                str = null;
            }
            return movies.details(i, list, str, qj0Var);
        }

        public final Object details(int i, List<? extends Params.AppendToResponse.Movie> list, String str, qj0<? super Movie.Detail> qj0Var) {
            return TMDb3.service.getMovieDetails(i, ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.APPEND_TO_RESPONSE, list != null ? ic0.a0(list, ",", null, null, TMDb3$Movies$details$params$1.INSTANCE, 30) : null), new qw2(Params.Key.LANGUAGE, str))), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static abstract class MultiItem {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Deserializer implements hy1 {
            @Override // defpackage.hy1
            public MultiItem deserialize(ky1 ky1Var, Type type, gy1 gy1Var) {
                bz1 bz1VarH = ky1Var != null ? ky1Var.h() : null;
                if (bz1VarH == null) {
                    bz1VarH = new bz1();
                }
                ky1 ky1VarQ = bz1VarH.q("media_type");
                String strL = ky1VarQ != null ? ky1VarQ.l() : null;
                if (strL == null) {
                    strL = "";
                }
                int iHashCode = strL.hashCode();
                if (iHashCode != -991716523) {
                    if (iHashCode != 3714) {
                        if (iHashCode == 104087344 && strL.equals("movie")) {
                            return (MultiItem) new jj().b(ky1Var, Movie.class);
                        }
                    } else if (strL.equals("tv")) {
                        return (MultiItem) new jj().b(ky1Var, Tv.class);
                    }
                } else if (strL.equals("person")) {
                    return (MultiItem) new jj().b(ky1Var, Person.class);
                }
                return null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum MediaType {
            MOVIE,
            PERSON,
            TV;

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());

            public static h41 getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ MultiItem(tp0 tp0Var) {
            this();
        }

        private MultiItem() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class People {
        public static final People INSTANCE = new People();

        private People() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object details$default(People people, int i, List list, String str, qj0 qj0Var, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                list = null;
            }
            if ((i2 & 4) != 0) {
                str = null;
            }
            return people.details(i, list, str, qj0Var);
        }

        public final Object details(int i, List<? extends Params.AppendToResponse.Person> list, String str, qj0<? super Person.Detail> qj0Var) {
            return TMDb3.service.getPersonDetails(i, ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.APPEND_TO_RESPONSE, list != null ? ic0.a0(list, ",", null, null, TMDb3$People$details$params$1.INSTANCE, 30) : null), new qw2(Params.Key.LANGUAGE, str))), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Person extends MultiItem {

        @ls3("adult")
        private final boolean adult;

        @ls3("gender")
        private final Gender gender;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("known_for_department")
        private final Department knownForDepartment;

        @ls3("name")
        private final String name;

        @ls3("popularity")
        private final float popularity;

        @ls3("profile_path")
        private final String profilePath;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Credits<T> {

            @ls3("cast")
            private final List<T> cast;

            @ls3("crew")
            private final List<T> crew;

            /* JADX WARN: Multi-variable type inference failed */
            public Credits(List<? extends T> list, List<? extends T> list2) {
                xv1.f(list, "cast");
                xv1.f(list2, "crew");
                this.cast = list;
                this.crew = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Credits copy$default(Credits credits, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = credits.cast;
                }
                if ((i & 2) != 0) {
                    list2 = credits.crew;
                }
                return credits.copy(list, list2);
            }

            public final List<T> component1() {
                return this.cast;
            }

            public final List<T> component2() {
                return this.crew;
            }

            public final Credits<T> copy(List<? extends T> list, List<? extends T> list2) {
                xv1.f(list, "cast");
                xv1.f(list2, "crew");
                return new Credits<>(list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Credits)) {
                    return false;
                }
                Credits credits = (Credits) obj;
                return xv1.a(this.cast, credits.cast) && xv1.a(this.crew, credits.crew);
            }

            public final List<T> getCast() {
                return this.cast;
            }

            public final List<T> getCrew() {
                return this.crew;
            }

            public int hashCode() {
                return this.crew.hashCode() + (this.cast.hashCode() * 31);
            }

            public String toString() {
                return "Credits(cast=" + this.cast + ", crew=" + this.crew + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Department {
            ACTING("Acting"),
            WRITING("Writing"),
            SOUND("Sound"),
            PRODUCTION("Production"),
            ART("Art"),
            DIRECTING("Directing"),
            CREATOR("Creator"),
            COSTUME_AND_MAKEUP("Costume & Make-Up"),
            CAMERA("Camera"),
            VISUAL_EFFECTS("Visual Effects"),
            LIGHTING("Lighting"),
            EDITING("Editing"),
            ACTORS("Actors"),
            CREW("Crew");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            Department(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Gender {
            UNKNOWN(0),
            FEMALE(1),
            MALE(2),
            NON_BINARY(3);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int value;

            Gender(int i) {
                this.value = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Job {

            @ls3("credit_id")
            private final String creditId;

            @ls3("episode_count")
            private final int episodeCount;

            @ls3("job")
            private final String job;

            public Job(String str, String str2, int i) {
                xv1.f(str, "creditId");
                xv1.f(str2, "job");
                this.creditId = str;
                this.job = str2;
                this.episodeCount = i;
            }

            public static /* synthetic */ Job copy$default(Job job, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = job.creditId;
                }
                if ((i2 & 2) != 0) {
                    str2 = job.job;
                }
                if ((i2 & 4) != 0) {
                    i = job.episodeCount;
                }
                return job.copy(str, str2, i);
            }

            public final String component1() {
                return this.creditId;
            }

            public final String component2() {
                return this.job;
            }

            public final int component3() {
                return this.episodeCount;
            }

            public final Job copy(String str, String str2, int i) {
                xv1.f(str, "creditId");
                xv1.f(str2, "job");
                return new Job(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Job)) {
                    return false;
                }
                Job job = (Job) obj;
                return xv1.a(this.creditId, job.creditId) && xv1.a(this.job, job.job) && this.episodeCount == job.episodeCount;
            }

            public final String getCreditId() {
                return this.creditId;
            }

            public final int getEpisodeCount() {
                return this.episodeCount;
            }

            public final String getJob() {
                return this.job;
            }

            public int hashCode() {
                return Integer.hashCode(this.episodeCount) + sc0.c(this.creditId.hashCode() * 31, 31, this.job);
            }

            public String toString() {
                String str = this.creditId;
                String str2 = this.job;
                return sc0.h(t00.t("Job(creditId=", str, ", job=", str2, ", episodeCount="), this.episodeCount, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Role {

            @ls3("character")
            private final String character;

            @ls3("credit_id")
            private final String creditId;

            @ls3("episode_count")
            private final int episodeCount;

            public Role(String str, String str2, int i) {
                xv1.f(str, "creditId");
                xv1.f(str2, "character");
                this.creditId = str;
                this.character = str2;
                this.episodeCount = i;
            }

            public static /* synthetic */ Role copy$default(Role role, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = role.creditId;
                }
                if ((i2 & 2) != 0) {
                    str2 = role.character;
                }
                if ((i2 & 4) != 0) {
                    i = role.episodeCount;
                }
                return role.copy(str, str2, i);
            }

            public final String component1() {
                return this.creditId;
            }

            public final String component2() {
                return this.character;
            }

            public final int component3() {
                return this.episodeCount;
            }

            public final Role copy(String str, String str2, int i) {
                xv1.f(str, "creditId");
                xv1.f(str2, "character");
                return new Role(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Role)) {
                    return false;
                }
                Role role = (Role) obj;
                return xv1.a(this.creditId, role.creditId) && xv1.a(this.character, role.character) && this.episodeCount == role.episodeCount;
            }

            public final String getCharacter() {
                return this.character;
            }

            public final String getCreditId() {
                return this.creditId;
            }

            public final int getEpisodeCount() {
                return this.episodeCount;
            }

            public int hashCode() {
                return Integer.hashCode(this.episodeCount) + sc0.c(this.creditId.hashCode() * 31, 31, this.character);
            }

            public String toString() {
                String str = this.creditId;
                String str2 = this.character;
                return sc0.h(t00.t("Role(creditId=", str, ", character=", str2, ", episodeCount="), this.episodeCount, ")");
            }
        }

        public /* synthetic */ Person(boolean z, Gender gender, int i, Department department, String str, String str2, float f, int i2, tp0 tp0Var) {
            this(z, gender, i, (i2 & 8) != 0 ? null : department, str, (i2 & 32) != 0 ? null : str2, f);
        }

        public static /* synthetic */ Person copy$default(Person person, boolean z, Gender gender, int i, Department department, String str, String str2, float f, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = person.adult;
            }
            if ((i2 & 2) != 0) {
                gender = person.gender;
            }
            if ((i2 & 4) != 0) {
                i = person.id;
            }
            if ((i2 & 8) != 0) {
                department = person.knownForDepartment;
            }
            if ((i2 & 16) != 0) {
                str = person.name;
            }
            if ((i2 & 32) != 0) {
                str2 = person.profilePath;
            }
            if ((i2 & 64) != 0) {
                f = person.popularity;
            }
            String str3 = str2;
            float f2 = f;
            String str4 = str;
            int i3 = i;
            return person.copy(z, gender, i3, department, str4, str3, f2);
        }

        public final boolean component1() {
            return this.adult;
        }

        public final Gender component2() {
            return this.gender;
        }

        public final int component3() {
            return this.id;
        }

        public final Department component4() {
            return this.knownForDepartment;
        }

        public final String component5() {
            return this.name;
        }

        public final String component6() {
            return this.profilePath;
        }

        public final float component7() {
            return this.popularity;
        }

        public final Person copy(boolean z, Gender gender, int i, Department department, String str, String str2, float f) {
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            return new Person(z, gender, i, department, str, str2, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Person)) {
                return false;
            }
            Person person = (Person) obj;
            return this.adult == person.adult && this.gender == person.gender && this.id == person.id && this.knownForDepartment == person.knownForDepartment && xv1.a(this.name, person.name) && xv1.a(this.profilePath, person.profilePath) && Float.compare(this.popularity, person.popularity) == 0;
        }

        public final boolean getAdult() {
            return this.adult;
        }

        public final Gender getGender() {
            return this.gender;
        }

        public final int getId() {
            return this.id;
        }

        public final Department getKnownForDepartment() {
            return this.knownForDepartment;
        }

        public final String getName() {
            return this.name;
        }

        public final float getPopularity() {
            return this.popularity;
        }

        public final String getProfilePath() {
            return this.profilePath;
        }

        public int hashCode() {
            int iE = cd2.e(this.id, (this.gender.hashCode() + (Boolean.hashCode(this.adult) * 31)) * 31, 31);
            Department department = this.knownForDepartment;
            int iC = sc0.c((iE + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
            String str = this.profilePath;
            return Float.hashCode(this.popularity) + ((iC + (str != null ? str.hashCode() : 0)) * 31);
        }

        public String toString() {
            boolean z = this.adult;
            Gender gender = this.gender;
            int i = this.id;
            Department department = this.knownForDepartment;
            String str = this.name;
            String str2 = this.profilePath;
            float f = this.popularity;
            StringBuilder sb = new StringBuilder("Person(adult=");
            sb.append(z);
            sb.append(", gender=");
            sb.append(gender);
            sb.append(", id=");
            sb.append(i);
            sb.append(", knownForDepartment=");
            sb.append(department);
            sb.append(", name=");
            sc0.u(sb, str, ", profilePath=", str2, ", popularity=");
            sb.append(f);
            sb.append(")");
            return sb.toString();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Person(boolean z, Gender gender, int i, Department department, String str, String str2, float f) {
            super(null);
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            this.adult = z;
            this.gender = gender;
            this.id = i;
            this.knownForDepartment = department;
            this.name = str;
            this.profilePath = str2;
            this.popularity = f;
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public interface Credit {

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Movie implements Credit {

                @ls3("adult")
                private final boolean adult;

                @ls3("backdrop_path")
                private final String backdropPath;

                @ls3("character")
                private final String character;

                @ls3("credit_id")
                private final String creditId;

                @ls3("department")
                private final Department department;

                @ls3("genre_ids")
                private final List<Integer> genreIds;

                @ls3(TranslateLanguage.INDONESIAN)
                private final int id;

                @ls3("job")
                private final String job;

                @ls3("order")
                private final Integer order;

                @ls3("original_language")
                private final String originalLanguage;

                @ls3("original_title")
                private final String originalTitle;

                @ls3("overview")
                private final String overview;

                @ls3("popularity")
                private final float popularity;

                @ls3("poster_path")
                private final String posterPath;

                @ls3("release_date")
                private final String releaseDate;

                @ls3("title")
                private final String title;

                @ls3("video")
                private final boolean video;

                @ls3("vote_average")
                private final float voteAverage;

                @ls3("vote_count")
                private final int voteCount;

                public Movie(String str, boolean z, String str2, String str3, List<Integer> list, int i, String str4, String str5, String str6, String str7, float f, boolean z2, float f2, int i2, String str8, String str9, Integer num, Department department, String str10) {
                    xv1.f(str2, "overview");
                    xv1.f(list, "genreIds");
                    xv1.f(str5, "originalLanguage");
                    this.posterPath = str;
                    this.adult = z;
                    this.overview = str2;
                    this.releaseDate = str3;
                    this.genreIds = list;
                    this.id = i;
                    this.originalTitle = str4;
                    this.originalLanguage = str5;
                    this.title = str6;
                    this.backdropPath = str7;
                    this.popularity = f;
                    this.video = z2;
                    this.voteAverage = f2;
                    this.voteCount = i2;
                    this.character = str8;
                    this.creditId = str9;
                    this.order = num;
                    this.department = department;
                    this.job = str10;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Movie copy$default(Movie movie, String str, boolean z, String str2, String str3, List list, int i, String str4, String str5, String str6, String str7, float f, boolean z2, float f2, int i2, String str8, String str9, Integer num, Department department, String str10, int i3, Object obj) {
                    String str11;
                    Department department2;
                    String str12 = (i3 & 1) != 0 ? movie.posterPath : str;
                    boolean z3 = (i3 & 2) != 0 ? movie.adult : z;
                    String str13 = (i3 & 4) != 0 ? movie.overview : str2;
                    String str14 = (i3 & 8) != 0 ? movie.releaseDate : str3;
                    List list2 = (i3 & 16) != 0 ? movie.genreIds : list;
                    int i4 = (i3 & 32) != 0 ? movie.id : i;
                    String str15 = (i3 & 64) != 0 ? movie.originalTitle : str4;
                    String str16 = (i3 & 128) != 0 ? movie.originalLanguage : str5;
                    String str17 = (i3 & 256) != 0 ? movie.title : str6;
                    String str18 = (i3 & 512) != 0 ? movie.backdropPath : str7;
                    float f3 = (i3 & 1024) != 0 ? movie.popularity : f;
                    boolean z4 = (i3 & 2048) != 0 ? movie.video : z2;
                    float f4 = (i3 & 4096) != 0 ? movie.voteAverage : f2;
                    int i5 = (i3 & 8192) != 0 ? movie.voteCount : i2;
                    String str19 = str12;
                    String str20 = (i3 & 16384) != 0 ? movie.character : str8;
                    String str21 = (i3 & 32768) != 0 ? movie.creditId : str9;
                    Integer num2 = (i3 & 65536) != 0 ? movie.order : num;
                    Department department3 = (i3 & 131072) != 0 ? movie.department : department;
                    if ((i3 & 262144) != 0) {
                        department2 = department3;
                        str11 = movie.job;
                    } else {
                        str11 = str10;
                        department2 = department3;
                    }
                    return movie.copy(str19, z3, str13, str14, list2, i4, str15, str16, str17, str18, f3, z4, f4, i5, str20, str21, num2, department2, str11);
                }

                public final String component1() {
                    return this.posterPath;
                }

                public final String component10() {
                    return this.backdropPath;
                }

                public final float component11() {
                    return this.popularity;
                }

                public final boolean component12() {
                    return this.video;
                }

                public final float component13() {
                    return this.voteAverage;
                }

                public final int component14() {
                    return this.voteCount;
                }

                public final String component15() {
                    return this.character;
                }

                public final String component16() {
                    return this.creditId;
                }

                public final Integer component17() {
                    return this.order;
                }

                public final Department component18() {
                    return this.department;
                }

                public final String component19() {
                    return this.job;
                }

                public final boolean component2() {
                    return this.adult;
                }

                public final String component3() {
                    return this.overview;
                }

                public final String component4() {
                    return this.releaseDate;
                }

                public final List<Integer> component5() {
                    return this.genreIds;
                }

                public final int component6() {
                    return this.id;
                }

                public final String component7() {
                    return this.originalTitle;
                }

                public final String component8() {
                    return this.originalLanguage;
                }

                public final String component9() {
                    return this.title;
                }

                public final Movie copy(String str, boolean z, String str2, String str3, List<Integer> list, int i, String str4, String str5, String str6, String str7, float f, boolean z2, float f2, int i2, String str8, String str9, Integer num, Department department, String str10) {
                    xv1.f(str2, "overview");
                    xv1.f(list, "genreIds");
                    xv1.f(str5, "originalLanguage");
                    return new Movie(str, z, str2, str3, list, i, str4, str5, str6, str7, f, z2, f2, i2, str8, str9, num, department, str10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Movie)) {
                        return false;
                    }
                    Movie movie = (Movie) obj;
                    return xv1.a(this.posterPath, movie.posterPath) && this.adult == movie.adult && xv1.a(this.overview, movie.overview) && xv1.a(this.releaseDate, movie.releaseDate) && xv1.a(this.genreIds, movie.genreIds) && this.id == movie.id && xv1.a(this.originalTitle, movie.originalTitle) && xv1.a(this.originalLanguage, movie.originalLanguage) && xv1.a(this.title, movie.title) && xv1.a(this.backdropPath, movie.backdropPath) && Float.compare(this.popularity, movie.popularity) == 0 && this.video == movie.video && Float.compare(this.voteAverage, movie.voteAverage) == 0 && this.voteCount == movie.voteCount && xv1.a(this.character, movie.character) && xv1.a(this.creditId, movie.creditId) && xv1.a(this.order, movie.order) && this.department == movie.department && xv1.a(this.job, movie.job);
                }

                public final boolean getAdult() {
                    return this.adult;
                }

                public final String getBackdropPath() {
                    return this.backdropPath;
                }

                public final String getCharacter() {
                    return this.character;
                }

                public final String getCreditId() {
                    return this.creditId;
                }

                public final Department getDepartment() {
                    return this.department;
                }

                public final List<Integer> getGenreIds() {
                    return this.genreIds;
                }

                public final int getId() {
                    return this.id;
                }

                public final String getJob() {
                    return this.job;
                }

                public final Integer getOrder() {
                    return this.order;
                }

                public final String getOriginalLanguage() {
                    return this.originalLanguage;
                }

                public final String getOriginalTitle() {
                    return this.originalTitle;
                }

                public final String getOverview() {
                    return this.overview;
                }

                public final float getPopularity() {
                    return this.popularity;
                }

                public final String getPosterPath() {
                    return this.posterPath;
                }

                public final String getReleaseDate() {
                    return this.releaseDate;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final boolean getVideo() {
                    return this.video;
                }

                public final float getVoteAverage() {
                    return this.voteAverage;
                }

                public final int getVoteCount() {
                    return this.voteCount;
                }

                public int hashCode() {
                    String str = this.posterPath;
                    int iC = sc0.c(cd2.g((str == null ? 0 : str.hashCode()) * 31, 31, this.adult), 31, this.overview);
                    String str2 = this.releaseDate;
                    int iE = cd2.e(this.id, cd2.i(this.genreIds, (iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
                    String str3 = this.originalTitle;
                    int iC2 = sc0.c((iE + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.originalLanguage);
                    String str4 = this.title;
                    int iHashCode = (iC2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.backdropPath;
                    int iE2 = cd2.e(this.voteCount, (Float.hashCode(this.voteAverage) + cd2.g((Float.hashCode(this.popularity) + ((iHashCode + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31, 31, this.video)) * 31, 31);
                    String str6 = this.character;
                    int iHashCode2 = (iE2 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.creditId;
                    int iHashCode3 = (iHashCode2 + (str7 == null ? 0 : str7.hashCode())) * 31;
                    Integer num = this.order;
                    int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                    Department department = this.department;
                    int iHashCode5 = (iHashCode4 + (department == null ? 0 : department.hashCode())) * 31;
                    String str8 = this.job;
                    return iHashCode5 + (str8 != null ? str8.hashCode() : 0);
                }

                public String toString() {
                    String str = this.posterPath;
                    boolean z = this.adult;
                    String str2 = this.overview;
                    String str3 = this.releaseDate;
                    List<Integer> list = this.genreIds;
                    int i = this.id;
                    String str4 = this.originalTitle;
                    String str5 = this.originalLanguage;
                    String str6 = this.title;
                    String str7 = this.backdropPath;
                    float f = this.popularity;
                    boolean z2 = this.video;
                    float f2 = this.voteAverage;
                    int i2 = this.voteCount;
                    String str8 = this.character;
                    String str9 = this.creditId;
                    Integer num = this.order;
                    Department department = this.department;
                    String str10 = this.job;
                    StringBuilder sb = new StringBuilder("Movie(posterPath=");
                    sb.append(str);
                    sb.append(", adult=");
                    sb.append(z);
                    sb.append(", overview=");
                    sc0.u(sb, str2, ", releaseDate=", str3, ", genreIds=");
                    sb.append(list);
                    sb.append(", id=");
                    sb.append(i);
                    sb.append(", originalTitle=");
                    sc0.u(sb, str4, ", originalLanguage=", str5, ", title=");
                    sc0.u(sb, str6, ", backdropPath=", str7, ", popularity=");
                    sb.append(f);
                    sb.append(", video=");
                    sb.append(z2);
                    sb.append(", voteAverage=");
                    sb.append(f2);
                    sb.append(", voteCount=");
                    sb.append(i2);
                    sb.append(", character=");
                    sc0.u(sb, str8, ", creditId=", str9, ", order=");
                    sb.append(num);
                    sb.append(", department=");
                    sb.append(department);
                    sb.append(", job=");
                    return sc0.i(sb, str10, ")");
                }

                public /* synthetic */ Movie(String str, boolean z, String str2, String str3, List list, int i, String str4, String str5, String str6, String str7, float f, boolean z2, float f2, int i2, String str8, String str9, Integer num, Department department, String str10, int i3, tp0 tp0Var) {
                    this(str, (i3 & 2) != 0 ? false : z, str2, (i3 & 8) != 0 ? null : str3, list, i, (i3 & 64) != 0 ? null : str4, str5, (i3 & 256) != 0 ? null : str6, str7, f, (i3 & 2048) != 0 ? false : z2, f2, i2, (i3 & 16384) != 0 ? null : str8, (32768 & i3) != 0 ? null : str9, (65536 & i3) != 0 ? null : num, (131072 & i3) != 0 ? null : department, (i3 & 262144) != 0 ? null : str10);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Tv implements Credit {

                @ls3("adult")
                private final boolean adult;

                @ls3("backdrop_path")
                private final String backdropPath;

                @ls3("character")
                private final String character;

                @ls3("credit_id")
                private final String creditId;

                @ls3("department")
                private final Department department;

                @ls3("first_air_date")
                private final String firstAirDate;

                @ls3("genre_ids")
                private final List<Integer> genreIds;

                @ls3(TranslateLanguage.INDONESIAN)
                private final int id;

                @ls3("job")
                private final String job;

                @ls3("name")
                private final String name;

                @ls3("order")
                private final Integer order;

                @ls3("origin_country")
                private final List<String> originCountry;

                @ls3("original_language")
                private final String originalLanguage;

                @ls3("original_name")
                private final String originalName;

                @ls3("overview")
                private final String overview;

                @ls3("popularity")
                private final Float popularity;

                @ls3("poster_path")
                private final String posterPath;

                @ls3("vote_average")
                private final float voteAverage;

                @ls3("vote_count")
                private final int voteCount;

                public Tv(String str, Float f, int i, boolean z, String str2, float f2, String str3, String str4, List<String> list, List<Integer> list2, String str5, int i2, String str6, String str7, String str8, String str9, Integer num, Department department, String str10) {
                    xv1.f(str3, "overview");
                    xv1.f(list, "originCountry");
                    xv1.f(list2, "genreIds");
                    xv1.f(str5, "originalLanguage");
                    this.posterPath = str;
                    this.popularity = f;
                    this.id = i;
                    this.adult = z;
                    this.backdropPath = str2;
                    this.voteAverage = f2;
                    this.overview = str3;
                    this.firstAirDate = str4;
                    this.originCountry = list;
                    this.genreIds = list2;
                    this.originalLanguage = str5;
                    this.voteCount = i2;
                    this.name = str6;
                    this.originalName = str7;
                    this.character = str8;
                    this.creditId = str9;
                    this.order = num;
                    this.department = department;
                    this.job = str10;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Tv copy$default(Tv tv, String str, Float f, int i, boolean z, String str2, float f2, String str3, String str4, List list, List list2, String str5, int i2, String str6, String str7, String str8, String str9, Integer num, Department department, String str10, int i3, Object obj) {
                    String str11;
                    Department department2;
                    String str12 = (i3 & 1) != 0 ? tv.posterPath : str;
                    Float f3 = (i3 & 2) != 0 ? tv.popularity : f;
                    int i4 = (i3 & 4) != 0 ? tv.id : i;
                    boolean z2 = (i3 & 8) != 0 ? tv.adult : z;
                    String str13 = (i3 & 16) != 0 ? tv.backdropPath : str2;
                    float f4 = (i3 & 32) != 0 ? tv.voteAverage : f2;
                    String str14 = (i3 & 64) != 0 ? tv.overview : str3;
                    String str15 = (i3 & 128) != 0 ? tv.firstAirDate : str4;
                    List list3 = (i3 & 256) != 0 ? tv.originCountry : list;
                    List list4 = (i3 & 512) != 0 ? tv.genreIds : list2;
                    String str16 = (i3 & 1024) != 0 ? tv.originalLanguage : str5;
                    int i5 = (i3 & 2048) != 0 ? tv.voteCount : i2;
                    String str17 = (i3 & 4096) != 0 ? tv.name : str6;
                    String str18 = (i3 & 8192) != 0 ? tv.originalName : str7;
                    String str19 = str12;
                    String str20 = (i3 & 16384) != 0 ? tv.character : str8;
                    String str21 = (i3 & 32768) != 0 ? tv.creditId : str9;
                    Integer num2 = (i3 & 65536) != 0 ? tv.order : num;
                    Department department3 = (i3 & 131072) != 0 ? tv.department : department;
                    if ((i3 & 262144) != 0) {
                        department2 = department3;
                        str11 = tv.job;
                    } else {
                        str11 = str10;
                        department2 = department3;
                    }
                    return tv.copy(str19, f3, i4, z2, str13, f4, str14, str15, list3, list4, str16, i5, str17, str18, str20, str21, num2, department2, str11);
                }

                public final String component1() {
                    return this.posterPath;
                }

                public final List<Integer> component10() {
                    return this.genreIds;
                }

                public final String component11() {
                    return this.originalLanguage;
                }

                public final int component12() {
                    return this.voteCount;
                }

                public final String component13() {
                    return this.name;
                }

                public final String component14() {
                    return this.originalName;
                }

                public final String component15() {
                    return this.character;
                }

                public final String component16() {
                    return this.creditId;
                }

                public final Integer component17() {
                    return this.order;
                }

                public final Department component18() {
                    return this.department;
                }

                public final String component19() {
                    return this.job;
                }

                public final Float component2() {
                    return this.popularity;
                }

                public final int component3() {
                    return this.id;
                }

                public final boolean component4() {
                    return this.adult;
                }

                public final String component5() {
                    return this.backdropPath;
                }

                public final float component6() {
                    return this.voteAverage;
                }

                public final String component7() {
                    return this.overview;
                }

                public final String component8() {
                    return this.firstAirDate;
                }

                public final List<String> component9() {
                    return this.originCountry;
                }

                public final Tv copy(String str, Float f, int i, boolean z, String str2, float f2, String str3, String str4, List<String> list, List<Integer> list2, String str5, int i2, String str6, String str7, String str8, String str9, Integer num, Department department, String str10) {
                    xv1.f(str3, "overview");
                    xv1.f(list, "originCountry");
                    xv1.f(list2, "genreIds");
                    xv1.f(str5, "originalLanguage");
                    return new Tv(str, f, i, z, str2, f2, str3, str4, list, list2, str5, i2, str6, str7, str8, str9, num, department, str10);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Tv)) {
                        return false;
                    }
                    Tv tv = (Tv) obj;
                    return xv1.a(this.posterPath, tv.posterPath) && xv1.a(this.popularity, tv.popularity) && this.id == tv.id && this.adult == tv.adult && xv1.a(this.backdropPath, tv.backdropPath) && Float.compare(this.voteAverage, tv.voteAverage) == 0 && xv1.a(this.overview, tv.overview) && xv1.a(this.firstAirDate, tv.firstAirDate) && xv1.a(this.originCountry, tv.originCountry) && xv1.a(this.genreIds, tv.genreIds) && xv1.a(this.originalLanguage, tv.originalLanguage) && this.voteCount == tv.voteCount && xv1.a(this.name, tv.name) && xv1.a(this.originalName, tv.originalName) && xv1.a(this.character, tv.character) && xv1.a(this.creditId, tv.creditId) && xv1.a(this.order, tv.order) && this.department == tv.department && xv1.a(this.job, tv.job);
                }

                public final boolean getAdult() {
                    return this.adult;
                }

                public final String getBackdropPath() {
                    return this.backdropPath;
                }

                public final String getCharacter() {
                    return this.character;
                }

                public final String getCreditId() {
                    return this.creditId;
                }

                public final Department getDepartment() {
                    return this.department;
                }

                public final String getFirstAirDate() {
                    return this.firstAirDate;
                }

                public final List<Integer> getGenreIds() {
                    return this.genreIds;
                }

                public final int getId() {
                    return this.id;
                }

                public final String getJob() {
                    return this.job;
                }

                public final String getName() {
                    return this.name;
                }

                public final Integer getOrder() {
                    return this.order;
                }

                public final List<String> getOriginCountry() {
                    return this.originCountry;
                }

                public final String getOriginalLanguage() {
                    return this.originalLanguage;
                }

                public final String getOriginalName() {
                    return this.originalName;
                }

                public final String getOverview() {
                    return this.overview;
                }

                public final Float getPopularity() {
                    return this.popularity;
                }

                public final String getPosterPath() {
                    return this.posterPath;
                }

                public final float getVoteAverage() {
                    return this.voteAverage;
                }

                public final int getVoteCount() {
                    return this.voteCount;
                }

                public int hashCode() {
                    String str = this.posterPath;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    Float f = this.popularity;
                    int iG = cd2.g(cd2.e(this.id, (iHashCode + (f == null ? 0 : f.hashCode())) * 31, 31), 31, this.adult);
                    String str2 = this.backdropPath;
                    int iC = sc0.c((Float.hashCode(this.voteAverage) + ((iG + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.overview);
                    String str3 = this.firstAirDate;
                    int iE = cd2.e(this.voteCount, sc0.c(cd2.i(this.genreIds, cd2.i(this.originCountry, (iC + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31, this.originalLanguage), 31);
                    String str4 = this.name;
                    int iHashCode2 = (iE + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.originalName;
                    int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.character;
                    int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.creditId;
                    int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
                    Integer num = this.order;
                    int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
                    Department department = this.department;
                    int iHashCode7 = (iHashCode6 + (department == null ? 0 : department.hashCode())) * 31;
                    String str8 = this.job;
                    return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
                }

                public String toString() {
                    String str = this.posterPath;
                    Float f = this.popularity;
                    int i = this.id;
                    boolean z = this.adult;
                    String str2 = this.backdropPath;
                    float f2 = this.voteAverage;
                    String str3 = this.overview;
                    String str4 = this.firstAirDate;
                    List<String> list = this.originCountry;
                    List<Integer> list2 = this.genreIds;
                    String str5 = this.originalLanguage;
                    int i2 = this.voteCount;
                    String str6 = this.name;
                    String str7 = this.originalName;
                    String str8 = this.character;
                    String str9 = this.creditId;
                    Integer num = this.order;
                    Department department = this.department;
                    String str10 = this.job;
                    StringBuilder sb = new StringBuilder("Tv(posterPath=");
                    sb.append(str);
                    sb.append(", popularity=");
                    sb.append(f);
                    sb.append(", id=");
                    sb.append(i);
                    sb.append(", adult=");
                    sb.append(z);
                    sb.append(", backdropPath=");
                    sb.append(str2);
                    sb.append(", voteAverage=");
                    sb.append(f2);
                    sb.append(", overview=");
                    sc0.u(sb, str3, ", firstAirDate=", str4, ", originCountry=");
                    sb.append(list);
                    sb.append(", genreIds=");
                    sb.append(list2);
                    sb.append(", originalLanguage=");
                    sb.append(str5);
                    sb.append(", voteCount=");
                    sb.append(i2);
                    sb.append(", name=");
                    sc0.u(sb, str6, ", originalName=", str7, ", character=");
                    sc0.u(sb, str8, ", creditId=", str9, ", order=");
                    sb.append(num);
                    sb.append(", department=");
                    sb.append(department);
                    sb.append(", job=");
                    return sc0.i(sb, str10, ")");
                }

                /* JADX WARN: Illegal instructions before constructor call */
                public /* synthetic */ Tv(String str, Float f, int i, boolean z, String str2, float f2, String str3, String str4, List list, List list2, String str5, int i2, String str6, String str7, String str8, String str9, Integer num, Department department, String str10, int i3, tp0 tp0Var) {
                    String str11 = (i3 & 1) != 0 ? null : str;
                    Float f3 = (i3 & 2) != 0 ? null : f;
                    boolean z2 = (i3 & 8) != 0 ? false : z;
                    String str12 = (i3 & 16) != 0 ? null : str2;
                    String str13 = (i3 & 128) != 0 ? null : str4;
                    int i4 = i3 & 256;
                    j21 j21Var = j21.R;
                    this(str11, f3, i, z2, str12, f2, str3, str13, i4 != 0 ? j21Var : list, (i3 & 512) != 0 ? j21Var : list2, str5, i2, (i3 & 4096) != 0 ? null : str6, (i3 & 8192) != 0 ? null : str7, (i3 & 16384) != 0 ? null : str8, (32768 & i3) != 0 ? null : str9, (65536 & i3) != 0 ? null : num, (131072 & i3) != 0 ? null : department, (i3 & 262144) != 0 ? null : str10);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Detail {

            @ls3("adult")
            private final boolean adult;

            @ls3("also_known_as")
            private final List<String> alsoKnownAs;

            @ls3("biography")
            private final String biography;

            @ls3("birthday")
            private final String birthday;

            @ls3("combined_credits")
            private final Credits<MultiItem> combinedCredits;

            @ls3("deathday")
            private final String deathday;

            @ls3("external_ids")
            private final ExternalIds externalIds;

            @ls3("gender")
            private final Gender gender;

            @ls3("homepage")
            private final String homepage;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("images")
            private final Images images;

            @ls3("imdb_id")
            private final String imdbId;

            @ls3("known_for_department")
            private final Department knownForDepartment;

            @ls3("movie_credits")
            private final Credits<Credit.Movie> movieCredits;

            @ls3("name")
            private final String name;

            @ls3("place_of_birth")
            private final String placeOfBirth;

            @ls3("popularity")
            private final Float popularity;

            @ls3("profile_path")
            private final String profilePath;

            @ls3("tv_credits")
            private final Credits<Credit.Tv> tvCredits;

            public Detail(boolean z, List<String> list, String str, String str2, String str3, Gender gender, String str4, int i, String str5, Department department, String str6, String str7, Float f, String str8, ExternalIds externalIds, Images images, Credits<MultiItem> credits, Credits<Credit.Movie> credits2, Credits<Credit.Tv> credits3) {
                xv1.f(list, "alsoKnownAs");
                xv1.f(str6, "name");
                this.adult = z;
                this.alsoKnownAs = list;
                this.biography = str;
                this.birthday = str2;
                this.deathday = str3;
                this.gender = gender;
                this.homepage = str4;
                this.id = i;
                this.imdbId = str5;
                this.knownForDepartment = department;
                this.name = str6;
                this.placeOfBirth = str7;
                this.popularity = f;
                this.profilePath = str8;
                this.externalIds = externalIds;
                this.images = images;
                this.combinedCredits = credits;
                this.movieCredits = credits2;
                this.tvCredits = credits3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Detail copy$default(Detail detail, boolean z, List list, String str, String str2, String str3, Gender gender, String str4, int i, String str5, Department department, String str6, String str7, Float f, String str8, ExternalIds externalIds, Images images, Credits credits, Credits credits2, Credits credits3, int i2, Object obj) {
                Credits credits4;
                Credits credits5;
                boolean z2 = (i2 & 1) != 0 ? detail.adult : z;
                List list2 = (i2 & 2) != 0 ? detail.alsoKnownAs : list;
                String str9 = (i2 & 4) != 0 ? detail.biography : str;
                String str10 = (i2 & 8) != 0 ? detail.birthday : str2;
                String str11 = (i2 & 16) != 0 ? detail.deathday : str3;
                Gender gender2 = (i2 & 32) != 0 ? detail.gender : gender;
                String str12 = (i2 & 64) != 0 ? detail.homepage : str4;
                int i3 = (i2 & 128) != 0 ? detail.id : i;
                String str13 = (i2 & 256) != 0 ? detail.imdbId : str5;
                Department department2 = (i2 & 512) != 0 ? detail.knownForDepartment : department;
                String str14 = (i2 & 1024) != 0 ? detail.name : str6;
                String str15 = (i2 & 2048) != 0 ? detail.placeOfBirth : str7;
                Float f2 = (i2 & 4096) != 0 ? detail.popularity : f;
                String str16 = (i2 & 8192) != 0 ? detail.profilePath : str8;
                boolean z3 = z2;
                ExternalIds externalIds2 = (i2 & 16384) != 0 ? detail.externalIds : externalIds;
                Images images2 = (i2 & 32768) != 0 ? detail.images : images;
                Credits credits6 = (i2 & 65536) != 0 ? detail.combinedCredits : credits;
                Credits credits7 = (i2 & 131072) != 0 ? detail.movieCredits : credits2;
                if ((i2 & 262144) != 0) {
                    credits5 = credits7;
                    credits4 = detail.tvCredits;
                } else {
                    credits4 = credits3;
                    credits5 = credits7;
                }
                return detail.copy(z3, list2, str9, str10, str11, gender2, str12, i3, str13, department2, str14, str15, f2, str16, externalIds2, images2, credits6, credits5, credits4);
            }

            public final boolean component1() {
                return this.adult;
            }

            public final Department component10() {
                return this.knownForDepartment;
            }

            public final String component11() {
                return this.name;
            }

            public final String component12() {
                return this.placeOfBirth;
            }

            public final Float component13() {
                return this.popularity;
            }

            public final String component14() {
                return this.profilePath;
            }

            public final ExternalIds component15() {
                return this.externalIds;
            }

            public final Images component16() {
                return this.images;
            }

            public final Credits<MultiItem> component17() {
                return this.combinedCredits;
            }

            public final Credits<Credit.Movie> component18() {
                return this.movieCredits;
            }

            public final Credits<Credit.Tv> component19() {
                return this.tvCredits;
            }

            public final List<String> component2() {
                return this.alsoKnownAs;
            }

            public final String component3() {
                return this.biography;
            }

            public final String component4() {
                return this.birthday;
            }

            public final String component5() {
                return this.deathday;
            }

            public final Gender component6() {
                return this.gender;
            }

            public final String component7() {
                return this.homepage;
            }

            public final int component8() {
                return this.id;
            }

            public final String component9() {
                return this.imdbId;
            }

            public final Detail copy(boolean z, List<String> list, String str, String str2, String str3, Gender gender, String str4, int i, String str5, Department department, String str6, String str7, Float f, String str8, ExternalIds externalIds, Images images, Credits<MultiItem> credits, Credits<Credit.Movie> credits2, Credits<Credit.Tv> credits3) {
                xv1.f(list, "alsoKnownAs");
                xv1.f(str6, "name");
                return new Detail(z, list, str, str2, str3, gender, str4, i, str5, department, str6, str7, f, str8, externalIds, images, credits, credits2, credits3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Detail)) {
                    return false;
                }
                Detail detail = (Detail) obj;
                return this.adult == detail.adult && xv1.a(this.alsoKnownAs, detail.alsoKnownAs) && xv1.a(this.biography, detail.biography) && xv1.a(this.birthday, detail.birthday) && xv1.a(this.deathday, detail.deathday) && this.gender == detail.gender && xv1.a(this.homepage, detail.homepage) && this.id == detail.id && xv1.a(this.imdbId, detail.imdbId) && this.knownForDepartment == detail.knownForDepartment && xv1.a(this.name, detail.name) && xv1.a(this.placeOfBirth, detail.placeOfBirth) && xv1.a(this.popularity, detail.popularity) && xv1.a(this.profilePath, detail.profilePath) && xv1.a(this.externalIds, detail.externalIds) && xv1.a(this.images, detail.images) && xv1.a(this.combinedCredits, detail.combinedCredits) && xv1.a(this.movieCredits, detail.movieCredits) && xv1.a(this.tvCredits, detail.tvCredits);
            }

            public final boolean getAdult() {
                return this.adult;
            }

            public final List<String> getAlsoKnownAs() {
                return this.alsoKnownAs;
            }

            public final String getBiography() {
                return this.biography;
            }

            public final String getBirthday() {
                return this.birthday;
            }

            public final Credits<MultiItem> getCombinedCredits() {
                return this.combinedCredits;
            }

            public final String getDeathday() {
                return this.deathday;
            }

            public final ExternalIds getExternalIds() {
                return this.externalIds;
            }

            public final Gender getGender() {
                return this.gender;
            }

            public final String getHomepage() {
                return this.homepage;
            }

            public final int getId() {
                return this.id;
            }

            public final Images getImages() {
                return this.images;
            }

            public final String getImdbId() {
                return this.imdbId;
            }

            public final Department getKnownForDepartment() {
                return this.knownForDepartment;
            }

            public final Credits<Credit.Movie> getMovieCredits() {
                return this.movieCredits;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPlaceOfBirth() {
                return this.placeOfBirth;
            }

            public final Float getPopularity() {
                return this.popularity;
            }

            public final String getProfilePath() {
                return this.profilePath;
            }

            public final Credits<Credit.Tv> getTvCredits() {
                return this.tvCredits;
            }

            public int hashCode() {
                int i = cd2.i(this.alsoKnownAs, Boolean.hashCode(this.adult) * 31, 31);
                String str = this.biography;
                int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.birthday;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.deathday;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Gender gender = this.gender;
                int iHashCode4 = (iHashCode3 + (gender == null ? 0 : gender.hashCode())) * 31;
                String str4 = this.homepage;
                int iE = cd2.e(this.id, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
                String str5 = this.imdbId;
                int iHashCode5 = (iE + (str5 == null ? 0 : str5.hashCode())) * 31;
                Department department = this.knownForDepartment;
                int iC = sc0.c((iHashCode5 + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
                String str6 = this.placeOfBirth;
                int iHashCode6 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
                Float f = this.popularity;
                int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
                String str7 = this.profilePath;
                int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                ExternalIds externalIds = this.externalIds;
                int iHashCode9 = (iHashCode8 + (externalIds == null ? 0 : externalIds.hashCode())) * 31;
                Images images = this.images;
                int iHashCode10 = (iHashCode9 + (images == null ? 0 : images.hashCode())) * 31;
                Credits<MultiItem> credits = this.combinedCredits;
                int iHashCode11 = (iHashCode10 + (credits == null ? 0 : credits.hashCode())) * 31;
                Credits<Credit.Movie> credits2 = this.movieCredits;
                int iHashCode12 = (iHashCode11 + (credits2 == null ? 0 : credits2.hashCode())) * 31;
                Credits<Credit.Tv> credits3 = this.tvCredits;
                return iHashCode12 + (credits3 != null ? credits3.hashCode() : 0);
            }

            public String toString() {
                boolean z = this.adult;
                List<String> list = this.alsoKnownAs;
                String str = this.biography;
                String str2 = this.birthday;
                String str3 = this.deathday;
                Gender gender = this.gender;
                String str4 = this.homepage;
                int i = this.id;
                String str5 = this.imdbId;
                Department department = this.knownForDepartment;
                String str6 = this.name;
                String str7 = this.placeOfBirth;
                Float f = this.popularity;
                String str8 = this.profilePath;
                ExternalIds externalIds = this.externalIds;
                Images images = this.images;
                Credits<MultiItem> credits = this.combinedCredits;
                Credits<Credit.Movie> credits2 = this.movieCredits;
                Credits<Credit.Tv> credits3 = this.tvCredits;
                StringBuilder sb = new StringBuilder("Detail(adult=");
                sb.append(z);
                sb.append(", alsoKnownAs=");
                sb.append(list);
                sb.append(", biography=");
                sc0.u(sb, str, ", birthday=", str2, ", deathday=");
                sb.append(str3);
                sb.append(", gender=");
                sb.append(gender);
                sb.append(", homepage=");
                sb.append(str4);
                sb.append(", id=");
                sb.append(i);
                sb.append(", imdbId=");
                sb.append(str5);
                sb.append(", knownForDepartment=");
                sb.append(department);
                sb.append(", name=");
                sc0.u(sb, str6, ", placeOfBirth=", str7, ", popularity=");
                sb.append(f);
                sb.append(", profilePath=");
                sb.append(str8);
                sb.append(", externalIds=");
                sb.append(externalIds);
                sb.append(", images=");
                sb.append(images);
                sb.append(", combinedCredits=");
                sb.append(credits);
                sb.append(", movieCredits=");
                sb.append(credits2);
                sb.append(", tvCredits=");
                sb.append(credits3);
                sb.append(")");
                return sb.toString();
            }

            public /* synthetic */ Detail(boolean z, List list, String str, String str2, String str3, Gender gender, String str4, int i, String str5, Department department, String str6, String str7, Float f, String str8, ExternalIds externalIds, Images images, Credits credits, Credits credits2, Credits credits3, int i2, tp0 tp0Var) {
                this(z, list, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : gender, (i2 & 64) != 0 ? null : str4, i, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? null : department, str6, (i2 & 2048) != 0 ? null : str7, (i2 & 4096) != 0 ? null : f, (i2 & 8192) != 0 ? null : str8, (i2 & 16384) != 0 ? null : externalIds, (32768 & i2) != 0 ? null : images, (65536 & i2) != 0 ? null : credits, (131072 & i2) != 0 ? null : credits2, (i2 & 262144) != 0 ? null : credits3);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Provider {

        @ls3("display_priority")
        private final Integer displayPriority;

        @ls3("logo_path")
        private final String logoPath;

        @ls3("provider_id")
        private final int providerId;

        @ls3("provider_name")
        private final String providerName;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum WatchMonetizationType {
            FLATRATE("flatrate"),
            FREE("free"),
            ADS("ads"),
            RENT("rent"),
            BUY("buy");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            WatchMonetizationType(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum WatchProviderId {
            AMAZON_PRIME_VIDEO_TIER_A(9),
            AMAZON_PRIME_VIDEO_TIER_B(119),
            AMAZON_VIDEO(10),
            APPLE_ITUNES(2),
            APPLE_TV_PLUS(350),
            DISNEY_PLUS(337),
            GOOGLE_PLAY(3),
            HBO_MAX(384),
            HULU(15),
            MICROSOFT_STORE(68),
            NETFLIX(8),
            PARAMOUNT(531);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            WatchProviderId(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        public Provider(Integer num, String str, int i, String str2) {
            xv1.f(str, "logoPath");
            xv1.f(str2, "providerName");
            this.displayPriority = num;
            this.logoPath = str;
            this.providerId = i;
            this.providerName = str2;
        }

        public static /* synthetic */ Provider copy$default(Provider provider, Integer num, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = provider.displayPriority;
            }
            if ((i2 & 2) != 0) {
                str = provider.logoPath;
            }
            if ((i2 & 4) != 0) {
                i = provider.providerId;
            }
            if ((i2 & 8) != 0) {
                str2 = provider.providerName;
            }
            return provider.copy(num, str, i, str2);
        }

        public final Integer component1() {
            return this.displayPriority;
        }

        public final String component2() {
            return this.logoPath;
        }

        public final int component3() {
            return this.providerId;
        }

        public final String component4() {
            return this.providerName;
        }

        public final Provider copy(Integer num, String str, int i, String str2) {
            xv1.f(str, "logoPath");
            xv1.f(str2, "providerName");
            return new Provider(num, str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) obj;
            return xv1.a(this.displayPriority, provider.displayPriority) && xv1.a(this.logoPath, provider.logoPath) && this.providerId == provider.providerId && xv1.a(this.providerName, provider.providerName);
        }

        public final Integer getDisplayPriority() {
            return this.displayPriority;
        }

        public final String getLogoPath() {
            return this.logoPath;
        }

        public final int getProviderId() {
            return this.providerId;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public int hashCode() {
            Integer num = this.displayPriority;
            return this.providerName.hashCode() + cd2.e(this.providerId, sc0.c((num == null ? 0 : num.hashCode()) * 31, 31, this.logoPath), 31);
        }

        public String toString() {
            return "Provider(displayPriority=" + this.displayPriority + ", logoPath=" + this.logoPath + ", providerId=" + this.providerId + ", providerName=" + this.providerName + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Result<T> {
        private final List<T> results;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(List<? extends T> list) {
            xv1.f(list, "results");
            this.results = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.results;
            }
            return result.copy(list);
        }

        public final List<T> component1() {
            return this.results;
        }

        public final Result<T> copy(List<? extends T> list) {
            xv1.f(list, "results");
            return new Result<>(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Result) && xv1.a(this.results, ((Result) obj).results);
        }

        public final List<T> getResults() {
            return this.results;
        }

        public int hashCode() {
            return this.results.hashCode();
        }

        public String toString() {
            return "Result(results=" + this.results + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Search {
        public static final Search INSTANCE = new Search();

        private Search() {
        }

        public static /* synthetic */ Object multi$default(Search search, String str, Boolean bool, String str2, Integer num, qj0 qj0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                bool = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                num = null;
            }
            return search.multi(str, bool, str2, num, qj0Var);
        }

        public final Object multi(String str, Boolean bool, String str2, Integer num, qj0<? super PageResult<MultiItem>> qj0Var) {
            return TMDb3.service.searchMulti(str, ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.LANGUAGE, str2), new qw2(Params.Key.PAGE, num != null ? num.toString() : null))), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Trending {
        public static final Trending INSTANCE = new Trending();

        private Trending() {
        }

        public static /* synthetic */ Object all$default(Trending trending, Params.TimeWindow timeWindow, String str, Integer num, qj0 qj0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            return trending.all(timeWindow, str, num, qj0Var);
        }

        public final Object all(Params.TimeWindow timeWindow, String str, Integer num, qj0<? super PageResult<MultiItem>> qj0Var) {
            return TMDb3.service.getTrendingAll(timeWindow.getValue(), ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num != null ? num.toString() : null))), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Tv extends MultiItem {

        @ls3("adult")
        private final boolean adult;

        @ls3("backdrop_path")
        private final String backdropPath;

        @ls3("first_air_date")
        private final String firstAirDate;

        @ls3("genre_ids")
        private final List<Integer> genresIds;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("name")
        private final String name;

        @ls3("origin_country")
        private final List<String> originCountry;

        @ls3("original_language")
        private final String originalLanguage;

        @ls3("original_name")
        private final String originalName;

        @ls3("overview")
        private final String overview;

        @ls3("popularity")
        private final float popularity;

        @ls3("poster_path")
        private final String posterPath;

        @ls3("vote_average")
        private final float voteAverage;

        @ls3("vote_count")
        private final int voteCount;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ContentRating {

            @ls3("iso_3166_1")
            private final String iso3166;

            @ls3("rating")
            private final String rating;

            public ContentRating(String str, String str2) {
                xv1.f(str, "iso3166");
                xv1.f(str2, "rating");
                this.iso3166 = str;
                this.rating = str2;
            }

            public static /* synthetic */ ContentRating copy$default(ContentRating contentRating, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = contentRating.iso3166;
                }
                if ((i & 2) != 0) {
                    str2 = contentRating.rating;
                }
                return contentRating.copy(str, str2);
            }

            public final String component1() {
                return this.iso3166;
            }

            public final String component2() {
                return this.rating;
            }

            public final ContentRating copy(String str, String str2) {
                xv1.f(str, "iso3166");
                xv1.f(str2, "rating");
                return new ContentRating(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ContentRating)) {
                    return false;
                }
                ContentRating contentRating = (ContentRating) obj;
                return xv1.a(this.iso3166, contentRating.iso3166) && xv1.a(this.rating, contentRating.rating);
            }

            public final String getIso3166() {
                return this.iso3166;
            }

            public final String getRating() {
                return this.rating;
            }

            public int hashCode() {
                return this.rating.hashCode() + (this.iso3166.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("ContentRating(iso3166=", this.iso3166, ", rating=", this.rating, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Status {
            RETURNING_SERIES("Returning Series", 0),
            IN_PRODUCTION("In Production", 2),
            PLANNED("Planned", 1),
            CANCELED("Canceled", 4),
            ENDED("Ended", 3),
            PILOT("Pilot", 5);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;
            private final String value;

            Status(String str, int i) {
                this.value = str;
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum Type {
            SCRIPTED("Scripted"),
            REALITY("Reality"),
            DOCUMENTARY("Documentary"),
            NEWS("News"),
            TALK("Talk"),
            TALK_SHOW("Talk Show"),
            SHOW("Show"),
            MINISERIES("Miniseries"),
            VIDEO("Video");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            Type(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Tv(String str, float f, int i, boolean z, String str2, float f2, String str3, String str4, List list, List list2, String str5, int i2, String str6, String str7, int i3, tp0 tp0Var) {
            this(str, f, i, (i3 & 8) != 0 ? false : z, str2, f2, str3, (i3 & 128) != 0 ? null : str4, list, list2, str5, i2, str6, str7);
        }

        public final String component1() {
            return this.posterPath;
        }

        public final List<Integer> component10() {
            return this.genresIds;
        }

        public final String component11() {
            return this.originalLanguage;
        }

        public final int component12() {
            return this.voteCount;
        }

        public final String component13() {
            return this.name;
        }

        public final String component14() {
            return this.originalName;
        }

        public final float component2() {
            return this.popularity;
        }

        public final int component3() {
            return this.id;
        }

        public final boolean component4() {
            return this.adult;
        }

        public final String component5() {
            return this.backdropPath;
        }

        public final float component6() {
            return this.voteAverage;
        }

        public final String component7() {
            return this.overview;
        }

        public final String component8() {
            return this.firstAirDate;
        }

        public final List<String> component9() {
            return this.originCountry;
        }

        public final Tv copy(String str, float f, int i, boolean z, String str2, float f2, String str3, String str4, List<String> list, List<Integer> list2, String str5, int i2, String str6, String str7) {
            xv1.f(str3, "overview");
            xv1.f(list, "originCountry");
            xv1.f(list2, "genresIds");
            xv1.f(str5, "originalLanguage");
            xv1.f(str6, "name");
            xv1.f(str7, "originalName");
            return new Tv(str, f, i, z, str2, f2, str3, str4, list, list2, str5, i2, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tv)) {
                return false;
            }
            Tv tv = (Tv) obj;
            return xv1.a(this.posterPath, tv.posterPath) && Float.compare(this.popularity, tv.popularity) == 0 && this.id == tv.id && this.adult == tv.adult && xv1.a(this.backdropPath, tv.backdropPath) && Float.compare(this.voteAverage, tv.voteAverage) == 0 && xv1.a(this.overview, tv.overview) && xv1.a(this.firstAirDate, tv.firstAirDate) && xv1.a(this.originCountry, tv.originCountry) && xv1.a(this.genresIds, tv.genresIds) && xv1.a(this.originalLanguage, tv.originalLanguage) && this.voteCount == tv.voteCount && xv1.a(this.name, tv.name) && xv1.a(this.originalName, tv.originalName);
        }

        public final boolean getAdult() {
            return this.adult;
        }

        public final String getBackdropPath() {
            return this.backdropPath;
        }

        public final String getFirstAirDate() {
            return this.firstAirDate;
        }

        public final List<Integer> getGenresIds() {
            return this.genresIds;
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final List<String> getOriginCountry() {
            return this.originCountry;
        }

        public final String getOriginalLanguage() {
            return this.originalLanguage;
        }

        public final String getOriginalName() {
            return this.originalName;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final float getPopularity() {
            return this.popularity;
        }

        public final String getPosterPath() {
            return this.posterPath;
        }

        public final float getVoteAverage() {
            return this.voteAverage;
        }

        public final int getVoteCount() {
            return this.voteCount;
        }

        public int hashCode() {
            String str = this.posterPath;
            int iG = cd2.g(cd2.e(this.id, (Float.hashCode(this.popularity) + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31), 31, this.adult);
            String str2 = this.backdropPath;
            int iC = sc0.c((Float.hashCode(this.voteAverage) + ((iG + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.overview);
            String str3 = this.firstAirDate;
            return this.originalName.hashCode() + sc0.c(cd2.e(this.voteCount, sc0.c(cd2.i(this.genresIds, cd2.i(this.originCountry, (iC + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31, this.originalLanguage), 31), 31, this.name);
        }

        public String toString() {
            String str = this.posterPath;
            float f = this.popularity;
            int i = this.id;
            boolean z = this.adult;
            String str2 = this.backdropPath;
            float f2 = this.voteAverage;
            String str3 = this.overview;
            String str4 = this.firstAirDate;
            List<String> list = this.originCountry;
            List<Integer> list2 = this.genresIds;
            String str5 = this.originalLanguage;
            int i2 = this.voteCount;
            String str6 = this.name;
            String str7 = this.originalName;
            StringBuilder sb = new StringBuilder("Tv(posterPath=");
            sb.append(str);
            sb.append(", popularity=");
            sb.append(f);
            sb.append(", id=");
            sb.append(i);
            sb.append(", adult=");
            sb.append(z);
            sb.append(", backdropPath=");
            sb.append(str2);
            sb.append(", voteAverage=");
            sb.append(f2);
            sb.append(", overview=");
            sc0.u(sb, str3, ", firstAirDate=", str4, ", originCountry=");
            sb.append(list);
            sb.append(", genresIds=");
            sb.append(list2);
            sb.append(", originalLanguage=");
            sb.append(str5);
            sb.append(", voteCount=");
            sb.append(i2);
            sb.append(", name=");
            return u95.g(sb, str6, ", originalName=", str7, ")");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Tv(String str, float f, int i, boolean z, String str2, float f2, String str3, String str4, List<String> list, List<Integer> list2, String str5, int i2, String str6, String str7) {
            super(null);
            xv1.f(str3, "overview");
            xv1.f(list, "originCountry");
            xv1.f(list2, "genresIds");
            xv1.f(str5, "originalLanguage");
            xv1.f(str6, "name");
            xv1.f(str7, "originalName");
            this.posterPath = str;
            this.popularity = f;
            this.id = i;
            this.adult = z;
            this.backdropPath = str2;
            this.voteAverage = f2;
            this.overview = str3;
            this.firstAirDate = str4;
            this.originCountry = list;
            this.genresIds = list2;
            this.originalLanguage = str5;
            this.voteCount = i2;
            this.name = str6;
            this.originalName = str7;
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class CreatedBy {

            @ls3("credit_id")
            private final String creditId;

            @ls3("gender")
            private final Person.Gender gender;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("name")
            private final String name;

            @ls3("profile_path")
            private final String profilePath;

            public CreatedBy(int i, String str, Person.Gender gender, String str2, String str3) {
                xv1.f(str2, "name");
                this.id = i;
                this.creditId = str;
                this.gender = gender;
                this.name = str2;
                this.profilePath = str3;
            }

            public static /* synthetic */ CreatedBy copy$default(CreatedBy createdBy, int i, String str, Person.Gender gender, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = createdBy.id;
                }
                if ((i2 & 2) != 0) {
                    str = createdBy.creditId;
                }
                if ((i2 & 4) != 0) {
                    gender = createdBy.gender;
                }
                if ((i2 & 8) != 0) {
                    str2 = createdBy.name;
                }
                if ((i2 & 16) != 0) {
                    str3 = createdBy.profilePath;
                }
                String str4 = str3;
                Person.Gender gender2 = gender;
                return createdBy.copy(i, str, gender2, str2, str4);
            }

            public final int component1() {
                return this.id;
            }

            public final String component2() {
                return this.creditId;
            }

            public final Person.Gender component3() {
                return this.gender;
            }

            public final String component4() {
                return this.name;
            }

            public final String component5() {
                return this.profilePath;
            }

            public final CreatedBy copy(int i, String str, Person.Gender gender, String str2, String str3) {
                xv1.f(str2, "name");
                return new CreatedBy(i, str, gender, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreatedBy)) {
                    return false;
                }
                CreatedBy createdBy = (CreatedBy) obj;
                return this.id == createdBy.id && xv1.a(this.creditId, createdBy.creditId) && this.gender == createdBy.gender && xv1.a(this.name, createdBy.name) && xv1.a(this.profilePath, createdBy.profilePath);
            }

            public final String getCreditId() {
                return this.creditId;
            }

            public final Person.Gender getGender() {
                return this.gender;
            }

            public final int getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getProfilePath() {
                return this.profilePath;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.id) * 31;
                String str = this.creditId;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Person.Gender gender = this.gender;
                int iC = sc0.c((iHashCode2 + (gender == null ? 0 : gender.hashCode())) * 31, 31, this.name);
                String str2 = this.profilePath;
                return iC + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                int i = this.id;
                String str = this.creditId;
                Person.Gender gender = this.gender;
                String str2 = this.name;
                String str3 = this.profilePath;
                StringBuilder sbH = u95.h("CreatedBy(id=", ", creditId=", str, ", gender=", i);
                sbH.append(gender);
                sbH.append(", name=");
                sbH.append(str2);
                sbH.append(", profilePath=");
                return sc0.i(sbH, str3, ")");
            }

            public /* synthetic */ CreatedBy(int i, String str, Person.Gender gender, String str2, String str3, int i2, tp0 tp0Var) {
                this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : gender, str2, (i2 & 16) != 0 ? null : str3);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Detail {

            @ls3("aggregate_credits")
            private final Credits.AggregateCredits aggregateCredits;

            @ls3("backdrop_path")
            private final String backdropPath;

            @ls3("content_ratings")
            private final Result<ContentRating> contentRatings;

            @ls3("created_by")
            private final List<CreatedBy> createdBy;

            @ls3("credits")
            private final Credits credits;

            @ls3("episode_run_time")
            private final List<Integer> episodeRuntime;

            @ls3("external_ids")
            private final ExternalIds externalIds;

            @ls3("first_air_date")
            private final String firstAirDate;

            @ls3("genres")
            private final List<Genre> genres;
            private final String homepage;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("images")
            private final Images images;

            @ls3("in_production")
            private final boolean inProduction;
            private final List<String> languages;

            @ls3("last_air_date")
            private final String lastAirDate;

            @ls3("last_episode_to_air")
            private final Episode lastEpisodeToAir;
            private final String name;
            private final List<Network> networks;

            @ls3("next_episode_to_air")
            private final Episode nextEpisodeToAir;

            @ls3("number_of_episodes")
            private final int numberOfEpisodes;

            @ls3("number_of_seasons")
            private final int numberOfSeasons;

            @ls3("origin_country")
            private final List<String> originCountry;

            @ls3("original_language")
            private final String originalLanguage;

            @ls3("original_name")
            private final String originalName;
            private final String overview;
            private final float popularity;

            @ls3("poster_path")
            private final String posterPath;

            @ls3("production_companies")
            private final List<Company> productionCompanies;

            @ls3("recommendations")
            private final PageResult<MultiItem> recommendations;
            private final List<Season> seasons;
            private final Status status;
            private final String tagline;
            private final Type type;

            @ls3("videos")
            private final Result<Video> videos;

            @ls3("vote_average")
            private final float voteAverage;

            @ls3("vote_count")
            private final int voteCount;

            @ls3("watch/providers")
            private final WatchProviderResult watchProviders;

            public Detail(int i, String str, String str2, String str3, float f, String str4, String str5, List<Genre> list, Episode episode, Episode episode2, int i2, int i3, List<Integer> list2, List<Company> list3, String str6, boolean z, List<Season> list4, List<Network> list5, Status status, Type type, List<String> list6, List<String> list7, String str7, String str8, String str9, String str10, float f2, int i4, ExternalIds externalIds, WatchProviderResult watchProviderResult, Credits credits, Credits.AggregateCredits aggregateCredits, Result<Video> result, Result<ContentRating> result2, Images images, List<CreatedBy> list8, PageResult<MultiItem> pageResult) {
                xv1.f(str, "name");
                xv1.f(list, "genres");
                xv1.f(list2, "episodeRuntime");
                xv1.f(list4, "seasons");
                xv1.f(list5, "networks");
                xv1.f(list6, "languages");
                xv1.f(list7, "originCountry");
                xv1.f(str7, "originalLanguage");
                xv1.f(str8, "originalName");
                xv1.f(str9, "overview");
                xv1.f(str10, "tagline");
                this.id = i;
                this.name = str;
                this.posterPath = str2;
                this.backdropPath = str3;
                this.popularity = f;
                this.firstAirDate = str4;
                this.lastAirDate = str5;
                this.genres = list;
                this.lastEpisodeToAir = episode;
                this.nextEpisodeToAir = episode2;
                this.numberOfEpisodes = i2;
                this.numberOfSeasons = i3;
                this.episodeRuntime = list2;
                this.productionCompanies = list3;
                this.homepage = str6;
                this.inProduction = z;
                this.seasons = list4;
                this.networks = list5;
                this.status = status;
                this.type = type;
                this.languages = list6;
                this.originCountry = list7;
                this.originalLanguage = str7;
                this.originalName = str8;
                this.overview = str9;
                this.tagline = str10;
                this.voteAverage = f2;
                this.voteCount = i4;
                this.externalIds = externalIds;
                this.watchProviders = watchProviderResult;
                this.credits = credits;
                this.aggregateCredits = aggregateCredits;
                this.videos = result;
                this.contentRatings = result2;
                this.images = images;
                this.createdBy = list8;
                this.recommendations = pageResult;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Detail copy$default(Detail detail, int i, String str, String str2, String str3, float f, String str4, String str5, List list, Episode episode, Episode episode2, int i2, int i3, List list2, List list3, String str6, boolean z, List list4, List list5, Status status, Type type, List list6, List list7, String str7, String str8, String str9, String str10, float f2, int i4, ExternalIds externalIds, WatchProviderResult watchProviderResult, Credits credits, Credits.AggregateCredits aggregateCredits, Result result, Result result2, Images images, List list8, PageResult pageResult, int i5, int i6, Object obj) {
                PageResult pageResult2;
                List list9;
                int i7 = (i5 & 1) != 0 ? detail.id : i;
                String str11 = (i5 & 2) != 0 ? detail.name : str;
                String str12 = (i5 & 4) != 0 ? detail.posterPath : str2;
                String str13 = (i5 & 8) != 0 ? detail.backdropPath : str3;
                float f3 = (i5 & 16) != 0 ? detail.popularity : f;
                String str14 = (i5 & 32) != 0 ? detail.firstAirDate : str4;
                String str15 = (i5 & 64) != 0 ? detail.lastAirDate : str5;
                List list10 = (i5 & 128) != 0 ? detail.genres : list;
                Episode episode3 = (i5 & 256) != 0 ? detail.lastEpisodeToAir : episode;
                Episode episode4 = (i5 & 512) != 0 ? detail.nextEpisodeToAir : episode2;
                int i8 = (i5 & 1024) != 0 ? detail.numberOfEpisodes : i2;
                int i9 = (i5 & 2048) != 0 ? detail.numberOfSeasons : i3;
                List list11 = (i5 & 4096) != 0 ? detail.episodeRuntime : list2;
                List list12 = (i5 & 8192) != 0 ? detail.productionCompanies : list3;
                int i10 = i7;
                String str16 = (i5 & 16384) != 0 ? detail.homepage : str6;
                boolean z2 = (i5 & 32768) != 0 ? detail.inProduction : z;
                List list13 = (i5 & 65536) != 0 ? detail.seasons : list4;
                List list14 = (i5 & 131072) != 0 ? detail.networks : list5;
                Status status2 = (i5 & 262144) != 0 ? detail.status : status;
                Type type2 = (i5 & 524288) != 0 ? detail.type : type;
                List list15 = (i5 & 1048576) != 0 ? detail.languages : list6;
                List list16 = (i5 & 2097152) != 0 ? detail.originCountry : list7;
                String str17 = (i5 & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0 ? detail.originalLanguage : str7;
                String str18 = (i5 & AccessibilityEventCompat.TYPE_VIEW_CONTEXT_CLICKED) != 0 ? detail.originalName : str8;
                String str19 = (i5 & AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT) != 0 ? detail.overview : str9;
                String str20 = (i5 & 33554432) != 0 ? detail.tagline : str10;
                float f4 = (i5 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? detail.voteAverage : f2;
                int i11 = (i5 & 134217728) != 0 ? detail.voteCount : i4;
                ExternalIds externalIds2 = (i5 & 268435456) != 0 ? detail.externalIds : externalIds;
                WatchProviderResult watchProviderResult2 = (i5 & 536870912) != 0 ? detail.watchProviders : watchProviderResult;
                Credits credits2 = (i5 & 1073741824) != 0 ? detail.credits : credits;
                Credits.AggregateCredits aggregateCredits2 = (i5 & Integer.MIN_VALUE) != 0 ? detail.aggregateCredits : aggregateCredits;
                Result result3 = (i6 & 1) != 0 ? detail.videos : result;
                Result result4 = (i6 & 2) != 0 ? detail.contentRatings : result2;
                Images images2 = (i6 & 4) != 0 ? detail.images : images;
                List list17 = (i6 & 8) != 0 ? detail.createdBy : list8;
                if ((i6 & 16) != 0) {
                    list9 = list17;
                    pageResult2 = detail.recommendations;
                } else {
                    pageResult2 = pageResult;
                    list9 = list17;
                }
                return detail.copy(i10, str11, str12, str13, f3, str14, str15, list10, episode3, episode4, i8, i9, list11, list12, str16, z2, list13, list14, status2, type2, list15, list16, str17, str18, str19, str20, f4, i11, externalIds2, watchProviderResult2, credits2, aggregateCredits2, result3, result4, images2, list9, pageResult2);
            }

            public final int component1() {
                return this.id;
            }

            public final Episode component10() {
                return this.nextEpisodeToAir;
            }

            public final int component11() {
                return this.numberOfEpisodes;
            }

            public final int component12() {
                return this.numberOfSeasons;
            }

            public final List<Integer> component13() {
                return this.episodeRuntime;
            }

            public final List<Company> component14() {
                return this.productionCompanies;
            }

            public final String component15() {
                return this.homepage;
            }

            public final boolean component16() {
                return this.inProduction;
            }

            public final List<Season> component17() {
                return this.seasons;
            }

            public final List<Network> component18() {
                return this.networks;
            }

            public final Status component19() {
                return this.status;
            }

            public final String component2() {
                return this.name;
            }

            public final Type component20() {
                return this.type;
            }

            public final List<String> component21() {
                return this.languages;
            }

            public final List<String> component22() {
                return this.originCountry;
            }

            public final String component23() {
                return this.originalLanguage;
            }

            public final String component24() {
                return this.originalName;
            }

            public final String component25() {
                return this.overview;
            }

            public final String component26() {
                return this.tagline;
            }

            public final float component27() {
                return this.voteAverage;
            }

            public final int component28() {
                return this.voteCount;
            }

            public final ExternalIds component29() {
                return this.externalIds;
            }

            public final String component3() {
                return this.posterPath;
            }

            public final WatchProviderResult component30() {
                return this.watchProviders;
            }

            public final Credits component31() {
                return this.credits;
            }

            public final Credits.AggregateCredits component32() {
                return this.aggregateCredits;
            }

            public final Result<Video> component33() {
                return this.videos;
            }

            public final Result<ContentRating> component34() {
                return this.contentRatings;
            }

            public final Images component35() {
                return this.images;
            }

            public final List<CreatedBy> component36() {
                return this.createdBy;
            }

            public final PageResult<MultiItem> component37() {
                return this.recommendations;
            }

            public final String component4() {
                return this.backdropPath;
            }

            public final float component5() {
                return this.popularity;
            }

            public final String component6() {
                return this.firstAirDate;
            }

            public final String component7() {
                return this.lastAirDate;
            }

            public final List<Genre> component8() {
                return this.genres;
            }

            public final Episode component9() {
                return this.lastEpisodeToAir;
            }

            public final Detail copy(int i, String str, String str2, String str3, float f, String str4, String str5, List<Genre> list, Episode episode, Episode episode2, int i2, int i3, List<Integer> list2, List<Company> list3, String str6, boolean z, List<Season> list4, List<Network> list5, Status status, Type type, List<String> list6, List<String> list7, String str7, String str8, String str9, String str10, float f2, int i4, ExternalIds externalIds, WatchProviderResult watchProviderResult, Credits credits, Credits.AggregateCredits aggregateCredits, Result<Video> result, Result<ContentRating> result2, Images images, List<CreatedBy> list8, PageResult<MultiItem> pageResult) {
                xv1.f(str, "name");
                xv1.f(list, "genres");
                xv1.f(list2, "episodeRuntime");
                xv1.f(list4, "seasons");
                xv1.f(list5, "networks");
                xv1.f(list6, "languages");
                xv1.f(list7, "originCountry");
                xv1.f(str7, "originalLanguage");
                xv1.f(str8, "originalName");
                xv1.f(str9, "overview");
                xv1.f(str10, "tagline");
                return new Detail(i, str, str2, str3, f, str4, str5, list, episode, episode2, i2, i3, list2, list3, str6, z, list4, list5, status, type, list6, list7, str7, str8, str9, str10, f2, i4, externalIds, watchProviderResult, credits, aggregateCredits, result, result2, images, list8, pageResult);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Detail)) {
                    return false;
                }
                Detail detail = (Detail) obj;
                return this.id == detail.id && xv1.a(this.name, detail.name) && xv1.a(this.posterPath, detail.posterPath) && xv1.a(this.backdropPath, detail.backdropPath) && Float.compare(this.popularity, detail.popularity) == 0 && xv1.a(this.firstAirDate, detail.firstAirDate) && xv1.a(this.lastAirDate, detail.lastAirDate) && xv1.a(this.genres, detail.genres) && xv1.a(this.lastEpisodeToAir, detail.lastEpisodeToAir) && xv1.a(this.nextEpisodeToAir, detail.nextEpisodeToAir) && this.numberOfEpisodes == detail.numberOfEpisodes && this.numberOfSeasons == detail.numberOfSeasons && xv1.a(this.episodeRuntime, detail.episodeRuntime) && xv1.a(this.productionCompanies, detail.productionCompanies) && xv1.a(this.homepage, detail.homepage) && this.inProduction == detail.inProduction && xv1.a(this.seasons, detail.seasons) && xv1.a(this.networks, detail.networks) && this.status == detail.status && this.type == detail.type && xv1.a(this.languages, detail.languages) && xv1.a(this.originCountry, detail.originCountry) && xv1.a(this.originalLanguage, detail.originalLanguage) && xv1.a(this.originalName, detail.originalName) && xv1.a(this.overview, detail.overview) && xv1.a(this.tagline, detail.tagline) && Float.compare(this.voteAverage, detail.voteAverage) == 0 && this.voteCount == detail.voteCount && xv1.a(this.externalIds, detail.externalIds) && xv1.a(this.watchProviders, detail.watchProviders) && xv1.a(this.credits, detail.credits) && xv1.a(this.aggregateCredits, detail.aggregateCredits) && xv1.a(this.videos, detail.videos) && xv1.a(this.contentRatings, detail.contentRatings) && xv1.a(this.images, detail.images) && xv1.a(this.createdBy, detail.createdBy) && xv1.a(this.recommendations, detail.recommendations);
            }

            public final Credits.AggregateCredits getAggregateCredits() {
                return this.aggregateCredits;
            }

            public final String getBackdropPath() {
                return this.backdropPath;
            }

            public final Result<ContentRating> getContentRatings() {
                return this.contentRatings;
            }

            public final List<CreatedBy> getCreatedBy() {
                return this.createdBy;
            }

            public final Credits getCredits() {
                return this.credits;
            }

            public final List<Integer> getEpisodeRuntime() {
                return this.episodeRuntime;
            }

            public final ExternalIds getExternalIds() {
                return this.externalIds;
            }

            public final String getFirstAirDate() {
                return this.firstAirDate;
            }

            public final List<Genre> getGenres() {
                return this.genres;
            }

            public final String getHomepage() {
                return this.homepage;
            }

            public final int getId() {
                return this.id;
            }

            public final Images getImages() {
                return this.images;
            }

            public final boolean getInProduction() {
                return this.inProduction;
            }

            public final List<String> getLanguages() {
                return this.languages;
            }

            public final String getLastAirDate() {
                return this.lastAirDate;
            }

            public final Episode getLastEpisodeToAir() {
                return this.lastEpisodeToAir;
            }

            public final String getName() {
                return this.name;
            }

            public final List<Network> getNetworks() {
                return this.networks;
            }

            public final Episode getNextEpisodeToAir() {
                return this.nextEpisodeToAir;
            }

            public final int getNumberOfEpisodes() {
                return this.numberOfEpisodes;
            }

            public final int getNumberOfSeasons() {
                return this.numberOfSeasons;
            }

            public final List<String> getOriginCountry() {
                return this.originCountry;
            }

            public final String getOriginalLanguage() {
                return this.originalLanguage;
            }

            public final String getOriginalName() {
                return this.originalName;
            }

            public final String getOverview() {
                return this.overview;
            }

            public final float getPopularity() {
                return this.popularity;
            }

            public final String getPosterPath() {
                return this.posterPath;
            }

            public final List<Company> getProductionCompanies() {
                return this.productionCompanies;
            }

            public final PageResult<MultiItem> getRecommendations() {
                return this.recommendations;
            }

            public final List<Season> getSeasons() {
                return this.seasons;
            }

            public final Status getStatus() {
                return this.status;
            }

            public final String getTagline() {
                return this.tagline;
            }

            public final Type getType() {
                return this.type;
            }

            public final Result<Video> getVideos() {
                return this.videos;
            }

            public final float getVoteAverage() {
                return this.voteAverage;
            }

            public final int getVoteCount() {
                return this.voteCount;
            }

            public final WatchProviderResult getWatchProviders() {
                return this.watchProviders;
            }

            public int hashCode() {
                int iC = sc0.c(Integer.hashCode(this.id) * 31, 31, this.name);
                String str = this.posterPath;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.backdropPath;
                int iHashCode2 = (Float.hashCode(this.popularity) + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
                String str3 = this.firstAirDate;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.lastAirDate;
                int i = cd2.i(this.genres, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
                Episode episode = this.lastEpisodeToAir;
                int iHashCode4 = (i + (episode == null ? 0 : episode.hashCode())) * 31;
                Episode episode2 = this.nextEpisodeToAir;
                int i2 = cd2.i(this.episodeRuntime, cd2.e(this.numberOfSeasons, cd2.e(this.numberOfEpisodes, (iHashCode4 + (episode2 == null ? 0 : episode2.hashCode())) * 31, 31), 31), 31);
                List<Company> list = this.productionCompanies;
                int iHashCode5 = (i2 + (list == null ? 0 : list.hashCode())) * 31;
                String str5 = this.homepage;
                int i3 = cd2.i(this.networks, cd2.i(this.seasons, cd2.g((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.inProduction), 31), 31);
                Status status = this.status;
                int iHashCode6 = (i3 + (status == null ? 0 : status.hashCode())) * 31;
                Type type = this.type;
                int iE = cd2.e(this.voteCount, (Float.hashCode(this.voteAverage) + sc0.c(sc0.c(sc0.c(sc0.c(cd2.i(this.originCountry, cd2.i(this.languages, (iHashCode6 + (type == null ? 0 : type.hashCode())) * 31, 31), 31), 31, this.originalLanguage), 31, this.originalName), 31, this.overview), 31, this.tagline)) * 31, 31);
                ExternalIds externalIds = this.externalIds;
                int iHashCode7 = (iE + (externalIds == null ? 0 : externalIds.hashCode())) * 31;
                WatchProviderResult watchProviderResult = this.watchProviders;
                int iHashCode8 = (iHashCode7 + (watchProviderResult == null ? 0 : watchProviderResult.hashCode())) * 31;
                Credits credits = this.credits;
                int iHashCode9 = (iHashCode8 + (credits == null ? 0 : credits.hashCode())) * 31;
                Credits.AggregateCredits aggregateCredits = this.aggregateCredits;
                int iHashCode10 = (iHashCode9 + (aggregateCredits == null ? 0 : aggregateCredits.hashCode())) * 31;
                Result<Video> result = this.videos;
                int iHashCode11 = (iHashCode10 + (result == null ? 0 : result.hashCode())) * 31;
                Result<ContentRating> result2 = this.contentRatings;
                int iHashCode12 = (iHashCode11 + (result2 == null ? 0 : result2.hashCode())) * 31;
                Images images = this.images;
                int iHashCode13 = (iHashCode12 + (images == null ? 0 : images.hashCode())) * 31;
                List<CreatedBy> list2 = this.createdBy;
                int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
                PageResult<MultiItem> pageResult = this.recommendations;
                return iHashCode14 + (pageResult != null ? pageResult.hashCode() : 0);
            }

            public String toString() {
                int i = this.id;
                String str = this.name;
                String str2 = this.posterPath;
                String str3 = this.backdropPath;
                float f = this.popularity;
                String str4 = this.firstAirDate;
                String str5 = this.lastAirDate;
                List<Genre> list = this.genres;
                Episode episode = this.lastEpisodeToAir;
                Episode episode2 = this.nextEpisodeToAir;
                int i2 = this.numberOfEpisodes;
                int i3 = this.numberOfSeasons;
                List<Integer> list2 = this.episodeRuntime;
                List<Company> list3 = this.productionCompanies;
                String str6 = this.homepage;
                boolean z = this.inProduction;
                List<Season> list4 = this.seasons;
                List<Network> list5 = this.networks;
                Status status = this.status;
                Type type = this.type;
                List<String> list6 = this.languages;
                List<String> list7 = this.originCountry;
                String str7 = this.originalLanguage;
                String str8 = this.originalName;
                String str9 = this.overview;
                String str10 = this.tagline;
                float f2 = this.voteAverage;
                int i4 = this.voteCount;
                ExternalIds externalIds = this.externalIds;
                WatchProviderResult watchProviderResult = this.watchProviders;
                Credits credits = this.credits;
                Credits.AggregateCredits aggregateCredits = this.aggregateCredits;
                Result<Video> result = this.videos;
                Result<ContentRating> result2 = this.contentRatings;
                Images images = this.images;
                List<CreatedBy> list8 = this.createdBy;
                PageResult<MultiItem> pageResult = this.recommendations;
                StringBuilder sbH = u95.h("Detail(id=", ", name=", str, ", posterPath=", i);
                sc0.u(sbH, str2, ", backdropPath=", str3, ", popularity=");
                sbH.append(f);
                sbH.append(", firstAirDate=");
                sbH.append(str4);
                sbH.append(", lastAirDate=");
                sbH.append(str5);
                sbH.append(", genres=");
                sbH.append(list);
                sbH.append(", lastEpisodeToAir=");
                sbH.append(episode);
                sbH.append(", nextEpisodeToAir=");
                sbH.append(episode2);
                sbH.append(", numberOfEpisodes=");
                sc0.t(sbH, i2, ", numberOfSeasons=", i3, ", episodeRuntime=");
                sbH.append(list2);
                sbH.append(", productionCompanies=");
                sbH.append(list3);
                sbH.append(", homepage=");
                sbH.append(str6);
                sbH.append(", inProduction=");
                sbH.append(z);
                sbH.append(", seasons=");
                sbH.append(list4);
                sbH.append(", networks=");
                sbH.append(list5);
                sbH.append(", status=");
                sbH.append(status);
                sbH.append(", type=");
                sbH.append(type);
                sbH.append(", languages=");
                sbH.append(list6);
                sbH.append(", originCountry=");
                sbH.append(list7);
                sbH.append(", originalLanguage=");
                sc0.u(sbH, str7, ", originalName=", str8, ", overview=");
                sc0.u(sbH, str9, ", tagline=", str10, ", voteAverage=");
                sbH.append(f2);
                sbH.append(", voteCount=");
                sbH.append(i4);
                sbH.append(", externalIds=");
                sbH.append(externalIds);
                sbH.append(", watchProviders=");
                sbH.append(watchProviderResult);
                sbH.append(", credits=");
                sbH.append(credits);
                sbH.append(", aggregateCredits=");
                sbH.append(aggregateCredits);
                sbH.append(", videos=");
                sbH.append(result);
                sbH.append(", contentRatings=");
                sbH.append(result2);
                sbH.append(", images=");
                sbH.append(images);
                sbH.append(", createdBy=");
                sbH.append(list8);
                sbH.append(", recommendations=");
                sbH.append(pageResult);
                sbH.append(")");
                return sbH.toString();
            }

            public /* synthetic */ Detail(int i, String str, String str2, String str3, float f, String str4, String str5, List list, Episode episode, Episode episode2, int i2, int i3, List list2, List list3, String str6, boolean z, List list4, List list5, Status status, Type type, List list6, List list7, String str7, String str8, String str9, String str10, float f2, int i4, ExternalIds externalIds, WatchProviderResult watchProviderResult, Credits credits, Credits.AggregateCredits aggregateCredits, Result result, Result result2, Images images, List list8, PageResult pageResult, int i5, int i6, tp0 tp0Var) {
                this(i, str, str2, str3, f, (i5 & 32) != 0 ? null : str4, (i5 & 64) != 0 ? null : str5, list, (i5 & 256) != 0 ? null : episode, (i5 & 512) != 0 ? null : episode2, i2, i3, list2, (i5 & 8192) != 0 ? null : list3, (i5 & 16384) != 0 ? null : str6, z, list4, (131072 & i5) != 0 ? j21.R : list5, (262144 & i5) != 0 ? null : status, (524288 & i5) != 0 ? null : type, list6, list7, str7, str8, str9, str10, f2, i4, (268435456 & i5) != 0 ? null : externalIds, (536870912 & i5) != 0 ? null : watchProviderResult, (1073741824 & i5) != 0 ? null : credits, (i5 & Integer.MIN_VALUE) != 0 ? null : aggregateCredits, (i6 & 1) != 0 ? null : result, (i6 & 2) != 0 ? null : result2, (i6 & 4) != 0 ? null : images, (i6 & 8) != 0 ? null : list8, (i6 & 16) != 0 ? null : pageResult);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class TvSeasons {
        public static final TvSeasons INSTANCE = new TvSeasons();

        private TvSeasons() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object details$default(TvSeasons tvSeasons, int i, int i2, List list, String str, qj0 qj0Var, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                list = null;
            }
            if ((i3 & 8) != 0) {
                str = null;
            }
            return tvSeasons.details(i, i2, list, str, qj0Var);
        }

        public final Object details(int i, int i2, List<? extends Params.AppendToResponse.TvSeason> list, String str, qj0<? super Season.Detail> qj0Var) {
            return TMDb3.service.getTvSeasonDetails(i, i2, ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.APPEND_TO_RESPONSE, list != null ? ic0.a0(list, ",", null, null, TMDb3$TvSeasons$details$params$1.INSTANCE, 30) : null), new qw2(Params.Key.LANGUAGE, str))), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class TvSeries {
        public static final TvSeries INSTANCE = new TvSeries();

        private TvSeries() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object details$default(TvSeries tvSeries, int i, List list, String str, qj0 qj0Var, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                list = null;
            }
            if ((i2 & 4) != 0) {
                str = null;
            }
            return tvSeries.details(i, list, str, qj0Var);
        }

        public final Object details(int i, List<? extends Params.AppendToResponse.Tv> list, String str, qj0<? super Tv.Detail> qj0Var) {
            return TMDb3.service.getTvDetails(i, ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.APPEND_TO_RESPONSE, list != null ? ic0.a0(list, ",", null, null, TMDb3$TvSeries$details$params$1.INSTANCE, 30) : null), new qw2(Params.Key.LANGUAGE, str))), qj0Var);
        }
    }

    private TMDb3() {
    }

    public final String getOriginal(String str) {
        xv1.f(str, "<this>");
        return k24.u(str, "/", false) ? "https://image.tmdb.org/t/p/original/".concat(str) : str;
    }

    public final String getW500(String str) {
        xv1.f(str, "<this>");
        return k24.u(str, "/", false) ? "https://image.tmdb.org/t/p/w500/".concat(str) : str;
    }

    public final void rebuildService() {
        service = ApiService.Companion.build();
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Params {
        public static final Params INSTANCE = new Params();

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class AppendToResponse {
            public static final AppendToResponse INSTANCE = new AppendToResponse();

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum Movie {
                ACCOUNT_STATES("account_states"),
                ALTERNATIVE_TITLES("alternative_titles"),
                CHANGES("changes"),
                CREDITS("credits"),
                EXTERNAL_IDS("external_ids"),
                IMAGES("images"),
                KEYWORDS("keywords"),
                LISTS("lists"),
                RECOMMENDATIONS("recommendations"),
                RELEASES_DATES("release_dates"),
                REVIEWS("reviews"),
                SIMILAR("similar"),
                TRANSLATIONS("translations"),
                VIDEOS("videos"),
                WATCH_PROVIDERS("watch/providers");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                Movie(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum Person {
                CHANGES("changes"),
                COMBINED_CREDITS("combined_credits"),
                EXTERNAL_IDS("external_ids"),
                IMAGES("images"),
                MOVIE_CREDITS("movie_credits"),
                TV_CREDITS("tv_credits"),
                TRANSLATIONS("translations"),
                TAGGED_IMAGES("tagged_images");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                Person(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum Tv {
                ACCOUNT_STATES("account_states"),
                AGGREGATE_CREDITS("aggregate_credits"),
                ALTERNATIVE_TITLES("alternative_titles"),
                CHANGES("changes"),
                CONTENT_RATING("content_ratings"),
                CREDITS("credits"),
                EPISODE_GROUPS("episode_groups"),
                EXTERNAL_IDS("external_ids"),
                IMAGES("images"),
                KEYWORDS("keywords"),
                LISTS("lists"),
                RECOMMENDATIONS("recommendations"),
                REVIEWS("reviews"),
                SCREENED_THEATRICALLY(Key.SCREENED_THEATRICALLY),
                SIMILAR("similar"),
                TRANSLATIONS("translations"),
                VIDEOS("videos"),
                WATCH_PROVIDERS("watch/providers");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                Tv(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum TvSeason {
                ACCOUNT_STATES("account_states"),
                AGGREGATE_CREDITS("aggregate_credits"),
                CHANGES("changes"),
                CREDITS("credits"),
                EXTERNAL_IDS("external_ids"),
                IMAGES("images"),
                TRANSLATIONS("translations"),
                VIDEOS("videos"),
                WATCH_PROVIDERS("watch/providers");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                TvSeason(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            private AppendToResponse() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Key {
            public static final String AIR_DATE_GTE = "air_date.gte";
            public static final String AIR_DATE_LTE = "air_date.lte";
            public static final String APPEND_TO_RESPONSE = "append_to_response";
            public static final String CERTIFICATION = "certification";
            public static final String CERTIFICATION_COUNTRY = "certification_country";
            public static final String CERTIFICATION_GTE = "certification.gte";
            public static final String CERTIFICATION_LTE = "certification.lte";
            public static final String FIRST_AIR_DATE_GTE = "first_air_date.gte";
            public static final String FIRST_AIR_DATE_LTE = "first_air_date.lte";
            public static final String FIRST_AIR_DATE_YEAR = "first_air_date_year";
            public static final String INCLUDE_ADULT = "include_adult";
            public static final String INCLUDE_NULL_FIRST_AIR_DATES = "include_null_first_air_dates";
            public static final String INCLUDE_VIDEO = "include_video";
            public static final Key INSTANCE = new Key();
            public static final String LANGUAGE = "language";
            public static final String PAGE = "page";
            public static final String PRIMARY_RELEASE_DATE_GTE = "primary_release_date.gte";
            public static final String PRIMARY_RELEASE_DATE_LTE = "primary_release_date.lte";
            public static final String PRIMARY_RELEASE_YEAR = "primary_release_year";
            public static final String REGION = "region";
            public static final String RELEASE_DATE_GTE = "release_date.gte";
            public static final String RELEASE_DATE_LTE = "release_date.lte";
            public static final String SCREENED_THEATRICALLY = "screened_theatrically";
            public static final String SORT_BY = "sort_by";
            public static final String TIMEZONE = "timezone";
            public static final String VOTE_AVERAGE_GTE = "vote_average.gte";
            public static final String VOTE_AVERAGE_LTE = "vote_average.lte";
            public static final String VOTE_COUNT_GTE = "vote_count.gte";
            public static final String VOTE_COUNT_LTE = "vote_count.lte";
            public static final String WATCH_REGION = "watch_region";
            public static final String WITHOUT_COMPANIES = "without_companies";
            public static final String WITHOUT_GENRES = "without_genres";
            public static final String WITHOUT_KEYWORDS = "without_keywords";
            public static final String WITHOUT_WATCH_PROVIDERS = "without_watch_providers";
            public static final String WITH_CAST = "with_cast";
            public static final String WITH_COMPANIES = "with_companies";
            public static final String WITH_CREW = "with_crew";
            public static final String WITH_GENRES = "with_genres";
            public static final String WITH_KEYWORDS = "with_keywords";
            public static final String WITH_NETWORKS = "with_networks";
            public static final String WITH_ORIGINAL_LANGUAGE = "with_original_language";
            public static final String WITH_ORIGIN_COUNTRY = "with_origin_country";
            public static final String WITH_PEOPLE = "with_people";
            public static final String WITH_RELEASE_TYPE = "with_release_type";
            public static final String WITH_RUNTIME_GTE = "with_runtime.gte";
            public static final String WITH_RUNTIME_LTE = "with_runtime.lte";
            public static final String WITH_STATUS = "with_status";
            public static final String WITH_TYPE = "with_type";
            public static final String WITH_WATCH_MONETIZATION_TYPES = "with_watch_monetization_types";
            public static final String WITH_WATCH_PROVIDERS = "with_watch_providers";
            public static final String YEAR = "year";

            private Key() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Range<T> {
            private final T gte;
            private final T lte;

            /* JADX WARN: Illegal instructions before constructor call */
            public Range() {
                tp0 tp0Var = null;
                this(tp0Var, tp0Var, 3, tp0Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Range copy$default(Range range, Object obj, Object obj2, int i, Object obj3) {
                if ((i & 1) != 0) {
                    obj = range.gte;
                }
                if ((i & 2) != 0) {
                    obj2 = range.lte;
                }
                return range.copy(obj, obj2);
            }

            public final T component1() {
                return this.gte;
            }

            public final T component2() {
                return this.lte;
            }

            public final Range<T> copy(T t, T t2) {
                return new Range<>(t, t2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Range)) {
                    return false;
                }
                Range range = (Range) obj;
                return xv1.a(this.gte, range.gte) && xv1.a(this.lte, range.lte);
            }

            public final T getGte() {
                return this.gte;
            }

            public final T getLte() {
                return this.lte;
            }

            public int hashCode() {
                T t = this.gte;
                int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
                T t2 = this.lte;
                return iHashCode + (t2 != null ? t2.hashCode() : 0);
            }

            public String toString() {
                return "Range(gte=" + this.gte + ", lte=" + this.lte + ")";
            }

            public Range(T t, T t2) {
                this.gte = t;
                this.lte = t2;
            }

            public /* synthetic */ Range(Object obj, Object obj2, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : obj2);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SortBy {
            public static final SortBy INSTANCE = new SortBy();

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum Movie {
                ORIGINAL_TITLE_ASC("original_title.asc"),
                ORIGINAL_TITLE_DESC("original_title.desc"),
                POPULARITY_ASC("popularity.asc"),
                POPULARITY_DESC("popularity.desc"),
                PRIMARY_RELEASE_DATE_ASC("primary_release_date.asc"),
                PRIMARY_RELEASE_DATE_DESC("primary_release_date.desc"),
                RELEASE_DATE_ASC("release_date.asc"),
                RELEASE_DATE_DESC("release_date.desc"),
                REVENUE_ASC("revenue.asc"),
                REVENUE_DESC("revenue.desc"),
                TITLE_ASC("title.asc"),
                TITLE_DESC("title.desc"),
                VOTE_AVERAGE_ASC("vote_average.asc"),
                VOTE_AVERAGE_DESC("vote_average.desc"),
                VOTE_COUNT_ASC("vote_count.asc"),
                VOTE_COUNT_DESC("vote_count.desc");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                Movie(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public enum Tv {
                FIRST_AIR_DATE_ASC("first_air_date.asc"),
                FIRST_AIR_DATE_DESC("first_air_date.desc"),
                NAME_ASC("name.asc"),
                NAME_DESC("name.desc"),
                ORIGINAL_NAME_ASC("original_name.asc"),
                ORIGINAL_NAME_DESC("original_name.desc"),
                POPULARITY_ASC("popularity.asc"),
                POPULARITY_DESC("popularity.desc"),
                VOTE_AVERAGE_ASC("vote_average.asc"),
                VOTE_AVERAGE_DESC("vote_average.desc"),
                VOTE_COUNT_ASC("vote_count.asc"),
                VOTE_COUNT_DESC("vote_count.desc");

                private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
                private final String value;

                Tv(String str) {
                    this.value = str;
                }

                public static h41 getEntries() {
                    return $ENTRIES;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            private SortBy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum TimeWindow {
            DAY("day"),
            WEEK("week");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            TimeWindow(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        private Params() {
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class WithBuilder<T> {
            private String value;

            public WithBuilder(int i) {
                this.value = "";
                this.value = "" + i;
            }

            public final WithBuilder<T> and(int i) {
                this.value = cd2.m(i, this.value, ",");
                return this;
            }

            public final WithBuilder<T> or(int i) {
                this.value = cd2.m(i, this.value, "|");
                return this;
            }

            public String toString() {
                return this.value;
            }

            public WithBuilder(String str) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                this.value = "";
                this.value = t00.p("", str);
            }

            public final WithBuilder<T> and(String str) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                this.value = sc0.f(this.value, ",", str);
                return this;
            }

            public final WithBuilder<T> or(String str) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                this.value = sc0.f(this.value, "|", str);
                return this;
            }

            public WithBuilder(T t) {
                xv1.f(t, "any");
                this.value = "";
                this.value = "" + t;
            }

            public final WithBuilder<T> and(T t) {
                xv1.f(t, "any");
                this.value = this.value + "," + t;
                return this;
            }

            public final WithBuilder<T> or(T t) {
                xv1.f(t, "any");
                this.value = this.value + "|" + t;
                return this;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class WatchProviderResult {
        private final Integer id;
        private final Map<String, Providers> results;

        public WatchProviderResult(Integer num, Map<String, Providers> map) {
            xv1.f(map, "results");
            this.id = num;
            this.results = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WatchProviderResult copy$default(WatchProviderResult watchProviderResult, Integer num, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                num = watchProviderResult.id;
            }
            if ((i & 2) != 0) {
                map = watchProviderResult.results;
            }
            return watchProviderResult.copy(num, map);
        }

        public final Integer component1() {
            return this.id;
        }

        public final Map<String, Providers> component2() {
            return this.results;
        }

        public final WatchProviderResult copy(Integer num, Map<String, Providers> map) {
            xv1.f(map, "results");
            return new WatchProviderResult(num, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WatchProviderResult)) {
                return false;
            }
            WatchProviderResult watchProviderResult = (WatchProviderResult) obj;
            return xv1.a(this.id, watchProviderResult.id) && xv1.a(this.results, watchProviderResult.results);
        }

        public final Integer getId() {
            return this.id;
        }

        public final Map<String, Providers> getResults() {
            return this.results;
        }

        public int hashCode() {
            Integer num = this.id;
            return this.results.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "WatchProviderResult(id=" + this.id + ", results=" + this.results + ")";
        }

        public /* synthetic */ WatchProviderResult(Integer num, Map map, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : num, map);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Providers {
        private final List<Provider> buy;
        private final List<Provider> flatrate;
        private final String link;

        public Providers(String str, List<Provider> list, List<Provider> list2) {
            xv1.f(str, "link");
            xv1.f(list, "flatrate");
            xv1.f(list2, "buy");
            this.link = str;
            this.flatrate = list;
            this.buy = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Providers copy$default(Providers providers, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = providers.link;
            }
            if ((i & 2) != 0) {
                list = providers.flatrate;
            }
            if ((i & 4) != 0) {
                list2 = providers.buy;
            }
            return providers.copy(str, list, list2);
        }

        public final String component1() {
            return this.link;
        }

        public final List<Provider> component2() {
            return this.flatrate;
        }

        public final List<Provider> component3() {
            return this.buy;
        }

        public final Providers copy(String str, List<Provider> list, List<Provider> list2) {
            xv1.f(str, "link");
            xv1.f(list, "flatrate");
            xv1.f(list2, "buy");
            return new Providers(str, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Providers)) {
                return false;
            }
            Providers providers = (Providers) obj;
            return xv1.a(this.link, providers.link) && xv1.a(this.flatrate, providers.flatrate) && xv1.a(this.buy, providers.buy);
        }

        public final List<Provider> getBuy() {
            return this.buy;
        }

        public final List<Provider> getFlatrate() {
            return this.flatrate;
        }

        public final String getLink() {
            return this.link;
        }

        public int hashCode() {
            return this.buy.hashCode() + cd2.i(this.flatrate, this.link.hashCode() * 31, 31);
        }

        public String toString() {
            return "Providers(link=" + this.link + ", flatrate=" + this.flatrate + ", buy=" + this.buy + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Providers(String str, List list, List list2, int i, tp0 tp0Var) {
            int i2 = i & 2;
            j21 j21Var = j21.R;
            this(str, i2 != 0 ? j21Var : list, (i & 4) != 0 ? j21Var : list2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Company {

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("logo_path")
        private final String logoPath;

        @ls3("name")
        private final String name;

        @ls3("origin_country")
        private final String originCountry;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum CompanyId {
            CENTURY_STUDIOS(127928),
            COLUMBIA_PICTURES(5),
            NETFLIX_INTERNATIONAL_PICTURES(145174),
            NEW_LINE_CINEMA(12),
            PARAMOUNT_PICTURES(107355),
            TRISTAR_PICTURES(559),
            UNIVERSAL(33),
            WALT_DISNEY_PICTURES(2),
            WARNER_BROS_PICTURES(174),
            HBO_FILMS(7429);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            CompanyId(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        public Company(int i, String str, String str2, String str3) {
            this.id = i;
            this.logoPath = str;
            this.name = str2;
            this.originCountry = str3;
        }

        public static /* synthetic */ Company copy$default(Company company, int i, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = company.id;
            }
            if ((i2 & 2) != 0) {
                str = company.logoPath;
            }
            if ((i2 & 4) != 0) {
                str2 = company.name;
            }
            if ((i2 & 8) != 0) {
                str3 = company.originCountry;
            }
            return company.copy(i, str, str2, str3);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.logoPath;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.originCountry;
        }

        public final Company copy(int i, String str, String str2, String str3) {
            return new Company(i, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Company)) {
                return false;
            }
            Company company = (Company) obj;
            return this.id == company.id && xv1.a(this.logoPath, company.logoPath) && xv1.a(this.name, company.name) && xv1.a(this.originCountry, company.originCountry);
        }

        public final int getId() {
            return this.id;
        }

        public final String getLogoPath() {
            return this.logoPath;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOriginCountry() {
            return this.originCountry;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.logoPath;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.originCountry;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            int i = this.id;
            String str = this.logoPath;
            return u95.g(u95.h("Company(id=", ", logoPath=", str, ", name=", i), this.name, ", originCountry=", this.originCountry, ")");
        }

        public /* synthetic */ Company(int i, String str, String str2, String str3, int i2, tp0 tp0Var) {
            this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PageResult<T> {

        @ls3(Params.Key.PAGE)
        private final int page;

        @ls3("results")
        private final List<T> results;

        @ls3("total_pages")
        private final int totalPages;

        @ls3("total_results")
        private final int totalResults;

        /* JADX WARN: Multi-variable type inference failed */
        public PageResult(int i, List<? extends T> list, int i2, int i3) {
            xv1.f(list, "results");
            this.page = i;
            this.results = list;
            this.totalPages = i2;
            this.totalResults = i3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PageResult copy$default(PageResult pageResult, int i, List list, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = pageResult.page;
            }
            if ((i4 & 2) != 0) {
                list = pageResult.results;
            }
            if ((i4 & 4) != 0) {
                i2 = pageResult.totalPages;
            }
            if ((i4 & 8) != 0) {
                i3 = pageResult.totalResults;
            }
            return pageResult.copy(i, list, i2, i3);
        }

        public final int component1() {
            return this.page;
        }

        public final List<T> component2() {
            return this.results;
        }

        public final int component3() {
            return this.totalPages;
        }

        public final int component4() {
            return this.totalResults;
        }

        public final PageResult<T> copy(int i, List<? extends T> list, int i2, int i3) {
            xv1.f(list, "results");
            return new PageResult<>(i, list, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageResult)) {
                return false;
            }
            PageResult pageResult = (PageResult) obj;
            return this.page == pageResult.page && xv1.a(this.results, pageResult.results) && this.totalPages == pageResult.totalPages && this.totalResults == pageResult.totalResults;
        }

        public final int getPage() {
            return this.page;
        }

        public final List<T> getResults() {
            return this.results;
        }

        public final int getTotalPages() {
            return this.totalPages;
        }

        public final int getTotalResults() {
            return this.totalResults;
        }

        public int hashCode() {
            return Integer.hashCode(this.totalResults) + cd2.e(this.totalPages, cd2.i(this.results, Integer.hashCode(this.page) * 31, 31), 31);
        }

        public String toString() {
            return "PageResult(page=" + this.page + ", results=" + this.results + ", totalPages=" + this.totalPages + ", totalResults=" + this.totalResults + ")";
        }

        public /* synthetic */ PageResult(int i, List list, int i2, int i3, int i4, tp0 tp0Var) {
            this(i, (i4 & 2) != 0 ? j21.R : list, i2, i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Network {

        @ls3("headquarters")
        private final String headquarters;

        @ls3("homepage")
        private final String homepage;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("images")
        private final NetworkImages images;

        @ls3("logo_path")
        private final String logoPath;

        @ls3("name")
        private final String name;

        @ls3("origin_country")
        private final String originCountry;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class LogoImage {

            @ls3("file_path")
            private final String filePath;

            public LogoImage(String str) {
                this.filePath = str;
            }

            public static /* synthetic */ LogoImage copy$default(LogoImage logoImage, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = logoImage.filePath;
                }
                return logoImage.copy(str);
            }

            public final String component1() {
                return this.filePath;
            }

            public final LogoImage copy(String str) {
                return new LogoImage(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LogoImage) && xv1.a(this.filePath, ((LogoImage) obj).filePath);
            }

            public final String getFilePath() {
                return this.filePath;
            }

            public int hashCode() {
                String str = this.filePath;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return cd2.p("LogoImage(filePath=", this.filePath, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum NetworkId {
            ABC(2),
            ADULT_SWIM(80),
            AMAZON(1024),
            AMC(174),
            ANIMAL_PLANET(91),
            APPLE_TV(2552),
            A_AND_E(129),
            BBC_AMERICA(493),
            BRAVO(74),
            CBS(16),
            COMEDY_CENTRAL(47),
            DISNEY_PLUS(2739),
            ESPN(29),
            FOX(19),
            FUJI_TV(2),
            FX(88),
            HBO(49),
            HISTORY(65),
            HULU(453),
            LIFETIME(34),
            NATIONAL_GEOGRAPHIC(43),
            NBC(6),
            NETFLIX(213),
            NICKELODEON(13),
            PARAMOUNT_PLUS(4330),
            PBS(14),
            PEACOCK(3353),
            SHOWTIME(67),
            SYFY(77),
            THE_CW(71),
            TNT(41),
            USA(30),
            VH1(158),
            YOUTUBE_PREMIUM(1436);

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final int id;

            NetworkId(int i) {
                this.id = i;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final int getId() {
                return this.id;
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.valueOf(this.id);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class NetworkImages {

            @ls3("logos")
            private final List<LogoImage> logos;

            /* JADX WARN: Multi-variable type inference failed */
            public NetworkImages() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NetworkImages copy$default(NetworkImages networkImages, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = networkImages.logos;
                }
                return networkImages.copy(list);
            }

            public final List<LogoImage> component1() {
                return this.logos;
            }

            public final NetworkImages copy(List<LogoImage> list) {
                xv1.f(list, "logos");
                return new NetworkImages(list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NetworkImages) && xv1.a(this.logos, ((NetworkImages) obj).logos);
            }

            public final List<LogoImage> getLogos() {
                return this.logos;
            }

            public int hashCode() {
                return this.logos.hashCode();
            }

            public String toString() {
                return "NetworkImages(logos=" + this.logos + ")";
            }

            public NetworkImages(List<LogoImage> list) {
                xv1.f(list, "logos");
                this.logos = list;
            }

            public /* synthetic */ NetworkImages(List list, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? j21.R : list);
            }
        }

        public Network(int i, String str, String str2, String str3, String str4, NetworkImages networkImages, String str5) {
            this.id = i;
            this.name = str;
            this.originCountry = str2;
            this.headquarters = str3;
            this.homepage = str4;
            this.images = networkImages;
            this.logoPath = str5;
        }

        public static /* synthetic */ Network copy$default(Network network, int i, String str, String str2, String str3, String str4, NetworkImages networkImages, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = network.id;
            }
            if ((i2 & 2) != 0) {
                str = network.name;
            }
            if ((i2 & 4) != 0) {
                str2 = network.originCountry;
            }
            if ((i2 & 8) != 0) {
                str3 = network.headquarters;
            }
            if ((i2 & 16) != 0) {
                str4 = network.homepage;
            }
            if ((i2 & 32) != 0) {
                networkImages = network.images;
            }
            if ((i2 & 64) != 0) {
                str5 = network.logoPath;
            }
            NetworkImages networkImages2 = networkImages;
            String str6 = str5;
            String str7 = str4;
            String str8 = str2;
            return network.copy(i, str, str8, str3, str7, networkImages2, str6);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.originCountry;
        }

        public final String component4() {
            return this.headquarters;
        }

        public final String component5() {
            return this.homepage;
        }

        public final NetworkImages component6() {
            return this.images;
        }

        public final String component7() {
            return this.logoPath;
        }

        public final Network copy(int i, String str, String str2, String str3, String str4, NetworkImages networkImages, String str5) {
            return new Network(i, str, str2, str3, str4, networkImages, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Network)) {
                return false;
            }
            Network network = (Network) obj;
            return this.id == network.id && xv1.a(this.name, network.name) && xv1.a(this.originCountry, network.originCountry) && xv1.a(this.headquarters, network.headquarters) && xv1.a(this.homepage, network.homepage) && xv1.a(this.images, network.images) && xv1.a(this.logoPath, network.logoPath);
        }

        public final String getHeadquarters() {
            return this.headquarters;
        }

        public final String getHomepage() {
            return this.homepage;
        }

        public final int getId() {
            return this.id;
        }

        public final NetworkImages getImages() {
            return this.images;
        }

        public final String getLogoPath() {
            return this.logoPath;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOriginCountry() {
            return this.originCountry;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.originCountry;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.headquarters;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.homepage;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            NetworkImages networkImages = this.images;
            int iHashCode6 = (iHashCode5 + (networkImages == null ? 0 : networkImages.hashCode())) * 31;
            String str5 = this.logoPath;
            return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            int i = this.id;
            String str = this.name;
            String str2 = this.originCountry;
            String str3 = this.headquarters;
            String str4 = this.homepage;
            NetworkImages networkImages = this.images;
            String str5 = this.logoPath;
            StringBuilder sbH = u95.h("Network(id=", ", name=", str, ", originCountry=", i);
            sc0.u(sbH, str2, ", headquarters=", str3, ", homepage=");
            sbH.append(str4);
            sbH.append(", images=");
            sbH.append(networkImages);
            sbH.append(", logoPath=");
            return sc0.i(sbH, str5, ")");
        }

        public /* synthetic */ Network(int i, String str, String str2, String str3, String str4, NetworkImages networkImages, String str5, int i2, tp0 tp0Var) {
            this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : networkImages, (i2 & 64) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Season {

        @ls3("air_date")
        private final String airDate;

        @ls3("episode_count")
        private final Integer episodeCount;

        @ls3("episodes")
        private final List<Episode> episodes;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("name")
        private final String name;

        @ls3("overview")
        private final String overview;

        @ls3("poster_path")
        private final String posterPath;

        @ls3("season_number")
        private final int seasonNumber;

        public Season(int i, String str, Integer num, String str2, String str3, int i2, String str4, List<Episode> list) {
            xv1.f(str2, "name");
            this.id = i;
            this.airDate = str;
            this.episodeCount = num;
            this.name = str2;
            this.posterPath = str3;
            this.seasonNumber = i2;
            this.overview = str4;
            this.episodes = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Season copy$default(Season season, int i, String str, Integer num, String str2, String str3, int i2, String str4, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = season.id;
            }
            if ((i3 & 2) != 0) {
                str = season.airDate;
            }
            if ((i3 & 4) != 0) {
                num = season.episodeCount;
            }
            if ((i3 & 8) != 0) {
                str2 = season.name;
            }
            if ((i3 & 16) != 0) {
                str3 = season.posterPath;
            }
            if ((i3 & 32) != 0) {
                i2 = season.seasonNumber;
            }
            if ((i3 & 64) != 0) {
                str4 = season.overview;
            }
            if ((i3 & 128) != 0) {
                list = season.episodes;
            }
            String str5 = str4;
            List list2 = list;
            String str6 = str3;
            int i4 = i2;
            return season.copy(i, str, num, str2, str6, i4, str5, list2);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.airDate;
        }

        public final Integer component3() {
            return this.episodeCount;
        }

        public final String component4() {
            return this.name;
        }

        public final String component5() {
            return this.posterPath;
        }

        public final int component6() {
            return this.seasonNumber;
        }

        public final String component7() {
            return this.overview;
        }

        public final List<Episode> component8() {
            return this.episodes;
        }

        public final Season copy(int i, String str, Integer num, String str2, String str3, int i2, String str4, List<Episode> list) {
            xv1.f(str2, "name");
            return new Season(i, str, num, str2, str3, i2, str4, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Season)) {
                return false;
            }
            Season season = (Season) obj;
            return this.id == season.id && xv1.a(this.airDate, season.airDate) && xv1.a(this.episodeCount, season.episodeCount) && xv1.a(this.name, season.name) && xv1.a(this.posterPath, season.posterPath) && this.seasonNumber == season.seasonNumber && xv1.a(this.overview, season.overview) && xv1.a(this.episodes, season.episodes);
        }

        public final String getAirDate() {
            return this.airDate;
        }

        public final Integer getEpisodeCount() {
            return this.episodeCount;
        }

        public final List<Episode> getEpisodes() {
            return this.episodes;
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getPosterPath() {
            return this.posterPath;
        }

        public final int getSeasonNumber() {
            return this.seasonNumber;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.airDate;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.episodeCount;
            int iC = sc0.c((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.name);
            String str2 = this.posterPath;
            int iE = cd2.e(this.seasonNumber, (iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
            String str3 = this.overview;
            int iHashCode3 = (iE + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<Episode> list = this.episodes;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            int i = this.id;
            String str = this.airDate;
            Integer num = this.episodeCount;
            String str2 = this.name;
            String str3 = this.posterPath;
            int i2 = this.seasonNumber;
            String str4 = this.overview;
            List<Episode> list = this.episodes;
            StringBuilder sbH = u95.h("Season(id=", ", airDate=", str, ", episodeCount=", i);
            sbH.append(num);
            sbH.append(", name=");
            sbH.append(str2);
            sbH.append(", posterPath=");
            sbH.append(str3);
            sbH.append(", seasonNumber=");
            sbH.append(i2);
            sbH.append(", overview=");
            sbH.append(str4);
            sbH.append(", episodes=");
            sbH.append(list);
            sbH.append(")");
            return sbH.toString();
        }

        public /* synthetic */ Season(int i, String str, Integer num, String str2, String str3, int i2, String str4, List list, int i3, tp0 tp0Var) {
            this(i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : num, str2, str3, i2, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : list);
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Detail {

            @ls3("air_date")
            private final String airDate;

            @ls3("episode_count")
            private final Integer episodeCount;

            @ls3("episodes")
            private final List<Episode> episodes;

            @ls3("external_ids")
            private final ExternalIds externalIds;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("images")
            private final Images images;

            @ls3("name")
            private final String name;

            @ls3("overview")
            private final String overview;

            @ls3("poster_path")
            private final String posterPath;

            @ls3("season_number")
            private final int seasonNumber;

            @ls3("videos")
            private final Result<Video> videos;

            @ls3("vote_average")
            private final Float voteAverage;

            public Detail(int i, String str, Integer num, String str2, String str3, int i2, String str4, Float f, List<Episode> list, ExternalIds externalIds, Result<Video> result, Images images) {
                xv1.f(str2, "name");
                xv1.f(str4, "overview");
                this.id = i;
                this.airDate = str;
                this.episodeCount = num;
                this.name = str2;
                this.posterPath = str3;
                this.seasonNumber = i2;
                this.overview = str4;
                this.voteAverage = f;
                this.episodes = list;
                this.externalIds = externalIds;
                this.videos = result;
                this.images = images;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Detail copy$default(Detail detail, int i, String str, Integer num, String str2, String str3, int i2, String str4, Float f, List list, ExternalIds externalIds, Result result, Images images, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = detail.id;
                }
                if ((i3 & 2) != 0) {
                    str = detail.airDate;
                }
                if ((i3 & 4) != 0) {
                    num = detail.episodeCount;
                }
                if ((i3 & 8) != 0) {
                    str2 = detail.name;
                }
                if ((i3 & 16) != 0) {
                    str3 = detail.posterPath;
                }
                if ((i3 & 32) != 0) {
                    i2 = detail.seasonNumber;
                }
                if ((i3 & 64) != 0) {
                    str4 = detail.overview;
                }
                if ((i3 & 128) != 0) {
                    f = detail.voteAverage;
                }
                if ((i3 & 256) != 0) {
                    list = detail.episodes;
                }
                if ((i3 & 512) != 0) {
                    externalIds = detail.externalIds;
                }
                if ((i3 & 1024) != 0) {
                    result = detail.videos;
                }
                if ((i3 & 2048) != 0) {
                    images = detail.images;
                }
                Result result2 = result;
                Images images2 = images;
                List list2 = list;
                ExternalIds externalIds2 = externalIds;
                String str5 = str4;
                Float f2 = f;
                String str6 = str3;
                int i4 = i2;
                return detail.copy(i, str, num, str2, str6, i4, str5, f2, list2, externalIds2, result2, images2);
            }

            public final int component1() {
                return this.id;
            }

            public final ExternalIds component10() {
                return this.externalIds;
            }

            public final Result<Video> component11() {
                return this.videos;
            }

            public final Images component12() {
                return this.images;
            }

            public final String component2() {
                return this.airDate;
            }

            public final Integer component3() {
                return this.episodeCount;
            }

            public final String component4() {
                return this.name;
            }

            public final String component5() {
                return this.posterPath;
            }

            public final int component6() {
                return this.seasonNumber;
            }

            public final String component7() {
                return this.overview;
            }

            public final Float component8() {
                return this.voteAverage;
            }

            public final List<Episode> component9() {
                return this.episodes;
            }

            public final Detail copy(int i, String str, Integer num, String str2, String str3, int i2, String str4, Float f, List<Episode> list, ExternalIds externalIds, Result<Video> result, Images images) {
                xv1.f(str2, "name");
                xv1.f(str4, "overview");
                return new Detail(i, str, num, str2, str3, i2, str4, f, list, externalIds, result, images);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Detail)) {
                    return false;
                }
                Detail detail = (Detail) obj;
                return this.id == detail.id && xv1.a(this.airDate, detail.airDate) && xv1.a(this.episodeCount, detail.episodeCount) && xv1.a(this.name, detail.name) && xv1.a(this.posterPath, detail.posterPath) && this.seasonNumber == detail.seasonNumber && xv1.a(this.overview, detail.overview) && xv1.a(this.voteAverage, detail.voteAverage) && xv1.a(this.episodes, detail.episodes) && xv1.a(this.externalIds, detail.externalIds) && xv1.a(this.videos, detail.videos) && xv1.a(this.images, detail.images);
            }

            public final String getAirDate() {
                return this.airDate;
            }

            public final Integer getEpisodeCount() {
                return this.episodeCount;
            }

            public final List<Episode> getEpisodes() {
                return this.episodes;
            }

            public final ExternalIds getExternalIds() {
                return this.externalIds;
            }

            public final int getId() {
                return this.id;
            }

            public final Images getImages() {
                return this.images;
            }

            public final String getName() {
                return this.name;
            }

            public final String getOverview() {
                return this.overview;
            }

            public final String getPosterPath() {
                return this.posterPath;
            }

            public final int getSeasonNumber() {
                return this.seasonNumber;
            }

            public final Result<Video> getVideos() {
                return this.videos;
            }

            public final Float getVoteAverage() {
                return this.voteAverage;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.id) * 31;
                String str = this.airDate;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Integer num = this.episodeCount;
                int iC = sc0.c((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.name);
                String str2 = this.posterPath;
                int iC2 = sc0.c(cd2.e(this.seasonNumber, (iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.overview);
                Float f = this.voteAverage;
                int iHashCode3 = (iC2 + (f == null ? 0 : f.hashCode())) * 31;
                List<Episode> list = this.episodes;
                int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                ExternalIds externalIds = this.externalIds;
                int iHashCode5 = (iHashCode4 + (externalIds == null ? 0 : externalIds.hashCode())) * 31;
                Result<Video> result = this.videos;
                int iHashCode6 = (iHashCode5 + (result == null ? 0 : result.hashCode())) * 31;
                Images images = this.images;
                return iHashCode6 + (images != null ? images.hashCode() : 0);
            }

            public String toString() {
                int i = this.id;
                String str = this.airDate;
                Integer num = this.episodeCount;
                String str2 = this.name;
                String str3 = this.posterPath;
                int i2 = this.seasonNumber;
                String str4 = this.overview;
                Float f = this.voteAverage;
                List<Episode> list = this.episodes;
                ExternalIds externalIds = this.externalIds;
                Result<Video> result = this.videos;
                Images images = this.images;
                StringBuilder sbH = u95.h("Detail(id=", ", airDate=", str, ", episodeCount=", i);
                sbH.append(num);
                sbH.append(", name=");
                sbH.append(str2);
                sbH.append(", posterPath=");
                sbH.append(str3);
                sbH.append(", seasonNumber=");
                sbH.append(i2);
                sbH.append(", overview=");
                sbH.append(str4);
                sbH.append(", voteAverage=");
                sbH.append(f);
                sbH.append(", episodes=");
                sbH.append(list);
                sbH.append(", externalIds=");
                sbH.append(externalIds);
                sbH.append(", videos=");
                sbH.append(result);
                sbH.append(", images=");
                sbH.append(images);
                sbH.append(")");
                return sbH.toString();
            }

            public /* synthetic */ Detail(int i, String str, Integer num, String str2, String str3, int i2, String str4, Float f, List list, ExternalIds externalIds, Result result, Images images, int i3, tp0 tp0Var) {
                this(i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : num, str2, str3, i2, str4, (i3 & 128) != 0 ? null : f, (i3 & 256) != 0 ? null : list, (i3 & 512) != 0 ? null : externalIds, (i3 & 1024) != 0 ? null : result, (i3 & 2048) != 0 ? null : images);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Video {

        @ls3(TranslateLanguage.INDONESIAN)
        private final String id;

        @ls3("iso_3166_1")
        private final String iso3166;

        @ls3("iso_639_1")
        private final String iso639;

        @ls3("key")
        private final String key;

        @ls3("name")
        private final String name;

        @ls3("published_at")
        private final String publishedAt;

        @ls3("site")
        private final VideoSite site;

        @ls3("size")
        private final Integer size;

        @ls3("type")
        private final VideoType type;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum VideoSite {
            YOUTUBE("YouTube"),
            VIMEO("Vimeo");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            VideoSite(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public enum VideoType {
            TRAILER("Trailer"),
            TEASER("Teaser"),
            CLIP("Clip"),
            FEATURETTE("Featurette"),
            BLOOPERS("Bloopers"),
            OPENING_CREDITS("Opening Credits"),
            BEHIND_THE_SCENES("Behind the Scenes");

            private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());
            private final String value;

            VideoType(String str) {
                this.value = str;
            }

            public static h41 getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public Video(String str, String str2, String str3, String str4, VideoSite videoSite, String str5, Integer num, VideoType videoType, String str6) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            this.id = str;
            this.iso639 = str2;
            this.iso3166 = str3;
            this.key = str4;
            this.site = videoSite;
            this.name = str5;
            this.size = num;
            this.type = videoType;
            this.publishedAt = str6;
        }

        public static /* synthetic */ Video copy$default(Video video, String str, String str2, String str3, String str4, VideoSite videoSite, String str5, Integer num, VideoType videoType, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = video.id;
            }
            if ((i & 2) != 0) {
                str2 = video.iso639;
            }
            if ((i & 4) != 0) {
                str3 = video.iso3166;
            }
            if ((i & 8) != 0) {
                str4 = video.key;
            }
            if ((i & 16) != 0) {
                videoSite = video.site;
            }
            if ((i & 32) != 0) {
                str5 = video.name;
            }
            if ((i & 64) != 0) {
                num = video.size;
            }
            if ((i & 128) != 0) {
                videoType = video.type;
            }
            if ((i & 256) != 0) {
                str6 = video.publishedAt;
            }
            VideoType videoType2 = videoType;
            String str7 = str6;
            String str8 = str5;
            Integer num2 = num;
            VideoSite videoSite2 = videoSite;
            String str9 = str3;
            return video.copy(str, str2, str9, str4, videoSite2, str8, num2, videoType2, str7);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.iso639;
        }

        public final String component3() {
            return this.iso3166;
        }

        public final String component4() {
            return this.key;
        }

        public final VideoSite component5() {
            return this.site;
        }

        public final String component6() {
            return this.name;
        }

        public final Integer component7() {
            return this.size;
        }

        public final VideoType component8() {
            return this.type;
        }

        public final String component9() {
            return this.publishedAt;
        }

        public final Video copy(String str, String str2, String str3, String str4, VideoSite videoSite, String str5, Integer num, VideoType videoType, String str6) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            return new Video(str, str2, str3, str4, videoSite, str5, num, videoType, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Video)) {
                return false;
            }
            Video video = (Video) obj;
            return xv1.a(this.id, video.id) && xv1.a(this.iso639, video.iso639) && xv1.a(this.iso3166, video.iso3166) && xv1.a(this.key, video.key) && this.site == video.site && xv1.a(this.name, video.name) && xv1.a(this.size, video.size) && this.type == video.type && xv1.a(this.publishedAt, video.publishedAt);
        }

        public final String getId() {
            return this.id;
        }

        public final String getIso3166() {
            return this.iso3166;
        }

        public final String getIso639() {
            return this.iso639;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPublishedAt() {
            return this.publishedAt;
        }

        public final VideoSite getSite() {
            return this.site;
        }

        public final Integer getSize() {
            return this.size;
        }

        public final VideoType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.iso639;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.iso3166;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.key;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            VideoSite videoSite = this.site;
            int iHashCode5 = (iHashCode4 + (videoSite == null ? 0 : videoSite.hashCode())) * 31;
            String str4 = this.name;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.size;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            VideoType videoType = this.type;
            int iHashCode8 = (iHashCode7 + (videoType == null ? 0 : videoType.hashCode())) * 31;
            String str5 = this.publishedAt;
            return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.iso639;
            String str3 = this.iso3166;
            String str4 = this.key;
            VideoSite videoSite = this.site;
            String str5 = this.name;
            Integer num = this.size;
            VideoType videoType = this.type;
            String str6 = this.publishedAt;
            StringBuilder sbT = t00.t("Video(id=", str, ", iso639=", str2, ", iso3166=");
            sc0.u(sbT, str3, ", key=", str4, ", site=");
            sbT.append(videoSite);
            sbT.append(", name=");
            sbT.append(str5);
            sbT.append(", size=");
            sbT.append(num);
            sbT.append(", type=");
            sbT.append(videoType);
            sbT.append(", publishedAt=");
            return sc0.i(sbT, str6, ")");
        }

        public /* synthetic */ Video(String str, String str2, String str3, String str4, VideoSite videoSite, String str5, Integer num, VideoType videoType, String str6, int i, tp0 tp0Var) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : videoSite, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : videoType, (i & 256) != 0 ? null : str6);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Cast {

        @ls3("adult")
        private final boolean adult;

        @ls3("cast_id")
        private final Integer castId;

        @ls3("character")
        private final String character;

        @ls3("credit_id")
        private final String creditId;

        @ls3("gender")
        private final Person.Gender gender;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("known_for_department")
        private final Person.Department knownForDepartment;

        @ls3("name")
        private final String name;

        @ls3("order")
        private final int order;

        @ls3("original_name")
        private final String originalName;

        @ls3("popularity")
        private final Float popularity;

        @ls3("profile_path")
        private final String profilePath;

        public Cast(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, Integer num, String str4, String str5, int i2) {
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            xv1.f(str4, "character");
            xv1.f(str5, "creditId");
            this.adult = z;
            this.gender = gender;
            this.id = i;
            this.knownForDepartment = department;
            this.name = str;
            this.originalName = str2;
            this.popularity = f;
            this.profilePath = str3;
            this.castId = num;
            this.character = str4;
            this.creditId = str5;
            this.order = i2;
        }

        public static /* synthetic */ Cast copy$default(Cast cast, boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, Integer num, String str4, String str5, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = cast.adult;
            }
            if ((i3 & 2) != 0) {
                gender = cast.gender;
            }
            if ((i3 & 4) != 0) {
                i = cast.id;
            }
            if ((i3 & 8) != 0) {
                department = cast.knownForDepartment;
            }
            if ((i3 & 16) != 0) {
                str = cast.name;
            }
            if ((i3 & 32) != 0) {
                str2 = cast.originalName;
            }
            if ((i3 & 64) != 0) {
                f = cast.popularity;
            }
            if ((i3 & 128) != 0) {
                str3 = cast.profilePath;
            }
            if ((i3 & 256) != 0) {
                num = cast.castId;
            }
            if ((i3 & 512) != 0) {
                str4 = cast.character;
            }
            if ((i3 & 1024) != 0) {
                str5 = cast.creditId;
            }
            if ((i3 & 2048) != 0) {
                i2 = cast.order;
            }
            String str6 = str5;
            int i4 = i2;
            Integer num2 = num;
            String str7 = str4;
            Float f2 = f;
            String str8 = str3;
            String str9 = str;
            String str10 = str2;
            return cast.copy(z, gender, i, department, str9, str10, f2, str8, num2, str7, str6, i4);
        }

        public final boolean component1() {
            return this.adult;
        }

        public final String component10() {
            return this.character;
        }

        public final String component11() {
            return this.creditId;
        }

        public final int component12() {
            return this.order;
        }

        public final Person.Gender component2() {
            return this.gender;
        }

        public final int component3() {
            return this.id;
        }

        public final Person.Department component4() {
            return this.knownForDepartment;
        }

        public final String component5() {
            return this.name;
        }

        public final String component6() {
            return this.originalName;
        }

        public final Float component7() {
            return this.popularity;
        }

        public final String component8() {
            return this.profilePath;
        }

        public final Integer component9() {
            return this.castId;
        }

        public final Cast copy(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, Integer num, String str4, String str5, int i2) {
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            xv1.f(str4, "character");
            xv1.f(str5, "creditId");
            return new Cast(z, gender, i, department, str, str2, f, str3, num, str4, str5, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Cast)) {
                return false;
            }
            Cast cast = (Cast) obj;
            return this.adult == cast.adult && this.gender == cast.gender && this.id == cast.id && this.knownForDepartment == cast.knownForDepartment && xv1.a(this.name, cast.name) && xv1.a(this.originalName, cast.originalName) && xv1.a(this.popularity, cast.popularity) && xv1.a(this.profilePath, cast.profilePath) && xv1.a(this.castId, cast.castId) && xv1.a(this.character, cast.character) && xv1.a(this.creditId, cast.creditId) && this.order == cast.order;
        }

        public final boolean getAdult() {
            return this.adult;
        }

        public final Integer getCastId() {
            return this.castId;
        }

        public final String getCharacter() {
            return this.character;
        }

        public final String getCreditId() {
            return this.creditId;
        }

        public final Person.Gender getGender() {
            return this.gender;
        }

        public final int getId() {
            return this.id;
        }

        public final Person.Department getKnownForDepartment() {
            return this.knownForDepartment;
        }

        public final String getName() {
            return this.name;
        }

        public final int getOrder() {
            return this.order;
        }

        public final String getOriginalName() {
            return this.originalName;
        }

        public final Float getPopularity() {
            return this.popularity;
        }

        public final String getProfilePath() {
            return this.profilePath;
        }

        public int hashCode() {
            int iE = cd2.e(this.id, (this.gender.hashCode() + (Boolean.hashCode(this.adult) * 31)) * 31, 31);
            Person.Department department = this.knownForDepartment;
            int iC = sc0.c((iE + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
            String str = this.originalName;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            Float f = this.popularity;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            String str2 = this.profilePath;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.castId;
            return Integer.hashCode(this.order) + sc0.c(sc0.c((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31, 31, this.character), 31, this.creditId);
        }

        public String toString() {
            boolean z = this.adult;
            Person.Gender gender = this.gender;
            int i = this.id;
            Person.Department department = this.knownForDepartment;
            String str = this.name;
            String str2 = this.originalName;
            Float f = this.popularity;
            String str3 = this.profilePath;
            Integer num = this.castId;
            String str4 = this.character;
            String str5 = this.creditId;
            int i2 = this.order;
            StringBuilder sb = new StringBuilder("Cast(adult=");
            sb.append(z);
            sb.append(", gender=");
            sb.append(gender);
            sb.append(", id=");
            sb.append(i);
            sb.append(", knownForDepartment=");
            sb.append(department);
            sb.append(", name=");
            sc0.u(sb, str, ", originalName=", str2, ", popularity=");
            sb.append(f);
            sb.append(", profilePath=");
            sb.append(str3);
            sb.append(", castId=");
            sb.append(num);
            sb.append(", character=");
            sb.append(str4);
            sb.append(", creditId=");
            sb.append(str5);
            sb.append(", order=");
            sb.append(i2);
            sb.append(")");
            return sb.toString();
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class AggregateCast {

            @ls3("adult")
            private final boolean adult;

            @ls3("gender")
            private final Person.Gender gender;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("known_for_department")
            private final Person.Department knownForDepartment;

            @ls3("name")
            private final String name;

            @ls3("order")
            private final int order;

            @ls3("original_name")
            private final String originalName;

            @ls3("popularity")
            private final Float popularity;

            @ls3("profile_path")
            private final String profilePath;

            @ls3("roles")
            private final List<Person.Role> roles;

            @ls3("total_episode_count")
            private final int totalEpisodeCount;

            public AggregateCast(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List<Person.Role> list, int i2, int i3) {
                xv1.f(gender, "gender");
                xv1.f(str, "name");
                xv1.f(list, "roles");
                this.adult = z;
                this.gender = gender;
                this.id = i;
                this.knownForDepartment = department;
                this.name = str;
                this.originalName = str2;
                this.popularity = f;
                this.profilePath = str3;
                this.roles = list;
                this.totalEpisodeCount = i2;
                this.order = i3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AggregateCast copy$default(AggregateCast aggregateCast, boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List list, int i2, int i3, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    z = aggregateCast.adult;
                }
                if ((i4 & 2) != 0) {
                    gender = aggregateCast.gender;
                }
                if ((i4 & 4) != 0) {
                    i = aggregateCast.id;
                }
                if ((i4 & 8) != 0) {
                    department = aggregateCast.knownForDepartment;
                }
                if ((i4 & 16) != 0) {
                    str = aggregateCast.name;
                }
                if ((i4 & 32) != 0) {
                    str2 = aggregateCast.originalName;
                }
                if ((i4 & 64) != 0) {
                    f = aggregateCast.popularity;
                }
                if ((i4 & 128) != 0) {
                    str3 = aggregateCast.profilePath;
                }
                if ((i4 & 256) != 0) {
                    list = aggregateCast.roles;
                }
                if ((i4 & 512) != 0) {
                    i2 = aggregateCast.totalEpisodeCount;
                }
                if ((i4 & 1024) != 0) {
                    i3 = aggregateCast.order;
                }
                int i5 = i2;
                int i6 = i3;
                String str4 = str3;
                List list2 = list;
                String str5 = str2;
                Float f2 = f;
                String str6 = str;
                int i7 = i;
                return aggregateCast.copy(z, gender, i7, department, str6, str5, f2, str4, list2, i5, i6);
            }

            public final boolean component1() {
                return this.adult;
            }

            public final int component10() {
                return this.totalEpisodeCount;
            }

            public final int component11() {
                return this.order;
            }

            public final Person.Gender component2() {
                return this.gender;
            }

            public final int component3() {
                return this.id;
            }

            public final Person.Department component4() {
                return this.knownForDepartment;
            }

            public final String component5() {
                return this.name;
            }

            public final String component6() {
                return this.originalName;
            }

            public final Float component7() {
                return this.popularity;
            }

            public final String component8() {
                return this.profilePath;
            }

            public final List<Person.Role> component9() {
                return this.roles;
            }

            public final AggregateCast copy(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List<Person.Role> list, int i2, int i3) {
                xv1.f(gender, "gender");
                xv1.f(str, "name");
                xv1.f(list, "roles");
                return new AggregateCast(z, gender, i, department, str, str2, f, str3, list, i2, i3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AggregateCast)) {
                    return false;
                }
                AggregateCast aggregateCast = (AggregateCast) obj;
                return this.adult == aggregateCast.adult && this.gender == aggregateCast.gender && this.id == aggregateCast.id && this.knownForDepartment == aggregateCast.knownForDepartment && xv1.a(this.name, aggregateCast.name) && xv1.a(this.originalName, aggregateCast.originalName) && xv1.a(this.popularity, aggregateCast.popularity) && xv1.a(this.profilePath, aggregateCast.profilePath) && xv1.a(this.roles, aggregateCast.roles) && this.totalEpisodeCount == aggregateCast.totalEpisodeCount && this.order == aggregateCast.order;
            }

            public final boolean getAdult() {
                return this.adult;
            }

            public final Person.Gender getGender() {
                return this.gender;
            }

            public final int getId() {
                return this.id;
            }

            public final Person.Department getKnownForDepartment() {
                return this.knownForDepartment;
            }

            public final String getName() {
                return this.name;
            }

            public final int getOrder() {
                return this.order;
            }

            public final String getOriginalName() {
                return this.originalName;
            }

            public final Float getPopularity() {
                return this.popularity;
            }

            public final String getProfilePath() {
                return this.profilePath;
            }

            public final List<Person.Role> getRoles() {
                return this.roles;
            }

            public final int getTotalEpisodeCount() {
                return this.totalEpisodeCount;
            }

            public int hashCode() {
                int iE = cd2.e(this.id, (this.gender.hashCode() + (Boolean.hashCode(this.adult) * 31)) * 31, 31);
                Person.Department department = this.knownForDepartment;
                int iC = sc0.c((iE + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
                String str = this.originalName;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                Float f = this.popularity;
                int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
                String str2 = this.profilePath;
                return Integer.hashCode(this.order) + cd2.e(this.totalEpisodeCount, cd2.i(this.roles, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
            }

            public String toString() {
                boolean z = this.adult;
                Person.Gender gender = this.gender;
                int i = this.id;
                Person.Department department = this.knownForDepartment;
                String str = this.name;
                String str2 = this.originalName;
                Float f = this.popularity;
                String str3 = this.profilePath;
                List<Person.Role> list = this.roles;
                int i2 = this.totalEpisodeCount;
                int i3 = this.order;
                StringBuilder sb = new StringBuilder("AggregateCast(adult=");
                sb.append(z);
                sb.append(", gender=");
                sb.append(gender);
                sb.append(", id=");
                sb.append(i);
                sb.append(", knownForDepartment=");
                sb.append(department);
                sb.append(", name=");
                sc0.u(sb, str, ", originalName=", str2, ", popularity=");
                sb.append(f);
                sb.append(", profilePath=");
                sb.append(str3);
                sb.append(", roles=");
                sb.append(list);
                sb.append(", totalEpisodeCount=");
                sb.append(i2);
                sb.append(", order=");
                return sc0.h(sb, i3, ")");
            }

            public /* synthetic */ AggregateCast(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List list, int i2, int i3, int i4, tp0 tp0Var) {
                this((i4 & 1) != 0 ? false : z, gender, i, (i4 & 8) != 0 ? null : department, str, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : f, (i4 & 128) != 0 ? null : str3, list, i2, i3);
            }
        }

        public /* synthetic */ Cast(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, Integer num, String str4, String str5, int i2, int i3, tp0 tp0Var) {
            this((i3 & 1) != 0 ? false : z, gender, i, (i3 & 8) != 0 ? null : department, str, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : f, (i3 & 128) != 0 ? null : str3, (i3 & 256) != 0 ? null : num, str4, str5, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Crew {

        @ls3("adult")
        private final boolean adult;

        @ls3("credit_id")
        private final String creditId;

        @ls3("department")
        private final Person.Department department;

        @ls3("gender")
        private final Person.Gender gender;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("job")
        private final String job;

        @ls3("known_for_department")
        private final Person.Department knownForDepartment;

        @ls3("name")
        private final String name;

        @ls3("original_name")
        private final String originalName;

        @ls3("popularity")
        private final Float popularity;

        @ls3("profile_path")
        private final String profilePath;

        public Crew(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, String str4, Person.Department department2, String str5) {
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            xv1.f(str4, "creditId");
            xv1.f(str5, "job");
            this.adult = z;
            this.gender = gender;
            this.id = i;
            this.knownForDepartment = department;
            this.name = str;
            this.originalName = str2;
            this.popularity = f;
            this.profilePath = str3;
            this.creditId = str4;
            this.department = department2;
            this.job = str5;
        }

        public static /* synthetic */ Crew copy$default(Crew crew, boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, String str4, Person.Department department2, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = crew.adult;
            }
            if ((i2 & 2) != 0) {
                gender = crew.gender;
            }
            if ((i2 & 4) != 0) {
                i = crew.id;
            }
            if ((i2 & 8) != 0) {
                department = crew.knownForDepartment;
            }
            if ((i2 & 16) != 0) {
                str = crew.name;
            }
            if ((i2 & 32) != 0) {
                str2 = crew.originalName;
            }
            if ((i2 & 64) != 0) {
                f = crew.popularity;
            }
            if ((i2 & 128) != 0) {
                str3 = crew.profilePath;
            }
            if ((i2 & 256) != 0) {
                str4 = crew.creditId;
            }
            if ((i2 & 512) != 0) {
                department2 = crew.department;
            }
            if ((i2 & 1024) != 0) {
                str5 = crew.job;
            }
            Person.Department department3 = department2;
            String str6 = str5;
            String str7 = str3;
            String str8 = str4;
            String str9 = str2;
            Float f2 = f;
            String str10 = str;
            int i3 = i;
            return crew.copy(z, gender, i3, department, str10, str9, f2, str7, str8, department3, str6);
        }

        public final boolean component1() {
            return this.adult;
        }

        public final Person.Department component10() {
            return this.department;
        }

        public final String component11() {
            return this.job;
        }

        public final Person.Gender component2() {
            return this.gender;
        }

        public final int component3() {
            return this.id;
        }

        public final Person.Department component4() {
            return this.knownForDepartment;
        }

        public final String component5() {
            return this.name;
        }

        public final String component6() {
            return this.originalName;
        }

        public final Float component7() {
            return this.popularity;
        }

        public final String component8() {
            return this.profilePath;
        }

        public final String component9() {
            return this.creditId;
        }

        public final Crew copy(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, String str4, Person.Department department2, String str5) {
            xv1.f(gender, "gender");
            xv1.f(str, "name");
            xv1.f(str4, "creditId");
            xv1.f(str5, "job");
            return new Crew(z, gender, i, department, str, str2, f, str3, str4, department2, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Crew)) {
                return false;
            }
            Crew crew = (Crew) obj;
            return this.adult == crew.adult && this.gender == crew.gender && this.id == crew.id && this.knownForDepartment == crew.knownForDepartment && xv1.a(this.name, crew.name) && xv1.a(this.originalName, crew.originalName) && xv1.a(this.popularity, crew.popularity) && xv1.a(this.profilePath, crew.profilePath) && xv1.a(this.creditId, crew.creditId) && this.department == crew.department && xv1.a(this.job, crew.job);
        }

        public final boolean getAdult() {
            return this.adult;
        }

        public final String getCreditId() {
            return this.creditId;
        }

        public final Person.Department getDepartment() {
            return this.department;
        }

        public final Person.Gender getGender() {
            return this.gender;
        }

        public final int getId() {
            return this.id;
        }

        public final String getJob() {
            return this.job;
        }

        public final Person.Department getKnownForDepartment() {
            return this.knownForDepartment;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOriginalName() {
            return this.originalName;
        }

        public final Float getPopularity() {
            return this.popularity;
        }

        public final String getProfilePath() {
            return this.profilePath;
        }

        public int hashCode() {
            int iE = cd2.e(this.id, (this.gender.hashCode() + (Boolean.hashCode(this.adult) * 31)) * 31, 31);
            Person.Department department = this.knownForDepartment;
            int iC = sc0.c((iE + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
            String str = this.originalName;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            Float f = this.popularity;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            String str2 = this.profilePath;
            int iC2 = sc0.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.creditId);
            Person.Department department2 = this.department;
            return this.job.hashCode() + ((iC2 + (department2 != null ? department2.hashCode() : 0)) * 31);
        }

        public String toString() {
            boolean z = this.adult;
            Person.Gender gender = this.gender;
            int i = this.id;
            Person.Department department = this.knownForDepartment;
            String str = this.name;
            String str2 = this.originalName;
            Float f = this.popularity;
            String str3 = this.profilePath;
            String str4 = this.creditId;
            Person.Department department2 = this.department;
            String str5 = this.job;
            StringBuilder sb = new StringBuilder("Crew(adult=");
            sb.append(z);
            sb.append(", gender=");
            sb.append(gender);
            sb.append(", id=");
            sb.append(i);
            sb.append(", knownForDepartment=");
            sb.append(department);
            sb.append(", name=");
            sc0.u(sb, str, ", originalName=", str2, ", popularity=");
            sb.append(f);
            sb.append(", profilePath=");
            sb.append(str3);
            sb.append(", creditId=");
            sb.append(str4);
            sb.append(", department=");
            sb.append(department2);
            sb.append(", job=");
            return sc0.i(sb, str5, ")");
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class AggregateCrew {

            @ls3("adult")
            private final boolean adult;

            @ls3("department")
            private final Person.Department department;

            @ls3("gender")
            private final Person.Gender gender;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("jobs")
            private final List<Person.Job> jobs;

            @ls3("known_for_department")
            private final Person.Department knownForDepartment;

            @ls3("name")
            private final String name;

            @ls3("original_name")
            private final String originalName;

            @ls3("popularity")
            private final Float popularity;

            @ls3("profile_path")
            private final String profilePath;

            @ls3("total_episode_count")
            private final int totalEpisodeCount;

            public AggregateCrew(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List<Person.Job> list, Person.Department department2, int i2) {
                xv1.f(gender, "gender");
                xv1.f(str, "name");
                xv1.f(list, "jobs");
                this.adult = z;
                this.gender = gender;
                this.id = i;
                this.knownForDepartment = department;
                this.name = str;
                this.originalName = str2;
                this.popularity = f;
                this.profilePath = str3;
                this.jobs = list;
                this.department = department2;
                this.totalEpisodeCount = i2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AggregateCrew copy$default(AggregateCrew aggregateCrew, boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List list, Person.Department department2, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    z = aggregateCrew.adult;
                }
                if ((i3 & 2) != 0) {
                    gender = aggregateCrew.gender;
                }
                if ((i3 & 4) != 0) {
                    i = aggregateCrew.id;
                }
                if ((i3 & 8) != 0) {
                    department = aggregateCrew.knownForDepartment;
                }
                if ((i3 & 16) != 0) {
                    str = aggregateCrew.name;
                }
                if ((i3 & 32) != 0) {
                    str2 = aggregateCrew.originalName;
                }
                if ((i3 & 64) != 0) {
                    f = aggregateCrew.popularity;
                }
                if ((i3 & 128) != 0) {
                    str3 = aggregateCrew.profilePath;
                }
                if ((i3 & 256) != 0) {
                    list = aggregateCrew.jobs;
                }
                if ((i3 & 512) != 0) {
                    department2 = aggregateCrew.department;
                }
                if ((i3 & 1024) != 0) {
                    i2 = aggregateCrew.totalEpisodeCount;
                }
                Person.Department department3 = department2;
                int i4 = i2;
                String str4 = str3;
                List list2 = list;
                String str5 = str2;
                Float f2 = f;
                String str6 = str;
                int i5 = i;
                return aggregateCrew.copy(z, gender, i5, department, str6, str5, f2, str4, list2, department3, i4);
            }

            public final boolean component1() {
                return this.adult;
            }

            public final Person.Department component10() {
                return this.department;
            }

            public final int component11() {
                return this.totalEpisodeCount;
            }

            public final Person.Gender component2() {
                return this.gender;
            }

            public final int component3() {
                return this.id;
            }

            public final Person.Department component4() {
                return this.knownForDepartment;
            }

            public final String component5() {
                return this.name;
            }

            public final String component6() {
                return this.originalName;
            }

            public final Float component7() {
                return this.popularity;
            }

            public final String component8() {
                return this.profilePath;
            }

            public final List<Person.Job> component9() {
                return this.jobs;
            }

            public final AggregateCrew copy(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List<Person.Job> list, Person.Department department2, int i2) {
                xv1.f(gender, "gender");
                xv1.f(str, "name");
                xv1.f(list, "jobs");
                return new AggregateCrew(z, gender, i, department, str, str2, f, str3, list, department2, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AggregateCrew)) {
                    return false;
                }
                AggregateCrew aggregateCrew = (AggregateCrew) obj;
                return this.adult == aggregateCrew.adult && this.gender == aggregateCrew.gender && this.id == aggregateCrew.id && this.knownForDepartment == aggregateCrew.knownForDepartment && xv1.a(this.name, aggregateCrew.name) && xv1.a(this.originalName, aggregateCrew.originalName) && xv1.a(this.popularity, aggregateCrew.popularity) && xv1.a(this.profilePath, aggregateCrew.profilePath) && xv1.a(this.jobs, aggregateCrew.jobs) && this.department == aggregateCrew.department && this.totalEpisodeCount == aggregateCrew.totalEpisodeCount;
            }

            public final boolean getAdult() {
                return this.adult;
            }

            public final Person.Department getDepartment() {
                return this.department;
            }

            public final Person.Gender getGender() {
                return this.gender;
            }

            public final int getId() {
                return this.id;
            }

            public final List<Person.Job> getJobs() {
                return this.jobs;
            }

            public final Person.Department getKnownForDepartment() {
                return this.knownForDepartment;
            }

            public final String getName() {
                return this.name;
            }

            public final String getOriginalName() {
                return this.originalName;
            }

            public final Float getPopularity() {
                return this.popularity;
            }

            public final String getProfilePath() {
                return this.profilePath;
            }

            public final int getTotalEpisodeCount() {
                return this.totalEpisodeCount;
            }

            public int hashCode() {
                int iE = cd2.e(this.id, (this.gender.hashCode() + (Boolean.hashCode(this.adult) * 31)) * 31, 31);
                Person.Department department = this.knownForDepartment;
                int iC = sc0.c((iE + (department == null ? 0 : department.hashCode())) * 31, 31, this.name);
                String str = this.originalName;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                Float f = this.popularity;
                int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
                String str2 = this.profilePath;
                int i = cd2.i(this.jobs, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
                Person.Department department2 = this.department;
                return Integer.hashCode(this.totalEpisodeCount) + ((i + (department2 != null ? department2.hashCode() : 0)) * 31);
            }

            public String toString() {
                boolean z = this.adult;
                Person.Gender gender = this.gender;
                int i = this.id;
                Person.Department department = this.knownForDepartment;
                String str = this.name;
                String str2 = this.originalName;
                Float f = this.popularity;
                String str3 = this.profilePath;
                List<Person.Job> list = this.jobs;
                Person.Department department2 = this.department;
                int i2 = this.totalEpisodeCount;
                StringBuilder sb = new StringBuilder("AggregateCrew(adult=");
                sb.append(z);
                sb.append(", gender=");
                sb.append(gender);
                sb.append(", id=");
                sb.append(i);
                sb.append(", knownForDepartment=");
                sb.append(department);
                sb.append(", name=");
                sc0.u(sb, str, ", originalName=", str2, ", popularity=");
                sb.append(f);
                sb.append(", profilePath=");
                sb.append(str3);
                sb.append(", jobs=");
                sb.append(list);
                sb.append(", department=");
                sb.append(department2);
                sb.append(", totalEpisodeCount=");
                return sc0.h(sb, i2, ")");
            }

            public /* synthetic */ AggregateCrew(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, List list, Person.Department department2, int i2, int i3, tp0 tp0Var) {
                this((i3 & 1) != 0 ? false : z, gender, i, (i3 & 8) != 0 ? null : department, str, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : f, (i3 & 128) != 0 ? null : str3, list, (i3 & 512) != 0 ? null : department2, i2);
            }
        }

        public /* synthetic */ Crew(boolean z, Person.Gender gender, int i, Person.Department department, String str, String str2, Float f, String str3, String str4, Person.Department department2, String str5, int i2, tp0 tp0Var) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? Person.Gender.UNKNOWN : gender, i, (i2 & 8) != 0 ? null : department, str, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : f, (i2 & 128) != 0 ? null : str3, str4, (i2 & 512) != 0 ? null : department2, str5);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Episode {

        @ls3("air_date")
        private final String airDate;

        @ls3("crew")
        private final List<Crew> crew;

        @ls3("episode_number")
        private final int episodeNumber;

        @ls3("guest_stars")
        private final List<Cast> guestStars;

        @ls3(TranslateLanguage.INDONESIAN)
        private final int id;

        @ls3("name")
        private final String name;

        @ls3("overview")
        private final String overview;

        @ls3("season_number")
        private final int seasonNumber;

        @ls3("still_path")
        private final String stillPath;

        @ls3("vote_average")
        private final Float voteAverage;

        @ls3("vote_count")
        private final Integer voteCount;

        public Episode(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, List<Crew> list, List<Cast> list2) {
            this.id = i;
            this.overview = str;
            this.episodeNumber = i2;
            this.seasonNumber = i3;
            this.airDate = str2;
            this.name = str3;
            this.voteAverage = f;
            this.voteCount = num;
            this.stillPath = str4;
            this.crew = list;
            this.guestStars = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Episode copy$default(Episode episode, int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, List list, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = episode.id;
            }
            if ((i4 & 2) != 0) {
                str = episode.overview;
            }
            if ((i4 & 4) != 0) {
                i2 = episode.episodeNumber;
            }
            if ((i4 & 8) != 0) {
                i3 = episode.seasonNumber;
            }
            if ((i4 & 16) != 0) {
                str2 = episode.airDate;
            }
            if ((i4 & 32) != 0) {
                str3 = episode.name;
            }
            if ((i4 & 64) != 0) {
                f = episode.voteAverage;
            }
            if ((i4 & 128) != 0) {
                num = episode.voteCount;
            }
            if ((i4 & 256) != 0) {
                str4 = episode.stillPath;
            }
            if ((i4 & 512) != 0) {
                list = episode.crew;
            }
            if ((i4 & 1024) != 0) {
                list2 = episode.guestStars;
            }
            List list3 = list;
            List list4 = list2;
            Integer num2 = num;
            String str5 = str4;
            String str6 = str3;
            Float f2 = f;
            String str7 = str2;
            int i5 = i2;
            return episode.copy(i, str, i5, i3, str7, str6, f2, num2, str5, list3, list4);
        }

        public final int component1() {
            return this.id;
        }

        public final List<Crew> component10() {
            return this.crew;
        }

        public final List<Cast> component11() {
            return this.guestStars;
        }

        public final String component2() {
            return this.overview;
        }

        public final int component3() {
            return this.episodeNumber;
        }

        public final int component4() {
            return this.seasonNumber;
        }

        public final String component5() {
            return this.airDate;
        }

        public final String component6() {
            return this.name;
        }

        public final Float component7() {
            return this.voteAverage;
        }

        public final Integer component8() {
            return this.voteCount;
        }

        public final String component9() {
            return this.stillPath;
        }

        public final Episode copy(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, List<Crew> list, List<Cast> list2) {
            return new Episode(i, str, i2, i3, str2, str3, f, num, str4, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Episode)) {
                return false;
            }
            Episode episode = (Episode) obj;
            return this.id == episode.id && xv1.a(this.overview, episode.overview) && this.episodeNumber == episode.episodeNumber && this.seasonNumber == episode.seasonNumber && xv1.a(this.airDate, episode.airDate) && xv1.a(this.name, episode.name) && xv1.a(this.voteAverage, episode.voteAverage) && xv1.a(this.voteCount, episode.voteCount) && xv1.a(this.stillPath, episode.stillPath) && xv1.a(this.crew, episode.crew) && xv1.a(this.guestStars, episode.guestStars);
        }

        public final String getAirDate() {
            return this.airDate;
        }

        public final List<Crew> getCrew() {
            return this.crew;
        }

        public final int getEpisodeNumber() {
            return this.episodeNumber;
        }

        public final List<Cast> getGuestStars() {
            return this.guestStars;
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final int getSeasonNumber() {
            return this.seasonNumber;
        }

        public final String getStillPath() {
            return this.stillPath;
        }

        public final Float getVoteAverage() {
            return this.voteAverage;
        }

        public final Integer getVoteCount() {
            return this.voteCount;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.overview;
            int iE = cd2.e(this.seasonNumber, cd2.e(this.episodeNumber, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
            String str2 = this.airDate;
            int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.name;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Float f = this.voteAverage;
            int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
            Integer num = this.voteCount;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.stillPath;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<Crew> list = this.crew;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            List<Cast> list2 = this.guestStars;
            return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            int i = this.id;
            String str = this.overview;
            int i2 = this.episodeNumber;
            int i3 = this.seasonNumber;
            String str2 = this.airDate;
            String str3 = this.name;
            Float f = this.voteAverage;
            Integer num = this.voteCount;
            String str4 = this.stillPath;
            List<Crew> list = this.crew;
            List<Cast> list2 = this.guestStars;
            StringBuilder sbH = u95.h("Episode(id=", ", overview=", str, ", episodeNumber=", i);
            sc0.t(sbH, i2, ", seasonNumber=", i3, ", airDate=");
            sc0.u(sbH, str2, ", name=", str3, ", voteAverage=");
            sbH.append(f);
            sbH.append(", voteCount=");
            sbH.append(num);
            sbH.append(", stillPath=");
            sbH.append(str4);
            sbH.append(", crew=");
            sbH.append(list);
            sbH.append(", guestStars=");
            sbH.append(list2);
            sbH.append(")");
            return sbH.toString();
        }

        public /* synthetic */ Episode(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, List list, List list2, int i4, tp0 tp0Var) {
            this(i, (i4 & 2) != 0 ? null : str, i2, i3, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : f, (i4 & 128) != 0 ? null : num, (i4 & 256) != 0 ? null : str4, (i4 & 512) != 0 ? null : list, (i4 & 1024) != 0 ? null : list2);
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Detail {

            @ls3("air_date")
            private final String airDate;

            @ls3("crew")
            private final List<Crew> crew;

            @ls3("episode_number")
            private final int episodeNumber;

            @ls3("external_ids")
            private final ExternalIds externalIds;

            @ls3("guest_stars")
            private final List<Cast> guestStars;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            @ls3("images")
            private final Result<Images> images;

            @ls3("name")
            private final String name;

            @ls3("overview")
            private final String overview;

            @ls3("season_number")
            private final int seasonNumber;

            @ls3("still_path")
            private final String stillPath;

            @ls3("vote_average")
            private final Float voteAverage;

            @ls3("vote_count")
            private final Integer voteCount;

            public Detail(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, Result<Images> result, List<Crew> list, List<Cast> list2, ExternalIds externalIds) {
                xv1.f(str, "overview");
                this.id = i;
                this.overview = str;
                this.episodeNumber = i2;
                this.seasonNumber = i3;
                this.airDate = str2;
                this.name = str3;
                this.voteAverage = f;
                this.voteCount = num;
                this.stillPath = str4;
                this.images = result;
                this.crew = list;
                this.guestStars = list2;
                this.externalIds = externalIds;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Detail copy$default(Detail detail, int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, Result result, List list, List list2, ExternalIds externalIds, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    i = detail.id;
                }
                return detail.copy(i, (i4 & 2) != 0 ? detail.overview : str, (i4 & 4) != 0 ? detail.episodeNumber : i2, (i4 & 8) != 0 ? detail.seasonNumber : i3, (i4 & 16) != 0 ? detail.airDate : str2, (i4 & 32) != 0 ? detail.name : str3, (i4 & 64) != 0 ? detail.voteAverage : f, (i4 & 128) != 0 ? detail.voteCount : num, (i4 & 256) != 0 ? detail.stillPath : str4, (i4 & 512) != 0 ? detail.images : result, (i4 & 1024) != 0 ? detail.crew : list, (i4 & 2048) != 0 ? detail.guestStars : list2, (i4 & 4096) != 0 ? detail.externalIds : externalIds);
            }

            public final int component1() {
                return this.id;
            }

            public final Result<Images> component10() {
                return this.images;
            }

            public final List<Crew> component11() {
                return this.crew;
            }

            public final List<Cast> component12() {
                return this.guestStars;
            }

            public final ExternalIds component13() {
                return this.externalIds;
            }

            public final String component2() {
                return this.overview;
            }

            public final int component3() {
                return this.episodeNumber;
            }

            public final int component4() {
                return this.seasonNumber;
            }

            public final String component5() {
                return this.airDate;
            }

            public final String component6() {
                return this.name;
            }

            public final Float component7() {
                return this.voteAverage;
            }

            public final Integer component8() {
                return this.voteCount;
            }

            public final String component9() {
                return this.stillPath;
            }

            public final Detail copy(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, Result<Images> result, List<Crew> list, List<Cast> list2, ExternalIds externalIds) {
                xv1.f(str, "overview");
                return new Detail(i, str, i2, i3, str2, str3, f, num, str4, result, list, list2, externalIds);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Detail)) {
                    return false;
                }
                Detail detail = (Detail) obj;
                return this.id == detail.id && xv1.a(this.overview, detail.overview) && this.episodeNumber == detail.episodeNumber && this.seasonNumber == detail.seasonNumber && xv1.a(this.airDate, detail.airDate) && xv1.a(this.name, detail.name) && xv1.a(this.voteAverage, detail.voteAverage) && xv1.a(this.voteCount, detail.voteCount) && xv1.a(this.stillPath, detail.stillPath) && xv1.a(this.images, detail.images) && xv1.a(this.crew, detail.crew) && xv1.a(this.guestStars, detail.guestStars) && xv1.a(this.externalIds, detail.externalIds);
            }

            public final String getAirDate() {
                return this.airDate;
            }

            public final List<Crew> getCrew() {
                return this.crew;
            }

            public final int getEpisodeNumber() {
                return this.episodeNumber;
            }

            public final ExternalIds getExternalIds() {
                return this.externalIds;
            }

            public final List<Cast> getGuestStars() {
                return this.guestStars;
            }

            public final int getId() {
                return this.id;
            }

            public final Result<Images> getImages() {
                return this.images;
            }

            public final String getName() {
                return this.name;
            }

            public final String getOverview() {
                return this.overview;
            }

            public final int getSeasonNumber() {
                return this.seasonNumber;
            }

            public final String getStillPath() {
                return this.stillPath;
            }

            public final Float getVoteAverage() {
                return this.voteAverage;
            }

            public final Integer getVoteCount() {
                return this.voteCount;
            }

            public int hashCode() {
                int iE = cd2.e(this.seasonNumber, cd2.e(this.episodeNumber, sc0.c(Integer.hashCode(this.id) * 31, 31, this.overview), 31), 31);
                String str = this.airDate;
                int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.name;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Float f = this.voteAverage;
                int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
                Integer num = this.voteCount;
                int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                String str3 = this.stillPath;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Result<Images> result = this.images;
                int iHashCode6 = (iHashCode5 + (result == null ? 0 : result.hashCode())) * 31;
                List<Crew> list = this.crew;
                int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
                List<Cast> list2 = this.guestStars;
                int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
                ExternalIds externalIds = this.externalIds;
                return iHashCode8 + (externalIds != null ? externalIds.hashCode() : 0);
            }

            public String toString() {
                int i = this.id;
                String str = this.overview;
                int i2 = this.episodeNumber;
                int i3 = this.seasonNumber;
                String str2 = this.airDate;
                String str3 = this.name;
                Float f = this.voteAverage;
                Integer num = this.voteCount;
                String str4 = this.stillPath;
                Result<Images> result = this.images;
                List<Crew> list = this.crew;
                List<Cast> list2 = this.guestStars;
                ExternalIds externalIds = this.externalIds;
                StringBuilder sbH = u95.h("Detail(id=", ", overview=", str, ", episodeNumber=", i);
                sc0.t(sbH, i2, ", seasonNumber=", i3, ", airDate=");
                sc0.u(sbH, str2, ", name=", str3, ", voteAverage=");
                sbH.append(f);
                sbH.append(", voteCount=");
                sbH.append(num);
                sbH.append(", stillPath=");
                sbH.append(str4);
                sbH.append(", images=");
                sbH.append(result);
                sbH.append(", crew=");
                sbH.append(list);
                sbH.append(", guestStars=");
                sbH.append(list2);
                sbH.append(", externalIds=");
                sbH.append(externalIds);
                sbH.append(")");
                return sbH.toString();
            }

            public /* synthetic */ Detail(int i, String str, int i2, int i3, String str2, String str3, Float f, Integer num, String str4, Result result, List list, List list2, ExternalIds externalIds, int i4, tp0 tp0Var) {
                this(i, str, i2, i3, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : f, (i4 & 128) != 0 ? null : num, (i4 & 256) != 0 ? null : str4, (i4 & 512) != 0 ? null : result, (i4 & 1024) != 0 ? null : list, (i4 & 2048) != 0 ? null : list2, (i4 & 4096) != 0 ? null : externalIds);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Discover {
        public static final Discover INSTANCE = new Discover();

        private Discover() {
        }

        public final Object movie(String str, Params.Range<String> range, String str2, Boolean bool, Boolean bool2, String str3, Integer num, Integer num2, Params.Range<Calendar> range2, String str4, Params.Range<Calendar> range3, Params.SortBy.Movie movie, Params.Range<Float> range4, Params.Range<Integer> range5, String str5, Params.WithBuilder<String> withBuilder, Params.WithBuilder<Company.CompanyId> withBuilder2, Params.WithBuilder<String> withBuilder3, Params.WithBuilder<Genre.Movie> withBuilder4, Params.WithBuilder<Keyword.KeywordId> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.WithBuilder<String> withBuilder7, Params.WithBuilder<String> withBuilder8, Params.WithBuilder<Movie.ReleaseType> withBuilder9, Params.Range<Integer> range6, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder10, Params.WithBuilder<Provider.WatchProviderId> withBuilder11, Params.WithBuilder<Company.CompanyId> withBuilder12, Params.WithBuilder<Genre.Movie> withBuilder13, Params.WithBuilder<Keyword.KeywordId> withBuilder14, Params.WithBuilder<Provider.WatchProviderId> withBuilder15, Integer num3, qj0<? super PageResult<Movie>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getDiscoverMovies(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.CERTIFICATION, str), new qw2(Params.Key.CERTIFICATION_GTE, range != null ? range.getGte() : null), new qw2(Params.Key.CERTIFICATION_LTE, range != null ? range.getLte() : null), new qw2(Params.Key.CERTIFICATION_COUNTRY, str2), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_VIDEO, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str3), new qw2(Params.Key.PAGE, num != null ? num.toString() : null), new qw2(Params.Key.PRIMARY_RELEASE_YEAR, num2 != null ? num2.toString() : null), new qw2(Params.Key.PRIMARY_RELEASE_DATE_GTE, (range2 == null || (gte5 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.PRIMARY_RELEASE_DATE_LTE, (range2 == null || (lte5 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.REGION, str4), new qw2(Params.Key.RELEASE_DATE_GTE, (range3 == null || (gte4 = range3.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.RELEASE_DATE_LTE, (range3 == null || (lte4 = range3.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.SORT_BY, movie != null ? movie.getValue() : null), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range4 == null || (gte3 = range4.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range4 == null || (lte3 = range4.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range5 == null || (gte2 = range5.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range5 == null || (lte2 = range5.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str5), new qw2(Params.Key.WITH_CAST, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_COMPANIES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_CREW, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_PEOPLE, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_RELEASE_TYPE, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range6 == null || (gte = range6.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range6 == null || (lte = range6.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder14 != null ? withBuilder14.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder15 != null ? withBuilder15.toString() : null), new qw2(Params.Key.YEAR, num3 != null ? num3.toString() : null))), qj0Var);
        }

        public final Object tv(Params.Range<Calendar> range, Integer num, Params.Range<Calendar> range2, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Params.SortBy.Tv tv, String str2, Params.Range<Float> range3, Params.Range<Integer> range4, String str3, Params.WithBuilder<Company.CompanyId> withBuilder, Params.WithBuilder<Genre.Tv> withBuilder2, Params.WithBuilder<Keyword.KeywordId> withBuilder3, Params.WithBuilder<Network.NetworkId> withBuilder4, Params.WithBuilder<String> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.Range<Integer> range5, Params.WithBuilder<Tv.Status> withBuilder7, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder8, Params.WithBuilder<Provider.WatchProviderId> withBuilder9, Params.WithBuilder<Company.CompanyId> withBuilder10, Params.WithBuilder<Genre.Tv> withBuilder11, Params.WithBuilder<Keyword.KeywordId> withBuilder12, Params.WithBuilder<Provider.WatchProviderId> withBuilder13, Params.WithBuilder<Tv.Type> withBuilder14, qj0<? super PageResult<Tv>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getDiscoverTv(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.AIR_DATE_GTE, (range == null || (gte5 = range.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.AIR_DATE_LTE, (range == null || (lte5 = range.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_YEAR, num != null ? num.toString() : null), new qw2(Params.Key.FIRST_AIR_DATE_GTE, (range2 == null || (gte4 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_LTE, (range2 == null || (lte4 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_NULL_FIRST_AIR_DATES, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num2 != null ? num2.toString() : null), new qw2(Params.Key.SCREENED_THEATRICALLY, bool3 != null ? bool3.toString() : null), new qw2(Params.Key.SORT_BY, tv != null ? tv.getValue() : null), new qw2(Params.Key.TIMEZONE, str2), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range3 == null || (gte3 = range3.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range3 == null || (lte3 = range3.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range4 == null || (gte2 = range4.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range4 == null || (lte2 = range4.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str3), new qw2(Params.Key.WITH_COMPANIES, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_NETWORKS, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range5 == null || (gte = range5.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range5 == null || (lte = range5.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_STATUS, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITH_TYPE, withBuilder14 != null ? withBuilder14.toString() : null))), qj0Var);
        }

        public final Object tv(Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var) {
            return TMDb3.service.getDiscoverTv(ExtensionsKt.filterNotNullValues(map), qj0Var);
        }

        public final Object movie(Map<String, String> map, qj0<? super PageResult<Movie>> qj0Var) {
            return TMDb3.service.getDiscoverMovies(ExtensionsKt.filterNotNullValues(map), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class MovieLists {
        public static final MovieLists INSTANCE = new MovieLists();

        private MovieLists() {
        }

        public final Object popular(String str, Params.Range<String> range, String str2, Boolean bool, Boolean bool2, String str3, Integer num, Integer num2, Params.Range<Calendar> range2, String str4, Params.Range<Calendar> range3, Params.SortBy.Movie movie, Params.Range<Float> range4, Params.Range<Integer> range5, String str5, Params.WithBuilder<String> withBuilder, Params.WithBuilder<Company.CompanyId> withBuilder2, Params.WithBuilder<String> withBuilder3, Params.WithBuilder<Genre.Movie> withBuilder4, Params.WithBuilder<Keyword.KeywordId> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.WithBuilder<String> withBuilder7, Params.WithBuilder<String> withBuilder8, Params.WithBuilder<Movie.ReleaseType> withBuilder9, Params.Range<Integer> range6, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder10, Params.WithBuilder<Provider.WatchProviderId> withBuilder11, Params.WithBuilder<Company.CompanyId> withBuilder12, Params.WithBuilder<Genre.Movie> withBuilder13, Params.WithBuilder<Keyword.KeywordId> withBuilder14, Params.WithBuilder<Provider.WatchProviderId> withBuilder15, Integer num3, qj0<? super PageResult<Movie>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getPopularMovies(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.CERTIFICATION, str), new qw2(Params.Key.CERTIFICATION_GTE, range != null ? range.getGte() : null), new qw2(Params.Key.CERTIFICATION_LTE, range != null ? range.getLte() : null), new qw2(Params.Key.CERTIFICATION_COUNTRY, str2), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_VIDEO, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str3), new qw2(Params.Key.PAGE, num != null ? num.toString() : null), new qw2(Params.Key.PRIMARY_RELEASE_YEAR, num2 != null ? num2.toString() : null), new qw2(Params.Key.PRIMARY_RELEASE_DATE_GTE, (range2 == null || (gte5 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.PRIMARY_RELEASE_DATE_LTE, (range2 == null || (lte5 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.REGION, str4), new qw2(Params.Key.RELEASE_DATE_GTE, (range3 == null || (gte4 = range3.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.RELEASE_DATE_LTE, (range3 == null || (lte4 = range3.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.SORT_BY, movie != null ? movie.getValue() : null), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range4 == null || (gte3 = range4.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range4 == null || (lte3 = range4.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range5 == null || (gte2 = range5.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range5 == null || (lte2 = range5.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str5), new qw2(Params.Key.WITH_CAST, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_COMPANIES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_CREW, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_PEOPLE, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_RELEASE_TYPE, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range6 == null || (gte = range6.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range6 == null || (lte = range6.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder14 != null ? withBuilder14.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder15 != null ? withBuilder15.toString() : null), new qw2(Params.Key.YEAR, num3 != null ? num3.toString() : null))), qj0Var);
        }

        public final Object topRated(Params.Range<Calendar> range, Integer num, Params.Range<Calendar> range2, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Params.SortBy.Tv tv, String str2, Params.Range<Float> range3, Params.Range<Integer> range4, String str3, Params.WithBuilder<Company.CompanyId> withBuilder, Params.WithBuilder<Genre.Tv> withBuilder2, Params.WithBuilder<Keyword.KeywordId> withBuilder3, Params.WithBuilder<Network.NetworkId> withBuilder4, Params.WithBuilder<String> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.Range<Integer> range5, Params.WithBuilder<Tv.Status> withBuilder7, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder8, Params.WithBuilder<Provider.WatchProviderId> withBuilder9, Params.WithBuilder<Company.CompanyId> withBuilder10, Params.WithBuilder<Genre.Movie> withBuilder11, Params.WithBuilder<Keyword.KeywordId> withBuilder12, Params.WithBuilder<Provider.WatchProviderId> withBuilder13, Params.WithBuilder<Tv.Type> withBuilder14, qj0<? super PageResult<Movie>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getTopRatedMovies(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.AIR_DATE_GTE, (range == null || (gte5 = range.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.AIR_DATE_LTE, (range == null || (lte5 = range.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_YEAR, num != null ? num.toString() : null), new qw2(Params.Key.FIRST_AIR_DATE_GTE, (range2 == null || (gte4 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_LTE, (range2 == null || (lte4 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_NULL_FIRST_AIR_DATES, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num2 != null ? num2.toString() : null), new qw2(Params.Key.SCREENED_THEATRICALLY, bool3 != null ? bool3.toString() : null), new qw2(Params.Key.SORT_BY, tv != null ? tv.getValue() : null), new qw2(Params.Key.TIMEZONE, str2), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range3 == null || (gte3 = range3.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range3 == null || (lte3 = range3.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range4 == null || (gte2 = range4.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range4 == null || (lte2 = range4.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str3), new qw2(Params.Key.WITH_COMPANIES, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_NETWORKS, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range5 == null || (gte = range5.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range5 == null || (lte = range5.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_STATUS, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITH_TYPE, withBuilder14 != null ? withBuilder14.toString() : null))), qj0Var);
        }

        public final Object topRated(Map<String, String> map, qj0<? super PageResult<Movie>> qj0Var) {
            return TMDb3.service.getTopRatedMovies(ExtensionsKt.filterNotNullValues(map), qj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class TvSeriesLists {
        public static final TvSeriesLists INSTANCE = new TvSeriesLists();

        private TvSeriesLists() {
        }

        public final Object airingToday(Params.Range<Calendar> range, Integer num, Params.Range<Calendar> range2, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Params.SortBy.Tv tv, String str2, Params.Range<Float> range3, Params.Range<Integer> range4, String str3, Params.WithBuilder<Company.CompanyId> withBuilder, Params.WithBuilder<Genre.Tv> withBuilder2, Params.WithBuilder<Keyword.KeywordId> withBuilder3, Params.WithBuilder<Network.NetworkId> withBuilder4, Params.WithBuilder<String> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.Range<Integer> range5, Params.WithBuilder<Tv.Status> withBuilder7, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder8, Params.WithBuilder<Provider.WatchProviderId> withBuilder9, Params.WithBuilder<Company.CompanyId> withBuilder10, Params.WithBuilder<Genre.Movie> withBuilder11, Params.WithBuilder<Keyword.KeywordId> withBuilder12, Params.WithBuilder<Provider.WatchProviderId> withBuilder13, Params.WithBuilder<Tv.Type> withBuilder14, qj0<? super PageResult<Tv>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getAiringTodayTv(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.AIR_DATE_GTE, (range == null || (gte5 = range.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.AIR_DATE_LTE, (range == null || (lte5 = range.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_YEAR, num != null ? num.toString() : null), new qw2(Params.Key.FIRST_AIR_DATE_GTE, (range2 == null || (gte4 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_LTE, (range2 == null || (lte4 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_NULL_FIRST_AIR_DATES, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num2 != null ? num2.toString() : null), new qw2(Params.Key.SCREENED_THEATRICALLY, bool3 != null ? bool3.toString() : null), new qw2(Params.Key.SORT_BY, tv != null ? tv.getValue() : null), new qw2(Params.Key.TIMEZONE, str2), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range3 == null || (gte3 = range3.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range3 == null || (lte3 = range3.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range4 == null || (gte2 = range4.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range4 == null || (lte2 = range4.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str3), new qw2(Params.Key.WITH_COMPANIES, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_NETWORKS, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range5 == null || (gte = range5.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range5 == null || (lte = range5.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_STATUS, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITH_TYPE, withBuilder14 != null ? withBuilder14.toString() : null))), qj0Var);
        }

        public final Object popular(Params.Range<Calendar> range, Integer num, Params.Range<Calendar> range2, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Params.SortBy.Tv tv, String str2, Params.Range<Float> range3, Params.Range<Integer> range4, String str3, Params.WithBuilder<Company.CompanyId> withBuilder, Params.WithBuilder<Genre.Tv> withBuilder2, Params.WithBuilder<Keyword.KeywordId> withBuilder3, Params.WithBuilder<Network.NetworkId> withBuilder4, Params.WithBuilder<String> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.Range<Integer> range5, Params.WithBuilder<Tv.Status> withBuilder7, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder8, Params.WithBuilder<Provider.WatchProviderId> withBuilder9, Params.WithBuilder<Company.CompanyId> withBuilder10, Params.WithBuilder<Genre.Movie> withBuilder11, Params.WithBuilder<Keyword.KeywordId> withBuilder12, Params.WithBuilder<Provider.WatchProviderId> withBuilder13, Params.WithBuilder<Tv.Type> withBuilder14, qj0<? super PageResult<Tv>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getPopularTv(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.AIR_DATE_GTE, (range == null || (gte5 = range.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.AIR_DATE_LTE, (range == null || (lte5 = range.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_YEAR, num != null ? num.toString() : null), new qw2(Params.Key.FIRST_AIR_DATE_GTE, (range2 == null || (gte4 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_LTE, (range2 == null || (lte4 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_NULL_FIRST_AIR_DATES, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num2 != null ? num2.toString() : null), new qw2(Params.Key.SCREENED_THEATRICALLY, bool3 != null ? bool3.toString() : null), new qw2(Params.Key.SORT_BY, tv != null ? tv.getValue() : null), new qw2(Params.Key.TIMEZONE, str2), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range3 == null || (gte3 = range3.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range3 == null || (lte3 = range3.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range4 == null || (gte2 = range4.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range4 == null || (lte2 = range4.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str3), new qw2(Params.Key.WITH_COMPANIES, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_NETWORKS, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range5 == null || (gte = range5.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range5 == null || (lte = range5.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_STATUS, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITH_TYPE, withBuilder14 != null ? withBuilder14.toString() : null))), qj0Var);
        }

        public final Object topRated(Params.Range<Calendar> range, Integer num, Params.Range<Calendar> range2, Boolean bool, Boolean bool2, String str, Integer num2, Boolean bool3, Params.SortBy.Tv tv, String str2, Params.Range<Float> range3, Params.Range<Integer> range4, String str3, Params.WithBuilder<Company.CompanyId> withBuilder, Params.WithBuilder<Genre.Tv> withBuilder2, Params.WithBuilder<Keyword.KeywordId> withBuilder3, Params.WithBuilder<Network.NetworkId> withBuilder4, Params.WithBuilder<String> withBuilder5, Params.WithBuilder<String> withBuilder6, Params.Range<Integer> range5, Params.WithBuilder<Tv.Status> withBuilder7, Params.WithBuilder<Provider.WatchMonetizationType> withBuilder8, Params.WithBuilder<Provider.WatchProviderId> withBuilder9, Params.WithBuilder<Company.CompanyId> withBuilder10, Params.WithBuilder<Genre.Movie> withBuilder11, Params.WithBuilder<Keyword.KeywordId> withBuilder12, Params.WithBuilder<Provider.WatchProviderId> withBuilder13, Params.WithBuilder<Tv.Type> withBuilder14, qj0<? super PageResult<Tv>> qj0Var) {
            Integer lte;
            Integer gte;
            Integer lte2;
            Integer gte2;
            Float lte3;
            Float gte3;
            Calendar lte4;
            Calendar gte4;
            Calendar lte5;
            Calendar gte5;
            return TMDb3.service.getTopRatedTv(ExtensionsKt.filterNotNullValues(q82.e(new qw2(Params.Key.AIR_DATE_GTE, (range == null || (gte5 = range.getGte()) == null) ? null : ExtensionsKt.format(gte5, "yyyy-MM-dd")), new qw2(Params.Key.AIR_DATE_LTE, (range == null || (lte5 = range.getLte()) == null) ? null : ExtensionsKt.format(lte5, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_YEAR, num != null ? num.toString() : null), new qw2(Params.Key.FIRST_AIR_DATE_GTE, (range2 == null || (gte4 = range2.getGte()) == null) ? null : ExtensionsKt.format(gte4, "yyyy-MM-dd")), new qw2(Params.Key.FIRST_AIR_DATE_LTE, (range2 == null || (lte4 = range2.getLte()) == null) ? null : ExtensionsKt.format(lte4, "yyyy-MM-dd")), new qw2(Params.Key.INCLUDE_ADULT, bool != null ? bool.toString() : null), new qw2(Params.Key.INCLUDE_NULL_FIRST_AIR_DATES, bool2 != null ? bool2.toString() : null), new qw2(Params.Key.LANGUAGE, str), new qw2(Params.Key.PAGE, num2 != null ? num2.toString() : null), new qw2(Params.Key.SCREENED_THEATRICALLY, bool3 != null ? bool3.toString() : null), new qw2(Params.Key.SORT_BY, tv != null ? tv.getValue() : null), new qw2(Params.Key.TIMEZONE, str2), new qw2(Params.Key.VOTE_AVERAGE_GTE, (range3 == null || (gte3 = range3.getGte()) == null) ? null : gte3.toString()), new qw2(Params.Key.VOTE_AVERAGE_LTE, (range3 == null || (lte3 = range3.getLte()) == null) ? null : lte3.toString()), new qw2(Params.Key.VOTE_COUNT_GTE, (range4 == null || (gte2 = range4.getGte()) == null) ? null : gte2.toString()), new qw2(Params.Key.VOTE_COUNT_LTE, (range4 == null || (lte2 = range4.getLte()) == null) ? null : lte2.toString()), new qw2(Params.Key.WATCH_REGION, str3), new qw2(Params.Key.WITH_COMPANIES, withBuilder != null ? withBuilder.toString() : null), new qw2(Params.Key.WITH_GENRES, withBuilder2 != null ? withBuilder2.toString() : null), new qw2(Params.Key.WITH_KEYWORDS, withBuilder3 != null ? withBuilder3.toString() : null), new qw2(Params.Key.WITH_NETWORKS, withBuilder4 != null ? withBuilder4.toString() : null), new qw2(Params.Key.WITH_ORIGIN_COUNTRY, withBuilder5 != null ? withBuilder5.toString() : null), new qw2(Params.Key.WITH_ORIGINAL_LANGUAGE, withBuilder6 != null ? withBuilder6.toString() : null), new qw2(Params.Key.WITH_RUNTIME_GTE, (range5 == null || (gte = range5.getGte()) == null) ? null : gte.toString()), new qw2(Params.Key.WITH_RUNTIME_LTE, (range5 == null || (lte = range5.getLte()) == null) ? null : lte.toString()), new qw2(Params.Key.WITH_STATUS, withBuilder7 != null ? withBuilder7.toString() : null), new qw2(Params.Key.WITH_WATCH_MONETIZATION_TYPES, withBuilder8 != null ? withBuilder8.toString() : null), new qw2(Params.Key.WITH_WATCH_PROVIDERS, withBuilder9 != null ? withBuilder9.toString() : null), new qw2(Params.Key.WITHOUT_COMPANIES, withBuilder10 != null ? withBuilder10.toString() : null), new qw2(Params.Key.WITHOUT_GENRES, withBuilder11 != null ? withBuilder11.toString() : null), new qw2(Params.Key.WITHOUT_KEYWORDS, withBuilder12 != null ? withBuilder12.toString() : null), new qw2(Params.Key.WITHOUT_WATCH_PROVIDERS, withBuilder13 != null ? withBuilder13.toString() : null), new qw2(Params.Key.WITH_TYPE, withBuilder14 != null ? withBuilder14.toString() : null))), qj0Var);
        }

        public final Object topRated(Map<String, String> map, qj0<? super PageResult<Tv>> qj0Var) {
            return TMDb3.service.getTopRatedTv(ExtensionsKt.filterNotNullValues(map), qj0Var);
        }
    }
}
