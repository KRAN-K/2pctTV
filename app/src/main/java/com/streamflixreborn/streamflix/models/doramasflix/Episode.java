package com.streamflixreborn.streamflix.models.doramasflix;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.ls3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Episode {

    @ls3("episode_number")
    private final Integer episodeNumber;

    @ls3("_id")
    private final String id;
    private final String name;

    @ls3("season_number")
    private final Integer seasonNumber;
    private final String slug;

    @ls3("still_path")
    private final String stillPath;

    public Episode(String str, String str2, String str3, Integer num, Integer num2, String str4) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str3, "slug");
        this.id = str;
        this.name = str2;
        this.slug = str3;
        this.episodeNumber = num;
        this.seasonNumber = num2;
        this.stillPath = str4;
    }

    public static /* synthetic */ Episode copy$default(Episode episode, String str, String str2, String str3, Integer num, Integer num2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = episode.id;
        }
        if ((i & 2) != 0) {
            str2 = episode.name;
        }
        if ((i & 4) != 0) {
            str3 = episode.slug;
        }
        if ((i & 8) != 0) {
            num = episode.episodeNumber;
        }
        if ((i & 16) != 0) {
            num2 = episode.seasonNumber;
        }
        if ((i & 32) != 0) {
            str4 = episode.stillPath;
        }
        Integer num3 = num2;
        String str5 = str4;
        return episode.copy(str, str2, str3, num, num3, str5);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.slug;
    }

    public final Integer component4() {
        return this.episodeNumber;
    }

    public final Integer component5() {
        return this.seasonNumber;
    }

    public final String component6() {
        return this.stillPath;
    }

    public final Episode copy(String str, String str2, String str3, Integer num, Integer num2, String str4) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str3, "slug");
        return new Episode(str, str2, str3, num, num2, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Episode)) {
            return false;
        }
        Episode episode = (Episode) obj;
        return xv1.a(this.id, episode.id) && xv1.a(this.name, episode.name) && xv1.a(this.slug, episode.slug) && xv1.a(this.episodeNumber, episode.episodeNumber) && xv1.a(this.seasonNumber, episode.seasonNumber) && xv1.a(this.stillPath, episode.stillPath);
    }

    public final Integer getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSeasonNumber() {
        return this.seasonNumber;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getStillPath() {
        return this.stillPath;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.name;
        int iC = sc0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug);
        Integer num = this.episodeNumber;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.seasonNumber;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.stillPath;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.slug;
        Integer num = this.episodeNumber;
        Integer num2 = this.seasonNumber;
        String str4 = this.stillPath;
        StringBuilder sbT = t00.t("Episode(id=", str, ", name=", str2, ", slug=");
        sbT.append(str3);
        sbT.append(", episodeNumber=");
        sbT.append(num);
        sbT.append(", seasonNumber=");
        sbT.append(num2);
        sbT.append(", stillPath=");
        sbT.append(str4);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ Episode(String str, String str2, String str3, Integer num, Integer num2, String str4, int i, tp0 tp0Var) {
        this(str, str2, str3, num, num2, (i & 32) != 0 ? null : str4);
    }
}
