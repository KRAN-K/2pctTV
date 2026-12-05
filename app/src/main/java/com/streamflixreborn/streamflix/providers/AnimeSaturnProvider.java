package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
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
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.d24;
import defpackage.d76;
import defpackage.di5;
import defpackage.ew2;
import defpackage.f11;
import defpackage.gk3;
import defpackage.hk3;
import defpackage.i24;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k21;
import defpackage.k24;
import defpackage.kc0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.mx2;
import defpackage.o56;
import defpackage.ok5;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.su;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.u80;
import defpackage.ut2;
import defpackage.v66;
import defpackage.vk4;
import defpackage.wl3;
import defpackage.x12;
import defpackage.xv1;
import defpackage.z82;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeSaturnProvider implements Provider {
    public static final AnimeSaturnProvider INSTANCE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final x12 kitsuService$delegate;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final AnimeSaturnService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimeSaturnService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final AnimeSaturnService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2VarE;
                return (AnimeSaturnService) t00.i(r74VarF, AnimeSaturnService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getFilter$default(AnimeSaturnService animeSaturnService, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFilter");
                }
                if ((i & 1) != 0) {
                    str = null;
                }
                if ((i & 2) != 0) {
                    str2 = null;
                }
                return animeSaturnService.getFilter(str, str2, qj0Var);
            }

            public static /* synthetic */ Object getFilterPage$default(AnimeSaturnService animeSaturnService, int i, String str, String str2, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFilterPage");
                }
                if ((i2 & 2) != 0) {
                    str = null;
                }
                if ((i2 & 4) != 0) {
                    str2 = null;
                }
                return animeSaturnService.getFilterPage(i, str, str2, qj0Var);
            }
        }

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1("anime/{id}")
        Object getAnime(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1
        Object getEmbedPage(@qv4 String str, @mk1("Referer") String str2, qj0<? super wl3> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1
        Object getEpisodeByUrl(@qv4 String str, qj0<? super wl3> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1("filter")
        Object getFilter(@me3("key") String str, @me3("categories") String str2, qj0<? super bx0> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1("filter/{page}")
        Object getFilterPage(@tx2(TMDb3.Params.Key.PAGE) int i, @me3("key") String str, @me3("categories") String str2, qj0<? super bx0> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1("genres")
        Object getGenres(qj0<? super bx0> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({AnimeSaturnProvider.USER_AGENT, "Accept: application/json, text/plain, */*", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getPlaylist(@qv4 String str, @mk1("Referer") String str2, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class EpisodeExtra {
        private final String thumbnail;
        private final String title;

        public EpisodeExtra(String str, String str2) {
            this.thumbnail = str;
            this.title = str2;
        }

        public static /* synthetic */ EpisodeExtra copy$default(EpisodeExtra episodeExtra, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = episodeExtra.thumbnail;
            }
            if ((i & 2) != 0) {
                str2 = episodeExtra.title;
            }
            return episodeExtra.copy(str, str2);
        }

        public final String component1() {
            return this.thumbnail;
        }

        public final String component2() {
            return this.title;
        }

        public final EpisodeExtra copy(String str, String str2) {
            return new EpisodeExtra(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EpisodeExtra)) {
                return false;
            }
            EpisodeExtra episodeExtra = (EpisodeExtra) obj;
            return xv1.a(this.thumbnail, episodeExtra.thumbnail) && xv1.a(this.title, episodeExtra.title);
        }

        public final String getThumbnail() {
            return this.thumbnail;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.thumbnail;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return cd2.B("EpisodeExtra(thumbnail=", this.thumbnail, ", title=", this.title, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface KitsuService {
        @ew2("graphql")
        Object getEpisodes(@su hk3 hk3Var, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$fetchEpisodeThumbnails$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {167}, m = "fetchEpisodeThumbnails")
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
            return AnimeSaturnProvider.this.fetchEpisodeThumbnails(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {597, 609}, m = "getEpisodesBySeason")
    public static final class C00631 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00631(qj0<? super C00631> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {472, 478}, m = "getGenre")
    public static final class C00641 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00641(qj0<? super C00641> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getGenreList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {366}, m = "getGenreList")
    public static final class C00651 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00651(qj0<? super C00651> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getGenreList(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {380}, m = "getHome")
    public static final class C00661 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00661(qj0<? super C00661> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {666}, m = "getServers")
    public static final class C00671 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00671(qj0<? super C00671> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {505}, m = "getTvShow")
    public static final class C00681 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00681(qj0<? super C00681> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {492}, m = "getTvShows")
    public static final class C00691 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00691(qj0<? super C00691> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {718}, m = "getVideo")
    public static final class C00701 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00701(qj0<? super C00701> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$readEmbedParams$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {304}, m = "readEmbedParams")
    public static final class C00711 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00711(qj0<? super C00711> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.readEmbedParams(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$resolveSaturnEmbed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {334, 344}, m = "resolveSaturnEmbed")
    public static final class C00721 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00721(qj0<? super C00721> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.resolveSaturnEmbed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeSaturnProvider", f = "AnimeSaturnProvider.kt", l = {459, 462}, m = "search")
    public static final class C00731 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00731(qj0<? super C00731> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeSaturnProvider.this.search(null, 0, this);
        }
    }

    static {
        AnimeSaturnProvider animeSaturnProvider = new AnimeSaturnProvider();
        INSTANCE = animeSaturnProvider;
        name = "AnimeSaturn";
        baseUrl = "https://www.animesaturn.net";
        logo = "https://www.animesaturn.net/assets/img/saturn.png";
        language = TranslateLanguage.ITALIAN;
        service = AnimeSaturnService.Companion.build(animeSaturnProvider.getBaseUrl());
        kitsuService$delegate = di5.e(AnimeSaturnProvider$kitsuService$2.INSTANCE);
    }

    private AnimeSaturnProvider() {
    }

    private final String decodeEmbedPayload(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2.length() == 0) {
            str2 = "as";
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        byte[] bArr = new byte[bArrDecode.length];
        int length = bArrDecode.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArrDecode[i] ^ str2.charAt(i % str2.length()));
        }
        return new String(bArr, u80.e);
    }

    private final List<TvShow> dedupeById(List<TvShow> list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (linkedHashSet.add(((TvShow) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object fetchEpisodeThumbnails(int i, qj0<? super Map<Integer, EpisodeExtra>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object episodes = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        k21 k21Var = k21.R;
        try {
            if (i3 == 0) {
                o56.d(episodes);
                String strE = d24.e("\n                query {\n                  lookupMapping(externalId: " + i + ", externalSite: ANILIST_ANIME) {\n                    __typename\n                    ... on Anime {\n                      id\n                      episodes(first: 2000) {\n                        nodes {\n                          number\n                          titles { canonical }\n                          thumbnail {\n                            original {\n                              url\n                            }\n                          }\n                        }\n                      }\n                    }\n                  }\n                }\n            ");
                tw1 tw1Var = new tw1();
                tw1Var.y(strE, "query");
                String string = tw1Var.toString();
                xv1.e(string, "toString(...)");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
                KitsuService kitsuService = getKitsuService();
                anonymousClass1.label = 1;
                episodes = kitsuService.getEpisodes(gk3VarN, anonymousClass1);
                if (episodes == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(episodes);
            }
            tw1 tw1VarT4 = new tw1(((wl3) episodes).q()).t("data");
            rw1 rw1VarS = (tw1VarT4 == null || (tw1VarT2 = tw1VarT4.t("lookupMapping")) == null || (tw1VarT3 = tw1VarT2.t("episodes")) == null) ? null : tw1VarT3.s("nodes");
            if (rw1VarS == null) {
                return k21Var;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = rw1VarS.R.size();
            for (int i4 = 0; i4 < size; i4++) {
                try {
                    tw1 tw1VarJ = rw1VarS.j(i4);
                    if (tw1VarJ != null) {
                        int iR = tw1VarJ.r(0, "number");
                        tw1 tw1VarT5 = tw1VarJ.t("thumbnail");
                        String str = "";
                        String strW = (tw1VarT5 == null || (tw1VarT = tw1VarT5.t("original")) == null) ? null : tw1VarT.w("url", "");
                        if (strW == null) {
                            strW = "";
                        }
                        tw1 tw1VarT6 = tw1VarJ.t("titles");
                        String strW2 = tw1VarT6 != null ? tw1VarT6.w("canonical", "") : null;
                        if (strW2 != null) {
                            str = strW2;
                        }
                        if (iR > 0) {
                            Integer num = new Integer(iR);
                            if (strW.length() <= 0) {
                                strW = null;
                            }
                            if (str.length() <= 0) {
                                str = null;
                            }
                            linkedHashMap.put(num, new EpisodeExtra(strW, str));
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Exception unused2) {
            return k21Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object filterPage(int i, String str, String str2, qj0<? super bx0> qj0Var) {
        return i > 1 ? service.getFilterPage(i, str, str2, qj0Var) : service.getFilter(str, str2, qj0Var);
    }

    public static /* synthetic */ Object filterPage$default(AnimeSaturnProvider animeSaturnProvider, int i, String str, String str2, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return animeSaturnProvider.filterPage(i, str, str2, qj0Var);
    }

    private static final Episode getEpisodesBySeason$parseTile(Map<Integer, EpisodeExtra> map, c11 c11Var, int i) {
        String title;
        String strH = c11Var.h("href");
        String strD0 = c11Var.d0();
        xv1.e(strD0, "text(...)");
        String string = c24.p0(strD0).toString();
        xv1.c(strH);
        String strH0 = c24.h0(strH, "/ep-");
        boolean zW = c24.w(strH0, ".", false);
        Integer numK = j24.k(c24.i0(strH0, ".", strH0));
        int iIntValue = numK != null ? numK.intValue() : i + 1;
        EpisodeExtra episodeExtra = map.get(Integer.valueOf(iIntValue));
        return new Episode(INSTANCE.toPlayerPath(strH), iIntValue, (zW || episodeExtra == null || (title = episodeExtra.getTitle()) == null) ? string : title, null, episodeExtra != null ? episodeExtra.getThumbnail() : null, null, null, null, 232, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getGenreList(qj0<? super List<Genre>> qj0Var) {
        C00651 c00651;
        String strD0;
        if (qj0Var instanceof C00651) {
            c00651 = (C00651) qj0Var;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
            } else {
                c00651 = new C00651(qj0Var);
            }
        } else {
            c00651 = new C00651(qj0Var);
        }
        Object genres = c00651.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00651.label;
        if (i2 == 0) {
            o56.d(genres);
            AnimeSaturnService animeSaturnService = service;
            c00651.label = 1;
            genres = animeSaturnService.getGenres(c00651);
            if (genres == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(genres);
        }
        f11 f11VarA0 = ((bx0) genres).a0("a.genre-card");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            Pattern patternCompile = Pattern.compile("categories=(\\d+)");
            xv1.e(patternCompile, "compile(...)");
            String strH = c11Var.h("href");
            xv1.e(strH, "attr(...)");
            b92 b92VarD = t00.d(patternCompile, strH, "matcher(...)", 0, strH);
            Genre genre = null;
            String str = b92VarD != null ? (String) ((z82) b92VarD.a()).get(1) : null;
            c11 c11VarB0 = c11Var.b0(".genre-card__name");
            String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
            if (str != null && str.length() != 0 && string != null && string.length() != 0) {
                genre = new Genre(str, string, null, 4, null);
            }
            if (genre != null) {
                arrayListU.add(genre);
            }
        }
        return arrayListU;
    }

    private final KitsuService getKitsuService() {
        return (KitsuService) kitsuService$delegate.getValue();
    }

    private final boolean isSaturnEmbed(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Pattern patternCompile = Pattern.compile("/embed/\\d+");
            xv1.e(patternCompile, "compile(...)");
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            return patternCompile.matcher(bq1Var.c().b()).find();
        } catch (Exception unused) {
            return false;
        }
    }

    private final String metaValue(bx0 bx0Var, String str) {
        Object obj;
        c11 c11Var;
        String strD0;
        String string;
        String strD1;
        String string2;
        c11 c11VarB0 = bx0Var.b0(".ag-meta");
        if (c11VarB0 == null) {
            return "";
        }
        f11 f11Var = new f11(c11VarB0.O());
        int size = f11Var.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = f11Var.get(i);
            i++;
            c11 c11Var2 = (c11) obj;
            c11Var2.getClass();
            c11 c11Var3 = (c11) ic0.V(new f11(c11Var2.O()));
            if (c11Var3 != null && (strD1 = c11Var3.d0()) != null && (string2 = c24.p0(strD1).toString()) != null && string2.equalsIgnoreCase(str)) {
                break;
            }
        }
        c11 c11Var4 = (c11) obj;
        return (c11Var4 == null || (c11Var = (c11) ic0.c0(new f11(c11Var4.O()))) == null || (strD0 = c11Var.d0()) == null || (string = c24.p0(strD0).toString()) == null) ? "" : string;
    }

    private final TvShow parseAnimeCard(c11 c11Var) {
        c11 c11VarB0;
        String str;
        String strH;
        String strD0;
        String string;
        try {
            String strH2 = c11Var.h("href");
            xv1.c(strH2);
            try {
                String strSlugFromHref = slugFromHref(strH2);
                if (strSlugFromHref == null) {
                    return null;
                }
                c11 c11VarB1 = c11Var.b0(".ac__poster img");
                String strH3 = c11VarB1 != null ? c11VarB1.h("src") : null;
                String string2 = "";
                String str2 = strH3 == null ? "" : strH3;
                c11 c11VarB2 = c11Var.b0(".ac__title");
                if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
                    c11VarB0 = c11Var.b0(".ac__poster img");
                    if (c11VarB0 != null && (strH = c11VarB0.h("alt")) != null) {
                        string2 = c24.p0(strH).toString();
                    }
                    str = string2;
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string == null) {
                        c11VarB0 = c11Var.b0(".ac__poster img");
                        if (c11VarB0 != null) {
                            string2 = c24.p0(strH).toString();
                        }
                        str = string2;
                    } else {
                        str = string;
                    }
                }
                return new TvShow(strSlugFromHref, str, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    private final TvShow parseFeaturedAnime(c11 c11Var) {
        String strD0;
        String string;
        try {
            c11 c11VarB0 = c11Var.b0("a.hero-btn-info");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                return null;
            }
            try {
                String strSlugFromHref = slugFromHref(strH);
                if (strSlugFromHref == null) {
                    return null;
                }
                c11 c11VarB1 = c11Var.b0(".hero-title");
                String str = (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null || (string = c24.p0(strD0).toString()) == null) ? "" : string;
                c11 c11VarB2 = c11Var.b0("img.hero-slide__bg");
                String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                return new TvShow(strSlugFromHref, str, null, null, null, null, null, null, null, strH2 == null ? "" : strH2, null, null, null, null, null, null, null, false, 261628, null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    private final List<String> parseRangeLabels(bx0 bx0Var) {
        f11 f11VarA0 = bx0Var.a0(".ep-range-tab");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            String strD0 = ((c11) obj).d0();
            xv1.e(strD0, "text(...)");
            arrayList.add(cd2.r("\\s+", "compile(...)", k24.q(k24.q(c24.p0(strD0).toString(), "–", "-", false), "—", "-", false), "", "replaceAll(...)"));
        }
        return arrayList;
    }

    private final List<Season> parseSeasons(bx0 bx0Var, String str) {
        List<String> rangeLabels = parseRangeLabels(bx0Var);
        if (rangeLabels.isEmpty()) {
            return v66.p(new Season(str, 0, "Episodi", null, null, null, 56, null));
        }
        ArrayList arrayList = new ArrayList(kc0.B(rangeLabels, 10));
        for (String str2 : rangeLabels) {
            arrayList.add(new Season(sc0.f(str, "-", str2), 0, str2, null, null, null, 56, null));
        }
        return arrayList;
    }

    private final tw1 parseWatchPageData(String str) {
        Object obj;
        String str2;
        f11 f11VarA0 = mx2.b(str, "").a0("[x-data]");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj2 = f11VarA0.get(i);
            i++;
            arrayList.add(((c11) obj2).h("x-data"));
        }
        int size2 = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            str2 = (String) obj;
            xv1.c(str2);
        } while (!k24.u(c24.t0(str2).toString(), "watchPage(", false));
        String str3 = (String) obj;
        if (str3 != null) {
            int iH = c24.H(str3, "(", 0, false, 6);
            int iK = c24.K(6, str3, ")");
            if (iH != -1 && iK > iH) {
                try {
                    String strSubstring = str3.substring(iH + 1, iK);
                    xv1.e(strSubstring, "substring(...)");
                    return new tw1(strSubstring);
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object readEmbedParams(String str, String str2, qj0<? super vk4> qj0Var) throws Exception {
        C00711 c00711;
        String str3;
        String str4;
        String str5;
        String str6;
        if (qj0Var instanceof C00711) {
            c00711 = (C00711) qj0Var;
            int i = c00711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00711.label = i - Integer.MIN_VALUE;
            } else {
                c00711 = new C00711(qj0Var);
            }
        } else {
            c00711 = new C00711(qj0Var);
        }
        Object obj = c00711.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00711.label;
        if (i2 == 0) {
            o56.d(obj);
            xv1.f(str, "<this>");
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1 cq1VarC = bq1Var.c();
            Pattern patternCompile = Pattern.compile("/embed/(\\d+)");
            xv1.e(patternCompile, "compile(...)");
            String strB = cq1VarC.b();
            b92 b92VarD = t00.d(patternCompile, strB, "matcher(...)", 0, strB);
            if (b92VarD == null || (str3 = (String) ((z82) b92VarD.a()).get(1)) == null) {
                str3 = "";
            }
            String strH = cq1VarC.h("token");
            if (strH == null) {
                strH = "";
            }
            String strH2 = cq1VarC.h("expires");
            if (strH2 == null) {
                strH2 = "";
            }
            try {
                AnimeSaturnService animeSaturnService = service;
                c00711.L$0 = str3;
                c00711.L$1 = strH;
                c00711.L$2 = strH2;
                c00711.label = 1;
                Object embedPage = animeSaturnService.getEmbedPage(str, str2, c00711);
                if (embedPage == tk0Var) {
                    return tk0Var;
                }
                String str7 = strH2;
                obj = embedPage;
                str4 = str7;
                str5 = str3;
                str6 = strH;
            } catch (Exception unused) {
                str4 = strH2;
                str5 = str3;
                str6 = strH;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c00711.L$2;
            str6 = (String) c00711.L$1;
            str5 = (String) c00711.L$0;
            try {
                o56.d(obj);
            } catch (Exception unused2) {
            }
        }
        String strQ = ((wl3) obj).q();
        Pattern patternCompile2 = Pattern.compile("window\\.__E\\s*=\\s*\\{\\s*i\\s*:\\s*(\\d+)\\s*,\\s*k\\s*:\\s*\"([^\"]+)\"\\s*,\\s*e\\s*:\\s*(\\d+)");
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(strQ);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strQ);
        if (b92VarA != null) {
            return new vk4(((z82) b92VarA.a()).get(1), ((z82) b92VarA.a()).get(2), ((z82) b92VarA.a()).get(3));
        }
        if (str5.length() == 0 || str6.length() == 0) {
            throw new Exception("Saturn embed: could not read embed parameters");
        }
        return new vk4(str5, str6, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x011a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveSaturnEmbed(String str, qj0<? super String> qj0Var) throws Exception {
        C00721 c00721;
        String string;
        AnimeSaturnProvider animeSaturnProvider;
        AnimeSaturnProvider animeSaturnProvider2;
        String str2;
        String strDecodeEmbedPayload;
        if (qj0Var instanceof C00721) {
            c00721 = (C00721) qj0Var;
            int i = c00721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00721.label = i - Integer.MIN_VALUE;
            } else {
                c00721 = new C00721(qj0Var);
            }
        } else {
            c00721 = new C00721(qj0Var);
        }
        Object embedParams = c00721.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00721.label;
        int i3 = 80;
        if (i2 != 0) {
            if (i2 == 1) {
                string = (String) c00721.L$1;
                animeSaturnProvider = (AnimeSaturnProvider) c00721.L$0;
                o56.d(embedParams);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c00721.L$1;
                animeSaturnProvider2 = (AnimeSaturnProvider) c00721.L$0;
                o56.d(embedParams);
            }
            strDecodeEmbedPayload = animeSaturnProvider2.decodeEmbedPayload(new tw1(((wl3) embedParams).q()).w("d", ""), str2);
            if (strDecodeEmbedPayload.length() != 0) {
                throw new Exception("Saturn embed: empty video source");
            }
            if (k24.u(strDecodeEmbedPayload, "youtube/", false)) {
                throw new Exception("Saturn embed: source is a YouTube embed, not a playable stream");
            }
            return strDecodeEmbedPayload;
        }
        o56.d(embedParams);
        string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            throw new Exception("Saturn embed: missing server source");
        }
        if (!isSaturnEmbed(string)) {
            throw new Exception(cd2.p("Saturn embed: not an internal embed link (", c24.m0(80, string), ")"));
        }
        String strP = t00.p(getBaseUrl(), "/");
        c00721.L$0 = this;
        c00721.L$1 = string;
        c00721.label = 1;
        embedParams = readEmbedParams(string, strP, c00721);
        if (embedParams != tk0Var) {
            animeSaturnProvider = this;
        }
        return tk0Var;
        vk4 vk4Var = (vk4) embedParams;
        String str3 = (String) vk4Var.R;
        String str4 = (String) vk4Var.S;
        String str5 = (String) vk4Var.T;
        xv1.f(string, "<this>");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, string);
        cq1 cq1VarC = bq1Var.c();
        String str6 = cq1VarC.a;
        xv1.f(str6, "scheme");
        if (!str6.equals("http")) {
            i3 = str6.equals("https") ? 443 : -1;
        }
        String str7 = cq1VarC.d;
        int i4 = cq1VarC.e;
        String strI = sc0.i(cd2.u(cd2.q(str6, "://", str7, i4 != i3 ? cd2.l(i4, ":") : ""), "/embed/", URLEncoder.encode(str3, "UTF-8"), "/playlist?token=", URLEncoder.encode(str4, "UTF-8")), "&expires=", URLEncoder.encode(str5, "UTF-8"));
        AnimeSaturnService animeSaturnService = service;
        c00721.L$0 = animeSaturnProvider;
        c00721.L$1 = str4;
        c00721.label = 2;
        embedParams = animeSaturnService.getPlaylist(strI, string, c00721);
        if (embedParams != tk0Var) {
            animeSaturnProvider2 = animeSaturnProvider;
            str2 = str4;
            strDecodeEmbedPayload = animeSaturnProvider2.decodeEmbedPayload(new tw1(((wl3) embedParams).q()).w("d", ""), str2);
            if (strDecodeEmbedPayload.length() != 0) {
                throw new Exception("Saturn embed: empty video source");
            }
            if (k24.u(strDecodeEmbedPayload, "youtube/", false)) {
                return strDecodeEmbedPayload;
            }
            throw new Exception("Saturn embed: source is a YouTube embed, not a playable stream");
        }
        return tk0Var;
    }

    private final String slugFromHref(String str) {
        Matcher matcherY = t00.y("/(?:anime|episode)/([^/?#]+)", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA != null) {
            return (String) ((z82) b92VarA.a()).get(1);
        }
        return null;
    }

    private final String toPlayerPath(String str) {
        Pattern patternCompile = Pattern.compile("^(?:https?://[^/]+)?/episode/");
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        String strReplaceFirst = patternCompile.matcher(str).replaceFirst("/anime/");
        xv1.e(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0126 A[Catch: Exception -> 0x0191, TRY_ENTER, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014d A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0155 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x016e A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0178 A[Catch: Exception -> 0x0191, LOOP:0: B:64:0x016c->B:67:0x0178, LOOP_END, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0036, B:49:0x010b, B:52:0x0118, B:56:0x0126, B:59:0x012e, B:61:0x0151, B:63:0x015c, B:65:0x016e, B:67:0x0178, B:68:0x0183, B:69:0x0186, B:70:0x0187, B:60:0x014d, B:62:0x0155, B:18:0x004b, B:29:0x00a5, B:31:0x00af, B:34:0x00b9, B:36:0x00cd, B:38:0x00d4, B:40:0x00df, B:41:0x00e9, B:42:0x00ec, B:45:0x00f4, B:51:0x0112, B:21:0x0055, B:23:0x0074, B:25:0x0092), top: B:74:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x012e, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C00631 c00631;
        String str2;
        String str3;
        AnimeSaturnProvider animeSaturnProvider;
        Integer numK;
        String str4;
        bx0 bx0Var;
        Map map;
        AnimeSaturnProvider animeSaturnProvider2;
        bx0 bx0Var2;
        String strS0;
        String str5;
        List<String> rangeLabels;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        Object obj;
        int i2;
        int iIndexOf;
        if (qj0Var instanceof C00631) {
            c00631 = (C00631) qj0Var;
            int i3 = c00631.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00631.label = i3 - Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(qj0Var);
            }
        } else {
            c00631 = new C00631(qj0Var);
        }
        Object obj2 = c00631.result;
        tk0 tk0Var = tk0.R;
        int i4 = c00631.label;
        int i5 = 0;
        try {
            if (i4 == 0) {
                o56.d(obj2);
                Pattern patternCompile = Pattern.compile("-(\\d+-\\d+)$");
                xv1.e(patternCompile, "compile(...)");
                xv1.f(str, "input");
                Matcher matcher = patternCompile.matcher(str);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, str);
                if (b92VarA != null) {
                    str2 = (String) ((z82) b92VarA.a()).get(1);
                    str = c24.l0(str, "-" + str2);
                } else {
                    str2 = null;
                }
                AnimeSaturnService animeSaturnService = service;
                c00631.L$0 = this;
                c00631.L$1 = str2;
                c00631.label = 1;
                Object anime = animeSaturnService.getAnime(str, c00631);
                if (anime != tk0Var) {
                    str3 = str2;
                    obj2 = anime;
                    animeSaturnProvider = this;
                }
                return tk0Var;
            }
            if (i4 == 1) {
                String str6 = (String) c00631.L$1;
                AnimeSaturnProvider animeSaturnProvider3 = (AnimeSaturnProvider) c00631.L$0;
                o56.d(obj2);
                str3 = str6;
                animeSaturnProvider = animeSaturnProvider3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bx0Var2 = (bx0) c00631.L$2;
                str3 = (String) c00631.L$1;
                animeSaturnProvider2 = (AnimeSaturnProvider) c00631.L$0;
                o56.d(obj2);
            }
            map = (Map) obj2;
            str4 = str3;
            bx0Var = bx0Var2;
            animeSaturnProvider = animeSaturnProvider2;
            str5 = str4;
            rangeLabels = animeSaturnProvider.parseRangeLabels(bx0Var);
            if (rangeLabels.isEmpty()) {
                f11VarA0 = bx0Var.a0("a.ep-tile");
                xv1.c(f11VarA0);
            } else {
                if (str5 != null) {
                    iIndexOf = rangeLabels.indexOf(str5);
                } else {
                    iIndexOf = -1;
                }
                if (iIndexOf >= 0) {
                    f11VarA0 = bx0Var.a0("[x-show=\"active === " + iIndexOf + "\"]").i("a.ep-tile");
                } else {
                    f11VarA0 = bx0Var.a0("a.ep-tile");
                }
                xv1.c(f11VarA0);
            }
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                obj = f11VarA0.get(i);
                i++;
                i2 = i5 + 1;
                if (i5 >= 0) {
                    jc0.A();
                    throw null;
                }
                arrayList.add(getEpisodesBySeason$parseTile(map, (c11) obj, i5));
                i5 = i2;
            }
            return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getEpisodesBySeason$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                }
            }, arrayList);
            bx0 bx0Var3 = (bx0) obj2;
            c11 c11VarB0 = bx0Var3.b0("a[href*='anilist.co/anime/']");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null || (strS0 = c24.s0(c24.f0(strH, "/anime/", ""), '/')) == null) {
                numK = null;
            } else {
                int length = strS0.length();
                for (int i6 = 0; i6 < length; i6++) {
                    if (!Character.isDigit(strS0.charAt(i6))) {
                        strS0 = strS0.substring(0, i6);
                        xv1.e(strS0, "substring(...)");
                        break;
                    }
                }
                numK = j24.k(strS0);
            }
            if (numK != null) {
                int iIntValue = numK.intValue();
                c00631.L$0 = animeSaturnProvider;
                c00631.L$1 = str3;
                c00631.L$2 = bx0Var3;
                c00631.label = 2;
                Object objFetchEpisodeThumbnails = animeSaturnProvider.fetchEpisodeThumbnails(iIntValue, c00631);
                if (objFetchEpisodeThumbnails != tk0Var) {
                    animeSaturnProvider2 = animeSaturnProvider;
                    bx0Var2 = bx0Var3;
                    obj2 = objFetchEpisodeThumbnails;
                    map = (Map) obj2;
                    str4 = str3;
                    bx0Var = bx0Var2;
                    animeSaturnProvider = animeSaturnProvider2;
                }
                return tk0Var;
            }
            str4 = str3;
            bx0Var = bx0Var3;
            map = k21.R;
            str5 = str4;
            rangeLabels = animeSaturnProvider.parseRangeLabels(bx0Var);
            if (rangeLabels.isEmpty()) {
                if (str5 != null) {
                    iIndexOf = rangeLabels.indexOf(str5);
                } else {
                    iIndexOf = -1;
                }
                if (iIndexOf >= 0) {
                    f11VarA0 = bx0Var.a0("[x-show=\"active === " + iIndexOf + "\"]").i("a.ep-tile");
                } else {
                    f11VarA0 = bx0Var.a0("a.ep-tile");
                }
                xv1.c(f11VarA0);
            } else {
                f11VarA0 = bx0Var.a0("a.ep-tile");
                xv1.c(f11VarA0);
            }
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                obj = f11VarA0.get(i);
                i++;
                i2 = i5 + 1;
                if (i5 >= 0) {
                    jc0.A();
                    throw null;
                }
                arrayList.add(getEpisodesBySeason$parseTile(map, (c11) obj, i5));
                i5 = i2;
            }
            return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$getEpisodesBySeason$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                }
            }, arrayList);
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b8 A[Catch: Exception -> 0x00d6, TryCatch #2 {Exception -> 0x00d6, blocks: (B:14:0x0030, B:45:0x009f, B:47:0x00b8, B:49:0x00cb, B:50:0x00cf), top: B:61:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00641 c00641;
        AnimeSaturnProvider animeSaturnProvider;
        String str2;
        String str3;
        Object next;
        String name2;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i2;
        TvShow animeCard;
        if (qj0Var instanceof C00641) {
            c00641 = (C00641) qj0Var;
            int i3 = c00641.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00641.label = i3 - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(qj0Var);
            }
        } else {
            c00641 = new C00641(qj0Var);
        }
        C00641 c00642 = c00641;
        Object genreList = c00642.result;
        tk0 tk0Var = tk0.R;
        int i4 = c00642.label;
        try {
            if (i4 == 0) {
                o56.d(genreList);
                try {
                    c00642.L$0 = this;
                    c00642.L$1 = str;
                    c00642.I$0 = i;
                    c00642.label = 1;
                    genreList = getGenreList(c00642);
                    if (genreList != tk0Var) {
                        animeSaturnProvider = this;
                    }
                } catch (Exception unused) {
                    animeSaturnProvider = this;
                    str2 = str;
                }
                return tk0Var;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c00642.L$1;
                str3 = (String) c00642.L$0;
                try {
                    o56.d(genreList);
                    f11VarA0 = ((bx0) genreList).a0("a.ac");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList();
                    size = f11VarA0.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj = f11VarA0.get(i2);
                        i2++;
                        c11 c11Var = (c11) obj;
                        AnimeSaturnProvider animeSaturnProvider2 = INSTANCE;
                        xv1.c(c11Var);
                        animeCard = animeSaturnProvider2.parseAnimeCard(c11Var);
                        if (animeCard != null) {
                            arrayList.add(animeCard);
                        }
                    }
                    return new Genre(str3, str, arrayList);
                } catch (Exception unused2) {
                    return new Genre(str3, str, j21.R);
                }
            }
            i = c00642.I$0;
            str = (String) c00642.L$1;
            animeSaturnProvider = (AnimeSaturnProvider) c00642.L$0;
            try {
                o56.d(genreList);
            } catch (Exception unused3) {
                str2 = str;
            }
            c00642.L$0 = str2;
            c00642.L$1 = str;
            c00642.label = 2;
            genreList = filterPage$default(animeSaturnProvider, i, null, str2, c00642, 2, null);
            if (genreList != tk0Var) {
                str3 = str2;
                f11VarA0 = ((bx0) genreList).a0("a.ac");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList();
                size = f11VarA0.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj2 = f11VarA0.get(i2);
                    i2++;
                    c11 c11Var2 = (c11) obj2;
                    AnimeSaturnProvider animeSaturnProvider3 = INSTANCE;
                    xv1.c(c11Var2);
                    animeCard = animeSaturnProvider3.parseAnimeCard(c11Var2);
                    if (animeCard != null) {
                        arrayList.add(animeCard);
                    }
                }
                return new Genre(str3, str, arrayList);
            }
            return tk0Var;
        } catch (Exception unused4) {
            str3 = str2;
            return new Genre(str3, str, j21.R);
        }
        Iterator it = ((Iterable) genreList).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!xv1.a(((Genre) next).getId(), str));
        Genre genre = (Genre) next;
        if (genre == null || (name2 = genre.getName()) == null) {
            name2 = str;
        }
        str2 = str;
        str = name2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00661 c00661;
        String string;
        String strD0;
        if (qj0Var instanceof C00661) {
            c00661 = (C00661) qj0Var;
            int i = c00661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00661.label = i - Integer.MIN_VALUE;
            } else {
                c00661 = new C00661(qj0Var);
            }
        } else {
            c00661 = new C00661(qj0Var);
        }
        Object home = c00661.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00661.label;
        try {
            if (i2 == 0) {
                o56.d(home);
                AnimeSaturnService animeSaturnService = service;
                c00661.label = 1;
                home = animeSaturnService.getHome(c00661);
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
            f11 f11VarA0 = bx0Var.a0(".hero-slide");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList2 = new ArrayList();
            int size = f11VarA0.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = f11VarA0.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                AnimeSaturnProvider animeSaturnProvider = INSTANCE;
                xv1.c(c11Var);
                TvShow featuredAnime = animeSaturnProvider.parseFeaturedAnime(c11Var);
                if (featuredAnime != null) {
                    arrayList2.add(featuredAnime);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new Category("", arrayList2));
            }
            f11 f11VarA1 = bx0Var.a0("section");
            xv1.e(f11VarA1, "select(...)");
            int size2 = f11VarA1.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = f11VarA1.get(i4);
                i4++;
                c11 c11Var2 = (c11) obj2;
                c11 c11VarB0 = c11Var2.b0("h2.section-title");
                if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
                    string = "";
                }
                if (string.length() != 0) {
                    f11 f11VarA2 = c11Var2.a0("a.ac");
                    xv1.e(f11VarA2, "select(...)");
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = f11VarA2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = f11VarA2.get(i5);
                        i5++;
                        c11 c11Var3 = (c11) obj3;
                        AnimeSaturnProvider animeSaturnProvider2 = INSTANCE;
                        xv1.c(c11Var3);
                        TvShow animeCard = animeSaturnProvider2.parseAnimeCard(c11Var3);
                        if (animeCard != null) {
                            arrayList3.add(animeCard);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList.add(new Category(string, INSTANCE.dedupeById(arrayList3)));
                    }
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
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
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        throw new Exception("Movies not supported");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, t00.z("Person ", str), null, null, null, null, null, null, 252, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C00671 c00671;
        AnimeSaturnProvider animeSaturnProvider;
        String strW;
        if (qj0Var instanceof C00671) {
            c00671 = (C00671) qj0Var;
            int i = c00671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00671.label = i - Integer.MIN_VALUE;
            } else {
                c00671 = new C00671(qj0Var);
            }
        } else {
            c00671 = new C00671(qj0Var);
        }
        Object episodeByUrl = c00671.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00671.label;
        try {
            if (i2 == 0) {
                o56.d(episodeByUrl);
                String playerPath = toPlayerPath(str);
                AnimeSaturnService animeSaturnService = service;
                c00671.L$0 = this;
                c00671.label = 1;
                episodeByUrl = animeSaturnService.getEpisodeByUrl(playerPath, c00671);
                if (episodeByUrl == tk0Var) {
                    return tk0Var;
                }
                animeSaturnProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animeSaturnProvider = (AnimeSaturnProvider) c00671.L$0;
                o56.d(episodeByUrl);
            }
            tw1 watchPageData = animeSaturnProvider.parseWatchPageData(((wl3) episodeByUrl).q());
            String str2 = null;
            rw1 rw1VarS = watchPageData != null ? watchPageData.s("servers") : null;
            ArrayList arrayList = new ArrayList();
            if (rw1VarS != null) {
                int size = rw1VarS.R.size();
                for (int i3 = 0; i3 < size; i3++) {
                    tw1 tw1VarJ = rw1VarS.j(i3);
                    if (tw1VarJ != null) {
                        String strW2 = tw1VarJ.w("link", "");
                        xv1.c(strW2);
                        if (strW2.length() <= 0) {
                            strW2 = null;
                        }
                        if (animeSaturnProvider.isSaturnEmbed(strW2)) {
                            String strW3 = tw1VarJ.w("slug", "");
                            xv1.c(strW3);
                            if (strW3.length() <= 0) {
                                strW3 = null;
                            }
                            if (strW3 == null) {
                                Object objO = tw1VarJ.o(TranslateLanguage.INDONESIAN);
                                strW3 = objO != null ? objO.toString() : null;
                                if (strW3 == null) {
                                    strW3 = "";
                                }
                            }
                            String strW4 = tw1VarJ.w("name", "");
                            xv1.c(strW4);
                            if (strW4.length() <= 0) {
                                strW4 = null;
                            }
                            if (strW4 == null) {
                                strW4 = "AnimeSaturn";
                            }
                            xv1.c(strW2);
                            arrayList.add(new Video.Server(strW3, strW4, strW2));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            if (watchPageData != null && (strW = watchPageData.w("initialVideoUrl", "")) != null && strW.length() > 0) {
                str2 = strW;
            }
            if (animeSaturnProvider.isSaturnEmbed(str2)) {
                xv1.c(str2);
                return v66.p(new Video.Server("serverstock", "AnimeSaturn", str2));
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C00681 c00681;
        String str2;
        AnimeSaturnProvider animeSaturnProvider;
        String string;
        List listP;
        Object next;
        Genre genre;
        String str3;
        String strD0;
        String string2;
        String str4;
        Pattern patternCompile;
        String strD1;
        String strD2;
        String string3;
        String str5 = str;
        if (qj0Var instanceof C00681) {
            c00681 = (C00681) qj0Var;
            int i = c00681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00681.label = i - Integer.MIN_VALUE;
            } else {
                c00681 = new C00681(qj0Var);
            }
        } else {
            c00681 = new C00681(qj0Var);
        }
        Object anime = c00681.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00681.label;
        try {
            if (i2 == 0) {
                o56.d(anime);
                AnimeSaturnService animeSaturnService = service;
                c00681.L$0 = this;
                c00681.L$1 = str5;
                c00681.label = 1;
                anime = animeSaturnService.getAnime(str5, c00681);
                if (anime == tk0Var) {
                    return tk0Var;
                }
                animeSaturnProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = (String) c00681.L$1;
                animeSaturnProvider = (AnimeSaturnProvider) c00681.L$0;
                o56.d(anime);
            }
            String str6 = str5;
            try {
                bx0 bx0Var = (bx0) anime;
                c11 c11VarB0 = bx0Var.b0(".ag-head h1");
                String str7 = "";
                String str8 = (c11VarB0 == null || (strD2 = c11VarB0.d0()) == null || (string3 = c24.p0(strD2).toString()) == null) ? "" : string3;
                c11 c11VarB1 = bx0Var.b0(".ag-poster img");
                String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
                String str9 = strH == null ? "" : strH;
                c11 c11VarB2 = bx0Var.b0("img.anime-hero__bg");
                String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                String str10 = strH2 == null ? "" : strH2;
                c11 c11VarB3 = bx0Var.b0("#anime-score");
                if (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                    string = "";
                }
                Double dG = i24.g(string);
                String strMetaValue = animeSaturnProvider.metaValue(bx0Var, "Data di uscita");
                Pattern patternCompile2 = Pattern.compile("\\s+");
                xv1.e(patternCompile2, "compile(...)");
                xv1.f(strMetaValue, "input");
                int i3 = 0;
                c24.W(0);
                Matcher matcher = patternCompile2.matcher(strMetaValue);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(strMetaValue.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(strMetaValue.subSequence(iEnd, strMetaValue.length()).toString());
                    listP = arrayList;
                } else {
                    listP = v66.p(strMetaValue.toString());
                }
                Iterator it = listP.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    str4 = (String) next;
                    patternCompile = Pattern.compile("\\d{4}");
                    xv1.e(patternCompile, "compile(...)");
                    xv1.f(str4, "input");
                } while (!patternCompile.matcher(str4).matches());
                String str11 = (String) next;
                String str12 = str11 == null ? "" : str11;
                String string4 = c24.p0(animeSaturnProvider.metaValue(bx0Var, "Durata")).toString();
                int length = string4.length();
                for (int i4 = 0; i4 < length; i4++) {
                    if (!Character.isDigit(string4.charAt(i4))) {
                        string4 = string4.substring(0, i4);
                        xv1.e(string4, "substring(...)");
                        break;
                    }
                }
                Integer numK = j24.k(string4);
                c11 c11VarB4 = bx0Var.b0(".ag-story .story-clip");
                if (c11VarB4 != null && (strD0 = c11VarB4.d0()) != null && (string2 = c24.p0(strD0).toString()) != null) {
                    str7 = string2;
                }
                f11 f11VarA0 = bx0Var.a0(".ag-genres a.chip");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList2 = new ArrayList();
                int size = f11VarA0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = f11VarA0.get(i5);
                    i5++;
                    c11 c11Var = (c11) obj;
                    String strD3 = c11Var.d0();
                    xv1.e(strD3, "text(...)");
                    String string5 = c24.p0(strD3).toString();
                    if (string5.length() == 0) {
                        genre = null;
                        i3 = 0;
                    } else {
                        Pattern patternCompile3 = Pattern.compile("categories=(\\d+)");
                        xv1.e(patternCompile3, "compile(...)");
                        String strH3 = c11Var.h("href");
                        xv1.e(strH3, "attr(...)");
                        Matcher matcher2 = patternCompile3.matcher(strH3);
                        xv1.e(matcher2, "matcher(...)");
                        i3 = 0;
                        b92 b92VarA = b56.a(matcher2, 0, strH3);
                        genre = new Genre((b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) ? string5 : str3, string5, null, 4, null);
                    }
                    if (genre != null) {
                        arrayList2.add(genre);
                    }
                }
                List<Season> seasons = animeSaturnProvider.parseSeasons(bx0Var, str6);
                f11 f11VarA1 = bx0Var.a0(".ag-related a.ac");
                xv1.e(f11VarA1, "select(...)");
                ArrayList arrayList3 = new ArrayList();
                int size2 = f11VarA1.size();
                while (i3 < size2) {
                    Object obj2 = f11VarA1.get(i3);
                    i3++;
                    c11 c11Var2 = (c11) obj2;
                    AnimeSaturnProvider animeSaturnProvider2 = INSTANCE;
                    xv1.c(c11Var2);
                    TvShow animeCard = animeSaturnProvider2.parseAnimeCard(c11Var2);
                    if (animeCard != null) {
                        arrayList3.add(animeCard);
                    }
                }
                return new TvShow(str6, str8, str7, str12, numK, null, null, dG, str9, str10, null, null, seasons, arrayList2, null, null, arrayList3, false, 183392, null);
            } catch (Exception unused) {
                str2 = str6;
                return new TvShow(str2, "", null, null, null, null, null, null, "", null, null, null, null, null, null, null, null, false, 261884, null);
            }
        } catch (Exception unused2) {
            str2 = str5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C00691 c00691;
        if (qj0Var instanceof C00691) {
            c00691 = (C00691) qj0Var;
            int i2 = c00691.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00691.label = i2 - Integer.MIN_VALUE;
            } else {
                c00691 = new C00691(qj0Var);
            }
        } else {
            c00691 = new C00691(qj0Var);
        }
        C00691 c00692 = c00691;
        Object objFilterPage$default = c00692.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00692.label;
        try {
            if (i3 == 0) {
                o56.d(objFilterPage$default);
                c00692.label = 1;
                objFilterPage$default = filterPage$default(this, i, null, null, c00692, 6, null);
                if (objFilterPage$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objFilterPage$default);
            }
            f11 f11VarA0 = ((bx0) objFilterPage$default).a0("a.ac");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                AnimeSaturnProvider animeSaturnProvider = INSTANCE;
                xv1.c(c11Var);
                TvShow animeCard = animeSaturnProvider.parseAnimeCard(c11Var);
                if (animeCard != null) {
                    arrayList.add(animeCard);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C00701 c00701;
        if (qj0Var instanceof C00701) {
            c00701 = (C00701) qj0Var;
            int i = c00701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00701.label = i - Integer.MIN_VALUE;
            } else {
                c00701 = new C00701(qj0Var);
            }
        } else {
            c00701 = new C00701(qj0Var);
        }
        Object objResolveSaturnEmbed = c00701.result;
        Object obj = tk0.R;
        int i2 = c00701.label;
        if (i2 == 0) {
            o56.d(objResolveSaturnEmbed);
            String src = server.getSrc();
            c00701.label = 1;
            objResolveSaturnEmbed = resolveSaturnEmbed(src, c00701);
            if (objResolveSaturnEmbed == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objResolveSaturnEmbed);
        }
        return new Video((String) objResolveSaturnEmbed, null, null, null, false, false, false, 126, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        if (r12 == r0) goto L30;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r10, int r11, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.streamflixreborn.streamflix.providers.AnimeSaturnProvider.C00731
            if (r0 == 0) goto L14
            r0 = r12
            com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$search$1 r0 = (com.streamflixreborn.streamflix.providers.AnimeSaturnProvider.C00731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$search$1 r0 = new com.streamflixreborn.streamflix.providers.AnimeSaturnProvider$search$1
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r5.result
            tk0 r0 = defpackage.tk0.R
            int r1 = r5.label
            j21 r8 = defpackage.j21.R
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            defpackage.o56.d(r12)     // Catch: java.lang.Exception -> L97
            goto L66
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            defpackage.o56.d(r12)     // Catch: java.lang.Exception -> L97
            return r12
        L3a:
            defpackage.o56.d(r12)
            boolean r12 = defpackage.c24.J(r10)     // Catch: java.lang.Exception -> L97
            if (r12 == 0) goto L50
            if (r11 <= r3) goto L46
            return r8
        L46:
            r5.label = r3     // Catch: java.lang.Exception -> L97
            java.lang.Object r10 = r9.getGenreList(r5)     // Catch: java.lang.Exception -> L97
            if (r10 != r0) goto L4f
            goto L65
        L4f:
            return r10
        L50:
            java.lang.CharSequence r10 = defpackage.c24.p0(r10)     // Catch: java.lang.Exception -> L97
            java.lang.String r3 = r10.toString()     // Catch: java.lang.Exception -> L97
            r5.label = r2     // Catch: java.lang.Exception -> L97
            r4 = 0
            r6 = 4
            r7 = 0
            r1 = r9
            r2 = r11
            java.lang.Object r12 = filterPage$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L97
            if (r12 != r0) goto L66
        L65:
            return r0
        L66:
            bx0 r12 = (defpackage.bx0) r12     // Catch: java.lang.Exception -> L97
            java.lang.String r10 = "a.ac"
            f11 r10 = r12.a0(r10)     // Catch: java.lang.Exception -> L97
            java.lang.String r11 = "select(...)"
            defpackage.xv1.e(r10, r11)     // Catch: java.lang.Exception -> L97
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Exception -> L97
            r11.<init>()     // Catch: java.lang.Exception -> L97
            int r12 = r10.size()     // Catch: java.lang.Exception -> L97
            r0 = 0
        L7d:
            if (r0 >= r12) goto L96
            java.lang.Object r1 = r10.get(r0)     // Catch: java.lang.Exception -> L97
            int r0 = r0 + 1
            c11 r1 = (defpackage.c11) r1     // Catch: java.lang.Exception -> L97
            com.streamflixreborn.streamflix.providers.AnimeSaturnProvider r2 = com.streamflixreborn.streamflix.providers.AnimeSaturnProvider.INSTANCE     // Catch: java.lang.Exception -> L97
            defpackage.xv1.c(r1)     // Catch: java.lang.Exception -> L97
            com.streamflixreborn.streamflix.models.TvShow r1 = r2.parseAnimeCard(r1)     // Catch: java.lang.Exception -> L97
            if (r1 == 0) goto L7d
            r11.add(r1)     // Catch: java.lang.Exception -> L97
            goto L7d
        L96:
            return r11
        L97:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeSaturnProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
