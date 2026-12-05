package org.clipbox.player.scraper;

import androidx.annotation.Keep;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tw1;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class MovieInfo {
    private final Integer episode;
    private final String imdbId;
    private final boolean isAnime;
    private final String originalLanguage;
    private final Integer runtimeMinutes;
    private final Integer season;
    private final String title;
    private final String tmdbId;
    private final String type;
    private final String year;

    public MovieInfo(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, boolean z) {
        xv1.f(str, "title");
        xv1.f(str3, "type");
        this.title = str;
        this.year = str2;
        this.type = str3;
        this.imdbId = str4;
        this.tmdbId = str5;
        this.season = num;
        this.episode = num2;
        this.runtimeMinutes = num3;
        this.originalLanguage = str6;
        this.isAnime = z;
    }

    public static /* synthetic */ MovieInfo copy$default(MovieInfo movieInfo, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = movieInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = movieInfo.year;
        }
        if ((i & 4) != 0) {
            str3 = movieInfo.type;
        }
        if ((i & 8) != 0) {
            str4 = movieInfo.imdbId;
        }
        if ((i & 16) != 0) {
            str5 = movieInfo.tmdbId;
        }
        if ((i & 32) != 0) {
            num = movieInfo.season;
        }
        if ((i & 64) != 0) {
            num2 = movieInfo.episode;
        }
        if ((i & 128) != 0) {
            num3 = movieInfo.runtimeMinutes;
        }
        if ((i & 256) != 0) {
            str6 = movieInfo.originalLanguage;
        }
        if ((i & 512) != 0) {
            z = movieInfo.isAnime;
        }
        String str7 = str6;
        boolean z2 = z;
        Integer num4 = num2;
        Integer num5 = num3;
        String str8 = str5;
        Integer num6 = num;
        return movieInfo.copy(str, str2, str3, str4, str8, num6, num4, num5, str7, z2);
    }

    public final String component1() {
        return this.title;
    }

    public final boolean component10() {
        return this.isAnime;
    }

    public final String component2() {
        return this.year;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.imdbId;
    }

    public final String component5() {
        return this.tmdbId;
    }

    public final Integer component6() {
        return this.season;
    }

    public final Integer component7() {
        return this.episode;
    }

    public final Integer component8() {
        return this.runtimeMinutes;
    }

    public final String component9() {
        return this.originalLanguage;
    }

    public final MovieInfo copy(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, boolean z) {
        xv1.f(str, "title");
        xv1.f(str3, "type");
        return new MovieInfo(str, str2, str3, str4, str5, num, num2, num3, str6, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieInfo)) {
            return false;
        }
        MovieInfo movieInfo = (MovieInfo) obj;
        return xv1.a(this.title, movieInfo.title) && xv1.a(this.year, movieInfo.year) && xv1.a(this.type, movieInfo.type) && xv1.a(this.imdbId, movieInfo.imdbId) && xv1.a(this.tmdbId, movieInfo.tmdbId) && xv1.a(this.season, movieInfo.season) && xv1.a(this.episode, movieInfo.episode) && xv1.a(this.runtimeMinutes, movieInfo.runtimeMinutes) && xv1.a(this.originalLanguage, movieInfo.originalLanguage) && this.isAnime == movieInfo.isAnime;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final String getImdbId() {
        return this.imdbId;
    }

    public final String getOriginalLanguage() {
        return this.originalLanguage;
    }

    public final Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

    public final Integer getSeason() {
        return this.season;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTmdbId() {
        return this.tmdbId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getYear() {
        return this.year;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.year;
        int iC = sc0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.type);
        String str2 = this.imdbId;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tmdbId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.season;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.episode;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.runtimeMinutes;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.originalLanguage;
        return Boolean.hashCode(this.isAnime) + ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final boolean isAnime() {
        return this.isAnime;
    }

    public final tw1 toJson() {
        tw1 tw1Var = new tw1();
        tw1Var.y(this.title, "title");
        String str = this.year;
        if (str != null) {
            tw1Var.y(str, TMDb3.Params.Key.YEAR);
        }
        tw1Var.y(this.type, "type");
        String str2 = this.imdbId;
        if (str2 != null) {
            tw1Var.y(str2, "imdb_id");
        }
        String str3 = this.tmdbId;
        if (str3 != null) {
            tw1Var.y(str3, "tmdb_id");
        }
        Integer num = this.season;
        if (num != null) {
            tw1Var.y(Integer.valueOf(num.intValue()), "season");
        }
        Integer num2 = this.episode;
        if (num2 != null) {
            tw1Var.y(Integer.valueOf(num2.intValue()), "episode");
        }
        Integer num3 = this.runtimeMinutes;
        if (num3 != null) {
            tw1Var.y(Integer.valueOf(num3.intValue()), "runtime");
        }
        String str4 = this.originalLanguage;
        if (str4 != null) {
            tw1Var.y(str4, "original_language");
        }
        if (this.isAnime) {
            tw1Var.z("is_anime", true);
        }
        return tw1Var;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.year;
        String str3 = this.type;
        String str4 = this.imdbId;
        String str5 = this.tmdbId;
        Integer num = this.season;
        Integer num2 = this.episode;
        Integer num3 = this.runtimeMinutes;
        String str6 = this.originalLanguage;
        boolean z = this.isAnime;
        StringBuilder sbT = t00.t("MovieInfo(title=", str, ", year=", str2, ", type=");
        sc0.u(sbT, str3, ", imdbId=", str4, ", tmdbId=");
        sbT.append(str5);
        sbT.append(", season=");
        sbT.append(num);
        sbT.append(", episode=");
        sbT.append(num2);
        sbT.append(", runtimeMinutes=");
        sbT.append(num3);
        sbT.append(", originalLanguage=");
        sbT.append(str6);
        sbT.append(", isAnime=");
        sbT.append(z);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ MovieInfo(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, boolean z, int i, tp0 tp0Var) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? "movie" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? false : z);
    }
}
