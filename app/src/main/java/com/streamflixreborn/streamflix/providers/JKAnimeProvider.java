package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.extractors.JKPlayerExtractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a42;
import defpackage.at0;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cu3;
import defpackage.dm3;
import defpackage.e86;
import defpackage.ew2;
import defpackage.f11;
import defpackage.go2;
import defpackage.i91;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.ke0;
import defpackage.l46;
import defpackage.lv1;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mv1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tw1;
import defpackage.u80;
import defpackage.v54;
import defpackage.v66;
import defpackage.wl3;
import defpackage.ww1;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class JKAnimeProvider implements Provider {
    private static final List<Genre> DIRECTORY_CATEGORIES;
    private static final mi3 DIRECTORY_FILTER_REGEX;
    private static final int EPISODES_PER_PAGE = 16;
    private static final mi3 EPISODE_URL_REGEX;
    private static final List<Genre> GENRES;
    public static final JKAnimeProvider INSTANCE;
    private static final Set<String> SUPPORTED_SERVER_NAMES;
    private static final mi3 VIDEO_IFRAME_REGEX;
    private static final String baseUrl;
    private static volatile String csrfToken;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final JKAnimeService service;
    private static final go2 sessionMutex;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnimeDetails {
        private final List<Genre> genres;
        private final String numericId;
        private final String overview;
        private final String poster;
        private final String quality;
        private final List<Show> recommendations;
        private final Integer runtime;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public AnimeDetails(String str, String str2, String str3, String str4, Integer num, String str5, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "numericId");
            xv1.f(str2, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            this.numericId = str;
            this.title = str2;
            this.overview = str3;
            this.poster = str4;
            this.runtime = num;
            this.quality = str5;
            this.genres = list;
            this.recommendations = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnimeDetails copy$default(AnimeDetails animeDetails, String str, String str2, String str3, String str4, Integer num, String str5, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = animeDetails.numericId;
            }
            if ((i & 2) != 0) {
                str2 = animeDetails.title;
            }
            if ((i & 4) != 0) {
                str3 = animeDetails.overview;
            }
            if ((i & 8) != 0) {
                str4 = animeDetails.poster;
            }
            if ((i & 16) != 0) {
                num = animeDetails.runtime;
            }
            if ((i & 32) != 0) {
                str5 = animeDetails.quality;
            }
            if ((i & 64) != 0) {
                list = animeDetails.genres;
            }
            if ((i & 128) != 0) {
                list2 = animeDetails.recommendations;
            }
            List list3 = list;
            List list4 = list2;
            Integer num2 = num;
            String str6 = str5;
            return animeDetails.copy(str, str2, str3, str4, num2, str6, list3, list4);
        }

        public final String component1() {
            return this.numericId;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.overview;
        }

        public final String component4() {
            return this.poster;
        }

        public final Integer component5() {
            return this.runtime;
        }

        public final String component6() {
            return this.quality;
        }

        public final List<Genre> component7() {
            return this.genres;
        }

        public final List<Show> component8() {
            return this.recommendations;
        }

        public final AnimeDetails copy(String str, String str2, String str3, String str4, Integer num, String str5, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "numericId");
            xv1.f(str2, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            return new AnimeDetails(str, str2, str3, str4, num, str5, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimeDetails)) {
                return false;
            }
            AnimeDetails animeDetails = (AnimeDetails) obj;
            return xv1.a(this.numericId, animeDetails.numericId) && xv1.a(this.title, animeDetails.title) && xv1.a(this.overview, animeDetails.overview) && xv1.a(this.poster, animeDetails.poster) && xv1.a(this.runtime, animeDetails.runtime) && xv1.a(this.quality, animeDetails.quality) && xv1.a(this.genres, animeDetails.genres) && xv1.a(this.recommendations, animeDetails.recommendations);
        }

        public final List<Genre> getGenres() {
            return this.genres;
        }

        public final String getNumericId() {
            return this.numericId;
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

        public final List<Show> getRecommendations() {
            return this.recommendations;
        }

        public final Integer getRuntime() {
            return this.runtime;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iC = sc0.c(this.numericId.hashCode() * 31, 31, this.title);
            String str = this.overview;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.poster;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.runtime;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.quality;
            return this.recommendations.hashCode() + cd2.i(this.genres, (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            String str = this.numericId;
            String str2 = this.title;
            String str3 = this.overview;
            String str4 = this.poster;
            Integer num = this.runtime;
            String str5 = this.quality;
            List<Genre> list = this.genres;
            List<Show> list2 = this.recommendations;
            StringBuilder sbT = t00.t("AnimeDetails(numericId=", str, ", title=", str2, ", overview=");
            sc0.u(sbT, str3, ", poster=", str4, ", runtime=");
            sbT.append(num);
            sbT.append(", quality=");
            sbT.append(str5);
            sbT.append(", genres=");
            sbT.append(list);
            sbT.append(", recommendations=");
            sbT.append(list2);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface JKAnimeService {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object post$default(JKAnimeService jKAnimeService, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
                }
                if ((i & 4) != 0) {
                    str3 = null;
                }
                return jKAnimeService.post(str, str2, str3, qj0Var);
            }
        }

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"X-Requested-With: XMLHttpRequest", "Accept: application/json, text/javascript, */*; q=0.01"})
        @ew2
        @kc1
        Object post(@qv4 String str, @i91("_token") String str2, @i91("q") String str3, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$ensureCsrfToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {647, 304}, m = "ensureCsrfToken")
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
            return JKAnimeProvider.this.ensureCsrfToken(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getEpisodePage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {284}, m = "getEpisodePage")
    public static final class C02681 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02681(qj0<? super C02681> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getEpisodePage(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {193}, m = "getEpisodesBySeason")
    public static final class C02691 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02691(qj0<? super C02691> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {MlKitException.CODE_SCANNER_CANCELLED, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE}, m = "getGenre")
    public static final class C02701 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02701(qj0<? super C02701> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider$getHome$2", f = "JKAnimeProvider.kt", l = {83, 90, 93}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:48:0x010e  */
        /* JADX WARN: Code duplicated, block: B:52:0x011e  */
        /* JADX WARN: Code duplicated, block: B:54:0x0121  */
        /* JADX WARN: Code duplicated, block: B:60:0x013b  */
        /* JADX WARN: Code duplicated, block: B:62:0x013e  */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            List list;
            at0 at0Var;
            List list2;
            bx0 bx0Var;
            List list3;
            List latestEpisodes;
            List featured;
            List listP0;
            bx0 bx0Var2;
            List list4;
            List list5;
            List listP1;
            List topAnime;
            List list6;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new JKAnimeProvider$getHome$2$home$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new JKAnimeProvider$getHome$2$series$1(null), 3);
                bt0 bt0VarA2 = l46.a(sk0Var, null, new JKAnimeProvider$getHome$2$movies$1(null), 3);
                a42 a42VarD = v66.d();
                this.L$0 = at0VarA;
                this.L$1 = bt0VarA2;
                this.L$2 = a42VarD;
                this.L$3 = a42VarD;
                this.label = 1;
                Object objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                    list = a42VarD;
                    at0Var = bt0VarA2;
                    obj = objT;
                    list2 = list;
                }
                return tk0Var;
            }
            if (i == 1) {
                list2 = (List) this.L$3;
                list = (List) this.L$2;
                at0Var = (at0) this.L$1;
                at0VarA = (at0) this.L$0;
                o56.d(obj);
            } else {
                if (i == 2) {
                    bx0Var = (bx0) this.L$3;
                    list3 = (List) this.L$2;
                    list = (List) this.L$1;
                    at0Var = (at0) this.L$0;
                    o56.d(obj);
                    listP0 = ic0.p0((Iterable) obj, 20);
                    if (listP0.isEmpty()) {
                        listP0 = null;
                    }
                    if (listP0 != null) {
                        list3.add(new Category("Series recientes", listP0));
                    }
                    this.L$0 = list;
                    this.L$1 = list3;
                    this.L$2 = bx0Var;
                    this.L$3 = null;
                    this.label = 3;
                    obj = at0Var.L(this);
                    if (obj != tk0Var) {
                        bx0Var2 = bx0Var;
                        list4 = list3;
                        list5 = list;
                    }
                    return tk0Var;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bx0Var2 = (bx0) this.L$2;
                list4 = (List) this.L$1;
                list5 = (List) this.L$0;
                o56.d(obj);
            }
            listP1 = ic0.p0((Iterable) obj, 20);
            if (listP1.isEmpty()) {
                listP1 = null;
            }
            if (listP1 != null) {
                list4.add(new Category("Películas recientes", listP1));
            }
            if (bx0Var2 != null && (topAnime = JKAnimeProvider.INSTANCE.parseTopAnime(bx0Var2)) != null) {
                list6 = topAnime.isEmpty() ? null : topAnime;
                if (list6 != null) {
                    list4.add(new Category("Top animes", list6));
                }
            }
            return v66.a(list5);
            bx0 bx0Var3 = (bx0) obj;
            if (bx0Var3 != null && (featured = JKAnimeProvider.INSTANCE.parseFeatured(bx0Var3)) != null) {
                if (featured.isEmpty()) {
                    featured = null;
                }
                if (featured != null) {
                    list2.add(new Category("", featured));
                }
            }
            if (bx0Var3 != null && (latestEpisodes = JKAnimeProvider.INSTANCE.parseLatestEpisodes(bx0Var3)) != null) {
                if (latestEpisodes.isEmpty()) {
                    latestEpisodes = null;
                }
                if (latestEpisodes != null) {
                    list2.add(new Category("Últimos episodios", latestEpisodes));
                }
            }
            this.L$0 = at0Var;
            this.L$1 = list;
            this.L$2 = list2;
            this.L$3 = bx0Var3;
            this.label = 2;
            Object objL = at0VarA.L(this);
            if (objL != tk0Var) {
                List list7 = list2;
                bx0Var = bx0Var3;
                obj = objL;
                list3 = list7;
                listP0 = ic0.p0((Iterable) obj, 20);
                if (listP0.isEmpty()) {
                    listP0 = null;
                }
                if (listP0 != null) {
                    list3.add(new Category("Series recientes", listP0));
                }
                this.L$0 = list;
                this.L$1 = list3;
                this.L$2 = bx0Var;
                this.L$3 = null;
                this.label = 3;
                obj = at0Var.L(this);
                if (obj != tk0Var) {
                    bx0Var2 = bx0Var;
                    list4 = list3;
                    list5 = list;
                    listP1 = ic0.p0((Iterable) obj, 20);
                    if (listP1.isEmpty()) {
                        listP1 = null;
                    }
                    if (listP1 != null) {
                        list4.add(new Category("Películas recientes", listP1));
                    }
                    if (bx0Var2 != null) {
                        if (topAnime.isEmpty()) {
                        }
                        if (list6 != null) {
                            list4.add(new Category("Top animes", list6));
                        }
                    }
                    return v66.a(list5);
                }
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {140}, m = "getMovie")
    public static final class C02711 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02711(qj0<? super C02711> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {129}, m = "getMovies")
    public static final class C02721 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02721(qj0<? super C02721> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {262}, m = "getPage")
    public static final class C02731 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02731(qj0<? super C02731> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getPage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {223, 224, 228}, m = "getServers")
    public static final class C02741 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02741(qj0<? super C02741> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {157, 159}, m = "getTvShow")
    public static final class C02751 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02751(qj0<? super C02751> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {134}, m = "getTvShows")
    public static final class C02761 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02761(qj0<? super C02761> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$postJson$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {289, 290, 292, 293}, m = "postJson")
    public static final class C02771 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02771(qj0<? super C02771> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.postJson(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$refreshCsrfToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {646, 309}, m = "refreshCsrfToken")
    public static final class C02781 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02781(qj0<? super C02781> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.refreshCsrfToken(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$refreshCsrfTokenUnlocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {313}, m = "refreshCsrfTokenUnlocked")
    public static final class C02791 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02791(qj0<? super C02791> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.refreshCsrfTokenUnlocked(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.JKAnimeProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider", f = "JKAnimeProvider.kt", l = {106}, m = "search")
    public static final class C02801 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02801(qj0<? super C02801> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JKAnimeProvider.this.search(null, 0, this);
        }
    }

    static {
        JKAnimeProvider jKAnimeProvider = new JKAnimeProvider();
        INSTANCE = jKAnimeProvider;
        name = "JKAnime";
        baseUrl = JKPlayerExtractor.JKANIME_URL;
        language = TranslateLanguage.SPANISH;
        logo = "https://cdn.jkdesa.com/assets3/css/img/jkanimenet.png";
        r74 r74Var = new r74(21);
        r74Var.w(jKAnimeProvider.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(NetworkClient.INSTANCE.getDefault());
        service = (JKAnimeService) r74Var.z().b(JKAnimeService.class);
        sessionMutex = new jo2();
        EPISODE_URL_REGEX = new mi3("/\\d+/?(?:\\?.*)?$");
        DIRECTORY_FILTER_REGEX = new mi3("directory:(type|category):(.+)");
        VIDEO_IFRAME_REGEX = new mi3("video\\[(\\d+)]\\s*=\\s*['\\\"].*?src=[\\\"']([^\\\"']+)[\\\"']", cu3.i(ni3.IGNORE_CASE, ni3.DOT_MATCHES_ALL));
        SUPPORTED_SERVER_NAMES = cu3.i("Streamwish", "VOE", "Vidhide", "Filemoon", "Mixdrop", "Mp4upload", "Streamtape", "Doodstream");
        DIRECTORY_CATEGORIES = jc0.v(new Genre("directory:type:animes", "Animes", null, 4, null), new Genre("directory:type:peliculas", "Películas", null, 4, null), new Genre("directory:type:especiales", "Especiales", null, 4, null), new Genre("directory:type:ovas", "OVAs", null, 4, null), new Genre("directory:type:onas", "ONAs", null, 4, null), new Genre("directory:category:donghua", "Donghua", null, 4, null), new Genre("directory:category:latino", "Categoria Español latino", null, 4, null));
        GENRES = jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("sci-fi", "Ciencia ficción", null, 4, null), new Genre("shoujo", "Shoujo", null, 4, null), new Genre("shounen", "Shounen", null, 4, null), new Genre("seinen", "Seinen", null, 4, null), new Genre("sobrenatural", "Sobrenatural", null, 4, null), new Genre("deportes", "Deportes", null, 4, null), new Genre("terror", "Terror", null, 4, null), new Genre("latino", "Género Español latino", null, 4, null), new Genre("isekai", "Isekai", null, 4, null));
    }

    private JKAnimeProvider() {
    }

    private final String animeUrl(String str) {
        return cd2.q(getBaseUrl(), "/", normalizeSlug(str), "/");
    }

    private final String decodeBase64(String str) {
        Object objA;
        if (c24.J(str)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            objA = c24.p0(new String(bArrDecode, u80.a)).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null || !k24.u(str2, "http", false)) {
            return null;
        }
        return str2;
    }

    private final String decodeHtml(String str) {
        return k24.q(k24.q(str, "&amp;", "&", false), "\\/", "/", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureCsrfToken(qj0<? super String> qj0Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        String str;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                String str2 = csrfToken;
                if (str2 != null) {
                    if (c24.J(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        return str2;
                    }
                }
                go2 go2Var3 = sessionMutex;
                anonymousClass1.L$0 = go2Var3;
                anonymousClass1.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(anonymousClass1);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) anonymousClass1.L$0;
                try {
                    o56.d(obj);
                    go2Var2 = go2Var2;
                    str = (String) obj;
                    go2Var = go2Var2;
                    ((jo2) go2Var).e(null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var4 = (go2) anonymousClass1.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            str = csrfToken;
            if (str != null) {
                if (c24.J(str)) {
                    str = null;
                }
                if (str == null) {
                }
                ((jo2) go2Var).e(null);
                return str;
            }
            JKAnimeProvider jKAnimeProvider = INSTANCE;
            anonymousClass1.L$0 = go2Var;
            anonymousClass1.label = 2;
            Object objRefreshCsrfTokenUnlocked = jKAnimeProvider.refreshCsrfTokenUnlocked(anonymousClass1);
            if (objRefreshCsrfTokenUnlocked != tk0Var) {
                go2Var2 = go2Var;
                obj = objRefreshCsrfTokenUnlocked;
                str = (String) obj;
                go2Var = go2Var2;
                ((jo2) go2Var).e(null);
                return str;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    private final String extractBalancedJson(String str, String str2, char c, char c2) {
        int iG;
        int iH = c24.H(str, str2, 0, false, 6);
        if (iH < 0 || (iG = c24.G(str, c, str2.length() + iH, 4)) < 0) {
            return null;
        }
        int length = str.length();
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = iG; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == c) {
                i++;
            } else if (cCharAt == c2 && (i = i - 1) == 0) {
                String strSubstring = str.substring(iG, i2 + 1);
                xv1.e(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }

    private final String extractJsonArray(String str, String str2) {
        return extractBalancedJson(str, str2, '[', ']');
    }

    private final String extractJsonObject(String str, String str2) {
        return extractBalancedJson(str, str2, '{', '}');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDirectoryPage(int i, String str, String str2, String str3, qj0<? super bx0> qj0Var) {
        String str4 = getBaseUrl() + "/directorio";
        xv1.f(str4, "<this>");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, str4);
        bq1 bq1VarF = bq1Var.c().f();
        if (str != null) {
            bq1VarF.b("tipo", str);
        }
        if (str2 != null) {
            bq1VarF.b("genero", str2);
        }
        if (str3 != null) {
            bq1VarF.b("categoria", str3);
        }
        if (i < 1) {
            i = 1;
        }
        bq1VarF.b("p", String.valueOf(i));
        return getPage(bq1VarF.c().i, qj0Var);
    }

    public static /* synthetic */ Object getDirectoryPage$default(JKAnimeProvider jKAnimeProvider, int i, String str, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return jKAnimeProvider.getDirectoryPage(i, str, str2, str3, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getEpisodePage(String str, int i, qj0<? super tw1> qj0Var) {
        C02681 c02681;
        if (qj0Var instanceof C02681) {
            c02681 = (C02681) qj0Var;
            int i2 = c02681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02681.label = i2 - Integer.MIN_VALUE;
            } else {
                c02681 = new C02681(qj0Var);
            }
        } else {
            c02681 = new C02681(qj0Var);
        }
        C02681 c02682 = c02681;
        Object objPostJson$default = c02682.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02682.label;
        if (i3 == 0) {
            o56.d(objPostJson$default);
            String baseUrl2 = getBaseUrl();
            if (i < 1) {
                i = 1;
            }
            c02682.label = 1;
            objPostJson$default = postJson$default(this, baseUrl2 + "/ajax/episodes/" + str + "/" + i, null, c02682, 2, null);
            if (objPostJson$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objPostJson$default);
        }
        return new tw1((String) objPostJson$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPage(String str, qj0<? super bx0> qj0Var) {
        C02731 c02731;
        JKAnimeProvider jKAnimeProvider;
        if (qj0Var instanceof C02731) {
            c02731 = (C02731) qj0Var;
            int i = c02731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02731.label = i - Integer.MIN_VALUE;
            } else {
                c02731 = new C02731(qj0Var);
            }
        } else {
            c02731 = new C02731(qj0Var);
        }
        Object page = c02731.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02731.label;
        if (i2 == 0) {
            o56.d(page);
            JKAnimeService jKAnimeService = service;
            c02731.L$0 = this;
            c02731.label = 1;
            page = jKAnimeService.getPage(str, c02731);
            if (page == tk0Var) {
                return tk0Var;
            }
            jKAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jKAnimeProvider = (JKAnimeProvider) c02731.L$0;
            o56.d(page);
        }
        jKAnimeProvider.updateCsrfToken((bx0) page);
        return page;
    }

    private final String metadataValue(c11 c11Var, String str) {
        f11 f11VarA0;
        Object obj;
        String strD0;
        String string;
        if (c11Var != null && (f11VarA0 = c11Var.a0("li")) != null) {
            int size = f11VarA0.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i);
                i++;
                c11 c11VarB0 = ((c11) obj).b0("span");
                if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(strD0).toString()) != null && k24.u(string, str, true)) {
                    break;
                }
            }
            c11 c11Var2 = (c11) obj;
            if (c11Var2 != null) {
                c11 c11VarO = c11Var2.o();
                xv1.e(c11VarO, "clone(...)");
                c11VarO.a0("span").h();
                String strD1 = c11VarO.d0();
                xv1.e(strD1, "text(...)");
                String string2 = c24.p0(strD1).toString();
                if (!c24.J(string2)) {
                    return string2;
                }
            }
        }
        return null;
    }

    private final String normalizePosterUrl(String str) {
        String string;
        if (str != null && (string = c24.p0(str).toString()) != null) {
            if (c24.J(string)) {
                string = null;
            }
            if (string != null) {
                if (c24.w(string, "/animes/thumbnail/", true)) {
                    return k24.q(string, "/animes/thumbnail/", "/animes/image/", true);
                }
                if (k24.u(string, "http", true)) {
                    return string;
                }
                if (c24.x(string, '/')) {
                    return k24.u(string, "/", false) ? t00.p(getBaseUrl(), string) : sc0.f(getBaseUrl(), "/", string);
                }
                return "https://cdn.jkdesa.com/assets/images/animes/image/".concat(string);
            }
        }
        return null;
    }

    private final String normalizeSlug(String str) {
        return c24.q0(c24.j0(c24.f0(c24.p0(str).toString(), "jkanime.net/", c24.p0(str).toString()), '?'), '/');
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v8, types: [j21] */
    private final AnimeDetails parseDetails(bx0 bx0Var, String str) {
        String strH;
        ?? arrayList;
        Integer numK;
        String string;
        c11 c11VarB0;
        String str2;
        String strH2;
        String strH3;
        c11 c11VarB1;
        String strD0;
        String string2;
        c11 c11VarB2;
        String strD1;
        String strZ;
        f11 f11VarA0;
        Object obj;
        f11 f11VarA1;
        String strD2;
        String string3;
        c11 c11VarB3 = bx0Var.b0(".anime_info");
        c11 c11VarB4 = bx0Var.b0(".anime_data");
        c11 c11VarB5 = bx0Var.b0(".guardar_anime[data-anime], #guardar-anime[data-anime]");
        if (c11VarB5 != null && (strH = c11VarB5.h("data-anime")) != null) {
            String str3 = !c24.J(strH) ? strH : null;
            if (str3 != null) {
                int i = 0;
                if (c11VarB4 == null || (f11VarA0 = c11VarB4.a0("li")) == null) {
                    arrayList = 0;
                } else {
                    int size = f11VarA0.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i2);
                        i2++;
                        c11 c11VarB6 = ((c11) obj).b0("span");
                        if (c11VarB6 != null && (strD2 = c11VarB6.d0()) != null && (string3 = c24.p0(strD2).toString()) != null && k24.u(string3, "Generos", true)) {
                            break;
                        }
                    }
                    c11 c11Var = (c11) obj;
                    if (c11Var == null || (f11VarA1 = c11Var.a0("a[href]")) == null) {
                        arrayList = 0;
                    } else {
                        arrayList = new ArrayList(kc0.B(f11VarA1, 10));
                        int size2 = f11VarA1.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = f11VarA1.get(i3);
                            i3++;
                            c11 c11Var2 = (c11) obj2;
                            JKAnimeProvider jKAnimeProvider = INSTANCE;
                            String strH4 = c11Var2.h("href");
                            xv1.e(strH4, "attr(...)");
                            String strNormalizeSlug = jKAnimeProvider.normalizeSlug(strH4);
                            arrayList.add(new Genre(c24.f0(strNormalizeSlug, "genero/", strNormalizeSlug), t00.m(c11Var2, "text(...)"), null, 4, null));
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = j21.R;
                }
                ?? r14 = arrayList;
                String strMetadataValue = metadataValue(c11VarB4, "Duracion");
                if (strMetadataValue != null) {
                    b92 b92VarA = b56.a(t00.x("\\d+", "compile(...)", strMetadataValue, "matcher(...)"), 0, strMetadataValue);
                    numK = b92VarA != null ? j24.k(b92VarA.c()) : null;
                } else {
                    numK = null;
                }
                String strMetadataValue2 = metadataValue(c11VarB4, "Calidad");
                f11 f11VarA2 = bx0Var.a0(".rec_bar .card, .recommendations .card");
                ArrayList arrayListU = t00.u(f11VarA2, "select(...)");
                int size3 = f11VarA2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = f11VarA2.get(i4);
                    i4++;
                    Show recommendation = parseRecommendation((c11) obj3);
                    if (recommendation != null) {
                        arrayListU.add(recommendation);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size4 = arrayListU.size();
                while (i < size4) {
                    Object obj4 = arrayListU.get(i);
                    i++;
                    Show show = (Show) obj4;
                    if (show instanceof Movie) {
                        strZ = t00.z("movie:", ((Movie) show).getId());
                    } else {
                        if (!(show instanceof TvShow)) {
                            throw new ke0();
                        }
                        strZ = t00.z("tv:", ((TvShow) show).getId());
                    }
                    if (hashSet.add(strZ)) {
                        arrayList2.add(obj4);
                    }
                }
                if (c11VarB3 == null || (c11VarB2 = c11VarB3.b0("h3")) == null || (strD1 = c11VarB2.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                    String strI0 = bx0Var.i0();
                    xv1.e(strI0, "title(...)");
                    string = c24.p0(c24.i0(strI0, " - anime", strI0)).toString();
                } else {
                    if (c24.J(string)) {
                        string = null;
                    }
                    if (string == null) {
                        String strI1 = bx0Var.i0();
                        xv1.e(strI1, "title(...)");
                        string = c24.p0(c24.i0(strI1, " - anime", strI1)).toString();
                    }
                }
                String str4 = string;
                String str5 = (c11VarB3 == null || (c11VarB1 = c11VarB3.b0("p.scroll")) == null || (strD0 = c11VarB1.d0()) == null || (string2 = c24.p0(strD0).toString()) == null || c24.J(string2)) ? null : string2;
                c11 c11VarB7 = bx0Var.b0(".anime_pic img, .movpic img");
                if (c11VarB7 == null || (strH3 = c11VarB7.h("src")) == null) {
                    c11VarB0 = bx0Var.b0("meta[property='og:image'], meta[name='twitter:image']");
                    if (c11VarB0 != null || (strH2 = c11VarB0.h("content")) == null || c24.J(strH2)) {
                        str2 = null;
                    } else {
                        str2 = strH2;
                    }
                } else {
                    if (c24.J(strH3)) {
                        strH3 = null;
                    }
                    if (strH3 != null) {
                        str2 = strH3;
                    } else {
                        c11VarB0 = bx0Var.b0("meta[property='og:image'], meta[name='twitter:image']");
                        if (c11VarB0 != null) {
                            str2 = null;
                        } else {
                            str2 = null;
                        }
                    }
                }
                return new AnimeDetails(str3, str4, str5, str2, numK, strMetadataValue2, r14, arrayList2);
            }
        }
        throw new IllegalStateException(t00.z("JKAnime numeric id was not found for ", str));
    }

    private final List<AppAdapter.Item> parseDirectory(bx0 bx0Var) {
        String strExtractJsonObject;
        Object objA;
        f11 f11VarA0 = bx0Var.a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        do {
            if (i >= size) {
                strExtractJsonObject = null;
                break;
            }
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            JKAnimeProvider jKAnimeProvider = INSTANCE;
            String strR = c11Var.R();
            if (c24.J(strR)) {
                strR = c11Var.V();
            }
            xv1.e(strR, "ifBlank(...)");
            strExtractJsonObject = jKAnimeProvider.extractJsonObject(strR, "var animes");
        } while (strExtractJsonObject == null);
        if (strExtractJsonObject != null) {
            try {
                objA = new tw1(strExtractJsonObject).s("data");
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            rw1 rw1Var = (rw1) objA;
            if (rw1Var != null) {
                a42 a42VarD = v66.d();
                int size2 = rw1Var.R.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    tw1 tw1VarJ = rw1Var.j(i2);
                    if (tw1VarJ != null) {
                        String strW = tw1VarJ.w("slug", "");
                        xv1.e(strW, "optString(...)");
                        String string = c24.p0(strW).toString();
                        String strW2 = tw1VarJ.w("title", "");
                        xv1.e(strW2, "optString(...)");
                        String string2 = c24.p0(strW2).toString();
                        if (!c24.J(string) && !c24.J(string2)) {
                            String strW3 = tw1VarJ.w("image", "");
                            xv1.c(strW3);
                            String str = !c24.J(strW3) ? strW3 : null;
                            String strW4 = tw1VarJ.w("synopsis", "");
                            xv1.c(strW4);
                            String str2 = (c24.J(strW4) || strW4.equalsIgnoreCase("falta sinopsis")) ? null : strW4;
                            if (k24.n(tw1VarJ.w("type", ""), "Movie") || k24.n(tw1VarJ.w("tipo", ""), "Pelicula")) {
                                a42VarD.add(new Movie(string, string2, str2, null, null, null, null, null, str, null, null, null, null, null, null, null, false, 130808, null));
                            } else {
                                a42VarD.add(new TvShow(string, string2, str2, null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261880, null));
                            }
                        }
                    }
                }
                return v66.a(a42VarD);
            }
        }
        return j21.R;
    }

    private final List<Episode> parseEpisodes(tw1 tw1Var, String str) {
        int iR;
        rw1 rw1VarS = tw1Var.s("data");
        if (rw1VarS == null) {
            return j21.R;
        }
        a42 a42VarD = v66.d();
        int size = rw1VarS.R.size();
        for (int i = 0; i < size; i++) {
            tw1 tw1VarJ = rw1VarS.j(i);
            if (tw1VarJ != null && (iR = tw1VarJ.r(0, "number")) > 0) {
                String strW = tw1VarJ.w("image", "");
                xv1.c(strW);
                if (c24.J(strW)) {
                    strW = null;
                }
                String str2 = INSTANCE.getBaseUrl() + "/" + str + "/" + iR + "/";
                String strW2 = tw1VarJ.w("title", "");
                xv1.c(strW2);
                if (c24.J(strW2)) {
                    strW2 = null;
                }
                if (strW2 == null) {
                    strW2 = cd2.l(iR, "Episodio ");
                }
                String strW3 = tw1VarJ.w("timestamp", "");
                xv1.e(strW3, "optString(...)");
                String strJ0 = c24.j0(strW3, ' ');
                if (c24.J(strJ0)) {
                    strJ0 = null;
                }
                a42VarD.add(new Episode(str2, iR, strW2, strJ0, strW != null ? "https://cdn.jkdesa.com/assets/images/animes/video/image/".concat(strW) : null, null, null, null, 224, null));
            }
        }
        return v66.a(a42VarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final List<Show> parseFeatured(bx0 bx0Var) {
        Object objD0;
        Object obj;
        String strD0;
        String string;
        String strD1;
        mi3 mi3Var;
        String strH;
        f11 f11VarA0 = bx0Var.a0("section.hero .hero__slider .hero__items");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj2 = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj2;
            f11 f11VarA1 = c11Var.a0("a.slider-show[href]");
            xv1.e(f11VarA1, "select(...)");
            int size2 = f11VarA1.size();
            int i2 = 0;
            do {
                objD0 = null;
                if (i2 >= size2) {
                    obj = null;
                    break;
                }
                obj = f11VarA1.get(i2);
                i2++;
                mi3Var = EPISODE_URL_REGEX;
                strH = ((c11) obj).h("href");
                xv1.e(strH, "attr(...)");
            } while (mi3Var.a(strH));
            c11 c11VarB0 = (c11) obj;
            if (c11VarB0 == null) {
                c11VarB0 = c11Var.b0("a.slider-show[href]");
            }
            if (c11VarB0 != null) {
                JKAnimeProvider jKAnimeProvider = INSTANCE;
                String strH2 = c11VarB0.h("href");
                xv1.e(strH2, "attr(...)");
                String strNormalizeSlug = jKAnimeProvider.normalizeSlug(strH2);
                String strReplaceAll = t00.y("/\\d+$", "compile(...)", strNormalizeSlug, "input", strNormalizeSlug).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
                c11 c11VarB1 = c11Var.b0(".hero__text h2");
                String string2 = (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString();
                String str = string2 == null ? "" : string2;
                if (!c24.J(strReplaceAll) && !c24.J(str)) {
                    c11 c11VarB2 = c11Var.b0(".hero__text p");
                    String str2 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null || (string = c24.p0(strD0).toString()) == null || c24.J(string)) ? null : string;
                    String strH3 = c11Var.h("data-setbg");
                    xv1.c(strH3);
                    String str3 = !c24.J(strH3) ? strH3 : null;
                    c11 c11VarB3 = c11Var.b0(".hero__text .ainfo span");
                    objD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                    objD0 = c24.w(objD0 != null ? objD0 : "", "Pelicula", true) ? new Movie(strReplaceAll, str, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, false, 130552, null) : new TvShow(strReplaceAll, str, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, false, 261624, null);
                }
            }
            if (objD0 != null) {
                arrayListU.add(objD0);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size3 = arrayListU.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(showKey((Show) obj3))) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    public final List<TvShow> parseLatestEpisodes(bx0 bx0Var) {
        String str;
        String strH;
        String strH2;
        String strD0;
        f11 f11VarA0 = bx0Var.a0(".dir1 .card");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a[href]");
            TvShow tvShow = null;
            if (c11VarB0 != null) {
                String strE = c11VarB0.e("href");
                if (c24.J(strE)) {
                    strE = c11VarB0.h("href");
                }
                JKAnimeProvider jKAnimeProvider = INSTANCE;
                xv1.c(strE);
                String strNormalizeSlug = jKAnimeProvider.normalizeSlug(strE);
                String strReplaceAll = t00.y("/\\d+$", "compile(...)", strNormalizeSlug, "input", strNormalizeSlug).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
                c11 c11VarB1 = c11Var.b0(".card-title");
                String string = (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) ? null : c24.p0(strD0).toString();
                String str2 = string == null ? "" : string;
                if (!c24.J(strReplaceAll) && !c24.J(str2)) {
                    c11 c11VarB2 = c11Var.b0("img");
                    if (c11VarB2 != null && (strH2 = c11VarB2.h("data-animepic")) != null) {
                        if (c24.J(strH2)) {
                            strH2 = null;
                        }
                        if (strH2 != null) {
                            str = strH2;
                        } else if (c11VarB2 != null) {
                            str = null;
                        } else {
                            str = null;
                        }
                    } else if (c11VarB2 != null || (strH = c11VarB2.h("src")) == null || c24.J(strH)) {
                        str = null;
                    } else {
                        str = strH;
                    }
                    tvShow = new TvShow(strReplaceAll, str2, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261884, null);
                }
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return ic0.p0(arrayList, 24);
    }

    private final Show parseRecommendation(c11 c11Var) {
        String strH;
        String strD0;
        c11 c11VarB0 = c11Var.b0("a[href]");
        if (c11VarB0 == null) {
            return null;
        }
        String strH2 = c11VarB0.h("href");
        xv1.e(strH2, "attr(...)");
        String strNormalizeSlug = normalizeSlug(strH2);
        c11 c11VarB1 = c11Var.b0(".card-title, h5");
        String string = (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) ? null : c24.p0(strD0).toString();
        String str = string == null ? "" : string;
        if (c24.J(strNormalizeSlug) || c24.J(str)) {
            return null;
        }
        c11 c11VarB2 = c11Var.b0("img");
        String str2 = (c11VarB2 == null || (strH = c11VarB2.h("src")) == null || c24.J(strH)) ? null : strH;
        c11 c11VarB3 = c11Var.b0(".badge");
        String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
        return c24.w(strD1 != null ? strD1 : "", "Pelicula", true) ? new Movie(strNormalizeSlug, str, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strNormalizeSlug, str, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TvShow> parseTopAnime(bx0 bx0Var) {
        String strH;
        String strD0;
        String string;
        String strD1;
        f11 f11VarA0 = bx0Var.a0(".toplist .card");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a[href]");
            TvShow tvShow = null;
            if (c11VarB0 != null) {
                JKAnimeProvider jKAnimeProvider = INSTANCE;
                String strH2 = c11VarB0.h("href");
                xv1.e(strH2, "attr(...)");
                String strNormalizeSlug = jKAnimeProvider.normalizeSlug(strH2);
                c11 c11VarB1 = c11Var.b0(".card-title");
                String string2 = (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString();
                if (string2 == null) {
                    string2 = "";
                }
                String str = string2;
                if (!c24.J(strNormalizeSlug) && !c24.J(str)) {
                    c11 c11VarB2 = c11Var.b0(".card-synopsis");
                    String str2 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null || (string = c24.p0(strD0).toString()) == null || c24.J(string)) ? null : string;
                    c11 c11VarB3 = c11Var.b0("img");
                    tvShow = new TvShow(strNormalizeSlug, str, str2, null, null, null, null, null, (c11VarB3 == null || (strH = c11VarB3.h("src")) == null || c24.J(strH)) ? null : strH, null, null, null, null, null, null, null, null, false, 261880, null);
                }
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0049 A[PHI: r10 r11 r12
  0x0049: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v19 java.lang.String) binds: [B:32:0x00ad, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0049: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v14 java.lang.String) binds: [B:32:0x00ad, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0049: PHI (r12v9 java.lang.Object) = (r12v8 java.lang.Object), (r12v1 java.lang.Object) binds: [B:32:0x00ad, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        if (r12 == r1) goto L36;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00dc, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object postJson(java.lang.String r10, java.lang.String r11, defpackage.qj0<? super java.lang.String> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.JKAnimeProvider.postJson(java.lang.String, java.lang.String, qj0):java.lang.Object");
    }

    public static /* synthetic */ Object postJson$default(JKAnimeProvider jKAnimeProvider, String str, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return jKAnimeProvider.postJson(str, str2, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshCsrfToken(qj0<? super String> qj0Var) throws Throwable {
        C02781 c02781;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        if (qj0Var instanceof C02781) {
            c02781 = (C02781) qj0Var;
            int i = c02781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02781.label = i - Integer.MIN_VALUE;
            } else {
                c02781 = new C02781(qj0Var);
            }
        } else {
            c02781 = new C02781(qj0Var);
        }
        Object obj = c02781.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02781.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var3 = sessionMutex;
                c02781.L$0 = go2Var3;
                c02781.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                Object objD = jo2Var.d(c02781);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c02781.L$0;
                try {
                    o56.d(obj);
                    go2Var2 = go2Var2;
                    String str = (String) obj;
                    ((jo2) go2Var2).e(null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var4 = (go2) c02781.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            JKAnimeProvider jKAnimeProvider = INSTANCE;
            c02781.L$0 = go2Var;
            c02781.label = 2;
            Object objRefreshCsrfTokenUnlocked = jKAnimeProvider.refreshCsrfTokenUnlocked(c02781);
            if (objRefreshCsrfTokenUnlocked != tk0Var) {
                go2Var2 = go2Var;
                obj = objRefreshCsrfTokenUnlocked;
                String str2 = (String) obj;
                ((jo2) go2Var2).e(null);
                return str2;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshCsrfTokenUnlocked(qj0<? super String> qj0Var) {
        C02791 c02791;
        JKAnimeProvider jKAnimeProvider;
        if (qj0Var instanceof C02791) {
            c02791 = (C02791) qj0Var;
            int i = c02791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02791.label = i - Integer.MIN_VALUE;
            } else {
                c02791 = new C02791(qj0Var);
            }
        } else {
            c02791 = new C02791(qj0Var);
        }
        Object page = c02791.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02791.label;
        if (i2 == 0) {
            o56.d(page);
            JKAnimeService jKAnimeService = service;
            String baseUrl2 = getBaseUrl();
            c02791.L$0 = this;
            c02791.label = 1;
            page = jKAnimeService.getPage(baseUrl2, c02791);
            if (page == tk0Var) {
                return tk0Var;
            }
            jKAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jKAnimeProvider = (JKAnimeProvider) c02791.L$0;
            o56.d(page);
        }
        jKAnimeProvider.updateCsrfToken((bx0) page);
        String str = csrfToken;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("JKAnime CSRF token was not found");
    }

    private final String showKey(Show show) {
        if (show instanceof Movie) {
            return t00.z("movie:", ((Movie) show).getId());
        }
        if (show instanceof TvShow) {
            return t00.z("tv:", ((TvShow) show).getId());
        }
        throw new ke0();
    }

    private final void updateCsrfToken(bx0 bx0Var) {
        String strH;
        String string;
        c11 c11VarB0 = bx0Var.b0("meta[name=csrf-token]");
        if (c11VarB0 == null || (strH = c11VarB0.h("content")) == null || (string = c24.p0(strH).toString()) == null) {
            return;
        }
        if (c24.J(string)) {
            string = null;
        }
        if (string != null) {
            csrfToken = string;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C02691 c02691;
        JKAnimeProvider jKAnimeProvider;
        String str2;
        if (qj0Var instanceof C02691) {
            c02691 = (C02691) qj0Var;
            int i = c02691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02691.label = i - Integer.MIN_VALUE;
            } else {
                c02691 = new C02691(qj0Var);
            }
        } else {
            c02691 = new C02691(qj0Var);
        }
        Object episodePage = c02691.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02691.label;
        if (i2 == 0) {
            o56.d(episodePage);
            List listZ = c24.Z(str, new char[]{'|'}, 6);
            if (listZ.size() != 3) {
                throw new IllegalArgumentException("Invalid JKAnime season id: ".concat(str).toString());
            }
            String str3 = (String) listZ.get(0);
            String str4 = (String) listZ.get(1);
            Integer numK = j24.k((String) listZ.get(2));
            int iIntValue = numK != null ? numK.intValue() : 1;
            c02691.L$0 = str4;
            c02691.L$1 = this;
            c02691.label = 1;
            episodePage = getEpisodePage(str3, iIntValue, c02691);
            if (episodePage == tk0Var) {
                return tk0Var;
            }
            jKAnimeProvider = this;
            str2 = str4;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jKAnimeProvider = (JKAnimeProvider) c02691.L$1;
            str2 = (String) c02691.L$0;
            o56.d(episodePage);
        }
        return jKAnimeProvider.parseEpisodes((tw1) episodePage, str2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02701 c02701;
        JKAnimeProvider jKAnimeProvider;
        bx0 bx0Var;
        Object next;
        Object next2;
        String strR;
        if (qj0Var instanceof C02701) {
            c02701 = (C02701) qj0Var;
            int i2 = c02701.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02701.label = i2 - Integer.MIN_VALUE;
            } else {
                c02701 = new C02701(qj0Var);
            }
        } else {
            c02701 = new C02701(qj0Var);
        }
        C02701 c02702 = c02701;
        Object directoryPage$default = c02702.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02702.label;
        if (i3 == 0) {
            o56.d(directoryPage$default);
            mi3 mi3Var = DIRECTORY_FILTER_REGEX;
            mi3Var.getClass();
            xv1.f(str, "input");
            Matcher matcher = mi3Var.R.matcher(str);
            xv1.e(matcher, "matcher(...)");
            b92 b92Var = !matcher.matches() ? null : new b92(matcher, str);
            String str2 = b92Var != null ? (String) ic0.W(1, b92Var.a()) : null;
            String str3 = b92Var != null ? (String) ic0.W(2, b92Var.a()) : null;
            if (xv1.a(str2, "type")) {
                c02702.L$0 = this;
                c02702.L$1 = str;
                c02702.label = 1;
                directoryPage$default = getDirectoryPage$default(this, i, str3, null, null, c02702, 12, null);
                if (directoryPage$default != tk0Var) {
                    jKAnimeProvider = this;
                    bx0Var = (bx0) directoryPage$default;
                }
            } else if (xv1.a(str2, "category")) {
                c02702.L$0 = this;
                c02702.L$1 = str;
                c02702.label = 2;
                directoryPage$default = getDirectoryPage$default(this, i, null, null, str3, c02702, 6, null);
                if (directoryPage$default != tk0Var) {
                    jKAnimeProvider = this;
                    bx0Var = (bx0) directoryPage$default;
                }
            } else {
                c02702.L$0 = this;
                c02702.L$1 = str;
                c02702.label = 3;
                directoryPage$default = getDirectoryPage$default(this, i, null, str, null, c02702, 10, null);
                if (directoryPage$default != tk0Var) {
                    jKAnimeProvider = this;
                    str = str;
                    bx0Var = (bx0) directoryPage$default;
                }
            }
            return tk0Var;
        }
        if (i3 == 1) {
            str = (String) c02702.L$1;
            jKAnimeProvider = (JKAnimeProvider) c02702.L$0;
            o56.d(directoryPage$default);
            bx0Var = (bx0) directoryPage$default;
        } else if (i3 == 2) {
            str = (String) c02702.L$1;
            jKAnimeProvider = (JKAnimeProvider) c02702.L$0;
            o56.d(directoryPage$default);
            bx0Var = (bx0) directoryPage$default;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c02702.L$1;
            jKAnimeProvider = (JKAnimeProvider) c02702.L$0;
            o56.d(directoryPage$default);
            bx0Var = (bx0) directoryPage$default;
        }
        Iterator<T> it = DIRECTORY_CATEGORIES.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!xv1.a(((Genre) next).getId(), str));
        Genre genre = (Genre) next;
        if (genre == null || (strR = genre.getName()) == null) {
            Iterator<T> it2 = GENRES.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!xv1.a(((Genre) next2).getId(), str));
            Genre genre2 = (Genre) next2;
            if (genre2 != null) {
                strR = genre2.getName();
            } else {
                strR = k24.r(str, '-', ' ');
                if (strR.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(strR.charAt(0));
                    xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                    strR = sc0.e(strR, 1, "substring(...)", sb);
                }
            }
        }
        List<AppAdapter.Item> directory = jKAnimeProvider.parseDirectory(bx0Var);
        ArrayList arrayList = new ArrayList();
        for (AppAdapter.Item item : directory) {
            Show show = item instanceof Show ? (Show) item : null;
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new Genre(str, strR, arrayList);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        return e86.b(new AnonymousClass2(null), qj0Var);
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
        C02711 c02711;
        String str2;
        JKAnimeProvider jKAnimeProvider;
        if (qj0Var instanceof C02711) {
            c02711 = (C02711) qj0Var;
            int i = c02711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02711.label = i - Integer.MIN_VALUE;
            } else {
                c02711 = new C02711(qj0Var);
            }
        } else {
            c02711 = new C02711(qj0Var);
        }
        Object obj = c02711.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02711.label;
        if (i2 == 0) {
            o56.d(obj);
            String strNormalizeSlug = normalizeSlug(str);
            String strAnimeUrl = animeUrl(strNormalizeSlug);
            c02711.L$0 = this;
            c02711.L$1 = strNormalizeSlug;
            c02711.label = 1;
            Object page = getPage(strAnimeUrl, c02711);
            if (page == tk0Var) {
                return tk0Var;
            }
            str2 = strNormalizeSlug;
            obj = page;
            jKAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c02711.L$1;
            jKAnimeProvider = (JKAnimeProvider) c02711.L$0;
            o56.d(obj);
            str2 = str3;
        }
        AnimeDetails details = jKAnimeProvider.parseDetails((bx0) obj, str2);
        return new Movie(str2, details.getTitle(), details.getOverview(), null, details.getRuntime(), null, details.getQuality(), null, details.getPoster(), details.getPoster(), null, null, details.getGenres(), null, null, details.getRecommendations(), false, 93352, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C02721 c02721;
        JKAnimeProvider jKAnimeProvider;
        if (qj0Var instanceof C02721) {
            c02721 = (C02721) qj0Var;
            int i2 = c02721.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02721.label = i2 - Integer.MIN_VALUE;
            } else {
                c02721 = new C02721(qj0Var);
            }
        } else {
            c02721 = new C02721(qj0Var);
        }
        C02721 c02722 = c02721;
        Object directoryPage$default = c02722.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02722.label;
        if (i3 == 0) {
            o56.d(directoryPage$default);
            c02722.L$0 = this;
            c02722.label = 1;
            directoryPage$default = getDirectoryPage$default(this, i, "peliculas", null, null, c02722, 12, null);
            if (directoryPage$default == tk0Var) {
                return tk0Var;
            }
            jKAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jKAnimeProvider = (JKAnimeProvider) c02722.L$0;
            o56.d(directoryPage$default);
        }
        List<AppAdapter.Item> directory = jKAnimeProvider.parseDirectory((bx0) directoryPage$default);
        ArrayList arrayList = new ArrayList();
        for (Object obj : directory) {
            if (obj instanceof Movie) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        throw new UnsupportedOperationException("JKAnime does not expose people pages");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        if (r2 == r4) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [rw1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r19, com.streamflixreborn.streamflix.models.Video.Type r20, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r21) {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.JKAnimeProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02751 c02751;
        String str2;
        JKAnimeProvider jKAnimeProvider;
        AnimeDetails animeDetails;
        String str3;
        int iR;
        rw1 rw1VarS;
        int size;
        int iR2;
        ArrayList arrayList;
        Iterator it;
        int i;
        int iMin;
        String strK;
        if (qj0Var instanceof C02751) {
            c02751 = (C02751) qj0Var;
            int i2 = c02751.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02751.label = i2 - Integer.MIN_VALUE;
            } else {
                c02751 = new C02751(qj0Var);
            }
        } else {
            c02751 = new C02751(qj0Var);
        }
        Object obj = c02751.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02751.label;
        if (i3 == 0) {
            o56.d(obj);
            String strNormalizeSlug = normalizeSlug(str);
            String strAnimeUrl = animeUrl(strNormalizeSlug);
            c02751.L$0 = this;
            c02751.L$1 = strNormalizeSlug;
            c02751.label = 1;
            Object page = getPage(strAnimeUrl, c02751);
            if (page != tk0Var) {
                str2 = strNormalizeSlug;
                obj = page;
                jKAnimeProvider = this;
            }
            return tk0Var;
        }
        if (i3 == 1) {
            str2 = (String) c02751.L$1;
            jKAnimeProvider = (JKAnimeProvider) c02751.L$0;
            o56.d(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animeDetails = (AnimeDetails) c02751.L$1;
            String str4 = (String) c02751.L$0;
            o56.d(obj);
            str3 = str4;
        }
        tw1 tw1Var = (tw1) obj;
        iR = tw1Var.r(1, "last_page");
        if (iR < 1) {
            iR = 1;
        }
        rw1VarS = tw1Var.s("data");
        if (rw1VarS != null) {
            size = rw1VarS.R.size();
        } else {
            size = 0;
        }
        iR2 = tw1Var.r(size, "total");
        mv1 mv1Var = new mv1(1, iR, 1);
        arrayList = new ArrayList(kc0.B(mv1Var, 10));
        it = mv1Var.iterator();
        while (it.hasNext()) {
            int iNextInt = ((lv1) it).nextInt();
            i = ((iNextInt - 1) * 16) + 1;
            iMin = Math.min(iNextInt * 16, iR2);
            if (iMin < i) {
                iMin = i;
            }
            String str5 = animeDetails.getNumericId() + "|" + str3 + "|" + iNextInt;
            if (iR == 1) {
                strK = "Episodios";
            } else {
                strK = t00.k(i, iMin, "Episodios ", " - ");
            }
            arrayList.add(new Season(str5, iNextInt, strK, animeDetails.getPoster(), null, null, 48, null));
        }
        return new TvShow(str3, animeDetails.getTitle(), animeDetails.getOverview(), null, animeDetails.getRuntime(), null, animeDetails.getQuality(), null, animeDetails.getPoster(), animeDetails.getPoster(), null, null, arrayList, animeDetails.getGenres(), null, null, animeDetails.getRecommendations(), false, 183464, null);
        AnimeDetails details = jKAnimeProvider.parseDetails((bx0) obj, str2);
        String numericId = details.getNumericId();
        c02751.L$0 = str2;
        c02751.L$1 = details;
        c02751.label = 2;
        Object episodePage = jKAnimeProvider.getEpisodePage(numericId, 1, c02751);
        if (episodePage != tk0Var) {
            animeDetails = details;
            obj = episodePage;
            str3 = str2;
            tw1 tw1Var2 = (tw1) obj;
            iR = tw1Var2.r(1, "last_page");
            if (iR < 1) {
                iR = 1;
            }
            rw1VarS = tw1Var2.s("data");
            if (rw1VarS != null) {
                size = rw1VarS.R.size();
            } else {
                size = 0;
            }
            iR2 = tw1Var2.r(size, "total");
            mv1 mv1Var2 = new mv1(1, iR, 1);
            arrayList = new ArrayList(kc0.B(mv1Var2, 10));
            it = mv1Var2.iterator();
            while (it.hasNext()) {
                int iNextInt2 = ((lv1) it).nextInt();
                i = ((iNextInt2 - 1) * 16) + 1;
                iMin = Math.min(iNextInt2 * 16, iR2);
                if (iMin < i) {
                    iMin = i;
                }
                String str6 = animeDetails.getNumericId() + "|" + str3 + "|" + iNextInt2;
                if (iR == 1) {
                    strK = "Episodios";
                } else {
                    strK = t00.k(i, iMin, "Episodios ", " - ");
                }
                arrayList.add(new Season(str6, iNextInt2, strK, animeDetails.getPoster(), null, null, 48, null));
            }
            return new TvShow(str3, animeDetails.getTitle(), animeDetails.getOverview(), null, animeDetails.getRuntime(), null, animeDetails.getQuality(), null, animeDetails.getPoster(), animeDetails.getPoster(), null, null, arrayList, animeDetails.getGenres(), null, null, animeDetails.getRecommendations(), false, 183464, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C02761 c02761;
        JKAnimeProvider jKAnimeProvider;
        if (qj0Var instanceof C02761) {
            c02761 = (C02761) qj0Var;
            int i2 = c02761.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02761.label = i2 - Integer.MIN_VALUE;
            } else {
                c02761 = new C02761(qj0Var);
            }
        } else {
            c02761 = new C02761(qj0Var);
        }
        C02761 c02762 = c02761;
        Object directoryPage$default = c02762.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02762.label;
        if (i3 == 0) {
            o56.d(directoryPage$default);
            c02762.L$0 = this;
            c02762.label = 1;
            directoryPage$default = getDirectoryPage$default(this, i, "animes", null, null, c02762, 12, null);
            if (directoryPage$default == tk0Var) {
                return tk0Var;
            }
            jKAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jKAnimeProvider = (JKAnimeProvider) c02762.L$0;
            o56.d(directoryPage$default);
        }
        List<AppAdapter.Item> directory = jKAnimeProvider.parseDirectory((bx0) directoryPage$default);
        ArrayList arrayList = new ArrayList();
        for (Object obj : directory) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f A[PHI: r9
  0x014f: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String) binds: [B:78:0x013e, B:80:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Throwable {
        C02801 c02801;
        String str2;
        if (qj0Var instanceof C02801) {
            c02801 = (C02801) qj0Var;
            int i2 = c02801.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02801.label = i2 - Integer.MIN_VALUE;
            } else {
                c02801 = new C02801(qj0Var);
            }
        } else {
            c02801 = new C02801(qj0Var);
        }
        Object objPostJson = c02801.result;
        Object obj = tk0.R;
        int i3 = c02801.label;
        if (i3 == 0) {
            o56.d(objPostJson);
            if (c24.J(str)) {
                return ic0.i0(GENRES, DIRECTORY_CATEGORIES);
            }
            if (i > 1) {
                return j21.R;
            }
            String strP = t00.p(getBaseUrl(), "/ajax_search");
            c02801.label = 1;
            objPostJson = postJson(strP, str, c02801);
            if (objPostJson == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objPostJson);
        }
        ww1 ww1Var = new ww1((String) objPostJson, new im0(16));
        ArrayList arrayList = new ArrayList();
        if (ww1Var.c() != '[') {
            throw ww1Var.f("A JSONArray text must start with '['");
        }
        char c = ww1Var.c();
        if (c == 0) {
            throw ww1Var.f("Expected a ',' or ']'");
        }
        if (c != ']') {
            ww1Var.a();
            while (true) {
                if (ww1Var.c() == ',') {
                    ww1Var.a();
                    arrayList.add(tw1.c);
                } else {
                    ww1Var.a();
                    arrayList.add(ww1Var.e());
                }
                char c2 = ww1Var.c();
                if (c2 == 0) {
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                if (c2 != ',') {
                    if (c2 == ']') {
                        break;
                    }
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                char c3 = ww1Var.c();
                if (c3 == 0) {
                    throw ww1Var.f("Expected a ',' or ']'");
                }
                if (c3 == ']' || c3 == ',') {
                    break;
                }
                ww1Var.a();
            }
        }
        a42 a42VarD = v66.d();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = (i4 < 0 || i4 >= arrayList.size()) ? null : arrayList.get(i4);
            tw1 tw1Var = obj2 instanceof tw1 ? (tw1) obj2 : null;
            if (tw1Var != null) {
                String strW = tw1Var.w("slug", "");
                xv1.e(strW, "optString(...)");
                String string = c24.p0(strW).toString();
                String strW2 = tw1Var.w("title", "");
                xv1.e(strW2, "optString(...)");
                String string2 = c24.p0(strW2).toString();
                if (!c24.J(string) && !c24.J(string2)) {
                    JKAnimeProvider jKAnimeProvider = INSTANCE;
                    String strW3 = tw1Var.w("image", "");
                    xv1.c(strW3);
                    if (c24.J(strW3)) {
                        strW3 = null;
                    }
                    if (strW3 == null) {
                        strW3 = tw1Var.w("thumbnail", "");
                        xv1.c(strW3);
                        str2 = c24.J(strW3) ? null : strW3;
                    }
                    String strNormalizePosterUrl = jKAnimeProvider.normalizePosterUrl(str2);
                    if (k24.n(tw1Var.w("type", ""), "Pelicula")) {
                        a42VarD.add(new Movie(string, string2, null, null, null, null, null, null, strNormalizePosterUrl, null, null, null, null, null, null, null, false, 130812, null));
                    } else {
                        a42VarD.add(new TvShow(string, string2, null, null, null, null, null, null, strNormalizePosterUrl, null, null, null, null, null, null, null, null, false, 261884, null));
                    }
                }
            }
            i4++;
        }
        return v66.a(a42VarD);
    }
}
