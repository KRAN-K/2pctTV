package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.d76;
import defpackage.di5;
import defpackage.dm3;
import defpackage.f11;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.u80;
import defpackage.x12;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesFlixProvider implements Provider {
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    public static final SeriesFlixProvider INSTANCE = new SeriesFlixProvider();
    private static final String name = "SeriesFlix";
    private static final String baseUrl = "https://seriesflixhd.lol";
    private static final String logo = "https://s.seriesflixhd.lol/series/imgs/favicon-192.png";
    private static final String language = TranslateLanguage.SPANISH;
    private static final x12 service$delegate = di5.e(SeriesFlixProvider$service$2.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SeriesFlixService {
        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"})
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {189}, m = "getEpisodesBySeason")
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
            return SeriesFlixProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {212}, m = "getGenre")
    public static final class C03951 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03951(qj0<? super C03951> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {72}, m = "getHome")
    public static final class C03961 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03961(qj0<? super C03961> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {230}, m = "getPeople")
    public static final class C03971 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03971(qj0<? super C03971> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getSearchGenres$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {272}, m = "getSearchGenres")
    public static final class C03981 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03981(qj0<? super C03981> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getSearchGenres(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {241}, m = "getServers")
    public static final class C03991 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03991(qj0<? super C03991> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {127}, m = "getTvShow")
    public static final class C04001 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04001(qj0<? super C04001> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {118}, m = "getTvShows")
    public static final class C04011 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04011(qj0<? super C04011> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesFlixProvider", f = "SeriesFlixProvider.kt", l = {99, 109}, m = "search")
    public static final class C04021 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04021(qj0<? super C04021> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesFlixProvider.this.search(null, 0, this);
        }
    }

    private SeriesFlixProvider() {
    }

    private final String buildServerLabel(String str, String str2, int i) {
        List listV = jc0.v(str, cd2.m(i, str2, " "));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        return ic0.a0(arrayList, " - ", null, null, null, 62);
    }

    private final String decodeBase64Url(String str) {
        Object objA;
        try {
            byte[] bArrDecode = Base64.decode(c24.p0(str).toString(), 0);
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

    private final String extractHostLabel(String str) {
        Object objA;
        cq1 cq1VarC;
        String strValueOf;
        String str2 = "Server";
        try {
            xv1.f(str, "<this>");
            try {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, str);
                cq1VarC = bq1Var.c();
            } catch (IllegalArgumentException unused) {
                cq1VarC = null;
            }
            String str3 = cq1VarC != null ? cq1VarC.d : null;
            if (str3 == null) {
                str3 = "";
            }
            String strS = c24.S(str3, "www.");
            String strI0 = c24.i0(strS, ".", strS);
            if (c24.w(strI0, "voe", true)) {
                objA = "Voe";
            } else if (c24.w(strI0, "nupload", true)) {
                objA = "Nupload";
            } else if (c24.w(strI0, "waaw", true)) {
                objA = "Waaw";
            } else if (c24.w(strI0, "upstream", true)) {
                objA = "Upstream";
            } else if (c24.w(strI0, "streamtape", true)) {
                objA = "Streamtape";
            } else if (c24.J(strI0)) {
                objA = "Server";
            } else {
                int length = strI0.length();
                objA = strI0;
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt = strI0.charAt(0);
                    if (Character.isLowerCase(cCharAt)) {
                        Locale locale = Locale.ROOT;
                        xv1.e(locale, "ROOT");
                        strValueOf = p66.f(cCharAt, locale);
                    } else {
                        strValueOf = String.valueOf(cCharAt);
                    }
                    sb.append((Object) strValueOf);
                    String strSubstring = strI0.substring(1);
                    xv1.e(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    objA = sb.toString();
                }
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = str2;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSearchGenres(qj0<? super List<Genre>> qj0Var) {
        C03981 c03981;
        Object obj;
        String strD0;
        if (qj0Var instanceof C03981) {
            c03981 = (C03981) qj0Var;
            int i = c03981.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03981.label = i - Integer.MIN_VALUE;
            } else {
                c03981 = new C03981(qj0Var);
            }
        } else {
            c03981 = new C03981(qj0Var);
        }
        Object page = c03981.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03981.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesFlixService service = getService();
            String baseUrl2 = getBaseUrl();
            c03981.label = 1;
            page = service.getPage(baseUrl2, c03981);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("li.menu-item-has-children");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            String strX = c11Var.X();
            xv1.e(strX, "ownText(...)");
            if (c24.w(strX, "GÉNEROS", true)) {
                break;
            }
            strD0 = c11Var.d0();
            xv1.e(strD0, "text(...)");
        } while (!c24.w(strD0, "GÉNEROS", true));
        c11 c11Var2 = (c11) obj;
        Iterable<c11> iterableA0 = c11Var2 != null ? c11Var2.a0("a[href*='/genero/']") : null;
        if (iterableA0 == null) {
            iterableA0 = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var3 : iterableA0) {
            String strO = cd2.o(c11Var3, "href", "attr(...)");
            String strM = t00.m(c11Var3, "text(...)");
            Genre genre = (c24.J(strO) || c24.J(strM)) ? null : new Genre(strO, strM, null, 4, null);
            if (genre != null) {
                arrayList.add(genre);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((Genre) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    private final SeriesFlixService getService() {
        Object value = service$delegate.getValue();
        xv1.e(value, "getValue(...)");
        return (SeriesFlixService) value;
    }

    private final String normalizeImageUrl(String str) {
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (c24.J(string)) {
            return null;
        }
        if (k24.u(string, "//", false)) {
            return "https:".concat(string);
        }
        return k24.u(string, "/", false) ? t00.p(getBaseUrl(), string) : string;
    }

    private final String normalizeLanguageLabel(String str) {
        Locale locale = Locale.ROOT;
        xv1.e(locale, "ROOT");
        String upperCase = str.toUpperCase(locale);
        xv1.e(upperCase, "toUpperCase(...)");
        if (c24.w(upperCase, "LATINO", false)) {
            return "Latino";
        }
        if (c24.w(upperCase, "CASTELLANO", false) || c24.w(upperCase, "ESPANOL", false) || c24.w(upperCase, "ESPAÑOL", false)) {
            return "Castellano";
        }
        if (c24.w(upperCase, "SUBTITULADO", false) || c24.w(upperCase, "SUBTITLED", false)) {
            return "Subtitulado";
        }
        if (c24.J(str)) {
            return "Server";
        }
        String string = c24.p0(str).toString();
        if (string.length() <= 0) {
            return string;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = string.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.f(cCharAt, locale) : String.valueOf(cCharAt)));
        String strSubstring = string.substring(1);
        xv1.e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private final Episode parseEpisodeCard(c11 c11Var) {
        c11 c11VarB0;
        String strD0;
        String string;
        String str;
        Integer numK;
        c11 c11VarB1 = c11Var.b0("a[href*='/episodio/']");
        if (c11VarB1 == null || (c11VarB0 = c11Var.b0("h2.Title")) == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            return null;
        }
        c11 c11VarB2 = c11Var.b0("h2.Title");
        String strH = c11VarB2 != null ? c11VarB2.h("data-subtitle") : null;
        if (strH == null) {
            strH = "";
        }
        int iIntValue = 0;
        b92 b92VarA = b56.a(t00.x("(\\d+)x(\\d+)", "compile(...)", strH, "matcher(...)"), 0, strH);
        if (b92VarA != null && (str = (String) ic0.W(2, b92VarA.a())) != null && (numK = j24.k(str)) != null) {
            iIntValue = numK.intValue();
        }
        int i = iIntValue;
        String strO = cd2.o(c11VarB1, "href", "attr(...)");
        c11 c11VarB3 = c11Var.b0("img");
        String strNormalizeImageUrl = normalizeImageUrl(c11VarB3 != null ? c11VarB3.h("data-src") : null);
        if (strNormalizeImageUrl == null) {
            c11 c11VarB4 = c11Var.b0("img");
            strNormalizeImageUrl = normalizeImageUrl(c11VarB4 != null ? c11VarB4.h("src") : null);
        }
        return new Episode(strO, i, string, null, strNormalizeImageUrl, null, null, null, 232, null);
    }

    private final Integer parseRuntimeMinutes(String str) {
        Integer numK;
        String str2;
        Integer numK2;
        String str3;
        String str4;
        Integer numK3;
        int iY = hl0.y(2);
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!c24.J(string)) {
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("(\\d+)\\s*h", iY);
            xv1.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(string);
            xv1.e(matcher, "matcher(...)");
            int iIntValue = 0;
            b92 b92VarA = b56.a(matcher, 0, string);
            Pattern patternCompile2 = Pattern.compile("(\\d+)\\s*min", iY);
            xv1.e(patternCompile2, "compile(...)");
            Matcher matcher2 = patternCompile2.matcher(string);
            xv1.e(matcher2, "matcher(...)");
            b92 b92VarA2 = b56.a(matcher2, 0, string);
            int iIntValue2 = (b92VarA == null || (str4 = (String) ic0.W(1, b92VarA.a())) == null || (numK3 = j24.k(str4)) == null) ? 0 : numK3.intValue();
            if (b92VarA2 == null || (str3 = (String) ic0.W(1, b92VarA2.a())) == null || (numK = j24.k(str3)) == null) {
                StringBuilder sb = new StringBuilder();
                int length = string.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = string.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string2 = sb.toString();
                xv1.e(string2, "toString(...)");
                numK = j24.k(string2);
            }
            if (iIntValue2 > 0) {
                int i2 = iIntValue2 * 60;
                if (b92VarA2 != null && (str2 = (String) ic0.W(1, b92VarA2.a())) != null && (numK2 = j24.k(str2)) != null) {
                    iIntValue = numK2.intValue();
                }
                return Integer.valueOf(i2 + iIntValue);
            }
            if (numK != null) {
                return numK;
            }
        }
        return null;
    }

    private final TvShow parseShowCard(c11 c11Var) {
        c11 c11VarB0;
        String strD0;
        String string;
        String str;
        String strD1;
        String strD2;
        String strD3;
        c11 c11VarB1 = c11Var.b0("a[href*='/serie/']");
        if (c11VarB1 == null || (c11VarB0 = c11Var.b0("h2.Title")) == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            return null;
        }
        c11 c11VarB2 = c11Var.b0(".Description");
        String string2 = (c11VarB2 == null || (strD3 = c11VarB2.d0()) == null) ? null : c24.p0(strD3).toString();
        String strO = cd2.o(c11VarB1, "href", "attr(...)");
        c11 c11VarB3 = c11Var.b0(".Year, .Date");
        if (c11VarB3 == null || (strD2 = c11VarB3.d0()) == null || (string = c24.p0(strD2).toString()) == null) {
            c11 c11VarB4 = c11Var.b0("span.Date");
            if (c11VarB4 == null || (strD1 = c11VarB4.d0()) == null) {
                str = null;
            } else {
                String string3 = c24.p0(strD1).toString();
                str = string3;
            }
        } else {
            str = string3;
        }
        c11 c11VarB5 = c11Var.b0(".Time");
        Integer runtimeMinutes = parseRuntimeMinutes(c11VarB5 != null ? c11VarB5.d0() : null);
        c11 c11VarB6 = c11Var.b0("img");
        String strNormalizeImageUrl = normalizeImageUrl(c11VarB6 != null ? c11VarB6.h("data-src") : null);
        if (strNormalizeImageUrl == null) {
            c11 c11VarB7 = c11Var.b0("img");
            strNormalizeImageUrl = normalizeImageUrl(c11VarB7 != null ? c11VarB7.h("src") : null);
        }
        return new TvShow(strO, string, string2, str, runtimeMinutes, null, null, null, strNormalizeImageUrl, null, null, null, null, null, null, null, null, false, 261856, null);
    }

    private final TvShow parseTopItem(c11 c11Var) {
        c11 c11VarB0;
        String strD0;
        String string;
        c11 c11VarB1 = c11Var.b0("a[href*='/serie/']");
        if (c11VarB1 == null || (c11VarB0 = c11Var.b0("h2.Title")) == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            return null;
        }
        String strO = cd2.o(c11VarB1, "href", "attr(...)");
        c11 c11VarB2 = c11Var.b0("img");
        String strNormalizeImageUrl = normalizeImageUrl(c11VarB2 != null ? c11VarB2.h("data-src") : null);
        if (strNormalizeImageUrl == null) {
            c11 c11VarB3 = c11Var.b0("img");
            strNormalizeImageUrl = normalizeImageUrl(c11VarB3 != null ? c11VarB3.h("src") : null);
        }
        return new TvShow(strO, string, null, null, null, null, null, null, strNormalizeImageUrl, null, null, null, null, null, null, null, null, false, 261884, null);
    }

    private final String unwrapPlayableUrl(String str) throws UnsupportedEncodingException {
        String strH;
        xv1.f(str, "<this>");
        cq1 cq1VarC = null;
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
        }
        if (cq1VarC == null || (strH = cq1VarC.h("url")) == null) {
            return str;
        }
        String strDecode = URLDecoder.decode(strH, "UTF-8");
        xv1.e(strDecode, "decode(...)");
        return strDecode;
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
        SeriesFlixProvider seriesFlixProvider;
        String strH;
        String string;
        c11 c11VarB0;
        String strD0;
        String string2;
        Integer numK;
        String strD1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                seriesFlixProvider = this;
            } else {
                seriesFlixProvider = this;
                anonymousClass1 = seriesFlixProvider.new AnonymousClass1(qj0Var);
            }
        } else {
            seriesFlixProvider = this;
            anonymousClass1 = seriesFlixProvider.new AnonymousClass1(qj0Var);
        }
        Object page = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesFlixService service = seriesFlixProvider.getService();
            anonymousClass1.label = 1;
            page = service.getPage(str, anonymousClass1);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("section.SeasonBx .TPTblCn tr");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB1 = c11Var.b0(".MvTbTtl a[href]");
            Episode episode = null;
            episode = null;
            episode = null;
            episode = null;
            episode = null;
            episode = null;
            episode = null;
            if (c11VarB1 != null && (strH = c11VarB1.h("href")) != null && (string = c24.p0(strH).toString()) != null && (c11VarB0 = c11Var.b0(".Num")) != null && (strD0 = c11VarB0.d0()) != null && (string2 = c24.p0(strD0).toString()) != null && (numK = j24.k(string2)) != null) {
                int iIntValue = numK.intValue();
                c11 c11VarB2 = c11Var.b0(".MvTbTtl a[href]");
                String string3 = (c11VarB2 == null || (strD1 = c11VarB2.d0()) == null) ? null : c24.p0(strD1).toString();
                SeriesFlixProvider seriesFlixProvider2 = INSTANCE;
                c11 c11VarB3 = c11Var.b0(".MvTbImg img");
                String strNormalizeImageUrl = seriesFlixProvider2.normalizeImageUrl(c11VarB3 != null ? c11VarB3.h("data-src") : null);
                if (strNormalizeImageUrl == null) {
                    c11 c11VarB4 = c11Var.b0(".MvTbImg img");
                    strNormalizeImageUrl = seriesFlixProvider2.normalizeImageUrl(c11VarB4 != null ? c11VarB4.h("src") : null);
                }
                episode = new Episode(string, iIntValue, string3, null, strNormalizeImageUrl, null, null, null, 232, null);
            }
            if (episode != null) {
                arrayListU.add(episode);
            }
        }
        return arrayListU;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03951 c03951;
        String strQ;
        SeriesFlixProvider seriesFlixProvider;
        String strR;
        char cCharAt;
        String strValueOf;
        String strD0;
        if (qj0Var instanceof C03951) {
            c03951 = (C03951) qj0Var;
            int i2 = c03951.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03951.label = i2 - Integer.MIN_VALUE;
            } else {
                c03951 = new C03951(qj0Var);
            }
        } else {
            c03951 = new C03951(qj0Var);
        }
        Object page = c03951.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03951.label;
        if (i3 == 0) {
            o56.d(page);
            if (k24.u(str, "http", false) && i <= 1) {
                strQ = str;
            } else if (k24.u(str, "http", false)) {
                strQ = c24.s0(str, '/') + "/page/" + i + "/";
            } else if (i <= 1) {
                strQ = cd2.q(getBaseUrl(), "/genero/", c24.q0(str, '/'), "/");
            } else {
                strQ = getBaseUrl() + "/genero/" + c24.q0(str, '/') + "/page/" + i + "/";
            }
            SeriesFlixService service = getService();
            c03951.L$0 = this;
            c03951.L$1 = str;
            c03951.label = 1;
            page = service.getPage(strQ, c03951);
            if (page == tk0Var) {
                return tk0Var;
            }
            seriesFlixProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03951.L$1;
            seriesFlixProvider = (SeriesFlixProvider) c03951.L$0;
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        f11 f11VarA0 = bx0Var.a0("article.TPost.B");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            TvShow showCard = seriesFlixProvider.parseShowCard((c11) obj);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        c11 c11VarB0 = bx0Var.b0(".Top .Title, h1.Title, h1");
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (strR = c24.p0(strD0).toString()) == null) {
            strR = k24.r(c24.q0(c24.g0(str, '/'), '/'), '-', ' ');
            if (strR.length() > 0) {
                StringBuilder sb = new StringBuilder();
                cCharAt = strR.charAt(0);
                if (Character.isLowerCase(cCharAt)) {
                    Locale locale = Locale.ROOT;
                    xv1.e(locale, "ROOT");
                    strValueOf = p66.f(cCharAt, locale);
                } else {
                    strValueOf = String.valueOf(cCharAt);
                }
                sb.append((Object) strValueOf);
                String strSubstring = strR.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                strR = sb.toString();
            }
        } else {
            if (c24.J(strR)) {
                strR = null;
            }
            if (strR == null) {
                strR = k24.r(c24.q0(c24.g0(str, '/'), '/'), '-', ' ');
                if (strR.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    cCharAt = strR.charAt(0);
                    if (Character.isLowerCase(cCharAt)) {
                        Locale locale2 = Locale.ROOT;
                        xv1.e(locale2, "ROOT");
                        strValueOf = p66.f(cCharAt, locale2);
                    } else {
                        strValueOf = String.valueOf(cCharAt);
                    }
                    sb2.append((Object) strValueOf);
                    String strSubstring2 = strR.substring(1);
                    xv1.e(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    strR = sb2.toString();
                }
            }
        }
        return new Genre(str, strR, arrayListU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03961 c03961;
        ArrayList arrayList;
        String strD0;
        if (qj0Var instanceof C03961) {
            c03961 = (C03961) qj0Var;
            int i = c03961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03961.label = i - Integer.MIN_VALUE;
            } else {
                c03961 = new C03961(qj0Var);
            }
        } else {
            c03961 = new C03961(qj0Var);
        }
        Object page = c03961.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03961.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesFlixService service = getService();
            String baseUrl2 = getBaseUrl();
            c03961.label = 1;
            page = service.getPage(baseUrl2, c03961);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        ArrayList arrayList2 = new ArrayList();
        f11 f11VarA0 = ((bx0) page).a0("section");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0(".Top .Title, .Top h2, .Top h3");
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            if (string == null) {
                string = "";
            }
            if (!c24.J(string)) {
                if (c24.w(string, "Top 10", true)) {
                    f11 f11VarA1 = c11Var.a0("ul.hometop10 li.mvnew");
                    xv1.e(f11VarA1, "select(...)");
                    SeriesFlixProvider seriesFlixProvider = INSTANCE;
                    arrayList = new ArrayList();
                    int size2 = f11VarA1.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = f11VarA1.get(i4);
                        i4++;
                        TvShow topItem = seriesFlixProvider.parseTopItem((c11) obj2);
                        if (topItem != null) {
                            arrayList.add(topItem);
                        }
                    }
                } else if (c24.w(string, "Ultimos Episodios", true) || c24.w(string, "Últimos Episodios", true)) {
                    f11 f11VarA2 = c11Var.a0("article.TPost.B");
                    xv1.e(f11VarA2, "select(...)");
                    SeriesFlixProvider seriesFlixProvider2 = INSTANCE;
                    arrayList = new ArrayList();
                    int size3 = f11VarA2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = f11VarA2.get(i5);
                        i5++;
                        Episode episodeCard = seriesFlixProvider2.parseEpisodeCard((c11) obj3);
                        if (episodeCard != null) {
                            arrayList.add(episodeCard);
                        }
                    }
                } else {
                    f11 f11VarA3 = c11Var.a0("article.TPost.B");
                    xv1.e(f11VarA3, "select(...)");
                    SeriesFlixProvider seriesFlixProvider3 = INSTANCE;
                    arrayList = new ArrayList();
                    int size4 = f11VarA3.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = f11VarA3.get(i6);
                        i6++;
                        TvShow showCard = seriesFlixProvider3.parseShowCard((c11) obj4);
                        if (showCard != null) {
                            arrayList.add(showCard);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList2.add(new Category(string, arrayList));
                }
            }
        }
        return arrayList2;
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
        throw new UnsupportedOperationException("SeriesFlix is a series-only provider");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws UnsupportedEncodingException {
        C03971 c03971;
        String str2;
        SeriesFlixProvider seriesFlixProvider;
        String str3 = str;
        if (qj0Var instanceof C03971) {
            c03971 = (C03971) qj0Var;
            int i2 = c03971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03971.label = i2 - Integer.MIN_VALUE;
            } else {
                c03971 = new C03971(qj0Var);
            }
        } else {
            c03971 = new C03971(qj0Var);
        }
        Object page = c03971.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03971.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(page);
            if (i <= 1) {
                str2 = str3;
            } else {
                str2 = c24.s0(str3, '/') + "/page/" + i + "/";
            }
            SeriesFlixService service = getService();
            c03971.L$0 = this;
            c03971.L$1 = str3;
            c03971.label = 1;
            page = service.getPage(str2, c03971);
            if (page == tk0Var) {
                return tk0Var;
            }
            seriesFlixProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c03971.L$1;
            seriesFlixProvider = (SeriesFlixProvider) c03971.L$0;
            o56.d(page);
        }
        String str4 = str3;
        String strDecode = URLDecoder.decode(c24.h0(str4, "/"), "UTF-8");
        xv1.e(strDecode, "decode(...)");
        String strR = k24.r(strDecode, '+', ' ');
        f11 f11VarA0 = ((bx0) page).a0("article.TPost.B");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            TvShow showCard = seriesFlixProvider.parseShowCard((c11) obj);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        return new People(str4, strR, null, null, null, null, null, arrayListU, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) throws UnsupportedEncodingException {
        C03991 c03991;
        SeriesFlixProvider seriesFlixProvider;
        if (qj0Var instanceof C03991) {
            c03991 = (C03991) qj0Var;
            int i = c03991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03991.label = i - Integer.MIN_VALUE;
                seriesFlixProvider = this;
            } else {
                seriesFlixProvider = this;
                c03991 = seriesFlixProvider.new C03991(qj0Var);
            }
        } else {
            seriesFlixProvider = this;
            c03991 = seriesFlixProvider.new C03991(qj0Var);
        }
        Object page = c03991.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03991.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesFlixService service = seriesFlixProvider.getService();
            c03991.label = 1;
            page = service.getPage(str, c03991);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = ((bx0) page).a0(".optns-bx .drpdn");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            SeriesFlixProvider seriesFlixProvider2 = INSTANCE;
            c11 c11VarB0 = c11Var.b0("button.bstd");
            String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
            if (strD0 == null) {
                strD0 = "";
            }
            String strNormalizeLanguageLabel = seriesFlixProvider2.normalizeLanguageLabel(strD0);
            f11 f11VarA1 = c11Var.a0(".Button.sgty[data-url]");
            xv1.e(f11VarA1, "select(...)");
            int size2 = f11VarA1.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = f11VarA1.get(i5);
                i5++;
                int i6 = i4 + 1;
                if (i4 < 0) {
                    jc0.A();
                    throw null;
                }
                SeriesFlixProvider seriesFlixProvider3 = INSTANCE;
                String strH = ((c11) obj2).h("data-url");
                xv1.e(strH, "attr(...)");
                String strDecodeBase64Url = seriesFlixProvider3.decodeBase64Url(strH);
                if (strDecodeBase64Url != null) {
                    String strUnwrapPlayableUrl = seriesFlixProvider3.unwrapPlayableUrl(strDecodeBase64Url);
                    arrayList.add(new Video.Server(strUnwrapPlayableUrl, seriesFlixProvider3.buildServerLabel(strNormalizeLanguageLabel, seriesFlixProvider3.extractHostLabel(strUnwrapPlayableUrl), i6), strUnwrapPlayableUrl));
                }
                i4 = i6;
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList.get(i7);
            i7++;
            if (hashSet.add(((Video.Server) obj3).getId())) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0278  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:98:0x027b A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C04001 c04001;
        SeriesFlixProvider seriesFlixProvider;
        String str2;
        String str3;
        String str4;
        c11 c11VarB0;
        c11 c11VarB1;
        String strD0;
        int i;
        String str5;
        Season season;
        int iIntValue;
        String str6;
        String str7;
        Integer numK;
        String strD1;
        String strD2;
        String str8 = str;
        if (qj0Var instanceof C04001) {
            c04001 = (C04001) qj0Var;
            int i2 = c04001.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04001.label = i2 - Integer.MIN_VALUE;
            } else {
                c04001 = new C04001(qj0Var);
            }
        } else {
            c04001 = new C04001(qj0Var);
        }
        Object page = c04001.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04001.label;
        if (i3 == 0) {
            o56.d(page);
            SeriesFlixService service = getService();
            c04001.L$0 = this;
            c04001.L$1 = str8;
            c04001.label = 1;
            page = service.getPage(str8, c04001);
            if (page == tk0Var) {
                return tk0Var;
            }
            seriesFlixProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str8 = (String) c04001.L$1;
            seriesFlixProvider = (SeriesFlixProvider) c04001.L$0;
            o56.d(page);
        }
        String str9 = str8;
        c11 c11Var = (bx0) page;
        c11 c11VarB2 = c11Var.b0("article.TPost.A");
        if (c11VarB2 == null) {
            c11VarB2 = c11Var;
        }
        c11 c11VarB3 = c11VarB2.b0("h1.Title");
        String string = (c11VarB3 == null || (strD2 = c11VarB3.d0()) == null) ? null : c24.p0(c24.S(strD2, "Serie ")).toString();
        if (string == null) {
            string = "";
        }
        String str10 = string;
        c11 c11VarB4 = c11VarB2.b0(".Info");
        c11 c11VarB5 = c11VarB2.b0(".Description > p:not([class])");
        String string2 = (c11VarB5 == null || (strD1 = c11VarB5.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB6 = c11VarB2.b0(".Image img");
        String strNormalizeImageUrl = seriesFlixProvider.normalizeImageUrl(c11VarB6 != null ? c11VarB6.h("src") : null);
        f11 f11VarA0 = c11VarB2.a0(".Description .Genre a[href]");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            str2 = "attr(...)";
            str3 = "href";
            str4 = "text(...)";
            if (i5 >= size) {
                break;
            }
            Object obj = f11VarA0.get(i5);
            int i6 = i5 + 1;
            c11 c11Var2 = (c11) obj;
            arrayList.add(new Genre(cd2.o(c11Var2, "href", "attr(...)"), c24.s0(t00.m(c11Var2, "text(...)"), ','), null, 4, null));
            i5 = i6;
        }
        f11 f11VarA1 = c11VarB2.a0(".Description .Director a");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = f11VarA1.get(i7);
            i7++;
            f11 f11Var = f11VarA1;
            c11 c11Var3 = (c11) obj2;
            arrayList2.add(new People(t00.m(c11Var3, "text(...)"), t00.m(c11Var3, "text(...)"), null, null, null, null, null, null, 252, null));
            f11VarA1 = f11Var;
        }
        f11 f11VarA2 = c11VarB2.a0(".Description .Cast a");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
        int size3 = f11VarA2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = f11VarA2.get(i8);
            i8++;
            f11 f11Var2 = f11VarA2;
            c11 c11Var4 = (c11) obj3;
            arrayList3.add(new People(cd2.o(c11Var4, "href", "attr(...)"), c24.s0(t00.m(c11Var4, "text(...)"), ','), null, null, null, null, null, null, 252, null));
            size3 = size3;
            f11VarA2 = f11Var2;
            arrayList2 = arrayList2;
        }
        ArrayList arrayList4 = arrayList2;
        f11 f11VarA3 = c11Var.a0("a[href*='/temporada/']");
        ArrayList arrayListU = t00.u(f11VarA3, "select(...)");
        int size4 = f11VarA3.size();
        int i9 = 0;
        while (i9 < size4) {
            Object obj4 = f11VarA3.get(i9);
            i9++;
            c11 c11Var5 = (c11) obj4;
            ArrayList arrayList5 = arrayList;
            String strO = cd2.o(c11Var5, str3, str2);
            ni3 ni3Var = ni3.IGNORE_CASE;
            f11 f11Var3 = f11VarA3;
            ArrayList arrayList6 = arrayList3;
            Pattern patternCompile = Pattern.compile("Temporada\\s+(\\d+)", hl0.y(2));
            xv1.e(patternCompile, "compile(...)");
            String strD3 = c11Var5.d0();
            xv1.e(strD3, str4);
            Matcher matcher = patternCompile.matcher(strD3);
            String str11 = str4;
            xv1.e(matcher, "matcher(...)");
            String str12 = str3;
            b92 b92VarA = b56.a(matcher, i4, strD3);
            if (b92VarA == null || (str7 = (String) ic0.W(1, b92VarA.a())) == null || (numK = j24.k(str7)) == null) {
                Matcher matcherY = t00.y("-(\\d+)/?$", "compile(...)", strO, "input", strO);
                xv1.e(matcherY, "matcher(...)");
                i = 0;
                b92 b92VarA2 = b56.a(matcherY, 0, strO);
                Integer numK2 = (b92VarA2 == null || (str6 = (String) ic0.W(1, b92VarA2.a())) == null) ? null : j24.k(str6);
                if (numK2 != null) {
                    iIntValue = numK2.intValue();
                } else {
                    str5 = str2;
                    season = null;
                }
                if (season != null) {
                    arrayListU.add(season);
                }
                arrayList = arrayList5;
                str2 = str5;
                i4 = i;
                f11VarA3 = f11Var3;
                arrayList3 = arrayList6;
                str4 = str11;
                str3 = str12;
            } else {
                iIntValue = numK.intValue();
                i = 0;
            }
            str5 = str2;
            season = new Season(strO, iIntValue, cd2.l(iIntValue, "Temporada "), strNormalizeImageUrl, null, null, 48, null);
            if (season != null) {
                arrayListU.add(season);
            }
            arrayList = arrayList5;
            str2 = str5;
            i4 = i;
            f11VarA3 = f11Var3;
            arrayList3 = arrayList6;
            str4 = str11;
            str3 = str12;
        }
        int i10 = i4;
        ArrayList arrayList7 = arrayList3;
        ArrayList arrayList8 = arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList9 = new ArrayList();
        int size5 = arrayListU.size();
        while (i10 < size5) {
            Object obj5 = arrayListU.get(i10);
            i10++;
            if (hashSet.add(((Season) obj5).getId())) {
                arrayList9.add(obj5);
            }
        }
        return new TvShow(str9, str10, string2, (c11VarB4 == null || (c11VarB1 = c11VarB4.b0(".Date")) == null || (strD0 = c11VarB1.d0()) == null) ? null : c24.p0(strD0).toString(), seriesFlixProvider.parseRuntimeMinutes((c11VarB4 == null || (c11VarB0 = c11VarB4.b0(".Time")) == null) ? null : c11VarB0.d0()), null, null, null, strNormalizeImageUrl, strNormalizeImageUrl, null, null, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.SeriesFlixProvider$getTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, arrayList9), arrayList8, arrayList4, arrayList7, null, false, 199904, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C04011 c04011;
        SeriesFlixProvider seriesFlixProvider;
        if (qj0Var instanceof C04011) {
            c04011 = (C04011) qj0Var;
            int i2 = c04011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04011.label = i2 - Integer.MIN_VALUE;
            } else {
                c04011 = new C04011(qj0Var);
            }
        } else {
            c04011 = new C04011(qj0Var);
        }
        Object page = c04011.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04011.label;
        if (i3 == 0) {
            o56.d(page);
            SeriesFlixService service = getService();
            String strM = cd2.m(i, getBaseUrl(), "/peliculas-online/series-online/page/");
            c04011.L$0 = this;
            c04011.label = 1;
            page = service.getPage(strM, c04011);
            if (page == tk0Var) {
                return tk0Var;
            }
            seriesFlixProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seriesFlixProvider = (SeriesFlixProvider) c04011.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("article.TPost.B");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            TvShow showCard = seriesFlixProvider.parseShowCard((c11) obj);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        return arrayListU;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        if (r8 == r1) goto L29;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r6, int r7, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r8) throws java.io.UnsupportedEncodingException {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.streamflixreborn.streamflix.providers.SeriesFlixProvider.C04021
            if (r0 == 0) goto L13
            r0 = r8
            com.streamflixreborn.streamflix.providers.SeriesFlixProvider$search$1 r0 = (com.streamflixreborn.streamflix.providers.SeriesFlixProvider.C04021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.SeriesFlixProvider$search$1 r0 = new com.streamflixreborn.streamflix.providers.SeriesFlixProvider$search$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.o56.d(r8)
            goto L87
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.o56.d(r8)
            return r8
        L36:
            defpackage.o56.d(r8)
            boolean r8 = defpackage.c24.J(r6)
            if (r8 == 0) goto L49
            r0.label = r4
            java.lang.Object r6 = r5.getSearchGenres(r0)
            if (r6 != r1) goto L48
            goto L86
        L48:
            return r6
        L49:
            java.lang.String r8 = "UTF-8"
            java.lang.String r6 = java.net.URLEncoder.encode(r6, r8)
            java.lang.String r8 = "/?s="
            if (r7 > r4) goto L5c
            java.lang.String r7 = r5.getBaseUrl()
            java.lang.String r6 = defpackage.sc0.f(r7, r8, r6)
            goto L7a
        L5c:
            java.lang.String r2 = r5.getBaseUrl()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = "/page/"
            r4.append(r2)
            r4.append(r7)
            r4.append(r8)
            r4.append(r6)
            java.lang.String r6 = r4.toString()
        L7a:
            com.streamflixreborn.streamflix.providers.SeriesFlixProvider$SeriesFlixService r7 = r5.getService()
            r0.label = r3
            java.lang.Object r8 = r7.getPage(r6, r0)
            if (r8 != r1) goto L87
        L86:
            return r1
        L87:
            bx0 r8 = (defpackage.bx0) r8
            java.lang.String r6 = "article.TPost.B"
            f11 r6 = r8.a0(r6)
            java.lang.String r7 = "select(...)"
            java.util.ArrayList r7 = defpackage.t00.u(r6, r7)
            int r8 = r6.size()
            r0 = 0
        L9a:
            if (r0 >= r8) goto Lba
            java.lang.Object r1 = r6.get(r0)
            int r0 = r0 + 1
            c11 r1 = (defpackage.c11) r1
            com.streamflixreborn.streamflix.providers.SeriesFlixProvider r2 = com.streamflixreborn.streamflix.providers.SeriesFlixProvider.INSTANCE
            defpackage.xv1.c(r1)
            com.streamflixreborn.streamflix.models.TvShow r3 = r2.parseShowCard(r1)
            if (r3 == 0) goto Lb0
            goto Lb4
        Lb0:
            com.streamflixreborn.streamflix.models.Episode r3 = r2.parseEpisodeCard(r1)
        Lb4:
            if (r3 == 0) goto L9a
            r7.add(r3)
            goto L9a
        Lba:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SeriesFlixProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
