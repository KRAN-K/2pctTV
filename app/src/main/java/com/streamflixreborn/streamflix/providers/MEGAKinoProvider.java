package com.streamflixreborn.streamflix.providers;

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
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.d76;
import defpackage.dm3;
import defpackage.ew2;
import defpackage.f11;
import defpackage.i91;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.l46;
import defpackage.lo2;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import defpackage.zq0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MEGAKinoProvider implements Provider {
    private static final String DEFAULT_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:147.0) Gecko/20100101 Firefox/147.0";
    private static volatile long lastDomainCheck;
    private static long lastTokenTime;
    public static final MEGAKinoProvider INSTANCE = new MEGAKinoProvider();
    private static final String name = "MEGAKino";
    private static final String DEFAULT_BASE_URL = "https://megakino29.com";
    private static volatile String currentBaseUrl = DEFAULT_BASE_URL;
    private static final String logo = "https://images2.imgbox.com/a2/83/OubSojBq_o.png";
    private static final String language = TranslateLanguage.GERMAN;
    private static volatile MEGAKinoService service = MEGAKinoService.Companion.build(DEFAULT_BASE_URL);
    private static final mi3 SEASON_SUFFIX = new mi3("\\s*-\\s*(?:Staffel\\s*(\\d+)|(\\d+)\\.?\\s*Staffel)\\s*$", ni3.IGNORE_CASE);

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface MEGAKinoService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final MEGAKinoService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.j = new lo2();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                return (MEGAKinoService) t00.j(JsoupConverterFactory.Companion, r74VarF, MEGAKinoService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object search$default(MEGAKinoService mEGAKinoService, String str, String str2, int i, int i2, int i3, String str3, qj0 qj0Var, int i4, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i4 & 1) != 0) {
                    str = "search";
                }
                if ((i4 & 2) != 0) {
                    str2 = "search";
                }
                if ((i4 & 8) != 0) {
                    i2 = 0;
                }
                return mEGAKinoService.search(str, str2, i, i2, i3, str3, qj0Var);
            }
        }

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1
        Object getDocument(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1("/films/")
        Object getFilms(qj0<? super bx0> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1("{path}page/{page}/")
        Object getPage(@tx2(encoded = true, value = "path") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1("/serials/")
        Object getSerials(qj0<? super bx0> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @mg1("index.php?yg=token")
        Object getToken(qj0<? super wl3> qj0Var);

        @tk1({MEGAKinoProvider.DEFAULT_AGENT})
        @ew2("index.php?do=search")
        @kc1
        Object search(@i91("do") String str, @i91("subaction") String str2, @i91("search_start") int i, @i91("full_search") int i2, @i91("result_from") int i3, @i91("story") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureDomain$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {119}, m = "ensureDomain")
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
            return MEGAKinoProvider.this.ensureDomain(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {141, 144}, m = "ensureToken")
    public static final class C03021 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03021(qj0<? super C03021> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.ensureToken(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {465, 467, 473, 475}, m = "getEpisodesBySeason")
    public static final class C03031 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03031(qj0<? super C03031> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {273, 276, 278}, m = "getGenre")
    public static final class C03041 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03041(qj0<? super C03041> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {218, 219}, m = "getHome")
    public static final class C03051 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03051(qj0<? super C03051> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {335, 337, 340}, m = "getMovie")
    public static final class C03061 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03061(qj0<? super C03061> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {313, 315, 317}, m = "getMovies")
    public static final class C03071 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03071(qj0<? super C03071> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {293, 295}, m = "getPeople")
    public static final class C03081 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03081(qj0<? super C03081> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {505, 510, 537}, m = "getServers")
    public static final class C03091 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03091(qj0<? super C03091> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {387, 389, 396, 407}, m = "getTvShow")
    public static final class C03101 extends sj0 {
        int I$0;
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

        public C03101(qj0<? super C03101> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {324, 326, 328}, m = "getTvShows")
    public static final class C03111 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03111(qj0<? super C03111> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider", f = "MEGAKinoProvider.kt", l = {237, 239, 260}, m = "search")
    public static final class C03121 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03121(qj0<? super C03121> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MEGAKinoProvider.this.search(null, 0, this);
        }
    }

    private MEGAKinoProvider() {
    }

    private final String baseTitle(String str) {
        return c24.p0(SEASON_SUFFIX.e(str, "")).toString();
    }

    private final List<AppAdapter.Item> collapseSeasons(List<? extends AppAdapter.Item> list) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AppAdapter.Item item : list) {
            if (item instanceof TvShow) {
                TvShow tvShow = (TvShow) item;
                if (seasonOf(tvShow.getTitle()) != null) {
                    String lowerCase = baseTitle(tvShow.getTitle()).toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    Integer numSeasonOf = seasonOf(tvShow.getTitle());
                    int iIntValue = numSeasonOf != null ? numSeasonOf.intValue() : 1;
                    Integer num = (Integer) linkedHashMap.get(lowerCase);
                    if (num == null) {
                        linkedHashMap.put(lowerCase, Integer.valueOf(arrayList.size()));
                        arrayList.add(item);
                    } else {
                        Object obj = arrayList.get(num.intValue());
                        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.TvShow");
                        Integer numSeasonOf2 = seasonOf(((TvShow) obj).getTitle());
                        if (iIntValue < (numSeasonOf2 != null ? numSeasonOf2.intValue() : Integer.MAX_VALUE)) {
                            arrayList.set(num.intValue(), item);
                        }
                    }
                }
            }
            arrayList.add(item);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object ensureDomain(qj0<? super pu4> qj0Var) {
        AnonymousClass1 anonymousClass1;
        pu4 pu4Var = pu4.a;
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
        Object objG = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(objG);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lastDomainCheck >= 1800000) {
                    lastDomainCheck = jCurrentTimeMillis;
                    zq0 zq0Var = jw0.b;
                    MEGAKinoProvider$ensureDomain$finalUrl$1 mEGAKinoProvider$ensureDomain$finalUrl$1 = new MEGAKinoProvider$ensureDomain$finalUrl$1(null);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 1;
                    objG = l46.g(zq0Var, mEGAKinoProvider$ensureDomain$finalUrl$1, anonymousClass1);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                }
                return pu4Var;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
            cq1 cq1Var = (cq1) objG;
            String str = cq1Var.a + "://" + cq1Var.d;
            if (!xv1.a(str, currentBaseUrl)) {
                currentBaseUrl = str;
                service = MEGAKinoService.Companion.build(str);
                lastTokenTime = 0L;
            }
        } catch (Exception unused) {
        }
        return pu4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r9.getToken(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ensureToken(defpackage.qj0<? super defpackage.pu4> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.streamflixreborn.streamflix.providers.MEGAKinoProvider.C03021
            if (r0 == 0) goto L13
            r0 = r9
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureToken$1 r0 = (com.streamflixreborn.streamflix.providers.MEGAKinoProvider.C03021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureToken$1 r0 = new com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureToken$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider r0 = (com.streamflixreborn.streamflix.providers.MEGAKinoProvider) r0
            defpackage.o56.d(r9)     // Catch: java.lang.Exception -> L6e
            goto L68
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L36:
            java.lang.Object r2 = r0.L$0
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider r2 = (com.streamflixreborn.streamflix.providers.MEGAKinoProvider) r2
            defpackage.o56.d(r9)
            goto L4d
        L3e:
            defpackage.o56.d(r9)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r8.ensureDomain(r0)
            if (r9 != r1) goto L4c
            goto L67
        L4c:
            r2 = r8
        L4d:
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = com.streamflixreborn.streamflix.providers.MEGAKinoProvider.lastTokenTime
            long r4 = r4 - r6
            r6 = 600000(0x927c0, double:2.964394E-318)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L6e
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider$MEGAKinoService r9 = com.streamflixreborn.streamflix.providers.MEGAKinoProvider.service     // Catch: java.lang.Exception -> L6e
            r0.L$0 = r2     // Catch: java.lang.Exception -> L6e
            r0.label = r3     // Catch: java.lang.Exception -> L6e
            java.lang.Object r9 = r9.getToken(r0)     // Catch: java.lang.Exception -> L6e
            if (r9 != r1) goto L68
        L67:
            return r1
        L68:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6e
            com.streamflixreborn.streamflix.providers.MEGAKinoProvider.lastTokenTime = r0     // Catch: java.lang.Exception -> L6e
        L6e:
            pu4 r9 = defpackage.pu4.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MEGAKinoProvider.ensureToken(qj0):java.lang.Object");
    }

    private final List<AppAdapter.Item> parseCards(List<? extends c11> list) {
        Object tvShow;
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            String strO = cd2.o(c11Var, "href", "attr(...)");
            String strReplaceAll = t00.y("^https?://[^/]+", "compile(...)", strO, "input", strO).replaceAll("");
            xv1.e(strReplaceAll, "replaceAll(...)");
            String strL = c11Var.a0("h3.poster__title").l();
            xv1.e(strL, "text(...)");
            String string = c24.p0(strL).toString();
            Object obj = null;
            if (!c24.J(strReplaceAll) && !c24.J(string)) {
                String strP = t00.p(INSTANCE.getBaseUrl(), c11Var.a0("div.poster__img img").e("data-src"));
                f11 f11VarA0 = c11Var.a0("ul.poster__subtitle li");
                xv1.e(f11VarA0, "select(...)");
                List listW0 = ic0.w0(f11VarA0);
                ArrayList arrayList2 = new ArrayList(kc0.B(listW0, 10));
                Iterator it = listW0.iterator();
                while (it.hasNext()) {
                    String strD0 = ((c11) it.next()).d0();
                    xv1.e(strD0, "text(...)");
                    arrayList2.add(c24.p0(strD0).toString());
                }
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    String str = (String) obj2;
                    Pattern patternCompile = Pattern.compile("(19|20)\\d{2}");
                    xv1.e(patternCompile, "compile(...)");
                    xv1.f(str, "input");
                    if (patternCompile.matcher(str).matches()) {
                        obj = obj2;
                        break;
                    }
                }
                String str2 = (String) obj;
                if (c24.w(strReplaceAll, "/serials/", false) || INSTANCE.seasonOf(string) != null) {
                    tvShow = new TvShow(strReplaceAll, string, null, str2, null, null, null, null, strP, null, null, null, null, null, null, null, null, false, 261876, null);
                } else {
                    if (!arrayList2.isEmpty()) {
                        int size2 = arrayList2.size();
                        while (true) {
                            if (i < size2) {
                                Object obj3 = arrayList2.get(i);
                                i++;
                                if (c24.w((String) obj3, "Serien", true)) {
                                    tvShow = new TvShow(strReplaceAll, string, null, str2, null, null, null, null, strP, null, null, null, null, null, null, null, null, false, 261876, null);
                                }
                            }
                        }
                    }
                    tvShow = new Movie(strReplaceAll, string, null, str2, null, null, null, null, strP, null, null, null, null, null, null, null, false, 130804, null);
                }
                obj = tvShow;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<AppAdapter.Item> parseContentItems(c11 c11Var) {
        f11 f11VarA0 = c11Var.a0("div#dle-content a.poster.grid-item");
        xv1.e(f11VarA0, "select(...)");
        return parseCards(ic0.w0(f11VarA0));
    }

    private final Integer seasonOf(String str) {
        b92 b92VarB = SEASON_SUFFIX.b(str);
        if (b92VarB == null) {
            return null;
        }
        CharSequence charSequence = (CharSequence) ((z82) b92VarB.a()).get(1);
        if (charSequence.length() == 0) {
            charSequence = (String) ((z82) b92VarB.a()).get(2);
        }
        return j24.k((String) charSequence);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return currentBaseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d A[PHI: r4 r5
  0x010d: PHI (r4v5 bx0) = (r4v3 bx0), (r4v6 bx0) binds: [B:38:0x00ea, B:45:0x010b] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r5v9 java.lang.String) = (r5v6 java.lang.String), (r5v10 java.lang.String) binds: [B:38:0x00ea, B:45:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0187  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C03031 c03031;
        String str2;
        MEGAKinoProvider mEGAKinoProvider;
        String str3;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        Integer numSeasonOf;
        int iIntValue;
        Object tvShow$default;
        bx0 bx0Var2;
        String str4;
        int i;
        TvShow tvShow;
        bx0 bx0Var3;
        String str5;
        Iterable iterable;
        ArrayList arrayList;
        f11 f11VarA0;
        int size;
        int i2;
        String strD0;
        b92 b92VarA;
        int size2;
        int i3;
        Iterator it;
        Object next;
        Episode episode;
        String title;
        String poster;
        String overview;
        String str6;
        Integer numK;
        if (qj0Var instanceof C03031) {
            c03031 = (C03031) qj0Var;
            int i4 = c03031.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03031.label = i4 - Integer.MIN_VALUE;
            } else {
                c03031 = new C03031(qj0Var);
            }
        } else {
            c03031 = new C03031(qj0Var);
        }
        C03031 c03032 = c03031;
        Object episodesBySeason = c03032.result;
        tk0 tk0Var = tk0.R;
        int i5 = c03032.label;
        if (i5 == 0) {
            o56.d(episodesBySeason);
            c03032.L$0 = this;
            str2 = str;
            c03032.L$1 = str2;
            c03032.label = 1;
            if (ensureToken(c03032) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i5 == 1) {
            String str7 = (String) c03032.L$1;
            mEGAKinoProvider = (MEGAKinoProvider) c03032.L$0;
            o56.d(episodesBySeason);
            str2 = str7;
        } else {
            if (i5 == 2) {
                String str8 = (String) c03032.L$1;
                mEGAKinoProvider2 = (MEGAKinoProvider) c03032.L$0;
                o56.d(episodesBySeason);
                str3 = str8;
                bx0Var = (bx0) episodesBySeason;
                String strL = bx0Var.a0("h1[itemprop='name']").l();
                xv1.e(strL, "text(...)");
                String string = c24.p0(strL).toString();
                numSeasonOf = mEGAKinoProvider2.seasonOf(string);
                if (numSeasonOf != null) {
                    iIntValue = numSeasonOf.intValue();
                } else {
                    iIntValue = 1;
                }
                String strBaseTitle = mEGAKinoProvider2.baseTitle(string);
                TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                String language2 = mEGAKinoProvider2.getLanguage();
                c03032.L$0 = str3;
                c03032.L$1 = bx0Var;
                c03032.I$0 = iIntValue;
                c03032.label = 3;
                tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils, strBaseTitle, null, language2, c03032, 2, null);
                if (tvShow$default != tk0Var) {
                    bx0Var2 = bx0Var;
                    episodesBySeason = tvShow$default;
                    str4 = str3;
                    i = iIntValue;
                    tvShow = (TvShow) episodesBySeason;
                    if (tvShow != null) {
                        TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
                        String id = tvShow.getId();
                        String language3 = INSTANCE.getLanguage();
                        c03032.L$0 = str4;
                        c03032.L$1 = bx0Var2;
                        c03032.label = 4;
                        episodesBySeason = tmdbUtils2.getEpisodesBySeason(id, i, language3, c03032);
                        if (episodesBySeason != tk0Var) {
                            bx0Var3 = bx0Var2;
                            str5 = str4;
                        }
                    } else {
                        iterable = j21.R;
                        bx0Var3 = bx0Var2;
                        str5 = str4;
                    }
                    arrayList = new ArrayList();
                    f11VarA0 = bx0Var3.a0("select.se-select option");
                    xv1.c(f11VarA0);
                    size = f11VarA0.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj = f11VarA0.get(i2);
                        i2++;
                        c11 c11Var = (c11) obj;
                        String strH = c11Var.h("value");
                        strD0 = c11Var.d0();
                        String strF = sc0.f(str5, "|", strH);
                        Pattern patternCompile = Pattern.compile("Episode\\s+(\\d+)");
                        xv1.e(patternCompile, "compile(...)");
                        xv1.c(strD0);
                        Matcher matcher = patternCompile.matcher(strD0);
                        xv1.e(matcher, "matcher(...)");
                        b92VarA = b56.a(matcher, 0, strD0);
                        if (b92VarA != null) {
                            size2 = arrayList.size() + 1;
                        } else {
                            size2 = arrayList.size() + 1;
                        }
                        i3 = size2;
                        it = iterable.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((Episode) next).getNumber() != i3);
                        episode = (Episode) next;
                        if (episode != null) {
                            title = strD0;
                        } else {
                            title = strD0;
                        }
                        if (episode != null) {
                            poster = episode.getPoster();
                        } else {
                            poster = null;
                        }
                        if (episode != null) {
                            overview = episode.getOverview();
                        } else {
                            overview = null;
                        }
                        arrayList.add(new Episode(strF, i3, title, null, poster, overview, null, null, 200, null));
                    }
                    return arrayList;
                }
                return tk0Var;
            }
            if (i5 == 3) {
                i = c03032.I$0;
                bx0Var2 = (bx0) c03032.L$1;
                str4 = (String) c03032.L$0;
                o56.d(episodesBySeason);
                tvShow = (TvShow) episodesBySeason;
                if (tvShow != null) {
                    TmdbUtils tmdbUtils3 = TmdbUtils.INSTANCE;
                    String id2 = tvShow.getId();
                    String language4 = INSTANCE.getLanguage();
                    c03032.L$0 = str4;
                    c03032.L$1 = bx0Var2;
                    c03032.label = 4;
                    episodesBySeason = tmdbUtils3.getEpisodesBySeason(id2, i, language4, c03032);
                    if (episodesBySeason != tk0Var) {
                        bx0Var3 = bx0Var2;
                        str5 = str4;
                    }
                    return tk0Var;
                }
                iterable = j21.R;
                bx0Var3 = bx0Var2;
                str5 = str4;
                arrayList = new ArrayList();
                f11VarA0 = bx0Var3.a0("select.se-select option");
                xv1.c(f11VarA0);
                size = f11VarA0.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj2 = f11VarA0.get(i2);
                    i2++;
                    c11 c11Var2 = (c11) obj2;
                    String strH2 = c11Var2.h("value");
                    strD0 = c11Var2.d0();
                    String strF2 = sc0.f(str5, "|", strH2);
                    Pattern patternCompile2 = Pattern.compile("Episode\\s+(\\d+)");
                    xv1.e(patternCompile2, "compile(...)");
                    xv1.c(strD0);
                    Matcher matcher2 = patternCompile2.matcher(strD0);
                    xv1.e(matcher2, "matcher(...)");
                    b92VarA = b56.a(matcher2, 0, strD0);
                    if (b92VarA != null || (str6 = (String) ((z82) b92VarA.a()).get(1)) == null || (numK = j24.k(str6)) == null) {
                        size2 = arrayList.size() + 1;
                    } else {
                        size2 = numK.intValue();
                    }
                    i3 = size2;
                    it = iterable.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Episode) next).getNumber() != i3);
                    episode = (Episode) next;
                    if (episode != null || (title = episode.getTitle()) == null) {
                        title = strD0;
                    }
                    if (episode != null) {
                        poster = episode.getPoster();
                    } else {
                        poster = null;
                    }
                    if (episode != null) {
                        overview = episode.getOverview();
                    } else {
                        overview = null;
                    }
                    arrayList.add(new Episode(strF2, i3, title, null, poster, overview, null, null, 200, null));
                }
                return arrayList;
            }
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bx0Var3 = (bx0) c03032.L$1;
            str5 = (String) c03032.L$0;
            o56.d(episodesBySeason);
        }
        iterable = (List) episodesBySeason;
        if (iterable == null) {
            bx0Var2 = bx0Var3;
            str4 = str5;
            iterable = j21.R;
            bx0Var3 = bx0Var2;
            str5 = str4;
        }
        arrayList = new ArrayList();
        f11VarA0 = bx0Var3.a0("select.se-select option");
        xv1.c(f11VarA0);
        size = f11VarA0.size();
        i2 = 0;
        while (i2 < size) {
            Object obj3 = f11VarA0.get(i2);
            i2++;
            c11 c11Var3 = (c11) obj3;
            String strH3 = c11Var3.h("value");
            strD0 = c11Var3.d0();
            String strF3 = sc0.f(str5, "|", strH3);
            Pattern patternCompile3 = Pattern.compile("Episode\\s+(\\d+)");
            xv1.e(patternCompile3, "compile(...)");
            xv1.c(strD0);
            Matcher matcher3 = patternCompile3.matcher(strD0);
            xv1.e(matcher3, "matcher(...)");
            b92VarA = b56.a(matcher3, 0, strD0);
            if (b92VarA != null) {
                size2 = arrayList.size() + 1;
            } else {
                size2 = arrayList.size() + 1;
            }
            i3 = size2;
            it = iterable.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Episode) next).getNumber() != i3);
            episode = (Episode) next;
            if (episode != null) {
                title = strD0;
            } else {
                title = strD0;
            }
            if (episode != null) {
                poster = episode.getPoster();
            } else {
                poster = null;
            }
            if (episode != null) {
                overview = episode.getOverview();
            } else {
                overview = null;
            }
            arrayList.add(new Episode(strF3, i3, title, null, poster, overview, null, null, 200, null));
        }
        return arrayList;
        String strP = t00.p(mEGAKinoProvider.getBaseUrl(), str2);
        MEGAKinoService mEGAKinoService = service;
        c03032.L$0 = mEGAKinoProvider;
        c03032.L$1 = str2;
        c03032.label = 2;
        Object document = mEGAKinoService.getDocument(strP, c03032);
        if (document != tk0Var) {
            str3 = str2;
            episodesBySeason = document;
            mEGAKinoProvider2 = mEGAKinoProvider;
            bx0Var = (bx0) episodesBySeason;
            String strL2 = bx0Var.a0("h1[itemprop='name']").l();
            xv1.e(strL2, "text(...)");
            String string2 = c24.p0(strL2).toString();
            numSeasonOf = mEGAKinoProvider2.seasonOf(string2);
            if (numSeasonOf != null) {
                iIntValue = numSeasonOf.intValue();
            } else {
                iIntValue = 1;
            }
            String strBaseTitle2 = mEGAKinoProvider2.baseTitle(string2);
            TmdbUtils tmdbUtils4 = TmdbUtils.INSTANCE;
            String language5 = mEGAKinoProvider2.getLanguage();
            c03032.L$0 = str3;
            c03032.L$1 = bx0Var;
            c03032.I$0 = iIntValue;
            c03032.label = 3;
            tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils4, strBaseTitle2, null, language5, c03032, 2, null);
            if (tvShow$default != tk0Var) {
                bx0Var2 = bx0Var;
                episodesBySeason = tvShow$default;
                str4 = str3;
                i = iIntValue;
                tvShow = (TvShow) episodesBySeason;
                if (tvShow != null) {
                    TmdbUtils tmdbUtils5 = TmdbUtils.INSTANCE;
                    String id3 = tvShow.getId();
                    String language6 = INSTANCE.getLanguage();
                    c03032.L$0 = str4;
                    c03032.L$1 = bx0Var2;
                    c03032.label = 4;
                    episodesBySeason = tmdbUtils5.getEpisodesBySeason(id3, i, language6, c03032);
                    if (episodesBySeason != tk0Var) {
                        bx0Var3 = bx0Var2;
                        str5 = str4;
                        iterable = (List) episodesBySeason;
                        if (iterable == null) {
                            bx0Var2 = bx0Var3;
                            str4 = str5;
                            iterable = j21.R;
                            bx0Var3 = bx0Var2;
                            str5 = str4;
                        }
                    }
                } else {
                    iterable = j21.R;
                    bx0Var3 = bx0Var2;
                    str5 = str4;
                }
                arrayList = new ArrayList();
                f11VarA0 = bx0Var3.a0("select.se-select option");
                xv1.c(f11VarA0);
                size = f11VarA0.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj4 = f11VarA0.get(i2);
                    i2++;
                    c11 c11Var4 = (c11) obj4;
                    String strH4 = c11Var4.h("value");
                    strD0 = c11Var4.d0();
                    String strF4 = sc0.f(str5, "|", strH4);
                    Pattern patternCompile4 = Pattern.compile("Episode\\s+(\\d+)");
                    xv1.e(patternCompile4, "compile(...)");
                    xv1.c(strD0);
                    Matcher matcher4 = patternCompile4.matcher(strD0);
                    xv1.e(matcher4, "matcher(...)");
                    b92VarA = b56.a(matcher4, 0, strD0);
                    if (b92VarA != null) {
                        size2 = arrayList.size() + 1;
                    } else {
                        size2 = arrayList.size() + 1;
                    }
                    i3 = size2;
                    it = iterable.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Episode) next).getNumber() != i3);
                    episode = (Episode) next;
                    if (episode != null) {
                        title = strD0;
                    } else {
                        title = strD0;
                    }
                    if (episode != null) {
                        poster = episode.getPoster();
                    } else {
                        poster = null;
                    }
                    if (episode != null) {
                        overview = episode.getOverview();
                    } else {
                        overview = null;
                    }
                    arrayList.add(new Episode(strF4, i3, title, null, poster, overview, null, null, 200, null));
                }
                return arrayList;
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03041 c03041;
        MEGAKinoProvider mEGAKinoProvider;
        String str2;
        int i2;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        String string;
        List<AppAdapter.Item> contentItems;
        ArrayList arrayList;
        if (qj0Var instanceof C03041) {
            c03041 = (C03041) qj0Var;
            int i3 = c03041.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03041.label = i3 - Integer.MIN_VALUE;
            } else {
                c03041 = new C03041(qj0Var);
            }
        } else {
            c03041 = new C03041(qj0Var);
        }
        Object document = c03041.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03041.label;
        if (i4 == 0) {
            o56.d(document);
            c03041.L$0 = this;
            c03041.L$1 = str;
            c03041.I$0 = i;
            c03041.label = 1;
            if (ensureToken(c03041) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                i2 = c03041.I$0;
                str2 = (String) c03041.L$1;
                mEGAKinoProvider2 = (MEGAKinoProvider) c03041.L$0;
                o56.d(document);
                bx0Var = (bx0) document;
                String strL = bx0Var.a0("h2.sect__title").l();
                xv1.e(strL, "text(...)");
                string = c24.p0(strL).toString();
                if (string.length() == 0) {
                    string = str2;
                }
                contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
                if (!contentItems.isEmpty()) {
                }
                arrayList = new ArrayList();
                for (Object obj : contentItems) {
                    if (obj instanceof Show) {
                        arrayList.add(obj);
                    }
                }
                return new Genre(str2, string, arrayList);
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c03041.I$0;
            str2 = (String) c03041.L$1;
            mEGAKinoProvider2 = (MEGAKinoProvider) c03041.L$0;
            o56.d(document);
            bx0Var = (bx0) document;
            String strL2 = bx0Var.a0("h2.sect__title").l();
            xv1.e(strL2, "text(...)");
            string = c24.p0(strL2).toString();
            if (string.length() == 0) {
                string = str2;
            }
            contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
            if (!contentItems.isEmpty() && i2 > 1) {
                return new Genre(str2, string, j21.R);
            }
            arrayList = new ArrayList();
            while (r9.hasNext()) {
                if (obj instanceof Show) {
                    arrayList.add(obj);
                }
            }
            return new Genre(str2, string, arrayList);
        }
        i = c03041.I$0;
        str = (String) c03041.L$1;
        mEGAKinoProvider = (MEGAKinoProvider) c03041.L$0;
        o56.d(document);
        if (i > 1) {
            String strConcat = c24.T(c24.S(c24.S(str, mEGAKinoProvider.getBaseUrl()), "/"), "/").concat("/");
            MEGAKinoService mEGAKinoService = service;
            c03041.L$0 = mEGAKinoProvider;
            c03041.L$1 = str;
            c03041.I$0 = i;
            c03041.label = 2;
            document = mEGAKinoService.getPage(strConcat, i, c03041);
            if (document != tk0Var) {
                int i5 = i;
                str2 = str;
                i2 = i5;
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) document;
                String strL3 = bx0Var.a0("h2.sect__title").l();
                xv1.e(strL3, "text(...)");
                string = c24.p0(strL3).toString();
                if (string.length() == 0) {
                    string = str2;
                }
                contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
                if (!contentItems.isEmpty()) {
                }
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (obj instanceof Show) {
                        arrayList.add(obj);
                    }
                }
                return new Genre(str2, string, arrayList);
            }
        } else {
            MEGAKinoService mEGAKinoService2 = service;
            String strP = t00.p(mEGAKinoProvider.getBaseUrl(), str);
            c03041.L$0 = mEGAKinoProvider;
            c03041.L$1 = str;
            c03041.I$0 = i;
            c03041.label = 3;
            document = mEGAKinoService2.getDocument(strP, c03041);
            if (document != tk0Var) {
                int i6 = i;
                str2 = str;
                i2 = i6;
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) document;
                String strL4 = bx0Var.a0("h2.sect__title").l();
                xv1.e(strL4, "text(...)");
                string = c24.p0(strL4).toString();
                if (string.length() == 0) {
                    string = str2;
                }
                contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
                if (!contentItems.isEmpty()) {
                }
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (obj instanceof Show) {
                        arrayList.add(obj);
                    }
                }
                return new Genre(str2, string, arrayList);
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03051 c03051;
        MEGAKinoProvider mEGAKinoProvider;
        MEGAKinoProvider mEGAKinoProvider2;
        ArrayList arrayList;
        f11 f11VarA0;
        int size;
        int i;
        Object obj;
        c11 c11Var;
        List<AppAdapter.Item> contentItems;
        String strL;
        if (qj0Var instanceof C03051) {
            c03051 = (C03051) qj0Var;
            int i2 = c03051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03051.label = i2 - Integer.MIN_VALUE;
            } else {
                c03051 = new C03051(qj0Var);
            }
        } else {
            c03051 = new C03051(qj0Var);
        }
        Object home = c03051.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03051.label;
        if (i3 == 0) {
            o56.d(home);
            c03051.L$0 = this;
            c03051.label = 1;
            if (ensureToken(c03051) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i3 == 1) {
            mEGAKinoProvider = (MEGAKinoProvider) c03051.L$0;
            o56.d(home);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mEGAKinoProvider2 = (MEGAKinoProvider) c03051.L$0;
            o56.d(home);
        }
        arrayList = new ArrayList();
        f11VarA0 = ((bx0) home).a0("section.sect");
        xv1.e(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i = 0;
        do {
            if (i < size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i);
            i++;
            strL = ((c11) obj).a0("h2.sect__title").l();
            xv1.e(strL, "text(...)");
        } while (!c24.w(strL, "Topaktuelle Neuheiten", true));
        c11Var = (c11) obj;
        if (c11Var != null) {
            contentItems = mEGAKinoProvider2.parseContentItems(c11Var);
            if (!contentItems.isEmpty()) {
                arrayList.add(new Category("Topaktuelle Neuheiten", contentItems));
            }
        }
        return arrayList;
        MEGAKinoService mEGAKinoService = service;
        c03051.L$0 = mEGAKinoProvider;
        c03051.label = 2;
        home = mEGAKinoService.getHome(c03051);
        if (home != tk0Var) {
            mEGAKinoProvider2 = mEGAKinoProvider;
            arrayList = new ArrayList();
            f11VarA0 = ((bx0) home).a0("section.sect");
            xv1.e(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            do {
                if (i < size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i);
                i++;
                strL = ((c11) obj).a0("h2.sect__title").l();
                xv1.e(strL, "text(...)");
            } while (!c24.w(strL, "Topaktuelle Neuheiten", true));
            c11Var = (c11) obj;
            if (c11Var != null) {
                contentItems = mEGAKinoProvider2.parseContentItems(c11Var);
                if (!contentItems.isEmpty()) {
                    arrayList.add(new Category("Topaktuelle Neuheiten", contentItems));
                }
            }
            return arrayList;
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

    /* JADX WARN: Code duplicated, block: B:105:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02de  */
    /* JADX WARN: Code duplicated, block: B:114:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x016d A[LOOP:0: B:32:0x0167->B:34:0x016d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x018b  */
    /* JADX WARN: Code duplicated, block: B:39:0x019b  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b3 A[LOOP:2: B:42:0x01b1->B:43:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x022e  */
    /* JADX WARN: Code duplicated, block: B:62:0x023d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0244  */
    /* JADX WARN: Code duplicated, block: B:71:0x0275  */
    /* JADX WARN: Code duplicated, block: B:73:0x0279  */
    /* JADX WARN: Code duplicated, block: B:74:0x0280  */
    /* JADX WARN: Code duplicated, block: B:80:0x028d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x02af  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x02be  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c5  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C03061 c03061;
        String str2;
        MEGAKinoProvider mEGAKinoProvider;
        String str3;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        String string;
        Object movie$default;
        bx0 bx0Var2;
        String str4;
        MEGAKinoProvider mEGAKinoProvider3;
        String str5;
        Movie movie;
        String strP;
        String string2;
        String string3;
        String strQ;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        f11 f11VarA0;
        ArrayList arrayList4;
        int size3;
        int i3;
        ArrayList arrayList5;
        Movie movie2;
        String str6;
        String banner;
        String str7;
        String str8;
        Double rating;
        Integer runtime;
        List list;
        String imdbId;
        List<Genre> genres;
        String trailer;
        Calendar released;
        String strValueOf;
        String overview;
        String poster;
        Movie movie3;
        People people;
        String image;
        List<People> cast;
        Object next;
        Object obj;
        if (qj0Var instanceof C03061) {
            c03061 = (C03061) qj0Var;
            int i4 = c03061.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03061.label = i4 - Integer.MIN_VALUE;
            } else {
                c03061 = new C03061(qj0Var);
            }
        } else {
            c03061 = new C03061(qj0Var);
        }
        C03061 c03062 = c03061;
        Object obj2 = c03062.result;
        tk0 tk0Var = tk0.R;
        int i5 = c03062.label;
        if (i5 == 0) {
            o56.d(obj2);
            c03062.L$0 = this;
            str2 = str;
            c03062.L$1 = str2;
            c03062.label = 1;
            if (ensureToken(c03062) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i5 == 1) {
            String str9 = (String) c03062.L$1;
            mEGAKinoProvider = (MEGAKinoProvider) c03062.L$0;
            o56.d(obj2);
            str2 = str9;
        } else {
            if (i5 == 2) {
                String str10 = (String) c03062.L$1;
                MEGAKinoProvider mEGAKinoProvider4 = (MEGAKinoProvider) c03062.L$0;
                o56.d(obj2);
                str3 = str10;
                mEGAKinoProvider2 = mEGAKinoProvider4;
                bx0Var = (bx0) obj2;
                String strL = bx0Var.a0("h1[itemprop='name']").l();
                xv1.e(strL, "text(...)");
                string = c24.p0(strL).toString();
                TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                String language2 = mEGAKinoProvider2.getLanguage();
                c03062.L$0 = mEGAKinoProvider2;
                c03062.L$1 = str3;
                c03062.L$2 = bx0Var;
                c03062.L$3 = string;
                c03062.label = 3;
                movie$default = TmdbUtils.getMovie$default(tmdbUtils, string, null, language2, c03062, 2, null);
                if (movie$default != tk0Var) {
                    bx0Var2 = bx0Var;
                    obj2 = movie$default;
                    str4 = string;
                    mEGAKinoProvider3 = mEGAKinoProvider2;
                    str5 = str3;
                }
                return tk0Var;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str11 = (String) c03062.L$3;
            bx0Var2 = (bx0) c03062.L$2;
            String str12 = (String) c03062.L$1;
            mEGAKinoProvider3 = (MEGAKinoProvider) c03062.L$0;
            o56.d(obj2);
            str4 = str11;
            str5 = str12;
        }
        movie = (Movie) obj2;
        strP = t00.p(mEGAKinoProvider3.getBaseUrl(), bx0Var2.a0("div.pmovie__poster img[itemprop='image']").e("data-src"));
        String strL2 = bx0Var2.a0("div.pmovie__poster div.poster__label").l();
        xv1.e(strL2, "text(...)");
        String string4 = c24.p0(strL2).toString();
        String strL3 = bx0Var2.a0("div.page__text[itemprop='description']").l();
        xv1.e(strL3, "text(...)");
        string2 = c24.p0(strL3).toString();
        String strL4 = bx0Var2.a0("div.pmovie__year span[itemprop='dateCreated']").l();
        xv1.c(strL4);
        string3 = c24.p0(strL4).toString();
        String strE = bx0Var2.a0("link[itemprop='embedUrl']").e("href");
        xv1.e(strE, "attr(...)");
        strQ = k24.q(strE, "/embed/", "/watch?v=", false);
        String strL5 = bx0Var2.a0("div.pmovie__genres[itemprop='genre']").l();
        xv1.e(strL5, "text(...)");
        List listA0 = c24.a0(strL5, new String[]{"/"}, 0, 6);
        arrayList = new ArrayList(kc0.B(listA0, 10));
        it = listA0.iterator();
        while (it.hasNext()) {
            arrayList.add(c24.p0((String) it.next()).toString());
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        size2 = arrayList2.size();
        i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str13 = (String) obj3;
            arrayList3.add(new Genre(str13, str13, null, 4, null));
        }
        f11VarA0 = bx0Var2.a0("span[itemprop='actors'] a");
        xv1.e(f11VarA0, "select(...)");
        arrayList4 = new ArrayList(kc0.B(f11VarA0, 10));
        size3 = f11VarA0.size();
        i3 = 0;
        while (i3 < size3) {
            Object obj4 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj4;
            ArrayList arrayList6 = arrayList3;
            String strM = t00.m(c11Var, "text(...)");
            if (movie != null || (cast = movie.getCast()) == null) {
                movie3 = movie;
                people = null;
            } else {
                Iterator<T> it2 = cast.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        movie3 = movie;
                        next = null;
                        break;
                    }
                    next = it2.next();
                    movie3 = movie;
                    if (k24.n(((People) next).getName(), strM)) {
                        break;
                    }
                    movie = movie3;
                }
                people = (People) next;
            }
            String strH = c11Var.h("href");
            xv1.e(strH, "attr(...)");
            if (people != null) {
                image = people.getImage();
            } else {
                image = null;
            }
            arrayList4.add(new People(strH, strM, image, null, null, null, null, null, 248, null));
            arrayList3 = arrayList6;
            movie = movie3;
        }
        arrayList5 = arrayList3;
        movie2 = movie;
        if (movie2 != null || (poster = movie2.getPoster()) == null) {
            str6 = strP;
        } else {
            str6 = poster;
        }
        if (movie2 != null) {
            banner = movie2.getBanner();
        } else {
            banner = null;
        }
        if (movie2 != null || (overview = movie2.getOverview()) == null) {
            str7 = string2;
        } else {
            str7 = overview;
        }
        if (movie2 != null && (released = movie2.getReleased()) != null && (strValueOf = String.valueOf(released.get(1))) != null) {
            string3 = strValueOf;
        }
        if (movie2 != null || (trailer = movie2.getTrailer()) == null) {
            str8 = strQ;
        } else {
            str8 = trailer;
        }
        if (movie2 != null) {
            rating = movie2.getRating();
        } else {
            rating = null;
        }
        if (movie2 != null) {
            runtime = movie2.getRuntime();
        } else {
            runtime = null;
        }
        if (movie2 != null || (genres = movie2.getGenres()) == null) {
            list = arrayList5;
        } else {
            list = genres;
        }
        if (movie2 != null) {
            imdbId = movie2.getImdbId();
        } else {
            imdbId = null;
        }
        return new Movie(str5, str4, str7, string3, runtime, str8, string4, rating, str6, banner, imdbId, null, list, null, arrayList4, null, false, 108544, null);
        String strP2 = t00.p(mEGAKinoProvider.getBaseUrl(), str2);
        MEGAKinoService mEGAKinoService = service;
        c03062.L$0 = mEGAKinoProvider;
        c03062.L$1 = str2;
        c03062.label = 2;
        Object document = mEGAKinoService.getDocument(strP2, c03062);
        if (document != tk0Var) {
            str3 = str2;
            obj2 = document;
            mEGAKinoProvider2 = mEGAKinoProvider;
            bx0Var = (bx0) obj2;
            String strL6 = bx0Var.a0("h1[itemprop='name']").l();
            xv1.e(strL6, "text(...)");
            string = c24.p0(strL6).toString();
            TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
            String language3 = mEGAKinoProvider2.getLanguage();
            c03062.L$0 = mEGAKinoProvider2;
            c03062.L$1 = str3;
            c03062.L$2 = bx0Var;
            c03062.L$3 = string;
            c03062.label = 3;
            movie$default = TmdbUtils.getMovie$default(tmdbUtils2, string, null, language3, c03062, 2, null);
            if (movie$default != tk0Var) {
                bx0Var2 = bx0Var;
                obj2 = movie$default;
                str4 = string;
                mEGAKinoProvider3 = mEGAKinoProvider2;
                str5 = str3;
                movie = (Movie) obj2;
                strP = t00.p(mEGAKinoProvider3.getBaseUrl(), bx0Var2.a0("div.pmovie__poster img[itemprop='image']").e("data-src"));
                String strL7 = bx0Var2.a0("div.pmovie__poster div.poster__label").l();
                xv1.e(strL7, "text(...)");
                String string5 = c24.p0(strL7).toString();
                String strL8 = bx0Var2.a0("div.page__text[itemprop='description']").l();
                xv1.e(strL8, "text(...)");
                string2 = c24.p0(strL8).toString();
                String strL9 = bx0Var2.a0("div.pmovie__year span[itemprop='dateCreated']").l();
                xv1.c(strL9);
                string3 = c24.p0(strL9).toString();
                String strE2 = bx0Var2.a0("link[itemprop='embedUrl']").e("href");
                xv1.e(strE2, "attr(...)");
                strQ = k24.q(strE2, "/embed/", "/watch?v=", false);
                String strL10 = bx0Var2.a0("div.pmovie__genres[itemprop='genre']").l();
                xv1.e(strL10, "text(...)");
                List listA1 = c24.a0(strL10, new String[]{"/"}, 0, 6);
                arrayList = new ArrayList(kc0.B(listA1, 10));
                it = listA1.iterator();
                while (it.hasNext()) {
                    arrayList.add(c24.p0((String) it.next()).toString());
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj = arrayList.get(i);
                    i++;
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                size2 = arrayList2.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj5 = arrayList2.get(i2);
                    i2++;
                    String str14 = (String) obj5;
                    arrayList3.add(new Genre(str14, str14, null, 4, null));
                }
                f11VarA0 = bx0Var2.a0("span[itemprop='actors'] a");
                xv1.e(f11VarA0, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA0, 10));
                size3 = f11VarA0.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj6 = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var2 = (c11) obj6;
                    ArrayList arrayList7 = arrayList3;
                    String strM2 = t00.m(c11Var2, "text(...)");
                    if (movie != null) {
                        movie3 = movie;
                        people = null;
                    } else {
                        movie3 = movie;
                        people = null;
                    }
                    String strH2 = c11Var2.h("href");
                    xv1.e(strH2, "attr(...)");
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList4.add(new People(strH2, strM2, image, null, null, null, null, null, 248, null));
                    arrayList3 = arrayList7;
                    movie = movie3;
                }
                arrayList5 = arrayList3;
                movie2 = movie;
                if (movie2 != null) {
                    str6 = strP;
                } else {
                    str6 = strP;
                }
                if (movie2 != null) {
                    banner = movie2.getBanner();
                } else {
                    banner = null;
                }
                if (movie2 != null) {
                    str7 = string2;
                } else {
                    str7 = string2;
                }
                if (movie2 != null) {
                    string3 = strValueOf;
                }
                if (movie2 != null) {
                    str8 = strQ;
                } else {
                    str8 = strQ;
                }
                if (movie2 != null) {
                    rating = movie2.getRating();
                } else {
                    rating = null;
                }
                if (movie2 != null) {
                    runtime = movie2.getRuntime();
                } else {
                    runtime = null;
                }
                if (movie2 != null) {
                    list = arrayList5;
                } else {
                    list = arrayList5;
                }
                if (movie2 != null) {
                    imdbId = movie2.getImdbId();
                } else {
                    imdbId = null;
                }
                return new Movie(str5, str4, str7, string3, runtime, str8, string5, rating, str6, banner, imdbId, null, list, null, arrayList4, null, false, 108544, null);
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C03071 c03071;
        MEGAKinoProvider mEGAKinoProvider;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        ArrayList arrayList;
        if (qj0Var instanceof C03071) {
            c03071 = (C03071) qj0Var;
            int i2 = c03071.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03071.label = i2 - Integer.MIN_VALUE;
            } else {
                c03071 = new C03071(qj0Var);
            }
        } else {
            c03071 = new C03071(qj0Var);
        }
        Object films = c03071.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03071.label;
        if (i3 == 0) {
            o56.d(films);
            c03071.L$0 = this;
            c03071.I$0 = i;
            c03071.label = 1;
            if (ensureToken(c03071) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                mEGAKinoProvider2 = (MEGAKinoProvider) c03071.L$0;
                o56.d(films);
                bx0Var = (bx0) films;
                List<AppAdapter.Item> contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                for (Object obj : contentItems) {
                    if (obj instanceof Movie) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mEGAKinoProvider2 = (MEGAKinoProvider) c03071.L$0;
            o56.d(films);
            bx0Var = (bx0) films;
            List<AppAdapter.Item> contentItems2 = mEGAKinoProvider2.parseContentItems(bx0Var);
            arrayList = new ArrayList();
            while (r7.hasNext()) {
                if (obj instanceof Movie) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        i = c03071.I$0;
        mEGAKinoProvider = (MEGAKinoProvider) c03071.L$0;
        o56.d(films);
        if (i > 1) {
            MEGAKinoService mEGAKinoService = service;
            c03071.L$0 = mEGAKinoProvider;
            c03071.label = 2;
            films = mEGAKinoService.getPage("films/", i, c03071);
            if (films != tk0Var) {
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) films;
                List<AppAdapter.Item> contentItems3 = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    if (obj instanceof Movie) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        } else {
            MEGAKinoService mEGAKinoService2 = service;
            c03071.L$0 = mEGAKinoProvider;
            c03071.label = 3;
            films = mEGAKinoService2.getFilms(c03071);
            if (films != tk0Var) {
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) films;
                List<AppAdapter.Item> contentItems4 = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    if (obj instanceof Movie) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C03081 c03081;
        String str2;
        int i2;
        MEGAKinoProvider mEGAKinoProvider;
        String str3;
        MEGAKinoProvider mEGAKinoProvider2;
        int i3;
        bx0 bx0Var;
        String string;
        ArrayList arrayList;
        if (qj0Var instanceof C03081) {
            c03081 = (C03081) qj0Var;
            int i4 = c03081.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03081.label = i4 - Integer.MIN_VALUE;
            } else {
                c03081 = new C03081(qj0Var);
            }
        } else {
            c03081 = new C03081(qj0Var);
        }
        Object obj = c03081.result;
        tk0 tk0Var = tk0.R;
        int i5 = c03081.label;
        if (i5 == 0) {
            o56.d(obj);
            c03081.L$0 = this;
            str2 = str;
            c03081.L$1 = str2;
            i2 = i;
            c03081.I$0 = i2;
            c03081.label = 1;
            if (ensureToken(c03081) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i5 == 1) {
            i2 = c03081.I$0;
            String str4 = (String) c03081.L$1;
            mEGAKinoProvider = (MEGAKinoProvider) c03081.L$0;
            o56.d(obj);
            str2 = str4;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = c03081.I$0;
            String str5 = (String) c03081.L$1;
            mEGAKinoProvider2 = (MEGAKinoProvider) c03081.L$0;
            o56.d(obj);
            str3 = str5;
        }
        bx0Var = (bx0) obj;
        String strL = bx0Var.a0("h1").l();
        xv1.e(strL, "text(...)");
        string = c24.p0(strL).toString();
        if (i3 > 1) {
            return new People(str3, string, null, null, null, null, null, j21.R, 124, null);
        }
        List<AppAdapter.Item> contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
        arrayList = new ArrayList();
        for (Object obj2 : contentItems) {
            if (obj2 instanceof Show) {
                arrayList.add(obj2);
            }
        }
        return new People(str3, string, null, null, null, null, null, arrayList, 124, null);
        String strP = t00.p(mEGAKinoProvider.getBaseUrl(), str2);
        MEGAKinoService mEGAKinoService = service;
        c03081.L$0 = mEGAKinoProvider;
        c03081.L$1 = str2;
        c03081.I$0 = i2;
        c03081.label = 2;
        Object document = mEGAKinoService.getDocument(strP, c03081);
        if (document != tk0Var) {
            MEGAKinoProvider mEGAKinoProvider3 = mEGAKinoProvider;
            str3 = str2;
            obj = document;
            mEGAKinoProvider2 = mEGAKinoProvider3;
            i3 = i2;
            bx0Var = (bx0) obj;
            String strL2 = bx0Var.a0("h1").l();
            xv1.e(strL2, "text(...)");
            string = c24.p0(strL2).toString();
            if (i3 > 1) {
                return new People(str3, string, null, null, null, null, null, j21.R, 124, null);
            }
            List<AppAdapter.Item> contentItems2 = mEGAKinoProvider2.parseContentItems(bx0Var);
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                if (obj2 instanceof Show) {
                    arrayList.add(obj2);
                }
            }
            return new People(str3, string, null, null, null, null, null, arrayList, 124, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b8 A[LOOP:1: B:29:0x00b6->B:30:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x013e A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C03091 c03091;
        String str2;
        Video.Type type2;
        MEGAKinoProvider mEGAKinoProvider;
        String str3;
        List list;
        List list2;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        f11 f11VarA1;
        int size2;
        int i2;
        Object obj;
        int i3;
        c11 c11VarB0;
        String str4;
        String strH;
        f11 f11VarI;
        int size3;
        String strH2;
        String strD0;
        if (qj0Var instanceof C03091) {
            c03091 = (C03091) qj0Var;
            int i4 = c03091.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03091.label = i4 - Integer.MIN_VALUE;
            } else {
                c03091 = new C03091(qj0Var);
            }
        } else {
            c03091 = new C03091(qj0Var);
        }
        Object document = c03091.result;
        tk0 tk0Var = tk0.R;
        int i5 = c03091.label;
        int i6 = 0;
        if (i5 == 0) {
            o56.d(document);
            c03091.L$0 = this;
            str2 = str;
            c03091.L$1 = str2;
            type2 = type;
            c03091.L$2 = type2;
            c03091.label = 1;
            if (ensureToken(c03091) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c03091.L$1;
                list = (List) c03091.L$0;
                o56.d(document);
                f11VarI = ((bx0) document).a0("select#" + str3).i("option");
                size3 = f11VarI.size();
                while (i6 < size3) {
                    Object obj2 = f11VarI.get(i6);
                    i6++;
                    c11 c11Var = (c11) obj2;
                    strH2 = c11Var.h("value");
                    strD0 = c11Var.d0();
                    xv1.c(strH2);
                    if (strH2.length() > 0) {
                        xv1.c(strD0);
                        list.add(new Video.Server(strH2, strD0, null, 4, null));
                    }
                }
                return list;
            }
            list2 = (List) c03091.L$0;
            o56.d(document);
            bx0 bx0Var = (bx0) document;
            f11VarA0 = bx0Var.a0("div.tabs-block__select span");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj3 = f11VarA0.get(i);
                i++;
                arrayList.add(((c11) obj3).d0());
            }
            f11VarA1 = bx0Var.a0("div.tabs-block__content");
            xv1.c(f11VarA1);
            size2 = f11VarA1.size();
            i2 = 0;
            while (i2 < size2) {
                obj = f11VarA1.get(i2);
                i2++;
                i3 = i6 + 1;
                if (i6 >= 0) {
                    jc0.A();
                    throw null;
                }
                c11VarB0 = ((c11) obj).b0("iframe");
                if (c11VarB0 == null && (strH = c11VarB0.h("data-src")) != null) {
                    if (strH.length() <= 0) {
                        strH = null;
                    }
                    if (strH != null) {
                        str4 = strH;
                    } else if (c11VarB0 != null) {
                        strH = c11VarB0.h("src");
                        str4 = strH;
                    } else {
                        str4 = null;
                    }
                } else if (c11VarB0 != null) {
                    strH = c11VarB0.h("src");
                    str4 = strH;
                } else {
                    str4 = null;
                }
                if (str4 == null && str4.length() != 0) {
                    String strL = (String) ic0.W(i6, arrayList);
                    if (strL == null) {
                        strL = cd2.l(i3, "Server ");
                    } else {
                        if (c24.J(strL)) {
                            strL = null;
                        }
                        if (strL == null) {
                            strL = cd2.l(i3, "Server ");
                        }
                    }
                    list2.add(new Video.Server(str4, strL, null, 4, null));
                }
                i6 = i3;
            }
            return list2;
        }
        type2 = (Video.Type) c03091.L$2;
        String str5 = (String) c03091.L$1;
        mEGAKinoProvider = (MEGAKinoProvider) c03091.L$0;
        o56.d(document);
        str2 = str5;
        ArrayList arrayList2 = new ArrayList();
        if (!(type2 instanceof Video.Type.Movie)) {
            if (type2 instanceof Video.Type.Episode) {
                List listA0 = c24.a0(str2, new String[]{"|"}, 0, 6);
                if (listA0.size() >= 2) {
                    String str6 = (String) listA0.get(0);
                    String str7 = (String) listA0.get(1);
                    String strP = t00.p(mEGAKinoProvider.getBaseUrl(), str6);
                    MEGAKinoService mEGAKinoService = service;
                    c03091.L$0 = arrayList2;
                    c03091.L$1 = str7;
                    c03091.L$2 = null;
                    c03091.label = 3;
                    Object document2 = mEGAKinoService.getDocument(strP, c03091);
                    if (document2 != tk0Var) {
                        str3 = str7;
                        document = document2;
                        list = arrayList2;
                        f11VarI = ((bx0) document).a0("select#" + str3).i("option");
                        size3 = f11VarI.size();
                        while (i6 < size3) {
                            Object obj4 = f11VarI.get(i6);
                            i6++;
                            c11 c11Var2 = (c11) obj4;
                            strH2 = c11Var2.h("value");
                            strD0 = c11Var2.d0();
                            xv1.c(strH2);
                            if (strH2.length() > 0) {
                                xv1.c(strD0);
                                list.add(new Video.Server(strH2, strD0, null, 4, null));
                            }
                        }
                        return list;
                    }
                }
            }
            return arrayList2;
        }
        String strP2 = t00.p(mEGAKinoProvider.getBaseUrl(), str2);
        MEGAKinoService mEGAKinoService2 = service;
        c03091.L$0 = arrayList2;
        c03091.L$1 = null;
        c03091.L$2 = null;
        c03091.label = 2;
        document = mEGAKinoService2.getDocument(strP2, c03091);
        if (document != tk0Var) {
            list2 = arrayList2;
            bx0 bx0Var2 = (bx0) document;
            f11VarA0 = bx0Var2.a0("div.tabs-block__select span");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj5 = f11VarA0.get(i);
                i++;
                arrayList.add(((c11) obj5).d0());
            }
            f11VarA1 = bx0Var2.a0("div.tabs-block__content");
            xv1.c(f11VarA1);
            size2 = f11VarA1.size();
            i2 = 0;
            while (i2 < size2) {
                obj = f11VarA1.get(i2);
                i2++;
                i3 = i6 + 1;
                if (i6 >= 0) {
                    jc0.A();
                    throw null;
                }
                c11VarB0 = ((c11) obj).b0("iframe");
                if (c11VarB0 == null) {
                    if (c11VarB0 != null) {
                        strH = c11VarB0.h("src");
                        str4 = strH;
                    } else {
                        str4 = null;
                    }
                } else if (c11VarB0 != null) {
                    strH = c11VarB0.h("src");
                    str4 = strH;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                }
                i6 = i3;
            }
            return list2;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0386  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:125:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:130:0x0449 A[LOOP:9: B:128:0x0443->B:130:0x0449, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x0467  */
    /* JADX WARN: Code duplicated, block: B:135:0x0479  */
    /* JADX WARN: Code duplicated, block: B:139:0x0493 A[LOOP:11: B:138:0x0491->B:139:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:155:0x0508  */
    /* JADX WARN: Code duplicated, block: B:158:0x0517  */
    /* JADX WARN: Code duplicated, block: B:159:0x051e  */
    /* JADX WARN: Code duplicated, block: B:162:0x053f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0549  */
    /* JADX WARN: Code duplicated, block: B:168:0x054d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0554  */
    /* JADX WARN: Code duplicated, block: B:171:0x0558  */
    /* JADX WARN: Code duplicated, block: B:176:0x0562  */
    /* JADX WARN: Code duplicated, block: B:182:0x0577  */
    /* JADX WARN: Code duplicated, block: B:184:0x057b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0585  */
    /* JADX WARN: Code duplicated, block: B:190:0x0589  */
    /* JADX WARN: Code duplicated, block: B:191:0x0590  */
    /* JADX WARN: Code duplicated, block: B:193:0x0594  */
    /* JADX WARN: Code duplicated, block: B:194:0x059b  */
    /* JADX WARN: Code duplicated, block: B:196:0x059f  */
    /* JADX WARN: Code duplicated, block: B:200:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:203:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:214:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0254 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:40:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x020d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0219  */
    /* JADX WARN: Code duplicated, block: B:66:0x022b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0247  */
    /* JADX WARN: Code duplicated, block: B:74:0x026b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0281  */
    /* JADX WARN: Code duplicated, block: B:77:0x0286  */
    /* JADX WARN: Code duplicated, block: B:81:0x02b9 A[LOOP:3: B:80:0x02b7->B:81:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x030d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x032e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0344  */
    /* JADX WARN: Code duplicated, block: B:93:0x0353  */
    /* JADX WARN: Code duplicated, block: B:95:0x0356  */
    /* JADX WARN: Code duplicated, block: B:99:0x036c  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03101 c03101;
        String str2;
        MEGAKinoProvider mEGAKinoProvider;
        String str3;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        Integer numSeasonOf;
        int iIntValue;
        String strBaseTitle;
        int i;
        Object tvShow$default;
        bx0 bx0Var2;
        String str4;
        String str5;
        MEGAKinoProvider mEGAKinoProvider3;
        int i2;
        TvShow tvShow;
        String strP;
        String string;
        String string2;
        List<AppAdapter.Item> cards;
        int i3;
        String str6;
        bx0 bx0Var3;
        TvShow tvShow2;
        List<AppAdapter.Item> list;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        bx0 bx0Var4;
        int i4;
        TvShow tvShow3;
        String str12;
        String str13;
        List<AppAdapter.Item> list2;
        MEGAKinoProvider mEGAKinoProvider4;
        Object objSearch$default;
        MEGAKinoProvider mEGAKinoProvider5;
        Object objA;
        Object obj;
        ArrayList arrayListI0;
        ArrayList arrayList;
        int size;
        int i5;
        ArrayList arrayList2;
        int size2;
        int i6;
        ArrayList arrayList3;
        int size3;
        int i7;
        ArrayList arrayList4;
        int size4;
        int i8;
        ArrayList arrayListI1;
        HashSet hashSet;
        ArrayList arrayList5;
        int size5;
        int i9;
        ArrayList arrayList6;
        int size6;
        int i10;
        ArrayList arrayListI2;
        ArrayList arrayList7;
        int size7;
        int i11;
        Integer num;
        ArrayList arrayList8;
        String strQ;
        ArrayList arrayList9;
        Iterator it;
        ArrayList arrayList10;
        int size8;
        int i12;
        ArrayList arrayList11;
        int size9;
        int i13;
        f11 f11VarA0;
        ArrayList arrayList12;
        int size10;
        int i14;
        String str14;
        String banner;
        String str15;
        String str16;
        Double rating;
        Integer runtime;
        List list3;
        String imdbId;
        List<Genre> genres;
        String trailer;
        Calendar released;
        String strValueOf;
        String overview;
        String poster;
        f11 f11Var;
        People people;
        String image;
        List<People> cast;
        Object next;
        Object obj2;
        String poster2;
        List<Season> seasons;
        Object next2;
        String string3;
        Integer numK;
        Calendar released2;
        String string4;
        Object obj3;
        Integer numSeasonOf2;
        int iIntValue2;
        TvShow tvShow4;
        MEGAKinoProvider mEGAKinoProvider6;
        Object obj4;
        if (qj0Var instanceof C03101) {
            c03101 = (C03101) qj0Var;
            int i15 = c03101.label;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c03101.label = i15 - Integer.MIN_VALUE;
            } else {
                c03101 = new C03101(qj0Var);
            }
        } else {
            c03101 = new C03101(qj0Var);
        }
        C03101 c03102 = c03101;
        Object obj5 = c03102.result;
        tk0 tk0Var = tk0.R;
        int i16 = c03102.label;
        if (i16 == 0) {
            o56.d(obj5);
            c03102.L$0 = this;
            str2 = str;
            c03102.L$1 = str2;
            c03102.label = 1;
            if (ensureToken(c03102) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i16 == 1) {
            String str17 = (String) c03102.L$1;
            mEGAKinoProvider = (MEGAKinoProvider) c03102.L$0;
            o56.d(obj5);
            str2 = str17;
        } else {
            if (i16 == 2) {
                String str18 = (String) c03102.L$1;
                MEGAKinoProvider mEGAKinoProvider7 = (MEGAKinoProvider) c03102.L$0;
                o56.d(obj5);
                str3 = str18;
                mEGAKinoProvider2 = mEGAKinoProvider7;
                bx0Var = (bx0) obj5;
                String strL = bx0Var.a0("h1[itemprop='name']").l();
                xv1.e(strL, "text(...)");
                String string5 = c24.p0(strL).toString();
                numSeasonOf = mEGAKinoProvider2.seasonOf(string5);
                if (numSeasonOf != null) {
                    iIntValue = numSeasonOf.intValue();
                } else {
                    iIntValue = 1;
                }
                strBaseTitle = mEGAKinoProvider2.baseTitle(string5);
                TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                String language2 = mEGAKinoProvider2.getLanguage();
                c03102.L$0 = mEGAKinoProvider2;
                c03102.L$1 = str3;
                c03102.L$2 = bx0Var;
                c03102.L$3 = strBaseTitle;
                c03102.I$0 = iIntValue;
                c03102.label = 3;
                i = iIntValue;
                tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils, strBaseTitle, null, language2, c03102, 2, null);
                if (tvShow$default != tk0Var) {
                    bx0Var2 = bx0Var;
                    obj5 = tvShow$default;
                    str4 = strBaseTitle;
                    str5 = str3;
                    mEGAKinoProvider3 = mEGAKinoProvider2;
                    i2 = i;
                    tvShow = (TvShow) obj5;
                    strP = t00.p(mEGAKinoProvider3.getBaseUrl(), bx0Var2.a0("div.pmovie__poster img[itemprop='image']").e("data-src"));
                    String strL2 = bx0Var2.a0("div.page__text[itemprop='description']").l();
                    xv1.e(strL2, "text(...)");
                    string = c24.p0(strL2).toString();
                    String strL3 = bx0Var2.a0("div.pmovie__year span[itemprop='dateCreated']").l();
                    xv1.e(strL3, "text(...)");
                    string2 = c24.p0(strL3).toString();
                    f11 f11VarA1 = bx0Var2.a0("section.pmovie__related a.poster.grid-item");
                    xv1.e(f11VarA1, "select(...)");
                    cards = mEGAKinoProvider3.parseCards(ic0.w0(f11VarA1));
                    MEGAKinoService mEGAKinoService = service;
                    c03102.L$0 = str5;
                    c03102.L$1 = bx0Var2;
                    c03102.L$2 = str4;
                    c03102.L$3 = tvShow;
                    c03102.L$4 = strP;
                    c03102.L$5 = string;
                    c03102.L$6 = string2;
                    c03102.L$7 = cards;
                    c03102.L$8 = mEGAKinoProvider3;
                    c03102.I$0 = i2;
                    c03102.label = 4;
                    mEGAKinoProvider4 = mEGAKinoProvider3;
                    str6 = str5;
                    bx0Var3 = bx0Var2;
                    tvShow2 = tvShow;
                    str7 = strP;
                    str8 = string;
                    list = cards;
                    i3 = i2;
                    objSearch$default = MEGAKinoService.DefaultImpls.search$default(mEGAKinoService, null, null, 1, 0, 1, str4, c03102, 11, null);
                    if (objSearch$default != tk0Var) {
                        mEGAKinoProvider5 = mEGAKinoProvider4;
                        obj5 = objSearch$default;
                        str9 = str4;
                        str10 = string2;
                        str11 = str6;
                        bx0Var4 = bx0Var3;
                        i4 = i3;
                        tvShow3 = tvShow2;
                        str12 = str7;
                        str13 = str8;
                        list2 = list;
                        objA = mEGAKinoProvider5.parseContentItems((c11) obj5);
                        obj = j21.R;
                        if (objA instanceof dm3) {
                            objA = obj;
                        }
                        arrayListI0 = ic0.i0((List) objA, list2);
                        arrayList = new ArrayList();
                        size = arrayListI0.size();
                        i5 = 0;
                        while (i5 < size) {
                            obj4 = arrayListI0.get(i5);
                            i5++;
                            ArrayList arrayList13 = arrayListI0;
                            if (obj4 instanceof TvShow) {
                                arrayList.add(obj4);
                            }
                            arrayListI0 = arrayList13;
                        }
                        arrayList2 = new ArrayList();
                        size2 = arrayList.size();
                        i6 = 0;
                        while (i6 < size2) {
                            Object obj6 = arrayList.get(i6);
                            i6++;
                            tvShow4 = (TvShow) obj6;
                            mEGAKinoProvider6 = INSTANCE;
                            ArrayList arrayList14 = arrayList;
                            if (!k24.n(mEGAKinoProvider6.baseTitle(tvShow4.getTitle()), str9)) {
                            }
                            arrayList = arrayList14;
                        }
                        arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                        size3 = arrayList2.size();
                        i7 = 0;
                        while (i7 < size3) {
                            Object obj7 = arrayList2.get(i7);
                            i7++;
                            TvShow tvShow5 = (TvShow) obj7;
                            ArrayList arrayList15 = arrayList2;
                            numSeasonOf2 = INSTANCE.seasonOf(tvShow5.getTitle());
                            if (numSeasonOf2 != null) {
                                iIntValue2 = numSeasonOf2.intValue();
                            } else {
                                iIntValue2 = 1;
                            }
                            arrayList3.add(new qw2(new Integer(iIntValue2), tvShow5));
                            arrayList2 = arrayList15;
                        }
                        List listP = v66.p(new qw2(new Integer(i4), str11));
                        arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        i8 = 0;
                        for (size4 = arrayList3.size(); i8 < size4; size4 = size4) {
                            Object obj8 = arrayList3.get(i8);
                            i8++;
                            qw2 qw2Var = (qw2) obj8;
                            arrayList4.add(new qw2(qw2Var.R, ((TvShow) qw2Var.S).getId()));
                        }
                        arrayListI1 = ic0.i0(arrayList4, listP);
                        hashSet = new HashSet();
                        arrayList5 = new ArrayList();
                        size5 = arrayListI1.size();
                        i9 = 0;
                        while (i9 < size5) {
                            obj3 = arrayListI1.get(i9);
                            i9++;
                            ArrayList arrayList16 = arrayListI1;
                            int i17 = size5;
                            if (hashSet.add(new Integer(((Number) ((qw2) obj3).R).intValue()))) {
                                arrayList5.add(obj3);
                            }
                            arrayListI1 = arrayList16;
                            size5 = i17;
                        }
                        List<qw2> listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShow$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b((Integer) ((qw2) t).R, (Integer) ((qw2) t2).R);
                            }
                        }, arrayList5);
                        List listP2 = v66.p(str10);
                        arrayList6 = new ArrayList();
                        size6 = arrayList3.size();
                        i10 = 0;
                        while (i10 < size6) {
                            Object obj9 = arrayList3.get(i10);
                            i10++;
                            released2 = ((TvShow) ((qw2) obj9).S).getReleased();
                            ArrayList arrayList17 = arrayList3;
                            if (released2 != null) {
                                string4 = new Integer(released2.get(1)).toString();
                            } else {
                                string4 = null;
                            }
                            if (string4 != null) {
                                arrayList6.add(string4);
                            }
                            arrayList3 = arrayList17;
                        }
                        arrayListI2 = ic0.i0(arrayList6, listP2);
                        arrayList7 = new ArrayList();
                        size7 = arrayListI2.size();
                        i11 = 0;
                        while (i11 < size7) {
                            Object obj10 = arrayListI2.get(i11);
                            i11++;
                            numK = j24.k((String) obj10);
                            if (numK != null) {
                                arrayList7.add(numK);
                            }
                        }
                        num = (Integer) ic0.f0(arrayList7);
                        if (num != null) {
                            str10 = string3;
                        }
                        arrayList8 = new ArrayList(kc0.B(listO0, 10));
                        for (qw2 qw2Var2 : listO0) {
                            int iIntValue3 = ((Number) qw2Var2.R).intValue();
                            String str19 = (String) qw2Var2.S;
                            String strL4 = cd2.l(iIntValue3, "Staffel ");
                            if (tvShow3 != null) {
                                poster2 = null;
                            } else {
                                poster2 = null;
                            }
                            arrayList8.add(new Season(str19, iIntValue3, strL4, poster2, null, null, 48, null));
                        }
                        String strE = bx0Var4.a0("link[itemprop='embedUrl']").e("href");
                        xv1.e(strE, "attr(...)");
                        strQ = k24.q(strE, "/embed/", "/watch?v=", false);
                        String strL5 = bx0Var4.a0("div.pmovie__genres[itemprop='genre']").l();
                        xv1.e(strL5, "text(...)");
                        List listA0 = c24.a0(strL5, new String[]{"/"}, 0, 6);
                        arrayList9 = new ArrayList(kc0.B(listA0, 10));
                        it = listA0.iterator();
                        while (it.hasNext()) {
                            arrayList9.add(c24.p0((String) it.next()).toString());
                        }
                        arrayList10 = new ArrayList();
                        size8 = arrayList9.size();
                        i12 = 0;
                        while (i12 < size8) {
                            ArrayList arrayList18 = arrayList8;
                            obj2 = arrayList9.get(i12);
                            i12++;
                            if (((String) obj2).length() > 0) {
                                arrayList10.add(obj2);
                            }
                            arrayList8 = arrayList18;
                        }
                        ArrayList arrayList19 = arrayList8;
                        arrayList11 = new ArrayList(kc0.B(arrayList10, 10));
                        size9 = arrayList10.size();
                        i13 = 0;
                        while (i13 < size9) {
                            Object obj11 = arrayList10.get(i13);
                            i13++;
                            String str20 = (String) obj11;
                            arrayList11.add(new Genre(str20, str20, null, 4, null));
                        }
                        f11VarA0 = bx0Var4.a0("span[itemprop='actors'] a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList12 = new ArrayList(kc0.B(f11VarA0, 10));
                        size10 = f11VarA0.size();
                        i14 = 0;
                        while (i14 < size10) {
                            Object obj12 = f11VarA0.get(i14);
                            i14++;
                            c11 c11Var = (c11) obj12;
                            String strM = t00.m(c11Var, "text(...)");
                            if (tvShow3 != null) {
                                f11Var = f11VarA0;
                                people = null;
                            } else {
                                f11Var = f11VarA0;
                                people = null;
                            }
                            String strH = c11Var.h("href");
                            xv1.e(strH, "attr(...)");
                            if (people != null) {
                                image = people.getImage();
                            } else {
                                image = null;
                            }
                            arrayList12.add(new People(strH, strM, image, null, null, null, null, null, 248, null));
                            f11VarA0 = f11Var;
                        }
                        if (tvShow3 != null) {
                            str14 = str12;
                        } else {
                            str14 = str12;
                        }
                        if (tvShow3 != null) {
                            banner = tvShow3.getBanner();
                        } else {
                            banner = null;
                        }
                        if (tvShow3 != null) {
                            str13 = overview;
                        }
                        if (tvShow3 != null) {
                            str15 = str10;
                        } else {
                            str15 = str10;
                        }
                        if (tvShow3 != null) {
                            str16 = strQ;
                        } else {
                            str16 = strQ;
                        }
                        if (tvShow3 != null) {
                            rating = tvShow3.getRating();
                        } else {
                            rating = null;
                        }
                        if (tvShow3 != null) {
                            runtime = tvShow3.getRuntime();
                        } else {
                            runtime = null;
                        }
                        if (tvShow3 != null) {
                            list3 = arrayList11;
                        } else {
                            list3 = arrayList11;
                        }
                        if (tvShow3 != null) {
                            imdbId = tvShow3.getImdbId();
                        } else {
                            imdbId = null;
                        }
                        return new TvShow(str11, str9, str13, str15, runtime, str16, null, rating, str14, banner, imdbId, null, arrayList19, list3, null, arrayList12, null, false, 215104, null);
                    }
                }
                return tk0Var;
            }
            if (i16 != 3) {
                if (i16 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c03102.I$0;
                mEGAKinoProvider5 = (MEGAKinoProvider) c03102.L$8;
                list2 = (List) c03102.L$7;
                str10 = (String) c03102.L$6;
                str13 = (String) c03102.L$5;
                str12 = (String) c03102.L$4;
                tvShow3 = (TvShow) c03102.L$3;
                str9 = (String) c03102.L$2;
                bx0Var4 = (bx0) c03102.L$1;
                str11 = (String) c03102.L$0;
                try {
                    o56.d(obj5);
                    objA = mEGAKinoProvider5.parseContentItems((c11) obj5);
                } catch (Throwable th) {
                    th = th;
                    objA = o56.a(th);
                }
                obj = j21.R;
                if (objA instanceof dm3) {
                    objA = obj;
                }
                arrayListI0 = ic0.i0((List) objA, list2);
                arrayList = new ArrayList();
                size = arrayListI0.size();
                i5 = 0;
                while (i5 < size) {
                    obj4 = arrayListI0.get(i5);
                    i5++;
                    ArrayList arrayList110 = arrayListI0;
                    if (obj4 instanceof TvShow) {
                        arrayList.add(obj4);
                    }
                    arrayListI0 = arrayList110;
                }
                arrayList2 = new ArrayList();
                size2 = arrayList.size();
                i6 = 0;
                while (i6 < size2) {
                    Object obj13 = arrayList.get(i6);
                    i6++;
                    tvShow4 = (TvShow) obj13;
                    mEGAKinoProvider6 = INSTANCE;
                    ArrayList arrayList111 = arrayList;
                    if (!k24.n(mEGAKinoProvider6.baseTitle(tvShow4.getTitle()), str9) && mEGAKinoProvider6.seasonOf(tvShow4.getTitle()) != null) {
                        arrayList2.add(obj13);
                    }
                    arrayList = arrayList111;
                }
                arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                size3 = arrayList2.size();
                i7 = 0;
                while (i7 < size3) {
                    Object obj14 = arrayList2.get(i7);
                    i7++;
                    TvShow tvShow6 = (TvShow) obj14;
                    ArrayList arrayList112 = arrayList2;
                    numSeasonOf2 = INSTANCE.seasonOf(tvShow6.getTitle());
                    if (numSeasonOf2 != null) {
                        iIntValue2 = numSeasonOf2.intValue();
                    } else {
                        iIntValue2 = 1;
                    }
                    arrayList3.add(new qw2(new Integer(iIntValue2), tvShow6));
                    arrayList2 = arrayList112;
                }
                List listP3 = v66.p(new qw2(new Integer(i4), str11));
                arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                i8 = 0;
                while (i8 < size4) {
                    Object obj15 = arrayList3.get(i8);
                    i8++;
                    qw2 qw2Var3 = (qw2) obj15;
                    arrayList4.add(new qw2(qw2Var3.R, ((TvShow) qw2Var3.S).getId()));
                }
                arrayListI1 = ic0.i0(arrayList4, listP3);
                hashSet = new HashSet();
                arrayList5 = new ArrayList();
                size5 = arrayListI1.size();
                i9 = 0;
                while (i9 < size5) {
                    obj3 = arrayListI1.get(i9);
                    i9++;
                    ArrayList arrayList113 = arrayListI1;
                    int i18 = size5;
                    if (hashSet.add(new Integer(((Number) ((qw2) obj3).R).intValue()))) {
                        arrayList5.add(obj3);
                    }
                    arrayListI1 = arrayList113;
                    size5 = i18;
                }
                List<qw2> listO1 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShow$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return d76.b((Integer) ((qw2) t).R, (Integer) ((qw2) t2).R);
                    }
                }, arrayList5);
                List listP4 = v66.p(str10);
                arrayList6 = new ArrayList();
                size6 = arrayList3.size();
                i10 = 0;
                while (i10 < size6) {
                    Object obj16 = arrayList3.get(i10);
                    i10++;
                    released2 = ((TvShow) ((qw2) obj16).S).getReleased();
                    ArrayList arrayList114 = arrayList3;
                    if (released2 != null) {
                        string4 = new Integer(released2.get(1)).toString();
                    } else {
                        string4 = null;
                    }
                    if (string4 != null) {
                        arrayList6.add(string4);
                    }
                    arrayList3 = arrayList114;
                }
                arrayListI2 = ic0.i0(arrayList6, listP4);
                arrayList7 = new ArrayList();
                size7 = arrayListI2.size();
                i11 = 0;
                while (i11 < size7) {
                    Object obj17 = arrayListI2.get(i11);
                    i11++;
                    numK = j24.k((String) obj17);
                    if (numK != null) {
                        arrayList7.add(numK);
                    }
                }
                num = (Integer) ic0.f0(arrayList7);
                if (num != null && (string3 = num.toString()) != null) {
                    str10 = string3;
                }
                arrayList8 = new ArrayList(kc0.B(listO1, 10));
                while (r0.hasNext()) {
                    int iIntValue4 = ((Number) qw2Var2.R).intValue();
                    String str110 = (String) qw2Var2.S;
                    String strL6 = cd2.l(iIntValue4, "Staffel ");
                    if (tvShow3 != null || (seasons = tvShow3.getSeasons()) == null) {
                        poster2 = null;
                    } else {
                        Iterator<T> it2 = seasons.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (((Season) next2).getNumber() != iIntValue4);
                        Season season = (Season) next2;
                        if (season != null) {
                            poster2 = season.getPoster();
                        } else {
                            poster2 = null;
                        }
                    }
                    arrayList8.add(new Season(str110, iIntValue4, strL6, poster2, null, null, 48, null));
                }
                String strE2 = bx0Var4.a0("link[itemprop='embedUrl']").e("href");
                xv1.e(strE2, "attr(...)");
                strQ = k24.q(strE2, "/embed/", "/watch?v=", false);
                String strL7 = bx0Var4.a0("div.pmovie__genres[itemprop='genre']").l();
                xv1.e(strL7, "text(...)");
                List listA1 = c24.a0(strL7, new String[]{"/"}, 0, 6);
                arrayList9 = new ArrayList(kc0.B(listA1, 10));
                it = listA1.iterator();
                while (it.hasNext()) {
                    arrayList9.add(c24.p0((String) it.next()).toString());
                }
                arrayList10 = new ArrayList();
                size8 = arrayList9.size();
                i12 = 0;
                while (i12 < size8) {
                    ArrayList arrayList115 = arrayList8;
                    obj2 = arrayList9.get(i12);
                    i12++;
                    if (((String) obj2).length() > 0) {
                        arrayList10.add(obj2);
                    }
                    arrayList8 = arrayList115;
                }
                ArrayList arrayList116 = arrayList8;
                arrayList11 = new ArrayList(kc0.B(arrayList10, 10));
                size9 = arrayList10.size();
                i13 = 0;
                while (i13 < size9) {
                    Object obj18 = arrayList10.get(i13);
                    i13++;
                    String str21 = (String) obj18;
                    arrayList11.add(new Genre(str21, str21, null, 4, null));
                }
                f11VarA0 = bx0Var4.a0("span[itemprop='actors'] a");
                xv1.e(f11VarA0, "select(...)");
                arrayList12 = new ArrayList(kc0.B(f11VarA0, 10));
                size10 = f11VarA0.size();
                i14 = 0;
                while (i14 < size10) {
                    Object obj19 = f11VarA0.get(i14);
                    i14++;
                    c11 c11Var2 = (c11) obj19;
                    String strM2 = t00.m(c11Var2, "text(...)");
                    if (tvShow3 != null || (cast = tvShow3.getCast()) == null) {
                        f11Var = f11VarA0;
                        people = null;
                    } else {
                        Iterator<T> it3 = cast.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                f11Var = f11VarA0;
                                next = null;
                                break;
                            }
                            next = it3.next();
                            f11Var = f11VarA0;
                            if (k24.n(((People) next).getName(), strM2)) {
                                break;
                            }
                            f11VarA0 = f11Var;
                        }
                        people = (People) next;
                    }
                    String strH2 = c11Var2.h("href");
                    xv1.e(strH2, "attr(...)");
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList12.add(new People(strH2, strM2, image, null, null, null, null, null, 248, null));
                    f11VarA0 = f11Var;
                }
                if (tvShow3 != null || (poster = tvShow3.getPoster()) == null) {
                    str14 = str12;
                } else {
                    str14 = poster;
                }
                if (tvShow3 != null) {
                    banner = tvShow3.getBanner();
                } else {
                    banner = null;
                }
                if (tvShow3 != null && (overview = tvShow3.getOverview()) != null) {
                    str13 = overview;
                }
                if (tvShow3 != null || (released = tvShow3.getReleased()) == null || (strValueOf = String.valueOf(released.get(1))) == null) {
                    str15 = str10;
                } else {
                    str15 = strValueOf;
                }
                if (tvShow3 != null || (trailer = tvShow3.getTrailer()) == null) {
                    str16 = strQ;
                } else {
                    str16 = trailer;
                }
                if (tvShow3 != null) {
                    rating = tvShow3.getRating();
                } else {
                    rating = null;
                }
                if (tvShow3 != null) {
                    runtime = tvShow3.getRuntime();
                } else {
                    runtime = null;
                }
                if (tvShow3 != null || (genres = tvShow3.getGenres()) == null) {
                    list3 = arrayList11;
                } else {
                    list3 = genres;
                }
                if (tvShow3 != null) {
                    imdbId = tvShow3.getImdbId();
                } else {
                    imdbId = null;
                }
                return new TvShow(str11, str9, str13, str15, runtime, str16, null, rating, str14, banner, imdbId, null, arrayList116, list3, null, arrayList12, null, false, 215104, null);
            }
            i2 = c03102.I$0;
            String str22 = (String) c03102.L$3;
            bx0 bx0Var5 = (bx0) c03102.L$2;
            String str23 = (String) c03102.L$1;
            MEGAKinoProvider mEGAKinoProvider8 = (MEGAKinoProvider) c03102.L$0;
            o56.d(obj5);
            bx0Var2 = bx0Var5;
            str5 = str23;
            str4 = str22;
            mEGAKinoProvider3 = mEGAKinoProvider8;
            tvShow = (TvShow) obj5;
            strP = t00.p(mEGAKinoProvider3.getBaseUrl(), bx0Var2.a0("div.pmovie__poster img[itemprop='image']").e("data-src"));
            String strL8 = bx0Var2.a0("div.page__text[itemprop='description']").l();
            xv1.e(strL8, "text(...)");
            string = c24.p0(strL8).toString();
            String strL9 = bx0Var2.a0("div.pmovie__year span[itemprop='dateCreated']").l();
            xv1.e(strL9, "text(...)");
            string2 = c24.p0(strL9).toString();
            f11 f11VarA2 = bx0Var2.a0("section.pmovie__related a.poster.grid-item");
            xv1.e(f11VarA2, "select(...)");
            cards = mEGAKinoProvider3.parseCards(ic0.w0(f11VarA2));
            try {
                MEGAKinoService mEGAKinoService2 = service;
                c03102.L$0 = str5;
                c03102.L$1 = bx0Var2;
                c03102.L$2 = str4;
                c03102.L$3 = tvShow;
                c03102.L$4 = strP;
                c03102.L$5 = string;
                c03102.L$6 = string2;
                c03102.L$7 = cards;
                c03102.L$8 = mEGAKinoProvider3;
                c03102.I$0 = i2;
                c03102.label = 4;
                mEGAKinoProvider4 = mEGAKinoProvider3;
                str6 = str5;
                bx0Var3 = bx0Var2;
                tvShow2 = tvShow;
                str7 = strP;
                str8 = string;
                list = cards;
                i3 = i2;
                try {
                    objSearch$default = MEGAKinoService.DefaultImpls.search$default(mEGAKinoService2, null, null, 1, 0, 1, str4, c03102, 11, null);
                    if (objSearch$default != tk0Var) {
                        mEGAKinoProvider5 = mEGAKinoProvider4;
                        obj5 = objSearch$default;
                        str9 = str4;
                        str10 = string2;
                        str11 = str6;
                        bx0Var4 = bx0Var3;
                        i4 = i3;
                        tvShow3 = tvShow2;
                        str12 = str7;
                        str13 = str8;
                        list2 = list;
                        objA = mEGAKinoProvider5.parseContentItems((c11) obj5);
                        obj = j21.R;
                        if (objA instanceof dm3) {
                            objA = obj;
                        }
                        arrayListI0 = ic0.i0((List) objA, list2);
                        arrayList = new ArrayList();
                        size = arrayListI0.size();
                        i5 = 0;
                        while (i5 < size) {
                            obj4 = arrayListI0.get(i5);
                            i5++;
                            ArrayList arrayList117 = arrayListI0;
                            if (obj4 instanceof TvShow) {
                                arrayList.add(obj4);
                            }
                            arrayListI0 = arrayList117;
                        }
                        arrayList2 = new ArrayList();
                        size2 = arrayList.size();
                        i6 = 0;
                        while (i6 < size2) {
                            Object obj110 = arrayList.get(i6);
                            i6++;
                            tvShow4 = (TvShow) obj110;
                            mEGAKinoProvider6 = INSTANCE;
                            ArrayList arrayList118 = arrayList;
                            if (!k24.n(mEGAKinoProvider6.baseTitle(tvShow4.getTitle()), str9)) {
                            }
                            arrayList = arrayList118;
                        }
                        arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                        size3 = arrayList2.size();
                        i7 = 0;
                        while (i7 < size3) {
                            Object obj111 = arrayList2.get(i7);
                            i7++;
                            TvShow tvShow7 = (TvShow) obj111;
                            ArrayList arrayList119 = arrayList2;
                            numSeasonOf2 = INSTANCE.seasonOf(tvShow7.getTitle());
                            if (numSeasonOf2 != null) {
                                iIntValue2 = numSeasonOf2.intValue();
                            } else {
                                iIntValue2 = 1;
                            }
                            arrayList3.add(new qw2(new Integer(iIntValue2), tvShow7));
                            arrayList2 = arrayList119;
                        }
                        List listP5 = v66.p(new qw2(new Integer(i4), str11));
                        arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                        i8 = 0;
                        while (i8 < size4) {
                            Object obj112 = arrayList3.get(i8);
                            i8++;
                            qw2 qw2Var4 = (qw2) obj112;
                            arrayList4.add(new qw2(qw2Var4.R, ((TvShow) qw2Var4.S).getId()));
                        }
                        arrayListI1 = ic0.i0(arrayList4, listP5);
                        hashSet = new HashSet();
                        arrayList5 = new ArrayList();
                        size5 = arrayListI1.size();
                        i9 = 0;
                        while (i9 < size5) {
                            obj3 = arrayListI1.get(i9);
                            i9++;
                            ArrayList arrayList1110 = arrayListI1;
                            int i19 = size5;
                            if (hashSet.add(new Integer(((Number) ((qw2) obj3).R).intValue()))) {
                                arrayList5.add(obj3);
                            }
                            arrayListI1 = arrayList1110;
                            size5 = i19;
                        }
                        List<qw2> listO2 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShow$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b((Integer) ((qw2) t).R, (Integer) ((qw2) t2).R);
                            }
                        }, arrayList5);
                        List listP6 = v66.p(str10);
                        arrayList6 = new ArrayList();
                        size6 = arrayList3.size();
                        i10 = 0;
                        while (i10 < size6) {
                            Object obj113 = arrayList3.get(i10);
                            i10++;
                            released2 = ((TvShow) ((qw2) obj113).S).getReleased();
                            ArrayList arrayList1111 = arrayList3;
                            if (released2 != null) {
                                string4 = new Integer(released2.get(1)).toString();
                            } else {
                                string4 = null;
                            }
                            if (string4 != null) {
                                arrayList6.add(string4);
                            }
                            arrayList3 = arrayList1111;
                        }
                        arrayListI2 = ic0.i0(arrayList6, listP6);
                        arrayList7 = new ArrayList();
                        size7 = arrayListI2.size();
                        i11 = 0;
                        while (i11 < size7) {
                            Object obj114 = arrayListI2.get(i11);
                            i11++;
                            numK = j24.k((String) obj114);
                            if (numK != null) {
                                arrayList7.add(numK);
                            }
                        }
                        num = (Integer) ic0.f0(arrayList7);
                        if (num != null) {
                            str10 = string3;
                        }
                        arrayList8 = new ArrayList(kc0.B(listO2, 10));
                        while (r0.hasNext()) {
                            int iIntValue5 = ((Number) qw2Var2.R).intValue();
                            String str111 = (String) qw2Var2.S;
                            String strL10 = cd2.l(iIntValue5, "Staffel ");
                            if (tvShow3 != null) {
                                poster2 = null;
                            } else {
                                poster2 = null;
                            }
                            arrayList8.add(new Season(str111, iIntValue5, strL10, poster2, null, null, 48, null));
                        }
                        String strE3 = bx0Var4.a0("link[itemprop='embedUrl']").e("href");
                        xv1.e(strE3, "attr(...)");
                        strQ = k24.q(strE3, "/embed/", "/watch?v=", false);
                        String strL11 = bx0Var4.a0("div.pmovie__genres[itemprop='genre']").l();
                        xv1.e(strL11, "text(...)");
                        List listA2 = c24.a0(strL11, new String[]{"/"}, 0, 6);
                        arrayList9 = new ArrayList(kc0.B(listA2, 10));
                        it = listA2.iterator();
                        while (it.hasNext()) {
                            arrayList9.add(c24.p0((String) it.next()).toString());
                        }
                        arrayList10 = new ArrayList();
                        size8 = arrayList9.size();
                        i12 = 0;
                        while (i12 < size8) {
                            ArrayList arrayList1112 = arrayList8;
                            obj2 = arrayList9.get(i12);
                            i12++;
                            if (((String) obj2).length() > 0) {
                                arrayList10.add(obj2);
                            }
                            arrayList8 = arrayList1112;
                        }
                        ArrayList arrayList1113 = arrayList8;
                        arrayList11 = new ArrayList(kc0.B(arrayList10, 10));
                        size9 = arrayList10.size();
                        i13 = 0;
                        while (i13 < size9) {
                            Object obj115 = arrayList10.get(i13);
                            i13++;
                            String str24 = (String) obj115;
                            arrayList11.add(new Genre(str24, str24, null, 4, null));
                        }
                        f11VarA0 = bx0Var4.a0("span[itemprop='actors'] a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList12 = new ArrayList(kc0.B(f11VarA0, 10));
                        size10 = f11VarA0.size();
                        i14 = 0;
                        while (i14 < size10) {
                            Object obj116 = f11VarA0.get(i14);
                            i14++;
                            c11 c11Var3 = (c11) obj116;
                            String strM3 = t00.m(c11Var3, "text(...)");
                            if (tvShow3 != null) {
                                f11Var = f11VarA0;
                                people = null;
                            } else {
                                f11Var = f11VarA0;
                                people = null;
                            }
                            String strH3 = c11Var3.h("href");
                            xv1.e(strH3, "attr(...)");
                            if (people != null) {
                                image = people.getImage();
                            } else {
                                image = null;
                            }
                            arrayList12.add(new People(strH3, strM3, image, null, null, null, null, null, 248, null));
                            f11VarA0 = f11Var;
                        }
                        if (tvShow3 != null) {
                            str14 = str12;
                        } else {
                            str14 = str12;
                        }
                        if (tvShow3 != null) {
                            banner = tvShow3.getBanner();
                        } else {
                            banner = null;
                        }
                        if (tvShow3 != null) {
                            str13 = overview;
                        }
                        if (tvShow3 != null) {
                            str15 = str10;
                        } else {
                            str15 = str10;
                        }
                        if (tvShow3 != null) {
                            str16 = strQ;
                        } else {
                            str16 = strQ;
                        }
                        if (tvShow3 != null) {
                            rating = tvShow3.getRating();
                        } else {
                            rating = null;
                        }
                        if (tvShow3 != null) {
                            runtime = tvShow3.getRuntime();
                        } else {
                            runtime = null;
                        }
                        if (tvShow3 != null) {
                            list3 = arrayList11;
                        } else {
                            list3 = arrayList11;
                        }
                        if (tvShow3 != null) {
                            imdbId = tvShow3.getImdbId();
                        } else {
                            imdbId = null;
                        }
                        return new TvShow(str11, str9, str13, str15, runtime, str16, null, rating, str14, banner, imdbId, null, arrayList1113, list3, null, arrayList12, null, false, 215104, null);
                    }
                    return tk0Var;
                } catch (Throwable th2) {
                    th = th2;
                    str9 = str4;
                    str10 = string2;
                    str11 = str6;
                    bx0Var4 = bx0Var3;
                    i4 = i3;
                    tvShow3 = tvShow2;
                    str12 = str7;
                    str13 = str8;
                    list2 = list;
                    objA = o56.a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                i3 = i2;
                str6 = str5;
                bx0Var3 = bx0Var2;
                tvShow2 = tvShow;
                list = cards;
                str7 = strP;
                str8 = string;
            }
        }
        String strP2 = t00.p(mEGAKinoProvider.getBaseUrl(), str2);
        MEGAKinoService mEGAKinoService3 = service;
        c03102.L$0 = mEGAKinoProvider;
        c03102.L$1 = str2;
        c03102.label = 2;
        Object document = mEGAKinoService3.getDocument(strP2, c03102);
        if (document != tk0Var) {
            str3 = str2;
            obj5 = document;
            mEGAKinoProvider2 = mEGAKinoProvider;
            bx0Var = (bx0) obj5;
            String strL12 = bx0Var.a0("h1[itemprop='name']").l();
            xv1.e(strL12, "text(...)");
            String string6 = c24.p0(strL12).toString();
            numSeasonOf = mEGAKinoProvider2.seasonOf(string6);
            if (numSeasonOf != null) {
                iIntValue = numSeasonOf.intValue();
            } else {
                iIntValue = 1;
            }
            strBaseTitle = mEGAKinoProvider2.baseTitle(string6);
            TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
            String language3 = mEGAKinoProvider2.getLanguage();
            c03102.L$0 = mEGAKinoProvider2;
            c03102.L$1 = str3;
            c03102.L$2 = bx0Var;
            c03102.L$3 = strBaseTitle;
            c03102.I$0 = iIntValue;
            c03102.label = 3;
            i = iIntValue;
            tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils2, strBaseTitle, null, language3, c03102, 2, null);
            if (tvShow$default != tk0Var) {
                bx0Var2 = bx0Var;
                obj5 = tvShow$default;
                str4 = strBaseTitle;
                str5 = str3;
                mEGAKinoProvider3 = mEGAKinoProvider2;
                i2 = i;
                tvShow = (TvShow) obj5;
                strP = t00.p(mEGAKinoProvider3.getBaseUrl(), bx0Var2.a0("div.pmovie__poster img[itemprop='image']").e("data-src"));
                String strL13 = bx0Var2.a0("div.page__text[itemprop='description']").l();
                xv1.e(strL13, "text(...)");
                string = c24.p0(strL13).toString();
                String strL14 = bx0Var2.a0("div.pmovie__year span[itemprop='dateCreated']").l();
                xv1.e(strL14, "text(...)");
                string2 = c24.p0(strL14).toString();
                f11 f11VarA3 = bx0Var2.a0("section.pmovie__related a.poster.grid-item");
                xv1.e(f11VarA3, "select(...)");
                cards = mEGAKinoProvider3.parseCards(ic0.w0(f11VarA3));
                MEGAKinoService mEGAKinoService4 = service;
                c03102.L$0 = str5;
                c03102.L$1 = bx0Var2;
                c03102.L$2 = str4;
                c03102.L$3 = tvShow;
                c03102.L$4 = strP;
                c03102.L$5 = string;
                c03102.L$6 = string2;
                c03102.L$7 = cards;
                c03102.L$8 = mEGAKinoProvider3;
                c03102.I$0 = i2;
                c03102.label = 4;
                mEGAKinoProvider4 = mEGAKinoProvider3;
                str6 = str5;
                bx0Var3 = bx0Var2;
                tvShow2 = tvShow;
                str7 = strP;
                str8 = string;
                list = cards;
                i3 = i2;
                objSearch$default = MEGAKinoService.DefaultImpls.search$default(mEGAKinoService4, null, null, 1, 0, 1, str4, c03102, 11, null);
                if (objSearch$default != tk0Var) {
                    mEGAKinoProvider5 = mEGAKinoProvider4;
                    obj5 = objSearch$default;
                    str9 = str4;
                    str10 = string2;
                    str11 = str6;
                    bx0Var4 = bx0Var3;
                    i4 = i3;
                    tvShow3 = tvShow2;
                    str12 = str7;
                    str13 = str8;
                    list2 = list;
                    objA = mEGAKinoProvider5.parseContentItems((c11) obj5);
                    obj = j21.R;
                    if (objA instanceof dm3) {
                        objA = obj;
                    }
                    arrayListI0 = ic0.i0((List) objA, list2);
                    arrayList = new ArrayList();
                    size = arrayListI0.size();
                    i5 = 0;
                    while (i5 < size) {
                        obj4 = arrayListI0.get(i5);
                        i5++;
                        ArrayList arrayList1114 = arrayListI0;
                        if (obj4 instanceof TvShow) {
                            arrayList.add(obj4);
                        }
                        arrayListI0 = arrayList1114;
                    }
                    arrayList2 = new ArrayList();
                    size2 = arrayList.size();
                    i6 = 0;
                    while (i6 < size2) {
                        Object obj117 = arrayList.get(i6);
                        i6++;
                        tvShow4 = (TvShow) obj117;
                        mEGAKinoProvider6 = INSTANCE;
                        ArrayList arrayList1115 = arrayList;
                        if (!k24.n(mEGAKinoProvider6.baseTitle(tvShow4.getTitle()), str9)) {
                        }
                        arrayList = arrayList1115;
                    }
                    arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                    size3 = arrayList2.size();
                    i7 = 0;
                    while (i7 < size3) {
                        Object obj118 = arrayList2.get(i7);
                        i7++;
                        TvShow tvShow8 = (TvShow) obj118;
                        ArrayList arrayList1116 = arrayList2;
                        numSeasonOf2 = INSTANCE.seasonOf(tvShow8.getTitle());
                        if (numSeasonOf2 != null) {
                            iIntValue2 = numSeasonOf2.intValue();
                        } else {
                            iIntValue2 = 1;
                        }
                        arrayList3.add(new qw2(new Integer(iIntValue2), tvShow8));
                        arrayList2 = arrayList1116;
                    }
                    List listP7 = v66.p(new qw2(new Integer(i4), str11));
                    arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    i8 = 0;
                    while (i8 < size4) {
                        Object obj119 = arrayList3.get(i8);
                        i8++;
                        qw2 qw2Var5 = (qw2) obj119;
                        arrayList4.add(new qw2(qw2Var5.R, ((TvShow) qw2Var5.S).getId()));
                    }
                    arrayListI1 = ic0.i0(arrayList4, listP7);
                    hashSet = new HashSet();
                    arrayList5 = new ArrayList();
                    size5 = arrayListI1.size();
                    i9 = 0;
                    while (i9 < size5) {
                        obj3 = arrayListI1.get(i9);
                        i9++;
                        ArrayList arrayList1117 = arrayListI1;
                        int i110 = size5;
                        if (hashSet.add(new Integer(((Number) ((qw2) obj3).R).intValue()))) {
                            arrayList5.add(obj3);
                        }
                        arrayListI1 = arrayList1117;
                        size5 = i110;
                    }
                    List<qw2> listO3 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.MEGAKinoProvider$getTvShow$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b((Integer) ((qw2) t).R, (Integer) ((qw2) t2).R);
                        }
                    }, arrayList5);
                    List listP8 = v66.p(str10);
                    arrayList6 = new ArrayList();
                    size6 = arrayList3.size();
                    i10 = 0;
                    while (i10 < size6) {
                        Object obj1110 = arrayList3.get(i10);
                        i10++;
                        released2 = ((TvShow) ((qw2) obj1110).S).getReleased();
                        ArrayList arrayList1118 = arrayList3;
                        if (released2 != null) {
                            string4 = new Integer(released2.get(1)).toString();
                        } else {
                            string4 = null;
                        }
                        if (string4 != null) {
                            arrayList6.add(string4);
                        }
                        arrayList3 = arrayList1118;
                    }
                    arrayListI2 = ic0.i0(arrayList6, listP8);
                    arrayList7 = new ArrayList();
                    size7 = arrayListI2.size();
                    i11 = 0;
                    while (i11 < size7) {
                        Object obj1111 = arrayListI2.get(i11);
                        i11++;
                        numK = j24.k((String) obj1111);
                        if (numK != null) {
                            arrayList7.add(numK);
                        }
                    }
                    num = (Integer) ic0.f0(arrayList7);
                    if (num != null) {
                        str10 = string3;
                    }
                    arrayList8 = new ArrayList(kc0.B(listO3, 10));
                    while (r0.hasNext()) {
                        int iIntValue6 = ((Number) qw2Var2.R).intValue();
                        String str112 = (String) qw2Var2.S;
                        String strL15 = cd2.l(iIntValue6, "Staffel ");
                        if (tvShow3 != null) {
                            poster2 = null;
                        } else {
                            poster2 = null;
                        }
                        arrayList8.add(new Season(str112, iIntValue6, strL15, poster2, null, null, 48, null));
                    }
                    String strE4 = bx0Var4.a0("link[itemprop='embedUrl']").e("href");
                    xv1.e(strE4, "attr(...)");
                    strQ = k24.q(strE4, "/embed/", "/watch?v=", false);
                    String strL16 = bx0Var4.a0("div.pmovie__genres[itemprop='genre']").l();
                    xv1.e(strL16, "text(...)");
                    List listA3 = c24.a0(strL16, new String[]{"/"}, 0, 6);
                    arrayList9 = new ArrayList(kc0.B(listA3, 10));
                    it = listA3.iterator();
                    while (it.hasNext()) {
                        arrayList9.add(c24.p0((String) it.next()).toString());
                    }
                    arrayList10 = new ArrayList();
                    size8 = arrayList9.size();
                    i12 = 0;
                    while (i12 < size8) {
                        ArrayList arrayList1119 = arrayList8;
                        obj2 = arrayList9.get(i12);
                        i12++;
                        if (((String) obj2).length() > 0) {
                            arrayList10.add(obj2);
                        }
                        arrayList8 = arrayList1119;
                    }
                    ArrayList arrayList11110 = arrayList8;
                    arrayList11 = new ArrayList(kc0.B(arrayList10, 10));
                    size9 = arrayList10.size();
                    i13 = 0;
                    while (i13 < size9) {
                        Object obj1112 = arrayList10.get(i13);
                        i13++;
                        String str25 = (String) obj1112;
                        arrayList11.add(new Genre(str25, str25, null, 4, null));
                    }
                    f11VarA0 = bx0Var4.a0("span[itemprop='actors'] a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList12 = new ArrayList(kc0.B(f11VarA0, 10));
                    size10 = f11VarA0.size();
                    i14 = 0;
                    while (i14 < size10) {
                        Object obj1113 = f11VarA0.get(i14);
                        i14++;
                        c11 c11Var4 = (c11) obj1113;
                        String strM4 = t00.m(c11Var4, "text(...)");
                        if (tvShow3 != null) {
                            f11Var = f11VarA0;
                            people = null;
                        } else {
                            f11Var = f11VarA0;
                            people = null;
                        }
                        String strH4 = c11Var4.h("href");
                        xv1.e(strH4, "attr(...)");
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList12.add(new People(strH4, strM4, image, null, null, null, null, null, 248, null));
                        f11VarA0 = f11Var;
                    }
                    if (tvShow3 != null) {
                        str14 = str12;
                    } else {
                        str14 = str12;
                    }
                    if (tvShow3 != null) {
                        banner = tvShow3.getBanner();
                    } else {
                        banner = null;
                    }
                    if (tvShow3 != null) {
                        str13 = overview;
                    }
                    if (tvShow3 != null) {
                        str15 = str10;
                    } else {
                        str15 = str10;
                    }
                    if (tvShow3 != null) {
                        str16 = strQ;
                    } else {
                        str16 = strQ;
                    }
                    if (tvShow3 != null) {
                        rating = tvShow3.getRating();
                    } else {
                        rating = null;
                    }
                    if (tvShow3 != null) {
                        runtime = tvShow3.getRuntime();
                    } else {
                        runtime = null;
                    }
                    if (tvShow3 != null) {
                        list3 = arrayList11;
                    } else {
                        list3 = arrayList11;
                    }
                    if (tvShow3 != null) {
                        imdbId = tvShow3.getImdbId();
                    } else {
                        imdbId = null;
                    }
                    return new TvShow(str11, str9, str13, str15, runtime, str16, null, rating, str14, banner, imdbId, null, arrayList11110, list3, null, arrayList12, null, false, 215104, null);
                }
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03111 c03111;
        MEGAKinoProvider mEGAKinoProvider;
        MEGAKinoProvider mEGAKinoProvider2;
        bx0 bx0Var;
        ArrayList arrayList;
        if (qj0Var instanceof C03111) {
            c03111 = (C03111) qj0Var;
            int i2 = c03111.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03111.label = i2 - Integer.MIN_VALUE;
            } else {
                c03111 = new C03111(qj0Var);
            }
        } else {
            c03111 = new C03111(qj0Var);
        }
        Object serials = c03111.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03111.label;
        if (i3 == 0) {
            o56.d(serials);
            c03111.L$0 = this;
            c03111.I$0 = i;
            c03111.label = 1;
            if (ensureToken(c03111) != tk0Var) {
                mEGAKinoProvider = this;
            }
            return tk0Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                mEGAKinoProvider2 = (MEGAKinoProvider) c03111.L$0;
                o56.d(serials);
                bx0Var = (bx0) serials;
                List<AppAdapter.Item> contentItems = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                for (Object obj : contentItems) {
                    if (obj instanceof TvShow) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mEGAKinoProvider2 = (MEGAKinoProvider) c03111.L$0;
            o56.d(serials);
            bx0Var = (bx0) serials;
            List<AppAdapter.Item> contentItems2 = mEGAKinoProvider2.parseContentItems(bx0Var);
            arrayList = new ArrayList();
            while (r7.hasNext()) {
                if (obj instanceof TvShow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        i = c03111.I$0;
        mEGAKinoProvider = (MEGAKinoProvider) c03111.L$0;
        o56.d(serials);
        if (i > 1) {
            MEGAKinoService mEGAKinoService = service;
            c03111.L$0 = mEGAKinoProvider;
            c03111.label = 2;
            serials = mEGAKinoService.getPage("serials/", i, c03111);
            if (serials != tk0Var) {
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) serials;
                List<AppAdapter.Item> contentItems3 = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    if (obj instanceof TvShow) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        } else {
            MEGAKinoService mEGAKinoService2 = service;
            c03111.L$0 = mEGAKinoProvider;
            c03111.label = 3;
            serials = mEGAKinoService2.getSerials(c03111);
            if (serials != tk0Var) {
                mEGAKinoProvider2 = mEGAKinoProvider;
                bx0Var = (bx0) serials;
                List<AppAdapter.Item> contentItems4 = mEGAKinoProvider2.parseContentItems(bx0Var);
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    if (obj instanceof TvShow) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract$default(Extractor.Companion, server.getId(), null, qj0Var, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        if (r14 == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
    
        if (r14 == r0) goto L50;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r12, int r13, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r14) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MEGAKinoProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
