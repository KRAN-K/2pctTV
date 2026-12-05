package com.streamflixreborn.streamflix.providers;

import android.net.Uri;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.extractors.NekostreamExtractor;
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
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.dj1;
import defpackage.dm3;
import defpackage.f11;
import defpackage.hl0;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnikotoProvider implements Provider {
    private static final String AJAX_ACCEPT = "application/json, text/javascript, */*; q=0.01";
    private static final String COUNTRY_COOKIE = "country_code=US";
    public static final AnikotoProvider INSTANCE;
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AjaxHtmlResponse {
        private final String result;
        private final Integer status;

        /* JADX WARN: Multi-variable type inference failed */
        public AjaxHtmlResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ AjaxHtmlResponse copy$default(AjaxHtmlResponse ajaxHtmlResponse, Integer num, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = ajaxHtmlResponse.status;
            }
            if ((i & 2) != 0) {
                str = ajaxHtmlResponse.result;
            }
            return ajaxHtmlResponse.copy(num, str);
        }

        public final Integer component1() {
            return this.status;
        }

        public final String component2() {
            return this.result;
        }

        public final AjaxHtmlResponse copy(Integer num, String str) {
            return new AjaxHtmlResponse(num, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AjaxHtmlResponse)) {
                return false;
            }
            AjaxHtmlResponse ajaxHtmlResponse = (AjaxHtmlResponse) obj;
            return xv1.a(this.status, ajaxHtmlResponse.status) && xv1.a(this.result, ajaxHtmlResponse.result);
        }

        public final String getResult() {
            return this.result;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public int hashCode() {
            Integer num = this.status;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.result;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "AjaxHtmlResponse(status=" + this.status + ", result=" + this.result + ")";
        }

        public AjaxHtmlResponse(Integer num, String str) {
            this.status = num;
            this.result = str;
        }

        public /* synthetic */ AjaxHtmlResponse(Integer num, String str, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Detail {
        private final String banner;
        private final List<Genre> genres;
        private final String overview;
        private final String poster;
        private final String quality;
        private final Double rating;
        private final List<Show> recommendations;
        private final String released;
        private final Integer runtime;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public Detail(String str, String str2, String str3, Integer num, String str4, Double d, String str5, String str6, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            this.title = str;
            this.overview = str2;
            this.released = str3;
            this.runtime = num;
            this.quality = str4;
            this.rating = d;
            this.poster = str5;
            this.banner = str6;
            this.genres = list;
            this.recommendations = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Detail copy$default(Detail detail, String str, String str2, String str3, Integer num, String str4, Double d, String str5, String str6, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = detail.title;
            }
            if ((i & 2) != 0) {
                str2 = detail.overview;
            }
            if ((i & 4) != 0) {
                str3 = detail.released;
            }
            if ((i & 8) != 0) {
                num = detail.runtime;
            }
            if ((i & 16) != 0) {
                str4 = detail.quality;
            }
            if ((i & 32) != 0) {
                d = detail.rating;
            }
            if ((i & 64) != 0) {
                str5 = detail.poster;
            }
            if ((i & 128) != 0) {
                str6 = detail.banner;
            }
            if ((i & 256) != 0) {
                list = detail.genres;
            }
            if ((i & 512) != 0) {
                list2 = detail.recommendations;
            }
            List list3 = list;
            List list4 = list2;
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            Double d2 = d;
            return detail.copy(str, str2, str3, num, str9, d2, str7, str8, list3, list4);
        }

        public final String component1() {
            return this.title;
        }

        public final List<Show> component10() {
            return this.recommendations;
        }

        public final String component2() {
            return this.overview;
        }

        public final String component3() {
            return this.released;
        }

        public final Integer component4() {
            return this.runtime;
        }

        public final String component5() {
            return this.quality;
        }

        public final Double component6() {
            return this.rating;
        }

        public final String component7() {
            return this.poster;
        }

        public final String component8() {
            return this.banner;
        }

        public final List<Genre> component9() {
            return this.genres;
        }

        public final Detail copy(String str, String str2, String str3, Integer num, String str4, Double d, String str5, String str6, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            return new Detail(str, str2, str3, num, str4, d, str5, str6, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) obj;
            return xv1.a(this.title, detail.title) && xv1.a(this.overview, detail.overview) && xv1.a(this.released, detail.released) && xv1.a(this.runtime, detail.runtime) && xv1.a(this.quality, detail.quality) && xv1.a(this.rating, detail.rating) && xv1.a(this.poster, detail.poster) && xv1.a(this.banner, detail.banner) && xv1.a(this.genres, detail.genres) && xv1.a(this.recommendations, detail.recommendations);
        }

        public final String getBanner() {
            return this.banner;
        }

        public final List<Genre> getGenres() {
            return this.genres;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final String getQuality() {
            return this.quality;
        }

        public final Double getRating() {
            return this.rating;
        }

        public final List<Show> getRecommendations() {
            return this.recommendations;
        }

        public final String getReleased() {
            return this.released;
        }

        public final Integer getRuntime() {
            return this.runtime;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.overview;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.released;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.runtime;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.quality;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.rating;
            int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
            String str4 = this.poster;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.banner;
            return this.recommendations.hashCode() + cd2.i(this.genres, (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.overview;
            String str3 = this.released;
            Integer num = this.runtime;
            String str4 = this.quality;
            Double d = this.rating;
            String str5 = this.poster;
            String str6 = this.banner;
            List<Genre> list = this.genres;
            List<Show> list2 = this.recommendations;
            StringBuilder sbT = t00.t("Detail(title=", str, ", overview=", str2, ", released=");
            sbT.append(str3);
            sbT.append(", runtime=");
            sbT.append(num);
            sbT.append(", quality=");
            sbT.append(str4);
            sbT.append(", rating=");
            sbT.append(d);
            sbT.append(", poster=");
            sc0.u(sbT, str5, ", banner=", str6, ", genres=");
            sbT.append(list);
            sbT.append(", recommendations=");
            sbT.append(list2);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ServerLinkResponse {
        private final ServerLink result;
        private final Integer status;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ServerLink {
            private final String url;

            /* JADX WARN: Multi-variable type inference failed */
            public ServerLink() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ ServerLink copy$default(ServerLink serverLink, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = serverLink.url;
                }
                return serverLink.copy(str);
            }

            public final String component1() {
                return this.url;
            }

            public final ServerLink copy(String str) {
                return new ServerLink(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ServerLink) && xv1.a(this.url, ((ServerLink) obj).url);
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.url;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return cd2.p("ServerLink(url=", this.url, ")");
            }

            public ServerLink(String str) {
                this.url = str;
            }

            public /* synthetic */ ServerLink(String str, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ServerLinkResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ServerLinkResponse copy$default(ServerLinkResponse serverLinkResponse, Integer num, ServerLink serverLink, int i, Object obj) {
            if ((i & 1) != 0) {
                num = serverLinkResponse.status;
            }
            if ((i & 2) != 0) {
                serverLink = serverLinkResponse.result;
            }
            return serverLinkResponse.copy(num, serverLink);
        }

        public final Integer component1() {
            return this.status;
        }

        public final ServerLink component2() {
            return this.result;
        }

        public final ServerLinkResponse copy(Integer num, ServerLink serverLink) {
            return new ServerLinkResponse(num, serverLink);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServerLinkResponse)) {
                return false;
            }
            ServerLinkResponse serverLinkResponse = (ServerLinkResponse) obj;
            return xv1.a(this.status, serverLinkResponse.status) && xv1.a(this.result, serverLinkResponse.result);
        }

        public final ServerLink getResult() {
            return this.result;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public int hashCode() {
            Integer num = this.status;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            ServerLink serverLink = this.result;
            return iHashCode + (serverLink != null ? serverLink.hashCode() : 0);
        }

        public String toString() {
            return "ServerLinkResponse(status=" + this.status + ", result=" + this.result + ")";
        }

        public ServerLinkResponse(Integer num, ServerLink serverLink) {
            this.status = num;
            this.result = serverLink;
        }

        public /* synthetic */ ServerLinkResponse(Integer num, ServerLink serverLink, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : serverLink);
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
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.AnikotoProvider$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", NekostreamExtractor.USER_AGENT);
                        ck3VarB.d("Accept-Language", "de,en-US;q=0.9,en;q=0.8");
                        ck3VarB.d("Cookie", "country_code=US");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74Var = new r74(21);
                r74Var.w(AnikotoProvider.INSTANCE.getBaseUrl() + "/");
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.p(dj1.a());
                r74Var.S = ut2Var;
                return (Service) t00.i(r74Var, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getEpisodes$default(Service service, String str, String str2, String str3, String str4, String str5, String str6, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEpisodes");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                String str7 = str2;
                if ((i & 4) != 0) {
                    str3 = AnikotoProvider.AJAX_ACCEPT;
                }
                String str8 = str3;
                if ((i & 16) != 0) {
                    str5 = "XMLHttpRequest";
                }
                String str9 = str5;
                if ((i & 32) != 0) {
                    str6 = AnikotoProvider.COUNTRY_COOKIE;
                }
                return service.getEpisodes(str, str7, str8, str4, str9, str6, qj0Var);
            }

            public static /* synthetic */ Object getSeasons$default(Service service, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeasons");
                }
                if ((i & 2) != 0) {
                    str2 = AnikotoProvider.AJAX_ACCEPT;
                }
                String str6 = str2;
                if ((i & 8) != 0) {
                    str4 = "XMLHttpRequest";
                }
                String str7 = str4;
                if ((i & 16) != 0) {
                    str5 = AnikotoProvider.COUNTRY_COOKIE;
                }
                return service.getSeasons(str, str6, str3, str7, str5, qj0Var);
            }

            public static /* synthetic */ Object getServerLink$default(Service service, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getServerLink");
                }
                if ((i & 2) != 0) {
                    str2 = AnikotoProvider.AJAX_ACCEPT;
                }
                String str6 = str2;
                if ((i & 8) != 0) {
                    str4 = "XMLHttpRequest";
                }
                String str7 = str4;
                if ((i & 16) != 0) {
                    str5 = AnikotoProvider.COUNTRY_COOKIE;
                }
                return service.getServerLink(str, str6, str3, str7, str5, qj0Var);
            }

            public static /* synthetic */ Object getServers$default(Service service, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getServers");
                }
                if ((i & 2) != 0) {
                    str2 = AnikotoProvider.AJAX_ACCEPT;
                }
                String str6 = str2;
                if ((i & 8) != 0) {
                    str4 = "XMLHttpRequest";
                }
                String str7 = str4;
                if ((i & 16) != 0) {
                    str5 = AnikotoProvider.COUNTRY_COOKIE;
                }
                return service.getServers(str, str6, str3, str7, str5, qj0Var);
            }
        }

        @mg1("ajax/episode/list/{id}")
        Object getEpisodes(@tx2(TranslateLanguage.INDONESIAN) String str, @me3("vrf") String str2, @mk1("Accept") String str3, @mk1("Referer") String str4, @mk1("X-Requested-With") String str5, @mk1("Cookie") String str6, qj0<? super AjaxHtmlResponse> qj0Var);

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("api/seasons/{id}")
        Object getSeasons(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("Accept") String str2, @mk1("Referer") String str3, @mk1("X-Requested-With") String str4, @mk1("Cookie") String str5, qj0<? super AjaxHtmlResponse> qj0Var);

        @mg1("ajax/server")
        Object getServerLink(@me3("get") String str, @mk1("Accept") String str2, @mk1("Referer") String str3, @mk1("X-Requested-With") String str4, @mk1("Cookie") String str5, qj0<? super ServerLinkResponse> qj0Var);

        @mg1("ajax/server/list")
        Object getServers(@me3("servers") String str, @mk1("Accept") String str2, @mk1("Referer") String str3, @mk1("X-Requested-With") String str4, @mk1("Cookie") String str5, qj0<? super AjaxHtmlResponse> qj0Var);

        @mg1
        Object getStreamSources(@qv4 String str, @mk1("Referer") String str2, qj0<? super StreamSourcesResponse> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class StreamSourcesResponse {
        private final Sources sources;
        private final List<Track> tracks;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Sources {
            private final String file;

            /* JADX WARN: Multi-variable type inference failed */
            public Sources() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Sources copy$default(Sources sources, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sources.file;
                }
                return sources.copy(str);
            }

            public final String component1() {
                return this.file;
            }

            public final Sources copy(String str) {
                return new Sources(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Sources) && xv1.a(this.file, ((Sources) obj).file);
            }

            public final String getFile() {
                return this.file;
            }

            public int hashCode() {
                String str = this.file;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return cd2.p("Sources(file=", this.file, ")");
            }

            public Sources(String str) {
                this.file = str;
            }

            public /* synthetic */ Sources(String str, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StreamSourcesResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StreamSourcesResponse copy$default(StreamSourcesResponse streamSourcesResponse, Sources sources, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                sources = streamSourcesResponse.sources;
            }
            if ((i & 2) != 0) {
                list = streamSourcesResponse.tracks;
            }
            return streamSourcesResponse.copy(sources, list);
        }

        public final Sources component1() {
            return this.sources;
        }

        public final List<Track> component2() {
            return this.tracks;
        }

        public final StreamSourcesResponse copy(Sources sources, List<Track> list) {
            return new StreamSourcesResponse(sources, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamSourcesResponse)) {
                return false;
            }
            StreamSourcesResponse streamSourcesResponse = (StreamSourcesResponse) obj;
            return xv1.a(this.sources, streamSourcesResponse.sources) && xv1.a(this.tracks, streamSourcesResponse.tracks);
        }

        public final Sources getSources() {
            return this.sources;
        }

        public final List<Track> getTracks() {
            return this.tracks;
        }

        public int hashCode() {
            Sources sources = this.sources;
            int iHashCode = (sources == null ? 0 : sources.hashCode()) * 31;
            List<Track> list = this.tracks;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "StreamSourcesResponse(sources=" + this.sources + ", tracks=" + this.tracks + ")";
        }

        public StreamSourcesResponse(Sources sources, List<Track> list) {
            this.sources = sources;
            this.tracks = list;
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Track {

            /* JADX INFO: renamed from: default, reason: not valid java name */
            private final Boolean f4default;
            private final String file;
            private final String kind;
            private final String label;

            public Track(String str, String str2, String str3, Boolean bool) {
                xv1.f(str, "file");
                this.file = str;
                this.label = str2;
                this.kind = str3;
                this.f4default = bool;
            }

            public static /* synthetic */ Track copy$default(Track track, String str, String str2, String str3, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = track.file;
                }
                if ((i & 2) != 0) {
                    str2 = track.label;
                }
                if ((i & 4) != 0) {
                    str3 = track.kind;
                }
                if ((i & 8) != 0) {
                    bool = track.f4default;
                }
                return track.copy(str, str2, str3, bool);
            }

            public final String component1() {
                return this.file;
            }

            public final String component2() {
                return this.label;
            }

            public final String component3() {
                return this.kind;
            }

            public final Boolean component4() {
                return this.f4default;
            }

            public final Track copy(String str, String str2, String str3, Boolean bool) {
                xv1.f(str, "file");
                return new Track(str, str2, str3, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Track)) {
                    return false;
                }
                Track track = (Track) obj;
                return xv1.a(this.file, track.file) && xv1.a(this.label, track.label) && xv1.a(this.kind, track.kind) && xv1.a(this.f4default, track.f4default);
            }

            public final Boolean getDefault() {
                return this.f4default;
            }

            public final String getFile() {
                return this.file;
            }

            public final String getKind() {
                return this.kind;
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                int iHashCode = this.file.hashCode() * 31;
                String str = this.label;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.kind;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.f4default;
                return iHashCode3 + (bool != null ? bool.hashCode() : 0);
            }

            public String toString() {
                String str = this.file;
                String str2 = this.label;
                String str3 = this.kind;
                Boolean bool = this.f4default;
                StringBuilder sbT = t00.t("Track(file=", str, ", label=", str2, ", kind=");
                sbT.append(str3);
                sbT.append(", default=");
                sbT.append(bool);
                sbT.append(")");
                return sbT.toString();
            }

            public /* synthetic */ Track(String str, String str2, String str3, Boolean bool, int i, tp0 tp0Var) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool);
            }
        }

        public /* synthetic */ StreamSourcesResponse(Sources sources, List list, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : sources, (i & 2) != 0 ? null : list);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {216, 222}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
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
            return AnikotoProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {238}, m = "getGenre")
    public static final class C00251 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00251(qj0<? super C00251> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {45}, m = "getHome")
    public static final class C00261 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00261(qj0<? super C00261> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {146}, m = "getMovie")
    public static final class C00271 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00271(qj0<? super C00271> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {100}, m = "getMovies")
    public static final class C00281 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00281(qj0<? super C00281> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {256, 257, 265}, m = "getServers")
    public static final class C00291 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00291(qj0<? super C00291> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {165, 170}, m = "getTvShow")
    public static final class C00301 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C00301(qj0<? super C00301> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {123}, m = "getTvShows")
    public static final class C00311 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00311(qj0<? super C00311> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {285, 287}, m = "getVideo")
    public static final class C00321 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00321(qj0<? super C00321> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnikotoProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnikotoProvider", f = "AnikotoProvider.kt", l = {74, 89}, m = "search")
    public static final class C00331 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00331(qj0<? super C00331> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnikotoProvider.this.search(null, 0, this);
        }
    }

    static {
        AnikotoProvider anikotoProvider = new AnikotoProvider();
        INSTANCE = anikotoProvider;
        baseUrl = "https://anikototv.to";
        name = "Anikoto";
        logo = t00.p(anikotoProvider.getBaseUrl(), "/AnikotoTheme/assets/images/logo.png");
        language = TranslateLanguage.ENGLISH;
        service = Service.Companion.build();
    }

    private AnikotoProvider() {
    }

    private final int inferSeasonNumber(String str) {
        String str2;
        Integer numK;
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("Season\\s+(\\d+)", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD == null || (str2 = (String) ic0.W(1, b92VarD.a())) == null || (numK = j24.k(str2)) == null) {
            return 1;
        }
        return numK.intValue();
    }

    private final boolean isGenericSeasonTitle(String str) {
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("^\\s*Season\\s+\\d+\\s*$", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        return patternCompile.matcher(str).matches();
    }

    private final String itemId(AppAdapter.Item item) {
        if (item instanceof Movie) {
            return ((Movie) item).getId();
        }
        if (item instanceof TvShow) {
            return ((TvShow) item).getId();
        }
        return item instanceof Genre ? ((Genre) item).getId() : String.valueOf(item.hashCode());
    }

    private final boolean matchesSearchQuery(AppAdapter.Item item, String str) {
        String title;
        if (!(item instanceof Movie)) {
            if (item instanceof TvShow) {
                title = ((TvShow) item).getTitle();
            }
            return true;
        }
        title = ((Movie) item).getTitle();
        String searchText = toSearchText(title);
        String searchText2 = toSearchText(str);
        if (!c24.J(searchText2) && !c24.w(searchText, searchText2, false)) {
            List listA0 = c24.a0(searchText2, new String[]{" "}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA0) {
                if (((String) obj).length() > 1) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (!c24.w(searchText, (String) obj2, false)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[PHI: r6
  0x0062: PHI (r6v12 java.lang.String) = (r6v6 java.lang.String), (r6v8 java.lang.String), (r6v26 java.lang.String) binds: [B:26:0x0073, B:33:0x0090, B:20:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x017c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0181  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    private final List<AppAdapter.Item> parseCards(List<? extends c11> list) {
        String strH;
        String string;
        c11 c11VarB0;
        String strH2;
        String str;
        c11 c11VarB1;
        String str2;
        String strL;
        c11 c11VarB2;
        Double dG;
        b92 b92VarA;
        Integer numK;
        b92 b92VarA2;
        Integer numK2;
        Object tvShow;
        String str3;
        String str4;
        String strD0;
        String strE;
        String strD1;
        int iY = hl0.y(2);
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            c11 c11VarB3 = c11Var.b0("a[href*=/watch/]");
            Object objP = null;
            if (c11VarB3 != null) {
                String strE2 = c11VarB3.e("href");
                if (c24.J(strE2)) {
                    AnikotoProvider anikotoProvider = INSTANCE;
                    String strH3 = c11VarB3.h("href");
                    xv1.e(strH3, "attr(...)");
                    strE2 = anikotoProvider.toAbsoluteUrl(strH3);
                }
                String str5 = strE2;
                c11 c11VarB4 = c11Var.b0(".name, .film-name, .d-title");
                if (c11VarB4 == null || (strD1 = c11VarB4.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                    strH = c11VarB3.h("title");
                    if (c24.J(strH)) {
                        string = null;
                    } else {
                        string = strH;
                    }
                    if (string != null) {
                        str = string;
                        c11VarB1 = c11Var.b0(".poster img, img");
                        if (c11VarB1 != null) {
                            strE = c11VarB1.e("src");
                            if (c24.J(strE)) {
                                strE = c11VarB1.h("data-src");
                            }
                            if (strE != null) {
                                if (c24.J(strE)) {
                                    strE = null;
                                }
                                str2 = strE;
                            } else {
                                str2 = null;
                            }
                        } else {
                            str2 = null;
                        }
                        strL = c11Var.a0(".meta, .fd-infor").l();
                        c11VarB2 = c11Var.b0(".score");
                        if (c11VarB2 != null || (strD0 = c11VarB2.d0()) == null) {
                            dG = null;
                        } else {
                            Pattern patternCompile = Pattern.compile("[^\\d.]");
                            xv1.e(patternCompile, "compile(...)");
                            String strReplaceAll = patternCompile.matcher(strD0).replaceAll("");
                            xv1.e(strReplaceAll, "replaceAll(...)");
                            dG = i24.g(strReplaceAll);
                        }
                        ni3 ni3Var = ni3.IGNORE_CASE;
                        Pattern patternCompile2 = Pattern.compile("(\\d+)\\s*min", iY);
                        xv1.e(patternCompile2, "compile(...)");
                        xv1.c(strL);
                        Matcher matcher = patternCompile2.matcher(strL);
                        xv1.e(matcher, "matcher(...)");
                        b92VarA = b56.a(matcher, 0, strL);
                        if (b92VarA != null || (str4 = (String) ic0.W(1, b92VarA.a())) == null) {
                            numK = null;
                        } else {
                            numK = j24.k(str4);
                        }
                        Pattern patternCompile3 = Pattern.compile("(\\d+)\\s*Eps?", iY);
                        xv1.e(patternCompile3, "compile(...)");
                        Matcher matcher2 = patternCompile3.matcher(strL);
                        xv1.e(matcher2, "matcher(...)");
                        b92VarA2 = b56.a(matcher2, 0, strL);
                        if (b92VarA2 != null || (str3 = (String) ic0.W(1, b92VarA2.a())) == null) {
                            numK2 = null;
                        } else {
                            numK2 = j24.k(str3);
                        }
                        if (c24.w(strL, "Movie", true)) {
                            xv1.c(str5);
                            tvShow = new Movie(str5, str, null, null, numK, null, null, dG, str2, null, null, null, null, null, null, null, false, 130668, null);
                        } else {
                            xv1.c(str5);
                            objP = numK2 != null ? v66.p(new Season("", 1, null, null, null, v66.p(new Episode(null, numK2.intValue(), null, null, null, null, null, null, 253, null)), 28, null)) : null;
                            if (objP == null) {
                                objP = j21.R;
                            }
                            tvShow = new TvShow(str5, str, null, null, numK, null, null, dG, str2, null, null, null, objP, null, null, null, null, false, 257644, null);
                        }
                        objP = tvShow;
                    } else {
                        c11VarB0 = c11Var.b0("img[alt]");
                        if (c11VarB0 != null || (strH2 = c11VarB0.h("alt")) == null) {
                            string = null;
                        } else {
                            string = c24.p0(strH2).toString();
                        }
                        if (string != null) {
                            str = string;
                            c11VarB1 = c11Var.b0(".poster img, img");
                            if (c11VarB1 != null) {
                                strE = c11VarB1.e("src");
                                if (c24.J(strE)) {
                                    strE = c11VarB1.h("data-src");
                                }
                                if (strE != null) {
                                    if (c24.J(strE)) {
                                        strE = null;
                                    }
                                    str2 = strE;
                                } else {
                                    str2 = null;
                                }
                            } else {
                                str2 = null;
                            }
                            strL = c11Var.a0(".meta, .fd-infor").l();
                            c11VarB2 = c11Var.b0(".score");
                            if (c11VarB2 != null) {
                                dG = null;
                            } else {
                                dG = null;
                            }
                            ni3 ni3Var2 = ni3.IGNORE_CASE;
                            Pattern patternCompile4 = Pattern.compile("(\\d+)\\s*min", iY);
                            xv1.e(patternCompile4, "compile(...)");
                            xv1.c(strL);
                            Matcher matcher3 = patternCompile4.matcher(strL);
                            xv1.e(matcher3, "matcher(...)");
                            b92VarA = b56.a(matcher3, 0, strL);
                            if (b92VarA != null) {
                                numK = null;
                            } else {
                                numK = null;
                            }
                            Pattern patternCompile5 = Pattern.compile("(\\d+)\\s*Eps?", iY);
                            xv1.e(patternCompile5, "compile(...)");
                            Matcher matcher4 = patternCompile5.matcher(strL);
                            xv1.e(matcher4, "matcher(...)");
                            b92VarA2 = b56.a(matcher4, 0, strL);
                            if (b92VarA2 != null) {
                                numK2 = null;
                            } else {
                                numK2 = null;
                            }
                            if (c24.w(strL, "Movie", true)) {
                                xv1.c(str5);
                                tvShow = new Movie(str5, str, null, null, numK, null, null, dG, str2, null, null, null, null, null, null, null, false, 130668, null);
                            } else {
                                xv1.c(str5);
                                if (numK2 != null) {
                                }
                                if (objP == null) {
                                    objP = j21.R;
                                }
                                tvShow = new TvShow(str5, str, null, null, numK, null, null, dG, str2, null, null, null, objP, null, null, null, null, false, 257644, null);
                            }
                            objP = tvShow;
                        }
                    }
                } else {
                    if (c24.J(string)) {
                        string = null;
                    }
                    if (string != null) {
                        str = string;
                        c11VarB1 = c11Var.b0(".poster img, img");
                        if (c11VarB1 != null) {
                            strE = c11VarB1.e("src");
                            if (c24.J(strE)) {
                                strE = c11VarB1.h("data-src");
                            }
                            if (strE != null) {
                                if (c24.J(strE)) {
                                    strE = null;
                                }
                                str2 = strE;
                            } else {
                                str2 = null;
                            }
                        } else {
                            str2 = null;
                        }
                        strL = c11Var.a0(".meta, .fd-infor").l();
                        c11VarB2 = c11Var.b0(".score");
                        if (c11VarB2 != null) {
                            dG = null;
                        } else {
                            dG = null;
                        }
                        ni3 ni3Var3 = ni3.IGNORE_CASE;
                        Pattern patternCompile6 = Pattern.compile("(\\d+)\\s*min", iY);
                        xv1.e(patternCompile6, "compile(...)");
                        xv1.c(strL);
                        Matcher matcher5 = patternCompile6.matcher(strL);
                        xv1.e(matcher5, "matcher(...)");
                        b92VarA = b56.a(matcher5, 0, strL);
                        if (b92VarA != null) {
                            numK = null;
                        } else {
                            numK = null;
                        }
                        Pattern patternCompile7 = Pattern.compile("(\\d+)\\s*Eps?", iY);
                        xv1.e(patternCompile7, "compile(...)");
                        Matcher matcher6 = patternCompile7.matcher(strL);
                        xv1.e(matcher6, "matcher(...)");
                        b92VarA2 = b56.a(matcher6, 0, strL);
                        if (b92VarA2 != null) {
                            numK2 = null;
                        } else {
                            numK2 = null;
                        }
                        if (c24.w(strL, "Movie", true)) {
                            xv1.c(str5);
                            tvShow = new Movie(str5, str, null, null, numK, null, null, dG, str2, null, null, null, null, null, null, null, false, 130668, null);
                        } else {
                            xv1.c(str5);
                            if (numK2 != null) {
                            }
                            if (objP == null) {
                                objP = j21.R;
                            }
                            tvShow = new TvShow(str5, str, null, null, numK, null, null, dG, str2, null, null, null, objP, null, null, null, null, false, 257644, null);
                        }
                        objP = tvShow;
                    } else {
                        strH = c11VarB3.h("title");
                        if (c24.J(strH)) {
                            string = null;
                        } else {
                            string = strH;
                        }
                        if (string != null) {
                            str = string;
                            c11VarB1 = c11Var.b0(".poster img, img");
                            if (c11VarB1 != null) {
                                strE = c11VarB1.e("src");
                                if (c24.J(strE)) {
                                    strE = c11VarB1.h("data-src");
                                }
                                if (strE != null) {
                                    if (c24.J(strE)) {
                                        strE = null;
                                    }
                                    str2 = strE;
                                } else {
                                    str2 = null;
                                }
                            } else {
                                str2 = null;
                            }
                            strL = c11Var.a0(".meta, .fd-infor").l();
                            c11VarB2 = c11Var.b0(".score");
                            if (c11VarB2 != null) {
                                dG = null;
                            } else {
                                dG = null;
                            }
                            ni3 ni3Var4 = ni3.IGNORE_CASE;
                            Pattern patternCompile8 = Pattern.compile("(\\d+)\\s*min", iY);
                            xv1.e(patternCompile8, "compile(...)");
                            xv1.c(strL);
                            Matcher matcher7 = patternCompile8.matcher(strL);
                            xv1.e(matcher7, "matcher(...)");
                            b92VarA = b56.a(matcher7, 0, strL);
                            if (b92VarA != null) {
                                numK = null;
                            } else {
                                numK = null;
                            }
                            Pattern patternCompile9 = Pattern.compile("(\\d+)\\s*Eps?", iY);
                            xv1.e(patternCompile9, "compile(...)");
                            Matcher matcher8 = patternCompile9.matcher(strL);
                            xv1.e(matcher8, "matcher(...)");
                            b92VarA2 = b56.a(matcher8, 0, strL);
                            if (b92VarA2 != null) {
                                numK2 = null;
                            } else {
                                numK2 = null;
                            }
                            if (c24.w(strL, "Movie", true)) {
                                xv1.c(str5);
                                tvShow = new Movie(str5, str, null, null, numK, null, null, dG, str2, null, null, null, null, null, null, null, false, 130668, null);
                            } else {
                                xv1.c(str5);
                                if (numK2 != null) {
                                }
                                if (objP == null) {
                                    objP = j21.R;
                                }
                                tvShow = new TvShow(str5, str, null, null, numK, null, null, dG, str2, null, null, null, objP, null, null, null, null, false, 257644, null);
                            }
                            objP = tvShow;
                        } else {
                            c11VarB0 = c11Var.b0("img[alt]");
                            if (c11VarB0 != null) {
                                string = null;
                            } else {
                                string = null;
                            }
                            if (string != null) {
                                str = string;
                                c11VarB1 = c11Var.b0(".poster img, img");
                                if (c11VarB1 != null) {
                                    strE = c11VarB1.e("src");
                                    if (c24.J(strE)) {
                                        strE = c11VarB1.h("data-src");
                                    }
                                    if (strE != null) {
                                        if (c24.J(strE)) {
                                            strE = null;
                                        }
                                        str2 = strE;
                                    } else {
                                        str2 = null;
                                    }
                                } else {
                                    str2 = null;
                                }
                                strL = c11Var.a0(".meta, .fd-infor").l();
                                c11VarB2 = c11Var.b0(".score");
                                if (c11VarB2 != null) {
                                    dG = null;
                                } else {
                                    dG = null;
                                }
                                ni3 ni3Var5 = ni3.IGNORE_CASE;
                                Pattern patternCompile10 = Pattern.compile("(\\d+)\\s*min", iY);
                                xv1.e(patternCompile10, "compile(...)");
                                xv1.c(strL);
                                Matcher matcher9 = patternCompile10.matcher(strL);
                                xv1.e(matcher9, "matcher(...)");
                                b92VarA = b56.a(matcher9, 0, strL);
                                if (b92VarA != null) {
                                    numK = null;
                                } else {
                                    numK = null;
                                }
                                Pattern patternCompile11 = Pattern.compile("(\\d+)\\s*Eps?", iY);
                                xv1.e(patternCompile11, "compile(...)");
                                Matcher matcher10 = patternCompile11.matcher(strL);
                                xv1.e(matcher10, "matcher(...)");
                                b92VarA2 = b56.a(matcher10, 0, strL);
                                if (b92VarA2 != null) {
                                    numK2 = null;
                                } else {
                                    numK2 = null;
                                }
                                if (c24.w(strL, "Movie", true)) {
                                    xv1.c(str5);
                                    tvShow = new Movie(str5, str, null, null, numK, null, null, dG, str2, null, null, null, null, null, null, null, false, 130668, null);
                                } else {
                                    xv1.c(str5);
                                    if (numK2 != null) {
                                    }
                                    if (objP == null) {
                                        objP = j21.R;
                                    }
                                    tvShow = new TvShow(str5, str, null, null, numK, null, null, dG, str2, null, null, null, objP, null, null, null, null, false, 257644, null);
                                }
                                objP = tvShow;
                            }
                        }
                    }
                }
            }
            if (objP != null) {
                arrayList.add(objP);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [j21] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
    private final Detail parseDetail(bx0 bx0Var) {
        Double d;
        String str;
        Object obj;
        ?? arrayList;
        f11 f11VarA0;
        String strX;
        String strE;
        String strH;
        String strD0;
        String string;
        String strD1;
        String strD2;
        String id;
        c11 c11VarB0 = bx0Var.b0("#w-info");
        if (c11VarB0 == null) {
            c11VarB0 = bx0Var;
        }
        f11 f11VarA1 = c11VarB0.a0(".bmeta .meta > div");
        f11 f11VarA2 = bx0Var.a0("#watch-order .item, aside.sidebar .item");
        xv1.e(f11VarA2, "select(...)");
        List<AppAdapter.Item> cards = parseCards(f11VarA2);
        ArrayList arrayList2 = new ArrayList();
        for (AppAdapter.Item item : cards) {
            Show show = item instanceof Show ? (Show) item : null;
            if (show != null) {
                arrayList2.add(show);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            Show show2 = (Show) obj2;
            if (show2 instanceof Movie) {
                id = ((Movie) show2).getId();
            } else {
                if (!(show2 instanceof TvShow)) {
                    throw new ke0();
                }
                id = ((TvShow) show2).getId();
            }
            if (hashSet.add(id)) {
                arrayList3.add(obj2);
            }
        }
        c11 c11VarB1 = c11VarB0.b0("[itemprop=name], h1.title, .title.d-title");
        String string2 = (c11VarB1 == null || (strD2 = c11VarB1.d0()) == null) ? null : c24.p0(strD2).toString();
        if (string2 == null) {
            string2 = "";
        }
        c11 c11VarB2 = c11VarB0.b0(".synopsis .content, .synopsis, [itemprop=description]");
        String string3 = (c11VarB2 == null || (strD1 = c11VarB2.d0()) == null) ? null : c24.p0(strD1).toString();
        String detail$meta = parseDetail$meta(f11VarA1, "Aired:");
        String string4 = detail$meta != null ? c24.p0(c24.i0(detail$meta, " to", detail$meta)).toString() : null;
        String detail$meta2 = parseDetail$meta(f11VarA1, "Duration:");
        Integer numK = (detail$meta2 == null || (string = c24.p0(c24.i0(detail$meta2, "min", detail$meta2)).toString()) == null) ? null : j24.k(string);
        c11 c11VarB3 = c11VarB0.b0(".meta.icons .quality");
        String string5 = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB4 = c11VarB0.b0("#w-rating[data-score]");
        if (c11VarB4 == null || (strH = c11VarB4.h("data-score")) == null || (dG = i24.g(strH)) == null) {
            String detail$meta3 = parseDetail$meta(f11VarA1, "MAL:");
            if (detail$meta3 != null) {
                Double dG = i24.g(detail$meta3);
                d = dG;
            } else {
                d = null;
            }
        } else {
            d = dG;
        }
        c11 c11VarB5 = c11VarB0.b0(".poster img, img[itemprop=image]");
        if (c11VarB5 == null || (strE = c11VarB5.e("src")) == null) {
            str = null;
        } else {
            if (c24.J(strE)) {
                strE = null;
            }
            str = strE;
        }
        Pattern patternCompile = Pattern.compile("background-image:\\s*url\\(['\"]?([^'\")]+)");
        xv1.e(patternCompile, "compile(...)");
        c11 c11VarB6 = bx0Var.b0("#player[style]");
        String strH2 = c11VarB6 != null ? c11VarB6.h("style") : null;
        String str2 = strH2 != null ? strH2 : "";
        b92 b92VarD = t00.d(patternCompile, str2, "matcher(...)", 0, str2);
        String str3 = b92VarD != null ? (String) ic0.W(1, b92VarD.a()) : null;
        xv1.c(f11VarA1);
        int size2 = f11VarA1.size();
        int i2 = 0;
        do {
            if (i2 >= size2) {
                obj = null;
                break;
            }
            obj = f11VarA1.get(i2);
            i2++;
            strX = ((c11) obj).X();
            xv1.e(strX, "ownText(...)");
        } while (!k24.u(c24.p0(strX).toString(), "Genres:", true));
        c11 c11Var = (c11) obj;
        if (c11Var == null || (f11VarA0 = c11Var.a0("a[href*=/genre/]")) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size3 = f11VarA0.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = f11VarA0.get(i3);
                i3++;
                c11 c11Var2 = (c11) obj3;
                String strH3 = c11Var2.h("href");
                xv1.e(strH3, "attr(...)");
                arrayList.add(new Genre(c24.f0(strH3, "/genre/", strH3), t00.m(c11Var2, "text(...)"), null, 4, null));
            }
        }
        if (arrayList == 0) {
            arrayList = j21.R;
        }
        return new Detail(string2, string3, string4, numK, string5, d, str, str3, arrayList, arrayList3);
    }

    private static final String parseDetail$meta(f11 f11Var, String str) {
        Object obj;
        c11 c11VarB0;
        String strD0;
        String strX;
        xv1.c(f11Var);
        int size = f11Var.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = f11Var.get(i);
            i++;
            strX = ((c11) obj).X();
            xv1.e(strX, "ownText(...)");
        } while (!k24.u(c24.p0(strX).toString(), str, true));
        c11 c11Var = (c11) obj;
        if (c11Var == null || (c11VarB0 = c11Var.b0("span")) == null || (strD0 = c11VarB0.d0()) == null) {
            return null;
        }
        return c24.p0(strD0).toString();
    }

    private final String toAbsoluteUrl(String str) {
        return k24.u(str, "http", false) ? str : sc0.f(getBaseUrl(), "/", c24.S(str, "/"));
    }

    private final String toSearchText(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        xv1.e(strNormalize, "normalize(...)");
        Pattern patternCompile = Pattern.compile("\\p{Mn}+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        Locale locale = Locale.ROOT;
        String strR = cd2.r("[^a-z0-9]+", "compile(...)", sc0.j(locale, "ROOT", strReplaceAll, locale, "toLowerCase(...)"), " ", "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("\\s+");
        xv1.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strR).replaceAll(" ");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        return c24.p0(strReplaceAll2).toString();
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee A[PHI: r8
  0x00ee: PHI (r8v20 java.lang.Integer) = (r8v5 java.lang.Integer), (r8v9 java.lang.Integer) binds: [B:46:0x00ec, B:54:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:75:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String absoluteUrl;
        String str2;
        String result;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        c11 c11Var;
        String strH;
        Episode episode;
        Integer numK;
        c11 c11VarB0;
        int iIntValue;
        String strD0;
        c11 c11VarB1;
        c11 c11Var2;
        String str3;
        String strH2;
        String strD1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object page = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass2.label;
        j21 j21Var = j21.R;
        if (i3 == 0) {
            o56.d(page);
            if (c24.J(str)) {
                return j21Var;
            }
            absoluteUrl = toAbsoluteUrl(str);
            Service service2 = service;
            anonymousClass2.L$0 = absoluteUrl;
            anonymousClass2.label = 1;
            page = service2.getPage(absoluteUrl, anonymousClass2);
            if (page != tk0Var) {
            }
            return tk0Var;
        }
        if (i3 == 1) {
            absoluteUrl = (String) anonymousClass2.L$0;
            o56.d(page);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$0;
            o56.d(page);
        }
        result = ((AjaxHtmlResponse) page).getResult();
        if (result == null) {
            result = "";
        }
        f11VarA0 = mx2.b(result, "").a0(".episodes a[data-ids], a[data-id][data-ids]");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList();
        size = f11VarA0.size();
        i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11Var = (c11) obj;
            strH = c11Var.h("data-ids");
            if (c24.J(strH)) {
                episode = null;
            } else {
                String strF = sc0.f(strH, "|", str2);
                String strH3 = c11Var.h("data-num");
                xv1.e(strH3, "attr(...)");
                numK = j24.k(strH3);
                if (numK == null) {
                    c11VarB0 = c11Var.b0("b");
                    if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null) {
                        numK = null;
                    } else {
                        numK = j24.k(strD0);
                    }
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = numK.intValue();
                }
                c11VarB1 = c11Var.b0(".d-title");
                if (c11VarB1 != null || (strD1 = c11VarB1.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                    c11Var2 = (c11) c11Var.R;
                    if (c11Var2 != null || (strH2 = c11Var2.h("title")) == null) {
                        str3 = null;
                    } else {
                        String string = c24.p0(strH2).toString();
                        str3 = string;
                    }
                } else {
                    str3 = string;
                }
                episode = new Episode(strF, iIntValue, str3, null, null, null, null, null, 248, null);
            }
            if (episode != null) {
                arrayList.add(episode);
            }
        }
        return arrayList;
        String str4 = absoluteUrl;
        c11 c11VarB2 = ((bx0) page).b0("#watch-main[data-id]");
        String strH4 = c11VarB2 != null ? c11VarB2.h("data-id") : null;
        if (strH4 == null) {
            strH4 = "";
        }
        if (c24.J(strH4)) {
            return j21Var;
        }
        Service service3 = service;
        anonymousClass2.L$0 = str4;
        anonymousClass2.label = 2;
        page = Service.DefaultImpls.getEpisodes$default(service3, strH4, null, null, str4, null, null, anonymousClass2, 54, null);
        if (page != tk0Var) {
            str2 = str4;
            result = ((AjaxHtmlResponse) page).getResult();
            if (result == null) {
                result = "";
            }
            f11VarA0 = mx2.b(result, "").a0(".episodes a[data-ids], a[data-id][data-ids]");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList();
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj2 = f11VarA0.get(i);
                i++;
                c11Var = (c11) obj2;
                strH = c11Var.h("data-ids");
                if (c24.J(strH)) {
                    episode = null;
                } else {
                    String strF2 = sc0.f(strH, "|", str2);
                    String strH5 = c11Var.h("data-num");
                    xv1.e(strH5, "attr(...)");
                    numK = j24.k(strH5);
                    if (numK == null) {
                        c11VarB0 = c11Var.b0("b");
                        if (c11VarB0 != null) {
                            numK = null;
                        } else {
                            numK = null;
                        }
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = numK.intValue();
                    }
                    c11VarB1 = c11Var.b0(".d-title");
                    if (c11VarB1 != null) {
                        c11Var2 = (c11) c11Var.R;
                        if (c11Var2 != null) {
                        }
                        str3 = null;
                    } else {
                        c11Var2 = (c11) c11Var.R;
                        if (c11Var2 != null) {
                        }
                        str3 = null;
                    }
                    episode = new Episode(strF2, iIntValue, str3, null, null, null, null, null, 248, null);
                }
                if (episode != null) {
                    arrayList.add(episode);
                }
            }
            return arrayList;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00251 c00251;
        String strConcat;
        AnikotoProvider anikotoProvider;
        String strQ;
        String strD0;
        if (qj0Var instanceof C00251) {
            c00251 = (C00251) qj0Var;
            int i2 = c00251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00251.label = i2 - Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(qj0Var);
            }
        } else {
            c00251 = new C00251(qj0Var);
        }
        Object page = c00251.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00251.label;
        if (i3 == 0) {
            o56.d(page);
            if (k24.u(str, "http", false)) {
                String path = Uri.parse(str).getPath();
                if (path == null) {
                    path = "";
                }
                strConcat = c24.S(path, "/");
            } else {
                strConcat = "genre/".concat(str);
            }
            Service service2 = service;
            String str2 = getBaseUrl() + "/" + strConcat + "?page=" + i;
            c00251.L$0 = this;
            c00251.L$1 = str;
            c00251.label = 1;
            page = service2.getPage(str2, c00251);
            if (page == tk0Var) {
                return tk0Var;
            }
            anikotoProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c00251.L$1;
            anikotoProvider = (AnikotoProvider) c00251.L$0;
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0(".head .title, h1, h2");
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (strQ = c24.p0(strD0).toString()) == null) {
            strQ = k24.q(c24.h0(str, "/"), "-", " ", false);
            if (strQ.length() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) p66.e(strQ.charAt(0)));
                String strSubstring = strQ.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                strQ = sb.toString();
            }
        }
        f11 f11VarA0 = bx0Var.a0(".item, .flw-item");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> cards = anikotoProvider.parseCards(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (AppAdapter.Item item : cards) {
            Show show = item instanceof Show ? (Show) item : null;
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new Genre(str, strQ, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.streamflixreborn.streamflix.models.Movie] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.streamflixreborn.streamflix.adapters.AppAdapter$Item] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.streamflixreborn.streamflix.models.TvShow] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00261 c00261;
        AnikotoProvider anikotoProvider;
        ?? arrayList;
        List<AppAdapter.Item> list;
        String strD0;
        if (qj0Var instanceof C00261) {
            c00261 = (C00261) qj0Var;
            int i = c00261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00261.label = i - Integer.MIN_VALUE;
                anikotoProvider = this;
            } else {
                anikotoProvider = this;
                c00261 = anikotoProvider.new C00261(qj0Var);
            }
        } else {
            anikotoProvider = this;
            c00261 = anikotoProvider.new C00261(qj0Var);
        }
        Object page = c00261.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00261.label;
        if (i2 == 0) {
            o56.d(page);
            Service service2 = service;
            String strP = t00.p(anikotoProvider.getBaseUrl(), "/home");
            c00261.label = 1;
            page = service2.getPage(strP, c00261);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("section");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            arrayList = 0;
            category = null;
            Category category = null;
            arrayList = 0;
            if (i3 >= size) {
                break;
            }
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0(".head .title, h2, .cat-heading");
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            String str = string != null ? string : "";
            AnikotoProvider anikotoProvider2 = INSTANCE;
            f11 f11VarA1 = c11Var.a0(".item, .flw-item, .swiper-slide");
            xv1.e(f11VarA1, "select(...)");
            List<AppAdapter.Item> cards = anikotoProvider2.parseCards(f11VarA1);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : cards) {
                if (hashSet.add(INSTANCE.itemId((AppAdapter.Item) obj2))) {
                    arrayList2.add(obj2);
                }
            }
            if (!c24.J(str) && !arrayList2.isEmpty()) {
                category = new Category(str, arrayList2);
            }
            if (category != null) {
                arrayListU.add(category);
            }
        }
        ArrayList arrayListY0 = ic0.y0(arrayListU);
        Category category2 = (Category) ic0.V(arrayListY0);
        if (category2 != null && (list = category2.getList()) != null) {
            List<??> listP0 = ic0.p0(list, 10);
            arrayList = new ArrayList(kc0.B(listP0, 10));
            for (?? Copy$default : listP0) {
                if (Copy$default instanceof Movie) {
                    Movie movie = (Movie) Copy$default;
                    String banner = movie.getBanner();
                    if (banner == null) {
                        banner = movie.getPoster();
                    }
                    Copy$default = Movie.copy$default(movie, null, null, null, null, null, null, null, null, null, banner, null, null, null, null, null, false, 65023, null);
                } else if (Copy$default instanceof TvShow) {
                    TvShow tvShow = (TvShow) Copy$default;
                    String banner2 = tvShow.getBanner();
                    if (banner2 == null) {
                        banner2 = tvShow.getPoster();
                    }
                    Copy$default = TvShow.copy$default(tvShow, null, null, null, null, null, null, null, null, null, banner2, null, null, null, null, null, null, false, 130559, null);
                }
                arrayList.add(Copy$default);
            }
        }
        if (arrayList == 0) {
            arrayList = j21.R;
        }
        if (!arrayList.isEmpty()) {
            arrayListY0.add(0, new Category("", arrayList));
        }
        return arrayListY0;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C00271 c00271;
        AnikotoProvider anikotoProvider;
        String str2;
        if (qj0Var instanceof C00271) {
            c00271 = (C00271) qj0Var;
            int i = c00271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00271.label = i - Integer.MIN_VALUE;
            } else {
                c00271 = new C00271(qj0Var);
            }
        } else {
            c00271 = new C00271(qj0Var);
        }
        Object page = c00271.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00271.label;
        if (i2 == 0) {
            o56.d(page);
            Service service2 = service;
            String absoluteUrl = toAbsoluteUrl(str);
            c00271.L$0 = this;
            c00271.L$1 = str;
            c00271.label = 1;
            page = service2.getPage(absoluteUrl, c00271);
            if (page == tk0Var) {
                return tk0Var;
            }
            anikotoProvider = this;
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c00271.L$1;
            anikotoProvider = (AnikotoProvider) c00271.L$0;
            o56.d(page);
            str2 = str3;
        }
        Detail detail = anikotoProvider.parseDetail((bx0) page);
        return new Movie(str2, detail.getTitle(), detail.getOverview(), detail.getReleased(), detail.getRuntime(), null, detail.getQuality(), detail.getRating(), detail.getPoster(), detail.getBanner(), null, null, detail.getGenres(), null, null, detail.getRecommendations(), false, 93216, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C00281 c00281;
        AnikotoProvider anikotoProvider;
        Movie movie;
        if (qj0Var instanceof C00281) {
            c00281 = (C00281) qj0Var;
            int i2 = c00281.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00281.label = i2 - Integer.MIN_VALUE;
            } else {
                c00281 = new C00281(qj0Var);
            }
        } else {
            c00281 = new C00281(qj0Var);
        }
        Object page = c00281.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00281.label;
        if (i3 == 0) {
            o56.d(page);
            Service service2 = service;
            String strM = cd2.m(i, getBaseUrl(), "/type/movie?page=");
            c00281.L$0 = this;
            c00281.label = 1;
            page = service2.getPage(strM, c00281);
            if (page == tk0Var) {
                return tk0Var;
            }
            anikotoProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anikotoProvider = (AnikotoProvider) c00281.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0(".item, .flw-item");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> cards = anikotoProvider.parseCards(f11VarA0);
        ArrayList arrayList = new ArrayList(kc0.B(cards, 10));
        for (AppAdapter.Item item : cards) {
            if (item instanceof Movie) {
                movie = (Movie) item;
            } else if (item instanceof TvShow) {
                TvShow tvShow = (TvShow) item;
                movie = new Movie(tvShow.getId(), tvShow.getTitle(), tvShow.getOverview(), null, tvShow.getRuntime(), null, tvShow.getQuality(), tvShow.getRating(), tvShow.getPoster(), tvShow.getBanner(), null, null, tvShow.getGenres(), null, null, tvShow.getRecommendations(), false, 93224, null);
            } else {
                movie = null;
            }
            arrayList.add(movie);
        }
        return ic0.S(arrayList);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("People pages are not supported by Anikoto");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0161  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008e, code lost:
    
        if (r3 == r4) goto L44;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r26, com.streamflixreborn.streamflix.models.Video.Type r27, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r28) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnikotoProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: all -> 0x0116, TryCatch #1 {all -> 0x0116, blocks: (B:37:0x00cb, B:40:0x00d4, B:42:0x00f0, B:44:0x00fa, B:47:0x0108, B:51:0x011c, B:53:0x0124, B:55:0x012a, B:57:0x0134, B:60:0x013c, B:64:0x014a, B:66:0x015a, B:68:0x0167, B:70:0x016d, B:72:0x0176, B:74:0x017b, B:78:0x0186, B:80:0x01a6, B:82:0x01b7, B:83:0x01d2, B:84:0x01d5), top: B:101:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa A[Catch: all -> 0x0116, TRY_LEAVE, TryCatch #1 {all -> 0x0116, blocks: (B:37:0x00cb, B:40:0x00d4, B:42:0x00f0, B:44:0x00fa, B:47:0x0108, B:51:0x011c, B:53:0x0124, B:55:0x012a, B:57:0x0134, B:60:0x013c, B:64:0x014a, B:66:0x015a, B:68:0x0167, B:70:0x016d, B:72:0x0176, B:74:0x017b, B:78:0x0186, B:80:0x01a6, B:82:0x01b7, B:83:0x01d2, B:84:0x01d5), top: B:101:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0108 A[Catch: all -> 0x0116, TRY_ENTER, TryCatch #1 {all -> 0x0116, blocks: (B:37:0x00cb, B:40:0x00d4, B:42:0x00f0, B:44:0x00fa, B:47:0x0108, B:51:0x011c, B:53:0x0124, B:55:0x012a, B:57:0x0134, B:60:0x013c, B:64:0x014a, B:66:0x015a, B:68:0x0167, B:70:0x016d, B:72:0x0176, B:74:0x017b, B:78:0x0186, B:80:0x01a6, B:82:0x01b7, B:83:0x01d2, B:84:0x01d5), top: B:101:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6 A[Catch: all -> 0x0116, TryCatch #1 {all -> 0x0116, blocks: (B:37:0x00cb, B:40:0x00d4, B:42:0x00f0, B:44:0x00fa, B:47:0x0108, B:51:0x011c, B:53:0x0124, B:55:0x012a, B:57:0x0134, B:60:0x013c, B:64:0x014a, B:66:0x015a, B:68:0x0167, B:70:0x016d, B:72:0x0176, B:74:0x017b, B:78:0x0186, B:80:0x01a6, B:82:0x01b7, B:83:0x01d2, B:84:0x01d5), top: B:101:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C00301 c00301;
        String str2;
        AnikotoProvider anikotoProvider;
        Detail detail;
        String absoluteUrl;
        String strH;
        String str3;
        Detail detail2;
        String str4;
        String str5;
        String str6;
        Detail detail3;
        Service service2;
        AnikotoProvider anikotoProvider2;
        Object seasons$default;
        AnikotoProvider anikotoProvider3;
        String str7;
        Object objA;
        boolean z;
        Object obj;
        List listP;
        String result;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        int i2;
        Object obj2;
        int i3;
        c11 c11Var;
        String strE;
        c11 c11VarB0;
        String string;
        String str8;
        b92 b92VarA;
        int iIntValue;
        String str9;
        b92 b92VarA2;
        boolean z2;
        String str10;
        String str11;
        Integer numK;
        String strD0;
        String str12 = "href";
        if (qj0Var instanceof C00301) {
            c00301 = (C00301) qj0Var;
            int i4 = c00301.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00301.label = i4 - Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(qj0Var);
            }
        } else {
            c00301 = new C00301(qj0Var);
        }
        C00301 c00302 = c00301;
        Object page = c00302.result;
        tk0 tk0Var = tk0.R;
        int i5 = c00302.label;
        try {
            try {
                if (i5 == 0) {
                    o56.d(page);
                    Service service3 = service;
                    String absoluteUrl2 = toAbsoluteUrl(str);
                    c00302.L$0 = this;
                    c00302.L$1 = str;
                    c00302.label = 1;
                    page = service3.getPage(absoluteUrl2, c00302);
                    if (page != tk0Var) {
                        str2 = str;
                        anikotoProvider = this;
                    }
                    return tk0Var;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    anikotoProvider3 = (AnikotoProvider) c00302.L$3;
                    str5 = (String) c00302.L$2;
                    detail3 = (Detail) c00302.L$1;
                    str6 = (String) c00302.L$0;
                    try {
                        o56.d(page);
                        str3 = str6;
                        str4 = str5;
                        seasons$default = page;
                        try {
                            result = ((AjaxHtmlResponse) seasons$default).getResult();
                            if (result == null) {
                                result = "";
                            }
                            f11VarA0 = mx2.b(result, "").a0(".season a[href]");
                            xv1.e(f11VarA0, "select(...)");
                            arrayList = new ArrayList();
                            size = f11VarA0.size();
                            i = 0;
                            i2 = 0;
                            while (i2 < size) {
                                obj2 = f11VarA0.get(i2);
                                i2++;
                                i3 = i + 1;
                                if (i >= 0) {
                                    jc0.A();
                                    throw null;
                                }
                                c11Var = (c11) obj2;
                                strE = c11Var.e(str12);
                                if (c24.J(strE)) {
                                    String strH2 = c11Var.h(str12);
                                    xv1.e(strH2, "attr(...)");
                                    strE = anikotoProvider3.toAbsoluteUrl(strH2);
                                }
                                String str13 = strE;
                                c11VarB0 = c11Var.b0(".name");
                                if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null || c24.J(string)) {
                                    string = null;
                                }
                                Pattern patternCompile = Pattern.compile("(\\d+)");
                                xv1.e(patternCompile, "compile(...)");
                                if (string == null) {
                                    str8 = "";
                                } else {
                                    str8 = string;
                                }
                                Matcher matcher = patternCompile.matcher(str8);
                                xv1.e(matcher, "matcher(...)");
                                String str14 = str12;
                                b92VarA = b56.a(matcher, 0, str8);
                                if (b92VarA != null || (str11 = (String) ic0.W(1, b92VarA.a())) == null || (numK = j24.k(str11)) == null) {
                                    iIntValue = i3;
                                } else {
                                    iIntValue = numK.intValue();
                                }
                                xv1.c(str13);
                                if (string != null || anikotoProvider3.isGenericSeasonTitle(string)) {
                                    str9 = null;
                                } else {
                                    str9 = string;
                                }
                                Pattern patternCompile2 = Pattern.compile("background-image:\\s*url\\(['\"]?([^'\")]+)");
                                xv1.e(patternCompile2, "compile(...)");
                                String strH3 = c11Var.h("style");
                                xv1.e(strH3, "attr(...)");
                                Matcher matcher2 = patternCompile2.matcher(strH3);
                                xv1.e(matcher2, "matcher(...)");
                                b92VarA2 = b56.a(matcher2, 0, strH3);
                                if (b92VarA2 != null) {
                                    z2 = true;
                                    str10 = (String) ic0.W(1, b92VarA2.a());
                                } else {
                                    z2 = true;
                                    str10 = null;
                                }
                                arrayList.add(new Season(str13, iIntValue, str9, str10, null, null, 48, null));
                                i = i3;
                                str12 = str14;
                            }
                            str7 = str4;
                            objA = arrayList;
                        } catch (Throwable th) {
                            th = th;
                            str5 = str4;
                            str6 = str3;
                            str7 = str5;
                            str3 = str6;
                            objA = o56.a(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str7 = str5;
                        str3 = str6;
                        objA = o56.a(th);
                        z = objA instanceof dm3;
                        obj = objA;
                        if (z) {
                            obj = j21.R;
                        }
                        listP = (List) obj;
                        String title = detail3.getTitle();
                        String overview = detail3.getOverview();
                        String released = detail3.getReleased();
                        Integer runtime = detail3.getRuntime();
                        String str15 = str3;
                        String quality = detail3.getQuality();
                        Double rating = detail3.getRating();
                        String poster = detail3.getPoster();
                        String banner = detail3.getBanner();
                        if (listP.isEmpty()) {
                            listP = v66.p(new Season(str7, INSTANCE.inferSeasonNumber(detail3.getTitle()), null, null, null, null, 60, null));
                        }
                        return new TvShow(str15, title, overview, released, runtime, null, quality, rating, poster, banner, null, null, listP, detail3.getGenres(), null, null, detail3.getRecommendations(), false, 183328, null);
                    }
                    z = objA instanceof dm3;
                    obj = objA;
                    if (z) {
                        obj = j21.R;
                    }
                    listP = (List) obj;
                    String title2 = detail3.getTitle();
                    String overview2 = detail3.getOverview();
                    String released2 = detail3.getReleased();
                    Integer runtime2 = detail3.getRuntime();
                    String str16 = str3;
                    String quality2 = detail3.getQuality();
                    Double rating2 = detail3.getRating();
                    String poster2 = detail3.getPoster();
                    String banner2 = detail3.getBanner();
                    if (listP.isEmpty()) {
                        listP = v66.p(new Season(str7, INSTANCE.inferSeasonNumber(detail3.getTitle()), null, null, null, null, 60, null));
                    }
                    return new TvShow(str16, title2, overview2, released2, runtime2, null, quality2, rating2, poster2, banner2, null, null, listP, detail3.getGenres(), null, null, detail3.getRecommendations(), false, 183328, null);
                }
                str2 = (String) c00302.L$1;
                anikotoProvider = (AnikotoProvider) c00302.L$0;
                o56.d(page);
                seasons$default = Service.DefaultImpls.getSeasons$default(service2, strH, null, str4, null, null, c00302, 26, null);
                if (seasons$default != tk0Var) {
                    anikotoProvider3 = anikotoProvider2;
                    detail3 = detail2;
                    result = ((AjaxHtmlResponse) seasons$default).getResult();
                    if (result == null) {
                        result = "";
                    }
                    f11VarA0 = mx2.b(result, "").a0(".season a[href]");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList();
                    size = f11VarA0.size();
                    i = 0;
                    i2 = 0;
                    while (i2 < size) {
                        obj2 = f11VarA0.get(i2);
                        i2++;
                        i3 = i + 1;
                        if (i >= 0) {
                            jc0.A();
                            throw null;
                        }
                        c11Var = (c11) obj2;
                        strE = c11Var.e(str12);
                        if (c24.J(strE)) {
                            String strH4 = c11Var.h(str12);
                            xv1.e(strH4, "attr(...)");
                            strE = anikotoProvider3.toAbsoluteUrl(strH4);
                        }
                        String str17 = strE;
                        c11VarB0 = c11Var.b0(".name");
                        if (c11VarB0 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        Pattern patternCompile3 = Pattern.compile("(\\d+)");
                        xv1.e(patternCompile3, "compile(...)");
                        if (string == null) {
                            str8 = "";
                        } else {
                            str8 = string;
                        }
                        Matcher matcher3 = patternCompile3.matcher(str8);
                        xv1.e(matcher3, "matcher(...)");
                        String str18 = str12;
                        b92VarA = b56.a(matcher3, 0, str8);
                        if (b92VarA != null) {
                            iIntValue = i3;
                        } else {
                            iIntValue = i3;
                        }
                        xv1.c(str17);
                        if (string != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        Pattern patternCompile4 = Pattern.compile("background-image:\\s*url\\(['\"]?([^'\")]+)");
                        xv1.e(patternCompile4, "compile(...)");
                        String strH5 = c11Var.h("style");
                        xv1.e(strH5, "attr(...)");
                        Matcher matcher4 = patternCompile4.matcher(strH5);
                        xv1.e(matcher4, "matcher(...)");
                        b92VarA2 = b56.a(matcher4, 0, strH5);
                        if (b92VarA2 != null) {
                            z2 = true;
                            str10 = (String) ic0.W(1, b92VarA2.a());
                        } else {
                            z2 = true;
                            str10 = null;
                        }
                        arrayList.add(new Season(str17, iIntValue, str9, str10, null, null, 48, null));
                        i = i3;
                        str12 = str18;
                    }
                    str7 = str4;
                    objA = arrayList;
                    z = objA instanceof dm3;
                    obj = objA;
                    if (z) {
                        obj = j21.R;
                    }
                    listP = (List) obj;
                    String title3 = detail3.getTitle();
                    String overview3 = detail3.getOverview();
                    String released3 = detail3.getReleased();
                    Integer runtime3 = detail3.getRuntime();
                    String str19 = str3;
                    String quality3 = detail3.getQuality();
                    Double rating3 = detail3.getRating();
                    String poster3 = detail3.getPoster();
                    String banner3 = detail3.getBanner();
                    if (listP.isEmpty()) {
                        listP = v66.p(new Season(str7, INSTANCE.inferSeasonNumber(detail3.getTitle()), null, null, null, null, 60, null));
                    }
                    return new TvShow(str19, title3, overview3, released3, runtime3, null, quality3, rating3, poster3, banner3, null, null, listP, detail3.getGenres(), null, null, detail3.getRecommendations(), false, 183328, null);
                }
                return tk0Var;
            } catch (Throwable th3) {
                th = th3;
                str5 = str4;
                str6 = str3;
                detail3 = detail2;
                str7 = str5;
                str3 = str6;
                objA = o56.a(th);
                z = objA instanceof dm3;
                obj = objA;
                if (z) {
                    obj = j21.R;
                }
                listP = (List) obj;
                String title4 = detail3.getTitle();
                String overview4 = detail3.getOverview();
                String released4 = detail3.getReleased();
                Integer runtime4 = detail3.getRuntime();
                String str110 = str3;
                String quality4 = detail3.getQuality();
                Double rating4 = detail3.getRating();
                String poster4 = detail3.getPoster();
                String banner4 = detail3.getBanner();
                if (listP.isEmpty()) {
                    listP = v66.p(new Season(str7, INSTANCE.inferSeasonNumber(detail3.getTitle()), null, null, null, null, 60, null));
                }
                return new TvShow(str110, title4, overview4, released4, runtime4, null, quality4, rating4, poster4, banner4, null, null, listP, detail3.getGenres(), null, null, detail3.getRecommendations(), false, 183328, null);
            }
            service2 = service;
            c00302.L$0 = str2;
            c00302.L$1 = detail;
            c00302.L$2 = absoluteUrl;
            c00302.L$3 = anikotoProvider;
            c00302.label = 2;
            anikotoProvider2 = anikotoProvider;
            str4 = absoluteUrl;
            str3 = str2;
            detail2 = detail;
        } catch (Throwable th4) {
            th = th4;
            str3 = str2;
            detail2 = detail;
            str4 = absoluteUrl;
        }
        bx0 bx0Var = (bx0) page;
        detail = anikotoProvider.parseDetail(bx0Var);
        absoluteUrl = anikotoProvider.toAbsoluteUrl(str2);
        c11 c11VarB1 = bx0Var.b0("#watch-main[data-id]");
        strH = c11VarB1 != null ? c11VarB1.h("data-id") : null;
        if (strH == null) {
            strH = "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C00311 c00311;
        AnikotoProvider anikotoProvider;
        TvShow tvShow;
        if (qj0Var instanceof C00311) {
            c00311 = (C00311) qj0Var;
            int i2 = c00311.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00311.label = i2 - Integer.MIN_VALUE;
            } else {
                c00311 = new C00311(qj0Var);
            }
        } else {
            c00311 = new C00311(qj0Var);
        }
        Object page = c00311.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00311.label;
        if (i3 == 0) {
            o56.d(page);
            Service service2 = service;
            String strM = cd2.m(i, getBaseUrl(), "/type/tv?page=");
            c00311.L$0 = this;
            c00311.label = 1;
            page = service2.getPage(strM, c00311);
            if (page == tk0Var) {
                return tk0Var;
            }
            anikotoProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anikotoProvider = (AnikotoProvider) c00311.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0(".item, .flw-item");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> cards = anikotoProvider.parseCards(f11VarA0);
        ArrayList arrayList = new ArrayList(kc0.B(cards, 10));
        for (AppAdapter.Item item : cards) {
            if (item instanceof TvShow) {
                tvShow = (TvShow) item;
            } else if (item instanceof Movie) {
                Movie movie = (Movie) item;
                tvShow = new TvShow(movie.getId(), movie.getTitle(), movie.getOverview(), null, movie.getRuntime(), null, movie.getQuality(), movie.getRating(), movie.getPoster(), movie.getBanner(), null, null, null, movie.getGenres(), null, null, movie.getRecommendations(), false, 187432, null);
            } else {
                tvShow = null;
            }
            arrayList.add(tvShow);
        }
        return ic0.S(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C00321 c00321;
        AnikotoProvider anikotoProvider;
        String url;
        if (qj0Var instanceof C00321) {
            c00321 = (C00321) qj0Var;
            int i = c00321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00321.label = i - Integer.MIN_VALUE;
            } else {
                c00321 = new C00321(qj0Var);
            }
        } else {
            c00321 = new C00321(qj0Var);
        }
        C00321 c00322 = c00321;
        Object serverLink$default = c00322.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00322.label;
        if (i2 == 0) {
            o56.d(serverLink$default);
            String id = server.getId();
            String strI0 = c24.i0(id, "|", id);
            String strF0 = c24.f0(server.getId(), "|", getBaseUrl());
            Service service2 = service;
            c00322.L$0 = this;
            c00322.L$1 = server;
            c00322.label = 1;
            serverLink$default = Service.DefaultImpls.getServerLink$default(service2, strI0, null, strF0, null, null, c00322, 26, null);
            if (serverLink$default != tk0Var) {
                anikotoProvider = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(serverLink$default);
            return serverLink$default;
        }
        server = (Video.Server) c00322.L$1;
        anikotoProvider = (AnikotoProvider) c00322.L$0;
        o56.d(serverLink$default);
        ServerLinkResponse.ServerLink result = ((ServerLinkResponse) serverLink$default).getResult();
        if (result == null || (url = result.getUrl()) == null) {
            throw new Exception("Anikoto server did not return a stream page");
        }
        Extractor.Companion companion = Extractor.Companion;
        String absoluteUrl = anikotoProvider.toAbsoluteUrl(url);
        c00322.L$0 = null;
        c00322.L$1 = null;
        c00322.label = 2;
        Object objExtract = companion.extract(absoluteUrl, server, c00322);
        return objExtract == tk0Var ? tk0Var : objExtract;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:88:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r15 == r1) goto L64;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r13, int r14, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r15) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnikotoProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
