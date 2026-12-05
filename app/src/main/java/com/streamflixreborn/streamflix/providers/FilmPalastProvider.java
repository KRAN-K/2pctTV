package com.streamflixreborn.streamflix.providers;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.dj1;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.hl0;
import defpackage.i24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FilmPalastProvider implements Provider {
    public static final FilmPalastProvider INSTANCE = new FilmPalastProvider();
    private static final String BASE_URL = "https://filmpalast.to/";
    private static final String baseUrl = "https://filmpalast.to/";
    private static final String name = "Filmpalast";
    private static final String logo = t00.p("https://filmpalast.to/", "/themes/downloadarchive/images/logo.png");
    private static final String language = TranslateLanguage.GERMAN;
    private static final FilmpalastService service = FilmpalastService.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FilmpalastService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            private final ut2 getOkHttpClient() {
                dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
                tt2 tt2Var = new tt2();
                tt2Var.k = dzVar;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2Var.e(30L, timeUnit);
                tt2Var.b(30L, timeUnit);
                return t00.e(DnsResolver.INSTANCE, tt2Var, tt2Var);
            }

            public final FilmpalastService build() {
                ut2 okHttpClient = getOkHttpClient();
                r74 r74Var = new r74(21);
                r74Var.w(FilmPalastProvider.BASE_URL);
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.p(dj1.a());
                r74Var.D(okHttpClient);
                Object objB = r74Var.z().b(FilmpalastService.class);
                xv1.e(objB, "create(...)");
                return (FilmpalastService) objB;
            }
        }

        @mg1("search/genre/{genre}/{page}")
        Object getGenre(@tx2("genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("movies/new/page/1")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1
        Object getMoviePage(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("movies/new/page/{page}")
        Object getMovies(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1
        Object getPeoplePage(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64)"})
        @mg1
        Object getRedirectLink(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);

        @mg1
        Object getTvShow(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("serien/view/page/{page}")
        Object getTvShows(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("serien/view/page/1")
        Object getTvShowsHome(qj0<? super bx0> qj0Var);

        @mg1("search/title/{query}/{page}")
        Object search(@tx2("query") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("search/title/{query}")
        Object searchNoPage(@tx2("query") String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {479, 486, 487}, m = "getEpisodesBySeason")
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
            return FilmPalastProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {437}, m = "getGenre")
    public static final class C01791 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01791(qj0<? super C01791> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES, 51, 109}, m = "getHome")
    public static final class C01801 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01801(qj0<? super C01801> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {211, 227}, m = "getMovie")
    public static final class C01811 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public C01811(qj0<? super C01811> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {304}, m = "getMovies")
    public static final class C01821 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01821(qj0<? super C01821> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {523}, m = "getPeople")
    public static final class C01831 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01831(qj0<? super C01831> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {251}, m = "getServers")
    public static final class C01841 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01841(qj0<? super C01841> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {359, 380}, m = "getTvShow")
    public static final class C01851 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C01851(qj0<? super C01851> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {331}, m = "getTvShows")
    public static final class C01861 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01861(qj0<? super C01861> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {286, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "getVideo")
    public static final class C01871 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01871(qj0<? super C01871> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmPalastProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider", f = "FilmPalastProvider.kt", l = {143, 150, 155}, m = "search")
    public static final class C01881 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01881(qj0<? super C01881> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmPalastProvider.this.search(null, 0, this);
        }
    }

    private FilmPalastProvider() {
    }

    private final FilmPalastProvider$toInfo$2$1 toInfo(f11 f11Var) {
        ArrayList arrayList = new ArrayList();
        int size = f11Var.size();
        int i = 0;
        while (i < size) {
            Object obj = f11Var.get(i);
            i++;
            String strM = t00.m((c11) obj, "text(...)");
            if (strM.length() <= 0) {
                strM = null;
            }
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        int size2 = f11Var.i("img[src*=star_on]").size();
        return new FilmPalastProvider$toInfo$2$1(((double) size2) / 10.0d, arrayList, size2);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:52:0x015c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0131, code lost:
    
        if (r1 == r4) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getEpisodesBySeason(java.lang.String r28, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Episode>> r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FilmPalastProvider.getEpisodesBySeason(java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C01791 c01791;
        String strE;
        String str2 = str;
        if (qj0Var instanceof C01791) {
            c01791 = (C01791) qj0Var;
            int i2 = c01791.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01791.label = i2 - Integer.MIN_VALUE;
            } else {
                c01791 = new C01791(qj0Var);
            }
        } else {
            c01791 = new C01791(qj0Var);
        }
        Object genre = c01791.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01791.label;
        if (i3 == 0) {
            o56.d(genre);
            FilmpalastService filmpalastService = service;
            c01791.L$0 = str2;
            c01791.label = 1;
            genre = filmpalastService.getGenre(str2, i, c01791);
            if (genre == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01791.L$0;
            o56.d(genre);
        }
        f11 f11VarA0 = ((bx0) genre).a0("div#content article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("h2 a");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                strH = "";
            }
            String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
            String str3 = strD0 == null ? "" : strD0;
            c11 c11VarB1 = c11Var.b0("a img");
            String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
            String strConcat = strH2 != null ? strH2 : "";
            if (k24.u(strConcat, "/", false)) {
                strConcat = "https://filmpalast.to".concat(strConcat);
            }
            String str4 = strConcat;
            FilmPalastProvider filmPalastProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("*");
            xv1.e(f11VarA1, "select(...)");
            FilmPalastProvider$toInfo$2$1 info = filmPalastProvider.toInfo(f11VarA1);
            String strH0 = c24.h0(strH, "/");
            String released = info.getReleased();
            String quality = info.getQuality();
            Double rating = info.getRating();
            arrayList.add(new Movie(strH0, str3, null, released, null, null, quality, new Double(rating != null ? rating.doubleValue() : 0.0d), str4, null, null, null, null, null, null, null, false, 130612, null));
        }
        if (str2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(str2.charAt(0));
            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
            strE = sc0.e(str2, 1, "substring(...)", sb);
        } else {
            strE = str2;
        }
        return new Genre(str2, strE, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code duplicated, block: B:87:0x0207  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01801 c01801;
        bx0 bx0Var;
        List list;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        String str;
        String str2;
        String str3;
        Object tvShowsHome;
        List list2;
        List list3;
        c11 c11VarB0;
        String strH;
        c11 c11VarB1;
        String strD0;
        String str4;
        c11 c11VarB2;
        String strConcat;
        Double rating;
        double dDoubleValue;
        f11 f11VarA1;
        ArrayList arrayList2;
        int size2;
        int i2;
        c11 c11VarB3;
        String strH2;
        c11 c11VarB4;
        String strD1;
        String str5;
        c11 c11VarB5;
        String str6;
        String strConcat2;
        Double rating2;
        double dDoubleValue2;
        if (qj0Var instanceof C01801) {
            c01801 = (C01801) qj0Var;
            int i3 = c01801.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01801.label = i3 - Integer.MIN_VALUE;
            } else {
                c01801 = new C01801(qj0Var);
            }
        } else {
            c01801 = new C01801(qj0Var);
        }
        Object home = c01801.result;
        tk0 tk0Var = tk0.R;
        int i4 = c01801.label;
        String str7 = "*";
        String str8 = "https://filmpalast.to";
        String str9 = "src";
        if (i4 == 0) {
            o56.d(home);
            FilmpalastService filmpalastService = service;
            c01801.label = 1;
            home = filmpalastService.getHome(c01801);
            if (home != tk0Var) {
            }
            return tk0Var;
        }
        if (i4 == 1) {
            o56.d(home);
        } else {
            if (i4 == 2) {
                bx0Var = (bx0) c01801.L$0;
                o56.d(home);
                list = (List) home;
                f11VarA0 = bx0Var.a0("div#content article");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj = f11VarA0.get(i);
                    int i5 = i + 1;
                    int i6 = size;
                    c11 c11Var = (c11) obj;
                    f11 f11Var = f11VarA0;
                    c11VarB0 = c11Var.b0("h2 a");
                    if (c11VarB0 != null) {
                        strH = c11VarB0.h("href");
                    } else {
                        strH = null;
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    c11VarB1 = c11Var.b0("h2 a");
                    if (c11VarB1 != null) {
                        strD0 = c11VarB1.d0();
                    } else {
                        strD0 = null;
                    }
                    if (strD0 == null) {
                        str4 = "";
                    } else {
                        str4 = strD0;
                    }
                    c11VarB2 = c11Var.b0("a img");
                    if (c11VarB2 != null) {
                        strConcat = c11VarB2.h(str9);
                    } else {
                        strConcat = null;
                    }
                    if (strConcat == null) {
                        strConcat = "";
                    }
                    String str10 = str9;
                    if (k24.u(strConcat, "/", false)) {
                        strConcat = str8.concat(strConcat);
                    }
                    String str11 = strConcat;
                    FilmPalastProvider filmPalastProvider = INSTANCE;
                    f11 f11VarA2 = c11Var.a0(str7);
                    xv1.e(f11VarA2, "select(...)");
                    FilmPalastProvider$toInfo$2$1 info = filmPalastProvider.toInfo(f11VarA2);
                    String strH0 = c24.h0(strH, "/");
                    String released = info.getReleased();
                    String quality = info.getQuality();
                    rating = info.getRating();
                    if (rating != null) {
                        dDoubleValue = rating.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    arrayList.add(new Movie(strH0, str4, null, released, null, null, quality, new Double(dDoubleValue), str11, null, null, null, null, null, null, null, false, 130612, null));
                    str7 = str7;
                    str8 = str8;
                    f11VarA0 = f11Var;
                    size = i6;
                    i = i5;
                    str9 = str10;
                }
                str = str7;
                str2 = str8;
                str3 = str9;
                FilmpalastService filmpalastService2 = service;
                c01801.L$0 = list;
                c01801.L$1 = arrayList;
                c01801.label = 3;
                tvShowsHome = filmpalastService2.getTvShowsHome(c01801);
                if (tvShowsHome != tk0Var) {
                    list2 = list;
                    home = tvShowsHome;
                    list3 = arrayList;
                }
                return tk0Var;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) c01801.L$1;
            list2 = (List) c01801.L$0;
            o56.d(home);
            str = "*";
            str2 = "https://filmpalast.to";
            str3 = "src";
        }
        f11VarA1 = ((bx0) home).a0("div#content article");
        xv1.e(f11VarA1, "select(...)");
        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        size2 = f11VarA1.size();
        i2 = 0;
        while (i2 < size2) {
            Object obj2 = f11VarA1.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj2;
            c11VarB3 = c11Var2.b0("h2 a");
            if (c11VarB3 != null) {
                strH2 = c11VarB3.h("href");
            } else {
                strH2 = null;
            }
            if (strH2 == null) {
                strH2 = "";
            }
            c11VarB4 = c11Var2.b0("h2 a");
            if (c11VarB4 != null) {
                strD1 = c11VarB4.d0();
            } else {
                strD1 = null;
            }
            if (strD1 == null) {
                str5 = "";
            } else {
                str5 = strD1;
            }
            c11VarB5 = c11Var2.b0("a img");
            f11 f11Var2 = f11VarA1;
            str6 = str3;
            if (c11VarB5 != null) {
                strConcat2 = c11VarB5.h(str6);
            } else {
                strConcat2 = null;
            }
            if (strConcat2 == null) {
                strConcat2 = "";
            }
            str3 = str6;
            if (k24.u(strConcat2, "/", false)) {
                strConcat2 = str2.concat(strConcat2);
            }
            String str12 = strConcat2;
            FilmPalastProvider filmPalastProvider2 = INSTANCE;
            f11 f11VarA3 = c11Var2.a0(str);
            xv1.e(f11VarA3, "select(...)");
            FilmPalastProvider$toInfo$2$1 info2 = filmPalastProvider2.toInfo(f11VarA3);
            String strH1 = c24.h0(strH2, "/");
            String released2 = info2.getReleased();
            String quality2 = info2.getQuality();
            rating2 = info2.getRating();
            if (rating2 != null) {
                dDoubleValue2 = rating2.doubleValue();
            } else {
                dDoubleValue2 = 0.0d;
            }
            arrayList2.add(new TvShow(strH1, str5, null, released2, null, null, quality2, new Double(dDoubleValue2), str12, null, null, null, null, null, null, null, null, false, 261684, null));
            f11VarA1 = f11Var2;
        }
        return jc0.v(new Category("Featured", list2), new Category("Filme", list3), new Category("Serien", arrayList2));
        bx0Var = (bx0) home;
        FilmPalastProvider$getHome$featured$1 filmPalastProvider$getHome$featured$1 = new FilmPalastProvider$getHome$featured$1(bx0Var, null);
        c01801.L$0 = bx0Var;
        c01801.label = 2;
        home = e86.b(filmPalastProvider$getHome$featured$1, c01801);
        if (home != tk0Var) {
            list = (List) home;
            f11VarA0 = bx0Var.a0("div#content article");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj3 = f11VarA0.get(i);
                int i7 = i + 1;
                int i8 = size;
                c11 c11Var3 = (c11) obj3;
                f11 f11Var3 = f11VarA0;
                c11VarB0 = c11Var3.b0("h2 a");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h("href");
                } else {
                    strH = null;
                }
                if (strH == null) {
                    strH = "";
                }
                c11VarB1 = c11Var3.b0("h2 a");
                if (c11VarB1 != null) {
                    strD0 = c11VarB1.d0();
                } else {
                    strD0 = null;
                }
                if (strD0 == null) {
                    str4 = "";
                } else {
                    str4 = strD0;
                }
                c11VarB2 = c11Var3.b0("a img");
                if (c11VarB2 != null) {
                    strConcat = c11VarB2.h(str9);
                } else {
                    strConcat = null;
                }
                if (strConcat == null) {
                    strConcat = "";
                }
                String str13 = str9;
                if (k24.u(strConcat, "/", false)) {
                    strConcat = str8.concat(strConcat);
                }
                String str14 = strConcat;
                FilmPalastProvider filmPalastProvider3 = INSTANCE;
                f11 f11VarA4 = c11Var3.a0(str7);
                xv1.e(f11VarA4, "select(...)");
                FilmPalastProvider$toInfo$2$1 info3 = filmPalastProvider3.toInfo(f11VarA4);
                String strH3 = c24.h0(strH, "/");
                String released3 = info3.getReleased();
                String quality3 = info3.getQuality();
                rating = info3.getRating();
                if (rating != null) {
                    dDoubleValue = rating.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                arrayList.add(new Movie(strH3, str4, null, released3, null, null, quality3, new Double(dDoubleValue), str14, null, null, null, null, null, null, null, false, 130612, null));
                str7 = str7;
                str8 = str8;
                f11VarA0 = f11Var3;
                size = i8;
                i = i7;
                str9 = str13;
            }
            str = str7;
            str2 = str8;
            str3 = str9;
            FilmpalastService filmpalastService3 = service;
            c01801.L$0 = list;
            c01801.L$1 = arrayList;
            c01801.label = 3;
            tvShowsHome = filmpalastService3.getTvShowsHome(c01801);
            if (tvShowsHome != tk0Var) {
                list2 = list;
                home = tvShowsHome;
                list3 = arrayList;
                f11VarA1 = ((bx0) home).a0("div#content article");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj4 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var4 = (c11) obj4;
                    c11VarB3 = c11Var4.b0("h2 a");
                    if (c11VarB3 != null) {
                        strH2 = c11VarB3.h("href");
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        strH2 = "";
                    }
                    c11VarB4 = c11Var4.b0("h2 a");
                    if (c11VarB4 != null) {
                        strD1 = c11VarB4.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 == null) {
                        str5 = "";
                    } else {
                        str5 = strD1;
                    }
                    c11VarB5 = c11Var4.b0("a img");
                    f11 f11Var4 = f11VarA1;
                    str6 = str3;
                    if (c11VarB5 != null) {
                        strConcat2 = c11VarB5.h(str6);
                    } else {
                        strConcat2 = null;
                    }
                    if (strConcat2 == null) {
                        strConcat2 = "";
                    }
                    str3 = str6;
                    if (k24.u(strConcat2, "/", false)) {
                        strConcat2 = str2.concat(strConcat2);
                    }
                    String str15 = strConcat2;
                    FilmPalastProvider filmPalastProvider4 = INSTANCE;
                    f11 f11VarA5 = c11Var4.a0(str);
                    xv1.e(f11VarA5, "select(...)");
                    FilmPalastProvider$toInfo$2$1 info4 = filmPalastProvider4.toInfo(f11VarA5);
                    String strH4 = c24.h0(strH2, "/");
                    String released4 = info4.getReleased();
                    String quality4 = info4.getQuality();
                    rating2 = info4.getRating();
                    if (rating2 != null) {
                        dDoubleValue2 = rating2.doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    arrayList2.add(new TvShow(strH4, str5, null, released4, null, null, quality4, new Double(dDoubleValue2), str15, null, null, null, null, null, null, null, null, false, 261684, null));
                    f11VarA1 = f11Var4;
                }
                return jc0.v(new Category("Featured", list2), new Category("Filme", list3), new Category("Serien", arrayList2));
            }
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

    /* JADX WARN: Code duplicated, block: B:102:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:112:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x020e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0215  */
    /* JADX WARN: Code duplicated, block: B:70:0x0223  */
    /* JADX WARN: Code duplicated, block: B:74:0x023a  */
    /* JADX WARN: Code duplicated, block: B:86:0x026e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0271  */
    /* JADX WARN: Code duplicated, block: B:89:0x0278  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a0  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01811 c01811;
        FilmPalastProvider filmPalastProvider;
        String str2;
        String str3;
        bx0 bx0Var;
        String str4;
        List<People> list;
        List list2;
        List<Genre> list3;
        String str5;
        String str6;
        Double d;
        String strH;
        String strH2;
        Movie movie;
        String banner;
        List<Genre> list4;
        ArrayList arrayList;
        Double d2;
        String str7;
        c11 c11VarB0;
        String str8;
        String strD0;
        Integer runtime;
        String trailer;
        String imdbId;
        Calendar released;
        String overview;
        Double rating;
        People people;
        String image;
        List<People> cast;
        Object next;
        List<Genre> genres;
        String str9 = str;
        if (qj0Var instanceof C01811) {
            c01811 = (C01811) qj0Var;
            int i = c01811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01811.label = i - Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(qj0Var);
            }
        } else {
            c01811 = new C01811(qj0Var);
        }
        C01811 c01812 = c01811;
        Object moviePage = c01812.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01812.label;
        if (i2 == 0) {
            o56.d(moviePage);
            String strF = sc0.f(BASE_URL, "stream/", str9);
            FilmpalastService filmpalastService = service;
            c01812.L$0 = this;
            c01812.L$1 = str9;
            c01812.label = 1;
            moviePage = filmpalastService.getMoviePage(strF, c01812);
            if (moviePage != tk0Var) {
                filmPalastProvider = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            str9 = (String) c01812.L$1;
            filmPalastProvider = (FilmPalastProvider) c01812.L$0;
            o56.d(moviePage);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c01812.L$8;
            List list5 = (List) c01812.L$7;
            list3 = (List) c01812.L$6;
            d = (Double) c01812.L$5;
            str6 = (String) c01812.L$4;
            String str10 = (String) c01812.L$3;
            String str11 = (String) c01812.L$2;
            bx0Var = (bx0) c01812.L$1;
            String str12 = (String) c01812.L$0;
            o56.d(moviePage);
            list2 = list5;
            str5 = str10;
            str3 = str12;
            str4 = str11;
        }
        movie = (Movie) moviePage;
        if (movie != null) {
            banner = movie.getBanner();
        } else {
            banner = null;
        }
        if (movie != null || (genres = movie.getGenres()) == null) {
            list4 = list3;
        } else {
            list4 = genres;
        }
        arrayList = new ArrayList(kc0.B(list, 10));
        for (People people2 : list) {
            if (movie != null || (cast = movie.getCast()) == null) {
                people = null;
            } else {
                Iterator<T> it = cast.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!k24.n(((People) next).getName(), people2.getName()));
                people = (People) next;
            }
            if (people != null) {
                image = people.getImage();
            } else {
                image = null;
            }
            arrayList.add(People.copy$default(people2, null, null, image, null, null, null, null, null, 251, null));
        }
        if (movie != null || (rating = movie.getRating()) == null) {
            d2 = d;
        } else {
            d2 = rating;
        }
        if (movie != null || (overview = movie.getOverview()) == null) {
            str7 = str6;
        } else {
            str7 = overview;
        }
        if (movie != null || (released = movie.getReleased()) == null || (string = String.valueOf(released.get(1))) == null) {
            c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
            if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null) {
                str8 = null;
            } else {
                String string = c24.p0(strD0).toString();
                str8 = string;
            }
        } else {
            str8 = string;
        }
        if (movie != null) {
            runtime = movie.getRuntime();
        } else {
            runtime = null;
        }
        if (movie != null) {
            trailer = movie.getTrailer();
        } else {
            trailer = null;
        }
        if (movie != null) {
            imdbId = movie.getImdbId();
        } else {
            imdbId = null;
        }
        return new Movie(str3, str4, str7, str8, runtime, trailer, null, d2, str5, banner, imdbId, null, list4, list2, arrayList, null, false, 100416, null);
        bx0 bx0Var2 = (bx0) moviePage;
        c11 c11VarB1 = bx0Var2.b0("h2");
        String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
        if (strD1 == null) {
            strD1 = "";
        }
        c11 c11VarB2 = bx0Var2.b0("img.cover2");
        if (c11VarB2 == null || (strH2 = c11VarB2.h("src")) == null) {
            str2 = null;
        } else {
            if (!k24.u(strH2, "http", false)) {
                strH2 = c24.T(BASE_URL, "/").concat(strH2);
            }
            str2 = strH2;
        }
        c11 c11VarB3 = bx0Var2.b0("span[itemprop=description]");
        String strD2 = c11VarB3 != null ? c11VarB3.d0() : null;
        c11 c11VarB4 = bx0Var2.b0("div#star-rate");
        Double dG = (c11VarB4 == null || (strH = c11VarB4.h("data-rating")) == null) ? null : i24.g(strH);
        f11 f11VarA0 = bx0Var2.a0("ul#detail-content-list > li:has(p:matchesOwn(Kategorien, Genre)) a");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            arrayList2.add(new Genre(t00.m(c11Var, "text(...)"), t00.m(c11Var, "text(...)"), null, 4, null));
        }
        f11 f11VarA1 = bx0Var2.a0("ul#detail-content-list > li:has(p:matchesOwn(Regie)) a");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = f11VarA1.get(i4);
            i4++;
            f11 f11Var = f11VarA1;
            c11 c11Var2 = (c11) obj2;
            arrayList3.add(new People(t00.m(c11Var2, "text(...)"), t00.m(c11Var2, "text(...)"), null, null, null, null, null, null, 252, null));
            f11VarA1 = f11Var;
        }
        f11 f11VarA2 = bx0Var2.a0("ul#detail-content-list > li:has(p:matchesOwn(Schauspieler)) a");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = f11VarA2.get(i5);
            i5++;
            f11 f11Var2 = f11VarA2;
            c11 c11Var3 = (c11) obj3;
            arrayList4.add(new People(t00.m(c11Var3, "text(...)"), t00.m(c11Var3, "text(...)"), null, null, null, null, null, null, 252, null));
            f11VarA2 = f11Var2;
        }
        TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
        String language2 = filmPalastProvider.getLanguage();
        c01812.L$0 = str9;
        c01812.L$1 = bx0Var2;
        c01812.L$2 = strD1;
        c01812.L$3 = str2;
        c01812.L$4 = strD2;
        c01812.L$5 = dG;
        c01812.L$6 = arrayList2;
        c01812.L$7 = arrayList3;
        c01812.L$8 = arrayList4;
        c01812.label = 2;
        String str13 = strD1;
        Double d3 = dG;
        Object movie$default = TmdbUtils.getMovie$default(tmdbUtils, str13, null, language2, c01812, 2, null);
        if (movie$default != tk0Var) {
            str3 = str9;
            bx0Var = bx0Var2;
            moviePage = movie$default;
            str4 = str13;
            list = arrayList4;
            list2 = arrayList3;
            list3 = arrayList2;
            str5 = str2;
            str6 = strD2;
            d = d3;
            movie = (Movie) moviePage;
            if (movie != null) {
                banner = movie.getBanner();
            } else {
                banner = null;
            }
            if (movie != null) {
                list4 = list3;
            } else {
                list4 = list3;
            }
            arrayList = new ArrayList(kc0.B(list, 10));
            while (r1.hasNext()) {
                if (movie != null) {
                    people = null;
                } else {
                    people = null;
                }
                if (people != null) {
                    image = people.getImage();
                } else {
                    image = null;
                }
                arrayList.add(People.copy$default(people2, null, null, image, null, null, null, null, null, 251, null));
            }
            if (movie != null) {
                d2 = d;
            } else {
                d2 = d;
            }
            if (movie != null) {
                str7 = str6;
            } else {
                str7 = str6;
            }
            if (movie != null) {
                c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
                if (c11VarB0 != null) {
                }
                str8 = null;
            } else {
                c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
                if (c11VarB0 != null) {
                }
                str8 = null;
            }
            if (movie != null) {
                runtime = movie.getRuntime();
            } else {
                runtime = null;
            }
            if (movie != null) {
                trailer = movie.getTrailer();
            } else {
                trailer = null;
            }
            if (movie != null) {
                imdbId = movie.getImdbId();
            } else {
                imdbId = null;
            }
            return new Movie(str3, str4, str7, str8, runtime, trailer, null, d2, str5, banner, imdbId, null, list4, list2, arrayList, null, false, 100416, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01821 c01821;
        if (qj0Var instanceof C01821) {
            c01821 = (C01821) qj0Var;
            int i2 = c01821.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01821.label = i2 - Integer.MIN_VALUE;
            } else {
                c01821 = new C01821(qj0Var);
            }
        } else {
            c01821 = new C01821(qj0Var);
        }
        Object movies = c01821.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01821.label;
        if (i3 == 0) {
            o56.d(movies);
            FilmpalastService filmpalastService = service;
            c01821.label = 1;
            movies = filmpalastService.getMovies(i, c01821);
            if (movies == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(movies);
        }
        f11 f11VarA0 = ((bx0) movies).a0("div#content article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("h2 a");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                strH = "";
            }
            c11 c11VarB1 = c11Var.b0("h2 a");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str = strD0 == null ? "" : strD0;
            c11 c11VarB2 = c11Var.b0("a img");
            String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
            String strConcat = strH2 != null ? strH2 : "";
            if (k24.u(strConcat, "/", false)) {
                strConcat = "https://filmpalast.to".concat(strConcat);
            }
            String str2 = strConcat;
            FilmPalastProvider filmPalastProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("*");
            xv1.e(f11VarA1, "select(...)");
            FilmPalastProvider$toInfo$2$1 info = filmPalastProvider.toInfo(f11VarA1);
            String strH0 = c24.h0(strH, "/");
            String released = info.getReleased();
            String quality = info.getQuality();
            Double rating = info.getRating();
            arrayList.add(new Movie(strH0, str, null, released, null, null, quality, new Double(rating != null ? rating.doubleValue() : 0.0d), str2, null, null, null, null, null, null, null, false, 130612, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C01831 c01831;
        String strH;
        AppAdapter.Item movie;
        String str2 = str;
        if (qj0Var instanceof C01831) {
            c01831 = (C01831) qj0Var;
            int i2 = c01831.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01831.label = i2 - Integer.MIN_VALUE;
            } else {
                c01831 = new C01831(qj0Var);
            }
        } else {
            c01831 = new C01831(qj0Var);
        }
        Object peoplePage = c01831.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01831.label;
        if (i3 == 0) {
            o56.d(peoplePage);
            String strF = sc0.f(BASE_URL, "/search/title/", str2);
            FilmpalastService filmpalastService = service;
            c01831.L$0 = str2;
            c01831.label = 1;
            peoplePage = filmpalastService.getPeoplePage(strF, c01831);
            if (peoplePage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01831.L$0;
            o56.d(peoplePage);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) peoplePage;
        c11 c11VarB0 = bx0Var.b0("h1");
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        String str4 = strD0 == null ? "" : strD0;
        c11 c11VarB1 = bx0Var.b0("img.cover2");
        if (c11VarB1 == null || (strH = c11VarB1.h("src")) == null) {
            strH = null;
        } else if (!k24.u(strH, "http", false)) {
            strH = c24.T(BASE_URL, "/").concat(strH);
        }
        f11 f11VarA0 = bx0Var.a0("div#content article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB2 = c11Var.b0("h2 a");
            String strH2 = c11VarB2 != null ? c11VarB2.h("href") : null;
            if (strH2 == null) {
                strH2 = "";
            }
            c11 c11VarB3 = c11Var.b0("h2 a");
            String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
            if (strD1 == null) {
                strD1 = "";
            }
            c11 c11VarB4 = c11Var.b0("a img");
            String strH3 = c11VarB4 != null ? c11VarB4.h("src") : null;
            if (strH3 == null) {
                strH3 = "";
            }
            String str5 = strH;
            if (k24.u(strH3, "/", false)) {
                strH3 = "https://filmpalast.to".concat(strH3);
            }
            String str6 = strH3;
            FilmPalastProvider filmPalastProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("*");
            xv1.e(f11VarA1, "select(...)");
            FilmPalastProvider$toInfo$2$1 info = filmPalastProvider.toInfo(f11VarA1);
            Pattern patternCompile = Pattern.compile(".*S\\d+E\\d+.*");
            xv1.e(patternCompile, "compile(...)");
            if (patternCompile.matcher(strD1).matches()) {
                double dDoubleValue = 0.0d;
                String strH0 = c24.h0(strH2, "/");
                String released = info.getReleased();
                String quality = info.getQuality();
                Double rating = info.getRating();
                if (rating != null) {
                    dDoubleValue = rating.doubleValue();
                }
                movie = new TvShow(strH0, strD1, null, released, null, null, quality, new Double(dDoubleValue), str6, null, null, null, null, null, null, null, null, false, 261684, null);
            } else {
                String strH1 = c24.h0(strH2, "/");
                String released2 = info.getReleased();
                String quality2 = info.getQuality();
                Double rating2 = info.getRating();
                movie = new Movie(strH1, strD1, null, released2, null, null, quality2, new Double(rating2 != null ? rating2.doubleValue() : 0.0d), str6, null, null, null, null, null, null, null, false, 130612, null);
            }
            arrayList.add(movie);
            strH = str5;
            f11VarA0 = f11VarA0;
        }
        return new People(str3, str4, strH, null, null, null, null, arrayList, 120, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C01841 c01841;
        String string;
        String strConcat;
        String strH;
        String strH2;
        String strD0;
        if (qj0Var instanceof C01841) {
            c01841 = (C01841) qj0Var;
            int i = c01841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01841.label = i - Integer.MIN_VALUE;
            } else {
                c01841 = new C01841(qj0Var);
            }
        } else {
            c01841 = new C01841(qj0Var);
        }
        Object moviePage = c01841.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01841.label;
        if (i2 == 0) {
            o56.d(moviePage);
            String strF = sc0.f(BASE_URL, "stream/", str);
            FilmpalastService filmpalastService = service;
            c01841.label = 1;
            moviePage = filmpalastService.getMoviePage(strF, c01841);
            if (moviePage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(moviePage);
        }
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = ((bx0) moviePage).a0("ul.currentStreamLinks");
        List listV = jc0.v("bigwarp", "vinovo");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("li.hostBg p.hostName");
            if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
                string = "Unbekannt";
            }
            c11 c11VarB1 = c11Var.b0("a[href]");
            String string2 = null;
            String string3 = (c11VarB1 == null || (strH2 = c11VarB1.h("href")) == null) ? null : c24.p0(strH2).toString();
            if (c11VarB1 == null) {
                c11 c11VarB2 = c11Var.b0("a[data-player-url]");
                if (c11VarB2 != null && (strH = c11VarB2.h("data-player-url")) != null) {
                    string2 = c24.p0(strH).toString();
                }
                string3 = string2;
            }
            if (string3 != null && string3.length() != 0) {
                if (!listV.isEmpty()) {
                    Iterator it = listV.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strConcat = string;
                            break;
                        }
                        String str2 = (String) it.next();
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        if (c24.w(lowerCase, str2, false)) {
                            strConcat = string.concat(" (VLC Only)");
                            break;
                        }
                    }
                } else {
                    strConcat = string;
                    break;
                }
                arrayList.add(new Video.Server((String) c24.a0(string, new String[]{" "}, 0, 6).get(0), strConcat, string3));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0389  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:121:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:129:0x0408  */
    /* JADX WARN: Code duplicated, block: B:135:0x0416  */
    /* JADX WARN: Code duplicated, block: B:143:0x042f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0437  */
    /* JADX WARN: Code duplicated, block: B:150:0x044a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0451  */
    /* JADX WARN: Code duplicated, block: B:153:0x0455  */
    /* JADX WARN: Code duplicated, block: B:154:0x045c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0460  */
    /* JADX WARN: Code duplicated, block: B:159:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x02e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x027e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0288  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x02da  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0349  */
    /* JADX WARN: Code duplicated, block: B:96:0x0374  */
    /* JADX WARN: Code duplicated, block: B:97:0x037b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C01851 c01851;
        FilmPalastProvider filmPalastProvider;
        bx0 bx0Var;
        String strH;
        int i;
        List<Genre> list;
        List<People> list2;
        String str2;
        String str3;
        List list3;
        String str4;
        List list4;
        String str5;
        Double d;
        String strH2;
        TvShow tvShow;
        f11 f11VarA0;
        int size;
        int i2;
        int i3;
        TvShow tvShow2;
        String banner;
        List<Genre> list5;
        ArrayList arrayList;
        Double d2;
        String str6;
        c11 c11VarB0;
        String str7;
        String strD0;
        Integer runtime;
        String trailer;
        Calendar released;
        String overview;
        Double rating;
        People people;
        String image;
        List<People> cast;
        Object next;
        List<Genre> genres;
        Object obj;
        int i4;
        ArrayList arrayList2;
        f11 f11VarA1;
        int size2;
        TvShow tvShow3;
        int i5;
        int i6;
        String poster;
        List<Season> seasons;
        Object next2;
        Object obj2;
        int i7;
        int i8;
        String strH3;
        String str8 = str;
        int iY = hl0.y(2);
        if (qj0Var instanceof C01851) {
            c01851 = (C01851) qj0Var;
            int i9 = c01851.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c01851.label = i9 - Integer.MIN_VALUE;
            } else {
                c01851 = new C01851(qj0Var);
            }
        } else {
            c01851 = new C01851(qj0Var);
        }
        C01851 c01852 = c01851;
        Object tvShow4 = c01852.result;
        tk0 tk0Var = tk0.R;
        int i10 = c01852.label;
        String str9 = "/";
        if (i10 != 0) {
            if (i10 == 1) {
                str8 = (String) c01852.L$1;
                filmPalastProvider = (FilmPalastProvider) c01852.L$0;
                o56.d(tvShow4);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list3 = (List) c01852.L$9;
                list2 = (List) c01852.L$8;
                List list6 = (List) c01852.L$7;
                list = (List) c01852.L$6;
                d = (Double) c01852.L$5;
                str5 = (String) c01852.L$4;
                String str10 = (String) c01852.L$3;
                String str11 = (String) c01852.L$2;
                bx0Var = (bx0) c01852.L$1;
                str2 = (String) c01852.L$0;
                o56.d(tvShow4);
                list4 = list6;
                i = 0;
                str4 = str10;
                str3 = str11;
            }
            tvShow = (TvShow) tvShow4;
            f11VarA0 = bx0Var.a0("div#staffelWrapper div.staffelWrapperLoop");
            xv1.e(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i2 = i;
            i3 = i2;
            while (i3 < size) {
                obj = f11VarA0.get(i3);
                i3++;
                i4 = i2 + 1;
                if (i2 >= 0) {
                    jc0.A();
                    throw null;
                }
                arrayList2 = new ArrayList();
                f11VarA1 = ((c11) obj).a0("ul.staffelEpisodenList li a.getStaffelStream");
                xv1.e(f11VarA1, "select(...)");
                size2 = f11VarA1.size();
                tvShow3 = tvShow;
                i5 = 0;
                i6 = 0;
                while (i5 < size2) {
                    obj2 = f11VarA1.get(i5);
                    i7 = i5 + 1;
                    i8 = i6 + 1;
                    if (i6 >= 0) {
                        jc0.A();
                        throw null;
                    }
                    f11 f11Var = f11VarA1;
                    c11 c11Var = (c11) obj2;
                    String strX = c11Var.X();
                    f11 f11Var2 = f11VarA0;
                    xv1.e(strX, "ownText(...)");
                    String string = c24.p0(strX).toString();
                    strH3 = c11Var.h("href");
                    xv1.c(strH3);
                    if (k24.u(strH3, "//", false)) {
                        strH3 = "https:".concat(strH3);
                    }
                    xv1.c(strH3);
                    arrayList2.add(new Episode(c24.h0(strH3, str9), i8, string, null, null, null, null, null, 248, null));
                    f11VarA1 = f11Var;
                    i5 = i7;
                    i6 = i8;
                    f11VarA0 = f11Var2;
                }
                f11 f11Var3 = f11VarA0;
                String str12 = str9;
                String strM = cd2.m(i4, str2, "_");
                if (tvShow3 != null || (seasons = tvShow3.getSeasons()) == null) {
                    poster = null;
                } else {
                    Iterator<T> it = seasons.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (((Season) next2).getNumber() != i4);
                    Season season = (Season) next2;
                    if (season != null) {
                        poster = season.getPoster();
                    } else {
                        poster = null;
                    }
                }
                list3.add(new Season(strM, i4, null, poster, null, arrayList2, 20, null));
                str9 = str12;
                i2 = i4;
                f11VarA0 = f11Var3;
                tvShow = tvShow3;
            }
            tvShow2 = tvShow;
            if (tvShow2 != null) {
                banner = tvShow2.getBanner();
            } else {
                banner = null;
            }
            if (tvShow2 != null || (genres = tvShow2.getGenres()) == null) {
                list5 = list;
            } else {
                list5 = genres;
            }
            arrayList = new ArrayList(kc0.B(list2, 10));
            for (People people2 : list2) {
                if (tvShow2 != null || (cast = tvShow2.getCast()) == null) {
                    people = null;
                } else {
                    Iterator<T> it2 = cast.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!k24.n(((People) next).getName(), people2.getName()));
                    people = (People) next;
                }
                if (people != null) {
                    image = people.getImage();
                } else {
                    image = null;
                }
                arrayList.add(People.copy$default(people2, null, null, image, null, null, null, null, null, 251, null));
            }
            if (tvShow2 != null || (rating = tvShow2.getRating()) == null) {
                d2 = d;
            } else {
                d2 = rating;
            }
            if (tvShow2 != null || (overview = tvShow2.getOverview()) == null) {
                str6 = str5;
            } else {
                str6 = overview;
            }
            if (tvShow2 != null || (released = tvShow2.getReleased()) == null || (string = String.valueOf(released.get(1))) == null) {
                c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
                if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null) {
                    str7 = null;
                } else {
                    String string2 = c24.p0(strD0).toString();
                    str7 = string2;
                }
            } else {
                str7 = string2;
            }
            if (tvShow2 != null) {
                runtime = tvShow2.getRuntime();
            } else {
                runtime = null;
            }
            if (tvShow2 != null) {
                trailer = tvShow2.getTrailer();
            } else {
                trailer = null;
            }
            return new TvShow(str2, str3, str6, str7, runtime, trailer, null, d2, str4, banner, tvShow2 != null ? tvShow2.getImdbId() : null, null, list3, list5, list4, arrayList, null, false, 198720, null);
        }
        o56.d(tvShow4);
        String strF = sc0.f(BASE_URL, "stream/", str8);
        FilmpalastService filmpalastService = service;
        c01852.L$0 = this;
        c01852.L$1 = str8;
        c01852.label = 1;
        tvShow4 = filmpalastService.getTvShow(strF, c01852);
        if (tvShow4 == tk0Var) {
            return tk0Var;
        }
        filmPalastProvider = this;
        bx0Var = (bx0) tvShow4;
        c11 c11VarB1 = bx0Var.b0("h2");
        String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
        if (strD1 == null) {
            strD1 = "";
        }
        c11 c11VarB2 = bx0Var.b0("img.cover2");
        if (c11VarB2 == null || (strH = c11VarB2.h("src")) == null) {
            strH = null;
        } else if (!k24.u(strH, "http", false)) {
            strH = c24.T(BASE_URL, "/").concat(strH);
        }
        c11 c11VarB3 = bx0Var.b0("span[itemprop=description]");
        String strD2 = c11VarB3 != null ? c11VarB3.d0() : null;
        c11 c11VarB4 = bx0Var.b0("div#star-rate");
        Double dG = (c11VarB4 == null || (strH2 = c11VarB4.h("data-rating")) == null) ? null : i24.g(strH2);
        f11 f11VarA2 = bx0Var.a0("ul#detail-content-list > li:has(p:matchesOwn(Kategorien, Genre)) a");
        xv1.e(f11VarA2, "select(...)");
        FilmPalastProvider filmPalastProvider2 = filmPalastProvider;
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = f11VarA2.get(i11);
            i11++;
            int i12 = size3;
            c11 c11Var2 = (c11) obj3;
            arrayList3.add(new Genre(t00.m(c11Var2, "text(...)"), t00.m(c11Var2, "text(...)"), null, 4, null));
            size3 = i12;
        }
        f11 f11VarA3 = bx0Var.a0("ul#detail-content-list > li:has(p:matchesOwn(Regie)) a");
        xv1.e(f11VarA3, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
        int size4 = f11VarA3.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = f11VarA3.get(i13);
            i13++;
            f11 f11Var4 = f11VarA3;
            c11 c11Var3 = (c11) obj4;
            arrayList4.add(new People(t00.m(c11Var3, "text(...)"), t00.m(c11Var3, "text(...)"), null, null, null, null, null, null, 252, null));
            f11VarA3 = f11Var4;
        }
        f11 f11VarA4 = bx0Var.a0("ul#detail-content-list > li:has(p:matchesOwn(Schauspieler)) a");
        xv1.e(f11VarA4, "select(...)");
        ArrayList arrayList5 = new ArrayList(kc0.B(f11VarA4, 10));
        int size5 = f11VarA4.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj5 = f11VarA4.get(i14);
            i14++;
            f11 f11Var5 = f11VarA4;
            c11 c11Var4 = (c11) obj5;
            arrayList5.add(new People(t00.m(c11Var4, "text(...)"), t00.m(c11Var4, "text(...)"), null, null, null, null, null, null, 252, null));
            f11VarA4 = f11Var5;
        }
        ArrayList arrayList6 = new ArrayList();
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("\\s+S\\d+E\\d+.*", iY);
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strD1).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("\\s+S\\d+.*", iY);
        xv1.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        String string3 = c24.p0(strReplaceAll2).toString();
        TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
        String language2 = filmPalastProvider2.getLanguage();
        c01852.L$0 = str8;
        c01852.L$1 = bx0Var;
        c01852.L$2 = strD1;
        c01852.L$3 = strH;
        c01852.L$4 = strD2;
        c01852.L$5 = dG;
        c01852.L$6 = arrayList3;
        c01852.L$7 = arrayList4;
        c01852.L$8 = arrayList5;
        c01852.L$9 = arrayList6;
        c01852.label = 2;
        String str13 = strH;
        String str14 = strD2;
        Double d3 = dG;
        i = 0;
        Object tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils, string3, null, language2, c01852, 2, null);
        if (tvShow$default == tk0Var) {
            return tk0Var;
        }
        list = arrayList3;
        list2 = arrayList5;
        str2 = str8;
        str3 = strD1;
        tvShow4 = tvShow$default;
        list3 = arrayList6;
        str4 = str13;
        list4 = arrayList4;
        str5 = str14;
        d = d3;
        tvShow = (TvShow) tvShow4;
        f11VarA0 = bx0Var.a0("div#staffelWrapper div.staffelWrapperLoop");
        xv1.e(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i2 = i;
        i3 = i2;
        while (i3 < size) {
            obj = f11VarA0.get(i3);
            i3++;
            i4 = i2 + 1;
            if (i2 >= 0) {
                jc0.A();
                throw null;
            }
            arrayList2 = new ArrayList();
            f11VarA1 = ((c11) obj).a0("ul.staffelEpisodenList li a.getStaffelStream");
            xv1.e(f11VarA1, "select(...)");
            size2 = f11VarA1.size();
            tvShow3 = tvShow;
            i5 = 0;
            i6 = 0;
            while (i5 < size2) {
                obj2 = f11VarA1.get(i5);
                i7 = i5 + 1;
                i8 = i6 + 1;
                if (i6 >= 0) {
                    jc0.A();
                    throw null;
                }
                f11 f11Var6 = f11VarA1;
                c11 c11Var5 = (c11) obj2;
                String strX2 = c11Var5.X();
                f11 f11Var7 = f11VarA0;
                xv1.e(strX2, "ownText(...)");
                String string4 = c24.p0(strX2).toString();
                strH3 = c11Var5.h("href");
                xv1.c(strH3);
                if (k24.u(strH3, "//", false)) {
                    strH3 = "https:".concat(strH3);
                }
                xv1.c(strH3);
                arrayList2.add(new Episode(c24.h0(strH3, str9), i8, string4, null, null, null, null, null, 248, null));
                f11VarA1 = f11Var6;
                i5 = i7;
                i6 = i8;
                f11VarA0 = f11Var7;
            }
            f11 f11Var8 = f11VarA0;
            String str15 = str9;
            String strM2 = cd2.m(i4, str2, "_");
            if (tvShow3 != null) {
                poster = null;
            } else {
                poster = null;
            }
            list3.add(new Season(strM2, i4, null, poster, null, arrayList2, 20, null));
            str9 = str15;
            i2 = i4;
            f11VarA0 = f11Var8;
            tvShow = tvShow3;
        }
        tvShow2 = tvShow;
        if (tvShow2 != null) {
            banner = tvShow2.getBanner();
        } else {
            banner = null;
        }
        if (tvShow2 != null) {
            list5 = list;
        } else {
            list5 = list;
        }
        arrayList = new ArrayList(kc0.B(list2, 10));
        while (r2.hasNext()) {
            if (tvShow2 != null) {
                people = null;
            } else {
                people = null;
            }
            if (people != null) {
                image = people.getImage();
            } else {
                image = null;
            }
            arrayList.add(People.copy$default(people2, null, null, image, null, null, null, null, null, 251, null));
        }
        if (tvShow2 != null) {
            d2 = d;
        } else {
            d2 = d;
        }
        if (tvShow2 != null) {
            str6 = str5;
        } else {
            str6 = str5;
        }
        if (tvShow2 != null) {
            c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
            if (c11VarB0 != null) {
            }
            str7 = null;
        } else {
            c11VarB0 = bx0Var.b0("ul#detail-content-list > li:has(p:matchesOwn(Release)) a");
            if (c11VarB0 != null) {
            }
            str7 = null;
        }
        if (tvShow2 != null) {
            runtime = tvShow2.getRuntime();
        } else {
            runtime = null;
        }
        if (tvShow2 != null) {
            trailer = tvShow2.getTrailer();
        } else {
            trailer = null;
        }
        return new TvShow(str2, str3, str6, str7, runtime, trailer, null, d2, str4, banner, tvShow2 != null ? tvShow2.getImdbId() : null, null, list3, list5, list4, arrayList, null, false, 198720, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01861 c01861;
        if (qj0Var instanceof C01861) {
            c01861 = (C01861) qj0Var;
            int i2 = c01861.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01861.label = i2 - Integer.MIN_VALUE;
            } else {
                c01861 = new C01861(qj0Var);
            }
        } else {
            c01861 = new C01861(qj0Var);
        }
        Object tvShows = c01861.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01861.label;
        if (i3 == 0) {
            o56.d(tvShows);
            FilmpalastService filmpalastService = service;
            c01861.label = 1;
            tvShows = filmpalastService.getTvShows(i, c01861);
            if (tvShows == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(tvShows);
        }
        f11 f11VarA0 = ((bx0) tvShows).a0("div#content article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("h2 a");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                strH = "";
            }
            c11 c11VarB1 = c11Var.b0("h2 a");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str = strD0 == null ? "" : strD0;
            c11 c11VarB2 = c11Var.b0("a img");
            String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
            String strConcat = strH2 != null ? strH2 : "";
            if (k24.u(strConcat, "/", false)) {
                strConcat = "https://filmpalast.to".concat(strConcat);
            }
            String str2 = strConcat;
            FilmPalastProvider filmPalastProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("*");
            xv1.e(f11VarA1, "select(...)");
            FilmPalastProvider$toInfo$2$1 info = filmPalastProvider.toInfo(f11VarA1);
            String strH0 = c24.h0(strH, "/");
            String released = info.getReleased();
            String quality = info.getQuality();
            Double rating = info.getRating();
            arrayList.add(new TvShow(strH0, str, null, released, null, null, quality, new Double(rating != null ? rating.doubleValue() : 0.0d), str2, null, null, null, null, null, null, null, null, false, 261684, null));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C01871 c01871;
        if (qj0Var instanceof C01871) {
            c01871 = (C01871) qj0Var;
            int i = c01871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01871.label = i - Integer.MIN_VALUE;
            } else {
                c01871 = new C01871(qj0Var);
            }
        } else {
            c01871 = new C01871(qj0Var);
        }
        Object redirectLink = c01871.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01871.label;
        if (i2 == 0) {
            o56.d(redirectLink);
            FilmpalastService filmpalastService = service;
            String src = server.getSrc();
            c01871.L$0 = server;
            c01871.label = 1;
            redirectLink = filmpalastService.getRedirectLink(src, c01871);
            if (redirectLink != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(redirectLink);
            return redirectLink;
        }
        server = (Video.Server) c01871.L$0;
        o56.d(redirectLink);
        ul3 ul3Var = ((tl3) redirectLink).a;
        xv1.d(ul3Var, "null cannot be cast to non-null type okhttp3.Response");
        cq1 cq1Var = ul3Var.R.a;
        String strP = xv1.a(server.getName(), "VOE") ? cd2.p("https://voe.sx/e/", c24.u0(cq1Var.b(), '/'), "?") : cq1Var.i;
        Extractor.Companion companion = Extractor.Companion;
        c01871.L$0 = null;
        c01871.label = 2;
        Object objExtract = companion.extract(strP, server, c01871);
        return objExtract == tk0Var ? tk0Var : objExtract;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r1 == r4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (r1 == r4) goto L36;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r36, int r37, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r38) {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FilmPalastProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
