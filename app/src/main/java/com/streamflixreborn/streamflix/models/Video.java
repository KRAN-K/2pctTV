package com.streamflixreborn.streamflix.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.cd2;
import defpackage.j21;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.u95;
import defpackage.xv1;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Video implements Serializable {
    private final boolean extraBuffering;
    private final Map<String, String> headers;
    private final boolean maintainToken;
    private final String source;
    private final List<Subtitle> subtitles;
    private final String type;
    private final boolean useServerSubtitleSetting;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static abstract class Type implements Parcelable, Serializable {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Episode extends Type implements Serializable {
            public static final Parcelable.Creator<Episode> CREATOR = new Creator();
            private final String id;
            private final int number;
            private final String overview;
            private final String poster;
            private final Season season;
            private final String title;
            private final TvShow tvShow;

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Creator implements Parcelable.Creator<Episode> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Episode createFromParcel(Parcel parcel) {
                    xv1.f(parcel, "parcel");
                    return new Episode(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), TvShow.CREATOR.createFromParcel(parcel), Season.CREATOR.createFromParcel(parcel));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Episode[] newArray(int i) {
                    return new Episode[i];
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Season implements Parcelable, Serializable {
                public static final Parcelable.Creator<Season> CREATOR = new Creator();
                private final int number;
                private final String title;

                /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
                public static final class Creator implements Parcelable.Creator<Season> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Season createFromParcel(Parcel parcel) {
                        xv1.f(parcel, "parcel");
                        return new Season(parcel.readInt(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Season[] newArray(int i) {
                        return new Season[i];
                    }
                }

                public Season(int i, String str) {
                    this.number = i;
                    this.title = str;
                }

                public static /* synthetic */ Season copy$default(Season season, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = season.number;
                    }
                    if ((i2 & 2) != 0) {
                        str = season.title;
                    }
                    return season.copy(i, str);
                }

                public final int component1() {
                    return this.number;
                }

                public final String component2() {
                    return this.title;
                }

                public final Season copy(int i, String str) {
                    return new Season(i, str);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Season)) {
                        return false;
                    }
                    Season season = (Season) obj;
                    return this.number == season.number && xv1.a(this.title, season.title);
                }

                public final int getNumber() {
                    return this.number;
                }

                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    int iHashCode = Integer.hashCode(this.number) * 31;
                    String str = this.title;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Season(number=" + this.number + ", title=" + this.title + ")";
                }

                @Override // android.os.Parcelable
                public void writeToParcel(Parcel parcel, int i) {
                    xv1.f(parcel, "out");
                    parcel.writeInt(this.number);
                    parcel.writeString(this.title);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class TvShow implements Parcelable, Serializable {
                public static final Parcelable.Creator<TvShow> CREATOR = new Creator();
                private final String banner;
                private final String id;
                private final String imdbId;
                private final String poster;
                private final String releaseDate;
                private final String title;

                /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
                public static final class Creator implements Parcelable.Creator<TvShow> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final TvShow createFromParcel(Parcel parcel) {
                        xv1.f(parcel, "parcel");
                        return new TvShow(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final TvShow[] newArray(int i) {
                        return new TvShow[i];
                    }
                }

                public TvShow(String str, String str2, String str3, String str4, String str5, String str6) {
                    xv1.f(str, TranslateLanguage.INDONESIAN);
                    xv1.f(str2, "title");
                    this.id = str;
                    this.title = str2;
                    this.poster = str3;
                    this.banner = str4;
                    this.releaseDate = str5;
                    this.imdbId = str6;
                }

                public static /* synthetic */ TvShow copy$default(TvShow tvShow, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = tvShow.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = tvShow.title;
                    }
                    if ((i & 4) != 0) {
                        str3 = tvShow.poster;
                    }
                    if ((i & 8) != 0) {
                        str4 = tvShow.banner;
                    }
                    if ((i & 16) != 0) {
                        str5 = tvShow.releaseDate;
                    }
                    if ((i & 32) != 0) {
                        str6 = tvShow.imdbId;
                    }
                    String str7 = str5;
                    String str8 = str6;
                    return tvShow.copy(str, str2, str3, str4, str7, str8);
                }

                public final String component1() {
                    return this.id;
                }

                public final String component2() {
                    return this.title;
                }

                public final String component3() {
                    return this.poster;
                }

                public final String component4() {
                    return this.banner;
                }

                public final String component5() {
                    return this.releaseDate;
                }

                public final String component6() {
                    return this.imdbId;
                }

                public final TvShow copy(String str, String str2, String str3, String str4, String str5, String str6) {
                    xv1.f(str, TranslateLanguage.INDONESIAN);
                    xv1.f(str2, "title");
                    return new TvShow(str, str2, str3, str4, str5, str6);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof TvShow)) {
                        return false;
                    }
                    TvShow tvShow = (TvShow) obj;
                    return xv1.a(this.id, tvShow.id) && xv1.a(this.title, tvShow.title) && xv1.a(this.poster, tvShow.poster) && xv1.a(this.banner, tvShow.banner) && xv1.a(this.releaseDate, tvShow.releaseDate) && xv1.a(this.imdbId, tvShow.imdbId);
                }

                public final String getBanner() {
                    return this.banner;
                }

                public final String getId() {
                    return this.id;
                }

                public final String getImdbId() {
                    return this.imdbId;
                }

                public final String getPoster() {
                    return this.poster;
                }

                public final String getReleaseDate() {
                    return this.releaseDate;
                }

                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    int iC = sc0.c(this.id.hashCode() * 31, 31, this.title);
                    String str = this.poster;
                    int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.banner;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.releaseDate;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.imdbId;
                    return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    String str = this.id;
                    String str2 = this.title;
                    String str3 = this.poster;
                    String str4 = this.banner;
                    String str5 = this.releaseDate;
                    String str6 = this.imdbId;
                    StringBuilder sbT = t00.t("TvShow(id=", str, ", title=", str2, ", poster=");
                    sc0.u(sbT, str3, ", banner=", str4, ", releaseDate=");
                    return u95.g(sbT, str5, ", imdbId=", str6, ")");
                }

                @Override // android.os.Parcelable
                public void writeToParcel(Parcel parcel, int i) {
                    xv1.f(parcel, "out");
                    parcel.writeString(this.id);
                    parcel.writeString(this.title);
                    parcel.writeString(this.poster);
                    parcel.writeString(this.banner);
                    parcel.writeString(this.releaseDate);
                    parcel.writeString(this.imdbId);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Episode(String str, int i, String str2, String str3, String str4, TvShow tvShow, Season season) {
                super(null);
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(tvShow, "tvShow");
                xv1.f(season, "season");
                this.id = str;
                this.number = i;
                this.title = str2;
                this.poster = str3;
                this.overview = str4;
                this.tvShow = tvShow;
                this.season = season;
            }

            public static /* synthetic */ Episode copy$default(Episode episode, String str, int i, String str2, String str3, String str4, TvShow tvShow, Season season, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = episode.id;
                }
                if ((i2 & 2) != 0) {
                    i = episode.number;
                }
                if ((i2 & 4) != 0) {
                    str2 = episode.title;
                }
                if ((i2 & 8) != 0) {
                    str3 = episode.poster;
                }
                if ((i2 & 16) != 0) {
                    str4 = episode.overview;
                }
                if ((i2 & 32) != 0) {
                    tvShow = episode.tvShow;
                }
                if ((i2 & 64) != 0) {
                    season = episode.season;
                }
                TvShow tvShow2 = tvShow;
                Season season2 = season;
                String str5 = str4;
                String str6 = str2;
                return episode.copy(str, i, str6, str3, str5, tvShow2, season2);
            }

            public final String component1() {
                return this.id;
            }

            public final int component2() {
                return this.number;
            }

            public final String component3() {
                return this.title;
            }

            public final String component4() {
                return this.poster;
            }

            public final String component5() {
                return this.overview;
            }

            public final TvShow component6() {
                return this.tvShow;
            }

            public final Season component7() {
                return this.season;
            }

            public final Episode copy(String str, int i, String str2, String str3, String str4, TvShow tvShow, Season season) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(tvShow, "tvShow");
                xv1.f(season, "season");
                return new Episode(str, i, str2, str3, str4, tvShow, season);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Episode)) {
                    return false;
                }
                Episode episode = (Episode) obj;
                return xv1.a(this.id, episode.id) && this.number == episode.number && xv1.a(this.title, episode.title) && xv1.a(this.poster, episode.poster) && xv1.a(this.overview, episode.overview) && xv1.a(this.tvShow, episode.tvShow) && xv1.a(this.season, episode.season);
            }

            public final String getId() {
                return this.id;
            }

            public final int getNumber() {
                return this.number;
            }

            public final String getOverview() {
                return this.overview;
            }

            public final String getPoster() {
                return this.poster;
            }

            public final Season getSeason() {
                return this.season;
            }

            public final String getTitle() {
                return this.title;
            }

            public final TvShow getTvShow() {
                return this.tvShow;
            }

            public int hashCode() {
                int iE = cd2.e(this.number, this.id.hashCode() * 31, 31);
                String str = this.title;
                int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.poster;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.overview;
                return this.season.hashCode() + ((this.tvShow.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
            }

            public String toString() {
                String str = this.id;
                int i = this.number;
                String str2 = this.title;
                String str3 = this.poster;
                String str4 = this.overview;
                TvShow tvShow = this.tvShow;
                Season season = this.season;
                StringBuilder sbM = sc0.m("Episode(id=", str, ", number=", ", title=", i);
                sc0.u(sbM, str2, ", poster=", str3, ", overview=");
                sbM.append(str4);
                sbM.append(", tvShow=");
                sbM.append(tvShow);
                sbM.append(", season=");
                sbM.append(season);
                sbM.append(")");
                return sbM.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                xv1.f(parcel, "out");
                parcel.writeString(this.id);
                parcel.writeInt(this.number);
                parcel.writeString(this.title);
                parcel.writeString(this.poster);
                parcel.writeString(this.overview);
                this.tvShow.writeToParcel(parcel, i);
                this.season.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Movie extends Type implements Serializable {
            public static final Parcelable.Creator<Movie> CREATOR = new Creator();
            private final String id;
            private final String imdbId;
            private final String poster;
            private final String releaseDate;
            private final String title;

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Creator implements Parcelable.Creator<Movie> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Movie createFromParcel(Parcel parcel) {
                    xv1.f(parcel, "parcel");
                    return new Movie(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Movie[] newArray(int i) {
                    return new Movie[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Movie(String str, String str2, String str3, String str4, String str5) {
                super(null);
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "title");
                xv1.f(str3, "releaseDate");
                xv1.f(str4, "poster");
                this.id = str;
                this.title = str2;
                this.releaseDate = str3;
                this.poster = str4;
                this.imdbId = str5;
            }

            public static /* synthetic */ Movie copy$default(Movie movie, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = movie.id;
                }
                if ((i & 2) != 0) {
                    str2 = movie.title;
                }
                if ((i & 4) != 0) {
                    str3 = movie.releaseDate;
                }
                if ((i & 8) != 0) {
                    str4 = movie.poster;
                }
                if ((i & 16) != 0) {
                    str5 = movie.imdbId;
                }
                String str6 = str5;
                String str7 = str3;
                return movie.copy(str, str2, str7, str4, str6);
            }

            public final String component1() {
                return this.id;
            }

            public final String component2() {
                return this.title;
            }

            public final String component3() {
                return this.releaseDate;
            }

            public final String component4() {
                return this.poster;
            }

            public final String component5() {
                return this.imdbId;
            }

            public final Movie copy(String str, String str2, String str3, String str4, String str5) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "title");
                xv1.f(str3, "releaseDate");
                xv1.f(str4, "poster");
                return new Movie(str, str2, str3, str4, str5);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Movie)) {
                    return false;
                }
                Movie movie = (Movie) obj;
                return xv1.a(this.id, movie.id) && xv1.a(this.title, movie.title) && xv1.a(this.releaseDate, movie.releaseDate) && xv1.a(this.poster, movie.poster) && xv1.a(this.imdbId, movie.imdbId);
            }

            public final String getId() {
                return this.id;
            }

            public final String getImdbId() {
                return this.imdbId;
            }

            public final String getPoster() {
                return this.poster;
            }

            public final String getReleaseDate() {
                return this.releaseDate;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iC = sc0.c(sc0.c(sc0.c(this.id.hashCode() * 31, 31, this.title), 31, this.releaseDate), 31, this.poster);
                String str = this.imdbId;
                return iC + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                String str = this.id;
                String str2 = this.title;
                String str3 = this.releaseDate;
                String str4 = this.poster;
                String str5 = this.imdbId;
                StringBuilder sbT = t00.t("Movie(id=", str, ", title=", str2, ", releaseDate=");
                sc0.u(sbT, str3, ", poster=", str4, ", imdbId=");
                return sc0.i(sbT, str5, ")");
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                xv1.f(parcel, "out");
                parcel.writeString(this.id);
                parcel.writeString(this.title);
                parcel.writeString(this.releaseDate);
                parcel.writeString(this.poster);
                parcel.writeString(this.imdbId);
            }
        }

        public /* synthetic */ Type(tp0 tp0Var) {
            this();
        }

        private Type() {
        }
    }

    public Video(String str, List<Subtitle> list, Map<String, String> map, String str2, boolean z, boolean z2, boolean z3) {
        xv1.f(str, "source");
        xv1.f(list, "subtitles");
        this.source = str;
        this.subtitles = list;
        this.headers = map;
        this.type = str2;
        this.extraBuffering = z;
        this.useServerSubtitleSetting = z2;
        this.maintainToken = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Video copy$default(Video video, String str, List list, Map map, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = video.source;
        }
        if ((i & 2) != 0) {
            list = video.subtitles;
        }
        if ((i & 4) != 0) {
            map = video.headers;
        }
        if ((i & 8) != 0) {
            str2 = video.type;
        }
        if ((i & 16) != 0) {
            z = video.extraBuffering;
        }
        if ((i & 32) != 0) {
            z2 = video.useServerSubtitleSetting;
        }
        if ((i & 64) != 0) {
            z3 = video.maintainToken;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        boolean z6 = z;
        Map map2 = map;
        return video.copy(str, list, map2, str2, z6, z4, z5);
    }

    public final String component1() {
        return this.source;
    }

    public final List<Subtitle> component2() {
        return this.subtitles;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final String component4() {
        return this.type;
    }

    public final boolean component5() {
        return this.extraBuffering;
    }

    public final boolean component6() {
        return this.useServerSubtitleSetting;
    }

    public final boolean component7() {
        return this.maintainToken;
    }

    public final Video copy(String str, List<Subtitle> list, Map<String, String> map, String str2, boolean z, boolean z2, boolean z3) {
        xv1.f(str, "source");
        xv1.f(list, "subtitles");
        return new Video(str, list, map, str2, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return xv1.a(this.source, video.source) && xv1.a(this.subtitles, video.subtitles) && xv1.a(this.headers, video.headers) && xv1.a(this.type, video.type) && this.extraBuffering == video.extraBuffering && this.useServerSubtitleSetting == video.useServerSubtitleSetting && this.maintainToken == video.maintainToken;
    }

    public final boolean getExtraBuffering() {
        return this.extraBuffering;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final boolean getMaintainToken() {
        return this.maintainToken;
    }

    public final String getSource() {
        return this.source;
    }

    public final List<Subtitle> getSubtitles() {
        return this.subtitles;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getUseServerSubtitleSetting() {
        return this.useServerSubtitleSetting;
    }

    public int hashCode() {
        int i = cd2.i(this.subtitles, this.source.hashCode() * 31, 31);
        Map<String, String> map = this.headers;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.type;
        return Boolean.hashCode(this.maintainToken) + cd2.g(cd2.g((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.extraBuffering), 31, this.useServerSubtitleSetting);
    }

    public String toString() {
        String str = this.source;
        List<Subtitle> list = this.subtitles;
        Map<String, String> map = this.headers;
        String str2 = this.type;
        boolean z = this.extraBuffering;
        boolean z2 = this.useServerSubtitleSetting;
        boolean z3 = this.maintainToken;
        StringBuilder sb = new StringBuilder("Video(source=");
        sb.append(str);
        sb.append(", subtitles=");
        sb.append(list);
        sb.append(", headers=");
        sb.append(map);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", extraBuffering=");
        sb.append(z);
        sb.append(", useServerSubtitleSetting=");
        sb.append(z2);
        sb.append(", maintainToken=");
        return t00.q(")", sb, z3);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Server implements Serializable {
        private final String id;
        private final String name;
        private final String src;
        private Video video;

        public Server(String str, String str2, String str3) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "name");
            xv1.f(str3, "src");
            this.id = str;
            this.name = str2;
            this.src = str3;
        }

        public static /* synthetic */ Server copy$default(Server server, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = server.id;
            }
            if ((i & 2) != 0) {
                str2 = server.name;
            }
            if ((i & 4) != 0) {
                str3 = server.src;
            }
            return server.copy(str, str2, str3);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.src;
        }

        public final Server copy(String str, String str2, String str3) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "name");
            xv1.f(str3, "src");
            return new Server(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Server)) {
                return false;
            }
            Server server = (Server) obj;
            return xv1.a(this.id, server.id) && xv1.a(this.name, server.name) && xv1.a(this.src, server.src);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSrc() {
            return this.src;
        }

        public final Video getVideo() {
            return this.video;
        }

        public int hashCode() {
            return this.src.hashCode() + sc0.c(this.id.hashCode() * 31, 31, this.name);
        }

        public final void setVideo(Video video) {
            this.video = video;
        }

        public String toString() {
            String str = this.id;
            String str2 = this.name;
            return sc0.i(t00.t("Server(id=", str, ", name=", str2, ", src="), this.src, ")");
        }

        public /* synthetic */ Server(String str, String str2, String str3, int i, tp0 tp0Var) {
            this(str, str2, (i & 4) != 0 ? "" : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Subtitle implements Serializable {

        /* JADX INFO: renamed from: default, reason: not valid java name */
        private boolean f3default;
        private final String file;
        private final boolean initialDefault;
        private final String label;

        public Subtitle(String str, String str2, boolean z, boolean z2) {
            xv1.f(str, "label");
            xv1.f(str2, "file");
            this.label = str;
            this.file = str2;
            this.f3default = z;
            this.initialDefault = z2;
        }

        public static /* synthetic */ Subtitle copy$default(Subtitle subtitle, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = subtitle.label;
            }
            if ((i & 2) != 0) {
                str2 = subtitle.file;
            }
            if ((i & 4) != 0) {
                z = subtitle.f3default;
            }
            if ((i & 8) != 0) {
                z2 = subtitle.initialDefault;
            }
            return subtitle.copy(str, str2, z, z2);
        }

        public final String component1() {
            return this.label;
        }

        public final String component2() {
            return this.file;
        }

        public final boolean component3() {
            return this.f3default;
        }

        public final boolean component4() {
            return this.initialDefault;
        }

        public final Subtitle copy(String str, String str2, boolean z, boolean z2) {
            xv1.f(str, "label");
            xv1.f(str2, "file");
            return new Subtitle(str, str2, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) obj;
            return xv1.a(this.label, subtitle.label) && xv1.a(this.file, subtitle.file) && this.f3default == subtitle.f3default && this.initialDefault == subtitle.initialDefault;
        }

        public final boolean getDefault() {
            return this.f3default;
        }

        public final String getFile() {
            return this.file;
        }

        public final boolean getInitialDefault() {
            return this.initialDefault;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return Boolean.hashCode(this.initialDefault) + cd2.g(sc0.c(this.label.hashCode() * 31, 31, this.file), 31, this.f3default);
        }

        public final void setDefault(boolean z) {
            this.f3default = z;
        }

        public String toString() {
            String str = this.label;
            String str2 = this.file;
            boolean z = this.f3default;
            boolean z2 = this.initialDefault;
            StringBuilder sbT = t00.t("Subtitle(label=", str, ", file=", str2, ", default=");
            sbT.append(z);
            sbT.append(", initialDefault=");
            sbT.append(z2);
            sbT.append(")");
            return sbT.toString();
        }

        public /* synthetic */ Subtitle(String str, String str2, boolean z, boolean z2, int i, tp0 tp0Var) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
        }
    }

    public /* synthetic */ Video(String str, List list, Map map, String str2, boolean z, boolean z2, boolean z3, int i, tp0 tp0Var) {
        this(str, (i & 2) != 0 ? j21.R : list, (i & 4) != 0 ? null : map, (i & 8) == 0 ? str2 : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? false : z3);
    }
}
