package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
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
import defpackage.d76;
import defpackage.dm3;
import defpackage.f11;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.mg1;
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
import defpackage.tt2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PelisflixHdProvider implements Provider {
    public static final PelisflixHdProvider INSTANCE;
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final PelisflixHdService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface PelisflixHdService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {173}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {192}, m = "getGenre")
    public static final class C03601 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03601(qj0<? super C03601> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getGenres$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {243}, m = "getGenres")
    public static final class C03611 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03611(qj0<? super C03611> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getGenres(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {64}, m = "getHome")
    public static final class C03621 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03621(qj0<? super C03621> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {96}, m = "getMovie")
    public static final class C03631 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03631(qj0<? super C03631> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {86}, m = "getMovies")
    public static final class C03641 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03641(qj0<? super C03641> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "getPeople")
    public static final class C03651 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03651(qj0<? super C03651> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {219}, m = "getServers")
    public static final class C03661 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03661(qj0<? super C03661> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {123}, m = "getTvShow")
    public static final class C03671 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03671(qj0<? super C03671> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {91}, m = "getTvShows")
    public static final class C03681 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03681(qj0<? super C03681> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PelisflixHdProvider", f = "PelisflixHdProvider.kt", l = {75, 80}, m = "search")
    public static final class C03691 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03691(qj0<? super C03691> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PelisflixHdProvider.this.search(null, 0, this);
        }
    }

    static {
        PelisflixHdProvider pelisflixHdProvider = new PelisflixHdProvider();
        INSTANCE = pelisflixHdProvider;
        name = "PelisflixHD";
        baseUrl = "https://pelisflixhd.win";
        language = TranslateLanguage.SPANISH;
        logo = "https://s.pelisflixhd.win/cat/logo-mini.png";
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
        client = ut2VarE;
        r74 r74Var = new r74(21);
        r74Var.w(pelisflixHdProvider.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.S = ut2VarE;
        service = (PelisflixHdService) r74Var.z().b(PelisflixHdService.class);
    }

    private PelisflixHdProvider() {
    }

    private final String buildPagedUrl(String str, int i) {
        return i <= 1 ? c24.s0(str, '/') : cd2.m(i, c24.s0(str, '/'), "/page/");
    }

    private final String extractBackdrop(c11 c11Var) {
        String str;
        c11 c11VarB0 = c11Var.b0(".backdrop-image img, .card-hover-backdrop");
        if (c11VarB0 == null) {
            return null;
        }
        String strH = c11VarB0.h("data-backdrop");
        xv1.c(strH);
        if (!c24.J(strH)) {
            return normalizeUrl(strH);
        }
        String strH2 = c11VarB0.h("src");
        xv1.c(strH2);
        if (!c24.J(strH2)) {
            return normalizeUrl(strH2);
        }
        Pattern patternCompile = Pattern.compile("url\\([\"']?([^\"')]+)");
        xv1.e(patternCompile, "compile(...)");
        String strH3 = c11VarB0.h("style");
        xv1.e(strH3, "attr(...)");
        b92 b92VarD = t00.d(patternCompile, strH3, "matcher(...)", 0, strH3);
        if (b92VarD == null || (str = (String) ic0.W(1, b92VarD.a())) == null) {
            return null;
        }
        return normalizeUrl(str);
    }

    private final List<Show> extractRecommendations(bx0 bx0Var) {
        String id;
        String str = bx0Var.e0;
        List<AppAdapter.Item> showLinks = parseShowLinks(bx0Var.a0("section.section-separator a[href*='/pelicula/'], section.section-separator a[href*='/serie/']"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : showLinks) {
            if (obj instanceof Show) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            Show show = (Show) obj2;
            if (!(show instanceof Movie)) {
                if (!(show instanceof TvShow)) {
                    throw new ke0();
                }
                if (!xv1.a(((TvShow) show).getId(), str)) {
                    arrayList2.add(obj2);
                }
            } else if (!xv1.a(((Movie) show).getId(), str)) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            Show show2 = (Show) obj3;
            if (show2 instanceof Movie) {
                id = ((Movie) show2).getId();
            } else {
                if (!(show2 instanceof TvShow)) {
                    throw new ke0();
                }
                id = ((TvShow) show2).getId();
            }
            if (hashSet.add(id)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getGenres(qj0<? super List<Genre>> qj0Var) {
        C03611 c03611;
        Object objA;
        if (qj0Var instanceof C03611) {
            c03611 = (C03611) qj0Var;
            int i = c03611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03611.label = i - Integer.MIN_VALUE;
            } else {
                c03611 = new C03611(qj0Var);
            }
        } else {
            c03611 = new C03611(qj0Var);
        }
        Object page = c03611.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03611.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                PelisflixHdService pelisflixHdService = service;
                String baseUrl2 = getBaseUrl();
                c03611.label = 1;
                page = pelisflixHdService.getPage(baseUrl2, c03611);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            objA = (bx0) page;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        bx0 bx0Var = (bx0) objA;
        if (bx0Var == null) {
            return j21.R;
        }
        f11 f11VarA0 = bx0Var.a0(".showcase-sidebar-navigation a[href*='/genero/']");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            String strNormalizeUrl = INSTANCE.normalizeUrl(c11Var.h("href"));
            String strX = c11Var.X();
            xv1.e(strX, "ownText(...)");
            String string = c24.p0(strX).toString();
            if (c24.J(string)) {
                string = t00.m(c11Var, "text(...)");
            }
            String str = string;
            Genre genre = (c24.J(strNormalizeUrl) || c24.J(str)) ? null : new Genre(strNormalizeUrl, str, null, 4, null);
            if (genre != null) {
                arrayListU.add(genre);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i3 < size2) {
            Object obj2 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(((Genre) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    private final String normalizeLabel(String str) {
        String strR = k24.r(c24.j0(str, '?'), '-', ' ');
        if (strR.length() <= 0) {
            return strR;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = strR.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = strR.substring(1);
        xv1.e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private final String normalizeUrl(String str) {
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (c24.J(string)) {
            return "";
        }
        if (k24.u(string, "http://", false) || k24.u(string, "https://", false)) {
            return string;
        }
        if (k24.u(string, "//", false)) {
            return "https:".concat(string);
        }
        return k24.u(string, "/", false) ? t00.p(getBaseUrl(), string) : sc0.f(getBaseUrl(), "/", c24.S(string, "/"));
    }

    private final Integer parseRuntimeMinutes(String str) {
        String str2;
        Integer numK;
        String str3;
        Integer numK2;
        int iY = hl0.y(2);
        if (str == null || c24.J(str)) {
            return null;
        }
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("(\\d+)h", iY);
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        xv1.e(matcher, "matcher(...)");
        int iIntValue = 0;
        b92 b92VarA = b56.a(matcher, 0, str);
        int iIntValue2 = (b92VarA == null || (str3 = (String) ic0.W(1, b92VarA.a())) == null || (numK2 = j24.k(str3)) == null) ? 0 : numK2.intValue();
        Pattern patternCompile2 = Pattern.compile("(\\d+)min", iY);
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher2 = patternCompile2.matcher(str);
        xv1.e(matcher2, "matcher(...)");
        b92 b92VarA2 = b56.a(matcher2, 0, str);
        if (b92VarA2 != null && (str2 = (String) ic0.W(1, b92VarA2.a())) != null && (numK = j24.k(str2)) != null) {
            iIntValue = numK.intValue();
        }
        if (iIntValue2 == 0 && iIntValue == 0) {
            return null;
        }
        return Integer.valueOf((iIntValue2 * 60) + iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0198  */
    /* JADX WARN: Code duplicated, block: B:105:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:80:0x014c  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0172  */
    /* JADX WARN: Code duplicated, block: B:93:0x0177  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final List<AppAdapter.Item> parseShowLinks(List<? extends c11> list) {
        c11 c11VarB0;
        String string;
        String strH;
        String str;
        c11 c11VarB1;
        String str2;
        c11 c11VarB2;
        String string2;
        c11 c11VarB3;
        String strD0;
        c11 c11VarB4;
        String string3;
        String strD1;
        String strD2;
        String strD3;
        String string4;
        c11 c11VarB5;
        String str3;
        c11 c11VarB6;
        String string5;
        c11 c11VarB7;
        String strD4;
        c11 c11VarB8;
        String string6;
        String strD5;
        String strD6;
        String strD7;
        String string7;
        String strD8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c11 c11Var : list) {
            PelisflixHdProvider pelisflixHdProvider = INSTANCE;
            String strNormalizeUrl = pelisflixHdProvider.normalizeUrl(c11Var.h("href"));
            if (!c24.J(strNormalizeUrl)) {
                c11 c11VarB9 = c11Var.b0(".item-detail p");
                Object tvShow = null;
                if (c11VarB9 == null || (strD8 = c11VarB9.d0()) == null || (string = c24.p0(strD8).toString()) == null) {
                    c11VarB0 = c11Var.b0("img");
                    if (c11VarB0 != null || (strH = c11VarB0.h("alt")) == null || (string = c24.p0(c24.S(strH, "Poster ")).toString()) == null || c24.J(string)) {
                        string = null;
                    }
                    if (string != null) {
                        str = string;
                        if (c24.w(strNormalizeUrl, "/pelicula/", false)) {
                            c11VarB5 = c11Var.b0(".card-hover-info-overview p");
                            if (c11VarB5 != null || (strD7 = c11VarB5.d0()) == null || (string7 = c24.p0(strD7).toString()) == null) {
                                str3 = null;
                            } else {
                                if (c24.J(string7)) {
                                    string7 = null;
                                }
                                str3 = string7;
                            }
                            c11VarB6 = c11Var.b0(".card-hover-year, .item-picture .year");
                            if (c11VarB6 != null || (strD6 = c11VarB6.d0()) == null || (string5 = c24.p0(strD6).toString()) == null || c24.J(string5)) {
                                string5 = null;
                            }
                            c11VarB7 = c11Var.b0(".card-hover-info-meta > div");
                            if (c11VarB7 != null) {
                                strD4 = c11VarB7.d0();
                            } else {
                                strD4 = null;
                            }
                            Integer runtimeMinutes = pelisflixHdProvider.parseRuntimeMinutes(strD4);
                            c11VarB8 = c11Var.b0(".card-hover-meta-quality");
                            if (c11VarB8 != null || (strD5 = c11VarB8.d0()) == null || (string6 = c24.p0(strD5).toString()) == null || c24.J(string6)) {
                                string6 = null;
                            }
                            c11 c11VarB10 = c11Var.b0("img.poster, img");
                            tvShow = new Movie(strNormalizeUrl, str, str3, string5, runtimeMinutes, null, string6, null, pelisflixHdProvider.normalizeUrl(c11VarB10 != null ? c11VarB10.h("src") : null), pelisflixHdProvider.extractBackdrop(c11Var), null, null, null, null, null, null, false, 130208, null);
                        } else if (c24.w(strNormalizeUrl, "/serie/", false)) {
                            c11VarB1 = c11Var.b0(".card-hover-info-overview p");
                            if (c11VarB1 != null || (strD3 = c11VarB1.d0()) == null || (string4 = c24.p0(strD3).toString()) == null) {
                                str2 = null;
                            } else {
                                if (c24.J(string4)) {
                                    string4 = null;
                                }
                                str2 = string4;
                            }
                            c11VarB2 = c11Var.b0(".card-hover-year");
                            if (c11VarB2 != null || (strD2 = c11VarB2.d0()) == null || (string2 = c24.p0(strD2).toString()) == null || c24.J(string2)) {
                                string2 = null;
                            }
                            c11VarB3 = c11Var.b0(".card-hover-info-meta > div");
                            if (c11VarB3 != null) {
                                strD0 = c11VarB3.d0();
                            } else {
                                strD0 = null;
                            }
                            Integer runtimeMinutes2 = pelisflixHdProvider.parseRuntimeMinutes(strD0);
                            c11VarB4 = c11Var.b0(".card-hover-meta-quality");
                            if (c11VarB4 != null || (strD1 = c11VarB4.d0()) == null || (string3 = c24.p0(strD1).toString()) == null || c24.J(string3)) {
                                string3 = null;
                            }
                            c11 c11VarB11 = c11Var.b0("img.poster, img");
                            tvShow = new TvShow(strNormalizeUrl, str, str2, string2, runtimeMinutes2, null, string3, null, pelisflixHdProvider.normalizeUrl(c11VarB11 != null ? c11VarB11.h("src") : null), pelisflixHdProvider.extractBackdrop(c11Var), null, null, null, null, null, null, null, false, 261280, null);
                        }
                        if (tvShow == null) {
                            linkedHashMap.putIfAbsent(strNormalizeUrl, tvShow);
                        }
                    }
                } else {
                    if (c24.J(string)) {
                        string = null;
                    }
                    if (string == null) {
                        c11VarB0 = c11Var.b0("img");
                        if (c11VarB0 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        if (string != null) {
                        }
                    }
                    str = string;
                    if (c24.w(strNormalizeUrl, "/pelicula/", false)) {
                        c11VarB5 = c11Var.b0(".card-hover-info-overview p");
                        if (c11VarB5 != null) {
                            str3 = null;
                        } else {
                            str3 = null;
                        }
                        c11VarB6 = c11Var.b0(".card-hover-year, .item-picture .year");
                        if (c11VarB6 != null) {
                            string5 = null;
                        } else {
                            string5 = null;
                        }
                        c11VarB7 = c11Var.b0(".card-hover-info-meta > div");
                        if (c11VarB7 != null) {
                            strD4 = c11VarB7.d0();
                        } else {
                            strD4 = null;
                        }
                        Integer runtimeMinutes3 = pelisflixHdProvider.parseRuntimeMinutes(strD4);
                        c11VarB8 = c11Var.b0(".card-hover-meta-quality");
                        if (c11VarB8 != null) {
                            string6 = null;
                        } else {
                            string6 = null;
                        }
                        c11 c11VarB12 = c11Var.b0("img.poster, img");
                        tvShow = new Movie(strNormalizeUrl, str, str3, string5, runtimeMinutes3, null, string6, null, pelisflixHdProvider.normalizeUrl(c11VarB12 != null ? c11VarB12.h("src") : null), pelisflixHdProvider.extractBackdrop(c11Var), null, null, null, null, null, null, false, 130208, null);
                    } else if (c24.w(strNormalizeUrl, "/serie/", false)) {
                        c11VarB1 = c11Var.b0(".card-hover-info-overview p");
                        if (c11VarB1 != null) {
                            str2 = null;
                        } else {
                            str2 = null;
                        }
                        c11VarB2 = c11Var.b0(".card-hover-year");
                        if (c11VarB2 != null) {
                            string2 = null;
                        } else {
                            string2 = null;
                        }
                        c11VarB3 = c11Var.b0(".card-hover-info-meta > div");
                        if (c11VarB3 != null) {
                            strD0 = c11VarB3.d0();
                        } else {
                            strD0 = null;
                        }
                        Integer runtimeMinutes4 = pelisflixHdProvider.parseRuntimeMinutes(strD0);
                        c11VarB4 = c11Var.b0(".card-hover-meta-quality");
                        if (c11VarB4 != null) {
                            string3 = null;
                        } else {
                            string3 = null;
                        }
                        c11 c11VarB13 = c11Var.b0("img.poster, img");
                        tvShow = new TvShow(strNormalizeUrl, str, str2, string2, runtimeMinutes4, null, string3, null, pelisflixHdProvider.normalizeUrl(c11VarB13 != null ? c11VarB13.h("src") : null), pelisflixHdProvider.extractBackdrop(c11Var), null, null, null, null, null, null, null, false, 261280, null);
                    }
                    if (tvShow == null) {
                        linkedHashMap.putIfAbsent(strNormalizeUrl, tvShow);
                    }
                }
            }
        }
        Collection collectionValues = linkedHashMap.values();
        xv1.e(collectionValues, "<get-values>(...)");
        return ic0.w0(collectionValues);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String str2;
        Integer numK;
        String strD0;
        String strD1;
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
        Object page = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strNormalizeUrl = normalizeUrl(str);
            anonymousClass1.label = 1;
            page = pelisflixHdService.getPage(strNormalizeUrl, anonymousClass1);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("a[href*='/episodio/']");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            f11 f11VarA1 = c11Var.a0("span");
            xv1.c(f11VarA1);
            c11 c11Var2 = (c11) ic0.W(1, f11VarA1);
            Episode episode = null;
            episode = null;
            episode = null;
            String string = (c11Var2 == null || (strD1 = c11Var2.d0()) == null) ? null : c24.p0(strD1).toString();
            if (string == null) {
                string = "";
            }
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("x(\\d+)", hl0.y(2));
            xv1.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(string);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA = b56.a(matcher, 0, string);
            if (b92VarA != null && (str2 = (String) ic0.W(1, b92VarA.a())) != null && (numK = j24.k(str2)) != null) {
                int iIntValue = numK.intValue();
                PelisflixHdProvider pelisflixHdProvider = INSTANCE;
                String strNormalizeUrl2 = pelisflixHdProvider.normalizeUrl(c11Var.h("href"));
                c11 c11Var3 = (c11) ic0.V(f11VarA1);
                String string2 = (c11Var3 == null || (strD0 = c11Var3.d0()) == null) ? null : c24.p0(strD0).toString();
                c11 c11VarB0 = c11Var.b0("img");
                episode = new Episode(strNormalizeUrl2, iIntValue, string2, null, pelisflixHdProvider.normalizeUrl(c11VarB0 != null ? c11VarB0.h("src") : null), null, null, null, 232, null);
            }
            if (episode != null) {
                arrayListU.add(episode);
            }
        }
        return arrayListU;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03601 c03601;
        PelisflixHdProvider pelisflixHdProvider;
        String strNormalizeLabel;
        String strD0;
        if (qj0Var instanceof C03601) {
            c03601 = (C03601) qj0Var;
            int i2 = c03601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03601.label = i2 - Integer.MIN_VALUE;
            } else {
                c03601 = new C03601(qj0Var);
            }
        } else {
            c03601 = new C03601(qj0Var);
        }
        Object page = c03601.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03601.label;
        if (i3 == 0) {
            o56.d(page);
            String strBuildPagedUrl = buildPagedUrl(normalizeUrl(str), i);
            PelisflixHdService pelisflixHdService = service;
            c03601.L$0 = this;
            c03601.L$1 = str;
            c03601.label = 1;
            page = pelisflixHdService.getPage(strBuildPagedUrl, c03601);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03601.L$1;
            pelisflixHdProvider = (PelisflixHdProvider) c03601.L$0;
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("dt.section-title, h1, h2");
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (strNormalizeLabel = c24.p0(strD0).toString()) == null) {
            strNormalizeLabel = pelisflixHdProvider.normalizeLabel(c24.g0(str, '/'));
        }
        String strNormalizeUrl = pelisflixHdProvider.normalizeUrl(str);
        f11 f11VarA0 = bx0Var.a0("a[href*='/pelicula/'], a[href*='/serie/']");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> showLinks = pelisflixHdProvider.parseShowLinks(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : showLinks) {
            if (obj instanceof Show) {
                arrayList.add(obj);
            }
        }
        return new Genre(strNormalizeUrl, strNormalizeLabel, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03621 c03621;
        String strD0;
        String string;
        if (qj0Var instanceof C03621) {
            c03621 = (C03621) qj0Var;
            int i = c03621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03621.label = i - Integer.MIN_VALUE;
            } else {
                c03621 = new C03621(qj0Var);
            }
        } else {
            c03621 = new C03621(qj0Var);
        }
        Object page = c03621.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03621.label;
        if (i2 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String baseUrl2 = getBaseUrl();
            c03621.label = 1;
            page = pelisflixHdService.getPage(baseUrl2, c03621);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("section.section-separator.container");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("dt.section-title");
            Category category = null;
            if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(strD0).toString()) != null) {
                PelisflixHdProvider pelisflixHdProvider = INSTANCE;
                f11 f11VarA1 = c11Var.a0("a[href*='/pelicula/'], a[href*='/serie/']");
                xv1.e(f11VarA1, "select(...)");
                List<AppAdapter.Item> showLinks = pelisflixHdProvider.parseShowLinks(f11VarA1);
                if (!showLinks.isEmpty()) {
                    category = new Category(string, showLinks);
                }
            }
            if (category != null) {
                arrayListU.add(category);
            }
        }
        return arrayListU;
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
        C03631 c03631;
        PelisflixHdProvider pelisflixHdProvider;
        String str2;
        String strD0;
        String strD1;
        String strD2;
        String strD3;
        if (qj0Var instanceof C03631) {
            c03631 = (C03631) qj0Var;
            int i = c03631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03631.label = i - Integer.MIN_VALUE;
            } else {
                c03631 = new C03631(qj0Var);
            }
        } else {
            c03631 = new C03631(qj0Var);
        }
        Object page = c03631.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03631.label;
        if (i2 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strNormalizeUrl = normalizeUrl(str);
            c03631.L$0 = this;
            c03631.L$1 = str;
            c03631.label = 1;
            page = pelisflixHdService.getPage(strNormalizeUrl, c03631);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c03631.L$1;
            pelisflixHdProvider = (PelisflixHdProvider) c03631.L$0;
            o56.d(page);
            str2 = str3;
        }
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("article.backdrop-info");
        if (c11VarB0 == null) {
            return new Movie(str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131070, null);
        }
        String strNormalizeUrl2 = pelisflixHdProvider.normalizeUrl(str2);
        c11 c11VarB1 = c11VarB0.b0("h1 .itemprop, h1 [itemprop=name], h1");
        String string = (c11VarB1 == null || (strD3 = c11VarB1.d0()) == null) ? null : c24.p0(c24.f0(strD3, "Ver Película", strD3)).toString();
        if (string == null) {
            string = "";
        }
        String str4 = string;
        c11 c11VarB2 = c11VarB0.b0(".description p");
        String string2 = (c11VarB2 == null || (strD2 = c11VarB2.d0()) == null) ? null : c24.p0(strD2).toString();
        c11 c11VarB3 = c11VarB0.b0("[itemprop=datePublished]");
        String string3 = (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB4 = c11VarB0.b0("[itemprop=duration]");
        Integer runtimeMinutes = pelisflixHdProvider.parseRuntimeMinutes(c11VarB4 != null ? c11VarB4.d0() : null);
        c11 c11VarB5 = bx0Var.b0(".card-hover-meta-quality");
        String string4 = (c11VarB5 == null || (strD0 = c11VarB5.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB6 = c11VarB0.b0("figure.poster img");
        String strNormalizeUrl3 = pelisflixHdProvider.normalizeUrl(c11VarB6 != null ? c11VarB6.h("src") : null);
        String strExtractBackdrop = pelisflixHdProvider.extractBackdrop(bx0Var);
        f11 f11VarA0 = c11VarB0.a0(".info-list a[href*='/genero/']");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            f11 f11Var = f11VarA0;
            c11 c11Var = (c11) f11VarA0.get(i3);
            arrayList.add(new Genre(INSTANCE.normalizeUrl(c11Var.h("href")), c24.s0(t00.m(c11Var, "text(...)"), ','), null, 4, null));
            i3++;
            f11VarA0 = f11Var;
        }
        f11 f11VarA1 = c11VarB0.a0(".info-list a[href*='/buscar/']");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        int i4 = 0;
        for (int size2 = f11VarA1.size(); i4 < size2; size2 = size2) {
            Object obj = f11VarA1.get(i4);
            i4++;
            c11 c11Var2 = (c11) obj;
            arrayList2.add(new People(INSTANCE.normalizeUrl(c11Var2.h("href")), c24.s0(t00.m(c11Var2, "text(...)"), ','), null, null, null, null, null, null, 252, null));
            f11VarA1 = f11VarA1;
        }
        return new Movie(strNormalizeUrl2, str4, string2, string3, runtimeMinutes, null, string4, null, strNormalizeUrl3, strExtractBackdrop, null, null, arrayList, null, arrayList2, pelisflixHdProvider.extractRecommendations(bx0Var), false, 76960, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C03641 c03641;
        PelisflixHdProvider pelisflixHdProvider;
        if (qj0Var instanceof C03641) {
            c03641 = (C03641) qj0Var;
            int i2 = c03641.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03641.label = i2 - Integer.MIN_VALUE;
            } else {
                c03641 = new C03641(qj0Var);
            }
        } else {
            c03641 = new C03641(qj0Var);
        }
        Object page = c03641.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03641.label;
        if (i3 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strBuildPagedUrl = buildPagedUrl(t00.p(getBaseUrl(), "/peliculas"), i);
            c03641.L$0 = this;
            c03641.label = 1;
            page = pelisflixHdService.getPage(strBuildPagedUrl, c03641);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pelisflixHdProvider = (PelisflixHdProvider) c03641.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("a[href*='/pelicula/']");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> showLinks = pelisflixHdProvider.parseShowLinks(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : showLinks) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws UnsupportedEncodingException {
        C03651 c03651;
        PelisflixHdProvider pelisflixHdProvider;
        String strD0;
        String string;
        String string2;
        if (qj0Var instanceof C03651) {
            c03651 = (C03651) qj0Var;
            int i2 = c03651.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03651.label = i2 - Integer.MIN_VALUE;
            } else {
                c03651 = new C03651(qj0Var);
            }
        } else {
            c03651 = new C03651(qj0Var);
        }
        Object page = c03651.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03651.label;
        if (i3 == 0) {
            o56.d(page);
            String strBuildPagedUrl = buildPagedUrl(normalizeUrl(str), i);
            PelisflixHdService pelisflixHdService = service;
            c03651.L$0 = this;
            c03651.L$1 = str;
            c03651.label = 1;
            page = pelisflixHdService.getPage(strBuildPagedUrl, c03651);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03651.L$1;
            pelisflixHdProvider = (PelisflixHdProvider) c03651.L$0;
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        String strDecode = URLDecoder.decode(c24.g0(pelisflixHdProvider.normalizeUrl(str), '/'), "UTF-8");
        xv1.e(strDecode, "decode(...)");
        String string3 = c24.p0(k24.r(strDecode, '+', ' ')).toString();
        String strNormalizeUrl = pelisflixHdProvider.normalizeUrl(str);
        c11 c11VarB0 = bx0Var.b0("dt.section-title, h1, h2");
        String str2 = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null || (string2 = c24.p0(c24.e0(string, ':', string)).toString()) == null) ? string3 : string2;
        f11 f11VarA0 = bx0Var.a0("a[href*='/pelicula/'], a[href*='/serie/']");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> showLinks = pelisflixHdProvider.parseShowLinks(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : showLinks) {
            if (obj instanceof Show) {
                arrayList.add(obj);
            }
        }
        return new People(strNormalizeUrl, str2, null, null, null, null, null, arrayList, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C03661 c03661;
        Object objA;
        String strD0;
        if (qj0Var instanceof C03661) {
            c03661 = (C03661) qj0Var;
            int i = c03661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03661.label = i - Integer.MIN_VALUE;
            } else {
                c03661 = new C03661(qj0Var);
            }
        } else {
            c03661 = new C03661(qj0Var);
        }
        Object page = c03661.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03661.label;
        if (i2 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strNormalizeUrl = normalizeUrl(str);
            c03661.label = 1;
            page = pelisflixHdService.getPage(strNormalizeUrl, c03661);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("#player li[data-server]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            int i6 = i4 + 1;
            Video.Server server = null;
            strL = null;
            String strL = null;
            server = null;
            if (i4 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var = (c11) obj;
            String strH = c11Var.h("data-server");
            xv1.c(strH);
            if (!c24.J(strH)) {
                try {
                    byte[] bArrDecode = Base64.decode(strH, 0);
                    xv1.e(bArrDecode, "decode(...)");
                    objA = c24.p0(new String(bArrDecode, u80.a)).toString();
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                boolean z = objA instanceof dm3;
                Object obj2 = objA;
                if (z) {
                    obj2 = null;
                }
                String str2 = (String) obj2;
                if (str2 != null) {
                    c11 c11VarB0 = c11Var.b0("span");
                    if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null) {
                        strL = c24.p0(strD0).toString();
                    }
                    if (strL == null) {
                        strL = "";
                    }
                    if (c24.J(strL)) {
                        strL = cd2.l(i6, "Opción ");
                    }
                    server = new Video.Server(str2, strL, str2);
                }
            }
            if (server != null) {
                arrayListU.add(server);
            }
            i4 = i6;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i3 < size2) {
            Object obj3 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(((Video.Server) obj3).getSrc())) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e9 A[PHI: r0
  0x00e9: PHI (r0v55 java.lang.Integer) = (r0v49 java.lang.Integer), (r0v61 java.lang.Integer) binds: [B:38:0x0127, B:30:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03671 c03671;
        PelisflixHdProvider pelisflixHdProvider;
        String str2;
        String strD0;
        String strD1;
        String strD2;
        String strD3;
        Integer numK;
        String str3;
        String str4;
        if (qj0Var instanceof C03671) {
            c03671 = (C03671) qj0Var;
            int i = c03671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03671.label = i - Integer.MIN_VALUE;
            } else {
                c03671 = new C03671(qj0Var);
            }
        } else {
            c03671 = new C03671(qj0Var);
        }
        Object page = c03671.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03671.label;
        if (i2 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strNormalizeUrl = normalizeUrl(str);
            c03671.L$0 = this;
            c03671.L$1 = str;
            c03671.label = 1;
            page = pelisflixHdService.getPage(strNormalizeUrl, c03671);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) c03671.L$1;
            pelisflixHdProvider = (PelisflixHdProvider) c03671.L$0;
            o56.d(page);
            str2 = str5;
        }
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("article.backdrop-info");
        if (c11VarB0 == null) {
            return new TvShow(str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262142, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f11 f11VarA0 = bx0Var.a0("a[href*='/temporada/']");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            PelisflixHdProvider pelisflixHdProvider2 = INSTANCE;
            String strNormalizeUrl2 = pelisflixHdProvider2.normalizeUrl(c11Var.h("href"));
            f11 f11Var = f11VarA0;
            Matcher matcherY = t00.y("-([0-9]+)/?$", "compile(...)", strNormalizeUrl2, "input", strNormalizeUrl2);
            xv1.e(matcherY, "matcher(...)");
            int i4 = size;
            b92 b92VarA = b56.a(matcherY, 0, strNormalizeUrl2);
            if (b92VarA == null || (str4 = (String) ic0.W(1, b92VarA.a())) == null || (numK = j24.k(str4)) == null) {
                ni3 ni3Var = ni3.IGNORE_CASE;
                Pattern patternCompile = Pattern.compile("Temporada\\s+(\\d+)", hl0.y(2));
                xv1.e(patternCompile, "compile(...)");
                String strD4 = c11Var.d0();
                xv1.e(strD4, "text(...)");
                Matcher matcher = patternCompile.matcher(strD4);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA2 = b56.a(matcher, 0, strD4);
                numK = (b92VarA2 == null || (str3 = (String) ic0.W(1, b92VarA2.a())) == null) ? null : j24.k(str3);
                if (numK != null) {
                    int iIntValue = numK.intValue();
                    String strL = cd2.l(iIntValue, "Temporada ");
                    c11 c11VarB1 = c11VarB0.b0("figure.poster img");
                    linkedHashMap.putIfAbsent(strNormalizeUrl2, new Season(strNormalizeUrl2, iIntValue, strL, pelisflixHdProvider2.normalizeUrl(c11VarB1 != null ? c11VarB1.h("src") : null), null, null, 48, null));
                }
            } else {
                int iIntValue2 = numK.intValue();
                String strL2 = cd2.l(iIntValue2, "Temporada ");
                c11 c11VarB2 = c11VarB0.b0("figure.poster img");
                linkedHashMap.putIfAbsent(strNormalizeUrl2, new Season(strNormalizeUrl2, iIntValue2, strL2, pelisflixHdProvider2.normalizeUrl(c11VarB2 != null ? c11VarB2.h("src") : null), null, null, 48, null));
            }
            f11VarA0 = f11Var;
            size = i4;
        }
        String strNormalizeUrl3 = pelisflixHdProvider.normalizeUrl(str2);
        c11 c11VarB3 = c11VarB0.b0("h1 .itemprop, h1 [itemprop=name], h1");
        String string = (c11VarB3 == null || (strD3 = c11VarB3.d0()) == null) ? null : c24.p0(c24.f0(strD3, "Ver Serie", strD3)).toString();
        if (string == null) {
            string = "";
        }
        String str6 = string;
        c11 c11VarB4 = c11VarB0.b0(".description p");
        String string2 = (c11VarB4 == null || (strD2 = c11VarB4.d0()) == null) ? null : c24.p0(strD2).toString();
        c11 c11VarB5 = c11VarB0.b0("[itemprop=datePublished]");
        String string3 = (c11VarB5 == null || (strD1 = c11VarB5.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB6 = c11VarB0.b0("[itemprop=duration]");
        Integer runtimeMinutes = pelisflixHdProvider.parseRuntimeMinutes(c11VarB6 != null ? c11VarB6.d0() : null);
        c11 c11VarB7 = bx0Var.b0(".card-hover-meta-quality");
        String string4 = (c11VarB7 == null || (strD0 = c11VarB7.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB8 = c11VarB0.b0("figure.poster img");
        String strNormalizeUrl4 = pelisflixHdProvider.normalizeUrl(c11VarB8 != null ? c11VarB8.h("src") : null);
        String strExtractBackdrop = pelisflixHdProvider.extractBackdrop(bx0Var);
        f11 f11VarA1 = c11VarB0.a0(".info-list a[href*='/genero/']");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = f11VarA1.get(i5);
            i5++;
            c11 c11Var2 = (c11) obj2;
            arrayList.add(new Genre(INSTANCE.normalizeUrl(c11Var2.h("href")), c24.s0(t00.m(c11Var2, "text(...)"), ','), null, 4, null));
        }
        f11 f11VarA2 = c11VarB0.a0(".info-list a[href*='/buscar/']");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj3 = f11VarA2.get(i6);
            i6++;
            c11 c11Var3 = (c11) obj3;
            arrayList2.add(new People(INSTANCE.normalizeUrl(c11Var3.h("href")), c24.s0(t00.m(c11Var3, "text(...)"), ','), null, null, null, null, null, null, 252, null));
        }
        Collection collectionValues = linkedHashMap.values();
        xv1.e(collectionValues, "<get-values>(...)");
        return new TvShow(strNormalizeUrl3, str6, string2, string3, runtimeMinutes, null, string4, null, strNormalizeUrl4, strExtractBackdrop, null, null, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.PelisflixHdProvider$getTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, collectionValues), arrayList, null, arrayList2, pelisflixHdProvider.extractRecommendations(bx0Var), false, 150688, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03681 c03681;
        PelisflixHdProvider pelisflixHdProvider;
        if (qj0Var instanceof C03681) {
            c03681 = (C03681) qj0Var;
            int i2 = c03681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03681.label = i2 - Integer.MIN_VALUE;
            } else {
                c03681 = new C03681(qj0Var);
            }
        } else {
            c03681 = new C03681(qj0Var);
        }
        Object page = c03681.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03681.label;
        if (i3 == 0) {
            o56.d(page);
            PelisflixHdService pelisflixHdService = service;
            String strBuildPagedUrl = buildPagedUrl(t00.p(getBaseUrl(), "/series"), i);
            c03681.L$0 = this;
            c03681.label = 1;
            page = pelisflixHdService.getPage(strBuildPagedUrl, c03681);
            if (page == tk0Var) {
                return tk0Var;
            }
            pelisflixHdProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pelisflixHdProvider = (PelisflixHdProvider) c03681.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("a[href*='/serie/']");
        xv1.e(f11VarA0, "select(...)");
        List<AppAdapter.Item> showLinks = pelisflixHdProvider.parseShowLinks(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : showLinks) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws UnsupportedEncodingException {
        C03691 c03691;
        PelisflixHdProvider pelisflixHdProvider;
        if (qj0Var instanceof C03691) {
            c03691 = (C03691) qj0Var;
            int i2 = c03691.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03691.label = i2 - Integer.MIN_VALUE;
            } else {
                c03691 = new C03691(qj0Var);
            }
        } else {
            c03691 = new C03691(qj0Var);
        }
        Object page = c03691.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03691.label;
        if (i3 == 0) {
            o56.d(page);
            if (c24.J(str)) {
                c03691.label = 1;
                Object genres = getGenres(c03691);
                if (genres != tk0Var) {
                    return genres;
                }
            } else {
                String strBuildPagedUrl = buildPagedUrl(sc0.f(getBaseUrl(), "/busqueda/", URLEncoder.encode(str, "UTF-8")), i);
                PelisflixHdService pelisflixHdService = service;
                c03691.L$0 = this;
                c03691.label = 2;
                page = pelisflixHdService.getPage(strBuildPagedUrl, c03691);
                if (page != tk0Var) {
                    pelisflixHdProvider = this;
                }
            }
            return tk0Var;
        }
        if (i3 == 1) {
            o56.d(page);
            return page;
        }
        if (i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pelisflixHdProvider = (PelisflixHdProvider) c03691.L$0;
        o56.d(page);
        f11 f11VarA0 = ((bx0) page).a0("a[href*='/pelicula/'], a[href*='/serie/']");
        xv1.e(f11VarA0, "select(...)");
        return pelisflixHdProvider.parseShowLinks(f11VarA0);
    }
}
