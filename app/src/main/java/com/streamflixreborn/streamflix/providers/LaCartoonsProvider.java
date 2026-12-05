package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.common.MlKitException;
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
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dz;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.nm3;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class LaCartoonsProvider implements Provider {
    public static final LaCartoonsProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String name;
    private static final nm3 retrofit;
    private static final Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {183}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {220, 229}, m = "getGenre")
    public static final class C02881 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02881(qj0<? super C02881> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {63}, m = "getHome")
    public static final class C02891 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02891(qj0<? super C02891> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {241}, m = "getServers")
    public static final class C02901 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02901(qj0<? super C02901> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {140}, m = "getTvShow")
    public static final class C02911 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02911(qj0<? super C02911> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {129}, m = "getTvShows")
    public static final class C02921 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02921(qj0<? super C02921> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LaCartoonsProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LaCartoonsProvider", f = "LaCartoonsProvider.kt", l = {MlKitException.MODEL_HASH_MISMATCH, 118}, m = "search")
    public static final class C02931 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02931(qj0<? super C02931> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaCartoonsProvider.this.search(null, 0, this);
        }
    }

    static {
        LaCartoonsProvider laCartoonsProvider = new LaCartoonsProvider();
        INSTANCE = laCartoonsProvider;
        name = "La Cartoons";
        baseUrl = "https://www.lacartoons.com";
        language = TranslateLanguage.SPANISH;
        ut2 okHttpClient = laCartoonsProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(laCartoonsProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (Service) nm3VarZ.b(Service.class);
    }

    private LaCartoonsProvider() {
    }

    private final String buildSeasonId(String str, int i) {
        return cd2.m(i, str, "?t=");
    }

    private final int extractEpisodeNumber(String str) {
        String strF0 = c24.f0(str, "Capitulo ", "");
        Integer numK = j24.k(c24.p0(c24.i0(strF0, "-", strF0)).toString());
        if (numK != null) {
            return numK.intValue();
        }
        return 0;
    }

    private final ut2 getOkHttpClient() {
        dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = dzVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        tt2VarA.h = true;
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    private final String orElse(String str, String str2) {
        return str == null ? str2 : str;
    }

    private final List<TvShow> parseHomeShows(bx0 bx0Var) {
        c11 c11VarB0;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = bx0Var.a0("div.conjuntos-series");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            f11 f11VarA1 = ((c11) obj).a0("a[href^=/serie/], a[href*=/serie/]");
            int size2 = f11VarA1.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = f11VarA1.get(i3);
                i3++;
                c11 c11Var = (c11) obj2;
                String strH = c11Var.h("href");
                xv1.c(strH);
                if (!c24.J(strH) && (c11VarB0 = c11Var.b0("div.serie")) != null) {
                    c11 c11VarB1 = c11VarB0.b0("img");
                    String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH2 == null) {
                        strH2 = "";
                    }
                    c11 c11VarB2 = c11VarB0.b0("p.nombre-serie");
                    String strOrElse = orElse(c11VarB2 != null ? c11VarB2.d0() : null, "");
                    if (!k24.u(strH2, "http", false)) {
                        strH2 = t00.p(getBaseUrl(), strH2);
                    }
                    String str = strH2;
                    if (!k24.u(strH, "http", false)) {
                        strH = t00.p(getBaseUrl(), strH);
                    }
                    String str2 = strH;
                    xv1.c(str2);
                    arrayList.add(new TvShow(str2, strOrElse, null, null, null, null, null, null, str, str, null, null, null, null, null, null, null, false, 261372, null));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            TvShow tvShow = (TvShow) obj3;
            if (!c24.J(tvShow.getId()) && !c24.J(tvShow.getTitle())) {
                arrayList2.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size4 = arrayList2.size();
        while (i < size4) {
            Object obj4 = arrayList2.get(i);
            i++;
            if (hashSet.add(((TvShow) obj4).getId())) {
                arrayList3.add(obj4);
            }
        }
        return arrayList3;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        LaCartoonsProvider laCartoonsProvider;
        f11 f11VarA0;
        String str2 = str;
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
            Service service2 = service;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str2;
            anonymousClass1.label = 1;
            page = service2.getPage(str2, anonymousClass1);
            if (page == tk0Var) {
                return tk0Var;
            }
            laCartoonsProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$1;
            laCartoonsProvider = (LaCartoonsProvider) anonymousClass1.L$0;
            o56.d(page);
        }
        bx0 bx0Var = (bx0) page;
        Integer numK = j24.k(c24.h0(str2, "?t="));
        ArrayList arrayList = new ArrayList();
        f11 f11VarA1 = bx0Var.a0("section.contenedor-episodio-temporada div.episodio-panel");
        if (numK != null && f11VarA1.size() >= numK.intValue()) {
            f11VarA0 = ((c11) f11VarA1.get(numK.intValue() - 1)).a0("ul.listas-de-episodion li a");
        } else if (numK != null) {
            f11VarA0 = bx0Var.a0("ul.listas-de-episodion li a[href*=?t=" + numK + "]");
        } else {
            f11VarA0 = bx0Var.a0("ul.listas-de-episodion li a");
        }
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            String strH = c11Var.h("href");
            xv1.c(strH);
            if (!c24.J(strH)) {
                String strM = t00.m(c11Var, "text(...)");
                int iExtractEpisodeNumber = laCartoonsProvider.extractEpisodeNumber(strM);
                if (!k24.u(strH, "http", false)) {
                    strH = t00.p(laCartoonsProvider.getBaseUrl(), strH);
                }
                String str3 = strH;
                xv1.c(str3);
                arrayList.add(new Episode(str3, iExtractEpisodeNumber, strM, null, null, null, null, null, 248, null));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02881 c02881;
        LaCartoonsProvider laCartoonsProvider;
        String strH;
        Object obj;
        String str2;
        LaCartoonsProvider laCartoonsProvider2;
        String strD0;
        c11 c11VarB0;
        if (qj0Var instanceof C02881) {
            c02881 = (C02881) qj0Var;
            int i2 = c02881.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02881.label = i2 - Integer.MIN_VALUE;
            } else {
                c02881 = new C02881(qj0Var);
            }
        } else {
            c02881 = new C02881(qj0Var);
        }
        Object page = c02881.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02881.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                Service service2 = service;
                String baseUrl2 = getBaseUrl();
                c02881.L$0 = this;
                c02881.L$1 = str;
                c02881.I$0 = i;
                c02881.label = 1;
                page = service2.getPage(baseUrl2, c02881);
                if (page != tk0Var) {
                    laCartoonsProvider = this;
                }
                return tk0Var;
            }
            if (i3 == 1) {
                i = c02881.I$0;
                str = (String) c02881.L$1;
                laCartoonsProvider = (LaCartoonsProvider) c02881.L$0;
                o56.d(page);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) c02881.L$2;
                String str4 = (String) c02881.L$1;
                laCartoonsProvider2 = (LaCartoonsProvider) c02881.L$0;
                try {
                    o56.d(page);
                    strH = str3;
                    str = str4;
                } catch (Exception unused) {
                    str = str4;
                    return new Genre(str, str, j21.R);
                }
            }
            return new Genre(str, strH, laCartoonsProvider2.parseHomeShows((bx0) page));
            f11 f11VarA0 = ((bx0) page).a0("ul.botontes-categorias li form");
            xv1.e(f11VarA0, "select(...)");
            int size = f11VarA0.size();
            int i4 = 0;
            do {
                strH = null;
                if (i4 >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i4);
                i4++;
                c11VarB0 = ((c11) obj).b0("input[name=Categoria_id]");
            } while (!xv1.a(c11VarB0 != null ? c11VarB0.h("value") : null, str));
            c11 c11Var = (c11) obj;
            if (c11Var == null) {
                strH = str;
            } else {
                c11 c11VarB1 = c11Var.b0("button[type=submit]");
                if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
                    c11 c11VarB2 = c11Var.b0("input[type=submit]");
                    if (c11VarB2 != null) {
                        strH = c11VarB2.h("value");
                    }
                } else {
                    strH = strD0;
                }
                if (strH == null) {
                    strH = str;
                }
            }
            if (i <= 1) {
                str2 = laCartoonsProvider.getBaseUrl() + "/?Categoria_id=" + str;
            } else {
                str2 = laCartoonsProvider.getBaseUrl() + "/?Categoria_id=" + str + "&page=" + i;
            }
            Service service3 = service;
            c02881.L$0 = laCartoonsProvider;
            c02881.L$1 = str;
            c02881.L$2 = strH;
            c02881.label = 2;
            page = service3.getPage(str2, c02881);
            if (page != tk0Var) {
                laCartoonsProvider2 = laCartoonsProvider;
                return new Genre(str, strH, laCartoonsProvider2.parseHomeShows((bx0) page));
            }
            return tk0Var;
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02891 c02891;
        if (qj0Var instanceof C02891) {
            c02891 = (C02891) qj0Var;
            int i = c02891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02891.label = i - Integer.MIN_VALUE;
            } else {
                c02891 = new C02891(qj0Var);
            }
        } else {
            c02891 = new C02891(qj0Var);
        }
        Object tvShows = c02891.result;
        Object obj = tk0.R;
        int i2 = c02891.label;
        try {
            if (i2 == 0) {
                o56.d(tvShows);
                c02891.label = 1;
                tvShows = getTvShows(1, c02891);
                if (tvShows == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(tvShows);
            }
            return v66.p(new Category("Series", (List) tvShows));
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
        return "https://images2.imgbox.com/fc/26/S7f7dn42_o.png";
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        throw new Exception("La Cartoons no ofrece películas, solo series");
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
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Esta función no está disponible en La Cartoons");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C02901 c02901;
        if (qj0Var instanceof C02901) {
            c02901 = (C02901) qj0Var;
            int i = c02901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02901.label = i - Integer.MIN_VALUE;
            } else {
                c02901 = new C02901(qj0Var);
            }
        } else {
            c02901 = new C02901(qj0Var);
        }
        Object page = c02901.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02901.label;
        if (i2 == 0) {
            o56.d(page);
            if (!k24.u(str, "http", false)) {
                str = t00.p(getBaseUrl(), str);
            }
            Service service2 = service;
            c02901.label = 1;
            page = service2.getPage(str, c02901);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
        }
        c11 c11VarB0 = ((bx0) page).b0("iframe[src]");
        Video.Server server = null;
        String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
        if (strH == null) {
            strH = "";
        }
        k24.u(strH, "http", false);
        if (!c24.J(strH)) {
            try {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, strH);
                String strS = k24.s(bq1Var.c().d, "www.", "");
                String strI0 = c24.i0(strS, ".", strS);
                if (strI0.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt = strI0.charAt(0);
                    sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
                    String strSubstring = strI0.substring(1);
                    xv1.e(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    strI0 = sb.toString();
                }
                server = new Video.Server(strH, strI0, strH);
            } catch (Exception unused) {
            }
        }
        return jc0.w(server);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[PHI: r9
  0x0094: PHI (r9v14 java.lang.String) = (r9v7 java.lang.String), (r9v17 java.lang.String) binds: [B:50:0x00c6, B:35:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02911 c02911;
        LaCartoonsProvider laCartoonsProvider;
        String string;
        String strD0;
        String str2;
        String strD1;
        String strD2;
        int iIntValue;
        String str3;
        Integer numK;
        c11 c11VarB0;
        String strX;
        f11 f11VarA0;
        Object obj;
        c11 c11VarB1;
        String strD3;
        String strX2;
        String strP = str;
        if (qj0Var instanceof C02911) {
            c02911 = (C02911) qj0Var;
            int i = c02911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02911.label = i - Integer.MIN_VALUE;
            } else {
                c02911 = new C02911(qj0Var);
            }
        } else {
            c02911 = new C02911(qj0Var);
        }
        Object page = c02911.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02911.label;
        if (i2 == 0) {
            o56.d(page);
            if (!k24.u(strP, "http", false)) {
                strP = t00.p(getBaseUrl(), strP);
            }
            Service service2 = service;
            c02911.L$0 = this;
            c02911.L$1 = strP;
            c02911.label = 1;
            page = service2.getPage(strP, c02911);
            if (page == tk0Var) {
                return tk0Var;
            }
            laCartoonsProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strP = (String) c02911.L$1;
            laCartoonsProvider = (LaCartoonsProvider) c02911.L$0;
            o56.d(page);
        }
        String str4 = strP;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB2 = bx0Var.b0("div.contenedor-informacion-serie img");
        String strH = c11VarB2 != null ? c11VarB2.h("src") : null;
        String string2 = "";
        if (strH == null) {
            strH = "";
        }
        c11 c11VarB3 = bx0Var.b0("h2.subtitulo-serie-seccion");
        if (c11VarB3 == null || (strX2 = c11VarB3.X()) == null || (string = c24.p0(strX2).toString()) == null) {
            c11 c11VarB4 = bx0Var.b0("p.nombre-serie");
            if (c11VarB4 == null || (strD1 = c11VarB4.d0()) == null) {
                c11 c11VarB5 = bx0Var.b0("h1,h2,h3");
                string = (c11VarB5 == null || (strD0 = c11VarB5.d0()) == null) ? null : c24.p0(strD0).toString();
                if (string != null) {
                    str2 = string;
                }
            } else {
                string2 = c24.p0(strD1).toString();
            }
            str2 = string2;
        } else {
            str2 = string;
        }
        c11 c11VarB6 = bx0Var.b0("div.informacion-serie-seccion");
        if (c11VarB6 == null || (f11VarA0 = c11VarB6.a0("p")) == null) {
            strD2 = null;
        } else {
            int size = f11VarA0.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i3);
                i3++;
                strD3 = ((c11) obj).d0();
                xv1.e(strD3, "text(...)");
            } while (!k24.u(strD3, "Reseña", false));
            c11 c11Var = (c11) obj;
            if (c11Var == null || (c11VarB1 = c11Var.b0("span")) == null) {
                strD2 = null;
            } else {
                strD2 = c11VarB1.d0();
            }
        }
        String string3 = (c11VarB6 == null || (c11VarB0 = c11VarB6.b0("span.valoracion1")) == null || (strX = c11VarB0.X()) == null) ? null : c24.p0(strX).toString();
        Double dG = string3 != null ? i24.g(string3) : null;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA1 = bx0Var.a0("section.contenedor-episodio-temporada h4.accordion");
        int size2 = f11VarA1.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = f11VarA1.get(i5);
            i5++;
            String strM = t00.m((c11) obj2, "text(...)");
            Matcher matcherY = t00.y("Temporada\\s+(\\d+)", "compile(...)", strM, "input", strM);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA = b56.a(matcherY, 0, strM);
            if (b92VarA == null || (str3 = (String) ic0.W(1, b92VarA.a())) == null || (numK = j24.k(str3)) == null) {
                i4++;
                iIntValue = i4;
            } else {
                iIntValue = numK.intValue();
            }
            arrayList.add(new Season(laCartoonsProvider.buildSeasonId(str4, iIntValue), iIntValue, cd2.l(iIntValue, "Temporada "), null, null, null, 56, null));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new Season(laCartoonsProvider.buildSeasonId(str4, 1), 1, "Temporada 1", null, null, null, 56, null));
        }
        if (!k24.u(strH, "http", false)) {
            strH = t00.p(laCartoonsProvider.getBaseUrl(), strH);
        }
        return new TvShow(str4, str2, strD2, null, null, null, null, dG, strH, null, null, null, arrayList, null, null, null, null, false, 257656, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C02921 c02921;
        String baseUrl2;
        LaCartoonsProvider laCartoonsProvider;
        if (qj0Var instanceof C02921) {
            c02921 = (C02921) qj0Var;
            int i2 = c02921.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02921.label = i2 - Integer.MIN_VALUE;
            } else {
                c02921 = new C02921(qj0Var);
            }
        } else {
            c02921 = new C02921(qj0Var);
        }
        Object page = c02921.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02921.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i <= 1) {
                    baseUrl2 = getBaseUrl();
                } else {
                    baseUrl2 = getBaseUrl() + "/?page=" + i;
                }
                Service service2 = service;
                c02921.L$0 = this;
                c02921.label = 1;
                page = service2.getPage(baseUrl2, c02921);
                if (page == tk0Var) {
                    return tk0Var;
                }
                laCartoonsProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                laCartoonsProvider = (LaCartoonsProvider) c02921.L$0;
                o56.d(page);
            }
            return laCartoonsProvider.parseHomeShows((bx0) page);
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[Catch: Exception -> 0x00c1, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c1, blocks: (B:17:0x003b, B:24:0x0058, B:26:0x0071, B:29:0x0084, B:47:0x00bc, B:33:0x008e, B:35:0x0096, B:45:0x00b1, B:39:0x009f, B:41:0x00a7, B:21:0x0048), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[Catch: Exception -> 0x00c1, TRY_ENTER, TryCatch #1 {Exception -> 0x00c1, blocks: (B:17:0x003b, B:24:0x0058, B:26:0x0071, B:29:0x0084, B:47:0x00bc, B:33:0x008e, B:35:0x0096, B:45:0x00b1, B:39:0x009f, B:41:0x00a7, B:21:0x0048), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e A[Catch: Exception -> 0x00c1, TryCatch #1 {Exception -> 0x00c1, blocks: (B:17:0x003b, B:24:0x0058, B:26:0x0071, B:29:0x0084, B:47:0x00bc, B:33:0x008e, B:35:0x0096, B:45:0x00b1, B:39:0x009f, B:41:0x00a7, B:21:0x0048), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009d A[PHI: r2
  0x009d: PHI (r2v10 java.lang.String) = (r2v8 java.lang.String), (r2v11 java.lang.String) binds: [B:43:0x00ae, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f A[Catch: Exception -> 0x00c1, TryCatch #1 {Exception -> 0x00c1, blocks: (B:17:0x003b, B:24:0x0058, B:26:0x0071, B:29:0x0084, B:47:0x00bc, B:33:0x008e, B:35:0x0096, B:45:0x00b1, B:39:0x009f, B:41:0x00a7, B:21:0x0048), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7 A[Catch: Exception -> 0x00c1, TryCatch #1 {Exception -> 0x00c1, blocks: (B:17:0x003b, B:24:0x0058, B:26:0x0071, B:29:0x0084, B:47:0x00bc, B:33:0x008e, B:35:0x0096, B:45:0x00b1, B:39:0x009f, B:41:0x00a7, B:21:0x0048), top: B:60:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C02931 c02931;
        LaCartoonsProvider laCartoonsProvider;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i2;
        c11 c11Var;
        c11 c11VarB0;
        Genre genre;
        String strH;
        c11 c11VarB1;
        c11 c11VarB2;
        String strH2;
        List<TvShow> homeShows;
        if (qj0Var instanceof C02931) {
            c02931 = (C02931) qj0Var;
            int i3 = c02931.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c02931.label = i3 - Integer.MIN_VALUE;
            } else {
                c02931 = new C02931(qj0Var);
            }
        } else {
            c02931 = new C02931(qj0Var);
        }
        Object page = c02931.result;
        tk0 tk0Var = tk0.R;
        int i4 = c02931.label;
        j21 j21Var = j21.R;
        try {
            try {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = c02931.I$0;
                        laCartoonsProvider = (LaCartoonsProvider) c02931.L$0;
                        o56.d(page);
                        homeShows = laCartoonsProvider.parseHomeShows((bx0) page);
                        if (i > 1) {
                            return j21Var;
                        }
                        return homeShows;
                    }
                    o56.d(page);
                    f11VarA0 = ((bx0) page).a0("ul.botontes-categorias li form");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList();
                    size = f11VarA0.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj = f11VarA0.get(i2);
                        i2++;
                        c11Var = (c11) obj;
                        c11VarB0 = c11Var.b0("input[name=Categoria_id]");
                        genre = null;
                        if (c11VarB0 != null) {
                            strH = c11VarB0.h("value");
                        } else {
                            strH = null;
                        }
                        if (strH != null) {
                            c11VarB1 = c11Var.b0("button[type=submit]");
                            if (c11VarB1 != null || (strH2 = c11VarB1.d0()) == null) {
                                c11VarB2 = c11Var.b0("input[type=submit]");
                                if (c11VarB2 != null) {
                                    strH2 = c11VarB2.h("value");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 != null) {
                                    genre = new Genre(strH, strH2, null, 4, null);
                                }
                            } else {
                                genre = new Genre(strH, strH2, null, 4, null);
                            }
                        }
                        if (genre != null) {
                            arrayList.add(genre);
                        }
                    }
                    return arrayList;
                }
                o56.d(page);
                if (c24.J(str)) {
                    Service service2 = service;
                    String baseUrl2 = getBaseUrl();
                    c02931.label = 1;
                    page = service2.getPage(baseUrl2, c02931);
                    if (page == tk0Var) {
                    }
                    f11VarA0 = ((bx0) page).a0("ul.botontes-categorias li form");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList();
                    size = f11VarA0.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj2 = f11VarA0.get(i2);
                        i2++;
                        c11Var = (c11) obj2;
                        c11VarB0 = c11Var.b0("input[name=Categoria_id]");
                        genre = null;
                        if (c11VarB0 != null) {
                            strH = c11VarB0.h("value");
                        } else {
                            strH = null;
                        }
                        if (strH != null) {
                            c11VarB1 = c11Var.b0("button[type=submit]");
                            if (c11VarB1 != null) {
                                c11VarB2 = c11Var.b0("input[type=submit]");
                                if (c11VarB2 != null) {
                                    strH2 = c11VarB2.h("value");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 != null) {
                                    genre = new Genre(strH, strH2, null, 4, null);
                                }
                            } else {
                                c11VarB2 = c11Var.b0("input[type=submit]");
                                if (c11VarB2 != null) {
                                    strH2 = c11VarB2.h("value");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 != null) {
                                    genre = new Genre(strH, strH2, null, 4, null);
                                }
                            }
                        }
                        if (genre != null) {
                            arrayList.add(genre);
                        }
                    }
                    return arrayList;
                }
                String strEncode = URLEncoder.encode(str, "UTF-8");
                String str2 = getBaseUrl() + "/?Titulo=" + strEncode;
                Service service3 = service;
                c02931.L$0 = this;
                c02931.I$0 = i;
                c02931.label = 2;
                page = service3.getPage(str2, c02931);
                if (page != tk0Var) {
                    laCartoonsProvider = this;
                    homeShows = laCartoonsProvider.parseHomeShows((bx0) page);
                    if (i > 1) {
                        return j21Var;
                    }
                    return homeShows;
                }
                return tk0Var;
            } catch (Exception unused) {
                return j21Var;
            }
        } catch (Exception unused2) {
            return j21Var;
        }
    }
}
