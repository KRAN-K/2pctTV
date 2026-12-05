package com.streamflixreborn.streamflix.providers;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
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
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a42;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cu3;
import defpackage.d76;
import defpackage.dm3;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TioAnimeProvider implements Provider {
    private static final List<Genre> GENRES;
    public static final TioAnimeProvider INSTANCE;
    private static final Set<String> SUPPORTED_SERVERS;
    private static final String baseUrl;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Details {
        private final List<Genre> genres;
        private final String numericId;
        private final String overview;
        private final String poster;
        private final List<Show> recommendations;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public Details(String str, String str2, String str3, String str4, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "numericId");
            xv1.f(str2, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            this.numericId = str;
            this.title = str2;
            this.overview = str3;
            this.poster = str4;
            this.genres = list;
            this.recommendations = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Details copy$default(Details details, String str, String str2, String str3, String str4, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = details.numericId;
            }
            if ((i & 2) != 0) {
                str2 = details.title;
            }
            if ((i & 4) != 0) {
                str3 = details.overview;
            }
            if ((i & 8) != 0) {
                str4 = details.poster;
            }
            if ((i & 16) != 0) {
                list = details.genres;
            }
            if ((i & 32) != 0) {
                list2 = details.recommendations;
            }
            List list3 = list;
            List list4 = list2;
            return details.copy(str, str2, str3, str4, list3, list4);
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

        public final List<Genre> component5() {
            return this.genres;
        }

        public final List<Show> component6() {
            return this.recommendations;
        }

        public final Details copy(String str, String str2, String str3, String str4, List<Genre> list, List<? extends Show> list2) {
            xv1.f(str, "numericId");
            xv1.f(str2, "title");
            xv1.f(list, "genres");
            xv1.f(list2, "recommendations");
            return new Details(str, str2, str3, str4, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Details)) {
                return false;
            }
            Details details = (Details) obj;
            return xv1.a(this.numericId, details.numericId) && xv1.a(this.title, details.title) && xv1.a(this.overview, details.overview) && xv1.a(this.poster, details.poster) && xv1.a(this.genres, details.genres) && xv1.a(this.recommendations, details.recommendations);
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

        public final List<Show> getRecommendations() {
            return this.recommendations;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iC = sc0.c(this.numericId.hashCode() * 31, 31, this.title);
            String str = this.overview;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.poster;
            return this.recommendations.hashCode() + cd2.i(this.genres, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            String str = this.numericId;
            String str2 = this.title;
            String str3 = this.overview;
            String str4 = this.poster;
            List<Genre> list = this.genres;
            List<Show> list2 = this.recommendations;
            StringBuilder sbT = t00.t("Details(numericId=", str, ", title=", str2, ", overview=");
            sc0.u(sbT, str3, ", poster=", str4, ", genres=");
            sbT.append(list);
            sbT.append(", recommendations=");
            sbT.append(list2);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        @mg1
        Object page(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {82}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {89}, m = "getGenre")
    public static final class C04441 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04441(qj0<? super C04441> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {34}, m = "getHome")
    public static final class C04451 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04451(qj0<? super C04451> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {61}, m = "getMovie")
    public static final class C04461 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04461(qj0<? super C04461> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {54}, m = "getMovies")
    public static final class C04471 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04471(qj0<? super C04471> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {98, 100}, m = "getServers")
    public static final class C04481 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04481(qj0<? super C04481> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {71}, m = "getTvShow")
    public static final class C04491 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04491(qj0<? super C04491> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {57}, m = "getTvShows")
    public static final class C04501 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04501(qj0<? super C04501> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.TioAnimeProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.TioAnimeProvider", f = "TioAnimeProvider.kt", l = {AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES}, m = "search")
    public static final class C04511 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04511(qj0<? super C04511> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TioAnimeProvider.this.search(null, 0, this);
        }
    }

    static {
        TioAnimeProvider tioAnimeProvider = new TioAnimeProvider();
        INSTANCE = tioAnimeProvider;
        name = "TioAnime";
        baseUrl = "https://tioanime.com";
        logo = t00.p(tioAnimeProvider.getBaseUrl(), "/assets/img/logo-dark.png");
        language = TranslateLanguage.SPANISH;
        r74 r74Var = new r74(21);
        r74Var.w(tioAnimeProvider.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(NetworkClient.INSTANCE.getDefault());
        service = (Service) r74Var.z().b(Service.class);
        SUPPORTED_SERVERS = cu3.i("Voe", "YourUpload");
        List<qw2> listV = jc0.v(new qw2("accion", "Acción"), new qw2("aventura", "Aventuras"), new qw2("ciencia-ficcion", "Ciencia Ficción"), new qw2("comedia", "Comedia"), new qw2("deportes", "Deportes"), new qw2("drama", "Drama"), new qw2("fantasia", "Fantasía"), new qw2("historico", "Histórico"), new qw2("magia", "Magia"), new qw2("mecha", "Mecha"), new qw2("misterio", "Misterio"), new qw2("musica", "Música"), new qw2("romance", "Romance"), new qw2("samurai", "Samurai"), new qw2("seinen", "Seinen"), new qw2("shoujo", "Shoujo"), new qw2("shounen", "Shounen"), new qw2("sobrenatural", "Sobrenatural"), new qw2("terror", "Terror"), new qw2("vampiros", "Vampiros"), new qw2("yaoi", "Yaoi"), new qw2("yuri", "Yuri"));
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        for (qw2 qw2Var : listV) {
            arrayList.add(new Genre((String) qw2Var.R, (String) qw2Var.S, null, 4, null));
        }
        GENRES = arrayList;
    }

    private TioAnimeProvider() {
    }

    private final String absolute(String str) {
        return k24.u(str, "http", true) ? str : sc0.f(getBaseUrl(), "/", c24.u0(str, '/'));
    }

    private final String animeUrl(String str) {
        return sc0.f(getBaseUrl(), "/anime/", normalizeSlug(str));
    }

    private final Details details(bx0 bx0Var, String str) {
        String strD0;
        String string;
        String strD1;
        String str2;
        c11 c11VarB0 = bx0Var.b0("article.anime-single");
        if (c11VarB0 == null) {
            throw new IllegalStateException(("TioAnime detail not found: " + str).toString());
        }
        Pattern patternCompile = Pattern.compile("var\\s+anime_info\\s*=\\s*\\[\\s*[\\\"'](\\d+)");
        xv1.e(patternCompile, "compile(...)");
        String strV = bx0Var.V();
        xv1.e(strV, "html(...)");
        int i = 0;
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        String str3 = (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) ? str : str2;
        c11 c11VarB1 = c11VarB0.b0("h1.title");
        String string2 = (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString();
        if (string2 == null) {
            string2 = "";
        }
        String str4 = string2;
        c11 c11VarB2 = c11VarB0.b0("p.sinopsis");
        String str5 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null || (string = c24.p0(strD0).toString()) == null || c24.J(string)) ? null : string;
        c11 c11VarB3 = c11VarB0.b0(".thumb img");
        String strImage = image(c11VarB3 != null ? c11VarB3.h("src") : null);
        f11 f11VarA0 = c11VarB0.a0("p.genres a[href*='genero=']");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            String strH = c11Var.h("href");
            xv1.e(strH, "attr(...)");
            arrayList.add(new Genre(c24.f0(strH, "genero=", strH), t00.m(c11Var, "text(...)"), null, 4, null));
        }
        return new Details(str3, str4, str5, strImage, arrayList, j21.R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object directoryPage(int i, String str, String str2, String str3, qj0<? super bx0> qj0Var) {
        String str4 = getBaseUrl() + "/directorio";
        xv1.f(str4, "<this>");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, str4);
        bq1 bq1VarF = bq1Var.c().f();
        if (str != null) {
            bq1VarF.b("q", str);
        }
        if (str2 != null) {
            bq1VarF.b("type[]", str2);
        }
        if (str3 != null) {
            bq1VarF.b("genero[]", str3);
        }
        if (i < 1) {
            i = 1;
        }
        bq1VarF.b("p", String.valueOf(i));
        return service.page(bq1VarF.c().i, qj0Var);
    }

    public static /* synthetic */ Object directoryPage$default(TioAnimeProvider tioAnimeProvider, int i, String str, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return tioAnimeProvider.directoryPage(i, str, str2, str3, qj0Var);
    }

    private final List<Episode> episodes(bx0 bx0Var, String str) {
        Object obj;
        Object objA;
        String strR;
        f11 f11VarA0 = bx0Var.a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            strR = c11Var.R();
            if (c24.J(strR)) {
                strR = c11Var.V();
            }
            xv1.e(strR, "ifBlank(...)");
        } while (!c24.w(strR, "var episodes", false));
        c11 c11Var2 = (c11) obj;
        if (c11Var2 != null) {
            String strR2 = c11Var2.R();
            if (c24.J(strR2)) {
                strR2 = c11Var2.V();
            }
            xv1.e(strR2, "ifBlank(...)");
            String strExtractArray = extractArray(strR2, "var episodes");
            if (strExtractArray != null) {
                try {
                    objA = new rw1(strExtractArray);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                rw1 rw1Var = (rw1) (objA instanceof dm3 ? null : objA);
                if (rw1Var != null) {
                    a42 a42VarD = v66.d();
                    int size2 = rw1Var.R.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        int i3 = rw1Var.i(i2, 0);
                        if (i3 > 0) {
                            a42VarD.add(new Episode(INSTANCE.getBaseUrl() + "/ver/" + str + "-" + i3, i3, cd2.m(i3, str, " - Episodio "), null, null, null, null, null, 248, null));
                        }
                    }
                    return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.TioAnimeProvider$episodes$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    }, v66.a(a42VarD));
                }
            }
        }
        return j21.R;
    }

    private final String extractArray(String str, String str2) {
        int iG;
        int iH = c24.H(str, str2, 0, false, 6);
        Integer numValueOf = Integer.valueOf(iH);
        if (iH < 0) {
            numValueOf = null;
        }
        if (numValueOf != null && (iG = c24.G(str, '[', numValueOf.intValue(), 4)) >= 0) {
            int length = str.length();
            boolean z = false;
            boolean z2 = false;
            int i = 0;
            for (int i2 = iG; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '\"') {
                    if (!z) {
                        z2 = !z2;
                    }
                } else if (cCharAt != '\\') {
                    if (!z2 && cCharAt == '[') {
                        i++;
                    }
                    if (!z2 && cCharAt == ']' && (i = i - 1) == 0) {
                        String strSubstring = str.substring(iG, i2 + 1);
                        xv1.e(strSubstring, "substring(...)");
                        return strSubstring;
                    }
                    z = false;
                } else if (z2) {
                    z = !z;
                }
            }
        }
        return null;
    }

    private final String image(String str) {
        String string;
        if (str != null && (string = c24.p0(str).toString()) != null) {
            if (c24.J(string)) {
                string = null;
            }
            if (string != null) {
                return absolute(string);
            }
        }
        return null;
    }

    private final String normalizeSlug(String str) {
        return c24.S(c24.q0(c24.j0(c24.f0(c24.p0(str).toString(), "tioanime.com/", c24.p0(str).toString()), '?'), '/'), "anime/");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[SYNTHETIC] */
    private final List<AppAdapter.Item> parseDirectory(bx0 bx0Var, Boolean bool) {
        String string;
        String id;
        String str;
        String strD0;
        String strD1;
        f11 f11VarA0 = bx0Var.a0("main article.anime");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a[href*='/anime/']");
            Object movie = null;
            if (c11VarB0 != null) {
                TioAnimeProvider tioAnimeProvider = INSTANCE;
                String strH = c11VarB0.h("href");
                xv1.e(strH, "attr(...)");
                String strNormalizeSlug = tioAnimeProvider.normalizeSlug(strH);
                c11 c11VarB1 = c11Var.b0("h3.title");
                String string2 = (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString();
                if (string2 == null) {
                    string2 = "";
                }
                String str2 = string2;
                if (!c24.J(strNormalizeSlug) && !c24.J(str2)) {
                    c11 c11VarB2 = c11Var.b0("img");
                    String strImage = tioAnimeProvider.image(c11VarB2 != null ? c11VarB2.h("src") : null);
                    if (bool == null) {
                        c11 c11VarB3 = c11Var.b0(".anime-type-peli");
                        if (c11VarB3 != null && (strD0 = c11VarB3.d0()) != null) {
                            movie = Boolean.valueOf(c24.w(strD0, "Película", true));
                        }
                    } else {
                        movie = bool;
                    }
                    movie = xv1.a(movie, Boolean.TRUE) ? new Movie(strNormalizeSlug, str2, null, null, null, null, null, null, strImage, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strNormalizeSlug, str2, null, null, null, null, null, null, strImage, null, null, null, null, null, null, null, null, false, 261884, null);
                }
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            Show show = (Show) obj2;
            if (show instanceof Movie) {
                id = ((Movie) show).getId();
                str = "m:";
            } else {
                if (show instanceof TvShow) {
                    id = ((TvShow) show).getId();
                    str = "t:";
                } else {
                    string = show.toString();
                }
                if (hashSet.add(string)) {
                    arrayList.add(obj2);
                }
            }
            string = t00.z(str, id);
            if (hashSet.add(string)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List parseDirectory$default(TioAnimeProvider tioAnimeProvider, bx0 bx0Var, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return tioAnimeProvider.parseDirectory(bx0Var, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TvShow> parseHomeEpisodes(bx0 bx0Var) {
        String strD0;
        String strH;
        f11 f11VarA0 = bx0Var.a0(".episodes article.episode");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a[href*='/ver/']");
            Object tvShow = null;
            if (c11VarB0 != null) {
                TioAnimeProvider tioAnimeProvider = INSTANCE;
                String strH2 = c11VarB0.h("href");
                xv1.e(strH2, "attr(...)");
                String strNormalizeSlug = tioAnimeProvider.normalizeSlug(strH2);
                String strR = cd2.r("-\\d+$", "compile(...)", c24.f0(strNormalizeSlug, "ver/", strNormalizeSlug), "", "replaceAll(...)");
                if (!c24.J(strR)) {
                    c11 c11VarB1 = c11Var.b0("img");
                    String strQ = (c11VarB1 == null || (strH = c11VarB1.h("src")) == null) ? null : k24.q(strH, "/uploads/thumbs/", "/uploads/portadas/", false);
                    c11 c11VarB2 = c11Var.b0("h3.title");
                    if (c11VarB2 != null && (strD0 = c11VarB2.d0()) != null) {
                        tvShow = c24.p0(strD0).toString();
                    }
                    tvShow = new TvShow(strR, tvShow == null ? "" : tvShow, null, null, null, null, null, null, tioAnimeProvider.image(strQ), null, null, null, null, null, null, null, null, false, 261884, null);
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

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    private final List<AppAdapter.Item> parseHomeSection(bx0 bx0Var, String str, boolean z) {
        Object obj;
        String strZ;
        AppAdapter.Item movie;
        String strD0;
        String strD1;
        String string;
        f11 f11VarA0 = bx0Var.a0("section");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i2);
            i2++;
            c11 c11VarB0 = ((c11) obj).b0(".header .title");
            if (c11VarB0 != null && (strD1 = c11VarB0.d0()) != null && (string = c24.p0(strD1).toString()) != null) {
                if (string.equalsIgnoreCase(str)) {
                    break;
                }
            }
        }
        c11 c11Var = (c11) obj;
        if (c11Var == null) {
            return j21.R;
        }
        f11 f11VarA1 = c11Var.a0("article.anime");
        ArrayList arrayListU = t00.u(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = f11VarA1.get(i3);
            i3++;
            c11 c11Var2 = (c11) obj2;
            c11 c11VarB1 = c11Var2.b0("a[href*='/anime/']");
            if (c11VarB1 == null) {
                movie = null;
            } else {
                TioAnimeProvider tioAnimeProvider = INSTANCE;
                String strH = c11VarB1.h("href");
                xv1.e(strH, "attr(...)");
                String strNormalizeSlug = tioAnimeProvider.normalizeSlug(strH);
                c11 c11VarB2 = c11Var2.b0("h3.title");
                String string2 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString();
                if (string2 == null) {
                    string2 = "";
                }
                String str2 = string2;
                if (c24.J(strNormalizeSlug) || c24.J(str2)) {
                    movie = null;
                } else {
                    c11 c11VarB3 = c11Var2.b0("img");
                    String strImage = tioAnimeProvider.image(c11VarB3 != null ? c11VarB3.h("src") : null);
                    movie = z ? new Movie(strNormalizeSlug, str2, null, null, null, null, null, null, strImage, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strNormalizeSlug, str2, null, null, null, null, null, null, strImage, null, null, null, null, null, null, null, null, false, 261884, null);
                }
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size3 = arrayListU.size();
        while (i < size3) {
            Object obj3 = arrayListU.get(i);
            i++;
            Show show = (Show) obj3;
            if (show instanceof Movie) {
                strZ = t00.z("movie:", ((Movie) show).getId());
            } else {
                strZ = show instanceof TvShow ? t00.z("tv:", ((TvShow) show).getId()) : show.toString();
            }
            if (hashSet.add(strZ)) {
                arrayList.add(obj3);
            }
        }
        return ic0.p0(arrayList, 24);
    }

    public static /* synthetic */ List parseHomeSection$default(TioAnimeProvider tioAnimeProvider, bx0 bx0Var, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return tioAnimeProvider.parseHomeSection(bx0Var, str, z);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        TioAnimeProvider tioAnimeProvider;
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
        Object objPage = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(objPage);
            String strE0 = c24.e0(str, '|', str);
            Service service2 = service;
            String strAnimeUrl = animeUrl(strE0);
            anonymousClass1.L$0 = strE0;
            anonymousClass1.L$1 = this;
            anonymousClass1.label = 1;
            objPage = service2.page(strAnimeUrl, anonymousClass1);
            if (objPage == tk0Var) {
                return tk0Var;
            }
            str2 = strE0;
            tioAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tioAnimeProvider = (TioAnimeProvider) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            o56.d(objPage);
        }
        return tioAnimeProvider.episodes((bx0) objPage, str2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04441 c04441;
        Object next;
        String strR;
        TioAnimeProvider tioAnimeProvider;
        Object obj;
        String str2;
        if (qj0Var instanceof C04441) {
            c04441 = (C04441) qj0Var;
            int i2 = c04441.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04441.label = i2 - Integer.MIN_VALUE;
            } else {
                c04441 = new C04441(qj0Var);
            }
        } else {
            c04441 = new C04441(qj0Var);
        }
        C04441 c04442 = c04441;
        Object obj2 = c04442.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04442.label;
        if (i3 == 0) {
            o56.d(obj2);
            Iterator<T> it = GENRES.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((Genre) next).getId(), str));
            Genre genre = (Genre) next;
            if (genre == null || (strR = genre.getName()) == null) {
                strR = k24.r(str, '-', ' ');
                if (strR.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(strR.charAt(0));
                    xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                    strR = sc0.e(strR, 1, "substring(...)", sb);
                }
            }
            c04442.L$0 = str;
            c04442.L$1 = strR;
            c04442.L$2 = this;
            c04442.label = 1;
            Object objDirectoryPage$default = directoryPage$default(this, i, null, null, str, c04442, 6, null);
            if (objDirectoryPage$default == tk0Var) {
                return tk0Var;
            }
            tioAnimeProvider = this;
            obj = objDirectoryPage$default;
            str2 = str;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TioAnimeProvider tioAnimeProvider2 = (TioAnimeProvider) c04442.L$2;
            String str3 = (String) c04442.L$1;
            String str4 = (String) c04442.L$0;
            o56.d(obj2);
            tioAnimeProvider = tioAnimeProvider2;
            str2 = str4;
            obj = obj2;
            strR = str3;
        }
        List<AppAdapter.Item> directory$default = parseDirectory$default(tioAnimeProvider, (bx0) obj, null, 2, null);
        ArrayList arrayList = new ArrayList();
        for (AppAdapter.Item item : directory$default) {
            Show show = item instanceof Show ? (Show) item : null;
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new Genre(str2, strR, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C04451 c04451;
        if (qj0Var instanceof C04451) {
            c04451 = (C04451) qj0Var;
            int i = c04451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04451.label = i - Integer.MIN_VALUE;
            } else {
                c04451 = new C04451(qj0Var);
            }
        } else {
            c04451 = new C04451(qj0Var);
        }
        Object objPage = c04451.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04451.label;
        if (i2 == 0) {
            o56.d(objPage);
            Service service2 = service;
            String baseUrl2 = getBaseUrl();
            c04451.label = 1;
            objPage = service2.page(baseUrl2, c04451);
            if (objPage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objPage);
        }
        bx0 bx0Var = (bx0) objPage;
        a42 a42VarD = v66.d();
        TioAnimeProvider tioAnimeProvider = INSTANCE;
        List<TvShow> homeEpisodes = tioAnimeProvider.parseHomeEpisodes(bx0Var);
        if (homeEpisodes.isEmpty()) {
            homeEpisodes = null;
        }
        if (homeEpisodes != null) {
            a42VarD.add(new Category("Últimos episodios", homeEpisodes));
        }
        List<AppAdapter.Item> homeSection = tioAnimeProvider.parseHomeSection(bx0Var, "Últimas Peliculas", true);
        if (homeSection.isEmpty()) {
            homeSection = null;
        }
        if (homeSection != null) {
            a42VarD.add(new Category("Últimas Peliculas", homeSection));
        }
        List homeSection$default = parseHomeSection$default(tioAnimeProvider, bx0Var, "Últimos Ovas", false, 4, null);
        if (homeSection$default.isEmpty()) {
            homeSection$default = null;
        }
        if (homeSection$default != null) {
            a42VarD.add(new Category("Últimos Ovas", homeSection$default));
        }
        List homeSection$default2 = parseHomeSection$default(tioAnimeProvider, bx0Var, "Últimos Especiales", false, 4, null);
        if (homeSection$default2.isEmpty()) {
            homeSection$default2 = null;
        }
        if (homeSection$default2 != null) {
            a42VarD.add(new Category("Últimos Especiales", homeSection$default2));
        }
        List homeSection$default3 = parseHomeSection$default(tioAnimeProvider, bx0Var, "Últimos Animes", false, 4, null);
        List list = homeSection$default3.isEmpty() ? null : homeSection$default3;
        if (list != null) {
            a42VarD.add(new Category("Últimos Animes", list));
        }
        return v66.a(a42VarD);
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
        C04461 c04461;
        String str2;
        TioAnimeProvider tioAnimeProvider;
        if (qj0Var instanceof C04461) {
            c04461 = (C04461) qj0Var;
            int i = c04461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04461.label = i - Integer.MIN_VALUE;
            } else {
                c04461 = new C04461(qj0Var);
            }
        } else {
            c04461 = new C04461(qj0Var);
        }
        Object obj = c04461.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04461.label;
        if (i2 == 0) {
            o56.d(obj);
            String strNormalizeSlug = normalizeSlug(str);
            Service service2 = service;
            String strAnimeUrl = animeUrl(strNormalizeSlug);
            c04461.L$0 = strNormalizeSlug;
            c04461.L$1 = this;
            c04461.label = 1;
            Object objPage = service2.page(strAnimeUrl, c04461);
            if (objPage == tk0Var) {
                return tk0Var;
            }
            str2 = strNormalizeSlug;
            obj = objPage;
            tioAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TioAnimeProvider tioAnimeProvider2 = (TioAnimeProvider) c04461.L$1;
            String str3 = (String) c04461.L$0;
            o56.d(obj);
            str2 = str3;
            tioAnimeProvider = tioAnimeProvider2;
        }
        Details details = tioAnimeProvider.details((bx0) obj, str2);
        return new Movie(str2, details.getTitle(), details.getOverview(), null, null, null, null, null, details.getPoster(), details.getPoster(), null, null, details.getGenres(), null, null, details.getRecommendations(), false, 93432, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C04471 c04471;
        TioAnimeProvider tioAnimeProvider;
        if (qj0Var instanceof C04471) {
            c04471 = (C04471) qj0Var;
            int i2 = c04471.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04471.label = i2 - Integer.MIN_VALUE;
            } else {
                c04471 = new C04471(qj0Var);
            }
        } else {
            c04471 = new C04471(qj0Var);
        }
        C04471 c04472 = c04471;
        Object objDirectoryPage$default = c04472.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04472.label;
        if (i3 == 0) {
            o56.d(objDirectoryPage$default);
            c04472.L$0 = this;
            c04472.label = 1;
            objDirectoryPage$default = directoryPage$default(this, i, null, "1", null, c04472, 10, null);
            if (objDirectoryPage$default == tk0Var) {
                return tk0Var;
            }
            tioAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tioAnimeProvider = (TioAnimeProvider) c04472.L$0;
            o56.d(objDirectoryPage$default);
        }
        List<AppAdapter.Item> directory = tioAnimeProvider.parseDirectory((bx0) objDirectoryPage$default, Boolean.TRUE);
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
        throw new UnsupportedOperationException("TioAnime does not expose people pages");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r9 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
    
        if (r11 == r0) goto L30;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r9, com.streamflixreborn.streamflix.models.Video.Type r10, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r11) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.TioAnimeProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C04491 c04491;
        String str2;
        TioAnimeProvider tioAnimeProvider;
        if (qj0Var instanceof C04491) {
            c04491 = (C04491) qj0Var;
            int i = c04491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04491.label = i - Integer.MIN_VALUE;
            } else {
                c04491 = new C04491(qj0Var);
            }
        } else {
            c04491 = new C04491(qj0Var);
        }
        Object obj = c04491.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04491.label;
        if (i2 == 0) {
            o56.d(obj);
            String strNormalizeSlug = normalizeSlug(str);
            Service service2 = service;
            String strAnimeUrl = animeUrl(strNormalizeSlug);
            c04491.L$0 = strNormalizeSlug;
            c04491.L$1 = this;
            c04491.label = 1;
            Object objPage = service2.page(strAnimeUrl, c04491);
            if (objPage == tk0Var) {
                return tk0Var;
            }
            str2 = strNormalizeSlug;
            obj = objPage;
            tioAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TioAnimeProvider tioAnimeProvider2 = (TioAnimeProvider) c04491.L$1;
            String str3 = (String) c04491.L$0;
            o56.d(obj);
            str2 = str3;
            tioAnimeProvider = tioAnimeProvider2;
        }
        Details details = tioAnimeProvider.details((bx0) obj, str2);
        return new TvShow(str2, details.getTitle(), details.getOverview(), null, null, null, null, null, details.getPoster(), details.getPoster(), null, null, v66.p(new Season(sc0.f(details.getNumericId(), "|", str2), 1, "Episodios", details.getPoster(), null, null, 48, null)), details.getGenres(), null, null, details.getRecommendations(), false, 183544, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C04501 c04501;
        TioAnimeProvider tioAnimeProvider;
        if (qj0Var instanceof C04501) {
            c04501 = (C04501) qj0Var;
            int i2 = c04501.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04501.label = i2 - Integer.MIN_VALUE;
            } else {
                c04501 = new C04501(qj0Var);
            }
        } else {
            c04501 = new C04501(qj0Var);
        }
        C04501 c04502 = c04501;
        Object objDirectoryPage$default = c04502.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04502.label;
        if (i3 == 0) {
            o56.d(objDirectoryPage$default);
            c04502.L$0 = this;
            c04502.label = 1;
            objDirectoryPage$default = directoryPage$default(this, i, null, "0", null, c04502, 10, null);
            if (objDirectoryPage$default == tk0Var) {
                return tk0Var;
            }
            tioAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tioAnimeProvider = (TioAnimeProvider) c04502.L$0;
            o56.d(objDirectoryPage$default);
        }
        List<AppAdapter.Item> directory = tioAnimeProvider.parseDirectory((bx0) objDirectoryPage$default, Boolean.FALSE);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C04511 c04511;
        TioAnimeProvider tioAnimeProvider;
        if (qj0Var instanceof C04511) {
            c04511 = (C04511) qj0Var;
            int i2 = c04511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04511.label = i2 - Integer.MIN_VALUE;
            } else {
                c04511 = new C04511(qj0Var);
            }
        } else {
            c04511 = new C04511(qj0Var);
        }
        C04511 c04512 = c04511;
        Object objDirectoryPage$default = c04512.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04512.label;
        if (i3 == 0) {
            o56.d(objDirectoryPage$default);
            if (c24.J(str)) {
                return GENRES;
            }
            c04512.L$0 = this;
            c04512.label = 1;
            objDirectoryPage$default = directoryPage$default(this, i, str, null, null, c04512, 12, null);
            if (objDirectoryPage$default == tk0Var) {
                return tk0Var;
            }
            tioAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tioAnimeProvider = (TioAnimeProvider) c04512.L$0;
            o56.d(objDirectoryPage$default);
        }
        return parseDirectory$default(tioAnimeProvider, (bx0) objDirectoryPage$default, null, 2, null);
    }
}
