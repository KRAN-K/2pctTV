package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.utils.ExtensionsKt;
import defpackage.cd2;
import defpackage.j21;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.xv1;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Movie implements Show, WatchItem, AppAdapter.Item {
    private String banner;
    private final List<People> cast;
    private final List<People> directors;
    private Long favoritedAtMillis;
    private final List<Genre> genres;
    private String id;
    private String imdbId;
    private boolean isFavorite;
    private boolean isWatched;
    public AppAdapter.Type itemType;
    private Long lastPlayedAtMillis;
    private String overview;
    private String poster;
    private String providerName;
    private String quality;
    private Double rating;
    private final List<Show> recommendations;
    private Calendar released;
    private Integer runtime;
    private String title;
    private String trailer;
    private WatchItem.WatchHistory watchHistory;
    private Calendar watchedDate;

    public Movie() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131071, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Movie copy$default(Movie movie, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, List list, List list2, List list3, List list4, boolean z, int i, Object obj) {
        String str10;
        String str11 = (i & 1) != 0 ? movie.id : str;
        String str12 = (i & 2) != 0 ? movie.title : str2;
        String str13 = (i & 4) != 0 ? movie.overview : str3;
        if ((i & 8) != 0) {
            Calendar calendar = movie.released;
            str10 = calendar != null ? ExtensionsKt.format(calendar, "yyyy-MM-dd") : null;
        } else {
            str10 = str4;
        }
        return movie.copy(str11, str12, str13, str10, (i & 16) != 0 ? movie.runtime : num, (i & 32) != 0 ? movie.trailer : str5, (i & 64) != 0 ? movie.quality : str6, (i & 128) != 0 ? movie.rating : d, (i & 256) != 0 ? movie.poster : str7, (i & 512) != 0 ? movie.banner : str8, (i & 1024) != 0 ? movie.imdbId : str9, (i & 2048) != 0 ? movie.genres : list, (i & 4096) != 0 ? movie.directors : list2, (i & 8192) != 0 ? movie.cast : list3, (i & 16384) != 0 ? movie.recommendations : list4, (i & 32768) != 0 ? movie.isFavorite() : z);
    }

    public final Movie copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, List<Genre> list, List<People> list2, List<People> list3, List<? extends Show> list4, boolean z) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "title");
        xv1.f(list, "genres");
        xv1.f(list2, "directors");
        xv1.f(list3, "cast");
        xv1.f(list4, "recommendations");
        Movie movie = new Movie(str, str2, str3, str4, num, str5, str6, d, str7, str8, str9, this.providerName, list, list2, list3, list4, z);
        movie.lastPlayedAtMillis = this.lastPlayedAtMillis;
        return movie;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Movie.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Movie");
        Movie movie = (Movie) obj;
        if (!xv1.a(this.id, movie.id) || !xv1.a(this.title, movie.title) || !xv1.a(this.overview, movie.overview) || !xv1.a(this.runtime, movie.runtime) || !xv1.a(this.trailer, movie.trailer) || !xv1.a(this.quality, movie.quality)) {
            return false;
        }
        Double d = this.rating;
        Double d2 = movie.rating;
        if (d == null) {
            if (d2 != null) {
                return false;
            }
        } else if (d2 == null || d.doubleValue() != d2.doubleValue()) {
            return false;
        }
        return xv1.a(this.poster, movie.poster) && xv1.a(this.banner, movie.banner) && xv1.a(this.imdbId, movie.imdbId) && xv1.a(this.genres, movie.genres) && xv1.a(this.directors, movie.directors) && xv1.a(this.cast, movie.cast) && xv1.a(this.recommendations, movie.recommendations) && isFavorite() == movie.isFavorite() && xv1.a(this.released, movie.released) && isFavorite() == movie.isFavorite() && xv1.a(this.favoritedAtMillis, movie.favoritedAtMillis) && isWatched() == movie.isWatched() && xv1.a(getWatchedDate(), movie.getWatchedDate()) && xv1.a(getWatchHistory(), movie.getWatchHistory()) && xv1.a(this.lastPlayedAtMillis, movie.lastPlayedAtMillis) && this.itemType != null && movie.itemType != null && getItemType() == movie.getItemType();
    }

    public final String getBanner() {
        return this.banner;
    }

    public final List<People> getCast() {
        return this.cast;
    }

    public final List<People> getDirectors() {
        return this.directors;
    }

    public final Long getFavoritedAtMillis() {
        return this.favoritedAtMillis;
    }

    public final List<Genre> getGenres() {
        return this.genres;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImdbId() {
        return this.imdbId;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public AppAdapter.Type getItemType() {
        AppAdapter.Type type = this.itemType;
        if (type != null) {
            return type;
        }
        xv1.q("itemType");
        throw null;
    }

    public final Long getLastPlayedAtMillis() {
        return this.lastPlayedAtMillis;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final List<Show> getRecommendations() {
        return this.recommendations;
    }

    public final Calendar getReleased() {
        return this.released;
    }

    public final Integer getRuntime() {
        return this.runtime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrailer() {
        return this.trailer;
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public WatchItem.WatchHistory getWatchHistory() {
        return this.watchHistory;
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public Calendar getWatchedDate() {
        return this.watchedDate;
    }

    public int hashCode() {
        int iC = sc0.c(this.id.hashCode() * 31, 31, this.title);
        String str = this.overview;
        int iHashCode = (iC + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.runtime;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        String str2 = this.trailer;
        int iHashCode2 = (iIntValue + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.quality;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Double d = this.rating;
        int iHashCode4 = (iHashCode3 + (d != null ? d.hashCode() : 0)) * 31;
        String str4 = this.poster;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.banner;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.imdbId;
        int i = cd2.i(this.recommendations, cd2.i(this.cast, cd2.i(this.directors, cd2.i(this.genres, (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31, 31), 31), 31), 31);
        Calendar calendar = this.released;
        int iHashCode7 = (Boolean.hashCode(isFavorite()) + ((i + (calendar != null ? calendar.hashCode() : 0)) * 31)) * 31;
        Long l = this.favoritedAtMillis;
        int iHashCode8 = (Boolean.hashCode(isWatched()) + ((iHashCode7 + (l != null ? l.hashCode() : 0)) * 31)) * 31;
        Calendar watchedDate = getWatchedDate();
        int iHashCode9 = (iHashCode8 + (watchedDate != null ? watchedDate.hashCode() : 0)) * 31;
        WatchItem.WatchHistory watchHistory = getWatchHistory();
        int iHashCode10 = (iHashCode9 + (watchHistory != null ? watchHistory.hashCode() : 0)) * 31;
        Long l2 = this.lastPlayedAtMillis;
        return ((iHashCode10 + (l2 != null ? l2.hashCode() : 0)) * 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    @Override // com.streamflixreborn.streamflix.models.Show
    public boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isSame(Movie movie) {
        xv1.f(movie, "movie");
        return isFavorite() == movie.isFavorite() && xv1.a(this.favoritedAtMillis, movie.favoritedAtMillis) && isWatched() == movie.isWatched() && xv1.a(getWatchedDate(), movie.getWatchedDate()) && xv1.a(getWatchHistory(), movie.getWatchHistory()) && xv1.a(this.lastPlayedAtMillis, movie.lastPlayedAtMillis);
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public boolean isWatched() {
        return this.isWatched;
    }

    public final Movie merge(Movie movie) {
        xv1.f(movie, "movie");
        setFavorite(movie.isFavorite());
        this.favoritedAtMillis = movie.favoritedAtMillis;
        setWatched(movie.isWatched());
        setWatchedDate(movie.getWatchedDate());
        setWatchHistory(movie.getWatchHistory());
        this.lastPlayedAtMillis = movie.lastPlayedAtMillis;
        return this;
    }

    public final void setBanner(String str) {
        this.banner = str;
    }

    @Override // com.streamflixreborn.streamflix.models.Show
    public void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public final void setFavoritedAtMillis(Long l) {
        this.favoritedAtMillis = l;
    }

    public final void setId(String str) {
        xv1.f(str, "<set-?>");
        this.id = str;
    }

    public final void setImdbId(String str) {
        this.imdbId = str;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public final void setLastPlayedAtMillis(Long l) {
        this.lastPlayedAtMillis = l;
    }

    public final void setOverview(String str) {
        this.overview = str;
    }

    public final void setPoster(String str) {
        this.poster = str;
    }

    public final void setProviderName(String str) {
        this.providerName = str;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setRating(Double d) {
        this.rating = d;
    }

    public final void setReleased(Calendar calendar) {
        this.released = calendar;
    }

    public final void setRuntime(Integer num) {
        this.runtime = num;
    }

    public final void setTitle(String str) {
        xv1.f(str, "<set-?>");
        this.title = str;
    }

    public final void setTrailer(String str) {
        this.trailer = str;
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public void setWatchHistory(WatchItem.WatchHistory watchHistory) {
        this.watchHistory = watchHistory;
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public void setWatched(boolean z) {
        this.isWatched = z;
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public void setWatchedDate(Calendar calendar) {
        this.watchedDate = calendar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Movie(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, String str10, List<Genre> list, List<People> list2, List<People> list3, List<? extends Show> list4, boolean z) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "title");
        xv1.f(list, "genres");
        xv1.f(list2, "directors");
        xv1.f(list3, "cast");
        xv1.f(list4, "recommendations");
        this.id = str;
        this.title = str2;
        this.overview = str3;
        this.runtime = num;
        this.trailer = str5;
        this.quality = str6;
        this.rating = d;
        this.poster = str7;
        this.banner = str8;
        this.imdbId = str9;
        this.providerName = str10;
        this.genres = list;
        this.directors = list2;
        this.cast = list3;
        this.recommendations = list4;
        this.isFavorite = z;
        this.released = str4 != null ? ExtensionsKt.toCalendar(str4) : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Movie(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, String str10, List list, List list2, List list3, List list4, boolean z, int i, tp0 tp0Var) {
        String str11 = (i & 1) != 0 ? "" : str;
        String str12 = (i & 2) == 0 ? str2 : "";
        String str13 = (i & 4) != 0 ? null : str3;
        String str14 = (i & 8) != 0 ? null : str4;
        Integer num2 = (i & 16) != 0 ? null : num;
        String str15 = (i & 32) != 0 ? null : str5;
        String str16 = (i & 64) != 0 ? null : str6;
        Double d2 = (i & 128) != 0 ? null : d;
        String str17 = (i & 256) != 0 ? null : str7;
        String str18 = (i & 512) != 0 ? null : str8;
        String str19 = (i & 1024) != 0 ? null : str9;
        String str20 = (i & 2048) == 0 ? str10 : null;
        int i2 = i & 4096;
        List list5 = j21.R;
        this(str11, str12, str13, str14, num2, str15, str16, d2, str17, str18, str19, str20, i2 != 0 ? list5 : list, (i & 8192) != 0 ? list5 : list2, (i & 16384) != 0 ? list5 : list3, (i & 32768) == 0 ? list4 : list5, (i & 65536) != 0 ? false : z);
    }
}
