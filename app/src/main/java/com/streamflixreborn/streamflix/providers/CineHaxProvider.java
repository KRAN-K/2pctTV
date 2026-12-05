package com.streamflixreborn.streamflix.providers;

import android.net.Uri;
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
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cu3;
import defpackage.d76;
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
import defpackage.kg3;
import defpackage.lv1;
import defpackage.mi3;
import defpackage.mv1;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.oc0;
import defpackage.p93;
import defpackage.pv1;
import defpackage.q46;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.rw1;
import defpackage.s66;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wk0;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import defpackage.zg;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineHaxProvider implements Provider {
    private static final String AJAX_URL;
    private static final mi3 DETAIL_PATH_ID_REGEX;
    private static final List<qw2> GENRES;
    private static final Map<String, String> HOME_CATEGORY_LABELS;
    public static final CineHaxProvider INSTANCE;
    private static final Map<String, String> LANGUAGE_LABELS;
    private static final List<String> LANGUAGE_ORDER;
    private static final List<String> PRIORITY_SERVERS;
    private static final String REMUX_HOST = "remux.unlimplay.com";
    private static final String TAG = "CineHaxProvider";
    private static final String TMDB_IMAGE_BASE = "https://image.tmdb.org/t/p/w500";
    private static final String UNLIMPLAY_HOST = "unlimplay.com";
    private static final String baseUrl;
    private static final ut2 httpClient;
    private static final String language;
    private static final String logo;
    private static final String name;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class WatchPageMeta {
        private final String backdrop;
        private final List<Genre> genres;
        private final String overview;
        private final String poster;
        private final Double rating;
        private final String released;
        private final String title;
        private final String trailer;

        public WatchPageMeta(String str, String str2, String str3, String str4, Double d, String str5, List<Genre> list, String str6) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            this.title = str;
            this.overview = str2;
            this.poster = str3;
            this.backdrop = str4;
            this.rating = d;
            this.released = str5;
            this.genres = list;
            this.trailer = str6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WatchPageMeta copy$default(WatchPageMeta watchPageMeta, String str, String str2, String str3, String str4, Double d, String str5, List list, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = watchPageMeta.title;
            }
            if ((i & 2) != 0) {
                str2 = watchPageMeta.overview;
            }
            if ((i & 4) != 0) {
                str3 = watchPageMeta.poster;
            }
            if ((i & 8) != 0) {
                str4 = watchPageMeta.backdrop;
            }
            if ((i & 16) != 0) {
                d = watchPageMeta.rating;
            }
            if ((i & 32) != 0) {
                str5 = watchPageMeta.released;
            }
            if ((i & 64) != 0) {
                list = watchPageMeta.genres;
            }
            if ((i & 128) != 0) {
                str6 = watchPageMeta.trailer;
            }
            List list2 = list;
            String str7 = str6;
            Double d2 = d;
            String str8 = str5;
            return watchPageMeta.copy(str, str2, str3, str4, d2, str8, list2, str7);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.overview;
        }

        public final String component3() {
            return this.poster;
        }

        public final String component4() {
            return this.backdrop;
        }

        public final Double component5() {
            return this.rating;
        }

        public final String component6() {
            return this.released;
        }

        public final List<Genre> component7() {
            return this.genres;
        }

        public final String component8() {
            return this.trailer;
        }

        public final WatchPageMeta copy(String str, String str2, String str3, String str4, Double d, String str5, List<Genre> list, String str6) {
            xv1.f(str, "title");
            xv1.f(list, "genres");
            return new WatchPageMeta(str, str2, str3, str4, d, str5, list, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WatchPageMeta)) {
                return false;
            }
            WatchPageMeta watchPageMeta = (WatchPageMeta) obj;
            return xv1.a(this.title, watchPageMeta.title) && xv1.a(this.overview, watchPageMeta.overview) && xv1.a(this.poster, watchPageMeta.poster) && xv1.a(this.backdrop, watchPageMeta.backdrop) && xv1.a(this.rating, watchPageMeta.rating) && xv1.a(this.released, watchPageMeta.released) && xv1.a(this.genres, watchPageMeta.genres) && xv1.a(this.trailer, watchPageMeta.trailer);
        }

        public final String getBackdrop() {
            return this.backdrop;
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

        public final String getReleased() {
            return this.released;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.overview;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.poster;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.backdrop;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.rating;
            int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
            String str4 = this.released;
            int i = cd2.i(this.genres, (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
            String str5 = this.trailer;
            return i + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.overview;
            String str3 = this.poster;
            String str4 = this.backdrop;
            Double d = this.rating;
            String str5 = this.released;
            List<Genre> list = this.genres;
            String str6 = this.trailer;
            StringBuilder sbT = t00.t("WatchPageMeta(title=", str, ", overview=", str2, ", poster=");
            sc0.u(sbT, str3, ", backdrop=", str4, ", rating=");
            sbT.append(d);
            sbT.append(", released=");
            sbT.append(str5);
            sbT.append(", genres=");
            sbT.append(list);
            sbT.append(", trailer=");
            sbT.append(str6);
            sbT.append(")");
            return sbT.toString();
        }
    }

    static {
        CineHaxProvider cineHaxProvider = new CineHaxProvider();
        INSTANCE = cineHaxProvider;
        name = "CineHax";
        baseUrl = "https://cinehax.com";
        logo = "https://cinehax.com/wp-content/uploads/2026/06/cropped-favicon-192x192.jpg";
        language = TranslateLanguage.SPANISH;
        AJAX_URL = t00.p(cineHaxProvider.getBaseUrl(), "/ajax");
        LANGUAGE_ORDER = jc0.v("latino", "subtitulado", "castellano", "español");
        LANGUAGE_LABELS = q82.e(new qw2("latino", "Latino"), new qw2("subtitulado", "Subtitulado"), new qw2("castellano", "Castellano"), new qw2("español", "Castellano"));
        PRIORITY_SERVERS = jc0.v("remux", "direct");
        HOME_CATEGORY_LABELS = q82.e(new qw2("trending_all", "Tendencias"), new qw2("trending_movies", "Películas en tendencia"), new qw2("trending_series", "Series en tendencia"), new qw2("popular_movies", "Películas populares"), new qw2("popular_tv", "Series populares"), new qw2("top_rated_movies", "Películas mejor valoradas"), new qw2("top_rated_tv", "Series mejor valoradas"), new qw2("now_playing_movies", "En cartelera"), new qw2("upcoming_movies", "Próximamente"));
        GENRES = jc0.v(new qw2("movie:action", "Acción"), new qw2("movie:adventure", "Aventura"), new qw2("movie:comedy", "Comedia"), new qw2("movie:fantasy", "Fantasía"), new qw2("movie:history", "Historia"), new qw2("movie:horror", "Terror"), new qw2("movie:music", "Música"), new qw2("movie:mystery", "Misterio"), new qw2("movie:romance", "Romance"), new qw2("movie:war", "Bélica"), new qw2("movie:western", "Western"), new qw2("tv:action-adventure", "Acción y aventura"), new qw2("tv:kids", "Infantil"), new qw2("tv:sci-fi-fantasy", "Ciencia ficción y fantasía"), new qw2("tv:soap", "Telenovela"), new qw2("tv:war-politics", "Guerra y política"));
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(15L, timeUnit);
        tt2VarA.e(15L, timeUnit);
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.CineHaxProvider$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        httpClient = new ut2(tt2VarA);
        DETAIL_PATH_ID_REGEX = new mi3("/(?:pelicula|serie)/(\\d+)");
    }

    private CineHaxProvider() {
    }

    private final String extractPoster(String str) {
        Matcher matcherY = t00.y("https://image\\.tmdb\\.org/t/p/w500/[^\"]+", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA != null) {
            return b92VarA.c();
        }
        return null;
    }

    private final String extractTrailer(String str) {
        Matcher matcherY = t00.y("id=\"iframe-trailer\" src=\"([^\"]+)\"", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        String str2 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
        if (str2 != null) {
            return "https://www.youtube.com/watch?v=".concat(c24.h0(str2, "/"));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    private final List<Show> fetchExplorePage(String str, int i, String str2, String str3) {
        String strZ;
        AppAdapter.Item movie;
        String str4;
        String string;
        String str5 = AJAX_URL;
        StringBuilder sb = new StringBuilder();
        sb.append(str5);
        sb.append("?action=load_explore_data&page=");
        sb.append(i);
        sb.append("&type=");
        sb.append(str);
        sc0.u(sb, "&genre=", str2, "&network=&language=&sort=", str3);
        sb.append("&q=");
        tw1 tw1Var = new tw1(get(sb.toString()));
        int i2 = 0;
        if (tw1Var.p("success", false)) {
            tw1 tw1VarT = tw1Var.t("data");
            String strW = tw1VarT != null ? tw1VarT.w("html", "") : null;
            if (strW == null) {
                strW = "";
            }
            if (!c24.J(strW)) {
                f11 f11VarA0 = mx2.b(strW, "").a0("a[href*=/pelicula/], a[href*=/serie/], a[href*=/watch/]");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList();
                int size = f11VarA0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var = (c11) obj;
                    String strH = c11Var.h("href");
                    mi3 mi3Var = DETAIL_PATH_ID_REGEX;
                    xv1.c(strH);
                    b92 b92VarB = mi3Var.b(strH);
                    if (b92VarB == null) {
                        b92VarB = b56.a(t00.x("id=(\\d+)", "compile(...)", strH, "matcher(...)"), 0, strH);
                    }
                    if (b92VarB == null || (str4 = (String) ((z82) b92VarB.a()).get(1)) == null) {
                        movie = null;
                    } else {
                        c11 c11VarB0 = c11Var.b0("img");
                        c11 c11VarB1 = c11Var.b0("h3");
                        if (c11VarB1 == null || (string = c11VarB1.d0()) == null) {
                            if (c11VarB0 != null || (string = c11VarB0.h("alt")) == null || c24.J(string)) {
                                string = null;
                            }
                            if (string == null) {
                                String strH2 = c11Var.h("title");
                                xv1.e(strH2, "attr(...)");
                                string = c24.p0(c24.S(strH2, "Ver ")).toString();
                            }
                        } else {
                            if (c24.J(string)) {
                                string = null;
                            }
                            if (string == null) {
                                if (c11VarB0 != null) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                if (string == null) {
                                    String strH3 = c11Var.h("title");
                                    xv1.e(strH3, "attr(...)");
                                    string = c24.p0(c24.S(strH3, "Ver ")).toString();
                                }
                            }
                        }
                        String str6 = string;
                        String strH4 = c11VarB0 != null ? c11VarB0.h("src") : null;
                        if (xv1.a(str, "tv")) {
                            movie = new TvShow(str4, str6, null, null, null, null, null, null, strH4, strH4, null, null, null, null, null, null, null, false, 261372, null);
                        } else {
                            movie = new Movie(str4, str6, null, null, null, null, null, null, strH4, strH4, null, null, null, null, null, null, false, 130300, null);
                        }
                    }
                    if (movie != null) {
                        arrayList.add(movie);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    Show show = (Show) obj2;
                    if (show instanceof Movie) {
                        strZ = t00.z("m", ((Movie) show).getId());
                    } else {
                        strZ = show instanceof TvShow ? t00.z("t", ((TvShow) show).getId()) : show.toString();
                    }
                    if (hashSet.add(strZ)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            }
        }
        return j21.R;
    }

    public static /* synthetic */ List fetchExplorePage$default(CineHaxProvider cineHaxProvider, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            str3 = "popular";
        }
        return cineHaxProvider.fetchExplorePage(str, i, str2, str3);
    }

    private final String get(String str) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ul3 ul3VarG = httpClient.b(ck3Var.b()).g();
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
            throw new Exception("HTTP " + ul3VarG.U + " for " + str);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    private final String humanizeKey(String str) {
        String strR = k24.r(str, '_', ' ');
        if (strR.length() <= 0) {
            return strR;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(strR.charAt(0));
        xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
        return sc0.e(strR, 1, "substring(...)", sb);
    }

    private final WatchPageMeta parseWatchPage(String str) {
        WatchPageMeta watchPageFromJsonLd = parseWatchPageFromJsonLd(str);
        if (watchPageFromJsonLd != null) {
            if (c24.J(watchPageFromJsonLd.getTitle())) {
                watchPageFromJsonLd = null;
            }
            if (watchPageFromJsonLd != null) {
                return watchPageFromJsonLd;
            }
        }
        return parseWatchPageFromDom(str);
    }

    private final WatchPageMeta parseWatchPageFromDom(String str) throws Exception {
        String str2;
        String str3;
        String str4;
        String string;
        Matcher matcherY = t00.y("data-url=\"(https://unlimplay.com[^\"]*)\"", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("No se pudo leer la metadata de CineHax");
        }
        Uri uri = Uri.parse(k24.q(str2, "&#038;", "&", false));
        b92 b92VarA2 = b56.a(t00.x("Descripción</h3>\\s*<p[^>]*>([^<]*)</p>", "compile(...)", str, "matcher(...)"), 0, str);
        String str5 = (b92VarA2 == null || (str4 = (String) ((z82) b92VarA2.a()).get(1)) == null || (string = c24.p0(str4).toString()) == null || string.length() <= 0) ? null : string;
        b92 b92VarA3 = b56.a(t00.x("font-bold text-white flex items-center gap-0\\.5\">([\\d.]+)</div>", "compile(...)", str, "matcher(...)"), 0, str);
        Double dG = (b92VarA3 == null || (str3 = (String) ((z82) b92VarA3.a()).get(1)) == null) ? null : i24.g(str3);
        b92 b92VarA4 = b56.a(t00.x("\\bde (\\d{4})</span>", "compile(...)", str, "matcher(...)"), 0, str);
        String str6 = b92VarA4 != null ? (String) ((z82) b92VarA4.a()).get(1) : null;
        List listO = as3.o(as3.k(as3.e(as3.k(t00.c("px-2 py-1 bg-white/5 border border-gray-700 rounded-full text-white text-xs\">\\s*([^<]+?)\\s*</div>", str), CineHaxProvider$parseWatchPageFromDom$genres$1.INSTANCE), CineHaxProvider$parseWatchPageFromDom$genres$2.INSTANCE), CineHaxProvider$parseWatchPageFromDom$genres$3.INSTANCE));
        String queryParameter = uri.getQueryParameter("title");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return new WatchPageMeta(queryParameter, str5, extractPoster(str), uri.getQueryParameter("backdrop"), dG, str6, listO, extractTrailer(str));
    }

    /* JADX WARN: Code duplicated, block: B:78:0x018d A[PHI: r6
  0x018d: PHI (r6v17 java.lang.String) = (r6v12 java.lang.String), (r6v19 java.lang.String) binds: [B:80:0x019a, B:76:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dd A[PHI: r0
  0x01dd: PHI (r0v20 java.lang.String) = (r0v19 java.lang.String), (r0v22 java.lang.String) binds: [B:93:0x01cc, B:95:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [j21] */
    private final WatchPageMeta parseWatchPageFromJsonLd(String str) {
        String str2;
        Object objA;
        ArrayList arrayList;
        ?? arrayList2;
        String str3;
        String strW;
        String str4;
        Double d;
        String str5;
        Object obj;
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("<script type=\"application/ld\\+json\">\\s*(\\{.*?\\})\\s*</script>", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD != null && (str2 = (String) ((z82) b92VarD.a()).get(1)) != null) {
            try {
                objA = new tw1(str2);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            tw1 tw1Var = (tw1) objA;
            if (tw1Var != null) {
                rw1 rw1VarS = tw1Var.s("@graph");
                if (rw1VarS != null) {
                    mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = mv1VarH.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        if (!lv1Var.T) {
                            break;
                        }
                        tw1 tw1VarJ = rw1VarS.j(lv1Var.nextInt());
                        if (tw1VarJ != null) {
                            arrayList3.add(tw1VarJ);
                        }
                    }
                    int size = arrayList3.size();
                    int i = 0;
                    do {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList3.get(i);
                        i++;
                    } while (!cu3.i("Movie", "TVSeries").contains(((tw1) obj).w("@type", "")));
                    tw1 tw1Var2 = (tw1) obj;
                    if (tw1Var2 != null) {
                        tw1Var = tw1Var2;
                    }
                }
                rw1 rw1VarS2 = tw1Var.s("image");
                if (rw1VarS2 != null) {
                    mv1 mv1VarH2 = q46.h(0, rw1VarS2.R.size());
                    arrayList = new ArrayList();
                    Iterator it2 = mv1VarH2.iterator();
                    while (true) {
                        lv1 lv1Var2 = (lv1) it2;
                        if (!lv1Var2.T) {
                            break;
                        }
                        String strK = rw1VarS2.k(lv1Var2.nextInt(), "");
                        if (strK.length() <= 0) {
                            strK = null;
                        }
                        if (strK != null) {
                            arrayList.add(strK);
                        }
                    }
                } else {
                    arrayList = null;
                }
                rw1 rw1VarS3 = tw1Var.s("genre");
                if (rw1VarS3 != null) {
                    mv1 mv1VarH3 = q46.h(0, rw1VarS3.R.size());
                    arrayList2 = new ArrayList();
                    Iterator it3 = mv1VarH3.iterator();
                    while (true) {
                        lv1 lv1Var3 = (lv1) it3;
                        if (!lv1Var3.T) {
                            break;
                        }
                        String strK2 = rw1VarS3.k(lv1Var3.nextInt(), "");
                        if (strK2.length() <= 0) {
                            strK2 = null;
                        }
                        if (strK2 != null) {
                            arrayList2.add(strK2);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
                if (arrayList2 == 0) {
                    arrayList2 = j21.R;
                }
                ArrayList arrayList4 = new ArrayList(kc0.B(arrayList2, 10));
                for (String str6 : arrayList2) {
                    String lowerCase = str6.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    arrayList4.add(new Genre(lowerCase, str6, null, 4, null));
                }
                String strW2 = tw1Var.w("name", "");
                xv1.e(strW2, "optString(...)");
                String strW3 = tw1Var.w("description", "");
                xv1.c(strW3);
                String str7 = strW3.length() > 0 ? strW3 : null;
                String strExtractPoster = extractPoster(str);
                if (strExtractPoster != null) {
                    str3 = strExtractPoster;
                } else if (arrayList != null) {
                    strExtractPoster = (String) ic0.V(arrayList);
                    str3 = strExtractPoster;
                } else {
                    str3 = null;
                }
                if (arrayList == null || (strW = (String) ic0.c0(arrayList)) == null) {
                    strW = tw1Var.w("image", "");
                    xv1.c(strW);
                    if (strW.length() > 0) {
                        str4 = strW;
                    } else {
                        str4 = null;
                    }
                } else {
                    str4 = strW;
                }
                tw1 tw1VarT = tw1Var.t("aggregateRating");
                if (tw1VarT != null) {
                    double dQ = tw1VarT.q("ratingValue", Double.NaN);
                    Double dValueOf = Double.valueOf(dQ);
                    if (Double.isNaN(dQ)) {
                        d = null;
                    } else {
                        d = dValueOf;
                    }
                } else {
                    d = null;
                }
                String strW4 = tw1Var.w("datePublished", "");
                xv1.c(strW4);
                if (strW4.length() <= 0) {
                    strW4 = null;
                }
                if (strW4 == null) {
                    strW4 = tw1Var.w("startDate", "");
                    xv1.c(strW4);
                    if (strW4.length() > 0) {
                        str5 = strW4;
                    } else {
                        str5 = null;
                    }
                } else {
                    str5 = strW4;
                }
                return new WatchPageMeta(strW2, str7, str3, str4, d, str5, arrayList4, extractTrailer(str));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01be  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1 A[SYNTHETIC] */
    private final List<Video.Server> resolveUnlimplayServers(String str) {
        ArrayList arrayList;
        j21 j21Var;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String strE;
        Video.Server server;
        Iterable iterable;
        String strF = str;
        int i = 0;
        if (!c24.w(strF, "ulp_inline=", false)) {
            strF = sc0.f(strF, c24.w(strF, "?", false) ? "&" : "?", "ulp_inline=1");
        }
        String str2 = get(strF);
        Matcher matcherY = t00.y("const EMBEDS\\s*=\\s*(\\{.*?\\});", "compile(...)", str2, "input", str2);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str2);
        j21 j21Var2 = j21.R;
        if (b92VarA != null) {
            boolean z2 = true;
            String str3 = (String) ((z82) b92VarA.a()).get(1);
            if (str3 != null) {
                tw1 tw1Var = new tw1(str3);
                Iterator itN = tw1Var.n();
                String str4 = "keys(...)";
                xv1.e(itN, "keys(...)");
                List listO = as3.o(as3.b(itN));
                List<String> list = LANGUAGE_ORDER;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list) {
                    if (listO.contains((String) obj)) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayListI0 = ic0.i0(ic0.h0(listO, ic0.B0(LANGUAGE_ORDER)), arrayList4);
                ArrayList arrayList5 = new ArrayList();
                int size = arrayListI0.size();
                int i2 = 0;
                j21 j21Var3 = j21Var2;
                while (i2 < size) {
                    Object obj2 = arrayListI0.get(i2);
                    i2++;
                    String str5 = (String) obj2;
                    tw1 tw1VarT = tw1Var.t(str5);
                    if (tw1VarT == null) {
                        arrayList = arrayListI0;
                        j21 j21Var4 = j21Var3;
                        j21Var = j21Var4;
                        z = z2;
                        iterable = j21Var4;
                    } else {
                        Iterator itN2 = tw1VarT.n();
                        xv1.e(itN2, str4);
                        List listO2 = as3.o(as3.b(itN2));
                        List<String> list2 = PRIORITY_SERVERS;
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : list2) {
                            if (listO2.contains((String) obj3)) {
                                arrayList6.add(obj3);
                            }
                        }
                        ArrayList arrayListI1 = ic0.i0(ic0.h0(listO2, ic0.B0(PRIORITY_SERVERS)), arrayList6);
                        ArrayList arrayList7 = new ArrayList();
                        int size2 = arrayListI1.size();
                        int i3 = i;
                        j21 j21Var5 = j21Var3;
                        while (i3 < size2) {
                            Object obj4 = arrayListI1.get(i3);
                            i3++;
                            String strE2 = (String) obj4;
                            String strW = tw1VarT.w(strE2, "");
                            xv1.c(strW);
                            if (strW.length() <= 0) {
                                strW = null;
                            }
                            if (strW == null) {
                                arrayList2 = arrayListI0;
                            } else {
                                arrayList2 = arrayListI0;
                                if (!c24.w(strW, "unlimplay.com/mf.php", false)) {
                                    String str6 = LANGUAGE_LABELS.get(str5);
                                    if (str6 == null) {
                                        xv1.c(str5);
                                        arrayList3 = arrayListI1;
                                        if (str5.length() > 0) {
                                            StringBuilder sb = new StringBuilder();
                                            String strValueOf = String.valueOf(str5.charAt(0));
                                            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                                            strE = sc0.e(str5, 1, "substring(...)", sb);
                                        } else {
                                            strE = str5;
                                        }
                                    } else {
                                        arrayList3 = arrayListI1;
                                        strE = str6;
                                    }
                                    xv1.c(strE2);
                                    if (strE2.length() > 0) {
                                        StringBuilder sb2 = new StringBuilder();
                                        String strValueOf2 = String.valueOf(strE2.charAt(0));
                                        xv1.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                                        sc0.s(strValueOf2, Locale.ROOT, "toUpperCase(...)", sb2);
                                        strE2 = sc0.e(strE2, 1, "substring(...)", sb2);
                                    }
                                    server = new Video.Server(strW, sc0.f(strE2, " · ", strE), strW);
                                }
                                if (server != null) {
                                    arrayList7.add(server);
                                }
                                arrayListI0 = arrayList2;
                                j21Var5 = j21Var5;
                                arrayListI1 = arrayList3;
                                tw1Var = tw1Var;
                                str4 = str4;
                            }
                            arrayList3 = arrayListI1;
                            tw1Var = tw1Var;
                            str4 = str4;
                            server = null;
                            if (server != null) {
                                arrayList7.add(server);
                            }
                            arrayListI0 = arrayList2;
                            j21Var5 = j21Var5;
                            arrayListI1 = arrayList3;
                            tw1Var = tw1Var;
                            str4 = str4;
                        }
                        arrayList = arrayListI0;
                        j21Var = j21Var5;
                        z = true;
                        iterable = arrayList7;
                    }
                    tw1 tw1Var2 = tw1Var;
                    String str7 = str4;
                    oc0.F(iterable, arrayList5);
                    z2 = z;
                    arrayListI0 = arrayList;
                    j21Var3 = j21Var;
                    tw1Var = tw1Var2;
                    str4 = str7;
                    i = 0;
                }
                return arrayList5;
            }
        }
        return j21Var2;
    }

    private final Show toShow(tw1 tw1Var) {
        int iR = tw1Var.r(-1, TranslateLanguage.INDONESIAN);
        HashMap map = tw1Var.a;
        Integer numValueOf = Integer.valueOf(iR);
        if (iR == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        boolean z = xv1.a(tw1Var.w("media_type", ""), "tv") || (!map.containsKey("title") && map.containsKey("name"));
        String strW = tw1Var.w("poster_path", "");
        xv1.c(strW);
        if (strW.length() <= 0) {
            strW = null;
        }
        String strConcat = strW != null ? TMDB_IMAGE_BASE.concat(strW) : null;
        String strW2 = tw1Var.w("backdrop_path", "");
        xv1.c(strW2);
        if (strW2.length() <= 0) {
            strW2 = null;
        }
        String strConcat2 = strW2 != null ? TMDB_IMAGE_BASE.concat(strW2) : null;
        String strW3 = tw1Var.w("overview", "");
        xv1.c(strW3);
        String str = strW3.length() > 0 ? strW3 : null;
        String strW4 = tw1Var.w(z ? "first_air_date" : "release_date", "");
        if (strW4.length() == 0) {
            strW4 = tw1Var.w("release_date", "");
        }
        Pattern patternCompile = Pattern.compile("\\d{4}-\\d{2}-\\d{2}");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(strW4);
        String str2 = patternCompile.matcher(strW4).matches() ? strW4 : null;
        if (z) {
            String strValueOf = String.valueOf(iIntValue);
            String strW5 = tw1Var.w("name", "");
            if (strW5.length() == 0) {
                strW5 = tw1Var.w("title", "");
            }
            String str3 = strW5;
            xv1.e(str3, "ifEmpty(...)");
            return new TvShow(strValueOf, str3, str, str2, null, null, null, null, strConcat, strConcat2, null, null, null, null, null, null, null, false, 261360, null);
        }
        String strValueOf2 = String.valueOf(iIntValue);
        String strW6 = tw1Var.w("title", "");
        if (strW6.length() == 0) {
            strW6 = tw1Var.w("name", "");
        }
        String str4 = strW6;
        xv1.e(str4, "ifEmpty(...)");
        return new Movie(strValueOf2, str4, str, str2, null, null, null, null, strConcat, strConcat2, null, null, null, null, null, null, false, 130288, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        String str2;
        Integer numK;
        String strL0 = c24.l0(str, "-");
        Integer numK2 = j24.k(c24.h0(str, "-"));
        int i = 1;
        int iIntValue = numK2 != null ? numK2.intValue() : 1;
        bx0 bx0VarB = mx2.b(get(getBaseUrl() + "/watch/?type=tv&id=" + strL0 + "&season=" + iIntValue + "&episode=1"), "");
        StringBuilder sb = new StringBuilder("a[href*=/temporada-");
        sb.append(iIntValue);
        sb.append("/episodio-]:has(img), a[href*=season=");
        sb.append(iIntValue);
        sb.append("&episode=]:has(img)");
        f11 f11VarA0 = bx0VarB.a0(sb.toString());
        xv1.e(f11VarA0, "select(...)");
        List listW0 = ic0.w0(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW0) {
            String str3 = "(?:/temporada-|season=)" + iIntValue + "(?:/|&)";
            xv1.f(str3, "pattern");
            Pattern patternCompile = Pattern.compile(str3);
            xv1.e(patternCompile, "compile(...)");
            String strH = ((c11) obj).h("href");
            xv1.e(strH, "attr(...)");
            if (patternCompile.matcher(strH).find()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            c11 c11Var = (c11) obj2;
            Pattern patternCompile2 = Pattern.compile("(?:episode=|/episodio-)(\\d+)");
            xv1.e(patternCompile2, "compile(...)");
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            b92 b92VarD = t00.d(patternCompile2, strH2, "matcher(...)", i2, strH2);
            Object episode = null;
            if (b92VarD != null && (str2 = (String) ((z82) b92VarD.a()).get(i)) != null && (numK = j24.k(str2)) != null) {
                int iIntValue2 = numK.intValue();
                String str4 = strL0 + "|" + iIntValue + "|" + iIntValue2;
                String strL = cd2.l(iIntValue2, "Episodio ");
                c11 c11VarB0 = c11Var.b0("img");
                episode = new Episode(str4, iIntValue2, strL, null, c11VarB0 != null ? c11VarB0.h("src") : null, null, null, null, 232, null);
            }
            if (episode != null) {
                arrayList2.add(episode);
            }
            i = 1;
            i2 = 0;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            if (hashSet.add(new Integer(((Episode) obj3).getNumber()))) {
                arrayList3.add(obj3);
            }
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.CineHaxProvider$getEpisodesBySeason$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, arrayList3);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        String strI0 = c24.i0(str, ":", str);
        String strF0 = c24.f0(str, ":", str);
        List listFetchExplorePage$default = fetchExplorePage$default(this, strI0, i, strF0, null, 8, null);
        String str2 = (String) q82.k(GENRES).get(str);
        if (str2 != null) {
            strF0 = str2;
        }
        return new Genre(str, strF0, listFetchExplorePage$default);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        Object objA;
        Object objA2;
        ArrayList arrayList = new ArrayList();
        try {
            objA = fetchExplorePage$default(this, "movie", 1, null, null, 12, null);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        List list = (List) objA;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                String str = HOME_CATEGORY_LABELS.get("popular_movies");
                if (str == null) {
                    str = "Películas";
                }
                arrayList.add(new Category(str, list));
            }
        }
        try {
            objA2 = fetchExplorePage$default(this, "tv", 1, null, null, 12, null);
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        if (objA2 instanceof dm3) {
            objA2 = null;
        }
        List list2 = (List) objA2;
        if (list2 != null) {
            List list3 = list2.isEmpty() ? null : list2;
            if (list3 != null) {
                String str2 = HOME_CATEGORY_LABELS.get("popular_tv");
                if (str2 == null) {
                    str2 = "Series";
                }
                arrayList.add(new Category(str2, list3));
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

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        WatchPageMeta watchPage = parseWatchPage(get(sc0.f(getBaseUrl(), "/watch/?type=movie&id=", str)));
        return new Movie(str, watchPage.getTitle(), watchPage.getOverview(), watchPage.getReleased(), null, watchPage.getTrailer(), null, watchPage.getRating(), watchPage.getPoster(), watchPage.getBackdrop(), null, null, watchPage.getGenres(), null, null, null, false, 126032, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        List listFetchExplorePage$default = fetchExplorePage$default(this, "movie", i, null, null, 12, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFetchExplorePage$default) {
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
        throw new wk0("An operation is not implemented: Not yet implemented");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        String strI;
        List listP;
        boolean z = type instanceof Video.Type.Movie;
        j21 j21Var = j21.R;
        if (!z) {
            if (type instanceof Video.Type.Episode) {
                List listA0 = c24.a0(str, new String[]{"|"}, 0, 6);
                String str2 = (String) ic0.W(0, listA0);
                if (str2 != null) {
                    String str3 = (String) ic0.W(1, listA0);
                    if (str3 == null) {
                        str3 = "1";
                    }
                    String str4 = (String) ic0.W(2, listA0);
                    if (str4 == null) {
                        str4 = "1";
                    }
                    strI = sc0.i(cd2.u(getBaseUrl(), "/watch/?type=tv&id=", str2, "&season=", str3), "&episode=", str4);
                }
            }
            return j21Var;
        }
        strI = sc0.f(getBaseUrl(), "/watch/?type=movie&id=", str);
        f11 f11VarA0 = mx2.b(get(strI), "").a0("[data-url*=unlimplay.com]");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            arrayList.add(((c11) obj).h("data-url"));
        }
        List<String> listO = ic0.O(arrayList);
        if (listO.isEmpty()) {
            if (z) {
                listP = v66.p("https://unlimplay.com/f/embed/movie/" + str);
            } else if (type instanceof Video.Type.Episode) {
                List listA1 = c24.a0(str, new String[]{"|"}, 0, 6);
                listP = v66.p("https://unlimplay.com/f/embed/tv/" + listA1.get(0) + "/" + (1 < listA1.size() ? listA1.get(1) : "1") + "/" + (2 < listA1.size() ? listA1.get(2) : "1"));
            } else {
                listO = j21Var;
            }
            listO = listP;
        }
        if (!listO.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (String str5 : listO) {
                try {
                    xv1.c(str5);
                    arrayList2.addAll(resolveUnlimplayServers(str5));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            return arrayList2;
        }
        return j21Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        String str2 = get(cd2.q(getBaseUrl(), "/watch/?type=tv&id=", str, "&season=1&episode=1"));
        WatchPageMeta watchPage = parseWatchPage(str2);
        List listO = as3.o(new zg(as3.c(as3.l(t00.c("(?:season=|/temporada-)(\\d+)", str2), CineHaxProvider$getTvShow$seasonNumbers$1.INSTANCE), p93.b0), 5));
        if (listO.isEmpty()) {
            listO = v66.p(new Integer(1));
        }
        String title = watchPage.getTitle();
        String overview = watchPage.getOverview();
        String released = watchPage.getReleased();
        Double rating = watchPage.getRating();
        String poster = watchPage.getPoster();
        String backdrop = watchPage.getBackdrop();
        String trailer = watchPage.getTrailer();
        List<Genre> genres = watchPage.getGenres();
        ArrayList arrayList = new ArrayList(kc0.B(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(new Season(cd2.m(iIntValue, str, "-"), iIntValue, cd2.l(iIntValue, "Temporada "), null, null, null, 56, null));
        }
        return new TvShow(str, title, overview, released, null, trailer, null, rating, poster, backdrop, null, null, arrayList, genres, null, null, null, false, 248912, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        List listFetchExplorePage$default = fetchExplorePage$default(this, "tv", i, null, null, 12, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFetchExplorePage$default) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        if (c24.w(server.getSrc(), REMUX_HOST, false)) {
            return new Video(server.getSrc(), null, null, "video/mp4", false, false, false, 118, null);
        }
        return c24.w(server.getSrc(), "unlimplay.com/cps.php", false) ? new Video(server.getSrc(), null, null, "application/x-mpegURL", false, false, false, 118, null) : Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        rw1 rw1VarS;
        boolean zJ = c24.J(str);
        j21 j21Var = j21.R;
        if (zJ) {
            if (i > 1) {
                return j21Var;
            }
            List<qw2> list = GENRES;
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            for (qw2 qw2Var : list) {
                arrayList.add(new Genre((String) qw2Var.R, (String) qw2Var.S, null, 4, null));
            }
            return arrayList;
        }
        if (i > 1) {
            return j21Var;
        }
        tw1 tw1Var = new tw1(get(sc0.f(AJAX_URL, "?action=tmdb_live_search&query=", URLEncoder.encode(str, "UTF-8"))));
        if (!tw1Var.p("success", false) || (rw1VarS = tw1Var.s("data")) == null) {
            return j21Var;
        }
        mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1VarS.j(((lv1) it).nextInt());
            Show show = null;
            if (tw1VarJ != null && !xv1.a(tw1VarJ.w("media_type", ""), "person")) {
                show = INSTANCE.toShow(tw1VarJ);
            }
            if (show != null) {
                arrayList2.add(show);
            }
        }
        return arrayList2;
    }
}
