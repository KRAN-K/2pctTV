package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.utils.ExtensionsKt;
import defpackage.cd2;
import defpackage.d76;
import defpackage.ic0;
import defpackage.j21;
import defpackage.oc0;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvShow implements Show, AppAdapter.Item {
    private String banner;
    private final List<People> cast;
    private final List<People> directors;
    private Long favoritedAtMillis;
    private final List<Genre> genres;
    private String id;
    private String imdbId;
    private boolean isFavorite;
    private boolean isWatching;
    public AppAdapter.Type itemType;
    private Long lastPlayedAtMillis;
    private Episode lastPlayedEpisode;
    private String lastPlayedEpisodeId;
    private String overview;
    private String poster;
    private String providerName;
    private String quality;
    private Double rating;
    private final List<Show> recommendations;
    private Calendar released;
    private Integer runtime;
    private final List<Season> seasons;
    private String title;
    private String trailer;

    public TvShow() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TvShow copy$default(TvShow tvShow, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, List list, List list2, List list3, List list4, List list5, boolean z, int i, Object obj) {
        String str10;
        String str11 = (i & 1) != 0 ? tvShow.id : str;
        String str12 = (i & 2) != 0 ? tvShow.title : str2;
        String str13 = (i & 4) != 0 ? tvShow.overview : str3;
        if ((i & 8) != 0) {
            Calendar calendar = tvShow.released;
            str10 = calendar != null ? ExtensionsKt.format(calendar, "yyyy-MM-dd") : null;
        } else {
            str10 = str4;
        }
        return tvShow.copy(str11, str12, str13, str10, (i & 16) != 0 ? tvShow.runtime : num, (i & 32) != 0 ? tvShow.trailer : str5, (i & 64) != 0 ? tvShow.quality : str6, (i & 128) != 0 ? tvShow.rating : d, (i & 256) != 0 ? tvShow.poster : str7, (i & 512) != 0 ? tvShow.banner : str8, (i & 1024) != 0 ? tvShow.imdbId : str9, (i & 2048) != 0 ? tvShow.seasons : list, (i & 4096) != 0 ? tvShow.genres : list2, (i & 8192) != 0 ? tvShow.directors : list3, (i & 16384) != 0 ? tvShow.cast : list4, (i & 32768) != 0 ? tvShow.recommendations : list5, (i & 65536) != 0 ? tvShow.isFavorite() : z);
    }

    public final TvShow copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, List<Season> list, List<Genre> list2, List<People> list3, List<People> list4, List<? extends Show> list5, boolean z) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "title");
        xv1.f(list, "seasons");
        xv1.f(list2, "genres");
        xv1.f(list3, "directors");
        xv1.f(list4, "cast");
        xv1.f(list5, "recommendations");
        TvShow tvShow = new TvShow(str, str2, str3, str4, num, str5, str6, d, str7, str8, str9, this.providerName, list, list2, list3, list4, list5, z);
        tvShow.lastPlayedAtMillis = this.lastPlayedAtMillis;
        tvShow.lastPlayedEpisodeId = this.lastPlayedEpisodeId;
        tvShow.lastPlayedEpisode = this.lastPlayedEpisode;
        return tvShow;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!TvShow.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.TvShow");
        TvShow tvShow = (TvShow) obj;
        if (!xv1.a(this.id, tvShow.id) || !xv1.a(this.title, tvShow.title) || !xv1.a(this.overview, tvShow.overview) || !xv1.a(this.runtime, tvShow.runtime) || !xv1.a(this.trailer, tvShow.trailer) || !xv1.a(this.quality, tvShow.quality)) {
            return false;
        }
        Double d = this.rating;
        Double d2 = tvShow.rating;
        if (d == null) {
            if (d2 != null) {
                return false;
            }
        } else if (d2 == null || d.doubleValue() != d2.doubleValue()) {
            return false;
        }
        return xv1.a(this.poster, tvShow.poster) && xv1.a(this.banner, tvShow.banner) && xv1.a(this.imdbId, tvShow.imdbId) && xv1.a(this.seasons, tvShow.seasons) && xv1.a(this.genres, tvShow.genres) && xv1.a(this.directors, tvShow.directors) && xv1.a(this.cast, tvShow.cast) && xv1.a(this.recommendations, tvShow.recommendations) && xv1.a(this.released, tvShow.released) && isFavorite() == tvShow.isFavorite() && xv1.a(this.favoritedAtMillis, tvShow.favoritedAtMillis) && this.isWatching == tvShow.isWatching && xv1.a(this.lastPlayedAtMillis, tvShow.lastPlayedAtMillis) && xv1.a(this.lastPlayedEpisodeId, tvShow.lastPlayedEpisodeId) && isFavorite() == tvShow.isFavorite() && this.itemType != null && tvShow.itemType != null && getItemType() == tvShow.getItemType();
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

    public final Episode getEpisodeToWatch() {
        int iNextIndex;
        Object next;
        List<Episode> episodes;
        List<Season> list = this.seasons;
        final Comparator comparator = new Comparator() { // from class: com.streamflixreborn.streamflix.models.TvShow$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Boolean.valueOf(((Season) t).getNumber() == 0), Boolean.valueOf(((Season) t2).getNumber() == 0));
            }
        };
        List<Season> listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.models.TvShow$special$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, list);
        ArrayList arrayList = new ArrayList();
        for (Season season : listO0) {
            List<Episode> listO1 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.models.TvShow$_get_episodeToWatch_$lambda$4$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                }
            }, season.getEpisodes());
            for (Episode episode : listO1) {
                episode.setSeason(season);
                episode.setTvShow(this);
            }
            oc0.F(listO1, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Episode) obj).getWatchHistory() != null) {
                arrayList2.add(obj);
            }
        }
        Episode episode2 = (Episode) ic0.V(ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.models.TvShow$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WatchItem.WatchHistory watchHistory = ((Episode) t2).getWatchHistory();
                Long lValueOf = watchHistory != null ? Long.valueOf(watchHistory.getLastEngagementTimeUtcMillis()) : null;
                WatchItem.WatchHistory watchHistory2 = ((Episode) t).getWatchHistory();
                return d76.b(lValueOf, watchHistory2 != null ? Long.valueOf(watchHistory2.getLastEngagementTimeUtcMillis()) : null);
            }
        }, arrayList2));
        if (episode2 == null) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((Episode) listIterator.previous()).isWatched()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(iNextIndex);
            Episode episode3 = null;
            if (iNextIndex == -1 || iNextIndex + 1 >= arrayList.size()) {
                numValueOf = null;
            }
            episode2 = numValueOf != null ? (Episode) ic0.W(numValueOf.intValue() + 1, arrayList) : null;
            if (episode2 == null) {
                Iterator it = listO0.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Season) next).getNumber() == 0);
                Season season2 = (Season) next;
                if (season2 != null && (episodes = season2.getEpisodes()) != null) {
                    episode3 = (Episode) ic0.V(ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.models.TvShow$special$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    }, episodes));
                }
                return episode3 == null ? (Episode) ic0.V(arrayList) : episode3;
            }
        }
        return episode2;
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

    public final Episode getLastPlayedEpisode() {
        return this.lastPlayedEpisode;
    }

    public final String getLastPlayedEpisodeId() {
        return this.lastPlayedEpisodeId;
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

    public final List<Season> getSeasons() {
        return this.seasons;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrailer() {
        return this.trailer;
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
        int i = cd2.i(this.recommendations, cd2.i(this.cast, cd2.i(this.directors, cd2.i(this.genres, cd2.i(this.seasons, (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31, 31), 31), 31), 31), 31);
        Calendar calendar = this.released;
        int iHashCode7 = (Boolean.hashCode(isFavorite()) + ((i + (calendar != null ? calendar.hashCode() : 0)) * 31)) * 31;
        Long l = this.favoritedAtMillis;
        int iG = cd2.g((iHashCode7 + (l != null ? l.hashCode() : 0)) * 31, 31, this.isWatching);
        Long l2 = this.lastPlayedAtMillis;
        int iHashCode8 = (iG + (l2 != null ? l2.hashCode() : 0)) * 31;
        String str7 = this.lastPlayedEpisodeId;
        return ((iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    @Override // com.streamflixreborn.streamflix.models.Show
    public boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isSame(TvShow tvShow) {
        xv1.f(tvShow, "tvShow");
        return isFavorite() == tvShow.isFavorite() && xv1.a(this.favoritedAtMillis, tvShow.favoritedAtMillis) && this.isWatching == tvShow.isWatching && xv1.a(this.lastPlayedAtMillis, tvShow.lastPlayedAtMillis) && xv1.a(this.lastPlayedEpisodeId, tvShow.lastPlayedEpisodeId);
    }

    public final boolean isWatching() {
        return this.isWatching;
    }

    public final TvShow merge(TvShow tvShow) {
        xv1.f(tvShow, "tvShow");
        setFavorite(tvShow.isFavorite());
        this.favoritedAtMillis = tvShow.favoritedAtMillis;
        this.isWatching = tvShow.isWatching;
        this.lastPlayedAtMillis = tvShow.lastPlayedAtMillis;
        this.lastPlayedEpisodeId = tvShow.lastPlayedEpisodeId;
        this.lastPlayedEpisode = tvShow.lastPlayedEpisode;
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

    public final void setLastPlayedEpisode(Episode episode) {
        this.lastPlayedEpisode = episode;
    }

    public final void setLastPlayedEpisodeId(String str) {
        this.lastPlayedEpisodeId = str;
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

    public final void setWatching(boolean z) {
        this.isWatching = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TvShow(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, String str10, List<Season> list, List<Genre> list2, List<People> list3, List<People> list4, List<? extends Show> list5, boolean z) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "title");
        xv1.f(list, "seasons");
        xv1.f(list2, "genres");
        xv1.f(list3, "directors");
        xv1.f(list4, "cast");
        xv1.f(list5, "recommendations");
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
        this.seasons = list;
        this.genres = list2;
        this.directors = list3;
        this.cast = list4;
        this.recommendations = list5;
        this.isFavorite = z;
        this.released = str4 != null ? ExtensionsKt.toCalendar(str4) : null;
        this.isWatching = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TvShow(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Double d, String str7, String str8, String str9, String str10, List list, List list2, List list3, List list4, List list5, boolean z, int i, tp0 tp0Var) {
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
        List list6 = j21.R;
        this(str11, str12, str13, str14, num2, str15, str16, d2, str17, str18, str19, str20, i2 != 0 ? list6 : list, (i & 8192) != 0 ? list6 : list2, (i & 16384) != 0 ? list6 : list3, (i & 32768) != 0 ? list6 : list4, (i & 65536) == 0 ? list5 : list6, (i & 131072) != 0 ? false : z);
    }
}
