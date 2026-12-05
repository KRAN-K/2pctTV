package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.cd2;
import defpackage.j21;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Season implements AppAdapter.Item {
    private List<Episode> episodes;
    private String id;
    public AppAdapter.Type itemType;
    private int number;
    private String poster;
    private String title;
    private TvShow tvShow;

    public Season() {
        this(null, 0, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Season copy$default(Season season, String str, int i, String str2, String str3, TvShow tvShow, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = season.id;
        }
        if ((i2 & 2) != 0) {
            i = season.number;
        }
        if ((i2 & 4) != 0) {
            str2 = season.title;
        }
        if ((i2 & 8) != 0) {
            str3 = season.poster;
        }
        if ((i2 & 16) != 0) {
            tvShow = season.tvShow;
        }
        if ((i2 & 32) != 0) {
            list = season.episodes;
        }
        TvShow tvShow2 = tvShow;
        List list2 = list;
        return season.copy(str, i, str2, str3, tvShow2, list2);
    }

    public final Season copy(String str, int i, String str2, String str3, TvShow tvShow, List<Episode> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(list, "episodes");
        return new Season(str, i, str2, str3, tvShow, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Season.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Season");
        Season season = (Season) obj;
        return xv1.a(this.id, season.id) && this.number == season.number && xv1.a(this.title, season.title) && xv1.a(this.poster, season.poster) && xv1.a(this.tvShow, season.tvShow) && xv1.a(this.episodes, season.episodes) && this.itemType != null && season.itemType != null && getItemType() == season.getItemType();
    }

    public final List<Episode> getEpisodes() {
        return this.episodes;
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

    public final String getPoster() {
        return this.poster;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TvShow getTvShow() {
        return this.tvShow;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.number) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.poster;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        TvShow tvShow = this.tvShow;
        return cd2.i(this.episodes, (iHashCode3 + (tvShow != null ? tvShow.hashCode() : 0)) * 31, 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    public final void setEpisodes(List<Episode> list) {
        xv1.f(list, "<set-?>");
        this.episodes = list;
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

    public final void setPoster(String str) {
        this.poster = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTvShow(TvShow tvShow) {
        this.tvShow = tvShow;
    }

    public Season(String str, int i, String str2, String str3, TvShow tvShow, List<Episode> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(list, "episodes");
        this.id = str;
        this.number = i;
        this.title = str2;
        this.poster = str3;
        this.tvShow = tvShow;
        this.episodes = list;
    }

    public /* synthetic */ Season(String str, int i, String str2, String str3, TvShow tvShow, List list, int i2, tp0 tp0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : tvShow, (i2 & 32) != 0 ? j21.R : list);
    }
}
