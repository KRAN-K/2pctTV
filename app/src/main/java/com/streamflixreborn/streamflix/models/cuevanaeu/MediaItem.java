package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.og;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaItem {
    private Cast cast;
    private ArrayList<GenreInfo> genres;
    private Images images;
    private String overview;
    private Rate rate;
    private String releaseDate;
    private ArrayList<SeasonInfo> seasons;
    private Slug slug;
    private Titles titles;
    private Url url;
    private Videos videos;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {null, null, null, null, new og(GenreInfo$$serializer.INSTANCE), null, null, new og(SeasonInfo$$serializer.INSTANCE), null, null, null};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return MediaItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public MediaItem() {
        this((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, Titles titles, Images images, String str, String str2, ArrayList arrayList, Cast cast, Videos videos, ArrayList arrayList2, Slug slug, Url url, Rate rate, int i, Object obj) {
        if ((i & 1) != 0) {
            titles = mediaItem.titles;
        }
        if ((i & 2) != 0) {
            images = mediaItem.images;
        }
        if ((i & 4) != 0) {
            str = mediaItem.overview;
        }
        if ((i & 8) != 0) {
            str2 = mediaItem.releaseDate;
        }
        if ((i & 16) != 0) {
            arrayList = mediaItem.genres;
        }
        if ((i & 32) != 0) {
            cast = mediaItem.cast;
        }
        if ((i & 64) != 0) {
            videos = mediaItem.videos;
        }
        if ((i & 128) != 0) {
            arrayList2 = mediaItem.seasons;
        }
        if ((i & 256) != 0) {
            slug = mediaItem.slug;
        }
        if ((i & 512) != 0) {
            url = mediaItem.url;
        }
        if ((i & 1024) != 0) {
            rate = mediaItem.rate;
        }
        Url url2 = url;
        Rate rate2 = rate;
        ArrayList arrayList3 = arrayList2;
        Slug slug2 = slug;
        Cast cast2 = cast;
        Videos videos2 = videos;
        ArrayList arrayList4 = arrayList;
        String str3 = str;
        return mediaItem.copy(titles, images, str3, str2, arrayList4, cast2, videos2, arrayList3, slug2, url2, rate2);
    }

    public static final /* synthetic */ void write$Self$app_release(MediaItem mediaItem, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (if0Var.f() || !xv1.a(mediaItem.titles, new Titles((String) null, 1, (tp0) null))) {
            Titles$$serializer titles$$serializer = Titles$$serializer.INSTANCE;
            Titles titles = mediaItem.titles;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.images, new Images((String) null, (String) null, 3, (tp0) null))) {
            Images$$serializer images$$serializer = Images$$serializer.INSTANCE;
            Images images = mediaItem.images;
            if0Var.e();
        }
        if (if0Var.f() || mediaItem.overview != null) {
            w14 w14Var = w14.a;
            String str = mediaItem.overview;
            if0Var.e();
        }
        if (if0Var.f() || mediaItem.releaseDate != null) {
            w14 w14Var2 = w14.a;
            String str2 = mediaItem.releaseDate;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.genres, new ArrayList())) {
            e02 e02Var = e02VarArr[4];
            ArrayList<GenreInfo> arrayList = mediaItem.genres;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.cast, new Cast((ArrayList) null, 1, (tp0) null))) {
            Cast$$serializer cast$$serializer = Cast$$serializer.INSTANCE;
            Cast cast = mediaItem.cast;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.videos, new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null))) {
            Videos$$serializer videos$$serializer = Videos$$serializer.INSTANCE;
            Videos videos = mediaItem.videos;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.seasons, new ArrayList())) {
            e02 e02Var2 = e02VarArr[7];
            ArrayList<SeasonInfo> arrayList2 = mediaItem.seasons;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.slug, new Slug((String) null, (String) null, (String) null, 7, (tp0) null))) {
            Slug$$serializer slug$$serializer = Slug$$serializer.INSTANCE;
            Slug slug = mediaItem.slug;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(mediaItem.url, new Url((String) null, 1, (tp0) null))) {
            Url$$serializer url$$serializer = Url$$serializer.INSTANCE;
            Url url = mediaItem.url;
            if0Var.e();
        }
        if (!if0Var.f() && xv1.a(mediaItem.rate, new Rate((Double) null, 1, (tp0) null))) {
            return;
        }
        Rate$$serializer rate$$serializer = Rate$$serializer.INSTANCE;
        Rate rate = mediaItem.rate;
        if0Var.e();
    }

    public final Titles component1() {
        return this.titles;
    }

    public final Url component10() {
        return this.url;
    }

    public final Rate component11() {
        return this.rate;
    }

    public final Images component2() {
        return this.images;
    }

    public final String component3() {
        return this.overview;
    }

    public final String component4() {
        return this.releaseDate;
    }

    public final ArrayList<GenreInfo> component5() {
        return this.genres;
    }

    public final Cast component6() {
        return this.cast;
    }

    public final Videos component7() {
        return this.videos;
    }

    public final ArrayList<SeasonInfo> component8() {
        return this.seasons;
    }

    public final Slug component9() {
        return this.slug;
    }

    public final MediaItem copy(Titles titles, Images images, String str, String str2, ArrayList<GenreInfo> arrayList, Cast cast, Videos videos, ArrayList<SeasonInfo> arrayList2, Slug slug, Url url, Rate rate) {
        return new MediaItem(titles, images, str, str2, arrayList, cast, videos, arrayList2, slug, url, rate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return xv1.a(this.titles, mediaItem.titles) && xv1.a(this.images, mediaItem.images) && xv1.a(this.overview, mediaItem.overview) && xv1.a(this.releaseDate, mediaItem.releaseDate) && xv1.a(this.genres, mediaItem.genres) && xv1.a(this.cast, mediaItem.cast) && xv1.a(this.videos, mediaItem.videos) && xv1.a(this.seasons, mediaItem.seasons) && xv1.a(this.slug, mediaItem.slug) && xv1.a(this.url, mediaItem.url) && xv1.a(this.rate, mediaItem.rate);
    }

    public final Cast getCast() {
        return this.cast;
    }

    public final ArrayList<GenreInfo> getGenres() {
        return this.genres;
    }

    public final Images getImages() {
        return this.images;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final Rate getRate() {
        return this.rate;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final ArrayList<SeasonInfo> getSeasons() {
        return this.seasons;
    }

    public final Slug getSlug() {
        return this.slug;
    }

    public final Titles getTitles() {
        return this.titles;
    }

    public final Url getUrl() {
        return this.url;
    }

    public final Videos getVideos() {
        return this.videos;
    }

    public int hashCode() {
        Titles titles = this.titles;
        int iHashCode = (titles == null ? 0 : titles.hashCode()) * 31;
        Images images = this.images;
        int iHashCode2 = (iHashCode + (images == null ? 0 : images.hashCode())) * 31;
        String str = this.overview;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.releaseDate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<GenreInfo> arrayList = this.genres;
        int iHashCode5 = (iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Cast cast = this.cast;
        int iHashCode6 = (iHashCode5 + (cast == null ? 0 : cast.hashCode())) * 31;
        Videos videos = this.videos;
        int iHashCode7 = (iHashCode6 + (videos == null ? 0 : videos.hashCode())) * 31;
        ArrayList<SeasonInfo> arrayList2 = this.seasons;
        int iHashCode8 = (iHashCode7 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Slug slug = this.slug;
        int iHashCode9 = (iHashCode8 + (slug == null ? 0 : slug.hashCode())) * 31;
        Url url = this.url;
        int iHashCode10 = (iHashCode9 + (url == null ? 0 : url.hashCode())) * 31;
        Rate rate = this.rate;
        return iHashCode10 + (rate != null ? rate.hashCode() : 0);
    }

    public final void setCast(Cast cast) {
        this.cast = cast;
    }

    public final void setGenres(ArrayList<GenreInfo> arrayList) {
        this.genres = arrayList;
    }

    public final void setImages(Images images) {
        this.images = images;
    }

    public final void setOverview(String str) {
        this.overview = str;
    }

    public final void setRate(Rate rate) {
        this.rate = rate;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSeasons(ArrayList<SeasonInfo> arrayList) {
        this.seasons = arrayList;
    }

    public final void setSlug(Slug slug) {
        this.slug = slug;
    }

    public final void setTitles(Titles titles) {
        this.titles = titles;
    }

    public final void setUrl(Url url) {
        this.url = url;
    }

    public final void setVideos(Videos videos) {
        this.videos = videos;
    }

    public String toString() {
        Titles titles = this.titles;
        Images images = this.images;
        String str = this.overview;
        String str2 = this.releaseDate;
        ArrayList<GenreInfo> arrayList = this.genres;
        Cast cast = this.cast;
        Videos videos = this.videos;
        ArrayList<SeasonInfo> arrayList2 = this.seasons;
        Slug slug = this.slug;
        Url url = this.url;
        Rate rate = this.rate;
        StringBuilder sb = new StringBuilder("MediaItem(titles=");
        sb.append(titles);
        sb.append(", images=");
        sb.append(images);
        sb.append(", overview=");
        sc0.u(sb, str, ", releaseDate=", str2, ", genres=");
        sb.append(arrayList);
        sb.append(", cast=");
        sb.append(cast);
        sb.append(", videos=");
        sb.append(videos);
        sb.append(", seasons=");
        sb.append(arrayList2);
        sb.append(", slug=");
        sb.append(slug);
        sb.append(", url=");
        sb.append(url);
        sb.append(", rate=");
        sb.append(rate);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ MediaItem(int i, Titles titles, Images images, String str, String str2, ArrayList arrayList, Cast cast, Videos videos, ArrayList arrayList2, Slug slug, Url url, Rate rate, is3 is3Var) {
        this.titles = (i & 1) == 0 ? new Titles((String) null, 1, (tp0) null) : titles;
        if ((i & 2) == 0) {
            this.images = new Images((String) null, (String) null, 3, (tp0) null);
        } else {
            this.images = images;
        }
        if ((i & 4) == 0) {
            this.overview = null;
        } else {
            this.overview = str;
        }
        if ((i & 8) == 0) {
            this.releaseDate = null;
        } else {
            this.releaseDate = str2;
        }
        this.genres = (i & 16) == 0 ? new ArrayList() : arrayList;
        this.cast = (i & 32) == 0 ? new Cast((ArrayList) null, 1, (tp0) null) : cast;
        if ((i & 64) == 0) {
            this.videos = new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null);
        } else {
            this.videos = videos;
        }
        this.seasons = (i & 128) == 0 ? new ArrayList() : arrayList2;
        if ((i & 256) == 0) {
            this.slug = new Slug((String) null, (String) null, (String) null, 7, (tp0) null);
        } else {
            this.slug = slug;
        }
        this.url = (i & 512) == 0 ? new Url((String) null, 1, (tp0) null) : url;
        this.rate = (i & 1024) == 0 ? new Rate((Double) null, 1, (tp0) null) : rate;
    }

    public MediaItem(Titles titles, Images images, String str, String str2, ArrayList<GenreInfo> arrayList, Cast cast, Videos videos, ArrayList<SeasonInfo> arrayList2, Slug slug, Url url, Rate rate) {
        this.titles = titles;
        this.images = images;
        this.overview = str;
        this.releaseDate = str2;
        this.genres = arrayList;
        this.cast = cast;
        this.videos = videos;
        this.seasons = arrayList2;
        this.slug = slug;
        this.url = url;
        this.rate = rate;
    }

    public /* synthetic */ MediaItem(Titles titles, Images images, String str, String str2, ArrayList arrayList, Cast cast, Videos videos, ArrayList arrayList2, Slug slug, Url url, Rate rate, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new Titles((String) null, 1, (tp0) null) : titles, (i & 2) != 0 ? new Images((String) null, (String) null, 3, (tp0) null) : images, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? new ArrayList() : arrayList, (i & 32) != 0 ? new Cast((ArrayList) null, 1, (tp0) null) : cast, (i & 64) != 0 ? new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null) : videos, (i & 128) != 0 ? new ArrayList() : arrayList2, (i & 256) != 0 ? new Slug((String) null, (String) null, (String) null, 7, (tp0) null) : slug, (i & 512) != 0 ? new Url((String) null, 1, (tp0) null) : url, (i & 1024) != 0 ? new Rate((Double) null, 1, (tp0) null) : rate);
    }

    public static /* synthetic */ void getCast$annotations() {
    }

    public static /* synthetic */ void getGenres$annotations() {
    }

    public static /* synthetic */ void getImages$annotations() {
    }

    public static /* synthetic */ void getOverview$annotations() {
    }

    public static /* synthetic */ void getRate$annotations() {
    }

    public static /* synthetic */ void getReleaseDate$annotations() {
    }

    public static /* synthetic */ void getSeasons$annotations() {
    }

    public static /* synthetic */ void getSlug$annotations() {
    }

    public static /* synthetic */ void getTitles$annotations() {
    }

    public static /* synthetic */ void getUrl$annotations() {
    }

    public static /* synthetic */ void getVideos$annotations() {
    }
}
