package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.ae3;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d76;
import defpackage.dj1;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.ls3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u95;
import defpackage.xv1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FanpelisProvider implements Provider {
    private static final String API_URL = "https://fanpelis.to/api/rest/";
    public static final FanpelisProvider INSTANCE = new FanpelisProvider();
    private static final String URL = "https://fanpelis.to/";
    private static final String baseUrl = URL;
    private static final String name = "Fanpelis";
    private static final String logo = "https://fanpelis.to/wp-content/uploads/2025/02/cropped-play-button-icon-trendy-flat-260nw-752745979-e1738708582632-192x192.webp";
    private static final String language = TranslateLanguage.SPANISH;
    private static final Service service = Service.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ApiResponse<T> {
        private final T data;
        private final boolean error;

        /* JADX WARN: Illegal instructions before constructor call */
        public ApiResponse() {
            tp0 tp0Var = null;
            this(false, tp0Var, 3, tp0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, boolean z, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                z = apiResponse.error;
            }
            if ((i & 2) != 0) {
                obj = apiResponse.data;
            }
            return apiResponse.copy(z, obj);
        }

        public final boolean component1() {
            return this.error;
        }

        public final T component2() {
            return this.data;
        }

        public final ApiResponse<T> copy(boolean z, T t) {
            return new ApiResponse<>(z, t);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ApiResponse)) {
                return false;
            }
            ApiResponse apiResponse = (ApiResponse) obj;
            return this.error == apiResponse.error && xv1.a(this.data, apiResponse.data);
        }

        public final T getData() {
            return this.data;
        }

        public final boolean getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.error) * 31;
            T t = this.data;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        public String toString() {
            return "ApiResponse(error=" + this.error + ", data=" + this.data + ")";
        }

        public ApiResponse(boolean z, T t) {
            this.error = z;
            this.data = t;
        }

        public /* synthetic */ ApiResponse(boolean z, Object obj, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Embed {
        private final String lang;
        private final String quality;
        private final String url;

        public Embed() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Embed copy$default(Embed embed, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = embed.url;
            }
            if ((i & 2) != 0) {
                str2 = embed.lang;
            }
            if ((i & 4) != 0) {
                str3 = embed.quality;
            }
            return embed.copy(str, str2, str3);
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.lang;
        }

        public final String component3() {
            return this.quality;
        }

        public final Embed copy(String str, String str2, String str3) {
            xv1.f(str, "url");
            return new Embed(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Embed)) {
                return false;
            }
            Embed embed = (Embed) obj;
            return xv1.a(this.url, embed.url) && xv1.a(this.lang, embed.lang) && xv1.a(this.quality, embed.quality);
        }

        public final String getLang() {
            return this.lang;
        }

        public final String getQuality() {
            return this.quality;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.lang;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.quality;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.url;
            String str2 = this.lang;
            return sc0.i(t00.t("Embed(url=", str, ", lang=", str2, ", quality="), this.quality, ")");
        }

        public Embed(String str, String str2, String str3) {
            xv1.f(str, "url");
            this.url = str;
            this.lang = str2;
            this.quality = str3;
        }

        public /* synthetic */ Embed(String str, String str2, String str3, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FanEpisode {

        @ls3("episode_number")
        private final int episodeNumber;

        @ls3("_id")
        private final int id;
        private final String overview;

        @ls3("season_number")
        private final int seasonNumber;

        @ls3("still_path")
        private final String stillPath;
        private final String title;

        public FanEpisode() {
            this(0, null, null, null, 0, 0, 63, null);
        }

        public static /* synthetic */ FanEpisode copy$default(FanEpisode fanEpisode, int i, String str, String str2, String str3, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = fanEpisode.id;
            }
            if ((i4 & 2) != 0) {
                str = fanEpisode.title;
            }
            if ((i4 & 4) != 0) {
                str2 = fanEpisode.overview;
            }
            if ((i4 & 8) != 0) {
                str3 = fanEpisode.stillPath;
            }
            if ((i4 & 16) != 0) {
                i2 = fanEpisode.seasonNumber;
            }
            if ((i4 & 32) != 0) {
                i3 = fanEpisode.episodeNumber;
            }
            int i5 = i2;
            int i6 = i3;
            return fanEpisode.copy(i, str, str2, str3, i5, i6);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.overview;
        }

        public final String component4() {
            return this.stillPath;
        }

        public final int component5() {
            return this.seasonNumber;
        }

        public final int component6() {
            return this.episodeNumber;
        }

        public final FanEpisode copy(int i, String str, String str2, String str3, int i2, int i3) {
            xv1.f(str, "title");
            return new FanEpisode(i, str, str2, str3, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FanEpisode)) {
                return false;
            }
            FanEpisode fanEpisode = (FanEpisode) obj;
            return this.id == fanEpisode.id && xv1.a(this.title, fanEpisode.title) && xv1.a(this.overview, fanEpisode.overview) && xv1.a(this.stillPath, fanEpisode.stillPath) && this.seasonNumber == fanEpisode.seasonNumber && this.episodeNumber == fanEpisode.episodeNumber;
        }

        public final int getEpisodeNumber() {
            return this.episodeNumber;
        }

        public final int getId() {
            return this.id;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final int getSeasonNumber() {
            return this.seasonNumber;
        }

        public final String getStillPath() {
            return this.stillPath;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this.id) * 31, 31, this.title);
            String str = this.overview;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.stillPath;
            return Integer.hashCode(this.episodeNumber) + cd2.e(this.seasonNumber, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            int i = this.id;
            String str = this.title;
            String str2 = this.overview;
            String str3 = this.stillPath;
            int i2 = this.seasonNumber;
            int i3 = this.episodeNumber;
            StringBuilder sbH = u95.h("FanEpisode(id=", ", title=", str, ", overview=", i);
            sc0.u(sbH, str2, ", stillPath=", str3, ", seasonNumber=");
            sbH.append(i2);
            sbH.append(", episodeNumber=");
            sbH.append(i3);
            sbH.append(")");
            return sbH.toString();
        }

        public FanEpisode(int i, String str, String str2, String str3, int i2, int i3) {
            xv1.f(str, "title");
            this.id = i;
            this.title = str;
            this.overview = str2;
            this.stillPath = str3;
            this.seasonNumber = i2;
            this.episodeNumber = i3;
        }

        public /* synthetic */ FanEpisode(int i, String str, String str2, String str3, int i2, int i3, int i4, tp0 tp0Var) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FanItem {
        private final List<Integer> genres;

        @ls3("_id")
        private final int id;
        private final Images images;
        private final String overview;
        private final List<Integer> quality;
        private final String rating;

        @ls3("release_date")
        private final String releaseDate;
        private final String runtime;
        private final String slug;
        private final String title;
        private final String trailer;
        private final String type;

        public FanItem() {
            this(0, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FanItem copy$default(FanItem fanItem, int i, String str, String str2, String str3, Images images, String str4, String str5, List list, List list2, String str6, String str7, String str8, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fanItem.id;
            }
            if ((i2 & 2) != 0) {
                str = fanItem.title;
            }
            if ((i2 & 4) != 0) {
                str2 = fanItem.overview;
            }
            if ((i2 & 8) != 0) {
                str3 = fanItem.slug;
            }
            if ((i2 & 16) != 0) {
                images = fanItem.images;
            }
            if ((i2 & 32) != 0) {
                str4 = fanItem.trailer;
            }
            if ((i2 & 64) != 0) {
                str5 = fanItem.rating;
            }
            if ((i2 & 128) != 0) {
                list = fanItem.genres;
            }
            if ((i2 & 256) != 0) {
                list2 = fanItem.quality;
            }
            if ((i2 & 512) != 0) {
                str6 = fanItem.type;
            }
            if ((i2 & 1024) != 0) {
                str7 = fanItem.releaseDate;
            }
            if ((i2 & 2048) != 0) {
                str8 = fanItem.runtime;
            }
            String str9 = str7;
            String str10 = str8;
            List list3 = list2;
            String str11 = str6;
            String str12 = str5;
            List list4 = list;
            Images images2 = images;
            String str13 = str4;
            return fanItem.copy(i, str, str2, str3, images2, str13, str12, list4, list3, str11, str9, str10);
        }

        public final int component1() {
            return this.id;
        }

        public final String component10() {
            return this.type;
        }

        public final String component11() {
            return this.releaseDate;
        }

        public final String component12() {
            return this.runtime;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.overview;
        }

        public final String component4() {
            return this.slug;
        }

        public final Images component5() {
            return this.images;
        }

        public final String component6() {
            return this.trailer;
        }

        public final String component7() {
            return this.rating;
        }

        public final List<Integer> component8() {
            return this.genres;
        }

        public final List<Integer> component9() {
            return this.quality;
        }

        public final FanItem copy(int i, String str, String str2, String str3, Images images, String str4, String str5, List<Integer> list, List<Integer> list2, String str6, String str7, String str8) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(str4, "trailer");
            xv1.f(str5, "rating");
            xv1.f(list, "genres");
            xv1.f(list2, "quality");
            xv1.f(str6, "type");
            xv1.f(str8, "runtime");
            return new FanItem(i, str, str2, str3, images, str4, str5, list, list2, str6, str7, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FanItem)) {
                return false;
            }
            FanItem fanItem = (FanItem) obj;
            return this.id == fanItem.id && xv1.a(this.title, fanItem.title) && xv1.a(this.overview, fanItem.overview) && xv1.a(this.slug, fanItem.slug) && xv1.a(this.images, fanItem.images) && xv1.a(this.trailer, fanItem.trailer) && xv1.a(this.rating, fanItem.rating) && xv1.a(this.genres, fanItem.genres) && xv1.a(this.quality, fanItem.quality) && xv1.a(this.type, fanItem.type) && xv1.a(this.releaseDate, fanItem.releaseDate) && xv1.a(this.runtime, fanItem.runtime);
        }

        public final List<Integer> getGenres() {
            return this.genres;
        }

        public final int getId() {
            return this.id;
        }

        public final Images getImages() {
            return this.images;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final List<Integer> getQuality() {
            return this.quality;
        }

        public final String getRating() {
            return this.rating;
        }

        public final String getReleaseDate() {
            return this.releaseDate;
        }

        public final String getRuntime() {
            return this.runtime;
        }

        public final String getSlug() {
            return this.slug;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this.id) * 31, 31, this.title);
            String str = this.overview;
            int iC2 = sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug);
            Images images = this.images;
            int iC3 = sc0.c(cd2.i(this.quality, cd2.i(this.genres, sc0.c(sc0.c((iC2 + (images == null ? 0 : images.hashCode())) * 31, 31, this.trailer), 31, this.rating), 31), 31), 31, this.type);
            String str2 = this.releaseDate;
            return this.runtime.hashCode() + ((iC3 + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            int i = this.id;
            String str = this.title;
            String str2 = this.overview;
            String str3 = this.slug;
            Images images = this.images;
            String str4 = this.trailer;
            String str5 = this.rating;
            List<Integer> list = this.genres;
            List<Integer> list2 = this.quality;
            String str6 = this.type;
            String str7 = this.releaseDate;
            String str8 = this.runtime;
            StringBuilder sbH = u95.h("FanItem(id=", ", title=", str, ", overview=", i);
            sc0.u(sbH, str2, ", slug=", str3, ", images=");
            sbH.append(images);
            sbH.append(", trailer=");
            sbH.append(str4);
            sbH.append(", rating=");
            sbH.append(str5);
            sbH.append(", genres=");
            sbH.append(list);
            sbH.append(", quality=");
            sbH.append(list2);
            sbH.append(", type=");
            sbH.append(str6);
            sbH.append(", releaseDate=");
            return u95.g(sbH, str7, ", runtime=", str8, ")");
        }

        public FanItem(int i, String str, String str2, String str3, Images images, String str4, String str5, List<Integer> list, List<Integer> list2, String str6, String str7, String str8) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(str4, "trailer");
            xv1.f(str5, "rating");
            xv1.f(list, "genres");
            xv1.f(list2, "quality");
            xv1.f(str6, "type");
            xv1.f(str8, "runtime");
            this.id = i;
            this.title = str;
            this.overview = str2;
            this.slug = str3;
            this.images = images;
            this.trailer = str4;
            this.rating = str5;
            this.genres = list;
            this.quality = list2;
            this.type = str6;
            this.releaseDate = str7;
            this.runtime = str8;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ FanItem(int i, String str, String str2, String str3, Images images, String str4, String str5, List list, List list2, String str6, String str7, String str8, int i2, tp0 tp0Var) {
            i = (i2 & 1) != 0 ? 0 : i;
            String str9 = (i2 & 2) != 0 ? "" : str;
            String str10 = (i2 & 4) != 0 ? null : str2;
            String str11 = (i2 & 8) != 0 ? "" : str3;
            Images images2 = (i2 & 16) != 0 ? null : images;
            String str12 = (i2 & 32) != 0 ? "" : str4;
            String str13 = (i2 & 64) != 0 ? "" : str5;
            int i3 = i2 & 128;
            List list3 = j21.R;
            this(i, str9, str10, str11, images2, str12, str13, i3 != 0 ? list3 : list, (i2 & 256) == 0 ? list2 : list3, (i2 & 512) != 0 ? "" : str6, (i2 & 1024) == 0 ? str7 : null, (i2 & 2048) != 0 ? "" : str8);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Images {
        private final String backdrop;
        private final String poster;

        /* JADX WARN: Multi-variable type inference failed */
        public Images() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Images copy$default(Images images, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = images.poster;
            }
            if ((i & 2) != 0) {
                str2 = images.backdrop;
            }
            return images.copy(str, str2);
        }

        public final String component1() {
            return this.poster;
        }

        public final String component2() {
            return this.backdrop;
        }

        public final Images copy(String str, String str2) {
            return new Images(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Images)) {
                return false;
            }
            Images images = (Images) obj;
            return xv1.a(this.poster, images.poster) && xv1.a(this.backdrop, images.backdrop);
        }

        public final String getBackdrop() {
            return this.backdrop;
        }

        public final String getPoster() {
            return this.poster;
        }

        public int hashCode() {
            String str = this.poster;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.backdrop;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return cd2.B("Images(poster=", this.poster, ", backdrop=", this.backdrop, ")");
        }

        public Images(String str, String str2) {
            this.poster = str;
            this.backdrop = str2;
        }

        public /* synthetic */ Images(String str, String str2, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ListingData {
        private final List<FanItem> posts;

        /* JADX WARN: Multi-variable type inference failed */
        public ListingData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListingData copy$default(ListingData listingData, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = listingData.posts;
            }
            return listingData.copy(list);
        }

        public final List<FanItem> component1() {
            return this.posts;
        }

        public final ListingData copy(List<FanItem> list) {
            xv1.f(list, "posts");
            return new ListingData(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ListingData) && xv1.a(this.posts, ((ListingData) obj).posts);
        }

        public final List<FanItem> getPosts() {
            return this.posts;
        }

        public int hashCode() {
            return this.posts.hashCode();
        }

        public String toString() {
            return "ListingData(posts=" + this.posts + ")";
        }

        public ListingData(List<FanItem> list) {
            xv1.f(list, "posts");
            this.posts = list;
        }

        public /* synthetic */ ListingData(List list, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? j21.R : list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PlayerData {
        private final List<Embed> embeds;

        /* JADX WARN: Multi-variable type inference failed */
        public PlayerData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlayerData copy$default(PlayerData playerData, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = playerData.embeds;
            }
            return playerData.copy(list);
        }

        public final List<Embed> component1() {
            return this.embeds;
        }

        public final PlayerData copy(List<Embed> list) {
            xv1.f(list, "embeds");
            return new PlayerData(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlayerData) && xv1.a(this.embeds, ((PlayerData) obj).embeds);
        }

        public final List<Embed> getEmbeds() {
            return this.embeds;
        }

        public int hashCode() {
            return this.embeds.hashCode();
        }

        public String toString() {
            return "PlayerData(embeds=" + this.embeds + ")";
        }

        public PlayerData(List<Embed> list) {
            xv1.f(list, "embeds");
            this.embeds = list;
        }

        public /* synthetic */ PlayerData(List list, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? j21.R : list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build() {
                r74 r74VarF = t00.f(FanpelisProvider.API_URL);
                r74VarF.p(dj1.a());
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.b(30L, timeUnit);
                tt2VarA.e(30L, timeUnit);
                r74VarF.S = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object player$default(Service service, int i, int i2, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: player");
                }
                if ((i3 & 2) != 0) {
                    i2 = 1;
                }
                return service.player(i, i2, qj0Var);
            }

            public static /* synthetic */ Object taxonomy$default(Service service, String str, String str2, int i, String str3, int i2, qj0 qj0Var, int i3, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: taxonomy");
                }
                if ((i3 & 8) != 0) {
                    str3 = "movies,tvshows,animes";
                }
                return service.taxonomy(str, str2, i, str3, (i3 & 16) != 0 ? 16 : i2, qj0Var);
            }
        }

        @mg1("episodes")
        Object episodes(@me3("post_id") int i, qj0<? super ApiResponse<List<FanEpisode>>> qj0Var);

        @mg1("listing")
        Object listing(@me3(TMDb3.Params.Key.PAGE) int i, @me3("post_type") String str, @me3("posts_per_page") int i2, qj0<? super ApiResponse<ListingData>> qj0Var);

        @mg1("player")
        Object player(@me3("post_id") int i, @me3("_any") int i2, qj0<? super ApiResponse<PlayerData>> qj0Var);

        @mg1("search")
        Object search(@me3("query") String str, @me3(TMDb3.Params.Key.PAGE) int i, @me3("post_type") String str2, @me3("posts_per_page") int i2, qj0<? super ApiResponse<ListingData>> qj0Var);

        @mg1("single")
        Object single(@me3("post_name") String str, @me3("post_type") String str2, qj0<? super ApiResponse<FanItem>> qj0Var);

        @mg1("listing")
        Object taxonomy(@me3("tax") String str, @me3("term") String str2, @me3(TMDb3.Params.Key.PAGE) int i, @me3("post_type") String str3, @me3("posts_per_page") int i2, qj0<? super ApiResponse<ListingData>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {78}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {85}, m = "getGenre")
    public static final class C01691 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01691(qj0<? super C01691> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {40, 41}, m = "getHome")
    public static final class C01701 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01701(qj0<? super C01701> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {67}, m = "getMovie")
    public static final class C01711 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01711(qj0<? super C01711> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {61}, m = "getMovies")
    public static final class C01721 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01721(qj0<? super C01721> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {90}, m = "getPeople")
    public static final class C01731 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01731(qj0<? super C01731> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {96, 100}, m = "getServers")
    public static final class C01741 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01741(qj0<? super C01741> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {70, 71}, m = "getTvShow")
    public static final class C01751 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01751(qj0<? super C01751> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {64}, m = "getTvShows")
    public static final class C01761 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01761(qj0<? super C01761> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {51}, m = "search")
    public static final class C01771 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01771(qj0<? super C01771> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.search(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FanpelisProvider$withEpisodes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FanpelisProvider", f = "FanpelisProvider.kt", l = {113}, m = "withEpisodes")
    public static final class C01781 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01781(qj0<? super C01781> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FanpelisProvider.this.withEpisodes(null, 0, this);
        }
    }

    private FanpelisProvider() {
    }

    private final String image(String str) {
        if (str != null) {
            if (c24.J(str)) {
                str = null;
            }
            if (str != null) {
                if (!c24.c0(str, '/')) {
                    str = "/".concat(str);
                }
                return t00.z("https://fanpelis.to//wp-content/uploads", str);
            }
        }
        return null;
    }

    private final Episode toEpisode(FanEpisode fanEpisode) {
        return new Episode(String.valueOf(fanEpisode.getId()), fanEpisode.getEpisodeNumber(), fanEpisode.getTitle(), null, image(fanEpisode.getStillPath()), fanEpisode.getOverview(), null, null, 200, null);
    }

    private final Movie toMovie(FanItem fanItem) {
        String slug = fanItem.getSlug();
        String title = fanItem.getTitle();
        String overview = fanItem.getOverview();
        String releaseDate = fanItem.getReleaseDate();
        Double dG = i24.g(fanItem.getRuntime());
        Integer numValueOf = dG != null ? Integer.valueOf((int) dG.doubleValue()) : null;
        String trailer = fanItem.getTrailer();
        if (c24.J(trailer)) {
            trailer = null;
        }
        String strConcat = trailer != null ? "https://www.youtube.com/watch?v=".concat(trailer) : null;
        Integer num = (Integer) ic0.V(fanItem.getQuality());
        String string = num != null ? num.toString() : null;
        Double dG2 = i24.g(fanItem.getRating());
        Images images = fanItem.getImages();
        String strImage = image(images != null ? images.getPoster() : null);
        Images images2 = fanItem.getImages();
        String strImage2 = image(images2 != null ? images2.getBackdrop() : null);
        List<Integer> genres = fanItem.getGenres();
        ArrayList arrayList = new ArrayList(kc0.B(genres, 10));
        Iterator<T> it = genres.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(new Genre(String.valueOf(iIntValue), String.valueOf(iIntValue), null, 4, null));
        }
        return new Movie(slug, title, overview, releaseDate, numValueOf, strConcat, string, dG2, strImage, strImage2, null, null, arrayList, null, null, null, false, 125952, null);
    }

    private final Show toShow(FanItem fanItem) {
        String type = fanItem.getType();
        int iHashCode = type.hashCode();
        if (iHashCode != -1413116289) {
            if (iHashCode == -1068259517) {
                if (type.equals("movies")) {
                    return toMovie(fanItem);
                }
                return null;
            }
            if (iHashCode != -936101932 || !type.equals("tvshows")) {
                return null;
            }
        } else if (!type.equals("animes")) {
            return null;
        }
        return toTvShow(fanItem);
    }

    private final TvShow toTvShow(FanItem fanItem) {
        String slug = fanItem.getSlug();
        String title = fanItem.getTitle();
        String overview = fanItem.getOverview();
        String releaseDate = fanItem.getReleaseDate();
        Double dG = i24.g(fanItem.getRuntime());
        Integer numValueOf = dG != null ? Integer.valueOf((int) dG.doubleValue()) : null;
        String trailer = fanItem.getTrailer();
        if (c24.J(trailer)) {
            trailer = null;
        }
        String strConcat = trailer != null ? "https://www.youtube.com/watch?v=".concat(trailer) : null;
        Integer num = (Integer) ic0.V(fanItem.getQuality());
        String string = num != null ? num.toString() : null;
        Double dG2 = i24.g(fanItem.getRating());
        Images images = fanItem.getImages();
        String strImage = image(images != null ? images.getPoster() : null);
        Images images2 = fanItem.getImages();
        String strImage2 = image(images2 != null ? images2.getBackdrop() : null);
        List<Integer> genres = fanItem.getGenres();
        ArrayList arrayList = new ArrayList(kc0.B(genres, 10));
        Iterator<T> it = genres.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(new Genre(String.valueOf(iIntValue), String.valueOf(iIntValue), null, 4, null));
        }
        return new TvShow(slug, title, overview, releaseDate, numValueOf, strConcat, string, dG2, strImage, strImage2, null, null, null, arrayList, null, null, null, false, 252928, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object withEpisodes(TvShow tvShow, int i, qj0<? super TvShow> qj0Var) {
        C01781 c01781;
        TvShow tvShow2;
        int i2 = i;
        if (qj0Var instanceof C01781) {
            c01781 = (C01781) qj0Var;
            int i3 = c01781.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01781.label = i3 - Integer.MIN_VALUE;
            } else {
                c01781 = new C01781(qj0Var);
            }
        } else {
            c01781 = new C01781(qj0Var);
        }
        Object objEpisodes = c01781.result;
        tk0 tk0Var = tk0.R;
        int i4 = c01781.label;
        if (i4 == 0) {
            o56.d(objEpisodes);
            Service service2 = service;
            c01781.L$0 = tvShow;
            c01781.I$0 = i2;
            c01781.label = 1;
            objEpisodes = service2.episodes(i2, c01781);
            if (objEpisodes == tk0Var) {
                return tk0Var;
            }
            tvShow2 = tvShow;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c01781.I$0;
            tvShow2 = (TvShow) c01781.L$0;
            o56.d(objEpisodes);
        }
        Iterable iterable = (List) ((ApiResponse) objEpisodes).getData();
        if (iterable == null) {
            iterable = j21.R;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : iterable) {
            Integer num = new Integer(((FanEpisode) obj).getSeasonNumber());
            Object arrayList = linkedHashMap.get(num);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(num, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        TreeMap treeMap = new TreeMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList(treeMap.size());
        for (Map.Entry entry : treeMap.entrySet()) {
            Integer num2 = (Integer) entry.getKey();
            List list = (List) entry.getValue();
            String str = i2 + "|" + num2;
            xv1.c(num2);
            int iIntValue = num2.intValue();
            xv1.c(list);
            List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FanpelisProvider$withEpisodes$lambda$20$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((FanpelisProvider.FanEpisode) t).getEpisodeNumber()), Integer.valueOf(((FanpelisProvider.FanEpisode) t2).getEpisodeNumber()));
                }
            }, list);
            FanpelisProvider fanpelisProvider = INSTANCE;
            ArrayList arrayList3 = new ArrayList(kc0.B(listO0, 10));
            Iterator it = listO0.iterator();
            while (it.hasNext()) {
                arrayList3.add(fanpelisProvider.toEpisode((FanEpisode) it.next()));
            }
            arrayList2.add(new Season(str, iIntValue, null, null, null, arrayList3, 28, null));
        }
        String id = tvShow2.getId();
        String title = tvShow2.getTitle();
        String overview = tvShow2.getOverview();
        Calendar released = tvShow2.getReleased();
        return new TvShow(id, title, overview, released != null ? new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(released.getTime()) : null, tvShow2.getRuntime(), tvShow2.getTrailer(), tvShow2.getQuality(), tvShow2.getRating(), tvShow2.getPoster(), tvShow2.getBanner(), null, null, arrayList2, tvShow2.getGenres(), null, tvShow2.getCast(), null, false, 216064, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        Integer numK;
        Integer numK2;
        int iIntValue;
        FanpelisProvider fanpelisProvider;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object objEpisodes = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        List list = j21.R;
        if (i2 == 0) {
            o56.d(objEpisodes);
            List listZ = c24.Z(str, new char[]{'|'}, 2);
            String str2 = (String) ic0.V(listZ);
            if (str2 != null && (numK = j24.k(str2)) != null) {
                int iIntValue2 = numK.intValue();
                String str3 = (String) ic0.W(1, listZ);
                if (str3 != null && (numK2 = j24.k(str3)) != null) {
                    iIntValue = numK2.intValue();
                    Service service2 = service;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.I$0 = iIntValue;
                    anonymousClass1.label = 1;
                    objEpisodes = service2.episodes(iIntValue2, anonymousClass1);
                    if (objEpisodes == tk0Var) {
                        return tk0Var;
                    }
                    fanpelisProvider = this;
                }
            }
            return list;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        iIntValue = anonymousClass1.I$0;
        fanpelisProvider = (FanpelisProvider) anonymousClass1.L$0;
        o56.d(objEpisodes);
        List list2 = (List) ((ApiResponse) objEpisodes).getData();
        if (list2 != null) {
            list = list2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FanEpisode) obj).getSeasonNumber() == iIntValue) {
                arrayList.add(obj);
            }
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FanpelisProvider$getEpisodesBySeason$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((FanpelisProvider.FanEpisode) t).getEpisodeNumber()), Integer.valueOf(((FanpelisProvider.FanEpisode) t2).getEpisodeNumber()));
            }
        }, arrayList);
        ArrayList arrayList2 = new ArrayList(kc0.B(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList2.add(fanpelisProvider.toEpisode((FanEpisode) it.next()));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C01691 c01691;
        FanpelisProvider fanpelisProvider;
        String str2;
        if (qj0Var instanceof C01691) {
            c01691 = (C01691) qj0Var;
            int i2 = c01691.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01691.label = i2 - Integer.MIN_VALUE;
            } else {
                c01691 = new C01691(qj0Var);
            }
        } else {
            c01691 = new C01691(qj0Var);
        }
        C01691 c01692 = c01691;
        Object objTaxonomy$default = c01692.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01692.label;
        if (i3 == 0) {
            o56.d(objTaxonomy$default);
            Service service2 = service;
            c01692.L$0 = this;
            c01692.L$1 = str;
            c01692.label = 1;
            objTaxonomy$default = Service.DefaultImpls.taxonomy$default(service2, "genres", str, i, null, 0, c01692, 24, null);
            if (objTaxonomy$default == tk0Var) {
                return tk0Var;
            }
            fanpelisProvider = this;
            str2 = str;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01692.L$1;
            fanpelisProvider = (FanpelisProvider) c01692.L$0;
            o56.d(objTaxonomy$default);
        }
        ListingData listingData = (ListingData) ((ApiResponse) objTaxonomy$default).getData();
        List<FanItem> posts = listingData != null ? listingData.getPosts() : null;
        if (posts == null) {
            posts = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = posts.iterator();
        while (it.hasNext()) {
            Show show = fanpelisProvider.toShow((FanItem) it.next());
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new Genre(str2, str2, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8 A[LOOP:0: B:37:0x00a2->B:39:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[LOOP:1: B:41:0x00ca->B:43:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[LOOP:2: B:45:0x00f2->B:47:0x00f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01701 c01701;
        FanpelisProvider fanpelisProvider;
        List<FanItem> list;
        FanpelisProvider fanpelisProvider2;
        List<FanItem> posts;
        ArrayList arrayList;
        Iterator<T> it;
        ArrayList arrayList2;
        Iterator<T> it2;
        ArrayList arrayList3;
        Iterator<T> it3;
        ArrayList arrayList4;
        if (qj0Var instanceof C01701) {
            c01701 = (C01701) qj0Var;
            int i = c01701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01701.label = i - Integer.MIN_VALUE;
            } else {
                c01701 = new C01701(qj0Var);
            }
        } else {
            c01701 = new C01701(qj0Var);
        }
        Object objListing = c01701.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01701.label;
        List<FanItem> list2 = j21.R;
        if (i2 == 0) {
            o56.d(objListing);
            Service service2 = service;
            c01701.L$0 = this;
            c01701.label = 1;
            objListing = service2.listing(1, "movies", 16, c01701);
            if (objListing != tk0Var) {
                fanpelisProvider = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            fanpelisProvider = (FanpelisProvider) c01701.L$0;
            o56.d(objListing);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c01701.L$1;
            fanpelisProvider2 = (FanpelisProvider) c01701.L$0;
            o56.d(objListing);
        }
        ListingData listingData = (ListingData) ((ApiResponse) objListing).getData();
        posts = listingData != null ? listingData.getPosts() : null;
        if (posts != null) {
            list2 = posts;
        }
        arrayList = new ArrayList(kc0.B(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(fanpelisProvider2.toMovie((FanItem) it.next()));
        }
        Category category = new Category("", arrayList);
        arrayList2 = new ArrayList(kc0.B(list, 10));
        it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(fanpelisProvider2.toMovie((FanItem) it2.next()));
        }
        Category category2 = new Category("Últimas películas", arrayList2);
        arrayList3 = new ArrayList(kc0.B(list2, 10));
        it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(fanpelisProvider2.toTvShow((FanItem) it3.next()));
        }
        List listV = jc0.v(category, category2, new Category("Últimas series", arrayList3));
        arrayList4 = new ArrayList();
        for (Object obj : listV) {
            if (!((Category) obj).getList().isEmpty()) {
                arrayList4.add(obj);
            }
        }
        return arrayList4;
        ListingData listingData2 = (ListingData) ((ApiResponse) objListing).getData();
        List<FanItem> posts2 = listingData2 != null ? listingData2.getPosts() : null;
        if (posts2 == null) {
            posts2 = list2;
        }
        Service service3 = service;
        c01701.L$0 = fanpelisProvider;
        c01701.L$1 = posts2;
        c01701.label = 2;
        Object objListing2 = service3.listing(1, "tvshows", 16, c01701);
        if (objListing2 != tk0Var) {
            list = posts2;
            objListing = objListing2;
            fanpelisProvider2 = fanpelisProvider;
            ListingData listingData3 = (ListingData) ((ApiResponse) objListing).getData();
            if (listingData3 != null) {
            }
            if (posts != null) {
                list2 = posts;
            }
            arrayList = new ArrayList(kc0.B(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(fanpelisProvider2.toMovie((FanItem) it.next()));
            }
            Category category3 = new Category("", arrayList);
            arrayList2 = new ArrayList(kc0.B(list, 10));
            it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(fanpelisProvider2.toMovie((FanItem) it2.next()));
            }
            Category category4 = new Category("Últimas películas", arrayList2);
            arrayList3 = new ArrayList(kc0.B(list2, 10));
            it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(fanpelisProvider2.toTvShow((FanItem) it3.next()));
            }
            List listV2 = jc0.v(category3, category4, new Category("Últimas series", arrayList3));
            arrayList4 = new ArrayList();
            while (r10.hasNext()) {
                if (!((Category) obj).getList().isEmpty()) {
                    arrayList4.add(obj);
                }
            }
            return arrayList4;
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01711 c01711;
        FanpelisProvider fanpelisProvider;
        Movie movie;
        String str2 = str;
        if (qj0Var instanceof C01711) {
            c01711 = (C01711) qj0Var;
            int i = c01711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01711.label = i - Integer.MIN_VALUE;
            } else {
                c01711 = new C01711(qj0Var);
            }
        } else {
            c01711 = new C01711(qj0Var);
        }
        Object objSingle = c01711.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01711.label;
        if (i2 == 0) {
            o56.d(objSingle);
            Service service2 = service;
            c01711.L$0 = this;
            c01711.L$1 = str2;
            c01711.label = 1;
            objSingle = service2.single(str2, "movies", c01711);
            if (objSingle == tk0Var) {
                return tk0Var;
            }
            fanpelisProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01711.L$1;
            fanpelisProvider = (FanpelisProvider) c01711.L$0;
            o56.d(objSingle);
        }
        String str3 = str2;
        FanItem fanItem = (FanItem) ((ApiResponse) objSingle).getData();
        return (fanItem == null || (movie = fanpelisProvider.toMovie(fanItem)) == null) ? new Movie(str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131070, null) : movie;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01721 c01721;
        FanpelisProvider fanpelisProvider;
        if (qj0Var instanceof C01721) {
            c01721 = (C01721) qj0Var;
            int i2 = c01721.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01721.label = i2 - Integer.MIN_VALUE;
            } else {
                c01721 = new C01721(qj0Var);
            }
        } else {
            c01721 = new C01721(qj0Var);
        }
        Object objListing = c01721.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01721.label;
        if (i3 == 0) {
            o56.d(objListing);
            Service service2 = service;
            c01721.L$0 = this;
            c01721.label = 1;
            objListing = service2.listing(i, "movies", 16, c01721);
            if (objListing == tk0Var) {
                return tk0Var;
            }
            fanpelisProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fanpelisProvider = (FanpelisProvider) c01721.L$0;
            o56.d(objListing);
        }
        ListingData listingData = (ListingData) ((ApiResponse) objListing).getData();
        List<FanItem> posts = listingData != null ? listingData.getPosts() : null;
        if (posts == null) {
            posts = j21.R;
        }
        ArrayList arrayList = new ArrayList(kc0.B(posts, 10));
        Iterator<T> it = posts.iterator();
        while (it.hasNext()) {
            arrayList.add(fanpelisProvider.toMovie((FanItem) it.next()));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C01731 c01731;
        FanpelisProvider fanpelisProvider;
        String str2;
        if (qj0Var instanceof C01731) {
            c01731 = (C01731) qj0Var;
            int i2 = c01731.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01731.label = i2 - Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(qj0Var);
            }
        } else {
            c01731 = new C01731(qj0Var);
        }
        C01731 c01732 = c01731;
        Object objTaxonomy$default = c01732.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01732.label;
        if (i3 == 0) {
            o56.d(objTaxonomy$default);
            Service service2 = service;
            c01732.L$0 = this;
            c01732.L$1 = str;
            c01732.label = 1;
            objTaxonomy$default = Service.DefaultImpls.taxonomy$default(service2, "cast", str, i, null, 0, c01732, 24, null);
            if (objTaxonomy$default == tk0Var) {
                return tk0Var;
            }
            fanpelisProvider = this;
            str2 = str;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c01732.L$1;
            fanpelisProvider = (FanpelisProvider) c01732.L$0;
            o56.d(objTaxonomy$default);
            str2 = str3;
        }
        ListingData listingData = (ListingData) ((ApiResponse) objTaxonomy$default).getData();
        List<FanItem> posts = listingData != null ? listingData.getPosts() : null;
        if (posts == null) {
            posts = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = posts.iterator();
        while (it.hasNext()) {
            Show show = fanpelisProvider.toShow((FanItem) it.next());
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new People(str2, str2, null, null, null, null, null, arrayList, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r12 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if (r12 == r0) goto L34;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r10, com.streamflixreborn.streamflix.models.Video.Type r11, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r12) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FanpelisProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C01751 c01751;
        FanpelisProvider fanpelisProvider;
        String str2 = str;
        if (qj0Var instanceof C01751) {
            c01751 = (C01751) qj0Var;
            int i = c01751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01751.label = i - Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(qj0Var);
            }
        } else {
            c01751 = new C01751(qj0Var);
        }
        Object objSingle = c01751.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01751.label;
        if (i2 == 0) {
            o56.d(objSingle);
            Service service2 = service;
            c01751.L$0 = this;
            c01751.L$1 = str2;
            c01751.label = 1;
            objSingle = service2.single(str2, "tvshows", c01751);
            if (objSingle != tk0Var) {
                fanpelisProvider = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objSingle);
            return objSingle;
        }
        str2 = (String) c01751.L$1;
        fanpelisProvider = (FanpelisProvider) c01751.L$0;
        o56.d(objSingle);
        String str3 = str2;
        FanItem fanItem = (FanItem) ((ApiResponse) objSingle).getData();
        if (fanItem == null) {
            return new TvShow(str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262142, null);
        }
        TvShow tvShow = fanpelisProvider.toTvShow(fanItem);
        int id = fanItem.getId();
        c01751.L$0 = null;
        c01751.L$1 = null;
        c01751.label = 2;
        Object objWithEpisodes = fanpelisProvider.withEpisodes(tvShow, id, c01751);
        return objWithEpisodes == tk0Var ? tk0Var : objWithEpisodes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01761 c01761;
        FanpelisProvider fanpelisProvider;
        if (qj0Var instanceof C01761) {
            c01761 = (C01761) qj0Var;
            int i2 = c01761.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01761.label = i2 - Integer.MIN_VALUE;
            } else {
                c01761 = new C01761(qj0Var);
            }
        } else {
            c01761 = new C01761(qj0Var);
        }
        Object objListing = c01761.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01761.label;
        if (i3 == 0) {
            o56.d(objListing);
            Service service2 = service;
            c01761.L$0 = this;
            c01761.label = 1;
            objListing = service2.listing(i, "tvshows", 16, c01761);
            if (objListing == tk0Var) {
                return tk0Var;
            }
            fanpelisProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fanpelisProvider = (FanpelisProvider) c01761.L$0;
            o56.d(objListing);
        }
        ListingData listingData = (ListingData) ((ApiResponse) objListing).getData();
        List<FanItem> posts = listingData != null ? listingData.getPosts() : null;
        if (posts == null) {
            posts = j21.R;
        }
        ArrayList arrayList = new ArrayList(kc0.B(posts, 10));
        Iterator<T> it = posts.iterator();
        while (it.hasNext()) {
            arrayList.add(fanpelisProvider.toTvShow((FanItem) it.next()));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        Extractor.Companion companion = Extractor.Companion;
        String src = server.getSrc();
        if (c24.J(src)) {
            src = server.getId();
        }
        return companion.extract(src, server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01771 c01771;
        AppAdapter.Item tvShow;
        if (qj0Var instanceof C01771) {
            c01771 = (C01771) qj0Var;
            int i2 = c01771.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01771.label = i2 - Integer.MIN_VALUE;
            } else {
                c01771 = new C01771(qj0Var);
            }
        } else {
            c01771 = new C01771(qj0Var);
        }
        C01771 c01772 = c01771;
        Object objSearch = c01772.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01772.label;
        List<FanItem> list = j21.R;
        if (i3 == 0) {
            o56.d(objSearch);
            if (c24.J(str)) {
                return list;
            }
            Service service2 = service;
            c01772.label = 1;
            objSearch = service2.search(str, i, "movies,tvshows,animes", 16, c01772);
            if (objSearch == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objSearch);
        }
        ListingData listingData = (ListingData) ((ApiResponse) objSearch).getData();
        List<FanItem> posts = listingData != null ? listingData.getPosts() : null;
        if (posts != null) {
            list = posts;
        }
        ArrayList arrayList = new ArrayList();
        for (FanItem fanItem : list) {
            String type = fanItem.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -1413116289) {
                if (iHashCode != -1068259517) {
                    if (iHashCode == -936101932 && type.equals("tvshows")) {
                        tvShow = INSTANCE.toTvShow(fanItem);
                    }
                } else if (type.equals("movies")) {
                    tvShow = INSTANCE.toMovie(fanItem);
                }
                tvShow = null;
            } else if (type.equals("animes")) {
                tvShow = INSTANCE.toTvShow(fanItem);
            } else {
                tvShow = null;
            }
            if (tvShow != null) {
                arrayList.add(tvShow);
            }
        }
        return arrayList;
    }
}
