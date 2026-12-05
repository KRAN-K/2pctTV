package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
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
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.df1;
import defpackage.dj1;
import defpackage.dz;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MStreamProvider implements Provider {
    private static final String DEFAULT_DOMAIN = "moflix-stream.xyz";
    public static final MStreamProvider INSTANCE = new MStreamProvider();
    private static final String LEGACY_URL;
    private static final String language;
    private static final String name;
    private static volatile MStreamService service;
    private static volatile String serviceBaseUrl;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface MStreamService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            private final ut2 getOkHttpClient() {
                dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                tt2VarA.k = dzVar;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.MStreamProvider$MStreamService$Companion$getOkHttpClient$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("Referer", MStreamProvider.INSTANCE.currentBaseUrl());
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            public final MStreamService build(String str) {
                xv1.f(str, "baseUrl");
                ut2 okHttpClient = getOkHttpClient();
                r74 r74Var = new r74(21);
                r74Var.D(okHttpClient);
                r74Var.w(str);
                r74Var.p(dj1.a());
                Object objB = r74Var.z().b(MStreamService.class);
                xv1.e(objB, "create(...)");
                return (MStreamService) objB;
            }
        }

        @mg1("/api/v1/channel/{channelId}")
        Object getChannel(@tx2("channelId") String str, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/channel/{channelId}?returnContentOnly=true")
        Object getChannelWithPage(@tx2("channelId") String str, @me3(TMDb3.Params.Key.PAGE) String str2, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/titles/{titleId}/seasons/{seasonNumber}/episodes/{episodeNumber}?loader=episodePage")
        Object getEpisodeStreams(@tx2("titleId") String str, @tx2("seasonNumber") String str2, @tx2("episodeNumber") String str3, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/titles/{titleId}/seasons/{seasonNumber}/episodes?perPage=999&orderBy=episode_number&orderDir=asc")
        Object getEpisodes(@tx2("titleId") String str, @tx2("seasonNumber") String str2, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/channel/genre?channelType=channel&loader=channelPage")
        Object getGenre(@me3("restriction") String str, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/people/{personId}?loader=personPage")
        Object getPerson(@tx2("personId") String str, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/search/{searchText}?loader=searchPage")
        Object getSearch(@tx2("searchText") String str, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/watch/{watchId}")
        Object getStreams(@tx2("watchId") String str, qj0<? super wl3> qj0Var);

        @mg1("/api/v1/titles/{titleId}")
        Object getTitle(@tx2("titleId") String str, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {282}, m = "getEpisodesBySeason")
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
            return MStreamProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {297}, m = "getGenre")
    public static final class C03131 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03131(qj0<? super C03131> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {188}, m = "getHome")
    public static final class C03141 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03141(qj0<? super C03141> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {268}, m = "getMovie")
    public static final class C03151 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03151(qj0<? super C03151> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {252}, m = "getMovies")
    public static final class C03161 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03161(qj0<? super C03161> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {310}, m = "getPeople")
    public static final class C03171 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03171(qj0<? super C03171> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {336, 362}, m = "getServers")
    public static final class C03181 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03181(qj0<? super C03181> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {274}, m = "getTvShow")
    public static final class C03191 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03191(qj0<? super C03191> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {260}, m = "getTvShows")
    public static final class C03201 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03201(qj0<? super C03201> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MStreamProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MStreamProvider", f = "MStreamProvider.kt", l = {239}, m = "search")
    public static final class C03211 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03211(qj0<? super C03211> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamProvider.this.search(null, 0, this);
        }
    }

    static {
        byte[] bArrDecode = Base64.decode("aHR0cHM6Ly9tb2ZsaXg=", 2);
        xv1.e(bArrDecode, "decode(...)");
        Charset charset = u80.a;
        String str = new String(bArrDecode, charset);
        byte[] bArrDecode2 = Base64.decode("LXN0cmVhbS54eXo=", 2);
        xv1.e(bArrDecode2, "decode(...)");
        LEGACY_URL = str.concat(new String(bArrDecode2, charset));
        byte[] bArrDecode3 = Base64.decode("TW9mbGl4", 2);
        xv1.e(bArrDecode3, "decode(...)");
        String str2 = new String(bArrDecode3, charset);
        byte[] bArrDecode4 = Base64.decode("LXN0cmVhbQ==", 2);
        xv1.e(bArrDecode4, "decode(...)");
        name = str2.concat(new String(bArrDecode4, charset));
        language = TranslateLanguage.GERMAN;
    }

    private MStreamProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String currentBaseUrl() {
        return cd2.p("https://", c24.s0(c24.S(c24.S(currentDomain(), "https://"), "http://"), '/'), "/");
    }

    private final String currentDomain() {
        String string = c24.p0(UserPreferences.INSTANCE.getMoflixDomain()).toString();
        return c24.J(string) ? DEFAULT_DOMAIN : string;
    }

    private final MStreamService getService() {
        String strCurrentBaseUrl = currentBaseUrl();
        MStreamService mStreamService = service;
        if (mStreamService != null && xv1.a(serviceBaseUrl, strCurrentBaseUrl)) {
            return mStreamService;
        }
        synchronized (this) {
            MStreamService mStreamService2 = service;
            if (mStreamService2 != null && xv1.a(serviceBaseUrl, strCurrentBaseUrl)) {
                return mStreamService2;
            }
            MStreamService mStreamServiceBuild = MStreamService.Companion.build(strCurrentBaseUrl);
            service = mStreamServiceBuild;
            serviceBaseUrl = strCurrentBaseUrl;
            return mStreamServiceBuild;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return currentBaseUrl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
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
        Object episodes = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(episodes);
            String str2 = (String) c24.a0(str, new String[]{"_"}, 0, 6).get(0);
            String str3 = (String) c24.a0(str, new String[]{"_"}, 0, 6).get(1);
            MStreamService service2 = getService();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            episodes = service2.getEpisodes(str2, str3, anonymousClass1);
            if (episodes == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(episodes);
        }
        rw1 rw1VarH = new tw1(((wl3) episodes).q()).i("pagination").h("data");
        ArrayList arrayList = new ArrayList();
        int size = rw1VarH.R.size();
        for (int i3 = 0; i3 < size; i3++) {
            tw1 tw1Var = (tw1) rw1VarH.get(i3);
            arrayList.add(new Episode(tw1Var.k("title_id") + "_" + new Integer(tw1Var.g("season_number")) + "_" + new Integer(tw1Var.g("episode_number")), tw1Var.g("episode_number"), tw1Var.k("name"), null, tw1Var.k("poster"), null, null, null, 232, null));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [j21] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03131 c03131;
        ?? arrayList;
        if (qj0Var instanceof C03131) {
            c03131 = (C03131) qj0Var;
            int i2 = c03131.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03131.label = i2 - Integer.MIN_VALUE;
            } else {
                c03131 = new C03131(qj0Var);
            }
        } else {
            c03131 = new C03131(qj0Var);
        }
        Object genre = c03131.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03131.label;
        if (i3 == 0) {
            o56.d(genre);
            MStreamService service2 = getService();
            c03131.L$0 = this;
            c03131.L$1 = str;
            c03131.I$0 = i;
            c03131.label = 1;
            genre = service2.getGenre(str, c03131);
            if (genre == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c03131.I$0;
            str = (String) c03131.L$1;
            o56.d(genre);
        }
        tw1 tw1Var = new tw1(((wl3) genre).q());
        rw1 rw1VarH = tw1Var.i("channel").i("content").h("data");
        String strK = tw1Var.i("channel").i("restriction").k("display_name");
        if (i == 1) {
            arrayList = new ArrayList();
            int size = rw1VarH.R.size();
            for (int i4 = 0; i4 < size; i4++) {
                tw1 tw1Var2 = (tw1) rw1VarH.get(i4);
                arrayList.add(tw1Var2.p("is_series", false) ? INSTANCE.getTvShowObj(tw1Var2) : INSTANCE.getMovieObj(tw1Var2, true));
            }
        } else {
            arrayList = j21.R;
        }
        return new Genre(str, strK, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v8, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03141 c03141;
        ?? arrayList;
        rw1 rw1VarS;
        if (qj0Var instanceof C03141) {
            c03141 = (C03141) qj0Var;
            int i = c03141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03141.label = i - Integer.MIN_VALUE;
            } else {
                c03141 = new C03141(qj0Var);
            }
        } else {
            c03141 = new C03141(qj0Var);
        }
        Object channel = c03141.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03141.label;
        if (i2 == 0) {
            o56.d(channel);
            MStreamService service2 = getService();
            c03141.L$0 = this;
            c03141.label = 1;
            channel = service2.getChannel("350", c03141);
            if (channel == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(channel);
        }
        rw1 rw1VarH = new tw1(((wl3) channel).q()).i("channel").i("content").h("data");
        ArrayList arrayList2 = new ArrayList();
        int size = rw1VarH.R.size();
        for (int i3 = 0; i3 < size; i3++) {
            tw1 tw1Var = (tw1) rw1VarH.get(i3);
            tw1 tw1VarT = tw1Var.t("config");
            Category category = null;
            if (!xv1.a(tw1VarT != null ? tw1VarT.w("contentModel", "") : null, "newsArticle")) {
                String strK = tw1Var.k(TranslateLanguage.INDONESIAN).equals("354") ? "" : tw1Var.k("name");
                tw1 tw1VarT2 = tw1Var.t("content");
                if (tw1VarT2 == null || (rw1VarS = tw1VarT2.s("data")) == null) {
                    arrayList = j21.R;
                } else {
                    arrayList = new ArrayList();
                    int size2 = rw1VarS.R.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        tw1 tw1Var2 = (tw1) rw1VarS.get(i4);
                        arrayList.add(tw1Var2.p("is_series", false) ? INSTANCE.getTvShowObj(tw1Var2) : INSTANCE.getMovieObj(tw1Var2, true));
                    }
                }
                category = new Category(strK, arrayList);
            }
            arrayList2.add(category);
        }
        return ic0.S(arrayList2);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(currentBaseUrl(), "storage/branding_media/b0d168ea-8d1b-4b40-9292-65e9a600d3c6.png");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C03151 c03151;
        MStreamProvider mStreamProvider;
        if (qj0Var instanceof C03151) {
            c03151 = (C03151) qj0Var;
            int i = c03151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03151.label = i - Integer.MIN_VALUE;
            } else {
                c03151 = new C03151(qj0Var);
            }
        } else {
            c03151 = new C03151(qj0Var);
        }
        Object title = c03151.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03151.label;
        if (i2 == 0) {
            o56.d(title);
            String str2 = (String) c24.a0(str, new String[]{"#"}, 0, 6).get(0);
            MStreamService service2 = getService();
            c03151.L$0 = this;
            c03151.label = 1;
            title = service2.getTitle(str2, c03151);
            if (title == tk0Var) {
                return tk0Var;
            }
            mStreamProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mStreamProvider = (MStreamProvider) c03151.L$0;
            o56.d(title);
        }
        return mStreamProvider.getMovieObj(new tw1(((wl3) title).q()), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r3v2, types: [j21, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final Movie getMovieObj(tw1 tw1Var, boolean z) {
        tw1 tw1VarT;
        ?? r21;
        ?? r23;
        tw1 tw1VarT2;
        rw1 rw1VarS;
        tw1 tw1VarT3;
        rw1 rw1VarS2;
        rw1 rw1VarS3;
        String strW;
        String strW2;
        tw1 tw1VarT4;
        if (tw1Var == null || (tw1VarT = tw1Var.t("title")) == null) {
            tw1VarT = tw1Var;
        }
        String strF = sc0.f(tw1VarT != null ? tw1VarT.w(TranslateLanguage.INDONESIAN, "") : null, "#", (tw1VarT == null || (tw1VarT4 = tw1VarT.t("primary_video")) == null) ? null : tw1VarT4.w(TranslateLanguage.INDONESIAN, ""));
        String strW3 = tw1VarT != null ? tw1VarT.w("name", "") : null;
        if (strW3 == null) {
            strW3 = "unknown title";
        }
        String str = strW3;
        String strQ = k24.q(t00.p((tw1VarT == null || (strW2 = tw1VarT.w("poster", "")) == null || c24.w(strW2, "http", false)) ? "" : String.valueOf(currentBaseUrl()), tw1VarT != null ? tw1VarT.w("poster", "") : null), "original", z ? "original" : "w300", false);
        String strP = t00.p((tw1VarT == null || (strW = tw1VarT.w("backdrop", "")) == null || c24.w(strW, "http", false)) ? "" : String.valueOf(currentBaseUrl()), tw1VarT != null ? tw1VarT.w("backdrop", "") : null);
        String strW4 = tw1VarT != null ? tw1VarT.w("description", "") : null;
        String strW5 = tw1VarT != null ? tw1VarT.w(TMDb3.Params.Key.YEAR, "") : null;
        Double dValueOf = tw1VarT != null ? Double.valueOf(tw1VarT.q("rating", Double.NaN)) : null;
        Integer numValueOf = tw1VarT != null ? Integer.valueOf(tw1VarT.r(0, "runtime")) : null;
        ?? arrayList = j21.R;
        if (tw1VarT == null || (rw1VarS3 = tw1VarT.s("genres")) == null) {
            r21 = arrayList;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (int size = rw1VarS3.R.size(); i < size; size = size) {
                tw1 tw1Var2 = (tw1) rw1VarS3.get(i);
                arrayList2.add(new Genre(tw1Var2.k(TranslateLanguage.INDONESIAN), tw1Var2.k("display_name"), arrayList));
                i++;
                rw1VarS3 = rw1VarS3;
            }
            r21 = arrayList2;
        }
        if (tw1Var == null || (tw1VarT3 = tw1Var.t("credits")) == null || (rw1VarS2 = tw1VarT3.s("actors")) == null) {
            r23 = arrayList;
        } else {
            ArrayList arrayList3 = new ArrayList();
            int size2 = rw1VarS2.R.size();
            for (int i2 = 0; i2 < size2; i2++) {
                tw1 tw1Var3 = (tw1) rw1VarS2.get(i2);
                arrayList3.add(new People(tw1Var3.k(TranslateLanguage.INDONESIAN), tw1Var3.k("name"), tw1Var3.k("poster"), null, null, null, null, null, 248, null));
            }
            r23 = arrayList3;
        }
        if (tw1Var != null && (tw1VarT2 = tw1Var.t("credits")) != null && (rw1VarS = tw1VarT2.s("directing")) != null) {
            arrayList = new ArrayList();
            int size3 = rw1VarS.R.size();
            for (int i3 = 0; i3 < size3; i3++) {
                tw1 tw1Var4 = (tw1) rw1VarS.get(i3);
                arrayList.add(new People(tw1Var4.k(TranslateLanguage.INDONESIAN), tw1Var4.k("name"), tw1Var4.k("poster"), null, null, null, null, null, 248, null));
            }
        }
        return new Movie(strF, str, strW4, strW5, numValueOf, null, null, dValueOf, strQ, strP, null, null, r21, arrayList, r23, null, false, 101472, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C03161 c03161;
        if (qj0Var instanceof C03161) {
            c03161 = (C03161) qj0Var;
            int i2 = c03161.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03161.label = i2 - Integer.MIN_VALUE;
            } else {
                c03161 = new C03161(qj0Var);
            }
        } else {
            c03161 = new C03161(qj0Var);
        }
        Object channelWithPage = c03161.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03161.label;
        if (i3 == 0) {
            o56.d(channelWithPage);
            MStreamService service2 = getService();
            String strValueOf = String.valueOf(i);
            c03161.L$0 = this;
            c03161.label = 1;
            channelWithPage = service2.getChannelWithPage("345", strValueOf, c03161);
            if (channelWithPage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(channelWithPage);
        }
        rw1 rw1VarH = new tw1(((wl3) channelWithPage).q()).i("pagination").h("data");
        ArrayList arrayList = new ArrayList();
        int size = rw1VarH.R.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(INSTANCE.getMovieObj((tw1) rw1VarH.get(i4), false));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [j21] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C03171 c03171;
        int i2;
        ?? arrayList;
        if (qj0Var instanceof C03171) {
            c03171 = (C03171) qj0Var;
            int i3 = c03171.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03171.label = i3 - Integer.MIN_VALUE;
            } else {
                c03171 = new C03171(qj0Var);
            }
        } else {
            c03171 = new C03171(qj0Var);
        }
        Object person = c03171.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03171.label;
        if (i4 == 0) {
            o56.d(person);
            MStreamService service2 = getService();
            c03171.L$0 = this;
            c03171.I$0 = i;
            c03171.label = 1;
            person = service2.getPerson(str, c03171);
            if (person == tk0Var) {
                return tk0Var;
            }
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c03171.I$0;
            o56.d(person);
        }
        tw1 tw1Var = new tw1(((wl3) person).q());
        tw1 tw1VarI = tw1Var.i("person");
        rw1 rw1VarH = tw1Var.h("knownFor");
        String strW = tw1VarI.w(TranslateLanguage.INDONESIAN, "");
        xv1.e(strW, "optString(...)");
        String strW2 = tw1VarI.w("name", "");
        xv1.e(strW2, "optString(...)");
        String strW3 = tw1VarI.w("poster", "");
        String strW4 = tw1VarI.w("birth_place", "");
        String strW5 = tw1VarI.w("birth_date", "");
        String strW6 = tw1VarI.w("death_date", "");
        if (i2 == 1) {
            arrayList = new ArrayList();
            int size = rw1VarH.R.size();
            for (int i5 = 0; i5 < size; i5++) {
                tw1 tw1Var2 = (tw1) rw1VarH.get(i5);
                arrayList.add(tw1Var2.p("is_series", false) ? INSTANCE.getTvShowObj(tw1Var2) : INSTANCE.getMovieObj(tw1Var2, true));
            }
        } else {
            arrayList = j21.R;
        }
        return new People(strW, strW2, strW3, null, strW4, strW5, strW6, arrayList, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b3, code lost:
    
        if (r1 == r4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0186, code lost:
    
        if (r1 == r4) goto L67;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r22, com.streamflixreborn.streamflix.models.Video.Type r23, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r24) {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MStreamProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03191 c03191;
        MStreamProvider mStreamProvider;
        if (qj0Var instanceof C03191) {
            c03191 = (C03191) qj0Var;
            int i = c03191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03191.label = i - Integer.MIN_VALUE;
            } else {
                c03191 = new C03191(qj0Var);
            }
        } else {
            c03191 = new C03191(qj0Var);
        }
        Object title = c03191.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03191.label;
        if (i2 == 0) {
            o56.d(title);
            MStreamService service2 = getService();
            c03191.L$0 = this;
            c03191.label = 1;
            title = service2.getTitle(str, c03191);
            if (title == tk0Var) {
                return tk0Var;
            }
            mStreamProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mStreamProvider = (MStreamProvider) c03191.L$0;
            o56.d(title);
        }
        return mStreamProvider.getTvShowObj(new tw1(((wl3) title).q()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r3v2, types: [j21, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final TvShow getTvShowObj(tw1 tw1Var) {
        tw1 tw1VarT;
        String str;
        String str2;
        ?? r11;
        ?? r22;
        ?? r21;
        tw1 tw1VarT2;
        rw1 rw1VarS;
        tw1 tw1VarT3;
        rw1 rw1VarS2;
        tw1 tw1VarT4;
        rw1 rw1VarS3;
        rw1 rw1VarS4;
        String strW;
        String strW2;
        if (tw1Var == null || (tw1VarT = tw1Var.t("title")) == null) {
            tw1VarT = tw1Var;
        }
        String strW3 = tw1VarT != null ? tw1VarT.w(TranslateLanguage.INDONESIAN, "") : null;
        if (strW3 == null) {
            strW3 = "0";
        }
        String str3 = strW3;
        String strW4 = tw1VarT != null ? tw1VarT.w("name", "") : null;
        if (strW4 == null) {
            strW4 = "unknown title";
        }
        String str4 = strW4;
        String strP = t00.p((tw1VarT == null || (strW2 = tw1VarT.w("poster", "")) == null || c24.w(strW2, "http", false)) ? "" : String.valueOf(currentBaseUrl()), tw1VarT != null ? tw1VarT.w("poster", "") : null);
        String strP2 = t00.p((tw1VarT == null || (strW = tw1VarT.w("backdrop", "")) == null || c24.w(strW, "http", false)) ? "" : String.valueOf(currentBaseUrl()), tw1VarT != null ? tw1VarT.w("backdrop", "") : null);
        String strW5 = tw1VarT != null ? tw1VarT.w("description", "") : null;
        String strW6 = tw1VarT != null ? tw1VarT.w(TMDb3.Params.Key.YEAR, "") : null;
        Double dValueOf = tw1VarT != null ? Double.valueOf(tw1VarT.q("rating", Double.NaN)) : null;
        ?? arrayList = j21.R;
        if (tw1VarT == null || (rw1VarS4 = tw1VarT.s("genres")) == null) {
            str = strW6;
            str2 = strW5;
            r11 = arrayList;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = rw1VarS4.R.size();
            int i = 0;
            while (i < size) {
                tw1 tw1Var2 = (tw1) rw1VarS4.get(i);
                arrayList2.add(new Genre(tw1Var2.k(TranslateLanguage.INDONESIAN), tw1Var2.k("display_name"), arrayList));
                i++;
                rw1VarS4 = rw1VarS4;
                strW6 = strW6;
                strW5 = strW5;
            }
            str = strW6;
            str2 = strW5;
            r11 = arrayList2;
        }
        if (tw1Var == null || (tw1VarT4 = tw1Var.t("credits")) == null || (rw1VarS3 = tw1VarT4.s("actors")) == null) {
            r22 = arrayList;
        } else {
            ArrayList arrayList3 = new ArrayList();
            int size2 = rw1VarS3.R.size();
            for (int i2 = 0; i2 < size2; i2++) {
                tw1 tw1Var3 = (tw1) rw1VarS3.get(i2);
                arrayList3.add(new People(tw1Var3.k(TranslateLanguage.INDONESIAN), tw1Var3.k("name"), tw1Var3.k("poster"), null, null, null, null, null, 248, null));
            }
            r22 = arrayList3;
        }
        if (tw1Var == null || (tw1VarT3 = tw1Var.t("credits")) == null || (rw1VarS2 = tw1VarT3.s("directing")) == null) {
            r21 = arrayList;
        } else {
            ArrayList arrayList4 = new ArrayList();
            int size3 = rw1VarS2.R.size();
            for (int i3 = 0; i3 < size3; i3++) {
                tw1 tw1Var4 = (tw1) rw1VarS2.get(i3);
                arrayList4.add(new People(tw1Var4.k(TranslateLanguage.INDONESIAN), tw1Var4.k("name"), tw1Var4.k("poster"), null, null, null, null, null, 248, null));
            }
            r21 = arrayList4;
        }
        if (tw1Var != null && (tw1VarT2 = tw1Var.t("seasons")) != null && (rw1VarS = tw1VarT2.s("data")) != null) {
            arrayList = new ArrayList();
            int size4 = rw1VarS.R.size();
            for (int i4 = 0; i4 < size4; i4++) {
                tw1 tw1Var5 = (tw1) rw1VarS.get(i4);
                arrayList.add(new Season(tw1Var5.k("title_id") + "_" + Integer.valueOf(tw1Var5.g("number")), tw1Var5.g("number"), null, tw1Var5.k("poster"), null, null, 52, null));
            }
        }
        return new TvShow(str3, str4, str2, str, null, null, null, dValueOf, strP, strP2, null, null, arrayList, r11, r21, r22, null, false, 199792, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03201 c03201;
        if (qj0Var instanceof C03201) {
            c03201 = (C03201) qj0Var;
            int i2 = c03201.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03201.label = i2 - Integer.MIN_VALUE;
            } else {
                c03201 = new C03201(qj0Var);
            }
        } else {
            c03201 = new C03201(qj0Var);
        }
        Object channelWithPage = c03201.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03201.label;
        if (i3 == 0) {
            o56.d(channelWithPage);
            MStreamService service2 = getService();
            String strValueOf = String.valueOf(i);
            c03201.L$0 = this;
            c03201.label = 1;
            channelWithPage = service2.getChannelWithPage("346", strValueOf, c03201);
            if (channelWithPage == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(channelWithPage);
        }
        rw1 rw1VarH = new tw1(((wl3) channelWithPage).q()).i("pagination").h("data");
        ArrayList arrayList = new ArrayList();
        int size = rw1VarH.R.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(INSTANCE.getTvShowObj((tw1) rw1VarH.get(i4)));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract$default(Extractor.Companion, server.getSrc(), null, qj0Var, 2, null);
    }

    public final <R> List<R> map(rw1 rw1Var, df1 df1Var) {
        xv1.f(rw1Var, "<this>");
        xv1.f(df1Var, "transform");
        ArrayList arrayList = new ArrayList();
        int size = rw1Var.R.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(df1Var.invoke((tw1) rw1Var.get(i)));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C03211 c03211;
        if (qj0Var instanceof C03211) {
            c03211 = (C03211) qj0Var;
            int i2 = c03211.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03211.label = i2 - Integer.MIN_VALUE;
            } else {
                c03211 = new C03211(qj0Var);
            }
        } else {
            c03211 = new C03211(qj0Var);
        }
        Object search = c03211.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03211.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(search);
            List<String> listV = jc0.v("Drama", "Action", "Animation", "Abenteuer", "Familie", "Fantasy", "Komödie", "Thriller", "Krimi", "Mystery", "Horror", "Liebesfilm", "Historie", "Kriegsfilm", "Western", "Musik", "Dokumentarfilm", "Action & Adventure", "Sci-Fi & Fantasy", "Soap", "Kids", "Anime", "Science Fiction");
            if (str.length() == 0 && i == 1) {
                ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
                for (String str2 : listV) {
                    arrayList.add(new Genre(k24.q(k24.q(k24.q(str2, " & ", "-", false), " / ", "-", false), " ", "-", false), str2, null, 4, null));
                }
                return arrayList;
            }
            if (i > 1) {
                return j21.R;
            }
            MStreamService service2 = getService();
            c03211.L$0 = this;
            c03211.label = 1;
            search = service2.getSearch(str, c03211);
            if (search == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(search);
        }
        rw1 rw1VarH = new tw1(((wl3) search).q()).h("results");
        ArrayList arrayList2 = new ArrayList();
        int size = rw1VarH.R.size();
        for (int i5 = 0; i5 < size; i5++) {
            tw1 tw1Var = (tw1) rw1VarH.get(i5);
            arrayList2.add(tw1Var.p("is_series", false) ? INSTANCE.getTvShowObj(tw1Var) : (tw1Var.k("model_type").equals("movie") || tw1Var.k("model_type").equals("title")) ? INSTANCE.getMovieObj(tw1Var, true) : null);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            Show show = (Show) obj;
            if (show != null) {
                arrayList3.add(show);
            }
        }
        return arrayList3;
    }
}
