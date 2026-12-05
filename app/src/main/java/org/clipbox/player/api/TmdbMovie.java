package org.clipbox.player.api;

import androidx.annotation.Keep;
import defpackage.c24;
import defpackage.cd2;
import defpackage.j21;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.u95;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class TmdbMovie {
    private final boolean adult;
    private final String backdropPath;
    private final List<Integer> genreIds;
    private final int id;
    private final String mediaType;
    private final String originalLanguage;
    private final String originalTitle;
    private final String overview;
    private final String posterPath;
    private final String releaseDate;
    private final String title;
    private final double voteAverage;
    private final int voteCount;

    public TmdbMovie(int i, String str, String str2, String str3, String str4, String str5, double d, String str6, List<Integer> list, int i2, boolean z, String str7, String str8) {
        xv1.f(str, "title");
        xv1.f(str4, "overview");
        xv1.f(str5, "releaseDate");
        xv1.f(str6, "mediaType");
        xv1.f(list, "genreIds");
        xv1.f(str7, "originalLanguage");
        xv1.f(str8, "originalTitle");
        this.id = i;
        this.title = str;
        this.posterPath = str2;
        this.backdropPath = str3;
        this.overview = str4;
        this.releaseDate = str5;
        this.voteAverage = d;
        this.mediaType = str6;
        this.genreIds = list;
        this.voteCount = i2;
        this.adult = z;
        this.originalLanguage = str7;
        this.originalTitle = str8;
    }

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.voteCount;
    }

    public final boolean component11() {
        return this.adult;
    }

    public final String component12() {
        return this.originalLanguage;
    }

    public final String component13() {
        return this.originalTitle;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.posterPath;
    }

    public final String component4() {
        return this.backdropPath;
    }

    public final String component5() {
        return this.overview;
    }

    public final String component6() {
        return this.releaseDate;
    }

    public final double component7() {
        return this.voteAverage;
    }

    public final String component8() {
        return this.mediaType;
    }

    public final List<Integer> component9() {
        return this.genreIds;
    }

    public final TmdbMovie copy(int i, String str, String str2, String str3, String str4, String str5, double d, String str6, List<Integer> list, int i2, boolean z, String str7, String str8) {
        xv1.f(str, "title");
        xv1.f(str4, "overview");
        xv1.f(str5, "releaseDate");
        xv1.f(str6, "mediaType");
        xv1.f(list, "genreIds");
        xv1.f(str7, "originalLanguage");
        xv1.f(str8, "originalTitle");
        return new TmdbMovie(i, str, str2, str3, str4, str5, d, str6, list, i2, z, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TmdbMovie)) {
            return false;
        }
        TmdbMovie tmdbMovie = (TmdbMovie) obj;
        return this.id == tmdbMovie.id && xv1.a(this.title, tmdbMovie.title) && xv1.a(this.posterPath, tmdbMovie.posterPath) && xv1.a(this.backdropPath, tmdbMovie.backdropPath) && xv1.a(this.overview, tmdbMovie.overview) && xv1.a(this.releaseDate, tmdbMovie.releaseDate) && Double.compare(this.voteAverage, tmdbMovie.voteAverage) == 0 && xv1.a(this.mediaType, tmdbMovie.mediaType) && xv1.a(this.genreIds, tmdbMovie.genreIds) && this.voteCount == tmdbMovie.voteCount && this.adult == tmdbMovie.adult && xv1.a(this.originalLanguage, tmdbMovie.originalLanguage) && xv1.a(this.originalTitle, tmdbMovie.originalTitle);
    }

    public final boolean getAdult() {
        return this.adult;
    }

    public final String getBackdropHeroUrl() {
        return TmdbImages.INSTANCE.url(this.backdropPath, "w1280");
    }

    public final String getBackdropPath() {
        return this.backdropPath;
    }

    public final String getBackdropUrl() {
        return TmdbImages.INSTANCE.url(this.backdropPath, "w780");
    }

    public final List<Integer> getGenreIds() {
        return this.genreIds;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMediaType() {
        return this.mediaType;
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

    public final String getPosterPath() {
        return this.posterPath;
    }

    public final String getPosterUrl() {
        return TmdbImages.INSTANCE.url(this.posterPath, "w342");
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final double getVoteAverage() {
        return this.voteAverage;
    }

    public final int getVoteCount() {
        return this.voteCount;
    }

    public final String getYear() {
        return c24.m0(4, this.releaseDate);
    }

    public int hashCode() {
        int iC = sc0.c(Integer.hashCode(this.id) * 31, 31, this.title);
        String str = this.posterPath;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backdropPath;
        return this.originalTitle.hashCode() + sc0.c(cd2.g(cd2.e(this.voteCount, cd2.i(this.genreIds, sc0.c(t00.b(this.voteAverage, sc0.c(sc0.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.overview), 31, this.releaseDate), 31), 31, this.mediaType), 31), 31), 31, this.adult), 31, this.originalLanguage);
    }

    public String toString() {
        int i = this.id;
        String str = this.title;
        String str2 = this.posterPath;
        String str3 = this.backdropPath;
        String str4 = this.overview;
        String str5 = this.releaseDate;
        double d = this.voteAverage;
        String str6 = this.mediaType;
        List<Integer> list = this.genreIds;
        int i2 = this.voteCount;
        boolean z = this.adult;
        String str7 = this.originalLanguage;
        String str8 = this.originalTitle;
        StringBuilder sbH = u95.h("TmdbMovie(id=", ", title=", str, ", posterPath=", i);
        sc0.u(sbH, str2, ", backdropPath=", str3, ", overview=");
        sc0.u(sbH, str4, ", releaseDate=", str5, ", voteAverage=");
        sbH.append(d);
        sbH.append(", mediaType=");
        sbH.append(str6);
        sbH.append(", genreIds=");
        sbH.append(list);
        sbH.append(", voteCount=");
        sbH.append(i2);
        sbH.append(", adult=");
        sbH.append(z);
        sbH.append(", originalLanguage=");
        sbH.append(str7);
        sbH.append(", originalTitle=");
        sbH.append(str8);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ TmdbMovie(int i, String str, String str2, String str3, String str4, String str5, double d, String str6, List list, int i2, boolean z, String str7, String str8, int i3, tp0 tp0Var) {
        this(i, str, str2, str3, str4, str5, d, str6, (i3 & 256) != 0 ? j21.R : list, (i3 & 512) != 0 ? 0 : i2, (i3 & 1024) != 0 ? false : z, (i3 & 2048) != 0 ? "" : str7, (i3 & 4096) != 0 ? "" : str8);
    }
}
