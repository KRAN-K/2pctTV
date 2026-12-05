package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import android.util.Log;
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
import com.streamflixreborn.streamflix.models.flixlatam.DataLinkItem;
import com.streamflixreborn.streamflix.models.flixlatam.Embed;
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
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.ig5;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.o56;
import defpackage.oc0;
import defpackage.og;
import defpackage.p66;
import defpackage.pk1;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.qx1;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.xv1;
import defpackage.yg;
import defpackage.z82;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FlixLatamProvider implements Provider {
    private static final mi3 EPISODE_HASH_REGEX;
    public static final FlixLatamProvider INSTANCE;
    private static final String baseUrl;
    private static final qx1 json;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final FlixLatamService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FlixLatamService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final FlixLatamService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.FlixLatamProvider$FlixLatamService$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                tt2VarA.k = new dz(new File("cacheDir", "okhttpcache"));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2VarE;
                return (FlixLatamService) t00.i(r74VarF, FlixLatamService.class, "create(...)");
            }
        }

        @mg1
        Object getEmbedPage(@qv4 String str, @pk1 Map<String, String> map, qj0<? super bx0> qj0Var);

        @mg1
        Object getPage(@qv4 String str, @mk1("Referer") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ShowDetails {
        private final List<People> cast;
        private final List<Genre> genres;
        private final String overview;
        private final Double rating;
        private final String released;

        public ShowDetails(String str, Double d, String str2, List<Genre> list, List<People> list2) {
            xv1.f(list, "genres");
            xv1.f(list2, "cast");
            this.overview = str;
            this.rating = d;
            this.released = str2;
            this.genres = list;
            this.cast = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowDetails copy$default(ShowDetails showDetails, String str, Double d, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showDetails.overview;
            }
            if ((i & 2) != 0) {
                d = showDetails.rating;
            }
            if ((i & 4) != 0) {
                str2 = showDetails.released;
            }
            if ((i & 8) != 0) {
                list = showDetails.genres;
            }
            if ((i & 16) != 0) {
                list2 = showDetails.cast;
            }
            List list3 = list2;
            String str3 = str2;
            return showDetails.copy(str, d, str3, list, list3);
        }

        public final String component1() {
            return this.overview;
        }

        public final Double component2() {
            return this.rating;
        }

        public final String component3() {
            return this.released;
        }

        public final List<Genre> component4() {
            return this.genres;
        }

        public final List<People> component5() {
            return this.cast;
        }

        public final ShowDetails copy(String str, Double d, String str2, List<Genre> list, List<People> list2) {
            xv1.f(list, "genres");
            xv1.f(list2, "cast");
            return new ShowDetails(str, d, str2, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowDetails)) {
                return false;
            }
            ShowDetails showDetails = (ShowDetails) obj;
            return xv1.a(this.overview, showDetails.overview) && xv1.a(this.rating, showDetails.rating) && xv1.a(this.released, showDetails.released) && xv1.a(this.genres, showDetails.genres) && xv1.a(this.cast, showDetails.cast);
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

        public final Double getRating() {
            return this.rating;
        }

        public final String getReleased() {
            return this.released;
        }

        public int hashCode() {
            String str = this.overview;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Double d = this.rating;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            String str2 = this.released;
            return this.cast.hashCode() + cd2.i(this.genres, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            return "ShowDetails(overview=" + this.overview + ", rating=" + this.rating + ", released=" + this.released + ", genres=" + this.genres + ", cast=" + this.cast + ")";
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {182}, m = "getEpisodesBySeason")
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
            return FlixLatamProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {114}, m = "getGenre")
    public static final class C02061 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02061(qj0<? super C02061> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider$getHome$2", f = "FlixLatamProvider.kt", l = {45}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            try {
                if (i == 0) {
                    o56.d(obj);
                    FlixLatamService flixLatamService = FlixLatamProvider.service;
                    FlixLatamProvider flixLatamProvider = FlixLatamProvider.INSTANCE;
                    String baseUrl = flixLatamProvider.getBaseUrl();
                    String baseUrl2 = flixLatamProvider.getBaseUrl();
                    this.label = 1;
                    obj = flixLatamService.getPage(baseUrl, baseUrl2, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                ArrayList arrayList = new ArrayList();
                f11 f11VarA0 = ((bx0) obj).a0(".items");
                xv1.c(f11VarA0);
                int size = f11VarA0.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = f11VarA0.get(i2);
                    i2++;
                    c11 c11Var = (c11) obj2;
                    c11 c11VarB0 = c11Var.b0("header h2");
                    String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
                    if (strD0 != null) {
                        FlixLatamProvider flixLatamProvider2 = FlixLatamProvider.INSTANCE;
                        f11 f11VarA1 = c11Var.a0("article");
                        xv1.e(f11VarA1, "select(...)");
                        List shows = flixLatamProvider2.parseShows(f11VarA1);
                        if (!shows.isEmpty()) {
                            arrayList.add(new Category(strD0, shows));
                        }
                    }
                }
                return arrayList;
            } catch (Exception e) {
                sc0.r("Error en getHome: ", e.getMessage(), "FlixLatamProvider");
                return j21.R;
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {126}, m = "getMovie")
    public static final class C02071 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02071(qj0<? super C02071> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {92}, m = "getMovies")
    public static final class C02081 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02081(qj0<? super C02081> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {221, 234}, m = "getServers")
    public static final class C02091 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02091(qj0<? super C02091> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {149}, m = "getTvShow")
    public static final class C02101 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02101(qj0<? super C02101> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {103}, m = "getTvShows")
    public static final class C02111 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02111(qj0<? super C02111> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$processIframe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {275}, m = "processIframe")
    public static final class C02121 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02121(qj0<? super C02121> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.processIframe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FlixLatamProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FlixLatamProvider", f = "FlixLatamProvider.kt", l = {81}, m = "search")
    public static final class C02131 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02131(qj0<? super C02131> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlixLatamProvider.this.search(null, 0, this);
        }
    }

    static {
        FlixLatamProvider flixLatamProvider = new FlixLatamProvider();
        INSTANCE = flixLatamProvider;
        name = "FlixLatam";
        baseUrl = "https://flixlatam.com";
        language = TranslateLanguage.SPANISH;
        logo = "https://images2.imgbox.com/94/59/1ClPdx5Z_o.jpg";
        service = FlixLatamService.Companion.build(flixLatamProvider.getBaseUrl());
        json = ig5.a(FlixLatamProvider$json$1.INSTANCE);
        EPISODE_HASH_REGEX = new mi3("#s(\\d+)-e(\\d+)$");
    }

    private FlixLatamProvider() {
    }

    private final String decodeBase64Link(String str) {
        int i;
        int iH;
        try {
            List listA0 = c24.a0(str, new String[]{"."}, 0, 6);
            if (listA0.size() != 3) {
                return null;
            }
            String str2 = (String) listA0.get(1);
            int length = str2.length() % 4;
            if (length != 0) {
                str2 = str2 + k24.p(4 - length, "=");
            }
            byte[] bArrDecode = Base64.decode(str2, 0);
            xv1.e(bArrDecode, "decode(...)");
            String str3 = new String(bArrDecode, u80.a);
            int iH2 = c24.H(str3, "\"link\":\"", 0, false, 6);
            if (iH2 != -1 && (iH = c24.H(str3, "\"", (i = iH2 + 8), false, 4)) != -1) {
                String strSubstring = str3.substring(i, iH);
                xv1.e(strSubstring, "substring(...)");
                return strSubstring;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String decryptAES(String str, byte[] bArr) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.c(bArrDecode);
            byte[] bArrS = yg.s(0, bArrDecode, 16);
            byte[] bArrS2 = yg.s(16, bArrDecode, bArrDecode.length);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArrS));
            byte[] bArrDoFinal = cipher.doFinal(bArrS2);
            xv1.e(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, u80.a);
        } catch (Exception unused) {
            return null;
        }
    }

    private final String getBackgroundImage(String str) {
        String strF0 = c24.f0(str, "url(", str);
        return c24.i0(strF0, ")", strF0);
    }

    private final String getId(String str) {
        return c24.q0(c24.f0(str, getBaseUrl(), str), '/');
    }

    private final ShowDetails parseShowDetails(bx0 bx0Var) {
        String strD0;
        Double dG;
        String strH;
        String id;
        c11 c11VarB0 = bx0Var.b0(".wp-content p, .sbox .wp-content p");
        String strD1 = c11VarB0 != null ? c11VarB0.d0() : null;
        c11 c11VarB1 = bx0Var.b0(".rating-value, .srating [itemprop=ratingValue]");
        if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
            c11 c11VarB2 = bx0Var.b0(".rating-value, .srating .rating-value");
            strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
        }
        if (strD0 != null) {
            String strI0 = c24.i0(strD0, "/", strD0);
            Pattern patternCompile = Pattern.compile("[^0-9.]");
            xv1.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(strI0).replaceAll("");
            xv1.e(strReplaceAll, "replaceAll(...)");
            dG = i24.g(strReplaceAll);
        } else {
            dG = null;
        }
        c11 c11VarB3 = bx0Var.b0(".sheader .extra span.date, .extra span.date");
        String strD2 = c11VarB3 != null ? c11VarB3.d0() : null;
        f11 f11VarA0 = bx0Var.a0(".sgeneros a");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            FlixLatamProvider flixLatamProvider = INSTANCE;
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            String id2 = flixLatamProvider.getId(strH2);
            String strD3 = c11Var.d0();
            xv1.e(strD3, "text(...)");
            arrayList.add(new Genre(id2, strD3, null, 4, null));
        }
        f11 f11VarA1 = bx0Var.a0("#cast .persons .person");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = f11VarA1.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj2;
            c11 c11VarB4 = c11Var2.b0("a");
            String str = (c11VarB4 == null || (strH = c11VarB4.h("href")) == null || (id = INSTANCE.getId(strH)) == null) ? "" : id;
            c11 c11VarB5 = c11Var2.b0(".name a");
            String strD4 = c11VarB5 != null ? c11VarB5.d0() : null;
            String str2 = strD4 == null ? "" : strD4;
            c11 c11VarB6 = c11Var2.b0(".img img");
            arrayList2.add(new People(str, str2, c11VarB6 != null ? c11VarB6.h("src") : null, null, null, null, null, null, 248, null));
        }
        return new ShowDetails(strD1, dG, strD2, arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[PHI: r5
  0x0035: PHI (r5v13 java.lang.String) = (r5v6 java.lang.String), (r5v10 java.lang.String), (r5v19 java.lang.String) binds: [B:18:0x0045, B:23:0x0055, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    public final List<Show> parseShows(List<? extends c11> list) {
        String strD0;
        String str;
        c11 c11VarB0;
        String str2;
        String id;
        c11 c11VarB1;
        String strC;
        String strConcat;
        Object tvShow;
        String strD1;
        b92 b92VarA;
        String strH;
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            c11 c11VarB2 = c11Var.b0("a");
            Object obj = null;
            if (c11VarB2 != null) {
                String strH2 = c11VarB2.h("href");
                c11 c11VarB3 = c11Var.b0("h3");
                if (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) {
                    c11 c11VarB4 = c11Var.b0(".data h2, h2");
                    strD0 = c11VarB4 != null ? c11VarB4.d0() : null;
                    if (strD0 != null) {
                        str = strD0;
                        c11VarB0 = c11Var.b0("img");
                        if (c11VarB0 != null) {
                            strH = c11VarB0.h("data-src");
                            if (strH.length() == 0) {
                                strH = c11VarB0.h("src");
                            }
                            str2 = strH;
                        } else {
                            str2 = null;
                        }
                        FlixLatamProvider flixLatamProvider = INSTANCE;
                        xv1.c(strH2);
                        id = flixLatamProvider.getId(strH2);
                        c11VarB1 = c11Var.b0(".data span, span.year");
                        if (c11VarB1 != null || (strD1 = c11VarB1.d0()) == null || (b92VarA = b56.a(t00.x("(19|20)\\d{2}", "compile(...)", strD1, "matcher(...)"), 0, strD1)) == null) {
                            strC = null;
                        } else {
                            strC = b92VarA.c();
                        }
                        if (strC != null) {
                            strConcat = strC.concat("-01-01");
                        } else {
                            strConcat = null;
                        }
                        if (c24.w(strH2, "/pelicula/", false)) {
                            tvShow = new Movie(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130804, null);
                        } else if (!c24.w(strH2, "/serie/", false) || c24.w(strH2, "/series/", false) || c24.w(strH2, "/anime/", false)) {
                            tvShow = new TvShow(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261876, null);
                        }
                        obj = tvShow;
                    } else {
                        c11 c11VarB5 = c11Var.b0(".title");
                        strD0 = c11VarB5 != null ? c11VarB5.d0() : null;
                        if (strD0 != null) {
                            str = strD0;
                            c11VarB0 = c11Var.b0("img");
                            if (c11VarB0 != null) {
                                strH = c11VarB0.h("data-src");
                                if (strH.length() == 0) {
                                    strH = c11VarB0.h("src");
                                }
                                str2 = strH;
                            } else {
                                str2 = null;
                            }
                            FlixLatamProvider flixLatamProvider2 = INSTANCE;
                            xv1.c(strH2);
                            id = flixLatamProvider2.getId(strH2);
                            c11VarB1 = c11Var.b0(".data span, span.year");
                            if (c11VarB1 != null) {
                                strC = null;
                            } else {
                                strC = null;
                            }
                            if (strC != null) {
                                strConcat = strC.concat("-01-01");
                            } else {
                                strConcat = null;
                            }
                            if (c24.w(strH2, "/pelicula/", false)) {
                                tvShow = new Movie(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130804, null);
                            } else {
                                if (!c24.w(strH2, "/serie/", false)) {
                                }
                                tvShow = new TvShow(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261876, null);
                            }
                            obj = tvShow;
                        }
                    }
                } else {
                    str = strD0;
                    c11VarB0 = c11Var.b0("img");
                    if (c11VarB0 != null) {
                        strH = c11VarB0.h("data-src");
                        if (strH.length() == 0) {
                            strH = c11VarB0.h("src");
                        }
                        str2 = strH;
                    } else {
                        str2 = null;
                    }
                    FlixLatamProvider flixLatamProvider3 = INSTANCE;
                    xv1.c(strH2);
                    id = flixLatamProvider3.getId(strH2);
                    c11VarB1 = c11Var.b0(".data span, span.year");
                    if (c11VarB1 != null) {
                        strC = null;
                    } else {
                        strC = null;
                    }
                    if (strC != null) {
                        strConcat = strC.concat("-01-01");
                    } else {
                        strConcat = null;
                    }
                    if (c24.w(strH2, "/pelicula/", false)) {
                        tvShow = new Movie(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130804, null);
                    } else {
                        if (!c24.w(strH2, "/serie/", false)) {
                        }
                        tvShow = new TvShow(id, str, null, strConcat, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261876, null);
                    }
                    obj = tvShow;
                }
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:139:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x0430 A[Catch: Exception -> 0x044b, TryCatch #5 {Exception -> 0x044b, blocks: (B:131:0x03cb, B:133:0x03d3, B:135:0x03d9, B:140:0x03e9, B:142:0x03ef, B:146:0x03fa, B:155:0x041d, B:157:0x0430, B:149:0x0401, B:150:0x0405, B:152:0x040b, B:127:0x03a8, B:129:0x03ae, B:160:0x0444), top: B:215:0x03cb }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0549  */
    /* JADX WARN: Code duplicated, block: B:229:0x0433 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    /* JADX WARN: Code duplicated, block: B:90:0x026b A[Catch: Exception -> 0x019a, TryCatch #6 {Exception -> 0x019a, blocks: (B:57:0x018d, B:59:0x0195, B:65:0x01a2, B:67:0x01b9, B:70:0x01ca, B:71:0x01e9, B:73:0x01ef, B:74:0x0202, B:76:0x0208, B:98:0x02d3, B:79:0x0223, B:81:0x0230, B:83:0x0249, B:90:0x026b, B:92:0x0275, B:94:0x02a2, B:87:0x025c, B:100:0x02e0, B:101:0x02ed), top: B:217:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0275 A[Catch: Exception -> 0x019a, TryCatch #6 {Exception -> 0x019a, blocks: (B:57:0x018d, B:59:0x0195, B:65:0x01a2, B:67:0x01b9, B:70:0x01ca, B:71:0x01e9, B:73:0x01ef, B:74:0x0202, B:76:0x0208, B:98:0x02d3, B:79:0x0223, B:81:0x0230, B:83:0x0249, B:90:0x026b, B:92:0x0275, B:94:0x02a2, B:87:0x025c, B:100:0x02e0, B:101:0x02ed), top: B:217:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:95:0x02cb  */
    public final Object processIframe(String str, qj0<? super List<Video.Server>> qj0Var) {
        C02121 c02121;
        FlixLatamProvider flixLatamProvider;
        String str2;
        List list;
        String message;
        byte[] bArrSolvePoW;
        String str3;
        String strH;
        int i;
        Video.Server server;
        String str4;
        String string;
        c11 c11VarB0;
        String string2;
        String strD0;
        DataLinkItem dataLinkItem;
        Iterator it;
        Embed embed;
        String str5;
        String strDecryptAES;
        Video.Server server2;
        Video.Server server3;
        String servername;
        String str6;
        String str7 = str;
        String str8 = "http";
        String str9 = "/";
        if (qj0Var instanceof C02121) {
            c02121 = (C02121) qj0Var;
            int i2 = c02121.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02121.label = i2 - Integer.MIN_VALUE;
            } else {
                c02121 = new C02121(qj0Var);
            }
        } else {
            c02121 = new C02121(qj0Var);
        }
        Object obj = c02121.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02121.label;
        if (i3 == 0) {
            o56.d(obj);
            ArrayList arrayList = new ArrayList();
            try {
                FlixLatamService flixLatamService = service;
                Map<String, String> mapD = q82.d(new qw2("Referer", getBaseUrl()));
                c02121.L$0 = this;
                c02121.L$1 = str7;
                c02121.L$2 = arrayList;
                c02121.label = 1;
                Object embedPage = flixLatamService.getEmbedPage(str7, mapD, c02121);
                if (embedPage == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
                str2 = str7;
                list = arrayList;
                obj = embedPage;
            } catch (Exception e) {
                e = e;
                c24.n0(30, str7);
                message = e.getMessage();
                if (message != null) {
                    c24.m0(200, message);
                }
                return j21.R;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c02121.L$2;
            str2 = (String) c02121.L$1;
            flixLatamProvider = (FlixLatamProvider) c02121.L$0;
            try {
                o56.d(obj);
            } catch (Exception e2) {
                e = e2;
                str7 = str2;
                c24.n0(30, str7);
                message = e.getMessage();
                if (message != null) {
                    c24.m0(200, message);
                }
                return j21.R;
            }
        }
        bx0 bx0Var = (bx0) obj;
        String strV = bx0Var.V();
        try {
            Pattern patternCompile = Pattern.compile("const\\s+LINK_CHALLENGE\\s*=\\s*'([^']+)';");
            xv1.e(patternCompile, "compile(...)");
            xv1.c(strV);
            Matcher matcher = patternCompile.matcher(strV);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA = b56.a(matcher, 0, strV);
            String str10 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
            Pattern patternCompile2 = Pattern.compile("const\\s+LINK_SALT\\s*=\\s*'([^']+)';");
            xv1.e(patternCompile2, "compile(...)");
            Matcher matcher2 = patternCompile2.matcher(strV);
            xv1.e(matcher2, "matcher(...)");
            b92 b92VarA2 = b56.a(matcher2, 0, strV);
            String str11 = b92VarA2 != null ? (String) ((z82) b92VarA2.a()).get(1) : null;
            if (str10 == null || str11 == null) {
                bArrSolvePoW = null;
            } else {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = str10.concat(str11).getBytes(u80.a);
                xv1.e(bytes, "getBytes(...)");
                bArrSolvePoW = messageDigest.digest(bytes);
            }
        } catch (Exception unused) {
        }
        if (bArrSolvePoW == null) {
            try {
                Pattern patternCompile3 = Pattern.compile("const\\s+POW_CHALLENGE\\s*=\\s*'([^']+)';");
                xv1.e(patternCompile3, "compile(...)");
                xv1.c(strV);
                Matcher matcher3 = patternCompile3.matcher(strV);
                xv1.e(matcher3, "matcher(...)");
                b92 b92VarA3 = b56.a(matcher3, 0, strV);
                String str12 = b92VarA3 != null ? (String) ((z82) b92VarA3.a()).get(1) : null;
                Pattern patternCompile4 = Pattern.compile("const\\s+POW_DIFFICULTY\\s*=\\s*(\\d+);");
                xv1.e(patternCompile4, "compile(...)");
                Matcher matcher4 = patternCompile4.matcher(strV);
                xv1.e(matcher4, "matcher(...)");
                b92 b92VarA4 = b56.a(matcher4, 0, strV);
                Integer numK = (b92VarA4 == null || (str6 = (String) ((z82) b92VarA4.a()).get(1)) == null) ? null : j24.k(str6);
                Pattern patternCompile5 = Pattern.compile("const\\s+POW_SALT\\s*=\\s*'([^']+)';");
                xv1.e(patternCompile5, "compile(...)");
                Matcher matcher5 = patternCompile5.matcher(strV);
                xv1.e(matcher5, "matcher(...)");
                b92 b92VarA5 = b56.a(matcher5, 0, strV);
                String str13 = b92VarA5 != null ? (String) ((z82) b92VarA5.a()).get(1) : null;
                if (str12 != null && numK != null && str13 != null) {
                    bArrSolvePoW = flixLatamProvider.solvePoW(str12, numK.intValue(), str13);
                }
            } catch (Exception unused2) {
            }
        }
        try {
            c11 c11VarB1 = bx0Var.b0("script:containsData(dataLink)");
            String strR = c11VarB1 != null ? c11VarB1.R() : null;
            if (strR == null) {
                strR = "";
            }
            Pattern patternCompile6 = Pattern.compile("dataLink\\s*=\\s*(\\[.+?\\]);");
            xv1.e(patternCompile6, "compile(...)");
            Matcher matcher6 = patternCompile6.matcher(strR);
            xv1.e(matcher6, "matcher(...)");
            b92 b92VarA6 = b56.a(matcher6, 0, strR);
            String str14 = b92VarA6 != null ? (String) ((z82) b92VarA6.a()).get(1) : null;
            if (str14 != null) {
                qx1 qx1Var = json;
                qx1Var.getClass();
                Iterable iterable = (Iterable) qx1Var.a(new og(DataLinkItem.Companion.serializer()), str14);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    DataLinkItem dataLinkItem2 = (DataLinkItem) it2.next();
                    List<Embed> sortedEmbeds = dataLinkItem2.getSortedEmbeds();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = sortedEmbeds.iterator();
                    while (it3.hasNext()) {
                        Embed embed2 = (Embed) it3.next();
                        Iterator it4 = it2;
                        if (k24.n(embed2.getServername(), "download")) {
                            dataLinkItem = dataLinkItem2;
                            bArrSolvePoW = bArrSolvePoW;
                            it = it3;
                            server3 = null;
                        } else {
                            dataLinkItem = dataLinkItem2;
                            if (c24.w(embed2.getLink(), ".", false)) {
                                it = it3;
                                embed = embed2;
                                if (c24.a0(embed2.getLink(), new String[]{"."}, 0, 6).size() == 3) {
                                    strDecryptAES = INSTANCE.decodeBase64Link(embed.getLink());
                                }
                                str5 = strDecryptAES;
                                if (str5 != null) {
                                    servername = embed.getServername();
                                    if (servername.length() > 0) {
                                        StringBuilder sb = new StringBuilder();
                                        char cCharAt = servername.charAt(0);
                                        Locale locale = Locale.ROOT;
                                        xv1.e(locale, "ROOT");
                                        sb.append((Object) p66.f(cCharAt, locale));
                                        String strSubstring = servername.substring(1);
                                        xv1.e(strSubstring, "substring(...)");
                                        sb.append(strSubstring);
                                        servername = sb.toString();
                                    }
                                    server2 = new Video.Server(str5, servername + " [" + dataLinkItem.getVideo_language() + "]", null, 4, null);
                                } else {
                                    bArrSolvePoW = bArrSolvePoW;
                                    server2 = null;
                                }
                                server3 = server2;
                            } else {
                                it = it3;
                                embed = embed2;
                            }
                            if (bArrSolvePoW != null) {
                                strDecryptAES = INSTANCE.decryptAES(embed.getLink(), bArrSolvePoW);
                                str5 = strDecryptAES;
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                servername = embed.getServername();
                                if (servername.length() > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    char cCharAt2 = servername.charAt(0);
                                    Locale locale2 = Locale.ROOT;
                                    xv1.e(locale2, "ROOT");
                                    sb2.append((Object) p66.f(cCharAt2, locale2));
                                    String strSubstring2 = servername.substring(1);
                                    xv1.e(strSubstring2, "substring(...)");
                                    sb2.append(strSubstring2);
                                    servername = sb2.toString();
                                }
                                server2 = new Video.Server(str5, servername + " [" + dataLinkItem.getVideo_language() + "]", null, 4, null);
                            } else {
                                bArrSolvePoW = bArrSolvePoW;
                                server2 = null;
                            }
                            server3 = server2;
                        }
                        if (server3 != null) {
                            arrayList3.add(server3);
                        }
                        it2 = it4;
                        dataLinkItem2 = dataLinkItem;
                        it3 = it;
                        bArrSolvePoW = bArrSolvePoW;
                    }
                    oc0.F(arrayList3, arrayList2);
                    it2 = it2;
                    bArrSolvePoW = bArrSolvePoW;
                }
                list.addAll(arrayList2);
            }
        } catch (Exception e3) {
            String message2 = e3.getMessage();
            if (message2 != null) {
                c24.m0(160, message2);
            }
        }
        try {
            f11 f11VarA0 = bx0Var.a0(".ODDIV .OD_1 li[onclick]");
            xv1.c(f11VarA0);
            ArrayList arrayList4 = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = f11VarA0.get(i4);
                int i5 = i4 + 1;
                c11 c11Var = (c11) obj2;
                String strH2 = c11Var.h("onclick");
                Pattern patternCompile7 = Pattern.compile("go_to_playerVast\\(\\s*'([^']+)'");
                xv1.e(patternCompile7, "compile(...)");
                xv1.c(strH2);
                Matcher matcher7 = patternCompile7.matcher(strH2);
                xv1.e(matcher7, "matcher(...)");
                int i6 = size;
                b92 b92VarA7 = b56.a(matcher7, 0, strH2);
                if (b92VarA7 == null || (str4 = (String) ic0.W(1, b92VarA7.a())) == null || (string = c24.p0(str4).toString()) == null) {
                    str8 = str8;
                    str3 = str9;
                    f11VarA0 = f11VarA0;
                    i = i5;
                } else {
                    try {
                        if (k24.u(string, "//", false)) {
                            string = "https:" + string;
                            str3 = str9;
                        } else {
                            str3 = str9;
                            try {
                                if (k24.u(string, str3, false)) {
                                    string = INSTANCE.getBaseUrl() + string;
                                } else {
                                    f11VarA0 = f11VarA0;
                                    str8 = str8;
                                    if (k24.u(string, str8, false)) {
                                        i = i5;
                                    } else {
                                        i = i5;
                                        string = INSTANCE.getBaseUrl() + str3 + string;
                                    }
                                }
                                c11VarB0 = c11Var.b0("span");
                                if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null || (string2 = c24.p0(strD0).toString()) == null) {
                                    string2 = "Opción";
                                }
                                if (c24.w(string2, "download", true) && !c24.w(string2, "1fichier", true)) {
                                    if (list == null || !list.isEmpty()) {
                                        Iterator it5 = list.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                if (xv1.a(((Video.Server) it5.next()).getId(), string)) {
                                                }
                                            }
                                        }
                                    }
                                    server = new Video.Server(string, string2, null, 4, null);
                                }
                                if (server != null) {
                                    arrayList4.add(server);
                                }
                                i4 = i;
                                f11VarA0 = f11VarA0;
                                size = i6;
                                str9 = str3;
                                str8 = str8;
                            } catch (Exception unused3) {
                                str8 = str8;
                            }
                        }
                        c11VarB0 = c11Var.b0("span");
                        if (c11VarB0 != null) {
                            string2 = "Opción";
                        } else {
                            string2 = "Opción";
                        }
                        if (c24.w(string2, "download", true)) {
                        }
                        if (server != null) {
                            arrayList4.add(server);
                        }
                        i4 = i;
                        f11VarA0 = f11VarA0;
                        size = i6;
                        str9 = str3;
                        str8 = str8;
                    } catch (Exception unused4) {
                    }
                    i = i5;
                }
                server = null;
                if (server != null) {
                    arrayList4.add(server);
                }
                i4 = i;
                f11VarA0 = f11VarA0;
                size = i6;
                str9 = str3;
                str8 = str8;
            }
            str8 = str8;
            str3 = str9;
            list.addAll(arrayList4);
        } catch (Exception unused5) {
            str8 = str8;
            str3 = str9;
        }
        try {
            c11 c11VarB2 = bx0Var.b0("iframe");
            if (c11VarB2 != null && (strH = c11VarB2.h("src")) != null) {
                String str15 = strH.length() > 0 ? strH : null;
                if (str15 != null) {
                    if (k24.u(str15, "//", false)) {
                        str15 = "https:" + str15;
                    } else if (k24.u(str15, str3, false)) {
                        str15 = INSTANCE.getBaseUrl() + str15;
                    } else if (!k24.u(str15, str8, false)) {
                        str15 = INSTANCE.getBaseUrl() + str3 + str15;
                    }
                    String strF0 = c24.f0(str15, "//", str15);
                    String strQ = k24.q(c24.i0(strF0, str3, strF0), "www.", "", false);
                    String strI0 = c24.i0(strQ, ".", strQ);
                    if (strI0.length() > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        String strValueOf = String.valueOf(strI0.charAt(0));
                        xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        xv1.e(upperCase, "toUpperCase(...)");
                        sb3.append((Object) upperCase);
                        String strSubstring3 = strI0.substring(1);
                        xv1.e(strSubstring3, "substring(...)");
                        sb3.append(strSubstring3);
                        strI0 = sb3.toString();
                    }
                    String str16 = strI0;
                    if (list == null || !list.isEmpty()) {
                        Iterator it6 = list.iterator();
                        while (it6.hasNext()) {
                            if (xv1.a(((Video.Server) it6.next()).getId(), str15)) {
                            }
                        }
                    }
                    list.add(new Video.Server(str15, str16, null, 4, null));
                }
            }
        } catch (Exception unused6) {
        }
        return list;
    }

    private final byte[] solvePoW(String str, int i, String str2) throws NoSuchAlgorithmException {
        String strP = k24.p(i, "0");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        int i2 = 0;
        while (true) {
            Charset charset = u80.a;
            byte[] bytes = (str + i2).getBytes(charset);
            xv1.e(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            xv1.c(bArrDigest);
            if (k24.u(yg.x(bArrDigest, FlixLatamProvider$solvePoW$hashStr$1.INSTANCE), strP, false)) {
                byte[] bytes2 = (str + i2 + str2).getBytes(charset);
                xv1.e(bytes2, "getBytes(...)");
                byte[] bArrDigest2 = messageDigest.digest(bytes2);
                xv1.e(bArrDigest2, "digest(...)");
                return bArrDigest2;
            }
            i2++;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        FlixLatamProvider flixLatamProvider;
        String str2;
        Object obj;
        Episode episode;
        Integer numK;
        String strD0;
        String string;
        String str3;
        String string2;
        String strReplaceAll;
        String strD1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                flixLatamProvider = this;
            } else {
                flixLatamProvider = this;
                anonymousClass1 = flixLatamProvider.new AnonymousClass1(qj0Var);
            }
        } else {
            flixLatamProvider = this;
            anonymousClass1 = flixLatamProvider.new AnonymousClass1(qj0Var);
        }
        Object obj2 = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        j21 j21Var = j21.R;
        try {
            if (i2 == 0) {
                o56.d(obj2);
                List listZ = c24.Z(str, new char[]{'|'}, 6);
                String strI0 = (String) listZ.get(0);
                String str4 = (String) listZ.get(1);
                if (c24.w(strI0, "/temporada/", false)) {
                    strI0 = c24.i0(strI0, "/temporada/", strI0);
                }
                String str5 = flixLatamProvider.getBaseUrl() + "/" + strI0 + "/";
                FlixLatamService flixLatamService = service;
                String baseUrl2 = flixLatamProvider.getBaseUrl();
                anonymousClass1.L$0 = str4;
                anonymousClass1.label = 1;
                Object page = flixLatamService.getPage(str5, baseUrl2, anonymousClass1);
                if (page == tk0Var) {
                    return tk0Var;
                }
                str2 = str4;
                obj2 = page;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) anonymousClass1.L$0;
                o56.d(obj2);
            }
            f11 f11VarA0 = ((bx0) obj2).a0("#seasons .se-c");
            xv1.e(f11VarA0, "select(...)");
            int size = f11VarA0.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i3);
                i3++;
                c11 c11VarB0 = ((c11) obj).b0(".se-q span.se-t");
                if (c11VarB0 == null || (strD1 = c11VarB0.d0()) == null || (string2 = c24.p0(strD1).toString()) == null) {
                    string2 = "";
                }
                if (string2.equals(str2)) {
                    break;
                }
                Pattern patternCompile = Pattern.compile("[^0-9]");
                xv1.e(patternCompile, "compile(...)");
                strReplaceAll = patternCompile.matcher(string2).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
            } while (!strReplaceAll.equals(str2));
            c11 c11Var = (c11) obj;
            if (c11Var == null) {
                return j21Var;
            }
            f11 f11VarA1 = c11Var.a0(".se-a ul.episodios li");
            xv1.e(f11VarA1, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size2 = f11VarA1.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = f11VarA1.get(i4);
                i4++;
                c11 c11Var2 = (c11) obj3;
                c11 c11VarB1 = c11Var2.b0(".episodiotitle a");
                if (c11VarB1 == null) {
                    episode = null;
                } else {
                    String strH = c11VarB1.h("href");
                    mi3 mi3Var = EPISODE_HASH_REGEX;
                    xv1.c(strH);
                    b92 b92VarB = mi3Var.b(strH);
                    if (b92VarB != null) {
                        strH = c24.s0(c24.i0(strH, "#", strH), '/') + "/temporada/" + ((z82) b92VarB.a()).get(1) + "/capitulo/" + ((z82) b92VarB.a()).get(2);
                    }
                    c11 c11VarB2 = c11Var2.b0(".imagen img");
                    String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                    String strD2 = c11VarB1.d0();
                    c11 c11VarB3 = c11Var2.b0(".numerando");
                    String string3 = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null || (string = c24.p0(strD0).toString()) == null || (str3 = (String) ic0.W(1, c24.a0(string, new String[]{"-"}, 0, 6))) == null) ? null : c24.p0(str3).toString();
                    FlixLatamProvider flixLatamProvider2 = INSTANCE;
                    xv1.c(strH);
                    episode = new Episode(flixLatamProvider2.getId(strH), (string3 == null || (numK = j24.k(string3)) == null) ? 0 : numK.intValue(), strD2, null, strH2, null, null, null, 232, null);
                }
                if (episode != null) {
                    arrayList.add(episode);
                }
            }
            return arrayList;
        } catch (Exception e) {
            Log.e("FlixLatamProvider", "Error en getEpisodesBySeason: " + e.getMessage(), e);
            return j21Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02061 c02061;
        String strE;
        String str2;
        FlixLatamProvider flixLatamProvider;
        String string;
        String strD0;
        String str3 = str;
        if (qj0Var instanceof C02061) {
            c02061 = (C02061) qj0Var;
            int i2 = c02061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02061.label = i2 - Integer.MIN_VALUE;
            } else {
                c02061 = new C02061(qj0Var);
            }
        } else {
            c02061 = new C02061(qj0Var);
        }
        Object page = c02061.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02061.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i == 1) {
                    str2 = getBaseUrl() + "/" + str3 + "/";
                } else {
                    str2 = getBaseUrl() + "/" + str3 + "/?page=" + i;
                }
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02061.L$0 = this;
                c02061.L$1 = str3;
                c02061.label = 1;
                page = flixLatamService.getPage(str2, baseUrl2, c02061);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c02061.L$1;
                flixLatamProvider = (FlixLatamProvider) c02061.L$0;
                o56.d(page);
            }
            bx0 bx0Var = (bx0) page;
            f11 f11VarA0 = bx0Var.a0("div.items article, .items article");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = flixLatamProvider.parseShows(f11VarA0);
            c11 c11VarB0 = bx0Var.b0("header h1");
            if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(c24.f0(strD0, "Genero:", strD0)).toString()) == null) {
                string = "";
            } else {
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    xv1.e(upperCase, "toUpperCase(...)");
                    sb.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    xv1.e(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    string = sb.toString();
                }
                if (string == null) {
                    string = "";
                }
            }
            return new Genre(str3, string, shows);
        } catch (Exception unused) {
            String str4 = str3;
            if (str4.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf2 = String.valueOf(str4.charAt(0));
                xv1.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf2, Locale.ROOT, "toUpperCase(...)", sb2);
                strE = sc0.e(str4, 1, "substring(...)", sb2);
            } else {
                strE = str4;
            }
            return new Genre(str4, strE, null, 4, null);
        }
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

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C02071 c02071;
        String str2;
        FlixLatamProvider flixLatamProvider;
        String strR;
        String str3 = str;
        if (qj0Var instanceof C02071) {
            c02071 = (C02071) qj0Var;
            int i = c02071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02071.label = i - Integer.MIN_VALUE;
            } else {
                c02071 = new C02071(qj0Var);
            }
        } else {
            c02071 = new C02071(qj0Var);
        }
        Object page = c02071.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02071.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                String str4 = getBaseUrl() + "/" + str3 + "/";
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02071.L$0 = this;
                c02071.L$1 = str3;
                c02071.label = 1;
                page = flixLatamService.getPage(str4, baseUrl2, c02071);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c02071.L$1;
                flixLatamProvider = (FlixLatamProvider) c02071.L$0;
                o56.d(page);
            }
            String str5 = str3;
            try {
                bx0 bx0Var = (bx0) page;
                ShowDetails showDetails = flixLatamProvider.parseShowDetails(bx0Var);
                c11 c11VarB0 = bx0Var.b0(".sheader .data h1");
                String backgroundImage = null;
                String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
                if (strD0 == null) {
                    strD0 = "";
                }
                String str6 = strD0;
                c11 c11VarB1 = bx0Var.b0(".sheader .poster img");
                String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
                c11 c11VarB2 = bx0Var.b0("style:containsData(background-image)");
                if (c11VarB2 != null && (strR = c11VarB2.R()) != null) {
                    backgroundImage = flixLatamProvider.getBackgroundImage(strR);
                }
                String overview = showDetails.getOverview();
                Double rating = showDetails.getRating();
                String released = showDetails.getReleased();
                List<Genre> genres = showDetails.getGenres();
                List<People> cast = showDetails.getCast();
                f11 f11VarA0 = bx0Var.a0("#single_relacionados article");
                xv1.e(f11VarA0, "select(...)");
                return new Movie(str5, str6, overview, released, null, null, null, rating, strH, backgroundImage, null, null, genres, null, cast, flixLatamProvider.parseShows(f11VarA0), false, 76912, null);
            } catch (Exception unused) {
                str2 = str5;
                return new Movie(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131068, null);
            }
        } catch (Exception unused2) {
            str2 = str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C02081 c02081;
        FlixLatamProvider flixLatamProvider;
        if (qj0Var instanceof C02081) {
            c02081 = (C02081) qj0Var;
            int i2 = c02081.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02081.label = i2 - Integer.MIN_VALUE;
            } else {
                c02081 = new C02081(qj0Var);
            }
        } else {
            c02081 = new C02081(qj0Var);
        }
        Object page = c02081.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02081.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                String str = i == 1 ? getBaseUrl() + "/peliculas/" : getBaseUrl() + "/peliculas/?page=" + i;
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02081.L$0 = this;
                c02081.label = 1;
                page = flixLatamService.getPage(str, baseUrl2, c02081);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flixLatamProvider = (FlixLatamProvider) c02081.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.items article");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = flixLatamProvider.parseShows(f11VarA0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof Movie) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception e) {
            sc0.r("Error en getMovies: ", e.getMessage(), "FlixLatamProvider");
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Esta función no está disponible en FlixLatam");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:30:0x0095, B:32:0x009b, B:34:0x00b0, B:36:0x00b9, B:45:0x010b, B:39:0x00cf, B:41:0x00d5, B:42:0x00eb, B:44:0x00f3), top: B:61:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:0: B:61:0x0095->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x011f -> B:49:0x0120). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getServers(java.lang.String r7, com.streamflixreborn.streamflix.models.Video.Type r8, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r9) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FlixLatamProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02101 c02101;
        String str2;
        FlixLatamProvider flixLatamProvider;
        String str3;
        Object backgroundImage;
        String strR;
        String strD0;
        String string;
        String str4 = str;
        if (qj0Var instanceof C02101) {
            c02101 = (C02101) qj0Var;
            int i = c02101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02101.label = i - Integer.MIN_VALUE;
            } else {
                c02101 = new C02101(qj0Var);
            }
        } else {
            c02101 = new C02101(qj0Var);
        }
        Object page = c02101.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02101.label;
        int i3 = 0;
        try {
            if (i2 == 0) {
                o56.d(page);
                String strI0 = c24.w(str4, "/temporada/", false) ? c24.i0(str4, "/temporada/", str4) : str4;
                String str5 = getBaseUrl() + "/" + strI0 + "/";
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02101.L$0 = this;
                c02101.L$1 = str4;
                c02101.label = 1;
                page = flixLatamService.getPage(str5, baseUrl2, c02101);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c02101.L$1;
                flixLatamProvider = (FlixLatamProvider) c02101.L$0;
                o56.d(page);
            }
            String str6 = str4;
            try {
                bx0 bx0Var = (bx0) page;
                ShowDetails showDetails = flixLatamProvider.parseShowDetails(bx0Var);
                f11 f11VarA0 = bx0Var.a0("#seasons .se-c");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList();
                int size = f11VarA0.size();
                while (true) {
                    str3 = "";
                    backgroundImage = null;
                    if (i3 >= size) {
                        break;
                    }
                    Object obj = f11VarA0.get(i3);
                    i3++;
                    c11 c11VarB0 = ((c11) obj).b0(".se-q span.se-t");
                    if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(strD0).toString()) != null) {
                        Pattern patternCompile = Pattern.compile("[^0-9]");
                        xv1.e(patternCompile, "compile(...)");
                        String strReplaceAll = patternCompile.matcher(string).replaceAll("");
                        xv1.e(strReplaceAll, "replaceAll(...)");
                        Integer numK = j24.k(strReplaceAll);
                        if (numK != null) {
                            int iIntValue = numK.intValue();
                            backgroundImage = new Season(str6 + "|" + iIntValue, iIntValue, "Temporada " + iIntValue, null, null, null, 56, null);
                        }
                    }
                    if (backgroundImage != null) {
                        arrayList.add(backgroundImage);
                    }
                }
                c11 c11VarB1 = bx0Var.b0(".sheader .data h1");
                String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
                if (strD1 != null) {
                    str3 = strD1;
                }
                c11 c11VarB2 = bx0Var.b0(".sheader .poster img");
                String strH = c11VarB2 != null ? c11VarB2.h("src") : null;
                c11 c11VarB3 = bx0Var.b0("style:containsData(background-image)");
                if (c11VarB3 != null && (strR = c11VarB3.R()) != null) {
                    backgroundImage = flixLatamProvider.getBackgroundImage(strR);
                }
                String overview = showDetails.getOverview();
                Double rating = showDetails.getRating();
                String released = showDetails.getReleased();
                List<Genre> genres = showDetails.getGenres();
                List<People> cast = showDetails.getCast();
                f11 f11VarA1 = bx0Var.a0("#single_relacionados article");
                xv1.e(f11VarA1, "select(...)");
                return new TvShow(str6, str3, overview, released, null, null, null, rating, strH, backgroundImage, null, null, arrayList, genres, null, cast, flixLatamProvider.parseShows(f11VarA1), false, 150640, null);
            } catch (Exception unused) {
                str2 = str6;
                return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
            }
        } catch (Exception unused2) {
            str2 = str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C02111 c02111;
        FlixLatamProvider flixLatamProvider;
        if (qj0Var instanceof C02111) {
            c02111 = (C02111) qj0Var;
            int i2 = c02111.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02111.label = i2 - Integer.MIN_VALUE;
            } else {
                c02111 = new C02111(qj0Var);
            }
        } else {
            c02111 = new C02111(qj0Var);
        }
        Object page = c02111.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02111.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                String str = i == 1 ? getBaseUrl() + "/series/" : getBaseUrl() + "/series/?page=" + i;
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02111.L$0 = this;
                c02111.label = 1;
                page = flixLatamService.getPage(str, baseUrl2, c02111);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flixLatamProvider = (FlixLatamProvider) c02111.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.items article");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = flixLatamProvider.parseShows(f11VarA0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof TvShow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception e) {
            sc0.r("Error en getTvShows: ", e.getMessage(), "FlixLatamProvider");
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract$default(Extractor.Companion, server.getId(), null, qj0Var, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C02131 c02131;
        FlixLatamProvider flixLatamProvider;
        if (qj0Var instanceof C02131) {
            c02131 = (C02131) qj0Var;
            int i2 = c02131.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02131.label = i2 - Integer.MIN_VALUE;
            } else {
                c02131 = new C02131(qj0Var);
            }
        } else {
            c02131 = new C02131(qj0Var);
        }
        Object page = c02131.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02131.label;
        j21 j21Var = j21.R;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (c24.J(str)) {
                    return jc0.v(new Genre("generos/accion", "Acción", null, 4, null), new Genre("generos/animacion", "Animación", null, 4, null), new Genre("generos/aventura", "Aventura", null, 4, null), new Genre("generos/ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("generos/comedia", "Comedia", null, 4, null), new Genre("generos/crimen", "Crimen", null, 4, null), new Genre("generos/documental", "Documental", null, 4, null), new Genre("generos/drama", "Drama", null, 4, null), new Genre("generos/familia", "Familia", null, 4, null), new Genre("generos/fantasia", "Fantasía", null, 4, null), new Genre("generos/historia", "Historia", null, 4, null), new Genre("generos/kids", "Kids", null, 4, null), new Genre("generos/misterio", "Misterio", null, 4, null), new Genre("generos/musica", "Música", null, 4, null), new Genre("generos/romance", "Romance", null, 4, null), new Genre("generos/terror", "Terror", null, 4, null), new Genre("generos/western", "Western", null, 4, null));
                }
                if (i > 1) {
                    return j21Var;
                }
                String str2 = getBaseUrl() + "/search?s=" + URLEncoder.encode(str, "UTF-8");
                FlixLatamService flixLatamService = service;
                String baseUrl2 = getBaseUrl();
                c02131.L$0 = this;
                c02131.label = 1;
                page = flixLatamService.getPage(str2, baseUrl2, c02131);
                if (page == tk0Var) {
                    return tk0Var;
                }
                flixLatamProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flixLatamProvider = (FlixLatamProvider) c02131.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("article.item, div.result-item article, .items article");
            xv1.e(f11VarA0, "select(...)");
            return flixLatamProvider.parseShows(f11VarA0);
        } catch (Exception e) {
            sc0.r("Error en search: ", e.getMessage(), "FlixLatamProvider");
            return j21Var;
        }
    }
}
