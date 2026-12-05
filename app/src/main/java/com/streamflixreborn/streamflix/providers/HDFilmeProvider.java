package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.DroploadExtractor;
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
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.d76;
import defpackage.dk3;
import defpackage.dm3;
import defpackage.f11;
import defpackage.i24;
import defpackage.ia1;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.o56;
import defpackage.ok5;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class HDFilmeProvider implements Provider {
    private static final String DEVIDEO = "https://devideosrc.co";
    private static final mi3 IMDB_IN_MOVIE_EMBED;
    private static final mi3 IMDB_IN_STATE;
    public static final HDFilmeProvider INSTANCE;
    private static final mi3 MEDIA_ID_IN_STATE;
    private static final mi3 SEASON_AVAILABLE;
    private static final mi3 SEASON_IN_STATE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String USER_AGENT_VALUE = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final HDFilmeService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface HDFilmeService {
        @tk1({HDFilmeProvider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({HDFilmeProvider.USER_AGENT})
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Meta {
        private final String banner;
        private final List<People> cast;
        private final List<Genre> genres;
        private final String overview;
        private final String poster;
        private final Double rating;
        private final Integer runtime;
        private final String title;
        private final String year;

        public Meta(String str, String str2, String str3, String str4, String str5, Integer num, Double d, List<Genre> list, List<People> list2) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "cast");
            this.title = str;
            this.poster = str2;
            this.banner = str3;
            this.overview = str4;
            this.year = str5;
            this.runtime = num;
            this.rating = d;
            this.genres = list;
            this.cast = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Meta copy$default(Meta meta, String str, String str2, String str3, String str4, String str5, Integer num, Double d, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = meta.title;
            }
            if ((i & 2) != 0) {
                str2 = meta.poster;
            }
            if ((i & 4) != 0) {
                str3 = meta.banner;
            }
            if ((i & 8) != 0) {
                str4 = meta.overview;
            }
            if ((i & 16) != 0) {
                str5 = meta.year;
            }
            if ((i & 32) != 0) {
                num = meta.runtime;
            }
            if ((i & 64) != 0) {
                d = meta.rating;
            }
            if ((i & 128) != 0) {
                list = meta.genres;
            }
            if ((i & 256) != 0) {
                list2 = meta.cast;
            }
            List list3 = list;
            List list4 = list2;
            Integer num2 = num;
            Double d2 = d;
            String str6 = str5;
            String str7 = str3;
            return meta.copy(str, str2, str7, str4, str6, num2, d2, list3, list4);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.poster;
        }

        public final String component3() {
            return this.banner;
        }

        public final String component4() {
            return this.overview;
        }

        public final String component5() {
            return this.year;
        }

        public final Integer component6() {
            return this.runtime;
        }

        public final Double component7() {
            return this.rating;
        }

        public final List<Genre> component8() {
            return this.genres;
        }

        public final List<People> component9() {
            return this.cast;
        }

        public final Meta copy(String str, String str2, String str3, String str4, String str5, Integer num, Double d, List<Genre> list, List<People> list2) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "cast");
            return new Meta(str, str2, str3, str4, str5, num, d, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Meta)) {
                return false;
            }
            Meta meta = (Meta) obj;
            return xv1.a(this.title, meta.title) && xv1.a(this.poster, meta.poster) && xv1.a(this.banner, meta.banner) && xv1.a(this.overview, meta.overview) && xv1.a(this.year, meta.year) && xv1.a(this.runtime, meta.runtime) && xv1.a(this.rating, meta.rating) && xv1.a(this.genres, meta.genres) && xv1.a(this.cast, meta.cast);
        }

        public final String getBanner() {
            return this.banner;
        }

        public final List<People> getCast() {
            return this.cast;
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

        public final Double getRating() {
            return this.rating;
        }

        public final Integer getRuntime() {
            return this.runtime;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getYear() {
            return this.year;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.poster;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.banner;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.overview;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.year;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.runtime;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            Double d = this.rating;
            return this.cast.hashCode() + cd2.i(this.genres, (iHashCode6 + (d != null ? d.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.poster;
            String str3 = this.banner;
            String str4 = this.overview;
            String str5 = this.year;
            Integer num = this.runtime;
            Double d = this.rating;
            List<Genre> list = this.genres;
            List<People> list2 = this.cast;
            StringBuilder sbT = t00.t("Meta(title=", str, ", poster=", str2, ", banner=");
            sc0.u(sbT, str3, ", overview=", str4, ", year=");
            sbT.append(str5);
            sbT.append(", runtime=");
            sbT.append(num);
            sbT.append(", rating=");
            sbT.append(d);
            sbT.append(", genres=");
            sbT.append(list);
            sbT.append(", cast=");
            sbT.append(list2);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RedirectInterceptor implements qv1 {
        @Override // defpackage.qv1
        public ul3 intercept(pv1 pv1Var) {
            cq1 cq1VarJ;
            xv1.f(pv1Var, "chain");
            kg3 kg3Var = (kg3) pv1Var;
            dk3 dk3VarB = kg3Var.e;
            ul3 ul3VarB = kg3Var.b(dk3VarB);
            for (int i = 0; ul3VarB.d() && i < 8; i++) {
                String strD = ul3VarB.W.d("Location");
                if (strD == null) {
                    strD = null;
                }
                if (strD == null || (cq1VarJ = dk3VarB.a.j(strD)) == null) {
                    break;
                }
                ck3 ck3VarB = dk3VarB.b();
                ck3VarB.a = cq1VarJ;
                ck3VarB.f(dk3VarB.b, dk3VarB.d);
                dk3VarB = ck3VarB.b();
                ul3VarB.close();
                ul3VarB = kg3Var.b(dk3VarB);
            }
            return ul3VarB;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {289}, m = "getEpisodesBySeason")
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
            return HDFilmeProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {316}, m = "getGenre")
    public static final class C02571 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02571(qj0<? super C02571> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {140}, m = "getHome")
    public static final class C02581 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02581(qj0<? super C02581> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {224}, m = "getMovie")
    public static final class C02591 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02591(qj0<? super C02591> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {168}, m = "getMovies")
    public static final class C02601 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02601(qj0<? super C02601> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {330}, m = "getPeople")
    public static final class C02611 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02611(qj0<? super C02611> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {348, 355}, m = "getServers")
    public static final class C02621 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02621(qj0<? super C02621> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {244}, m = "getTvShow")
    public static final class C02631 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02631(qj0<? super C02631> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {175}, m = "getTvShows")
    public static final class C02641 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02641(qj0<? super C02641> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$httpGet$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider$httpGet$2", f = "HDFilmeProvider.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $referer;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$url = str;
            this.$referer = str2;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$url, this.$referer, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            ck3 ck3Var = new ck3();
            ck3Var.h(this.$url);
            ck3Var.d("User-Agent", HDFilmeProvider.USER_AGENT_VALUE);
            String str = this.$referer;
            if (str != null) {
                ck3Var.d("Referer", str);
            }
            ul3 ul3VarG = HDFilmeProvider.client.b(ck3Var.b()).g();
            String str2 = this.$url;
            try {
                if (ul3VarG.f()) {
                    wl3 wl3Var = ul3VarG.X;
                    String strQ = wl3Var != null ? wl3Var.q() : null;
                    if (strQ == null) {
                        strQ = "";
                    }
                    ul3VarG.close();
                    return strQ;
                }
                throw new Exception("HTTP " + ul3VarG.U + " for " + str2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$httpPost$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider$httpPost$2", f = "HDFilmeProvider.kt", l = {}, m = "invokeSuspend")
    public static final class C02652 extends v54 implements rf1 {
        final /* synthetic */ String $json;
        final /* synthetic */ String $referer;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02652(String str, String str2, String str3, qj0<? super C02652> qj0Var) {
            super(2, qj0Var);
            this.$url = str;
            this.$json = str2;
            this.$referer = str3;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C02652 c02652 = new C02652(this.$url, this.$json, this.$referer, qj0Var);
            c02652.L$0 = obj;
            return c02652;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
            return ((C02652) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            Object objA;
            tk0 tk0Var = tk0.R;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            ck3 ck3Var = new ck3();
            ck3Var.h(this.$url);
            ck3Var.d("User-Agent", HDFilmeProvider.USER_AGENT_VALUE);
            ck3Var.d("Accept", "application/json");
            String str = this.$json;
            Pattern pattern = tj2.d;
            ck3Var.f("POST", im0.n(str, ok5.a("application/json")));
            String str2 = this.$referer;
            if (str2 != null) {
                ck3Var.d("Referer", str2);
                String str3 = this.$referer;
                try {
                    xv1.f(str3, "<this>");
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str3);
                    objA = bq1Var.c();
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                cq1 cq1Var = (cq1) objA;
                if (cq1Var != null) {
                    ck3Var.d("Origin", cq1Var.a + "://" + cq1Var.d);
                }
            }
            ul3 ul3VarG = HDFilmeProvider.client.b(ck3Var.b()).g();
            try {
                wl3 wl3Var = ul3VarG.X;
                String strQ = wl3Var != null ? wl3Var.q() : null;
                if (strQ == null) {
                    strQ = "";
                }
                ul3VarG.close();
                return strQ;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    s66.a(ul3VarG, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$resolveDevideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {360, 372}, m = "resolveDevideo")
    public static final class C02661 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02661(qj0<? super C02661> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.resolveDevideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.HDFilmeProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.HDFilmeProvider", f = "HDFilmeProvider.kt", l = {152, 162}, m = "search")
    public static final class C02671 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02671(qj0<? super C02671> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDFilmeProvider.this.search(null, 0, this);
        }
    }

    static {
        HDFilmeProvider hDFilmeProvider = new HDFilmeProvider();
        INSTANCE = hDFilmeProvider;
        name = "HDFilme";
        baseUrl = "https://hd-filme.today";
        logo = t00.p(hDFilmeProvider.getBaseUrl(), "/brand/hdfilme/logo-footer.png");
        language = TranslateLanguage.GERMAN;
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        tt2VarA.h = false;
        tt2VarA.i = false;
        tt2VarA.c.add(new RedirectInterceptor());
        ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
        client = ut2VarE;
        r74 r74Var = new r74(21);
        r74Var.w(hDFilmeProvider.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.S = ut2VarE;
        service = (HDFilmeService) t00.i(r74Var, HDFilmeService.class, "create(...)");
        IMDB_IN_MOVIE_EMBED = new mi3("/custom/movie/(tt\\d+)");
        IMDB_IN_STATE = new mi3("\\\\?\"imdb\\\\?\"\\s*:\\s*\\\\?\"(tt\\d+)");
        MEDIA_ID_IN_STATE = new mi3("\\\\?\"mediaId\\\\?\"\\s*:\\s*(\\d+)");
        SEASON_IN_STATE = new mi3("\\\\?\"season_number\\\\?\"\\s*:\\s*(\\d+)\\s*,\\s*\\\\?\"name\\\\?\"\\s*:\\s*\\\\?\"([^\"\\\\]*)");
        SEASON_AVAILABLE = new mi3("\\\\?\"disponibili\\\\?\"\\s*:\\s*(\\d+)");
    }

    private HDFilmeProvider() {
    }

    private final String abs(String str) {
        if (k24.u(str, "http", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        return k24.u(str, "/", false) ? t00.p(getBaseUrl(), str) : sc0.f(getBaseUrl(), "/", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object httpGet(String str, String str2, qj0<? super String> qj0Var) {
        return l46.g(jw0.b, new AnonymousClass2(str, str2, null), qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object httpPost(String str, String str2, String str3, qj0<? super String> qj0Var) {
        return l46.g(jw0.b, new C02652(str, str2, str3, null), qj0Var);
    }

    private final boolean isSeriesHref(String str) {
        return c24.w(str, "/serie/", false);
    }

    private final AppAdapter.Item parseCard(c11 c11Var) {
        String strD0;
        String string;
        String strD1;
        String strH;
        String strD2;
        String strO = cd2.o(c11Var, "href", "attr(...)");
        Double dG = null;
        if (c24.J(strO)) {
            strO = null;
        }
        if (strO != null) {
            String strO2 = cd2.o(c11Var, "title", "attr(...)");
            if (c24.J(strO2)) {
                c11 c11VarB0 = c11Var.b0(".cv-t");
                strO2 = (c11VarB0 == null || (strD2 = c11VarB0.d0()) == null) ? null : c24.p0(strD2).toString();
                if (strO2 == null) {
                    strO2 = "";
                }
            }
            String str = strO2;
            if (!c24.J(str)) {
                c11 c11VarB1 = c11Var.b0("img");
                String str2 = (c11VarB1 == null || (strH = c11VarB1.h("src")) == null || c24.J(strH)) ? null : strH;
                c11 c11VarB2 = c11Var.b0(".cv-m");
                String string2 = (c11VarB2 == null || (strD1 = c11VarB2.d0()) == null) ? null : c24.p0(strD1).toString();
                if (string2 == null) {
                    string2 = "";
                }
                b92 b92VarA = b56.a(t00.x("\\b(19|20)\\d{2}\\b", "compile(...)", string2, "matcher(...)"), 0, string2);
                String strC = b92VarA != null ? b92VarA.c() : null;
                c11 c11VarB3 = c11Var.b0(".rate");
                if (c11VarB3 != null && (strD0 = c11VarB3.d0()) != null && (string = c24.p0(k24.r(k24.q(strD0, "★", "", false), ',', '.')).toString()) != null) {
                    dG = i24.g(string);
                }
                Double d = dG;
                String strAbs = abs(strO);
                return isSeriesHref(strO) ? new TvShow(strAbs, str, null, strC, null, null, null, d, str2, null, null, null, null, null, null, null, null, false, 261748, null) : new Movie(strAbs, str, null, strC, null, null, null, d, str2, null, null, null, null, null, null, null, false, 130676, null);
            }
        }
        return null;
    }

    private final List<AppAdapter.Item> parseCards(c11 c11Var) {
        f11 f11VarA0 = c11Var.a0("a.cv[href]");
        xv1.e(f11VarA0, "select(...)");
        List<c11> listW0 = ic0.w0(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var2 : listW0) {
            HDFilmeProvider hDFilmeProvider = INSTANCE;
            xv1.c(c11Var2);
            AppAdapter.Item card = hDFilmeProvider.parseCard(c11Var2);
            if (card != null) {
                arrayList.add(card);
            }
        }
        return arrayList;
    }

    private final Meta parseMeta(bx0 bx0Var) {
        String str;
        String strH;
        String strH2;
        Object obj;
        f11 f11VarA0;
        String str2;
        String str3;
        String str4;
        Pattern patternCompile;
        String strD0;
        String string;
        String strH3;
        String strD1;
        c11 c11VarB0 = bx0Var.b0("h1.dh1");
        if (c11VarB0 == null || (strD1 = c11VarB0.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
            c11 c11VarB1 = bx0Var.b0("meta[property=og:title]");
            if (c11VarB1 == null || (strH = c11VarB1.h("content")) == null) {
                str = "";
            } else {
                String string2 = c24.p0(c24.i0(strH, " (", strH)).toString();
                str = string2;
            }
        } else {
            str = string2;
        }
        c11 c11VarB2 = bx0Var.b0("div.poster img");
        if (c11VarB2 == null || (strH2 = c11VarB2.h("src")) == null || c24.J(strH2)) {
            strH2 = null;
        }
        c11 c11VarB3 = bx0Var.b0("button.pcover img");
        String str5 = (c11VarB3 == null || (strH3 = c11VarB3.h("src")) == null || c24.J(strH3)) ? null : strH3;
        c11 c11VarB4 = bx0Var.b0("p.dsyn");
        String str6 = (c11VarB4 == null || (strD0 = c11VarB4.d0()) == null || (string = c24.p0(strD0).toString()) == null || c24.J(string)) ? null : string;
        c11 c11VarB5 = bx0Var.b0("p.dmeta");
        String strD2 = c11VarB5 != null ? c11VarB5.d0() : null;
        String str7 = strD2 != null ? strD2 : "";
        List listZ = c24.Z(str7, new char[]{'|'}, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(c24.p0((String) it.next()).toString());
        }
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            str4 = (String) obj;
            patternCompile = Pattern.compile("(19|20)\\d{2}");
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str4, "input");
        } while (!patternCompile.matcher(str4).matches());
        String str8 = (String) obj;
        b92 b92VarA = b56.a(t00.x("(\\d+)\\s*Min", "compile(...)", str7, "matcher(...)"), 0, str7);
        Integer numK = (b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) ? null : j24.k(str3);
        b92 b92VarA2 = b56.a(t00.x("★\\s*([0-9]+(?:,[0-9]+)?)", "compile(...)", str7, "matcher(...)"), 0, str7);
        Double dG = (b92VarA2 == null || (str2 = (String) ((z82) b92VarA2.a()).get(1)) == null) ? null : i24.g(k24.r(str2, ',', '.'));
        List listW0 = (c11VarB5 == null || (f11VarA0 = c11VarB5.a0("a[href*=/genre/]")) == null) ? null : ic0.w0(f11VarA0);
        if (listW0 == null) {
            listW0 = j21.R;
        }
        List<c11> list = listW0;
        ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
        for (c11 c11Var : list) {
            HDFilmeProvider hDFilmeProvider = INSTANCE;
            String strH4 = c11Var.h("href");
            xv1.e(strH4, "attr(...)");
            arrayList2.add(new Genre(hDFilmeProvider.abs(strH4), t00.m(c11Var, "text(...)"), null, 4, null));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (!c24.J(((Genre) obj2).getName())) {
                arrayList3.add(obj2);
            }
        }
        f11 f11VarA1 = bx0Var.a0("a[href^=/actors/]");
        xv1.e(f11VarA1, "select(...)");
        List<c11> listW1 = ic0.w0(f11VarA1);
        ArrayList arrayList4 = new ArrayList(kc0.B(listW1, 10));
        for (c11 c11Var2 : listW1) {
            HDFilmeProvider hDFilmeProvider2 = INSTANCE;
            String strH5 = c11Var2.h("href");
            xv1.e(strH5, "attr(...)");
            arrayList4.add(new People(hDFilmeProvider2.abs(strH5), t00.m(c11Var2, "text(...)"), null, null, null, null, null, null, 252, null));
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList4.get(i3);
            i3++;
            if (!c24.J(((People) obj3).getName())) {
                arrayList5.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj4 = arrayList5.get(i4);
            i4++;
            if (hashSet.add(((People) obj4).getId())) {
                arrayList6.add(obj4);
            }
        }
        return new Meta(str, strH2, str5, str6, str8, numK, dG, arrayList3, arrayList6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ed, code lost:
    
        if (r13 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resolveDevideo(java.lang.String r12, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r13) {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.HDFilmeProvider.resolveDevideo(java.lang.String, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i;
        rw1 rw1VarS;
        int iR;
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
        Object objHttpGet = anonymousClass1.result;
        Object obj = tk0.R;
        int i3 = anonymousClass1.label;
        int i4 = 0;
        int i5 = 1;
        if (i3 == 0) {
            o56.d(objHttpGet);
            List listZ = c24.Z(str, new char[]{'|'}, 6);
            if (listZ.size() >= 4) {
                String str3 = (String) listZ.get(1);
                String str4 = (String) listZ.get(2);
                Integer numK = j24.k((String) listZ.get(3));
                if (numK != null) {
                    int iIntValue = numK.intValue();
                    if (!c24.J(str4) && !c24.J(str3)) {
                        String str5 = getBaseUrl() + "/api/folgen?m=" + str3 + "&s=" + iIntValue;
                        String str6 = (String) listZ.get(0);
                        anonymousClass1.L$0 = str4;
                        anonymousClass1.I$0 = iIntValue;
                        anonymousClass1.label = 1;
                        objHttpGet = httpGet(str5, str6, anonymousClass1);
                        if (objHttpGet == obj) {
                            return obj;
                        }
                        str2 = str4;
                        i = iIntValue;
                    }
                }
            }
            return j21.R;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = anonymousClass1.I$0;
        str2 = (String) anonymousClass1.L$0;
        o56.d(objHttpGet);
        tw1 tw1Var = new tw1((String) objHttpGet);
        if (tw1Var.p("ok", false) && (rw1VarS = tw1Var.s("episodi")) != null) {
            ArrayList arrayList = new ArrayList();
            int size = rw1VarS.R.size();
            int i6 = 0;
            while (i6 < size) {
                tw1 tw1VarJ = rw1VarS.j(i6);
                if (tw1VarJ != null && (iR = tw1VarJ.r(-1, "episode_number")) > 0 && (!tw1VarJ.a.containsKey("stream_available") || tw1VarJ.r(i5, "stream_available") != 0)) {
                    StringBuilder sbM = sc0.m("https://devideosrc.co/custom/serial/", str2, "/", "/", i);
                    sbM.append(iR);
                    String string = sbM.toString();
                    String strW = tw1VarJ.w("name", "");
                    if (c24.J(strW)) {
                        strW = cd2.l(iR, "Folge ");
                    }
                    String str7 = strW;
                    String strW2 = tw1VarJ.w("air_date", "");
                    xv1.c(strW2);
                    if (c24.J(strW2) || strW2.equals("null")) {
                        strW2 = null;
                    }
                    String strM0 = strW2 != null ? c24.m0(10, strW2) : null;
                    String strW3 = tw1VarJ.w("foto", "");
                    xv1.c(strW3);
                    String str8 = k24.u(strW3, "http", false) ? strW3 : null;
                    String strW4 = tw1VarJ.w("overview", "");
                    xv1.c(strW4);
                    arrayList.add(new Episode(string, iR, str7, strM0, str8, (c24.J(strW4) || strW4.equals("null")) ? null : strW4, null, null, 192, null));
                }
                i6++;
                i5 = 1;
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (hashSet.add(new Integer(((Episode) obj2).getNumber()))) {
                    arrayList2.add(obj2);
                }
            }
            return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getEpisodesBySeason$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                }
            }, arrayList2);
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02571 c02571;
        String str2;
        HDFilmeProvider hDFilmeProvider;
        String strD0;
        if (qj0Var instanceof C02571) {
            c02571 = (C02571) qj0Var;
            int i2 = c02571.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02571.label = i2 - Integer.MIN_VALUE;
            } else {
                c02571 = new C02571(qj0Var);
            }
        } else {
            c02571 = new C02571(qj0Var);
        }
        Object page = c02571.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02571.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i > 1) {
                    str2 = str + (c24.x(str, '?') ? "&" : "?") + "page=" + i;
                } else {
                    str2 = str;
                }
                HDFilmeService hDFilmeService = service;
                c02571.L$0 = this;
                c02571.L$1 = str;
                c02571.label = 1;
                page = hDFilmeService.getPage(str2, c02571);
                if (page == tk0Var) {
                    return tk0Var;
                }
                hDFilmeProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c02571.L$1;
                hDFilmeProvider = (HDFilmeProvider) c02571.L$0;
                o56.d(page);
            }
            c11 c11Var = (bx0) page;
            c11 c11VarB0 = c11Var.b0("h1");
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            if (string == null) {
                string = "";
            }
            c11 c11VarB1 = c11Var.b0("main");
            if (c11VarB1 != null) {
                c11Var = c11VarB1;
            }
            List<AppAdapter.Item> cards = hDFilmeProvider.parseCards(c11Var);
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (obj instanceof Show) {
                    arrayList.add(obj);
                }
            }
            return new Genre(str, string, arrayList);
        } catch (Exception unused) {
            return new Genre(str, "", null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02581 c02581;
        String strD0;
        if (qj0Var instanceof C02581) {
            c02581 = (C02581) qj0Var;
            int i = c02581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02581.label = i - Integer.MIN_VALUE;
            } else {
                c02581 = new C02581(qj0Var);
            }
        } else {
            c02581 = new C02581(qj0Var);
        }
        Object home = c02581.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02581.label;
        if (i2 == 0) {
            o56.d(home);
            HDFilmeService hDFilmeService = service;
            c02581.label = 1;
            home = hDFilmeService.getHome(c02581);
            if (home == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(home);
        }
        f11 f11VarA0 = ((bx0) home).a0("section.rail");
        xv1.e(f11VarA0, "select(...)");
        List<c11> listW0 = ic0.w0(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : listW0) {
            c11 c11VarB0 = c11Var.b0(".rail-title");
            Category category = null;
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            if (string == null) {
                string = "";
            }
            List<AppAdapter.Item> cards = INSTANCE.parseCards(c11Var);
            if (!c24.J(string) && !cards.isEmpty()) {
                category = new Category(string, cards);
            }
            if (category != null) {
                arrayList.add(category);
            }
        }
        return arrayList;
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
        C02591 c02591;
        HDFilmeProvider hDFilmeProvider;
        String str2 = str;
        if (qj0Var instanceof C02591) {
            c02591 = (C02591) qj0Var;
            int i = c02591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02591.label = i - Integer.MIN_VALUE;
            } else {
                c02591 = new C02591(qj0Var);
            }
        } else {
            c02591 = new C02591(qj0Var);
        }
        Object page = c02591.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02591.label;
        if (i2 == 0) {
            o56.d(page);
            HDFilmeService hDFilmeService = service;
            c02591.L$0 = this;
            c02591.L$1 = str2;
            c02591.label = 1;
            page = hDFilmeService.getPage(str2, c02591);
            if (page == tk0Var) {
                return tk0Var;
            }
            hDFilmeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02591.L$1;
            hDFilmeProvider = (HDFilmeProvider) c02591.L$0;
            o56.d(page);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) page;
        Meta meta = hDFilmeProvider.parseMeta(bx0Var);
        String strV = bx0Var.V();
        mi3 mi3Var = IMDB_IN_MOVIE_EMBED;
        xv1.c(strV);
        b92 b92VarB = mi3Var.b(strV);
        return new Movie(str3, meta.getTitle(), meta.getOverview(), meta.getYear(), meta.getRuntime(), null, null, meta.getRating(), meta.getPoster(), meta.getBanner(), b92VarB != null ? (String) ((z82) b92VarB.a()).get(1) : null, null, meta.getGenres(), null, meta.getCast(), null, false, 108640, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C02601 c02601;
        HDFilmeProvider hDFilmeProvider;
        if (qj0Var instanceof C02601) {
            c02601 = (C02601) qj0Var;
            int i2 = c02601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02601.label = i2 - Integer.MIN_VALUE;
            } else {
                c02601 = new C02601(qj0Var);
            }
        } else {
            c02601 = new C02601(qj0Var);
        }
        Object page = c02601.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02601.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                String str = i > 1 ? getBaseUrl() + "/filme1?page=" + i : getBaseUrl() + "/filme1";
                HDFilmeService hDFilmeService = service;
                c02601.L$0 = this;
                c02601.label = 1;
                page = hDFilmeService.getPage(str, c02601);
                if (page == tk0Var) {
                    return tk0Var;
                }
                hDFilmeProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hDFilmeProvider = (HDFilmeProvider) c02601.L$0;
                o56.d(page);
            }
            List<AppAdapter.Item> cards = hDFilmeProvider.parseCards((c11) page);
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (obj instanceof Movie) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C02611 c02611;
        HDFilmeProvider hDFilmeProvider;
        String str2;
        int i2;
        String strD0;
        if (qj0Var instanceof C02611) {
            c02611 = (C02611) qj0Var;
            int i3 = c02611.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02611.label = i3 - Integer.MIN_VALUE;
            } else {
                c02611 = new C02611(qj0Var);
            }
        } else {
            c02611 = new C02611(qj0Var);
        }
        Object page = c02611.result;
        tk0 tk0Var = tk0.R;
        int i4 = c02611.label;
        if (i4 == 0) {
            o56.d(page);
            HDFilmeService hDFilmeService = service;
            c02611.L$0 = this;
            c02611.L$1 = str;
            c02611.I$0 = i;
            c02611.label = 1;
            page = hDFilmeService.getPage(str, c02611);
            if (page == tk0Var) {
                return tk0Var;
            }
            hDFilmeProvider = this;
            str2 = str;
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c02611.I$0;
            String str3 = (String) c02611.L$1;
            hDFilmeProvider = (HDFilmeProvider) c02611.L$0;
            o56.d(page);
            str2 = str3;
        }
        c11 c11Var = (bx0) page;
        c11 c11VarB0 = c11Var.b0("h1");
        String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
        if (string == null) {
            string = "";
        }
        String str4 = string;
        if (i2 > 1) {
            return new People(str2, str4, null, null, null, null, null, null, 252, null);
        }
        c11 c11VarB1 = c11Var.b0("main");
        if (c11VarB1 != null) {
            c11Var = c11VarB1;
        }
        List<AppAdapter.Item> cards = hDFilmeProvider.parseCards(c11Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : cards) {
            if (obj instanceof Show) {
                arrayList.add(obj);
            }
        }
        return new People(str2, str4, null, null, null, null, null, arrayList, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C02621 c02621;
        HDFilmeProvider hDFilmeProvider;
        HDFilmeProvider hDFilmeProvider2;
        Object objResolveDevideo;
        String str2;
        String imdbId;
        if (qj0Var instanceof C02621) {
            c02621 = (C02621) qj0Var;
            int i = c02621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02621.label = i - Integer.MIN_VALUE;
            } else {
                c02621 = new C02621(qj0Var);
            }
        } else {
            c02621 = new C02621(qj0Var);
        }
        Object page = c02621.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02621.label;
        j21 j21Var = j21.R;
        if (i2 == 0) {
            o56.d(page);
            if (c24.w(str, "/custom/serial/", false) || c24.w(str, "/custom/movie/", false)) {
                hDFilmeProvider = this;
                c02621.L$0 = null;
                c02621.L$1 = null;
                c02621.label = 2;
                objResolveDevideo = hDFilmeProvider.resolveDevideo(str, c02621);
                if (objResolveDevideo != tk0Var) {
                    return objResolveDevideo;
                }
            } else {
                if (type instanceof Video.Type.Episode) {
                    return j21Var;
                }
                HDFilmeService hDFilmeService = service;
                c02621.L$0 = this;
                c02621.L$1 = type;
                c02621.label = 1;
                page = hDFilmeService.getPage(str, c02621);
                if (page != tk0Var) {
                    hDFilmeProvider2 = this;
                }
            }
            return tk0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
            return page;
        }
        type = (Video.Type) c02621.L$1;
        hDFilmeProvider2 = (HDFilmeProvider) c02621.L$0;
        o56.d(page);
        String strV = ((bx0) page).V();
        mi3 mi3Var = IMDB_IN_MOVIE_EMBED;
        xv1.c(strV);
        b92 b92VarB = mi3Var.b(strV);
        if (b92VarB == null || (str2 = (String) ((z82) b92VarB.a()).get(1)) == null) {
            Video.Type.Movie movie = type instanceof Video.Type.Movie ? (Video.Type.Movie) type : null;
            if (movie == null || (imdbId = movie.getImdbId()) == null) {
                str2 = null;
            } else {
                if (!k24.u(imdbId, "tt", false)) {
                    imdbId = null;
                }
                str2 = imdbId;
            }
            if (str2 == null) {
                return j21Var;
            }
        }
        hDFilmeProvider = hDFilmeProvider2;
        str = "https://devideosrc.co/custom/movie/".concat(str2);
        c02621.L$0 = null;
        c02621.L$1 = null;
        c02621.label = 2;
        objResolveDevideo = hDFilmeProvider.resolveDevideo(str, c02621);
        if (objResolveDevideo != tk0Var) {
            return tk0Var;
        }
        return objResolveDevideo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02631 c02631;
        HDFilmeProvider hDFilmeProvider;
        String str2 = str;
        if (qj0Var instanceof C02631) {
            c02631 = (C02631) qj0Var;
            int i = c02631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02631.label = i - Integer.MIN_VALUE;
            } else {
                c02631 = new C02631(qj0Var);
            }
        } else {
            c02631 = new C02631(qj0Var);
        }
        Object page = c02631.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02631.label;
        if (i2 == 0) {
            o56.d(page);
            HDFilmeService hDFilmeService = service;
            c02631.L$0 = this;
            c02631.L$1 = str2;
            c02631.label = 1;
            page = hDFilmeService.getPage(str2, c02631);
            if (page == tk0Var) {
                return tk0Var;
            }
            hDFilmeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02631.L$1;
            hDFilmeProvider = (HDFilmeProvider) c02631.L$0;
            o56.d(page);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) page;
        Meta meta = hDFilmeProvider.parseMeta(bx0Var);
        String strV = bx0Var.V();
        mi3 mi3Var = IMDB_IN_STATE;
        xv1.c(strV);
        b92 b92VarB = mi3Var.b(strV);
        String str4 = b92VarB != null ? (String) ((z82) b92VarB.a()).get(1) : null;
        if (str4 == null) {
            str4 = "";
        }
        b92 b92VarB2 = MEDIA_ID_IN_STATE.b(strV);
        String str5 = b92VarB2 != null ? (String) ((z82) b92VarB2.a()).get(1) : null;
        List listO = as3.o(new ia1(as3.c(as3.l(mi3.c(SEASON_IN_STATE, strV), new HDFilmeProvider$getTvShow$seasons$1(strV, str3, str5 != null ? str5 : "", str4)), HDFilmeProvider$getTvShow$seasons$2.INSTANCE), new Comparator() { // from class: com.streamflixreborn.streamflix.providers.HDFilmeProvider$getTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }));
        String title = meta.getTitle();
        String poster = meta.getPoster();
        String banner = meta.getBanner();
        return new TvShow(str3, title, meta.getOverview(), meta.getYear(), null, null, null, meta.getRating(), poster, banner, c24.J(str4) ? null : str4, null, listO, meta.getGenres(), null, meta.getCast(), null, false, 215152, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C02641 c02641;
        HDFilmeProvider hDFilmeProvider;
        if (qj0Var instanceof C02641) {
            c02641 = (C02641) qj0Var;
            int i2 = c02641.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02641.label = i2 - Integer.MIN_VALUE;
            } else {
                c02641 = new C02641(qj0Var);
            }
        } else {
            c02641 = new C02641(qj0Var);
        }
        Object page = c02641.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02641.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                String str = i > 1 ? getBaseUrl() + "/serien?page=" + i : getBaseUrl() + "/serien";
                HDFilmeService hDFilmeService = service;
                c02641.L$0 = this;
                c02641.label = 1;
                page = hDFilmeService.getPage(str, c02641);
                if (page == tk0Var) {
                    return tk0Var;
                }
                hDFilmeProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hDFilmeProvider = (HDFilmeProvider) c02641.L$0;
                o56.d(page);
            }
            List<AppAdapter.Item> cards = hDFilmeProvider.parseCards((c11) page);
            ArrayList arrayList = new ArrayList();
            for (Object obj : cards) {
                if (obj instanceof TvShow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        Object objA;
        try {
            String src = server.getSrc();
            xv1.f(src, "<this>");
            bq1 bq1Var = new bq1();
            bq1Var.f(null, src);
            objA = bq1Var.c().d;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = "";
        }
        return k24.m((String) objA, "superplayer.ws", false) ? new DroploadExtractor().extract(server.getSrc(), qj0Var) : Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r11 == r1) goto L47;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r9, int r10, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r11) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.HDFilmeProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
