package com.streamflixreborn.streamflix.providers;

import android.content.Context;
import android.webkit.CookieManager;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.StreamFlixApp;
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
import com.streamflixreborn.streamflix.utils.ArtworkRequestHeaders;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cb1;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cu3;
import defpackage.d76;
import defpackage.dm3;
import defpackage.f11;
import defpackage.go2;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.mi3;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.oc0;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rn0;
import defpackage.rq2;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.uw0;
import defpackage.v66;
import defpackage.vr3;
import defpackage.w84;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.y72;
import defpackage.yg;
import java.net.URL;
import java.net.URLEncoder;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeOnlineNinjaProvider implements Provider {
    private static final long DOCUMENT_CACHE_TTL_MS = 120000;
    private static final String MAIN_HOST = "ww3.animeonline.ninja";
    private static final String TAG = "AnimeOnlineNinja";
    private static volatile String clearanceCookieHeader;
    private static WebViewResolver webViewResolver;
    public static final AnimeOnlineNinjaProvider INSTANCE = new AnimeOnlineNinjaProvider();
    private static final String name = "Anime Online Ninja";
    private static final String SITE_BASE_URL = "https://ww3.animeonline.ninja";
    private static final String baseUrl = SITE_BASE_URL;
    private static final String language = TranslateLanguage.SPANISH;
    private static final go2 providerMutex = new jo2();
    private static final ConcurrentHashMap<String, CachedDocument> documentCache = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class CachedDocument {
        private final bx0 document;
        private final long expiresAt;
        private final String finalUrl;

        public CachedDocument(bx0 bx0Var, String str, long j) {
            xv1.f(bx0Var, "document");
            xv1.f(str, "finalUrl");
            this.document = bx0Var;
            this.finalUrl = str;
            this.expiresAt = j;
        }

        public static /* synthetic */ CachedDocument copy$default(CachedDocument cachedDocument, bx0 bx0Var, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                bx0Var = cachedDocument.document;
            }
            if ((i & 2) != 0) {
                str = cachedDocument.finalUrl;
            }
            if ((i & 4) != 0) {
                j = cachedDocument.expiresAt;
            }
            return cachedDocument.copy(bx0Var, str, j);
        }

        public final bx0 component1() {
            return this.document;
        }

        public final String component2() {
            return this.finalUrl;
        }

        public final long component3() {
            return this.expiresAt;
        }

        public final CachedDocument copy(bx0 bx0Var, String str, long j) {
            xv1.f(bx0Var, "document");
            xv1.f(str, "finalUrl");
            return new CachedDocument(bx0Var, str, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedDocument)) {
                return false;
            }
            CachedDocument cachedDocument = (CachedDocument) obj;
            return xv1.a(this.document, cachedDocument.document) && xv1.a(this.finalUrl, cachedDocument.finalUrl) && this.expiresAt == cachedDocument.expiresAt;
        }

        public final bx0 getDocument() {
            return this.document;
        }

        public final long getExpiresAt() {
            return this.expiresAt;
        }

        public final String getFinalUrl() {
            return this.finalUrl;
        }

        public int hashCode() {
            return Long.hashCode(this.expiresAt) + sc0.c(this.document.hashCode() * 31, 31, this.finalUrl);
        }

        public String toString() {
            bx0 bx0Var = this.document;
            String str = this.finalUrl;
            long j = this.expiresAt;
            StringBuilder sb = new StringBuilder("CachedDocument(document=");
            sb.append(bx0Var);
            sb.append(", finalUrl=");
            sb.append(str);
            sb.append(", expiresAt=");
            return cd2.t(sb, j, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ChallengeRequiredException extends IllegalStateException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChallengeRequiredException(String str) {
            super(str);
            xv1.f(str, "message");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$fetchJson$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {151}, m = "fetchJson")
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
            return AnimeOnlineNinjaProvider.this.fetchJson(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getDocument$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {1004, 81}, m = "getDocument")
    public static final class C00501 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00501(qj0<? super C00501> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getDocument(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {308}, m = "getEpisodesBySeason")
    public static final class C00511 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C00511(qj0<? super C00511> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {351}, m = "getGenre")
    public static final class C00521 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00521(qj0<? super C00521> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {214}, m = "getHome")
    public static final class C00531 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00531(qj0<? super C00531> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getJsonBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {1004, 162}, m = "getJsonBody")
    public static final class C00541 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00541(qj0<? super C00541> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getJsonBody(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getListing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {440}, m = "getListing")
    public static final class C00551 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00551(qj0<? super C00551> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getListing(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {256}, m = "getMovie")
    public static final class C00561 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00561(qj0<? super C00561> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {247}, m = "getMovies")
    public static final class C00571 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00571(qj0<? super C00571> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {378, 379, 390, 394}, m = "getServers")
    public static final class C00581 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C00581(qj0<? super C00581> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {276}, m = "getTvShow")
    public static final class C00591 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00591(qj0<? super C00591> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {251}, m = "getTvShows")
    public static final class C00601 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00601(qj0<? super C00601> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$resolveServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {1003, 769}, m = "resolveServers")
    public static final class C00611 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00611(qj0<? super C00611> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.resolveServers(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider", f = "AnimeOnlineNinjaProvider.kt", l = {242}, m = "search")
    public static final class C00621 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00621(qj0<? super C00621> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeOnlineNinjaProvider.this.search(null, 0, this);
        }
    }

    private AnimeOnlineNinjaProvider() {
    }

    private final String artworkUrl(String str, String str2) {
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (c24.J(string)) {
            return null;
        }
        if (k24.u(string, "//", false)) {
            string = "https:".concat(string);
        } else if (!k24.u(string, "http", true)) {
            string = k24.u(string, "/", false) ? t00.p(getBaseUrl(), string) : sc0.f(getBaseUrl(), "/", string);
        }
        return ArtworkRequestHeaders.INSTANCE.withHeaders(string, str2, SITE_BASE_URL, NetworkClient.USER_AGENT, "image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8", currentClearanceCookie());
    }

    public static /* synthetic */ String artworkUrl$default(AnimeOnlineNinjaProvider animeOnlineNinjaProvider, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = animeOnlineNinjaProvider.getBaseUrl();
        }
        return animeOnlineNinjaProvider.artworkUrl(str, str2);
    }

    private final void cacheDocument(String str, bx0 bx0Var) {
        documentCache.put(str, new CachedDocument(bx0Var.clone(), bx0Var.l(), System.currentTimeMillis() + DOCUMENT_CACHE_TTL_MS));
    }

    private final CachedDocument cachedDocument(String str) {
        ConcurrentHashMap<String, CachedDocument> concurrentHashMap = documentCache;
        CachedDocument cachedDocument = concurrentHashMap.get(str);
        if (cachedDocument == null) {
            return null;
        }
        if (cachedDocument.getExpiresAt() >= System.currentTimeMillis()) {
            return cachedDocument;
        }
        concurrentHashMap.remove(str);
        return null;
    }

    private final String cleanOverviewText(String str, String str2) {
        String lowerCase;
        String strReplaceAll = t00.y("\\s+", "compile(...)", str, "input", str).replaceAll(" ");
        xv1.e(strReplaceAll, "replaceAll(...)");
        String string = c24.p0(strReplaceAll).toString();
        if (!c24.J(string) && string.length() >= 60) {
            Locale locale = Locale.ROOT;
            String lowerCase2 = string.toLowerCase(locale);
            xv1.e(lowerCase2, "toLowerCase(...)");
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("^ver\\s+.+\\s+(online|mega|sub español|audio español)", hl0.y(2));
            xv1.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(string).find() && (!c24.w(lowerCase2, "sakura mail", false) || !c24.w(lowerCase2, "online", false) || !c24.w(lowerCase2, "descargar", false) || !c24.w(lowerCase2, "mega", false))) {
                if (str2 != null) {
                    lowerCase = str2.toLowerCase(locale);
                    xv1.e(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (!lowerCase2.equals(lowerCase)) {
                    return string;
                }
            }
        }
        return null;
    }

    private final String cleanTitle(String str) {
        String strR = cd2.r("\\s*【.*?】\\s*", "compile(...)", c24.S(c24.i0(str, "|", str), "▷"), " ", "replaceAll(...)");
        Pattern patternCompile = Pattern.compile("\\s+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strR).replaceAll(" ");
        xv1.e(strReplaceAll, "replaceAll(...)");
        return c24.p0(strReplaceAll).toString();
    }

    private final String currentClearanceCookie() {
        String cookie;
        String strCookieHeader = AnimeOnlineNinjaClearanceStore.INSTANCE.cookieHeader();
        if (strCookieHeader != null) {
            if (c24.J(strCookieHeader)) {
                strCookieHeader = null;
            }
            if (strCookieHeader != null) {
                clearanceCookieHeader = strCookieHeader;
                return strCookieHeader;
            }
        }
        String str = clearanceCookieHeader;
        if (str != null) {
            if (c24.J(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = jc0.v("https://ww3.animeonline.ninja/", SITE_BASE_URL, t00.p(getBaseUrl(), "/"), getBaseUrl()).iterator();
        do {
            if (!it.hasNext()) {
                cookie = null;
                break;
            }
            cookie = cookieManager.getCookie((String) it.next());
            if (cookie == null || c24.J(cookie)) {
                cookie = null;
            }
        } while (cookie == null);
        if (cookie == null) {
            return null;
        }
        clearanceCookieHeader = cookie;
        AnimeOnlineNinjaClearanceStore.INSTANCE.update(cookie);
        return cookie;
    }

    private final String extractDetailTitle(bx0 bx0Var) {
        String strO;
        c11 c11VarB0 = bx0Var.b0(".sheader .data h1, .sheader h1, #single h1, main h1, h1[itemprop='name'], meta[property='og:title'], meta[name='twitter:title']");
        if (c11VarB0 != null) {
            strO = k24.n(c11VarB0.U.R, "meta") ? cd2.o(c11VarB0, "content", "attr(...)") : t00.m(c11VarB0, "text(...)");
        } else {
            strO = null;
        }
        return strO == null ? "" : strO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractJsonBody(String str) {
        Iterator it = cu3.i(ni3.IGNORE_CASE, ni3.DOT_MATCHES_ALL).iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((ni3) ((cb1) it.next())).R;
        }
        Pattern patternCompile = Pattern.compile("<pre[^>]*>(.*?)</pre>", hl0.y(i));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        String str2 = b92VarD != null ? (String) ic0.W(1, b92VarD.a()) : null;
        if (str2 != null) {
            str = str2;
        }
        String strD0 = mx2.b(str, "").d0();
        xv1.e(strD0, "text(...)");
        return c24.p0(strD0).toString();
    }

    private final String extractOverview(bx0 bx0Var, String str) {
        String strH;
        String string;
        String strExtractSynopsisText = extractSynopsisText(bx0Var, str);
        if (strExtractSynopsisText != null) {
            if (c24.J(strExtractSynopsisText)) {
                strExtractSynopsisText = null;
            }
            if (strExtractSynopsisText != null) {
                return strExtractSynopsisText;
            }
        }
        c11 c11VarB0 = bx0Var.b0("meta[name='description']");
        if (c11VarB0 == null || (strH = c11VarB0.h("content")) == null || (string = c24.p0(strH).toString()) == null || c24.J(string)) {
            return null;
        }
        return string;
    }

    private final String extractSynopsisText(bx0 bx0Var, String str) {
        Object obj;
        c11 c11VarB0;
        String strCleanOverviewText;
        f11 f11VarA0;
        String string;
        f11 f11VarA1 = bx0Var.a0("*");
        xv1.e(f11VarA1, "select(...)");
        int size = f11VarA1.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA1.get(i2);
            i2++;
            String strX = ((c11) obj).X();
            xv1.e(strX, "ownText(...)");
            string = c24.p0(strX).toString();
            if (k24.n(string, "Sinopsis")) {
                break;
            }
        } while (!k24.u(string, "Sinopsis", true));
        c11 c11Var = (c11) obj;
        if (c11Var != null) {
            c11 c11VarW = c11Var.W();
            if (c11VarW == null || !c11VarW.P().contains("wp-content")) {
                c11 c11Var2 = (c11) c11Var.R;
                if (c11Var2 == null || !c11Var2.P().contains("wp-content")) {
                    c11 c11VarW2 = c11Var.W();
                    if (c11VarW2 == null || (c11VarB0 = c11VarW2.b0(".wp-content")) == null) {
                        c11 c11Var3 = (c11) c11Var.R;
                        c11VarB0 = c11Var3 != null ? c11Var3.b0(".wp-content") : null;
                    }
                } else {
                    c11VarB0 = (c11) c11Var.R;
                }
            } else {
                c11VarB0 = c11Var.W();
            }
            if (c11VarB0 != null && (f11VarA0 = c11VarB0.a0("p, li")) != null) {
                int size2 = f11VarA0.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = f11VarA0.get(i3);
                    i3++;
                    String strCleanOverviewText2 = INSTANCE.cleanOverviewText(t00.m((c11) obj2, "text(...)"), str);
                    if (strCleanOverviewText2 != null) {
                        return strCleanOverviewText2;
                    }
                }
            }
            c11 c11VarW3 = c11Var.W();
            while (c11VarW3 != null) {
                w84 w84Var = c11VarW3.U;
                if (i >= 10) {
                    break;
                }
                if ((k24.n(w84Var.R, "p") || k24.n(w84Var.R, "li")) && (strCleanOverviewText = cleanOverviewText(t00.m(c11VarW3, "text(...)"), str)) != null) {
                    return strCleanOverviewText;
                }
                c11VarW3 = c11VarW3.W();
                i++;
            }
        }
        return null;
    }

    private final bx0 fetchDocumentDirect(String str) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", NetworkClient.USER_AGENT);
        ck3Var.d("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        ck3Var.d("Accept-Language", "es-ES,es;q=0.9,en-US;q=0.8,en;q=0.7");
        ck3Var.d("Referer", str);
        String strCurrentClearanceCookie = currentClearanceCookie();
        if (strCurrentClearanceCookie != null) {
            if (c24.J(strCurrentClearanceCookie)) {
                strCurrentClearanceCookie = null;
            }
            if (strCurrentClearanceCookie != null) {
                ck3Var.d("Cookie", strCurrentClearanceCookie);
            }
        }
        ul3 ul3VarG = NetworkClient.INSTANCE.getDefault().b(ck3Var.b()).g();
        try {
            wl3 wl3Var = ul3VarG.X;
            String strQ = wl3Var != null ? wl3Var.q() : null;
            if (strQ == null) {
                strQ = "";
            }
            if (ul3VarG.f() && !c24.J(strQ)) {
                AnimeOnlineNinjaProvider animeOnlineNinjaProvider = INSTANCE;
                if (!animeOnlineNinjaProvider.requiresClearance(strQ) && animeOnlineNinjaProvider.hasUsableSiteContent(strQ, str)) {
                    String str2 = ul3VarG.R.a.i;
                    bx0 bx0VarB = mx2.b(strQ, str2);
                    bx0VarB.L(str2);
                    ul3VarG.close();
                    return bx0VarB;
                }
                ul3VarG.close();
                return null;
            }
            ul3VarG.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchJson(String str, qj0<? super tw1> qj0Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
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
        Object jsonBody = anonymousClass1.result;
        Object obj = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(jsonBody);
            anonymousClass1.label = 1;
            jsonBody = getJsonBody(str, anonymousClass1);
            if (jsonBody == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(jsonBody);
        }
        return new tw1((String) jsonBody);
    }

    private final String fetchJsonDirect(String str) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", NetworkClient.USER_AGENT);
        ck3Var.d("Accept", "application/json,text/plain,*/*");
        ck3Var.d("Accept-Language", "es-ES,es;q=0.9,en-US;q=0.8,en;q=0.7");
        ck3Var.d("Referer", str);
        String strCurrentClearanceCookie = currentClearanceCookie();
        if (strCurrentClearanceCookie != null) {
            if (c24.J(strCurrentClearanceCookie)) {
                strCurrentClearanceCookie = null;
            }
            if (strCurrentClearanceCookie != null) {
                ck3Var.d("Cookie", strCurrentClearanceCookie);
            }
        }
        ul3 ul3VarG = NetworkClient.INSTANCE.getDefault().b(ck3Var.b()).g();
        try {
            wl3 wl3Var = ul3VarG.X;
            String strQ = wl3Var != null ? wl3Var.q() : null;
            if (strQ == null) {
                strQ = "";
            }
            if (ul3VarG.f() && !c24.J(strQ)) {
                if (INSTANCE.requiresClearance(strQ)) {
                    ul3VarG.close();
                    return null;
                }
                String string = c24.p0(strQ).toString();
                String str2 = (k24.u(string, "{", false) || k24.u(string, "[", false)) ? string : null;
                ul3VarG.close();
                return str2;
            }
            ul3VarG.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [bx0, java.lang.Object, rq2] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider] */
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
    public final Object getDocument(String str, qj0<? super bx0> qj0Var) throws Throwable {
        C00501 c00501;
        Object objA;
        go2 go2Var;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        ?? r2;
        ?? r4;
        ?? r3;
        WebViewResolver.Result result;
        String finalUrl;
        ?? r5;
        ?? r6 = str;
        if (qj0Var instanceof C00501) {
            c00501 = (C00501) qj0Var;
            int i = c00501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00501.label = i - Integer.MIN_VALUE;
            } else {
                c00501 = new C00501(qj0Var);
            }
        } else {
            c00501 = new C00501(qj0Var);
        }
        C00501 c00502 = c00501;
        Object obj = c00502.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00502.label;
        try {
            try {
                if (i2 == 0) {
                    o56.d(obj);
                    CachedDocument cachedDocument = cachedDocument(str);
                    if (cachedDocument != null) {
                        bx0 bx0VarClone = cachedDocument.getDocument().clone();
                        bx0VarClone.L(cachedDocument.getFinalUrl());
                        return bx0VarClone;
                    }
                    try {
                        objA = fetchDocumentDirect(str);
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    bx0 bx0Var = (bx0) objA;
                    if (bx0Var != null) {
                        INSTANCE.cacheDocument(r6, bx0Var);
                        return bx0Var.clone();
                    }
                    go2 go2Var2 = providerMutex;
                    c00502.L$0 = this;
                    c00502.L$1 = r6;
                    c00502.L$2 = go2Var2;
                    c00502.label = 1;
                    jo2 jo2Var = (jo2) go2Var2;
                    if (jo2Var.d(c00502) != tk0Var) {
                        go2Var = jo2Var;
                        animeOnlineNinjaProvider = this;
                        r2 = r6;
                    }
                    return tk0Var;
                }
                if (i2 == 1) {
                    go2 go2Var3 = (go2) c00502.L$2;
                    String str2 = (String) c00502.L$1;
                    AnimeOnlineNinjaProvider animeOnlineNinjaProvider2 = (AnimeOnlineNinjaProvider) c00502.L$0;
                    o56.d(obj);
                    go2Var = go2Var3;
                    r2 = str2;
                    animeOnlineNinjaProvider = animeOnlineNinjaProvider2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    go2 go2Var4 = (go2) c00502.L$2;
                    String str3 = (String) c00502.L$1;
                    AnimeOnlineNinjaProvider animeOnlineNinjaProvider3 = (AnimeOnlineNinjaProvider) c00502.L$0;
                    o56.d(obj);
                    r6 = go2Var4;
                    r3 = str3;
                    r4 = animeOnlineNinjaProvider3;
                }
                result = (WebViewResolver.Result) obj;
                ((jo2) r6).e(null);
                finalUrl = result.getFinalUrl();
                r5 = finalUrl;
                if (finalUrl == null) {
                    r5 = r3;
                }
                if (!r4.requiresClearance(result.getHtml()) || !r4.hasUsableSiteContent(result.getHtml(), r5)) {
                    throw new ChallengeRequiredException(t00.z("AnimeOnline Ninja WebView did not reach usable content for ", r3));
                }
                r4.promoteClearanceCookies(r5);
                ?? B = mx2.b(result.getHtml(), r5);
                B.L(r5);
                INSTANCE.cacheDocument(r3, B);
                return B;
                ?? r7 = INSTANCE;
                WebViewResolver resolver = r7.getResolver();
                Map<String, String> mapPageHeaders = r7.pageHeaders(r2);
                AnimeOnlineNinjaProvider$getDocument$result$1$1 animeOnlineNinjaProvider$getDocument$result$1$1 = AnimeOnlineNinjaProvider$getDocument$result$1$1.INSTANCE;
                c00502.L$0 = animeOnlineNinjaProvider;
                c00502.L$1 = r2;
                c00502.L$2 = go2Var;
                c00502.label = 2;
                ?? r8 = r2;
                r6 = go2Var;
                Object result$default = WebViewResolver.getResult$default(resolver, r8, mapPageHeaders, animeOnlineNinjaProvider$getDocument$result$1$1, null, null, null, false, c00502, 120, null);
                if (result$default != tk0Var) {
                    r4 = animeOnlineNinjaProvider;
                    obj = result$default;
                    r3 = r8;
                    result = (WebViewResolver.Result) obj;
                    ((jo2) r6).e(null);
                    finalUrl = result.getFinalUrl();
                    r5 = finalUrl;
                    if (finalUrl == null) {
                        r5 = r3;
                    }
                    if (!r4.requiresClearance(result.getHtml())) {
                    }
                    throw new ChallengeRequiredException(t00.z("AnimeOnline Ninja WebView did not reach usable content for ", r3));
                }
                return tk0Var;
            } catch (Throwable th2) {
                th = th2;
                r6 = go2Var;
                ((jo2) r6).e(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object getJsonBody(String str, qj0<? super String> qj0Var) throws Throwable {
        C00541 c00541;
        Object objA;
        String str2;
        go2 go2Var;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        go2 go2Var2;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider2;
        String str3;
        String strExtractJsonBody;
        if (qj0Var instanceof C00541) {
            c00541 = (C00541) qj0Var;
            int i = c00541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00541.label = i - Integer.MIN_VALUE;
            } else {
                c00541 = new C00541(qj0Var);
            }
        } else {
            c00541 = new C00541(qj0Var);
        }
        C00541 c00542 = c00541;
        Object obj = c00542.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00542.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                try {
                    objA = fetchJsonDirect(str);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                String str4 = (String) objA;
                if (str4 != null) {
                    return str4;
                }
                go2 go2Var3 = providerMutex;
                c00542.L$0 = this;
                str2 = str;
                c00542.L$1 = str2;
                c00542.L$2 = go2Var3;
                c00542.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                if (jo2Var.d(c00542) != tk0Var) {
                    go2Var = jo2Var;
                    animeOnlineNinjaProvider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c00542.L$2;
                str3 = (String) c00542.L$1;
                animeOnlineNinjaProvider2 = (AnimeOnlineNinjaProvider) c00542.L$0;
                try {
                    o56.d(obj);
                    WebViewResolver.Result result = (WebViewResolver.Result) obj;
                    ((jo2) go2Var2).e(null);
                    strExtractJsonBody = animeOnlineNinjaProvider2.extractJsonBody(result.getHtml());
                    if (animeOnlineNinjaProvider2.requiresClearance(strExtractJsonBody)) {
                        throw new ChallengeRequiredException(t00.z("AnimeOnline Ninja Cloudflare challenge detected for ", str3));
                    }
                    return strExtractJsonBody;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var4 = (go2) c00542.L$2;
            String str5 = (String) c00542.L$1;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider3 = (AnimeOnlineNinjaProvider) c00542.L$0;
            o56.d(obj);
            go2Var = go2Var4;
            str2 = str5;
            animeOnlineNinjaProvider = animeOnlineNinjaProvider3;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider4 = INSTANCE;
            WebViewResolver resolver = animeOnlineNinjaProvider4.getResolver();
            Map<String, String> mapPageHeaders = animeOnlineNinjaProvider4.pageHeaders(str2);
            AnimeOnlineNinjaProvider$getJsonBody$result$1$1 animeOnlineNinjaProvider$getJsonBody$result$1$1 = AnimeOnlineNinjaProvider$getJsonBody$result$1$1.INSTANCE;
            c00542.L$0 = animeOnlineNinjaProvider;
            c00542.L$1 = str2;
            c00542.L$2 = go2Var;
            c00542.label = 2;
            String str6 = str2;
            Object result$default = WebViewResolver.getResult$default(resolver, str6, mapPageHeaders, animeOnlineNinjaProvider$getJsonBody$result$1$1, null, null, null, false, c00542, 120, null);
            if (result$default != tk0Var) {
                animeOnlineNinjaProvider2 = animeOnlineNinjaProvider;
                obj = result$default;
                str3 = str6;
                go2Var2 = go2Var;
                WebViewResolver.Result result2 = (WebViewResolver.Result) obj;
                ((jo2) go2Var2).e(null);
                strExtractJsonBody = animeOnlineNinjaProvider2.extractJsonBody(result2.getHtml());
                if (animeOnlineNinjaProvider2.requiresClearance(strExtractJsonBody)) {
                    return strExtractJsonBody;
                }
                throw new ChallengeRequiredException(t00.z("AnimeOnline Ninja Cloudflare challenge detected for ", str3));
            }
            return tk0Var;
        } catch (Throwable th3) {
            th = th3;
            go2Var2 = go2Var;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getListing(String str, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Throwable {
        C00551 c00551;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        if (qj0Var instanceof C00551) {
            c00551 = (C00551) qj0Var;
            int i = c00551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00551.label = i - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(qj0Var);
            }
        } else {
            c00551 = new C00551(qj0Var);
        }
        Object document = c00551.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00551.label;
        if (i2 == 0) {
            o56.d(document);
            c00551.L$0 = this;
            c00551.label = 1;
            document = getDocument(str, c00551);
            if (document == tk0Var) {
                return tk0Var;
            }
            animeOnlineNinjaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animeOnlineNinjaProvider = (AnimeOnlineNinjaProvider) c00551.L$0;
            o56.d(document);
        }
        return animeOnlineNinjaProvider.parseListingItems((c11) document);
    }

    private final WebViewResolver getResolver() {
        WebViewResolver webViewResolver2 = webViewResolver;
        if (webViewResolver2 != null) {
            return webViewResolver2;
        }
        WebViewResolver webViewResolver3 = new WebViewResolver(StreamFlixApp.INSTANCE.getInstance());
        webViewResolver = webViewResolver3;
        return webViewResolver3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasUsableSiteContent(String str, String str2) {
        return str.length() >= 1000 && (!c24.w(str2, "/wp-json/", true) ? !(c24.w(str, "wp-content", true) || c24.w(str, "dooplay", true) || c24.w(str, "TPost", true) || c24.w(str, "result-item", true) || c24.w(str, "module", true) || c24.w(str, "episodios", true) || c24.w(str, "post-", true)) : !(k24.u(c24.t0(str).toString(), "{", false) || k24.u(c24.t0(str).toString(), "[", false)));
    }

    private final String hostLabel(String str, int i) {
        Object objA;
        try {
            String host = new URL(str).getHost();
            xv1.e(host, "getHost(...)");
            String strS = c24.S(host, "www.");
            String strI0 = c24.i0(strS, ".", strS);
            int length = strI0.length();
            objA = strI0;
            if (length > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strI0.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                xv1.e(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String strSubstring = strI0.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                objA = sb.toString();
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        boolean z = objA instanceof dm3;
        Object obj = objA;
        if (z) {
            obj = null;
        }
        String str2 = (String) obj;
        return str2 == null ? cd2.l(i, "Server ") : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String itemKey(AppAdapter.Item item) {
        if (item instanceof Movie) {
            return t00.z("movie:", ((Movie) item).getId());
        }
        if (item instanceof TvShow) {
            return t00.z("tv:", ((TvShow) item).getId());
        }
        return item instanceof Genre ? t00.z("genre:", ((Genre) item).getId()) : item.toString();
    }

    private final String listingUrl(String str, int i) {
        if (i <= 1) {
            return cd2.q(getBaseUrl(), "/", str, "/");
        }
        return getBaseUrl() + "/" + str + "/page/" + i + "/";
    }

    private final String normalizeId(String str, String str2) {
        return c24.T(c24.q0(c24.f0(str, str2, str), '/'), "/");
    }

    private final Map<String, String> pageHeaders(String str) {
        y72 y72Var = new y72();
        y72Var.put("User-Agent", NetworkClient.USER_AGENT);
        y72Var.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        y72Var.put("Accept-Language", "es-ES,es;q=0.9,en-US;q=0.8,en;q=0.7");
        y72Var.put("Referer", str);
        String strCurrentClearanceCookie = INSTANCE.currentClearanceCookie();
        if (strCurrentClearanceCookie != null) {
            if (c24.J(strCurrentClearanceCookie)) {
                strCurrentClearanceCookie = null;
            }
            if (strCurrentClearanceCookie != null) {
                y72Var.put("Cookie", strCurrentClearanceCookie);
            }
        }
        return y72Var.b();
    }

    private final String parentTvShowId(String str, String str2) {
        int iY = hl0.y(2);
        String strReplaceAll = "";
        if (c24.w(str, "/temporada/", true)) {
            String strNormalizeId = normalizeId(str, "/temporada/");
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("-temporada-\\d+$", iY);
            xv1.e(patternCompile, "compile(...)");
            xv1.f(strNormalizeId, "input");
            strReplaceAll = patternCompile.matcher(strNormalizeId).replaceAll("");
            xv1.e(strReplaceAll, "replaceAll(...)");
        } else if (c24.w(str, "/episodio/", true)) {
            String strNormalizeId2 = normalizeId(str, "/episodio/");
            ni3 ni3Var2 = ni3.IGNORE_CASE;
            Pattern patternCompile2 = Pattern.compile("-cap-\\d+$", iY);
            xv1.e(patternCompile2, "compile(...)");
            xv1.f(strNormalizeId2, "input");
            strReplaceAll = patternCompile2.matcher(strNormalizeId2).replaceAll("");
            xv1.e(strReplaceAll, "replaceAll(...)");
        }
        return c24.J(strReplaceAll) ? INSTANCE.slugify(str2) : strReplaceAll;
    }

    private final List<Category> parseHomeCategories(bx0 bx0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Category category : parseHomeModules(bx0Var)) {
            linkedHashMap.putIfAbsent(category.getName(), category);
        }
        ArrayList arrayList = (ArrayList) yg.v(new Category[]{parseHomeSection(bx0Var, "#featured-titles", ""), parseHomeSection(bx0Var, "#dt-episodes", "ÚLTIMOS EPISODIOS"), parseHomeSection(bx0Var, "#slider-movies-tvshows", "EN EMISIÓN 🔥 RECOMENDADOS"), parseHomeSection(bx0Var, "#slider-tvshows", "ÚLTIMOS ANIMES AGREGADOS 💥"), parseHomeSection(bx0Var, "#slider-movies", "ÚLTIMAS PELICULAS AGREGADAS 🎬"), parseHomeSection(bx0Var, "#dt-seasons", "TEMPORADAS 📺")});
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Category category2 = (Category) obj;
            linkedHashMap.putIfAbsent(category2.getName(), category2);
        }
        Collection collectionValues = linkedHashMap.values();
        xv1.e(collectionValues, "<get-values>(...)");
        return ic0.w0(collectionValues);
    }

    private final List<Category> parseHomeModules(bx0 bx0Var) {
        String strD0;
        String string;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        String strCleanTitle;
        f11 f11VarA0 = bx0Var.a0(".module header");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("h1, h2, h3");
            Category category = null;
            if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(strD0).toString()) != null && (strCleanTitle = (animeOnlineNinjaProvider = INSTANCE).cleanTitle(string)) != null) {
                if (c24.J(strCleanTitle)) {
                    strCleanTitle = null;
                }
                if (strCleanTitle != null) {
                    vr3 vr3VarI = as3.i(c11Var.W(), AnimeOnlineNinjaProvider$parseHomeModules$1$items$1.INSTANCE);
                    AnimeOnlineNinjaProvider$parseHomeModules$1$items$2 animeOnlineNinjaProvider$parseHomeModules$1$items$2 = AnimeOnlineNinjaProvider$parseHomeModules$1$items$2.INSTANCE;
                    xv1.f(animeOnlineNinjaProvider$parseHomeModules$1$items$2, "predicate");
                    List listO = as3.o(as3.c(as3.h(new uw0(vr3VarI, animeOnlineNinjaProvider$parseHomeModules$1$items$2, 1), AnimeOnlineNinjaProvider$parseHomeModules$1$items$3.INSTANCE), new AnimeOnlineNinjaProvider$parseHomeModules$1$items$4(animeOnlineNinjaProvider)));
                    if (listO.isEmpty()) {
                        listO = null;
                    }
                    if (listO != null) {
                        category = new Category(strCleanTitle, listO);
                    }
                }
            }
            if (category != null) {
                arrayListU.add(category);
            }
        }
        return arrayListU;
    }

    private final Category parseHomeSection(bx0 bx0Var, String str, String str2) {
        c11 c11VarB0 = bx0Var.b0(str);
        if (c11VarB0 == null) {
            return null;
        }
        List<AppAdapter.Item> listingItems = parseListingItems(c11VarB0);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listingItems) {
            if (hashSet.add(itemKey((AppAdapter.Item) obj))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList != null) {
            return new Category(str2, arrayList);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    private final AppAdapter.Item parseListingItem(c11 c11Var) {
        String strArtworkUrl;
        String strH;
        String strD0;
        c11 c11VarB0 = c11Var.b0("a[href]");
        if (c11VarB0 != null) {
            String strE = c11VarB0.e("href");
            if (c24.J(strE)) {
                strE = c11VarB0.h("href");
            }
            xv1.c(strE);
            if (!c24.J(strE)) {
                c11 c11VarB1 = c11Var.b0(".details .title a, .data h3.title, .data h3 a, .data h3, h2 a, h2, h3 a, h3, .Title, .name, .title");
                String string = (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) ? null : c24.p0(strD0).toString();
                String strM = t00.m(c11VarB0, "text(...)");
                if (c24.J(strM)) {
                    strM = null;
                }
                String strO = cd2.o(c11VarB0, "title", "attr(...)");
                if (c24.J(strO)) {
                    strO = null;
                }
                c11 c11VarB2 = c11Var.b0("img[alt]");
                String str = (String) ic0.V(yg.v(new String[]{string, strM, strO, (c11VarB2 == null || (strH = c11VarB2.h("alt")) == null) ? null : c24.p0(strH).toString()}));
                String strCleanTitle = str != null ? cleanTitle(str) : null;
                if (strCleanTitle == null) {
                    strCleanTitle = "";
                }
                c11 c11VarB3 = c11Var.b0("img");
                if (c11VarB3 != null) {
                    String strE2 = c11VarB3.e("data-src");
                    if (c24.J(strE2)) {
                        strE2 = c11VarB3.e("src");
                    }
                    if (c24.J(strE2)) {
                        strE2 = c11VarB3.h("src");
                    }
                    if (strE2 == null) {
                        strArtworkUrl = null;
                    } else {
                        if (c24.J(strE2)) {
                            strE2 = null;
                        }
                        if (strE2 != null) {
                            AnimeOnlineNinjaProvider animeOnlineNinjaProvider = INSTANCE;
                            rq2 rq2VarK = c11Var.K();
                            bx0 bx0Var = rq2VarK instanceof bx0 ? (bx0) rq2VarK : null;
                            String str2 = bx0Var != null ? bx0Var.e0 : null;
                            String baseUrl2 = str2 != null ? str2 : "";
                            if (c24.J(baseUrl2)) {
                                baseUrl2 = animeOnlineNinjaProvider.getBaseUrl();
                            }
                            strArtworkUrl = animeOnlineNinjaProvider.artworkUrl(strE2, baseUrl2);
                        } else {
                            strArtworkUrl = null;
                        }
                    }
                } else {
                    strArtworkUrl = null;
                }
                if (c24.w(strE, "/pelicula/", true)) {
                    String strNormalizeId = normalizeId(strE, "/pelicula/");
                    if (c24.J(strCleanTitle)) {
                        strCleanTitle = k24.r(c24.g0(strE, '/'), '-', ' ');
                    }
                    return new Movie(strNormalizeId, strCleanTitle, null, null, null, null, null, null, strArtworkUrl, null, null, null, null, null, null, null, false, 130812, null);
                }
                if (c24.w(strE, "/online/", true)) {
                    String strNormalizeId2 = normalizeId(strE, "/online/");
                    if (c24.J(strCleanTitle)) {
                        strCleanTitle = k24.r(c24.g0(strE, '/'), '-', ' ');
                    }
                    return new TvShow(strNormalizeId2, strCleanTitle, null, null, null, null, null, null, strArtworkUrl, null, null, null, null, null, null, null, null, false, 261884, null);
                }
                if (c24.w(strE, "/episodio/", true)) {
                    return parseParentTvShow(c11Var, strE, strArtworkUrl);
                }
                if (c24.w(strE, "/temporada/", true)) {
                    return parseParentTvShow(c11Var, strE, strArtworkUrl);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AppAdapter.Item> parseListingItems(c11 c11Var) {
        List listV = jc0.v(".search-page .result-item article", ".result-item article", "article.TPost", "li.TPostMv article", ".TPost", ".items .item", "article[class*='post-']", "article");
        ArrayList arrayList = new ArrayList();
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            f11 f11VarA0 = c11Var.a0((String) it.next());
            xv1.e(f11VarA0, "select(...)");
            oc0.F(f11VarA0, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider = INSTANCE;
            xv1.c(c11Var2);
            AppAdapter.Item listingItem = animeOnlineNinjaProvider.parseListingItem(c11Var2);
            if (listingItem != null) {
                arrayList2.add(listingItem);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj2))) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    private final TvShow parseParentTvShow(c11 c11Var, String str, String str2) {
        String string;
        Object obj;
        String strCleanTitle;
        String strH;
        String strD0;
        String strD1;
        c11 c11VarB0 = c11Var.b0(".season_m .c");
        String string2 = (c11VarB0 == null || (strD1 = c11VarB0.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB1 = c11Var.b0(".data h3");
        String string3 = (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB2 = c11Var.b0("img[alt]");
        if (c11VarB2 == null || (strH = c11VarB2.h("alt")) == null) {
            string = null;
        } else {
            String strI0 = c24.i0(strH, " Temporada", strH);
            string = c24.p0(c24.i0(strI0, " Cap", strI0)).toString();
        }
        ArrayList arrayList = (ArrayList) yg.v(new String[]{string2, string3, string});
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (c24.J((String) obj));
        String str3 = (String) obj;
        if (str3 == null || (strCleanTitle = cleanTitle(str3)) == null) {
            return null;
        }
        return new TvShow(parentTvShowId(str, strCleanTitle), strCleanTitle, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0214  */
    /* JADX WARN: Code duplicated, block: B:104:0x022c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0234  */
    /* JADX WARN: Code duplicated, block: B:107:0x0241  */
    /* JADX WARN: Code duplicated, block: B:108:0x024a  */
    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:110:0x024e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0253  */
    /* JADX WARN: Code duplicated, block: B:114:0x025f  */
    /* JADX WARN: Code duplicated, block: B:117:0x026b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0275  */
    /* JADX WARN: Code duplicated, block: B:120:0x027c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0284  */
    /* JADX WARN: Code duplicated, block: B:125:0x028a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291  */
    /* JADX WARN: Code duplicated, block: B:130:0x0295  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:142:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:99:0x0210  */
    private final List<Season> parseSeasons(bx0 bx0Var, String str, String str2) {
        ArrayList arrayList;
        String str3;
        int i;
        int iIntValue;
        c11 c11VarB0;
        String strL;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size;
        int i2;
        int i3;
        HashSet hashSet;
        ArrayList arrayList2;
        int size2;
        int i4;
        Object obj;
        Object obj2;
        int i5;
        int i6;
        c11 c11Var;
        c11 c11VarB1;
        String strE;
        String str4;
        c11 c11VarB2;
        String string;
        Integer numK;
        String str5;
        b92 b92VarA;
        Integer numK2;
        int iIntValue2;
        String strM;
        c11 c11VarB3;
        String str6;
        String str7;
        String strArtworkUrl;
        Episode episode;
        String strE2;
        String strD0;
        String strD1;
        String str8;
        String strArtworkUrl2;
        int i7;
        Episode episode2;
        f11 f11VarA1 = bx0Var.a0("#seasons .se-c, .se-c");
        String str9 = "a[href]";
        String str10 = "select(...)";
        String str11 = "src";
        if (f11VarA1.isEmpty()) {
            f11 f11VarA2 = bx0Var.a0("ul.episodios li, ul.episodios > li");
            ArrayList arrayListU2 = t00.u(f11VarA2, "select(...)");
            int size3 = f11VarA2.size();
            int i8 = 0;
            int i9 = 0;
            while (i8 < size3) {
                Object obj3 = f11VarA2.get(i8);
                i8++;
                int i10 = i9 + 1;
                if (i9 < 0) {
                    jc0.A();
                    throw null;
                }
                c11 c11Var2 = (c11) obj3;
                c11 c11VarB4 = c11Var2.b0("a[href]");
                if (c11VarB4 == null) {
                    i7 = i10;
                    episode2 = null;
                } else {
                    String strE3 = c11VarB4.e("href");
                    if (c24.J(strE3)) {
                        strE3 = c11VarB4.h("href");
                    }
                    String str12 = strE3;
                    xv1.c(str12);
                    if (c24.J(str12)) {
                        i7 = i10;
                        episode2 = null;
                    } else {
                        String strM2 = t00.m(c11VarB4, "text(...)");
                        if (c24.J(strM2)) {
                            strM2 = cd2.l(i10, "Episodio ");
                        }
                        String str13 = strM2;
                        c11 c11VarB5 = c11Var2.b0("img");
                        if (c11VarB5 != null) {
                            String strE4 = c11VarB5.e("data-src");
                            if (c24.J(strE4)) {
                                strE4 = c11VarB5.e("src");
                            }
                            if (c24.J(strE4)) {
                                strE4 = c11VarB5.h("src");
                            }
                            if (strE4 == null) {
                                str8 = str12;
                                strArtworkUrl2 = null;
                            } else {
                                if (c24.J(strE4)) {
                                    strE4 = null;
                                }
                                if (strE4 != null) {
                                    str8 = str12;
                                    strArtworkUrl2 = INSTANCE.artworkUrl(strE4, str8);
                                } else {
                                    str8 = str12;
                                    strArtworkUrl2 = null;
                                }
                            }
                        } else {
                            str8 = str12;
                            strArtworkUrl2 = null;
                        }
                        i7 = i10;
                        episode2 = new Episode(str8, i7, str13, null, strArtworkUrl2, null, null, null, 232, null);
                    }
                }
                if (episode2 != null) {
                    arrayListU2.add(episode2);
                }
                i9 = i7;
            }
            return !arrayListU2.isEmpty() ? v66.p(new Season(t00.p(str, "#season-1"), 1, "Temporada 1", str2, null, arrayListU2, 16, null)) : j21.R;
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA1, 10));
        int size4 = f11VarA1.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size4) {
            Object obj4 = f11VarA1.get(i12);
            int i13 = i12 + 1;
            int i14 = i11 + 1;
            if (i11 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var3 = (c11) obj4;
            String strH = c11Var3.h("data-season");
            xv1.e(strH, "attr(...)");
            Integer numK3 = j24.k(strH);
            f11 f11Var = f11VarA1;
            int i15 = size4;
            String str14 = "compile(...)";
            if (numK3 != null) {
                iIntValue = numK3.intValue();
                arrayList = arrayList3;
                str3 = str11;
            } else {
                arrayList = arrayList3;
                Pattern patternCompile = Pattern.compile("\\d+");
                xv1.e(patternCompile, "compile(...)");
                c11 c11VarB6 = c11Var3.b0(".se-t, .title, .season-title");
                String strD2 = c11VarB6 != null ? c11VarB6.d0() : null;
                String str15 = strD2 == null ? "" : strD2;
                str3 = str11;
                b92 b92VarD = t00.d(patternCompile, str15, "matcher(...)", 0, str15);
                Integer numK4 = b92VarD != null ? j24.k(b92VarD.c()) : null;
                if (numK4 != null) {
                    iIntValue = numK4.intValue();
                } else {
                    i = i14;
                }
                c11VarB0 = c11Var3.b0(".se-t, .title, .season-title");
                if (c11VarB0 != null || (strD1 = c11VarB0.d0()) == null || (strL = c24.p0(strD1).toString()) == null) {
                    strL = cd2.l(i, "Temporada ");
                }
                String str16 = strL;
                f11VarA0 = c11Var3.a0("ul.episodios li, ul.episodios > li");
                arrayListU = t00.u(f11VarA0, str10);
                size = f11VarA0.size();
                String str17 = str10;
                i2 = 0;
                i3 = 0;
                while (i2 < size) {
                    obj2 = f11VarA0.get(i2);
                    i5 = i2 + 1;
                    i6 = i3 + 1;
                    if (i3 >= 0) {
                        jc0.A();
                        throw null;
                    }
                    c11Var = (c11) obj2;
                    f11 f11Var2 = f11VarA0;
                    c11VarB1 = c11Var.b0(str9);
                    if (c11VarB1 == null) {
                        str5 = str14;
                        episode = null;
                        str6 = str3;
                    } else {
                        strE = c11VarB1.e("href");
                        if (c24.J(strE)) {
                            strE = c11VarB1.h("href");
                        }
                        str4 = strE;
                        xv1.c(str4);
                        if (c24.J(str4)) {
                            str5 = str14;
                            episode = null;
                            str6 = str3;
                        } else {
                            c11VarB2 = c11Var.b0(".numerando, .num, .numero");
                            if (c11VarB2 != null || (strD0 = c11VarB2.d0()) == null) {
                                string = null;
                            } else {
                                string = c24.p0(strD0).toString();
                            }
                            if (string == null) {
                                string = "";
                            }
                            numK = j24.k(c24.p0(c24.i0(string, "-", string)).toString());
                            if (numK != null) {
                                iIntValue2 = numK.intValue();
                                str5 = str14;
                            } else {
                                str5 = str14;
                                b92VarA = b56.a(t00.x("\\d+", str14, string, "matcher(...)"), 0, string);
                                if (b92VarA != null) {
                                    numK2 = j24.k(b92VarA.c());
                                } else {
                                    numK2 = null;
                                }
                                if (numK2 != null) {
                                    iIntValue2 = numK2.intValue();
                                } else {
                                    iIntValue2 = i6;
                                }
                            }
                            strM = t00.m(c11VarB1, "text(...)");
                            if (c24.J(strM)) {
                                strM = cd2.l(iIntValue2, "Episodio ");
                            }
                            String str18 = strM;
                            c11VarB3 = c11Var.b0("img");
                            if (c11VarB3 != null) {
                                strE2 = c11VarB3.e("data-src");
                                if (c24.J(strE2)) {
                                    str6 = str3;
                                    strE2 = c11VarB3.e(str6);
                                } else {
                                    str6 = str3;
                                }
                                if (c24.J(strE2)) {
                                    strE2 = c11VarB3.h(str6);
                                }
                                if (strE2 == null) {
                                    if (c24.J(strE2)) {
                                        strE2 = null;
                                    }
                                    if (strE2 != null) {
                                        str7 = str4;
                                        strArtworkUrl = INSTANCE.artworkUrl(strE2, str7);
                                    }
                                }
                                episode = new Episode(str7, iIntValue2, str18, null, strArtworkUrl, null, null, null, 232, null);
                            } else {
                                str6 = str3;
                            }
                            str7 = str4;
                            strArtworkUrl = null;
                            episode = new Episode(str7, iIntValue2, str18, null, strArtworkUrl, null, null, null, 232, null);
                        }
                    }
                    if (episode != null) {
                        arrayListU.add(episode);
                    }
                    str3 = str6;
                    f11VarA0 = f11Var2;
                    i3 = i6;
                    i2 = i5;
                    str14 = str5;
                    str9 = str9;
                }
                String str19 = str9;
                String str20 = str3;
                hashSet = new HashSet();
                arrayList2 = new ArrayList();
                size2 = arrayListU.size();
                i4 = 0;
                while (i4 < size2) {
                    obj = arrayListU.get(i4);
                    i4++;
                    if (hashSet.add(((Episode) obj).getId())) {
                        arrayList2.add(obj);
                    }
                }
                Season season = new Season(cd2.m(i, str, "#season-"), i, str16, str2, null, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$parseSeasons$lambda$97$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                    }
                }, arrayList2), 16, null);
                arrayList3 = arrayList;
                arrayList3.add(season);
                size4 = i15;
                i12 = i13;
                i11 = i14;
                f11VarA1 = f11Var;
                str11 = str20;
                str10 = str17;
                str9 = str19;
            }
            i = iIntValue;
            c11VarB0 = c11Var3.b0(".se-t, .title, .season-title");
            if (c11VarB0 != null) {
                strL = cd2.l(i, "Temporada ");
            } else {
                strL = cd2.l(i, "Temporada ");
            }
            String str110 = strL;
            f11VarA0 = c11Var3.a0("ul.episodios li, ul.episodios > li");
            arrayListU = t00.u(f11VarA0, str10);
            size = f11VarA0.size();
            String str111 = str10;
            i2 = 0;
            i3 = 0;
            while (i2 < size) {
                obj2 = f11VarA0.get(i2);
                i5 = i2 + 1;
                i6 = i3 + 1;
                if (i3 >= 0) {
                    jc0.A();
                    throw null;
                }
                c11Var = (c11) obj2;
                f11 f11Var3 = f11VarA0;
                c11VarB1 = c11Var.b0(str9);
                if (c11VarB1 == null) {
                    str5 = str14;
                    episode = null;
                    str6 = str3;
                } else {
                    strE = c11VarB1.e("href");
                    if (c24.J(strE)) {
                        strE = c11VarB1.h("href");
                    }
                    str4 = strE;
                    xv1.c(str4);
                    if (c24.J(str4)) {
                        str5 = str14;
                        episode = null;
                        str6 = str3;
                    } else {
                        c11VarB2 = c11Var.b0(".numerando, .num, .numero");
                        if (c11VarB2 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = "";
                        }
                        numK = j24.k(c24.p0(c24.i0(string, "-", string)).toString());
                        if (numK != null) {
                            iIntValue2 = numK.intValue();
                            str5 = str14;
                        } else {
                            str5 = str14;
                            b92VarA = b56.a(t00.x("\\d+", str14, string, "matcher(...)"), 0, string);
                            if (b92VarA != null) {
                                numK2 = j24.k(b92VarA.c());
                            } else {
                                numK2 = null;
                            }
                            if (numK2 != null) {
                                iIntValue2 = numK2.intValue();
                            } else {
                                iIntValue2 = i6;
                            }
                        }
                        strM = t00.m(c11VarB1, "text(...)");
                        if (c24.J(strM)) {
                            strM = cd2.l(iIntValue2, "Episodio ");
                        }
                        String str112 = strM;
                        c11VarB3 = c11Var.b0("img");
                        if (c11VarB3 != null) {
                            strE2 = c11VarB3.e("data-src");
                            if (c24.J(strE2)) {
                                str6 = str3;
                                strE2 = c11VarB3.e(str6);
                            } else {
                                str6 = str3;
                            }
                            if (c24.J(strE2)) {
                                strE2 = c11VarB3.h(str6);
                            }
                            if (strE2 == null) {
                                if (c24.J(strE2)) {
                                    strE2 = null;
                                }
                                if (strE2 != null) {
                                    str7 = str4;
                                    strArtworkUrl = INSTANCE.artworkUrl(strE2, str7);
                                }
                            }
                            episode = new Episode(str7, iIntValue2, str112, null, strArtworkUrl, null, null, null, 232, null);
                        } else {
                            str6 = str3;
                        }
                        str7 = str4;
                        strArtworkUrl = null;
                        episode = new Episode(str7, iIntValue2, str112, null, strArtworkUrl, null, null, null, 232, null);
                    }
                }
                if (episode != null) {
                    arrayListU.add(episode);
                }
                str3 = str6;
                f11VarA0 = f11Var3;
                i3 = i6;
                i2 = i5;
                str14 = str5;
                str9 = str9;
            }
            String str113 = str9;
            String str21 = str3;
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            size2 = arrayListU.size();
            i4 = 0;
            while (i4 < size2) {
                obj = arrayListU.get(i4);
                i4++;
                if (hashSet.add(((Episode) obj).getId())) {
                    arrayList2.add(obj);
                }
            }
            Season season2 = new Season(cd2.m(i, str, "#season-"), i, str110, str2, null, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$parseSeasons$lambda$97$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                }
            }, arrayList2), 16, null);
            arrayList3 = arrayList;
            arrayList3.add(season2);
            size4 = i15;
            i12 = i13;
            i11 = i14;
            f11VarA1 = f11Var;
            str11 = str21;
            str10 = str111;
            str9 = str113;
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$parseSeasons$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, arrayList3);
    }

    private final List<Video.Server> prioritizeServers(List<Video.Server> list) {
        String upperCase = c24.p0(UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_PREFERRED_SERVER)).toString().toUpperCase(Locale.ROOT);
        xv1.e(upperCase, "toUpperCase(...)");
        if (!c24.J(upperCase)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (INSTANCE.serverMatchesPreference((Video.Server) obj, upperCase)) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return ic0.i0(arrayList2, arrayList);
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void promoteClearanceCookieHeader(String str) {
        String string;
        if (str == null || (string = c24.p0(str).toString()) == null) {
            return;
        }
        if (c24.J(string)) {
            string = null;
        }
        if (string == null) {
            return;
        }
        clearanceCookieHeader = string;
        AnimeOnlineNinjaClearanceStore.INSTANCE.update(string);
    }

    private final void promoteClearanceCookies(String str) {
        String str2;
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = jc0.v(str, SITE_BASE_URL, "https://ww3.animeonline.ninja/", getBaseUrl(), t00.p(getBaseUrl(), "/")).iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String cookie = cookieManager.getCookie((String) it.next());
            if (cookie != null && !c24.J(cookie)) {
                str2 = cookie;
            }
        } while (str2 == null);
        if (str2 == null) {
            str2 = "";
        }
        if (c24.J(str2)) {
            cookieManager.flush();
            return;
        }
        promoteClearanceCookieHeader(str2);
        List listO = ic0.O(jc0.v(SITE_BASE_URL, "https://ww3.animeonline.ninja/", getBaseUrl(), t00.p(getBaseUrl(), "/"), str));
        int i = 0;
        List listA0 = c24.a0(str2, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        Iterator it2 = listA0.iterator();
        while (it2.hasNext()) {
            arrayList.add(c24.p0((String) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!c24.J((String) obj)) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String strConcat = (String) obj2;
            if (!c24.w(strConcat, "Path=", true)) {
                strConcat = strConcat.concat("; Path=/");
            }
            Iterator it3 = listO.iterator();
            while (it3.hasNext()) {
                cookieManager.setCookie((String) it3.next(), strConcat);
            }
        }
        cookieManager.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean requiresClearance(String str) {
        return c24.w(str, "cf-browser-verification", true) || c24.w(str, "Just a moment...", true) || c24.w(str, "Checking your browser", true) || (c24.w(str, "cloudflare", true) && !c24.w(str, "wp-json/dooplayer", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5 A[RETURN] */
    public final Object resolvePostId(String str, bx0 bx0Var, Video.Type type, qj0<? super String> qj0Var) {
        String str2;
        String str3;
        String str4;
        Matcher matcherY = t00.y("[?&]p=(\\d+)", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA != null && (str4 = (String) ic0.W(1, b92VarA.a())) != null) {
            return str4;
        }
        if (bx0Var != null) {
            c11 c11VarB0 = bx0Var.b0("link[rel=shortlink]");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                strH = "";
            }
            b92 b92VarA2 = b56.a(t00.x("[?&]p=(\\d+)", "compile(...)", strH, "matcher(...)"), 0, strH);
            if (b92VarA2 != null && (str3 = (String) ic0.W(1, b92VarA2.a())) != null) {
                return str3;
            }
            String strV = bx0Var.V();
            for (mi3 mi3Var : jc0.v(new mi3("postid-(\\d+)"), new mi3("post-(\\d+)"), new mi3("data-post=[\"'](\\d+)[\"']"), new mi3("data-id=[\"'](\\d+)[\"']"))) {
                xv1.c(strV);
                b92 b92VarB = mi3Var.b(strV);
                str2 = b92VarB != null ? (String) ic0.W(1, b92VarB.a()) : null;
                if (str2 != null) {
                    if (str2 != null) {
                        return str2;
                    }
                }
            }
            str2 = null;
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x0234  */
    /* JADX WARN: Code duplicated, block: B:106:0x024b  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0195 A[EDGE_INSN: B:124:0x0195->B:72:0x0195 BREAK  A[LOOP:1: B:58:0x0152->B:70:0x018e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:53:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b A[LOOP:2: B:64:0x0171->B:69:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01be  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Code duplicated, block: B:99:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.CharSequence, java.lang.String] */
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
    public final Object resolveServers(String str, int i, qj0<? super List<Video.Server>> qj0Var) throws Throwable {
        C00611 c00611;
        String str2;
        go2 go2Var;
        go2 go2Var2;
        String str3;
        bx0 bx0VarB;
        LinkedHashMap linkedHashMap;
        f11 f11VarA0;
        int size;
        int i2;
        int i3;
        int i4;
        Throwable th;
        f11 f11VarA1;
        int size2;
        int i5;
        Object obj;
        int i6;
        c11 c11Var;
        String strE;
        String string;
        Object obj2;
        int i7;
        c11 c11Var2;
        b92 b92VarA;
        Object string2;
        ?? r7;
        Throwable th2;
        c11 c11VarB0;
        Object string3;
        boolean zJ;
        ?? HostLabel;
        f11 f11VarY;
        int size3;
        int i8;
        Object obj3;
        c11 c11Var3;
        ?? S;
        Iterator it;
        Object next;
        String str4;
        String str5;
        LinkedHashSet<String> linkedHashSetP;
        String strD0;
        String str6;
        if (qj0Var instanceof C00611) {
            c00611 = (C00611) qj0Var;
            int i9 = c00611.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c00611.label = i9 - Integer.MIN_VALUE;
            } else {
                c00611 = new C00611(qj0Var);
            }
        } else {
            c00611 = new C00611(qj0Var);
        }
        C00611 c00612 = c00611;
        Object obj4 = c00612.result;
        tk0 tk0Var = tk0.R;
        int i10 = c00612.label;
        int i11 = 1;
        Throwable th3 = null;
        try {
            if (i10 == 0) {
                o56.d(obj4);
                go2 go2Var3 = providerMutex;
                str2 = str;
                c00612.L$0 = str2;
                c00612.L$1 = go2Var3;
                c00612.label = 1;
                jo2 jo2Var = (jo2) go2Var3;
                if (jo2Var.d(c00612) != tk0Var) {
                    go2Var = jo2Var;
                }
                return tk0Var;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) c00612.L$1;
                str3 = (String) c00612.L$0;
                try {
                    o56.d(obj4);
                    String str7 = (String) obj4;
                    ((jo2) go2Var2).e(null);
                    bx0VarB = mx2.b(str7, str3);
                    linkedHashMap = new LinkedHashMap();
                    f11VarA0 = bx0VarB.a0("li[onclick*='go_to_player']");
                    xv1.e(f11VarA0, "select(...)");
                    size = f11VarA0.size();
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    while (i4 < size) {
                        obj2 = f11VarA0.get(i4);
                        i4++;
                        i7 = i3 + 1;
                        if (i3 >= 0) {
                            Throwable th4 = th3;
                            jc0.A();
                            throw th4;
                        }
                        c11Var2 = (c11) obj2;
                        String strH = c11Var2.h("onclick");
                        Pattern patternCompile = Pattern.compile("go_to_player\\('([^']+)'\\)");
                        xv1.e(patternCompile, "compile(...)");
                        xv1.c(strH);
                        Matcher matcher = patternCompile.matcher(strH);
                        xv1.e(matcher, "matcher(...)");
                        b92VarA = b56.a(matcher, 0, strH);
                        if (b92VarA != null || (str6 = (String) ic0.W(i11, b92VarA.a())) == null) {
                            string2 = th3;
                        } else {
                            string2 = c24.p0(str6).toString();
                        }
                        r7 = string2;
                        if (string2 == null) {
                            r7 = "";
                        }
                        if (c24.J(r7)) {
                            th2 = th3;
                        } else {
                            c11VarB0 = c11Var2.b0("span");
                            if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null) {
                                string3 = th3;
                            } else {
                                string3 = c24.p0(strD0).toString();
                            }
                            ?? r11 = string3 != null ? string3 : "";
                            zJ = c24.J(r11);
                            HostLabel = r11;
                            if (zJ) {
                                HostLabel = INSTANCE.hostLabel(r7, i7);
                            }
                            f11VarY = c11Var2.Y();
                            size3 = f11VarY.size();
                            i8 = 0;
                            while (true) {
                                if (i8 < size3) {
                                    th2 = th3;
                                    obj3 = th2;
                                    break;
                                }
                                obj3 = f11VarY.get(i8);
                                i8++;
                                linkedHashSetP = ((c11) obj3).P();
                                if (!linkedHashSetP.isEmpty()) {
                                    for (String str8 : linkedHashSetP) {
                                        th2 = th3;
                                        xv1.c(str8);
                                        if (k24.u(str8, "OD_", false)) {
                                            break;
                                        }
                                        th3 = th2;
                                    }
                                }
                                th3 = th3;
                            }
                            c11Var3 = (c11) obj3;
                            if (c11Var3 != null) {
                                it = c11Var3.P().iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = th2;
                                        break;
                                    }
                                    next = it.next();
                                    str5 = (String) next;
                                    xv1.c(str5);
                                } while (!k24.u(str5, "OD_", false));
                                str4 = (String) next;
                                if (str4 != null) {
                                    S = c24.S(str4, "OD_");
                                } else {
                                    S = th2;
                                }
                            } else {
                                S = th2;
                            }
                            if (S != 0 && !c24.J(S)) {
                                String upperCase = S.toUpperCase(Locale.ROOT);
                                xv1.e(upperCase, "toUpperCase(...)");
                                HostLabel = HostLabel + " " + upperCase;
                            }
                            linkedHashMap.putIfAbsent(r7, new Video.Server(r7, HostLabel, r7));
                        }
                        th3 = th2;
                        i3 = i7;
                        i11 = 1;
                    }
                    th = th3;
                    if (linkedHashMap.isEmpty()) {
                        f11VarA1 = bx0VarB.a0("iframe[src]");
                        xv1.e(f11VarA1, "select(...)");
                        size2 = f11VarA1.size();
                        i5 = 0;
                        while (i5 < size2) {
                            obj = f11VarA1.get(i5);
                            i5++;
                            i6 = i2 + 1;
                            if (i2 >= 0) {
                                jc0.A();
                                throw th;
                            }
                            c11Var = (c11) obj;
                            strE = c11Var.e("src");
                            if (c24.J(strE)) {
                                strE = c11Var.h("src");
                            }
                            xv1.e(strE, "ifBlank(...)");
                            string = c24.p0(strE).toString();
                            if (!c24.J(string)) {
                                linkedHashMap.putIfAbsent(string, new Video.Server(string, INSTANCE.hostLabel(string, i6), string));
                            }
                            i2 = i6;
                        }
                    }
                    Collection collectionValues = linkedHashMap.values();
                    xv1.e(collectionValues, "<get-values>(...)");
                    return ic0.w0(collectionValues);
                } catch (Throwable th5) {
                    th = th5;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var4 = (go2) c00612.L$1;
            String str9 = (String) c00612.L$0;
            o56.d(obj4);
            go2Var = go2Var4;
            str2 = str9;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider = INSTANCE;
            WebViewResolver resolver = animeOnlineNinjaProvider.getResolver();
            Map mapD = q82.d(new qw2("Referer", animeOnlineNinjaProvider.getBaseUrl() + "/"));
            c00612.L$0 = str2;
            c00612.L$1 = go2Var;
            c00612.label = 2;
            String str10 = str2;
            obj4 = WebViewResolver.get$default(resolver, str10, mapD, null, null, null, false, c00612, 60, null);
            if (obj4 != tk0Var) {
                str3 = str10;
                go2Var2 = go2Var;
                String str11 = (String) obj4;
                ((jo2) go2Var2).e(null);
                bx0VarB = mx2.b(str11, str3);
                linkedHashMap = new LinkedHashMap();
                f11VarA0 = bx0VarB.a0("li[onclick*='go_to_player']");
                xv1.e(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i2 = 0;
                i3 = 0;
                i4 = 0;
                while (i4 < size) {
                    obj2 = f11VarA0.get(i4);
                    i4++;
                    i7 = i3 + 1;
                    if (i3 >= 0) {
                        Throwable th6 = th3;
                        jc0.A();
                        throw th6;
                    }
                    c11Var2 = (c11) obj2;
                    String strH2 = c11Var2.h("onclick");
                    Pattern patternCompile2 = Pattern.compile("go_to_player\\('([^']+)'\\)");
                    xv1.e(patternCompile2, "compile(...)");
                    xv1.c(strH2);
                    Matcher matcher2 = patternCompile2.matcher(strH2);
                    xv1.e(matcher2, "matcher(...)");
                    b92VarA = b56.a(matcher2, 0, strH2);
                    if (b92VarA != null) {
                        string2 = th3;
                    } else {
                        string2 = th3;
                    }
                    r7 = string2;
                    if (string2 == null) {
                        r7 = "";
                    }
                    if (c24.J(r7)) {
                        c11VarB0 = c11Var2.b0("span");
                        if (c11VarB0 != null) {
                            string3 = th3;
                        } else {
                            string3 = th3;
                        }
                        if (string3 != null) {
                        }
                        zJ = c24.J(r11);
                        HostLabel = r11;
                        if (zJ) {
                            HostLabel = INSTANCE.hostLabel(r7, i7);
                        }
                        f11VarY = c11Var2.Y();
                        size3 = f11VarY.size();
                        i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                th2 = th3;
                                obj3 = th2;
                                break;
                            }
                            obj3 = f11VarY.get(i8);
                            i8++;
                            linkedHashSetP = ((c11) obj3).P();
                            if (!linkedHashSetP.isEmpty()) {
                                while (r17.hasNext()) {
                                    th2 = th3;
                                    xv1.c(str8);
                                    if (k24.u(str8, "OD_", false)) {
                                        break;
                                        break;
                                    }
                                    th3 = th2;
                                }
                            }
                            th3 = th3;
                        }
                        c11Var3 = (c11) obj3;
                        if (c11Var3 != null) {
                            it = c11Var3.P().iterator();
                            do {
                                if (it.hasNext()) {
                                    next = th2;
                                    break;
                                }
                                next = it.next();
                                str5 = (String) next;
                                xv1.c(str5);
                            } while (!k24.u(str5, "OD_", false));
                            str4 = (String) next;
                            if (str4 != null) {
                                S = c24.S(str4, "OD_");
                            } else {
                                S = th2;
                            }
                        } else {
                            S = th2;
                        }
                        if (S != 0) {
                            String upperCase2 = S.toUpperCase(Locale.ROOT);
                            xv1.e(upperCase2, "toUpperCase(...)");
                            HostLabel = HostLabel + " " + upperCase2;
                        }
                        linkedHashMap.putIfAbsent(r7, new Video.Server(r7, HostLabel, r7));
                    } else {
                        th2 = th3;
                    }
                    th3 = th2;
                    i3 = i7;
                    i11 = 1;
                }
                th = th3;
                if (linkedHashMap.isEmpty()) {
                    f11VarA1 = bx0VarB.a0("iframe[src]");
                    xv1.e(f11VarA1, "select(...)");
                    size2 = f11VarA1.size();
                    i5 = 0;
                    while (i5 < size2) {
                        obj = f11VarA1.get(i5);
                        i5++;
                        i6 = i2 + 1;
                        if (i2 >= 0) {
                            jc0.A();
                            throw th;
                        }
                        c11Var = (c11) obj;
                        strE = c11Var.e("src");
                        if (c24.J(strE)) {
                            strE = c11Var.h("src");
                        }
                        xv1.e(strE, "ifBlank(...)");
                        string = c24.p0(strE).toString();
                        if (!c24.J(string)) {
                            linkedHashMap.putIfAbsent(string, new Video.Server(string, INSTANCE.hostLabel(string, i6), string));
                        }
                        i2 = i6;
                    }
                }
                Collection collectionValues2 = linkedHashMap.values();
                xv1.e(collectionValues2, "<get-values>(...)");
                return ic0.w0(collectionValues2);
            }
            return tk0Var;
        } catch (Throwable th7) {
            th = th7;
            go2Var2 = go2Var;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    private final boolean serverMatchesPreference(Video.Server server, String str) {
        List listP;
        String upperCase = server.getName().toUpperCase(Locale.ROOT);
        xv1.e(upperCase, "toUpperCase(...)");
        Pattern patternCompile = Pattern.compile("[^A-Z0-9]+");
        xv1.e(patternCompile, "compile(...)");
        int iEnd = 0;
        c24.W(0);
        Matcher matcher = patternCompile.matcher(upperCase);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            do {
                arrayList.add(upperCase.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(upperCase.subSequence(iEnd, upperCase.length()).toString());
            listP = arrayList;
        } else {
            listP = v66.p(upperCase.toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listP) {
            if (!c24.J((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return ic0.B0(arrayList2).contains(str);
    }

    private final String slugify(String str) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        xv1.e(strNormalize, "normalize(...)");
        Pattern patternCompile = Pattern.compile("\\p{Mn}+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("[^a-z0-9]+");
        xv1.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("-");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        String strQ0 = c24.q0(strReplaceAll2, '-');
        if (!c24.J(strQ0)) {
            return strQ0;
        }
        String lowerCase2 = str.toLowerCase(locale);
        xv1.e(lowerCase2, "toLowerCase(...)");
        Pattern patternCompile3 = Pattern.compile("\\s+");
        xv1.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(lowerCase2).replaceAll("-");
        xv1.e(strReplaceAll3, "replaceAll(...)");
        return c24.q0(strReplaceAll3, '-');
    }

    private final String toAbsoluteUrl(String str, String str2) {
        if (k24.u(str, "http", true)) {
            return str;
        }
        if (str2 == null) {
            return k24.u(str, "/", false) ? t00.p(getBaseUrl(), str) : sc0.f(getBaseUrl(), "/", str);
        }
        String strQ0 = c24.q0(str2, '/');
        String strQ1 = c24.q0(str, '/');
        if (k24.u(strQ1, strQ0, false)) {
            return sc0.f(getBaseUrl(), "/", strQ1);
        }
        return getBaseUrl() + "/" + strQ0 + "/" + strQ1;
    }

    public static /* synthetic */ String toAbsoluteUrl$default(AnimeOnlineNinjaProvider animeOnlineNinjaProvider, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return animeOnlineNinjaProvider.toAbsoluteUrl(str, str2);
    }

    public final String clearanceCookieForGlide() {
        return currentClearanceCookie();
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x0188  */
    /* JADX WARN: Code duplicated, block: B:91:0x018b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) throws Throwable {
        C00511 c00511;
        int iIntValue;
        f11 f11VarA0;
        int i;
        int iIntValue2;
        String strM;
        c11 c11VarB0;
        String strE;
        c11 c11VarB1;
        String string;
        String strD0;
        String strD1;
        if (qj0Var instanceof C00511) {
            c00511 = (C00511) qj0Var;
            int i2 = c00511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00511.label = i2 - Integer.MIN_VALUE;
            } else {
                c00511 = new C00511(qj0Var);
            }
        } else {
            c00511 = new C00511(qj0Var);
        }
        Object document = c00511.result;
        Object obj = tk0.R;
        int i3 = c00511.label;
        if (i3 == 0) {
            o56.d(document);
            String strI0 = c24.i0(str, "#season-", str);
            if (c24.J(strI0)) {
                strI0 = str;
            }
            Integer numK = j24.k(c24.f0(str, "#season-", "1"));
            iIntValue = numK != null ? numK.intValue() : 1;
            c00511.I$0 = iIntValue;
            c00511.label = 1;
            document = getDocument(strI0, c00511);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iIntValue = c00511.I$0;
            o56.d(document);
        }
        bx0 bx0Var = (bx0) document;
        f11 f11VarA1 = bx0Var.a0("#seasons .se-c, .se-c");
        xv1.e(f11VarA1, "select(...)");
        c11 c11Var = (c11) ic0.W(iIntValue - 1, f11VarA1);
        if (c11Var == null) {
            f11 f11VarA2 = bx0Var.a0("#seasons .se-c, .se-c");
            xv1.e(f11VarA2, "select(...)");
            c11Var = (c11) ic0.V(f11VarA2);
        }
        if (c11Var == null || (f11VarA0 = c11Var.a0("ul.episodios li, ul.episodios > li")) == null) {
            f11VarA0 = bx0Var.a0("ul.episodios li, ul.episodios > li");
        }
        xv1.c(f11VarA0);
        ArrayList arrayList = new ArrayList();
        int size = f11VarA0.size();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = f11VarA0.get(i6);
            i6++;
            int i7 = i5 + 1;
            Object episode = null;
            if (i5 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var2 = (c11) obj2;
            c11 c11VarB2 = c11Var2.b0("a[href]");
            if (c11VarB2 != null) {
                String strE2 = c11VarB2.e("href");
                if (c24.J(strE2)) {
                    strE2 = c11VarB2.h("href");
                }
                String str2 = strE2;
                xv1.c(str2);
                if (!c24.J(str2)) {
                    c11 c11VarB3 = c11Var2.b0(".numerando, .num, .numero");
                    String string2 = (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null) ? null : c24.p0(strD1).toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    Integer numK2 = j24.k(c24.p0(c24.i0(string2, "-", string2)).toString());
                    if (numK2 != null) {
                        iIntValue2 = numK2.intValue();
                    } else {
                        b92 b92VarA = b56.a(t00.x("\\d+", "compile(...)", string2, "matcher(...)"), 0, string2);
                        Integer numK3 = b92VarA != null ? j24.k(b92VarA.c()) : null;
                        if (numK3 != null) {
                            iIntValue2 = numK3.intValue();
                        } else {
                            i = i7;
                        }
                        strM = t00.m(c11VarB2, "text(...)");
                        if (c24.J(strM)) {
                            c11VarB1 = c11Var2.b0(".episodiotitle, .title, h3");
                            if (c11VarB1 != null || (strD0 = c11VarB1.d0()) == null) {
                                string = null;
                            } else {
                                string = c24.p0(strD0).toString();
                            }
                            strM = string != null ? string : "";
                        }
                        c11VarB0 = c11Var2.b0("img");
                        if (c11VarB0 != null) {
                            strE = c11VarB0.e("data-src");
                            if (c24.J(strE)) {
                                strE = c11VarB0.e("src");
                            }
                            if (c24.J(strE)) {
                                strE = c11VarB0.h("src");
                            }
                            if (strE != null) {
                                if (c24.J(strE)) {
                                    strE = null;
                                }
                                if (strE != null) {
                                    episode = INSTANCE.artworkUrl(strE, str2);
                                }
                            }
                        }
                        String str3 = episode;
                        if (c24.J(strM)) {
                            strM = cd2.l(i, "Episodio ");
                        }
                        episode = new Episode(str2, i, strM, null, str3, null, null, null, 232, null);
                    }
                    i = iIntValue2;
                    strM = t00.m(c11VarB2, "text(...)");
                    if (c24.J(strM)) {
                        c11VarB1 = c11Var2.b0(".episodiotitle, .title, h3");
                        if (c11VarB1 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        strM = string != null ? string : "";
                    }
                    c11VarB0 = c11Var2.b0("img");
                    if (c11VarB0 != null) {
                        strE = c11VarB0.e("data-src");
                        if (c24.J(strE)) {
                            strE = c11VarB0.e("src");
                        }
                        if (c24.J(strE)) {
                            strE = c11VarB0.h("src");
                        }
                        if (strE != null) {
                            if (c24.J(strE)) {
                                strE = null;
                            }
                            if (strE != null) {
                                episode = INSTANCE.artworkUrl(strE, str2);
                            }
                        }
                    }
                    String str4 = episode;
                    if (c24.J(strM)) {
                        strM = cd2.l(i, "Episodio ");
                    }
                    episode = new Episode(str2, i, strM, null, str4, null, null, null, 232, null);
                }
            }
            if (episode != null) {
                arrayList.add(episode);
            }
            i5 = i7;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (hashSet.add(((Episode) obj3).getId())) {
                arrayList2.add(obj3);
            }
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider$getEpisodesBySeason$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) throws Throwable {
        C00521 c00521;
        String str2;
        String str3;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        String strR;
        String strD0;
        if (qj0Var instanceof C00521) {
            c00521 = (C00521) qj0Var;
            int i2 = c00521.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00521.label = i2 - Integer.MIN_VALUE;
            } else {
                c00521 = new C00521(qj0Var);
            }
        } else {
            c00521 = new C00521(qj0Var);
        }
        Object obj = c00521.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00521.label;
        if (i3 == 0) {
            o56.d(obj);
            String strQ0 = c24.q0(c24.p0(str).toString(), '/');
            String strQ = i <= 1 ? cd2.q(getBaseUrl(), "/genero/", strQ0, "/") : getBaseUrl() + "/genero/" + strQ0 + "/page/" + i + "/";
            c00521.L$0 = this;
            c00521.L$1 = str;
            c00521.L$2 = strQ0;
            c00521.label = 1;
            Object document = getDocument(strQ, c00521);
            if (document == tk0Var) {
                return tk0Var;
            }
            str2 = str;
            str3 = strQ0;
            obj = document;
            animeOnlineNinjaProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c00521.L$2;
            str2 = (String) c00521.L$1;
            animeOnlineNinjaProvider = (AnimeOnlineNinjaProvider) c00521.L$0;
            o56.d(obj);
        }
        bx0 bx0Var = (bx0) obj;
        c11 c11VarB0 = bx0Var.b0("h1");
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (strR = c24.p0(strD0).toString()) == null) {
            strR = k24.r(str3, '-', ' ');
            if (strR.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strR.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                strR = sc0.e(strR, 1, "substring(...)", sb);
            }
        }
        List<AppAdapter.Item> listingItems = animeOnlineNinjaProvider.parseListingItems(bx0Var);
        ArrayList arrayList = new ArrayList();
        for (AppAdapter.Item item : listingItems) {
            Show show = ((item instanceof Movie) || (item instanceof TvShow)) ? (Show) item : null;
            if (show != null) {
                arrayList.add(show);
            }
        }
        return new Genre(str2, strR, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) throws Throwable {
        C00531 c00531;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        if (qj0Var instanceof C00531) {
            c00531 = (C00531) qj0Var;
            int i = c00531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00531.label = i - Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(qj0Var);
            }
        } else {
            c00531 = new C00531(qj0Var);
        }
        Object document = c00531.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00531.label;
        if (i2 == 0) {
            o56.d(document);
            String strP = t00.p(getBaseUrl(), "/inicio/");
            c00531.L$0 = this;
            c00531.label = 1;
            document = getDocument(strP, c00531);
            if (document == tk0Var) {
                return tk0Var;
            }
            animeOnlineNinjaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animeOnlineNinjaProvider = (AnimeOnlineNinjaProvider) c00531.L$0;
            o56.d(document);
        }
        return animeOnlineNinjaProvider.parseHomeCategories((bx0) document);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String strArtworkUrl$default = artworkUrl$default(this, t00.p(getBaseUrl(), "/wp-content/uploads/2019/09/cropped-avatar2-1-300x300.jpg"), null, 2, null);
        return strArtworkUrl$default == null ? t00.p(getBaseUrl(), "/wp-content/uploads/2019/09/cropped-avatar2-1-300x300.jpg") : strArtworkUrl$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Throwable {
        C00561 c00561;
        String absoluteUrl;
        Object document;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        String strH;
        String strH2;
        String string;
        String str2 = str;
        if (qj0Var instanceof C00561) {
            c00561 = (C00561) qj0Var;
            int i = c00561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00561.label = i - Integer.MIN_VALUE;
            } else {
                c00561 = new C00561(qj0Var);
            }
        } else {
            c00561 = new C00561(qj0Var);
        }
        Object obj = c00561.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00561.label;
        if (i2 == 0) {
            o56.d(obj);
            absoluteUrl = toAbsoluteUrl(str2, "/pelicula/");
            c00561.L$0 = this;
            c00561.L$1 = str2;
            c00561.L$2 = absoluteUrl;
            c00561.label = 1;
            document = getDocument(absoluteUrl, c00561);
            if (document == tk0Var) {
                return tk0Var;
            }
            animeOnlineNinjaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c00561.L$2;
            String str4 = (String) c00561.L$1;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider2 = (AnimeOnlineNinjaProvider) c00561.L$0;
            o56.d(obj);
            absoluteUrl = str3;
            str2 = str4;
            animeOnlineNinjaProvider = animeOnlineNinjaProvider2;
            document = obj;
        }
        bx0 bx0Var = (bx0) document;
        String strExtractDetailTitle = animeOnlineNinjaProvider.extractDetailTitle(bx0Var);
        if (!c24.J(strExtractDetailTitle)) {
            str2 = strExtractDetailTitle;
        }
        String strExtractOverview = animeOnlineNinjaProvider.extractOverview(bx0Var, str2);
        c11 c11VarB0 = bx0Var.b0("meta[property='og:image']");
        String strM0 = null;
        String strArtworkUrl = (c11VarB0 == null || (strH2 = c11VarB0.h("content")) == null || (string = c24.p0(strH2).toString()) == null) ? null : INSTANCE.artworkUrl(string, absoluteUrl);
        c11 c11VarB1 = bx0Var.b0("meta[property='article:published_time']");
        if (c11VarB1 != null && (strH = c11VarB1.h("content")) != null) {
            strM0 = c24.m0(10, strH);
        }
        return new Movie(animeOnlineNinjaProvider.normalizeId(absoluteUrl, "/pelicula/"), animeOnlineNinjaProvider.cleanTitle(str2), strExtractOverview, strM0, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, false, 130288, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) throws Throwable {
        C00571 c00571;
        if (qj0Var instanceof C00571) {
            c00571 = (C00571) qj0Var;
            int i2 = c00571.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00571.label = i2 - Integer.MIN_VALUE;
            } else {
                c00571 = new C00571(qj0Var);
            }
        } else {
            c00571 = new C00571(qj0Var);
        }
        Object listing = c00571.result;
        Object obj = tk0.R;
        int i3 = c00571.label;
        if (i3 == 0) {
            o56.d(listing);
            String strListingUrl = listingUrl("pelicula", i);
            c00571.label = 1;
            listing = getListing(strListingUrl, c00571);
            if (listing == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(listing);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) listing) {
            if (obj2 instanceof Movie) {
                arrayList.add(obj2);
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
        return new People(str, str, null, null, null, null, null, j21.R, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124 A[Catch: all -> 0x006c, PHI: r2 r6 r9 r13 r14 r15
  0x0124: PHI (r2v14 java.lang.String) = (r2v15 java.lang.String), (r2v23 java.lang.String) binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r6v6 java.lang.String) = (r6v7 java.lang.String), (r6v13 java.lang.String) binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r9v6 com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider) = 
  (r9v7 com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider)
  (r9v13 com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider)
 binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r13v20 int) = (r13v21 int), (r13v34 int) binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r14v16 java.util.LinkedHashMap) = (r14v17 java.util.LinkedHashMap), (r14v28 java.util.LinkedHashMap) binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r15v33 java.lang.Object) = (r15v39 java.lang.Object), (r15v1 java.lang.Object) binds: [B:68:0x0121, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x006c, blocks: (B:67:0x010f, B:70:0x0124, B:22:0x0067), top: B:113:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:79:0x013b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0137 -> B:100:0x01ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0154 -> B:100:0x01ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x015d -> B:100:0x01ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0172 -> B:87:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getServers(java.lang.String r13, com.streamflixreborn.streamflix.models.Video.Type r14, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r15) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeOnlineNinjaProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Throwable {
        C00591 c00591;
        String absoluteUrl;
        Object document;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        String strZ;
        String strH;
        String strH2;
        String str2 = str;
        if (qj0Var instanceof C00591) {
            c00591 = (C00591) qj0Var;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = new C00591(qj0Var);
            }
        } else {
            c00591 = new C00591(qj0Var);
        }
        Object obj = c00591.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00591.label;
        if (i2 == 0) {
            o56.d(obj);
            absoluteUrl = toAbsoluteUrl(str2, "/online/");
            c00591.L$0 = this;
            c00591.L$1 = str2;
            c00591.L$2 = absoluteUrl;
            c00591.label = 1;
            document = getDocument(absoluteUrl, c00591);
            if (document == tk0Var) {
                return tk0Var;
            }
            animeOnlineNinjaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c00591.L$2;
            String str4 = (String) c00591.L$1;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider2 = (AnimeOnlineNinjaProvider) c00591.L$0;
            o56.d(obj);
            absoluteUrl = str3;
            str2 = str4;
            animeOnlineNinjaProvider = animeOnlineNinjaProvider2;
            document = obj;
        }
        bx0 bx0Var = (bx0) document;
        String strExtractDetailTitle = animeOnlineNinjaProvider.extractDetailTitle(bx0Var);
        if (!c24.J(strExtractDetailTitle)) {
            str2 = strExtractDetailTitle;
        }
        String strExtractOverview = animeOnlineNinjaProvider.extractOverview(bx0Var, str2);
        c11 c11VarB0 = bx0Var.b0("meta[property='og:image']");
        String strM0 = null;
        String strArtworkUrl = animeOnlineNinjaProvider.artworkUrl((c11VarB0 == null || (strH2 = c11VarB0.h("content")) == null) ? null : c24.p0(strH2).toString(), absoluteUrl);
        c11 c11VarB1 = bx0Var.b0("meta[property='article:published_time']");
        if (c11VarB1 != null && (strH = c11VarB1.h("content")) != null) {
            strM0 = c24.m0(10, strH);
        }
        String str5 = strM0;
        List<Season> seasons = animeOnlineNinjaProvider.parseSeasons(bx0Var, absoluteUrl, strArtworkUrl);
        f11 f11VarA0 = bx0Var.a0("#single_relacionados article, #single_relacionados .item");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            AnimeOnlineNinjaProvider animeOnlineNinjaProvider3 = INSTANCE;
            xv1.c(c11Var);
            AppAdapter.Item listingItem = animeOnlineNinjaProvider3.parseListingItem(c11Var);
            if (listingItem != null) {
                arrayListU.add(listingItem);
            }
        }
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayListU.get(i5);
            i5++;
            if (obj3 instanceof Show) {
                arrayList.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        while (i3 < size3) {
            Object obj4 = arrayList.get(i3);
            i3++;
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
        return new TvShow(animeOnlineNinjaProvider.normalizeId(absoluteUrl, "/online/"), animeOnlineNinjaProvider.cleanTitle(str2), strExtractOverview, str5, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, seasons, null, null, null, arrayList2, false, 191728, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) throws Throwable {
        C00601 c00601;
        if (qj0Var instanceof C00601) {
            c00601 = (C00601) qj0Var;
            int i2 = c00601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00601.label = i2 - Integer.MIN_VALUE;
            } else {
                c00601 = new C00601(qj0Var);
            }
        } else {
            c00601 = new C00601(qj0Var);
        }
        Object listing = c00601.result;
        Object obj = tk0.R;
        int i3 = c00601.label;
        if (i3 == 0) {
            o56.d(listing);
            String strListingUrl = listingUrl("online", i);
            c00601.label = 1;
            listing = getListing(strListingUrl, c00601);
            if (listing == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(listing);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) listing) {
            if (obj2 instanceof TvShow) {
                arrayList.add(obj2);
            }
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

    public final void init(Context context) {
        xv1.f(context, "context");
        webViewResolver = new WebViewResolver(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Throwable {
        C00621 c00621;
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider;
        if (qj0Var instanceof C00621) {
            c00621 = (C00621) qj0Var;
            int i2 = c00621.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00621.label = i2 - Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(qj0Var);
            }
        } else {
            c00621 = new C00621(qj0Var);
        }
        Object document = c00621.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00621.label;
        if (i3 == 0) {
            o56.d(document);
            if (c24.J(str)) {
                return jc0.v(new Genre("anime-castellano", "Audio castellano", null, 4, null), new Genre("audio-latino", "Audio latino", null, 4, null), new Genre("en-emision-1", "En emisión", null, 4, null), new Genre("blu-ray-dvd-2", "BluRay-DVD", null, 4, null), new Genre("live-action", "Live action", null, 4, null), new Genre("tendencias", "Popular en la web", null, 4, null), new Genre("ratings", "Mejores valorados", null, 4, null), new Genre("audio-latino", "Audio latino", null, 4, null), new Genre("award-winning-anime", "Ganadores de premios", null, 4, null), new Genre("accion", "Accion", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("shonen", "Shonen", null, 4, null), new Genre("terror", "Terror", null, 4, null), new Genre("ver-anime", "Ver Anime", null, 4, null), new Genre("pelicula", "Peliculas", null, 4, null));
            }
            if (i > 1) {
                return j21.R;
            }
            String strF = sc0.f(getBaseUrl(), "/?s=", URLEncoder.encode(str, "UTF-8"));
            c00621.L$0 = this;
            c00621.label = 1;
            document = getDocument(strF, c00621);
            if (document == tk0Var) {
                return tk0Var;
            }
            animeOnlineNinjaProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animeOnlineNinjaProvider = (AnimeOnlineNinjaProvider) c00621.L$0;
            o56.d(document);
        }
        return animeOnlineNinjaProvider.parseListingItems((bx0) document);
    }
}
