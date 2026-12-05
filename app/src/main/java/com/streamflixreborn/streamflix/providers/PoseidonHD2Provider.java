package com.streamflixreborn.streamflix.providers;

import android.net.Uri;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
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
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.dk3;
import defpackage.e86;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.lv1;
import defpackage.mv1;
import defpackage.mx2;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.q46;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.x26;
import defpackage.xv1;
import defpackage.z82;
import defpackage.zq0;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PoseidonHD2Provider implements Provider {
    private static final String TAG = "PoseidonHD2";
    private static WebViewResolver webViewResolver;
    public static final PoseidonHD2Provider INSTANCE = new PoseidonHD2Provider();
    private static final String name = "Poseidonhd2";
    private static final String language = TranslateLanguage.SPANISH;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getDocument$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {84}, m = "getDocument")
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
            return PoseidonHD2Provider.this.getDocument(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {422}, m = "getEpisodesBySeason")
    public static final class C03701 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03701(qj0<? super C03701> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {460}, m = "getGenre")
    public static final class C03711 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03711(qj0<? super C03711> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {89}, m = "getHome")
    public static final class C03721 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03721(qj0<? super C03721> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {286, 293}, m = "getMovie")
    public static final class C03731 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03731(qj0<? super C03731> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {233}, m = "getMovies")
    public static final class C03741 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03741(qj0<? super C03741> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {502, 516}, m = "getServers")
    public static final class C03751 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03751(qj0<? super C03751> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getServers$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getServers$2", f = "PoseidonHD2Provider.kt", l = {543}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ Map<String, String> $languages;
        final /* synthetic */ List<Video.Server> $servers;
        final /* synthetic */ tw1 $videoObj;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getServers$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getServers$2$1", f = "PoseidonHD2Provider.kt", l = {528}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends v54 implements rf1 {
            final /* synthetic */ String $cyberlocker;
            final /* synthetic */ String $embedUrl;
            final /* synthetic */ String $tag;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, String str2, String str3, qj0<? super AnonymousClass1> qj0Var) {
                super(2, qj0Var);
                this.$embedUrl = str;
                this.$cyberlocker = str2;
                this.$tag = str3;
            }

            @Override // defpackage.nr
            public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
                return new AnonymousClass1(this.$embedUrl, this.$cyberlocker, this.$tag, qj0Var);
            }

            @Override // defpackage.rf1
            public final Object invoke(sk0 sk0Var, qj0<? super Video.Server> qj0Var) {
                return ((AnonymousClass1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            }

            @Override // defpackage.nr
            public final Object invokeSuspend(Object obj) {
                tk0 tk0Var = tk0.R;
                int i = this.label;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        PoseidonHD2Provider poseidonHD2Provider = PoseidonHD2Provider.INSTANCE;
                        String str = this.$embedUrl;
                        xv1.e(str, "$embedUrl");
                        this.label = 1;
                        obj = poseidonHD2Provider.resolvePlayerUrl(str, this);
                        if (obj == tk0Var) {
                            return tk0Var;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    String str2 = (String) obj;
                    if (str2 == null) {
                        str2 = this.$embedUrl;
                    }
                    xv1.c(str2);
                    if (str2.length() == 0) {
                        return null;
                    }
                    return new Video.Server(str2, c24.p0(this.$cyberlocker + " " + this.$tag).toString(), str2);
                } catch (Exception e) {
                    Log.e(PoseidonHD2Provider.TAG, "Error resolving player URL: " + this.$embedUrl, e);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, String> map, tw1 tw1Var, List<Video.Server> list, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$languages = map;
            this.$videoObj = tw1Var;
            this.$servers = list;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$languages, this.$videoObj, this.$servers, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Boolean> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            List<Video.Server> list;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : this.$languages.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    rw1 rw1VarS = this.$videoObj.s(key);
                    if (rw1VarS != null) {
                        int size = rw1VarS.R.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            tw1 tw1VarF = rw1VarS.f(i2);
                            arrayList.add(l46.a(sk0Var, null, new AnonymousClass1(tw1VarF.w("result", ""), tw1VarF.w("cyberlocker", ""), value, null), 3));
                        }
                    }
                }
                List<Video.Server> list2 = this.$servers;
                this.L$0 = list2;
                this.label = 1;
                Object objC = x26.c(arrayList, this);
                if (objC == tk0Var) {
                    return tk0Var;
                }
                list = list2;
                obj = objC;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                o56.d(obj);
            }
            return Boolean.valueOf(list.addAll(ic0.S((Iterable) obj)));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {357, 370}, m = "getTvShow")
    public static final class C03761 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03761(qj0<? super C03761> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {260}, m = "getTvShows")
    public static final class C03771 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03771(qj0<? super C03771> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$resolvePlayerUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {566}, m = "resolvePlayerUrl")
    public static final class C03781 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03781(qj0<? super C03781> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.resolvePlayerUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider", f = "PoseidonHD2Provider.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "search")
    public static final class C03791 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03791(qj0<? super C03791> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoseidonHD2Provider.this.search(null, 0, this);
        }
    }

    private PoseidonHD2Provider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getDocument(String str, qj0<? super bx0> qj0Var) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            try {
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.b(5L, timeUnit);
                tt2VarA.e(5L, timeUnit);
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getDocument$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ul3 ul3VarB = kg3Var.b(kg3Var.e);
                        if (ul3VarB.d()) {
                            String strD = ul3VarB.W.d("Location");
                            if (strD == null) {
                                strD = null;
                            }
                            if (strD != null && strD.length() != 0) {
                                String host = k24.u(strD, "http", false) ? new URL(strD).getHost() : null;
                                if (host != null && host.length() != 0) {
                                    UserPreferences userPreferences = UserPreferences.INSTANCE;
                                    if (!host.equals(userPreferences.getPoseidonDomain())) {
                                        userPreferences.getPoseidonDomain();
                                        userPreferences.setPoseidonDomain(host);
                                    }
                                }
                            }
                        }
                        return ul3VarB;
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                ck3 ck3Var = new ck3();
                ck3Var.h(str);
                ck3Var.d("User-Agent", NetworkClient.USER_AGENT);
                ck3Var.d("Referer", getBaseUrl());
                ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                if (ul3VarG.f()) {
                    wl3 wl3Var = ul3VarG.X;
                    String strQ = wl3Var != null ? wl3Var.q() : "";
                    if (!c24.w(strQ, "cf-browser-verification", false) && !c24.w(strQ, "Checking your browser", false) && !c24.w(strQ, "Just a moment...", false)) {
                        bx0 bx0VarB = mx2.b(strQ, "");
                        bx0VarB.L(INSTANCE.getBaseUrl());
                        return bx0VarB;
                    }
                }
            } catch (Exception unused) {
                Log.e(TAG, "OkHttp failed for " + str + ", trying WebView");
            }
            WebViewResolver resolver = getResolver();
            anonymousClass2.label = 1;
            obj = WebViewResolver.get$default(resolver, str, null, null, null, null, false, anonymousClass2, 62, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        bx0 bx0VarB2 = mx2.b((String) obj, "");
        bx0VarB2.L(INSTANCE.getBaseUrl());
        return bx0VarB2;
    }

    private static final Show getHome$parseNextItem(tw1 tw1Var) {
        String strW;
        String strW2;
        String strW3;
        String str;
        String str2;
        String strW4;
        tw1 tw1VarT = tw1Var.t("url");
        if (tw1VarT != null && (strW = tw1VarT.w("slug", "")) != null) {
            String strF0 = c24.f0(strW, "/", strW);
            tw1 tw1VarT2 = tw1Var.t("titles");
            if (tw1VarT2 == null || (strW2 = tw1VarT2.w("name", "")) == null) {
                strW2 = tw1Var.w("title", "");
            }
            String str3 = strW2;
            if (str3 != null) {
                tw1 tw1VarT3 = tw1Var.t("images");
                if (tw1VarT3 == null || (strW3 = tw1VarT3.w("poster", "")) == null) {
                    strW3 = tw1Var.w("image", "");
                }
                if (strW3 == null) {
                    strW3 = "";
                }
                String queryParameter = Uri.parse(strW3).getQueryParameter("url");
                if (queryParameter != null) {
                    strW3 = queryParameter;
                }
                if (k24.u(strW3, "http", false)) {
                    str = strW3;
                } else if (strW3.length() > 0) {
                    strW3 = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strW3, '/'));
                    str = strW3;
                } else {
                    str = null;
                }
                if (tw1VarT3 == null || (strW4 = tw1VarT3.w("backdrop", "")) == null) {
                    str2 = null;
                } else {
                    if (!k24.u(strW4, "http", false)) {
                        strW4 = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strW4, '/'));
                    }
                    str2 = strW4;
                }
                String strW5 = tw1Var.w("releaseDate", "");
                xv1.e(strW5, "optString(...)");
                String strM0 = c24.m0(4, strW5);
                if (strM0.length() == 0) {
                    String strW6 = tw1Var.w(TMDb3.Params.Key.YEAR, "");
                    strM0 = strW6.length() == 0 ? null : strW6;
                }
                if (c24.w(strW, "movies/", false) || c24.w(strW, "pelicula/", false)) {
                    return new Movie(strF0, str3, null, strM0, null, null, null, null, str, str2, null, null, null, null, null, null, false, 130292, null);
                }
                if (c24.w(strW, "series/", false) || c24.w(strW, "serie/", false)) {
                    return new TvShow(strF0, str3, null, strM0, null, null, null, null, str, str2, null, null, null, null, null, null, null, false, 261364, null);
                }
            }
        }
        return null;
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
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolvePlayerUrl(String str, qj0<? super String> qj0Var) {
        C03781 c03781;
        Object obj;
        String strR;
        if (qj0Var instanceof C03781) {
            c03781 = (C03781) qj0Var;
            int i = c03781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03781.label = i - Integer.MIN_VALUE;
            } else {
                c03781 = new C03781(qj0Var);
            }
        } else {
            c03781 = new C03781(qj0Var);
        }
        Object objG = c03781.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03781.label;
        try {
            if (i2 == 0) {
                o56.d(objG);
                if (!c24.w(str, "player.".concat(c24.S(UserPreferences.INSTANCE.getPoseidonDomain(), "www.")), false)) {
                    return str;
                }
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.b(5L, timeUnit);
                tt2VarA.e(5L, timeUnit);
                tt2VarA.h = true;
                ut2 ut2Var = new ut2(tt2VarA);
                ck3 ck3Var = new ck3();
                ck3Var.h(str);
                ck3Var.d("Referer", getBaseUrl());
                ck3Var.d("User-Agent", NetworkClient.USER_AGENT);
                dk3 dk3VarB = ck3Var.b();
                zq0 zq0Var = jw0.b;
                PoseidonHD2Provider$resolvePlayerUrl$response$1 poseidonHD2Provider$resolvePlayerUrl$response$1 = new PoseidonHD2Provider$resolvePlayerUrl$response$1(ut2Var, dk3VarB, null);
                c03781.L$0 = str;
                c03781.label = 1;
                objG = l46.g(zq0Var, poseidonHD2Provider$resolvePlayerUrl$response$1, c03781);
                if (objG == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objG);
            }
            wl3 wl3Var = ((ul3) objG).X;
            String str2 = "";
            String strQ = wl3Var != null ? wl3Var.q() : "";
            if (!c24.w(strQ, "cf-browser-verification", false) && !c24.w(strQ, "Just a moment...", false)) {
                bx0 bx0VarB = mx2.b(strQ, "");
                c11 c11VarB0 = bx0VarB.b0("iframe");
                String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
                if (strH != null && strH.length() != 0 && k24.u(strH, "http", false)) {
                    return strH;
                }
                f11 f11VarA0 = bx0VarB.a0("script");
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
                    strR = ((c11) obj).R();
                    xv1.e(strR, "data(...)");
                } while (!c24.w(strR, "var url =", false));
                c11 c11Var = (c11) obj;
                String strR2 = c11Var != null ? c11Var.R() : null;
                Pattern patternCompile = Pattern.compile("var url\\s*=\\s*['\"](https?://[^'\"]+)['\"]");
                xv1.e(patternCompile, "compile(...)");
                if (strR2 != null) {
                    str2 = strR2;
                }
                Matcher matcher = patternCompile.matcher(str2);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, str2);
                String str3 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
                if (str3 != null && str3.length() != 0) {
                    return str3;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return t00.z("https://", UserPreferences.INSTANCE.getPoseidonDomain());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C03701 c03701;
        String strH0;
        String str2;
        if (qj0Var instanceof C03701) {
            c03701 = (C03701) qj0Var;
            int i = c03701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03701.label = i - Integer.MIN_VALUE;
            } else {
                c03701 = new C03701(qj0Var);
            }
        } else {
            c03701 = new C03701(qj0Var);
        }
        Object document = c03701.result;
        Object obj = tk0.R;
        int i2 = c03701.label;
        if (i2 == 0) {
            o56.d(document);
            String strI0 = c24.i0(str, "/temporada", str);
            strH0 = c24.h0(str, "/");
            String strF = sc0.f(getBaseUrl(), "/serie/", strI0);
            c03701.L$0 = strH0;
            c03701.label = 1;
            document = getDocument(strF, c03701);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strH0 = (String) c03701.L$0;
            o56.d(document);
        }
        c11 c11VarB0 = ((bx0) document).b0("script#__NEXT_DATA__");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR != null) {
            tw1 tw1VarI = new tw1(strR).i("props").i("pageProps");
            tw1 tw1VarI2 = tw1VarI.a.containsKey("thisSerie") ? tw1VarI.i("thisSerie") : tw1VarI.t("serie");
            rw1 rw1VarS = tw1VarI2 != null ? tw1VarI2.s("seasons") : null;
            if (rw1VarS != null) {
                int size = rw1VarS.R.size();
                for (int i3 = 0; i3 < size; i3++) {
                    tw1 tw1VarF = rw1VarS.f(i3);
                    if (xv1.a(String.valueOf(tw1VarF.r(0, "number")), strH0)) {
                        rw1 rw1VarS2 = tw1VarF.s("episodes");
                        if (rw1VarS2 == null) {
                            break;
                        }
                        mv1 mv1VarH = q46.h(0, rw1VarS2.R.size());
                        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                        Iterator it = mv1VarH.iterator();
                        while (true) {
                            lv1 lv1Var = (lv1) it;
                            if (!lv1Var.T) {
                                return arrayList;
                            }
                            tw1 tw1VarF2 = rw1VarS2.f(lv1Var.nextInt());
                            tw1 tw1VarT = tw1VarF2.t("url");
                            String strW = tw1VarT != null ? tw1VarT.w("slug", "") : null;
                            if (strW == null) {
                                strW = "";
                            }
                            String strW2 = tw1VarF2.w("image", "");
                            xv1.c(strW2);
                            String queryParameter = Uri.parse(strW2).getQueryParameter("url");
                            if (queryParameter != null) {
                                strW2 = queryParameter;
                            }
                            if (k24.u(strW2, "http", false)) {
                                str2 = strW2;
                            } else if (strW2.length() > 0) {
                                strW2 = t00.p(INSTANCE.getBaseUrl(), c24.u0(strW2, '/'));
                                str2 = strW2;
                            } else {
                                str2 = null;
                            }
                            String strQ = k24.q(k24.q(c24.S(strW, "series/"), "/seasons/", "/temporada/", false), "/episodes/", "/episodio/", false);
                            int iR = tw1VarF2.r(0, "number");
                            String strW3 = tw1VarF2.w("title", "");
                            String strW4 = tw1VarF2.w("releaseDate", "");
                            xv1.e(strW4, "optString(...)");
                            arrayList.add(new Episode(strQ, iR, strW3, c24.m0(10, strW4), str2, null, null, null, 224, null));
                        }
                    }
                }
            }
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c4 A[PHI: r12
  0x00c4: PHI (r12v8 java.lang.String) = (r12v6 java.lang.String), (r12v20 java.lang.String) binds: [B:36:0x00d4, B:29:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102 A[PHI: r6
  0x0102: PHI (r6v20 java.lang.String) = (r6v14 java.lang.String), (r6v16 java.lang.String) binds: [B:49:0x0100, B:53:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03711 c03711;
        String strF;
        String strE;
        String id;
        String strD0;
        String str2;
        c11 c11VarB0;
        String strF2;
        String queryParameter;
        String str3;
        String strS;
        Object tvShow;
        String str4 = str;
        if (qj0Var instanceof C03711) {
            c03711 = (C03711) qj0Var;
            int i2 = c03711.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03711.label = i2 - Integer.MIN_VALUE;
            } else {
                c03711 = new C03711(qj0Var);
            }
        } else {
            c03711 = new C03711(qj0Var);
        }
        Object document = c03711.result;
        Object obj = tk0.R;
        int i3 = c03711.label;
        if (i3 == 0) {
            o56.d(document);
            if (i == 1) {
                strF = sc0.f(c24.s0(getBaseUrl(), '/'), "/genero/", str4);
            } else {
                strF = c24.s0(getBaseUrl(), '/') + "/genero/" + str4 + "/page/" + i;
            }
            c03711.L$0 = str4;
            c03711.label = 1;
            document = getDocument(strF, c03711);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c03711.L$0;
            o56.d(document);
        }
        f11 f11VarA0 = ((bx0) document).a0("li.TPostMv, article.TPost, div.TPost, div.col article");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB1 = c11Var.b0("a");
            Object obj3 = null;
            if (c11VarB1 != null) {
                String strH = c11VarB1.h("href");
                c11 c11VarB2 = c11Var.b0(".Title");
                if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                    c11 c11VarB3 = c11Var.b0("h3");
                    strD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                    if (strD0 != null) {
                        str2 = strD0;
                        c11VarB0 = c11Var.b0("img");
                        if (c11VarB0 != null) {
                            strF2 = c11VarB0.h("src");
                        } else {
                            strF2 = null;
                        }
                        if (strF2 == null) {
                            strF2 = "";
                        }
                        queryParameter = Uri.parse(strF2).getQueryParameter("url");
                        if (queryParameter != null) {
                            strF2 = queryParameter;
                        }
                        if (!k24.u(strF2, "http", false)) {
                            str3 = strF2;
                        } else if (strF2.length() > 0) {
                            strF2 = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF2, '/'));
                            str3 = strF2;
                        } else {
                            str3 = null;
                        }
                        xv1.c(strH);
                        strS = c24.S(c24.S(strH, "/pelicula/"), "/serie/");
                        if (c24.w(strH, "/pelicula/", false)) {
                            tvShow = new Movie(strS, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, false, 130812, null);
                        } else if (c24.w(strH, "/serie/", false)) {
                            tvShow = new TvShow(strS, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, false, 261884, null);
                        }
                        obj3 = tvShow;
                    }
                } else {
                    str2 = strD0;
                    c11VarB0 = c11Var.b0("img");
                    if (c11VarB0 != null) {
                        strF2 = c11VarB0.h("src");
                    } else {
                        strF2 = null;
                    }
                    if (strF2 == null) {
                        strF2 = "";
                    }
                    queryParameter = Uri.parse(strF2).getQueryParameter("url");
                    if (queryParameter != null) {
                        strF2 = queryParameter;
                    }
                    if (!k24.u(strF2, "http", false)) {
                        str3 = strF2;
                    } else if (strF2.length() > 0) {
                        strF2 = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF2, '/'));
                        str3 = strF2;
                    } else {
                        str3 = null;
                    }
                    xv1.c(strH);
                    strS = c24.S(c24.S(strH, "/pelicula/"), "/serie/");
                    if (c24.w(strH, "/pelicula/", false)) {
                        tvShow = new Movie(strS, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, false, 130812, null);
                    } else if (c24.w(strH, "/serie/", false)) {
                        tvShow = new TvShow(strS, str2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    obj3 = tvShow;
                }
            }
            if (obj3 != null) {
                arrayListU.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj4 = arrayListU.get(i5);
            i5++;
            Show show = (Show) obj4;
            if (show instanceof Movie) {
                id = ((Movie) show).getId();
            } else {
                xv1.d(show, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.TvShow");
                id = ((TvShow) show).getId();
            }
            if (hashSet.add(id)) {
                arrayList.add(obj4);
            }
        }
        if (str4.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(str4.charAt(0));
            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
            strE = sc0.e(str4, 1, "substring(...)", sb);
        } else {
            strE = str4;
        }
        return new Genre(str4, strE, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03721 c03721;
        TvShow tvShow;
        if (qj0Var instanceof C03721) {
            c03721 = (C03721) qj0Var;
            int i = c03721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03721.label = i - Integer.MIN_VALUE;
            } else {
                c03721 = new C03721(qj0Var);
            }
        } else {
            c03721 = new C03721(qj0Var);
        }
        Object document = c03721.result;
        Object obj = tk0.R;
        int i2 = c03721.label;
        if (i2 == 0) {
            o56.d(document);
            String baseUrl = getBaseUrl();
            c03721.label = 1;
            document = getDocument(baseUrl, c03721);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        c11 c11VarB0 = ((bx0) document).b0("script#__NEXT_DATA__");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR == null) {
            return j21.R;
        }
        tw1 tw1VarI = new tw1(strR).i("props").i("pageProps");
        ArrayList arrayList = new ArrayList();
        for (qw2 qw2Var : jc0.v(new qw2("tabLastMovies", "Últimas películas"), new qw2("tabTopMovies", "Películas destacadas"), new qw2("tabLastReleasedMovies", "Estrenos de películas"))) {
            String str = (String) qw2Var.R;
            String str2 = (String) qw2Var.S;
            rw1 rw1VarS = tw1VarI.s(str);
            if (rw1VarS != null) {
                mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it;
                    if (!lv1Var.T) {
                        break;
                    }
                    Show home$parseNextItem = getHome$parseNextItem(rw1VarS.f(lv1Var.nextInt()));
                    if (home$parseNextItem != null) {
                        arrayList2.add(home$parseNextItem);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(new Category(str2, arrayList2));
                }
            }
        }
        rw1 rw1VarS2 = tw1VarI.s("series");
        if (rw1VarS2 != null) {
            mv1 mv1VarH2 = q46.h(0, rw1VarS2.R.size());
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = mv1VarH2.iterator();
            while (true) {
                lv1 lv1Var2 = (lv1) it2;
                if (!lv1Var2.T) {
                    break;
                }
                Show home$parseNextItem2 = getHome$parseNextItem(rw1VarS2.f(lv1Var2.nextInt()));
                if (home$parseNextItem2 != null) {
                    arrayList3.add(home$parseNextItem2);
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(new Category("Últimas series", arrayList3));
            }
        }
        rw1 rw1VarS3 = tw1VarI.s("topSeriesDay");
        if (rw1VarS3 != null) {
            mv1 mv1VarH3 = q46.h(0, rw1VarS3.R.size());
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = mv1VarH3.iterator();
            while (true) {
                lv1 lv1Var3 = (lv1) it3;
                if (!lv1Var3.T) {
                    break;
                }
                Show home$parseNextItem3 = getHome$parseNextItem(rw1VarS3.f(lv1Var3.nextInt()));
                if (home$parseNextItem3 != null) {
                    arrayList4.add(home$parseNextItem3);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(new Category("Series destacadas (Hoy)", arrayList4));
            }
        }
        rw1 rw1VarS4 = tw1VarI.s("episodes");
        if (rw1VarS4 != null) {
            mv1 mv1VarH4 = q46.h(0, rw1VarS4.R.size());
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = mv1VarH4.iterator();
            while (true) {
                lv1 lv1Var4 = (lv1) it4;
                if (!lv1Var4.T) {
                    break;
                }
                tw1 tw1VarF = rw1VarS4.f(lv1Var4.nextInt());
                tw1 tw1VarT = tw1VarF.t("url");
                String strW = tw1VarT != null ? tw1VarT.w("slug", "") : null;
                if (strW == null) {
                    tvShow = null;
                } else {
                    String strF0 = c24.f0(strW, "series/", strW);
                    String strI0 = c24.i0(strF0, "/seasons", strF0);
                    String strW2 = tw1VarF.w("title", "");
                    String strW3 = tw1VarF.w("image", "");
                    xv1.c(strW3);
                    String queryParameter = Uri.parse(strW3).getQueryParameter("url");
                    if (queryParameter != null) {
                        strW3 = queryParameter;
                    }
                    if (!k24.u(strW3, "http", false)) {
                        strW3 = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strW3, '/'));
                    }
                    String str3 = strW3;
                    xv1.c(strW2);
                    tvShow = new TvShow(strI0, strW2, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, false, 261884, null);
                }
                if (tvShow != null) {
                    arrayList5.add(tvShow);
                }
            }
            if (!arrayList5.isEmpty()) {
                arrayList.add(new Category("Últimos episodios", arrayList5));
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/_next/image?url=%2F_next%2Fstatic%2Fmedia%2Fposeidonhd2.86e0c298.png&w=640&q=75");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:102:0x02da  */
    /* JADX WARN: Code duplicated, block: B:113:0x0313  */
    /* JADX WARN: Code duplicated, block: B:115:0x031b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0323  */
    /* JADX WARN: Code duplicated, block: B:118:0x0326  */
    /* JADX WARN: Code duplicated, block: B:121:0x0330  */
    /* JADX WARN: Code duplicated, block: B:122:0x0337  */
    /* JADX WARN: Code duplicated, block: B:124:0x033a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0348  */
    /* JADX WARN: Code duplicated, block: B:131:0x0351  */
    /* JADX WARN: Code duplicated, block: B:132:0x0354  */
    /* JADX WARN: Code duplicated, block: B:134:0x035a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0377  */
    /* JADX WARN: Code duplicated, block: B:138:0x039a  */
    /* JADX WARN: Code duplicated, block: B:166:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0166  */
    /* JADX WARN: Code duplicated, block: B:59:0x016e A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:64:0x0190 A[Catch: Exception -> 0x012a, LOOP:1: B:62:0x018a->B:64:0x0190, LOOP_END, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0213  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x023a A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0256 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x025f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0288 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x028c A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02a8 A[Catch: Exception -> 0x012a, TryCatch #2 {Exception -> 0x012a, blocks: (B:37:0x00e9, B:39:0x0101, B:41:0x0107, B:42:0x0114, B:44:0x011a, B:49:0x012f, B:51:0x0133, B:53:0x014d, B:55:0x015d, B:57:0x0168, B:59:0x016e, B:61:0x0179, B:62:0x018a, B:64:0x0190, B:65:0x01b3, B:68:0x01bb, B:70:0x01c1, B:71:0x01ce, B:73:0x01d4, B:75:0x01ee, B:77:0x01f9, B:80:0x0215, B:82:0x021b, B:84:0x0221, B:85:0x022a, B:87:0x0230, B:89:0x023a, B:91:0x0256, B:93:0x0261, B:104:0x02dd, B:95:0x0288, B:97:0x028c, B:99:0x02a8, B:101:0x02b3, B:105:0x02e2), top: B:155:0x00e9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [j21] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C03731 c03731;
        PoseidonHD2Provider poseidonHD2Provider;
        tw1 tw1VarI;
        char c;
        PoseidonHD2Provider poseidonHD2Provider2;
        String str2;
        String str3;
        String str4;
        tw1 tw1VarT;
        String strW;
        String str5;
        tw1 tw1VarT2;
        String strW2;
        String queryParameter;
        String strF;
        TMDb3.Result<TMDb3.Video> videos;
        String str6;
        String posterPath;
        String original;
        String backdropPath;
        String original2;
        ArrayList arrayList;
        TMDb3.Credits credits;
        ?? arrayList2;
        ?? r32;
        TMDb3.PageResult<TMDb3.MultiItem> recommendations;
        List<TMDb3.MultiItem> results;
        Object obj;
        Object tvShow;
        String posterPath2;
        String w500;
        String posterPath3;
        String w501;
        List<TMDb3.Cast> cast;
        List<TMDb3.Video> results2;
        Object next;
        String str7 = str;
        if (qj0Var instanceof C03731) {
            c03731 = (C03731) qj0Var;
            int i = c03731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03731.label = i - Integer.MIN_VALUE;
            } else {
                c03731 = new C03731(qj0Var);
            }
        } else {
            c03731 = new C03731(qj0Var);
        }
        Object document = c03731.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03731.label;
        if (i2 == 0) {
            o56.d(document);
            String strF2 = sc0.f(c24.s0(getBaseUrl(), '/'), "/pelicula/", str7);
            c03731.L$0 = this;
            c03731.L$1 = str7;
            c03731.label = 1;
            document = getDocument(strF2, c03731);
            if (document != tk0Var) {
                poseidonHD2Provider = this;
            }
            return tk0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tw1VarI = (tw1) c03731.L$2;
            str2 = (String) c03731.L$1;
            poseidonHD2Provider2 = (PoseidonHD2Provider) c03731.L$0;
            try {
                o56.d(document);
                str3 = str2;
                c = '/';
                try {
                    TMDb3.Movie.Detail detail = (TMDb3.Movie.Detail) document;
                    String title = detail.getTitle();
                    String overview = detail.getOverview();
                    String releaseDate = detail.getReleaseDate();
                    Integer runtime = detail.getRuntime();
                    videos = detail.getVideos();
                    if (videos != null || (results2 = videos.getResults()) == null) {
                        str6 = null;
                    } else {
                        Iterator it = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$getMovie$lambda$26$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                String publishedAt = ((TMDb3.Video) t).getPublishedAt();
                                if (publishedAt == null) {
                                    publishedAt = "";
                                }
                                String publishedAt2 = ((TMDb3.Video) t2).getPublishedAt();
                                return d76.b(publishedAt, publishedAt2 != null ? publishedAt2 : "");
                            }
                        }, results2).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((TMDb3.Video) next).getSite() != TMDb3.Video.VideoSite.YOUTUBE);
                        TMDb3.Video video = (TMDb3.Video) next;
                        if (video != null) {
                            str6 = "https://www.youtube.com/watch?v=" + video.getKey();
                        } else {
                            str6 = null;
                        }
                    }
                    Double d = new Double(detail.getVoteAverage());
                    posterPath = detail.getPosterPath();
                    if (posterPath != null) {
                        original = TMDb3.INSTANCE.getOriginal(posterPath);
                    } else {
                        original = null;
                    }
                    backdropPath = detail.getBackdropPath();
                    if (backdropPath != null) {
                        original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                    } else {
                        original2 = null;
                    }
                    List<TMDb3.Genre> genres = detail.getGenres();
                    arrayList = new ArrayList(kc0.B(genres, 10));
                    for (TMDb3.Genre genre : genres) {
                        arrayList.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                    }
                    credits = detail.getCredits();
                    arrayList2 = j21.R;
                    if (credits != null || (cast = credits.getCast()) == null) {
                        r32 = arrayList2;
                    } else {
                        ArrayList arrayList3 = new ArrayList(kc0.B(cast, 10));
                        for (TMDb3.Cast cast2 : cast) {
                            String strValueOf = String.valueOf(cast2.getId());
                            String name2 = cast2.getName();
                            String profilePath = cast2.getProfilePath();
                            arrayList3.add(new People(strValueOf, name2, profilePath != null ? TMDb3.INSTANCE.getW500(profilePath) : null, null, null, null, null, null, 248, null));
                        }
                        r32 = arrayList3;
                    }
                    recommendations = detail.getRecommendations();
                    if (recommendations != null && (results = recommendations.getResults()) != null) {
                        arrayList2 = new ArrayList();
                        for (TMDb3.MultiItem multiItem : results) {
                            if (multiItem instanceof TMDb3.Movie) {
                                String strValueOf2 = String.valueOf(((TMDb3.Movie) multiItem).getId());
                                String title2 = ((TMDb3.Movie) multiItem).getTitle();
                                posterPath3 = ((TMDb3.Movie) multiItem).getPosterPath();
                                if (posterPath3 != null) {
                                    w501 = TMDb3.INSTANCE.getW500(posterPath3);
                                } else {
                                    w501 = null;
                                }
                                tvShow = new Movie(strValueOf2, title2, null, null, null, null, null, null, w501, null, null, null, null, null, null, null, false, 130812, null);
                            } else {
                                if (multiItem instanceof TMDb3.Tv) {
                                    String strValueOf3 = String.valueOf(((TMDb3.Tv) multiItem).getId());
                                    String name3 = ((TMDb3.Tv) multiItem).getName();
                                    posterPath2 = ((TMDb3.Tv) multiItem).getPosterPath();
                                    if (posterPath2 != null) {
                                        w500 = TMDb3.INSTANCE.getW500(posterPath2);
                                    } else {
                                        w500 = null;
                                    }
                                    tvShow = new TvShow(strValueOf3, name3, null, null, null, null, null, null, w500, null, null, null, null, null, null, null, null, false, 261884, null);
                                } else {
                                    obj = null;
                                }
                                if (obj != null) {
                                    arrayList2.add(obj);
                                }
                            }
                            obj = tvShow;
                            if (obj != null) {
                                arrayList2.add(obj);
                            }
                        }
                    }
                    return new Movie(str3, title, overview, releaseDate, runtime, str6, null, d, original, original2, null, null, arrayList, null, r32, arrayList2, false, 76864, null);
                } catch (Exception unused) {
                    str2 = str3;
                    poseidonHD2Provider = poseidonHD2Provider2;
                    str4 = str2;
                    tw1VarT = tw1VarI.t("titles");
                    if (tw1VarT != null) {
                        strW = tw1VarI.w("title", "");
                    } else {
                        strW = tw1VarI.w("title", "");
                    }
                    if (strW == null) {
                        str5 = "";
                    } else {
                        str5 = strW;
                    }
                    tw1VarT2 = tw1VarI.t("images");
                    if (tw1VarT2 != null) {
                        strW2 = tw1VarT2.w("poster", "");
                    } else {
                        strW2 = null;
                    }
                    if (strW2 == null) {
                        strW2 = "";
                    }
                    queryParameter = Uri.parse(strW2).getQueryParameter("url");
                    if (queryParameter != null) {
                        strW2 = queryParameter;
                    }
                    if (k24.u(strW2, "http", false)) {
                        strF = strW2;
                    } else if (strW2.length() > 0) {
                        strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
                    } else {
                        strF = null;
                    }
                    String strW3 = tw1VarI.w("overview", "");
                    String strW4 = tw1VarI.w("releaseDate", "");
                    xv1.e(strW4, "optString(...)");
                    String strM0 = c24.m0(10, strW4);
                    tw1 tw1VarT3 = tw1VarI.t("rate");
                    return new Movie(str4, str5, strW3, strM0, null, null, null, new Double(tw1VarT3 != null ? tw1VarT3.q("average", 0.0d) : 0.0d), strF, null, null, null, null, null, null, null, false, 130672, null);
                }
            } catch (Exception unused2) {
                c = '/';
                poseidonHD2Provider = poseidonHD2Provider2;
                str4 = str2;
                tw1VarT = tw1VarI.t("titles");
                if (tw1VarT != null) {
                    strW = tw1VarI.w("title", "");
                } else {
                    strW = tw1VarI.w("title", "");
                }
                if (strW == null) {
                    str5 = "";
                } else {
                    str5 = strW;
                }
                tw1VarT2 = tw1VarI.t("images");
                if (tw1VarT2 != null) {
                    strW2 = tw1VarT2.w("poster", "");
                } else {
                    strW2 = null;
                }
                if (strW2 == null) {
                    strW2 = "";
                }
                queryParameter = Uri.parse(strW2).getQueryParameter("url");
                if (queryParameter != null) {
                    strW2 = queryParameter;
                }
                if (k24.u(strW2, "http", false)) {
                    strF = strW2;
                } else if (strW2.length() > 0) {
                    strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
                } else {
                    strF = null;
                }
                String strW5 = tw1VarI.w("overview", "");
                String strW6 = tw1VarI.w("releaseDate", "");
                xv1.e(strW6, "optString(...)");
                String strM1 = c24.m0(10, strW6);
                tw1 tw1VarT4 = tw1VarI.t("rate");
                return new Movie(str4, str5, strW5, strM1, null, null, null, new Double(tw1VarT4 != null ? tw1VarT4.q("average", 0.0d) : 0.0d), strF, null, null, null, null, null, null, null, false, 130672, null);
            }
        }
        str7 = (String) c03731.L$1;
        poseidonHD2Provider = (PoseidonHD2Provider) c03731.L$0;
        o56.d(document);
        String str8 = str7;
        bx0 bx0Var = (bx0) document;
        c11 c11VarB0 = bx0Var.b0("script#__NEXT_DATA__");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR == null) {
            c11 c11VarB1 = bx0Var.b0("h1");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            return new Movie(str8, strD0 == null ? "" : strD0, bx0Var.a0(".Description p").l(), null, null, null, null, null, bx0Var.a0(".Image img").e("src"), null, null, null, null, null, null, null, false, 130808, null);
        }
        tw1VarI = new tw1(strR).i("props").i("pageProps").i("thisMovie");
        String strW7 = tw1VarI.w("TMDbId", "");
        xv1.c(strW7);
        if (strW7.length() <= 0) {
            c = '/';
            str4 = str8;
            tw1VarT = tw1VarI.t("titles");
            if (tw1VarT != null || (strW = tw1VarT.w("name", "")) == null) {
                strW = tw1VarI.w("title", "");
            }
            if (strW == null) {
                str5 = "";
            } else {
                str5 = strW;
            }
            tw1VarT2 = tw1VarI.t("images");
            if (tw1VarT2 != null) {
                strW2 = tw1VarT2.w("poster", "");
            } else {
                strW2 = null;
            }
            if (strW2 == null) {
                strW2 = "";
            }
            queryParameter = Uri.parse(strW2).getQueryParameter("url");
            if (queryParameter != null) {
                strW2 = queryParameter;
            }
            if (k24.u(strW2, "http", false)) {
                strF = strW2;
            } else if (strW2.length() > 0) {
                strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
            } else {
                strF = null;
            }
            String strW8 = tw1VarI.w("overview", "");
            String strW9 = tw1VarI.w("releaseDate", "");
            xv1.e(strW9, "optString(...)");
            String strM2 = c24.m0(10, strW9);
            tw1 tw1VarT5 = tw1VarI.t("rate");
            return new Movie(str4, str5, strW8, strM2, null, null, null, new Double(tw1VarT5 != null ? tw1VarT5.q("average", 0.0d) : 0.0d), strF, null, null, null, null, null, null, null, false, 130672, null);
        }
        try {
            TMDb3.Movies movies = TMDb3.Movies.INSTANCE;
            int i3 = Integer.parseInt(strW7);
            c = '/';
            try {
                List<? extends TMDb3.Params.AppendToResponse.Movie> listV = jc0.v(TMDb3.Params.AppendToResponse.Movie.CREDITS, TMDb3.Params.AppendToResponse.Movie.RECOMMENDATIONS, TMDb3.Params.AppendToResponse.Movie.VIDEOS);
                String language2 = poseidonHD2Provider.getLanguage();
                c03731.L$0 = poseidonHD2Provider;
                c03731.L$1 = str8;
                c03731.L$2 = tw1VarI;
                c03731.label = 2;
                document = movies.details(i3, listV, language2, c03731);
                if (document != tk0Var) {
                    poseidonHD2Provider2 = poseidonHD2Provider;
                    str3 = str8;
                    TMDb3.Movie.Detail detail2 = (TMDb3.Movie.Detail) document;
                    String title3 = detail2.getTitle();
                    String overview2 = detail2.getOverview();
                    String releaseDate2 = detail2.getReleaseDate();
                    Integer runtime2 = detail2.getRuntime();
                    videos = detail2.getVideos();
                    if (videos != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    Double d2 = new Double(detail2.getVoteAverage());
                    posterPath = detail2.getPosterPath();
                    if (posterPath != null) {
                        original = TMDb3.INSTANCE.getOriginal(posterPath);
                    } else {
                        original = null;
                    }
                    backdropPath = detail2.getBackdropPath();
                    if (backdropPath != null) {
                        original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                    } else {
                        original2 = null;
                    }
                    List<TMDb3.Genre> genres2 = detail2.getGenres();
                    arrayList = new ArrayList(kc0.B(genres2, 10));
                    while (r4.hasNext()) {
                        arrayList.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                    }
                    credits = detail2.getCredits();
                    arrayList2 = j21.R;
                    if (credits != null) {
                        r32 = arrayList2;
                    } else {
                        r32 = arrayList2;
                    }
                    recommendations = detail2.getRecommendations();
                    if (recommendations != null) {
                        arrayList2 = new ArrayList();
                        while (r2.hasNext()) {
                            if (multiItem instanceof TMDb3.Movie) {
                                String strValueOf4 = String.valueOf(((TMDb3.Movie) multiItem).getId());
                                String title4 = ((TMDb3.Movie) multiItem).getTitle();
                                posterPath3 = ((TMDb3.Movie) multiItem).getPosterPath();
                                if (posterPath3 != null) {
                                    w501 = TMDb3.INSTANCE.getW500(posterPath3);
                                } else {
                                    w501 = null;
                                }
                                tvShow = new Movie(strValueOf4, title4, null, null, null, null, null, null, w501, null, null, null, null, null, null, null, false, 130812, null);
                            } else {
                                if (multiItem instanceof TMDb3.Tv) {
                                    String strValueOf5 = String.valueOf(((TMDb3.Tv) multiItem).getId());
                                    String name4 = ((TMDb3.Tv) multiItem).getName();
                                    posterPath2 = ((TMDb3.Tv) multiItem).getPosterPath();
                                    if (posterPath2 != null) {
                                        w500 = TMDb3.INSTANCE.getW500(posterPath2);
                                    } else {
                                        w500 = null;
                                    }
                                    tvShow = new TvShow(strValueOf5, name4, null, null, null, null, null, null, w500, null, null, null, null, null, null, null, null, false, 261884, null);
                                } else {
                                    obj = null;
                                }
                                if (obj != null) {
                                    arrayList2.add(obj);
                                }
                            }
                            obj = tvShow;
                            if (obj != null) {
                                arrayList2.add(obj);
                            }
                        }
                    }
                    return new Movie(str3, title3, overview2, releaseDate2, runtime2, str6, null, d2, original, original2, null, null, arrayList, null, r32, arrayList2, false, 76864, null);
                }
                return tk0Var;
            } catch (Exception unused3) {
                poseidonHD2Provider2 = poseidonHD2Provider;
                str2 = str8;
                poseidonHD2Provider = poseidonHD2Provider2;
                str4 = str2;
                tw1VarT = tw1VarI.t("titles");
                if (tw1VarT != null) {
                    strW = tw1VarI.w("title", "");
                } else {
                    strW = tw1VarI.w("title", "");
                }
                if (strW == null) {
                    str5 = "";
                } else {
                    str5 = strW;
                }
                tw1VarT2 = tw1VarI.t("images");
                if (tw1VarT2 != null) {
                    strW2 = tw1VarT2.w("poster", "");
                } else {
                    strW2 = null;
                }
                if (strW2 == null) {
                    strW2 = "";
                }
                queryParameter = Uri.parse(strW2).getQueryParameter("url");
                if (queryParameter != null) {
                    strW2 = queryParameter;
                }
                if (k24.u(strW2, "http", false)) {
                    strF = strW2;
                } else if (strW2.length() > 0) {
                    strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
                } else {
                    strF = null;
                }
                String strW10 = tw1VarI.w("overview", "");
                String strW11 = tw1VarI.w("releaseDate", "");
                xv1.e(strW11, "optString(...)");
                String strM3 = c24.m0(10, strW11);
                tw1 tw1VarT6 = tw1VarI.t("rate");
                return new Movie(str4, str5, strW10, strM3, null, null, null, new Double(tw1VarT6 != null ? tw1VarT6.q("average", 0.0d) : 0.0d), strF, null, null, null, null, null, null, null, false, 130672, null);
            }
        } catch (Exception unused4) {
            c = '/';
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[PHI: r12
  0x00b5: PHI (r12v8 java.lang.String) = (r12v6 java.lang.String), (r12v21 java.lang.String) binds: [B:39:0x00c5, B:32:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3 A[PHI: r12
  0x00f3: PHI (r12v17 java.lang.String) = (r12v14 java.lang.String), (r12v16 java.lang.String) binds: [B:52:0x00f1, B:56:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C03741 c03741;
        String strD0;
        c11 c11VarB0;
        String strF;
        String queryParameter;
        String str;
        if (qj0Var instanceof C03741) {
            c03741 = (C03741) qj0Var;
            int i2 = c03741.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03741.label = i2 - Integer.MIN_VALUE;
            } else {
                c03741 = new C03741(qj0Var);
            }
        } else {
            c03741 = new C03741(qj0Var);
        }
        Object document = c03741.result;
        Object obj = tk0.R;
        int i3 = c03741.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(document);
            String strP = i == 1 ? t00.p(c24.s0(getBaseUrl(), '/'), "/peliculas") : cd2.m(i, c24.s0(getBaseUrl(), '/'), "/peliculas/page/");
            c03741.label = 1;
            document = getDocument(strP, c03741);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        f11 f11VarA0 = ((bx0) document).a0("li.TPostMv, article.TPost, div.TPost, div.col article");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB1 = c11Var.b0("a");
            Object movie = null;
            if (c11VarB1 != null) {
                String strH = c11VarB1.h("href");
                xv1.c(strH);
                if (c24.w(strH, "/pelicula/", false)) {
                    c11 c11VarB2 = c11Var.b0(".Title");
                    if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                        c11 c11VarB3 = c11Var.b0("h3");
                        strD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                        if (strD0 != null) {
                            String str2 = strD0;
                            c11VarB0 = c11Var.b0("img");
                            if (c11VarB0 != null) {
                                strF = c11VarB0.h("src");
                            } else {
                                strF = null;
                            }
                            if (strF == null) {
                                strF = "";
                            }
                            queryParameter = Uri.parse(strF).getQueryParameter("url");
                            if (queryParameter != null) {
                                strF = queryParameter;
                            }
                            if (!k24.u(strF, "http", false)) {
                                str = strF;
                            } else if (strF.length() > 0) {
                                strF = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF, '/'));
                                str = strF;
                            } else {
                                str = null;
                            }
                            String strF0 = c24.f0(strH, "/pelicula/", strH);
                            c11 c11VarB4 = c11Var.b0(".Year");
                            movie = new Movie(strF0, str2, null, c11VarB4 != null ? c11VarB4.d0() : null, null, null, null, null, str, null, null, null, null, null, null, null, false, 130804, null);
                        }
                    } else {
                        String str3 = strD0;
                        c11VarB0 = c11Var.b0("img");
                        if (c11VarB0 != null) {
                            strF = c11VarB0.h("src");
                        } else {
                            strF = null;
                        }
                        if (strF == null) {
                            strF = "";
                        }
                        queryParameter = Uri.parse(strF).getQueryParameter("url");
                        if (queryParameter != null) {
                            strF = queryParameter;
                        }
                        if (!k24.u(strF, "http", false)) {
                            str = strF;
                        } else if (strF.length() > 0) {
                            strF = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF, '/'));
                            str = strF;
                        } else {
                            str = null;
                        }
                        String strF1 = c24.f0(strH, "/pelicula/", strH);
                        c11 c11VarB5 = c11Var.b0(".Year");
                        movie = new Movie(strF1, str3, null, c11VarB5 != null ? c11VarB5.d0() : null, null, null, null, null, str, null, null, null, null, null, null, null, false, 130804, null);
                    }
                }
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i4 < size2) {
            Object obj3 = arrayListU.get(i4);
            i4++;
            if (hashSet.add(((Movie) obj3).getId())) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Function not available for Poseidonhd2");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C03751 c03751;
        String strF;
        tw1 tw1VarT;
        if (qj0Var instanceof C03751) {
            c03751 = (C03751) qj0Var;
            int i = c03751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03751.label = i - Integer.MIN_VALUE;
            } else {
                c03751 = new C03751(qj0Var);
            }
        } else {
            c03751 = new C03751(qj0Var);
        }
        Object document = c03751.result;
        Object obj = tk0.R;
        int i2 = c03751.label;
        if (i2 == 0) {
            o56.d(document);
            if (type instanceof Video.Type.Movie) {
                strF = sc0.f(c24.s0(getBaseUrl(), '/'), "/pelicula/", str);
            } else {
                if (!(type instanceof Video.Type.Episode)) {
                    throw new ke0();
                }
                if (c24.w(str, "/episodio/", false)) {
                    strF = sc0.f(c24.s0(getBaseUrl(), '/'), "/serie/", str);
                } else {
                    Video.Type.Episode episode = (Video.Type.Episode) type;
                    strF = c24.s0(getBaseUrl(), '/') + "/serie/" + str + "/temporada/" + episode.getSeason().getNumber() + "/episodio/" + episode.getNumber();
                }
            }
            c03751.L$0 = type;
            c03751.label = 1;
            document = getDocument(strF, c03751);
            if (document != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) c03751.L$0;
            o56.d(document);
            return list;
        }
        type = (Video.Type) c03751.L$0;
        o56.d(document);
        c11 c11VarB0 = ((bx0) document).b0("script#__NEXT_DATA__");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR != null) {
            tw1 tw1VarI = new tw1(strR).i("props").i("pageProps");
            if (type instanceof Video.Type.Movie) {
                tw1 tw1VarT2 = tw1VarI.t("thisMovie");
                if (tw1VarT2 != null) {
                    tw1VarT = tw1VarT2.t("videos");
                } else {
                    tw1VarT = null;
                }
            } else {
                if (!(type instanceof Video.Type.Episode)) {
                    throw new ke0();
                }
                tw1 tw1VarT3 = tw1VarI.t("episode");
                if (tw1VarT3 == null) {
                    tw1VarT3 = tw1VarI.t("thisEpisode");
                }
                if (tw1VarT3 != null) {
                    tw1VarT = tw1VarT3.t("videos");
                } else {
                    tw1VarT = null;
                }
            }
            if (tw1VarT != null) {
                ArrayList arrayList = new ArrayList();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(q82.e(new qw2("latino", "[LAT]"), new qw2("spanish", "[CAST]"), new qw2("english", "[SUB]")), tw1VarT, arrayList, null);
                c03751.L$0 = arrayList;
                c03751.label = 2;
                return e86.b(anonymousClass2, c03751) == obj ? obj : arrayList;
            }
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0309  */
    /* JADX WARN: Code duplicated, block: B:106:0x0311  */
    /* JADX WARN: Code duplicated, block: B:108:0x0319  */
    /* JADX WARN: Code duplicated, block: B:109:0x031c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0326  */
    /* JADX WARN: Code duplicated, block: B:113:0x032d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0330  */
    /* JADX WARN: Code duplicated, block: B:119:0x033e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0347  */
    /* JADX WARN: Code duplicated, block: B:123:0x034a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0350  */
    /* JADX WARN: Code duplicated, block: B:126:0x036e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0391  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x019a A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01af A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cd A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e3 A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0204 A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:77:0x021d A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x024d A[Catch: Exception -> 0x01a3, LOOP:2: B:80:0x0247->B:82:0x024d, LOOP_END, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce A[Catch: Exception -> 0x01a3, TryCatch #1 {Exception -> 0x01a3, blocks: (B:44:0x017c, B:46:0x019a, B:49:0x01a9, B:51:0x01af, B:53:0x01ba, B:54:0x01c7, B:56:0x01cd, B:57:0x01dd, B:59:0x01e3, B:63:0x01f6, B:65:0x01fa, B:71:0x020b, B:73:0x0211, B:78:0x0222, B:77:0x021d, B:69:0x0204, B:79:0x0236, B:80:0x0247, B:82:0x024d, B:83:0x0270, B:85:0x0276, B:87:0x027c, B:88:0x0289, B:90:0x028f, B:92:0x02a9, B:94:0x02b4, B:97:0x02d1, B:96:0x02ce), top: B:134:0x017c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03761 c03761;
        PoseidonHD2Provider poseidonHD2Provider;
        tw1 tw1VarI;
        char c;
        tw1 tw1Var;
        PoseidonHD2Provider poseidonHD2Provider2;
        List<Season> list;
        String str2;
        String str3;
        List list2;
        String str4;
        tw1 tw1VarT;
        String strW;
        String str5;
        tw1 tw1VarT2;
        String strW2;
        String queryParameter;
        String strF;
        TMDb3.Tv.Detail detail;
        String posterPath;
        String original;
        String backdropPath;
        String original2;
        ArrayList arrayList;
        ArrayList arrayList2;
        TMDb3.Credits credits;
        ?? arrayList3;
        List<TMDb3.Cast> cast;
        Iterator it;
        Object next;
        TMDb3.Season season;
        String title;
        String poster;
        String posterPath2;
        String str6 = str;
        if (qj0Var instanceof C03761) {
            c03761 = (C03761) qj0Var;
            int i = c03761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03761.label = i - Integer.MIN_VALUE;
            } else {
                c03761 = new C03761(qj0Var);
            }
        } else {
            c03761 = new C03761(qj0Var);
        }
        Object document = c03761.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03761.label;
        if (i2 == 0) {
            o56.d(document);
            String strF2 = sc0.f(c24.s0(getBaseUrl(), '/'), "/serie/", str6);
            c03761.L$0 = this;
            c03761.L$1 = str6;
            c03761.label = 1;
            document = getDocument(strF2, c03761);
            if (document != tk0Var) {
                poseidonHD2Provider = this;
            }
            return tk0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c03761.L$3;
            tw1Var = (tw1) c03761.L$2;
            str2 = (String) c03761.L$1;
            poseidonHD2Provider2 = (PoseidonHD2Provider) c03761.L$0;
            try {
                o56.d(document);
                str3 = str2;
                c = '/';
                try {
                    detail = (TMDb3.Tv.Detail) document;
                    String name2 = detail.getName();
                    String overview = detail.getOverview();
                    String firstAirDate = detail.getFirstAirDate();
                    Double d = new Double(detail.getVoteAverage());
                    posterPath = detail.getPosterPath();
                    if (posterPath != null) {
                        original = TMDb3.INSTANCE.getOriginal(posterPath);
                    } else {
                        original = null;
                    }
                    backdropPath = detail.getBackdropPath();
                    if (backdropPath != null) {
                        original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                    } else {
                        original2 = null;
                    }
                    arrayList = new ArrayList(kc0.B(list, 10));
                    for (Season season2 : list) {
                        it = detail.getSeasons().iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((TMDb3.Season) next).getSeasonNumber() != season2.getNumber());
                        season = (TMDb3.Season) next;
                        if (season != null || (title = season.getName()) == null) {
                            title = season2.getTitle();
                        }
                        String str7 = title;
                        if (season != null || (posterPath2 = season.getPosterPath()) == null || (poster = TMDb3.INSTANCE.getW500(posterPath2)) == null) {
                            poster = season2.getPoster();
                        }
                        arrayList.add(Season.copy$default(season2, null, 0, str7, poster, null, null, 51, null));
                    }
                    List<TMDb3.Genre> genres = detail.getGenres();
                    arrayList2 = new ArrayList(kc0.B(genres, 10));
                    for (TMDb3.Genre genre : genres) {
                        arrayList2.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                    }
                    credits = detail.getCredits();
                    if (credits != null || (cast = credits.getCast()) == null) {
                        arrayList3 = j21.R;
                    } else {
                        arrayList3 = new ArrayList(kc0.B(cast, 10));
                        for (TMDb3.Cast cast2 : cast) {
                            String strValueOf = String.valueOf(cast2.getId());
                            String name3 = cast2.getName();
                            String profilePath = cast2.getProfilePath();
                            arrayList3.add(new People(strValueOf, name3, profilePath != null ? TMDb3.INSTANCE.getW500(profilePath) : null, null, null, null, null, null, 248, null));
                        }
                    }
                    return new TvShow(str3, name2, overview, firstAirDate, null, null, null, d, original, original2, null, null, arrayList, arrayList2, null, arrayList3, null, false, 216176, null);
                } catch (Exception unused) {
                    str2 = str3;
                    list2 = list;
                    tw1VarI = tw1Var;
                    str4 = str2;
                    poseidonHD2Provider = poseidonHD2Provider2;
                    tw1VarT = tw1VarI.t("titles");
                    if (tw1VarT != null) {
                        strW = tw1VarI.w("title", "");
                    } else {
                        strW = tw1VarI.w("title", "");
                    }
                    if (strW == null) {
                        str5 = "";
                    } else {
                        str5 = strW;
                    }
                    tw1VarT2 = tw1VarI.t("images");
                    if (tw1VarT2 != null) {
                        strW2 = tw1VarT2.w("poster", "");
                    } else {
                        strW2 = null;
                    }
                    if (strW2 == null) {
                        strW2 = "";
                    }
                    queryParameter = Uri.parse(strW2).getQueryParameter("url");
                    if (queryParameter != null) {
                        strW2 = queryParameter;
                    }
                    if (k24.u(strW2, "http", false)) {
                        strF = strW2;
                    } else if (strW2.length() > 0) {
                        strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
                    } else {
                        strF = null;
                    }
                    String strW3 = tw1VarI.w("overview", "");
                    String strW4 = tw1VarI.w("releaseDate", "");
                    xv1.e(strW4, "optString(...)");
                    String strM0 = c24.m0(10, strW4);
                    tw1 tw1VarT3 = tw1VarI.t("rate");
                    return new TvShow(str4, str5, strW3, strM0, null, null, null, new Double(tw1VarT3 != null ? tw1VarT3.q("average", 0.0d) : 0.0d), strF, null, null, null, list2, null, null, null, null, false, 257648, null);
                }
            } catch (Exception unused2) {
                c = '/';
                list2 = list;
                tw1VarI = tw1Var;
                str4 = str2;
                poseidonHD2Provider = poseidonHD2Provider2;
                tw1VarT = tw1VarI.t("titles");
                if (tw1VarT != null) {
                    strW = tw1VarI.w("title", "");
                } else {
                    strW = tw1VarI.w("title", "");
                }
                if (strW == null) {
                    str5 = "";
                } else {
                    str5 = strW;
                }
                tw1VarT2 = tw1VarI.t("images");
                if (tw1VarT2 != null) {
                    strW2 = tw1VarT2.w("poster", "");
                } else {
                    strW2 = null;
                }
                if (strW2 == null) {
                    strW2 = "";
                }
                queryParameter = Uri.parse(strW2).getQueryParameter("url");
                if (queryParameter != null) {
                    strW2 = queryParameter;
                }
                if (k24.u(strW2, "http", false)) {
                    strF = strW2;
                } else if (strW2.length() > 0) {
                    strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
                } else {
                    strF = null;
                }
                String strW5 = tw1VarI.w("overview", "");
                String strW6 = tw1VarI.w("releaseDate", "");
                xv1.e(strW6, "optString(...)");
                String strM1 = c24.m0(10, strW6);
                tw1 tw1VarT4 = tw1VarI.t("rate");
                return new TvShow(str4, str5, strW5, strM1, null, null, null, new Double(tw1VarT4 != null ? tw1VarT4.q("average", 0.0d) : 0.0d), strF, null, null, null, list2, null, null, null, null, false, 257648, null);
            }
        }
        str6 = (String) c03761.L$1;
        poseidonHD2Provider = (PoseidonHD2Provider) c03761.L$0;
        o56.d(document);
        String str8 = str6;
        c11 c11VarB0 = ((bx0) document).b0("script#__NEXT_DATA__");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR == null) {
            return new TvShow(str8, "Unknown", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
        }
        tw1VarI = new tw1(strR).i("props").i("pageProps").i("thisSerie");
        String strW7 = tw1VarI.w("TMDbId", "");
        rw1 rw1VarS = tw1VarI.s("seasons");
        if (rw1VarS == null) {
            rw1VarS = new rw1();
        }
        mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
        c = '/';
        ArrayList arrayList4 = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it2 = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it2;
            if (!lv1Var.T) {
                break;
            }
            int iG = rw1VarS.f(lv1Var.nextInt()).g("number");
            arrayList4.add(new Season(cd2.m(iG, str8, "/temporada/"), iG, cd2.l(iG, "Temporada "), null, null, null, 56, null));
        }
        xv1.c(strW7);
        if (strW7.length() <= 0) {
            list2 = arrayList4;
            str4 = str8;
            tw1VarT = tw1VarI.t("titles");
            if (tw1VarT != null || (strW = tw1VarT.w("name", "")) == null) {
                strW = tw1VarI.w("title", "");
            }
            if (strW == null) {
                str5 = "";
            } else {
                str5 = strW;
            }
            tw1VarT2 = tw1VarI.t("images");
            if (tw1VarT2 != null) {
                strW2 = tw1VarT2.w("poster", "");
            } else {
                strW2 = null;
            }
            if (strW2 == null) {
                strW2 = "";
            }
            queryParameter = Uri.parse(strW2).getQueryParameter("url");
            if (queryParameter != null) {
                strW2 = queryParameter;
            }
            if (k24.u(strW2, "http", false)) {
                strF = strW2;
            } else if (strW2.length() > 0) {
                strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
            } else {
                strF = null;
            }
            String strW8 = tw1VarI.w("overview", "");
            String strW9 = tw1VarI.w("releaseDate", "");
            xv1.e(strW9, "optString(...)");
            String strM2 = c24.m0(10, strW9);
            tw1 tw1VarT5 = tw1VarI.t("rate");
            return new TvShow(str4, str5, strW8, strM2, null, null, null, new Double(tw1VarT5 != null ? tw1VarT5.q("average", 0.0d) : 0.0d), strF, null, null, null, list2, null, null, null, null, false, 257648, null);
        }
        try {
            TMDb3.TvSeries tvSeries = TMDb3.TvSeries.INSTANCE;
            int i3 = Integer.parseInt(strW7);
            List<? extends TMDb3.Params.AppendToResponse.Tv> listV = jc0.v(TMDb3.Params.AppendToResponse.Tv.CREDITS, TMDb3.Params.AppendToResponse.Tv.RECOMMENDATIONS, TMDb3.Params.AppendToResponse.Tv.VIDEOS);
            String language2 = poseidonHD2Provider.getLanguage();
            c03761.L$0 = poseidonHD2Provider;
            c03761.L$1 = str8;
            c03761.L$2 = tw1VarI;
            c03761.L$3 = arrayList4;
            c03761.label = 2;
            document = tvSeries.details(i3, listV, language2, c03761);
            if (document != tk0Var) {
                tw1Var = tw1VarI;
                poseidonHD2Provider2 = poseidonHD2Provider;
                list = arrayList4;
                str3 = str8;
                detail = (TMDb3.Tv.Detail) document;
                String name4 = detail.getName();
                String overview2 = detail.getOverview();
                String firstAirDate2 = detail.getFirstAirDate();
                Double d2 = new Double(detail.getVoteAverage());
                posterPath = detail.getPosterPath();
                if (posterPath != null) {
                    original = TMDb3.INSTANCE.getOriginal(posterPath);
                } else {
                    original = null;
                }
                backdropPath = detail.getBackdropPath();
                if (backdropPath != null) {
                    original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                } else {
                    original2 = null;
                }
                arrayList = new ArrayList(kc0.B(list, 10));
                while (r8.hasNext()) {
                    it = detail.getSeasons().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((TMDb3.Season) next).getSeasonNumber() != season2.getNumber());
                    season = (TMDb3.Season) next;
                    if (season != null) {
                        title = season2.getTitle();
                    } else {
                        title = season2.getTitle();
                    }
                    String str9 = title;
                    if (season != null) {
                        poster = season2.getPoster();
                    } else {
                        poster = season2.getPoster();
                    }
                    arrayList.add(Season.copy$default(season2, null, 0, str9, poster, null, null, 51, null));
                }
                List<TMDb3.Genre> genres2 = detail.getGenres();
                arrayList2 = new ArrayList(kc0.B(genres2, 10));
                while (r8.hasNext()) {
                    arrayList2.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                }
                credits = detail.getCredits();
                if (credits != null) {
                    arrayList3 = j21.R;
                } else {
                    arrayList3 = j21.R;
                }
                return new TvShow(str3, name4, overview2, firstAirDate2, null, null, null, d2, original, original2, null, null, arrayList, arrayList2, null, arrayList3, null, false, 216176, null);
            }
            return tk0Var;
        } catch (Exception unused3) {
            tw1Var = tw1VarI;
            poseidonHD2Provider2 = poseidonHD2Provider;
            list = arrayList4;
            str2 = str8;
            list2 = list;
            tw1VarI = tw1Var;
            str4 = str2;
            poseidonHD2Provider = poseidonHD2Provider2;
            tw1VarT = tw1VarI.t("titles");
            if (tw1VarT != null) {
                strW = tw1VarI.w("title", "");
            } else {
                strW = tw1VarI.w("title", "");
            }
            if (strW == null) {
                str5 = "";
            } else {
                str5 = strW;
            }
            tw1VarT2 = tw1VarI.t("images");
            if (tw1VarT2 != null) {
                strW2 = tw1VarT2.w("poster", "");
            } else {
                strW2 = null;
            }
            if (strW2 == null) {
                strW2 = "";
            }
            queryParameter = Uri.parse(strW2).getQueryParameter("url");
            if (queryParameter != null) {
                strW2 = queryParameter;
            }
            if (k24.u(strW2, "http", false)) {
                strF = strW2;
            } else if (strW2.length() > 0) {
                strF = sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), c), "/", c24.u0(strW2, c));
            } else {
                strF = null;
            }
            String strW10 = tw1VarI.w("overview", "");
            String strW11 = tw1VarI.w("releaseDate", "");
            xv1.e(strW11, "optString(...)");
            String strM3 = c24.m0(10, strW11);
            tw1 tw1VarT6 = tw1VarI.t("rate");
            return new TvShow(str4, str5, strW10, strM3, null, null, null, new Double(tw1VarT6 != null ? tw1VarT6.q("average", 0.0d) : 0.0d), strF, null, null, null, list2, null, null, null, null, false, 257648, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[PHI: r12
  0x00b5: PHI (r12v8 java.lang.String) = (r12v6 java.lang.String), (r12v21 java.lang.String) binds: [B:39:0x00c5, B:32:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3 A[PHI: r12
  0x00f3: PHI (r12v17 java.lang.String) = (r12v14 java.lang.String), (r12v16 java.lang.String) binds: [B:52:0x00f1, B:56:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03771 c03771;
        String strD0;
        c11 c11VarB0;
        String strF;
        String queryParameter;
        String str;
        if (qj0Var instanceof C03771) {
            c03771 = (C03771) qj0Var;
            int i2 = c03771.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03771.label = i2 - Integer.MIN_VALUE;
            } else {
                c03771 = new C03771(qj0Var);
            }
        } else {
            c03771 = new C03771(qj0Var);
        }
        Object document = c03771.result;
        Object obj = tk0.R;
        int i3 = c03771.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(document);
            String strP = i == 1 ? t00.p(c24.s0(getBaseUrl(), '/'), "/series") : cd2.m(i, c24.s0(getBaseUrl(), '/'), "/series/page/");
            c03771.label = 1;
            document = getDocument(strP, c03771);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        f11 f11VarA0 = ((bx0) document).a0("li.TPostMv, article.TPost, div.TPost, div.col article");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB1 = c11Var.b0("a");
            Object tvShow = null;
            if (c11VarB1 != null) {
                String strH = c11VarB1.h("href");
                xv1.c(strH);
                if (c24.w(strH, "/serie/", false)) {
                    c11 c11VarB2 = c11Var.b0(".Title");
                    if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                        c11 c11VarB3 = c11Var.b0("h3");
                        strD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                        if (strD0 != null) {
                            String str2 = strD0;
                            c11VarB0 = c11Var.b0("img");
                            if (c11VarB0 != null) {
                                strF = c11VarB0.h("src");
                            } else {
                                strF = null;
                            }
                            if (strF == null) {
                                strF = "";
                            }
                            queryParameter = Uri.parse(strF).getQueryParameter("url");
                            if (queryParameter != null) {
                                strF = queryParameter;
                            }
                            if (!k24.u(strF, "http", false)) {
                                str = strF;
                            } else if (strF.length() > 0) {
                                strF = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF, '/'));
                                str = strF;
                            } else {
                                str = null;
                            }
                            String strF0 = c24.f0(strH, "/serie/", strH);
                            c11 c11VarB4 = c11Var.b0(".Year");
                            tvShow = new TvShow(strF0, str2, null, c11VarB4 != null ? c11VarB4.d0() : null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261876, null);
                        }
                    } else {
                        String str3 = strD0;
                        c11VarB0 = c11Var.b0("img");
                        if (c11VarB0 != null) {
                            strF = c11VarB0.h("src");
                        } else {
                            strF = null;
                        }
                        if (strF == null) {
                            strF = "";
                        }
                        queryParameter = Uri.parse(strF).getQueryParameter("url");
                        if (queryParameter != null) {
                            strF = queryParameter;
                        }
                        if (!k24.u(strF, "http", false)) {
                            str = strF;
                        } else if (strF.length() > 0) {
                            strF = sc0.f(c24.s0(INSTANCE.getBaseUrl(), '/'), "/", c24.u0(strF, '/'));
                            str = strF;
                        } else {
                            str = null;
                        }
                        String strF1 = c24.f0(strH, "/serie/", strH);
                        c11 c11VarB5 = c11Var.b0(".Year");
                        tvShow = new TvShow(strF1, str3, null, c11VarB5 != null ? c11VarB5.d0() : null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261876, null);
                    }
                }
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i4 < size2) {
            Object obj3 = arrayListU.get(i4);
            i4++;
            if (hashSet.add(((TvShow) obj3).getId())) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        String strU0;
        String src = server.getSrc();
        if (c24.w(src, "voe.sx", false) || c24.w(server.getName(), "VOE", true)) {
            String path = Uri.parse(src).getPath();
            if (path == null || (strU0 = c24.u0(path, '/')) == null) {
                strU0 = "";
            }
            if (!k24.u(strU0, "e/", false)) {
                src = "https://voe.sx/e/".concat(strU0);
            }
        }
        return Extractor.Companion.extract(src, server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x018c A[PHI: r11
  0x018c: PHI (r11v29 java.lang.String) = (r11v19 java.lang.String), (r11v30 java.lang.String) binds: [B:53:0x019d, B:46:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C03791 c03791;
        PoseidonHD2Provider poseidonHD2Provider;
        String id;
        String strD0;
        String strD1;
        String str2;
        String strF;
        if (qj0Var instanceof C03791) {
            c03791 = (C03791) qj0Var;
            int i2 = c03791.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03791.label = i2 - Integer.MIN_VALUE;
            } else {
                c03791 = new C03791(qj0Var);
            }
        } else {
            c03791 = new C03791(qj0Var);
        }
        Object document = c03791.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03791.label;
        int i4 = 0;
        if (i3 == 0) {
            o56.d(document);
            if (str.length() == 0) {
                return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("animacion", "Animación", null, 4, null), new Genre("crimen", "Crimen", null, 4, null), new Genre("familia", "Fámilia", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("suspenso", "Suspenso", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("terror", "Terror", null, 4, null));
            }
            if (i > 1) {
                return j21.R;
            }
            String strF2 = sc0.f(c24.s0(getBaseUrl(), '/'), "/search?q=", URLEncoder.encode(str, "UTF-8"));
            c03791.L$0 = this;
            c03791.label = 1;
            document = getDocument(strF2, c03791);
            if (document == tk0Var) {
                return tk0Var;
            }
            poseidonHD2Provider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            poseidonHD2Provider = (PoseidonHD2Provider) c03791.L$0;
            o56.d(document);
        }
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = ((bx0) document).a0("li.TPostMv, article.TPost, div.TPost, div.col article");
        int size = f11VarA0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a");
            if (c11VarB0 != null) {
                String strH = c11VarB0.h("href");
                c11 c11VarB1 = c11Var.b0(".Title");
                if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
                    c11 c11VarB2 = c11Var.b0("h3");
                    strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                    if (strD0 == null) {
                    }
                }
                String str3 = strD0;
                c11 c11VarB3 = c11Var.b0(".Year");
                if (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null) {
                    c11 c11VarB4 = c11Var.b0("span");
                    strD1 = c11VarB4 != null ? c11VarB4.d0() : null;
                    if (strD1 == null) {
                        str2 = "";
                    } else {
                        str2 = strD1;
                    }
                } else {
                    str2 = strD1;
                }
                c11 c11VarB5 = c11Var.b0("img");
                String strH2 = c11VarB5 != null ? c11VarB5.h("src") : null;
                String str4 = strH2 != null ? strH2 : "";
                String queryParameter = Uri.parse(str4).getQueryParameter("url");
                if (queryParameter != null) {
                    str4 = queryParameter;
                }
                if (k24.u(str4, "http", false)) {
                    strF = str4;
                } else {
                    strF = str4.length() > 0 ? sc0.f(c24.s0(poseidonHD2Provider.getBaseUrl(), '/'), "/", c24.u0(str4, '/')) : null;
                }
                xv1.c(strH);
                if (c24.w(strH, "/pelicula/", false)) {
                    arrayList.add(new Movie(c24.f0(strH, "/pelicula/", strH), str3, null, str2, null, null, null, null, strF, null, null, null, null, null, null, null, false, 130804, null));
                } else if (c24.w(strH, "/serie/", false)) {
                    arrayList.add(new TvShow(c24.f0(strH, "/serie/", strH), str3, null, str2, null, null, null, null, strF, null, null, null, null, null, null, null, null, false, 261876, null));
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            AppAdapter.Item item = (AppAdapter.Item) obj2;
            if (item instanceof Movie) {
                id = ((Movie) item).getId();
            } else {
                xv1.d(item, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.TvShow");
                id = ((TvShow) item).getId();
            }
            if (hashSet.add(id)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
