package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.models.doramasflix.ApiResponse;
import com.streamflixreborn.streamflix.models.doramasflix.Data;
import com.streamflixreborn.streamflix.models.doramasflix.Pagination;
import com.streamflixreborn.streamflix.models.doramasflix.Season;
import com.streamflixreborn.streamflix.models.doramasflix.Show;
import com.streamflixreborn.streamflix.models.doramasflix.VideoToken;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.at0;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.bz1;
import defpackage.c11;
import defpackage.c24;
import defpackage.d24;
import defpackage.dj1;
import defpackage.dz;
import defpackage.e86;
import defpackage.ew2;
import defpackage.f11;
import defpackage.gk3;
import defpackage.hk3;
import defpackage.im0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jj;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.l46;
import defpackage.mg1;
import defpackage.o56;
import defpackage.ok5;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.su;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.u32;
import defpackage.ut2;
import defpackage.v54;
import defpackage.xv1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DoramasflixProvider implements Provider {
    public static final DoramasflixProvider INSTANCE;
    private static final String accessPlatform = "RxARncfg1S_MdpSrCvreoLu_SikCGMzE1NzQzODc3NjE2MQ==";
    private static final String apiUrl = "https://sv1.fluxcedene.net/api/";
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final qw2[] languages;
    private static final String logo;
    private static final String name;
    private static final DoramasflixService service;
    private static final DoramasflixService serviceHtml;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface DoramasflixService {
        @tk1({"accept: application/json, text/plain, */*", "platform: doramasflix", "authorization: Bear", "x-access-jwt-token: ", "x-access-platform: RxARncfg1S_MdpSrCvreoLu_SikCGMzE1NzQzODc3NjE2MQ=="})
        @ew2("gql")
        Object getApiResponse(@su hk3 hk3Var, qj0<? super ApiResponse> qj0Var);

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"Content-Type: application/json"})
        @ew2
        Object postApi(@qv4 String str, @su hk3 hk3Var, qj0<? super VideoToken> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {325}, m = "getEpisodesBySeason")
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
            return DoramasflixProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {419, 425, 434}, m = "getGenre")
    public static final class C01521 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01521(qj0<? super C01521> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {121}, m = "getHome")
    public static final class C01531 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01531(qj0<? super C01531> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider$getHome$2", f = "DoramasflixProvider.kt", l = {126, 151, 152}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0196  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            at0 at0VarA2;
            Object objT;
            at0 at0Var;
            Object objL;
            Category[] categoryArr;
            String str;
            Category[] categoryArr2;
            Object tvShow;
            Object objL2;
            String str2;
            Category[] categoryArr3;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            int i2 = 2;
            int i3 = 1;
            Object obj2 = null;
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new DoramasflixProvider$getHome$2$homeDeferred$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new DoramasflixProvider$getHome$2$popularDoramasDeferred$1(null), 3);
                at0VarA2 = l46.a(sk0Var, null, new DoramasflixProvider$getHome$2$popularMoviesDeferred$1(null), 3);
                this.L$0 = at0VarA;
                this.L$1 = at0VarA2;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                }
                return tk0Var;
            }
            if (i == 1) {
                at0VarA2 = (at0) this.L$1;
                at0 at0Var2 = (at0) this.L$0;
                o56.d(obj);
                at0VarA = at0Var2;
                objT = obj;
            } else {
                if (i == 2) {
                    i3 = this.I$0;
                    str = (String) this.L$3;
                    Category[] categoryArr4 = (Category[]) this.L$2;
                    categoryArr = (Category[]) this.L$1;
                    at0Var = (at0) this.L$0;
                    o56.d(obj);
                    categoryArr2 = categoryArr4;
                    objL = obj;
                    categoryArr2[i3] = new Category(str, (List) objL);
                    this.L$0 = categoryArr;
                    this.L$1 = categoryArr;
                    this.L$2 = "Películas Populares";
                    this.L$3 = null;
                    this.I$0 = 2;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        str2 = "Películas Populares";
                        categoryArr3 = categoryArr;
                    }
                    return tk0Var;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$0;
                str2 = (String) this.L$2;
                categoryArr3 = (Category[]) this.L$1;
                Category[] categoryArr5 = (Category[]) this.L$0;
                o56.d(obj);
                categoryArr = categoryArr5;
                objL2 = obj;
            }
            categoryArr3[i2] = new Category(str2, (List) objL2);
            return jc0.x(categoryArr);
            at0Var = at0VarA2;
            f11 f11VarA0 = ((bx0) objT).a0("article.styles__Article-nxyw6x-3");
            ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj3;
                c11 c11VarB0 = c11Var.b0("div.styles__Buttons-sc-78uayx-17 a");
                String strH = c11VarB0 != null ? c11VarB0.h("href") : obj2;
                if (strH != 0) {
                    c11 c11VarB1 = c11Var.b0("noscript img");
                    String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
                    c11 c11VarB2 = c11Var.b0("h2.styles__Title-sc-78uayx-1");
                    String strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                    if (strD0 == null) {
                        obj2 = null;
                    } else {
                        String strS = c24.S(strH, "/");
                        if (c24.w(strH, "/peliculas-online/", false)) {
                            tvShow = new Movie(strS, strD0, null, null, null, null, null, null, null, DoramasflixProvider.INSTANCE.getPosterUrl(strH2), null, null, null, null, null, null, false, 130556, null);
                        } else {
                            tvShow = new TvShow(strS, strD0, null, null, null, null, null, null, null, DoramasflixProvider.INSTANCE.getPosterUrl(strH2), null, null, null, null, null, null, null, false, 261628, null);
                        }
                        obj2 = tvShow;
                    }
                }
                if (obj2 != null) {
                    arrayListU.add(obj2);
                }
                obj2 = null;
            }
            Category[] categoryArr6 = new Category[3];
            categoryArr6[0] = new Category("", arrayListU);
            this.L$0 = at0Var;
            this.L$1 = categoryArr6;
            this.L$2 = categoryArr6;
            this.L$3 = "Doramas Populares";
            this.I$0 = 1;
            this.label = 2;
            objL = at0VarA.L(this);
            if (objL != tk0Var) {
                categoryArr = categoryArr6;
                str = "Doramas Populares";
                categoryArr2 = categoryArr;
                categoryArr2[i3] = new Category(str, (List) objL);
                this.L$0 = categoryArr;
                this.L$1 = categoryArr;
                this.L$2 = "Películas Populares";
                this.L$3 = null;
                this.I$0 = 2;
                this.label = 3;
                objL2 = at0Var.L(this);
                if (objL2 != tk0Var) {
                    str2 = "Películas Populares";
                    categoryArr3 = categoryArr;
                    categoryArr3[i2] = new Category(str2, (List) objL2);
                    return jc0.x(categoryArr);
                }
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {248}, m = "getMovie")
    public static final class C01541 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01541(qj0<? super C01541> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {212}, m = "getMovies")
    public static final class C01551 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01551(qj0<? super C01551> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getRealLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {399, 407}, m = "getRealLink")
    public static final class C01561 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01561(qj0<? super C01561> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getRealLink(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {346, 368, 386}, m = "getServers")
    public static final class C01571 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01571(qj0<? super C01571> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {274, 292}, m = "getTvShow")
    public static final class C01581 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01581(qj0<? super C01581> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {232}, m = "getTvShows")
    public static final class C01591 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01591(qj0<? super C01591> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.DoramasflixProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.DoramasflixProvider", f = "DoramasflixProvider.kt", l = {176}, m = "search")
    public static final class C01601 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01601(qj0<? super C01601> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoramasflixProvider.this.search(null, 0, this);
        }
    }

    static {
        DoramasflixProvider doramasflixProvider = new DoramasflixProvider();
        INSTANCE = doramasflixProvider;
        name = "Doramasflix";
        baseUrl = "https://doramasflix.in";
        language = TranslateLanguage.SPANISH;
        ut2 okHttpClient = doramasflixProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74VarF = t00.f(apiUrl);
        r74VarF.p(new dj1(new jj()));
        r74VarF.D(okHttpClient);
        service = (DoramasflixService) r74VarF.z().b(DoramasflixService.class);
        r74 r74Var = new r74(21);
        r74Var.w(doramasflixProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.S = okHttpClient;
        serviceHtml = (DoramasflixService) r74Var.z().b(DoramasflixService.class);
        languages = new qw2[]{new qw2("36", "[ENG]"), new qw2("37", "[CAST]"), new qw2("38", "[LAT]"), new qw2("192", "[SUB]"), new qw2("1327", "[POR]"), new qw2("13109", "[COR]"), new qw2("13110", "[JAP]"), new qw2("13111", "[MAN]"), new qw2("13112", "[TAI]"), new qw2("13113", "[FIL]"), new qw2("13114", "[IND]"), new qw2("343422", "[VIET]")};
        logo = "https://doramasflix.in/img/logo.png";
    }

    private DoramasflixProvider() {
    }

    private final String getLang(String str) {
        qw2 qw2Var;
        String str2;
        qw2[] qw2VarArr = languages;
        int length = qw2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                qw2Var = null;
                break;
            }
            qw2Var = qw2VarArr[i];
            if (xv1.a(qw2Var.R, str)) {
                break;
            }
            i++;
        }
        return (qw2Var == null || (str2 = (String) qw2Var.S) == null) ? "" : str2;
    }

    private final ut2 getOkHttpClient() {
        dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = dzVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPosterUrl(String str) {
        return (str == null || !k24.u(str, "http", false)) ? t00.z("https://image.tmdb.org/t/p/w500", str) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        if (r9 == r2) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getRealLink(java.lang.String r8, defpackage.qj0<? super java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.DoramasflixProvider.getRealLink(java.lang.String, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        List<com.streamflixreborn.streamflix.models.doramasflix.Episode> listEpisodes;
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
        Object apiResponse = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(apiResponse);
                String strE = d24.e("\n            {\"operationName\":\"listEpisodes\",\"variables\":{\"serie_id\":\"" + c24.i0(str, "/", str) + "\",\"season_number\":" + Integer.parseInt(c24.f0(str, "/", str)) + "},\"query\":\"query listEpisodes($season_number: Float!, $serie_id: MongoID!) {\\n  listEpisodes(sort: NUMBER_ASC, filter: {type_serie: \\\"dorama\\\", serie_id: $serie_id, season_number: $season_number}) {\\n    _id\\n    name\\n    slug\\n    episode_number\\n    season_number\\n    still_path\\n    __typename\\n  }\\n}\\n\"}\n        ");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(strE, ok5.a("application/json"));
                DoramasflixService doramasflixService = service;
                anonymousClass1.label = 1;
                apiResponse = doramasflixService.getApiResponse(gk3VarN, anonymousClass1);
                if (apiResponse == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(apiResponse);
            }
            Data data = ((ApiResponse) apiResponse).getData();
            if (data != null && (listEpisodes = data.getListEpisodes()) != null) {
                ArrayList arrayList = new ArrayList(kc0.B(listEpisodes, 10));
                for (com.streamflixreborn.streamflix.models.doramasflix.Episode episode : listEpisodes) {
                    String slug = episode.getSlug();
                    Integer episodeNumber = episode.getEpisodeNumber();
                    int iIntValue = episodeNumber != null ? episodeNumber.intValue() : 0;
                    Integer episodeNumber2 = episode.getEpisodeNumber();
                    int iIntValue2 = episodeNumber2 != null ? episodeNumber2.intValue() : 0;
                    String name2 = episode.getName();
                    if (name2 == null) {
                        name2 = "";
                    }
                    arrayList.add(new Episode(slug, iIntValue, c24.p0("Episodio " + iIntValue2 + ": " + name2).toString(), null, INSTANCE.getPosterUrl(episode.getStillPath()), null, null, null, 232, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r3 == r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
    
        if (r3 == r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if (r3 == r5) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.streamflixreborn.streamflix.providers.DoramasflixProvider] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [j21] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGenre(java.lang.String r32, int r33, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Genre> r34) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.DoramasflixProvider.getGenre(java.lang.String, int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01531 c01531;
        if (qj0Var instanceof C01531) {
            c01531 = (C01531) qj0Var;
            int i = c01531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01531.label = i - Integer.MIN_VALUE;
            } else {
                c01531 = new C01531(qj0Var);
            }
        } else {
            c01531 = new C01531(qj0Var);
        }
        Object objB = c01531.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01531.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c01531.label = 1;
                objB = e86.b(anonymousClass2, c01531);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objB);
            }
            return (List) objB;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        C01541 c01541;
        DoramasflixProvider doramasflixProvider;
        Object next;
        String strL;
        ky1 ky1Var;
        String str2;
        String str3 = str;
        if (qj0Var instanceof C01541) {
            c01541 = (C01541) qj0Var;
            int i = c01541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01541.label = i - Integer.MIN_VALUE;
            } else {
                c01541 = new C01541(qj0Var);
            }
        } else {
            c01541 = new C01541(qj0Var);
        }
        Object page = c01541.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01541.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                if (!k24.u(str3, "http", false)) {
                    str3 = getBaseUrl() + "/" + str3;
                }
                DoramasflixService doramasflixService = serviceHtml;
                c01541.L$0 = this;
                c01541.label = 1;
                page = doramasflixService.getPage(str3, c01541);
                if (page == tk0Var) {
                    return tk0Var;
                }
                doramasflixProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                doramasflixProvider = (DoramasflixProvider) c01541.L$0;
                o56.d(page);
            }
            c11 c11VarB0 = ((bx0) page).b0("script#__NEXT_DATA__");
            String strL2 = null;
            String strR = c11VarB0 != null ? c11VarB0.R() : null;
            if (strR == null) {
                throw new Exception("No se pudo encontrar el script de datos.");
            }
            Iterator it = ((u32) kh5.b(strR).h().s("props").s("pageProps").s("apolloState").R.entrySet()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Map.Entry entry = (Map.Entry) next;
                xv1.c(entry);
                str2 = (String) entry.getKey();
                xv1.c(str2);
            } while (!k24.u(str2, "Movie:", false));
            Map.Entry entry2 = (Map.Entry) next;
            bz1 bz1VarH = (entry2 == null || (ky1Var = (ky1) entry2.getValue()) == null) ? null : ky1Var.h();
            if (bz1VarH == null) {
                throw new Exception("No se encontraron datos de la película en el JSON.");
            }
            String strL3 = bz1VarH.q("_id").l();
            xv1.e(strL3, "getAsString(...)");
            String strL4 = bz1VarH.q("name").l();
            ky1 ky1VarQ = bz1VarH.q("name_es");
            String strL5 = ky1VarQ != null ? ky1VarQ.l() : null;
            if (strL5 == null) {
                strL5 = "";
            }
            String string = c24.p0(strL4 + " (" + strL5 + ")").toString();
            ky1 ky1VarQ2 = bz1VarH.q("overview");
            String strL6 = ky1VarQ2 != null ? ky1VarQ2.l() : null;
            ky1 ky1VarQ3 = bz1VarH.q("poster_path");
            if (ky1VarQ3 == null || (strL = ky1VarQ3.l()) == null) {
                ky1 ky1VarQ4 = bz1VarH.q("poster");
                if (ky1VarQ4 != null) {
                    strL2 = ky1VarQ4.l();
                }
            } else {
                strL2 = strL;
            }
            return new Movie(strL3, string, strL6, null, null, null, null, null, doramasflixProvider.getPosterUrl(strL2), null, null, null, null, null, null, null, false, 130808, null);
        } catch (Exception e) {
            throw new Exception(t00.z("No se pudieron cargar los detalles de la película: ", e.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01551 c01551;
        Pagination paginationMovie;
        List<Show> items;
        if (qj0Var instanceof C01551) {
            c01551 = (C01551) qj0Var;
            int i2 = c01551.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01551.label = i2 - Integer.MIN_VALUE;
            } else {
                c01551 = new C01551(qj0Var);
            }
        } else {
            c01551 = new C01551(qj0Var);
        }
        Object apiResponse = c01551.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01551.label;
        try {
            if (i3 == 0) {
                o56.d(apiResponse);
                String strE = d24.e("\n            {\"operationName\":\"listMovies\",\"variables\":{\"perPage\":20,\"sort\":\"POPULARITY_DESC\",\"filter\":{},\"page\":" + i + "},\"query\":\"query listMovies($page: Int, $perPage: Int, $sort: SortFindManyMovieInput, $filter: FilterFindManyMovieInput) {\\n  paginationMovie(page: $page, perPage: $perPage, sort: $sort, filter: $filter) {\\n    items {\\n      _id\\n      name\\n      name_es\\n      slug\\n      poster_path\\n      poster\\n      __typename\\n    }\\n  }\\n}\\n\"}\n        ");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(strE, ok5.a("application/json"));
                DoramasflixService doramasflixService = service;
                c01551.label = 1;
                apiResponse = doramasflixService.getApiResponse(gk3VarN, c01551);
                if (apiResponse == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(apiResponse);
            }
            Data data = ((ApiResponse) apiResponse).getData();
            if (data != null && (paginationMovie = data.getPaginationMovie()) != null && (items = paginationMovie.getItems()) != null) {
                ArrayList arrayList = new ArrayList(kc0.B(items, 10));
                for (Show show : items) {
                    String str = "peliculas-online/" + show.getSlug();
                    String name2 = show.getName();
                    String nameEs = show.getNameEs();
                    if (nameEs == null) {
                        nameEs = "";
                    }
                    String string = c24.p0(name2 + " (" + nameEs + ")").toString();
                    DoramasflixProvider doramasflixProvider = INSTANCE;
                    String posterPath = show.getPosterPath();
                    if (posterPath == null) {
                        posterPath = show.getPoster();
                    }
                    arrayList.add(new Movie(str, string, null, null, null, null, null, null, doramasflixProvider.getPosterUrl(posterPath), null, null, null, null, null, null, null, false, 130812, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Not yet implemented");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0304 A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0316 A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x031b  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x032a  */
    /* JADX WARN: Code duplicated, block: B:124:0x032e  */
    /* JADX WARN: Code duplicated, block: B:125:0x033a A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0342 A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0350  */
    /* JADX WARN: Code duplicated, block: B:135:0x037a A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x038f A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:147:0x03fe A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x040f A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0425 A[Catch: Exception -> 0x0441, TryCatch #0 {Exception -> 0x0441, blocks: (B:17:0x005f, B:145:0x03d1, B:147:0x03fe, B:112:0x02fe, B:114:0x0304, B:116:0x0316, B:119:0x031f, B:121:0x0325, B:125:0x033a, B:127:0x0342, B:129:0x0348, B:132:0x0352, B:133:0x0374, B:135:0x037a, B:137:0x0387, B:139:0x038f, B:141:0x03b8, B:149:0x0409, B:150:0x040e, B:151:0x040f, B:152:0x041f, B:154:0x0425, B:156:0x0436, B:22:0x008b, B:94:0x024f, B:96:0x027c, B:67:0x0196, B:69:0x019c, B:71:0x01ac, B:75:0x01c0, B:77:0x01c6, B:79:0x01cc, B:82:0x01d5, B:83:0x01f5, B:85:0x01fb, B:87:0x0208, B:89:0x0210, B:90:0x0237, B:98:0x0287, B:99:0x028c, B:100:0x028d, B:23:0x0097, B:36:0x00e6, B:38:0x00f2, B:42:0x00fd, B:43:0x0123, B:45:0x0129, B:47:0x0149, B:52:0x015b, B:54:0x015f, B:56:0x0167, B:59:0x0170, B:61:0x0178, B:64:0x0181, B:66:0x0189, B:102:0x0290, B:103:0x02a7, B:105:0x02ad, B:107:0x02c9, B:108:0x02cd, B:110:0x02df, B:111:0x02f1, B:26:0x009e, B:28:0x00a2, B:32:0x00d7, B:29:0x00bb, B:31:0x00bf, B:158:0x043b, B:159:0x0440), top: B:163:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x041f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x032e -> B:146:0x03fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x03cc -> B:145:0x03d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01b5 -> B:95:0x027a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x024c -> B:94:0x024f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getServers(java.lang.String r31, com.streamflixreborn.streamflix.models.Video.Type r32, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r33) {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.DoramasflixProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01b8 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:13:0x003c, B:56:0x0142, B:58:0x014a, B:60:0x0150, B:61:0x015f, B:63:0x0165, B:66:0x01bb, B:68:0x01d2, B:72:0x01dc, B:74:0x0205, B:76:0x020c, B:78:0x0214, B:85:0x0229, B:82:0x021d, B:84:0x0225, B:65:0x01b8, B:20:0x0051, B:31:0x0086, B:33:0x0090, B:36:0x0098, B:37:0x00be, B:39:0x00c4, B:41:0x00df, B:45:0x00e9, B:47:0x00ed, B:49:0x00f5, B:52:0x00fd, B:87:0x024f, B:88:0x0256, B:89:0x0257, B:90:0x025e, B:23:0x0058, B:27:0x0077, B:26:0x0061), top: B:93:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:13:0x003c, B:56:0x0142, B:58:0x014a, B:60:0x0150, B:61:0x015f, B:63:0x0165, B:66:0x01bb, B:68:0x01d2, B:72:0x01dc, B:74:0x0205, B:76:0x020c, B:78:0x0214, B:85:0x0229, B:82:0x021d, B:84:0x0225, B:65:0x01b8, B:20:0x0051, B:31:0x0086, B:33:0x0090, B:36:0x0098, B:37:0x00be, B:39:0x00c4, B:41:0x00df, B:45:0x00e9, B:47:0x00ed, B:49:0x00f5, B:52:0x00fd, B:87:0x024f, B:88:0x0256, B:89:0x0257, B:90:0x025e, B:23:0x0058, B:27:0x0077, B:26:0x0061), top: B:93:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    /* JADX WARN: Code duplicated, block: B:74:0x0205 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:13:0x003c, B:56:0x0142, B:58:0x014a, B:60:0x0150, B:61:0x015f, B:63:0x0165, B:66:0x01bb, B:68:0x01d2, B:72:0x01dc, B:74:0x0205, B:76:0x020c, B:78:0x0214, B:85:0x0229, B:82:0x021d, B:84:0x0225, B:65:0x01b8, B:20:0x0051, B:31:0x0086, B:33:0x0090, B:36:0x0098, B:37:0x00be, B:39:0x00c4, B:41:0x00df, B:45:0x00e9, B:47:0x00ed, B:49:0x00f5, B:52:0x00fd, B:87:0x024f, B:88:0x0256, B:89:0x0257, B:90:0x025e, B:23:0x0058, B:27:0x0077, B:26:0x0061), top: B:93:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x020b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x021d A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:13:0x003c, B:56:0x0142, B:58:0x014a, B:60:0x0150, B:61:0x015f, B:63:0x0165, B:66:0x01bb, B:68:0x01d2, B:72:0x01dc, B:74:0x0205, B:76:0x020c, B:78:0x0214, B:85:0x0229, B:82:0x021d, B:84:0x0225, B:65:0x01b8, B:20:0x0051, B:31:0x0086, B:33:0x0090, B:36:0x0098, B:37:0x00be, B:39:0x00c4, B:41:0x00df, B:45:0x00e9, B:47:0x00ed, B:49:0x00f5, B:52:0x00fd, B:87:0x024f, B:88:0x0256, B:89:0x0257, B:90:0x025e, B:23:0x0058, B:27:0x0077, B:26:0x0061), top: B:93:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0225 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:13:0x003c, B:56:0x0142, B:58:0x014a, B:60:0x0150, B:61:0x015f, B:63:0x0165, B:66:0x01bb, B:68:0x01d2, B:72:0x01dc, B:74:0x0205, B:76:0x020c, B:78:0x0214, B:85:0x0229, B:82:0x021d, B:84:0x0225, B:65:0x01b8, B:20:0x0051, B:31:0x0086, B:33:0x0090, B:36:0x0098, B:37:0x00be, B:39:0x00c4, B:41:0x00df, B:45:0x00e9, B:47:0x00ed, B:49:0x00f5, B:52:0x00fd, B:87:0x024f, B:88:0x0256, B:89:0x0257, B:90:0x025e, B:23:0x0058, B:27:0x0077, B:26:0x0061), top: B:93:0x002a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v33, types: [j21] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Exception {
        C01581 c01581;
        DoramasflixProvider doramasflixProvider;
        Object next;
        bz1 bz1Var;
        String str2;
        DoramasflixProvider doramasflixProvider2;
        ky1 ky1Var;
        String str3;
        Data data;
        ?? arrayList;
        ky1 ky1VarQ;
        String strL;
        ky1 ky1VarQ2;
        String strL2;
        ky1 ky1VarQ3;
        ky1 ky1VarQ4;
        String strL3;
        List<Season> listSeasons;
        String str4 = str;
        if (qj0Var instanceof C01581) {
            c01581 = (C01581) qj0Var;
            int i = c01581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01581.label = i - Integer.MIN_VALUE;
            } else {
                c01581 = new C01581(qj0Var);
            }
        } else {
            c01581 = new C01581(qj0Var);
        }
        Object page = c01581.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01581.label;
        String strL4 = null;
        try {
            if (i2 == 0) {
                o56.d(page);
                if (!k24.u(str4, "http", false)) {
                    str4 = getBaseUrl() + "/" + str4;
                }
                DoramasflixService doramasflixService = serviceHtml;
                c01581.L$0 = this;
                c01581.label = 1;
                page = doramasflixService.getPage(str4, c01581);
                if (page != tk0Var) {
                    doramasflixProvider = this;
                }
                return tk0Var;
            }
            if (i2 == 1) {
                doramasflixProvider = (DoramasflixProvider) c01581.L$0;
                o56.d(page);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str5 = (String) c01581.L$2;
                bz1Var = (bz1) c01581.L$1;
                doramasflixProvider2 = (DoramasflixProvider) c01581.L$0;
                o56.d(page);
                str2 = str5;
            }
            data = ((ApiResponse) page).getData();
            if (data != null || (listSeasons = data.getListSeasons()) == null) {
                arrayList = j21.R;
            } else {
                arrayList = new ArrayList(kc0.B(listSeasons, 10));
                for (Season season : listSeasons) {
                    arrayList.add(new com.streamflixreborn.streamflix.models.Season(str2 + "/" + season.getSeasonNumber(), season.getSeasonNumber(), "Temporada " + season.getSeasonNumber(), INSTANCE.getPosterUrl(season.getPosterPath()), null, null, 48, null));
                }
            }
            ?? r24 = arrayList;
            xv1.c(str2);
            String strL5 = bz1Var.q("name").l();
            ky1VarQ = bz1Var.q("name_es");
            if (ky1VarQ != null) {
                strL = ky1VarQ.l();
            } else {
                strL = null;
            }
            if (strL == null) {
                strL = "";
            }
            String string = c24.p0(strL5 + " (" + strL + ")").toString();
            ky1VarQ2 = bz1Var.q("overview");
            if (ky1VarQ2 != null) {
                strL2 = ky1VarQ2.l();
            } else {
                strL2 = null;
            }
            ky1VarQ3 = bz1Var.q("poster_path");
            if (ky1VarQ3 != null || (strL3 = ky1VarQ3.l()) == null) {
                ky1VarQ4 = bz1Var.q("poster");
                if (ky1VarQ4 != null) {
                    strL4 = ky1VarQ4.l();
                }
            } else {
                strL4 = strL3;
            }
            return new TvShow(str2, string, strL2, null, null, null, null, null, doramasflixProvider2.getPosterUrl(strL4), null, null, null, r24, null, null, null, null, false, 257784, null);
            c11 c11VarB0 = ((bx0) page).b0("script#__NEXT_DATA__");
            String strR = c11VarB0 != null ? c11VarB0.R() : null;
            if (strR == null) {
                throw new Exception("No se pudo encontrar el script de datos.");
            }
            Iterator it = ((u32) kh5.b(strR).h().s("props").s("pageProps").s("apolloState").R.entrySet()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Map.Entry entry = (Map.Entry) next;
                xv1.c(entry);
                str3 = (String) entry.getKey();
                xv1.c(str3);
                if (k24.u(str3, "Dorama:", false)) {
                    break;
                }
            } while (!k24.u(str3, "Movie:", false));
            Map.Entry entry2 = (Map.Entry) next;
            bz1 bz1VarH = (entry2 == null || (ky1Var = (ky1) entry2.getValue()) == null) ? null : ky1Var.h();
            if (bz1VarH == null) {
                throw new Exception("No se encontraron datos del dorama en el JSON.");
            }
            String strL6 = bz1VarH.q("_id").l();
            String strE = d24.e("\n                {\"operationName\":\"listSeasons\",\"variables\":{\"serie_id\":\"" + strL6 + "\"},\"query\":\"query listSeasons($serie_id: MongoID!) {\\n  listSeasons(sort: NUMBER_ASC, filter: {serie_id: $serie_id}) {\\n    slug\\n    season_number\\n    poster_path\\n    __typename\\n  }\\n}\\n\"}\n            ");
            Pattern pattern = tj2.d;
            gk3 gk3VarN = im0.n(strE, ok5.a("application/json"));
            DoramasflixService doramasflixService2 = service;
            c01581.L$0 = doramasflixProvider;
            c01581.L$1 = bz1VarH;
            c01581.L$2 = strL6;
            c01581.label = 2;
            Object apiResponse = doramasflixService2.getApiResponse(gk3VarN, c01581);
            if (apiResponse != tk0Var) {
                bz1Var = bz1VarH;
                page = apiResponse;
                str2 = strL6;
                doramasflixProvider2 = doramasflixProvider;
                data = ((ApiResponse) page).getData();
                if (data != null) {
                    arrayList = j21.R;
                } else {
                    arrayList = j21.R;
                }
                ?? r25 = arrayList;
                xv1.c(str2);
                String strL7 = bz1Var.q("name").l();
                ky1VarQ = bz1Var.q("name_es");
                if (ky1VarQ != null) {
                    strL = ky1VarQ.l();
                } else {
                    strL = null;
                }
                if (strL == null) {
                    strL = "";
                }
                String string2 = c24.p0(strL7 + " (" + strL + ")").toString();
                ky1VarQ2 = bz1Var.q("overview");
                if (ky1VarQ2 != null) {
                    strL2 = ky1VarQ2.l();
                } else {
                    strL2 = null;
                }
                ky1VarQ3 = bz1Var.q("poster_path");
                if (ky1VarQ3 != null) {
                    ky1VarQ4 = bz1Var.q("poster");
                    if (ky1VarQ4 != null) {
                        strL4 = ky1VarQ4.l();
                    }
                } else {
                    ky1VarQ4 = bz1Var.q("poster");
                    if (ky1VarQ4 != null) {
                        strL4 = ky1VarQ4.l();
                    }
                }
                return new TvShow(str2, string2, strL2, null, null, null, null, null, doramasflixProvider2.getPosterUrl(strL4), null, null, null, r25, null, null, null, null, false, 257784, null);
            }
            return tk0Var;
        } catch (Exception e) {
            throw new Exception(t00.z("No se pudieron cargar los detalles del dorama: ", e.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01591 c01591;
        Pagination paginationDorama;
        List<Show> items;
        if (qj0Var instanceof C01591) {
            c01591 = (C01591) qj0Var;
            int i2 = c01591.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01591.label = i2 - Integer.MIN_VALUE;
            } else {
                c01591 = new C01591(qj0Var);
            }
        } else {
            c01591 = new C01591(qj0Var);
        }
        Object apiResponse = c01591.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01591.label;
        try {
            if (i3 == 0) {
                o56.d(apiResponse);
                String strE = d24.e("\n            {\"operationName\":\"listDoramas\",\"variables\":{\"page\":" + i + ",\"sort\":\"POPULARITY_DESC\",\"perPage\":20,\"filter\":{\"isTVShow\":false}},\"query\":\"query listDoramas($page: Int, $perPage: Int, $sort: SortFindManyDoramaInput, $filter: FilterFindManyDoramaInput) {\\n  paginationDorama(page: $page, perPage: $perPage, sort: $sort, filter: $filter) {\\n    items {\\n      _id\\n      name\\n      name_es\\n      slug\\n      poster_path\\n      poster\\n      __typename\\n    }\\n  }\\n}\\n\"}\n        ");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(strE, ok5.a("application/json"));
                DoramasflixService doramasflixService = service;
                c01591.label = 1;
                apiResponse = doramasflixService.getApiResponse(gk3VarN, c01591);
                if (apiResponse == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(apiResponse);
            }
            Data data = ((ApiResponse) apiResponse).getData();
            if (data != null && (paginationDorama = data.getPaginationDorama()) != null && (items = paginationDorama.getItems()) != null) {
                ArrayList arrayList = new ArrayList(kc0.B(items, 10));
                for (Show show : items) {
                    String str = "doramas-online/" + show.getSlug();
                    String name2 = show.getName();
                    String nameEs = show.getNameEs();
                    if (nameEs == null) {
                        nameEs = "";
                    }
                    String string = c24.p0(name2 + " (" + nameEs + ")").toString();
                    DoramasflixProvider doramasflixProvider = INSTANCE;
                    String posterPath = show.getPosterPath();
                    if (posterPath == null) {
                        posterPath = show.getPoster();
                    }
                    arrayList.add(new TvShow(str, string, null, null, null, null, null, null, doramasflixProvider.getPosterUrl(posterPath), null, null, null, null, null, null, null, null, false, 261884, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01601 c01601;
        List<Show> searchMovie;
        List<Show> searchDorama;
        if (qj0Var instanceof C01601) {
            c01601 = (C01601) qj0Var;
            int i2 = c01601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01601.label = i2 - Integer.MIN_VALUE;
            } else {
                c01601 = new C01601(qj0Var);
            }
        } else {
            c01601 = new C01601(qj0Var);
        }
        Object apiResponse = c01601.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01601.label;
        try {
            if (i3 == 0) {
                o56.d(apiResponse);
                if (c24.J(str)) {
                    return jc0.v(new Genre("doramas", "Doramas", null, 4, null), new Genre("peliculas", "Películas", null, 4, null), new Genre("variedades", "Variedades", null, 4, null));
                }
                String strE = d24.e("\n            {\"operationName\":\"searchAll\",\"variables\":{\"input\":\"" + str + "\"},\"query\":\"query searchAll($input: String!) {\\n  searchDorama(input: $input, limit: 32) {\\n    _id\\n    slug\\n    name\\n    name_es\\n    poster_path\\n    poster\\n    __typename\\n  }\\n  searchMovie(input: $input, limit: 32) {\\n    _id\\n    name\\n    name_es\\n    slug\\n    poster_path\\n    poster\\n    __typename\\n  }\\n}\\n\"}\n        ");
                Pattern pattern = tj2.d;
                gk3 gk3VarN = im0.n(strE, ok5.a("application/json"));
                DoramasflixService doramasflixService = service;
                c01601.label = 1;
                apiResponse = doramasflixService.getApiResponse(gk3VarN, c01601);
                if (apiResponse == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(apiResponse);
            }
            ApiResponse apiResponse2 = (ApiResponse) apiResponse;
            ArrayList arrayList = new ArrayList();
            Data data = apiResponse2.getData();
            if (data != null && (searchDorama = data.getSearchDorama()) != null) {
                for (Show show : searchDorama) {
                    String str2 = "doramas-online/" + show.getSlug();
                    String name2 = show.getName();
                    String nameEs = show.getNameEs();
                    if (nameEs == null) {
                        nameEs = "";
                    }
                    String string = c24.p0(name2 + " (" + nameEs + ")").toString();
                    DoramasflixProvider doramasflixProvider = INSTANCE;
                    String posterPath = show.getPosterPath();
                    if (posterPath == null) {
                        posterPath = show.getPoster();
                    }
                    arrayList.add(new TvShow(str2, string, null, null, null, null, null, null, doramasflixProvider.getPosterUrl(posterPath), null, null, null, null, null, null, null, null, false, 261884, null));
                }
            }
            Data data2 = apiResponse2.getData();
            if (data2 != null && (searchMovie = data2.getSearchMovie()) != null) {
                for (Show show2 : searchMovie) {
                    String str3 = "peliculas-online/" + show2.getSlug();
                    String name3 = show2.getName();
                    String nameEs2 = show2.getNameEs();
                    if (nameEs2 == null) {
                        nameEs2 = "";
                    }
                    String string2 = c24.p0(name3 + " (" + nameEs2 + ")").toString();
                    DoramasflixProvider doramasflixProvider2 = INSTANCE;
                    String posterPath2 = show2.getPosterPath();
                    if (posterPath2 == null) {
                        posterPath2 = show2.getPoster();
                    }
                    arrayList.add(new Movie(str3, string2, null, null, null, null, null, null, doramasflixProvider2.getPosterUrl(posterPath2), null, null, null, null, null, null, null, false, 130812, null));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
