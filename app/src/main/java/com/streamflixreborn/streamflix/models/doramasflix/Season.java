package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.cd2;
import defpackage.ls3;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Season {

    @ls3("poster_path")
    private final String posterPath;

    @ls3("season_number")
    private final int seasonNumber;
    private final String slug;

    public Season(String str, int i, String str2) {
        xv1.f(str, "slug");
        this.slug = str;
        this.seasonNumber = i;
        this.posterPath = str2;
    }

    public static /* synthetic */ Season copy$default(Season season, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = season.slug;
        }
        if ((i2 & 2) != 0) {
            i = season.seasonNumber;
        }
        if ((i2 & 4) != 0) {
            str2 = season.posterPath;
        }
        return season.copy(str, i, str2);
    }

    public final String component1() {
        return this.slug;
    }

    public final int component2() {
        return this.seasonNumber;
    }

    public final String component3() {
        return this.posterPath;
    }

    public final Season copy(String str, int i, String str2) {
        xv1.f(str, "slug");
        return new Season(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Season)) {
            return false;
        }
        Season season = (Season) obj;
        return xv1.a(this.slug, season.slug) && this.seasonNumber == season.seasonNumber && xv1.a(this.posterPath, season.posterPath);
    }

    public final String getPosterPath() {
        return this.posterPath;
    }

    public final int getSeasonNumber() {
        return this.seasonNumber;
    }

    public final String getSlug() {
        return this.slug;
    }

    public int hashCode() {
        int iE = cd2.e(this.seasonNumber, this.slug.hashCode() * 31, 31);
        String str = this.posterPath;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.slug;
        int i = this.seasonNumber;
        return sc0.i(sc0.m("Season(slug=", str, ", seasonNumber=", ", posterPath=", i), this.posterPath, ")");
    }

    public /* synthetic */ Season(String str, int i, String str2, int i2, tp0 tp0Var) {
        this(str, i, (i2 & 4) != 0 ? null : str2);
    }
}
