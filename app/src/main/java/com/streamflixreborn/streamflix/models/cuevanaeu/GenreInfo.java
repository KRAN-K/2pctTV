package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.cd2;
import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class GenreInfo {
    public static final Companion Companion = new Companion(null);
    private String name;
    private String slug;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return GenreInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenreInfo() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GenreInfo copy$default(GenreInfo genreInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genreInfo.name;
        }
        if ((i & 2) != 0) {
            str2 = genreInfo.slug;
        }
        return genreInfo.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(GenreInfo genreInfo, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || genreInfo.name != null) {
            w14 w14Var = w14.a;
            String str = genreInfo.name;
            if0Var.e();
        }
        if (!if0Var.f() && genreInfo.slug == null) {
            return;
        }
        w14 w14Var2 = w14.a;
        String str2 = genreInfo.slug;
        if0Var.e();
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.slug;
    }

    public final GenreInfo copy(String str, String str2) {
        return new GenreInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenreInfo)) {
            return false;
        }
        GenreInfo genreInfo = (GenreInfo) obj;
        return xv1.a(this.name, genreInfo.name) && xv1.a(this.slug, genreInfo.slug);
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

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSlug(String str) {
        this.slug = str;
    }

    public String toString() {
        return cd2.B("GenreInfo(name=", this.name, ", slug=", this.slug, ")");
    }

    public /* synthetic */ GenreInfo(int i, String str, String str2, is3 is3Var) {
        if ((i & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 2) == 0) {
            this.slug = null;
        } else {
            this.slug = str2;
        }
    }

    public GenreInfo(String str, String str2) {
        this.name = str;
        this.slug = str2;
    }

    public /* synthetic */ GenreInfo(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getSlug$annotations() {
    }
}
