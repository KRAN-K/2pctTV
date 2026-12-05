package com.streamflixreborn.streamflix.models.doramasflix;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.cd2;
import defpackage.j21;
import defpackage.ls3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Show {
    private final List<Genre> genres;

    @ls3("_id")
    private final String id;
    private final String name;

    @ls3("name_es")
    private final String nameEs;
    private final String overview;
    private final String poster;

    @ls3("poster_path")
    private final String posterPath;
    private final String slug;

    @ls3("__typename")
    private final String typename;

    public Show(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<Genre> list, String str8) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(str4, "slug");
        xv1.f(list, "genres");
        xv1.f(str8, "typename");
        this.id = str;
        this.name = str2;
        this.nameEs = str3;
        this.slug = str4;
        this.overview = str5;
        this.posterPath = str6;
        this.poster = str7;
        this.genres = list;
        this.typename = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Show copy$default(Show show, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = show.id;
        }
        if ((i & 2) != 0) {
            str2 = show.name;
        }
        if ((i & 4) != 0) {
            str3 = show.nameEs;
        }
        if ((i & 8) != 0) {
            str4 = show.slug;
        }
        if ((i & 16) != 0) {
            str5 = show.overview;
        }
        if ((i & 32) != 0) {
            str6 = show.posterPath;
        }
        if ((i & 64) != 0) {
            str7 = show.poster;
        }
        if ((i & 128) != 0) {
            list = show.genres;
        }
        if ((i & 256) != 0) {
            str8 = show.typename;
        }
        List list2 = list;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return show.copy(str, str2, str13, str4, str12, str10, str11, list2, str9);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.nameEs;
    }

    public final String component4() {
        return this.slug;
    }

    public final String component5() {
        return this.overview;
    }

    public final String component6() {
        return this.posterPath;
    }

    public final String component7() {
        return this.poster;
    }

    public final List<Genre> component8() {
        return this.genres;
    }

    public final String component9() {
        return this.typename;
    }

    public final Show copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<Genre> list, String str8) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(str4, "slug");
        xv1.f(list, "genres");
        xv1.f(str8, "typename");
        return new Show(str, str2, str3, str4, str5, str6, str7, list, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Show)) {
            return false;
        }
        Show show = (Show) obj;
        return xv1.a(this.id, show.id) && xv1.a(this.name, show.name) && xv1.a(this.nameEs, show.nameEs) && xv1.a(this.slug, show.slug) && xv1.a(this.overview, show.overview) && xv1.a(this.posterPath, show.posterPath) && xv1.a(this.poster, show.poster) && xv1.a(this.genres, show.genres) && xv1.a(this.typename, show.typename);
    }

    public final List<Genre> getGenres() {
        return this.genres;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEs() {
        return this.nameEs;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getPosterPath() {
        return this.posterPath;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getTypename() {
        return this.typename;
    }

    public int hashCode() {
        int iC = sc0.c(this.id.hashCode() * 31, 31, this.name);
        String str = this.nameEs;
        int iC2 = sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug);
        String str2 = this.overview;
        int iHashCode = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.posterPath;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.poster;
        return this.typename.hashCode() + cd2.i(this.genres, (iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.nameEs;
        String str4 = this.slug;
        String str5 = this.overview;
        String str6 = this.posterPath;
        String str7 = this.poster;
        List<Genre> list = this.genres;
        String str8 = this.typename;
        StringBuilder sbT = t00.t("Show(id=", str, ", name=", str2, ", nameEs=");
        sc0.u(sbT, str3, ", slug=", str4, ", overview=");
        sc0.u(sbT, str5, ", posterPath=", str6, ", poster=");
        sbT.append(str7);
        sbT.append(", genres=");
        sbT.append(list);
        sbT.append(", typename=");
        return sc0.i(sbT, str8, ")");
    }

    public /* synthetic */ Show(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, String str8, int i, tp0 tp0Var) {
        this(str, str2, (i & 4) != 0 ? null : str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? j21.R : list, str8);
    }
}
