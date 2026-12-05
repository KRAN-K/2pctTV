package org.clipbox.player.api;

import androidx.annotation.Keep;
import defpackage.cd2;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class TmdbDetail {
    private final List<CastMember> cast;
    private final String certification;
    private final List<String> genres;
    private final String imdbId;
    private final TmdbMovie movie;
    private final int runtime;
    private final Integer seasons;
    private final String tagline;
    private final boolean unreleased;

    public TmdbDetail(TmdbMovie tmdbMovie, String str, int i, List<String> list, String str2, Integer num, List<CastMember> list2, String str3, boolean z) {
        xv1.f(tmdbMovie, "movie");
        xv1.f(str, "tagline");
        xv1.f(list, "genres");
        xv1.f(list2, "cast");
        this.movie = tmdbMovie;
        this.tagline = str;
        this.runtime = i;
        this.genres = list;
        this.imdbId = str2;
        this.seasons = num;
        this.cast = list2;
        this.certification = str3;
        this.unreleased = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TmdbDetail copy$default(TmdbDetail tmdbDetail, TmdbMovie tmdbMovie, String str, int i, List list, String str2, Integer num, List list2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tmdbMovie = tmdbDetail.movie;
        }
        if ((i2 & 2) != 0) {
            str = tmdbDetail.tagline;
        }
        if ((i2 & 4) != 0) {
            i = tmdbDetail.runtime;
        }
        if ((i2 & 8) != 0) {
            list = tmdbDetail.genres;
        }
        if ((i2 & 16) != 0) {
            str2 = tmdbDetail.imdbId;
        }
        if ((i2 & 32) != 0) {
            num = tmdbDetail.seasons;
        }
        if ((i2 & 64) != 0) {
            list2 = tmdbDetail.cast;
        }
        if ((i2 & 128) != 0) {
            str3 = tmdbDetail.certification;
        }
        if ((i2 & 256) != 0) {
            z = tmdbDetail.unreleased;
        }
        String str4 = str3;
        boolean z2 = z;
        Integer num2 = num;
        List list3 = list2;
        String str5 = str2;
        int i3 = i;
        return tmdbDetail.copy(tmdbMovie, str, i3, list, str5, num2, list3, str4, z2);
    }

    public final TmdbMovie component1() {
        return this.movie;
    }

    public final String component2() {
        return this.tagline;
    }

    public final int component3() {
        return this.runtime;
    }

    public final List<String> component4() {
        return this.genres;
    }

    public final String component5() {
        return this.imdbId;
    }

    public final Integer component6() {
        return this.seasons;
    }

    public final List<CastMember> component7() {
        return this.cast;
    }

    public final String component8() {
        return this.certification;
    }

    public final boolean component9() {
        return this.unreleased;
    }

    public final TmdbDetail copy(TmdbMovie tmdbMovie, String str, int i, List<String> list, String str2, Integer num, List<CastMember> list2, String str3, boolean z) {
        xv1.f(tmdbMovie, "movie");
        xv1.f(str, "tagline");
        xv1.f(list, "genres");
        xv1.f(list2, "cast");
        return new TmdbDetail(tmdbMovie, str, i, list, str2, num, list2, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TmdbDetail)) {
            return false;
        }
        TmdbDetail tmdbDetail = (TmdbDetail) obj;
        return xv1.a(this.movie, tmdbDetail.movie) && xv1.a(this.tagline, tmdbDetail.tagline) && this.runtime == tmdbDetail.runtime && xv1.a(this.genres, tmdbDetail.genres) && xv1.a(this.imdbId, tmdbDetail.imdbId) && xv1.a(this.seasons, tmdbDetail.seasons) && xv1.a(this.cast, tmdbDetail.cast) && xv1.a(this.certification, tmdbDetail.certification) && this.unreleased == tmdbDetail.unreleased;
    }

    public final List<CastMember> getCast() {
        return this.cast;
    }

    public final String getCertification() {
        return this.certification;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final String getImdbId() {
        return this.imdbId;
    }

    public final TmdbMovie getMovie() {
        return this.movie;
    }

    public final int getRuntime() {
        return this.runtime;
    }

    public final Integer getSeasons() {
        return this.seasons;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final boolean getUnreleased() {
        return this.unreleased;
    }

    public int hashCode() {
        int i = cd2.i(this.genres, cd2.e(this.runtime, sc0.c(this.movie.hashCode() * 31, 31, this.tagline), 31), 31);
        String str = this.imdbId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.seasons;
        int i2 = cd2.i(this.cast, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.certification;
        return Boolean.hashCode(this.unreleased) + ((i2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        TmdbMovie tmdbMovie = this.movie;
        String str = this.tagline;
        int i = this.runtime;
        List<String> list = this.genres;
        String str2 = this.imdbId;
        Integer num = this.seasons;
        List<CastMember> list2 = this.cast;
        String str3 = this.certification;
        boolean z = this.unreleased;
        StringBuilder sb = new StringBuilder("TmdbDetail(movie=");
        sb.append(tmdbMovie);
        sb.append(", tagline=");
        sb.append(str);
        sb.append(", runtime=");
        sb.append(i);
        sb.append(", genres=");
        sb.append(list);
        sb.append(", imdbId=");
        sb.append(str2);
        sb.append(", seasons=");
        sb.append(num);
        sb.append(", cast=");
        sb.append(list2);
        sb.append(", certification=");
        sb.append(str3);
        sb.append(", unreleased=");
        return t00.q(")", sb, z);
    }

    public /* synthetic */ TmdbDetail(TmdbMovie tmdbMovie, String str, int i, List list, String str2, Integer num, List list2, String str3, boolean z, int i2, tp0 tp0Var) {
        this(tmdbMovie, str, i, list, str2, num, list2, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? false : z);
    }
}
