package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Slug {
    public static final Companion Companion = new Companion(null);
    private String episode;
    private String name;
    private String season;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Slug$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Slug() {
        this((String) null, (String) null, (String) null, 7, (tp0) null);
    }

    public static /* synthetic */ Slug copy$default(Slug slug, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = slug.name;
        }
        if ((i & 2) != 0) {
            str2 = slug.season;
        }
        if ((i & 4) != 0) {
            str3 = slug.episode;
        }
        return slug.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$app_release(Slug slug, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || slug.name != null) {
            w14 w14Var = w14.a;
            String str = slug.name;
            if0Var.e();
        }
        if (if0Var.f() || slug.season != null) {
            w14 w14Var2 = w14.a;
            String str2 = slug.season;
            if0Var.e();
        }
        if (!if0Var.f() && slug.episode == null) {
            return;
        }
        w14 w14Var3 = w14.a;
        String str3 = slug.episode;
        if0Var.e();
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.season;
    }

    public final String component3() {
        return this.episode;
    }

    public final Slug copy(String str, String str2, String str3) {
        return new Slug(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Slug)) {
            return false;
        }
        Slug slug = (Slug) obj;
        return xv1.a(this.name, slug.name) && xv1.a(this.season, slug.season) && xv1.a(this.episode, slug.episode);
    }

    public final String getEpisode() {
        return this.episode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSeason() {
        return this.season;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.season;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.episode;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setEpisode(String str) {
        this.episode = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSeason(String str) {
        this.season = str;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.season;
        return sc0.i(t00.t("Slug(name=", str, ", season=", str2, ", episode="), this.episode, ")");
    }

    public /* synthetic */ Slug(int i, String str, String str2, String str3, is3 is3Var) {
        if ((i & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 2) == 0) {
            this.season = null;
        } else {
            this.season = str2;
        }
        if ((i & 4) == 0) {
            this.episode = null;
        } else {
            this.episode = str3;
        }
    }

    public Slug(String str, String str2, String str3) {
        this.name = str;
        this.season = str2;
        this.episode = str3;
    }

    public /* synthetic */ Slug(String str, String str2, String str3, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ void getEpisode$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getSeason$annotations() {
    }
}
