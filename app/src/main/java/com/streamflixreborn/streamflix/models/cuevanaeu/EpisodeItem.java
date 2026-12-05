package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.nv1;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class EpisodeItem {
    public static final Companion Companion = new Companion(null);
    private String image;
    private Integer number;
    private String releaseDate;
    private Slug slug;
    private String title;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return EpisodeItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public EpisodeItem() {
        this((String) null, (Integer) null, (String) null, (String) null, (Slug) null, 31, (tp0) null);
    }

    public static /* synthetic */ EpisodeItem copy$default(EpisodeItem episodeItem, String str, Integer num, String str2, String str3, Slug slug, int i, Object obj) {
        if ((i & 1) != 0) {
            str = episodeItem.title;
        }
        if ((i & 2) != 0) {
            num = episodeItem.number;
        }
        if ((i & 4) != 0) {
            str2 = episodeItem.releaseDate;
        }
        if ((i & 8) != 0) {
            str3 = episodeItem.image;
        }
        if ((i & 16) != 0) {
            slug = episodeItem.slug;
        }
        Slug slug2 = slug;
        String str4 = str2;
        return episodeItem.copy(str, num, str4, str3, slug2);
    }

    public static final /* synthetic */ void write$Self$app_release(EpisodeItem episodeItem, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || episodeItem.title != null) {
            w14 w14Var = w14.a;
            String str = episodeItem.title;
            if0Var.e();
        }
        if (if0Var.f() || episodeItem.number != null) {
            nv1 nv1Var = nv1.a;
            Integer num = episodeItem.number;
            if0Var.e();
        }
        if (if0Var.f() || episodeItem.releaseDate != null) {
            w14 w14Var2 = w14.a;
            String str2 = episodeItem.releaseDate;
            if0Var.e();
        }
        if (if0Var.f() || episodeItem.image != null) {
            w14 w14Var3 = w14.a;
            String str3 = episodeItem.image;
            if0Var.e();
        }
        if (!if0Var.f() && xv1.a(episodeItem.slug, new Slug((String) null, (String) null, (String) null, 7, (tp0) null))) {
            return;
        }
        Slug$$serializer slug$$serializer = Slug$$serializer.INSTANCE;
        Slug slug = episodeItem.slug;
        if0Var.e();
    }

    public final String component1() {
        return this.title;
    }

    public final Integer component2() {
        return this.number;
    }

    public final String component3() {
        return this.releaseDate;
    }

    public final String component4() {
        return this.image;
    }

    public final Slug component5() {
        return this.slug;
    }

    public final EpisodeItem copy(String str, Integer num, String str2, String str3, Slug slug) {
        return new EpisodeItem(str, num, str2, str3, slug);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpisodeItem)) {
            return false;
        }
        EpisodeItem episodeItem = (EpisodeItem) obj;
        return xv1.a(this.title, episodeItem.title) && xv1.a(this.number, episodeItem.number) && xv1.a(this.releaseDate, episodeItem.releaseDate) && xv1.a(this.image, episodeItem.image) && xv1.a(this.slug, episodeItem.slug);
    }

    public final String getImage() {
        return this.image;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Slug getSlug() {
        return this.slug;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.number;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.releaseDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Slug slug = this.slug;
        return iHashCode4 + (slug != null ? slug.hashCode() : 0);
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setNumber(Integer num) {
        this.number = num;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSlug(Slug slug) {
        this.slug = slug;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        Integer num = this.number;
        String str2 = this.releaseDate;
        String str3 = this.image;
        Slug slug = this.slug;
        StringBuilder sb = new StringBuilder("EpisodeItem(title=");
        sb.append(str);
        sb.append(", number=");
        sb.append(num);
        sb.append(", releaseDate=");
        sc0.u(sb, str2, ", image=", str3, ", slug=");
        sb.append(slug);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ EpisodeItem(int i, String str, Integer num, String str2, String str3, Slug slug, is3 is3Var) {
        if ((i & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.number = null;
        } else {
            this.number = num;
        }
        if ((i & 4) == 0) {
            this.releaseDate = null;
        } else {
            this.releaseDate = str2;
        }
        if ((i & 8) == 0) {
            this.image = null;
        } else {
            this.image = str3;
        }
        if ((i & 16) == 0) {
            this.slug = new Slug((String) null, (String) null, (String) null, 7, (tp0) null);
        } else {
            this.slug = slug;
        }
    }

    public EpisodeItem(String str, Integer num, String str2, String str3, Slug slug) {
        this.title = str;
        this.number = num;
        this.releaseDate = str2;
        this.image = str3;
        this.slug = slug;
    }

    public /* synthetic */ EpisodeItem(String str, Integer num, String str2, String str3, Slug slug, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? new Slug((String) null, (String) null, (String) null, 7, (tp0) null) : slug);
    }

    public static /* synthetic */ void getImage$annotations() {
    }

    public static /* synthetic */ void getNumber$annotations() {
    }

    public static /* synthetic */ void getReleaseDate$annotations() {
    }

    public static /* synthetic */ void getSlug$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }
}
