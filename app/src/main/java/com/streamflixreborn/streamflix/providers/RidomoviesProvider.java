package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.at0;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.dj1;
import defpackage.dk3;
import defpackage.e86;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.ls3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mx2;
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
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u95;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class RidomoviesProvider implements Provider {
    private static String currentSlug;
    public static final RidomoviesProvider INSTANCE = new RidomoviesProvider();
    public static final String URL = "https://ridomovies.su/";
    private static final String baseUrl = URL;
    private static final String name = "Ridomovies";
    private static final String logo = "https://ridomovies.su//uploads/logos/hero_logo-1-1769040020-ab537326.png";
    private static final String language = TranslateLanguage.ENGLISH;
    private static final Service service = Service.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build() {
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                qv1 qv1Var = new qv1() { // from class: com.streamflixreborn.streamflix.providers.RidomoviesProvider$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        ul3 ul3VarB = kg3Var.b(dk3Var);
                        String str = dk3Var.a.i;
                        String str2 = ul3VarB.R.a.i;
                        if (!str.equals(str2)) {
                            RidomoviesProvider ridomoviesProvider = RidomoviesProvider.INSTANCE;
                            String strI0 = c24.i0(str2, "?", str2);
                            RidomoviesProvider.currentSlug = c24.h0(c24.s0(c24.i0(strI0, "#", strI0), '/'), "/");
                        }
                        return ul3VarB;
                    }
                };
                ArrayList arrayList = tt2VarA.c;
                arrayList.add(qv1Var);
                arrayList.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.RidomoviesProvider$Service$Companion$build$$inlined$-addInterceptor$2
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.a("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                        ck3VarB.a("Accept-Language", "en-US,en;q=0.5");
                        ck3VarB.a("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36");
                        ck3VarB.a("Platform", "android");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(RidomoviesProvider.URL);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getLatestMovies$default(Service service, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLatestMovies");
                }
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                return service.getLatestMovies(i, qj0Var);
            }

            public static /* synthetic */ Object getLatestSeries$default(Service service, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLatestSeries");
                }
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                return service.getLatestSeries(i, qj0Var);
            }

            public static /* synthetic */ Object search$default(Service service, String str, int i, String str2, int i2, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i3 & 2) != 0) {
                    i = 1;
                }
                int i4 = i;
                if ((i3 & 4) != 0) {
                    str2 = TranslateLanguage.ENGLISH;
                }
                String str3 = str2;
                if ((i3 & 8) != 0) {
                    i2 = 20;
                }
                return service.search(str, i4, str3, i2, qj0Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class MoviesResponse {
            private final boolean hasMore;
            private final List<ShowItem> movies;
            private final int page;
            private final boolean success;

            public MoviesResponse(boolean z, List<ShowItem> list, int i, boolean z2) {
                xv1.f(list, "movies");
                this.success = z;
                this.movies = list;
                this.page = i;
                this.hasMore = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MoviesResponse copy$default(MoviesResponse moviesResponse, boolean z, List list, int i, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    z = moviesResponse.success;
                }
                if ((i2 & 2) != 0) {
                    list = moviesResponse.movies;
                }
                if ((i2 & 4) != 0) {
                    i = moviesResponse.page;
                }
                if ((i2 & 8) != 0) {
                    z2 = moviesResponse.hasMore;
                }
                return moviesResponse.copy(z, list, i, z2);
            }

            public final boolean component1() {
                return this.success;
            }

            public final List<ShowItem> component2() {
                return this.movies;
            }

            public final int component3() {
                return this.page;
            }

            public final boolean component4() {
                return this.hasMore;
            }

            public final MoviesResponse copy(boolean z, List<ShowItem> list, int i, boolean z2) {
                xv1.f(list, "movies");
                return new MoviesResponse(z, list, i, z2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MoviesResponse)) {
                    return false;
                }
                MoviesResponse moviesResponse = (MoviesResponse) obj;
                return this.success == moviesResponse.success && xv1.a(this.movies, moviesResponse.movies) && this.page == moviesResponse.page && this.hasMore == moviesResponse.hasMore;
            }

            public final boolean getHasMore() {
                return this.hasMore;
            }

            public final List<ShowItem> getMovies() {
                return this.movies;
            }

            public final int getPage() {
                return this.page;
            }

            public final boolean getSuccess() {
                return this.success;
            }

            public int hashCode() {
                return Boolean.hashCode(this.hasMore) + cd2.e(this.page, cd2.i(this.movies, Boolean.hashCode(this.success) * 31, 31), 31);
            }

            public String toString() {
                return "MoviesResponse(success=" + this.success + ", movies=" + this.movies + ", page=" + this.page + ", hasMore=" + this.hasMore + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SearchItem {
            private final Integer id;

            @ls3("poster_path")
            private final String posterPath;
            private final String quality;

            @ls3("release_date")
            private final String releaseDate;
            private final String slug;

            @ls3("slug_en")
            private final String slugEn;
            private final String title;
            private final String type;

            public SearchItem(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                xv1.f(str4, "title");
                this.id = num;
                this.slug = str;
                this.slugEn = str2;
                this.type = str3;
                this.title = str4;
                this.posterPath = str5;
                this.releaseDate = str6;
                this.quality = str7;
            }

            public static /* synthetic */ SearchItem copy$default(SearchItem searchItem, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = searchItem.id;
                }
                if ((i & 2) != 0) {
                    str = searchItem.slug;
                }
                if ((i & 4) != 0) {
                    str2 = searchItem.slugEn;
                }
                if ((i & 8) != 0) {
                    str3 = searchItem.type;
                }
                if ((i & 16) != 0) {
                    str4 = searchItem.title;
                }
                if ((i & 32) != 0) {
                    str5 = searchItem.posterPath;
                }
                if ((i & 64) != 0) {
                    str6 = searchItem.releaseDate;
                }
                if ((i & 128) != 0) {
                    str7 = searchItem.quality;
                }
                String str8 = str6;
                String str9 = str7;
                String str10 = str4;
                String str11 = str5;
                return searchItem.copy(num, str, str2, str3, str10, str11, str8, str9);
            }

            public final Integer component1() {
                return this.id;
            }

            public final String component2() {
                return this.slug;
            }

            public final String component3() {
                return this.slugEn;
            }

            public final String component4() {
                return this.type;
            }

            public final String component5() {
                return this.title;
            }

            public final String component6() {
                return this.posterPath;
            }

            public final String component7() {
                return this.releaseDate;
            }

            public final String component8() {
                return this.quality;
            }

            public final SearchItem copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                xv1.f(str4, "title");
                return new SearchItem(num, str, str2, str3, str4, str5, str6, str7);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchItem)) {
                    return false;
                }
                SearchItem searchItem = (SearchItem) obj;
                return xv1.a(this.id, searchItem.id) && xv1.a(this.slug, searchItem.slug) && xv1.a(this.slugEn, searchItem.slugEn) && xv1.a(this.type, searchItem.type) && xv1.a(this.title, searchItem.title) && xv1.a(this.posterPath, searchItem.posterPath) && xv1.a(this.releaseDate, searchItem.releaseDate) && xv1.a(this.quality, searchItem.quality);
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getPosterPath() {
                return this.posterPath;
            }

            public final String getQuality() {
                return this.quality;
            }

            public final String getReleaseDate() {
                return this.releaseDate;
            }

            public final String getSlug() {
                return this.slug;
            }

            public final String getSlugEn() {
                return this.slugEn;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                Integer num = this.id;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.slug;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.slugEn;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.type;
                int iC = sc0.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.title);
                String str4 = this.posterPath;
                int iHashCode4 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.releaseDate;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.quality;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.id;
                String str = this.slug;
                String str2 = this.slugEn;
                String str3 = this.type;
                String str4 = this.title;
                String str5 = this.posterPath;
                String str6 = this.releaseDate;
                String str7 = this.quality;
                StringBuilder sb = new StringBuilder("SearchItem(id=");
                sb.append(num);
                sb.append(", slug=");
                sb.append(str);
                sb.append(", slugEn=");
                sc0.u(sb, str2, ", type=", str3, ", title=");
                sc0.u(sb, str4, ", posterPath=", str5, ", releaseDate=");
                return u95.g(sb, str6, ", quality=", str7, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SearchResponse {
            private final List<SearchItem> data;
            private final boolean status;

            public SearchResponse(boolean z, List<SearchItem> list) {
                xv1.f(list, "data");
                this.status = z;
                this.data = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SearchResponse copy$default(SearchResponse searchResponse, boolean z, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = searchResponse.status;
                }
                if ((i & 2) != 0) {
                    list = searchResponse.data;
                }
                return searchResponse.copy(z, list);
            }

            public final boolean component1() {
                return this.status;
            }

            public final List<SearchItem> component2() {
                return this.data;
            }

            public final SearchResponse copy(boolean z, List<SearchItem> list) {
                xv1.f(list, "data");
                return new SearchResponse(z, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchResponse)) {
                    return false;
                }
                SearchResponse searchResponse = (SearchResponse) obj;
                return this.status == searchResponse.status && xv1.a(this.data, searchResponse.data);
            }

            public final List<SearchItem> getData() {
                return this.data;
            }

            public final boolean getStatus() {
                return this.status;
            }

            public int hashCode() {
                return this.data.hashCode() + (Boolean.hashCode(this.status) * 31);
            }

            public String toString() {
                return "SearchResponse(status=" + this.status + ", data=" + this.data + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SeriesResponse {
            private final boolean hasMore;
            private final int page;
            private final List<ShowItem> series;
            private final boolean success;

            public SeriesResponse(boolean z, List<ShowItem> list, int i, boolean z2) {
                xv1.f(list, "series");
                this.success = z;
                this.series = list;
                this.page = i;
                this.hasMore = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SeriesResponse copy$default(SeriesResponse seriesResponse, boolean z, List list, int i, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    z = seriesResponse.success;
                }
                if ((i2 & 2) != 0) {
                    list = seriesResponse.series;
                }
                if ((i2 & 4) != 0) {
                    i = seriesResponse.page;
                }
                if ((i2 & 8) != 0) {
                    z2 = seriesResponse.hasMore;
                }
                return seriesResponse.copy(z, list, i, z2);
            }

            public final boolean component1() {
                return this.success;
            }

            public final List<ShowItem> component2() {
                return this.series;
            }

            public final int component3() {
                return this.page;
            }

            public final boolean component4() {
                return this.hasMore;
            }

            public final SeriesResponse copy(boolean z, List<ShowItem> list, int i, boolean z2) {
                xv1.f(list, "series");
                return new SeriesResponse(z, list, i, z2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SeriesResponse)) {
                    return false;
                }
                SeriesResponse seriesResponse = (SeriesResponse) obj;
                return this.success == seriesResponse.success && xv1.a(this.series, seriesResponse.series) && this.page == seriesResponse.page && this.hasMore == seriesResponse.hasMore;
            }

            public final boolean getHasMore() {
                return this.hasMore;
            }

            public final int getPage() {
                return this.page;
            }

            public final List<ShowItem> getSeries() {
                return this.series;
            }

            public final boolean getSuccess() {
                return this.success;
            }

            public int hashCode() {
                return Boolean.hashCode(this.hasMore) + cd2.e(this.page, cd2.i(this.series, Boolean.hashCode(this.success) * 31, 31), 31);
            }

            public String toString() {
                return "SeriesResponse(success=" + this.success + ", series=" + this.series + ", page=" + this.page + ", hasMore=" + this.hasMore + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ShowItem {

            @ls3("poster_path")
            private final String posterPath;
            private final String quality;

            @ls3("release_date")
            private final String releaseDate;
            private final String slug;
            private final String title;

            public ShowItem(String str, String str2, String str3, String str4, String str5) {
                xv1.f(str, "slug");
                xv1.f(str2, "title");
                this.slug = str;
                this.title = str2;
                this.posterPath = str3;
                this.releaseDate = str4;
                this.quality = str5;
            }

            public static /* synthetic */ ShowItem copy$default(ShowItem showItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showItem.slug;
                }
                if ((i & 2) != 0) {
                    str2 = showItem.title;
                }
                if ((i & 4) != 0) {
                    str3 = showItem.posterPath;
                }
                if ((i & 8) != 0) {
                    str4 = showItem.releaseDate;
                }
                if ((i & 16) != 0) {
                    str5 = showItem.quality;
                }
                String str6 = str5;
                String str7 = str3;
                return showItem.copy(str, str2, str7, str4, str6);
            }

            public final String component1() {
                return this.slug;
            }

            public final String component2() {
                return this.title;
            }

            public final String component3() {
                return this.posterPath;
            }

            public final String component4() {
                return this.releaseDate;
            }

            public final String component5() {
                return this.quality;
            }

            public final ShowItem copy(String str, String str2, String str3, String str4, String str5) {
                xv1.f(str, "slug");
                xv1.f(str2, "title");
                return new ShowItem(str, str2, str3, str4, str5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShowItem)) {
                    return false;
                }
                ShowItem showItem = (ShowItem) obj;
                return xv1.a(this.slug, showItem.slug) && xv1.a(this.title, showItem.title) && xv1.a(this.posterPath, showItem.posterPath) && xv1.a(this.releaseDate, showItem.releaseDate) && xv1.a(this.quality, showItem.quality);
            }

            public final String getPosterPath() {
                return this.posterPath;
            }

            public final String getQuality() {
                return this.quality;
            }

            public final String getReleaseDate() {
                return this.releaseDate;
            }

            public final String getSlug() {
                return this.slug;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iC = sc0.c(this.slug.hashCode() * 31, 31, this.title);
                String str = this.posterPath;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.releaseDate;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.quality;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                String str = this.slug;
                String str2 = this.title;
                String str3 = this.posterPath;
                String str4 = this.releaseDate;
                String str5 = this.quality;
                StringBuilder sbT = t00.t("ShowItem(slug=", str, ", title=", str2, ", posterPath=");
                sc0.u(sbT, str3, ", releaseDate=", str4, ", quality=");
                return sc0.i(sbT, str5, ")");
            }
        }

        @mg1("tv/{slug}/season-{season}/episode-{episode}")
        Object getEpisodePage(@tx2("slug") String str, @tx2("season") int i, @tx2("episode") int i2, qj0<? super bx0> qj0Var);

        @tk1({"X-Requested-With: XMLHttpRequest"})
        @mg1("genre/{genre}/movie")
        Object getGenreMovies(@tx2("genre") String str, qj0<? super MoviesResponse> qj0Var);

        @tk1({"X-Requested-With: XMLHttpRequest"})
        @mg1("genre/{genre}/movie/page-{page}")
        Object getGenreMoviesPage(@tx2("genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super MoviesResponse> qj0Var);

        @tk1({"X-Requested-With: XMLHttpRequest"})
        @mg1("genre/{genre}/tv")
        Object getGenreSeries(@tx2("genre") String str, qj0<? super MoviesResponse> qj0Var);

        @tk1({"X-Requested-With: XMLHttpRequest"})
        @mg1("genre/{genre}/tv/page-{page}")
        Object getGenreSeriesPage(@tx2("genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super MoviesResponse> qj0Var);

        @mg1("home-rd1")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("api/movies/latest")
        Object getLatestMovies(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super MoviesResponse> qj0Var);

        @mg1("api/tv/latest")
        Object getLatestSeries(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super SeriesResponse> qj0Var);

        @mg1("movie/{slug}")
        Object getMovie(@tx2("slug") String str, qj0<? super bx0> qj0Var);

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("tv/{slug}")
        Object getTv(@tx2("slug") String str, qj0<? super bx0> qj0Var);

        @mg1("api/search")
        Object search(@me3("q") String str, @me3(TMDb3.Params.Key.PAGE) int i, @me3("lang") String str2, @me3("limit") int i2, qj0<? super SearchResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {303}, m = "getEpisodesBySeason")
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
            return RidomoviesProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {328}, m = "getGenre")
    public static final class C03801 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03801(qj0<? super C03801> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getGenre$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider$getGenre$2", f = "RidomoviesProvider.kt", l = {340, 341}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $id;
        final /* synthetic */ int $page;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, int i, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$id = str;
            this.$page = i;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$id, this.$page, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Genre> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0077  */
        /* JADX WARN: Code duplicated, block: B:26:0x007c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x0092  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0104  */
        /* JADX WARN: Code duplicated, block: B:48:0x013e  */
        /* JADX WARN: Code duplicated, block: B:49:0x0160  */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            Object objT;
            Object objL;
            List<Service.ShowItem> list;
            Service.MoviesResponse moviesResponse;
            List<Service.ShowItem> movies;
            ArrayList arrayList;
            String str;
            String strE;
            String releaseDate;
            String strI0;
            String releaseDate2;
            String strI1;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            List<Service.ShowItem> list2 = j21.R;
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new RidomoviesProvider$getGenre$2$moviesDeferred$1(this.$page, this.$id, null), 3);
                at0VarA = l46.a(sk0Var, null, new RidomoviesProvider$getGenre$2$tvDeferred$1(this.$page, this.$id, null), 3);
                this.L$0 = at0VarA;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                }
                return tk0Var;
            }
            if (i == 1) {
                at0VarA = (at0) this.L$0;
                o56.d(obj);
                objT = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                o56.d(obj);
                objL = obj;
            }
            moviesResponse = (Service.MoviesResponse) objL;
            if (moviesResponse != null) {
                movies = moviesResponse.getMovies();
            } else {
                movies = null;
            }
            if (movies != null) {
                list2 = movies;
            }
            arrayList = new ArrayList();
            for (Service.ShowItem showItem : list) {
                String slug = showItem.getSlug();
                String title = showItem.getTitle();
                releaseDate2 = showItem.getReleaseDate();
                if (releaseDate2 != null) {
                    strI1 = c24.i0(releaseDate2, "-", releaseDate2);
                } else {
                    strI1 = null;
                }
                arrayList.add(new Movie(slug, title, null, strI1, null, null, showItem.getQuality(), null, RidomoviesProvider.INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, false, 130740, null));
            }
            for (Service.ShowItem showItem2 : list2) {
                String slug2 = showItem2.getSlug();
                String title2 = showItem2.getTitle();
                releaseDate = showItem2.getReleaseDate();
                if (releaseDate != null) {
                    strI0 = c24.i0(releaseDate, "-", releaseDate);
                } else {
                    strI0 = null;
                }
                arrayList.add(new TvShow(slug2, title2, null, strI0, null, null, showItem2.getQuality(), null, RidomoviesProvider.INSTANCE.fixUrl(showItem2.getPosterPath()), null, null, null, null, null, null, null, null, false, 261812, null));
            }
            str = this.$id;
            if (str.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                strE = sc0.e(str, 1, "substring(...)", sb);
            } else {
                strE = str;
            }
            return new Genre(str, strE, arrayList);
            Service.MoviesResponse moviesResponse2 = (Service.MoviesResponse) objT;
            List<Service.ShowItem> movies2 = moviesResponse2 != null ? moviesResponse2.getMovies() : null;
            if (movies2 == null) {
                movies2 = list2;
            }
            this.L$0 = movies2;
            this.label = 2;
            objL = at0VarA.L(this);
            if (objL != tk0Var) {
                list = movies2;
                moviesResponse = (Service.MoviesResponse) objL;
                if (moviesResponse != null) {
                    movies = moviesResponse.getMovies();
                } else {
                    movies = null;
                }
                if (movies != null) {
                    list2 = movies;
                }
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    String slug3 = showItem.getSlug();
                    String title3 = showItem.getTitle();
                    releaseDate2 = showItem.getReleaseDate();
                    if (releaseDate2 != null) {
                        strI1 = c24.i0(releaseDate2, "-", releaseDate2);
                    } else {
                        strI1 = null;
                    }
                    arrayList.add(new Movie(slug3, title3, null, strI1, null, null, showItem.getQuality(), null, RidomoviesProvider.INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, false, 130740, null));
                }
                while (r1.hasNext()) {
                    String slug4 = showItem2.getSlug();
                    String title4 = showItem2.getTitle();
                    releaseDate = showItem2.getReleaseDate();
                    if (releaseDate != null) {
                        strI0 = c24.i0(releaseDate, "-", releaseDate);
                    } else {
                        strI0 = null;
                    }
                    arrayList.add(new TvShow(slug4, title4, null, strI0, null, null, showItem2.getQuality(), null, RidomoviesProvider.INSTANCE.fixUrl(showItem2.getPosterPath()), null, null, null, null, null, null, null, null, false, 261812, null));
                }
                str = this.$id;
                if (str.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    String strValueOf2 = String.valueOf(str.charAt(0));
                    xv1.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                    sc0.s(strValueOf2, Locale.ROOT, "toUpperCase(...)", sb2);
                    strE = sc0.e(str, 1, "substring(...)", sb2);
                } else {
                    strE = str;
                }
                return new Genre(str, strE, arrayList);
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {51, 52}, m = "getHome")
    public static final class C03811 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03811(qj0<? super C03811> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {198}, m = "getMovie")
    public static final class C03821 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03821(qj0<? super C03821> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {166}, m = "getMovies")
    public static final class C03831 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03831(qj0<? super C03831> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {386}, m = "getServers")
    public static final class C03841 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03841(qj0<? super C03841> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {243}, m = "getTvShow")
    public static final class C03851 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03851(qj0<? super C03851> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {182}, m = "getTvShows")
    public static final class C03861 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03861(qj0<? super C03861> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.RidomoviesProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider", f = "RidomoviesProvider.kt", l = {126, 139}, m = "search")
    public static final class C03871 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03871(qj0<? super C03871> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RidomoviesProvider.this.search(null, 0, this);
        }
    }

    private RidomoviesProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fixUrl(String str) {
        if (str == null || c24.J(str)) {
            return null;
        }
        return (k24.u(str, "http://", false) || k24.u(str, "https://", false)) ? str : sc0.f(c24.s0(URL, '/'), "/", c24.u0(str, '/'));
    }

    private static final String getServers$extractIframeSrc(String str) {
        c11 c11VarB0;
        if (c24.J(str) || (c11VarB0 = mx2.b(str, "").b0("iframe")) == null) {
            return null;
        }
        return c11VarB0.h("src");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[PHI: r9
  0x00dc: PHI (r9v12 java.lang.Integer) = (r9v8 java.lang.Integer), (r9v11 java.lang.Integer) binds: [B:44:0x00da, B:47:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        Integer numK;
        int iIntValue;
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
        Object episodePage = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        int i3 = 0;
        if (i2 == 0) {
            o56.d(episodePage);
            List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
            String str2 = (String) (listA0.size() > 0 ? listA0.get(0) : str);
            String str3 = (String) ic0.W(1, listA0);
            int iIntValue2 = (str3 == null || (numK = j24.k(str3)) == null) ? 1 : numK.intValue();
            Service service2 = service;
            anonymousClass1.label = 1;
            episodePage = service2.getEpisodePage(str2, iIntValue2, 1, anonymousClass1);
            if (episodePage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(episodePage);
        }
        f11 f11VarA0 = ((bx0) episodePage).a0(".episodes-grid .episode-link");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            String strH = c11Var.h("href");
            c11 c11VarB0 = c11Var.b0(".ep-title-row");
            Episode episode = null;
            String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
            if (strD0 == null) {
                strD0 = "";
            }
            c11 c11VarB1 = c11Var.b0(".ep-name-row");
            String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
            c11 c11VarB2 = c11Var.b0(".ep-date");
            String strD2 = c11VarB2 != null ? c11VarB2.d0() : null;
            Integer numK2 = j24.k(c24.p0(c24.h0(strD0, "Episode ")).toString());
            if (numK2 != null) {
                iIntValue = numK2.intValue();
                xv1.c(strH);
                String strU0 = c24.u0(strH, '/');
                if (strD1 == null) {
                    strD1 = cd2.l(iIntValue, "Episode ");
                }
                episode = new Episode(strU0, iIntValue, strD1, strD2, null, null, null, null, 240, null);
            } else {
                xv1.c(strH);
                numK2 = j24.k(c24.h0(strH, "episode-"));
                if (numK2 != null) {
                    iIntValue = numK2.intValue();
                    xv1.c(strH);
                    String strU1 = c24.u0(strH, '/');
                    if (strD1 == null) {
                        strD1 = cd2.l(iIntValue, "Episode ");
                    }
                    episode = new Episode(strU1, iIntValue, strD1, strD2, null, null, null, null, 240, null);
                }
            }
            if (episode != null) {
                arrayListU.add(episode);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i3 < size2) {
            Object obj2 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(new Integer(((Episode) obj2).getNumber()))) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03801 c03801;
        String strE;
        if (qj0Var instanceof C03801) {
            c03801 = (C03801) qj0Var;
            int i2 = c03801.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03801.label = i2 - Integer.MIN_VALUE;
            } else {
                c03801 = new C03801(qj0Var);
            }
        } else {
            c03801 = new C03801(qj0Var);
        }
        Object objB = c03801.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03801.label;
        try {
            if (i3 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, i, null);
                c03801.L$0 = str;
                c03801.label = 1;
                objB = e86.b(anonymousClass2, c03801);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c03801.L$0;
                o56.d(objB);
            }
            return (Genre) objB;
        } catch (Exception unused) {
            if (str.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                strE = sc0.e(str, 1, "substring(...)", sb);
            } else {
                strE = str;
            }
            return new Genre(str, strE, j21.R);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259  */
    /* JADX WARN: Code duplicated, block: B:102:0x026f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0278  */
    /* JADX WARN: Code duplicated, block: B:107:0x0168 A[EDGE_INSN: B:107:0x0168->B:60:0x0168 BREAK  A[LOOP:0: B:24:0x007a->B:59:0x0161], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0183  */
    /* JADX WARN: Code duplicated, block: B:64:0x0191  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0200  */
    /* JADX WARN: Code duplicated, block: B:93:0x0205  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03811 c03811;
        bx0 bx0Var;
        Service.SeriesResponse seriesResponse;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size;
        int i;
        Object obj;
        f11 f11VarA1;
        ArrayList arrayListU2;
        int size2;
        int i2;
        ArrayList arrayList;
        String releaseDate;
        String strI0;
        c11 c11Var;
        c11 c11VarB0;
        String strH;
        c11 c11VarB1;
        String strD0;
        String str;
        c11 c11VarB2;
        String strD1;
        c11 c11VarB3;
        String str2;
        c11 c11VarB4;
        String strH2;
        Movie movie;
        String strD2;
        c11 c11Var2;
        c11 c11VarB5;
        String strH3;
        String strH0;
        c11 c11VarB6;
        String strD3;
        String str3;
        c11 c11VarB7;
        String strD4;
        c11 c11VarB8;
        String strH4;
        String strFixUrl;
        Object tvShow;
        Object obj2;
        if (qj0Var instanceof C03811) {
            c03811 = (C03811) qj0Var;
            int i3 = c03811.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03811.label = i3 - Integer.MIN_VALUE;
            } else {
                c03811 = new C03811(qj0Var);
            }
        } else {
            c03811 = new C03811(qj0Var);
        }
        Object home = c03811.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03811.label;
        if (i4 == 0) {
            o56.d(home);
            Service service2 = service;
            c03811.label = 1;
            home = service2.getHome(c03811);
            if (home != tk0Var) {
            }
            return tk0Var;
        }
        if (i4 == 1) {
            o56.d(home);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bx0Var = (bx0) c03811.L$0;
            o56.d(home);
        }
        seriesResponse = (Service.SeriesResponse) home;
        ArrayList arrayList2 = new ArrayList();
        f11VarA0 = bx0Var.a0("div.highlight-card");
        arrayListU = t00.u(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i = 0;
        while (true) {
            obj = null;
            if (i < size) {
                break;
            }
            Object obj3 = f11VarA0.get(i);
            i++;
            Service.SeriesResponse seriesResponse2 = seriesResponse;
            c11Var2 = (c11) obj3;
            c11VarB5 = c11Var2.b0("a");
            if (c11VarB5 != null) {
                strH3 = c11VarB5.h("href");
            } else {
                strH3 = null;
            }
            if (strH3 == null) {
                strH3 = "";
            }
            strH0 = c24.h0(c24.s0(strH3, '/'), "/");
            if (strH0.length() != 0) {
                c11VarB6 = c11Var2.b0("h2, h3");
                if (c11VarB6 != null) {
                    strD3 = c11VarB6.d0();
                } else {
                    strD3 = null;
                }
                if (strD3 == null) {
                    str3 = "";
                } else {
                    str3 = strD3;
                }
                c11VarB7 = c11Var2.b0("p.highlight-desc");
                if (c11VarB7 != null) {
                    strD4 = c11VarB7.d0();
                } else {
                    strD4 = null;
                }
                RidomoviesProvider ridomoviesProvider = INSTANCE;
                c11VarB8 = c11Var2.b0("img");
                if (c11VarB8 != null) {
                    strH4 = c11VarB8.h("src");
                } else {
                    strH4 = null;
                }
                strFixUrl = ridomoviesProvider.fixUrl(strH4);
                if (c24.w(strH3, "/movie/", false)) {
                    tvShow = new Movie(strH0, str3, strD4, null, null, null, null, null, null, strFixUrl, null, null, null, null, null, null, false, 130552, null);
                } else if (c24.w(strH3, "/tv/", false)) {
                    tvShow = new TvShow(strH0, str3, strD4, null, null, null, null, null, null, strFixUrl, null, null, null, null, null, null, null, false, 261624, null);
                }
                obj = tvShow;
            }
            obj2 = obj;
            if (obj2 != null) {
                arrayListU.add(obj2);
            }
            seriesResponse = seriesResponse2;
        }
        Service.SeriesResponse seriesResponse3 = seriesResponse;
        arrayList2.add(new Category("", arrayListU));
        f11VarA1 = bx0Var.a0("div.movie-card");
        arrayListU2 = t00.u(f11VarA1, "select(...)");
        size2 = f11VarA1.size();
        i2 = 0;
        while (i2 < size2) {
            Object obj4 = f11VarA1.get(i2);
            i2++;
            c11Var = (c11) obj4;
            c11VarB0 = c11Var.b0("a");
            if (c11VarB0 != null) {
                strH = c11VarB0.h("href");
            } else {
                strH = null;
            }
            if (strH == null) {
                strH = "";
            }
            if (c24.w(strH, "/movie/", false)) {
                String strH1 = c24.h0(c24.s0(strH, '/'), "/");
                c11VarB1 = c11Var.b0(".movie-title");
                if (c11VarB1 != null) {
                    strD0 = c11VarB1.d0();
                } else {
                    strD0 = null;
                }
                if (strD0 == null) {
                    str = "";
                } else {
                    str = strD0;
                }
                c11VarB2 = c11Var.b0(".movie-year");
                if (c11VarB2 != null) {
                    strD1 = c11VarB2.d0();
                } else {
                    strD1 = null;
                }
                c11VarB3 = c11Var.b0(".badge-quality");
                if (c11VarB3 != null || (strD2 = c11VarB3.d0()) == null || c24.J(strD2)) {
                    str2 = null;
                } else {
                    str2 = strD2;
                }
                RidomoviesProvider ridomoviesProvider2 = INSTANCE;
                c11VarB4 = c11Var.b0("img");
                if (c11VarB4 != null) {
                    strH2 = c11VarB4.h("src");
                } else {
                    strH2 = null;
                }
                movie = new Movie(strH1, str, null, strD1, null, null, str2, null, ridomoviesProvider2.fixUrl(strH2), null, null, null, null, null, null, null, false, 130740, null);
            } else {
                movie = null;
            }
            if (movie != null) {
                arrayListU2.add(movie);
            }
        }
        arrayList2.add(new Category("Latest Movies", arrayListU2));
        List<Service.ShowItem> series = seriesResponse3.getSeries();
        arrayList = new ArrayList(kc0.B(series, 10));
        for (Service.ShowItem showItem : series) {
            String slug = showItem.getSlug();
            String title = showItem.getTitle();
            releaseDate = showItem.getReleaseDate();
            if (releaseDate != null) {
                strI0 = c24.i0(releaseDate, "-", releaseDate);
            } else {
                strI0 = null;
            }
            arrayList.add(new TvShow(slug, title, null, strI0, null, null, showItem.getQuality(), null, INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, null, false, 261812, null));
        }
        arrayList2.add(new Category("Latest TV Series", arrayList));
        return arrayList2;
        bx0 bx0Var2 = (bx0) home;
        Service service3 = service;
        c03811.L$0 = bx0Var2;
        c03811.label = 2;
        Object latestSeries = service3.getLatestSeries(1, c03811);
        if (latestSeries != tk0Var) {
            bx0Var = bx0Var2;
            home = latestSeries;
            seriesResponse = (Service.SeriesResponse) home;
            ArrayList arrayList3 = new ArrayList();
            f11VarA0 = bx0Var.a0("div.highlight-card");
            arrayListU = t00.u(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            while (true) {
                obj = null;
                if (i < size) {
                    break;
                    break;
                }
                Object obj5 = f11VarA0.get(i);
                i++;
                Service.SeriesResponse seriesResponse4 = seriesResponse;
                c11Var2 = (c11) obj5;
                c11VarB5 = c11Var2.b0("a");
                if (c11VarB5 != null) {
                    strH3 = c11VarB5.h("href");
                } else {
                    strH3 = null;
                }
                if (strH3 == null) {
                    strH3 = "";
                }
                strH0 = c24.h0(c24.s0(strH3, '/'), "/");
                if (strH0.length() != 0) {
                    c11VarB6 = c11Var2.b0("h2, h3");
                    if (c11VarB6 != null) {
                        strD3 = c11VarB6.d0();
                    } else {
                        strD3 = null;
                    }
                    if (strD3 == null) {
                        str3 = "";
                    } else {
                        str3 = strD3;
                    }
                    c11VarB7 = c11Var2.b0("p.highlight-desc");
                    if (c11VarB7 != null) {
                        strD4 = c11VarB7.d0();
                    } else {
                        strD4 = null;
                    }
                    RidomoviesProvider ridomoviesProvider3 = INSTANCE;
                    c11VarB8 = c11Var2.b0("img");
                    if (c11VarB8 != null) {
                        strH4 = c11VarB8.h("src");
                    } else {
                        strH4 = null;
                    }
                    strFixUrl = ridomoviesProvider3.fixUrl(strH4);
                    if (c24.w(strH3, "/movie/", false)) {
                        tvShow = new Movie(strH0, str3, strD4, null, null, null, null, null, null, strFixUrl, null, null, null, null, null, null, false, 130552, null);
                    } else if (c24.w(strH3, "/tv/", false)) {
                        tvShow = new TvShow(strH0, str3, strD4, null, null, null, null, null, null, strFixUrl, null, null, null, null, null, null, null, false, 261624, null);
                    }
                    obj = tvShow;
                }
                obj2 = obj;
                if (obj2 != null) {
                    arrayListU.add(obj2);
                }
                seriesResponse = seriesResponse4;
            }
            Service.SeriesResponse seriesResponse5 = seriesResponse;
            arrayList3.add(new Category("", arrayListU));
            f11VarA1 = bx0Var.a0("div.movie-card");
            arrayListU2 = t00.u(f11VarA1, "select(...)");
            size2 = f11VarA1.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj6 = f11VarA1.get(i2);
                i2++;
                c11Var = (c11) obj6;
                c11VarB0 = c11Var.b0("a");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h("href");
                } else {
                    strH = null;
                }
                if (strH == null) {
                    strH = "";
                }
                if (c24.w(strH, "/movie/", false)) {
                    movie = null;
                } else {
                    String strH5 = c24.h0(c24.s0(strH, '/'), "/");
                    c11VarB1 = c11Var.b0(".movie-title");
                    if (c11VarB1 != null) {
                        strD0 = c11VarB1.d0();
                    } else {
                        strD0 = null;
                    }
                    if (strD0 == null) {
                        str = "";
                    } else {
                        str = strD0;
                    }
                    c11VarB2 = c11Var.b0(".movie-year");
                    if (c11VarB2 != null) {
                        strD1 = c11VarB2.d0();
                    } else {
                        strD1 = null;
                    }
                    c11VarB3 = c11Var.b0(".badge-quality");
                    if (c11VarB3 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    RidomoviesProvider ridomoviesProvider4 = INSTANCE;
                    c11VarB4 = c11Var.b0("img");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h("src");
                    } else {
                        strH2 = null;
                    }
                    movie = new Movie(strH5, str, null, strD1, null, null, str2, null, ridomoviesProvider4.fixUrl(strH2), null, null, null, null, null, null, null, false, 130740, null);
                }
                if (movie != null) {
                    arrayListU2.add(movie);
                }
            }
            arrayList3.add(new Category("Latest Movies", arrayListU2));
            List<Service.ShowItem> series2 = seriesResponse5.getSeries();
            arrayList = new ArrayList(kc0.B(series2, 10));
            while (r0.hasNext()) {
                String slug2 = showItem.getSlug();
                String title2 = showItem.getTitle();
                releaseDate = showItem.getReleaseDate();
                if (releaseDate != null) {
                    strI0 = c24.i0(releaseDate, "-", releaseDate);
                } else {
                    strI0 = null;
                }
                arrayList.add(new TvShow(slug2, title2, null, strI0, null, null, showItem.getQuality(), null, INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, null, false, 261812, null));
            }
            arrayList3.add(new Category("Latest TV Series", arrayList));
            return arrayList3;
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C03821 c03821;
        RidomoviesProvider ridomoviesProvider;
        Object obj;
        Integer num;
        String strD0;
        String strX;
        String strD1;
        String str2 = str;
        if (qj0Var instanceof C03821) {
            c03821 = (C03821) qj0Var;
            int i = c03821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03821.label = i - Integer.MIN_VALUE;
            } else {
                c03821 = new C03821(qj0Var);
            }
        } else {
            c03821 = new C03821(qj0Var);
        }
        Object movie = c03821.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03821.label;
        if (i2 == 0) {
            o56.d(movie);
            Service service2 = service;
            c03821.L$0 = this;
            c03821.L$1 = str2;
            c03821.label = 1;
            movie = service2.getMovie(str2, c03821);
            if (movie == tk0Var) {
                return tk0Var;
            }
            ridomoviesProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c03821.L$1;
            ridomoviesProvider = (RidomoviesProvider) c03821.L$0;
            o56.d(movie);
        }
        bx0 bx0Var = (bx0) movie;
        String str3 = currentSlug;
        String str4 = str3 == null ? str2 : str3;
        c11 c11VarB0 = bx0Var.b0("h1");
        String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
        if (strD2 == null) {
            strD2 = "";
        }
        String string = c24.p0(c24.l0(strD2, "(")).toString();
        String strS0 = c24.w(strD2, "(", false) ? c24.s0(c24.h0(strD2, "("), ')') : null;
        c11 c11VarB1 = bx0Var.b0(".movie-overview");
        String strD3 = c11VarB1 != null ? c11VarB1.d0() : null;
        f11 f11VarA0 = bx0Var.a0("span.meta-info");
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
            c11 c11VarB2 = ((c11) obj).b0("strong");
            if (c11VarB2 != null && (strD1 = c11VarB2.d0()) != null) {
                if (c24.w(strD1, "Duration", false)) {
                    break;
                }
            }
        }
        c11 c11Var = (c11) obj;
        if (c11Var == null || (strX = c11Var.X()) == null) {
            num = null;
        } else {
            String strI0 = c24.i0(strX, "h", strX);
            StringBuilder sb = new StringBuilder();
            int length = strI0.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = strI0.charAt(i4);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            xv1.e(string2, "toString(...)");
            Integer numK = j24.k(string2);
            int iIntValue = numK != null ? numK.intValue() : 0;
            String strF0 = c24.f0(strX, "h", strX);
            String strI1 = c24.i0(strF0, "m", strF0);
            StringBuilder sb2 = new StringBuilder();
            int length2 = strI1.length();
            for (int i5 = 0; i5 < length2; i5++) {
                char cCharAt2 = strI1.charAt(i5);
                if (Character.isDigit(cCharAt2)) {
                    sb2.append(cCharAt2);
                }
            }
            String string3 = sb2.toString();
            xv1.e(string3, "toString(...)");
            Integer numK2 = j24.k(string3);
            int iIntValue2 = (iIntValue * 60) + (numK2 != null ? numK2.intValue() : 0);
            if (iIntValue2 != 0) {
                num = new Integer(iIntValue2);
            } else {
                num = null;
            }
        }
        c11 c11VarB3 = bx0Var.b0(".imdb-score");
        Double dG = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : i24.g(strD0);
        c11 c11VarB4 = bx0Var.b0("img.movie-poster-img");
        String strFixUrl = ridomoviesProvider.fixUrl(c11VarB4 != null ? c11VarB4.h("src") : null);
        f11 f11VarA1 = bx0Var.a0(".genre-links a");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = f11VarA1.get(i6);
            i6++;
            c11 c11Var2 = (c11) obj2;
            String strH = c11Var2.h("href");
            f11 f11Var = f11VarA1;
            xv1.e(strH, "attr(...)");
            String str5 = strD3;
            Integer num2 = num;
            String str6 = (String) ic0.W(2, c24.a0(strH, new String[]{"/"}, 0, 6));
            String str7 = str6 == null ? "" : str6;
            String strD4 = c11Var2.d0();
            xv1.e(strD4, "text(...)");
            arrayList.add(new Genre(str7, strD4, null, 4, null));
            f11VarA1 = f11Var;
            strD3 = str5;
            num = num2;
        }
        String str8 = strD3;
        Integer num3 = num;
        f11 f11VarA2 = bx0Var.a0(".cast-card");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = f11VarA2.get(i7);
            i7++;
            c11 c11Var3 = (c11) obj3;
            c11 c11VarB5 = c11Var3.b0(".cast-name");
            String strD5 = c11VarB5 != null ? c11VarB5.d0() : null;
            String str9 = strD5 == null ? "" : strD5;
            RidomoviesProvider ridomoviesProvider2 = INSTANCE;
            c11 c11VarB6 = c11Var3.b0("img.cast-photo");
            arrayList2.add(new People("", str9, ridomoviesProvider2.fixUrl(c11VarB6 != null ? c11VarB6.h("src") : null), null, null, null, null, null, 248, null));
        }
        return new Movie(str4, string, str8, strS0, num3, null, null, dG, strFixUrl, null, null, null, arrayList, null, arrayList2, null, false, 110176, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C03831 c03831;
        if (qj0Var instanceof C03831) {
            c03831 = (C03831) qj0Var;
            int i2 = c03831.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03831.label = i2 - Integer.MIN_VALUE;
            } else {
                c03831 = new C03831(qj0Var);
            }
        } else {
            c03831 = new C03831(qj0Var);
        }
        Object latestMovies = c03831.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03831.label;
        if (i3 == 0) {
            o56.d(latestMovies);
            Service service2 = service;
            c03831.label = 1;
            latestMovies = service2.getLatestMovies(i, c03831);
            if (latestMovies == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(latestMovies);
        }
        List<Service.ShowItem> movies = ((Service.MoviesResponse) latestMovies).getMovies();
        ArrayList arrayList = new ArrayList(kc0.B(movies, 10));
        for (Service.ShowItem showItem : movies) {
            String slug = showItem.getSlug();
            String title = showItem.getTitle();
            String releaseDate = showItem.getReleaseDate();
            arrayList.add(new Movie(slug, title, null, releaseDate != null ? c24.i0(releaseDate, "-", releaseDate) : null, null, null, showItem.getQuality(), null, INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, false, 130740, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Not yet implemented");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C03841 c03841;
        String strZ;
        Object obj;
        if (qj0Var instanceof C03841) {
            c03841 = (C03841) qj0Var;
            int i = c03841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03841.label = i - Integer.MIN_VALUE;
            } else {
                c03841 = new C03841(qj0Var);
            }
        } else {
            c03841 = new C03841(qj0Var);
        }
        Object page = c03841.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03841.label;
        if (i2 == 0) {
            o56.d(page);
            if (type instanceof Video.Type.Episode) {
                strZ = c24.u0(str, '/');
            } else {
                if (!(type instanceof Video.Type.Movie)) {
                    throw new ke0();
                }
                strZ = t00.z("movie/", str);
            }
            Service service2 = service;
            c03841.label = 1;
            page = service2.getPage(strZ, c03841);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        ArrayList arrayList = new ArrayList();
        c11 c11VarB0 = bx0Var.b0("#player-cover[data-embed]");
        if (c11VarB0 != null) {
            String strH = c11VarB0.h("data-embed");
            xv1.e(strH, "attr(...)");
            String servers$extractIframeSrc = getServers$extractIframeSrc(strH);
            if (servers$extractIframeSrc != null && !c24.J(servers$extractIframeSrc)) {
                arrayList.add(new Video.Server(servers$extractIframeSrc, "Server 1", servers$extractIframeSrc));
            }
        }
        f11 f11VarA0 = bx0Var.a0(".server-dropdown-item[data-server-embed]");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var = (c11) obj2;
            String strH2 = c11Var.h("data-server-embed");
            xv1.e(strH2, "attr(...)");
            String servers$extractIframeSrc2 = getServers$extractIframeSrc(strH2);
            String strD0 = c11Var.d0();
            if (c24.J(strD0)) {
                strD0 = cd2.l(i5, "Server ");
            }
            if (servers$extractIframeSrc2 != null && !c24.J(servers$extractIframeSrc2)) {
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i6 = 0;
                    do {
                        if (i6 >= size2) {
                            xv1.c(strD0);
                            arrayList.add(new Video.Server(servers$extractIframeSrc2, strD0, servers$extractIframeSrc2));
                            break;
                            break;
                        }
                        obj = arrayList.get(i6);
                        i6++;
                    } while (!xv1.a(((Video.Server) obj).getSrc(), servers$extractIframeSrc2));
                } else {
                    xv1.c(strD0);
                    arrayList.add(new Video.Server(servers$extractIframeSrc2, strD0, servers$extractIframeSrc2));
                    break;
                }
            }
            i3 = i5;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03851 c03851;
        RidomoviesProvider ridomoviesProvider;
        Object obj;
        Integer num;
        Season season;
        String strD0;
        String strX;
        String strD1;
        String str2 = str;
        if (qj0Var instanceof C03851) {
            c03851 = (C03851) qj0Var;
            int i = c03851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03851.label = i - Integer.MIN_VALUE;
            } else {
                c03851 = new C03851(qj0Var);
            }
        } else {
            c03851 = new C03851(qj0Var);
        }
        Object tv = c03851.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03851.label;
        if (i2 == 0) {
            o56.d(tv);
            Service service2 = service;
            c03851.L$0 = this;
            c03851.L$1 = str2;
            c03851.label = 1;
            tv = service2.getTv(str2, c03851);
            if (tv == tk0Var) {
                return tk0Var;
            }
            ridomoviesProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c03851.L$1;
            ridomoviesProvider = (RidomoviesProvider) c03851.L$0;
            o56.d(tv);
        }
        bx0 bx0Var = (bx0) tv;
        String str3 = currentSlug;
        String str4 = str3 == null ? str2 : str3;
        c11 c11VarB0 = bx0Var.b0("h1");
        String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
        String str5 = "";
        if (strD2 == null) {
            strD2 = "";
        }
        String string = c24.p0(c24.l0(strD2, "(")).toString();
        String strS0 = c24.w(strD2, "(", false) ? c24.s0(c24.h0(strD2, "("), ')') : null;
        c11 c11VarB1 = bx0Var.b0(".movie-overview");
        String strD3 = c11VarB1 != null ? c11VarB1.d0() : null;
        f11 f11VarA0 = bx0Var.a0("span.meta-info");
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
            c11 c11VarB2 = ((c11) obj).b0("strong");
            if (c11VarB2 != null && (strD1 = c11VarB2.d0()) != null) {
                if (c24.w(strD1, "Duration", false)) {
                    break;
                }
            }
        }
        c11 c11Var = (c11) obj;
        if (c11Var == null || (strX = c11Var.X()) == null) {
            num = null;
        } else {
            String strI0 = c24.i0(strX, "h", strX);
            StringBuilder sb = new StringBuilder();
            int length = strI0.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = strI0.charAt(i4);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            xv1.e(string2, "toString(...)");
            Integer numK = j24.k(string2);
            int iIntValue = numK != null ? numK.intValue() : 0;
            String strF0 = c24.f0(strX, "h", strX);
            String strI1 = c24.i0(strF0, "m", strF0);
            StringBuilder sb2 = new StringBuilder();
            int length2 = strI1.length();
            for (int i5 = 0; i5 < length2; i5++) {
                char cCharAt2 = strI1.charAt(i5);
                if (Character.isDigit(cCharAt2)) {
                    sb2.append(cCharAt2);
                }
            }
            String string3 = sb2.toString();
            xv1.e(string3, "toString(...)");
            Integer numK2 = j24.k(string3);
            int iIntValue2 = (iIntValue * 60) + (numK2 != null ? numK2.intValue() : 0);
            if (iIntValue2 != 0) {
                num = new Integer(iIntValue2);
            } else {
                num = null;
            }
        }
        c11 c11VarB3 = bx0Var.b0(".imdb-score");
        Double dG = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : i24.g(strD0);
        c11 c11VarB4 = bx0Var.b0("img[class*='poster']");
        String strFixUrl = ridomoviesProvider.fixUrl(c11VarB4 != null ? c11VarB4.h("src") : null);
        f11 f11VarA1 = bx0Var.a0(".season-tabs button");
        ArrayList arrayListU = t00.u(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = f11VarA1.get(i6);
            i6++;
            f11 f11Var = f11VarA1;
            c11 c11Var2 = (c11) obj2;
            String str6 = strD3;
            String strH = c11Var2.h("data-season-number");
            xv1.e(strH, "attr(...)");
            Integer numK3 = j24.k(strH);
            if (numK3 != null) {
                int iIntValue3 = numK3.intValue();
                season = new Season(cd2.m(iIntValue3, str4, "/"), iIntValue3, cd2.l(iIntValue3, "Season "), null, null, null, 56, null);
            } else {
                season = null;
            }
            if (season != null) {
                arrayListU.add(season);
            }
            strD3 = str6;
            f11VarA1 = f11Var;
        }
        String str7 = strD3;
        boolean zIsEmpty = arrayListU.isEmpty();
        List listP = arrayListU;
        if (zIsEmpty) {
            listP = v66.p(new Season(t00.p(str4, "/1"), 1, "Season 1", null, null, null, 56, null));
        }
        List list = listP;
        f11 f11VarA2 = bx0Var.a0(".genre-links a");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = f11VarA2.get(i7);
            i7++;
            c11 c11Var3 = (c11) obj3;
            f11 f11Var2 = f11VarA2;
            String strH2 = c11Var3.h("href");
            xv1.e(strH2, "attr(...)");
            Integer num2 = num;
            String str8 = str5;
            String str9 = (String) ic0.W(2, c24.a0(strH2, new String[]{"/"}, 0, 6));
            if (str9 == null) {
                str9 = str8;
            }
            String strD4 = c11Var3.d0();
            xv1.e(strD4, "text(...)");
            arrayList.add(new Genre(str9, strD4, null, 4, null));
            f11VarA2 = f11Var2;
            num = num2;
            str5 = str8;
        }
        Integer num3 = num;
        String str10 = str5;
        f11 f11VarA3 = bx0Var.a0(".cast-card");
        xv1.e(f11VarA3, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA3, 10));
        int size4 = f11VarA3.size();
        int i8 = 0;
        while (i8 < size4) {
            Object obj4 = f11VarA3.get(i8);
            i8++;
            c11 c11Var4 = (c11) obj4;
            c11 c11VarB5 = c11Var4.b0(".cast-name");
            String strD5 = c11VarB5 != null ? c11VarB5.d0() : null;
            String str11 = strD5 == null ? str10 : strD5;
            RidomoviesProvider ridomoviesProvider2 = INSTANCE;
            c11 c11VarB6 = c11Var4.b0("img.cast-photo");
            arrayList2.add(new People("", str11, ridomoviesProvider2.fixUrl(c11VarB6 != null ? c11VarB6.h("src") : null), null, null, null, null, null, 248, null));
        }
        return new TvShow(str4, string, str7, strS0, num3, null, null, dG, strFixUrl, null, null, null, list, arrayList, null, arrayList2, null, false, 216672, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03861 c03861;
        if (qj0Var instanceof C03861) {
            c03861 = (C03861) qj0Var;
            int i2 = c03861.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03861.label = i2 - Integer.MIN_VALUE;
            } else {
                c03861 = new C03861(qj0Var);
            }
        } else {
            c03861 = new C03861(qj0Var);
        }
        Object latestSeries = c03861.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03861.label;
        if (i3 == 0) {
            o56.d(latestSeries);
            Service service2 = service;
            c03861.label = 1;
            latestSeries = service2.getLatestSeries(i, c03861);
            if (latestSeries == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(latestSeries);
        }
        List<Service.ShowItem> series = ((Service.SeriesResponse) latestSeries).getSeries();
        ArrayList arrayList = new ArrayList(kc0.B(series, 10));
        for (Service.ShowItem showItem : series) {
            String slug = showItem.getSlug();
            String title = showItem.getTitle();
            String releaseDate = showItem.getReleaseDate();
            arrayList.add(new TvShow(slug, title, null, releaseDate != null ? c24.i0(releaseDate, "-", releaseDate) : null, null, null, showItem.getQuality(), null, INSTANCE.fixUrl(showItem.getPosterPath()), null, null, null, null, null, null, null, null, false, 261812, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract$default(Extractor.Companion, server.getSrc(), null, qj0Var, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r0 == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e7, code lost:
    
        if (r0 == r1) goto L41;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r34, int r35, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r36) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.RidomoviesProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
