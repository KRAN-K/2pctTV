package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.ArtworkRequestHeaders;
import defpackage.as3;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.d76;
import defpackage.di5;
import defpackage.f11;
import defpackage.hl0;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v66;
import defpackage.x12;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider implements Provider {
    private static final long DETAIL_CACHE_DURATION_MS = 120000;
    private static final String DOCUMENT_ACCEPT = "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8";
    private static final mi3 EPISODE_NUMBER_REGEX;
    private static final mi3 EPISODE_TITLE_REGEX;
    private static final mi3 EPISODE_TITLE_SUFFIX_REGEX;
    private static final mi3 EPISODE_URL_SUFFIX_REGEX;
    private static final String IMAGE_ACCEPT = "image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8";
    public static final SeriesTurcasProvider INSTANCE;
    private static final mi3 STYLE_URL_REGEX;
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final ConcurrentHashMap<String, CachedDocument> detailPageCache;
    private static final SeriesTurcasProvider$esprinahyExtractor$1 esprinahyExtractor;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final x12 service$delegate;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class CachedDocument {
        private final bx0 document;
        private final long timestamp;

        public CachedDocument(bx0 bx0Var, long j) {
            xv1.f(bx0Var, "document");
            this.document = bx0Var;
            this.timestamp = j;
        }

        public static /* synthetic */ CachedDocument copy$default(CachedDocument cachedDocument, bx0 bx0Var, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                bx0Var = cachedDocument.document;
            }
            if ((i & 2) != 0) {
                j = cachedDocument.timestamp;
            }
            return cachedDocument.copy(bx0Var, j);
        }

        public final bx0 component1() {
            return this.document;
        }

        public final long component2() {
            return this.timestamp;
        }

        public final CachedDocument copy(bx0 bx0Var, long j) {
            xv1.f(bx0Var, "document");
            return new CachedDocument(bx0Var, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedDocument)) {
                return false;
            }
            CachedDocument cachedDocument = (CachedDocument) obj;
            return xv1.a(this.document, cachedDocument.document) && this.timestamp == cachedDocument.timestamp;
        }

        public final bx0 getDocument() {
            return this.document;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return Long.hashCode(this.timestamp) + (this.document.hashCode() * 31);
        }

        public String toString() {
            return "CachedDocument(document=" + this.document + ", timestamp=" + this.timestamp + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SeriesTurcasService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getDetailPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {309}, m = "getDetailPage")
    public static final class AnonymousClass1 extends sj0 {
        long J$0;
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
            return SeriesTurcasProvider.this.getDetailPage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {225}, m = "getEpisodesBySeason")
    public static final class C04031 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04031(qj0<? super C04031> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {232}, m = "getGenre")
    public static final class C04041 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04041(qj0<? super C04041> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {MlKitException.MODEL_HASH_MISMATCH}, m = "getHome")
    public static final class C04051 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04051(qj0<? super C04051> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {249}, m = "getPeople")
    public static final class C04061 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04061(qj0<? super C04061> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getSearchGenres$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {297}, m = "getSearchGenres")
    public static final class C04071 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04071(qj0<? super C04071> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getSearchGenres(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {265}, m = "getServers")
    public static final class C04081 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04081(qj0<? super C04081> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {171}, m = "getTvShow")
    public static final class C04091 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04091(qj0<? super C04091> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {159}, m = "getTvShows")
    public static final class C04101 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04101(qj0<? super C04101> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SeriesTurcasProvider", f = "SeriesTurcasProvider.kt", l = {133, 143}, m = "search")
    public static final class C04111 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04111(qj0<? super C04111> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeriesTurcasProvider.this.search(null, 0, this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$esprinahyExtractor$1] */
    static {
        SeriesTurcasProvider seriesTurcasProvider = new SeriesTurcasProvider();
        INSTANCE = seriesTurcasProvider;
        name = "Series Turcas";
        baseUrl = "https://kaj.seriesturcastv.to";
        String strArtworkUrl = seriesTurcasProvider.artworkUrl(t00.p(seriesTurcasProvider.getBaseUrl(), "/wp-content/uploads/2021/04/favicon.png"), t00.p(seriesTurcasProvider.getBaseUrl(), "/home/"));
        if (strArtworkUrl == null) {
            strArtworkUrl = "";
        }
        logo = strArtworkUrl;
        language = TranslateLanguage.SPANISH;
        detailPageCache = new ConcurrentHashMap<>();
        service$delegate = di5.e(SeriesTurcasProvider$service$2.INSTANCE);
        esprinahyExtractor = new GenericPackedSourceExtractor() { // from class: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$esprinahyExtractor$1
            private final String name = "Esprinahy";
            private final String mainUrl = "https://esprinahy.com";
            private final String refererUrl = SeriesTurcasProvider.INSTANCE.getBaseUrl();

            @Override // com.streamflixreborn.streamflix.extractors.Extractor
            public String getMainUrl() {
                return this.mainUrl;
            }

            @Override // com.streamflixreborn.streamflix.extractors.Extractor
            public String getName() {
                return this.name;
            }

            @Override // com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor
            public String getRefererUrl() {
                return this.refererUrl;
            }
        };
        ni3 ni3Var = ni3.IGNORE_CASE;
        EPISODE_NUMBER_REGEX = new mi3("(?:cap[ií]tulo|eps?)\\s*(\\d+)", ni3Var);
        EPISODE_TITLE_REGEX = new mi3("(?:cap[ií]tulo|eps?)\\s*\\d+", ni3Var);
        EPISODE_TITLE_SUFFIX_REGEX = new mi3("\\s*[-–—]\\s*cap[ií]tulo\\s*\\d+.*$", ni3Var);
        EPISODE_URL_SUFFIX_REGEX = new mi3("-cap[ií]tulo-\\d+/?$", ni3Var);
        STYLE_URL_REGEX = new mi3("url\\([\"']?([^\"')]+)", ni3Var);
    }

    private SeriesTurcasProvider() {
    }

    private final String absoluteUrl(String str) {
        String string = c24.p0(str).toString();
        if (k24.u(string, "http://", false) || k24.u(string, "https://", false)) {
            return string;
        }
        return k24.u(string, "/", false) ? t00.p(getBaseUrl(), string) : sc0.f(getBaseUrl(), "/", string);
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
        } else if (k24.u(string, "/", false)) {
            string = t00.p(getBaseUrl(), string);
        }
        return ArtworkRequestHeaders.withHeaders$default(ArtworkRequestHeaders.INSTANCE, string, str2, getBaseUrl(), "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36", IMAGE_ACCEPT, null, 32, null);
    }

    private final String backgroundImage(c11 c11Var) {
        mi3 mi3Var = STYLE_URL_REGEX;
        String strH = c11Var.h("style");
        xv1.e(strH, "attr(...)");
        b92 b92VarB = mi3Var.b(strH);
        if (b92VarB != null) {
            return (String) ic0.W(1, b92VarB.a());
        }
        return null;
    }

    private final Integer extractEpisodeNumber(String str) {
        String str2;
        b92 b92VarB = EPISODE_NUMBER_REGEX.b(str);
        if (b92VarB == null || (str2 = (String) ic0.W(1, b92VarB.a())) == null) {
            return null;
        }
        return j24.k(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDetailPage(String str, qj0<? super bx0> qj0Var) {
        AnonymousClass1 anonymousClass1;
        long j;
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            CachedDocument cachedDocument = detailPageCache.get(str);
            if (cachedDocument != null) {
                if (jCurrentTimeMillis - cachedDocument.getTimestamp() >= DETAIL_CACHE_DURATION_MS) {
                    cachedDocument = null;
                }
                if (cachedDocument != null) {
                    return cachedDocument.getDocument();
                }
            }
            SeriesTurcasService service = getService();
            anonymousClass1.L$0 = str;
            anonymousClass1.J$0 = jCurrentTimeMillis;
            anonymousClass1.label = 1;
            page = service.getPage(str, anonymousClass1);
            if (page == tk0Var) {
                return tk0Var;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            str = (String) anonymousClass1.L$0;
            o56.d(page);
        }
        detailPageCache.put(str, new CachedDocument((bx0) page, j));
        return page;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSearchGenres(qj0<? super List<Genre>> qj0Var) {
        C04071 c04071;
        SeriesTurcasProvider seriesTurcasProvider;
        if (qj0Var instanceof C04071) {
            c04071 = (C04071) qj0Var;
            int i = c04071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04071.label = i - Integer.MIN_VALUE;
            } else {
                c04071 = new C04071(qj0Var);
            }
        } else {
            c04071 = new C04071(qj0Var);
        }
        Object page = c04071.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04071.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesTurcasService service = getService();
            String strP = t00.p(getBaseUrl(), "/home/");
            c04071.L$0 = this;
            c04071.label = 1;
            page = service.getPage(strP, c04071);
            if (page == tk0Var) {
                return tk0Var;
            }
            seriesTurcasProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seriesTurcasProvider = (SeriesTurcasProvider) c04071.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("a[href*='/generos/']");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            Genre genreLink = seriesTurcasProvider.parseGenreLink((c11) obj);
            if (genreLink != null) {
                arrayListU.add(genreLink);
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

    private final SeriesTurcasService getService() {
        Object value = service$delegate.getValue();
        xv1.e(value, "getValue(...)");
        return (SeriesTurcasService) value;
    }

    private final String imageSource(c11 c11Var) {
        Object next;
        String strH = c11Var.h("src");
        String strH2 = c11Var.h("data-src");
        String strH3 = c11Var.h("data-lazy-src");
        String strH4 = c11Var.h("srcset");
        xv1.e(strH4, "attr(...)");
        Iterator it = jc0.v(strH, strH2, strH3, c24.j0(c24.j0(strH4, ','), ' ')).iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            xv1.c(str);
            if (!c24.J(str)) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    private final String normalizeServerUrl(String str) {
        cq1 cq1VarC;
        xv1.f(str, "<this>");
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC == null) {
            return str;
        }
        String str2 = cq1VarC.d;
        String strB = cq1VarC.b();
        if (c24.w(str2, "esprinahy", true) && k24.u(strB, "/d/", false)) {
            bq1 bq1VarF = cq1VarC.f();
            bq1VarF.e(k24.s(strB, "/d/", "/f/"));
            return bq1VarF.c().i;
        }
        if (c24.w(str2, "vidmoly", true) && k24.u(strB, "/dl/", false)) {
            return t00.z("https://vidmoly.to/embed-", c24.q0(c24.S(strB, "/dl/"), '/'));
        }
        if (!c24.w(str2, "voe", true) || !k24.m(strB, "/download", false)) {
            return str;
        }
        String strG0 = c24.g0(c24.q0(c24.T(strB, "/download"), '/'), '/');
        bq1 bq1VarF2 = cq1VarC.f();
        bq1VarF2.e("/e/".concat(strG0));
        bq1VarF2.g = null;
        return bq1VarF2.c().i;
    }

    private final String pagedUrl(String str, int i) {
        if (i <= 1) {
            return str;
        }
        return c24.s0(str, '/') + "/page/" + i + "/";
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002f A[PHI: r7
  0x002f: PHI (r7v4 java.lang.Integer) = (r7v1 java.lang.Integer), (r7v3 java.lang.Integer) binds: [B:5:0x002d, B:8:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    private final List<Episode> parseEpisodes(bx0 bx0Var, String str) {
        Episode episode;
        f11 f11VarA0 = bx0Var.a0("#episodes a.episod[href]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            SeriesTurcasProvider seriesTurcasProvider = INSTANCE;
            String strX = c11Var.X();
            xv1.e(strX, "ownText(...)");
            Integer numExtractEpisodeNumber = seriesTurcasProvider.extractEpisodeNumber(strX);
            if (numExtractEpisodeNumber != null) {
                int iIntValue = numExtractEpisodeNumber.intValue();
                String strH = c11Var.h("href");
                xv1.e(strH, "attr(...)");
                episode = new Episode(seriesTurcasProvider.absoluteUrl(strH), iIntValue, cd2.l(iIntValue, "Capítulo "), null, str, null, null, null, 232, null);
            } else {
                String strD0 = c11Var.d0();
                xv1.e(strD0, "text(...)");
                numExtractEpisodeNumber = seriesTurcasProvider.extractEpisodeNumber(strD0);
                if (numExtractEpisodeNumber != null) {
                    int iIntValue2 = numExtractEpisodeNumber.intValue();
                    String strH2 = c11Var.h("href");
                    xv1.e(strH2, "attr(...)");
                    episode = new Episode(seriesTurcasProvider.absoluteUrl(strH2), iIntValue2, cd2.l(iIntValue2, "Capítulo "), null, str, null, null, null, 232, null);
                } else {
                    episode = null;
                }
            }
            if (episode != null) {
                arrayListU.add(episode);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            if (hashSet.add(((Episode) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$parseEpisodes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, arrayList);
    }

    private final TvShow parseFeaturedShow(c11 c11Var, String str) {
        c11 c11VarB0;
        String strD0;
        String string;
        Object obj;
        String strD1;
        String strD2;
        String strD3;
        c11 c11VarB1 = c11Var.b0("a.watchnow[href]");
        if (c11VarB1 == null || (c11VarB0 = c11Var.b0("h3.title")) == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            return null;
        }
        String strArtworkUrl = artworkUrl(c11Var.h("data-src"), str);
        String strH = c11VarB1.h("href");
        xv1.e(strH, "attr(...)");
        String strAbsoluteUrl = absoluteUrl(strH);
        c11 c11VarB2 = c11Var.b0(".desc");
        String string2 = (c11VarB2 == null || (strD3 = c11VarB2.d0()) == null) ? null : c24.p0(strD3).toString();
        f11 f11VarA0 = c11Var.a0(".meta span");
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
            strD2 = ((c11) obj).d0();
            xv1.e(strD2, "text(...)");
        } while (!c24.w(strD2, "min", true));
        c11 c11Var2 = (c11) obj;
        Integer runtimeMinutes = parseRuntimeMinutes(c11Var2 != null ? c11Var2.d0() : null);
        c11 c11VarB3 = c11Var.b0(".quality");
        String string3 = (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB4 = c11Var.b0(".imdb");
        return new TvShow(strAbsoluteUrl, string, string2, null, runtimeMinutes, null, string3, parseRating(c11VarB4 != null ? c11VarB4.d0() : null), strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, null, false, 261160, null);
    }

    private final Genre parseGenreLink(c11 c11Var) {
        String strE = c11Var.e("href");
        if (c24.J(strE)) {
            strE = c11Var.h("href");
        }
        xv1.e(strE, "ifBlank(...)");
        String string = c24.p0(strE).toString();
        String strS0 = c24.s0(t00.m(c11Var, "text(...)"), ',');
        if (c24.J(string) || c24.J(strS0)) {
            return null;
        }
        return new Genre(absoluteUrl(string), strS0, null, 4, null);
    }

    private final List<TvShow> parseLatestEpisodeShows(List<? extends c11> list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TvShow tvShowResolveEpisodeShow = INSTANCE.resolveEpisodeShow((c11) it.next(), str);
            if (tvShowResolveEpisodeShow != null) {
                arrayList.add(tvShowResolveEpisodeShow);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((TvShow) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final People parsePeopleLink(c11 c11Var) {
        String strE = c11Var.e("href");
        if (c24.J(strE)) {
            strE = c11Var.h("href");
        }
        xv1.e(strE, "ifBlank(...)");
        String string = c24.p0(strE).toString();
        String strS0 = c24.s0(t00.m(c11Var, "text(...)"), ',');
        if (c24.J(string) || c24.J(strS0)) {
            return null;
        }
        return new People(absoluteUrl(string), strS0, null, null, null, null, null, null, 252, null);
    }

    private final Double parseRating(String str) {
        Pattern patternCompile = Pattern.compile("\\d+(?:[.,]\\d+)?");
        xv1.e(patternCompile, "compile(...)");
        if (str == null) {
            str = "";
        }
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD != null) {
            return i24.g(k24.r(b92VarD.c(), ',', '.'));
        }
        return null;
    }

    private final Integer parseRuntimeMinutes(String str) {
        String str2;
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("(\\d+)\\s*min", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        if (str == null) {
            str = "";
        }
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD == null || (str2 = (String) ic0.W(1, b92VarD.a())) == null) {
            return null;
        }
        return j24.k(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TvShow parseShowCard(c11 c11Var, String str) {
        String strO;
        String strD0;
        String strD1;
        c11 c11VarB0 = c11Var.b0("a.poster[href], h3 a.title[href]");
        if (c11VarB0 == null) {
            return null;
        }
        c11 c11VarB1 = c11Var.b0("h3 a.title");
        if (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null || (strO = c24.p0(strD1).toString()) == null) {
            strO = cd2.o(c11VarB0, "title", "attr(...)");
        }
        String str2 = strO;
        if (c24.J(str2) || EPISODE_TITLE_REGEX.a(str2)) {
            return null;
        }
        String strH = c11VarB0.h("href");
        xv1.e(strH, "attr(...)");
        String strAbsoluteUrl = absoluteUrl(strH);
        c11 c11VarB2 = c11Var.b0(".quality");
        String string = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB3 = c11Var.b0("a.poster img");
        return new TvShow(strAbsoluteUrl, str2, null, null, null, null, string, null, artworkUrl(c11VarB3 != null ? imageSource(c11VarB3) : null, str), null, null, null, null, null, null, null, null, false, 261820, null);
    }

    private final TvShow resolveEpisodeShow(c11 c11Var, String str) {
        String strH;
        String strD0;
        c11 c11VarB0 = c11Var.b0("a.poster[href], h3 a.title[href]");
        if (c11VarB0 == null) {
            return null;
        }
        String strH2 = c11VarB0.h("href");
        xv1.e(strH2, "attr(...)");
        String strAbsoluteUrl = absoluteUrl(strH2);
        String strE = EPISODE_URL_SUFFIX_REGEX.e(strAbsoluteUrl, "/");
        if (strE.equals(strAbsoluteUrl)) {
            return null;
        }
        c11 c11VarB1 = c11Var.b0("h3 a.title");
        if (c11VarB1 == null || (strH = c11VarB1.d0()) == null) {
            strH = c11VarB0.h("title");
        }
        xv1.c(strH);
        String string = c24.p0(EPISODE_TITLE_SUFFIX_REGEX.e(strH, "")).toString();
        if (c24.J(string)) {
            return null;
        }
        c11 c11VarB2 = c11Var.b0(".quality");
        String string2 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString();
        c11 c11VarB3 = c11Var.b0("a.poster img");
        return new TvShow(strE, string, null, null, null, null, string2, null, artworkUrl(c11VarB3 != null ? imageSource(c11VarB3) : null, str), null, null, null, null, null, null, null, null, false, 261820, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C04031 c04031;
        String strAbsoluteUrl;
        SeriesTurcasProvider seriesTurcasProvider;
        if (qj0Var instanceof C04031) {
            c04031 = (C04031) qj0Var;
            int i = c04031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04031.label = i - Integer.MIN_VALUE;
            } else {
                c04031 = new C04031(qj0Var);
            }
        } else {
            c04031 = new C04031(qj0Var);
        }
        Object detailPage = c04031.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04031.label;
        if (i2 == 0) {
            o56.d(detailPage);
            strAbsoluteUrl = absoluteUrl(str);
            c04031.L$0 = this;
            c04031.L$1 = strAbsoluteUrl;
            c04031.label = 1;
            detailPage = getDetailPage(strAbsoluteUrl, c04031);
            if (detailPage == tk0Var) {
                return tk0Var;
            }
            seriesTurcasProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strAbsoluteUrl = (String) c04031.L$1;
            seriesTurcasProvider = (SeriesTurcasProvider) c04031.L$0;
            o56.d(detailPage);
        }
        bx0 bx0Var = (bx0) detailPage;
        c11 c11VarB0 = bx0Var.b0(".watch-extra .poster img");
        return seriesTurcasProvider.parseEpisodes(bx0Var, seriesTurcasProvider.artworkUrl(c11VarB0 != null ? seriesTurcasProvider.imageSource(c11VarB0) : null, strAbsoluteUrl));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04041 c04041;
        String strPagedUrl;
        String strR;
        char cCharAt;
        String strValueOf;
        String strD0;
        String string;
        if (qj0Var instanceof C04041) {
            c04041 = (C04041) qj0Var;
            int i2 = c04041.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04041.label = i2 - Integer.MIN_VALUE;
            } else {
                c04041 = new C04041(qj0Var);
            }
        } else {
            c04041 = new C04041(qj0Var);
        }
        Object page = c04041.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04041.label;
        if (i3 == 0) {
            o56.d(page);
            strPagedUrl = pagedUrl(absoluteUrl(str), i);
            SeriesTurcasService service = getService();
            c04041.L$0 = str;
            c04041.L$1 = strPagedUrl;
            c04041.label = 1;
            page = service.getPage(strPagedUrl, c04041);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) c04041.L$1;
            String str3 = (String) c04041.L$0;
            o56.d(page);
            strPagedUrl = str2;
            str = str3;
        }
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("#body .heading h1");
        int i4 = 0;
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null || (strR = c24.p0(c24.f0(string, ":", "")).toString()) == null) {
            strR = k24.r(c24.g0(c24.s0(str, '/'), '/'), '-', ' ');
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
                strR = k24.r(c24.g0(c24.s0(str, '/'), '/'), '-', ' ');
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
        f11 f11VarA0 = bx0Var.a0("#body .filmlist > .item");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            SeriesTurcasProvider seriesTurcasProvider = INSTANCE;
            xv1.c(c11Var);
            TvShow showCard = seriesTurcasProvider.parseShowCard(c11Var, strPagedUrl);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        return new Genre(str, strR, arrayListU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C04051 c04051;
        SeriesTurcasProvider seriesTurcasProvider;
        String str;
        List<TvShow> latestEpisodeShows;
        String strD0;
        if (qj0Var instanceof C04051) {
            c04051 = (C04051) qj0Var;
            int i = c04051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04051.label = i - Integer.MIN_VALUE;
                seriesTurcasProvider = this;
            } else {
                seriesTurcasProvider = this;
                c04051 = seriesTurcasProvider.new C04051(qj0Var);
            }
        } else {
            seriesTurcasProvider = this;
            c04051 = seriesTurcasProvider.new C04051(qj0Var);
        }
        Object obj = c04051.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04051.label;
        boolean z = true;
        if (i2 == 0) {
            o56.d(obj);
            String strP = t00.p(seriesTurcasProvider.getBaseUrl(), "/home/");
            SeriesTurcasService service = seriesTurcasProvider.getService();
            c04051.L$0 = strP;
            c04051.label = 1;
            Object page = service.getPage(strP, c04051);
            if (page == tk0Var) {
                return tk0Var;
            }
            str = strP;
            obj = page;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c04051.L$0;
            o56.d(obj);
        }
        bx0 bx0Var = (bx0) obj;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = bx0Var.a0("#slider .swiper-wrapper > .item");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj2;
            SeriesTurcasProvider seriesTurcasProvider2 = INSTANCE;
            xv1.c(c11Var);
            TvShow featuredShow = seriesTurcasProvider2.parseFeaturedShow(c11Var, str);
            if (featuredShow != null) {
                arrayListU.add(featuredShow);
            }
        }
        if (!arrayListU.isEmpty()) {
            arrayList.add(new Category("", arrayListU));
        }
        f11 f11VarA1 = bx0Var.a0("#body section.bl");
        xv1.e(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = f11VarA1.get(i4);
            i4++;
            c11 c11Var2 = (c11) obj3;
            c11 c11VarB0 = c11Var2.b0(".heading h2");
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            if (string == null) {
                string = "";
            }
            if (!c24.J(string)) {
                if (c24.w(string, "capitulo", z) || c24.w(string, "episodio", z)) {
                    SeriesTurcasProvider seriesTurcasProvider3 = INSTANCE;
                    f11 f11VarA2 = c11Var2.a0(".filmlist > .item");
                    xv1.e(f11VarA2, "select(...)");
                    latestEpisodeShows = seriesTurcasProvider3.parseLatestEpisodeShows(f11VarA2, str);
                } else {
                    f11 f11VarA3 = c11Var2.a0(".filmlist > .item");
                    latestEpisodeShows = t00.u(f11VarA3, "select(...)");
                    int size3 = f11VarA3.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj4 = f11VarA3.get(i5);
                        i5++;
                        c11 c11Var3 = (c11) obj4;
                        SeriesTurcasProvider seriesTurcasProvider4 = INSTANCE;
                        xv1.c(c11Var3);
                        TvShow showCard = seriesTurcasProvider4.parseShowCard(c11Var3, str);
                        if (showCard != null) {
                            latestEpisodeShows.add(showCard);
                        }
                    }
                }
                if (!latestEpisodeShows.isEmpty()) {
                    arrayList.add(new Category(string, latestEpisodeShows));
                }
            }
            z = true;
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
        throw new UnsupportedOperationException("Series Turcas is a series-only provider");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C04061 c04061;
        String str2;
        String str3;
        String strR;
        char cCharAt;
        String strValueOf;
        String strD0;
        String string;
        if (qj0Var instanceof C04061) {
            c04061 = (C04061) qj0Var;
            int i2 = c04061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04061.label = i2 - Integer.MIN_VALUE;
            } else {
                c04061 = new C04061(qj0Var);
            }
        } else {
            c04061 = new C04061(qj0Var);
        }
        Object obj = c04061.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04061.label;
        if (i3 == 0) {
            o56.d(obj);
            String strPagedUrl = pagedUrl(absoluteUrl(str), i);
            SeriesTurcasService service = getService();
            c04061.L$0 = str;
            c04061.L$1 = strPagedUrl;
            c04061.label = 1;
            Object page = service.getPage(strPagedUrl, c04061);
            if (page == tk0Var) {
                return tk0Var;
            }
            str2 = strPagedUrl;
            obj = page;
            str3 = str;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c04061.L$1;
            String str4 = (String) c04061.L$0;
            o56.d(obj);
            str3 = str4;
        }
        bx0 bx0Var = (bx0) obj;
        c11 c11VarB0 = bx0Var.b0("#body .heading h1");
        int i4 = 0;
        if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null || (strR = c24.p0(c24.f0(string, ":", "")).toString()) == null) {
            strR = k24.r(c24.g0(c24.s0(str3, '/'), '/'), '-', ' ');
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
                strR = k24.r(c24.g0(c24.s0(str3, '/'), '/'), '-', ' ');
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
        String str5 = strR;
        f11 f11VarA0 = bx0Var.a0("#body .filmlist > .item");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            SeriesTurcasProvider seriesTurcasProvider = INSTANCE;
            xv1.c(c11Var);
            TvShow showCard = seriesTurcasProvider.parseShowCard(c11Var, str2);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        return new People(str3, str5, null, null, null, null, null, arrayListU, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C04081 c04081;
        cq1 cq1VarC;
        String strJ0;
        String strValueOf;
        if (qj0Var instanceof C04081) {
            c04081 = (C04081) qj0Var;
            int i = c04081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04081.label = i - Integer.MIN_VALUE;
            } else {
                c04081 = new C04081(qj0Var);
            }
        } else {
            c04081 = new C04081(qj0Var);
        }
        Object page = c04081.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04081.label;
        if (i2 == 0) {
            o56.d(page);
            SeriesTurcasService service = getService();
            String strAbsoluteUrl = absoluteUrl(str);
            c04081.label = 1;
            page = service.getPage(strAbsoluteUrl, c04081);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0(".dltabsi .dl-contenti a[href]");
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
            if (i4 < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var = (c11) obj;
            String strE = c11Var.e("href");
            if (c24.J(strE)) {
                strE = c11Var.h("href");
            }
            xv1.e(strE, "ifBlank(...)");
            String string = c24.p0(strE).toString();
            if (k24.u(string, "http", false)) {
                String strNormalizeServerUrl = INSTANCE.normalizeServerUrl(string);
                xv1.f(strNormalizeServerUrl, "<this>");
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, strNormalizeServerUrl);
                    cq1VarC = bq1Var.c();
                } catch (IllegalArgumentException unused) {
                    cq1VarC = null;
                }
                String str2 = cq1VarC != null ? cq1VarC.d : null;
                if (str2 == null) {
                    str2 = "";
                }
                if (c24.w(str2, "vidmoly", true)) {
                    strJ0 = "VidMoly";
                } else if (c24.w(str2, "voe", true)) {
                    strJ0 = "VOE";
                } else if (c24.w(str2, "esprinahy", true)) {
                    strJ0 = "Esprinahy";
                } else {
                    strJ0 = c24.j0(str2, '.');
                    if (strJ0.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        char cCharAt = strJ0.charAt(0);
                        if (Character.isLowerCase(cCharAt)) {
                            Locale locale = Locale.ROOT;
                            xv1.e(locale, "ROOT");
                            strValueOf = p66.f(cCharAt, locale);
                        } else {
                            strValueOf = String.valueOf(cCharAt);
                        }
                        sb.append((Object) strValueOf);
                        String strSubstring = strJ0.substring(1);
                        xv1.e(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        strJ0 = sb.toString();
                    }
                    if (c24.J(strJ0)) {
                        strJ0 = "Server";
                    }
                }
                server = new Video.Server(strNormalizeServerUrl, cd2.m(i6, strJ0, " "), strNormalizeServerUrl);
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
            Object obj2 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(((Video.Server) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0295  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v24, types: [j21] */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C04091 c04091;
        String str2;
        SeriesTurcasProvider seriesTurcasProvider;
        String str3;
        Object obj;
        ?? arrayList;
        String string;
        List<Episode> list;
        String str4;
        String string2;
        String strD0;
        c11 c11VarB0;
        String strBackgroundImage;
        c11 c11VarB1;
        c11 c11VarB2;
        String strD1;
        f11 f11VarA0;
        Object obj2;
        String strD2;
        String strD3;
        String strD4;
        f11 f11VarA1;
        String strD5;
        if (qj0Var instanceof C04091) {
            c04091 = (C04091) qj0Var;
            int i = c04091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04091.label = i - Integer.MIN_VALUE;
            } else {
                c04091 = new C04091(qj0Var);
            }
        } else {
            c04091 = new C04091(qj0Var);
        }
        Object obj3 = c04091.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04091.label;
        if (i2 == 0) {
            o56.d(obj3);
            String strAbsoluteUrl = absoluteUrl(str);
            c04091.L$0 = this;
            c04091.L$1 = strAbsoluteUrl;
            c04091.label = 1;
            Object detailPage = getDetailPage(strAbsoluteUrl, c04091);
            if (detailPage == tk0Var) {
                return tk0Var;
            }
            str2 = strAbsoluteUrl;
            obj3 = detailPage;
            seriesTurcasProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) c04091.L$1;
            seriesTurcasProvider = (SeriesTurcasProvider) c04091.L$0;
            o56.d(obj3);
            str2 = str5;
        }
        bx0 bx0Var = (bx0) obj3;
        c11 c11VarB3 = bx0Var.b0(".watch-extra section.info");
        if (c11VarB3 == null) {
            c11VarB3 = bx0Var;
        }
        c11 c11VarB4 = c11VarB3.b0(".poster img");
        String strArtworkUrl = seriesTurcasProvider.artworkUrl(c11VarB4 != null ? seriesTurcasProvider.imageSource(c11VarB4) : null, str2);
        c11 c11VarB5 = c11VarB3.b0("h1.title");
        String string3 = (c11VarB5 == null || (strD5 = c11VarB5.d0()) == null) ? null : c24.p0(strD5).toString();
        if (string3 == null) {
            string3 = "";
        }
        c11 c11VarB6 = c11VarB3.b0(".meta.lg");
        f11 f11VarA2 = c11VarB3.a0("a[href*='/generos/']");
        ArrayList arrayListU = t00.u(f11VarA2, "select(...)");
        int size = f11VarA2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj4 = f11VarA2.get(i3);
            i3++;
            Genre genreLink = seriesTurcasProvider.parseGenreLink((c11) obj4);
            if (genreLink != null) {
                arrayListU.add(genreLink);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayListU.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj5 = arrayListU.get(i4);
            i4++;
            if (hashSet.add(((Genre) obj5).getId())) {
                arrayList2.add(obj5);
            }
        }
        f11 f11VarA3 = c11VarB3.a0(".mvici-right > div");
        xv1.e(f11VarA3, "select(...)");
        int size3 = f11VarA3.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                str3 = string3;
                obj = null;
                break;
            }
            obj = f11VarA3.get(i5);
            i5++;
            String strD6 = ((c11) obj).d0();
            xv1.e(strD6, "text(...)");
            str3 = string3;
            if (k24.u(c24.p0(strD6).toString(), "Director:", true)) {
                break;
            }
            string3 = str3;
        }
        c11 c11Var = (c11) obj;
        if (c11Var == null || (f11VarA1 = c11Var.a0("a[href]")) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList();
            int size4 = f11VarA1.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = f11VarA1.get(i6);
                i6++;
                People peopleLink = seriesTurcasProvider.parsePeopleLink((c11) obj6);
                if (peopleLink != null) {
                    arrayList.add(peopleLink);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = j21.R;
        }
        ?? r21 = arrayList;
        f11 f11VarA4 = c11VarB3.a0(".casts a[href]");
        ArrayList arrayListU2 = t00.u(f11VarA4, "select(...)");
        int size5 = f11VarA4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj7 = f11VarA4.get(i7);
            i7++;
            People peopleLink2 = seriesTurcasProvider.parsePeopleLink((c11) obj7);
            if (peopleLink2 != null) {
                arrayListU2.add(peopleLink2);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size6 = arrayListU2.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj8 = arrayListU2.get(i8);
            i8++;
            if (hashSet2.add(((People) obj8).getId())) {
                arrayList3.add(obj8);
            }
        }
        List<Episode> episodes = seriesTurcasProvider.parseEpisodes(bx0Var, strArtworkUrl);
        c11 c11VarB7 = bx0Var.b0("#episodes .episod .glowi");
        if (c11VarB7 == null || (strD4 = c11VarB7.d0()) == null || (string = c24.p0(strD4).toString()) == null) {
            string = "Temporada 1";
        } else {
            if (!k24.u(string, "Temporada", true)) {
                string = null;
            }
            if (string == null) {
                string = "Temporada 1";
            }
        }
        f11 f11VarA5 = bx0Var.a0("section.bl");
        xv1.e(f11VarA5, "select(...)");
        List listO = as3.o(as3.c(as3.f(as3.l(as3.h(as3.e(ic0.L(f11VarA5), SeriesTurcasProvider$getTvShow$recommendations$1.INSTANCE), SeriesTurcasProvider$getTvShow$recommendations$2.INSTANCE), new SeriesTurcasProvider$getTvShow$recommendations$3(str2)), new SeriesTurcasProvider$getTvShow$recommendations$4(str2)), SeriesTurcasProvider$getTvShow$recommendations$5.INSTANCE));
        c11 c11VarB8 = c11VarB3.b0(".desc");
        String string4 = (c11VarB8 == null || (strD3 = c11VarB8.d0()) == null) ? null : c24.p0(strD3).toString();
        c11 c11VarB9 = c11VarB3.b0("a[href*='/ano/']");
        String string5 = (c11VarB9 == null || (strD2 = c11VarB9.d0()) == null) ? null : c24.p0(strD2).toString();
        if (c11VarB6 != null && (f11VarA0 = c11VarB6.a0("span")) != null) {
            int size7 = f11VarA0.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    list = episodes;
                    str4 = string5;
                    obj2 = null;
                    break;
                }
                obj2 = f11VarA0.get(i9);
                i9++;
                String strD7 = ((c11) obj2).d0();
                xv1.e(strD7, "text(...)");
                list = episodes;
                str4 = string5;
                if (c24.w(strD7, "min", true)) {
                    break;
                }
                episodes = list;
                string5 = str4;
            }
            c11 c11Var2 = (c11) obj2;
            String strD8 = c11Var2 != null ? c11Var2.d0() : null;
            Integer runtimeMinutes = seriesTurcasProvider.parseRuntimeMinutes(strD8);
            if (c11VarB6 != null || (c11VarB2 = c11VarB6.b0(".quality")) == null || (strD1 = c11VarB2.d0()) == null) {
                string2 = null;
            } else {
                string2 = c24.p0(strD1).toString();
            }
            if (c11VarB6 != null || (c11VarB1 = c11VarB6.b0(".imdb")) == null) {
                strD0 = null;
            } else {
                strD0 = c11VarB1.d0();
            }
            Double rating = seriesTurcasProvider.parseRating(strD0);
            c11VarB0 = bx0Var.b0("#watch .play");
            if (c11VarB0 != null) {
                strBackgroundImage = seriesTurcasProvider.backgroundImage(c11VarB0);
            } else {
                strBackgroundImage = null;
            }
            return new TvShow(str2, str3, string4, str4, runtimeMinutes, null, string2, rating, strArtworkUrl, seriesTurcasProvider.artworkUrl(strBackgroundImage, str2), null, null, v66.p(new Season(str2, 1, string, strArtworkUrl, null, list, 16, null)), arrayList2, r21, arrayList3, listO, false, 134176, null);
        }
        list = episodes;
        str4 = string5;
        Integer runtimeMinutes2 = seriesTurcasProvider.parseRuntimeMinutes(strD8);
        if (c11VarB6 != null) {
            string2 = null;
        } else {
            string2 = null;
        }
        if (c11VarB6 != null) {
            strD0 = null;
        } else {
            strD0 = null;
        }
        Double rating2 = seriesTurcasProvider.parseRating(strD0);
        c11VarB0 = bx0Var.b0("#watch .play");
        if (c11VarB0 != null) {
            strBackgroundImage = seriesTurcasProvider.backgroundImage(c11VarB0);
        } else {
            strBackgroundImage = null;
        }
        return new TvShow(str2, str3, string4, str4, runtimeMinutes2, null, string2, rating2, strArtworkUrl, seriesTurcasProvider.artworkUrl(strBackgroundImage, str2), null, null, v66.p(new Season(str2, 1, string, strArtworkUrl, null, list, 16, null)), arrayList2, r21, arrayList3, listO, false, 134176, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C04101 c04101;
        String strP;
        if (qj0Var instanceof C04101) {
            c04101 = (C04101) qj0Var;
            int i2 = c04101.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04101.label = i2 - Integer.MIN_VALUE;
            } else {
                c04101 = new C04101(qj0Var);
            }
        } else {
            c04101 = new C04101(qj0Var);
        }
        Object page = c04101.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04101.label;
        if (i3 == 0) {
            o56.d(page);
            if (i > 1) {
                return j21.R;
            }
            strP = t00.p(getBaseUrl(), "/series/");
            SeriesTurcasService service = getService();
            c04101.L$0 = strP;
            c04101.label = 1;
            page = service.getPage(strP, c04101);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strP = (String) c04101.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("#body .filmlist > .item");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj;
            SeriesTurcasProvider seriesTurcasProvider = INSTANCE;
            xv1.c(c11Var);
            TvShow showCard = seriesTurcasProvider.parseShowCard(c11Var, strP);
            if (showCard != null) {
                arrayListU.add(showCard);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i4 < size2) {
            Object obj2 = arrayListU.get(i4);
            i4++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return c24.w(server.getSrc(), "esprinahy.com", true) ? esprinahyExtractor.extract(server.getSrc(), server, qj0Var) : Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r10 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if (r10 == r1) goto L35;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r8, int r9, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r10) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
