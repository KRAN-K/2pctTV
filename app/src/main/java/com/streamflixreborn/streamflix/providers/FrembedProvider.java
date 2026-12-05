package com.streamflixreborn.streamflix.providers;

import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.extractors.FrembedExtractor;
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
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.go2;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.kc0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.of3;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u95;
import defpackage.ut2;
import defpackage.ux;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.y1;
import defpackage.yh3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FrembedProvider implements Provider, ProviderPortalUrl, ProviderConfigUrl {
    public static final FrembedProvider INSTANCE;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static final String defaultPortalUrl;
    private static final HashMap<String, String> genres;
    private static final go2 initializationMutex;
    private static final String language;
    private static final String name;
    private static final String portalUrl;
    private static Service service;
    private static boolean serviceInitialized;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedActorItem {
        private final String biography;
        private final String birthday;
        private final String deathday;
        private final List<FrembedShortCutItem> known_for;
        private final String known_for_department;
        private final String name;
        private final String place_of_birth;
        private final String profile_path;

        public FrembedActorItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<FrembedShortCutItem> list) {
            xv1.f(str, "name");
            this.name = str;
            this.birthday = str2;
            this.deathday = str3;
            this.profile_path = str4;
            this.place_of_birth = str5;
            this.biography = str6;
            this.known_for_department = str7;
            this.known_for = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedActorItem copy$default(FrembedActorItem frembedActorItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = frembedActorItem.name;
            }
            if ((i & 2) != 0) {
                str2 = frembedActorItem.birthday;
            }
            if ((i & 4) != 0) {
                str3 = frembedActorItem.deathday;
            }
            if ((i & 8) != 0) {
                str4 = frembedActorItem.profile_path;
            }
            if ((i & 16) != 0) {
                str5 = frembedActorItem.place_of_birth;
            }
            if ((i & 32) != 0) {
                str6 = frembedActorItem.biography;
            }
            if ((i & 64) != 0) {
                str7 = frembedActorItem.known_for_department;
            }
            if ((i & 128) != 0) {
                list = frembedActorItem.known_for;
            }
            String str8 = str7;
            List list2 = list;
            String str9 = str5;
            String str10 = str6;
            return frembedActorItem.copy(str, str2, str3, str4, str9, str10, str8, list2);
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.birthday;
        }

        public final String component3() {
            return this.deathday;
        }

        public final String component4() {
            return this.profile_path;
        }

        public final String component5() {
            return this.place_of_birth;
        }

        public final String component6() {
            return this.biography;
        }

        public final String component7() {
            return this.known_for_department;
        }

        public final List<FrembedShortCutItem> component8() {
            return this.known_for;
        }

        public final FrembedActorItem copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<FrembedShortCutItem> list) {
            xv1.f(str, "name");
            return new FrembedActorItem(str, str2, str3, str4, str5, str6, str7, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedActorItem)) {
                return false;
            }
            FrembedActorItem frembedActorItem = (FrembedActorItem) obj;
            return xv1.a(this.name, frembedActorItem.name) && xv1.a(this.birthday, frembedActorItem.birthday) && xv1.a(this.deathday, frembedActorItem.deathday) && xv1.a(this.profile_path, frembedActorItem.profile_path) && xv1.a(this.place_of_birth, frembedActorItem.place_of_birth) && xv1.a(this.biography, frembedActorItem.biography) && xv1.a(this.known_for_department, frembedActorItem.known_for_department) && xv1.a(this.known_for, frembedActorItem.known_for);
        }

        public final String getBiography() {
            return this.biography;
        }

        public final String getBirthday() {
            return this.birthday;
        }

        public final String getDeathday() {
            return this.deathday;
        }

        public final List<FrembedShortCutItem> getKnown_for() {
            return this.known_for;
        }

        public final String getKnown_for_department() {
            return this.known_for_department;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPlace_of_birth() {
            return this.place_of_birth;
        }

        public final String getProfile_path() {
            return this.profile_path;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.birthday;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.deathday;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.profile_path;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.place_of_birth;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.biography;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.known_for_department;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List<FrembedShortCutItem> list = this.known_for;
            return iHashCode7 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            String str = this.name;
            String str2 = this.birthday;
            String str3 = this.deathday;
            String str4 = this.profile_path;
            String str5 = this.place_of_birth;
            String str6 = this.biography;
            String str7 = this.known_for_department;
            List<FrembedShortCutItem> list = this.known_for;
            StringBuilder sbT = t00.t("FrembedActorItem(name=", str, ", birthday=", str2, ", deathday=");
            sc0.u(sbT, str3, ", profile_path=", str4, ", place_of_birth=");
            sc0.u(sbT, str5, ", biography=", str6, ", known_for_department=");
            sbT.append(str7);
            sbT.append(", known_for=");
            sbT.append(list);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedCastItem {
        private final int id;
        private final String name;
        private final String profile_path;

        public FrembedCastItem(int i, String str, String str2) {
            xv1.f(str, "name");
            this.id = i;
            this.name = str;
            this.profile_path = str2;
        }

        public static /* synthetic */ FrembedCastItem copy$default(FrembedCastItem frembedCastItem, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = frembedCastItem.id;
            }
            if ((i2 & 2) != 0) {
                str = frembedCastItem.name;
            }
            if ((i2 & 4) != 0) {
                str2 = frembedCastItem.profile_path;
            }
            return frembedCastItem.copy(i, str, str2);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.profile_path;
        }

        public final FrembedCastItem copy(int i, String str, String str2) {
            xv1.f(str, "name");
            return new FrembedCastItem(i, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedCastItem)) {
                return false;
            }
            FrembedCastItem frembedCastItem = (FrembedCastItem) obj;
            return this.id == frembedCastItem.id && xv1.a(this.name, frembedCastItem.name) && xv1.a(this.profile_path, frembedCastItem.profile_path);
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getProfile_path() {
            return this.profile_path;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this.id) * 31, 31, this.name);
            String str = this.profile_path;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            int i = this.id;
            String str = this.name;
            return sc0.i(u95.h("FrembedCastItem(id=", ", name=", str, ", profile_path=", i), this.profile_path, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedListEpItem {
        private final int epi;
        private final int id;
        private final String title;

        public FrembedListEpItem(int i, int i2, String str) {
            this.epi = i;
            this.id = i2;
            this.title = str;
        }

        public static /* synthetic */ FrembedListEpItem copy$default(FrembedListEpItem frembedListEpItem, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = frembedListEpItem.epi;
            }
            if ((i3 & 2) != 0) {
                i2 = frembedListEpItem.id;
            }
            if ((i3 & 4) != 0) {
                str = frembedListEpItem.title;
            }
            return frembedListEpItem.copy(i, i2, str);
        }

        public final int component1() {
            return this.epi;
        }

        public final int component2() {
            return this.id;
        }

        public final String component3() {
            return this.title;
        }

        public final FrembedListEpItem copy(int i, int i2, String str) {
            return new FrembedListEpItem(i, i2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedListEpItem)) {
                return false;
            }
            FrembedListEpItem frembedListEpItem = (FrembedListEpItem) obj;
            return this.epi == frembedListEpItem.epi && this.id == frembedListEpItem.id && xv1.a(this.title, frembedListEpItem.title);
        }

        public final int getEpi() {
            return this.epi;
        }

        public final int getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iE = cd2.e(this.id, Integer.hashCode(this.epi) * 31, 31);
            String str = this.title;
            return iE + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            int i = this.epi;
            int i2 = this.id;
            return sc0.i(sc0.k(i, i2, "FrembedListEpItem(epi=", ", id=", ", title="), this.title, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedMoviesResponse {
        private final List<FrembedShortCutItem> movies;

        public FrembedMoviesResponse(List<FrembedShortCutItem> list) {
            xv1.f(list, "movies");
            this.movies = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedMoviesResponse copy$default(FrembedMoviesResponse frembedMoviesResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = frembedMoviesResponse.movies;
            }
            return frembedMoviesResponse.copy(list);
        }

        public final List<FrembedShortCutItem> component1() {
            return this.movies;
        }

        public final FrembedMoviesResponse copy(List<FrembedShortCutItem> list) {
            xv1.f(list, "movies");
            return new FrembedMoviesResponse(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FrembedMoviesResponse) && xv1.a(this.movies, ((FrembedMoviesResponse) obj).movies);
        }

        public final List<FrembedShortCutItem> getMovies() {
            return this.movies;
        }

        public int hashCode() {
            return this.movies.hashCode();
        }

        public String toString() {
            return "FrembedMoviesResponse(movies=" + this.movies + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedSearchActorsResponse {
        private final FrembedActorItem actor;
        private final List<FrembedShortCutItem> movies;

        public FrembedSearchActorsResponse(FrembedActorItem frembedActorItem, List<FrembedShortCutItem> list) {
            xv1.f(frembedActorItem, "actor");
            xv1.f(list, "movies");
            this.actor = frembedActorItem;
            this.movies = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedSearchActorsResponse copy$default(FrembedSearchActorsResponse frembedSearchActorsResponse, FrembedActorItem frembedActorItem, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                frembedActorItem = frembedSearchActorsResponse.actor;
            }
            if ((i & 2) != 0) {
                list = frembedSearchActorsResponse.movies;
            }
            return frembedSearchActorsResponse.copy(frembedActorItem, list);
        }

        public final FrembedActorItem component1() {
            return this.actor;
        }

        public final List<FrembedShortCutItem> component2() {
            return this.movies;
        }

        public final FrembedSearchActorsResponse copy(FrembedActorItem frembedActorItem, List<FrembedShortCutItem> list) {
            xv1.f(frembedActorItem, "actor");
            xv1.f(list, "movies");
            return new FrembedSearchActorsResponse(frembedActorItem, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedSearchActorsResponse)) {
                return false;
            }
            FrembedSearchActorsResponse frembedSearchActorsResponse = (FrembedSearchActorsResponse) obj;
            return xv1.a(this.actor, frembedSearchActorsResponse.actor) && xv1.a(this.movies, frembedSearchActorsResponse.movies);
        }

        public final FrembedActorItem getActor() {
            return this.actor;
        }

        public final List<FrembedShortCutItem> getMovies() {
            return this.movies;
        }

        public int hashCode() {
            return this.movies.hashCode() + (this.actor.hashCode() * 31);
        }

        public String toString() {
            return "FrembedSearchActorsResponse(actor=" + this.actor + ", movies=" + this.movies + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedSearchResponse {
        private final List<FrembedShortCutItem> movies;
        private final List<FrembedShortCutItem> tvShows;

        public FrembedSearchResponse(List<FrembedShortCutItem> list, List<FrembedShortCutItem> list2) {
            xv1.f(list, "movies");
            xv1.f(list2, "tvShows");
            this.movies = list;
            this.tvShows = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedSearchResponse copy$default(FrembedSearchResponse frembedSearchResponse, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = frembedSearchResponse.movies;
            }
            if ((i & 2) != 0) {
                list2 = frembedSearchResponse.tvShows;
            }
            return frembedSearchResponse.copy(list, list2);
        }

        public final List<FrembedShortCutItem> component1() {
            return this.movies;
        }

        public final List<FrembedShortCutItem> component2() {
            return this.tvShows;
        }

        public final FrembedSearchResponse copy(List<FrembedShortCutItem> list, List<FrembedShortCutItem> list2) {
            xv1.f(list, "movies");
            xv1.f(list2, "tvShows");
            return new FrembedSearchResponse(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedSearchResponse)) {
                return false;
            }
            FrembedSearchResponse frembedSearchResponse = (FrembedSearchResponse) obj;
            return xv1.a(this.movies, frembedSearchResponse.movies) && xv1.a(this.tvShows, frembedSearchResponse.tvShows);
        }

        public final List<FrembedShortCutItem> getMovies() {
            return this.movies;
        }

        public final List<FrembedShortCutItem> getTvShows() {
            return this.tvShows;
        }

        public int hashCode() {
            return this.tvShows.hashCode() + (this.movies.hashCode() * 31);
        }

        public String toString() {
            return "FrembedSearchResponse(movies=" + this.movies + ", tvShows=" + this.tvShows + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedSeasonResponse {
        private final List<FrembedListEpItem> episodes;
        private final int sa;

        public FrembedSeasonResponse(List<FrembedListEpItem> list, int i) {
            xv1.f(list, "episodes");
            this.episodes = list;
            this.sa = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedSeasonResponse copy$default(FrembedSeasonResponse frembedSeasonResponse, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = frembedSeasonResponse.episodes;
            }
            if ((i2 & 2) != 0) {
                i = frembedSeasonResponse.sa;
            }
            return frembedSeasonResponse.copy(list, i);
        }

        public final List<FrembedListEpItem> component1() {
            return this.episodes;
        }

        public final int component2() {
            return this.sa;
        }

        public final FrembedSeasonResponse copy(List<FrembedListEpItem> list, int i) {
            xv1.f(list, "episodes");
            return new FrembedSeasonResponse(list, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedSeasonResponse)) {
                return false;
            }
            FrembedSeasonResponse frembedSeasonResponse = (FrembedSeasonResponse) obj;
            return xv1.a(this.episodes, frembedSeasonResponse.episodes) && this.sa == frembedSeasonResponse.sa;
        }

        public final List<FrembedListEpItem> getEpisodes() {
            return this.episodes;
        }

        public final int getSa() {
            return this.sa;
        }

        public int hashCode() {
            return Integer.hashCode(this.sa) + (this.episodes.hashCode() * 31);
        }

        public String toString() {
            return "FrembedSeasonResponse(episodes=" + this.episodes + ", sa=" + this.sa + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedShortCutItem {
        private final List<FrembedCastItem> cast;
        private final String director;
        private final String first_air_date;
        private final Integer id;
        private final String imdb;
        private String media_type;
        private final String name;
        private String overview;
        private String overview_fr;
        private final String poster;
        private final String poster_path;
        private final Double rating;
        private final String release_date;
        private Integer sa;
        private final String title;
        private final String title_fr;
        private final String tmdb;
        private String trailer;
        private final String version;
        private final String year;

        public FrembedShortCutItem(String str, Integer num, String str2, String str3, String str4, String str5, String str6, List<FrembedCastItem> list, String str7, String str8, String str9, String str10, String str11, String str12, Double d, Integer num2, String str13, String str14, String str15, String str16) {
            xv1.f(str6, "director");
            xv1.f(list, "cast");
            this.tmdb = str;
            this.id = num;
            this.imdb = str2;
            this.title = str3;
            this.title_fr = str4;
            this.name = str5;
            this.director = str6;
            this.cast = list;
            this.poster = str7;
            this.poster_path = str8;
            this.version = str9;
            this.year = str10;
            this.release_date = str11;
            this.first_air_date = str12;
            this.rating = d;
            this.sa = num2;
            this.overview = str13;
            this.overview_fr = str14;
            this.trailer = str15;
            this.media_type = str16;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedShortCutItem copy$default(FrembedShortCutItem frembedShortCutItem, String str, Integer num, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, String str9, String str10, String str11, String str12, Double d, Integer num2, String str13, String str14, String str15, String str16, int i, Object obj) {
            String str17;
            String str18;
            String str19 = (i & 1) != 0 ? frembedShortCutItem.tmdb : str;
            Integer num3 = (i & 2) != 0 ? frembedShortCutItem.id : num;
            String str20 = (i & 4) != 0 ? frembedShortCutItem.imdb : str2;
            String str21 = (i & 8) != 0 ? frembedShortCutItem.title : str3;
            String str22 = (i & 16) != 0 ? frembedShortCutItem.title_fr : str4;
            String str23 = (i & 32) != 0 ? frembedShortCutItem.name : str5;
            String str24 = (i & 64) != 0 ? frembedShortCutItem.director : str6;
            List list2 = (i & 128) != 0 ? frembedShortCutItem.cast : list;
            String str25 = (i & 256) != 0 ? frembedShortCutItem.poster : str7;
            String str26 = (i & 512) != 0 ? frembedShortCutItem.poster_path : str8;
            String str27 = (i & 1024) != 0 ? frembedShortCutItem.version : str9;
            String str28 = (i & 2048) != 0 ? frembedShortCutItem.year : str10;
            String str29 = (i & 4096) != 0 ? frembedShortCutItem.release_date : str11;
            String str30 = (i & 8192) != 0 ? frembedShortCutItem.first_air_date : str12;
            String str31 = str19;
            Double d2 = (i & 16384) != 0 ? frembedShortCutItem.rating : d;
            Integer num4 = (i & 32768) != 0 ? frembedShortCutItem.sa : num2;
            String str32 = (i & 65536) != 0 ? frembedShortCutItem.overview : str13;
            String str33 = (i & 131072) != 0 ? frembedShortCutItem.overview_fr : str14;
            String str34 = (i & 262144) != 0 ? frembedShortCutItem.trailer : str15;
            if ((i & 524288) != 0) {
                str18 = str34;
                str17 = frembedShortCutItem.media_type;
            } else {
                str17 = str16;
                str18 = str34;
            }
            return frembedShortCutItem.copy(str31, num3, str20, str21, str22, str23, str24, list2, str25, str26, str27, str28, str29, str30, d2, num4, str32, str33, str18, str17);
        }

        public final String component1() {
            return this.tmdb;
        }

        public final String component10() {
            return this.poster_path;
        }

        public final String component11() {
            return this.version;
        }

        public final String component12() {
            return this.year;
        }

        public final String component13() {
            return this.release_date;
        }

        public final String component14() {
            return this.first_air_date;
        }

        public final Double component15() {
            return this.rating;
        }

        public final Integer component16() {
            return this.sa;
        }

        public final String component17() {
            return this.overview;
        }

        public final String component18() {
            return this.overview_fr;
        }

        public final String component19() {
            return this.trailer;
        }

        public final Integer component2() {
            return this.id;
        }

        public final String component20() {
            return this.media_type;
        }

        public final String component3() {
            return this.imdb;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.title_fr;
        }

        public final String component6() {
            return this.name;
        }

        public final String component7() {
            return this.director;
        }

        public final List<FrembedCastItem> component8() {
            return this.cast;
        }

        public final String component9() {
            return this.poster;
        }

        public final FrembedShortCutItem copy(String str, Integer num, String str2, String str3, String str4, String str5, String str6, List<FrembedCastItem> list, String str7, String str8, String str9, String str10, String str11, String str12, Double d, Integer num2, String str13, String str14, String str15, String str16) {
            xv1.f(str6, "director");
            xv1.f(list, "cast");
            return new FrembedShortCutItem(str, num, str2, str3, str4, str5, str6, list, str7, str8, str9, str10, str11, str12, d, num2, str13, str14, str15, str16);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedShortCutItem)) {
                return false;
            }
            FrembedShortCutItem frembedShortCutItem = (FrembedShortCutItem) obj;
            return xv1.a(this.tmdb, frembedShortCutItem.tmdb) && xv1.a(this.id, frembedShortCutItem.id) && xv1.a(this.imdb, frembedShortCutItem.imdb) && xv1.a(this.title, frembedShortCutItem.title) && xv1.a(this.title_fr, frembedShortCutItem.title_fr) && xv1.a(this.name, frembedShortCutItem.name) && xv1.a(this.director, frembedShortCutItem.director) && xv1.a(this.cast, frembedShortCutItem.cast) && xv1.a(this.poster, frembedShortCutItem.poster) && xv1.a(this.poster_path, frembedShortCutItem.poster_path) && xv1.a(this.version, frembedShortCutItem.version) && xv1.a(this.year, frembedShortCutItem.year) && xv1.a(this.release_date, frembedShortCutItem.release_date) && xv1.a(this.first_air_date, frembedShortCutItem.first_air_date) && xv1.a(this.rating, frembedShortCutItem.rating) && xv1.a(this.sa, frembedShortCutItem.sa) && xv1.a(this.overview, frembedShortCutItem.overview) && xv1.a(this.overview_fr, frembedShortCutItem.overview_fr) && xv1.a(this.trailer, frembedShortCutItem.trailer) && xv1.a(this.media_type, frembedShortCutItem.media_type);
        }

        public final List<FrembedCastItem> getCast() {
            return this.cast;
        }

        public final String getDirector() {
            return this.director;
        }

        public final String getFirst_air_date() {
            return this.first_air_date;
        }

        public final Integer getId() {
            return this.id;
        }

        public final String getImdb() {
            return this.imdb;
        }

        public final String getMedia_type() {
            return this.media_type;
        }

        public final String getName() {
            return this.name;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getOverview_fr() {
            return this.overview_fr;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final String getPoster_path() {
            return this.poster_path;
        }

        public final Double getRating() {
            return this.rating;
        }

        public final String getRelease_date() {
            return this.release_date;
        }

        public final Integer getSa() {
            return this.sa;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitle_fr() {
            return this.title_fr;
        }

        public final String getTmdb() {
            return this.tmdb;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getYear() {
            return this.year;
        }

        public int hashCode() {
            String str = this.tmdb;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.id;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.imdb;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.title_fr;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.name;
            int i = cd2.i(this.cast, sc0.c((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.director), 31);
            String str6 = this.poster;
            int iHashCode6 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.poster_path;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.version;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.year;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.release_date;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.first_air_date;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            Double d = this.rating;
            int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
            Integer num2 = this.sa;
            int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str12 = this.overview;
            int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.overview_fr;
            int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.trailer;
            int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.media_type;
            return iHashCode16 + (str15 != null ? str15.hashCode() : 0);
        }

        public final void setMedia_type(String str) {
            this.media_type = str;
        }

        public final void setOverview(String str) {
            this.overview = str;
        }

        public final void setOverview_fr(String str) {
            this.overview_fr = str;
        }

        public final void setSa(Integer num) {
            this.sa = num;
        }

        public final void setTrailer(String str) {
            this.trailer = str;
        }

        public String toString() {
            String str = this.tmdb;
            Integer num = this.id;
            String str2 = this.imdb;
            String str3 = this.title;
            String str4 = this.title_fr;
            String str5 = this.name;
            String str6 = this.director;
            List<FrembedCastItem> list = this.cast;
            String str7 = this.poster;
            String str8 = this.poster_path;
            String str9 = this.version;
            String str10 = this.year;
            String str11 = this.release_date;
            String str12 = this.first_air_date;
            Double d = this.rating;
            Integer num2 = this.sa;
            String str13 = this.overview;
            String str14 = this.overview_fr;
            String str15 = this.trailer;
            String str16 = this.media_type;
            StringBuilder sb = new StringBuilder("FrembedShortCutItem(tmdb=");
            sb.append(str);
            sb.append(", id=");
            sb.append(num);
            sb.append(", imdb=");
            sc0.u(sb, str2, ", title=", str3, ", title_fr=");
            sc0.u(sb, str4, ", name=", str5, ", director=");
            sb.append(str6);
            sb.append(", cast=");
            sb.append(list);
            sb.append(", poster=");
            sc0.u(sb, str7, ", poster_path=", str8, ", version=");
            sc0.u(sb, str9, ", year=", str10, ", release_date=");
            sc0.u(sb, str11, ", first_air_date=", str12, ", rating=");
            sb.append(d);
            sb.append(", sa=");
            sb.append(num2);
            sb.append(", overview=");
            sc0.u(sb, str13, ", overview_fr=", str14, ", trailer=");
            return u95.g(sb, str15, ", media_type=", str16, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedShowItem {
        private final List<String> backdrops;
        private final List<FrembedCastItem> cast;
        private final String director;
        private final String genres;
        private final String imdb;
        private final String overview;
        private final String overview_fr;
        private final String poster;
        private final Double rating;
        private final String title;
        private final String title_fr;
        private final Integer tmdb;
        private final String trailer;
        private final String year;

        public FrembedShowItem(String str, String str2, String str3, Integer num, String str4, String str5, Double d, String str6, String str7, String str8, String str9, String str10, List<String> list, List<FrembedCastItem> list2) {
            this.director = str;
            this.genres = str2;
            this.imdb = str3;
            this.tmdb = num;
            this.overview = str4;
            this.overview_fr = str5;
            this.rating = d;
            this.title = str6;
            this.title_fr = str7;
            this.trailer = str8;
            this.year = str9;
            this.poster = str10;
            this.backdrops = list;
            this.cast = list2;
        }

        public final String component1() {
            return this.director;
        }

        public final String component10() {
            return this.trailer;
        }

        public final String component11() {
            return this.year;
        }

        public final String component12() {
            return this.poster;
        }

        public final List<String> component13() {
            return this.backdrops;
        }

        public final List<FrembedCastItem> component14() {
            return this.cast;
        }

        public final String component2() {
            return this.genres;
        }

        public final String component3() {
            return this.imdb;
        }

        public final Integer component4() {
            return this.tmdb;
        }

        public final String component5() {
            return this.overview;
        }

        public final String component6() {
            return this.overview_fr;
        }

        public final Double component7() {
            return this.rating;
        }

        public final String component8() {
            return this.title;
        }

        public final String component9() {
            return this.title_fr;
        }

        public final FrembedShowItem copy(String str, String str2, String str3, Integer num, String str4, String str5, Double d, String str6, String str7, String str8, String str9, String str10, List<String> list, List<FrembedCastItem> list2) {
            return new FrembedShowItem(str, str2, str3, num, str4, str5, d, str6, str7, str8, str9, str10, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedShowItem)) {
                return false;
            }
            FrembedShowItem frembedShowItem = (FrembedShowItem) obj;
            return xv1.a(this.director, frembedShowItem.director) && xv1.a(this.genres, frembedShowItem.genres) && xv1.a(this.imdb, frembedShowItem.imdb) && xv1.a(this.tmdb, frembedShowItem.tmdb) && xv1.a(this.overview, frembedShowItem.overview) && xv1.a(this.overview_fr, frembedShowItem.overview_fr) && xv1.a(this.rating, frembedShowItem.rating) && xv1.a(this.title, frembedShowItem.title) && xv1.a(this.title_fr, frembedShowItem.title_fr) && xv1.a(this.trailer, frembedShowItem.trailer) && xv1.a(this.year, frembedShowItem.year) && xv1.a(this.poster, frembedShowItem.poster) && xv1.a(this.backdrops, frembedShowItem.backdrops) && xv1.a(this.cast, frembedShowItem.cast);
        }

        public final List<String> getBackdrops() {
            return this.backdrops;
        }

        public final List<FrembedCastItem> getCast() {
            return this.cast;
        }

        public final String getDirector() {
            return this.director;
        }

        public final String getGenres() {
            return this.genres;
        }

        public final String getImdb() {
            return this.imdb;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getOverview_fr() {
            return this.overview_fr;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final Double getRating() {
            return this.rating;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitle_fr() {
            return this.title_fr;
        }

        public final Integer getTmdb() {
            return this.tmdb;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public final String getYear() {
            return this.year;
        }

        public int hashCode() {
            String str = this.director;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.genres;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imdb;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.tmdb;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.overview;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.overview_fr;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Double d = this.rating;
            int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
            String str6 = this.title;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.title_fr;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.trailer;
            int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.year;
            int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.poster;
            int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
            List<String> list = this.backdrops;
            int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
            List<FrembedCastItem> list2 = this.cast;
            return iHashCode13 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            String str = this.director;
            String str2 = this.genres;
            String str3 = this.imdb;
            Integer num = this.tmdb;
            String str4 = this.overview;
            String str5 = this.overview_fr;
            Double d = this.rating;
            String str6 = this.title;
            String str7 = this.title_fr;
            String str8 = this.trailer;
            String str9 = this.year;
            String str10 = this.poster;
            List<String> list = this.backdrops;
            List<FrembedCastItem> list2 = this.cast;
            StringBuilder sbT = t00.t("FrembedShowItem(director=", str, ", genres=", str2, ", imdb=");
            sbT.append(str3);
            sbT.append(", tmdb=");
            sbT.append(num);
            sbT.append(", overview=");
            sc0.u(sbT, str4, ", overview_fr=", str5, ", rating=");
            sbT.append(d);
            sbT.append(", title=");
            sbT.append(str6);
            sbT.append(", title_fr=");
            sc0.u(sbT, str7, ", trailer=", str8, ", year=");
            sc0.u(sbT, str9, ", poster=", str10, ", backdrops=");
            sbT.append(list);
            sbT.append(", cast=");
            sbT.append(list2);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedSimilarItem {
        private final String poster_path;
        private final String title;
        private final int tmdb;

        public FrembedSimilarItem(int i, String str, String str2) {
            xv1.f(str, "title");
            this.tmdb = i;
            this.title = str;
            this.poster_path = str2;
        }

        public static /* synthetic */ FrembedSimilarItem copy$default(FrembedSimilarItem frembedSimilarItem, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = frembedSimilarItem.tmdb;
            }
            if ((i2 & 2) != 0) {
                str = frembedSimilarItem.title;
            }
            if ((i2 & 4) != 0) {
                str2 = frembedSimilarItem.poster_path;
            }
            return frembedSimilarItem.copy(i, str, str2);
        }

        public final int component1() {
            return this.tmdb;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.poster_path;
        }

        public final FrembedSimilarItem copy(int i, String str, String str2) {
            xv1.f(str, "title");
            return new FrembedSimilarItem(i, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrembedSimilarItem)) {
                return false;
            }
            FrembedSimilarItem frembedSimilarItem = (FrembedSimilarItem) obj;
            return this.tmdb == frembedSimilarItem.tmdb && xv1.a(this.title, frembedSimilarItem.title) && xv1.a(this.poster_path, frembedSimilarItem.poster_path);
        }

        public final String getPoster_path() {
            return this.poster_path;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTmdb() {
            return this.tmdb;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this.tmdb) * 31, 31, this.title);
            String str = this.poster_path;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            int i = this.tmdb;
            String str = this.title;
            return sc0.i(u95.h("FrembedSimilarItem(tmdb=", ", title=", str, ", poster_path=", i), this.poster_path, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FrembedTvShowsResponse {
        private final List<FrembedShortCutItem> series;

        public FrembedTvShowsResponse(List<FrembedShortCutItem> list) {
            xv1.f(list, "series");
            this.series = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FrembedTvShowsResponse copy$default(FrembedTvShowsResponse frembedTvShowsResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = frembedTvShowsResponse.series;
            }
            return frembedTvShowsResponse.copy(list);
        }

        public final List<FrembedShortCutItem> component1() {
            return this.series;
        }

        public final FrembedTvShowsResponse copy(List<FrembedShortCutItem> list) {
            xv1.f(list, "series");
            return new FrembedTvShowsResponse(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FrembedTvShowsResponse) && xv1.a(this.series, ((FrembedTvShowsResponse) obj).series);
        }

        public final List<FrembedShortCutItem> getSeries() {
            return this.series;
        }

        public int hashCode() {
            return this.series.hashCode();
        }

        public String toString() {
            return "FrembedTvShowsResponse(series=" + this.series + ")";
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
                client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(new ux(2));
                r74VarG.p(dj1.a());
                r74VarG.D(client);
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }

            public final Service buildAddressFetcher() {
                r74 r74Var = new r74(21);
                r74Var.w(FrembedProvider.INSTANCE.getPortalUrl());
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.D(client);
                Object objB = r74Var.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getApiListEp$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiListEp");
                }
                if ((i & 2) != 0) {
                    str2 = "Mozilla";
                }
                return service.getApiListEp(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getApiPublic$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiPublic");
                }
                if ((i & 2) != 0) {
                    str2 = "Mozilla";
                }
                return service.getApiPublic(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getApiSearch$default(Service service, int i, String str, String str2, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiSearch");
                }
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                if ((i2 & 4) != 0) {
                    str2 = "Mozilla";
                }
                return service.getApiSearch(i, str, str2, qj0Var);
            }

            public static /* synthetic */ Object getApiSearchActor$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiSearchActor");
                }
                if ((i & 2) != 0) {
                    str2 = "Mozilla";
                }
                return service.getApiSearchActor(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getApiSimilar$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiSimilar");
                }
                if ((i & 1) != 0) {
                    str = "movies";
                }
                if ((i & 4) != 0) {
                    str3 = "Mozilla";
                }
                return service.getApiSimilar(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getApiView$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApiView");
                }
                if ((i & 2) != 0) {
                    str2 = "Mozilla";
                }
                return service.getApiView(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getMovies$default(Service service, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
                }
                if ((i3 & 1) != 0) {
                    i = 1;
                }
                if ((i3 & 2) != 0) {
                    i2 = 16;
                }
                if ((i3 & 4) != 0) {
                    str = "date_creation";
                }
                if ((i3 & 8) != 0) {
                    str2 = "desc";
                }
                if ((i3 & 16) != 0) {
                    str3 = "";
                }
                if ((i3 & 32) != 0) {
                    str4 = "title";
                }
                if ((i3 & 64) != 0) {
                    str5 = "";
                }
                if ((i3 & 128) != 0) {
                    str6 = "";
                }
                if ((i3 & 256) != 0) {
                    str7 = "Mozilla";
                }
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                String str11 = str3;
                String str12 = str4;
                return service.getMovies(i, i2, str, str2, str11, str12, str9, str10, str8, qj0Var);
            }

            public static /* synthetic */ Object getPortalHome$default(Service service, String str, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPortalHome");
                }
                if ((i & 1) != 0) {
                    str = "Mozilla";
                }
                return service.getPortalHome(str, qj0Var);
            }

            public static /* synthetic */ Object getTvShows$default(Service service, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShows");
                }
                if ((i3 & 1) != 0) {
                    i = 1;
                }
                if ((i3 & 2) != 0) {
                    i2 = 16;
                }
                if ((i3 & 4) != 0) {
                    str = "date_creation";
                }
                if ((i3 & 8) != 0) {
                    str2 = "desc";
                }
                if ((i3 & 16) != 0) {
                    str3 = "";
                }
                if ((i3 & 32) != 0) {
                    str4 = "title";
                }
                if ((i3 & 64) != 0) {
                    str5 = "";
                }
                if ((i3 & 128) != 0) {
                    str6 = "";
                }
                if ((i3 & 256) != 0) {
                    str7 = "Mozilla";
                }
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                String str11 = str3;
                String str12 = str4;
                return service.getTvShows(i, i2, str, str2, str11, str12, str9, str10, str8, qj0Var);
            }

            public static /* synthetic */ Object loadPage$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadPage");
                }
                if ((i & 2) != 0) {
                    str2 = "Mozilla";
                }
                return service.loadPage(str, str2, qj0Var);
            }
        }

        @mg1("api/public/tv-show/{id}/listep")
        Object getApiListEp(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("user-agent") String str2, qj0<? super List<FrembedSeasonResponse>> qj0Var);

        @mg1("api/public/movies/{section}")
        Object getApiPublic(@tx2("section") String str, @mk1("user-agent") String str2, qj0<? super List<FrembedShortCutItem>> qj0Var);

        @mg1("api/public/search")
        Object getApiSearch(@me3(TMDb3.Params.Key.PAGE) int i, @me3("query") String str, @mk1("user-agent") String str2, qj0<? super FrembedSearchResponse> qj0Var);

        @mg1("api/public/actor/{id}")
        Object getApiSearchActor(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("user-agent") String str2, qj0<? super FrembedSearchActorsResponse> qj0Var);

        @mg1("api/public/{type}/similar/{id}")
        Object getApiSimilar(@tx2("type") String str, @tx2(TranslateLanguage.INDONESIAN) String str2, @mk1("user-agent") String str3, qj0<? super List<FrembedSimilarItem>> qj0Var);

        @mg1("api/views/{section}")
        Object getApiView(@tx2("section") String str, @mk1("user-agent") String str2, qj0<? super List<FrembedShortCutItem>> qj0Var);

        @mg1("api/public/movies/{id}")
        Object getMovie(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super FrembedShowItem> qj0Var);

        @mg1("api/public/movies")
        Object getMovies(@me3(TMDb3.Params.Key.PAGE) int i, @me3("pageSize") int i2, @me3("orderBy") String str, @me3("orderDirection") String str2, @me3("searchQuery") String str3, @me3("searchBy") String str4, @me3("version") String str5, @me3("genre") String str6, @mk1("user-agent") String str7, qj0<? super FrembedMoviesResponse> qj0Var);

        @mg1(".")
        Object getPortalHome(@mk1("user-agent") String str, qj0<? super bx0> qj0Var);

        @mg1("api/public/tv-show/{id}")
        Object getTvShow(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super FrembedShowItem> qj0Var);

        @mg1("api/public/tv-show")
        Object getTvShows(@me3(TMDb3.Params.Key.PAGE) int i, @me3("pageSize") int i2, @me3("orderBy") String str, @me3("orderDirection") String str2, @me3("searchQuery") String str3, @me3("searchBy") String str4, @me3("version") String str5, @me3("genre") String str6, @mk1("user-agent") String str7, qj0<? super FrembedTvShowsResponse> qj0Var);

        @mg1("{url}")
        Object loadPage(@tx2("url") String str, @mk1("user-agent") String str2, qj0<? super tl3<String>> qj0Var);

        @mg1
        Object loadPageRaw(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {395}, m = "getEpisodesBySeason")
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
            return FrembedProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {411, 413}, m = "getGenre")
    public static final class C02141 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02141(qj0<? super C02141> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {244, 249, 251, 253, 255, 257, 259}, m = "getHome")
    public static final class C02151 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02151(qj0<? super C02151> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {296, 299, 304}, m = "getMovie")
    public static final class C02161 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C02161(qj0<? super C02161> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {286, 287}, m = "getMovies")
    public static final class C02171 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02171(qj0<? super C02171> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {423, 425}, m = "getPeople")
    public static final class C02181 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02181(qj0<? super C02181> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {339, 342, 347, 350}, m = "getTvShow")
    public static final class C02191 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C02191(qj0<? super C02191> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {291, 292}, m = "getTvShows")
    public static final class C02201 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C02201(qj0<? super C02201> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$initializeService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {662, 528}, m = "initializeService")
    public static final class C02211 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02211(qj0<? super C02211> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.initializeService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {662, 459, 466, 489, 504}, m = "onChangeUrl")
    public static final class C02221 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C02221(qj0<? super C02221> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrembedProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrembedProvider", f = "FrembedProvider.kt", l = {277, 280}, m = "search")
    public static final class C02231 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02231(qj0<? super C02231> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrembedProvider.this.search(null, 0, this);
        }
    }

    static {
        FrembedProvider frembedProvider = new FrembedProvider();
        INSTANCE = frembedProvider;
        name = "Frembed";
        defaultPortalUrl = "https://audin213.com/";
        portalUrl = frembedProvider.getDefaultPortalUrl();
        defaultBaseUrl = "https://frembed.casa/";
        baseUrl = frembedProvider.getDefaultBaseUrl();
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        initializationMutex = new jo2();
        qw2[] qw2VarArr = {new qw2("28", "Action"), new qw2("12", "Adventure"), new qw2("16", "Animation"), new qw2("35", "Comedy"), new qw2("80", "Crime"), new qw2("99", "Documentary"), new qw2("19", "Drama"), new qw2("10751", "Family"), new qw2("14", "Fantasy"), new qw2("36", "History"), new qw2("27", "Horror"), new qw2("10402", "Music"), new qw2("9648", "Mystery"), new qw2("10749", "Romance"), new qw2("878", "Sci-Fi"), new qw2("10770", "TV Movie"), new qw2("53", "Thriller"), new qw2("10752", "War"), new qw2("37", "Western")};
        HashMap<String, String> map = new HashMap<>(q82.c(19));
        q82.j(map, qw2VarArr);
        genres = map;
    }

    private FrembedProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object initializeService(qj0<? super pu4> qj0Var) throws Throwable {
        C02211 c02211;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C02211) {
            c02211 = (C02211) qj0Var;
            int i = c02211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02211.label = i - Integer.MIN_VALUE;
            } else {
                c02211 = new C02211(qj0Var);
            }
        } else {
            c02211 = new C02211(qj0Var);
        }
        Object obj = c02211.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02211.label;
        pu4 pu4Var = pu4.a;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = initializationMutex;
                c02211.L$0 = go2Var3;
                c02211.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c02211);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02211.L$0;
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
            go2 go2Var4 = (go2) c02211.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            if (serviceInitialized) {
                ((jo2) go2Var).e(null);
                return pu4Var;
            }
            FrembedProvider frembedProvider = INSTANCE;
            c02211.L$0 = go2Var;
            c02211.label = 2;
            Object objOnChangeUrl$default = ProviderConfigUrl.DefaultImpls.onChangeUrl$default(frembedProvider, false, c02211, 1, null);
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

    public static /* synthetic */ List toListShow$default(FrembedProvider frembedProvider, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return frembedProvider.toListShow(list, z, z2);
    }

    public static /* synthetic */ Show toShow$default(FrembedProvider frembedProvider, FrembedShortCutItem frembedShortCutItem, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return frembedProvider.toShow(frembedShortCutItem, z, z2);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        List<FrembedListEpItem> episodes;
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
        Object apiListEp$default = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        Object obj = null;
        try {
            if (i2 == 0) {
                o56.d(apiListEp$default);
                List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
                String str3 = (String) listA0.get(0);
                str2 = (String) listA0.get(1);
                Service service2 = service;
                if (service2 == null) {
                    xv1.q("service");
                    throw null;
                }
                anonymousClass2.L$0 = str2;
                anonymousClass2.label = 1;
                apiListEp$default = Service.DefaultImpls.getApiListEp$default(service2, str3, null, anonymousClass2, 2, null);
                if (apiListEp$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) anonymousClass2.L$0;
                o56.d(apiListEp$default);
            }
            for (Object obj2 : (Iterable) apiListEp$default) {
                if (xv1.a(String.valueOf(((FrembedSeasonResponse) obj2).getSa()), str2)) {
                    obj = obj2;
                    break;
                }
            }
            FrembedSeasonResponse frembedSeasonResponse = (FrembedSeasonResponse) obj;
            if (frembedSeasonResponse != null && (episodes = frembedSeasonResponse.getEpisodes()) != null) {
                ArrayList arrayList = new ArrayList(kc0.B(episodes, 10));
                for (FrembedListEpItem frembedListEpItem : episodes) {
                    String strValueOf = String.valueOf(frembedListEpItem.getId());
                    int epi = frembedListEpItem.getEpi();
                    String title = frembedListEpItem.getTitle();
                    if (title == null) {
                        title = "Episode " + frembedListEpItem.getEpi();
                    }
                    arrayList.add(new Episode(strValueOf, epi, title, null, null, null, null, null, 248, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3 A[LOOP:0: B:28:0x009d->B:30:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02141 c02141;
        int i2;
        String str2;
        String str3;
        ArrayList arrayList;
        Iterator<T> it;
        if (qj0Var instanceof C02141) {
            c02141 = (C02141) qj0Var;
            int i3 = c02141.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02141.label = i3 - Integer.MIN_VALUE;
            } else {
                c02141 = new C02141(qj0Var);
            }
        } else {
            c02141 = new C02141(qj0Var);
        }
        C02141 c02142 = c02141;
        Object movies$default = c02142.result;
        Object obj = tk0.R;
        int i4 = c02142.label;
        if (i4 == 0) {
            o56.d(movies$default);
            c02142.L$0 = str;
            i2 = i;
            c02142.I$0 = i2;
            c02142.label = 1;
            if (initializeService(c02142) != obj) {
                str2 = str;
            }
            return obj;
        }
        if (i4 == 1) {
            i2 = c02142.I$0;
            String str4 = (String) c02142.L$0;
            o56.d(movies$default);
            str2 = str4;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c02142.L$0;
            o56.d(movies$default);
        }
        String string = genres.getOrDefault(str3, (String) new Integer(0)).toString();
        List<FrembedShortCutItem> movies = ((FrembedMoviesResponse) movies$default).getMovies();
        arrayList = new ArrayList(kc0.B(movies, 10));
        it = movies.iterator();
        while (it.hasNext()) {
            Show show$default = toShow$default(INSTANCE, (FrembedShortCutItem) it.next(), true, false, 2, null);
            xv1.d(show$default, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Movie");
            arrayList.add((Movie) show$default);
        }
        return new Genre(str3, string, arrayList);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c02142.L$0 = str2;
        c02142.label = 2;
        movies$default = Service.DefaultImpls.getMovies$default(service2, i2, 0, null, null, null, null, null, str2, null, c02142, 382, null);
        if (movies$default != obj) {
            str3 = str2;
            String string2 = genres.getOrDefault(str3, (String) new Integer(0)).toString();
            List<FrembedShortCutItem> movies2 = ((FrembedMoviesResponse) movies$default).getMovies();
            arrayList = new ArrayList(kc0.B(movies2, 10));
            it = movies2.iterator();
            while (it.hasNext()) {
                Show show$default2 = toShow$default(INSTANCE, (FrembedShortCutItem) it.next(), true, false, 2, null);
                xv1.d(show$default2, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Movie");
                arrayList.add((Movie) show$default2);
            }
            return new Genre(str3, string2, arrayList);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4 A[Catch: Exception -> 0x017a, PHI: r9 r10 r12
  0x00e4: PHI (r9v3 java.util.List) = (r9v1 java.util.List), (r9v4 java.util.List) binds: [B:47:0x00e0, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r10v3 com.streamflixreborn.streamflix.providers.FrembedProvider) = 
  (r10v1 com.streamflixreborn.streamflix.providers.FrembedProvider)
  (r10v4 com.streamflixreborn.streamflix.providers.FrembedProvider)
 binds: [B:47:0x00e0, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r12v13 java.lang.Object) = (r12v12 java.lang.Object), (r12v1 java.lang.Object) binds: [B:47:0x00e0, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106 A[Catch: Exception -> 0x017a, PHI: r9 r10 r12
  0x0106: PHI (r9v5 java.util.List) = (r9v3 java.util.List), (r9v6 java.util.List) binds: [B:52:0x0103, B:25:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r10v5 com.streamflixreborn.streamflix.providers.FrembedProvider) = 
  (r10v3 com.streamflixreborn.streamflix.providers.FrembedProvider)
  (r10v6 com.streamflixreborn.streamflix.providers.FrembedProvider)
 binds: [B:52:0x0103, B:25:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r12v18 java.lang.Object) = (r12v17 java.lang.Object), (r12v1 java.lang.Object) binds: [B:52:0x0103, B:25:0x0067] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0115 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128 A[Catch: Exception -> 0x017a, PHI: r9 r10 r12
  0x0128: PHI (r9v7 java.util.List) = (r9v5 java.util.List), (r9v8 java.util.List) binds: [B:57:0x0125, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x0128: PHI (r10v7 com.streamflixreborn.streamflix.providers.FrembedProvider) = 
  (r10v5 com.streamflixreborn.streamflix.providers.FrembedProvider)
  (r10v8 com.streamflixreborn.streamflix.providers.FrembedProvider)
 binds: [B:57:0x0125, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x0128: PHI (r12v23 java.lang.Object) = (r12v22 java.lang.Object), (r12v1 java.lang.Object) binds: [B:57:0x0125, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0137 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a A[Catch: Exception -> 0x017a, PHI: r9 r10 r12
  0x014a: PHI (r9v9 java.util.List) = (r9v7 java.util.List), (r9v10 java.util.List) binds: [B:62:0x0147, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r10v9 com.streamflixreborn.streamflix.providers.FrembedProvider) = 
  (r10v7 com.streamflixreborn.streamflix.providers.FrembedProvider)
  (r10v10 com.streamflixreborn.streamflix.providers.FrembedProvider)
 binds: [B:62:0x0147, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r12v28 java.lang.Object) = (r12v27 java.lang.Object), (r12v1 java.lang.Object) binds: [B:62:0x0147, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159 A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c A[Catch: Exception -> 0x017a, TRY_ENTER, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0180 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0184 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0188 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x018c A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0190 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:64:0x014a, B:66:0x0159, B:73:0x017c, B:74:0x017f, B:59:0x0128, B:61:0x0137, B:75:0x0180, B:76:0x0183, B:54:0x0106, B:56:0x0115, B:77:0x0184, B:78:0x0187, B:49:0x00e4, B:51:0x00f3, B:79:0x0188, B:80:0x018b, B:44:0x00c1, B:46:0x00d0, B:81:0x018c, B:82:0x018f, B:38:0x00a7, B:40:0x00ab, B:83:0x0190, B:84:0x0193), top: B:87:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.Object] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02151 c02151;
        FrembedProvider frembedProvider;
        List arrayList;
        Service service2;
        Object apiPublic$default;
        FrembedProvider frembedProvider2;
        Service service3;
        Service service4;
        Service service5;
        Service service6;
        Service service7;
        List list;
        FrembedProvider frembedProvider3;
        if (qj0Var instanceof C02151) {
            c02151 = (C02151) qj0Var;
            int i = c02151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02151.label = i - Integer.MIN_VALUE;
            } else {
                c02151 = new C02151(qj0Var);
            }
        } else {
            c02151 = new C02151(qj0Var);
        }
        C02151 c02152 = c02151;
        Object apiPublic$default2 = c02152.result;
        tk0 tk0Var = tk0.R;
        ?? r1 = c02152.label;
        try {
            switch (r1) {
                case 0:
                    o56.d(apiPublic$default2);
                    c02152.L$0 = this;
                    c02152.label = 1;
                    if (initializeService(c02152) != tk0Var) {
                        frembedProvider = this;
                        arrayList = new ArrayList();
                        try {
                            service2 = service;
                            if (service2 != null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02152.L$0 = frembedProvider;
                            c02152.L$1 = arrayList;
                            c02152.label = 2;
                            apiPublic$default = Service.DefaultImpls.getApiPublic$default(service2, "ranking", null, c02152, 2, null);
                            if (apiPublic$default == tk0Var) {
                                frembedProvider2 = frembedProvider;
                                apiPublic$default2 = apiPublic$default;
                                arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, ""));
                                service3 = service;
                                if (service3 == null) {
                                    xv1.q("service");
                                    throw null;
                                }
                                c02152.L$0 = frembedProvider2;
                                c02152.L$1 = arrayList;
                                c02152.label = 3;
                                apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service3, "latest", null, c02152, 2, null);
                                if (apiPublic$default2 != tk0Var) {
                                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouveaux films"));
                                    service4 = service;
                                    if (service4 != null) {
                                        xv1.q("service");
                                        throw null;
                                    }
                                    c02152.L$0 = frembedProvider2;
                                    c02152.L$1 = arrayList;
                                    c02152.label = 4;
                                    apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service4, "updated", null, c02152, 2, null);
                                    if (apiPublic$default2 == tk0Var) {
                                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Films mis à jour"));
                                        service5 = service;
                                        if (service5 == null) {
                                            xv1.q("service");
                                            throw null;
                                        }
                                        c02152.L$0 = frembedProvider2;
                                        c02152.L$1 = arrayList;
                                        c02152.label = 5;
                                        apiPublic$default2 = Service.DefaultImpls.getApiView$default(service5, "most-viewed", null, c02152, 2, null);
                                        if (apiPublic$default2 != tk0Var) {
                                            arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                                            service6 = service;
                                            if (service6 != null) {
                                                xv1.q("service");
                                                throw null;
                                            }
                                            c02152.L$0 = frembedProvider2;
                                            c02152.L$1 = arrayList;
                                            c02152.label = 6;
                                            apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                                            if (apiPublic$default2 == tk0Var) {
                                                arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                                                service7 = service;
                                                if (service7 == null) {
                                                    xv1.q("service");
                                                    throw null;
                                                }
                                                c02152.L$0 = frembedProvider2;
                                                c02152.L$1 = arrayList;
                                                c02152.label = 7;
                                                apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                                                if (apiPublic$default2 != tk0Var) {
                                                    list = arrayList;
                                                    frembedProvider3 = frembedProvider2;
                                                    list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                                                    return list;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Exception unused) {
                            return arrayList;
                        }
                    }
                    return tk0Var;
                case 1:
                    FrembedProvider frembedProvider4 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    frembedProvider = frembedProvider4;
                    arrayList = new ArrayList();
                    service2 = service;
                    if (service2 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider;
                    c02152.L$1 = arrayList;
                    c02152.label = 2;
                    apiPublic$default = Service.DefaultImpls.getApiPublic$default(service2, "ranking", null, c02152, 2, null);
                    if (apiPublic$default == tk0Var) {
                        frembedProvider2 = frembedProvider;
                        apiPublic$default2 = apiPublic$default;
                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, ""));
                        service3 = service;
                        if (service3 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02152.L$0 = frembedProvider2;
                        c02152.L$1 = arrayList;
                        c02152.label = 3;
                        apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service3, "latest", null, c02152, 2, null);
                        if (apiPublic$default2 != tk0Var) {
                            arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouveaux films"));
                            service4 = service;
                            if (service4 != null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02152.L$0 = frembedProvider2;
                            c02152.L$1 = arrayList;
                            c02152.label = 4;
                            apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service4, "updated", null, c02152, 2, null);
                            if (apiPublic$default2 == tk0Var) {
                                arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Films mis à jour"));
                                service5 = service;
                                if (service5 == null) {
                                    xv1.q("service");
                                    throw null;
                                }
                                c02152.L$0 = frembedProvider2;
                                c02152.L$1 = arrayList;
                                c02152.label = 5;
                                apiPublic$default2 = Service.DefaultImpls.getApiView$default(service5, "most-viewed", null, c02152, 2, null);
                                if (apiPublic$default2 != tk0Var) {
                                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                                    service6 = service;
                                    if (service6 != null) {
                                        xv1.q("service");
                                        throw null;
                                    }
                                    c02152.L$0 = frembedProvider2;
                                    c02152.L$1 = arrayList;
                                    c02152.label = 6;
                                    apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                                    if (apiPublic$default2 == tk0Var) {
                                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                                        service7 = service;
                                        if (service7 == null) {
                                            xv1.q("service");
                                            throw null;
                                        }
                                        c02152.L$0 = frembedProvider2;
                                        c02152.L$1 = arrayList;
                                        c02152.label = 7;
                                        apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                                        if (apiPublic$default2 != tk0Var) {
                                            list = arrayList;
                                            frembedProvider3 = frembedProvider2;
                                            list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                                            return list;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return tk0Var;
                case 2:
                    List list2 = (List) c02152.L$1;
                    FrembedProvider frembedProvider5 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    arrayList = list2;
                    frembedProvider2 = frembedProvider5;
                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, ""));
                    service3 = service;
                    if (service3 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider2;
                    c02152.L$1 = arrayList;
                    c02152.label = 3;
                    apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service3, "latest", null, c02152, 2, null);
                    if (apiPublic$default2 != tk0Var) {
                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouveaux films"));
                        service4 = service;
                        if (service4 != null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02152.L$0 = frembedProvider2;
                        c02152.L$1 = arrayList;
                        c02152.label = 4;
                        apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service4, "updated", null, c02152, 2, null);
                        if (apiPublic$default2 == tk0Var) {
                            arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Films mis à jour"));
                            service5 = service;
                            if (service5 == null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02152.L$0 = frembedProvider2;
                            c02152.L$1 = arrayList;
                            c02152.label = 5;
                            apiPublic$default2 = Service.DefaultImpls.getApiView$default(service5, "most-viewed", null, c02152, 2, null);
                            if (apiPublic$default2 != tk0Var) {
                                arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                                service6 = service;
                                if (service6 != null) {
                                    xv1.q("service");
                                    throw null;
                                }
                                c02152.L$0 = frembedProvider2;
                                c02152.L$1 = arrayList;
                                c02152.label = 6;
                                apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                                if (apiPublic$default2 == tk0Var) {
                                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                                    service7 = service;
                                    if (service7 == null) {
                                        xv1.q("service");
                                        throw null;
                                    }
                                    c02152.L$0 = frembedProvider2;
                                    c02152.L$1 = arrayList;
                                    c02152.label = 7;
                                    apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                                    if (apiPublic$default2 != tk0Var) {
                                        list = arrayList;
                                        frembedProvider3 = frembedProvider2;
                                        list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                                        return list;
                                    }
                                }
                            }
                        }
                    }
                    return tk0Var;
                case 3:
                    List list3 = (List) c02152.L$1;
                    FrembedProvider frembedProvider6 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    arrayList = list3;
                    frembedProvider2 = frembedProvider6;
                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouveaux films"));
                    service4 = service;
                    if (service4 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider2;
                    c02152.L$1 = arrayList;
                    c02152.label = 4;
                    apiPublic$default2 = Service.DefaultImpls.getApiPublic$default(service4, "updated", null, c02152, 2, null);
                    if (apiPublic$default2 == tk0Var) {
                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Films mis à jour"));
                        service5 = service;
                        if (service5 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02152.L$0 = frembedProvider2;
                        c02152.L$1 = arrayList;
                        c02152.label = 5;
                        apiPublic$default2 = Service.DefaultImpls.getApiView$default(service5, "most-viewed", null, c02152, 2, null);
                        if (apiPublic$default2 != tk0Var) {
                            arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                            service6 = service;
                            if (service6 != null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02152.L$0 = frembedProvider2;
                            c02152.L$1 = arrayList;
                            c02152.label = 6;
                            apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                            if (apiPublic$default2 == tk0Var) {
                                arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                                service7 = service;
                                if (service7 == null) {
                                    xv1.q("service");
                                    throw null;
                                }
                                c02152.L$0 = frembedProvider2;
                                c02152.L$1 = arrayList;
                                c02152.label = 7;
                                apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                                if (apiPublic$default2 != tk0Var) {
                                    list = arrayList;
                                    frembedProvider3 = frembedProvider2;
                                    list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                                    return list;
                                }
                            }
                        }
                    }
                    return tk0Var;
                case 4:
                    List list4 = (List) c02152.L$1;
                    FrembedProvider frembedProvider7 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    arrayList = list4;
                    frembedProvider2 = frembedProvider7;
                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Films mis à jour"));
                    service5 = service;
                    if (service5 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider2;
                    c02152.L$1 = arrayList;
                    c02152.label = 5;
                    apiPublic$default2 = Service.DefaultImpls.getApiView$default(service5, "most-viewed", null, c02152, 2, null);
                    if (apiPublic$default2 != tk0Var) {
                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                        service6 = service;
                        if (service6 != null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02152.L$0 = frembedProvider2;
                        c02152.L$1 = arrayList;
                        c02152.label = 6;
                        apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                        if (apiPublic$default2 == tk0Var) {
                            arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                            service7 = service;
                            if (service7 == null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02152.L$0 = frembedProvider2;
                            c02152.L$1 = arrayList;
                            c02152.label = 7;
                            apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                            if (apiPublic$default2 != tk0Var) {
                                list = arrayList;
                                frembedProvider3 = frembedProvider2;
                                list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                                return list;
                            }
                        }
                    }
                    return tk0Var;
                case 5:
                    List list5 = (List) c02152.L$1;
                    FrembedProvider frembedProvider8 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    arrayList = list5;
                    frembedProvider2 = frembedProvider8;
                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Meilleurs films"));
                    service6 = service;
                    if (service6 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider2;
                    c02152.L$1 = arrayList;
                    c02152.label = 6;
                    apiPublic$default2 = Service.DefaultImpls.getApiView$default(service6, "latest-added-seasons", null, c02152, 2, null);
                    if (apiPublic$default2 == tk0Var) {
                        arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                        service7 = service;
                        if (service7 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02152.L$0 = frembedProvider2;
                        c02152.L$1 = arrayList;
                        c02152.label = 7;
                        apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                        if (apiPublic$default2 != tk0Var) {
                            list = arrayList;
                            frembedProvider3 = frembedProvider2;
                            list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                            return list;
                        }
                    }
                    return tk0Var;
                case 6:
                    List list6 = (List) c02152.L$1;
                    FrembedProvider frembedProvider9 = (FrembedProvider) c02152.L$0;
                    o56.d(apiPublic$default2);
                    arrayList = list6;
                    frembedProvider2 = frembedProvider9;
                    arrayList.add(frembedProvider2.toCategorie((List) apiPublic$default2, "Nouvelles séries"));
                    service7 = service;
                    if (service7 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02152.L$0 = frembedProvider2;
                    c02152.L$1 = arrayList;
                    c02152.label = 7;
                    apiPublic$default2 = Service.DefaultImpls.getApiView$default(service7, "most-viewed-seasons", null, c02152, 2, null);
                    if (apiPublic$default2 != tk0Var) {
                        list = arrayList;
                        frembedProvider3 = frembedProvider2;
                        list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                        return list;
                    }
                    return tk0Var;
                case 7:
                    list = (List) c02152.L$1;
                    frembedProvider3 = (FrembedProvider) c02152.L$0;
                    try {
                        o56.d(apiPublic$default2);
                        list.add(frembedProvider3.toCategorie((List) apiPublic$default2, "Meilleures séries"));
                        return list;
                    } catch (Exception unused2) {
                        return list;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception unused3) {
            return r1;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_LOGO);
        return providerCache.length() == 0 ? t00.p(INSTANCE.getBaseUrl(), "favicon-32x32.png") : providerCache;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175 A[LOOP:0: B:69:0x016f->B:71:0x0175, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b6 A[LOOP:1: B:77:0x01b0->B:79:0x01b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01de  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0213  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [j21] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C02161 c02161;
        String str2;
        FrembedProvider frembedProvider;
        yh3 yh3Var;
        String str3;
        yh3 yh3Var2;
        yh3 yh3Var3;
        yh3 yh3Var4;
        FrembedProvider frembedProvider2;
        ?? listShow$default;
        Service service2;
        yh3 yh3Var5;
        FrembedShowItem frembedShowItem;
        String title_fr;
        String overview_fr;
        String strZ;
        String poster;
        String w500;
        List<String> backdrops;
        String original;
        String genres2;
        ?? r27;
        String director;
        ?? r28;
        List<FrembedCastItem> cast;
        String profile_path;
        String original2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str4;
        if (qj0Var instanceof C02161) {
            c02161 = (C02161) qj0Var;
            int i = c02161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02161.label = i - Integer.MIN_VALUE;
            } else {
                c02161 = new C02161(qj0Var);
            }
        } else {
            c02161 = new C02161(qj0Var);
        }
        C02161 c02162 = c02161;
        Object movie = c02162.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02162.label;
        ?? arrayList3 = j21.R;
        try {
            if (i2 == 0) {
                o56.d(movie);
                c02162.L$0 = this;
                c02162.L$1 = str;
                c02162.label = 1;
                if (initializeService(c02162) != tk0Var) {
                    str2 = str;
                    frembedProvider = this;
                }
                return tk0Var;
            }
            if (i2 == 1) {
                String str5 = (String) c02162.L$1;
                FrembedProvider frembedProvider3 = (FrembedProvider) c02162.L$0;
                o56.d(movie);
                frembedProvider = frembedProvider3;
                str2 = str5;
            } else {
                if (i2 == 2) {
                    FrembedProvider frembedProvider4 = (FrembedProvider) c02162.L$4;
                    yh3Var4 = (yh3) c02162.L$3;
                    yh3Var2 = (yh3) c02162.L$2;
                    yh3Var3 = (yh3) c02162.L$1;
                    str3 = (String) c02162.L$0;
                    try {
                        o56.d(movie);
                        frembedProvider2 = frembedProvider4;
                        listShow$default = toListShow$default(frembedProvider2, (List) movie, true, false, 2, null);
                    } catch (Exception unused) {
                        yh3Var4 = yh3Var2;
                        listShow$default = arrayList3;
                    }
                    yh3Var4.R = listShow$default;
                    service2 = service;
                    if (service2 != null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02162.L$0 = yh3Var3;
                    c02162.L$1 = null;
                    c02162.L$2 = null;
                    c02162.L$3 = null;
                    c02162.L$4 = null;
                    c02162.label = 3;
                    movie = service2.getMovie(str3, c02162);
                    if (movie != tk0Var) {
                        yh3Var5 = yh3Var3;
                    }
                    return tk0Var;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yh3Var5 = (yh3) c02162.L$0;
                o56.d(movie);
            }
            frembedShowItem = (FrembedShowItem) movie;
            String strValueOf = String.valueOf(frembedShowItem.getTmdb());
            title_fr = frembedShowItem.getTitle_fr();
            if (title_fr == null && (title_fr = frembedShowItem.getTitle()) == null) {
                title_fr = "Movie";
            }
            String str6 = title_fr;
            overview_fr = frembedShowItem.getOverview_fr();
            if (overview_fr == null) {
                overview_fr = frembedShowItem.getOverview();
            }
            String str7 = overview_fr;
            String year = frembedShowItem.getYear();
            if (frembedShowItem.getTrailer() != null) {
                strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem.getTrailer());
            } else {
                strZ = null;
            }
            Double rating = frembedShowItem.getRating();
            poster = frembedShowItem.getPoster();
            if (poster != null) {
                w500 = TMDb3.INSTANCE.getW500(poster);
            } else {
                w500 = null;
            }
            backdrops = frembedShowItem.getBackdrops();
            if (backdrops != null) {
                y1 y1Var = of3.R;
                str4 = (String) ic0.l0(backdrops);
                if (str4 != null) {
                    original = TMDb3.INSTANCE.getOriginal(str4);
                } else {
                    original = null;
                }
            } else {
                original = null;
            }
            String imdb = frembedShowItem.getImdb();
            genres2 = frembedShowItem.getGenres();
            if (genres2 != null) {
                List<String> listA0 = c24.a0(genres2, new String[]{", "}, 0, 6);
                arrayList2 = new ArrayList(kc0.B(listA0, 10));
                for (String str8 : listA0) {
                    arrayList2.add(new Genre(str8, str8, null, 4, null));
                }
                r27 = arrayList2;
            } else {
                r27 = arrayList3;
            }
            director = frembedShowItem.getDirector();
            if (director != null) {
                List<String> listA1 = c24.a0(director, new String[]{", "}, 0, 6);
                arrayList = new ArrayList(kc0.B(listA1, 10));
                for (String str9 : listA1) {
                    arrayList.add(new People(str9, str9, null, null, null, null, null, null, 252, null));
                }
                r28 = arrayList;
            } else {
                r28 = arrayList3;
            }
            cast = frembedShowItem.getCast();
            if (cast != null) {
                arrayList3 = new ArrayList(kc0.B(cast, 10));
                for (FrembedCastItem frembedCastItem : cast) {
                    String strValueOf2 = String.valueOf(frembedCastItem.getId());
                    String name2 = frembedCastItem.getName();
                    profile_path = frembedCastItem.getProfile_path();
                    if (profile_path != null) {
                        original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                    } else {
                        original2 = null;
                    }
                    arrayList3.add(new People(strValueOf2, name2, original2, null, null, null, null, null, 248, null));
                }
            }
            return new Movie(strValueOf, str6, str7, year, null, strZ, null, rating, w500, original, imdb, null, r27, r28, arrayList3, (List) yh3Var5.R, false, 67664, null);
            Service service3 = service;
            if (service3 == null) {
                xv1.q("service");
                throw null;
            }
            c02162.L$0 = str2;
            c02162.L$1 = yh3Var;
            c02162.L$2 = yh3Var;
            c02162.L$3 = yh3Var;
            c02162.L$4 = frembedProvider;
            c02162.label = 2;
            Object apiSimilar$default = Service.DefaultImpls.getApiSimilar$default(service3, null, str2, null, c02162, 5, null);
            if (apiSimilar$default != tk0Var) {
                str3 = str2;
                yh3Var4 = yh3Var;
                yh3Var2 = yh3Var4;
                yh3Var3 = yh3Var2;
                frembedProvider2 = frembedProvider;
                movie = apiSimilar$default;
                listShow$default = toListShow$default(frembedProvider2, (List) movie, true, false, 2, null);
                yh3Var4.R = listShow$default;
                service2 = service;
                if (service2 != null) {
                    xv1.q("service");
                    throw null;
                }
                c02162.L$0 = yh3Var3;
                c02162.L$1 = null;
                c02162.L$2 = null;
                c02162.L$3 = null;
                c02162.L$4 = null;
                c02162.label = 3;
                movie = service2.getMovie(str3, c02162);
                if (movie != tk0Var) {
                    yh3Var5 = yh3Var3;
                    frembedShowItem = (FrembedShowItem) movie;
                    String strValueOf3 = String.valueOf(frembedShowItem.getTmdb());
                    title_fr = frembedShowItem.getTitle_fr();
                    if (title_fr == null) {
                        title_fr = "Movie";
                    }
                    String str10 = title_fr;
                    overview_fr = frembedShowItem.getOverview_fr();
                    if (overview_fr == null) {
                        overview_fr = frembedShowItem.getOverview();
                    }
                    String str11 = overview_fr;
                    String year2 = frembedShowItem.getYear();
                    if (frembedShowItem.getTrailer() != null) {
                        strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem.getTrailer());
                    } else {
                        strZ = null;
                    }
                    Double rating2 = frembedShowItem.getRating();
                    poster = frembedShowItem.getPoster();
                    if (poster != null) {
                        w500 = TMDb3.INSTANCE.getW500(poster);
                    } else {
                        w500 = null;
                    }
                    backdrops = frembedShowItem.getBackdrops();
                    if (backdrops != null) {
                        y1 y1Var2 = of3.R;
                        str4 = (String) ic0.l0(backdrops);
                        if (str4 != null) {
                            original = TMDb3.INSTANCE.getOriginal(str4);
                        } else {
                            original = null;
                        }
                    } else {
                        original = null;
                    }
                    String imdb2 = frembedShowItem.getImdb();
                    genres2 = frembedShowItem.getGenres();
                    if (genres2 != null) {
                        List<String> listA2 = c24.a0(genres2, new String[]{", "}, 0, 6);
                        arrayList2 = new ArrayList(kc0.B(listA2, 10));
                        while (r3.hasNext()) {
                            arrayList2.add(new Genre(str8, str8, null, 4, null));
                        }
                        r27 = arrayList2;
                    } else {
                        r27 = arrayList3;
                    }
                    director = frembedShowItem.getDirector();
                    if (director != null) {
                        List<String> listA3 = c24.a0(director, new String[]{", "}, 0, 6);
                        arrayList = new ArrayList(kc0.B(listA3, 10));
                        while (r3.hasNext()) {
                            arrayList.add(new People(str9, str9, null, null, null, null, null, null, 252, null));
                        }
                        r28 = arrayList;
                    } else {
                        r28 = arrayList3;
                    }
                    cast = frembedShowItem.getCast();
                    if (cast != null) {
                        arrayList3 = new ArrayList(kc0.B(cast, 10));
                        while (r1.hasNext()) {
                            String strValueOf4 = String.valueOf(frembedCastItem.getId());
                            String name3 = frembedCastItem.getName();
                            profile_path = frembedCastItem.getProfile_path();
                            if (profile_path != null) {
                                original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                            } else {
                                original2 = null;
                            }
                            arrayList3.add(new People(strValueOf4, name3, original2, null, null, null, null, null, 248, null));
                        }
                    }
                    return new Movie(strValueOf3, str10, str11, year2, null, strZ, null, rating2, w500, original, imdb2, null, r27, r28, arrayList3, (List) yh3Var5.R, false, 67664, null);
                }
            }
            return tk0Var;
        } catch (Exception unused2) {
            str3 = str2;
            yh3Var2 = yh3Var;
            yh3Var3 = yh3Var2;
            yh3Var4 = yh3Var2;
            listShow$default = arrayList3;
        }
        yh3Var = new yh3();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r2 == r3) goto L26;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r18, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.streamflixreborn.streamflix.providers.FrembedProvider.C02171
            if (r3 == 0) goto L1a
            r3 = r2
            com.streamflixreborn.streamflix.providers.FrembedProvider$getMovies$1 r3 = (com.streamflixreborn.streamflix.providers.FrembedProvider.C02171) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.label = r4
        L18:
            r14 = r3
            goto L20
        L1a:
            com.streamflixreborn.streamflix.providers.FrembedProvider$getMovies$1 r3 = new com.streamflixreborn.streamflix.providers.FrembedProvider$getMovies$1
            r3.<init>(r2)
            goto L18
        L20:
            java.lang.Object r2 = r14.result
            tk0 r3 = defpackage.tk0.R
            int r4 = r14.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L40
            if (r4 == r6) goto L3a
            if (r4 != r5) goto L32
            defpackage.o56.d(r2)
            goto L6a
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3a:
            int r1 = r14.I$0
            defpackage.o56.d(r2)
            goto L50
        L40:
            defpackage.o56.d(r2)
            if (r1 != r6) goto L50
            r14.I$0 = r1
            r14.label = r6
            java.lang.Object r2 = r0.initializeService(r14)
            if (r2 != r3) goto L50
            goto L69
        L50:
            com.streamflixreborn.streamflix.providers.FrembedProvider$Service r4 = com.streamflixreborn.streamflix.providers.FrembedProvider.service
            if (r4 == 0) goto La2
            r14.label = r5
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 510(0x1fe, float:7.15E-43)
            r16 = 0
            r5 = r1
            java.lang.Object r2 = com.streamflixreborn.streamflix.providers.FrembedProvider.Service.DefaultImpls.getMovies$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            if (r2 != r3) goto L6a
        L69:
            return r3
        L6a:
            com.streamflixreborn.streamflix.providers.FrembedProvider$FrembedMoviesResponse r2 = (com.streamflixreborn.streamflix.providers.FrembedProvider.FrembedMoviesResponse) r2
            java.util.List r1 = r2.getMovies()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = defpackage.kc0.B(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L7f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto La1
            java.lang.Object r3 = r1.next()
            r5 = r3
            com.streamflixreborn.streamflix.providers.FrembedProvider$FrembedShortCutItem r5 = (com.streamflixreborn.streamflix.providers.FrembedProvider.FrembedShortCutItem) r5
            com.streamflixreborn.streamflix.providers.FrembedProvider r4 = com.streamflixreborn.streamflix.providers.FrembedProvider.INSTANCE
            r8 = 3
            r9 = 0
            r6 = 0
            r7 = 0
            com.streamflixreborn.streamflix.models.Show r3 = toShow$default(r4, r5, r6, r7, r8, r9)
            java.lang.String r4 = "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Movie"
            defpackage.xv1.d(r3, r4)
            com.streamflixreborn.streamflix.models.Movie r3 = (com.streamflixreborn.streamflix.models.Movie) r3
            r2.add(r3)
            goto L7f
        La1:
            return r2
        La2:
            java.lang.String r1 = "service"
            defpackage.xv1.q(r1)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrembedProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[LOOP:0: B:32:0x00b2->B:34:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C02181 c02181;
        String str2;
        String str3;
        ArrayList arrayList;
        Iterator<T> it;
        if (qj0Var instanceof C02181) {
            c02181 = (C02181) qj0Var;
            int i2 = c02181.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02181.label = i2 - Integer.MIN_VALUE;
            } else {
                c02181 = new C02181(qj0Var);
            }
        } else {
            c02181 = new C02181(qj0Var);
        }
        C02181 c02182 = c02181;
        Object apiSearchActor$default = c02182.result;
        Object obj = tk0.R;
        int i3 = c02182.label;
        if (i3 == 0) {
            o56.d(apiSearchActor$default);
            if (i > 1) {
                return new People(str, getName(), null, null, null, null, null, null, 252, null);
            }
            c02182.L$0 = str;
            c02182.label = 1;
            if (initializeService(c02182) != obj) {
                str2 = str;
            }
            return obj;
        }
        if (i3 == 1) {
            str2 = (String) c02182.L$0;
            o56.d(apiSearchActor$default);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) c02182.L$0;
            o56.d(apiSearchActor$default);
            str3 = str4;
        }
        FrembedSearchActorsResponse frembedSearchActorsResponse = (FrembedSearchActorsResponse) apiSearchActor$default;
        FrembedActorItem actor = frembedSearchActorsResponse.getActor();
        String name2 = actor.getName();
        String birthday = actor.getBirthday();
        String deathday = actor.getDeathday();
        String profile_path = actor.getProfile_path();
        String biography = actor.getBiography();
        List<FrembedShortCutItem> movies = frembedSearchActorsResponse.getMovies();
        arrayList = new ArrayList(kc0.B(movies, 10));
        it = movies.iterator();
        while (it.hasNext()) {
            arrayList.add(toShow$default(INSTANCE, (FrembedShortCutItem) it.next(), false, false, 3, null));
        }
        return new People(str3, name2, profile_path, biography, null, birthday, deathday, arrayList, 16, null);
        Service service2 = service;
        if (service2 == null) {
            xv1.q("service");
            throw null;
        }
        c02182.L$0 = str2;
        c02182.label = 2;
        String str5 = str2;
        apiSearchActor$default = Service.DefaultImpls.getApiSearchActor$default(service2, str5, null, c02182, 2, null);
        if (apiSearchActor$default != obj) {
            str3 = str5;
            FrembedSearchActorsResponse frembedSearchActorsResponse2 = (FrembedSearchActorsResponse) apiSearchActor$default;
            FrembedActorItem actor2 = frembedSearchActorsResponse2.getActor();
            String name3 = actor2.getName();
            String birthday2 = actor2.getBirthday();
            String deathday2 = actor2.getDeathday();
            String profile_path2 = actor2.getProfile_path();
            String biography2 = actor2.getBiography();
            List<FrembedShortCutItem> movies2 = frembedSearchActorsResponse2.getMovies();
            arrayList = new ArrayList(kc0.B(movies2, 10));
            it = movies2.iterator();
            while (it.hasNext()) {
                arrayList.add(toShow$default(INSTANCE, (FrembedShortCutItem) it.next(), false, false, 3, null));
            }
            return new People(str3, name3, profile_path2, biography2, null, birthday2, deathday2, arrayList, 16, null);
        }
        return obj;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderPortalUrl
    public String getPortalUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_PORTAL_URL);
        return providerCache.length() == 0 ? portalUrl : providerCache;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        return new FrembedExtractor(getBaseUrl()).servers(type, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0225  */
    /* JADX WARN: Code duplicated, block: B:103:0x022d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248 A[LOOP:1: B:104:0x0242->B:106:0x0248, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x0270  */
    /* JADX WARN: Code duplicated, block: B:111:0x0278  */
    /* JADX WARN: Code duplicated, block: B:114:0x028b  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131 A[Catch: Exception -> 0x0162, TRY_LEAVE, TryCatch #5 {Exception -> 0x0162, blocks: (B:56:0x012d, B:58:0x0131, B:68:0x0167, B:69:0x016a), top: B:134:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167 A[Catch: Exception -> 0x0162, TRY_ENTER, TryCatch #5 {Exception -> 0x0162, blocks: (B:56:0x012d, B:58:0x0131, B:68:0x0167, B:69:0x016a), top: B:134:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01da  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x0207 A[LOOP:0: B:96:0x0201->B:98:0x0207, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [j21] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.streamflixreborn.streamflix.providers.FrembedProvider] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v15 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02191 c02191;
        String str2;
        FrembedProvider frembedProvider;
        yh3 yh3Var;
        C02191 c02192;
        FrembedProvider frembedProvider2;
        String str3;
        yh3 yh3Var2;
        Service service2;
        yh3 yh3Var3;
        FrembedProvider frembedProvider3;
        yh3 yh3Var4;
        ?? listShow$default;
        Service service3;
        String str4;
        yh3 yh3Var5;
        FrembedShowItem frembedShowItem;
        yh3 yh3Var6;
        FrembedShowItem frembedShowItem2;
        yh3 yh3Var7;
        yh3 yh3Var8;
        yh3 yh3Var9;
        Service service4;
        Object apiListEp$default;
        String str5;
        ?? r2;
        yh3 yh3Var10;
        ?? listSeason;
        String title_fr;
        String overview_fr;
        String strZ;
        String poster;
        String w500;
        List<String> backdrops;
        String original;
        String genres2;
        ?? r29;
        String director;
        ?? r30;
        List<FrembedCastItem> cast;
        String profile_path;
        String original2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str6;
        List<String> backdrops2;
        ?? r9;
        if (qj0Var instanceof C02191) {
            c02191 = (C02191) qj0Var;
            int i = c02191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02191.label = i - Integer.MIN_VALUE;
            } else {
                c02191 = new C02191(qj0Var);
            }
        } else {
            c02191 = new C02191(qj0Var);
        }
        C02191 c02193 = c02191;
        Object tvShow = c02193.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02193.label;
        ?? arrayList3 = j21.R;
        try {
            try {
                if (i2 == 0) {
                    o56.d(tvShow);
                    c02193.L$0 = this;
                    c02193.L$1 = str;
                    c02193.label = 1;
                    if (initializeService(c02193) != tk0Var) {
                        str2 = str;
                        frembedProvider = this;
                    }
                    return tk0Var;
                }
                if (i2 == 1) {
                    String str7 = (String) c02193.L$1;
                    FrembedProvider frembedProvider4 = (FrembedProvider) c02193.L$0;
                    o56.d(tvShow);
                    frembedProvider = frembedProvider4;
                    str2 = str7;
                } else {
                    if (i2 == 2) {
                        FrembedProvider frembedProvider5 = (FrembedProvider) c02193.L$5;
                        yh3Var3 = (yh3) c02193.L$4;
                        yh3Var2 = (yh3) c02193.L$3;
                        yh3 yh3Var11 = (yh3) c02193.L$2;
                        str3 = (String) c02193.L$1;
                        frembedProvider2 = (FrembedProvider) c02193.L$0;
                        try {
                            o56.d(tvShow);
                            frembedProvider3 = frembedProvider5;
                            yh3Var4 = yh3Var11;
                            c02192 = c02193;
                            try {
                                listShow$default = toListShow$default(frembedProvider3, (List) tvShow, false, true, 1, null);
                            } catch (Exception unused) {
                                yh3Var = yh3Var4;
                                yh3Var3 = yh3Var2;
                                listShow$default = arrayList3;
                                yh3Var4 = yh3Var;
                            }
                        } catch (Exception unused2) {
                            yh3Var = yh3Var11;
                            c02192 = c02193;
                        }
                        yh3Var3.R = listShow$default;
                        service3 = service;
                        if (service3 == null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02192.L$0 = frembedProvider2;
                        c02192.L$1 = str3;
                        c02192.L$2 = yh3Var4;
                        c02192.L$3 = null;
                        c02192.L$4 = null;
                        c02192.L$5 = null;
                        c02192.label = 3;
                        tvShow = service3.getTvShow(str3, c02192);
                        if (tvShow != tk0Var) {
                            str4 = str3;
                            yh3Var5 = yh3Var4;
                            frembedShowItem = (FrembedShowItem) tvShow;
                            yh3Var6 = new yh3();
                            service4 = service;
                            if (service4 != null) {
                                xv1.q("service");
                                throw null;
                            }
                            c02192.L$0 = str4;
                            c02192.L$1 = yh3Var5;
                            c02192.L$2 = frembedShowItem;
                            c02192.L$3 = yh3Var6;
                            c02192.L$4 = yh3Var6;
                            c02192.L$5 = yh3Var6;
                            c02192.L$6 = frembedProvider2;
                            c02192.label = 4;
                            apiListEp$default = Service.DefaultImpls.getApiListEp$default(service4, str4, null, c02192, 2, null);
                            if (apiListEp$default != tk0Var) {
                                frembedShowItem2 = frembedShowItem;
                                tvShow = apiListEp$default;
                                str5 = str4;
                                r2 = frembedProvider2;
                                yh3Var7 = yh3Var5;
                                yh3Var10 = yh3Var6;
                                yh3Var8 = yh3Var10;
                                yh3Var9 = yh3Var8;
                                List list = (List) tvShow;
                                backdrops2 = frembedShowItem2.getBackdrops();
                                r9 = backdrops2;
                                if (backdrops2 == null) {
                                    r9 = arrayList3;
                                }
                                listSeason = r2.toListSeason(list, str5, r9);
                                yh3Var10.R = listSeason;
                                String strValueOf = String.valueOf(frembedShowItem2.getTmdb());
                                title_fr = frembedShowItem2.getTitle_fr();
                                if (title_fr == null) {
                                    title_fr = "TvShow";
                                }
                                String str8 = title_fr;
                                overview_fr = frembedShowItem2.getOverview_fr();
                                if (overview_fr == null) {
                                    overview_fr = frembedShowItem2.getOverview();
                                }
                                String str9 = overview_fr;
                                String year = frembedShowItem2.getYear();
                                if (frembedShowItem2.getTrailer() != null) {
                                    strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem2.getTrailer());
                                } else {
                                    strZ = null;
                                }
                                Double rating = frembedShowItem2.getRating();
                                poster = frembedShowItem2.getPoster();
                                if (poster != null) {
                                    w500 = TMDb3.INSTANCE.getW500(poster);
                                } else {
                                    w500 = null;
                                }
                                backdrops = frembedShowItem2.getBackdrops();
                                if (backdrops != null) {
                                    y1 y1Var = of3.R;
                                    str6 = (String) ic0.l0(backdrops);
                                    if (str6 != null) {
                                        original = TMDb3.INSTANCE.getOriginal(str6);
                                    } else {
                                        original = null;
                                    }
                                } else {
                                    original = null;
                                }
                                String imdb = frembedShowItem2.getImdb();
                                genres2 = frembedShowItem2.getGenres();
                                if (genres2 != null) {
                                    List<String> listA0 = c24.a0(genres2, new String[]{", "}, 0, 6);
                                    arrayList2 = new ArrayList(kc0.B(listA0, 10));
                                    for (String str10 : listA0) {
                                        arrayList2.add(new Genre(str10, str10, null, 4, null));
                                    }
                                    r29 = arrayList2;
                                } else {
                                    r29 = arrayList3;
                                }
                                director = frembedShowItem2.getDirector();
                                if (director != null) {
                                    List<String> listA1 = c24.a0(director, new String[]{", "}, 0, 6);
                                    arrayList = new ArrayList(kc0.B(listA1, 10));
                                    for (String str11 : listA1) {
                                        arrayList.add(new People(str11, str11, null, null, null, null, null, null, 252, null));
                                    }
                                    r30 = arrayList;
                                } else {
                                    r30 = arrayList3;
                                }
                                cast = frembedShowItem2.getCast();
                                if (cast != null) {
                                    arrayList3 = new ArrayList(kc0.B(cast, 10));
                                    for (FrembedCastItem frembedCastItem : cast) {
                                        String strValueOf2 = String.valueOf(frembedCastItem.getId());
                                        String name2 = frembedCastItem.getName();
                                        profile_path = frembedCastItem.getProfile_path();
                                        if (profile_path != null) {
                                            original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                                        } else {
                                            original2 = null;
                                        }
                                        arrayList3.add(new People(strValueOf2, name2, original2, null, null, null, null, null, 248, null));
                                    }
                                }
                                return new TvShow(strValueOf, str8, str9, year, null, strZ, null, rating, w500, original, imdb, null, (List) yh3Var9.R, r29, r30, arrayList3, (List) yh3Var7.R, false, 133200, null);
                            }
                        }
                        return tk0Var;
                    }
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        FrembedProvider frembedProvider6 = (FrembedProvider) c02193.L$6;
                        yh3Var10 = (yh3) c02193.L$5;
                        yh3Var8 = (yh3) c02193.L$4;
                        yh3Var9 = (yh3) c02193.L$3;
                        frembedShowItem2 = (FrembedShowItem) c02193.L$2;
                        yh3Var7 = (yh3) c02193.L$1;
                        str5 = (String) c02193.L$0;
                        try {
                            o56.d(tvShow);
                            r2 = frembedProvider6;
                            List list2 = (List) tvShow;
                            backdrops2 = frembedShowItem2.getBackdrops();
                            r9 = backdrops2;
                            if (backdrops2 == null) {
                                r9 = arrayList3;
                            }
                            listSeason = r2.toListSeason(list2, str5, r9);
                        } catch (Exception unused3) {
                            yh3Var10 = yh3Var8;
                            listSeason = arrayList3;
                        }
                        yh3Var10.R = listSeason;
                        String strValueOf3 = String.valueOf(frembedShowItem2.getTmdb());
                        title_fr = frembedShowItem2.getTitle_fr();
                        if (title_fr == null && (title_fr = frembedShowItem2.getTitle()) == null) {
                            title_fr = "TvShow";
                        }
                        String str12 = title_fr;
                        overview_fr = frembedShowItem2.getOverview_fr();
                        if (overview_fr == null) {
                            overview_fr = frembedShowItem2.getOverview();
                        }
                        String str13 = overview_fr;
                        String year2 = frembedShowItem2.getYear();
                        if (frembedShowItem2.getTrailer() != null) {
                            strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem2.getTrailer());
                        } else {
                            strZ = null;
                        }
                        Double rating2 = frembedShowItem2.getRating();
                        poster = frembedShowItem2.getPoster();
                        if (poster != null) {
                            w500 = TMDb3.INSTANCE.getW500(poster);
                        } else {
                            w500 = null;
                        }
                        backdrops = frembedShowItem2.getBackdrops();
                        if (backdrops != null) {
                            y1 y1Var2 = of3.R;
                            str6 = (String) ic0.l0(backdrops);
                            if (str6 != null) {
                                original = TMDb3.INSTANCE.getOriginal(str6);
                            } else {
                                original = null;
                            }
                        } else {
                            original = null;
                        }
                        String imdb2 = frembedShowItem2.getImdb();
                        genres2 = frembedShowItem2.getGenres();
                        if (genres2 != null) {
                            List<String> listA2 = c24.a0(genres2, new String[]{", "}, 0, 6);
                            arrayList2 = new ArrayList(kc0.B(listA2, 10));
                            while (r1.hasNext()) {
                                arrayList2.add(new Genre(str10, str10, null, 4, null));
                            }
                            r29 = arrayList2;
                        } else {
                            r29 = arrayList3;
                        }
                        director = frembedShowItem2.getDirector();
                        if (director != null) {
                            List<String> listA3 = c24.a0(director, new String[]{", "}, 0, 6);
                            arrayList = new ArrayList(kc0.B(listA3, 10));
                            while (r1.hasNext()) {
                                arrayList.add(new People(str11, str11, null, null, null, null, null, null, 252, null));
                            }
                            r30 = arrayList;
                        } else {
                            r30 = arrayList3;
                        }
                        cast = frembedShowItem2.getCast();
                        if (cast != null) {
                            arrayList3 = new ArrayList(kc0.B(cast, 10));
                            while (r1.hasNext()) {
                                String strValueOf4 = String.valueOf(frembedCastItem.getId());
                                String name3 = frembedCastItem.getName();
                                profile_path = frembedCastItem.getProfile_path();
                                if (profile_path != null) {
                                    original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                                } else {
                                    original2 = null;
                                }
                                arrayList3.add(new People(strValueOf4, name3, original2, null, null, null, null, null, 248, null));
                            }
                        }
                        return new TvShow(strValueOf3, str12, str13, year2, null, strZ, null, rating2, w500, original, imdb2, null, (List) yh3Var9.R, r29, r30, arrayList3, (List) yh3Var7.R, false, 133200, null);
                    }
                    yh3Var4 = (yh3) c02193.L$2;
                    str4 = (String) c02193.L$1;
                    FrembedProvider frembedProvider7 = (FrembedProvider) c02193.L$0;
                    o56.d(tvShow);
                    frembedProvider2 = frembedProvider7;
                    c02192 = c02193;
                    yh3Var5 = yh3Var4;
                    frembedShowItem = (FrembedShowItem) tvShow;
                    yh3Var6 = new yh3();
                    try {
                        service4 = service;
                        if (service4 != null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02192.L$0 = str4;
                        c02192.L$1 = yh3Var5;
                        c02192.L$2 = frembedShowItem;
                        c02192.L$3 = yh3Var6;
                        c02192.L$4 = yh3Var6;
                        c02192.L$5 = yh3Var6;
                        c02192.L$6 = frembedProvider2;
                        c02192.label = 4;
                        apiListEp$default = Service.DefaultImpls.getApiListEp$default(service4, str4, null, c02192, 2, null);
                        if (apiListEp$default != tk0Var) {
                            frembedShowItem2 = frembedShowItem;
                            tvShow = apiListEp$default;
                            str5 = str4;
                            r2 = frembedProvider2;
                            yh3Var7 = yh3Var5;
                            yh3Var10 = yh3Var6;
                            yh3Var8 = yh3Var10;
                            yh3Var9 = yh3Var8;
                            List list3 = (List) tvShow;
                            backdrops2 = frembedShowItem2.getBackdrops();
                            r9 = backdrops2;
                            if (backdrops2 == null) {
                                r9 = arrayList3;
                            }
                            listSeason = r2.toListSeason(list3, str5, r9);
                            yh3Var10.R = listSeason;
                            String strValueOf5 = String.valueOf(frembedShowItem2.getTmdb());
                            title_fr = frembedShowItem2.getTitle_fr();
                            if (title_fr == null) {
                                title_fr = "TvShow";
                            }
                            String str14 = title_fr;
                            overview_fr = frembedShowItem2.getOverview_fr();
                            if (overview_fr == null) {
                                overview_fr = frembedShowItem2.getOverview();
                            }
                            String str15 = overview_fr;
                            String year3 = frembedShowItem2.getYear();
                            if (frembedShowItem2.getTrailer() != null) {
                                strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem2.getTrailer());
                            } else {
                                strZ = null;
                            }
                            Double rating3 = frembedShowItem2.getRating();
                            poster = frembedShowItem2.getPoster();
                            if (poster != null) {
                                w500 = TMDb3.INSTANCE.getW500(poster);
                            } else {
                                w500 = null;
                            }
                            backdrops = frembedShowItem2.getBackdrops();
                            if (backdrops != null) {
                                y1 y1Var3 = of3.R;
                                str6 = (String) ic0.l0(backdrops);
                                if (str6 != null) {
                                    original = TMDb3.INSTANCE.getOriginal(str6);
                                } else {
                                    original = null;
                                }
                            } else {
                                original = null;
                            }
                            String imdb3 = frembedShowItem2.getImdb();
                            genres2 = frembedShowItem2.getGenres();
                            if (genres2 != null) {
                                List<String> listA4 = c24.a0(genres2, new String[]{", "}, 0, 6);
                                arrayList2 = new ArrayList(kc0.B(listA4, 10));
                                while (r1.hasNext()) {
                                    arrayList2.add(new Genre(str10, str10, null, 4, null));
                                }
                                r29 = arrayList2;
                            } else {
                                r29 = arrayList3;
                            }
                            director = frembedShowItem2.getDirector();
                            if (director != null) {
                                List<String> listA5 = c24.a0(director, new String[]{", "}, 0, 6);
                                arrayList = new ArrayList(kc0.B(listA5, 10));
                                while (r1.hasNext()) {
                                    arrayList.add(new People(str11, str11, null, null, null, null, null, null, 252, null));
                                }
                                r30 = arrayList;
                            } else {
                                r30 = arrayList3;
                            }
                            cast = frembedShowItem2.getCast();
                            if (cast != null) {
                                arrayList3 = new ArrayList(kc0.B(cast, 10));
                                while (r1.hasNext()) {
                                    String strValueOf6 = String.valueOf(frembedCastItem.getId());
                                    String name4 = frembedCastItem.getName();
                                    profile_path = frembedCastItem.getProfile_path();
                                    if (profile_path != null) {
                                        original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                                    } else {
                                        original2 = null;
                                    }
                                    arrayList3.add(new People(strValueOf6, name4, original2, null, null, null, null, null, 248, null));
                                }
                            }
                            return new TvShow(strValueOf5, str14, str15, year3, null, strZ, null, rating3, w500, original, imdb3, null, (List) yh3Var9.R, r29, r30, arrayList3, (List) yh3Var7.R, false, 133200, null);
                        }
                        return tk0Var;
                    } catch (Exception unused4) {
                        frembedShowItem2 = frembedShowItem;
                        yh3Var7 = yh3Var5;
                        yh3Var8 = yh3Var6;
                        yh3Var9 = yh3Var8;
                        yh3Var10 = yh3Var8;
                        listSeason = arrayList3;
                    }
                }
                if (service2 == null) {
                    xv1.q("service");
                    throw null;
                }
                c02193.L$0 = frembedProvider;
                c02193.L$1 = str2;
                c02193.L$2 = yh3Var;
                c02193.L$3 = yh3Var;
                c02193.L$4 = yh3Var;
                c02193.L$5 = frembedProvider;
                c02193.label = 2;
                c02192 = c02193;
                Object apiSimilar$default = Service.DefaultImpls.getApiSimilar$default(service2, "tv-show", str2, null, c02192, 4, null);
                if (apiSimilar$default != tk0Var) {
                    frembedProvider2 = frembedProvider;
                    str3 = str2;
                    yh3Var3 = yh3Var;
                    yh3Var2 = yh3Var3;
                    frembedProvider3 = frembedProvider2;
                    tvShow = apiSimilar$default;
                    yh3Var4 = yh3Var2;
                    listShow$default = toListShow$default(frembedProvider3, (List) tvShow, false, true, 1, null);
                    yh3Var3.R = listShow$default;
                    service3 = service;
                    if (service3 == null) {
                        xv1.q("service");
                        throw null;
                    }
                    c02192.L$0 = frembedProvider2;
                    c02192.L$1 = str3;
                    c02192.L$2 = yh3Var4;
                    c02192.L$3 = null;
                    c02192.L$4 = null;
                    c02192.L$5 = null;
                    c02192.label = 3;
                    tvShow = service3.getTvShow(str3, c02192);
                    if (tvShow != tk0Var) {
                        str4 = str3;
                        yh3Var5 = yh3Var4;
                        frembedShowItem = (FrembedShowItem) tvShow;
                        yh3Var6 = new yh3();
                        service4 = service;
                        if (service4 != null) {
                            xv1.q("service");
                            throw null;
                        }
                        c02192.L$0 = str4;
                        c02192.L$1 = yh3Var5;
                        c02192.L$2 = frembedShowItem;
                        c02192.L$3 = yh3Var6;
                        c02192.L$4 = yh3Var6;
                        c02192.L$5 = yh3Var6;
                        c02192.L$6 = frembedProvider2;
                        c02192.label = 4;
                        apiListEp$default = Service.DefaultImpls.getApiListEp$default(service4, str4, null, c02192, 2, null);
                        if (apiListEp$default != tk0Var) {
                            frembedShowItem2 = frembedShowItem;
                            tvShow = apiListEp$default;
                            str5 = str4;
                            r2 = frembedProvider2;
                            yh3Var7 = yh3Var5;
                            yh3Var10 = yh3Var6;
                            yh3Var8 = yh3Var10;
                            yh3Var9 = yh3Var8;
                            List list4 = (List) tvShow;
                            backdrops2 = frembedShowItem2.getBackdrops();
                            r9 = backdrops2;
                            if (backdrops2 == null) {
                                r9 = arrayList3;
                            }
                            listSeason = r2.toListSeason(list4, str5, r9);
                            yh3Var10.R = listSeason;
                            String strValueOf7 = String.valueOf(frembedShowItem2.getTmdb());
                            title_fr = frembedShowItem2.getTitle_fr();
                            if (title_fr == null) {
                                title_fr = "TvShow";
                            }
                            String str16 = title_fr;
                            overview_fr = frembedShowItem2.getOverview_fr();
                            if (overview_fr == null) {
                                overview_fr = frembedShowItem2.getOverview();
                            }
                            String str17 = overview_fr;
                            String year4 = frembedShowItem2.getYear();
                            if (frembedShowItem2.getTrailer() != null) {
                                strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem2.getTrailer());
                            } else {
                                strZ = null;
                            }
                            Double rating4 = frembedShowItem2.getRating();
                            poster = frembedShowItem2.getPoster();
                            if (poster != null) {
                                w500 = TMDb3.INSTANCE.getW500(poster);
                            } else {
                                w500 = null;
                            }
                            backdrops = frembedShowItem2.getBackdrops();
                            if (backdrops != null) {
                                y1 y1Var4 = of3.R;
                                str6 = (String) ic0.l0(backdrops);
                                if (str6 != null) {
                                    original = TMDb3.INSTANCE.getOriginal(str6);
                                } else {
                                    original = null;
                                }
                            } else {
                                original = null;
                            }
                            String imdb4 = frembedShowItem2.getImdb();
                            genres2 = frembedShowItem2.getGenres();
                            if (genres2 != null) {
                                List<String> listA6 = c24.a0(genres2, new String[]{", "}, 0, 6);
                                arrayList2 = new ArrayList(kc0.B(listA6, 10));
                                while (r1.hasNext()) {
                                    arrayList2.add(new Genre(str10, str10, null, 4, null));
                                }
                                r29 = arrayList2;
                            } else {
                                r29 = arrayList3;
                            }
                            director = frembedShowItem2.getDirector();
                            if (director != null) {
                                List<String> listA7 = c24.a0(director, new String[]{", "}, 0, 6);
                                arrayList = new ArrayList(kc0.B(listA7, 10));
                                while (r1.hasNext()) {
                                    arrayList.add(new People(str11, str11, null, null, null, null, null, null, 252, null));
                                }
                                r30 = arrayList;
                            } else {
                                r30 = arrayList3;
                            }
                            cast = frembedShowItem2.getCast();
                            if (cast != null) {
                                arrayList3 = new ArrayList(kc0.B(cast, 10));
                                while (r1.hasNext()) {
                                    String strValueOf8 = String.valueOf(frembedCastItem.getId());
                                    String name5 = frembedCastItem.getName();
                                    profile_path = frembedCastItem.getProfile_path();
                                    if (profile_path != null) {
                                        original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                                    } else {
                                        original2 = null;
                                    }
                                    arrayList3.add(new People(strValueOf8, name5, original2, null, null, null, null, null, 248, null));
                                }
                            }
                            return new TvShow(strValueOf7, str16, str17, year4, null, strZ, null, rating4, w500, original, imdb4, null, (List) yh3Var9.R, r29, r30, arrayList3, (List) yh3Var7.R, false, 133200, null);
                        }
                    }
                }
                return tk0Var;
            } catch (Exception unused5) {
                frembedProvider2 = frembedProvider;
                str3 = str2;
                yh3Var2 = yh3Var;
            }
            service2 = service;
        } catch (Exception unused6) {
            c02192 = c02193;
        }
        yh3Var = new yh3();
        frembedProvider2 = frembedProvider;
        str3 = str2;
        yh3Var2 = yh3Var;
        yh3Var3 = yh3Var2;
        listShow$default = arrayList3;
        yh3Var4 = yh3Var;
        yh3Var3.R = listShow$default;
        service3 = service;
        if (service3 == null) {
            xv1.q("service");
            throw null;
        }
        c02192.L$0 = frembedProvider2;
        c02192.L$1 = str3;
        c02192.L$2 = yh3Var4;
        c02192.L$3 = null;
        c02192.L$4 = null;
        c02192.L$5 = null;
        c02192.label = 3;
        tvShow = service3.getTvShow(str3, c02192);
        if (tvShow != tk0Var) {
            str4 = str3;
            yh3Var5 = yh3Var4;
            frembedShowItem = (FrembedShowItem) tvShow;
            yh3Var6 = new yh3();
            service4 = service;
            if (service4 != null) {
                xv1.q("service");
                throw null;
            }
            c02192.L$0 = str4;
            c02192.L$1 = yh3Var5;
            c02192.L$2 = frembedShowItem;
            c02192.L$3 = yh3Var6;
            c02192.L$4 = yh3Var6;
            c02192.L$5 = yh3Var6;
            c02192.L$6 = frembedProvider2;
            c02192.label = 4;
            apiListEp$default = Service.DefaultImpls.getApiListEp$default(service4, str4, null, c02192, 2, null);
            if (apiListEp$default != tk0Var) {
                frembedShowItem2 = frembedShowItem;
                tvShow = apiListEp$default;
                str5 = str4;
                r2 = frembedProvider2;
                yh3Var7 = yh3Var5;
                yh3Var10 = yh3Var6;
                yh3Var8 = yh3Var10;
                yh3Var9 = yh3Var8;
                List list5 = (List) tvShow;
                backdrops2 = frembedShowItem2.getBackdrops();
                r9 = backdrops2;
                if (backdrops2 == null) {
                    r9 = arrayList3;
                }
                listSeason = r2.toListSeason(list5, str5, r9);
                yh3Var10.R = listSeason;
                String strValueOf9 = String.valueOf(frembedShowItem2.getTmdb());
                title_fr = frembedShowItem2.getTitle_fr();
                if (title_fr == null) {
                    title_fr = "TvShow";
                }
                String str18 = title_fr;
                overview_fr = frembedShowItem2.getOverview_fr();
                if (overview_fr == null) {
                    overview_fr = frembedShowItem2.getOverview();
                }
                String str19 = overview_fr;
                String year5 = frembedShowItem2.getYear();
                if (frembedShowItem2.getTrailer() != null) {
                    strZ = t00.z("https://www.youtube.com/watch?v=", frembedShowItem2.getTrailer());
                } else {
                    strZ = null;
                }
                Double rating5 = frembedShowItem2.getRating();
                poster = frembedShowItem2.getPoster();
                if (poster != null) {
                    w500 = TMDb3.INSTANCE.getW500(poster);
                } else {
                    w500 = null;
                }
                backdrops = frembedShowItem2.getBackdrops();
                if (backdrops != null) {
                    y1 y1Var5 = of3.R;
                    str6 = (String) ic0.l0(backdrops);
                    if (str6 != null) {
                        original = TMDb3.INSTANCE.getOriginal(str6);
                    } else {
                        original = null;
                    }
                } else {
                    original = null;
                }
                String imdb5 = frembedShowItem2.getImdb();
                genres2 = frembedShowItem2.getGenres();
                if (genres2 != null) {
                    List<String> listA8 = c24.a0(genres2, new String[]{", "}, 0, 6);
                    arrayList2 = new ArrayList(kc0.B(listA8, 10));
                    while (r1.hasNext()) {
                        arrayList2.add(new Genre(str10, str10, null, 4, null));
                    }
                    r29 = arrayList2;
                } else {
                    r29 = arrayList3;
                }
                director = frembedShowItem2.getDirector();
                if (director != null) {
                    List<String> listA9 = c24.a0(director, new String[]{", "}, 0, 6);
                    arrayList = new ArrayList(kc0.B(listA9, 10));
                    while (r1.hasNext()) {
                        arrayList.add(new People(str11, str11, null, null, null, null, null, null, 252, null));
                    }
                    r30 = arrayList;
                } else {
                    r30 = arrayList3;
                }
                cast = frembedShowItem2.getCast();
                if (cast != null) {
                    arrayList3 = new ArrayList(kc0.B(cast, 10));
                    while (r1.hasNext()) {
                        String strValueOf10 = String.valueOf(frembedCastItem.getId());
                        String name6 = frembedCastItem.getName();
                        profile_path = frembedCastItem.getProfile_path();
                        if (profile_path != null) {
                            original2 = TMDb3.INSTANCE.getOriginal(profile_path);
                        } else {
                            original2 = null;
                        }
                        arrayList3.add(new People(strValueOf10, name6, original2, null, null, null, null, null, 248, null));
                    }
                }
                return new TvShow(strValueOf9, str18, str19, year5, null, strZ, null, rating5, w500, original, imdb5, null, (List) yh3Var9.R, r29, r30, arrayList3, (List) yh3Var7.R, false, 133200, null);
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r2 == r3) goto L26;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r18, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.streamflixreborn.streamflix.providers.FrembedProvider.C02201
            if (r3 == 0) goto L1a
            r3 = r2
            com.streamflixreborn.streamflix.providers.FrembedProvider$getTvShows$1 r3 = (com.streamflixreborn.streamflix.providers.FrembedProvider.C02201) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.label = r4
        L18:
            r14 = r3
            goto L20
        L1a:
            com.streamflixreborn.streamflix.providers.FrembedProvider$getTvShows$1 r3 = new com.streamflixreborn.streamflix.providers.FrembedProvider$getTvShows$1
            r3.<init>(r2)
            goto L18
        L20:
            java.lang.Object r2 = r14.result
            tk0 r3 = defpackage.tk0.R
            int r4 = r14.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L40
            if (r4 == r6) goto L3a
            if (r4 != r5) goto L32
            defpackage.o56.d(r2)
            goto L6a
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3a:
            int r1 = r14.I$0
            defpackage.o56.d(r2)
            goto L50
        L40:
            defpackage.o56.d(r2)
            if (r1 != r6) goto L50
            r14.I$0 = r1
            r14.label = r6
            java.lang.Object r2 = r0.initializeService(r14)
            if (r2 != r3) goto L50
            goto L69
        L50:
            com.streamflixreborn.streamflix.providers.FrembedProvider$Service r4 = com.streamflixreborn.streamflix.providers.FrembedProvider.service
            if (r4 == 0) goto La2
            r14.label = r5
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 510(0x1fe, float:7.15E-43)
            r16 = 0
            r5 = r1
            java.lang.Object r2 = com.streamflixreborn.streamflix.providers.FrembedProvider.Service.DefaultImpls.getTvShows$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            if (r2 != r3) goto L6a
        L69:
            return r3
        L6a:
            com.streamflixreborn.streamflix.providers.FrembedProvider$FrembedTvShowsResponse r2 = (com.streamflixreborn.streamflix.providers.FrembedProvider.FrembedTvShowsResponse) r2
            java.util.List r1 = r2.getSeries()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = defpackage.kc0.B(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L7f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto La1
            java.lang.Object r3 = r1.next()
            r5 = r3
            com.streamflixreborn.streamflix.providers.FrembedProvider$FrembedShortCutItem r5 = (com.streamflixreborn.streamflix.providers.FrembedProvider.FrembedShortCutItem) r5
            com.streamflixreborn.streamflix.providers.FrembedProvider r4 = com.streamflixreborn.streamflix.providers.FrembedProvider.INSTANCE
            r8 = 3
            r9 = 0
            r6 = 0
            r7 = 0
            com.streamflixreborn.streamflix.models.Show r3 = toShow$default(r4, r5, r6, r7, r8, r9)
            java.lang.String r4 = "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.TvShow"
            defpackage.xv1.d(r3, r4)
            com.streamflixreborn.streamflix.models.TvShow r3 = (com.streamflixreborn.streamflix.models.TvShow) r3
            r2.add(r3)
            goto L7f
        La1:
            return r2
        La2:
            java.lang.String r1 = "service"
            defpackage.xv1.q(r1)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrembedProvider.getTvShows(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        if (server.getVideo() == null) {
            return Extractor.Companion.extract$default(Extractor.Companion, server.getSrc(), null, qj0Var, 2, null);
        }
        Video video = server.getVideo();
        xv1.c(video);
        return video;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01da A[Catch: all -> 0x00ee, Exception -> 0x0217, TRY_LEAVE, TryCatch #7 {Exception -> 0x0217, blocks: (B:101:0x01cc, B:103:0x01da), top: B:123:0x01cc }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fd A[Catch: all -> 0x004b, Exception -> 0x004e, TRY_LEAVE, TryCatch #1 {Exception -> 0x004e, blocks: (B:16:0x0046, B:107:0x01f3, B:109:0x01fd), top: B:119:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b A[Catch: all -> 0x00ee, Exception -> 0x0124, TRY_LEAVE, TryCatch #10 {Exception -> 0x0124, blocks: (B:78:0x0141, B:80:0x014b, B:63:0x0109, B:65:0x0113, B:67:0x011b, B:72:0x012a, B:75:0x0131), top: B:126:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0174 A[Catch: all -> 0x00ee, Exception -> 0x0179, TryCatch #5 {Exception -> 0x0179, blocks: (B:94:0x018f, B:96:0x0199, B:98:0x01ad, B:85:0x0168, B:87:0x0174, B:91:0x017f, B:90:0x017b), top: B:121:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x017b A[Catch: all -> 0x00ee, Exception -> 0x0179, TryCatch #5 {Exception -> 0x0179, blocks: (B:94:0x018f, B:96:0x0199, B:98:0x01ad, B:85:0x0168, B:87:0x0174, B:91:0x017f, B:90:0x017b), top: B:121:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0199 A[Catch: all -> 0x00ee, Exception -> 0x0179, TryCatch #5 {Exception -> 0x0179, blocks: (B:94:0x018f, B:96:0x0199, B:98:0x01ad, B:85:0x0168, B:87:0x0174, B:91:0x017f, B:90:0x017b), top: B:121:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ad A[Catch: all -> 0x00ee, Exception -> 0x0179, TRY_LEAVE, TryCatch #5 {Exception -> 0x0179, blocks: (B:94:0x018f, B:96:0x0199, B:98:0x01ad, B:85:0x0168, B:87:0x0174, B:91:0x017f, B:90:0x017b), top: B:121:0x0168 }] */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) throws Throwable {
        C02221 c02221;
        boolean z2;
        go2 go2Var;
        FrembedProvider frembedProvider;
        go2 go2Var2;
        Service serviceBuildAddressFetcher;
        FrembedProvider frembedProvider2;
        FrembedProvider frembedProvider3;
        c11 c11VarB0;
        String string;
        String strH;
        FrembedProvider frembedProvider4;
        String defaultBaseUrl2;
        tl3 tl3Var;
        Exception e;
        FrembedProvider frembedProvider5;
        FrembedProvider frembedProvider6;
        tl3 tl3Var2;
        String str;
        FrembedProvider frembedProvider7;
        tl3 tl3Var3;
        if (qj0Var instanceof C02221) {
            c02221 = (C02221) qj0Var;
            int i = c02221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02221.label = i - Integer.MIN_VALUE;
            } else {
                c02221 = new C02221(qj0Var);
            }
        } else {
            c02221 = new C02221(qj0Var);
        }
        Object portalHome$default = c02221.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02221.label;
        try {
            if (i2 == 0) {
                o56.d(portalHome$default);
                go2 changeUrlMutex2 = getChangeUrlMutex();
                c02221.L$0 = this;
                c02221.L$1 = changeUrlMutex2;
                z2 = z;
                c02221.Z$0 = z2;
                c02221.label = 1;
                jo2 jo2Var = (jo2) changeUrlMutex2;
                if (jo2Var.d(c02221) != tk0Var) {
                    go2Var = jo2Var;
                    frembedProvider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    serviceBuildAddressFetcher = (Service) c02221.L$2;
                    go2 go2Var3 = (go2) c02221.L$1;
                    FrembedProvider frembedProvider8 = (FrembedProvider) c02221.L$0;
                    try {
                        o56.d(portalHome$default);
                        frembedProvider3 = frembedProvider8;
                        go2Var = go2Var3;
                        try {
                            c11VarB0 = ((bx0) portalHome$default).b0("a");
                            if (c11VarB0 != null || (strH = c11VarB0.h("href")) == null) {
                                string = null;
                            } else {
                                string = c24.p0(strH).toString();
                            }
                            if (string != null && string.length() != 0) {
                                c02221.L$0 = frembedProvider3;
                                c02221.L$1 = go2Var;
                                c02221.L$2 = serviceBuildAddressFetcher;
                                c02221.label = 3;
                                portalHome$default = serviceBuildAddressFetcher.loadPageRaw(string, c02221);
                                if (portalHome$default == tk0Var) {
                                    return tk0Var;
                                }
                                tl3Var = (tl3) portalHome$default;
                                if (tl3Var.a.f()) {
                                    String str2 = tl3Var.a.R.a.i;
                                    UserPreferences userPreferences = UserPreferences.INSTANCE;
                                    userPreferences.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_URL, str2);
                                    userPreferences.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_LOGO, str2.concat("/favicon-32x32.png"));
                                }
                            }
                            go2Var2 = go2Var;
                            frembedProvider = frembedProvider3;
                        } catch (Exception e2) {
                            e = e2;
                            frembedProvider2 = frembedProvider3;
                            e.getMessage();
                            frembedProvider4 = INSTANCE;
                            if (frembedProvider4.getBaseUrl().length() > 0) {
                                defaultBaseUrl2 = frembedProvider4.getBaseUrl();
                            } else {
                                defaultBaseUrl2 = frembedProvider4.getDefaultBaseUrl();
                            }
                            c02221.L$0 = frembedProvider2;
                            c02221.L$1 = go2Var;
                            c02221.L$2 = serviceBuildAddressFetcher;
                            c02221.label = 4;
                            portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl2, c02221);
                            if (portalHome$default == tk0Var) {
                            }
                            tl3Var2 = (tl3) portalHome$default;
                            if (tl3Var2.a.f()) {
                                str = tl3Var2.a.R.a.i;
                                frembedProvider7 = INSTANCE;
                                if (!str.equals(frembedProvider7.getBaseUrl())) {
                                    frembedProvider7.getBaseUrl();
                                    UserPreferences userPreferences2 = UserPreferences.INSTANCE;
                                    userPreferences2.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str);
                                    userPreferences2.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, c24.T(str, "/").concat("/favicon-32x32.png"));
                                }
                            }
                            go2Var2 = go2Var;
                            frembedProvider = frembedProvider2;
                            service = Service.Companion.build(INSTANCE.getBaseUrl());
                            serviceInitialized = true;
                            ((jo2) go2Var2).e(null);
                            return frembedProvider.getBaseUrl();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        frembedProvider2 = frembedProvider8;
                        go2Var = go2Var3;
                        e.getMessage();
                        frembedProvider4 = INSTANCE;
                        if (frembedProvider4.getBaseUrl().length() > 0) {
                            defaultBaseUrl2 = frembedProvider4.getBaseUrl();
                        } else {
                            defaultBaseUrl2 = frembedProvider4.getDefaultBaseUrl();
                        }
                        c02221.L$0 = frembedProvider2;
                        c02221.L$1 = go2Var;
                        c02221.L$2 = serviceBuildAddressFetcher;
                        c02221.label = 4;
                        portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl2, c02221);
                        if (portalHome$default == tk0Var) {
                        }
                        tl3Var2 = (tl3) portalHome$default;
                        if (tl3Var2.a.f()) {
                            str = tl3Var2.a.R.a.i;
                            frembedProvider7 = INSTANCE;
                            if (!str.equals(frembedProvider7.getBaseUrl())) {
                                frembedProvider7.getBaseUrl();
                                UserPreferences userPreferences3 = UserPreferences.INSTANCE;
                                userPreferences3.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str);
                                userPreferences3.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, c24.T(str, "/").concat("/favicon-32x32.png"));
                            }
                        }
                        go2Var2 = go2Var;
                        frembedProvider = frembedProvider2;
                        service = Service.Companion.build(INSTANCE.getBaseUrl());
                        serviceInitialized = true;
                        ((jo2) go2Var2).e(null);
                        return frembedProvider.getBaseUrl();
                    } catch (Throwable th) {
                        th = th;
                        go2Var2 = go2Var3;
                    }
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frembedProvider.getBaseUrl();
                }
                if (i2 == 3) {
                    serviceBuildAddressFetcher = (Service) c02221.L$2;
                    go2 go2Var4 = (go2) c02221.L$1;
                    frembedProvider3 = (FrembedProvider) c02221.L$0;
                    try {
                        o56.d(portalHome$default);
                        go2Var = go2Var4;
                        tl3Var = (tl3) portalHome$default;
                        if (tl3Var.a.f()) {
                            String str3 = tl3Var.a.R.a.i;
                            UserPreferences userPreferences4 = UserPreferences.INSTANCE;
                            userPreferences4.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_URL, str3);
                            userPreferences4.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_LOGO, str3.concat("/favicon-32x32.png"));
                        }
                        go2Var2 = go2Var;
                        frembedProvider = frembedProvider3;
                    } catch (Exception e4) {
                        e = e4;
                        go2Var = go2Var4;
                        frembedProvider2 = frembedProvider3;
                        e.getMessage();
                        try {
                            frembedProvider4 = INSTANCE;
                            if (frembedProvider4.getBaseUrl().length() > 0) {
                                defaultBaseUrl2 = frembedProvider4.getBaseUrl();
                            } else {
                                defaultBaseUrl2 = frembedProvider4.getDefaultBaseUrl();
                            }
                            c02221.L$0 = frembedProvider2;
                            c02221.L$1 = go2Var;
                            c02221.L$2 = serviceBuildAddressFetcher;
                            c02221.label = 4;
                            portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl2, c02221);
                            if (portalHome$default == tk0Var) {
                                return tk0Var;
                            }
                            tl3Var2 = (tl3) portalHome$default;
                            if (tl3Var2.a.f()) {
                                str = tl3Var2.a.R.a.i;
                                frembedProvider7 = INSTANCE;
                                if (!str.equals(frembedProvider7.getBaseUrl())) {
                                    frembedProvider7.getBaseUrl();
                                    UserPreferences userPreferences5 = UserPreferences.INSTANCE;
                                    userPreferences5.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str);
                                    userPreferences5.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, c24.T(str, "/").concat("/favicon-32x32.png"));
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            frembedProvider5 = INSTANCE;
                            frembedProvider5.getBaseUrl();
                            e.getMessage();
                            if (xv1.a(frembedProvider5.getBaseUrl(), frembedProvider5.getDefaultBaseUrl())) {
                                go2Var2 = go2Var;
                                frembedProvider = frembedProvider2;
                            } else {
                                frembedProvider5.getDefaultBaseUrl();
                                String defaultBaseUrl3 = frembedProvider5.getDefaultBaseUrl();
                                c02221.L$0 = frembedProvider2;
                                c02221.L$1 = go2Var;
                                c02221.L$2 = null;
                                c02221.label = 5;
                                portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl3, c02221);
                                if (portalHome$default != tk0Var) {
                                    go2Var2 = go2Var;
                                    frembedProvider6 = frembedProvider2;
                                    tl3Var3 = (tl3) portalHome$default;
                                    if (tl3Var3.a.f()) {
                                        String str4 = tl3Var3.a.R.a.i;
                                        UserPreferences userPreferences6 = UserPreferences.INSTANCE;
                                        userPreferences6.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_URL, str4);
                                        userPreferences6.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_LOGO, c24.T(str4, "/").concat("/favicon-32x32.png"));
                                    }
                                    frembedProvider = frembedProvider6;
                                }
                            }
                            service = Service.Companion.build(INSTANCE.getBaseUrl());
                            serviceInitialized = true;
                            ((jo2) go2Var2).e(null);
                            return frembedProvider.getBaseUrl();
                        }
                        go2Var2 = go2Var;
                        frembedProvider = frembedProvider2;
                    } catch (Throwable th2) {
                        th = th2;
                        go2Var2 = go2Var4;
                    }
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frembedProvider.getBaseUrl();
                }
                if (i2 == 4) {
                    serviceBuildAddressFetcher = (Service) c02221.L$2;
                    go2 go2Var5 = (go2) c02221.L$1;
                    frembedProvider2 = (FrembedProvider) c02221.L$0;
                    try {
                        o56.d(portalHome$default);
                        go2Var = go2Var5;
                        tl3Var2 = (tl3) portalHome$default;
                        if (tl3Var2.a.f()) {
                            str = tl3Var2.a.R.a.i;
                            frembedProvider7 = INSTANCE;
                            if (!str.equals(frembedProvider7.getBaseUrl())) {
                                frembedProvider7.getBaseUrl();
                                UserPreferences userPreferences7 = UserPreferences.INSTANCE;
                                userPreferences7.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str);
                                userPreferences7.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, c24.T(str, "/").concat("/favicon-32x32.png"));
                            }
                        }
                    } catch (Exception e6) {
                        e = e6;
                        go2Var = go2Var5;
                        frembedProvider5 = INSTANCE;
                        frembedProvider5.getBaseUrl();
                        e.getMessage();
                        try {
                            if (xv1.a(frembedProvider5.getBaseUrl(), frembedProvider5.getDefaultBaseUrl())) {
                                frembedProvider5.getDefaultBaseUrl();
                                String defaultBaseUrl4 = frembedProvider5.getDefaultBaseUrl();
                                c02221.L$0 = frembedProvider2;
                                c02221.L$1 = go2Var;
                                c02221.L$2 = null;
                                c02221.label = 5;
                                portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl4, c02221);
                                if (portalHome$default != tk0Var) {
                                    go2Var2 = go2Var;
                                    frembedProvider6 = frembedProvider2;
                                    tl3Var3 = (tl3) portalHome$default;
                                    if (tl3Var3.a.f()) {
                                        String str5 = tl3Var3.a.R.a.i;
                                        UserPreferences userPreferences8 = UserPreferences.INSTANCE;
                                        userPreferences8.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_URL, str5);
                                        userPreferences8.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_LOGO, c24.T(str5, "/").concat("/favicon-32x32.png"));
                                    }
                                    frembedProvider = frembedProvider6;
                                }
                                return tk0Var;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            go2Var2 = go2Var;
                            frembedProvider6 = frembedProvider2;
                            Log.e("FrembedProvider", "All redirection fallbacks failed: " + e.getMessage());
                        }
                        service = Service.Companion.build(INSTANCE.getBaseUrl());
                        serviceInitialized = true;
                        ((jo2) go2Var2).e(null);
                        return frembedProvider.getBaseUrl();
                    } catch (Throwable th3) {
                        th = th3;
                        go2Var2 = go2Var5;
                    }
                    go2Var2 = go2Var;
                    frembedProvider = frembedProvider2;
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frembedProvider.getBaseUrl();
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02221.L$1;
                frembedProvider6 = (FrembedProvider) c02221.L$0;
                try {
                    try {
                        o56.d(portalHome$default);
                        tl3Var3 = (tl3) portalHome$default;
                        if (tl3Var3.a.f()) {
                            String str6 = tl3Var3.a.R.a.i;
                            UserPreferences userPreferences9 = UserPreferences.INSTANCE;
                            userPreferences9.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_URL, str6);
                            userPreferences9.setProviderCache(frembedProvider6, UserPreferences.PROVIDER_LOGO, c24.T(str6, "/").concat("/favicon-32x32.png"));
                        }
                    } catch (Exception e8) {
                        e = e8;
                        Log.e("FrembedProvider", "All redirection fallbacks failed: " + e.getMessage());
                    }
                    frembedProvider = frembedProvider6;
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frembedProvider.getBaseUrl();
                } catch (Throwable th4) {
                    th = th4;
                }
                th = th4;
                ((jo2) go2Var2).e(null);
                throw th;
            }
            z2 = c02221.Z$0;
            go2Var = (go2) c02221.L$1;
            frembedProvider = (FrembedProvider) c02221.L$0;
            o56.d(portalHome$default);
            if (!z2) {
                try {
                    if (xv1.a(UserPreferences.INSTANCE.getProviderCache(frembedProvider, UserPreferences.PROVIDER_AUTOUPDATE), "false")) {
                        go2Var2 = go2Var;
                    }
                    service = Service.Companion.build(INSTANCE.getBaseUrl());
                    serviceInitialized = true;
                    ((jo2) go2Var2).e(null);
                    return frembedProvider.getBaseUrl();
                } catch (Throwable th5) {
                    th = th5;
                    go2Var2 = go2Var;
                }
            }
            c02221.L$0 = frembedProvider;
            c02221.L$1 = go2Var;
            c02221.L$2 = serviceBuildAddressFetcher;
            c02221.label = 2;
            portalHome$default = Service.DefaultImpls.getPortalHome$default(serviceBuildAddressFetcher, null, c02221, 1, null);
            if (portalHome$default != tk0Var) {
                frembedProvider3 = frembedProvider;
                c11VarB0 = ((bx0) portalHome$default).b0("a");
                if (c11VarB0 != null) {
                    string = null;
                } else {
                    string = null;
                }
                if (string != null) {
                    c02221.L$0 = frembedProvider3;
                    c02221.L$1 = go2Var;
                    c02221.L$2 = serviceBuildAddressFetcher;
                    c02221.label = 3;
                    portalHome$default = serviceBuildAddressFetcher.loadPageRaw(string, c02221);
                    if (portalHome$default == tk0Var) {
                    }
                    tl3Var = (tl3) portalHome$default;
                    if (tl3Var.a.f()) {
                        String str7 = tl3Var.a.R.a.i;
                        UserPreferences userPreferences10 = UserPreferences.INSTANCE;
                        userPreferences10.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_URL, str7);
                        userPreferences10.setProviderCache(frembedProvider3, UserPreferences.PROVIDER_LOGO, str7.concat("/favicon-32x32.png"));
                    }
                }
                go2Var2 = go2Var;
                frembedProvider = frembedProvider3;
                service = Service.Companion.build(INSTANCE.getBaseUrl());
                serviceInitialized = true;
                ((jo2) go2Var2).e(null);
                return frembedProvider.getBaseUrl();
            }
        } catch (Exception e9) {
            e = e9;
            frembedProvider2 = frembedProvider;
            e.getMessage();
            frembedProvider4 = INSTANCE;
            if (frembedProvider4.getBaseUrl().length() > 0) {
                defaultBaseUrl2 = frembedProvider4.getBaseUrl();
            } else {
                defaultBaseUrl2 = frembedProvider4.getDefaultBaseUrl();
            }
            c02221.L$0 = frembedProvider2;
            c02221.L$1 = go2Var;
            c02221.L$2 = serviceBuildAddressFetcher;
            c02221.label = 4;
            portalHome$default = serviceBuildAddressFetcher.loadPageRaw(defaultBaseUrl2, c02221);
            if (portalHome$default == tk0Var) {
            }
            tl3Var2 = (tl3) portalHome$default;
            if (tl3Var2.a.f()) {
                str = tl3Var2.a.R.a.i;
                frembedProvider7 = INSTANCE;
                if (!str.equals(frembedProvider7.getBaseUrl())) {
                    frembedProvider7.getBaseUrl();
                    UserPreferences userPreferences11 = UserPreferences.INSTANCE;
                    userPreferences11.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_URL, str);
                    userPreferences11.setProviderCache(frembedProvider2, UserPreferences.PROVIDER_LOGO, c24.T(str, "/").concat("/favicon-32x32.png"));
                }
            }
            go2Var2 = go2Var;
            frembedProvider = frembedProvider2;
            service = Service.Companion.build(INSTANCE.getBaseUrl());
            serviceInitialized = true;
            ((jo2) go2Var2).e(null);
            return frembedProvider.getBaseUrl();
        }
        serviceBuildAddressFetcher = Service.Companion.buildAddressFetcher();
        return tk0Var;
    }

    public final void rebuildService() {
        serviceInitialized = false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r11 == r0) goto L33;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r9, int r10, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r11) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrembedProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }

    public final Category toCategorie(List<FrembedShortCutItem> list, String str) {
        xv1.f(list, "<this>");
        xv1.f(str, "name");
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toShow$default(INSTANCE, (FrembedShortCutItem) it.next(), false, false, 3, null));
        }
        return new Category(str, arrayList);
    }

    public final List<Season> toListSeason(List<FrembedSeasonResponse> list, String str, List<String> list2) {
        xv1.f(list, "<this>");
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(list2, "posters");
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            String w500 = null;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            FrembedSeasonResponse frembedSeasonResponse = (FrembedSeasonResponse) obj;
            String w501 = !list2.isEmpty() ? TMDb3.INSTANCE.getW500(list2.get(i % list2.size())) : null;
            String strM = cd2.m(frembedSeasonResponse.getSa(), str, "/");
            int sa = frembedSeasonResponse.getSa();
            String strL = cd2.l(frembedSeasonResponse.getSa(), "Saison ");
            if (w501 != null) {
                w500 = TMDb3.INSTANCE.getW500(w501);
            }
            arrayList.add(new Season(strM, sa, strL, w500, null, null, 48, null));
            i = i2;
        }
        return arrayList;
    }

    public final List<Show> toListShow(List<FrembedSimilarItem> list, boolean z, boolean z2) {
        xv1.f(list, "<this>");
        if (z || !z2) {
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            for (FrembedSimilarItem frembedSimilarItem : list) {
                String strValueOf = String.valueOf(frembedSimilarItem.getTmdb());
                String title = frembedSimilarItem.getTitle();
                String poster_path = frembedSimilarItem.getPoster_path();
                arrayList.add(new Movie(strValueOf, title, null, null, null, null, null, null, poster_path != null ? TMDb3.INSTANCE.getW500(poster_path) : null, null, null, null, null, null, null, null, false, 130812, null));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
        for (FrembedSimilarItem frembedSimilarItem2 : list) {
            String strValueOf2 = String.valueOf(frembedSimilarItem2.getTmdb());
            String title2 = frembedSimilarItem2.getTitle();
            String poster_path2 = frembedSimilarItem2.getPoster_path();
            arrayList2.add(new TvShow(strValueOf2, title2, null, null, null, null, null, null, poster_path2 != null ? TMDb3.INSTANCE.getW500(poster_path2) : null, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return arrayList2;
    }

    public final People toPeople(FrembedCastItem frembedCastItem) {
        xv1.f(frembedCastItem, "<this>");
        return new People(String.valueOf(frembedCastItem.getId()), frembedCastItem.getName(), frembedCastItem.getProfile_path(), null, null, null, null, null, 248, null);
    }

    public final Show toShow(FrembedShortCutItem frembedShortCutItem, boolean z, boolean z2) {
        String poster_path;
        String poster_path2;
        xv1.f(frembedShortCutItem, "<this>");
        if ((frembedShortCutItem.getSa() == null || ((frembedShortCutItem.getMedia_type() != null && xv1.a(frembedShortCutItem.getMedia_type(), "movie")) || z)) && !z2) {
            Object tmdb = frembedShortCutItem.getTmdb();
            if (tmdb == null) {
                tmdb = frembedShortCutItem.getId();
            }
            String strValueOf = String.valueOf(tmdb);
            String title_fr = frembedShortCutItem.getTitle_fr();
            if (title_fr == null && (title_fr = frembedShortCutItem.getTitle()) == null && (title_fr = frembedShortCutItem.getName()) == null) {
                title_fr = "Movie";
            }
            String str = title_fr;
            String poster = frembedShortCutItem.getPoster();
            if (poster == null || (poster_path = TMDb3.INSTANCE.getW500(poster)) == null) {
                poster_path = frembedShortCutItem.getPoster_path();
            }
            String str2 = poster_path;
            String poster2 = frembedShortCutItem.getPoster();
            return new Movie(strValueOf, str, null, null, null, null, null, frembedShortCutItem.getRating(), str2, poster2 != null ? TMDb3.INSTANCE.getOriginal(poster2) : null, null, null, null, null, null, null, false, 130172, null);
        }
        Object tmdb2 = frembedShortCutItem.getTmdb();
        if (tmdb2 == null) {
            tmdb2 = frembedShortCutItem.getId();
        }
        String strValueOf2 = String.valueOf(tmdb2);
        StringBuilder sb = new StringBuilder();
        String title_fr2 = frembedShortCutItem.getTitle_fr();
        if (title_fr2 == null && (title_fr2 = frembedShortCutItem.getTitle()) == null && (title_fr2 = frembedShortCutItem.getName()) == null) {
            title_fr2 = "TvShow";
        }
        sb.append(title_fr2);
        if (frembedShortCutItem.getSa() != null) {
            sb.append(" - S" + frembedShortCutItem.getSa());
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        String poster3 = frembedShortCutItem.getPoster();
        if (poster3 == null || (poster_path2 = TMDb3.INSTANCE.getW500(poster3)) == null) {
            poster_path2 = frembedShortCutItem.getPoster_path();
        }
        String str3 = poster_path2;
        String poster4 = frembedShortCutItem.getPoster();
        return new TvShow(strValueOf2, string, null, null, null, null, null, frembedShortCutItem.getRating(), str3, poster4 != null ? TMDb3.INSTANCE.getOriginal(poster4) : null, null, null, null, null, null, null, null, false, 261244, null);
    }
}
