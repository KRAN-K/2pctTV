package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.cd2;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Genre {
    private final String name;
    private final String slug;

    /* JADX WARN: Multi-variable type inference failed */
    public Genre() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Genre copy$default(Genre genre, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genre.name;
        }
        if ((i & 2) != 0) {
            str2 = genre.slug;
        }
        return genre.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.slug;
    }

    public final Genre copy(String str, String str2) {
        return new Genre(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Genre)) {
            return false;
        }
        Genre genre = (Genre) obj;
        return xv1.a(this.name, genre.name) && xv1.a(this.slug, genre.slug);
    }

    public final String getName() {
        return this.name;
    }

    public final String getSlug() {
        return this.slug;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.slug;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return cd2.B("Genre(name=", this.name, ", slug=", this.slug, ")");
    }

    public Genre(String str, String str2) {
        this.name = str;
        this.slug = str2;
    }

    public /* synthetic */ Genre(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
