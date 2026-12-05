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
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.at0;
import defpackage.b92;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.ew2;
import defpackage.f11;
import defpackage.go2;
import defpackage.i91;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.ke0;
import defpackage.l46;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FrenchAnimeProvider implements Provider, ProviderConfigUrl {
    public static final FrenchAnimeProvider INSTANCE;
    private static final int SEARCH_PAGE_SIZE = 10;
    private static final mi3 URL_DOMAIN_REGEX;
    private static final String baseUrl;
    private static final go2 changeUrlMutex;
    private static final String defaultBaseUrl;
    private static boolean hasMore;
    private static final String language;
    private static final String name;
    private static FrenchAnimeService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FrenchAnimeService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final FrenchAnimeService build() {
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74Var = new r74(21);
                r74Var.w(FrenchAnimeProvider.INSTANCE.getBaseUrl());
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.p(dj1.a());
                r74Var.S = ut2Var;
                return (FrenchAnimeService) t00.i(r74Var, FrenchAnimeService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getPeople$default(FrenchAnimeService frenchAnimeService, String str, String str2, String str3, int i, int i2, int i3, qj0 qj0Var, int i4, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPeople");
                }
                if ((i4 & 1) != 0) {
                    str = "search";
                }
                if ((i4 & 2) != 0) {
                    str2 = "search";
                }
                if ((i4 & 8) != 0) {
                    i = -1;
                }
                if ((i4 & 16) != 0) {
                    i2 = -1;
                }
                if ((i4 & 32) != 0) {
                    i3 = 0;
                }
                return frenchAnimeService.getPeople(str, str2, str3, i, i2, i3, qj0Var);
            }

            public static /* synthetic */ Object search$default(FrenchAnimeService frenchAnimeService, String str, String str2, String str3, int i, int i2, int i3, qj0 qj0Var, int i4, Object obj) {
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
                    i = -1;
                }
                if ((i4 & 16) != 0) {
                    i2 = -1;
                }
                if ((i4 & 32) != 0) {
                    i3 = 0;
                }
                return frenchAnimeService.search(str, str2, str3, i, i2, i3, qj0Var);
            }
        }

        @mg1("genre/{genre}/page/{page}")
        Object getGenre(@tx2("genre") String str, @tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("films-vf-vostfr/{id}.html")
        Object getMovie(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("films-vf-vostfr/page/{page}")
        Object getMovies(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @ew2(".")
        @kc1
        Object getPeople(@i91("do") String str, @i91("subaction") String str2, @i91("story") String str3, @i91("search_start") int i, @i91("result_from") int i2, @i91("full_search") int i3, qj0<? super bx0> qj0Var);

        @mg1("{path}")
        Object getTvSeries(@tx2("path") String str, qj0<? super bx0> qj0Var);

        @mg1("{id}.html")
        Object getTvShow(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @ew2(".")
        @kc1
        Object search(@i91("do") String str, @i91("subaction") String str2, @i91("story") String str3, @i91("search_start") int i, @i91("result_from") int i2, @i91("full_search") int i3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$fetchTvShows$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {444}, m = "fetchTvShows")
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
            return FrenchAnimeProvider.this.fetchTvShows(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {307}, m = "getEpisodesBySeason")
    public static final class C02241 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02241(qj0<? super C02241> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {329}, m = "getGenre")
    public static final class C02251 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02251(qj0<? super C02251> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {59}, m = "getHome")
    public static final class C02261 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02261(qj0<? super C02261> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {222}, m = "getMovie")
    public static final class C02271 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02271(qj0<? super C02271> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {188}, m = "getMovies")
    public static final class C02281 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02281(qj0<? super C02281> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {370}, m = "getPeople")
    public static final class C02291 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02291(qj0<? super C02291> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {412}, m = "getServers")
    public static final class C02301 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02301(qj0<? super C02301> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {261}, m = "getTvShow")
    public static final class C02311 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02311(qj0<? super C02311> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getTvShows$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getTvShows$2", f = "FrenchAnimeProvider.kt", l = {215, 216}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ int $page;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$page = i;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$page, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<TvShow>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0077  */
        /* JADX WARN: Code duplicated, block: B:25:0x008a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x0075 A[SYNTHETIC] */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0Var;
            List list;
            ArrayList arrayListI0;
            HashSet hashSet;
            ArrayList arrayList;
            int size;
            int i;
            Object obj2;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            if (i2 == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new FrenchAnimeProvider$getTvShows$2$vfDeferred$1(this.$page, null), 3);
                bt0 bt0VarA2 = l46.a(sk0Var, null, new FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1(this.$page, null), 3);
                this.L$0 = bt0VarA2;
                this.label = 1;
                Object objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                    at0Var = bt0VarA2;
                    obj = objT;
                }
                return tk0Var;
            }
            if (i2 == 1) {
                at0Var = (at0) this.L$0;
                o56.d(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                o56.d(obj);
            }
            arrayListI0 = ic0.i0((List) obj, list);
            hashSet = new HashSet();
            arrayList = new ArrayList();
            size = arrayListI0.size();
            i = 0;
            while (i < size) {
                obj2 = arrayListI0.get(i);
                i++;
                if (hashSet.add(((TvShow) obj2).getId())) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
            List list2 = (List) obj;
            this.L$0 = list2;
            this.label = 2;
            Object objL = at0Var.L(this);
            if (objL != tk0Var) {
                list = list2;
                obj = objL;
                arrayListI0 = ic0.i0((List) obj, list);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                size = arrayListI0.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayListI0.get(i);
                    i++;
                    if (hashSet.add(((TvShow) obj2).getId())) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {437}, m = "getVideo")
    public static final class C02321 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02321(qj0<? super C02321> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$onChangeUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {616}, m = "onChangeUrl")
    public static final class C02331 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02331(qj0<? super C02331> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.onChangeUrl(false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider", f = "FrenchAnimeProvider.kt", l = {136, 150}, m = "search")
    public static final class C02341 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02341(qj0<? super C02341> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrenchAnimeProvider.this.search(null, 0, this);
        }
    }

    static {
        FrenchAnimeProvider frenchAnimeProvider = new FrenchAnimeProvider();
        INSTANCE = frenchAnimeProvider;
        defaultBaseUrl = "https://french-anime.com/";
        baseUrl = frenchAnimeProvider.getDefaultBaseUrl();
        name = "FrenchAnime";
        language = TranslateLanguage.FRENCH;
        changeUrlMutex = new jo2();
        service = FrenchAnimeService.Companion.build();
        hasMore = true;
        URL_DOMAIN_REGEX = new mi3("(?:https?:)?//(?:www\\.)?([^.]+)\\.");
    }

    private FrenchAnimeProvider() {
    }

    private final void checkHasMore(c11 c11Var) {
        Integer numK;
        String strD0 = c11Var.d0();
        xv1.c(strD0);
        String strF0 = c24.f0(strD0, "Trouvé ", strD0);
        Integer numK2 = j24.k(c24.i0(strF0, " réponses", strF0));
        int iIntValue = numK2 != null ? numK2.intValue() : 0;
        String strF1 = c24.f0(strD0, "Résultats de la requête ", strD0);
        String str = (String) ic0.W(1, c24.a0(c24.i0(strF1, ")", strF1), new String[]{" - "}, 0, 6));
        hasMore = ((str == null || (numK = j24.k(str)) == null) ? 0 : numK.intValue()) < iIntValue;
    }

    private final Integer extractRuntime(String str) {
        if (c24.w(str, "h", false)) {
            Integer numK = j24.k(c24.i0(str, "h", str));
            int iIntValue = numK != null ? numK.intValue() : 0;
            String strF0 = c24.f0(str, "h ", str);
            Integer numK2 = j24.k(c24.i0(strF0, "min", strF0));
            return Integer.valueOf((iIntValue * 60) + (numK2 != null ? numK2.intValue() : 0));
        }
        if (c24.w(str, "min", false)) {
            return j24.k(c24.i0(str, " min", str));
        }
        if (c24.w(str, "mn", false)) {
            return j24.k(c24.i0(str, " mn", str));
        }
        return null;
    }

    private final TvShow extractTvShows(c11 c11Var) {
        String strD0;
        Object objPrevious;
        Integer numK;
        Integer numK2;
        String strH;
        String url;
        c11 c11VarB0 = c11Var.b0("a.mov-t");
        if (c11VarB0 != null) {
            String strH2 = c11VarB0.h("href");
            xv1.c(strH2);
            String strH0 = c24.h0(strH2, "/");
            String strI0 = c24.i0(strH0, ".html", strH0);
            c11 c11VarB1 = c11Var.b0(".block-sai");
            if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
                c11 c11VarB2 = c11Var.b0(".nbloc1");
                strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
            }
            boolean zIsFrench = isFrench(strD0);
            String strD1 = c11VarB0.d0();
            xv1.e(strD1, "text(...)");
            String title = toTitle(strD1, zIsFrench);
            c11 c11VarB3 = c11Var.b0(".mov-i img");
            String str = (c11VarB3 == null || (strH = c11VarB3.h("src")) == null || (url = toUrl(strH)) == null) ? "" : url;
            c11 c11VarB4 = c11Var.b0(".block-ep");
            String strD2 = c11VarB4 != null ? c11VarB4.d0() : null;
            if (strD2 != null) {
                int iIntValue = 0;
                List listA0 = c24.a0(strD2, new String[]{" "}, 0, 6);
                ListIterator listIterator = listA0.listIterator(listA0.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (j24.k((String) objPrevious) == null);
                String str2 = (String) objPrevious;
                int iIntValue2 = (str2 == null || (numK2 = j24.k(str2)) == null) ? 0 : numK2.intValue();
                c11 c11VarB5 = c11Var.b0(".block-sai");
                String strD3 = c11VarB5 != null ? c11VarB5.d0() : null;
                String str3 = (String) ic0.W(1, c24.a0(strD3 != null ? strD3 : "", new String[]{" "}, 0, 6));
                if (str3 != null && (numK = j24.k(str3)) != null) {
                    iIntValue = numK.intValue();
                }
                return new TvShow(strI0, title, null, null, null, null, null, null, str, null, null, null, (iIntValue <= 0 || iIntValue2 <= 0) ? j21.R : v66.p(new Season("", iIntValue, null, null, null, v66.p(new Episode("", iIntValue2, null, null, null, null, null, null, 252, null)), 28, null)), null, null, null, null, false, 257788, null);
            }
        }
        return null;
    }

    private final String extractUrlDomain(String str) {
        String strE;
        b92 b92VarB = URL_DOMAIN_REGEX.b(str);
        if (b92VarB != null && (strE = (String) ((z82) b92VarB.a()).get(1)) != null) {
            if (strE.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strE.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                strE = sc0.e(strE, 1, "substring(...)", sb);
            }
            if (strE != null) {
                return strE;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchTvShows(String str, qj0<? super List<TvShow>> qj0Var) {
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
        Object tvSeries = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(tvSeries);
                FrenchAnimeService frenchAnimeService = service;
                anonymousClass1.label = 1;
                tvSeries = frenchAnimeService.getTvSeries(str, anonymousClass1);
                if (tvSeries == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(tvSeries);
            }
            f11 f11VarA0 = ((bx0) tvSeries).a0("div.mov.clearfix");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = f11VarA0.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                FrenchAnimeProvider frenchAnimeProvider = INSTANCE;
                xv1.c(c11Var);
                TvShow tvShowExtractTvShows = frenchAnimeProvider.extractTvShows(c11Var);
                if (tvShowExtractTvShows != null) {
                    arrayList.add(tvShowExtractTvShows);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    private final boolean isFrench(String str) {
        if (str != null) {
            return c24.w(str, "FRENCH", true);
        }
        return false;
    }

    private final List<People> toPeople(String str) {
        if (str == null) {
            return j21.R;
        }
        int i = 0;
        List<String> listA0 = c24.a0(str, new String[]{", "}, 0, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        for (String str2 : listA0) {
            String strReplaceAll = t00.y("[^\\p{L}\\d ]", "compile(...)", str2, "input", str2).replaceAll(" ");
            xv1.e(strReplaceAll, "replaceAll(...)");
            arrayList.add(c24.p0(strReplaceAll).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String str3 = (String) obj2;
            arrayList3.add(new People(str3, str3, "", null, null, null, null, null, 248, null));
        }
        return arrayList3;
    }

    private final String toTitle(String str, boolean z) {
        if (!z) {
            return k24.q(str, " VOSTFR", "", false);
        }
        return k24.q("(FR) " + str, " FRENCH", "", false);
    }

    private final String toUrl(String str) {
        return k24.u(str, "/", false) ? c24.A(1, getBaseUrl()).concat(str) : str;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        String providerCache = UserPreferences.INSTANCE.getProviderCache(this, UserPreferences.PROVIDER_URL);
        return providerCache.length() == 0 ? baseUrl : providerCache;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public go2 getChangeUrlMutex() {
        return changeUrlMutex;
    }

    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public String getDefaultBaseUrl() {
        return defaultBaseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C02241 c02241;
        Episode episode;
        Integer numK;
        String str2 = str;
        if (qj0Var instanceof C02241) {
            c02241 = (C02241) qj0Var;
            int i = c02241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02241.label = i - Integer.MIN_VALUE;
            } else {
                c02241 = new C02241(qj0Var);
            }
        } else {
            c02241 = new C02241(qj0Var);
        }
        Object tvShow = c02241.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02241.label;
        if (i2 == 0) {
            o56.d(tvShow);
            FrenchAnimeService frenchAnimeService = service;
            c02241.L$0 = str2;
            c02241.label = 1;
            tvShow = frenchAnimeService.getTvShow(str2, c02241);
            if (tvShow == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02241.L$0;
            o56.d(tvShow);
        }
        c11 c11VarB0 = ((bx0) tvShow).b0("div.eps");
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        if (strD0 == null) {
            return j21.R;
        }
        List listA0 = c24.a0(strD0, new String[]{" "}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            List listA1 = c24.a0((String) it.next(), new String[]{"!"}, 0, 6);
            if (listA1.size() != 2 || (numK = j24.k((String) listA1.get(0))) == null) {
                episode = null;
            } else {
                int iIntValue = numK.intValue();
                episode = new Episode(cd2.m(iIntValue, str2, "_"), iIntValue, null, null, null, null, null, null, 252, null);
            }
            if (episode != null) {
                arrayList.add(episode);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02251 c02251;
        String strD0;
        String strH;
        String str2 = str;
        if (qj0Var instanceof C02251) {
            c02251 = (C02251) qj0Var;
            int i2 = c02251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02251.label = i2 - Integer.MIN_VALUE;
            } else {
                c02251 = new C02251(qj0Var);
            }
        } else {
            c02251 = new C02251(qj0Var);
        }
        Object genre = c02251.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02251.label;
        try {
            if (i3 == 0) {
                o56.d(genre);
                FrenchAnimeService frenchAnimeService = service;
                c02251.L$0 = str2;
                c02251.label = 1;
                genre = frenchAnimeService.getGenre(str2, i, c02251);
                if (genre == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c02251.L$0;
                o56.d(genre);
            }
            bx0 bx0Var = (bx0) genre;
            String strI0 = bx0Var.i0();
            xv1.e(strI0, "title(...)");
            String strI1 = c24.i0(strI0, " - French Anime", strI0);
            String strI2 = c24.i0(strI1, " »", strI1);
            f11 f11VarA0 = bx0Var.a0("div.mov");
            ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("a.mov-t");
                Object tvShow = null;
                if (c11VarB0 != null) {
                    String strH2 = c11VarB0.h("href");
                    xv1.c(strH2);
                    String strH0 = c24.h0(strH2, "/");
                    String strI3 = c24.i0(strH0, ".html", strH0);
                    FrenchAnimeProvider frenchAnimeProvider = INSTANCE;
                    c11 c11VarB1 = c11Var.b0(".block-sai");
                    if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
                        c11 c11VarB2 = c11Var.b0(".nbloc1");
                        strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                    }
                    boolean zIsFrench = frenchAnimeProvider.isFrench(strD0);
                    String strD1 = c11VarB0.d0();
                    xv1.e(strD1, "text(...)");
                    String title = frenchAnimeProvider.toTitle(strD1, zIsFrench);
                    c11 c11VarB3 = c11Var.b0(".mov-i img");
                    if (c11VarB3 != null && (strH = c11VarB3.h("src")) != null) {
                        tvShow = frenchAnimeProvider.toUrl(strH);
                    }
                    String str3 = tvShow;
                    tvShow = c11Var.b0(".block-ep") != null ? new TvShow(strI3, title, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, false, 261884, null) : new Movie(strI3, title, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, false, 130812, null);
                }
                if (tvShow != null) {
                    arrayListU.add(tvShow);
                }
            }
            return new Genre(str2, strI2, arrayListU);
        } catch (sp1 e) {
            String str4 = str2;
            if (e.R == 404) {
                return new Genre(str4, "", null, 4, null);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0233  */
    /* JADX WARN: Code duplicated, block: B:105:0x0236  */
    /* JADX WARN: Code duplicated, block: B:109:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x026e  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:148:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0226  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02261 c02261;
        String str;
        String str2;
        String strD0;
        boolean zIsFrench;
        String strD1;
        String str3;
        c11 c11VarB0;
        String str4;
        AppAdapter.Item movie;
        AppAdapter.Item item;
        c11 c11VarB1;
        String strD2;
        String str5;
        int iIntValue;
        c11 c11VarB2;
        String strD3;
        ListIterator listIterator;
        Object objPrevious;
        String str6;
        int iIntValue2;
        List listP;
        Integer numK;
        Integer numK2;
        String strH;
        String url;
        TvShow tvShow;
        String strH2;
        if (qj0Var instanceof C02261) {
            c02261 = (C02261) qj0Var;
            int i = c02261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02261.label = i - Integer.MIN_VALUE;
            } else {
                c02261 = new C02261(qj0Var);
            }
        } else {
            c02261 = new C02261(qj0Var);
        }
        Object home = c02261.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02261.label;
        if (i2 == 0) {
            o56.d(home);
            FrenchAnimeService frenchAnimeService = service;
            c02261.label = 1;
            home = frenchAnimeService.getHome(c02261);
            if (home == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(home);
        }
        bx0 bx0Var = (bx0) home;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = bx0Var.a0(".owl-carousel .item");
        String str7 = "select(...)";
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11VarB3 = ((c11) obj).b0("a");
            if (c11VarB3 == null) {
                tvShow = null;
            } else {
                String strH3 = c11VarB3.h("href");
                xv1.c(strH3);
                String strH0 = c24.h0(strH3, "/");
                String strI0 = c24.i0(strH0, ".html", strH0);
                c11 c11VarB4 = c11VarB3.b0(".title1");
                String strD4 = c11VarB4 != null ? c11VarB4.d0() : null;
                String str8 = strD4 == null ? "" : strD4;
                c11 c11VarB5 = c11VarB3.b0(".title0");
                String strD5 = c11VarB5 != null ? c11VarB5.d0() : null;
                c11 c11VarB6 = c11VarB3.b0("img");
                tvShow = new TvShow(strI0, str8, strD5, null, null, null, null, null, null, (c11VarB6 == null || (strH2 = c11VarB6.h("src")) == null) ? null : INSTANCE.toUrl(strH2), null, null, null, null, null, null, null, false, 261624, null);
            }
            arrayList2.add(tvShow);
        }
        ArrayList arrayListS = ic0.S(arrayList2);
        if (arrayListS.isEmpty()) {
            arrayListS = null;
        }
        if (arrayListS != null) {
            arrayList.add(new Category("", arrayListS));
        }
        f11 f11VarA1 = bx0Var.a0(".block-main");
        xv1.e(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = f11VarA1.get(i4);
            int i5 = i4 + 1;
            c11 c11Var = (c11) obj2;
            c11 c11VarB7 = c11Var.b0(".block-title .left-ma");
            String strD6 = c11VarB7 != null ? c11VarB7.d0() : null;
            if (strD6 == null) {
                strD6 = "";
            }
            f11 f11VarA2 = c11Var.a0(".mov");
            ArrayList arrayListU = t00.u(f11VarA2, str7);
            int size3 = f11VarA2.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = f11VarA2.get(i6);
                int i7 = i6 + 1;
                f11 f11Var = f11VarA1;
                c11 c11Var2 = (c11) obj3;
                c11 c11VarB8 = c11Var2.b0("a.mov-t");
                if (c11VarB8 == null) {
                    str = str7;
                    item = null;
                } else {
                    String strH4 = c11VarB8.h("href");
                    xv1.c(strH4);
                    String strH1 = c24.h0(strH4, "/");
                    String strI1 = c24.i0(strH1, ".html", strH1);
                    FrenchAnimeProvider frenchAnimeProvider = INSTANCE;
                    c11 c11VarB9 = c11Var2.b0(".block-sai");
                    if (c11VarB9 == null || (strD0 = c11VarB9.d0()) == null) {
                        str = str7;
                        c11 c11VarB10 = c11Var2.b0(".nbloc1");
                        if (c11VarB10 != null) {
                            strD0 = c11VarB10.d0();
                        } else {
                            str2 = null;
                        }
                        zIsFrench = frenchAnimeProvider.isFrench(str2);
                        if (c24.w(strD6, "FILMS", true)) {
                            String strD7 = c11VarB8.d0();
                            xv1.e(strD7, "text(...)");
                            strD1 = frenchAnimeProvider.toTitle(strD7, zIsFrench);
                        } else {
                            strD1 = c11VarB8.d0();
                        }
                        str3 = strD1;
                        c11VarB0 = c11Var2.b0(".mov-i img");
                        if (c11VarB0 != null || (strH = c11VarB0.h("src")) == null || (url = frenchAnimeProvider.toUrl(strH)) == null) {
                            str4 = "";
                        } else {
                            str4 = url;
                        }
                        if (c11Var2.b0(".block-ep") != null) {
                            c11VarB1 = c11Var2.b0(".block-sai");
                            if (c11VarB1 != null) {
                                strD2 = c11VarB1.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                strD2 = "";
                            }
                            str5 = (String) ic0.W(1, c24.a0(strD2, new String[]{" "}, 0, 6));
                            if (str5 != null || (numK2 = j24.k(str5)) == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = numK2.intValue();
                            }
                            c11VarB2 = c11Var2.b0(".block-ep");
                            if (c11VarB2 != null) {
                                strD3 = c11VarB2.d0();
                            } else {
                                strD3 = null;
                            }
                            if (strD3 == null) {
                                strD3 = "";
                            }
                            List listA0 = c24.a0(strD3, new String[]{" "}, 0, 6);
                            listIterator = listA0.listIterator(listA0.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (j24.k((String) objPrevious) == null);
                            str6 = (String) objPrevious;
                            if (str6 != null || (numK = j24.k(str6)) == null) {
                                iIntValue2 = 0;
                            } else {
                                iIntValue2 = numK.intValue();
                            }
                            xv1.c(str3);
                            if (iIntValue > 0 || iIntValue2 <= 0) {
                                listP = j21.R;
                            } else {
                                listP = v66.p(new Season("", iIntValue, null, null, null, v66.p(new Episode("", iIntValue2, null, null, null, null, null, null, 252, null)), 28, null));
                            }
                            movie = new TvShow(strI1, str3, null, null, null, null, null, null, str4, null, null, null, listP, null, null, null, null, false, 257788, null);
                        } else {
                            xv1.c(str3);
                            movie = new Movie(strI1, str3, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, false, 130812, null);
                        }
                        item = movie;
                    } else {
                        str = str7;
                    }
                    str2 = strD0;
                    zIsFrench = frenchAnimeProvider.isFrench(str2);
                    if (c24.w(strD6, "FILMS", true)) {
                        String strD8 = c11VarB8.d0();
                        xv1.e(strD8, "text(...)");
                        strD1 = frenchAnimeProvider.toTitle(strD8, zIsFrench);
                    } else {
                        strD1 = c11VarB8.d0();
                    }
                    str3 = strD1;
                    c11VarB0 = c11Var2.b0(".mov-i img");
                    if (c11VarB0 != null) {
                        str4 = "";
                    } else {
                        str4 = "";
                    }
                    if (c11Var2.b0(".block-ep") != null) {
                        c11VarB1 = c11Var2.b0(".block-sai");
                        if (c11VarB1 != null) {
                            strD2 = c11VarB1.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            strD2 = "";
                        }
                        str5 = (String) ic0.W(1, c24.a0(strD2, new String[]{" "}, 0, 6));
                        if (str5 != null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = 0;
                        }
                        c11VarB2 = c11Var2.b0(".block-ep");
                        if (c11VarB2 != null) {
                            strD3 = c11VarB2.d0();
                        } else {
                            strD3 = null;
                        }
                        if (strD3 == null) {
                            strD3 = "";
                        }
                        List listA1 = c24.a0(strD3, new String[]{" "}, 0, 6);
                        listIterator = listA1.listIterator(listA1.size());
                        do {
                            if (listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (j24.k((String) objPrevious) == null);
                        str6 = (String) objPrevious;
                        if (str6 != null) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = 0;
                        }
                        xv1.c(str3);
                        if (iIntValue > 0) {
                            listP = j21.R;
                        } else {
                            listP = j21.R;
                        }
                        movie = new TvShow(strI1, str3, null, null, null, null, null, null, str4, null, null, null, listP, null, null, null, null, false, 257788, null);
                    } else {
                        xv1.c(str3);
                        movie = new Movie(strI1, str3, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, false, 130812, null);
                    }
                    item = movie;
                }
                if (item != null) {
                    arrayListU.add(item);
                }
                size2 = size2;
                f11VarA1 = f11Var;
                str7 = str;
                i6 = i7;
                i5 = i5;
            }
            f11 f11Var2 = f11VarA1;
            int i8 = size2;
            String str9 = str7;
            int i9 = i5;
            if (arrayListU.isEmpty()) {
                arrayListU = null;
            }
            if (arrayListU != null) {
                arrayList.add(new Category(strD6, arrayListU));
            }
            size2 = i8;
            f11VarA1 = f11Var2;
            str7 = str9;
            i4 = i9;
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/templates/franime/images/favicon3.png");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C02271 c02271;
        FrenchAnimeProvider frenchAnimeProvider;
        String title;
        Object obj;
        Object obj2;
        Object obj3;
        String str2;
        List list;
        Object obj4;
        Object obj5;
        c11 c11VarB0;
        c11 c11VarB1;
        c11 c11VarB2;
        c11 c11VarB3;
        f11 f11VarA0;
        String strH;
        c11 c11VarB4;
        String strD0;
        c11 c11VarB5;
        c11 c11VarB6;
        String strD1;
        c11 c11VarB7;
        String strD2;
        String str3 = str;
        if (qj0Var instanceof C02271) {
            c02271 = (C02271) qj0Var;
            int i = c02271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02271.label = i - Integer.MIN_VALUE;
            } else {
                c02271 = new C02271(qj0Var);
            }
        } else {
            c02271 = new C02271(qj0Var);
        }
        Object movie = c02271.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02271.label;
        if (i2 == 0) {
            o56.d(movie);
            FrenchAnimeService frenchAnimeService = service;
            c02271.L$0 = this;
            c02271.L$1 = str3;
            c02271.label = 1;
            movie = frenchAnimeService.getMovie(str3, c02271);
            if (movie == tk0Var) {
                return tk0Var;
            }
            frenchAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c02271.L$1;
            frenchAnimeProvider = (FrenchAnimeProvider) c02271.L$0;
            o56.d(movie);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) movie;
        c11 c11VarB8 = bx0Var.b0("ul.mov-list li:contains(Version) .mov-desc span");
        boolean zIsFrench = frenchAnimeProvider.isFrench(c11VarB8 != null ? c11VarB8.d0() : null);
        c11 c11VarB9 = bx0Var.b0("header.full-title h1");
        if (c11VarB9 == null || (strD2 = c11VarB9.d0()) == null || (title = frenchAnimeProvider.toTitle(strD2, zIsFrench)) == null) {
            title = "";
        }
        c11 c11VarB10 = bx0Var.b0("span[itemprop='description']");
        String strD3 = c11VarB10 != null ? c11VarB10.d0() : null;
        String str5 = strD3 == null ? "" : strD3;
        f11 f11VarA1 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA1, "select(...)");
        int size = f11VarA1.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA1.get(i3);
            i3++;
            c11VarB7 = ((c11) obj).b0("div.mov-label");
        } while (!xv1.a(c11VarB7 != null ? c11VarB7.d0() : null, "Date de sortie:"));
        c11 c11Var = (c11) obj;
        String strI0 = (c11Var == null || (c11VarB6 = c11Var.b0("div.mov-desc")) == null || (strD1 = c11VarB6.d0()) == null) ? null : c24.i0(strD1, " to", strD1);
        f11 f11VarA2 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA2, "select(...)");
        int size2 = f11VarA2.size();
        int i4 = 0;
        do {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = f11VarA2.get(i4);
            i4++;
            c11VarB5 = ((c11) obj2).b0("div.mov-label");
        } while (!xv1.a(c11VarB5 != null ? c11VarB5.d0() : null, "Durée:"));
        c11 c11Var2 = (c11) obj2;
        Integer numExtractRuntime = (c11Var2 == null || (c11VarB4 = c11Var2.b0("div.mov-desc")) == null || (strD0 = c11VarB4.d0()) == null) ? null : frenchAnimeProvider.extractRuntime(strD0);
        c11 c11VarB11 = bx0Var.b0("div.mov-img img[itemprop='thumbnailUrl']");
        String url = (c11VarB11 == null || (strH = c11VarB11.h("src")) == null) ? null : frenchAnimeProvider.toUrl(strH);
        f11 f11VarA3 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA3, "select(...)");
        int size3 = f11VarA3.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = f11VarA3.get(i5);
            i5++;
            c11 c11VarB12 = ((c11) obj3).b0("div.mov-label");
            f11 f11Var = f11VarA3;
            if (xv1.a(c11VarB12 != null ? c11VarB12.d0() : null, "GENRE:")) {
                break;
            }
            f11VarA3 = f11Var;
        }
        c11 c11Var3 = (c11) obj3;
        if (c11Var3 == null || (f11VarA0 = c11Var3.a0("span[itemprop='genre'] a")) == null) {
            str2 = title;
            list = j21.R;
        } else {
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size4 = f11VarA0.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = f11VarA0.get(i6);
                i6++;
                c11 c11Var4 = (c11) obj6;
                f11 f11Var2 = f11VarA0;
                String strH2 = c11Var4.h("href");
                xv1.e(strH2, "attr(...)");
                String strF0 = c24.f0(strH2, "/genre/", strH2);
                String strI1 = c24.i0(strF0, "/", strF0);
                String strD4 = c11Var4.d0();
                xv1.e(strD4, "text(...)");
                arrayList.add(new Genre(strI1, strD4, null, 4, null));
                f11VarA0 = f11Var2;
                title = title;
            }
            str2 = title;
            list = arrayList;
        }
        List list2 = list;
        f11 f11VarA4 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA4, "select(...)");
        int size5 = f11VarA4.size();
        int i7 = 0;
        do {
            if (i7 >= size5) {
                obj4 = null;
                break;
            }
            obj4 = f11VarA4.get(i7);
            i7++;
            c11VarB3 = ((c11) obj4).b0("div.mov-label");
        } while (!xv1.a(c11VarB3 != null ? c11VarB3.d0() : null, "RÉALISATEUR:"));
        c11 c11Var5 = (c11) obj4;
        List<People> people = frenchAnimeProvider.toPeople((c11Var5 == null || (c11VarB2 = c11Var5.b0("div.mov-desc span[itemprop='name']")) == null) ? null : c11VarB2.d0());
        f11 f11VarA5 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA5, "select(...)");
        int size6 = f11VarA5.size();
        int i8 = 0;
        do {
            if (i8 >= size6) {
                obj5 = null;
                break;
            }
            obj5 = f11VarA5.get(i8);
            i8++;
            c11VarB1 = ((c11) obj5).b0("div.mov-label");
        } while (!xv1.a(c11VarB1 != null ? c11VarB1.d0() : null, "ACTEURS:"));
        c11 c11Var6 = (c11) obj5;
        return new Movie(str4, str2, str5, strI0, numExtractRuntime, null, null, null, url, null, null, null, list2, people, frenchAnimeProvider.toPeople((c11Var6 == null || (c11VarB0 = c11Var6.b0("div.mov-desc span[itemprop='name']")) == null) ? null : c11VarB0.d0()), null, false, 102112, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C02281 c02281;
        String strH;
        if (qj0Var instanceof C02281) {
            c02281 = (C02281) qj0Var;
            int i2 = c02281.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02281.label = i2 - Integer.MIN_VALUE;
            } else {
                c02281 = new C02281(qj0Var);
            }
        } else {
            c02281 = new C02281(qj0Var);
        }
        Object movies = c02281.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02281.label;
        try {
            if (i3 == 0) {
                o56.d(movies);
                FrenchAnimeService frenchAnimeService = service;
                c02281.label = 1;
                movies = frenchAnimeService.getMovies(i, c02281);
                if (movies == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(movies);
            }
            f11 f11VarA0 = ((bx0) movies).a0("div.mov.clearfix");
            ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("a.mov-t");
                Object movie = null;
                if (c11VarB0 != null) {
                    String strH2 = c11VarB0.h("href");
                    FrenchAnimeProvider frenchAnimeProvider = INSTANCE;
                    c11 c11VarB1 = c11Var.b0(".nbloc1");
                    boolean zIsFrench = frenchAnimeProvider.isFrench(c11VarB1 != null ? c11VarB1.d0() : null);
                    xv1.c(strH2);
                    String strH0 = c24.h0(strH2, "/");
                    String strI0 = c24.i0(strH0, ".html", strH0);
                    String strD0 = c11VarB0.d0();
                    xv1.e(strD0, "text(...)");
                    String title = frenchAnimeProvider.toTitle(strD0, zIsFrench);
                    c11 c11VarB2 = c11Var.b0(".mov-i img");
                    if (c11VarB2 != null && (strH = c11VarB2.h("src")) != null) {
                        movie = frenchAnimeProvider.toUrl(strH);
                    }
                    movie = new Movie(strI0, title, null, null, null, null, null, null, movie, null, null, null, null, null, null, null, false, 130812, null);
                }
                if (movie != null) {
                    arrayListU.add(movie);
                }
            }
            return arrayListU;
        } catch (sp1 e) {
            if (e.R == 404) {
                return j21.R;
            }
            throw e;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C02291 c02291;
        String str2;
        FrenchAnimeProvider frenchAnimeProvider;
        String strD0;
        String strH;
        if (qj0Var instanceof C02291) {
            c02291 = (C02291) qj0Var;
            int i2 = c02291.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02291.label = i2 - Integer.MIN_VALUE;
            } else {
                c02291 = new C02291(qj0Var);
            }
        } else {
            c02291 = new C02291(qj0Var);
        }
        C02291 c02292 = c02291;
        Object people$default = c02292.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02292.label;
        if (i3 == 0) {
            o56.d(people$default);
            if (i > 1 && !hasMore) {
                return new People(str, str, null, null, null, null, null, null, 252, null);
            }
            FrenchAnimeService frenchAnimeService = service;
            int i4 = i > 1 ? ((i - 1) * 10) + 1 : -1;
            c02292.L$0 = this;
            c02292.L$1 = str;
            c02292.label = 1;
            people$default = FrenchAnimeService.DefaultImpls.getPeople$default(frenchAnimeService, null, null, str, i, i4, 0, c02292, 35, null);
            if (people$default == tk0Var) {
                return tk0Var;
            }
            str2 = str;
            frenchAnimeProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c02292.L$1;
            frenchAnimeProvider = (FrenchAnimeProvider) c02292.L$0;
            o56.d(people$default);
            str2 = str3;
        }
        bx0 bx0Var = (bx0) people$default;
        c11 c11VarB0 = bx0Var.b0("div.berrors");
        if (c11VarB0 != null) {
            frenchAnimeProvider.checkHasMore(c11VarB0);
        }
        f11 f11VarA0 = bx0Var.a0("div.mov");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj;
            c11 c11VarB1 = c11Var.b0("a.mov-t");
            Object tvShow = null;
            if (c11VarB1 != null) {
                String strH2 = c11VarB1.h("href");
                xv1.c(strH2);
                String strH0 = c24.h0(strH2, "/");
                String strI0 = c24.i0(strH0, ".html", strH0);
                FrenchAnimeProvider frenchAnimeProvider2 = INSTANCE;
                c11 c11VarB2 = c11Var.b0(".block-sai");
                if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                    c11 c11VarB3 = c11Var.b0(".nbloc1");
                    strD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                }
                boolean zIsFrench = frenchAnimeProvider2.isFrench(strD0);
                String strD1 = c11VarB1.d0();
                xv1.e(strD1, "text(...)");
                String title = frenchAnimeProvider2.toTitle(strD1, zIsFrench);
                c11 c11VarB4 = c11Var.b0(".mov-i img");
                if (c11VarB4 != null && (strH = c11VarB4.h("src")) != null) {
                    tvShow = frenchAnimeProvider2.toUrl(strH);
                }
                String str4 = tvShow;
                tvShow = c11Var.b0(".block-ep") != null ? new TvShow(strI0, title, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, null, false, 261884, null) : new Movie(strI0, title, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, false, 130812, null);
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
        }
        return new People(str2, str2, null, null, null, null, null, arrayListU, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C02301 c02301;
        String strL0;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2 = str;
        Video.Type type2 = type;
        if (qj0Var instanceof C02301) {
            c02301 = (C02301) qj0Var;
            int i = c02301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02301.label = i - Integer.MIN_VALUE;
            } else {
                c02301 = new C02301(qj0Var);
            }
        } else {
            c02301 = new C02301(qj0Var);
        }
        Object tvShow = c02301.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02301.label;
        if (i2 == 0) {
            o56.d(tvShow);
            if (type2 instanceof Video.Type.Movie) {
                strL0 = str2;
            } else {
                if (!(type2 instanceof Video.Type.Episode)) {
                    throw new ke0();
                }
                strL0 = c24.l0(str2, "_");
            }
            FrenchAnimeService frenchAnimeService = service;
            c02301.L$0 = str2;
            c02301.L$1 = type2;
            c02301.label = 1;
            tvShow = frenchAnimeService.getTvShow(strL0, c02301);
            if (tvShow == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Video.Type type3 = (Video.Type) c02301.L$1;
            String str3 = (String) c02301.L$0;
            o56.d(tvShow);
            type2 = type3;
            str2 = str3;
        }
        c11 c11VarB0 = ((bx0) tvShow).b0("div.eps");
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        if (strD0 != null) {
            List listA0 = c24.a0(strD0, new String[]{" "}, 0, 6);
            String strH0 = c24.h0(str2, "_");
            Iterator it = listA0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList = null;
                    break;
                }
                List listA1 = c24.a0((String) it.next(), new String[]{"!"}, 0, 6);
                if (listA1.size() == 2 && (xv1.a(listA1.get(0), strH0) || (type2 instanceof Video.Type.Movie))) {
                    List listA2 = c24.a0((CharSequence) listA1.get(1), new String[]{","}, 0, 6);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listA2) {
                        String str4 = (String) obj;
                        if (str4.length() > 0 && k24.u(str4, "http", false)) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList2 = new ArrayList(kc0.B(arrayList3, 10));
                    int size = arrayList3.size();
                    int i3 = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            jc0.A();
                            throw null;
                        }
                        String str5 = (String) obj2;
                        arrayList2.add(new Video.Server(String.valueOf(i3), INSTANCE.extractUrlDomain(str5), str5));
                        i3 = i5;
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    arrayList = arrayList2;
                    break;
                }
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02311 c02311;
        FrenchAnimeProvider frenchAnimeProvider;
        String title;
        Object obj;
        Object obj2;
        Object obj3;
        ?? arrayList;
        Object obj4;
        Object obj5;
        c11 c11VarB0;
        c11 c11VarB1;
        c11 c11VarB2;
        c11 c11VarB3;
        f11 f11VarA0;
        c11 c11VarB4;
        String strH;
        c11 c11VarB5;
        String strD0;
        c11 c11VarB6;
        c11 c11VarB7;
        String strD1;
        c11 c11VarB8;
        String strD2;
        String str2 = str;
        if (qj0Var instanceof C02311) {
            c02311 = (C02311) qj0Var;
            int i = c02311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02311.label = i - Integer.MIN_VALUE;
            } else {
                c02311 = new C02311(qj0Var);
            }
        } else {
            c02311 = new C02311(qj0Var);
        }
        Object tvShow = c02311.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02311.label;
        if (i2 == 0) {
            o56.d(tvShow);
            FrenchAnimeService frenchAnimeService = service;
            c02311.L$0 = this;
            c02311.L$1 = str2;
            c02311.label = 1;
            tvShow = frenchAnimeService.getTvShow(str2, c02311);
            if (tvShow == tk0Var) {
                return tk0Var;
            }
            frenchAnimeProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02311.L$1;
            frenchAnimeProvider = (FrenchAnimeProvider) c02311.L$0;
            o56.d(tvShow);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) tvShow;
        c11 c11VarB9 = bx0Var.b0("ul.mov-list li:contains(Version) .mov-desc span");
        boolean zIsFrench = frenchAnimeProvider.isFrench(c11VarB9 != null ? c11VarB9.d0() : null);
        c11 c11VarB10 = bx0Var.b0("h1[itemprop=name]");
        if (c11VarB10 == null || (strD2 = c11VarB10.d0()) == null || (title = frenchAnimeProvider.toTitle(strD2, zIsFrench)) == null) {
            title = "";
        }
        c11 c11VarB11 = bx0Var.b0("span[itemprop=description]");
        String strD3 = c11VarB11 != null ? c11VarB11.d0() : null;
        f11 f11VarA1 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA1, "select(...)");
        int size = f11VarA1.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA1.get(i3);
            i3++;
            c11VarB8 = ((c11) obj).b0("div.mov-label");
        } while (!xv1.a(c11VarB8 != null ? c11VarB8.d0() : null, "Date de sortie:"));
        c11 c11Var = (c11) obj;
        String strI0 = (c11Var == null || (c11VarB7 = c11Var.b0("div.mov-desc")) == null || (strD1 = c11VarB7.d0()) == null) ? null : c24.i0(strD1, " to", strD1);
        f11 f11VarA2 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA2, "select(...)");
        int size2 = f11VarA2.size();
        int i4 = 0;
        do {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = f11VarA2.get(i4);
            i4++;
            c11VarB6 = ((c11) obj2).b0("div.mov-label");
        } while (!xv1.a(c11VarB6 != null ? c11VarB6.d0() : null, "Durée:"));
        c11 c11Var2 = (c11) obj2;
        Integer numExtractRuntime = (c11Var2 == null || (c11VarB5 = c11Var2.b0("div.mov-desc")) == null || (strD0 = c11VarB5.d0()) == null) ? null : frenchAnimeProvider.extractRuntime(strD0);
        c11 c11VarB12 = bx0Var.b0("div.mov-img img[itemprop=thumbnailUrl]");
        String url = (c11VarB12 == null || (strH = c11VarB12.h("src")) == null) ? null : frenchAnimeProvider.toUrl(strH);
        String str4 = title;
        List listP = v66.p(new Season(str3, 0, "Episodes", null, null, null, 56, null));
        f11 f11VarA3 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA3, "select(...)");
        int size3 = f11VarA3.size();
        int i5 = 0;
        do {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = f11VarA3.get(i5);
            i5++;
            c11VarB4 = ((c11) obj3).b0("div.mov-label");
        } while (!xv1.a(c11VarB4 != null ? c11VarB4.d0() : null, "GENRE:"));
        c11 c11Var3 = (c11) obj3;
        if (c11Var3 == null || (f11VarA0 = c11Var3.a0("span[itemprop='genre'] a")) == null) {
            arrayList = j21.R;
        } else {
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size4 = f11VarA0.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = f11VarA0.get(i6);
                i6++;
                c11 c11Var4 = (c11) obj6;
                String strH2 = c11Var4.h("href");
                xv1.e(strH2, "attr(...)");
                String strF0 = c24.f0(strH2, "/genre/", strH2);
                String strI1 = c24.i0(strF0, "/", strF0);
                String strD4 = c11Var4.d0();
                xv1.e(strD4, "text(...)");
                arrayList.add(new Genre(strI1, strD4, null, 4, null));
            }
        }
        ?? r19 = arrayList;
        f11 f11VarA4 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA4, "select(...)");
        int size5 = f11VarA4.size();
        int i7 = 0;
        do {
            if (i7 >= size5) {
                obj4 = null;
                break;
            }
            obj4 = f11VarA4.get(i7);
            i7++;
            c11VarB3 = ((c11) obj4).b0("div.mov-label");
        } while (!xv1.a(c11VarB3 != null ? c11VarB3.d0() : null, "RÉALISATEUR:"));
        c11 c11Var5 = (c11) obj4;
        List<People> people = frenchAnimeProvider.toPeople((c11Var5 == null || (c11VarB2 = c11Var5.b0("div.mov-desc span[itemprop='name']")) == null) ? null : c11VarB2.d0());
        f11 f11VarA5 = bx0Var.a0("ul.mov-list li");
        xv1.e(f11VarA5, "select(...)");
        int size6 = f11VarA5.size();
        int i8 = 0;
        do {
            if (i8 >= size6) {
                obj5 = null;
                break;
            }
            obj5 = f11VarA5.get(i8);
            i8++;
            c11VarB1 = ((c11) obj5).b0("div.mov-label");
        } while (!xv1.a(c11VarB1 != null ? c11VarB1.d0() : null, "ACTEURS:"));
        c11 c11Var6 = (c11) obj5;
        return new TvShow(str3, str4, strD3, strI0, numExtractRuntime, null, null, null, url, null, null, null, listP, r19, people, frenchAnimeProvider.toPeople((c11Var6 == null || (c11VarB0 = c11Var6.b0("div.mov-desc span[itemprop='name']")) == null) ? null : c11VarB0.d0()), null, false, 200416, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        return l46.g(jw0.b, new AnonymousClass2(i, null), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        C02321 c02321;
        if (qj0Var instanceof C02321) {
            c02321 = (C02321) qj0Var;
            int i = c02321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02321.label = i - Integer.MIN_VALUE;
            } else {
                c02321 = new C02321(qj0Var);
            }
        } else {
            c02321 = new C02321(qj0Var);
        }
        C02321 c02322 = c02321;
        Object objExtract$default = c02322.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02322.label;
        if (i2 == 0) {
            o56.d(objExtract$default);
            Extractor.Companion companion = Extractor.Companion;
            String src = server.getSrc();
            c02322.label = 1;
            objExtract$default = Extractor.Companion.extract$default(companion, src, null, c02322, 2, null);
            if (objExtract$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objExtract$default);
        }
        return (Video) objExtract$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.ProviderConfigUrl
    public Object onChangeUrl(boolean z, qj0<? super String> qj0Var) {
        C02331 c02331;
        FrenchAnimeProvider frenchAnimeProvider;
        go2 go2Var;
        if (qj0Var instanceof C02331) {
            c02331 = (C02331) qj0Var;
            int i = c02331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02331.label = i - Integer.MIN_VALUE;
            } else {
                c02331 = new C02331(qj0Var);
            }
        } else {
            c02331 = new C02331(qj0Var);
        }
        Object obj = c02331.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02331.label;
        if (i2 == 0) {
            o56.d(obj);
            go2 changeUrlMutex2 = getChangeUrlMutex();
            c02331.L$0 = this;
            c02331.L$1 = changeUrlMutex2;
            c02331.label = 1;
            jo2 jo2Var = (jo2) changeUrlMutex2;
            if (jo2Var.d(c02331) == tk0Var) {
                return tk0Var;
            }
            frenchAnimeProvider = this;
            go2Var = jo2Var;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            go2Var = (go2) c02331.L$1;
            frenchAnimeProvider = (FrenchAnimeProvider) c02331.L$0;
            o56.d(obj);
        }
        try {
            service = FrenchAnimeService.Companion.build();
            return frenchAnimeProvider.getBaseUrl();
        } finally {
            ((jo2) go2Var).e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1 == r11) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r37, int r38, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r39) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.FrenchAnimeProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
