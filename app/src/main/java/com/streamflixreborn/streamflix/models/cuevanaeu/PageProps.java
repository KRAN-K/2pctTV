package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.og;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PageProps {
    private EpisodeInfo episode;
    private ArrayList<MediaItem> movies;
    private MediaItem thisMovie;
    private MediaItem thisSerie;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {new og(MediaItem$$serializer.INSTANCE), null, null, null};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return PageProps$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public PageProps() {
        this((ArrayList) null, (MediaItem) null, (MediaItem) null, (EpisodeInfo) null, 15, (tp0) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageProps copy$default(PageProps pageProps, ArrayList arrayList, MediaItem mediaItem, MediaItem mediaItem2, EpisodeInfo episodeInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = pageProps.movies;
        }
        if ((i & 2) != 0) {
            mediaItem = pageProps.thisMovie;
        }
        if ((i & 4) != 0) {
            mediaItem2 = pageProps.thisSerie;
        }
        if ((i & 8) != 0) {
            episodeInfo = pageProps.episode;
        }
        return pageProps.copy(arrayList, mediaItem, mediaItem2, episodeInfo);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    public static final /* synthetic */ void write$Self$app_release(PageProps pageProps, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (if0Var.f() || !xv1.a(pageProps.movies, new ArrayList())) {
            e02 e02Var = e02VarArr[0];
            ArrayList<MediaItem> arrayList = pageProps.movies;
            if0Var.e();
        }
        if (if0Var.f()) {
            MediaItem$$serializer mediaItem$$serializer = MediaItem$$serializer.INSTANCE;
            MediaItem mediaItem = pageProps.thisMovie;
            if0Var.e();
        } else {
            if (!xv1.a(pageProps.thisMovie, new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null))) {
                MediaItem$$serializer mediaItem$$serializer2 = MediaItem$$serializer.INSTANCE;
                MediaItem mediaItem2 = pageProps.thisMovie;
                if0Var.e();
            }
        }
        if (if0Var.f()) {
            MediaItem$$serializer mediaItem$$serializer3 = MediaItem$$serializer.INSTANCE;
            MediaItem mediaItem3 = pageProps.thisSerie;
            if0Var.e();
        } else {
            if (!xv1.a(pageProps.thisSerie, new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null))) {
                MediaItem$$serializer mediaItem$$serializer4 = MediaItem$$serializer.INSTANCE;
                MediaItem mediaItem4 = pageProps.thisSerie;
                if0Var.e();
            }
        }
        if (!if0Var.f() && xv1.a(pageProps.episode, new EpisodeInfo((Videos) null, 1, (tp0) null))) {
            return;
        }
        EpisodeInfo$$serializer episodeInfo$$serializer = EpisodeInfo$$serializer.INSTANCE;
        EpisodeInfo episodeInfo = pageProps.episode;
        if0Var.e();
    }

    public final ArrayList<MediaItem> component1() {
        return this.movies;
    }

    public final MediaItem component2() {
        return this.thisMovie;
    }

    public final MediaItem component3() {
        return this.thisSerie;
    }

    public final EpisodeInfo component4() {
        return this.episode;
    }

    public final PageProps copy(ArrayList<MediaItem> arrayList, MediaItem mediaItem, MediaItem mediaItem2, EpisodeInfo episodeInfo) {
        return new PageProps(arrayList, mediaItem, mediaItem2, episodeInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageProps)) {
            return false;
        }
        PageProps pageProps = (PageProps) obj;
        return xv1.a(this.movies, pageProps.movies) && xv1.a(this.thisMovie, pageProps.thisMovie) && xv1.a(this.thisSerie, pageProps.thisSerie) && xv1.a(this.episode, pageProps.episode);
    }

    public final EpisodeInfo getEpisode() {
        return this.episode;
    }

    public final ArrayList<MediaItem> getMovies() {
        return this.movies;
    }

    public final MediaItem getThisMovie() {
        return this.thisMovie;
    }

    public final MediaItem getThisSerie() {
        return this.thisSerie;
    }

    public int hashCode() {
        ArrayList<MediaItem> arrayList = this.movies;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        MediaItem mediaItem = this.thisMovie;
        int iHashCode2 = (iHashCode + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31;
        MediaItem mediaItem2 = this.thisSerie;
        int iHashCode3 = (iHashCode2 + (mediaItem2 == null ? 0 : mediaItem2.hashCode())) * 31;
        EpisodeInfo episodeInfo = this.episode;
        return iHashCode3 + (episodeInfo != null ? episodeInfo.hashCode() : 0);
    }

    public final void setEpisode(EpisodeInfo episodeInfo) {
        this.episode = episodeInfo;
    }

    public final void setMovies(ArrayList<MediaItem> arrayList) {
        this.movies = arrayList;
    }

    public final void setThisMovie(MediaItem mediaItem) {
        this.thisMovie = mediaItem;
    }

    public final void setThisSerie(MediaItem mediaItem) {
        this.thisSerie = mediaItem;
    }

    public String toString() {
        return "PageProps(movies=" + this.movies + ", thisMovie=" + this.thisMovie + ", thisSerie=" + this.thisSerie + ", episode=" + this.episode + ")";
    }

    public /* synthetic */ PageProps(int i, ArrayList arrayList, MediaItem mediaItem, MediaItem mediaItem2, EpisodeInfo episodeInfo, is3 is3Var) {
        this.movies = (i & 1) == 0 ? new ArrayList() : arrayList;
        if ((i & 2) == 0) {
            this.thisMovie = new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null);
        } else {
            this.thisMovie = mediaItem;
        }
        if ((i & 4) == 0) {
            this.thisSerie = new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null);
        } else {
            this.thisSerie = mediaItem2;
        }
        this.episode = (i & 8) == 0 ? new EpisodeInfo((Videos) null, 1, (tp0) null) : episodeInfo;
    }

    public PageProps(ArrayList<MediaItem> arrayList, MediaItem mediaItem, MediaItem mediaItem2, EpisodeInfo episodeInfo) {
        this.movies = arrayList;
        this.thisMovie = mediaItem;
        this.thisSerie = mediaItem2;
        this.episode = episodeInfo;
    }

    public /* synthetic */ PageProps(ArrayList arrayList, MediaItem mediaItem, MediaItem mediaItem2, EpisodeInfo episodeInfo, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null) : mediaItem, (i & 4) != 0 ? new MediaItem((Titles) null, (Images) null, (String) null, (String) null, (ArrayList) null, (Cast) null, (Videos) null, (ArrayList) null, (Slug) null, (Url) null, (Rate) null, 2047, (tp0) null) : mediaItem2, (i & 8) != 0 ? new EpisodeInfo((Videos) null, 1, (tp0) null) : episodeInfo);
    }

    public static /* synthetic */ void getEpisode$annotations() {
    }

    public static /* synthetic */ void getMovies$annotations() {
    }

    public static /* synthetic */ void getThisMovie$annotations() {
    }

    public static /* synthetic */ void getThisSerie$annotations() {
    }
}
