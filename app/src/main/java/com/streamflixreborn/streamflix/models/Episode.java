package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.utils.ExtensionsKt;
import defpackage.tp0;
import defpackage.xv1;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Episode implements WatchItem, AppAdapter.Item {
    private String id;
    private boolean isWatched;
    public AppAdapter.Type itemType;
    private int number;
    private String overview;
    private String poster;
    private Calendar released;
    private Season season;
    private String title;
    private TvShow tvShow;
    private WatchItem.WatchHistory watchHistory;
    private Calendar watchedDate;

    public Episode() {
        this(null, 0, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ Episode copy$default(Episode episode, String str, int i, String str2, String str3, String str4, String str5, TvShow tvShow, Season season, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = episode.id;
        }
        if ((i2 & 2) != 0) {
            i = episode.number;
        }
        if ((i2 & 4) != 0) {
            str2 = episode.title;
        }
        if ((i2 & 8) != 0) {
            str3 = episode.overview;
        }
        if ((i2 & 16) != 0) {
            Calendar calendar = episode.released;
            str4 = calendar != null ? ExtensionsKt.format(calendar, "yyyy-MM-dd") : null;
        }
        if ((i2 & 32) != 0) {
            str5 = episode.poster;
        }
        if ((i2 & 64) != 0) {
            tvShow = episode.tvShow;
        }
        if ((i2 & 128) != 0) {
            season = episode.season;
        }
        TvShow tvShow2 = tvShow;
        Season season2 = season;
        return episode.copy(str, i, str2, str3, str4, str5, tvShow2, season2);
    }

    public final Episode copy(String str, int i, String str2, String str3, String str4, String str5, TvShow tvShow, Season season) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        return new Episode(str, i, str2, str4, str5, str3, tvShow, season);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Episode.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Episode");
        Episode episode = (Episode) obj;
        return xv1.a(this.id, episode.id) && this.number == episode.number && xv1.a(this.title, episode.title) && xv1.a(this.poster, episode.poster) && xv1.a(this.tvShow, episode.tvShow) && xv1.a(this.season, episode.season) && xv1.a(this.released, episode.released) && xv1.a(this.overview, episode.overview) && isWatched() == episode.isWatched() && xv1.a(getWatchedDate(), episode.getWatchedDate()) && xv1.a(getWatchHistory(), episode.getWatchHistory()) && this.itemType != null && episode.itemType != null && getItemType() == episode.getItemType();
    }

    public final String getId() {
        return this.id;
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

    public final int getNumber() {
        return this.number;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final Calendar getReleased() {
        return this.released;
    }

    public final Season getSeason() {
        return this.season;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TvShow getTvShow() {
        return this.tvShow;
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
        int iHashCode = ((this.id.hashCode() * 31) + this.number) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.poster;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        TvShow tvShow = this.tvShow;
        int iHashCode4 = (iHashCode3 + (tvShow != null ? tvShow.hashCode() : 0)) * 31;
        Season season = this.season;
        int iHashCode5 = (iHashCode4 + (season != null ? season.hashCode() : 0)) * 31;
        Calendar calendar = this.released;
        int iHashCode6 = (iHashCode5 + (calendar != null ? calendar.hashCode() : 0)) * 31;
        String str3 = this.overview;
        int iHashCode7 = (Boolean.hashCode(isWatched()) + ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31;
        Calendar watchedDate = getWatchedDate();
        int iHashCode8 = (iHashCode7 + (watchedDate != null ? watchedDate.hashCode() : 0)) * 31;
        WatchItem.WatchHistory watchHistory = getWatchHistory();
        return ((iHashCode8 + (watchHistory != null ? watchHistory.hashCode() : 0)) * 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    public final boolean isSame(Episode episode) {
        xv1.f(episode, "episode");
        return isWatched() == episode.isWatched() && xv1.a(getWatchedDate(), episode.getWatchedDate()) && xv1.a(getWatchHistory(), episode.getWatchHistory());
    }

    @Override // com.streamflixreborn.streamflix.models.WatchItem
    public boolean isWatched() {
        return this.isWatched;
    }

    public final Episode merge(Episode episode) {
        xv1.f(episode, "episode");
        setWatched(episode.isWatched());
        setWatchedDate(episode.getWatchedDate());
        setWatchHistory(episode.getWatchHistory());
        return this;
    }

    public final void setId(String str) {
        xv1.f(str, "<set-?>");
        this.id = str;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public final void setNumber(int i) {
        this.number = i;
    }

    public final void setOverview(String str) {
        this.overview = str;
    }

    public final void setPoster(String str) {
        this.poster = str;
    }

    public final void setReleased(Calendar calendar) {
        this.released = calendar;
    }

    public final void setSeason(Season season) {
        this.season = season;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTvShow(TvShow tvShow) {
        this.tvShow = tvShow;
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

    public Episode(String str, int i, String str2, String str3, String str4, String str5, TvShow tvShow, Season season) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        this.id = str;
        this.number = i;
        this.title = str2;
        this.poster = str4;
        this.overview = str5;
        this.tvShow = tvShow;
        this.season = season;
        this.released = str3 != null ? ExtensionsKt.toCalendar(str3) : null;
    }

    public /* synthetic */ Episode(String str, int i, String str2, String str3, String str4, String str5, TvShow tvShow, Season season, int i2, tp0 tp0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : tvShow, (i2 & 128) != 0 ? null : season);
    }
}
