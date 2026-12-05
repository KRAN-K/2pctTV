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
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a24;
import defpackage.ae3;
import defpackage.at0;
import defpackage.b56;
import defpackage.b92;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.ha4;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.l46;
import defpackage.mg1;
import defpackage.nm3;
import defpackage.o56;
import defpackage.p66;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rq2;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.v54;
import defpackage.xj4;
import defpackage.xv1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineCalidadProvider implements Provider {
    public static final CineCalidadProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final nm3 retrofit;
    private static final CineCalidadService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface CineCalidadService {
        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/151.0.0.0 Safari/537.36"})
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {305}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {353}, m = "getGenre")
    public static final class C01271 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01271(qj0<? super C01271> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {86}, m = "getHome")
    public static final class C01281 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01281(qj0<? super C01281> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider$getHome$2", f = "CineCalidadProvider.kt", l = {91, 92, 93}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        private /* synthetic */ Object L$0;
        Object L$1;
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

        /* JADX WARN: Code duplicated, block: B:22:0x0098  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00db  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:35:0x011b  */
        /* JADX WARN: Code duplicated, block: B:37:0x0123  */
        /* JADX WARN: Code duplicated, block: B:42:0x015b  */
        /* JADX WARN: Code duplicated, block: B:45:0x017a  */
        /* JADX WARN: Code duplicated, block: B:48:0x0195  */
        /* JADX WARN: Code duplicated, block: B:51:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:53:0x0150 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x00b2 A[SYNTHETIC] */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            at0 at0VarA2;
            Object objT;
            Object objL;
            at0 at0Var;
            bx0 bx0Var;
            bx0 bx0Var2;
            Object objL2;
            bx0 bx0Var3;
            ArrayList arrayList;
            f11 f11VarA0;
            ArrayList arrayListU;
            int size;
            int i;
            List shows;
            List shows2;
            List shows3;
            c11 c11VarB0;
            String strH;
            String strH2;
            c11 c11VarB1;
            String strH3;
            AppAdapter.Item tvShow;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            if (i2 == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new CineCalidadProvider$getHome$2$mainPageDeferred$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new CineCalidadProvider$getHome$2$actionPageDeferred$1(null), 3);
                at0VarA2 = l46.a(sk0Var, null, new CineCalidadProvider$getHome$2$comedyPageDeferred$1(null), 3);
                this.L$0 = at0VarA;
                this.L$1 = at0VarA2;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 == 1) {
                at0VarA2 = (at0) this.L$1;
                at0 at0Var2 = (at0) this.L$0;
                o56.d(obj);
                at0VarA = at0Var2;
                objT = obj;
            } else {
                if (i2 == 2) {
                    bx0Var = (bx0) this.L$1;
                    at0Var = (at0) this.L$0;
                    o56.d(obj);
                    objL = obj;
                    bx0Var2 = (bx0) objL;
                    this.L$0 = bx0Var;
                    this.L$1 = bx0Var2;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        bx0Var3 = bx0Var2;
                    }
                    return tk0Var;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bx0Var3 = (bx0) this.L$1;
                bx0Var = (bx0) this.L$0;
                o56.d(obj);
                objL2 = obj;
            }
            bx0 bx0Var4 = (bx0) objL2;
            arrayList = new ArrayList();
            f11VarA0 = bx0Var.a0("aside#dtw_content_featured-3 li");
            arrayListU = t00.u(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj2 = f11VarA0.get(i);
                i++;
                c11VarB0 = ((c11) obj2).b0("a");
                if (c11VarB0 == null) {
                    tvShow = null;
                } else {
                    strH = c11VarB0.h("href");
                    strH2 = c11VarB0.h("title");
                    c11VarB1 = c11VarB0.b0("img");
                    if (c11VarB1 != null) {
                        strH3 = c11VarB1.h("data-src");
                    } else {
                        strH3 = null;
                    }
                    xv1.c(strH);
                    if (c24.w(strH, "/ver-pelicula/", false)) {
                        xv1.c(strH2);
                        tvShow = new Movie(strH, strH2, null, null, null, null, null, null, null, strH3, null, null, null, null, null, null, false, 130556, null);
                    } else if (c24.w(strH, "/ver-serie/", false)) {
                        xv1.c(strH2);
                        tvShow = new TvShow(strH, strH2, null, null, null, null, null, null, null, strH3, null, null, null, null, null, null, null, false, 261628, null);
                    } else {
                        tvShow = null;
                    }
                }
                if (tvShow != null) {
                    arrayListU.add(tvShow);
                }
            }
            if (!arrayListU.isEmpty()) {
                arrayList.add(new Category("", arrayListU));
            }
            CineCalidadProvider cineCalidadProvider = CineCalidadProvider.INSTANCE;
            f11 f11VarA1 = bx0Var.a0("article.item[id^=post-]");
            xv1.e(f11VarA1, "select(...)");
            shows = cineCalidadProvider.parseShows(f11VarA1);
            if (!shows.isEmpty()) {
                arrayList.add(new Category("Últimos Estrenos", shows));
            }
            f11 f11VarA2 = bx0Var3.a0("article.item[id^=post-]");
            xv1.e(f11VarA2, "select(...)");
            shows2 = cineCalidadProvider.parseShows(f11VarA2);
            if (!shows2.isEmpty()) {
                arrayList.add(new Category("Acción", shows2));
            }
            f11 f11VarA3 = bx0Var4.a0("article.item[id^=post-]");
            xv1.e(f11VarA3, "select(...)");
            shows3 = cineCalidadProvider.parseShows(f11VarA3);
            if (!shows3.isEmpty()) {
                arrayList.add(new Category("Comedia", shows3));
            }
            return arrayList;
            bx0 bx0Var5 = (bx0) objT;
            this.L$0 = at0VarA2;
            this.L$1 = bx0Var5;
            this.label = 2;
            objL = at0VarA.L(this);
            if (objL != tk0Var) {
                at0Var = at0VarA2;
                bx0Var = bx0Var5;
                bx0Var2 = (bx0) objL;
                this.L$0 = bx0Var;
                this.L$1 = bx0Var2;
                this.label = 3;
                objL2 = at0Var.L(this);
                if (objL2 != tk0Var) {
                    bx0Var3 = bx0Var2;
                    bx0 bx0Var6 = (bx0) objL2;
                    arrayList = new ArrayList();
                    f11VarA0 = bx0Var.a0("aside#dtw_content_featured-3 li");
                    arrayListU = t00.u(f11VarA0, "select(...)");
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = f11VarA0.get(i);
                        i++;
                        c11VarB0 = ((c11) obj3).b0("a");
                        if (c11VarB0 == null) {
                            tvShow = null;
                        } else {
                            strH = c11VarB0.h("href");
                            strH2 = c11VarB0.h("title");
                            c11VarB1 = c11VarB0.b0("img");
                            if (c11VarB1 != null) {
                                strH3 = c11VarB1.h("data-src");
                            } else {
                                strH3 = null;
                            }
                            xv1.c(strH);
                            if (c24.w(strH, "/ver-pelicula/", false)) {
                                xv1.c(strH2);
                                tvShow = new Movie(strH, strH2, null, null, null, null, null, null, null, strH3, null, null, null, null, null, null, false, 130556, null);
                            } else if (c24.w(strH, "/ver-serie/", false)) {
                                xv1.c(strH2);
                                tvShow = new TvShow(strH, strH2, null, null, null, null, null, null, null, strH3, null, null, null, null, null, null, null, false, 261628, null);
                            } else {
                                tvShow = null;
                            }
                        }
                        if (tvShow != null) {
                            arrayListU.add(tvShow);
                        }
                    }
                    if (!arrayListU.isEmpty()) {
                        arrayList.add(new Category("", arrayListU));
                    }
                    CineCalidadProvider cineCalidadProvider2 = CineCalidadProvider.INSTANCE;
                    f11 f11VarA4 = bx0Var.a0("article.item[id^=post-]");
                    xv1.e(f11VarA4, "select(...)");
                    shows = cineCalidadProvider2.parseShows(f11VarA4);
                    if (!shows.isEmpty()) {
                        arrayList.add(new Category("Últimos Estrenos", shows));
                    }
                    f11 f11VarA5 = bx0Var3.a0("article.item[id^=post-]");
                    xv1.e(f11VarA5, "select(...)");
                    shows2 = cineCalidadProvider2.parseShows(f11VarA5);
                    if (!shows2.isEmpty()) {
                        arrayList.add(new Category("Acción", shows2));
                    }
                    f11 f11VarA6 = bx0Var6.a0("article.item[id^=post-]");
                    xv1.e(f11VarA6, "select(...)");
                    shows3 = cineCalidadProvider2.parseShows(f11VarA6);
                    if (!shows3.isEmpty()) {
                        arrayList.add(new Category("Comedia", shows3));
                    }
                    return arrayList;
                }
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {193}, m = "getMovie")
    public static final class C01291 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01291(qj0<? super C01291> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {174}, m = "getMovies")
    public static final class C01301 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01301(qj0<? super C01301> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {378}, m = "getPeople")
    public static final class C01311 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01311(qj0<? super C01311> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {325}, m = "getServers")
    public static final class C01321 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01321(qj0<? super C01321> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {235}, m = "getTvShow")
    public static final class C01331 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01331(qj0<? super C01331> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {184}, m = "getTvShows")
    public static final class C01341 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01341(qj0<? super C01341> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CineCalidadProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CineCalidadProvider", f = "CineCalidadProvider.kt", l = {164}, m = "search")
    public static final class C01351 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01351(qj0<? super C01351> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CineCalidadProvider.this.search(null, 0, this);
        }
    }

    static {
        CineCalidadProvider cineCalidadProvider = new CineCalidadProvider();
        INSTANCE = cineCalidadProvider;
        name = "CineCalidad";
        baseUrl = "https://www.cinecalidad.ec";
        language = TranslateLanguage.SPANISH;
        logo = "https://www.cinecalidad.ec/wp-content/themes/Cinecalidad/assets/img/logo.png";
        ut2 okHttpClient = cineCalidadProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(cineCalidadProvider.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (CineCalidadService) nm3VarZ.b(CineCalidadService.class);
    }

    private CineCalidadProvider() {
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
    public final List<Show> parseShows(List<? extends c11> list) {
        Object tvShow;
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            c11 c11VarB0 = c11Var.b0("a");
            Object obj = null;
            if (c11VarB0 != null) {
                String strH = c11VarB0.h("href");
                c11 c11VarB1 = c11Var.b0("div.poster img");
                if (c11VarB1 != null) {
                    String strH2 = c11VarB1.h("alt");
                    String strH3 = c11VarB1.h("data-src");
                    if (strH3.length() == 0) {
                        strH3 = c11VarB1.h("src");
                    }
                    String str = strH3;
                    xv1.c(strH);
                    if (c24.w(strH, "/ver-pelicula/", false)) {
                        xv1.c(strH2);
                        tvShow = new Movie(strH, strH2, null, null, null, null, null, null, str, null, null, null, null, null, null, null, false, 130812, null);
                    } else if (c24.w(strH, "/ver-serie/", false)) {
                        xv1.c(strH2);
                        tvShow = new TvShow(strH, strH2, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    obj = tvShow;
                }
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        int i;
        String strD0;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            o56.d(obj);
            List listZ = c24.Z(str, new char[]{'|'}, 6);
            String str2 = (String) listZ.get(0);
            int i4 = Integer.parseInt((String) listZ.get(1));
            CineCalidadService cineCalidadService = service;
            anonymousClass1.I$0 = i4;
            anonymousClass1.label = 1;
            Object page = cineCalidadService.getPage(str2, anonymousClass1);
            if (page == tk0Var) {
                return tk0Var;
            }
            i = i4;
            obj = page;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$0;
            o56.d(obj);
        }
        f11 f11VarA0 = ((bx0) obj).a0(".mark-1");
        xv1.e(f11VarA0, "select(...)");
        List listW0 = ic0.w0(f11VarA0);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listW0) {
            c11 c11VarB0 = ((c11) obj2).b0(".numerando");
            if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null) {
                if (k24.u(strD0, "S" + i + "-", false)) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList.get(i5);
            i5++;
            c11 c11Var = (c11) obj3;
            c11 c11VarB1 = c11Var.b0(".episodiotitle a");
            c11 c11VarB2 = c11Var.b0(".numerando");
            String strH = null;
            String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
            if (strD1 == null) {
                strD1 = "";
            }
            Integer numK = j24.k(c24.f0(strD1, "-E", strD1));
            int iIntValue = numK != null ? numK.intValue() : 0;
            String strH2 = c11VarB1 != null ? c11VarB1.h("href") : null;
            String str3 = strH2 == null ? "" : strH2;
            String strD2 = c11VarB1 != null ? c11VarB1.d0() : null;
            if (strD2 == null) {
                strD2 = cd2.l(iIntValue, "Episodio ");
            }
            String str4 = strD2;
            c11 c11VarB3 = c11Var.b0("div.imagen img");
            if (c11VarB3 != null) {
                strH = c11VarB3.h("data-src");
            }
            arrayList2.add(new Episode(str3, iIntValue, str4, null, strH, null, null, null, 232, null));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C01271 c01271;
        CineCalidadProvider cineCalidadProvider;
        if (qj0Var instanceof C01271) {
            c01271 = (C01271) qj0Var;
            int i2 = c01271.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01271.label = i2 - Integer.MIN_VALUE;
            } else {
                c01271 = new C01271(qj0Var);
            }
        } else {
            c01271 = new C01271(qj0Var);
        }
        Object page = c01271.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01271.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                CineCalidadService cineCalidadService = service;
                String str2 = getBaseUrl() + "/" + str + "/page/" + i;
                c01271.L$0 = this;
                c01271.L$1 = str;
                c01271.label = 1;
                page = cineCalidadService.getPage(str2, c01271);
                if (page == tk0Var) {
                    return tk0Var;
                }
                cineCalidadProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c01271.L$1;
                cineCalidadProvider = (CineCalidadProvider) c01271.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("article.item[id^=post-]");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = cineCalidadProvider.parseShows(f11VarA0);
            String strQ = k24.q(c24.h0(str, "/"), "-", " ", false);
            if (strQ.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char cCharAt = strQ.charAt(0);
                sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
                String strSubstring = strQ.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                strQ = sb.toString();
            }
            return new Genre(str, strQ, shows);
        } catch (Exception unused) {
            return new Genre(str, "Error", j21.R);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01281 c01281;
        if (qj0Var instanceof C01281) {
            c01281 = (C01281) qj0Var;
            int i = c01281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01281.label = i - Integer.MIN_VALUE;
            } else {
                c01281 = new C01281(qj0Var);
            }
        } else {
            c01281 = new C01281(qj0Var);
        }
        Object objB = c01281.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01281.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c01281.label = 1;
                objB = e86.b(anonymousClass2, c01281);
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01291 c01291;
        ?? r18;
        String strD0;
        String string;
        c11 c11VarB0;
        String strD1;
        String str2 = str;
        if (qj0Var instanceof C01291) {
            c01291 = (C01291) qj0Var;
            int i = c01291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01291.label = i - Integer.MIN_VALUE;
            } else {
                c01291 = new C01291(qj0Var);
            }
        } else {
            c01291 = new C01291(qj0Var);
        }
        Object page = c01291.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01291.label;
        if (i2 == 0) {
            o56.d(page);
            CineCalidadService cineCalidadService = service;
            c01291.L$0 = str2;
            c01291.label = 1;
            page = cineCalidadService.getPage(str2, c01291);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01291.L$0;
            o56.d(page);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB1 = bx0Var.b0(".single_left h1");
        String strD2 = c11VarB1 != null ? c11VarB1.d0() : null;
        if (strD2 == null) {
            strD2 = "";
        }
        String str4 = strD2;
        c11 c11VarB2 = bx0Var.b0(".single_left table img");
        String strH = c11VarB2 != null ? c11VarB2.h("data-src") : null;
        c11 c11VarB3 = bx0Var.b0(".single_left td[style*=justify]");
        String string2 = (c11VarB3 == null || (c11VarB0 = c11VarB3.b0("p:not(:has(span))")) == null || (strD1 = c11VarB0.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB4 = bx0Var.b0("span:contains(TMDB) b");
        Double dG = (c11VarB4 == null || (strD0 = c11VarB4.d0()) == null || (string = c24.p0(strD0).toString()) == null) ? null : i24.g(string);
        c11 c11VarB5 = c11VarB3 != null ? c11VarB3.b0("p:has(span:contains(Género))") : null;
        RandomAccess randomAccess = j21.R;
        if (c11VarB5 != null) {
            f11 f11Var = new f11(c11VarB5.O());
            int size = f11Var.size();
            boolean z = false;
            RandomAccess randomAccess2 = randomAccess;
            int i3 = 0;
            while (i3 < size) {
                Object obj = f11Var.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                String strD3 = c11Var.d0();
                xv1.c(strD3);
                int i4 = size;
                RandomAccess randomAccess3 = randomAccess;
                if (k24.u(strD3, "Género:", z)) {
                    f11 f11VarA0 = c11Var.a0("a");
                    xv1.e(f11VarA0, "select(...)");
                    ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    int size2 = f11VarA0.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = f11VarA0.get(i5);
                        i5++;
                        f11 f11Var2 = f11VarA0;
                        c11 c11Var2 = (c11) obj2;
                        int i6 = size2;
                        String strH2 = c11Var2.h("href");
                        xv1.e(strH2, "attr(...)");
                        String strD4 = c11Var2.d0();
                        xv1.e(strD4, "text(...)");
                        arrayList.add(new Genre(strH2, strD4, null, 4, null));
                        size2 = i6;
                        f11VarA0 = f11Var2;
                    }
                    randomAccess3 = arrayList;
                }
                if (k24.u(strD3, "Elenco:", false)) {
                    f11 f11VarA1 = c11Var.a0("a");
                    xv1.e(f11VarA1, "select(...)");
                    ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    int size3 = f11VarA1.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj3 = f11VarA1.get(i7);
                        i7++;
                        c11 c11Var3 = (c11) obj3;
                        String strH3 = c11Var3.h("href");
                        xv1.e(strH3, "attr(...)");
                        String strD5 = c11Var3.d0();
                        xv1.e(strD5, "text(...)");
                        arrayList2.add(new People(strH3, strD5, null, null, null, null, null, null, 252, null));
                    }
                    randomAccess2 = arrayList2;
                }
                z = false;
                size = i4;
                f11Var = f11Var;
                randomAccess = randomAccess3;
                str3 = str3;
                str4 = str4;
                string2 = string2;
            }
            RandomAccess randomAccess4 = randomAccess;
            randomAccess = randomAccess2;
            r18 = randomAccess4;
        } else {
            r18 = randomAccess;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = string2;
        c11 c11VarB6 = bx0Var.b0("#playeroptionsul li.dooplay_player_option_trailer[data-option]");
        return new Movie(str5, str6, str7, null, null, c11VarB6 != null ? c11VarB6.h("data-option") : null, null, dG, strH, null, null, null, r18, null, randomAccess, null, false, 110168, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01301 c01301;
        CineCalidadProvider cineCalidadProvider;
        if (qj0Var instanceof C01301) {
            c01301 = (C01301) qj0Var;
            int i2 = c01301.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01301.label = i2 - Integer.MIN_VALUE;
            } else {
                c01301 = new C01301(qj0Var);
            }
        } else {
            c01301 = new C01301(qj0Var);
        }
        Object page = c01301.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01301.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                CineCalidadService cineCalidadService = service;
                String str = getBaseUrl() + "/page/" + i;
                c01301.L$0 = this;
                c01301.label = 1;
                page = cineCalidadService.getPage(str, c01301);
                if (page == tk0Var) {
                    return tk0Var;
                }
                cineCalidadProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cineCalidadProvider = (CineCalidadProvider) c01301.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("article.item[id^=post-]");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = cineCalidadProvider.parseShows(f11VarA0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof Movie) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C01311 c01311;
        String str2;
        CineCalidadProvider cineCalidadProvider;
        String strD0;
        String str3 = str;
        if (qj0Var instanceof C01311) {
            c01311 = (C01311) qj0Var;
            int i2 = c01311.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01311.label = i2 - Integer.MIN_VALUE;
            } else {
                c01311 = new C01311(qj0Var);
            }
        } else {
            c01311 = new C01311(qj0Var);
        }
        Object page = c01311.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01311.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                String strS0 = k24.u(str3, "http", false) ? c24.s0(str3, '/') : sc0.f(getBaseUrl(), "/", c24.q0(c24.S(str3, getBaseUrl()), '/'));
                if (i > 1) {
                    strS0 = cd2.m(i, strS0, "/page/");
                }
                CineCalidadService cineCalidadService = service;
                c01311.L$0 = this;
                c01311.L$1 = str3;
                c01311.label = 1;
                page = cineCalidadService.getPage(strS0, c01311);
                if (page == tk0Var) {
                    return tk0Var;
                }
                cineCalidadProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c01311.L$1;
                cineCalidadProvider = (CineCalidadProvider) c01311.L$0;
                o56.d(page);
            }
            String str4 = str3;
            try {
                bx0 bx0Var = (bx0) page;
                c11 c11VarB0 = bx0Var.b0("#contenedor .module .content.right.normal h1 span");
                if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) {
                    c11 c11VarB1 = bx0Var.b0(".single_left h1");
                    strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
                    if (strD0 == null) {
                        c11 c11VarB2 = bx0Var.b0("h1");
                        strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                        if (strD0 == null) {
                            strD0 = "";
                        }
                    }
                }
                String str5 = strD0;
                f11 f11VarA0 = bx0Var.a0("article.item[id^=post-]");
                xv1.e(f11VarA0, "select(...)");
                return new People(str4, str5, null, null, null, null, null, cineCalidadProvider.parseShows(f11VarA0), 120, null);
            } catch (Exception unused) {
                str2 = str4;
                return new People(str2, "", null, null, null, null, null, j21.R, 124, null);
            }
        } catch (Exception unused2) {
            str2 = str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C01321 c01321;
        if (qj0Var instanceof C01321) {
            c01321 = (C01321) qj0Var;
            int i = c01321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01321.label = i - Integer.MIN_VALUE;
            } else {
                c01321 = new C01321(qj0Var);
            }
        } else {
            c01321 = new C01321(qj0Var);
        }
        Object page = c01321.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01321.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                CineCalidadService cineCalidadService = service;
                c01321.label = 1;
                page = cineCalidadService.getPage(str, c01321);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("#playeroptionsul li[data-option]");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                if (!c11Var.U("dooplay_player_option_trailer")) {
                    String strD0 = c11Var.d0();
                    xv1.e(strD0, "text(...)");
                    if (!c24.w(strD0, "trailer", true)) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            int size2 = arrayList.size();
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                c11 c11Var2 = (c11) obj2;
                String strH = c11Var2.h("data-option");
                String strD1 = c11Var2.d0();
                xv1.c(strH);
                arrayList2.add(new Video.Server(strH, strD1 + " [LAT]", null, 4, null));
            }
            return arrayList2;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0376  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [int] */
    /* JADX WARN: Type inference failed for: r17v5, types: [int] */
    /* JADX WARN: Type inference failed for: r17v6, types: [int] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C01331 c01331;
        String string;
        List list;
        List list2;
        String str2;
        String strQ0;
        Object objInvoke;
        b92 b92VarA;
        List list3;
        String strD0;
        String string2;
        f11 f11VarA0;
        Object obj;
        String strD1;
        char c;
        char c2;
        char c3;
        String str3 = str;
        if (qj0Var instanceof C01331) {
            c01331 = (C01331) qj0Var;
            int i = c01331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01331.label = i - Integer.MIN_VALUE;
            } else {
                c01331 = new C01331(qj0Var);
            }
        } else {
            c01331 = new C01331(qj0Var);
        }
        Object page = c01331.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01331.label;
        if (i2 == 0) {
            o56.d(page);
            CineCalidadService cineCalidadService = service;
            c01331.L$0 = this;
            c01331.L$1 = str3;
            c01331.label = 1;
            page = cineCalidadService.getPage(str3, c01331);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c01331.L$1;
            o56.d(page);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0(".single_left h1");
        String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
        if (strD2 == null) {
            strD2 = "";
        }
        String str5 = strD2;
        c11 c11VarB1 = bx0Var.b0(".single_left table img");
        String strH = c11VarB1 != null ? c11VarB1.h("data-src") : null;
        c11 c11VarB2 = bx0Var.b0(".single_left td[style*=justify]");
        boolean z = false;
        if (c11VarB2 == null || (f11VarA0 = c11VarB2.a0("p")) == null) {
            string = null;
        } else {
            int size = f11VarA0.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                c11Var.getClass();
                AtomicBoolean atomicBoolean = new AtomicBoolean(z);
                ?? r17 = z;
                rq2 rq2VarM = c11Var;
                while (rq2VarM != null) {
                    if (!(rq2VarM instanceof ha4) || a24.e(((ha4) rq2VarM).M())) {
                        c = 1;
                    } else {
                        atomicBoolean.set(true);
                        c = 5;
                    }
                    if (c == 5) {
                        break;
                    }
                    if (c != 1 || rq2VarM.n() <= 0) {
                        while (rq2VarM.y() == null && r17 > 0) {
                            if (c != 1) {
                                c3 = c;
                                if (c == 2) {
                                    c3 = 1;
                                }
                            } else {
                                c3 = 1;
                            }
                            rq2 rq2Var = rq2VarM.R;
                            r17--;
                            if (c3 == 4) {
                                rq2VarM.H();
                            }
                            rq2VarM = rq2Var;
                            c = 1;
                        }
                        if (c != 1) {
                            c2 = c;
                            if (c == 2) {
                                c2 = 1;
                            }
                        } else {
                            c2 = 1;
                        }
                        if (rq2VarM == c11Var) {
                            break;
                        }
                        rq2 rq2VarY = rq2VarM.y();
                        if (c2 == 4) {
                            rq2VarM.H();
                        }
                        rq2VarM = rq2VarY;
                        z = false;
                    } else {
                        rq2VarM = rq2VarM.m(z ? 1 : 0);
                        r17++;
                    }
                }
                if (atomicBoolean.get() && c11Var.b0("span") == null) {
                    break;
                }
                z = false;
            }
            c11 c11Var2 = (c11) obj;
            if (c11Var2 == null || (strD1 = c11Var2.d0()) == null) {
                string = null;
            } else {
                string = c24.p0(strD1).toString();
            }
        }
        c11 c11VarB3 = bx0Var.b0("span:contains(TMDB) b");
        Double dG = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null || (string2 = c24.p0(strD0).toString()) == null) ? null : i24.g(string2);
        c11 c11VarB4 = c11VarB2 != null ? c11VarB2.b0("p:has(span:contains(Género))") : null;
        j21 j21Var = j21.R;
        if (c11VarB4 != null) {
            f11 f11Var = new f11(c11VarB4.O());
            int size2 = f11Var.size();
            List list4 = j21Var;
            int i4 = 0;
            List list5 = j21Var;
            while (i4 < size2) {
                Object obj2 = f11Var.get(i4);
                i4++;
                c11 c11Var3 = (c11) obj2;
                String strD3 = c11Var3.d0();
                xv1.c(strD3);
                int i5 = size2;
                if (k24.u(strD3, "Género:", false)) {
                    f11 f11VarA1 = c11Var3.a0("a");
                    xv1.e(f11VarA1, "select(...)");
                    ArrayList arrayList = new ArrayList(kc0.B(f11VarA1, 10));
                    int size3 = f11VarA1.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj3 = f11VarA1.get(i6);
                        i6++;
                        f11 f11Var2 = f11VarA1;
                        c11 c11Var4 = (c11) obj3;
                        int i7 = size3;
                        String strH2 = c11Var4.h("href");
                        xv1.e(strH2, "attr(...)");
                        String strD4 = c11Var4.d0();
                        xv1.e(strD4, "text(...)");
                        arrayList.add(new Genre(strH2, strD4, null, 4, null));
                        size3 = i7;
                        f11VarA1 = f11Var2;
                    }
                    list3 = arrayList;
                } else {
                    list3 = list5;
                }
                if (k24.u(strD3, "Elenco:", false)) {
                    f11 f11VarA2 = c11Var3.a0("a");
                    xv1.e(f11VarA2, "select(...)");
                    ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA2, 10));
                    int size4 = f11VarA2.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj4 = f11VarA2.get(i8);
                        i8++;
                        c11 c11Var5 = (c11) obj4;
                        String strH3 = c11Var5.h("href");
                        xv1.e(strH3, "attr(...)");
                        String strD5 = c11Var5.d0();
                        xv1.e(strD5, "text(...)");
                        arrayList2.add(new People(strH3, strD5, null, null, null, null, null, null, 252, null));
                    }
                    list4 = arrayList2;
                }
                size2 = i5;
                f11Var = f11Var;
                str5 = str5;
                string = string;
                list5 = list3;
                list4 = list4;
            }
            list = list4;
            list2 = list5;
        } else {
            list = j21Var;
            list2 = j21Var;
        }
        String str6 = str5;
        String str7 = string;
        f11 f11VarA3 = bx0Var.a0(".mark-1 .numerando");
        ArrayList arrayListU = t00.u(f11VarA3, "select(...)");
        int size5 = f11VarA3.size();
        int i9 = 0;
        while (i9 < size5) {
            Object obj5 = f11VarA3.get(i9);
            i9++;
            String strD6 = ((c11) obj5).d0();
            xv1.e(strD6, "text(...)");
            String strF0 = c24.f0(strD6, "S", strD6);
            Integer numK = j24.k(c24.i0(strF0, "-", strF0));
            if (numK != null) {
                arrayListU.add(numK);
            }
        }
        List listN0 = ic0.n0(ic0.O(arrayListU));
        ArrayList arrayList3 = new ArrayList(kc0.B(listN0, 10));
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList3.add(new Season(cd2.m(iIntValue, str4, "|"), iIntValue, cd2.l(iIntValue, "Temporada "), null, null, null, 56, null));
        }
        f11 f11VarA4 = bx0Var.a0("script");
        xv1.e(f11VarA4, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA4, 10));
        int size6 = f11VarA4.size();
        int i10 = 0;
        while (i10 < size6) {
            Object obj6 = f11VarA4.get(i10);
            i10++;
            arrayList4.add(((c11) obj6).R());
        }
        int size7 = arrayList4.size();
        int i11 = 0;
        while (i11 < size7) {
            Object obj7 = arrayList4.get(i11);
            i11++;
            String str8 = (String) obj7;
            xv1.c(str8);
            if (c24.w(str8, "#trailerazo", false) && c24.w(str8, ".src", false)) {
                xj4 xj4VarM = c24.M(str8);
                Iterator it2 = xj4VarM.a.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        objInvoke = null;
                        break;
                    }
                    objInvoke = xj4VarM.b.invoke(it2.next());
                    String str9 = (String) objInvoke;
                    if (c24.w(str9, "#trailerazo", false) && c24.w(str9, ".src", false)) {
                        break;
                    }
                }
                String str10 = (String) objInvoke;
                strQ0 = (str10 == null || (b92VarA = b56.a(t00.x("['\"]https?://[^'\"]+['\"]", "compile(...)", str10, "matcher(...)"), 0, str10)) == null) ? null : c24.q0(b92VarA.c(), '\"', '\'');
            }
            if (strQ0 != null) {
                str2 = strQ0;
                return new TvShow(str4, str6, str7, null, null, str2, null, dG, strH, null, null, null, arrayList3, list2, null, list, null, false, 216664, null);
            }
        }
        str2 = null;
        return new TvShow(str4, str6, str7, null, null, str2, null, dG, strH, null, null, null, arrayList3, list2, null, list, null, false, 216664, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01341 c01341;
        CineCalidadProvider cineCalidadProvider;
        if (qj0Var instanceof C01341) {
            c01341 = (C01341) qj0Var;
            int i2 = c01341.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01341.label = i2 - Integer.MIN_VALUE;
            } else {
                c01341 = new C01341(qj0Var);
            }
        } else {
            c01341 = new C01341(qj0Var);
        }
        Object page = c01341.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01341.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                CineCalidadService cineCalidadService = service;
                String str = getBaseUrl() + "/ver-serie/page/" + i;
                c01341.L$0 = this;
                c01341.label = 1;
                page = cineCalidadService.getPage(str, c01341);
                if (page == tk0Var) {
                    return tk0Var;
                }
                cineCalidadProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cineCalidadProvider = (CineCalidadProvider) c01341.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("article.item[id^=post-]");
            xv1.e(f11VarA0, "select(...)");
            List<Show> shows = cineCalidadProvider.parseShows(f11VarA0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof TvShow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01351 c01351;
        CineCalidadProvider cineCalidadProvider;
        if (qj0Var instanceof C01351) {
            c01351 = (C01351) qj0Var;
            int i2 = c01351.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01351.label = i2 - Integer.MIN_VALUE;
            } else {
                c01351 = new C01351(qj0Var);
            }
        } else {
            c01351 = new C01351(qj0Var);
        }
        Object page = c01351.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01351.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (c24.J(str)) {
                    return jc0.v(new Genre("genero-de-la-pelicula/accion", "Acción", null, 4, null), new Genre("genero-de-la-pelicula/animacion", "Animación", null, 4, null), new Genre("genero-de-la-pelicula/anime", "Anime", null, 4, null), new Genre("genero-de-la-pelicula/aventura", "Aventura", null, 4, null), new Genre("genero-de-la-pelicula/belica", "Bélico", null, 4, null), new Genre("genero-de-la-pelicula/ciencia-ficcion", "Ciencia ficción", null, 4, null), new Genre("genero-de-la-pelicula/crimen", "Crimen", null, 4, null), new Genre("genero-de-la-pelicula/comedia", "Comedia", null, 4, null), new Genre("genero-de-la-pelicula/documental", "Documental", null, 4, null), new Genre("genero-de-la-pelicula/drama", "Drama", null, 4, null), new Genre("genero-de-la-pelicula/familia", "Familiar", null, 4, null), new Genre("genero-de-la-pelicula/fantasia", "Fantasía", null, 4, null), new Genre("genero-de-la-pelicula/historia", "Historia", null, 4, null), new Genre("genero-de-la-pelicula/musica", "Música", null, 4, null), new Genre("genero-de-la-pelicula/misterio", "Misterio", null, 4, null), new Genre("genero-de-la-pelicula/terror", "Terror", null, 4, null), new Genre("genero-de-la-pelicula/suspense", "Suspenso", null, 4, null), new Genre("genero-de-la-pelicula/romance", "Romance", null, 4, null), new Genre("genero-de-la-pelicula/peliculas-de-dc-comics-online-cinecalidad", "Dc Comics", null, 4, null), new Genre("genero-de-la-pelicula/universo-marvel", "Marvel", null, 4, null));
                }
                CineCalidadService cineCalidadService = service;
                String str2 = getBaseUrl() + "/page/" + i + "?s=" + str;
                c01351.L$0 = this;
                c01351.label = 1;
                page = cineCalidadService.getPage(str2, c01351);
                if (page == tk0Var) {
                    return tk0Var;
                }
                cineCalidadProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cineCalidadProvider = (CineCalidadProvider) c01351.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("article.item[id^=post-]");
            xv1.e(f11VarA0, "select(...)");
            return cineCalidadProvider.parseShows(f11VarA0);
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
